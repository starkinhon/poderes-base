package com.starkinhon.soulsend.cliente;

import org.joml.Matrix4f;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat;

import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;

/**
 * O pincel das telas, com as mesmas contas da prévia aprovada: nela tudo foi desenhado em 640x360 com três pixels por unidade, e aqui a
 * mesma tela cresce até caber na janela. Cor = {r, g, b}.
 */
final class Papel {
    static final int[] TINTA = {14, 13, 18}, PAPEL = {250, 246, 238}, BRANCO = {255, 255, 255}, CINZA = {150, 150, 160};
    static ShaderInstance boneco;

    final GuiGraphics g;
    final Font fonte = Minecraft.getInstance().font;
    /** A janela em unidades da prévia, e quantos pixels de verdade tem cada unidade. */
    final double w, h, f, px;
    final double t = Util.getMillis();

    /** cabe: a tela inteira é contada em 640x360; sem isso vale o tamanho de GUI do jogador (o HUD). */
    Papel(GuiGraphics g, boolean cabe) {
        this.g = g;
        f = cabe ? Math.min(g.guiWidth() / 640., g.guiHeight() / 360.) : 1;
        w = g.guiWidth() / f;
        h = g.guiHeight() / f;
        px = f * Minecraft.getInstance().getWindow().getGuiScale();
        g.pose().pushPose();
        g.pose().scale((float) f, (float) f, 1);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
    }
    void fim() {
        g.flush();
        g.pose().popPose();
    }

    // ---------- contas ----------

    static double lim(double v, double a, double b) { return Math.max(a, Math.min(b, v)); }
    static double lim(double v) { return lim(v, 0, 1); }
    static double mix(double a, double b, double t) { return a + (b - a) * t; }
    static double sai(double t) { return 1 - Math.pow(1 - lim(t), 3); }
    static double vai(double t) { t = lim(t); return t * t * (3 - 2 * t); }
    static double passa(double t, double k) { t = lim(t) - 1; return 1 + (k + 1) * t * t * t + k * t * t; }
    static double hash(int x, int y, int s) {
        int h = x * 374761393 + y * 668265263 + s * 982451653;
        h = (h ^ h >>> 13) * 1274126177;
        return ((h ^ h >>> 16) & 0xffffffffL) / 4294967295.;
    }
    static int[] mist(int[] a, int[] b, double t) { return new int[]{(int) mix(a[0], b[0], t), (int) mix(a[1], b[1], t), (int) mix(a[2], b[2], t)}; }
    private static int argb(int[] c, double a) { return (int) Math.round(255 * lim(a)) << 24 | c[0] << 16 | c[1] << 8 | c[2]; }
    /** Sete tons da mesma cor, do quase preto ao quase branco. */
    static int[][] rampa(double h, double s) {
        int t = h > 200 && h < 300 ? 1 : -1;
        double k = s / .55;
        double[][] l = {{14 * t, .45, .07}, {10 * t, .5, .16}, {6 * t, .5, .27}, {0, .5, .4}, {-6 * t, .55, .56}, {-12 * t, .65, .73}, {-18 * t, .7, .89}};
        int[][] r = new int[7][];
        for (int i = 0; i < 7; i++) r[i] = hsl(h + l[i][0], Math.min(1, l[i][1] * k), l[i][2]);
        return r;
    }
    private static int[] hsl(double h, double s, double l) {
        h = (h % 360 + 360) % 360;
        double a = s * Math.min(l, 1 - l);
        int[] r = new int[3], n = {0, 8, 4};
        for (int i = 0; i < 3; i++) {
            double k = (n[i] + h / 30) % 12;
            r[i] = (int) (255 * (l - a * Math.max(-1, Math.min(Math.min(k - 3, 9 - k), 1))));
        }
        return r;
    }
    double noPixel(double v) { return Math.round(v * px) / px; }

    // ---------- formas ----------

