package com.starkinhon.soulsend;

import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.function.DoubleConsumer;

import com.starkinhon.poderes.combat.Combat;
import com.starkinhon.poderes.combat.Stun;
import com.starkinhon.poderes.teatro.jogo.Atos;
import com.starkinhon.poderes.teatro.jogo.Atos.Ato;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

/** O que os golpes dos seis têm em comum: mirar, machucar, e os estados que duram mais que um golpe. */
final class Regras {
    private Regras() {}

    /** Sem alvo: o golpe é montado com ele longe demais pra aparecer. */
    static final double NINGUEM = 220;

    /** Quem está na mira até essa distância; com uma folga de 1,4 bloco, ganha o mais perto do meio dela. */
    static LivingEntity mira(LivingEntity c, double alcance) {
        LivingEntity certo = Combat.raycastTarget(c, alcance);
        if (certo != null) return certo;
        Vec3 olho = c.getEyePosition(), d = c.getLookAngle(), fim = olho.add(d.scale(alcance));
        // a mira que bate no chão logo antes do alvo também vale; parede no meio, não
        return Combat.alongLine((ServerLevel) c.level(), olho, fim, 1.4, c).stream().filter(c::hasLineOfSight).min(Comparator.comparingDouble(e -> {
            Vec3 v = Combat.center(e).subtract(olho);
            return v.cross(d).lengthSqr();
        })).orElse(null);
    }
    static double longe(LivingEntity c, LivingEntity a) { return Math.hypot(a.getX() - c.getX(), a.getZ() - c.getZ()); }
    static double longe(LivingEntity c, Vec3 a) { return Math.hypot(a.x - c.getX(), a.z - c.getZ()); }

    /** Um golpe virado pro alvo, com a distância dele. */
    static Atos.Pedido contra(LivingEntity c, String quem, String golpe, LivingEntity a, double min) {
        Atos.Pedido p = Atos.pede(c, quem, golpe).par("alvo", a == null ? NINGUEM : Math.max(min, longe(c, a)));
        if (a != null) p.alvo(a).pra(a.position());
        return p;
    }

    /** dir null = pra longe de quem bateu. */
    static boolean fere(LivingEntity c, LivingEntity v, double dano, int atordoa, Vec3 dir, double forca, double sobe) {
        if (!Combat.isTarget(v, c)) return false;
        v.invulnerableTime = 0;
        segurou = false;
        boolean pegou = Combat.hurt(c, v, (float) dano);
        // a guarda de um dos seis segura o golpe inteiro: nem dano, nem tranco
        if (segurou) return false;
        if (atordoa > 0) Stun.apply(v, atordoa);
        if (forca > 0 || sobe > 0) {
            if (dir == null) Combat.pushFrom(v, c.position(), forca, sobe);
            else Combat.push(v, dir, forca, sobe);
        }
        return pegou;
    }
    /** O dano de dentro de uma cena dos dois, em que ninguém de fora encosta. */
    static void golpeia(LivingEntity c, LivingEntity v, double dano) {
        if (v == null || !v.isAlive()) return;
        v.invulnerableTime = 0;
        Combat.hurt(c, v, (float) dano);
    }
    /** Um lugar do mundo no espaço de um golpe que sai de o, virado pra giro. */
    static Vec3 local(Vec3 o, double giro, Vec3 p) {
        double co = Math.cos(Math.toRadians(giro)), se = -Math.sin(Math.toRadians(giro)), x = p.x - o.x, z = p.z - o.z;
        return new Vec3(x * co - z * se, p.y - o.y, x * se + z * co);
    }
    static float giro(Vec3 de, Vec3 pra) { return (float) Math.toDegrees(Math.atan2(de.x - pra.x, pra.z - de.z)); }

    static double suave(double x) { x = Math.max(0, Math.min(1, x)); return x * x * (3 - 2 * x); }
    static double lento(double x) { x = Math.max(0, Math.min(1, x)); return x * x * x * (x * (x * 6 - 15) + 10); }
    static double mistura(double a, double b, double u) { return a + (b - a) * u; }
    /** Quanto o dano de um golpe cresce com o tier dele. */
    static double forca(LivingEntity c) { return Math.max(.001, com.starkinhon.poderes.power.Tiers.damageMultiplier(c) * Combat.strength(c)); }

    // ---------- guardas ----------

