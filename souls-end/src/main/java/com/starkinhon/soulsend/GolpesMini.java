package com.starkinhon.soulsend;

import static com.starkinhon.soulsend.Regras.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.starkinhon.poderes.combat.Combat;
import com.starkinhon.poderes.power.Ability;
import com.starkinhon.poderes.teatro.jogo.Atos;
import com.starkinhon.poderes.teatro.jogo.Atos.Ato;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/**
 * As cenas do mini machado. As horas são as das prévias (golpes/m.js, h.js, l.js, g.js e d.js do Clarão), e cada tecla é um pedaço delas: parte 1, 2, 3.
 * Dano: um golpe do mini vale uns 50% do Z do Clarão (55), como ficou anotado na entrega da prévia.
 */
final class GolpesMini {
    private GolpesMini() {}

    /** real = quem recebe é gente de verdade; sem = o escudo não aparece na mão esquerda. */
    private static Atos.Pedido pede(LivingEntity c, String golpe, int parte, LivingEntity comEscudo) {
        return Atos.pede(c, "cla", golpe).par("real", 1).par("parte", parte).par("sem", comEscudo != null && Arma.comEscudo(comEscudo) ? 0 : 1);
    }

    // ---------- o Clarão: chama, dá, puxa e devolve ----------

    static final double CHEGA = 1.8, LARGA = 4.42, SAI = .95, SOBE = 3.4;
    private static final double LONGE = 99;

    /** Quanto tempo o machado fica no ar: a distância na velocidade dele, com o mínimo que a prévia mostra. */
    static double voo(LivingEntity c, LivingEntity a, double vel, double min) { return Math.max(min, longe(c, a) / vel); }

    static Ato chama(LivingEntity c) { return pede(c, "m", 1, null).trecho(0, 4.7).certo(CHEGA).solta(3.6).comeca(); }
    static Ato devolve(LivingEntity c) { return pede(c, "h", 2, null).trecho(2.7, 5.7).certo(SOBE).solta(4.1).comeca(); }

    /** Com o aliado do lado em que ele fica na prévia: x e z são o lugar dele lá. */
    private static Atos.Pedido comAliado(LivingEntity c, LivingEntity a, String golpe, int parte, double x, double z) {
        Vec3 o = Atos.pes(c);
        float giro = giro(c.position(), a.position()) + (float) Math.toDegrees(Math.atan2(x, z));
        Vec3 l = local(o, giro, Atos.pes(a));
        return pede(c, golpe, parte, a).alvo(a).origem(o).giro(giro).par("ax", l.x).par("ay", l.y).par("az", l.z);
    }
    private static Ato comeca(Atos.Pedido p, LivingEntity a, boolean solto, double t0, double t1) {
        Ato s = p.preso(solto ? t0 : LONGE, solto ? t1 : LONGE).comeca();
        // quem andou pra longe enquanto o machado vinha não é puxado de volta
        Vec3 la = a.position();
        if (solto) s.em(t0 - .05, () -> { if (a.position().distanceToSqr(la) > 9) s.escapou(); });
        return s;
    }
    static Ato larga(LivingEntity c, LivingEntity a, boolean solto, double voo) {
        double mais = voo - .3, finca = LARGA + voo;
        return comeca(comAliado(c, a, "m", 2, 3.55, 4.5).trecho(3.95, 7.5 + mais).certo(LARGA).solta(4.9), a, solto, finca - .05, LARGA + 1.58 + mais);
    }
    static Ato puxa(LivingEntity c, LivingEntity a, boolean solto, double voo) {
        return comeca(comAliado(c, a, "h", 1, 3.7, 5.6).trecho(0, 2.5 + voo).certo(SAI).solta(SAI + voo + .5), a, solto, .45, 1.6);
    }

    // ---------- quem está com ele: Z, X e C ----------

    static List<Ability> tres() { return List.of(new Ability(120, 0, GolpesMini::rajada), new Ability(180, 0, GolpesMini::salto), new Ability(200, 0, GolpesMini::lanca)); }

    private static Vec3 rumo(Ato a) { return a.ponto(0, 0, 1).subtract(a.ponto(0, 0, 0)); }
    /** Quem está no leque, do mais perto pro mais longe. meio = metade da abertura, em graus. */
    private static List<LivingEntity> leque(LivingEntity c, Vec3 frente, double alcance, double meio) {
        double min = Math.cos(Math.toRadians(meio));
        return Combat.inRadius((ServerLevel) c.level(), Combat.center(c), alcance + 1, c).stream().filter(v -> {
            Vec3 d = new Vec3(v.getX() - c.getX(), 0, v.getZ() - c.getZ());
            return d.length() <= alcance && Math.abs(v.getY() - c.getY()) < 5 && (d.length() < 1.5 || d.normalize().dot(frente) >= min) && c.hasLineOfSight(v);
        }).sorted(Comparator.comparingDouble(v -> v.distanceToSqr(c))).toList();
    }
    private static void alvos(Atos.Pedido p, Vec3 o, float giro, LivingEntity a, LivingEntity b) {
        p.par("ta", a == null ? 0 : 1).par("tb", b == null ? 0 : 1);
        for (int i = 0; i < 2; i++) if ((i == 0 ? a : b) instanceof LivingEntity v) {
            Vec3 l = local(o, giro, v.position());
            p.par(i == 0 ? "xa" : "xb", l.x).par(i == 0 ? "ya" : "yb", l.y).par(i == 0 ? "za" : "zb", l.z);
        }
    }

