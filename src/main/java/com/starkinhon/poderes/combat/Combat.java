package com.starkinhon.poderes.combat;

import java.util.Comparator;
import java.util.List;

import com.starkinhon.poderes.power.Tiers;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

// Targeting, damage and knockback shared by every power.
public final class Combat {

    private Combat() {
    }

    public static boolean isTarget(Entity entity, Entity owner) {
        return entity instanceof LivingEntity living
                && entity != owner
                && living.isAlive()
                && !entity.isSpectator()
                && !(entity instanceof ArmorStand)
                && !Intangible.is(entity)
                // a mate of the same team (/team, no friendly fire) is never caught by his friends' moves
                && (allies > 0 || !friendly(owner, entity));
    }

    // Extra rule of who is a mate (a group made by another mod). Set once, when that mod loads.
    public static java.util.function.BiPredicate<Entity, Entity> mates = (a, b) -> false;

    // Same group, or same Minecraft team with its friendly fire off: nothing one does hurts the other.
    public static boolean friendly(Entity a, Entity b) {
        return a != null && b != null && a != b && mates.test(a, b) || a != null && b != null && a != b && a.getTeam() != null && a.isAlliedTo(b) && !a.getTeam().isAllowFriendlyFire();
    }

    // Set while a move that is meant to reach a mate too picks its target: Todo's Boogie Woogie swaps a friend (Stark
    // 2026-11-26: "com excessao do todo, que deve conseguir usar o boogie woogie").
    private static int allies;

    public static <T> T withAllies(java.util.function.Supplier<T> pick) {
        allies++;
        try {
            return pick.get();
        } finally {
            allies--;
        }
    }

    // The server level an entity lives in. Only call this for server-side entities.
    public static ServerLevel level(Entity entity) {
        return (ServerLevel) entity.level();
    }

    public static Vec3 center(Entity entity) {
        return entity.position().add(0, entity.getBbHeight() / 2, 0);
    }

    // Horizontal look direction; safe when the player looks straight up or down.
    public static Vec3 flatLook(Entity entity) {
        return Vec3.directionFromRotation(0, entity.getYRot());
    }

    public static Vec3 handPos(LivingEntity player) {
        return player.getEyePosition().add(player.getLookAngle().scale(0.6)).add(0, -0.35, 0);
    }

    public static List<LivingEntity> inRadius(ServerLevel level, Vec3 center, double radius, Entity owner) {
        return level.getEntitiesOfClass(LivingEntity.class, AABB.ofSize(center, radius * 2, radius * 2, radius * 2),
                e -> isTarget(e, owner) && center(e).distanceToSqr(center) <= radius * radius);
    }

    public static List<LivingEntity> inCone(LivingEntity player, double range, double minDot) {
        Vec3 eye = player.getEyePosition();
        Vec3 look = player.getLookAngle();
        return inRadius(level(player), eye, range + 1, player).stream()
                .filter(e -> {
                    Vec3 to = center(e).subtract(eye);
                    return to.length() <= range + e.getBbWidth() && (to.lengthSqr() < 1 || to.normalize().dot(look) >= minDot);
                })
                .toList();
    }

    public static List<LivingEntity> alongLine(ServerLevel level, Vec3 start, Vec3 end, double radius, Entity owner) {
        return level.getEntitiesOfClass(LivingEntity.class, new AABB(start, end).inflate(radius),
                e -> {
                    if (!isTarget(e, owner)) {
                        return false;
                    }
                    AABB box = e.getBoundingBox().inflate(radius);
                    return box.contains(start) || box.clip(start, end).isPresent();
                });
    }

    // Where the player's view hits a block, or the point at max range.
    public static Vec3 raycastPoint(LivingEntity player, double range) {
        Vec3 eye = player.getEyePosition();
        Vec3 end = eye.add(player.getLookAngle().scale(range));
        var hit = Sight.clip(player.level(), new ClipContext(eye, end, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, player));
        return hit.getType() == HitResult.Type.MISS ? end : hit.getLocation();
    }

    // The closest target in the player's view, stopped by walls. Slightly generous so moves feel good to land.
    public static LivingEntity raycastTarget(LivingEntity player, double range) {
        Vec3 eye = player.getEyePosition();
        Vec3 end = raycastPoint(player, range);
        return alongLine(level(player), eye, end, 0.6, player).stream()
                .min(Comparator.comparingDouble(e -> e.distanceToSqr(eye)))
                .orElse(null);
    }

    // Every move of the mod hurts through here or hurtMagic, so the attacker's tier scales them all (see Tiers).
    public static boolean hurt(LivingEntity attacker, LivingEntity target, float damage) {
        technique++;
        try {
            return hurtBase(attacker, target, damage);
        } finally {
            technique--;
        }
    }

    // Set while a technique's damage (hurt, hurtMagic) is being dealt, not the base fighting's punches and cuts: the
    // guard lets part of an ult's technique through (Defense), never of the punches thrown during it.
    private static int technique;

    public static boolean technique() {
        return technique > 0;
    }

    // The cuts of Sukuna's open Domain (Stark 2026-12-29: the damage goes in but it is no blow): no red flash, no push, no
    // sound of pain, no Cooldown effect, and whatever the target was doing goes on.
    private static boolean quiet;

    public static boolean quiet() {
        return quiet;
    }

