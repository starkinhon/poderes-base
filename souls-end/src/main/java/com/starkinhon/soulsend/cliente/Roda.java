package com.starkinhon.soulsend.cliente;

import static com.starkinhon.soulsend.cliente.Papel.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.lwjgl.glfw.GLFW;

import com.mojang.blaze3d.platform.InputConstants;
import com.starkinhon.poderes.ModAttachments;
import com.starkinhon.poderes.client.Keybinds;
import com.starkinhon.soulsend.Estoque;
import com.starkinhon.soulsend.Kit;
import com.starkinhon.soulsend.Mini;
import com.starkinhon.soulsend.Apertos;

import net.minecraft.Util;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

/**
 * O estoque do Fim, no TAB. Um toque alterna entre o kit dele e o último roubado; segurar abre a runa com todos, e soltar escolhe. O desenho e
 * os tempos são os de golpes/roda.js da prévia, com as camadas da runa já pintadas em textures/telas/roda.
 */
final class Roda extends Screen {
    static final KeyMapping TAB = new KeyMapping("key.soulsend.kit", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_TAB, "key.categories.soulsend");
    private static final int SEGURA = 230;
    private static final int[] FUNDO = {3, 14, 6}, ACESO = {10, 54, 18}, CLARO = {217, 255, 202};
    private static final int[][] FIO = {{40, 230, 40}, {80, 255, 70}, {225, 255, 215}};
    private static final double[] GROSSO = {9, 4, 1.5}, FORTE = {.20, .45, 1};
    private static final Random R = new Random();

    /** Na ordem da roda: "" é o kit dele. */
    private static final List<String> TODOS = new ArrayList<>(List.of(""));
    static { TODOS.addAll(Estoque.DONOS); }
    private static final double[][] PO = new double[46][];
    static {
        Random q = new Random(91);
        for (int i = 0; i < PO.length; i++) PO[i] = new double[]{q.nextDouble() * Math.PI * 2, .86 + .5 * q.nextDouble(), q.nextDouble(), q.nextDouble(), q.nextInt(3)};
    }

    private static String poder() { var p = Minecraft.getInstance().player; return p == null ? "" : p.getData(ModAttachments.POWER).power; }
    private static String ativo() { return Estoque.ativo(poder()); }
    static boolean minha() { return Estoque.ehFim(poder()); }
    /** Está com o mini machado de um aliado: o TAB troca entre as técnicas dele e as do mini. */
    static boolean comMini(Minecraft mc) { return mc.player != null && !poder().isEmpty() && Mini.emprestado(mc.player); }
    private static boolean tem(String k) { return k.isEmpty() || Kit.meus.contains(k); }
    static String nome(String k) { return Component.translatable(k.isEmpty() ? "soulsend.roda.meu" : "power.poderes." + k).getString(); }

    // ---------- a tecla ----------

    private static double desde;
    private static String era = "";
    static void tick(Minecraft mc) {
        // a runa do kit pisca na hora em que as teclas trocam de verdade; quem escolheu na roda já viu a runa vir pro meio
        if (!era.equals(poder())) {
            if (Estoque.ehFim(era) && minha() && abriu < 0) pisca(ativo());
            era = poder();
        }
        boolean toque = false;
        while (TAB.consumeClick()) toque = true;
        boolean mini = comMini(mc);
        if (mc.screen != null || mc.player == null || !minha() && !mini || mc.player.isSpectator()) {
            desde = 0;
            return;
        }
        double t = Util.getMillis();
        if (TAB.isDown()) {
            if (desde == 0) desde = t;
            else if (desde > 0 && minha() && t - desde >= SEGURA) {
                desde = 0;
                mc.setScreen(new Roda());
            }
        } else if (desde > 0 || toque) {
            desde = 0;
            if (mini) {
                // com o mini emprestado, o toque é dele; a roda do Fim continua em segurar
                Apertos.mini(3, -1);
                toca("clica", -8);
            } else alterna(mc);
        } else desde = 0;
    }
    private static void alterna(Minecraft mc) {
        if (Kit.meus.isEmpty()) {
            mc.player.displayClientMessage(Component.translatable("soulsend.fim.nada"), true);
            return;
        }
        String vai = ativo().isEmpty() ? Kit.meus.get(Kit.meus.size() - 1) : "";
        Kit.usa(vai);
        toca("clica", -8);
    }