    /** Três machadadas, cada uma com uma rajada de raios em leque. */
    private static boolean rajada(LivingEntity c, ServerLevel m) {
        LivingEntity alvo = mira(c, 14);
        Vec3 o = Atos.pes(c), frente = alvo == null || longe(c, alvo) < .5 ? Combat.flatLook(c) : alvo.position().subtract(c.position()).multiply(1, 0, 1).normalize();
        float giro = giro(Vec3.ZERO, frente);
        List<LivingEntity> l = new ArrayList<>(leque(c, frente, 14, 22));
        if (alvo != null) {
            l.remove(alvo);
            l.add(0, alvo);
        }
        Atos.Pedido p = pede(c, "l", 1, c).origem(o).giro(giro).trecho(0, 2.65).certo(.6).solta(1.95);
        alvos(p, o, giro, l.isEmpty() ? null : l.get(0), l.size() < 2 ? null : l.get(1));
        Ato a = p.comeca();
        double[] hora = {.6, 1, 1.5};
        for (int i = 0; i < 3; i++) {
            boolean ultima = i == 2;
            a.em(hora[i] + .05, () -> { for (LivingEntity v : leque(c, rumo(a), 14, 22)) fere(c, v, ultima ? 16.5 : 11, ultima ? 24 : 14, rumo(a), ultima ? .7 : .2, ultima ? .2 : .05); });
        }
        return true;
    }

    /** Pula em cima de quem está na mira e bate no chão; a descarga corre pra frente. */
    private static boolean salto(LivingEntity c, ServerLevel m) {
        LivingEntity alvo = mira(c, 11);
        Vec3 o = Atos.pes(c), frente = alvo == null || longe(c, alvo) < .5 ? Combat.flatLook(c) : alvo.position().subtract(c.position()).multiply(1, 0, 1).normalize();
        float giro = giro(Vec3.ZERO, frente);
        double anda = alvo == null ? 5.2 : Math.max(2.5, Math.min(8, longe(c, alvo) - 2.6));
        // parede no caminho: ele cai antes dela
        for (double y : new double[]{.6, 1.6, 2.6}) {
            Vec3 de = c.position().add(0, y, 0);
            var q = m.clip(new ClipContext(de, de.add(frente.scale(anda + .8)), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, c));
            if (y > 2 && q.getType() != HitResult.Type.MISS) anda = Math.min(anda, Math.max(.4, q.getLocation().distanceTo(de) - .8));
        }
        Vec3 cai = Clarao.chao(m, c.position().add(frente.scale(anda)), c.getY() + 2.6);
        double alto = Math.max(-16, cai.y - o.y), dist = anda;
        Atos.Pedido p = pede(c, "l", 2, c).origem(o).giro(giro).par("pz", dist).par("py", alto).trecho(2.65, 5.05).certo(3.1).solta(4.35);
        List<LivingEntity> l = Combat.inRadius(m, cai.add(frente.scale(1.75)), 7, c).stream().filter(v -> v != alvo).sorted(Comparator.comparingDouble(v -> v.distanceToSqr(c))).toList();
        LivingEntity um = alvo != null ? alvo : l.isEmpty() ? null : l.get(0), dois = alvo != null ? l.isEmpty() ? null : l.get(0) : l.size() < 2 ? null : l.get(1);
        alvos(p, o, giro, um, dois);
        Ato a = p.comeca();
        a.em(3.94, () -> {
            Vec3 b = a.ponto(0, alto, dist + 1.75), r = rumo(a);
            for (LivingEntity v : Combat.inRadius(m, b.add(0, 1, 0), 10, c)) {
                Vec3 d = v.position().subtract(b).multiply(1, 0, 1);
                double reto = d.dot(r);
                if (d.length() <= 5 || reto > 0 && reto <= 9 && d.subtract(r.scale(reto)).length() < 2.4) fere(c, v, 27.5, 26, d.add(r.scale(2)), .9, .6);
            }
        });
        return true;
    }

    /** Lança: crava em quem está na mira, descarrega em volta e volta girando pra mão. */
    private static boolean lanca(LivingEntity c, ServerLevel m) {
        LivingEntity alvo = mira(c, 24);
        Vec3 o = Atos.pes(c), onde = alvo != null ? alvo.position() : Combat.raycastPoint(c, 24).subtract(0, 1.15, 0);
        if (longe(c, onde) < 2) onde = c.position().add(Combat.flatLook(c).scale(2));
        float giro = giro(c.position(), onde);
        Vec3 l = local(o, giro, onde), fim = onde;
        double voo = Math.max(.24, Math.hypot(l.x, l.z) / 45), crava = 5.6 + voo, solta = crava + .46, volta = crava + 1.21;
        Atos.Pedido p = pede(c, "l", 3, c).origem(o).giro(giro).par("pz", 0).trecho(5.05, 7.76 + voo).certo(5.6).solta(volta + .15);
        LivingEntity dois = Combat.inRadius(m, onde.add(0, 1, 0), 4, c).stream().filter(v -> v != alvo).min(Comparator.comparingDouble(v -> v.distanceToSqr(fim))).orElse(null);
        alvos(p, o, giro, alvo, dois);
        p.par("xa", l.x).par("ya", l.y).par("za", l.z);
        if (alvo != null) p.alvo(alvo).preso(crava, solta);
        Ato a = p.comeca();
        boolean[] pegou = {false};
        if (alvo != null) a.em(crava - .05, () -> {
            if (!perto(a, fim, 3.5)) a.escapou();
            else pegou[0] = true;
        });
        a.em(crava, () -> { if (pegou[0]) fere(c, alvo, 12, 20, null, 0, 0); });
        a.em(solta + .05, () -> {
            for (LivingEntity v : roda(a, (pegou[0] ? alvo.position() : fim).add(0, 1, 0), 4)) fere(c, v, 21, 24, v == alvo ? rumo(a) : v.position().subtract(fim), 1, .55);
        });
        return true;
    }
}
