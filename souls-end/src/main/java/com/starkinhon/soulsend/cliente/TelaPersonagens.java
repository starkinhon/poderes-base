package com.starkinhon.soulsend.cliente;

import static com.starkinhon.soulsend.cliente.Papel.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.lwjgl.glfw.GLFW;

import com.starkinhon.poderes.client.Keybinds;
import com.starkinhon.soulsend.Apertos;
import com.starkinhon.soulsend.Grupo;
import com.starkinhon.soulsend.Personagens;
import com.starkinhon.soulsend.cliente.Elencado.Golpe;

import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

/** Escolher o personagem (com o golpe marcado acontecendo atrás dele) e, na outra aba, o grupo. */
final class TelaPersonagens extends Screen {
    private record Alvo(double x, double y, double w, double h, String k, Runnable faz) {}

    private static boolean grupo;
    private static int atual = -1;
    private final List<Alvo> alvos = new ArrayList<>();
    private final Map<String, Long> mandou = new HashMap<>();
    private Papel p;
    private String sobre;
    private int antes, golpe, golpeAntes = -1;
    private double trocou = -9999, marcou, escolheu = -9999, escala = 1;

    TelaPersonagens() {
        super(Component.translatable("key.soulsend.personagens"));
        Elencado meu = Elencado.de(meu());
        if (meu != null) atual = meu.lugar();
        else if (atual < 0) atual = 0;
        antes = atual;
        marcou = Util.getMillis();
    }
    private static String meu() { return Minecraft.getInstance().player == null ? "" : Personagens.de(Minecraft.getInstance().player.getUUID()); }
    private static String txt(String k, Object... a) { return Component.translatable("soulsend.tela." + k, a).getString(); }

    @Override public boolean isPauseScreen() { return false; }
    @Override public void renderBackground(GuiGraphics g, int x, int y, float parcial) {}

    @Override public void render(GuiGraphics g, int mx, int my, float parcial) {
        g.flush();
        p = new Papel(g, true);
        escala = p.f;
        // quem está embaixo do mouse é o que foi desenhado por último ali
        Alvo a = acha(mx / escala, my / escala);
        sobre = a == null ? null : a.k;
        alvos.clear();
        if (grupo) grupo();
        else escolher();
        p.fim();
    }
    private Alvo acha(double x, double y) {
        for (int i = alvos.size() - 1; i >= 0; i--) {
            Alvo a = alvos.get(i);
            if (x >= a.x && x < a.x + a.w && y >= a.y && y < a.y + a.h) return a;
        }
        return null;
    }
    private boolean alvo(double x, double y, double w, double h, String k, Runnable faz) {
        alvos.add(new Alvo(x, y, w, h, k, faz));
        return k.equals(sobre);
    }
    private double ha(double t, double d) { return lim((p.t - t) / d); }

    @Override public boolean mouseClicked(double x, double y, int b) {
        Alvo a = b == 0 ? acha(x / escala, y / escala) : null;
        if (a == null) return super.mouseClicked(x, y, b);
        a.faz.run();
        return true;
    }
    @Override public boolean keyPressed(int k, int scan, int mods) {
        if (NoCliente.TELA.matches(k, scan)) {
            onClose();
            return true;
        }
        int n = Elencado.TODOS.get(atual).golpes().size();
        if (!grupo) switch (k) {
            case GLFW.GLFW_KEY_LEFT -> troca((atual + 5) % 6);
            case GLFW.GLFW_KEY_RIGHT -> troca((atual + 1) % 6);
            case GLFW.GLFW_KEY_UP -> marca((golpe + n - 1) % n);
            case GLFW.GLFW_KEY_DOWN -> marca((golpe + 1) % n);
            case GLFW.GLFW_KEY_ENTER, GLFW.GLFW_KEY_KP_ENTER -> joga();
            default -> { return super.keyPressed(k, scan, mods); }
        }
        else return super.keyPressed(k, scan, mods);
        return true;
    }

    private void botao(String s, double x, double y, double w, double h, int[][] r, String k, Runnable faz, boolean fraco) {
        boolean v = alvo(x, y, w, h, k, faz);
        int[] c = fraco ? new int[]{40, 38, 48} : v ? r[5] : r[4];
        double d = v ? 1 : 0;
        p.cx(TINTA, x - 2, y - 2, w + 4, h + 5);
        p.cx(mist(c, TINTA, .5), x, y + h - 1, w, 2);
        p.cx(c, x, y + d, w, h - 1 - d);
        p.cx(mist(c, BRANCO, .35), x, y + d, w, 1);
        p.escreve(s, x + w / 2, y + h / 2 - 3.4 + d * .6, fraco ? PAPEL : TINTA, 0, 1);
    }

