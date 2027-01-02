package com.starkinhon.soulsend;

import static com.starkinhon.soulsend.Regras.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.starkinhon.poderes.ModAttachments;
import com.starkinhon.poderes.ModEffects;
import com.starkinhon.poderes.combat.Combat;
import com.starkinhon.poderes.combat.Intangible;
import com.starkinhon.poderes.combat.Stun;
import com.starkinhon.poderes.combat.UltPrep;
import com.starkinhon.poderes.power.Ability;
import com.starkinhon.poderes.power.Power;
import com.starkinhon.poderes.teatro.jogo.Atos;
import com.starkinhon.poderes.teatro.jogo.Atos.Ato;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

/** Vanguarda: escudo que quica, guarda que devolve, investida, o combo com cena e o contra-ataque de quem está apanhando. */
final class Vanguarda {
    private Vanguarda() {}

    static Power poder() {
        return new Power("vanguarda", 0xC9D6E6, 1, List.of(
                new Ability(120, 0, Vanguarda::z), new Ability(240, 0, Vanguarda::x).asBeatenCounter(), new Ability(160, 0, Vanguarda::c), new Ability(600, 0, Vanguarda::v),
                new Ability(500, 0, Vanguarda::b).asCounter()),
                // só com o mini machado do Clarão na outra mão (Mini.antes)
                Arrays.asList(new Ability(240, 0, Vanguarda::osDois), new Ability(300, 0, Vanguarda::bateNoEscudo), null, null, null));
    }

    /** O escudo procura até quatro, cada um a no máximo 8 blocos do anterior. */
    private static boolean z(LivingEntity c, ServerLevel m) {
        List<LivingEntity> quem = quique(c, m);
        Vec3 eu = c.position(), fim = Combat.raycastPoint(c, 18);
        Vec3 primeiro = quem.isEmpty() ? new Vec3(fim.x, Math.max(eu.y, fim.y - 1.3), fim.z) : quem.get(0).position();
        if (longe(c, primeiro) < 2.5) primeiro = eu.add(Combat.flatLook(c).scale(2.5));
        float giro = giro(eu, primeiro);
        int n = Math.max(1, quem.size());
        Atos.Pedido q = Atos.pede(c, "van", "z").giro(giro).par("n", n).certo(.75).solta(1.1);
        Vec3[] onde = new Vec3[n];
        for (int i = 0; i < n; i++) {
            onde[i] = quem.isEmpty() || i == 0 ? primeiro : quem.get(i).position();
            Vec3 l = local(eu, giro, onde[i]);
            q.par("x" + i, l.x).par("y" + i, l.y).par("z" + i, l.z);
        }
        if (!quem.isEmpty()) q.alvo(quem.get(0));
        Ato a = q.comeca();
        for (int i = 0; i < quem.size(); i++) {
            LivingEntity v = quem.get(i);
            Vec3 o = onde[i], de = i == 0 ? eu : onde[i - 1];
            a.naMarca(2 + i, 0, () -> { if (v.position().distanceToSqr(o) < 16) fere(c, v, 48, 22, o.subtract(de), .55, .15); });
        }
        return true;
    }

    private static List<LivingEntity> quique(LivingEntity c, ServerLevel m) {
        List<LivingEntity> quem = new ArrayList<>();
        LivingEntity p = mira(c, 26);
        while (p != null && quem.size() < 4) {
            quem.add(p);
            LivingEntity de = p;
            p = Combat.inRadius(m, Combat.center(de), 8, c).stream().filter(e -> !quem.contains(e) && de.hasLineOfSight(e)).min(Comparator.comparingDouble(e -> e.distanceToSqr(de))).orElse(null);
        }
        return quem;
    }

