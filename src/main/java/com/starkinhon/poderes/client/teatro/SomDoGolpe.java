package com.starkinhon.poderes.client.teatro;

import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.phys.Vec3;

/** Um som de um golpe, que some depressa quando chega a hora dele ou quando o golpe é cortado. */
final class SomDoGolpe extends AbstractTickableSoundInstance {
    private final float cheio;
    private int some = -1;

    SomDoGolpe(ResourceLocation qual, float volume, Vec3 onde) {
        super(SoundEvent.createVariableRangeEvent(qual), SoundSource.PLAYERS, SoundInstance.createUnseededRandom());
        this.volume = cheio = volume;
        attenuation = SoundInstance.Attenuation.LINEAR;
        if (onde == null) {
            attenuation = SoundInstance.Attenuation.NONE;
            relative = true;
        } else {
            x = onde.x;
            y = onde.y;
            z = onde.z;
        }
    }
    void some(int ticks) { if (some < 0 || some > ticks) some = ticks; }

    @Override
    public void tick() {
        if (some < 0) return;
        if (some-- == 0) stop(); else volume = cheio * some / (some + 2f);
    }
}
