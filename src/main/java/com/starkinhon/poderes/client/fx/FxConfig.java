package com.starkinhon.poderes.client.fx;

import net.neoforged.neoforge.common.ModConfigSpec;

// Client options (Mods > this mod > Config): the screen effects, the teleport and the combat camera.
public final class FxConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue IMPACT_FRAMES = BUILDER
            .comment("Black and white / inverted frames on big hits (anime style).")
            .define("impactFrames", true);
    public static final ModConfigSpec.BooleanValue REDUCED_FLASH = BUILDER
            .comment("Softer impact frames and flashes, for players sensitive to flashing lights.")
            .define("reducedFlash", false);
    public static final ModConfigSpec.BooleanValue DISTORTION = BUILDER
            .comment("Space bending around big powers.")
            .define("distortion", true);
    public static final ModConfigSpec.BooleanValue RADIAL_BLUR = BUILDER
            .comment("Speed blur toward the center of an impact.")
            .define("radialBlur", true);
    public static final ModConfigSpec.BooleanValue BLOOM = BUILDER
            .comment("Light from fire, flares and beams spills around them.")
            .define("bloom", true);
    public static final ModConfigSpec.IntValue EFFECT_QUALITY = BUILDER
            .comment("Big effects: 2 full, 1 lighter, 0 only the simple look.")
            .defineInRange("effectQuality", 2, 0, 2);
    public static final ModConfigSpec.BooleanValue SHADER_PACK_FULL = BUILDER
            .comment("With a shader pack on (Iris): effects keep their full look (glow, bloom, bending, blur). Off: the simple look.")
            .define("shaderPackFullEffects", true);
    public static final ModConfigSpec.DoubleValue SHAKE = BUILDER
            .comment("How much the camera shakes (0 turns it off).")
            .defineInRange("shake", 1.0, 0.0, 2.0);
    public static final ModConfigSpec.BooleanValue TELEPORT_ON = BUILDER
            .comment("The teleport to the target (Ctrl twice).")
            .define("teleport", true);
    public static final ModConfigSpec.BooleanValue COMBAT_CAMERA = BUILDER
            .comment("Over-the-shoulder combat camera in place of Minecraft's back view (F5). Not used with Shoulder Surfing installed.")
            .define("combatCamera", true);
    public static final ModConfigSpec.IntValue COMBAT_CAMERA_DISTANCE = BUILDER
            .comment("Combat camera distance: 0 near, 1 normal, 2 far.")
            .defineInRange("combatCameraDistance", 1, 0, 2);
    public static final ModConfigSpec.BooleanValue COMBAT_CAMERA_LEFT = BUILDER
            .comment("Combat camera over the left shoulder (the swap shoulder key changes it).")
            .define("combatCameraLeft", false);
    public static final ModConfigSpec.BooleanValue COMBAT_CAMERA_SETUP = BUILDER
            .comment("Already started in the combat camera once (set by the mod, no need to touch).")
            .define("combatCameraSetupDone", false);

    public static final ModConfigSpec SPEC = BUILDER.build();

    private FxConfig() {
    }

    // Reading a value before the file loads throws, so effects fall back to the defaults.
    private static <T> T read(ModConfigSpec.ConfigValue<T> value) {
        try {
            return value.get();
        } catch (IllegalStateException e) {
            return value.getDefault();
        }
    }

    public static boolean on(ModConfigSpec.BooleanValue value) {
        return read(value);
    }

    public static boolean get(ModConfigSpec.BooleanValue value) {
        return read(value);
    }

    public static int get(ModConfigSpec.IntValue value) {
        return read(value);
    }

    // Saves a value in the client config file. Before the file loads it does nothing.
    public static <T> void set(ModConfigSpec.ConfigValue<T> value, T to) {
        try {
            value.set(to);
            SPEC.save();
        } catch (IllegalStateException e) {
            // the file isn't loaded yet
        }
    }

    public static float shake() {
        return read(SHAKE).floatValue();
    }

    public static boolean teleport() {
        return on(TELEPORT_ON);
    }
}
