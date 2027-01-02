package com.starkinhon.soulsend;

import java.util.Comparator;
import java.util.Optional;
import java.util.UUID;

import com.starkinhon.poderes.combat.Combat;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/** O clone do Trapaceiro. Na tela é desenhado como o player que ele copia; aqui ele anda, pula e ataca feito gente. */
public final class Clone extends PathfinderMob implements OwnableEntity {
    private static final EntityDataAccessor<Optional<UUID>> QUEM = SynchedEntityData.defineId(Clone.class, EntityDataSerializers.OPTIONAL_UUID);
    private LivingEntity dono;
    /** De quem usou o golpe: é dele o dano. */
    private LivingEntity mestre;
    private int fim = 1, lado = 1, troca, avanca, soco;
    /** O do B aguenta apanhar e bate; o do Z quebra na primeira. */
    private boolean forte, acabou;

    public Clone(EntityType<? extends Clone> t, Level l) { super(t, l); }

    static AttributeSupplier.Builder atributos() {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 20).add(Attributes.STEP_HEIGHT, 1).add(Attributes.MOVEMENT_SPEED, .1);
    }

    static Clone nasce(LivingEntity mestre, LivingEntity copia, int ticks, boolean forte) {
        Clone c = new Clone(SoulsEnd.CLONE.get(), mestre.level());
        c.dono = copia;
        c.mestre = mestre;
        c.fim = ticks;
        c.forte = forte;
        c.entityData.set(QUEM, Optional.of(copia.getUUID()));
        c.getAttribute(Attributes.MAX_HEALTH).setBaseValue(copia.getMaxHealth());
        c.setHealth(copia.getHealth());
        c.absMoveTo(copia.getX(), copia.getY(), copia.getZ(), copia.getYRot(), copia.getXRot());
        c.yBodyRot = c.yBodyRotO = copia.yBodyRot;
        c.yHeadRot = c.yHeadRotO = copia.yHeadRot;
        c.setDeltaMovement(andar(copia));
        c.lado = copia.getRandom().nextBoolean() ? 1 : -1;
        for (EquipmentSlot s : EquipmentSlot.values()) {
            c.setItemSlot(s, copia.getItemBySlot(s).copy());
            c.setDropChance(s, 0);
        }
        c.setCustomName(copia.getName());
        copia.level().addFreshEntity(c);
        return c;
    }
    private static Vec3 andar(LivingEntity e) { return e instanceof ServerPlayer p ? p.getKnownMovement().multiply(1, 0, 1) : e.getDeltaMovement(); }

    @Override protected void defineSynchedData(SynchedEntityData.Builder b) {
        super.defineSynchedData(b);
        b.define(QUEM, Optional.empty());
    }
    @Override public UUID getOwnerUUID() { return entityData.get(QUEM).orElse(null); }
    @Override public LivingEntity getOwner() { return dono != null ? dono : OwnableEntity.super.getOwner(); }
    @Override public boolean removeWhenFarAway(double d) { return false; }
    @Override public boolean shouldBeSaved() { return false; }
    @Override protected boolean shouldDropLoot() { return false; }
    @Override public boolean isPushable() { return true; }

    @Override public boolean hurt(DamageSource s, float q) {
        if (level().isClientSide || acabou) return false;
        if (s.is(DamageTypes.FALL)) return false;
        if (s.getEntity() != null && (s.getEntity() == mestre || Combat.friendly(s.getEntity(), this))) return false;
        boolean pegou = super.hurt(s, q);
        if (pegou && !forte) explode();
        return pegou;
    }
    @Override public void die(DamageSource s) { explode(); }

    private void explode() {
        if (acabou || !(level() instanceof ServerLevel)) return;
        acabou = true;
        Trapaceiro.quebra(mestre, dono, position(), yBodyRot);
        discard();
    }

    @Override public void aiStep() {
        super.aiStep();
        if (level().isClientSide) return;
        if (mestre == null || dono == null || mestre.isRemoved()) {
            discard();
            return;
        }
        if (tickCount >= fim) {
            explode();
            return;
        }
        LivingEntity alvo = Combat.inRadius((ServerLevel) level(), position(), 26, mestre).stream().filter(e -> e != dono && !(e instanceof Clone)).min(Comparator.comparingDouble(this::distanceToSqr)).orElse(null);
        Vec3 v = getDeltaMovement();
        // o primeiro meio segundo é a mesma corrida de quem foi copiado
        if (tickCount < 8 || alvo == null) {
            if (alvo == null && tickCount > 30) v = v.scale(.8);
            else if (v.horizontalDistance() > .02) v = new Vec3(v.x, v.y, v.z).normalize().scale(.21).add(0, v.y, 0);
            setDeltaMovement(v.x, getDeltaMovement().y, v.z);
            return;
        }
        Vec3 ate = alvo.position().subtract(position()).multiply(1, 0, 1);
        double longe = ate.length();
        Vec3 f = longe < .01 ? Vec3.ZERO : ate.scale(1 / longe), l = new Vec3(-f.z, 0, f.x);
        if (--troca <= 0) {
            troca = 9 + random.nextInt(14);
            lado = random.nextInt(4) == 0 ? lado : -lado;
            if (onGround() && random.nextInt(3) == 0 && longe < 12) setDeltaMovement(getDeltaMovement().add(0, .42, 0));
        }
        if (--avanca < -30 - random.nextInt(20)) avanca = 18;
        boolean entra = avanca > 0 || tickCount > fim - 28;
        double quer = entra ? 2.1 : 5.2, frente = Mth.clamp((longe - quer) * .6, -.7, 1);
        Vec3 anda = f.scale(frente).add(l.scale(lado * (longe > 9 ? .35 : .75)));
        if (anda.lengthSqr() > 1) anda = anda.normalize();
        double vel = hurtTime > 0 ? 0 : .25;
        Vec3 d = getDeltaMovement();
        if (vel > 0) setDeltaMovement(Mth.lerp(.45, d.x, anda.x * vel), d.y, Mth.lerp(.45, d.z, anda.z * vel));
        if (horizontalCollision && onGround()) setDeltaMovement(getDeltaMovement().add(0, .42, 0));
        float vira = (float) Math.toDegrees(Math.atan2(-ate.x, ate.z));
        setYRot(Mth.approachDegrees(getYRot(), vira, 22));
        yHeadRot = getYRot();
        yBodyRot = Mth.approachDegrees(yBodyRot, getYRot(), 14);
        setXRot((float) -Math.toDegrees(Math.atan2(alvo.getEyeY() - getEyeY(), Math.max(1, longe))));
        if (--soco <= 0 && longe < 3 && entra) {
            soco = 11 + random.nextInt(5);
            swing(InteractionHand.MAIN_HAND, true);
            if (forte) Regras.fere(mestre, alvo, 7, 6, f, .25, .08);
        }
    }

    /** Quem esse clone finge ser, pro cliente. */
    public UUID quem() { return getOwnerUUID(); }
    @Override public boolean isInvulnerableTo(DamageSource s) { return super.isInvulnerableTo(s) || s.getEntity() instanceof Entity e && e == dono; }
}
