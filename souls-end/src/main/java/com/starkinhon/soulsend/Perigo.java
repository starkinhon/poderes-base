package com.starkinhon.soulsend;

import com.starkinhon.poderes.combat.Combat;
import com.starkinhon.poderes.teatro.jogo.Atos.Ato;

import net.minecraft.world.phys.Vec3;

/**
 * Um golpe inimigo que vai pegar nele, visto como um jogador veria: quanto falta, pra que lado sair, e se dá pra segurar na guarda.
 * As medidas e as horas são as das regras de cada golpe; mudou o golpe lá, mudar aqui.
 */
record Perigo(Ato ato, double falta, double forca, Vec3 foge, boolean segura, boolean area) {
    private static double par(Ato a, String k, double v) { return a.cena.pares().getOrDefault(k, v); }

    static Perigo de(Ato a, Lutador eu) {
        if (a.cortado()) return null;
        String quem = a.cena.quem();
        if (quem.startsWith("r")) quem = quem.substring(1);
        double t = a.agora(), k = a.cena.pot() > 1 ? 2 : 1, longe = Regras.longe(eu, a.dono.position());
        double alvo = Math.min(60, par(a, "alvo", 10));
        return switch (quem + " " + a.cena.golpe()) {
            case "cla z" -> area(a, eu, a.dono.position(), 30 * k, t, 1.04 + longe / (34 * k), 2.1, 55, true);
            case "cla x" -> linha(a, eu, 21.5 * k, 1.8 * k, t, 1.5 + longe / 44, 2.9, 70);
            case "cla c" -> t > 3.3 ? area(a, eu, a.ponto(-4.2, 0, 17), 12.5 * k, t, 3.64, 4.1, 85, true) : null;
            case "cla v" -> area(a, eu, a.ponto(.3, 0, Math.max(7, alvo)), 6 * k, t, 2.65, 4.4, 200, false);
            case "van z" -> noAlvo(a, eu, t, .8 + longe / 30, 48, true);
            case "van c" -> linha(a, eu, 10.5, 1.9, t, .5 + longe / 20, 1.1, 60);
            case "van v" -> noAlvo(a, eu, t, 1.84, 170, false);
            case "mes z", "mes zg" -> noAlvo(a, eu, t, .78, 46, true);
            case "mes x" -> noAlvo(a, eu, t, .6, 95, false);
            case "mes v" -> area(a, eu, a.ponto(0, 0, Math.max(8, alvo)), 12, t, 2.3, 7, 170, false);
            case "mes b" -> area(a, eu, a.ponto(0, 0, 5), 6.6, t, 1.1, 2.2, 70, false);
            case "tra x" -> linha(a, eu, par(a, "de", 0) > 2 ? 20 : 15, par(a, "de", 0) > 2 ? 1.5 : 1.2 + longe * .5, t, par(a, "de", 0) > 2 ? 3.58 : 1.3, par(a, "de", 0) > 2 ? 3.8 : 1.4, 50);
            case "tra v" -> area(a, eu, a.dono.position(), 12, t, 2.56, 2.6, 110, false);
            case "dama x" -> linha(a, eu, 13.5, 3.6, t, .85, 1.3, 64);
            case "dama v" -> area(a, eu, a.ponto(0, 0, Math.max(10, alvo)), 9.3, t, 1.1, 3.1, 165, false);
            case "dama c2" -> area(a, eu, a.dono.position(), 12, t, 1.05, 1.7, 26, false);
            case "fim canhao" -> linha(a, eu, 110, 2.1, t, 1.12, 1.2, 76);
            case "fim agarra", "fim quebra" -> noAlvo(a, eu, t, 1.12, 90, false);
            case "fim devora" -> par(a, "vazio", 1) < .5 ? area(a, eu, a.ponto(par(a, "cx", 0), 0, par(a, "cz", 12)), par(a, "rb", 8), t, par(a, "t0", 0) + 1.4, par(a, "t0", 0) + 2.2, 100, false) : null;
            default -> null;
        };
    }
    private static Perigo linha(Ato a, Lutador eu, double ate, double larga, double t, double bate, double fim, double forca) {
        if (t > fim) return null;
        Vec3 l = a.cena.praGolpe(eu.position());
        if (l.z < -1 || l.z > ate + 1 || Math.abs(l.x) > larga + .8) return null;
        double s = Math.abs(l.x) < .2 ? (eu.getId() & 1) * 2 - 1 : Math.signum(l.x);
        return new Perigo(a, bate - t, forca, a.ponto(s, 0, 0).subtract(a.ponto(0, 0, 0)), true, false);
    }
    private static Perigo area(Ato a, Lutador eu, Vec3 centro, double raio, double t, double bate, double fim, double forca, boolean segura) {
        if (t > fim) return null;
        Vec3 d = new Vec3(eu.getX() - centro.x, 0, eu.getZ() - centro.z);
        if (d.length() > raio + 1) return null;
        // no meio exato, pra longe de quem usou
        if (d.length() < .5) d = eu.position().subtract(a.dono.position()).multiply(1, 0, 1);
        return new Perigo(a, bate - t, forca, d.lengthSqr() < .01 ? Combat.flatLook(eu).reverse() : d.normalize(), segura, true);
    }
    /** O que procura um alvo só: sair do lugar na hora certa faz ele passar no vazio. */
    private static Perigo noAlvo(Ato a, Lutador eu, double t, double bate, double forca, boolean segura) {
        if (a.alvo != eu || t > bate) return null;
        Vec3 d = eu.position().subtract(a.dono.position()).multiply(1, 0, 1).normalize();
        double s = (a.cena.id() & 1) * 2 - 1;
        return new Perigo(a, bate - t, forca, new Vec3(-d.z * s, 0, d.x * s), segura, false);
    }
}
