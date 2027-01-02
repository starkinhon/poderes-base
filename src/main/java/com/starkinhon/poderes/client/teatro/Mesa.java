package com.starkinhon.poderes.client.teatro;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL30;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferUploader;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ShaderInstance;

/**
 * O Pincel fala direto com a placa, e o Minecraft guarda uma cópia do que ele acha que está ligado nela. Antes e depois do desenho os
 * dois são levados pro mesmo ponto conhecido, senão o jogo pula uma troca que ele jura que já fez.
 */
final class Mesa {
    private static final int UNIDADES = 12;

    private Mesa() {}

    /** Pelas chamadas do jogo: o que ele guarda e o que a placa tem ficam iguais. */
    private static void base() {
        GlStateManager._glUseProgram(0);
        GlStateManager._glBindVertexArray(0);
        GlStateManager._glBindBuffer(GL15.GL_ARRAY_BUFFER, 0);
        for (int i = UNIDADES - 1; i >= 0; i--) {
            RenderSystem.activeTexture(GL13.GL_TEXTURE0 + i);
            RenderSystem.bindTexture(0);
        }
        RenderSystem.disableScissor();
        RenderSystem.enableBlend();
        RenderSystem.blendFuncSeparate(GL11.GL_ONE, GL11.GL_ZERO, GL11.GL_ONE, GL11.GL_ZERO);
        RenderSystem.blendEquation(GL30.GL_FUNC_ADD);
        RenderSystem.disableBlend();
        RenderSystem.enableCull();
        RenderSystem.depthFunc(GL11.GL_LEQUAL);
        RenderSystem.depthMask(true);
        RenderSystem.enableDepthTest();
        RenderSystem.colorMask(true, true, true, true);
        RenderSystem.disablePolygonOffset();
    }

    // como as imagens são lidas da memória; o jogo sempre põe de novo antes de usar
    private static void folhas() {
        GL11.glPixelStorei(GL11.GL_UNPACK_ALIGNMENT, 4);
        GL11.glPixelStorei(GL11.GL_UNPACK_ROW_LENGTH, 0);
        GL11.glPixelStorei(GL11.GL_UNPACK_SKIP_ROWS, 0);
        GL11.glPixelStorei(GL11.GL_UNPACK_SKIP_PIXELS, 0);
        GL11.glPixelStorei(GL12.GL_UNPACK_SKIP_IMAGES, 0);
    }

    static void antes() {
        RenderSystem.assertOnRenderThread();
        base();
        folhas();
    }

    static void depois() {
        // o que o Pincel deixou na placa volta pro ponto conhecido pelas chamadas dela mesma; o jogo ainda acha que nunca saiu de lá
        GL11.glDisable(GL11.GL_SCISSOR_TEST);
        GL30.glBlendEquation(GL30.GL_FUNC_ADD);
        GL30.glBlendFuncSeparate(GL11.GL_ONE, GL11.GL_ZERO, GL11.GL_ONE, GL11.GL_ZERO);
        GL11.glDisable(GL11.GL_BLEND);
        GL11.glEnable(GL11.GL_CULL_FACE);
        GL11.glCullFace(GL11.GL_BACK);
        GL11.glDepthFunc(GL11.GL_LEQUAL);
        GL11.glDepthMask(true);
        GL11.glEnable(GL11.GL_DEPTH_TEST);
        GL11.glColorMask(true, true, true, true);
        folhas();
        GL13.glActiveTexture(GL13.GL_TEXTURE0);
        base();
        RenderSystem.defaultBlendFunc();
        BufferUploader.invalidate();
        ShaderInstance usado = RenderSystem.getShader();
        if (usado != null) usado.clear();
        Minecraft.getInstance().getMainRenderTarget().bindWrite(true);
    }
}
