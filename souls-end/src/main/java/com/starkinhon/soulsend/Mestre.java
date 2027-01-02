package com.starkinhon.soulsend;

import static com.starkinhon.soulsend.Regras.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.starkinhon.poderes.combat.Combat;
import com.starkinhon.poderes.combat.Stun;
import com.starkinhon.poderes.combat.UltPrep;
import com.starkinhon.poderes.power.Ability;
import com.starkinhon.poderes.power.Power;
import com.starkinhon.poderes.teatro.jogo.Atos;
import com.starkinhon.poderes.teatro.jogo.Atos.Ato;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.phys.Vec3;

/** Mestre Estirado: o braço que puxa (ou leva), laço e cabeçada, barreira que devolve, turbina e a fenda. */
final class Mestre {
    private Mestre() {}

    static Power poder() {
        return new Power("mestre", 0x3F6BFF, 1, List.of(
                new Ability(130, 0, (c, m) -> braco(c, false)), new Ability(220, 0, Mestre::x), new Ability(240, 0, Mestre::c).asBeatenCounter(), new Ability(600, 0, Mestre::v),
                new Ability(260, 0, Mestre::b)),
                List.of(new Ability(130, 0, (c, m) -> braco(c, true))));
    }

    /** gancho = ele vai até o alvo (ou até a parede) em vez de trazer. */
    private static boolean braco(LivingEntity c, boolean gancho) {
        LivingEntity alvo = mira(c, 18);
        Vec3 fim = Combat.raycastPoint(c, 18);
        boolean parede = alvo == null && fim.distanceTo(c.getEyePosition()) < 17.5;
        if (gancho && alvo == null && !parede) return false;
        double longe = alvo != null ? Math.max(3, longe(c, alvo)) : Math.max(3, longe(c, fim));
        double chega = gancho ? 1.46 : 1.42;
        Atos.Pedido p = Atos.pede(c, "mes", gancho ? "zg" : "z").par("alvo", longe).pra(alvo != null ? alvo.position() : fim).certo(.7).solta(gancho ? 2 : 1.75);
        if (alvo != null) p.alvo(alvo).preso(.82, chega + .12);
        Ato a = p.comeca();
        if (alvo == null) return true;
        a.em(.78, () -> {
            if (!perto(a, a.ponto(0, 0, longe), 3.2)) {
                // o gancho sem nada pra agarrar não leva ninguém
                if (gancho) a.corta();
                else a.escapou();
                return;
            }
            a.em(.82, () -> fere(c, alvo, 46, 34, null, 0, 0));
        });
        return true;
    }

    private static boolean x(LivingEntity c, ServerLevel m) {
        LivingEntity alvo = mira(c, 15);
        if (alvo == null) return false;
        double longe = Math.max(3.5, longe(c, alvo));
        Ato a = contra(c, "mes", "x", alvo, 3.5).preso(.62, 2.95).certo(.71).solta(3.5).comeca();
        a.em(.6, () -> {
            if (!perto(a, a.ponto(0, 0, longe), 3)) {
                a.corta();
                return;
            }
            Stun.apply(alvo, 46, true);
            for (int i = 0; i < 5; i++) a.em(.74 + .13 * i, () -> golpeia(c, alvo, 4));
            a.em(2.48, () -> fere(c, alvo, 74, 30, null, 0, 0));
            a.em(2.98, () -> Combat.pushFrom(alvo, c.position(), 1, .1));
        });
        return true;
    }

    // ---------- C: a barreira ----------

