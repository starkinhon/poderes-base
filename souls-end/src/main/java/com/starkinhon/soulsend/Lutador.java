package com.starkinhon.soulsend;

import com.starkinhon.poderes.ModAttachments;
import com.starkinhon.poderes.combat.Combat;
import com.starkinhon.poderes.combat.Defense;
import com.starkinhon.poderes.combat.FightsLikePlayer;
import com.starkinhon.poderes.combat.Tasks;
import com.starkinhon.poderes.movement.Movement;
import com.starkinhon.poderes.power.PowerData;
import com.starkinhon.poderes.power.PowerLogic;
import com.starkinhon.poderes.power.Tiers;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;

/**
 * Um dos seis lutando sozinho, com as mesmas regras de um jogador: mesma vida por tier, mesmas recargas, mesma carga da ult, mesmos golpes.
 * Aqui fica o corpo; quem decide é a {@link Cabeca}.
 */
public final class Lutador extends PathfinderMob implements Enemy, FightsLikePlayer {
    /** Se ele está jogando em equipe, pro cliente saber quem é aliado. */
    private static final EntityDataAccessor<Boolean> EQUIPE = SynchedEntityData.defineId(Lutador.class, EntityDataSerializers.BOOLEAN);
    private static final float DANO_DA_ULT = .4f * 2, ULT_POR_GOLPE = 15, ULT_DE_CHEFE = 400;

    private final String personagem;
    private Cabeca cabeca;
    /** Até esse tick ele só fica parado: a contagem do começo da luta. */
    int espera;
    private boolean vestido;
    private int vidas;

