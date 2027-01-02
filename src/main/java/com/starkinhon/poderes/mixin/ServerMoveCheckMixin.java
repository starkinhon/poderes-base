package com.starkinhon.poderes.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.starkinhon.poderes.power.Anfitriao;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;

// The dashes, launches and teleports move bodies much faster than vanilla expects, and hold them in the air. Everybody
// here fights with them, so nobody goes through the two vanilla checks that would pull them back or kick them.
// (ModifyExpressionValue and not Redirect: a host mod changes these same two calls, and two redirects crash the game.)
@Mixin(ServerGamePacketListenerImpl.class)
public abstract class ServerMoveCheckMixin {
    @Shadow
    public ServerPlayer player;

    // "moved too quickly!": the host of a LAN world is never checked; here everybody gets the host's treatment.
    @ModifyExpressionValue(method = "handleMovePlayer", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/server/network/ServerGamePacketListenerImpl;isSingleplayerOwner()Z"))
    private boolean poderes$moveFast(boolean before) {
        return before || Anfitriao.atual.nosso(player);
    }

    // "Flying is not enabled on this server": hanging in the air for 4 s is part of the fight.
    @ModifyExpressionValue(method = "handleMovePlayer", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/server/MinecraftServer;isFlightAllowed()Z"))
    private boolean poderes$mayFloat(boolean before) {
        return before || Anfitriao.atual.nosso(player);
    }
}
