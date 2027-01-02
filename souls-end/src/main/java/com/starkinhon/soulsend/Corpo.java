package com.starkinhon.soulsend;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.joml.Vector3f;

import com.starkinhon.poderes.ModAttachments;
import com.starkinhon.poderes.teatro.jogo.Atos;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;

/**
 * O corpo de quem o Fim matou. Fica no chão mesmo depois de a pessoa renascer, e é ele que o Decreto levanta. Aqui só existe o lugar e como
 * ele caiu (rumo, empurrão, giro e semente): a queda em si é a mesma conta da prévia, feita por quem olha.
 */
public final class Corpo extends Entity {
    private static final EntityDataAccessor<Optional<UUID>> QUEM = SynchedEntityData.defineId(Corpo.class, EntityDataSerializers.OPTIONAL_UUID);
    private static final EntityDataAccessor<String> CARA = SynchedEntityData.defineId(Corpo.class, EntityDataSerializers.STRING), NOME = SynchedEntityData.defineId(Corpo.class, EntityDataSerializers.STRING);
    private static final EntityDataAccessor<Integer> SEMENTE = SynchedEntityData.defineId(Corpo.class, EntityDataSerializers.INT);
    /** A cena que ainda mostra o corpo (ele aparece quando ela solta, do jeito que ela deixou), ou -1. */
    private static final EntityDataAccessor<Integer> CENA = SynchedEntityData.defineId(Corpo.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Long> APARECE = SynchedEntityData.defineId(Corpo.class, EntityDataSerializers.LONG);
    private static final EntityDataAccessor<Long> CAIU = SynchedEntityData.defineId(Corpo.class, EntityDataSerializers.LONG);
    private static final EntityDataAccessor<Float> RUMO = SynchedEntityData.defineId(Corpo.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Vector3f> EMPURRAO = SynchedEntityData.defineId(Corpo.class, EntityDataSerializers.VECTOR3), GIRO = SynchedEntityData.defineId(Corpo.class, EntityDataSerializers.VECTOR3);
    /** Dez minutos no chão; e no máximo tantos no mesmo mundo, os mais velhos somem primeiro. */
    private static final int DURA = 12000, CABEM = 14;
    /** O Decreto já chamou este. */
    boolean chamado;

    public Corpo(EntityType<? extends Corpo> t, Level l) { super(t, l); }

    /** espera = ticks até ele aparecer, já deitado (enquanto essa cena ainda mostra o corpo). */
    static Corpo cai(ServerLevel m, UUID quem, String nome, String cara, Vec3 onde, float yRot, Vec3 empurrao, int espera, int cena) {
        Corpo c = new Corpo(SoulsEnd.CORPO.get(), m);
        RandomSource r = m.random;
        c.setPos(onde);
        c.entityData.set(QUEM, Optional.ofNullable(quem));
        c.entityData.set(NOME, nome);
        c.entityData.set(CARA, cara);
        c.entityData.set(SEMENTE, 1 + r.nextInt(9999));
        c.entityData.set(CENA, cena);
        c.entityData.set(APARECE, m.getGameTime() + espera);
        c.entityData.set(CAIU, m.getGameTime() + espera - (espera > 0 ? 140 : 0));
        c.entityData.set(RUMO, (float) Math.toRadians(-yRot));
        c.entityData.set(EMPURRAO, empurrao.toVector3f());
        c.entityData.set(GIRO, new Vector3f(r.nextFloat() * 14 - 7, r.nextFloat() * 10 - 5, r.nextFloat() * 12 - 6));
        m.addFreshEntity(c);
        List<? extends Corpo> l = m.getEntities(SoulsEnd.CORPO.get(), e -> !e.chamado);
        if (l.size() > CABEM) l.stream().min(Comparator.comparingLong(Corpo::caiu)).ifPresent(Entity::discard);
        return c;
    }
    /** Cai de novo, em outro lugar. */
    void outroLugar(Vec3 onde, float yRot, Vec3 empurrao) {
        cai((ServerLevel) level(), quem(), nome(), cara(), onde, yRot, empurrao, 0, -1);
        discard();
    }
    /** Quem morre pelo Fim, por qualquer golpe dele, deixa o corpo. */
    static void morreu(LivingDeathEvent e) {
        if (!Personagens.gente(e.getEntity()) || !(e.getSource().getEntity() instanceof LivingEntity c) || c == e.getEntity() || !Estoque.ehFim(c)) return;
        LivingEntity v = e.getEntity();
        // uma cena ainda está mostrando esse corpo
        Atos.Ato a = Atos.vivos().stream().filter(q -> q.alvo == v && q.cena.pares().getOrDefault("preso1", -1.) > q.agora()).findFirst().orElse(null);
        double ate = a == null ? 0 : a.cena.pares().get("preso1");
        int espera = a == null ? 0 : (int) Math.ceil((ate - a.agora()) * 20);
        Vec3 onde = a == null ? null : a.lugarAlvo(ate - .05);
        Vec3 d = v.position().subtract(c.position()).multiply(1, 0, 1).normalize();
        // o que ele estava voando, mais um tranco pra longe do Fim; se foi solto por uma cena, só despenca
        Vec3 anda = v.getDeltaMovement().scale(10), empurra = espera > 0 ? d.scale(.6).add(0, .6, 0) : d.scale(3.4).add(limita(anda.x), 3.2, limita(anda.z));
        cai((ServerLevel) v.level(), v.getUUID(), v.getName().getString(), Mini.sem(v.getData(ModAttachments.POWER).power), onde == null ? v.position() : onde, v.yBodyRot, empurra, espera, a == null ? -1 : a.cena.id());
    }
    private static double limita(double x) { return Math.max(-5, Math.min(5, x)); }
    static List<Corpo> perto(ServerLevel m, Vec3 o, double r) {
        return m.getEntitiesOfClass(Corpo.class, AABB.ofSize(o, r * 2, 16, r * 2), c -> !c.chamado && c.falta() <= 0 && c.idade(0) > 40 && Math.hypot(c.getX() - o.x, c.getZ() - o.z) <= r).stream().sorted(Comparator.comparingDouble(c -> c.distanceToSqr(o))).toList();
    }

    @Override protected void defineSynchedData(SynchedEntityData.Builder b) {
        b.define(QUEM, Optional.empty()).define(CARA, "").define(NOME, "").define(SEMENTE, 1).define(CAIU, 0L).define(CENA, -1).define(APARECE, 0L).define(RUMO, 0f).define(EMPURRAO, new Vector3f()).define(GIRO, new Vector3f());
    }
    @Override protected void readAdditionalSaveData(CompoundTag t) {}
    @Override protected void addAdditionalSaveData(CompoundTag t) {}
    @Override public boolean hurt(DamageSource s, float q) { return false; }
    @Override public boolean isPickable() { return false; }
    @Override public boolean canBeCollidedWith() { return false; }
    @Override public boolean isPushedByFluid() { return false; }
    @Override protected MovementEmission getMovementEmission() { return MovementEmission.NONE; }
    @Override public AABB getBoundingBoxForCulling() { return getBoundingBox().inflate(4); }
    @Override public void tick() {
        super.tick();
        // se o chão some, ele desce junto
        if (!onGround()) setDeltaMovement(0, Math.max(-1.5, getDeltaMovement().y - .06), 0);
        else setDeltaMovement(0, -.06, 0);
        move(MoverType.SELF, getDeltaMovement());
        if (!level().isClientSide && (idade(0) > DURA && !chamado || getY() < level().getMinBuildHeight() - 20)) discard();
    }

    /** Ticks desde que começou a cair. */
    public double idade(float parcial) { return level().getGameTime() - caiu() + parcial; }
    /** Ticks até aparecer; enquanto é positivo, quem desenha o corpo é a cena. */
    public long falta() { return entityData.get(APARECE) - level().getGameTime(); }
    public int cena() { return entityData.get(CENA); }
    private long caiu() { return entityData.get(CAIU); }
    public UUID quem() { return entityData.get(QUEM).orElse(null); }
    public String cara() { return entityData.get(CARA); }
    public String nome() { return entityData.get(NOME); }
    public int semente() { return entityData.get(SEMENTE); }
    public double rumo() { return entityData.get(RUMO); }
    public Vector3f empurrao() { return entityData.get(EMPURRAO); }
    public Vector3f giro() { return entityData.get(GIRO); }
}
