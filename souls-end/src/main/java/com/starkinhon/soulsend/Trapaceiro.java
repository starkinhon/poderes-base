package com.starkinhon.soulsend;

import static com.starkinhon.soulsend.Regras.*;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import com.starkinhon.poderes.ModAttachments;
import com.starkinhon.poderes.combat.Combat;
import com.starkinhon.poderes.combat.Intangible;
import com.starkinhon.poderes.combat.Stamina;
import com.starkinhon.poderes.combat.Stun;
import com.starkinhon.poderes.combat.UltPrep;
import com.starkinhon.poderes.power.Ability;
import com.starkinhon.poderes.power.Power;
import com.starkinhon.poderes.teatro.jogo.Atos;
import com.starkinhon.poderes.teatro.jogo.Atos.Ato;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.phys.Vec3;

/** Trapaceiro: o clone que explode, as adagas, a volta no tempo, os fios que drenam e curam, e o time inteiro em dobro. */
final class Trapaceiro {
    private Trapaceiro() {}

    static Power poder() {
        return new Power("trapaceiro", 0x2F8F5B, 1, List.of(
                new Ability(200, 0, Trapaceiro::z), new Ability(130, 0, Trapaceiro::leque), new Ability(300, 0, Trapaceiro::c).asBeatenCounter(), new Ability(6000, 0, Trapaceiro::v),
                new Ability(900, 0, Trapaceiro::b)),
                List.of(new Ability(150, 0, Trapaceiro::x), new Ability(150, 0, Trapaceiro::x)));
    }

    // ---------- Z e B: os clones ----------