    /** Shift+Z, com o mini: o escudo vai igual ao do Z e o machado vai atrás, nos mesmos alvos. Os dois voltam pra mão. */
    private static boolean osDois(LivingEntity c, ServerLevel m) {
        List<LivingEntity> quem = quique(c, m);
        Vec3 eu = Atos.pes(c), fim = Combat.raycastPoint(c, 18);
        Vec3 primeiro = quem.isEmpty() ? new Vec3(fim.x, Math.max(eu.y, fim.y - 1.3), fim.z) : quem.get(0).position();
        if (longe(c, primeiro) < 2.5) primeiro = eu.add(Combat.flatLook(c).scale(2.5));
        float giro = giro(eu, primeiro);
        int n = Math.max(1, quem.size());
        Atos.Pedido q = Atos.pede(c, "cla", "d").origem(eu).giro(giro).par("real", 1).par("n", n).par("vazio", quem.isEmpty() ? 1 : 0).certo(.75).solta(4.5);
        Vec3[] onde = new Vec3[n];
        for (int i = 0; i < n; i++) {
            onde[i] = i == 0 ? primeiro : quem.get(i).position();
            Vec3 l = local(eu, giro, onde[i]);
            q.par("x" + i, l.x).par("y" + i, l.y).par("z" + i, l.z);
        }
        if (!quem.isEmpty()) q.alvo(quem.get(0));
        Ato a = q.comeca();
        // ele fica esperando os dois voltarem: a hora depende do caminho
        a.pronto(x -> { if (a.dado("chega") instanceof com.starkinhon.poderes.teatro.Arr h) a.em(com.starkinhon.poderes.teatro.Js.n(h.a[1]) + .15, a::devolve); });
        for (int i = 0; i < quem.size(); i++) {
            LivingEntity v = quem.get(i);
            Vec3 o = onde[i], de = i == 0 ? eu : onde[i - 1];
            a.naMarca(i, 0, () -> { if (v.position().distanceToSqr(o) < 16) fere(c, v, 48, 22, o.subtract(de), .1, .05); });
            a.naMarca(n + i, 0, () -> { if (v.position().distanceToSqr(o) < 16) fere(c, v, 8, 16, v.position().subtract(eu), .8, .3); });
        }
        return true;
    }

    /** Shift+X, com o mini: bate o machado no próprio escudo, e a vibração sai em volta dele. */
    private static boolean bateNoEscudo(LivingEntity c, ServerLevel m) {
        Vec3 eu = Atos.pes(c);
        float giro = c.getYRot();
        List<LivingEntity> perto = Combat.inRadius(m, Combat.center(c), 15, c).stream().sorted(Comparator.comparingDouble(e -> e.distanceToSqr(c))).limit(3).toList();
        Atos.Pedido q = Atos.pede(c, "cla", "g").origem(eu).giro(giro).par("real", 1).par("n", perto.size()).trecho(0, 4.8).certo(1.2).solta(2.1);
        for (int i = 0; i < perto.size(); i++) {
            Vec3 l = local(eu, giro, perto.get(i).position());
            q.par("x" + i, l.x).par("y" + i, l.y).par("z" + i, l.z);
        }
        Ato a = q.comeca();
        onda(a, 1.4, 1.95, t -> Math.min(15, (t - 1.4) * 34), () -> eu, 5, v -> fere(c, v, 27.5, 22, v.position().subtract(eu), 1.5, .5));
        return true;
    }

