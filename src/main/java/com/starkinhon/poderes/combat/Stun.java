package com.starkinhon.poderes.combat;

import com.starkinhon.poderes.ModAttachments;
import com.starkinhon.poderes.ModEffects;
import com.starkinhon.poderes.power.PowerData;
import com.starkinhon.poderes.power.PowerLogic;
import com.starkinhon.poderes.skill.ComboSpec;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Creeper;

// The stun a hit leaves: the ATORDOADO effect. While it lasts the fighter is slow and can't punch, use skills or dodge
// (checked in Melee, PowerLogic, Movement and PowerEvents). A longer stun replaces a shorter one, never the other way.
// Every hit also leaves the shorter COOLDOWN effect: no punches or skills, but moving, guarding and dodging still work.
// canAttack checks both.
public final class Stun {
    // From this long on a stun cuts off the move the target is making (a parry, a guard break, the skills' stuns). The
    // combo's punches stun for less (10 to 20), like the threshold Bills' moves already used (cancelarStunTicks 25).
    public static final int INTERRUPT_TICKS = 25;

    // Asked before every stun on a fighter of this mod: true = they stand through it. full as in apply; 0 ticks = the short
    // wait every blow leaves (cooldown).
    public interface Firm {
        boolean stands(LivingEntity target, int ticks, boolean full);
    }

    public static Firm firm = (target, ticks, full) -> false;

    private Stun() {
    }

    // Ends the stun right away: they fought their way out of it.
    public static void end(LivingEntity target) {
        target.removeEffect(ModEffects.ATORDOADO);
        target.removeEffect(ModEffects.COOLDOWN);
        target.getData(ModAttachments.POWER).realStunUntil = 0;
    }

    public static void apply(LivingEntity target, int ticks) {
        apply(target, ticks, false);
    }

    // full: the whole length on bosses too (no boss resistance), for the stuns meant to land in full (Gojo's Expansão de
    // 0,2 s).
    public static void apply(LivingEntity target, int ticks, boolean full) {
        if (!com.starkinhon.poderes.power.Anfitriao.atual.nosso(target)) {
            com.starkinhon.poderes.power.Anfitriao.atual.atordoa(target, ticks, full);
            return;
        }
        if (ticks > 0 && firm.stands(target, ticks, full)) {
            return;
        }
        // a guard that just blocked the hit this stun comes with keeps standing (Defense.absorbsStun)
        if (Defense.absorbsStun(target)) {
            return;
        }
        // Already in a REAL stun (held in a trap, falling with the Esfera): the punches' short hitstun doesn't count. It
        // used to: a punch right before the Kaioken Rush left Vegeta "already stunned", so the rush's 40-tick stun never
        // cut his Final Flash and he fired it anyway (Stark's video 2026-12-02).
        boolean wasStunned = real(target);
        if (ticks > 0) {
            target.addEffect(new MobEffectInstance(ModEffects.ATORDOADO, ticks, 0, false, false, true));
        }
        // Only a real stun opens the stun-only skills (Stamina.stunnable): the punches' short one is just hitstun.
        if (ticks >= INTERRUPT_TICKS) {
            PowerData data = target.getData(ModAttachments.POWER);
            data.realStunUntil = Math.max(data.realStunUntil, target.level().getGameTime() + ticks);
        }
        // A real stun (not the short one every punch leaves) knocks them out of the move they are making (busy with it, or
        // holding its key), with its sounds and effects. Counters keep working through the punches' short stuns, and
        // someone already stunned (held in a trap, falling with the Esfera) is not cut off again.
        if (ticks >= INTERRUPT_TICKS && !wasStunned && target.hasData(ModAttachments.POWER)
                && (target.getData(ModAttachments.POWER).busyTicks > 0 || Stamina.holding(target))) {
            PowerLogic.interrupt(target);
        }
        // Any other mob (not a fighter of the mod): a real stun also stops its own attack, not only its swing (that is
        // blocked in PowerEvents). While stunned a skeleton lets go of the bow, a creeper stops swelling.
        if (ticks >= INTERRUPT_TICKS && !wasStunned && target instanceof Mob mob) {
            Tasks.addSystem(age -> {
                if (!mob.isAlive() || mob.isRemoved() || !is(mob)) {
                    return true;
                }
                mob.stopUsingItem();
                if (mob instanceof Creeper creeper) {
                    creeper.setSwellDir(-1);
                }
                return false;
            });
        }
    }

    public static void cooldown(LivingEntity target, int ticks) {
        if (!com.starkinhon.poderes.power.Anfitriao.atual.nosso(target)) {
            com.starkinhon.poderes.power.Anfitriao.atual.esfria(target, ticks);
            return;
        }
        if (ticks > 0 && !firm.stands(target, 0, false)) {
            target.addEffect(new MobEffectInstance(ModEffects.COOLDOWN, ticks, 0, false, false, true));
        }
    }

    public static boolean canAttack(Entity entity) {
        return !is(entity) && !(entity instanceof LivingEntity living && living.hasEffect(ModEffects.COOLDOWN));
    }

    // Stunned by a real stun (not the punches' short one), still going.
    public static boolean real(LivingEntity entity) {
        if (!com.starkinhon.poderes.power.Anfitriao.atual.nosso(entity)) {
            return com.starkinhon.poderes.power.Anfitriao.atual.atordoado(entity, true);
        }
        return entity.hasEffect(ModEffects.ATORDOADO)
                && entity.getData(ModAttachments.POWER).realStunUntil > entity.level().getGameTime();
    }

    public static boolean is(Entity entity) {
        if (entity instanceof LivingEntity other && !com.starkinhon.poderes.power.Anfitriao.atual.nosso(entity)) {
            return com.starkinhon.poderes.power.Anfitriao.atual.atordoado(other, false);
        }
        return entity instanceof LivingEntity living && living.hasEffect(ModEffects.ATORDOADO);
    }
}
