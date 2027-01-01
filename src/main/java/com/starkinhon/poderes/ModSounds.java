package com.starkinhon.poderes;

import java.util.function.Supplier;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(Registries.SOUND_EVENT, PoderesMod.MODID);

    public static final Supplier<SoundEvent> COMBATE_AVANCO = register("combate_avanco");
    public static final Supplier<SoundEvent> COMBATE_CARREGADO = register("combate_carregado");
    public static final Supplier<SoundEvent> COMBATE_DASH_ATAQUE = register("combate_dash_ataque");
    public static final Supplier<SoundEvent> COMBATE_DESVIO = register("combate_desvio");
    public static final Supplier<SoundEvent> COMBATE_ERRO = register("combate_erro");
    public static final Supplier<SoundEvent> COMBATE_ESQUIVA = register("combate_esquiva");
    public static final Supplier<SoundEvent> COMBATE_FINAL = register("combate_final");
    public static final Supplier<SoundEvent> COMBATE_GOLPE = register("combate_golpe");
    public static final Supplier<SoundEvent> COMBATE_PARRY = register("combate_parry");
    public static final Supplier<SoundEvent> COMBATE_QUEBRA = register("combate_quebra");
    public static final Supplier<SoundEvent> VOO_BOOM = register("voo_boom");

    private ModSounds() {
    }

    private static Supplier<SoundEvent> register(String name) {
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(PoderesMod.MODID, name)));
    }
}
