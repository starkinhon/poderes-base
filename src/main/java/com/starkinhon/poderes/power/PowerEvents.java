package com.starkinhon.poderes.power;

import com.starkinhon.poderes.ModAttachments;
import com.starkinhon.poderes.combat.BlockBreakFx;
import com.starkinhon.poderes.combat.BlocosVoando;
import com.starkinhon.poderes.combat.Charge;
import com.starkinhon.poderes.combat.Combat;
import com.starkinhon.poderes.combat.CombatMode;
import com.starkinhon.poderes.combat.Defense;
import com.starkinhon.poderes.combat.Destructible;
import com.starkinhon.poderes.combat.Freeze;
import com.starkinhon.poderes.combat.Grab;
import com.starkinhon.poderes.combat.Hover;
import com.starkinhon.poderes.combat.Hurl;
import com.starkinhon.poderes.combat.Intangible;
import com.starkinhon.poderes.combat.Loose;
import com.starkinhon.poderes.combat.Melee;
import com.starkinhon.poderes.combat.SkillStop;
import com.starkinhon.poderes.combat.Stun;
import com.starkinhon.poderes.combat.Tasks;
import com.starkinhon.poderes.combat.TickBatch;
import com.starkinhon.poderes.movement.Movement;
import com.starkinhon.poderes.movement.SuperJump;
import com.starkinhon.poderes.network.ModPayloads;
import com.starkinhon.poderes.skill.ComboSpec;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.EntityHitResult;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.ProjectileImpactEvent;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingFallEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingKnockBackEvent;
import net.neoforged.neoforge.event.entity.player.AttackEntityEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.server.ServerStoppedEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;

// Game events that drive the combat and the movement.
public final class PowerEvents {
    // The ult counts the move's maximum damage, not what the tier multiplies it to.
    private static final float ULT_SCALE = 0.4f;

    private PowerEvents() {
    }

    public static void register() {
        IEventBus bus = NeoForge.EVENT_BUS;
        bus.addListener(PowerEvents::onServerTick);
        bus.addListener(PowerEvents::onServerStopped);
        bus.addListener(PowerEvents::onPlayerTick);
        bus.addListener(PowerEvents::onLogin);
        bus.addListener(PowerEvents::onRespawn);
        bus.addListener(PowerEvents::onStartTracking);
        bus.addListener(PowerEvents::onAttack);
        bus.addListener(PowerEvents::onDamage);
        bus.addListener(PowerEvents::onFall);
        bus.addListener(PowerEvents::onIncomingDamage);
        bus.addListener(PowerEvents::onKnockBack);
        bus.addListener(PowerEvents::onProjectileImpact);
        bus.addListener(PowerEvents::onRightClickItem);
        bus.addListener(PowerEvents::onRightClickBlock);
        bus.addListener(PowerEvents::onLeftClickBlock);
        // Last, so a death something undoes never stops anything.
        bus.addListener(EventPriority.LOWEST, SkillStop::onDeath);
        Freeze.register();
        Hover.register();
        Hurl.register();
        TickBatch.register();
    }

    private static void onServerTick(ServerTickEvent.Post event) {
        Tasks.tick();
        Loose.flush();
        BlockBreakFx.flush();
        if (event.getServer().getTickCount() % 200 == 0) {
            Defense.prune();
            Grab.prune();
        }
    }

    private static void onServerStopped(ServerStoppedEvent event) {
        Tasks.clear();
        Loose.clear();
        BlockBreakFx.clear();
        BlocosVoando.clear();
        Freeze.clear();
        Hurl.clear();
        Intangible.clear();
        Destructible.clear();
        Defense.clear();
        Grab.clear();
        SuperJump.resetStatics();
    }

