package com.starkinhon.soulsend.cliente;

import static com.starkinhon.soulsend.cliente.Papel.*;

import com.starkinhon.soulsend.Apertos;
import com.starkinhon.soulsend.Personagens;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;

/** O duelo de apertar E da Dama: a própria fita de vidro esticada entre os dois, e a racha anda pro lado de quem está perdendo. */
final class HudDuelo {
    private HudDuelo() {}
    private static final double RODADA = 2000, FICA = 1900;
    private static final int[] GELO = {190, 236, 255}, VERDE = {96, 255, 110};
    private static final double[] RACHA = new double[13];
    static { for (int j = 0; j < 13; j++) RACHA[j] = (hash(j * 2, 5, 0) - .5) * 9 + (j % 2 == 1 ? 3 : -3); }

    private static Apertos.Duelo visto;
    private static double comecou, virou, fim, bateuD, bateuF, meio = .5;

    private static void le(double t) {
        Apertos.Duelo d = Apertos.duelo();
        if (d == null || d.equals(visto)) return;
        Apertos.Duelo a = visto;
        visto = d;
        if (a == null || a.venceu() > 0 || a.dama() != d.dama() || a.outro() != d.outro()) {
            comecou = virou = t;
            fim = 0;
            bateuD = bateuF = -9999;
            meio = .5;
        } else if (a.rodada() != d.rodada() && d.venceu() == 0) {
            virou = t;
            toca("skill", -12);
        }
        if (a != null && a.rodada() == d.rodada()) {
            if (d.d() > a.d()) bateuD = t;
            if (d.f() > a.f()) bateuF = t;
            if (d.d() + d.f() > a.d() + a.f()) toca("clica", -12, d.d() > a.d() ? 1.1 : .9);
        }
        if (d.venceu() > 0) {
            fim = t;
            toca(d.venceu() == 2 ? "forcadv" : "aco", -6);
        }
    }