    // ---------- escolher ----------

    private void troca(int i) {
        if (i == atual) return;
        antes = atual;
        atual = i;
        trocou = marcou = Util.getMillis();
        golpe = 0;
        golpeAntes = -1;
        toca("leque", -9);
    }
    private void marca(int j) {
        if (j == golpe) return;
        golpeAntes = golpe;
        golpe = j;
        marcou = Util.getMillis();
        toca("passa", -15);
    }
    private void joga() {
        String id = Elencado.TODOS.get(atual).id();
        if (meu().equals(id)) return;
        Apertos.escolhe(id);
        escolheu = Util.getMillis();
        toca("forca", -7);
    }
    private static String teclas(Golpe q) {
        if (q.slot() == Golpe.MINI) return TeclaMini.H.getTranslatedKeyMessage().getString().toUpperCase(java.util.Locale.ROOT);
        String s = Keybinds.nome(q.slot());
        return q.slot() >= 8 ? "Shift+" + s : q.segura() ? txt("segurar", s) : s;
    }

    private void escolher() {
        Elencado c = Elencado.TODOS.get(atual), a = Elencado.TODOS.get(antes);
        int[][] r = c.cor();
        double w = p.w, h = p.h, pt = ha(trocou, 460), ps = ha(marcou, 260);
        Golpe s = c.golpes().get(golpe);
        p.cx(TINTA, 0, 0, w, h);
        // a foto cobre a tela inteira, seja qual for o formato dela
        double z = (1.05 + .05 * Math.sin(p.t / 5200)) * Math.max(w / 640, h / 360), fw = 640 * z, fh = 360 * z, fx = (w - fw) * .62 + 6, fy = (h - fh) / 2;
        if (ps < 1 && golpeAntes >= 0 && pt >= 1) p.img(c.golpes().get(golpeAntes).cena(), fx, fy, fw, fh, 1);
        else if (pt < 1) p.img(a.golpes().get(0).cena(), fx, fy, fw, fh, 1);
        p.img(s.cena(), fx, fy, fw, fh, pt < 1 ? vai(pt) : vai(ps));
        for (int i = 0; i < 20; i++) p.cx(mist(r[0], TINTA, .5), i * 16, 0, 16, h, i < 12 ? .93 - .012 * i : .93 * (1 - (i - 11) / 9.2));
        for (int j = 0; j < 7; j++) p.cx(TINTA, 0, h - 70 + j * 10, w, 10, .12 + .1 * j);
        // quem você vai ser
        double e = passa(pt, 1.1), x = w - 162;
        if (pt < 1) p.corpo(a.pele(), a.fino(), antes, x - sai(pt) * 60, h - 8, 21, 18, a.pose(), new Jeito().a(1 - sai(pt * 1.6)).cor(a.cor()[4]));
        p.corpo(c.pele(), c.fino(), atual, x + (1 - e) * 90, h - 8 + Math.sin(p.t / 1100) * .6, 21, c.id().equals("mestre") ? -16 : 18, c.pose(), new Jeito().cor(r[5]).a(sai(pt * 2)));
        // nome e golpes
        double k = sai(pt);
        String nome = c.nome().getString();
        p.tit(nome, 18 - (1 - k) * 40, 31, nome.length() > 11 ? 8 : 10, r[5], -1, k);
        p.escreve(c.frase().getString(), 22 - (1 - k) * 26, 54, mist(r[6], BRANCO, .3), -1, k);
        int n = c.golpes().size();
        double alto = Math.min(21, (h - 184) / n);
        for (int j = 0; j < n; j++) {
            Golpe q = c.golpes().get(j);
            double y = 70 + j * alto, v = sai((p.t - trocou - 80 - j * 34) / 240), d = (1 - v) * 24, t = alto - 4;
            boolean on = j == golpe;
            int qual = j;
            if (alvo(14, y - 1, 262, alto, "g" + j, () -> marca(qual))) marca(j);
            if (on) p.rasgo(r[3], 12 - d, y - 1, 262 * lim(.35 + ps), alto, v * .95, j + 3);
            p.cx(TINTA, 17 - d, y, t + 2, t + 2, v);
            p.img(q.icone(), 18 - d, y + 1, t, t, v);
            if (v <= .4) continue;
            String tecla = teclas(q);
            double wt = p.larg(tecla);
            p.escreve(tecla, 44 - d, y + alto / 2 - 4.5, on ? mist(r[6], BRANCO, .5) : r[5], -1, v);
            p.escreve(q.nome().getString(), 44 + Math.max(30, wt + 7) + (q.segura() ? 6 : 0) - d, y + alto / 2 - 4.5, on ? BRANCO : new int[]{214, 214, 224}, -1, v);
        }
        List<String> l = p.quebra(s.desc().getString(), 262);
        for (int i = 0; i < Math.min(3, l.size()); i++) p.escreve(l.get(i), 18, 70 + n * alto + 5 + i * 10, mist(r[6], BRANCO, .55), -1, ps);
        // a fila dos seis
        for (Elencado q : Elencado.TODOS) {
            int i = q.lugar();
            boolean on = i == atual, v = alvo(22 + i * 47, h - 77, 40, 77, "c" + i, () -> troca(i));
            double X = 42 + i * 47;
            p.cx(TINTA, X - 15, h - 7, 30, 3, .7);
            p.corpo(q.pele(), q.fino(), i, X, h - 5 - (on ? 5 : v ? 3 : 0), 5.6, 18, Elencado.PARADO, new Jeito().fio(2).cor(on ? q.cor()[6] : v ? q.cor()[5] : TINTA).sombra(on ? 0 : v ? .15 : .5));
            if (on) for (int m = 0; m < 4; m++) p.cx(q.cor()[5], X - 4 + m, h - 77 + m + Math.sin(p.t / 300) * 1.2, 8 - m * 2, 1);
        }
        botao(txt(meu().equals(c.id()) ? "e_voce" : "jogar", nome), w - 176, h - 36, 160, 24, r, "jogar", this::joga, false);
        double b = (p.t - escolheu) / 520;
        if (b < 1) p.cx(r[6], 0, 0, w, h, .75 * (1 - b) * (1 - b));
        abas(r);
    }
    private void abas(int[][] r) {
        for (int i = 0; i < 2; i++) {
            boolean deGrupo = i == 1, on = deGrupo == grupo;
            double x = p.w - 162 + i * 82;
            boolean v = alvo(x, 10, 74, 15, "aba" + i, () -> {
                if (grupo == deGrupo) return;
                grupo = deGrupo;
                toca("liga", -14);
            });
            p.cx(TINTA, x, 10, 74, 15, .82);
            if (on) p.cx(r[4], x, 23, 74, 2);
            p.escreve(txt(deGrupo ? "grupo" : "personagem"), x + 37, 13.5, on ? BRANCO : v ? r[6] : CINZA, 0, 1);
            if (deGrupo && !Grupo.convite.isEmpty()) p.cx(new int[]{255, 80, 80}, x + 66, 8, 6, 6);
        }
    }

