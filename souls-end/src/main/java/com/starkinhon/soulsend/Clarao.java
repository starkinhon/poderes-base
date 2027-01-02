package com.starkinhon.soulsend;

import static com.starkinhon.soulsend.Regras.*;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.starkinhon.poderes.combat.Combat;
import com.starkinhon.poderes.combat.UltPrep;
import com.starkinhon.poderes.power.Ability;
import com.starkinhon.poderes.power.Power;
import com.starkinhon.poderes.teatro.Arr;
import com.starkinhon.poderes.teatro.Js;
import com.starkinhon.poderes.teatro.jogo.Atos;
import com.starkinhon.poderes.teatro.jogo.Atos.Ato;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

/** Clarão. As horas são as da prévia dele; a forma Soberano da Tormenta dobra alcance e dano de tudo. */
final class Clarao {
    private static final String FORMA = "forma";

    private Clarao() {}

    static Power poder() {
        return new Power("clarao", 0x6FC3FF, 1, List.of(
                new Ability(140, 0, Clarao::z), new Ability(200, 0, Clarao::x), new Ability(280, 0, Clarao::c), new Ability(600, 0, Clarao::v), new Ability(2400, 0, Clarao::b)));
    }
    private static int pot(LivingEntity c) { return tem(c, FORMA) ? 2 : 1; }

    /** Com o mini na mão, a cena dele mostra os dois machados. */
    private static Atos.Pedido doMini(LivingEntity c, Atos.Pedido p) {
        return c instanceof net.minecraft.world.entity.player.Player j && Mini.comigo(j) ? p.par("mini", 1) : p;
    }

    private static boolean z(LivingEntity c, ServerLevel m) {
        int k = pot(c);
        LivingEntity alvo = mira(c, k > 1 ? 40 : 24);
        double vel = k > 1 ? 54 : 34, lar = k > 1 ? 60 : 30, t0 = .95 + .09;
        Atos.Pedido p = doMini(c, contra(c, "cla", "z", alvo, 4));
        double za = alvo == null ? NINGUEM : Math.max(4, longe(c, alvo)), bate = t0 + (za - 2) / vel;
        if (alvo != null) p.preso(bate, bate + 1.5);
        Ato a = p.pot(k).certo(.95).solta(1.6).comeca();
        if (alvo != null) a.em(bate - .05, () -> { if (!perto(a, a.ponto(.3, 0, za), 4)) a.escapou(); });
        onda(a, t0, t0 + lar / vel, t -> (t - t0) * vel, () -> a.ponto(0, 0, 2.1), 4, v -> {
            fere(c, v, 55 * k, 30, null, v == alvo ? 0 : 1.2 * k, v == alvo ? 0 : .45);
            lento(v, 60, 3);
        });
        return true;
    }

    private static boolean x(LivingEntity c, ServerLevel m) {
        int k = pot(c);
        LivingEntity alvo = mira(c, k > 1 ? 38 : 20);
        double t0 = 1.5, ida = k > 1 ? 40 : 21.5, vel = ida / (21.5 / 44), volta = t0 + 21.5 / 44 + 12 / 27.;
        Ato a = doMini(c, contra(c, "cla", "x", alvo, 4)).pot(k).certo(t0).solta(3.4).comeca();
        // a ida é reta: pega quem está na linha; a volta puxa os mesmos
        Set<LivingEntity> pegos = new HashSet<>();
        a.entre(t0, t0 + ida / vel + .05, t -> {
            double z = Math.min(ida, (t - t0) * vel + 2);
            for (LivingEntity v : Combat.alongLine(m, a.ponto(0, 1.3, Math.max(0, z - vel / 20 - 2)), a.ponto(0, 1.3, z), 1.8 * k, c)) if (pegos.add(v)) fere(c, v, 32 * k, 12, null, .6, .1);
        });
        a.entre(volta, volta + .86, t -> {
            double z = ida * (1 - (t - volta) / .86);
            for (LivingEntity v : List.copyOf(pegos)) if (v.distanceToSqr(a.ponto(0, 0, z)) < 36 || longe(c, v) > z) {
                pegos.remove(v);
                fere(c, v, 38 * k, 20, c.position().subtract(v.position()).normalize(), 1.1, .45);
            }
        });
        return true;
    }

