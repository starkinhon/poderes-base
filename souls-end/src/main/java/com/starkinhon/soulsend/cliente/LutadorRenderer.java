package com.starkinhon.soulsend.cliente;

import java.util.Map;
import java.util.WeakHashMap;

import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.vertex.PoseStack;
import com.starkinhon.soulsend.Lutador;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.PlayerModelPart;

/** Desenha quem luta sozinho como um jogador com a pele do personagem. O corpo tem o mesmo número dele, então as poses dos golpes caem nele. */
public final class LutadorRenderer extends EntityRenderer<Lutador> {
    private static final class Corpo extends RemotePlayer {
        final Lutador de;
        int ultimo;
        Corpo(Lutador de) {
            super((ClientLevel) de.level(), new GameProfile(de.getUUID(), de.personagem()));
            this.de = de;
            setId(de.getId());
            ultimo = de.tickCount - 1;
        }
        @Override public PlayerSkin getSkin() { return Vestidos.pele(de.personagem()); }
        @Override public Component getDisplayName() { return de.getDisplayName(); }
        @Override public boolean shouldShowName() { return true; }
        @Override public boolean isModelPartShown(PlayerModelPart m) { return true; }
        @Override public boolean isInvisible() { return de.isInvisible(); }
        @Override public boolean isInvisibleTo(net.minecraft.world.entity.player.Player p) { return de.isInvisibleTo(p); }
        @Override public boolean isCurrentlyGlowing() { return de.isCurrentlyGlowing(); }
    }
    private static final Map<Lutador, Corpo> CORPOS = new WeakHashMap<>();

    public LutadorRenderer(EntityRendererProvider.Context c) {
        super(c);
        shadowRadius = .5f;
    }

    /** O corpo de jogador dele, já na posição e na pose de agora. */
    static AbstractClientPlayer corpo(Lutador c) {
        Corpo s = CORPOS.get(c);
        if (s == null || s.level() != c.level()) CORPOS.put(c, s = new Corpo(c));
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
        s.deathTime = c.deathTime;
        s.setItemInHand(net.minecraft.world.InteractionHand.MAIN_HAND, c.getMainHandItem());
        s.setOnGround(c.onGround());
        s.setDeltaMovement(c.getDeltaMovement());
        s.getAttribute(Attributes.MAX_HEALTH).setBaseValue(c.getMaxHealth());
        s.setHealth(c.getHealth());
        // o passo das pernas é o dele, contado uma vez por tick
        if (c.tickCount - s.ultimo > 20) s.ultimo = c.tickCount - 1;
        while (s.ultimo < c.tickCount) {
            s.ultimo++;
            s.walkAnimation.update(Math.min(1, (float) Math.hypot(c.getX() - c.xo, c.getZ() - c.zo) * 4), .4f);
        }
        return s;
    }

    @Override public void render(Lutador c, float yaw, float parcial, PoseStack p, MultiBufferSource b, int luz) {
        if (c.isDeadOrDying() && CorpoRenderer.caido(c)) return;
        // oculto pro inimigo: nem a sombra do nome
        if (com.starkinhon.soulsend.Ocultos.visto(c) && !com.starkinhon.soulsend.Ocultos.amigo(c, net.minecraft.client.Minecraft.getInstance().player)) return;
        AbstractClientPlayer s = corpo(c);
        entityRenderDispatcher.getRenderer(s).render(s, yaw, parcial, p, b, luz);
    }
    @Override public ResourceLocation getTextureLocation(Lutador c) { return DefaultPlayerSkin.getDefaultTexture(); }
}