    private record Batida(double t, double x, double y, Vec3 volta, boolean pesada) {}
    private static final class Barreira {
        final List<Batida> levou = new ArrayList<>();
        Ato ato;
        Runnable larga;
    }
    private static boolean c(LivingEntity c, ServerLevel m) {
        Barreira b = new Barreira();
        b.larga = guarda(c, (quem, dano, tiro) -> {
            double t = b.ato.agora();
            if (b.ato.cortado() || t < .3 || t > 2.5 || !naFrente(c, (tiro != null ? tiro : quem).position(), .15)) return false;
            // 90% some na borracha
            c.invulnerableTime = 0;
            c.hurt(c.damageSources().generic(), (float) (dano * .1));
            if (tiro instanceof Projectile p) {
                p.setDeltaMovement(p.getDeltaMovement().scale(-2));
                p.setOwner(c);
                p.hurtMarked = true;
            }
            boolean pesada = dano / forca(c) > 60 && b.levou.stream().noneMatch(Batida::pesada);
            if (!pesada && b.levou.stream().filter(q -> !q.pesada).count() >= 4) return true;
            if (!b.levou.isEmpty() && t - b.levou.get(b.levou.size() - 1).t < .1) return true;
            Vec3 l = local(c.position(), b.ato.cena.giro(), quem.position());
            double sorte = b.levou.size() * 2.4 + 1, longe = Math.max(1.3, Math.hypot(l.x, l.z)), chega = .235 + .15 * longe / (pesada ? longe : 13.5);
            Batida nova = new Batida(t, Math.max(-1.6, Math.min(1.6, l.x / longe * 2 + Math.sin(sorte) * .6)), 1.5 + Math.cos(sorte) * .6, new Vec3(l.x, .9, Math.max(1.2, l.z)), pesada);
            b.levou.add(nova);
            barreira(c, b, t);
            Vec3 onde = quem.position();
            double devolve = Math.min(90, longe > 5.5 ? dano / forca(c) : 14 + .3 * dano / forca(c));
            com.starkinhon.poderes.combat.Tasks.later((int) Math.ceil(chega * 20), () -> {
                if (c.isAlive() && quem.position().distanceToSqr(onde) < 9) fere(c, quem, devolve, 18, null, pesada ? 1.5 : .8, pesada ? .6 : .25);
            });
            return true;
        });
        barreira(c, b, 0);
        return true;
    }
    private static void barreira(LivingEntity c, Barreira b, double t) {
        Atos.Pedido p = Atos.pede(c, "mes", "c");
        if (b.ato != null) p.segue(b.ato);
        p.par("treino", 0).trecho(t, 4.8).certo(.34).solta(2.95);
        int n = 0;
        for (Batida q : b.levou) {
            int i = q.pesada ? 4 : n++;
            p.par("t" + i, q.t).par("x" + i, q.x).par("y" + i, q.y).par("a" + i, q.volta.x).par("b" + i, q.volta.y).par("c" + i, q.volta.z);
            if (q.pesada) p.par("alvo", Math.max(4, Math.hypot(q.volta.x, q.volta.z)));
        }
        b.ato = p.comeca();
        b.ato.seCortar(b.larga).em(2.52, b.larga);
    }

    // ---------- V: a fenda ----------

    private static boolean v(LivingEntity c, ServerLevel m) {
        LivingEntity alvo = mira(c, 30);
        Vec3 onde = alvo != null ? alvo.position() : Combat.raycastPoint(c, 24);
        double zc = Math.max(8, longe(c, onde));
        UltPrep.begin(c);
        Ato a = Atos.pede(c, "mes", "v").par("alvo", zc).pra(onde).certo(1.25).solta(8.3).comeca();
        a.em(1.25, () -> UltPrep.done(c)).seCortar(() -> UltPrep.done(c));
        Vec3 centro = a.ponto(0, 0, zc);
        List<LivingEntity> presos = new ArrayList<>();
        double ab = 2.3, fe = 7.3, ex = 7.72;
        // quem entra no raio vai sendo levado em espiral até o meio, como na prévia
        a.entre(ab, fe - .3, t -> {
            for (LivingEntity v : roda(a, centro.add(0, 1, 0), 12)) if (!presos.contains(v)) {
                int i = presos.size() % 4;
                presos.add(v);
                Vec3 l = local(c.position(), a.cena.giro(), v.position());
                double x0 = l.x, z0 = l.z - zc, r0 = Math.hypot(x0, z0), a0 = Math.atan2(z0, x0), alto = new double[]{1.5, 3.1, 2.9, 2.5}[i] + 1;
                a.leva(v, t, ex, q -> {
                    double u = Math.min(1, (q - t) / (fe - t)), s = suave((q - fe) / .36), im = s * s, r = mistura(mistura(r0, Math.min(r0, 4.1 + .4 * i), Math.pow(Math.max(0, u), .8)), .35, im);
                    double g = a0 + .55 * u + 2.3 * u * u * u + 3.5 * im, sb = suave((u - .42) / .5);
                    return new Vec3(Math.cos(g) * r, mistura(alto * sb * (1 + .12 * Math.sin(q * 2.3 + i * 2)), 4.3, im), zc + Math.sin(g) * r);
                });
            }
            if (a.tick() % 10 == 0) for (LivingEntity v : presos) fere(c, v, 9, 12, null, 0, 0);
        });
        a.em(ex, () -> { for (LivingEntity v : presos) fere(c, v, 92, 34, v.position().subtract(centro), .5, 1.55); });
        return true;
    }