    // ---------- a tela: só escuta; quem pinta é a camada ----------

    private static double abriu = -1, saiu = -1, proximo;
    private static String mira = "", vai;
    private static final double[] acende = new double[6];
    private static boolean sobreJoga;

    private Roda() {
        super(Component.translatable("key.soulsend.kit"));
        abriu = Util.getMillis() / 1000.;
        saiu = -1;
        proximo = 0;
        mira = ativo();
        vai = null;
        clarao = -1;
        java.util.Arrays.fill(acende, 0);
        toca("skill", -12);
    }
    @Override public boolean isPauseScreen() { return false; }
    @Override public void renderBackground(GuiGraphics g, int x, int y, float parcial) {}
    @Override public void render(GuiGraphics g, int x, int y, float parcial) {}
    @Override public void tick() {
        if (!minha() || !minecraft.player.isAlive()) fecha(null);
    }
    private void fecha(String escolheu) {
        if (saiu < 0) {
            saiu = Util.getMillis() / 1000.;
            vai = escolheu;
            for (int j = 0; j < 7; j++) {
                double a = j / 7. * Math.PI * 2 + R.nextDouble(), f = 1.35 + .2 * R.nextDouble();
                raio(ponto(a + .2, 1), ponto(a + f * .2, f), saiu + .02 * j, .22, .25);
            }
        }
        minecraft.setScreen(null);
        // o TAB ainda pode estar apertado: só vale de novo depois de soltar
        desde = -1;
    }
    @Override public void onClose() { fecha(null); }
    @Override public boolean keyReleased(int tecla, int scan, int mod) {
        if (!TAB.matches(tecla, scan)) return false;
        if (tem(mira) && !mira.equals(ativo())) {
            Kit.usa(mira);
            toca("clica", -6);
            fecha(mira);
        } else fecha(null);
        return true;
    }
    @Override public boolean keyPressed(int tecla, int scan, int mod) {
        // o jogo repete o TAB enquanto ele está segurado, e a tela trataria como pular de botão
        return TAB.matches(tecla, scan) || super.keyPressed(tecla, scan, mod);
    }
    /** Em unidades do raio, a partir do meio. */
    private double[] onde(double x, double y) {
        double f = Math.min(width / 640., height / 360.);
        return new double[]{(x - width / 2.) / f / RAIO, (y - height / 2.) / f / RAIO};
    }
    @Override public void mouseMoved(double mx, double my) {
        double[] p = onde(mx, my);
        sobreJoga = !mira.isEmpty() && tem(mira) && Math.abs(p[0]) < .30 && Math.abs(p[1] - .43) < .065;
        // no meio fica a lista: o mouse anda ali sem trocar de kit
        if (Math.hypot(p[0], p[1]) < .6) return;
        aponta(TODOS.get(Math.floorMod((int) Math.round((Math.atan2(p[1], p[0]) + Math.PI / 2) / (Math.PI * 2) * 6), 6)));
    }
    @Override public boolean mouseClicked(double mx, double my, int b) {
        mouseMoved(mx, my);
        if (sobreJoga) {
            Kit.joga(mira);
            toca("aco", -8);
            fecha(null);
        } else if (Math.hypot(onde(mx, my)[0], onde(mx, my)[1]) > .6) keyReleased(TAB.getKey().getValue(), 0, 0);
        return true;
    }
    private static void aponta(String k) {
        if (k.equals(mira)) return;
        mira = k;
        toca("clica", -14, 1.15);
        double t = Util.getMillis() / 1000.;
        if (t < abriu + .3) return;
        int i = TODOS.indexOf(k);
        double a = i / 6. * Math.PI * 2 - Math.PI / 2;
        for (int j = 0; j < 3; j++) {
            double[] q = ponto(a, 1);
            raio(ponto(a + (j - 1) * .5, .63), new double[]{q[0] - Math.cos(a + (j - 1) * .7) * .27, q[1] - Math.sin(a + (j - 1) * .7) * .27}, t + .03 * j, .26, .22);
        }
    }

