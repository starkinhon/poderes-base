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
        Vec3 olho = c.getEyePosition(), fim = Combat.raycastPoint(c, alcance), d = c.getLookAngle();
        return Combat.alongLine((ServerLevel) c.level(), olho, fim, 1.4, c).stream().min(Comparator.comparingDouble(e -> {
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
        boolean pegou = Combat.hurt(c, v, (float) dano);
        if (atordoa > 0) Stun.apply(v, atordoa);
        if (forca > 0 || sobe > 0) {
            if (dir == null) Combat.pushFrom(v, c.position(), forca, sobe);
            else Combat.push(v, dir, forca, sobe);
        }
        return pegou;
    }
    static void lento(LivingEntity v, int ticks, int nivel) { v.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, ticks, nivel, false, false)); }

    /** O alvo ainda está a essa distância do lugar onde o golpe o espera (no chão, sem contar a altura até 3). */
    static boolean perto(Ato a, Vec3 onde, double folga) {
        if (a.alvo == null || !a.alvo.isAlive() || !Combat.isTarget(a.alvo, a.dono)) return false;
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
    static void limpa() { ATE.clear(); }
    static void morreu(LivingEntity e) { ATE.keySet().removeIf(k -> k.quem.equals(e.getUUID())); }
}