    public Lutador(EntityType<? extends Lutador> t, Level l, String personagem) {
        super(t, l);
        this.personagem = personagem;
        xpReward = 0;
        setPersistenceRequired();
        if (!l.isClientSide) {
            getData(ModAttachments.POWER).power = personagem;
            cabeca = new Cabeca(this);
        }
    }
    static AttributeSupplier.Builder atributos() {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 20).add(Attributes.STEP_HEIGHT, 1).add(Attributes.MOVEMENT_SPEED, .1).add(Attributes.ATTACK_DAMAGE, 1).add(Attributes.FOLLOW_RANGE, 64);
    }

    public String personagem() { return personagem; }
    public boolean equipe() { return entityData.get(EQUIPE); }
    Cabeca cabeca() { return cabeca; }
    public String humor() { return cabeca.humor.qual.name().toLowerCase(java.util.Locale.ROOT); }
    /** Quantos gestos e falas ele já fez, pros testes. */
    public String voz() { return cabeca.voz.gestos + " gestos, " + cabeca.voz.falas + " falas"; }
    /** O que ele está pensando agora, pros testes. */
    public String cabecaDiz() { return cabeca.diz(); }
    PowerData dados() { return getData(ModAttachments.POWER); }
    /** O modo chefe dele: 0 ou 1 = não é. */
    void chefe(int v) {
        vidas = v;
        if (vestido) Chefe.liga(this, v > 1 ? v : 0);
    }

    @Override protected void defineSynchedData(SynchedEntityData.Builder b) {
        super.defineSynchedData(b);
        b.define(EQUIPE, false);
    }
    @Override public void addAdditionalSaveData(CompoundTag t) {
        super.addAdditionalSaveData(t);
        t.putInt("tier", dados().tier);
        t.putInt("vidas", vidas);
        t.putFloat("parte", getHealth() / getMaxHealth());
    }
    @Override public void readAdditionalSaveData(CompoundTag t) {
        super.readAdditionalSaveData(t);
        PowerData d = dados();
        d.power = personagem;
        if (t.contains("tier")) d.tier = Tiers.clamp(t.getInt("tier"));
        vidas = t.getInt("vidas");
        if (t.contains("parte")) parte = t.getFloat("parte");
    }
    private float parte = 1;

    private void veste() {
        vestido = true;
        // a arma dele é só um item na mão: não cai, e ninguém cobra de volta
        if (getMainHandItem().isEmpty()) {
            if (personagem.equals("vanguarda")) setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Arma.ESCUDO.get()));
            if (personagem.equals("clarao")) setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Arma.MACHADO.get()));
            setDropChance(EquipmentSlot.MAINHAND, 0);
        }
        Tiers.apply(this);
        if (vidas > 1) Chefe.liga(this, vidas);
        setHealth(Math.max(1, getMaxHealth() * parte));
    }

    @Override public void tick() {
        if (!level().isClientSide && !vestido) veste();
        super.tick();
        if (level().isClientSide) return;
        entityData.set(EQUIPE, Time.equipe());
        // as contas de um jogador: recargas, ult, guarda, tier
        Tasks.as(this, () -> {
            PowerLogic.tick(this);
            Movement.tick(this);
            Defense.tick(this);
        });
        if (tickCount % 20 == 0) Tiers.apply(this);
        Trapaceiro.anota(this);
        if (isAlive() && espera > 0 && tickCount <= espera) cabeca.voz.contagem(tickCount);
        if (isAlive() && tickCount > espera) Tasks.as(this, cabeca::pensa);
    }
    @Override public void remove(RemovalReason r) {
        super.remove(r);
        if (!level().isClientSide && r.shouldDestroy()) {
            Chefe.esquece(this);
            Defense.forget(this);
        }
    }

    /** Bater enche a ult dele como enche a de um jogador. */
    static void bateu(LivingDamageEvent.Post e) {
        if (!(e.getSource().getEntity() instanceof LivingEntity q) || q == e.getEntity()) return;
        if (q instanceof Lutador l) {
            PowerData d = l.dados();
            d.ult = Math.min(PowerData.MAX_ULT, d.ult + Math.min(ULT_POR_GOLPE, e.getNewDamage() / Tiers.damageMultiplier(l) * DANO_DA_ULT));
            l.cabeca.humor.acertou(e.getEntity());
        }
        if (e.getEntity() instanceof Lutador v) {
            v.cabeca.apanhou(q, e.getNewDamage());
            // um chefe apanha de cinco e quase não consegue juntar a ult batendo: a dele enche com a vida que ele perde
            if (Chefe.vidas(v) > 1) v.dados().ult = Math.min(PowerData.MAX_ULT, v.dados().ult + e.getNewDamage() / v.getMaxHealth() * ULT_DE_CHEFE);
        }
    }

    /** Alguém morreu: quem jogava com ele sente. */
    static void caiu(net.neoforged.neoforge.event.entity.living.LivingDeathEvent e) {
        if (!(e.getEntity().level() instanceof net.minecraft.server.level.ServerLevel m) || !Personagens.gente(e.getEntity())) return;
        LivingEntity por = e.getSource().getEntity() instanceof LivingEntity q ? q : null;
        if (por instanceof Lutador l && l != e.getEntity()) l.cabeca.voz.derrubou();
        if (!Time.equipe()) return;
        for (Lutador l : Time.lutadores(m)) if (l != e.getEntity() && Time.juntos(l, e.getEntity())) {
            l.cabeca.humor.aliadoCaiu(por);
            l.cabeca.voz.aliadoCaiu();
        }
    }

    @Override public boolean hurt(DamageSource s, float q) { return !(s.getEntity() != null && Combat.friendly(s.getEntity(), this)) && super.hurt(s, q); }
    @Override public boolean causeFallDamage(float a, float b, DamageSource s) { return false; }
    @Override public boolean removeWhenFarAway(double d) { return false; }
    @Override protected boolean shouldDropLoot() { return false; }
    @Override public boolean canBeLeashed() { return false; }
    @Override public boolean isPushable() { return isAlive(); }
    @Override protected SoundEvent getHurtSound(DamageSource s) { return SoundEvents.PLAYER_HURT; }
    @Override protected SoundEvent getDeathSound() { return SoundEvents.PLAYER_DEATH; }
}