    // ---------- os raios ----------

    private record Raio(List<double[][]> galhos, double t, double dura) {}
    private static final List<Raio> RAIOS = new ArrayList<>();
    private static double[] ponto(double a, double k) { return new double[]{Math.cos(a) * k, Math.sin(a) * k}; }
    private static double[][] torto(double[] a, double[] b, double k) {
        List<double[]> p = List.of(a, b);
        double f = k * Math.hypot(b[0] - a[0], b[1] - a[1]);
        for (int n = 0; n < 4; n++) {
            List<double[]> q = new ArrayList<>(List.of(p.get(0)));
            for (int i = 1; i < p.size(); i++) {
                double[] u = p.get(i - 1), v = p.get(i);
                double d = Math.max(1e-6, Math.hypot(v[0] - u[0], v[1] - u[1])), s = (R.nextDouble() - .5) * 2 * f;
                q.add(new double[]{(u[0] + v[0]) / 2 - (v[1] - u[1]) / d * s, (u[1] + v[1]) / 2 + (v[0] - u[0]) / d * s});
                q.add(v);
            }
            p = q;
            f *= .52;
        }
        return p.toArray(new double[0][]);
    }
    private static void raio(double[] a, double[] b, double t, double dura, double k) {
        double[][] c = torto(a, b, k);
        List<double[][]> l = new ArrayList<>();
        l.add(c);
        for (int i = 0; i < 2; i++) {
            double[] m = c[3 + R.nextInt(9)];
            double e = .22 + .25 * R.nextDouble(), x = b[0] - a[0], y = b[1] - a[1], w = (R.nextDouble() - .5) * 2.2;
            l.add(torto(m, new double[]{m[0] + (x * Math.cos(w) - y * Math.sin(w)) * e, m[1] + (x * Math.sin(w) + y * Math.cos(w)) * e}, .2));
        }
        RAIOS.add(new Raio(l, t, dura));
    }
    private static void raios(Papel p, double t) {
        RAIOS.removeIf(r -> t >= r.t + r.dura);
        for (Raio r : RAIOS) {
            double k = (t - r.t) / r.dura;
            if (k < 0) continue;
            double f = Math.pow(1 - k, .6), u = lim(k / .25);
            for (int j = 0; j < r.galhos.size(); j++) {
                double[][] c = r.galhos.get(j), q = new double[c.length][];
                for (int i = 0; i < c.length; i++) q[i] = new double[]{p.w / 2 + c[i][0] * RAIO, p.h / 2 + c[i][1] * RAIO};
                for (int m = 0; m < 3; m++) p.fio(q, Math.max(2, (int) Math.ceil(c.length * u)), GROSSO[m] * (j > 0 ? .6 : 1) * RAIO / 270, FIO[m], FORTE[m] * f);
            }
        }
    }

    // ---------- o desenho ----------