    void cx(int[] c, double x, double y, double w, double h) { cx(c, x, y, w, h, 1); }
    void cx(int[] c, double x, double y, double w, double h, double a) {
        if (w <= 0 || h <= 0 || a <= .003) return;
        // peça grande encosta na vizinha; a pequena mantém sempre a mesma grossura
        float x0 = (float) noPixel(x), y0 = (float) noPixel(y), x1 = (float) (w >= 4 ? noPixel(x + w) : x0 + Math.max(1, Math.round(w * px)) / px), y1 = (float) (h >= 4 ? noPixel(y + h) : y0 + Math.max(1, Math.round(h * px)) / px);
        int k = argb(c, a);
        Matrix4f m = g.pose().last().pose();
        VertexConsumer b = g.bufferSource().getBuffer(RenderType.gui());
        b.addVertex(m, x0, y0, 0).setColor(k);
        b.addVertex(m, x0, y1, 0).setColor(k);
        b.addVertex(m, x1, y1, 0).setColor(k);
        b.addVertex(m, x1, y0, 0).setColor(k);
    }
    /** Pincelada: um dos lados é quebrado em degraus de dois pixels, sempre os mesmos. */
    void rasgo(int[] c, double x, double y, double w, double h, double a, int sem) {
        for (int j = 0; j < h; j += 2) cx(c, x, y + j, w - Math.round(hash(j >> 1, sem, 0) * 5 + hash(j >> 3, sem, 2) * 7), 2, a);
    }
    void img(ResourceLocation q, double x, double y, double w, double h, double a) { img(q, x, y, w, h, 0, 0, 1, 1, a); }
    void img(ResourceLocation q, double x, double y, double w, double h, double u0, double v0, double u1, double v1, double a) {
        if (a <= .003) return;
        g.flush();
        RenderSystem.setShader(GameRenderer::getPositionTexColorShader);
        RenderSystem.setShaderTexture(0, q);
        retrato(noPixel(x), noPixel(y), Math.round(w * px) / px, Math.round(h * px) / px, u0, v0, u1, v1, a);
    }
    private void retrato(double x, double y, double w, double h, double u0, double v0, double u1, double v1, double a) {
        RenderSystem.enableBlend();
        int k = argb(BRANCO, a);
        Matrix4f m = g.pose().last().pose();
        BufferBuilder b = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
        b.addVertex(m, (float) x, (float) y, 0).setUv((float) u0, (float) v0).setColor(k);
        b.addVertex(m, (float) x, (float) (y + h), 0).setUv((float) u0, (float) v1).setColor(k);
        b.addVertex(m, (float) (x + w), (float) (y + h), 0).setUv((float) u1, (float) v1).setColor(k);
        b.addVertex(m, (float) (x + w), (float) y, 0).setUv((float) u1, (float) v0).setColor(k);
        BufferUploader.drawWithShader(b.buildOrThrow());
    }

    /**
     * Imagem redonda girada no próprio eixo. varre = quanto do círculo já foi traçado, a partir do alto; soma = luz, que só clareia. tam é o lado
     * inteiro da imagem.
     */
    void gira(ResourceLocation q, double x, double y, double tam, double giro, double a, double varre, boolean soma) {
        for (; a > .003 && varre > 0; a -= 1) {
            g.flush();
            RenderSystem.enableBlend();
            if (soma) RenderSystem.blendFunc(com.mojang.blaze3d.platform.GlStateManager.SourceFactor.SRC_ALPHA, com.mojang.blaze3d.platform.GlStateManager.DestFactor.ONE);
            RenderSystem.setShader(GameRenderer::getPositionTexColorShader);
            RenderSystem.setShaderTexture(0, q);
            int k = argb(BRANCO, a), n = (int) Math.ceil(64 * lim(varre));
            Matrix4f m = g.pose().last().pose();
            BufferBuilder b = Tesselator.getInstance().begin(VertexFormat.Mode.TRIANGLES, DefaultVertexFormat.POSITION_TEX_COLOR);
            for (int i = 0; i < n; i++) {
                double c = -Math.PI / 2 + Math.PI * 2 * lim(varre) * i / n, d = -Math.PI / 2 + Math.PI * 2 * lim(varre) * (i + 1) / n;
                b.addVertex(m, (float) x, (float) y, 0).setUv(.5f, .5f).setColor(k);
                for (double v : new double[]{d, c}) b.addVertex(m, (float) (x + Math.cos(v) * tam / 2), (float) (y + Math.sin(v) * tam / 2), 0).setUv((float) (.5 + .5 * Math.cos(v - giro)), (float) (.5 + .5 * Math.sin(v - giro))).setColor(k);
            }
            BufferUploader.drawWithShader(b.buildOrThrow());
            RenderSystem.defaultBlendFunc();
        }
    }
    void disco(int[] c, double x, double y, double r, double a) { disco(c, x, y, r, a, a); }
    /** a = no meio, fora = na beirada. */
    void disco(int[] c, double x, double y, double r, double a, double fora) {
        if (a <= .003 || r <= 0) return;
        g.flush();
        RenderSystem.enableBlend();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        Matrix4f m = g.pose().last().pose();
        BufferBuilder b = Tesselator.getInstance().begin(VertexFormat.Mode.TRIANGLES, DefaultVertexFormat.POSITION_COLOR);
        for (int i = 0; i < 48; i++) {
            b.addVertex(m, (float) x, (float) y, 0).setColor(argb(c, a));
            for (int j = 1; j >= 0; j--) b.addVertex(m, (float) (x + Math.cos((i + j) * Math.PI / 24) * r), (float) (y + Math.sin((i + j) * Math.PI / 24) * r), 0).setColor(argb(c, fora));
        }
        BufferUploader.drawWithShader(b.buildOrThrow());
    }
    /** Um fio de luz passando pelos pontos {x, y}; n = quantos pontos já apareceram. */
    void fio(double[][] l, int n, double grossura, int[] c, double a) {
        if (a <= .003 || n < 2) return;
        g.flush();
        RenderSystem.enableBlend();
        RenderSystem.blendFunc(com.mojang.blaze3d.platform.GlStateManager.SourceFactor.SRC_ALPHA, com.mojang.blaze3d.platform.GlStateManager.DestFactor.ONE);
        RenderSystem.disableCull();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        Matrix4f m = g.pose().last().pose();
        int k = argb(c, a);
        BufferBuilder b = Tesselator.getInstance().begin(VertexFormat.Mode.TRIANGLE_STRIP, DefaultVertexFormat.POSITION_COLOR);
        for (int i = 0; i < n; i++) {
            double[] p = l[Math.max(0, i - 1)], q = l[Math.min(n - 1, i + 1)];
            double dx = q[0] - p[0], dy = q[1] - p[1], d = Math.max(1e-6, Math.hypot(dx, dy)), e = grossura / 2;
            b.addVertex(m, (float) (l[i][0] - dy / d * e), (float) (l[i][1] + dx / d * e), 0).setColor(k);
            b.addVertex(m, (float) (l[i][0] + dy / d * e), (float) (l[i][1] - dx / d * e), 0).setColor(k);
        }
        BufferUploader.drawWithShader(b.buildOrThrow());
        RenderSystem.enableCull();
        RenderSystem.defaultBlendFunc();
    }