    /** O que a guarda já segurou. Cada pancada vira um pedaço novo da mesma cena, com ela dentro. */
    private static final class Bastiao {
        final List<Double> horas = new ArrayList<>();
        double soma, sai = 2.4;
        Ato ato;
        Runnable larga;
    }
    private static boolean x(LivingEntity c, ServerLevel m) {
        Bastiao b = new Bastiao();
        b.larga = guarda(c, (quem, dano, tiro) -> {
            double t = b.ato.agora();
            if (b.ato.cortado() || t < .35 || t > b.sai || !naFrente(c, quem.position(), .1)) return false;
            b.soma += dano;
            if (b.horas.size() < 6 && (b.horas.isEmpty() || t - b.horas.get(b.horas.size() - 1) > .12)) {
                b.horas.add(t + .02);
                bastiao(c, b, t, 1);
            }
            return true;
        });
        bastiao(c, b, 0, 1);
        return true;
    }
    private static void bastiao(LivingEntity c, Bastiao b, double t, int pot) {
        Atos.Pedido p = Atos.pede(c, "van", "x");
        if (b.ato != null) p.segue(b.ato);
        p.pot(pot).par("alvo", NINGUEM).par("treino", 0).par("ts", b.sai).trecho(t, 9).certo(b.sai).solta(b.sai + .75);
        for (int i = 0; i < 6; i++) p.par("h" + i, i < b.horas.size() ? b.horas.get(i) : 1e6);
        Ato a = b.ato = p.comeca();
        a.aoApertar(s -> {
            double q = a.agora();
            if (s == 1 && q > .5 && q < b.sai) {
                b.sai = q + .05;
                bastiao(c, b, q, forte(c, b));
            }
            return q < b.sai + .17;
        });
        a.seCortar(b.larga);
        // no fim, a força que ele juntou decide o tamanho da devolução
        if (pot == 1 && t < b.sai - .1) a.em(b.sai - .05, () -> { if (forte(c, b) > 1) bastiao(c, b, a.agora(), 2); });
        a.em(b.sai + .17, () -> {
            b.larga.run();
            double f = (.34 + .66 * b.horas.size() / 6) * pot * (pot > 1 ? .75 : 1), alcance = 13 * (.45 + .55 * f);
            double dano = Math.min(130, 24 + .9 * b.soma / forca(c));
            for (LivingEntity v : roda(a, c.position().add(0, 1, 0), alcance + 1)) if (naFrente(c, v.position(), .8) || v.distanceToSqr(c) < 4 && naFrente(c, v.position(), .2))
                fere(c, v, dano, 20, null, 1.2 + 1.2 * f, .35 + .2 * f);
        });
    }
    private static int forte(LivingEntity c, Bastiao b) { return b.soma / forca(c) > 70 ? 2 : 1; }

    private static boolean c(LivingEntity c, ServerLevel m) {
        Vec3 eu = c.position(), d = Combat.flatLook(c);
        float giro = giro(eu, eu.add(d));
        List<LivingEntity> quem = Combat.alongLine(m, eu.add(0, 1, 0), eu.add(d.scale(10.5)).add(0, 1, 0), 1.5, c).stream().filter(e -> longe(c, e) > 1.6).sorted(Comparator.comparingDouble(e -> e.distanceToSqr(c))).limit(3).toList();
        Atos.Pedido q = Atos.pede(c, "van", "c").giro(giro).certo(.5).solta(1.5).par("sem", Arma.longe(c) ? 1 : 0);
        // o último do caminho é o que vai pro alto
        for (int i = 0; i < 3; i++) {
            int j = i - (3 - quem.size());
            Vec3 l = j < 0 ? new Vec3(0, 0, NINGUEM) : local(eu, giro, quem.get(j).position());
            q.par("x" + i, l.x).par("z" + i, l.z);
        }
        c.removeEffect(MobEffects.MOVEMENT_SLOWDOWN);
        Ato a = q.comeca();
        Runnable larga = guarda(c, (quem2, dano, tiro) -> a.agora() > .2 && a.agora() < 1.05 && naFrente(c, quem2.position(), .2));
        a.seCortar(larga).em(1.1, larga);
        Set<LivingEntity> ja = new HashSet<>();
        Vec3 lado = new Vec3(-d.z, 0, d.x);
        a.entre(.5, 1.1, t -> {
            for (LivingEntity v : roda(a, a.lugarDono().add(d.scale(.9)).add(0, 1, 0), 1.9)) if (ja.add(v)) {
                boolean alto = !quem.isEmpty() && v == quem.get(quem.size() - 1);
                double s = v.position().subtract(eu).dot(lado) >= 0 ? 1 : -1;
                if (alto) fere(c, v, 62, 26, d, .35, 1.05);
                else fere(c, v, 50, 20, lado.scale(s).add(d.scale(.4)), 1.35, .4);
            }
        });
        return true;
    }

    // ---------- V: a surra ----------

    private static final double T0 = 1.9, CHUTE = 4.4, COSTAS = 4.85, FINAL = 5.45;
    private static final double[][] SOCOS = {{0, 9}, {5.5, 6}, {9.5, 6}, {14.5, 8}, {21, 10}, {27, 9}, {31, 5}, {33.4, 5}, {35.8, 5}, {38.2, 6}, {44, 13}};

