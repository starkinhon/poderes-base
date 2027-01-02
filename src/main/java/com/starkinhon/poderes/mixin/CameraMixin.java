package com.starkinhon.poderes.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.starkinhon.poderes.client.ScreenShake;
import com.starkinhon.poderes.client.ShoulderCam;
import com.starkinhon.poderes.client.teatro.Teatro;

import net.minecraft.client.Camera;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.phys.Vec3;

// (2100: after the same camera of a host mod, power/Anfitriao, so a move's own scene has the last word.)
// The combat camera over the shoulder, placed after vanilla and other camera mods are done, and the screen shake on top.
@Mixin(value = Camera.class, priority = 2100)
public abstract class CameraMixin {
    @Shadow
    protected abstract void setPosition(Vec3 pos);

    @Shadow
    protected abstract void setRotation(float yRot, float xRot);

    // Vanilla's smoothed eye height (it glides down when crouching instead of jumping): the camera follows it.
    @Shadow
    private float eyeHeight;

    @Shadow
    private float eyeHeightOld;

    @Shadow
    private boolean detached;

    @Inject(method = "setup", at = @At("TAIL"))
    private void poderes$combatCamera(BlockGetter level, Entity entity, boolean detached, boolean thirdPersonReverse,
            float partialTick, CallbackInfo ci) {
        Camera camera = (Camera) (Object) this;
        ShoulderCam.beginFrame();
        if (detached && entity != null) {
            ShoulderCam.Pose pose = ShoulderCam.apply(camera, entity, partialTick, thirdPersonReverse,
                    entity.getPosition(partialTick).add(0, Mth.lerp(partialTick, eyeHeightOld, eyeHeight), 0));
            if (pose != null) {
                setRotation(pose.yaw(), pose.pitch());
                setPosition(pose.position());
            }
        }
        // a move's own scene asks for its camera; blended in and out of the one above
        Teatro.Lente lente = entity == net.minecraft.client.Minecraft.getInstance().player ? Teatro.lente(camera, partialTick) : null;
        if (lente != null) {
            setRotation(lente.yaw(), lente.pit());
            setPosition(lente.onde());
            // em primeira pessoa, perto demais dos olhos o corpo taparia a tela por dentro: só aparece quando a câmera já saiu da cabeça
            this.detached = detached || lente.onde().distanceToSqr(entity.getEyePosition(partialTick)) > .7 * .7;
        }
        float[] shake = ScreenShake.offsets();
        if (shake != null) {
            setRotation(camera.getYRot() + shake[0], camera.getXRot() + shake[1]);
        }
    }
}
