package com.starkinhon.poderes.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;

// The dashes, launches and teleports move bodies much faster than vanilla expects, and hold them in the air. Everybody
// here fights with them, so nobody goes through the two vanilla checks that would pull them back or kick them.
@Mixin(ServerGamePacketListenerImpl.class)
public abstract class ServerMoveCheckMixin {
    // "moved too quickly!": the host of a LAN world is never checked; here everybody gets the host's treatment.
    @Redirect(method = "handleMovePlayer", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/server/network/ServerGamePacketListenerImpl;isSingleplayerOwner()Z"))
    private boolean poderes$moveFast(ServerGamePacketListenerImpl self) {
        return true;
    }

    // "Flying is not enabled on this server": hanging in the air for 4 s is part of the fight.
    @Redirect(method = "handleMovePlayer", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/server/MinecraftServer;isFlightAllowed()Z"))
    private boolean poderes$mayFloat(MinecraftServer server) {
        return true;
    }
}
