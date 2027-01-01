package com.starkinhon.poderes.mixin;

import com.starkinhon.poderes.combat.Combat;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Combat.hurtQuiet: the life goes down with no sound of pain.
@Mixin(LivingEntity.class)
public abstract class QuietHurtMixin {
    @Inject(method = "playHurtSound", at = @At("HEAD"), cancellable = true)
    private void souls$quiet(DamageSource source, CallbackInfo ci) {
        if (Combat.quiet()) {
            ci.cancel();
        }
    }
}