    // ---------- B: a turbina ----------

    private static double[] centro(double t) {
        double a = suave((t - .66) / .44), b = lento((t - 1.1) / 2.2);
        return new double[]{1.5 * b, 5 * a + 3 * b};
    }
    private static boolean b(LivingEntity c, ServerLevel m) {
        float giro = giro(c.position(), c.position().add(Combat.flatLook(c)));
        Vec3 eu = c.position(), roda = Combat.flatLook(c).scale(5);
        List<LivingEntity> quem = Combat.inRadius(m, eu.add(roda).add(0, 1, 0), 6.6, c).stream().sorted(Comparator.comparingDouble(e -> e.distanceToSqr(eu))).limit(4).toList();
        Atos.Pedido p = Atos.pede(c, "mes", "b").giro(giro).par("n", quem.size()).certo(.66).solta(3.9);
        Vec3[] de = new Vec3[quem.size()];
        for (int i = 0; i < de.length; i++) {
            de[i] = local(eu, giro, quem.get(i).position());
            p.par("x" + i, de[i].x).par("z" + i, de[i].z);
        }
        Ato a = p.comeca();
        double[] raio = {4.7, 5, 4.6, 4.9}, alto = {.9, 1.5, 1.2, .7};
        for (int k = 0; k < de.length; k++) {
            int i = k;
            LivingEntity v = quem.get(i);
            double tc = 1.04 + .05 * i, sai = 3.32 + .05 * (i * 3 % 4);
            a.em(tc, () -> {
                // quem já saiu de perto não é puxado de volta
                if (!Combat.isTarget(v, c) || v.position().distanceToSqr(a.ponto(de[i].x, de[i].y, de[i].z)) > 12) return;
                double[] c0 = centro(tc);
                double a0 = Math.atan2(de[i].z - c0[1], de[i].x - c0[0]), r0 = Math.hypot(de[i].x - c0[0], de[i].z - c0[1]);
                a.leva(v, tc, sai, t -> {
                    double q = Math.max(0, t - tc), g = a0 + 6.2 * q - 1.6 * (1 - Math.exp(-q * 2)), r = mistura(r0, raio[i] + .35 * Math.sin(q * 5 + a0), suave(q / .5));
                    double[] o = centro(t);
                    return new Vec3(o[0] + Math.cos(g) * r, alto[i] * suave(q / .35) * (1 + .4 * Math.sin(q * 7 + a0 * 3)), o[1] + Math.sin(g) * r);
                });
                for (double t = tc + .02; t < 3.25; t += .235 + .02 * i) a.em(t, () -> golpeia(c, v, 8));
                a.em(sai + .02, () -> {
                    double[] o = centro(sai);
                    fere(c, v, 32, 24, v.position().subtract(a.ponto(o[0], 0, o[1])), 1.7, .65);
                });
            });
        }
        // quem chega perto depois que já está girando só leva pancada
        a.entre(1.3, 3.2, t -> {
            if (a.tick() % 6 == 0) for (LivingEntity v : roda(a, c.position().add(0, 1, 0), 6.2)) if (!quem.contains(v)) fere(c, v, 12, 10, null, .9, .3);
        });
        return true;
    }
}