    // ---------- grupo ----------

    private record Pessoa(String nome, Elencado quem, PlayerSkin pele) {
        ResourceLocation rosto() { return quem != null ? quem.pele() : pele.texture(); }
        boolean fino() { return quem != null ? quem.fino() : pele.model() == PlayerSkin.Model.SLIM; }
        String dele() { return quem != null ? quem.nome().getString() : txt("sem"); }
        int[] cor() { return quem != null ? quem.cor()[5] : CINZA; }
    }
    private static Pessoa pessoa(PlayerInfo i) { return new Pessoa(i.getProfile().getName(), Elencado.de(Personagens.de(i.getProfile().getId())), i.getSkin()); }

    private void grupo() {
        int[][] r = Elencado.TODOS.get(atual).cor();
        double w = p.w, h = p.h, meio = (h - 360) / 2;
        List<Pessoa> gente = new ArrayList<>(), fora = new ArrayList<>();
        List<String> meus = Grupo.meus;
        String convite = Grupo.convite;
        var eu = minecraft.player;
        if (minecraft.getConnection() != null) for (PlayerInfo i : minecraft.getConnection().getListedOnlinePlayers()) {
            Pessoa q = pessoa(i);
            if (i.getProfile().getId().equals(eu.getUUID())) gente.add(0, q);
            else (meus.contains(q.nome) ? gente : fora).add(q);
        }
        fora.sort(Comparator.comparing(q -> q.nome.toLowerCase(java.util.Locale.ROOT)));
        p.cx(TINTA, 0, 0, w, h);
        double z = Math.max(w / 640, h / 360);
        p.img(Elencado.TODOS.get(atual).golpes().get(0).cena(), -20 * z, -12 * z, 680 * z, 384 * z, .55);
        for (int j = 0; j < 18; j++) p.cx(mist(r[0], TINTA, .4), 0, j * h / 18, w, h / 18, .5 + .022 * j);
        p.tit(txt("grupo"), 16, 30, 9, r[5], -1, 1);
        p.escreve(txt("juntos", Math.max(1, gente.size()), Grupo.MAX), 20, 52, mist(r[6], BRANCO, .4), -1, 1);
        double y = 236 + meio, passo = (w - 244) / 6;
        for (int i = 0; i < 6; i++) {
            double x = 52 + i * passo;
            p.cx(TINTA, x - 24, y - 1, 48, 4, .8);
            if (i >= gente.size()) {
                Elencado f = Elencado.TODOS.get(0);
                p.corpo(f.pele(), false, 0, x, y, 12.6, 16, Elencado.PARADO, new Jeito().fio(2).cor(mist(r[2], CINZA, .3)).sombra(1).a(.5).resp(.5));
                p.escreve(txt("vazio"), x, y + 8, CINZA, 0, 1);
                continue;
            }
            Pessoa q = gente.get(i);
            p.corpo(q.rosto(), q.fino(), i, x, y, 12.6, 16, i == 0 && q.quem != null ? q.quem.pose() : Elencado.PARADO, new Jeito().cor(q.cor()));
            p.escreve(q.nome, x, y + 8, BRANCO, 0, 1);
            p.escreve(q.dele(), x, y + 19, q.cor(), 0, 1);
        }
        double X = w - 190;
        p.escreve(txt("no_mundo"), X, 84, r[6], -1, 1);
        boolean cheio = gente.size() >= Grupo.MAX;
        int cabe = (int) Math.max(1, (h - 150) / 27);
        for (int i = 0; i < Math.min(cabe, fora.size()); i++) {
            Pessoa q = fora.get(i);
            double yy = 100 + i * 27;
            boolean ja = mandou.getOrDefault(q.nome, 0L) > Util.getMillis();
            p.cx(TINTA, X - 6, yy - 3, 184, 24, .78);
            p.cabeca(q.rosto(), X, yy + 1, 16);
            p.escreve(minecraft.font.plainSubstrByWidth(q.nome, 86), X + 23, yy + 1, BRANCO, -1, 1);
            p.escreve(q.dele(), X + 23, yy + 11, q.cor(), -1, 1);
            if (!cheio) botao(txt(ja ? "enviado" : "convidar"), X + 112, yy + 1, 60, 15, r, "f" + i, () -> {
                if (ja) return;
                mandou.put(q.nome, Util.getMillis() + 15000);
                Apertos.grupo(0, q.nome);
                toca("liga", -10);
            }, ja);
        }
        if (fora.isEmpty()) p.escreve(txt(gente.size() > 1 ? "todos" : "ninguem"), X, 102, CINZA, -1, 1);
        if (!convite.isEmpty()) {
            String s = txt("chamou", convite);
            double yc = 288 + meio, bx = Math.max(190, 34 + p.larg(s));
            p.rasgo(r[3], 0, yc - 8, bx + 200, 34, .96, 7);
            p.escreve(s, 20, yc + 5, BRANCO, -1, 1);
            botao(txt("aceitar"), bx, yc + 1, 66, 16, r, "sim", () -> {
                Apertos.grupo(1, convite);
                toca("sobe", -8);
            }, false);
            botao(txt("recusar"), bx + 76, yc + 1, 66, 16, r, "nao", () -> {
                Apertos.grupo(2, convite);
                toca("fecha", -10);
            }, true);
        }
        if (gente.size() > 1) botao(txt("sair"), w - 116, h - 34, 100, 18, r, "sair", () -> {
            Apertos.grupo(3, "");
            toca("fecha", -8);
        }, true);
        abas(r);
    }
}
