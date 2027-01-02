package com.starkinhon.poderes.client;

import java.util.function.Function;

import net.minecraft.client.KeyMapping;

// With a host mod (power/Anfitriao), its own keys are read instead of registering the same ones twice. Set while the mods
// load, before Keybinds is first touched.
public final class TeclasDoAnfitriao {
    // By the end of the key's name ("ability_1", "dash"...); null = the host has none and we register ours.
    public static Function<String, KeyMapping> de = nome -> null;

    private TeclasDoAnfitriao() {
    }
}