    /** Da runa, em unidades de 640x360; na prévia são 240 pixels, e é disso que saem os tamanhos das imagens. */
    private static final double RAIO = 128, IMG = RAIO / 240;
    private static double clarao = -1;
    private static int claraoDe;
    private static void pisca(String k) {
        clarao = Util.getMillis() / 1000.;
        claraoDe = TODOS.indexOf(k);
        for (int j = 0; j < 8; j++) {
            double a = j / 8. * Math.PI * 2 + R.nextDouble() * .5;
            raio(ponto(a, .36), ponto(a + .3, .62 + .25 * R.nextDouble()), clarao + .05 + .03 * j, .24, .25);
        }
    }
    private static ResourceLocation arte(String n) { return Elencado.tex("roda/" + n); }
    private static void runa(Papel p, int i, double x, double y, double es, double f, double t, double mais, double varre) {
        String k = TODOS.get(i);
        boolean ok = tem(k);
        double l = RAIO * .27 * es;
        p.gira(arte("cara_" + (k.isEmpty() ? "fim" : k)), x, y, l * 156 / 128, 0, Math.min(1, f) * (ok ? 1 : .2), 1, false);
        p.gira(arte("kit" + i), x, y, 160 * IMG * es, t * (i % 2 == 1 ? -.25 : .25) + i, f * (ok ? 1 : .34) + mais, varre, true);
    }

