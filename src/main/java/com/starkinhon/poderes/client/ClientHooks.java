package com.starkinhon.poderes.client;

import com.starkinhon.poderes.client.fx.PunchFxRenderer;
import com.starkinhon.poderes.client.fx.SkillAudio;
import com.starkinhon.poderes.client.fx.SkillEffects;
import com.starkinhon.poderes.skill.ComboSpec;

import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.Vec3;

// Client-only entry points called from common code (network/ModPayloads, on the client side only).
public final class ClientHooks {

    private ClientHooks() {
    }

    public static void playSkillAnimation(int entityId, String skill, boolean awakened) {
        SkillAnimations.play(entityId, skill, awakened);
    }

    // The local player also swings the hand seen in first person (the body pose only shows from outside).
    public static void cenaComeca(com.starkinhon.poderes.teatro.jogo.Cena cena, int idade) {
        com.starkinhon.poderes.client.teatro.Teatro.comeca(cena, idade);
    }

    public static void cenaMuda(int id, java.util.Map<String, Double> pares) {
        com.starkinhon.poderes.client.teatro.Teatro.muda(id, pares);
    }

    public static void cenaCorta(int id, float t) {
        com.starkinhon.poderes.client.teatro.Teatro.corta(id, t);
    }

    public static void comboAnimation(int entityId, int step) {
        // The punches have their own keyframe animations (soco.combo1..5); the pose in the combo's file is the fallback.
        String keyframes = SkillAnimations.FIST_PREFIX + "combo" + (Math.floorMod(step, ComboSpec.get().golpes().size()) + 1);
        if (KeyframeAnimation.of(keyframes).isPresent()) {
            SkillAnimations.play(entityId, keyframes, false);
        } else {
            SkillAnimations.play(entityId, ComboSpec.get().golpe(step).animation());
        }
        var player = Minecraft.getInstance().player;
        if (player != null && player.getId() == entityId && Minecraft.getInstance().options.getCameraType().isFirstPerson()) {
            player.swing(InteractionHand.MAIN_HAND, false);
        }
    }

    public static void guardPose(int entityId, boolean on) {
        SkillAnimations.guard(entityId, on);
    }

    public static void guardHit(int entityId, int kind) {
        GuardAnim.hit(entityId, kind);
    }

    public static void guardMeter(float value) {
        GuardBar.set(value);
    }

    public static void hitstop(int entityId, int ticks) {
        SkillAnimations.hold(entityId, ticks);
    }

    public static void screenShake(float strength, int ticks) {
        ScreenShake.sure(strength, ticks);
    }

    public static void playEffects(String skill, boolean awakened, String momento, Vec3 pos, Vec3 dir, int entityId, int ticks, int owner) {
        SkillEffects.play(skill, awakened, momento, pos, dir, entityId, ticks, owner);
    }

    public static void ownedSound(int owner, ResourceLocation sound, Vec3 pos, float volume, float pitch, boolean screen, long seed) {
        SkillAudio.play(owner, sound, pos, volume, pitch, screen, seed);
    }

    // owner's move was cut off: its sounds stop and its effects fade out now.
    public static void stopOwnerFx(int owner) {
        SkillAudio.stop(owner);
        SkillEffects.stopOwner(owner);
    }

    // A flying attack was wiped out of the air (combat/Destructible): the renderer of that attack takes it off here.
    public static void eraseAttack(String skill, Vec3 pos, float radius) {
    }

    public static void punchFx(int kind, int entityId, Vec3 pos, Vec3 dir, float a, float b) {
        PunchFxRenderer.receive(kind, entityId, pos, dir, a, b);
    }
}