    /** Recebe quem bateu, quanto ia doer e se é coisa jogada; true = segurou o golpe (o que ainda passa, ela mesma cobra). */
    interface Guarda { boolean segura(LivingEntity quem, double dano, net.minecraft.world.entity.Entity tiro); }
    private static final Map<UUID, Guarda> GUARDAS = new HashMap<>();
    private static boolean segurou;
    static Runnable guarda(LivingEntity e, Guarda g) {
        GUARDAS.put(e.getUUID(), g);
        return () -> GUARDAS.remove(e.getUUID(), g);
    }
    static void dano(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent e) {
        // fora do mundo o jogo tira 4 de vida por vez: com a vida dos tiers era mais de um minuto caindo no vazio
        if (e.getSource().is(net.minecraft.world.damagesource.DamageTypes.FELL_OUT_OF_WORLD) && e.getEntity() instanceof net.minecraft.server.level.ServerPlayer) e.setAmount(Math.max(e.getAmount(), e.getEntity().getMaxHealth() * .2f));
        if (e.getSource().getEntity() instanceof LivingEntity q && q != e.getEntity()) {
            Recusa.briga(q);
            Recusa.briga(e.getEntity());
            if (Barreira.barra(q, e.getEntity(), e.getAmount(), e.getSource().getDirectEntity() == q ? null : e.getSource().getDirectEntity())) {
                e.setCanceled(true);
                segurou = true;
                return;
            }
            Dama.atacou(q, e);
        }
        Guarda g = GUARDAS.get(e.getEntity().getUUID());
        if (g == null || !(e.getSource().getEntity() instanceof LivingEntity q) || q == e.getEntity()) return;
        if (g.segura(q, e.getAmount(), e.getSource().getDirectEntity() == q ? null : e.getSource().getDirectEntity())) {
            e.setCanceled(true);
            segurou = true;
        }
    }
    static boolean naFrente(LivingEntity e, Vec3 p, double minimo) {
        Vec3 d = new Vec3(p.x - e.getX(), 0, p.z - e.getZ());
        return d.lengthSqr() < .01 || d.normalize().dot(Combat.flatLook(e)) > minimo;
    }

    static void lento(LivingEntity v, int ticks, int nivel) { v.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, ticks, nivel, false, false)); }

    /** O alvo ainda está a essa distância do lugar onde o golpe o espera (no chão, sem contar a altura até 3), e pode ser pego: quem acabou de escapar não é agarrado. */
    static boolean perto(Ato a, Vec3 onde, double folga) {
        if (a.alvo == null || !a.alvo.isAlive() || !Combat.isTarget(a.alvo, a.dono) || com.starkinhon.poderes.combat.Intangible.untouchableBy(a.alvo, a.dono)) return false;
        Vec3 d = a.alvo.position().subtract(onde);
        return Math.hypot(d.x, d.z) <= folga && Math.abs(d.y) < 3.5;
    }

    /** Uma onda redonda: em cada tick, cada um que ela alcança pela primeira vez. raio(t) = até onde ela foi. */
    static void onda(Ato a, double de, double ate, java.util.function.DoubleUnaryOperator raio, java.util.function.Supplier<Vec3> centro, double alto, java.util.function.Consumer<LivingEntity> faz) {
        Set<UUID> ja = new HashSet<>();
        DoubleConsumer f = t -> {
            Vec3 c = centro.get();
            double r = raio.applyAsDouble(t);
            for (LivingEntity v : Combat.inRadius(a.mundo, c, r + 1, a.dono)) if (Math.abs(v.getY() - c.y) < alto && Math.hypot(v.getX() - c.x, v.getZ() - c.z) <= r + .5 && ja.add(v.getUUID())) faz.accept(v);
        };
        a.entre(de, ate, f);
    }
    static List<LivingEntity> roda(Ato a, Vec3 c, double r) { return Combat.inRadius(a.mundo, c, r, a.dono); }

    // ---------- estados ----------

    private record Chave(UUID quem, String qual) {}
    private static final Map<Chave, Long> ATE = new HashMap<>();
    static void liga(LivingEntity e, String qual, int ticks) { ATE.put(new Chave(e.getUUID(), qual), e.level().getServer().overworld().getGameTime() + ticks); }
    static void desliga(LivingEntity e, String qual) { ATE.remove(new Chave(e.getUUID(), qual)); }
    static boolean tem(LivingEntity e, String qual) {
        Long t = ATE.get(new Chave(e.getUUID(), qual));
        return t != null && t > e.level().getServer().overworld().getGameTime();
    }
    private static final Map<Chave, Long> ULTIMO = new HashMap<>();
    /** Uma coisa que o jogador repete na mão: no máximo uma vez por tick. */
    static void limita(LivingEntity e, String qual, Runnable faz) {
        long agora = e.level().getGameTime();
        Long antes = ULTIMO.put(new Chave(e.getUUID(), qual), agora);
        if (antes == null || antes != agora) faz.run();
    }
    static void limpa() { ATE.clear(); GUARDAS.clear(); Barreira.VIVAS.clear(); Dama.limpa(); Fim.limpa(); Recusa.limpa(); }
    static void morreu(LivingEntity e) { ATE.keySet().removeIf(k -> k.quem.equals(e.getUUID())); }
}
