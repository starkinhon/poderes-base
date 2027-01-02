package com.starkinhon.poderes.power;

import com.starkinhon.poderes.ModAttachments;
import com.starkinhon.poderes.combat.Combat;
import com.starkinhon.poderes.combat.CombatMode;
import com.starkinhon.poderes.combat.DashAttack;
import com.starkinhon.poderes.combat.Defense;
import com.starkinhon.poderes.combat.Freeze;
import com.starkinhon.poderes.combat.Melee;
import com.starkinhon.poderes.combat.SkillStop;
import com.starkinhon.poderes.combat.Stamina;
import com.starkinhon.poderes.combat.Stun;
import com.starkinhon.poderes.combat.Tasks;
import com.starkinhon.poderes.combat.UltPrep;
import com.starkinhon.poderes.dummy.TrainingDummy;
import com.starkinhon.poderes.network.ModPayloads;
import com.starkinhon.poderes.skill.StaminaSpec;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.network.PacketDistributor;

// Server-side rules: using abilities, cooldowns, ult charge, and what the client is told.
public final class PowerLogic {
    private static final float ULT_PASSIVE_PER_TICK = 0.03f;
    private static final float ULT_PER_DAMAGE = 2.0f;
    // Most of the ult one hit can give.
    private static final float ULT_MAX_PER_HIT = 15f;
    private static final int SYNC_INTERVAL = 4;

    private PowerLogic() {
    }

    // The move a slot runs. Without a power only the base fighting exists.
    public static Ability ability(Power power, int slot) {
        switch (slot) {
            case PowerData.SLOT_STRONG:
                return Melee.STRONG;
            case PowerData.SLOT_BARRAGE:
                return Melee.BARRAGE;
            case PowerData.SLOT_DASH_ATTACK:
                return DashAttack.ability();
            default:
                break;
        }
        if (power == null || slot < 0) {
            return null;
        }
        if (slot >= PowerData.SLOT_SHIFT) {
            int index = slot - PowerData.SLOT_SHIFT;
            return index < power.shiftAbilities().size() ? power.shiftAbilities().get(index) : null;
        }
        int index = slot == PowerData.SLOT_EXTRA ? 4 : slot;
        return index < power.abilities().size() ? power.abilities().get(index) : null;
    }

    /** Asked before a skill key does anything: true = this press was taken care of somewhere else (sealed techniques). */
    public static java.util.function.BiPredicate<ServerPlayer, Integer> before = (player, slot) -> false;

    /** Whether this fighter can use this slot even while beaten or stunned; using it ends the stun. */
    public static java.util.function.BiPredicate<LivingEntity, Integer> evenStunned = (caster, slot) -> false;

    public static void tryUse(ServerPlayer player, int slot) {
        PowerData data = player.getData(ModAttachments.POWER);
        Power power = Powers.get(data.power);
        if (slot < 0 || slot >= PowerData.SLOT_COUNT || !player.isAlive() || player.isSpectator()) {
            return;
        }
        boolean skill = !isBaseAttack(slot);
        if (skill && before.test(player, slot)) {
            return;
        }
        if (power == null && skill) {
            player.displayClientMessage(Component.translatable("message.poderes.no_power"), true);
            return;
        }
        // Any skill key puts the fighter in combat mode right away, even a press that fails: pressing it means fighting.
        enterCombat(player);
        if (!canCast(player, data, slot)) {
            return;
        }
        if (skill && Stamina.exhausted(player)) {
            player.displayClientMessage(Component.translatable("message.poderes.stamina_exhausted"), true);
            return;
        }
        boolean ultimate = PowerData.isUlt(slot);
        // Creative mode skips the costs so moves can be recorded freely.
        boolean free = player.isCreative() || data.noCooldown;
        if (!free && ultimate && data.ult < PowerData.MAX_ULT) {
            player.displayClientMessage(Component.translatable("message.poderes.ult_not_ready"), true);
            return;
        }
        if (!cast(player, slot)) {
            return;
        }
        if (!free && ultimate) {
            data.ult = 0;
        }
        if (skill) {
            Stamina.spend(player, ultimate);
        } else {
            Stamina.gain(player, StaminaSpec.get().ganhoAtaqueBasePct());
        }
        if (!data.noCooldown) {
            // Max, never overwrite: a move may set a longer cooldown by hand while it runs.
            data.cooldowns[slot] = Math.max(data.cooldowns[slot], ability(power, slot).cooldown());
        }
        sync(player);
    }

    // Forte, Barragem and Dash Attack: the base fighting, which gives stamina back instead of spending it.
    public static boolean isBaseAttack(int slot) {
        return slot == PowerData.SLOT_STRONG || slot == PowerData.SLOT_BARRAGE || slot == PowerData.SLOT_DASH_ATTACK;
    }

    private static boolean canCast(LivingEntity caster, PowerData data, int slot) {
        Ability ability = ability(Powers.get(data.power), slot);
        return ability != null && data.cooldowns[slot] <= 0 && able(caster, data, ability, slot);
    }

