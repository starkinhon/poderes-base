package com.starkinhon.soulsend.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.starkinhon.soulsend.Ocultos;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

/** Quem está oculto é invisível na tela dos outros, e um vulto transparente na dele e na do grupo. */
@Mixin(Entity.class)
public abstract class EntityMixin {
    @Inject(method = "isInvisible", at = @At("HEAD"), cancellable = true)
    private void soulsend$oculto(CallbackInfoReturnable<Boolean> r) {
        Entity e = (Entity) (Object) this;
        if (e.level() != null && e.level().isClientSide && Ocultos.visto(e)) r.setReturnValue(true);
    }
    @Inject(method = "isInvisibleTo", at = @At("HEAD"), cancellable = true)
    private void soulsend$pra(Player eu, CallbackInfoReturnable<Boolean> r) {
        Entity e = (Entity) (Object) this;
        if (e.level() != null && e.level().isClientSide && Ocultos.visto(e)) r.setReturnValue(!Ocultos.amigo(e, eu));
    }
}
