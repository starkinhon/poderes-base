package com.starkinhon.soulsend.cliente;

import java.util.List;
import java.util.Map;

import org.joml.Vector4f;

import com.starkinhon.soulsend.Lutador;
import com.starkinhon.soulsend.Ocultos;
import com.starkinhon.soulsend.Recados;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.FastColor;
import net.minecraft.util.Mth;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/** As falas de quem luta sozinho, no mesmo jeito do "Cansei de você" do Fim ({@link Fala}): a frase inteira de uma vez, sem caixa e sem nome, na cor dele. */
final class Balao {
    private Balao() {}

    /** Da esquerda pra direita, o contorno e o brilho. */
    private record Cor(int de, int pra, int fundo, int brilho) {}
    private static final Map<String, Cor> CORES = Map.of(
            "fim", new Cor(0x5CFF60, 0x1C7A2C, 0x031A08, 0x3CFF50), "clarao", new Cor(0xF4FCFF, 0x2E8CFF, 0x04102A, 0x3AA0FF), "vanguarda", new Cor(0xFFFFFF, 0x86B6D8, 0x141C28, 0xB4D8F0),
            "mestre", new Cor(0x74F2FF, 0x2C5CF0, 0x050C30, 0x2C8CFF), "trapaceiro", new Cor(0xF2CC58, 0x2C9A5C, 0x06180E, 0x38B070), "dama", new Cor(0xC8F6FF, 0xB08CF4, 0x1A1034, 0xB9A0FF));
    private static final int LINHA = 150, SOME = 10;
    private static final double LONGE = 48;

    private static int dura(String s) { return Mth.clamp(44 + s.length() * 2, 60, 100); }

    static void desenha(GuiGraphics g, DeltaTracker d) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || Recados.DITAS.isEmpty() || mc.options.hideGui) return;
        float parcial = d.getGameTimeDeltaPartialTick(true);
        long agora = mc.level.getGameTime();
        Recados.DITAS.values().removeIf(x -> agora < x.desde() || agora - x.desde() > 130);
        for (var q : List.copyOf(Recados.DITAS.entrySet())) {
            if (!(mc.level.getEntity(q.getKey()) instanceof Lutador l) || !l.isAlive() || Ocultos.visto(l) && !Ocultos.amigo(l, mc.player)) continue;
            String s = I18n.get("soulsend.fala." + q.getValue().chave());
            double t = agora - q.getValue().desde() + parcial, x = Mth.clamp((t - dura(s)) / SOME, 0, 1), f = 1 - x * x * (3 - 2 * x);
            if (f < .04) continue;
            uma(g, mc, l, s, f, parcial);
        }
    }
    private static void uma(GuiGraphics g, Minecraft mc, Lutador l, String s, double f, float parcial) {
        Vec3 pe = l.getPosition(parcial), olho = mc.gameRenderer.getMainCamera().getPosition(), cabeca = pe.add(0, 1.7, 0);
        if (olho.distanceTo(cabeca) > LONGE || mc.level.clip(new ClipContext(olho, cabeca, ClipContext.Block.VISUAL, ClipContext.Fluid.NONE, l)).getType() != HitResult.Type.MISS) return;
        Vector4f v = Fala.naTela(pe.add(0, 2.63 + .3 * (1 - f), 0));
        if (v == null) return;
        Font letra = mc.font;
        double w = g.guiWidth(), h = g.guiHeight(), px = mc.getWindow().getGuiScale(), e = Mth.clamp(.03 * v.w * h / 2 / v.z, 1.4 / px, 5 * h / 540);
        // em duas linhas parecidas, sem palavra sozinha embaixo
        int inteira = letra.width(s);
        List<String> linhas = letra.getSplitter().splitLines(s, inteira <= LINHA ? LINHA : Math.max(LINHA * 2 / 3, inteira / 2 + 18), net.minecraft.network.chat.Style.EMPTY).stream().map(net.minecraft.network.chat.FormattedText::getString).map(String::strip).toList();
        int largo = linhas.stream().mapToInt(letra::width).max().orElse(1), alto = linhas.size() * 10;
        Cor c = CORES.getOrDefault(l.personagem(), CORES.get("vanguarda"));
        int a = (int) (255 * f);
        g.pose().pushPose();
        g.pose().translate(Mth.clamp((v.x * .5 + .5) * w, largo * e / 2 + 3, Math.max(largo * e / 2 + 3, w - largo * e / 2 - 3)), Math.max(4, (.5 - v.y * .5) * h - alto * e), 0);
        g.pose().scale((float) e, (float) e, 1);
        for (int i = 0; i < linhas.size(); i++) {
            String q = linhas.get(i);
            int n = letra.width(q), x = -n / 2, y = i * 10;
            // brilho, sombra, contorno e a letra por cima
            int luz = FastColor.ARGB32.color(Math.max(8, a * 26 / 255), c.brilho), escuro = FastColor.ARGB32.color(Math.max(8, a), c.fundo);
            for (int dx = -3; dx <= 3; dx++) for (int dy = -3; dy <= 3; dy++) if (dx * dx + dy * dy <= 10 && dx * dx + dy * dy > 2) g.drawString(letra, q, x + dx, y + dy, luz, false);
            for (int dx = -1; dx <= 1; dx++) for (int dy = -1; dy <= 2; dy++) if (dx != 0 || dy != 0) g.drawString(letra, q, x + dx, y + dy, escuro, false);
            MutableComponent cor = Component.empty();
            int anda = 0;
            for (int p : q.codePoints().toArray()) {
                String um = Character.toString(p);
                float k = (x + largo / 2f + anda) / largo;
                anda += letra.width(um);
                cor.append(Component.literal(um).withColor(FastColor.ARGB32.lerp(Mth.clamp(k, 0, 1), c.de, c.pra) & 0xFFFFFF));
            }
            g.drawString(letra, cor, x, y, FastColor.ARGB32.color(Math.max(8, a), 0xFFFFFF), false);
        }
        g.flush();
        g.pose().popPose();
    }
}