    private static void onPlayerTick(PlayerTickEvent.Post event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            if (!com.starkinhon.poderes.power.Anfitriao.atual.nosso(player)) {
                // the host's: only what this mod had put on the body comes off
                Tiers.apply(player);
                return;
            }
            Tasks.as(player, () -> {
                PowerLogic.tick(player);
                Movement.tick(player);
                SuperJump.tick(player);
                Defense.tick(player);
                Charge.tick(player);
            });
        }
    }

    private static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            // A move that held the player in the air gives gravity back with a task, and a logout drops that task.
            // Nothing keeps a player weightless across a login (Hover puts its own back on join, by its tag).
            if (player.isNoGravity() && !player.getTags().contains(Hover.TAG)) {
                player.setNoGravity(false);
            }
            PowerLogic.sync(player);
        }
    }

    private static void onStartTracking(PlayerEvent.StartTracking event) {
        if (event.getEntity() instanceof ServerPlayer watcher && Defense.isGuarding(event.getTarget())) {
            PacketDistributor.sendToPlayer(watcher, new ModPayloads.GuardPose(event.getTarget().getId(), true));
        }
    }

    private static void onRespawn(PlayerEvent.PlayerRespawnEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            player.getData(ModAttachments.POWER).resetCombat();
            PowerLogic.sync(player);
            PacketDistributor.sendToPlayer(player, new ModPayloads.SyncCharge(-1));
            // The new body keeps the dead one's entity id: no pose or guard of the move they died in carries over.
            PacketDistributor.sendToPlayersTrackingEntityAndSelf(player, new ModPayloads.PlaySkillAnimation(player.getId(), "", false));
            PacketDistributor.sendToPlayersTrackingEntityAndSelf(player, new ModPayloads.GuardPose(player.getId(), false));
        }
    }

    // In combat mode, left click runs the punch combo instead of the vanilla hit.
    private static void onAttack(AttackEntityEvent event) {
        if (!com.starkinhon.poderes.power.Anfitriao.atual.nosso(event.getEntity())) {
            return;
        }
        if (Freeze.isFrozen(event.getEntity()) || !Stun.canAttack(event.getEntity())) {
            event.setCanceled(true);
            return;
        }
        if (!(event.getEntity() instanceof ServerPlayer player) || !(event.getTarget() instanceof LivingEntity target)
                || !CombatMode.freeHand(player) || !CombatMode.fighter(player) || !CombatMode.in(player)) {
            return;
        }
        event.setCanceled(true);
        Melee.punch(player, target);
    }

    // Dealing damage charges the ultimate, fighting keeps combat mode going for both sides, and whoever took the hit
    // gets the Cooldown effect (unless they blocked it).
    private static void onDamage(LivingDamageEvent.Post event) {
        LivingEntity victim = event.getEntity();
        if (!(event.getSource().getEntity() instanceof LivingEntity attacker) || attacker == victim) {
            return;
        }
        if (attacker instanceof ServerPlayer player) {
            PowerLogic.addUltCharge(player, victim, event.getNewDamage() / Tiers.damageMultiplier(player) * ULT_SCALE);
        }
        CombatMode.refresh(attacker);
        if (attacker instanceof ServerPlayer && PowerLogic.chargesUlt(victim)) {
            CombatMode.markAttack(attacker);
        }
        CombatMode.refresh(victim);
        long now = attacker.level().getGameTime();
        PowerData attackerData = attacker.getData(ModAttachments.POWER);
        attackerData.foughtId = victim.getId();
        attackerData.foughtAt = now;
        PowerData victimData = victim.getData(ModAttachments.POWER);
        victimData.foughtId = attacker.getId();
        victimData.foughtAt = now;
        if (!Combat.quiet() && com.starkinhon.poderes.power.Anfitriao.atual.nosso(victim) && !Defense.blockedThisTick(victim)) {
            Stun.cooldown(victim, ComboSpec.get().cooldownAoApanharTicks());
        }
    }

    private static void onFall(LivingFallEvent event) {
        if (Movement.ignoresFall(event.getEntity()) || event.getEntity() instanceof ServerPlayer player
                && (SuperJump.ignoresFall(player) || player.getData(ModAttachments.POWER).noFallTicks > 0)) {
            event.setCanceled(true);
        }
    }

    private static void onIncomingDamage(LivingIncomingDamageEvent event) {
        LivingEntity victim = event.getEntity();
        // No friendly fire inside a Minecraft team that has it off.
        if (Combat.friendly(event.getSource().getEntity(), victim) || Combat.friendly(event.getSource().getDirectEntity(), victim)) {
            event.setCanceled(true);
            return;
        }
        if (Combat.piercing()) {
            return;
        }
        if (Intangible.untouchableBy(victim, event.getSource().getEntity())
                && !event.getSource().is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            event.setCanceled(true);
            return;
        }
        // A stunned mob's swing does nothing (players are stopped in onAttack).
        if (event.getSource().is(DamageTypes.MOB_ATTACK) && !Stun.canAttack(event.getSource().getDirectEntity())) {
            event.setCanceled(true);
            return;
        }
        Defense.onIncomingDamage(victim, event);
        if (event.isCanceled()) {
            return;
        }
        if (Tiers.host(victim)) {
            // the host's shield and resistance already count for this body
            return;
        }
        // The target's shield against a lower tier, then its resistance.
        if (event.getSource().getEntity() instanceof LivingEntity attacker && attacker != victim) {
            event.setAmount(Tiers.shield(attacker, victim, event.getAmount()));
        }
        event.setAmount(Tiers.resist(victim, event.getSource(), event.getAmount()));
    }

    private static void onKnockBack(LivingKnockBackEvent event) {
        if (Combat.quiet() || Intangible.untouchable(event.getEntity())) {
            event.setCanceled(true);
        }
    }

    private static void onProjectileImpact(ProjectileImpactEvent event) {
        if (event.getRayTraceResult() instanceof EntityHitResult hit && (Intangible.untouchable(hit.getEntity())
                || Combat.friendly(event.getProjectile().getOwner(), hit.getEntity()))) {
            event.setCanceled(true);
        }
    }

    // Frozen players can't use or break anything.
    private static void onRightClickItem(PlayerInteractEvent.RightClickItem event) {
        if (Freeze.isFrozen(event.getEntity())) {
            event.setCanceled(true);
        }
    }

    private static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        if (Freeze.isFrozen(event.getEntity())) {
            event.setCanceled(true);
        }
    }

    private static void onLeftClickBlock(PlayerInteractEvent.LeftClickBlock event) {
        if (Freeze.isFrozen(event.getEntity())) {
            event.setCanceled(true);
        }
    }
}
