package com.starkinhon.soulsend.cliente;

import java.util.UUID;
import java.util.WeakHashMap;

import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.vertex.PoseStack;
import com.starkinhon.soulsend.Clone;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.PlayerModelPart;

/** Desenha o clone como o player que ele copia: o mesmo perfil, então skin, CPM, nome e equipamento saem iguais. */
public final class CloneRenderer extends EntityRenderer<Clone> {
    private static final class Sosia extends RemotePlayer {
        int ultimo;
        Sosia(ClientLevel l, GameProfile p) { super(l, p); }
        @Override public boolean shouldShowName() { return true; }
        // chapéu, casaco e mangas ligados como no de verdade
        @Override public boolean isModelPartShown(PlayerModelPart m) {
            var real = level().getPlayerByUUID(getUUID());
            return real == null || real.isModelPartShown(m);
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
        if (id == null || mc.getConnection() == null) return null;
        PlayerInfo info = mc.getConnection().getPlayerInfo(id);
        if (info == null) return null;
        s = new Sosia((ClientLevel) c.level(), info.getProfile());
        s.ultimo = c.tickCount - 1;
        sosias.put(c, s);
        return s;
    }
    @Override public ResourceLocation getTextureLocation(Clone c) { return DefaultPlayerSkin.getDefaultTexture(); }
}