    static void desenha(GuiGraphics g, DeltaTracker tempo) {
        if (abriu < 0 && clarao < 0 && RAIOS.isEmpty()) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) {
            abriu = clarao = -1;
            RAIOS.clear();
            return;
        }
        // a tela foi trocada por outra (um menu, a morte): a roda some junto
        if (abriu >= 0 && saiu < 0 && !(mc.screen instanceof Roda)) saiu = Util.getMillis() / 1000.;
        Papel p = new Papel(g, true);
        double t = p.t / 1000, X = p.w / 2, Y = p.h / 2;
        if (abriu >= 0) {
            double q = t - abriu, s = saiu >= 0 ? lim((t - saiu) / .30) : 0;
            if (s >= 1) abriu = -1;
            else roda(p, t, q, s, X, Y, tempo);
        }
        if (clarao >= 0) {
            double q = (t - clarao) / .55;
            if (q >= 1) clarao = -1;
            else {
                double f = vai(q / .18) * (1 - vai((q - .45) / .55));
                runa(p, claraoDe, X, Y, 1.3 + 1.1 * sai(q), f, t * 3, .6 * f, lim(q / .25));
            }
        }
        raios(p, t);
        p.fim();
    }

    private static void roda(Papel p, double t, double q, double s, double X, double Y, DeltaTracker tempo) {
        double f = 1 - vai(s), ex = 1 + .22 * sai(s);
        p.cx(new int[]{1, 7, 3}, 0, 0, p.w, p.h, .55 * vai(q / .2) * f);
        // a fumaça dele, atrás da runa
        for (double[] o : PO) {
            double a = o[0] + t % 1000 * (.05 + .07 * o[3]), k = RAIO * o[1] * ex * (.7 + .3 * sai(q / .5)), c = RAIO * (.66 + .40 * o[2]) * (.5 + .5 * sai(q / .6));
            p.gira(arte("fumo" + (int) o[4]), X + Math.cos(a) * k, Y + Math.sin(a) * k, c, o[0] * 3 + t % 1000 * (o[2] - .5) * .5, .55 * vai(q / .35 - o[3] * .3) * f, 1, false);
        }
        p.disco(FUNDO, X, Y, RAIO * .66, .88 * f * vai(q / .25), .5 * f * vai(q / .25));
        double gz = t % 10000;
        p.gira(arte("estrela"), X, Y, 538 * IMG * ex, 0, .85 * f, sai((q - .05) / .36), true);
        p.gira(arte("aro"), X, Y, 538 * IMG * ex, gz * .045, .95 * f, sai(q / .36), true);
        p.gira(arte("dentro"), X, Y, 530 * IMG * ex, -gz * .09, .7 * f, sai((q - .1) / .36), true);
        // nasce traçada por raio e continua soltando um aqui e outro ali
        if (s == 0 && t > proximo) {
            if (q < .36) {
                double a = -Math.PI / 2 + sai(q / .36) * Math.PI * 2;
                proximo = t + .022;
                raio(ponto(a - .25, 1.02), ponto(a + .05, .92 + .2 * R.nextDouble()), t, .2, .3);
            } else {
                proximo = t + .10 + .18 * R.nextDouble();
                double a = R.nextDouble() * Math.PI * 2, b = a + (R.nextDouble() - .5) * .5;
                raio(ponto(a, 1.04), ponto(b, R.nextDouble() < .7 ? 1.16 + .14 * R.nextDouble() : .66), t, .26, .3);
            }
        }
        for (int i = 0; i < 6; i++) {
            String k = TODOS.get(i);
            double n = vai((q - .10 - .035 * i) / .22), a = acende[i] = mix(acende[i], k.equals(mira) ? 1 : 0, 1 - Math.pow(.78, tempo.getRealtimeDeltaTicks() * 3));
            if (n <= 0) continue;
            boolean foi = s > 0 && k.equals(vai);
            double an = i / 6. * Math.PI * 2 - Math.PI / 2, r = RAIO * (foi ? 1 - sai(s) : ex), x = X + Math.cos(an) * r, y = Y + Math.sin(an) * r, es = (.5 + .5 * n) * (1 + .13 * a) * (foi ? 1 + .9 * sai(s) : 1);
            p.disco(a > .05 ? ACESO : FUNDO, x, y, RAIO * .285 * es, .94 * f * n);
            runa(p, i, x, y, es, (foi ? 1 : f) * n * (.72 + .28 * a), gz, .55 * a * f + .9 * (1 - lim((q - .1 - .035 * i) / .5)) * n * f, 1);
        }
        double l = vai((q - .12) / .2) * (1 - lim(s * 2.5));
        if (l > .02) lista(p, X, Y, l);
    }
    /** O que tem no kit apontado, no meio da runa. */
    private static void lista(Papel p, double X, double Y, double a) {
        boolean ok = tem(mira);
        p.escreve(nome(mira), X, Y - RAIO * .50, CLARO, 0, a, TINTA);
        if (!ok) {
            p.escreve(Component.translatable("soulsend.roda.vazio").getString(), X, Y - 8, CINZA, 0, a);
            pequeno(p, Component.translatable("soulsend.roda.vazio.desc").getString(), X, Y + 5, CINZA, 0, a);
            return;
        }
        var l = Elencado.de(mira.isEmpty() ? "fim" : "fim_" + mira).golpes();
        List<String[]> linhas = new ArrayList<>();
        String antes = "";
        for (var g : l) {
            String n = g.nome().getString();
            if (n.equals(antes)) continue;
            antes = n;
            int s = g.slot();
            linhas.add(new String[]{(s >= 8 ? "⇧" : "") + Keybinds.nome(s) + (g.segura() && s < 8 ? "…" : ""), n});
        }
        double passo = linhas.size() > 8 ? 8.4 : 10, y = Y - (linhas.size() > 8 ? RAIO * .385 : passo * linhas.size() / 2 + 3);
        for (String[] s : linhas) {
            pequeno(p, s[0], X - 40, y, new int[]{96, 255, 110}, 1, a);
            pequeno(p, s[1], X - 35, y, BRANCO, -1, a);
            y += passo;
        }
        if (!mira.isEmpty()) {
            String s = Component.translatable("soulsend.roda.descartar").getString();
            p.cx(sobreJoga ? new int[]{96, 255, 110} : new int[]{24, 92, 36}, X - RAIO * .30, Y + RAIO * .43 - 7, RAIO * .60, 14, a);
            p.cx(sobreJoga ? ACESO : FUNDO, X - RAIO * .30 + 1, Y + RAIO * .43 - 6, RAIO * .60 - 2, 12, a);
            pequeno(p, s, X, Y + RAIO * .43 - 3, sobreJoga ? BRANCO : CLARO, 0, a);
        }
    }
    private static void pequeno(Papel p, String s, double x, double y, int[] c, int al, double a) {
        double e = .8;
        p.g.pose().pushPose();
        p.g.pose().translate(x, y, 0);
        p.g.pose().scale((float) e, (float) e, 1);
        p.escreve(s, 0, 0, c, al, a);
        p.g.pose().popPose();
    }
}
