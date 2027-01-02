package com.starkinhon.soulsend.cliente;

import org.joml.Matrix4f;
import org.joml.Vector4f;

import com.mojang.blaze3d.systems.RenderSystem;
import com.starkinhon.poderes.client.teatro.Teatro;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;

/** O que o Fim fala no final do agarrão, em cima da cabeça dele. As medidas são as da prévia (golpes/fala.js); a frase já vem pintada de lá. */
final class Fala {
    private Fala() {}

    private static final ResourceLocation CANSEI = Elencado.tex("fala_cansei");
    /** Da imagem: pontos de tela por pixel de letra, e quantos pixels de letra ela tem com a folga do brilho. */
    private static final int C = 8, L = 94, A = 18;
    private static final double DE = 1.95, ATE = 4.01;
    private static final Matrix4f OLHO = new Matrix4f(), LENTE = new Matrix4f();
    private static Vec3 onde = Vec3.ZERO;

    static void camera(RenderLevelStageEvent e) {
        if (e.getStage() != RenderLevelStageEvent.Stage.AFTER_SKY) return;
        OLHO.set(e.getModelViewMatrix());
        LENTE.set(e.getProjectionMatrix());
        onde = e.getCamera().getPosition();
    }
    /** Onde esse ponto cai na tela: x e y de -1 a 1, z = a distância, w = a lente. null = atrás de quem olha. */
    static Vector4f naTela(Vec3 ponto) {
        Vec3 p = ponto.subtract(onde);
        Vector4f v = OLHO.transform(new Vector4f((float) p.x, (float) p.y, (float) p.z, 1));
        float longe = -v.z;
        if (longe < .1) return null;
        LENTE.transform(v);
        return new Vector4f(v.x / v.w, v.y / v.w, longe, LENTE.m11());
    }
    static void desenha(GuiGraphics g, DeltaTracker d) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null) return;
        for (Teatro.EmCena q : Teatro.quemFaz("fim", "quebra", d.getGameTimeDeltaPartialTick(true))) {
            double x = Mth.clamp((q.t() - ATE) / .5, 0, 1), f = q.t() < DE ? 0 : 1 - x * x * (3 - 2 * x);
            if (f < .02) continue;
            Vec3 p = q.pes().add(0, 2.63 + .3 * (1 - f), 0).subtract(onde);
            Vector4f v = OLHO.transform(new Vector4f((float) p.x, (float) p.y, (float) p.z, 1));
            double longe = -v.z;
            if (longe < .1 || longe > 60) continue;
            LENTE.transform(v);
            double w = g.guiWidth(), h = g.guiHeight(), px = mc.getWindow().getGuiScale();
            // de longe não fica menor que dá pra ler, de perto não toma a tela
            double e = Math.min(Mth.clamp(.03 * LENTE.m11() * h / 2 / longe, 1.4 / px, 5 * h / 540), w * .94 / L);
            double l = L * e, a = A * e, ex = Mth.clamp((v.x / v.w * .5 + .5) * w - l / 2, 0, w - l), ey = Math.max(4 - 2.5 * e, (.5 - v.y / v.w * .5) * h - a + 5 * e);
            g.pose().pushPose();
            g.pose().translate(ex, ey, 0);
            g.pose().scale((float) (e / C), (float) (e / C), 1);
            RenderSystem.enableBlend();
            g.setColor(1, 1, 1, (float) f);
            g.blit(CANSEI, 0, 0, 0, 0, L * C, A * C, L * C, A * C);
            g.flush();
            g.setColor(1, 1, 1, 1);
            g.pose().popPose();
        }
    }
}
