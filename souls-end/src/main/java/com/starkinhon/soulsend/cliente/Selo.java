package com.starkinhon.soulsend.cliente;

import org.joml.Matrix4f;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.starkinhon.soulsend.Kit;
import com.starkinhon.soulsend.SoulsEnd;

import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

/** Quem foi roubado: a pele fica apagada e a runa do Fim continua fechada no peito até as técnicas voltarem. */
final class Selo extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
    private static final ResourceLocation RUNA = Elencado.tex("roda/kit3");
    private static final RenderType LUZ = RenderType.entityTranslucentEmissive(RUNA), CINZA = RenderType.entityTranslucent(ResourceLocation.fromNamespaceAndPath(SoulsEnd.ID, "textures/entity/cinza.png"));

    Selo(PlayerRenderer r) { super(r); }

    @Override public void render(PoseStack p, MultiBufferSource b, int luz, AbstractClientPlayer e, float a, float c, float parcial, float idade, float yaw, float pit) {
        double falta = Kit.falta(e);
        if (falta <= 0 || e.isInvisible()) return;
        PlayerModel<AbstractClientPlayer> m = getParentModel();
        m.renderToBuffer(p, b.getBuffer(CINZA), luz, OverlayTexture.NO_OVERLAY, (int) (255 * .55 * Math.min(1, falta / .6)) << 24 | 0xffffff);
        p.pushPose();
        m.body.translateAndRotate(p);
        // na frente do casaco, no meio do peito
        p.translate(0, .33, -.185);
        p.mulPose(com.mojang.math.Axis.ZP.rotation(idade * .03f));
        float t = .27f * (1 + .03f * (float) Math.sin(idade * .2)), f = (float) (.8 + .2 * Math.sin(idade * .31));
        VertexConsumer v = b.getBuffer(LUZ);
        Matrix4f q = p.last().pose();
        int k = (int) (255 * f) << 24 | 0xffffff;
        for (int lado = 0; lado < 2; lado++) for (int i = 0; i < 4; i++) {
            int j = lado == 0 ? i : 3 - i;
            float x = j == 0 || j == 3 ? -1 : 1, y = j < 2 ? -1 : 1;
            v.addVertex(q, x * t, y * t, 0).setColor(k).setUv(.5f + x * .5f, .5f + y * .5f).setOverlay(OverlayTexture.NO_OVERLAY).setLight(LightTexture.FULL_BRIGHT).setNormal(p.last(), 0, 0, -1);
        }
        p.popPose();
    }
}
