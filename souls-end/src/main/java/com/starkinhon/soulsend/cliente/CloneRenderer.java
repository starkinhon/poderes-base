package com.starkinhon.soulsend.cliente;

import java.util.UUID;
import java.util.WeakHashMap;

import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.vertex.PoseStack;
import com.starkinhon.soulsend.Clone;
import com.starkinhon.soulsend.SoulsEnd;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.PlayerModelPart;

/** Desenha o clone como o player que ele copia: o mesmo perfil, então skin, CPM, nome e equipamento saem iguais. */
public final class CloneRenderer extends EntityRenderer<Clone> {
    private static final class Sosia extends RemotePlayer {
        int ultimo;
        PlayerSkin pele;
        boolean morto;
        @Override public PlayerSkin getSkin() { return pele != null ? pele : super.getSkin(); }
        Sosia(ClientLevel l, GameProfile p) { super(l, p); }
        @Override public boolean shouldShowName() { return true; }
        // chapéu, casaco e mangas ligados como no de verdade
        @Override public boolean isModelPartShown(PlayerModelPart m) {
            var real = level().getPlayerByUUID(getUUID());
            return real == null || real.isModelPartShown(m);
        }
    }
    /** As rachaduras acesas e os olhos de quem o Decreto levantou, por cima da pele. */
    static final class Racha extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
        private static final RenderType TIPO = RenderType.entityTranslucentEmissive(ResourceLocation.fromNamespaceAndPath(SoulsEnd.ID, "textures/entity/racha.png"));
        Racha(PlayerRenderer r) { super(r); }
        @Override public void render(PoseStack p, MultiBufferSource b, int luz, AbstractClientPlayer e, float a, float c, float parcial, float idade, float yaw, float pit) {
            if (!(e instanceof Sosia s) || !s.morto) return;
            PlayerModel<AbstractClientPlayer> m = getParentModel();
            // na camada de fora da pele, senão o chapéu e o casaco tampam
            ModelPart[] dentro = {m.head, m.body, m.leftArm, m.rightArm, m.leftLeg, m.rightLeg}, fora = {m.hat, m.jacket, m.leftSleeve, m.rightSleeve, m.leftPants, m.rightPants};
            boolean[] antes = new boolean[6];
            for (int i = 0; i < 6; i++) {
                antes[i] = fora[i].visible;
                dentro[i].visible = false;
                fora[i].visible = true;
            }
            int f = (int) (255 * (.85 + .15 * Math.sin(idade * .25)));
            m.renderToBuffer(p, b.getBuffer(TIPO), LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, f << 24 | 0xffffff);
            for (int i = 0; i < 6; i++) {
                dentro[i].visible = true;
                fora[i].visible = antes[i];
            }
        }
    }
    private final WeakHashMap<Clone, Sosia> sosias = new WeakHashMap<>();

    public CloneRenderer(EntityRendererProvider.Context c) {
        super(c);
        shadowRadius = .5f;
    }

    @Override public void render(Clone c, float yaw, float parcial, PoseStack p, MultiBufferSource b, int luz) {
        Sosia s = sosia(c);
        if (s == null) return;
        s.setOldPosAndRot();
        s.setPos(c.getX(), c.getY(), c.getZ());
        s.xo = s.xOld = c.xo;
        s.yo = s.yOld = c.yo;
        s.zo = s.zOld = c.zo;
        s.setYRot(c.getYRot());
        s.yRotO = c.yRotO;
        s.setXRot(c.getXRot());
        s.xRotO = c.xRotO;
        s.yBodyRot = c.yBodyRot;
        s.yBodyRotO = c.yBodyRotO;
        s.yHeadRot = c.yHeadRot;
        s.yHeadRotO = c.yHeadRotO;
        s.tickCount = c.tickCount;
        s.attackAnim = c.attackAnim;
        s.oAttackAnim = c.oAttackAnim;
        s.swinging = c.swinging;
        s.swingTime = c.swingTime;
        s.swingingArm = c.swingingArm;
        s.hurtTime = c.hurtTime;
        s.hurtDuration = c.hurtDuration;
        s.setOnGround(c.onGround());
        s.setDeltaMovement(c.getDeltaMovement());
        s.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH).setBaseValue(c.getMaxHealth());
        s.setHealth(c.getHealth());
        // o passo das pernas é o do clone
        while (s.ultimo < c.tickCount) {
            s.ultimo++;
            s.walkAnimation.update(Math.min(1, (float) Math.hypot(c.getX() - c.xo, c.getZ() - c.zo) * 4), .4f);
        }
        for (EquipmentSlot e : EquipmentSlot.values()) s.setItemSlot(e, c.getItemBySlot(e));
        entityRenderDispatcher.getRenderer(s).render(s, yaw, parcial, p, b, luz);
    }

    private Sosia sosia(Clone c) {
        Sosia s = sosias.get(c);
        if (s != null) return s;
        Minecraft mc = Minecraft.getInstance();
        UUID id = c.quem();
        if (mc.getConnection() == null || id == null && !c.morto()) return null;
        PlayerInfo info = id == null ? null : mc.getConnection().getPlayerInfo(id);
        if (info == null && !c.morto() && c.cara().isEmpty()) return null;
        // o morto pode já ter saído do servidor: o corpo dele continua
        s = new Sosia((ClientLevel) c.level(), info != null ? info.getProfile() : new GameProfile(id != null ? id : c.getUUID(), c.getName().getString()));
        s.morto = c.morto();
        s.pele = Vestidos.pele(c.cara());
        s.ultimo = c.tickCount - 1;
        sosias.put(c, s);
        return s;
    }
    @Override public ResourceLocation getTextureLocation(Clone c) { return DefaultPlayerSkin.getDefaultTexture(); }
}