    // ---------- letra ----------

    double larg(String s) { return fonte.width(s) * (3 / 3.); }
    /** al: -1 começa em x, 0 no meio, 1 acaba em x. */
    void escreve(String s, double x, double y, int[] c, int al, double a) { escreve(s, x, y, c, al, a, null); }
    void escreve(String s, double x, double y, int[] c, int al, double a, int[] som) {
        // abaixo disso o jogo desenha a letra cheia em vez de sumir
        if (a <= .03) return;
        double w = larg(s), X = noPixel(x - (al == 0 ? w / 2 : al > 0 ? w : 0)), Y = noPixel(y);
        if (som != null) g.drawString(fonte, s, (float) X + 1, (float) Y + 1, argb(som, a), false);
        g.drawString(fonte, s, (float) X, (float) Y, argb(c, a), false);
    }
    java.util.List<String> quebra(String s, double w) {
        java.util.List<String> l = new java.util.ArrayList<>();
        StringBuilder b = new StringBuilder();
        for (String p : s.split(" ")) {
            String q = b.isEmpty() ? p : b + " " + p;
            if (!b.isEmpty() && larg(q) > w) {
                l.add(b.toString());
                b = new StringBuilder(p);
            } else b = new StringBuilder(q);
        }
        if (!b.isEmpty()) l.add(b.toString());
        return l;
    }
    /** O título grande: k = tamanho do pixel dele, contado em terços de unidade. y é o meio. */
    void tit(String s, double x, double y, double k, int[] c, int al, double a) {
        Titulo q = Titulo.de(s, c);
        double w = q.w * k / 3, X = al < 0 ? x + w / 2 - k * 4 / 3 : al > 0 ? x - w / 2 + k * 4 / 3 : x;
        img(q.onde, X - w / 2, y - 19 * k / 6, w, Titulo.H * k / 3, a);
    }
    double largTit(String s, double k) { return Titulo.de(s, BRANCO).w * k / 3; }

    // ---------- peças ----------