    private static boolean z(LivingEntity c, ServerLevel m) {
        divide(c, c, 60, false);
        return true;
    }
    /** Pra quem é do time racha um espelho; pro inimigo não acontece nada. */
    private static void divide(LivingEntity mestre, LivingEntity quem, int ticks, boolean forte) {
        Atos.pede(quem, "tra", "z").parte(.3, 0, 4.1).par("palco", 0).par("alvo", NINGUEM).trecho(.84, 1.5).solta(.001).so(p -> p == quem || p == mestre || Grupo.juntos(p, mestre)).comeca();
        Clone.nasce(mestre, quem, ticks, forte);
        Ocultos.some(quem, ticks + (forte ? 24 : 19));
    }
    /** O espelho quebra: nuvem verde em quem está perto, e os cacos voltam pro de verdade. */
    static void quebra(LivingEntity mestre, LivingEntity real, Vec3 onde, float giro) {
        ServerLevel m = (ServerLevel) mestre.level();
        Vec3 vai = real.position();
        if (real instanceof ServerPlayer p) vai = vai.add(p.getKnownMovement().multiply(1, 0, 1).scale(8));
        Vec3 l = local(onde, giro, vai);
        if (l.length() > 60) l = l.normalize().scale(60);
        Ato a = Atos.pede(mestre, "tra", "z").origem(onde).parte(2.5, 0, 10).giro(giro).par("palco", 0).par("dx", 2.5 + l.x).par("dy", l.y).par("dz", 10 + l.z).trecho(2.95, 6.2).solta(.001).comeca();
        Regras.liga(real, "voltando", 19);
        a.em(3.12, () -> {
            for (LivingEntity v : roda(a, onde.add(0, .9, 0), 5)) if (v != real && !(v instanceof Clone)) {
                fere(mestre, v, 56, 30, v.position().subtract(onde), .9, .35);
                v.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 45, 0, false, false));
                v.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 90, 0, false, false));
                if (v instanceof Mob b) b.setTarget(null);
            }
        });
        a.em(3.88, () -> Ocultos.volta(real));
    }
    private static boolean b(LivingEntity c, ServerLevel m) {
        List<LivingEntity> time = new ArrayList<>();
        time.add(c);
        if (c instanceof ServerPlayer p) for (ServerPlayer q : Grupo.outros(p)) if (q.level() == m && q.isAlive() && q.distanceToSqr(c) < 64 * 64) time.add(q);
        // explodem um atrás do outro, com os intervalos da prévia
        int[] espera = {0, 3, 5, 7, 10};
        for (int i = 0; i < time.size(); i++) divide(c, time.get(i), 400 + espera[i % 5], true);
        // o Fim não tem time: as cinco cópias são todas dele, abertas em volta
        if (Estoque.ehFim(c)) for (int i = 1; i < 5; i++) {
            double a = Math.toRadians(c.getYRot() + 72 * i), r = 2.2;
            Vec3 onde = c.position().add(-Math.sin(a) * r, 0, Math.cos(a) * r);
            onde = new Vec3(onde.x, Fim.chao(m, onde), onde.z);
            Atos.pede(c, "tra", "z").origem(onde).parte(.3, 0, 4.1).par("palco", 0).par("alvo", NINGUEM).trecho(.84, 1.5).solta(.001).so(p -> p == c || p instanceof ServerPlayer q && Grupo.juntos(q, c)).comeca();
            Clone.nasce(c, c, 400 + espera[i], true).moveTo(onde.x, onde.y, onde.z, c.getYRot(), 0);
        }
        return true;
    }

    // ---------- X: as adagas ----------

    private static boolean leque(LivingEntity c, ServerLevel m) {
        LivingEntity alvo = mira(c, 16);
        double d = alvo == null ? 12 : Math.max(3, longe(c, alvo));
        Atos.Pedido p = Atos.pede(c, "tra", "x").par("alvo", d).par("leque", alvo == null ? 1 : Math.max(.45, Math.min(1.2, d / 12))).trecho(0, 1.85).certo(.92).solta(1.35);
        if (alvo != null) p.pra(alvo.position());
        Ato a = p.comeca();
        double k = alvo == null ? 1 : Math.max(.45, Math.min(1.2, d / 12));
        double[][] ate = {{-7.4 * k, 9.2 * k}, {-3.9 * k, 11.6 * k}, {0, d}, {3.9 * k, 11.6 * k}, {7.4 * k, 9.2 * k}};
        double[] sai = {1.02, .982, .944, 1.006, 1.068};
        for (int i = 0; i < 5; i++) {
            Vec3 fim = a.ponto(ate[i][0], 1.25, ate[i][1]), de = a.ponto(0, 1.25, .5);
            a.em(sai[i] + .3, () -> Combat.alongLine(m, de, fim, 1.1, c).stream().min(Comparator.comparingDouble(e -> e.distanceToSqr(c))).ifPresent(v -> adaga(c, v, v == alvo ? 34 : 26)));
        }
        return true;
    }
    private static boolean costas(LivingEntity c, LivingEntity v) { return !naFrente(v, c.position(), -.25); }
    private static void adaga(LivingEntity c, LivingEntity v, double dano) { fere(c, v, costas(c, v) ? dano * 2 : dano, 12, null, .35, .08); }

    /** As cinco num ponto só. Nas costas é o Crítico Furtivo, com o X. */
    private static boolean x(LivingEntity c, ServerLevel m) {
        LivingEntity alvo = mira(c, 20);
        if (alvo == null) return false;
        double d = Math.max(3.2, longe(c, alvo));
        boolean nasCostas = costas(c, alvo);
        Ato a = Atos.pede(c, "tra", "x").alvo(alvo).pra(alvo.position()).par("alvo", d - 1.5).trecho(2.62, nasCostas ? 6.6 : 3.84).preso(nasCostas ? 3.86 : 99, nasCostas ? 4.7 : 99).certo(3.28).solta(3.8).comeca();
        for (int i = 0; i < 5; i++) a.em(3.58 + i * .035, () -> { if (perto(a, a.ponto(0, 0, d), 3.5)) fere(c, alvo, 11, 14, null, 0, 0); });
        if (nasCostas) a.em(3.84, () -> {
            if (!perto(a, a.ponto(0, 0, d), 3.5)) {
                a.corta();
                return;
            }
            a.em(3.89, () -> Combat.hurtPiercing(c, alvo, 60));
            Stun.apply(alvo, 30);
        });
        return true;
    }

    // ---------- C: a volta ----------

    private record Lugar(Vec3 onde, float vida, int tick) {}
    private static final Map<UUID, ArrayDeque<Lugar>> RASTRO = new HashMap<>();
    static void anota(ServerPlayer p) {
        if (!p.getData(ModAttachments.POWER).power.endsWith("trapaceiro") || !p.isAlive()) {
            if (!RASTRO.isEmpty()) RASTRO.remove(p.getUUID());
            return;
        }
        ArrayDeque<Lugar> d = RASTRO.computeIfAbsent(p.getUUID(), k -> new ArrayDeque<>());
        // teleporte comprido ou outra dimensão: o rastro velho não serve mais
        if (!d.isEmpty() && d.peekLast().onde.distanceToSqr(p.position()) > 40 * 40) d.clear();
        d.addLast(new Lugar(p.position(), p.getHealth(), p.tickCount));
        while (d.size() > 61) d.removeFirst();
    }
    static void esquece() { RASTRO.clear(); }

    private static boolean c(LivingEntity c, ServerLevel m) {
        ArrayDeque<Lugar> d = RASTRO.get(c.getUUID());
        if (d == null || d.size() < 8) return false;
        List<Lugar> l = List.copyOf(d);
        Vec3 o = l.get(0).onde;
        float giro = c.getYRot(), perdeu = Math.max(0, l.get(0).vida - c.getHealth());
        Atos.Pedido p = Atos.pede(c, "tra", "c").origem(o).giro(giro).par("real", 1).par("soca", 1e6).trecho(3.4, 7.2).solta(4.75);
        for (int i = 0; i < 15; i++) {
            double k = i / 14. * (l.size() - 1);
            int a = (int) Math.min(l.size() - 2, Math.floor(k));
            Vec3 q = local(o, giro, l.get(a).onde.lerp(l.get(a + 1).onde, k - a));
            p.par("x" + i, q.x).par("y" + i, q.y).par("z" + i, q.z);
        }
        Ato a = p.comeca();
        Runnable larga = Intangible.shield(c, 30);
        a.em(4.34, () -> {
            larga.run();
            c.fallDistance = 0;
            d.clear();
            if (perdeu > 0) c.heal(perdeu * .5f);
        });
        a.seCortar(larga);
        return true;
    }

    // ---------- V: os fios ----------

    private static boolean v(LivingEntity c, ServerLevel m) {
        List<LivingEntity> ini = Combat.inRadius(m, c.position().add(0, 1, 0), 12, c).stream().filter(e -> !(e instanceof Clone)).sorted(Comparator.comparingDouble(e -> e.distanceToSqr(c))).limit(6).toList();
        List<LivingEntity> time = new ArrayList<>();
        if (c instanceof ServerPlayer p) for (ServerPlayer q : Grupo.outros(p)) if (q.level() == m && q.isAlive() && q.distanceToSqr(c) < 28 * 28 && time.size() < 4) time.add(q);
        // quem o Decreto levantou também é time do Fim
        if (Estoque.ehFim(c)) for (Clone q : m.getEntitiesOfClass(Clone.class, c.getBoundingBox().inflate(25), k -> k.morto() && k.isAlive() && k.mestre() == c)) if (time.size() < 4) time.add(q);
        if (ini.isEmpty() && time.isEmpty()) return false;
        UltPrep.begin(c);
        float giro = ini.isEmpty() ? c.getYRot() : giro(c.position(), ini.get(0).position());
        Atos.Pedido p = Atos.pede(c, "tra", "v").giro(giro).par("placa", 0).par("n", Math.max(1, ini.size())).par("na", time.size()).certo(2).solta(8);
        if (ini.isEmpty()) p.par("x0", 0).par("z0", .6);
        Vec3[] li = new Vec3[ini.size()];
        for (int i = 0; i < li.length; i++) {
            li[i] = local(c.position(), giro, ini.get(i).position());
            p.par("x" + i, li[i].x).par("z" + i, li[i].z);
        }
        for (int i = 0; i < time.size(); i++) {
            Vec3 l = local(c.position(), giro, time.get(i).position());
            p.par("a" + i, l.x).par("c" + i, l.z);
        }
        Ato a = p.comeca();
        a.em(2, () -> UltPrep.done(c)).seCortar(() -> UltPrep.done(c));
        Set<LivingEntity> presos = new HashSet<>();
        for (int k = 0; k < li.length; k++) {
            int i = k;
            LivingEntity v = ini.get(i);
            a.em(2.56, () -> {
                if (!Combat.isTarget(v, c) || v.position().distanceToSqr(a.ponto(li[i].x, li[i].y, li[i].z)) > 9) return;
                presos.add(v);
                Stun.apply(v, 84, true);
                a.leva(v, 2.58, 6.62, t -> new Vec3(li[i].x, li[i].y + .3 * suave((t - 2.58) / .3), li[i].z));
            });
        }
        a.entre(2.65, 6.6, t -> {
            if (a.tick() % 10 != 0) return;
            for (LivingEntity v : presos) {
                golpeia(c, v, 13);
                Stamina.drain(v, 3);
            }
            // metade do que drena volta pro time: +45% da vida em 4 segundos
            for (LivingEntity q : time) if (q.isAlive() && q.distanceToSqr(c) < 34 * 34) q.heal(q.getMaxHealth() * .45f / 8);
            c.heal(c.getMaxHealth() * .2f / 8);
        });
        a.em(6.64, () -> { for (LivingEntity v : presos) lento(v, 50, 2); });
        return true;
    }
}
