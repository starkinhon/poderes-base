package com.starkinhon.poderes.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.starkinhon.poderes.client.PunchInput;

import net.minecraft.client.Minecraft;

// Marks vanilla's held left click on a block (continueAttack, every tick while held) so PunchInput tells it apart from a
// new click (startAttack): both fire the same InteractionKeyMappingTriggered event.
@Mixin(Minecraft.class)
public abstract class MinecraftAttackMixin {
    @Inject(method = "continueAttack", at = @At("HEAD"))
    private void poderes$continueStart(boolean leftClick, CallbackInfo ci) {
        PunchInput.continuing = true;
    }

    @Inject(method = "continueAttack", at = @At("RETURN"))
    private void poderes$continueEnd(boolean leftClick, CallbackInfo ci) {
        PunchInput.continuing = false;
    }
}