    // canCast without the slot's cooldown: nothing holding or stopping whoever casts it. Being hit (stun, Cooldown
    // effect) blocks every move but a counter (a beaten counter only out of punches, not a real stun).
    private static boolean able(LivingEntity caster, PowerData data, Ability ability, int slot) {
        boolean counter = ability.counter() || ability.beatenCounter() && !Stun.real(caster);
        return !caster.isSpectator() && caster.isAlive() && data.busyTicks <= 0 && !Freeze.isFrozen(caster)
                && (counter || Stun.canAttack(caster) || evenStunned.test(caster, slot)) && !Defense.isGuarding(caster) && !sealed(caster);
    }

    public static boolean sealed(LivingEntity caster) {
        return caster.getData(ModAttachments.POWER).sealedUntil > caster.level().getGameTime();
    }

    // No skills for ticks: every slot shows the lock as its cooldown, and whatever the fighter was doing stops.
    public static void seal(LivingEntity target, int ticks) {
        PowerData data = target.getData(ModAttachments.POWER);
        data.sealedUntil = Math.max(data.sealedUntil, target.level().getGameTime() + ticks);
        for (int i = 0; i < data.cooldowns.length; i++) {
            data.cooldowns[i] = Math.max(data.cooldowns[i], ticks);
        }
        interrupt(target);
        if (target instanceof ServerPlayer player) {
            sync(player);
        }
    }

    // Cuts off the moves the fighter has going: wind-ups, a counter waiting, a queued punch, and the body animation,
    // sounds and effects that went with them.
    public static void interrupt(LivingEntity target) {
        PowerData data = target.getData(ModAttachments.POWER);
        data.interrupts++;
        data.busyTicks = 0;
        data.endUltPrep();
        data.punchDelay = 0;
        data.punchQueued = false;
        PacketDistributor.sendToPlayersTrackingEntityAndSelf(target, new ModPayloads.PlaySkillAnimation(target.getId(), "", false));
        SkillStop.stop(target);
    }

    // Runs a move of the caster, with no costs and no cooldown set (players go through tryUse). Returns false when the
    // move did not happen.
    public static boolean cast(LivingEntity caster, int slot) {
        PowerData data = caster.getData(ModAttachments.POWER);
        if (slot < 0 || slot >= PowerData.SLOT_COUNT || !canCast(caster, data, slot)) {
            return false;
        }
        ServerLevel level = Combat.level(caster);
        enterCombat(caster);
        boolean ultimate = PowerData.isUlt(slot);
        // Everything the ult starts (its tasks, however late they hit) is the ult's: Tasks.ult.
        boolean ultBefore = Tasks.ult(ultimate);
        // Before the move runs: one that goes off at once says so (UltPrep.done).
        if (ultimate) {
            UltPrep.begin(caster);
        }
        boolean used;
        try {
            used = ability(Powers.get(data.power), slot).action().use(caster, level);
        } finally {
            Tasks.ult(ultBefore);
        }
        if (!used) {
            if (ultimate) {
                UltPrep.refused(caster);
            }
            return false;
        }
        if (!Stun.canAttack(caster) && evenStunned.test(caster, slot)) {
            Stun.end(caster);
        }
        data.lastCastSlot = slot;
        data.lastCastTime = level.getGameTime();
        return true;
    }

    // Starts combat mode, or gives it its full time again.
    public static void enterCombat(LivingEntity caster) {
        CombatMode.attack(caster);
    }

    public static void addUltCharge(ServerPlayer player, LivingEntity target, float damageDealt) {
        PowerData data = player.getData(ModAttachments.POWER);
        if (data.hasPower() && chargesUlt(target)) {
            data.ult = Math.min(PowerData.MAX_ULT, data.ult + Math.min(ULT_MAX_PER_HIT, damageDealt * ULT_PER_DAMAGE));
        }
    }

    // Hitting a cow is not a fight.
    static boolean chargesUlt(LivingEntity target) {
        return target instanceof Player || target instanceof Enemy || target instanceof TrainingDummy || Anfitriao.atual.carregaUlt(target);
    }

    public static void tick(LivingEntity fighter) {
        PowerData data = fighter.getData(ModAttachments.POWER);
        for (int i = 0; i < data.cooldowns.length; i++) {
            if (data.cooldowns[i] > 0) {
                data.cooldowns[i]--;
            }
        }
        if (data.noFallTicks > 0) {
            data.noFallTicks--;
        }
        if (data.punchDelay > 0) {
            data.punchDelay--;
        }
        if (data.punchQueued && data.punchDelay <= 0) {
            Melee.punch(fighter, null);
        }
        if (data.busyTicks > 0) {
            data.busyTicks--;
        }
        UltPrep.tick(fighter, data);
        if (data.comboResetTicks > 0 && --data.comboResetTicks == 0) {
            data.comboStep = 0;
        }
        CombatMode.tick(fighter);
        Stamina.tick(fighter);
        if (fighter instanceof Player) {
            Tiers.apply(fighter);
        }
        if (data.hasPower()) {
            data.ult = Math.min(PowerData.MAX_ULT, data.ult + ULT_PASSIVE_PER_TICK);
        }
        if (fighter instanceof ServerPlayer player && player.tickCount % SYNC_INTERVAL == 0) {
            sync(player);
        }
    }

    public static void sync(ServerPlayer player) {
        PacketDistributor.sendToPlayer(player, ModPayloads.SyncPower.of(player.getData(ModAttachments.POWER)));
        Stamina.sync(player);
    }
}