    private static boolean v(LivingEntity c, ServerLevel m) {
        LivingEntity alvo = mira(c, 19);
        if (alvo == null) return false;
        double corre = Math.max(.12, (longe(c, alvo) - 1.875) / 16.338), z0 = -.996 - 16.338 * corre;
        UltPrep.begin(c);
        Ato a = Atos.pede(c, "van", "v").alvo(alvo).pra(alvo.position()).parte(0, 0, z0).par("corre", corre).par("muro", 0).preso(T0, 6.5).certo(T0).solta(6.95).comeca();
        a.seCortar(() -> {
            UltPrep.done(c);
            if (a.agora() < T0 - .06) return;
            Intangible.free(alvo, c);
            Intangible.free(c, c);
        });
        a.em(T0 - .06, () -> {
            UltPrep.done(c);
            if (!perto(a, a.ponto(0, 0, .88), 4.5)) {
                // passou no vazio: o escudo volta e acabou
                Atos.pede(c, "van", "v").segue(a).pot(2).alvo(null).trecho(a.agora(), 4.2).preso(99, 99).solta(2.7).comeca();
                return;
            }
            Intangible.holdExcept(alvo, 110, c);
            Intangible.holdExcept(c, 110, alvo);
            Stun.apply(alvo, 110, true);
        });
        for (double[] s : SOCOS) a.em(T0 + s[0] / 20, () -> golpeia(c, alvo, s[1]));
        a.em(CHUTE, () -> golpeia(c, alvo, 18));
        a.em(COSTAS, () -> golpeia(c, alvo, 14));
        a.em(FINAL, () -> golpeia(c, alvo, 62));
        // quem está onde o corpo cai também sente
        a.em(6.4, () -> { for (LivingEntity v : roda(a, a.ponto(.4, 0, 53.5), 7)) if (v != alvo) fere(c, v, 40, 20, null, 1, .5); });
        return true;
    }

    // ---------- B: o contra-ataque ----------

    private static boolean b(LivingEntity c, ServerLevel m) {
        c.removeEffect(ModEffects.ATORDOADO);
        c.getData(ModAttachments.POWER).realStunUntil = 0;
        c.setDeltaMovement(Vec3.ZERO);
        LivingEntity perto = c.getLastHurtByMob();
        Atos.Pedido p = Atos.pede(c, "van", "b").modo(3).parte(0, 0, -.68).trecho(1.3, 3.75).solta(2.9);
        if (perto != null && longe(c, perto) < 9) p.pra(perto.position());
        Ato a = p.comeca();
        long[] ultimo = {-100};
        boolean[] foi = {false};
        Runnable[] larga = {null};
        larga[0] = guarda(c, (quem, dano, tiro) -> {
            if (foi[0]) return true;
            if (a.cortado() || a.agora() > 2.6) return false;
            // tiro e técnica de longe param no aço, mas só quem encosta é devolvido
            if (tiro != null || longe(c, quem) > 5.5) return true;
            foi[0] = true;
            int modo = quem.getDeltaMovement().horizontalDistance() > .55 ? 2 : m.getGameTime() - ultimo[0] < 8 || dano / forca(quem) < 7 ? 0 : 1;
            devolve(c, quem, a, modo, larga);
            return true;
        });
        a.em(2.62, () -> { if (!foi[0]) larga[0].run(); });
        a.seCortar(larga[0]);
        return true;
    }
    private static void devolve(LivingEntity c, LivingEntity quem, Ato velho, int modo, Runnable[] larga) {
        double bate = new double[]{1.35, 1.55, 1.65}[modo], z = new double[]{-1.11, -.7, -.64}[modo], solta = bate + .35;
        Ato a = Atos.pede(c, "van", "b").troca(velho).modo(modo).alvo(quem).pra(quem.position()).parte(0, 0, z).trecho(bate, 9).preso(bate, solta + 1.35).solta(solta + 1).comeca();
        Stun.apply(quem, 50, true);
        a.em(solta, () -> {
            larga[0].run();
            fere(c, quem, 75, 30, null, 0, 0);
            for (LivingEntity v : roda(a, c.position(), 9)) if (v != quem && naFrente(c, v.position(), -.1)) fere(c, v, 30, 15, null, 1.5, .4);
        });
        a.seCortar(larga[0]);
    }
}
