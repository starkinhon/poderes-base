package com.starkinhon.poderes.client.fx;

import java.io.IOException;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.starkinhon.poderes.PoderesMod;

import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.event.RegisterShadersEvent;

import com.starkinhon.poderes.client.compat.IrisCompat;

// The mod's own shaders (assets/poderes/shaders/core). Screen passes use fx_blit for the full-screen quad.
public final class FxShaders {
    static ShaderInstance radial;
    static ShaderInstance impact;
    static ShaderInstance warp;
    static ShaderInstance bloomDown;
    static ShaderInstance bloomUp;
    static ShaderInstance bloomComp;
    // The shapes of FxDraw (glow, ring, streak, beam, fire, smoke...).
    static ShaderInstance vfx;
    // The smoke particle (fx/Smoke).
    static ShaderInstance smoke;
    // The 3D shells of KiMesh (spheres, tubes and discs bent by noise): for the powers to come.
    static ShaderInstance ki;

    private FxShaders() {
    }

    // A shader that fails to load leaves the simple look on (flat), never a crash.
    public static void onRegisterShaders(RegisterShadersEvent event) {
        register(event, "fx_radial", DefaultVertexFormat.POSITION, s -> radial = s);
        register(event, "fx_impact", DefaultVertexFormat.POSITION, s -> impact = s);
        register(event, "fx_warp", DefaultVertexFormat.POSITION, s -> warp = s);
        register(event, "fx_bloom_down", DefaultVertexFormat.POSITION, s -> bloomDown = s);
        register(event, "fx_bloom_up", DefaultVertexFormat.POSITION, s -> bloomUp = s);
        register(event, "fx_bloom_comp", DefaultVertexFormat.POSITION, s -> bloomComp = s);
        register(event, "souls_vfx", DefaultVertexFormat.PARTICLE, s -> vfx = s);
        register(event, "souls_smoke", DefaultVertexFormat.NEW_ENTITY, s -> smoke = s);
        register(event, "souls_ki", DefaultVertexFormat.POSITION, s -> ki = s);
    }

    private static void register(RegisterShadersEvent event, String name, VertexFormat format, java.util.function.Consumer<ShaderInstance> sink) {
        try {
            event.registerShader(new ShaderInstance(event.getResourceProvider(),
                    ResourceLocation.fromNamespaceAndPath(PoderesMod.MODID, name), format), sink);
        } catch (IOException | RuntimeException e) {
            PoderesMod.LOGGER.error("Could not load the shader {}", name, e);
        }
    }

    static boolean ready() {
        return radial != null && impact != null && warp != null && bloomDown != null && bloomUp != null && bloomComp != null && vfx != null;
    }

    // For what is drawn at AFTER_LEVEL (FxWorld and the screen passes). A shader pack (Iris) has already finished its
    // picture there, so our shaders, the glow layer and the screen passes work as without one (see compat/IrisCompat):
    // flat only when the shaders are missing, or with a pack when the player turned "Full effects with shader packs" off.
    public static boolean flat() {
        return !ready() || IrisCompat.packOn() && !FxConfig.on(FxConfig.SHADER_PACK_FULL);
    }

    // For what is drawn while the world itself is drawn (after the entities, after the translucent blocks, entity
    // layers): there a pack skips our shaders, so those draw their vanilla-shader version.
    public static boolean worldFlat() {
        return !ready() || IrisCompat.packOn();
    }
}