    /** O pulo é pra onde ele olha; apertando C de novo no alto, mergulha no ponto que está mirando. */
    private static boolean c(LivingEntity c, ServerLevel m) {
        int k = pot(c);
        Ato sobe = doMini(c, Atos.pede(c, "cla", "c")).pot(k).parte(0, 0, -43).trecho(0, 3.3).certo(.8).solta(3.3).comeca();
        boolean[] foi = {false};
        Runnable mergulha = () -> {
            if (foi[0]) return;
            foi[0] = true;
            mergulha(c, m, k, sobe);
        };
        sobe.aoApertar(s -> {
            if (sobe.agora() > 1.3) mergulha.run();
            return true;
        });
        sobe.em(3.22, mergulha);
        return true;
    }
    private static void mergulha(LivingEntity c, ServerLevel m, int k, Ato sobe) {
        Vec3 onde = Combat.raycastPoint(c, 90), eu = c.position();
        // quem está perto de onde ele olha puxa a mira
        LivingEntity alvo = mira(c, 90);
        if (alvo != null) onde = alvo.position();
        Vec3 d = new Vec3(onde.x - eu.x, 0, onde.z - eu.z);
        double longe = Math.min(48, d.length());
        d = longe < .5 ? Combat.flatLook(c) : d.normalize();
        onde = chao(m, eu.add(d.scale(Math.max(2, longe))), eu.y);
        double alto = eu.y - onde.y, dist = Math.max(2, longe);
        Ato a = doMini(c, Atos.pede(c, "cla", "c")).pot(k).troca(sobe).origem(eu).parte(-4.2, alto, 17 - dist).par("px", -4.2).par("py", Math.max(1, alto)).par("pz", 17 - dist)
                .pra(onde).trecho(3.3, 8.94).solta(4.6).comeca();
        double raio = k > 1 ? 22 : 12.5;
        Vec3 centro = onde;
        onda(a, 3.64, 4.1, t -> raio * Math.min(1, (t - 3.64) / .3 + .4), () -> centro, 9, v -> {
            double perto = 1 - .5 * Math.min(1, v.position().distanceTo(centro) / raio);
            fere(c, v, 85 * k * perto, 30, v.position().subtract(centro).multiply(1, 0, 1).normalize(), 1.6 * k, .8);
        });
        a.seCortar(() -> {});
    }
    /** O primeiro chão de cima pra baixo. */
    static Vec3 chao(ServerLevel m, Vec3 p, double de) {
        var hit = m.clip(new net.minecraft.world.level.ClipContext(new Vec3(p.x, de, p.z), new Vec3(p.x, de - 120, p.z), net.minecraft.world.level.ClipContext.Block.COLLIDER, net.minecraft.world.level.ClipContext.Fluid.NONE, net.minecraft.world.phys.shapes.CollisionContext.empty()));
        return new Vec3(p.x, Math.ceil(hit.getLocation().y - .01), p.z);
    }

    private static boolean v(LivingEntity c, ServerLevel m) {
        int k = pot(c);
        LivingEntity alvo = mira(c, k > 1 ? 45 : 32);
        if (alvo == null) return false;
        double t0 = 2.65, tf = t0 + 1.7;
        UltPrep.begin(c);
        Ato a = doMini(c, contra(c, "cla", "v", alvo, 7)).pot(k).certo(t0).solta(5.2).comeca();
        a.em(t0, () -> UltPrep.done(c)).seCortar(() -> UltPrep.done(c));
        Vec3 imp = a.ponto(.3, 0, Math.max(7, longe(c, alvo)));
        double raio = k > 1 ? 10 : 6;
        int[] n = {0};
        // o peso chega antes da luz: quem está embaixo mal anda
        a.entre(1.2, t0, t -> { for (LivingEntity v : roda(a, imp, raio)) lento(v, 8, 3); });
        a.entre(t0, tf, t -> {
            if (n[0]++ % 3 != 0) return;
            for (LivingEntity v : roda(a, imp.add(0, 1, 0), raio)) fere(c, v, 15 * k, 12, null, 0, 0);
        });
        a.em(tf, () -> { for (LivingEntity v : roda(a, imp.add(0, 1, 0), raio * 1.6)) fere(c, v, 30 * k, 30, v.position().subtract(imp).multiply(1, 0, 1).normalize(), 1.5, .9); });
        // os raios que ficam no chão machucam nos mesmos pontos em que aparecem, e vão apagando no fim
        a.pronto(x -> {
            if (!(a.dado("focos") instanceof Arr f)) return;
            Vec3[] p = Arrays.stream(f.lista()).map(o -> a.ponto(Js.n(((Arr) o).a[0]), 0, Js.n(((Arr) o).a[1]))).toArray(Vec3[]::new);
            a.entre(tf + .6, tf + 9.5, t -> {
                if (a.tick() % 10 != 0) return;
                int vivos = (int) Math.ceil(p.length * Math.min(1, (tf + 10 - t) / 2));
                Set<LivingEntity> ja = new HashSet<>();
                for (int i = 0; i < vivos; i++) for (LivingEntity v : roda(a, p[i].add(0, .5, 0), 2.4)) if (ja.add(v)) fere(c, v, 5 * k, 0, null, 0, 0);
            });
        });
        return true;
    }

    private static boolean b(LivingEntity c, ServerLevel m) {
        if (tem(c, FORMA)) return false;
        Ato a = doMini(c, Atos.pede(c, "cla", "b")).trecho(0, 3.35).par("alvo", NINGUEM).certo(1.15).solta(2.9).comeca();
        a.em(1.15, () -> {
            liga(c, FORMA, 20 * 62);
            c.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 20 * 62, 1, false, false));
            c.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 20 * 62, 0, false, false));
            for (LivingEntity v : roda(a, c.position(), 6)) fere(c, v, 40, 20, null, 1.4, .5);
        });
        return true;
    }
}
