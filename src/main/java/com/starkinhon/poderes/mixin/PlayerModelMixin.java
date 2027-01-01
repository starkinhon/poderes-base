package com.starkinhon.poderes.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.starkinhon.poderes.client.SkillAnimations;

import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.LivingEntity;

// Hooks skill body poses in after the vanilla player pose, then refreshes the outer skin layers to match.
@Mixin(PlayerModel.class)
public abstract class PlayerModelMixin {
    // Every player with the same skin type is drawn with one shared model, and Minecraft's own pose never puts back the x
    // and z of the head, body and legs, the side tilt, nor the scale. So every pose starts from the model's own resting
    // place, whatever the last draw left.
    @Inject(method = "setupAnim(Lnet/minecraft/world/entity/LivingEntity;FFFFF)V", at = @At("HEAD"))
    private void poderes$restPose(LivingEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks,
            float netHeadYaw, float headPitch, CallbackInfo ci) {
        PlayerModel<?> model = (PlayerModel<?>) (Object) this;
        SkillAnimations.rest(model);
    }

    @Inject(method = "setupAnim(Lnet/minecraft/world/entity/LivingEntity;FFFFF)V", at = @At("TAIL"))
    private void poderes$skillPose(LivingEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks,
            float netHeadYaw, float headPitch, CallbackInfo ci) {
        PlayerModel<?> model = (PlayerModel<?>) (Object) this;
        SkillAnimations.apply(entity, model, ageInTicks);
        model.leftSleeve.copyFrom(model.leftArm);
        model.rightSleeve.copyFrom(model.rightArm);
        model.jacket.copyFrom(model.body);
        model.leftPants.copyFrom(model.leftLeg);
        model.rightPants.copyFrom(model.rightLeg);
        // the smear frames of the anime-style poses stretch a part for a tick: the outer layer stretches with it
        poderes$scale(model.leftSleeve, model.leftArm);
        poderes$scale(model.rightSleeve, model.rightArm);
        poderes$scale(model.jacket, model.body);
        poderes$scale(model.leftPants, model.leftLeg);
        poderes$scale(model.rightPants, model.rightLeg);
    }

    private static void poderes$scale(ModelPart layer, ModelPart part) {
        layer.xScale = part.xScale;
        layer.yScale = part.yScale;
        layer.zScale = part.zScale;
    }
}
