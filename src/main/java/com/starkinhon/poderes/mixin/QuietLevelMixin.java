package com.starkinhon.poderes.mixin;

import com.starkinhon.poderes.combat.Combat;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Combat.hurtQuiet: nobody sees the target turn red and flinch.
@Mixin(ServerLevel.class)
public abstract class QuietLevelMixin {
    @Inject(method = "broadcastDamageEvent", at = @At("HEAD"), cancellable = true)
    private void souls$quiet(Entity entity, DamageSource source, CallbackInfo ci) {
        if (Combat.quiet()) {
            ci.cancel();
        }
    }
}
