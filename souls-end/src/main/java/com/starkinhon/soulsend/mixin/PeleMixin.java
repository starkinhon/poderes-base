package com.starkinhon.soulsend.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.starkinhon.soulsend.cliente.Vestidos;

import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.resources.PlayerSkin;

/** Quem escolheu um dos seis aparece com a pele dele, pra todo mundo. */
@Mixin(AbstractClientPlayer.class)
public abstract class PeleMixin {
    @Inject(method = "getSkin", at = @At("HEAD"), cancellable = true)
    private void soulsend$pele(CallbackInfoReturnable<PlayerSkin> r) {
        PlayerSkin s = Vestidos.pele(((AbstractClientPlayer) (Object) this).getUUID());
        if (s != null) r.setReturnValue(s);
    }
}