    static void desenha(GuiGraphics g, DeltaTracker tempo) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) return;
        Papel p = new Papel(g, true);
        le(p.t);
        Apertos.Duelo u = visto;
        if (u == null || Apertos.duelo() == null || u.venceu() > 0 && p.t - fim > FICA) {
            if (u != null && u.venceu() > 0) Apertos.esqueceDuelo();
            visto = Apertos.duelo() == null ? null : visto;
            p.fim();
            return;
        }
        boolean acabou = u.venceu() > 0, escapou = u.venceu() == 2, souDama = u.dama() == mc.player.getId();
        Entity outro = mc.level.getEntity(u.outro());
        boolean roubada = mc.level.getEntity(u.dama()) instanceof AbstractClientPlayer q0 && Personagens.de(q0.getUUID()).equals("fim");
        int[] GELO = roubada ? VERDE : HudDuelo.GELO;
        Elencado dama = Elencado.de(roubada ? "fim" : "dama"), dele = outro instanceof AbstractClientPlayer q ? Elencado.de(Personagens.de(q.getUUID())) : null;
        int[] cor = dele == null || dele.id().equals("fim") ? VERDE : dele.cor()[5], funda = mist(cor, TINTA, .68), media = mist(cor, TINTA, .42);
        String nome = dele != null ? dele.nome().getString() : outro == null ? "?" : outro.getName().getString();
        double w = p.w, h = p.h, k = p.t - comecou, some = acabou ? 1 - lim((p.t - fim - FICA + 350) / 350) : 1;

        // a visão de quem está sem ar fecha no ritmo do coração
        double an = lim(k / 10000), ba = 1.1 * k / 1000 + .075 * (k / 1000) * (k / 1000), forte = acabou ? 0 : (souDama ? .35 : 1) * (.3 + .6 * an + .18 * Math.exp(-(ba % 1) * 5));
        if (forte > 0) for (int m = 0; m < 9; m++) {
            double q = (9 - m) * (souDama ? 5 : 8), al = forte * .14;
            int[] c = {60, 0, 12};
            p.cx(c, 0, 0, w, q, al);
            p.cx(c, 0, h - q, w, q, al);
            p.cx(c, 0, q, q * 1.5, h - q * 2, al);
            p.cx(c, w - q * 1.5, q, q * 1.5, h - q * 2, al);
        }
        meio = mix(meio, acabou ? escapou ? 0 : 1 : lim(.5 + (u.d() - u.f()) * .055, .08, .92), 1 - Math.pow(.84, tempo.getRealtimeDeltaTicks() * 3));
        double x0 = w / 2 - 202, larga = 404, y = h - 76, alto = 26, X = x0 + larga * meio, bd = Math.exp(-(p.t - bateuD) / 70), bf = Math.exp(-(p.t - bateuF) / 70), des = acabou ? lim((p.t - fim) / 420) : 0;
        for (int j = 0; j < alto; j += 2) {
            double on = Math.sin(j * .5 + p.t / 260) * .8, m = X + RACHA[j / 2] * (1 + bd * .3 + bf * .3), ld = Math.max(0, m - x0 - 1), lf = Math.max(0, x0 + larga - m - 1);
            boolean topo = j < 4, pe = j > alto - 5;
            p.cx(TINTA, x0 - 3 + on, y + j - (j > 0 ? 0 : 2), larga + 6, 2 + (j > 0 ? 0 : 2) + (j > alto - 3 ? 3 : 0), .88 * some);
            if (!escapou) p.cx(topo ? BRANCO : pe ? new int[]{92, 160, 216} : mist(new int[]{128, 206, 246}, BRANCO, .22 + .3 * bd + .15 * Math.sin(j * .7 + p.t / 300)), x0 + on, y + j, ld, 2, .94 * some);
            if (u.venceu() != 1) p.cx(topo ? mist(cor, BRANCO, .55) : pe ? funda : mist(media, cor, lim(.18 + .45 * bf + .12 * Math.sin(j * .9 - p.t / 210))), m + 1, y + j, lf, 2, .96 * some);
            if (acabou) continue;
            p.cx(BRANCO, m - 1, y + j, 2.4, 2);
            if (j % 6 == 2) {
                double s = hash(j, 3, 0) * 26 + 6 + bd * 8;
                p.cx(BRANCO, m - s, y + j, s * .7, .8, .75);
                p.cx(mist(cor, TINTA, .88), m + 3, y + j, hash(j, 4, 0) * 24 + 8 + bf * 8, 1, .8);
            }
        }
        double rx = x0 + (p.t / 2600 % 1) * larga;
        if (rx < X - 14 && !escapou) for (int j = 2; j < alto - 3; j += 2) p.cx(BRANCO, rx - j * .5, y + j, 7, 2, .5 * some);
        if (!acabou) for (int m = 0; m < 9; m++) {
            double q = (p.t / 340 + hash(m, 8, 0)) % 1;
            boolean d = m % 2 == 1;
            p.cx(d ? cor : GELO, X + (d ? 1 : -1) * (3 + q * 24), y + alto / 2 + (hash(m, 9, 0) - .5) * 34 * q - 4 * q, 2, 2, (1 - q) * (.3 + (d ? bf : bd)));
        }
        else if (des < 1) for (int m = 0; m < 46; m++) {
            double ld = (hash(m, 1, 0) - .5) * larga * .95, t = 3 - 2 * des;
            p.cx(escapou ? m % 3 > 0 ? GELO : BRANCO : m % 3 > 0 ? funda : cor, X + ld * (.3 + des) + (escapou ? larga * .45 : -larga * .45), y + alto / 2 + (hash(m, 2, 0) - .6) * 90 * des + 40 * des * des, t, t, 1 - des);
        }
        ResourceLocation rosto = dele != null ? dele.pele() : outro instanceof AbstractClientPlayer q ? q.getSkin().texture() : null;
        ponta(p, dama.pele(), x0 - 30, y, dama.nome().getString(), u.d(), souDama, bd, GELO);
        ponta(p, rosto, x0 + larga + 30, y, nome, u.f(), !souDama, bf, cor);
        // as cinco rodadas
        for (int i = 0; i < 5; i++) {
            double x = w / 2 - 78 + i * 32;
            p.cx(TINTA, x - 1, y - 13, 30, 7);
            p.cx(new int[]{48, 46, 58}, x, y - 12, 28, 5);
            if (i < u.ganhas()) p.cx(GELO, x, y - 12, 28, 5);
            else if (i == u.ganhas() && escapou) p.cx(cor, x, y - 12, 28, 5);
            else if (i == u.ganhas() && !acabou) p.cx(BRANCO, x, y - 12, 28 * lim((p.t - virou) / RODADA), 5);
        }
        String s = acabou ? Component.translatable(escapou ? "soulsend.duelo.escapou" : "soulsend.duelo.dama", nome).getString() : k < 500 ? Component.translatable("soulsend.duelo.prepara").getString() : u.rodada() > 0 && p.t - virou < 620 ? Component.translatable("soulsend.duelo.segurou").getString() : "";
        if (!s.isEmpty()) p.tit(s, w / 2, y - 40, acabou ? 9 : 7, acabou && escapou ? cor : GELO, 0, some);
        if (!acabou) {
            // a tecla, que afunda a cada aperto
            boolean ap = p.t - (souDama ? bateuD : bateuF) < 70 || k < 500 && p.t % 240 < 110;
            double ex = w / 2 - 17, ey = y + 36, d = ap ? 3 : 0;
            p.cx(TINTA, ex - 2, ey - 1 + d, 38, ap ? 25 : 28);
            if (!ap) p.cx(new int[]{136, 142, 164}, ex, ey + 20, 34, 5);
            p.cx(PAPEL, ex, ey + 1 + d, 34, 20);
            p.cx(BRANCO, ex, ey + 1 + d, 34, 2);
            p.cx(TINTA, ex + 12, ey + 4.5 + d, 3, 13);
            for (int m = 0; m < 3; m++) p.cx(TINTA, ex + 12, ey + 4.5 + d + m * 5, m == 1 ? 8 : 10, 3);
        }
        p.fim();
    }
    private static void ponta(Papel p, ResourceLocation rosto, double x, double y, String nome, int n, boolean eu, double bate, int[] cor) {
        p.cabeca(rosto, x - 16 * (1 + .05 * bate), y - 5 - bate, 32 * (1 + .05 * bate));
        p.escreve(nome, x, y + 34, eu ? BRANCO : CINZA, 0, 1, TINTA);
        p.tit(String.valueOf(n), x, y - 24 - bate * 2, 7, cor, 0, 1);
    }
    static boolean naTela() { return visto != null && Apertos.duelo() != null; }
    static void esquece() { visto = null; }
}
