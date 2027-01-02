package com.starkinhon.poderes.client.teatro;

import java.util.HashMap;
import java.util.Map;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;
import org.lwjgl.opengl.GL30;
import org.lwjgl.system.MemoryUtil;

import com.starkinhon.poderes.teatro.Tex;
import com.starkinhon.poderes.teatro.jogo.Paleta;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.BlockState;

/** As imagens do jogo na posição que os golpes esperam: a pele de quem está na cena (de cabeça pra baixo) e os blocos que voam. */
final class Peles {
    private record Copia(int id, int w, int h) {}

    private static final Map<ResourceLocation, Copia> COPIAS = new HashMap<>();
    private static final boolean[] FEITO = new boolean[256];
    private static int de, pra;

    private Peles() {}

    /** A pele, virada; refeita a cada golpe porque a de verdade pode ter acabado de chegar da internet. */
    static Tex pele(ResourceLocation onde) {
        int original = Minecraft.getInstance().getTextureManager().getTexture(onde).getId();
        Mesa.antes();
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, original);
        int w = GL11.glGetTexLevelParameteri(GL11.GL_TEXTURE_2D, 0, GL11.GL_TEXTURE_WIDTH), h = GL11.glGetTexLevelParameteri(GL11.GL_TEXTURE_2D, 0, GL11.GL_TEXTURE_HEIGHT);
        Copia c = COPIAS.get(onde);
        if (w > 0 && h > 0) {
            if (c == null || c.w != w || c.h != h) {
                if (c != null) GL11.glDeleteTextures(c.id);
                int id = GL11.glGenTextures();
                GL11.glBindTexture(GL11.GL_TEXTURE_2D, id);
                GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_NEAREST);
                GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_NEAREST);
                GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL12.GL_TEXTURE_MAX_LEVEL, 0);
                GL11.glTexImage2D(GL11.GL_TEXTURE_2D, 0, GL11.GL_RGBA8, w, h, 0, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, 0L);
                COPIAS.put(onde, c = new Copia(id, w, h));
            }
            if (de == 0) {
                de = GL30.glGenFramebuffers();
                pra = GL30.glGenFramebuffers();
            }
            GL30.glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, de);
            GL30.glFramebufferTexture2D(GL30.GL_READ_FRAMEBUFFER, GL30.GL_COLOR_ATTACHMENT0, GL11.GL_TEXTURE_2D, original, 0);
            GL30.glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, pra);
            GL30.glFramebufferTexture2D(GL30.GL_DRAW_FRAMEBUFFER, GL30.GL_COLOR_ATTACHMENT0, GL11.GL_TEXTURE_2D, c.id, 0);
            GL30.glBlitFramebuffer(0, 0, w, h, 0, h, w, 0, GL11.GL_COLOR_BUFFER_BIT, GL11.GL_NEAREST);
        }
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, 0);
        Mesa.depois();
        return c == null ? new Tex() : Pincel.fora(new Tex(), c.id);
    }

    /** Uma folha por número da Paleta. Chamar com a Mesa posta. */
    static void blocos() {
        if (Pincel.blocos == 0) {
            Pincel.blocos = GL11.glGenTextures();
            GL11.glBindTexture(GL30.GL_TEXTURE_2D_ARRAY, Pincel.blocos);
            GL11.glTexParameteri(GL30.GL_TEXTURE_2D_ARRAY, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_NEAREST);
            GL11.glTexParameteri(GL30.GL_TEXTURE_2D_ARRAY, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_NEAREST);
            GL12.glTexImage3D(GL30.GL_TEXTURE_2D_ARRAY, 0, GL11.GL_RGBA8, 16, 16, 256, 0, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, 0L);
        }
        for (int n = 1; n < 256; n++) if (!FEITO[n] && Paleta.tem(n)) {
            FEITO[n] = true;
            GL11.glBindTexture(GL30.GL_TEXTURE_2D_ARRAY, Pincel.blocos);
            folha(n, Paleta.bloco(n));
        }
        GL11.glBindTexture(GL30.GL_TEXTURE_2D_ARRAY, 0);
    }
    private static void folha(int n, BlockState s) {
        Minecraft mc = Minecraft.getInstance();
        TextureAtlasSprite t = mc.getBlockRenderer().getBlockModelShaper().getParticleIcon(s);
        int w = t.contents().width(), h = t.contents().height(), cor = mc.getBlockColors().getColor(s, mc.level, mc.player == null ? BlockPos.ZERO : mc.player.blockPosition(), 0);
        // a terra com grama voa com a cara da terra, que não tem tinta
        if (cor == -1 || s.is(net.minecraft.world.level.block.Blocks.GRASS_BLOCK)) cor = 0xFFFFFF;
        java.nio.ByteBuffer b = MemoryUtil.memAlloc(1024);
        for (int y = 0; y < 16; y++) for (int x = 0; x < 16; x++) {
            int p = t.getPixelRGBA(0, x * w / 16, (15 - y) * h / 16);
            b.put((byte) ((p & 255) * (cor >> 16 & 255) / 255)).put((byte) ((p >> 8 & 255) * (cor >> 8 & 255) / 255)).put((byte) ((p >> 16 & 255) * (cor & 255) / 255)).put((byte) 255);
        }
        b.flip();
        GL12.glTexSubImage3D(GL30.GL_TEXTURE_2D_ARRAY, 0, 0, 0, n, 16, 16, 1, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, b);
        MemoryUtil.memFree(b);
    }
    /** A cor média de um bloco, de 0 a 1. */
    static double[] cor(BlockState s) {
        Minecraft mc = Minecraft.getInstance();
        TextureAtlasSprite t = mc.getBlockRenderer().getBlockModelShaper().getParticleIcon(s);
        double r = 0, g = 0, b = 0;
        int w = t.contents().width(), h = t.contents().height(), n = w * h;
        for (int y = 0; y < h; y++) for (int x = 0; x < w; x++) {
            int p = t.getPixelRGBA(0, x, y);
            r += p & 255;
            g += p >> 8 & 255;
            b += p >> 16 & 255;
        }
        return new double[]{r / n / 255, g / n / 255, b / n / 255};
    }
    /** Outro pacote de texturas: as folhas são pintadas de novo. */
    static void esquece() { java.util.Arrays.fill(FEITO, false); }
}