    static final class Jeito {
        double fio = 3, sombra, a = 1, resp = -1;
        int[] cor = TINTA;
        Jeito cor(int[] c) { cor = c; return this; }
        Jeito a(double v) { a = v; return this; }
        Jeito sombra(double v) { sombra = v; return this; }
        Jeito fio(double v) { fio = v; return this; }
        Jeito resp(double v) { resp = v; return this; }
    }
    /** O rosto da pele, com a parte de fora por cima. */
    void cabeca(ResourceLocation pele, double x, double y, double t) {
        cx(TINTA, x - 1, y - 1, t + 2, t + 2);
        if (pele == null) return;
        for (int u : new int[]{8, 40}) img(pele, x, y, t, t, u / 64., 8 / 64., (u + 8) / 64., 16 / 64., 1);
    }
    double tecla(String s, double x, double y, int[] c) {
        double w = Math.max(13, larg(s) + 7);
        cx(TINTA, x - 1, y - 1, w + 2, 16);
        cx(mist(c, TINTA, .45), x, y + 12, w, 2);
        cx(c, x, y, w, 12);
        escreve(s, x + w / 2 + .3, y + 2.6, TINTA, 0, 1);
        return w;
    }

    // ---------- o boneco ----------

    private static TextureTarget folha;
    /** X, Y = os pés. esc = pixels da prévia por pixel da pele. */
    void corpo(ResourceLocation pele, boolean fino, int i, double X, double Y, double esc, double yaw, Elencado.Pose pose, Jeito j) {
        if (j.a <= .01 || boneco == null) return;
        g.flush();
        double resp = j.resp >= 0 ? j.resp : .5 + .5 * Math.sin(t / 700 + i);
        Minecraft mc = Minecraft.getInstance();
        RenderTarget tela = mc.getMainRenderTarget();
        boolean fora = j.a < .995;
        if (fora) {
            // meio transparente: o boneco fica pronto numa folha à parte, senão as partes de trás aparecem por dentro
            if (folha == null) {
                folha = new TextureTarget(tela.width, tela.height, false, Minecraft.ON_OSX);
                folha.setClearColor(0, 0, 0, 0);
            }
            if (folha.width != tela.width || folha.height != tela.height) folha.resize(tela.width, tela.height, Minecraft.ON_OSX);
            folha.clear(Minecraft.ON_OSX);
            folha.bindWrite(true);
        }
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(() -> boneco);
        RenderSystem.setShaderTexture(0, pele);
        double n = j.fio / 3;
        float[] m = Boneco.faces(fino, esc / 3, yaw, pose, resp);
        RenderSystem.setShaderColor(j.cor[0] / 255f, j.cor[1] / 255f, j.cor[2] / 255f, 1);
        BufferBuilder b = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
        for (int q = 0; q < 9; q++) if (q != 4) poe(b, m, X + (q % 3 - 1) * n, Y + (q / 3 - 1) * n);
        BufferUploader.drawWithShader(b.buildOrThrow());
        RenderSystem.setShaderColor(TINTA[0] / 255f, TINTA[1] / 255f, TINTA[2] / 255f, (float) j.sombra);
        b = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
        poe(b, m, X, Y);
        BufferUploader.drawWithShader(b.buildOrThrow());
        RenderSystem.setShaderColor(1, 1, 1, 1);
        RenderSystem.enableDepthTest();
        if (!fora) return;
        tela.bindWrite(true);
        RenderSystem.setShader(GameRenderer::getPositionTexColorShader);
        RenderSystem.setShaderTexture(0, folha.getColorTextureId());
        double x0 = Math.max(0, X - 26 * esc / 3), x1 = Math.min(w, X + 26 * esc / 3), y0 = Math.max(0, Y - 42 * esc / 3), y1 = Math.min(h, Y + 6 * esc / 3);
        if (x1 > x0 && y1 > y0) retrato(x0, y0, x1 - x0, y1 - y0, x0 / w, 1 - y0 / h, x1 / w, 1 - y1 / h, j.a);
    }
    private void poe(BufferBuilder b, float[] m, double X, double Y) {
        Matrix4f p = g.pose().last().pose();
        for (int i = 0; i < m.length; i += 5) {
            int l = (int) (255 * m[i + 4]);
            b.addVertex(p, (float) X + m[i], (float) Y + m[i + 1], 0).setUv(m[i + 2], m[i + 3]).setColor(l, l, l, 255);
        }
    }

    // ---------- som ----------

    static void toca(String n, double db) { toca(n, db, 1); }
    static void toca(String n, double db, double tom) { Minecraft.getInstance().getSoundManager().play(SimpleSoundInstance.forUI(SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(com.starkinhon.soulsend.SoulsEnd.ID, "tela." + n)), (float) tom, (float) Math.pow(10, db / 20))); }
}