    public static boolean hurtQuiet(LivingEntity attacker, LivingEntity target, float damage) {
        var motion = target.getDeltaMovement();
        boolean marked = target.hurtMarked;
        quiet = true;
        try {
            return hurt(attacker, target, damage);
        } finally {
            quiet = false;
            target.setDeltaMovement(motion);
            target.hurtMarked = marked;
            target.hurtTime = 0;
        }
    }

    // The Strength effect counts for the mod's moves too (Stark, 2026-11-10: Strength 255 and the punches did nothing):
    // +30% per level, like vanilla's +3 on a 10 damage hit.
    public static float strength(LivingEntity attacker) {
        var effect = attacker.getEffect(net.minecraft.world.effect.MobEffects.DAMAGE_BOOST);
        return effect == null ? 1f : 1f + 0.3f * (effect.getAmplifier() + 1);
    }

    // The Barragem (the punches', the sword's and the flight's ki balls) is a pressure tool, never higher DPS than
    // real techniques like Kamehameha.
    public static final float BARRAGE_SCALE = 0.28f;

    public static boolean hurtBasic(LivingEntity attacker, LivingEntity target, float damage) {
        return hurtBasic(attacker, target, damage, 1f);
    }

    // A blow of the fists' Barragem: scaled by BARRAGE_SCALE.
    public static boolean hurtBarrage(LivingEntity attacker, LivingEntity target, float damage) {
        return hurtBasic(attacker, target, damage, BARRAGE_SCALE);
    }

    private static boolean hurtBasic(LivingEntity attacker, LivingEntity target, float damage, float scale) {
        float mult = Tiers.damageMultiplier(attacker);
        damage *= scale;
        // Against vanilla mobs, a modest 2.0 floor for normal hits so low-tier players don't take forever to kill
        // zombies, without inflating the Barragem or PvP.
        if (attacker instanceof Player && !(target instanceof Player)) {
            float vanillaFloor = 2.0f * scale;
            if (mult > 0 && damage > 0 && damage * mult < vanillaFloor) {
                damage = vanillaFloor / mult;
            }
        }
        return hurtBase(attacker, target, damage);
    }

    // The base attacks (combo, Forte, Barragem, sword arts): already on the new scale for everyone, SubAlmas too.
    public static boolean hurtBase(LivingEntity attacker, LivingEntity target, float damage) {
        damage *= Tiers.damageMultiplier(attacker) * strength(attacker);
        // Clear hit immunity so fast multi-hit moves land every hit.
        target.invulnerableTime = 0;
        DamageSource source = attacker instanceof Player player
                ? attacker.damageSources().playerAttack(player)
                : attacker instanceof FightsLikePlayer ? even(attacker) : attacker.damageSources().mobAttack(attacker);
        return target.hurt(source, damage);
    }

    // A mob that stands for a player hurts the same at any difficulty, as a player would.
    private static DamageSource even(LivingEntity attacker) {
        return new DamageSource(attacker.damageSources().mobAttack(attacker).typeHolder(), attacker) {
            @Override
            public boolean scalesWithDifficulty() {
                return false;
            }
        };
    }

    // A blow that ignores every defense (Sukuna's World Cutting Slash): no guard, parry, Escudo, intangibility or other
    // shield of the mod stops or lessens it (PowerEvents.onIncomingDamage lets it through untouched).
    private static boolean piercing;

    public static boolean piercing() {
        return piercing;
    }

    public static boolean hurtPiercing(LivingEntity attacker, LivingEntity target, float damage) {
        piercing = true;
        try {
            return hurt(attacker, target, damage);
        } finally {
            piercing = false;
        }
    }

    // Magic damage ignores armor. The same multipliers as hurtBase (Nanami's Overtime and the Strength effect were left out
    // here, so they did nothing for the moves that hurt through this one).
    public static boolean hurtMagic(LivingEntity player, LivingEntity target, float damage) {
        damage *= Tiers.damageMultiplier(player) * strength(player);
        target.invulnerableTime = 0;
        technique++;
        try {
            return target.hurt(player.damageSources().indirectMagic(player, player), damage);
        } finally {
            technique--;
        }
    }

    /** How much of a push this body takes: 1 = all of it. */
    public static java.util.function.ToDoubleFunction<Entity> weight = e -> 1;

    public static void push(Entity target, Vec3 direction, double strength, double up) {
        double w = weight.applyAsDouble(target);
        strength *= w;
        up *= w;
        Vec3 flat = new Vec3(direction.x, 0, direction.z);
        flat = flat.lengthSqr() < 1.0E-4 ? Vec3.ZERO : flat.normalize().scale(strength);
        target.setDeltaMovement(flat.x, up, flat.z);
        target.hurtMarked = true;
    }

    // Pushes away from a point, used for shockwaves.
    public static void pushFrom(Entity target, Vec3 origin, double strength, double up) {
        push(target, target.position().subtract(origin), strength, up);
    }

    public static void launchSelf(ServerPlayer player, Vec3 velocity) {
        player.setDeltaMovement(velocity);
        player.hurtMarked = true;
        // their own move, not a throw: it breaks nothing (Hurl)
        Hurl.own(player);
    }

    public static boolean canStandAt(ServerPlayer player, Vec3 feet) {
        return player.level().noCollision(player, player.getBoundingBox().move(feet.subtract(player.position())));
    }
}
