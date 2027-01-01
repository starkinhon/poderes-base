package com.starkinhon.poderes.client.fx;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.starkinhon.poderes.PoderesMod;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.resources.ResourceLocation;

// Flat colored shapes for the mod's effects, all unlit (like the Forja's shaders), so colors look the same in game.
// Extends RenderType only to reach its state pieces.
public final class FxRenderTypes extends RenderType {
    // Solid, writes depth: bodies like the meteor rock.
    public static final RenderType SOLID = create("poderes_fx_solid", DefaultVertexFormat.POSITION_COLOR, VertexFormat.Mode.QUADS, 1536,
            false, false, CompositeState.builder()
                    .setShaderState(POSITION_COLOR_SHADER)
                    .setCullState(NO_CULL)
                    .createCompositeState(false));
    // The pixel blood (BloodFx): flat colored squares lit by the world's light, like a Minecraft particle. BLOOD_DECAL is
    // the same pushed toward the camera, for the stains lying on a block's face.
    public static final RenderType BLOOD = create("poderes_blood", DefaultVertexFormat.POSITION_COLOR_LIGHTMAP, VertexFormat.Mode.QUADS, 65536,
            false, false, CompositeState.builder()
                    .setShaderState(RENDERTYPE_LEASH_SHADER)
                    .setLightmapState(LIGHTMAP)
                    .setCullState(NO_CULL)
                    .createCompositeState(false));
    public static final RenderType BLOOD_DECAL = create("poderes_blood_decal", DefaultVertexFormat.POSITION_COLOR_LIGHTMAP, VertexFormat.Mode.QUADS,
            65536, false, false, CompositeState.builder()
                    .setShaderState(RENDERTYPE_LEASH_SHADER)
                    .setLightmapState(LIGHTMAP)
                    .setLayeringState(POLYGON_OFFSET_LAYERING)
                    .setCullState(NO_CULL)
                    .createCompositeState(false));
    // Additive light that doesn't hide what is behind it: halos and glows.
    public static final RenderType GLOW = create("poderes_fx_glow", DefaultVertexFormat.POSITION_COLOR, VertexFormat.Mode.QUADS, 1536,
            false, true, CompositeState.builder()
                    .setShaderState(RENDERTYPE_LIGHTNING_SHADER)
                    .setTransparencyState(LIGHTNING_TRANSPARENCY)
                    .setWriteMaskState(COLOR_WRITE)
                    .setCullState(NO_CULL)
                    .createCompositeState(false));
    // GLOW drawn in the order written, without sorting every quad each frame (big additive batches, like the Outono de
    // Kyoto's gold glints and light-up: added light doesn't care about order).
    public static final RenderType GLOW_FLAT = create("poderes_fx_glow_flat", DefaultVertexFormat.POSITION_COLOR, VertexFormat.Mode.QUADS, 262144,
            false, false, CompositeState.builder()
                    .setShaderState(RENDERTYPE_LIGHTNING_SHADER)
                    .setTransparencyState(LIGHTNING_TRANSPARENCY)
                    .setWriteMaskState(COLOR_WRITE)
                    .setCullState(NO_CULL)
                    .createCompositeState(false));
    // See-through color, like the Forja's floor markers.
    public static final RenderType AREA = create("poderes_fx_area", DefaultVertexFormat.POSITION_COLOR, VertexFormat.Mode.QUADS, 1536,
            false, true, CompositeState.builder()
                    .setShaderState(POSITION_COLOR_SHADER)
                    .setTransparencyState(TRANSLUCENT_TRANSPARENCY)
                    .setWriteMaskState(COLOR_WRITE)
                    .setCullState(NO_CULL)
                    .createCompositeState(false));

    // AREA drawn in the order written, without sorting every quad each frame (for big batches that sort their own pieces,
    // like the Colônia's smoke clouds).
    public static final RenderType AREA_FLAT = create("poderes_fx_area_flat", DefaultVertexFormat.POSITION_COLOR, VertexFormat.Mode.QUADS, 262144,
            false, false, CompositeState.builder()
                    .setShaderState(POSITION_COLOR_SHADER)
                    .setTransparencyState(TRANSLUCENT_TRANSPARENCY)
                    .setWriteMaskState(COLOR_WRITE)
                    .setCullState(NO_CULL)
                    .createCompositeState(false));

    // Seen through everything: the red ghosts of Makima's rats' vision (MakimaFx), the bodies' own shape over the world.
    public static final RenderType GHOST = create("poderes_fx_ghost", DefaultVertexFormat.POSITION_COLOR, VertexFormat.Mode.QUADS, 262144,
            false, true, CompositeState.builder()
                    .setShaderState(POSITION_COLOR_SHADER)
                    .setTransparencyState(TRANSLUCENT_TRANSPARENCY)
                    .setDepthTestState(NO_DEPTH_TEST)
                    .setWriteMaskState(COLOR_WRITE)
                    .setCullState(NO_CULL)
                    .createCompositeState(false));

    // The souls_vfx shapes (see FxDraw). The additive one is drawn into the glow layer, which gets the bloom.
    private static final ShaderStateShard VFX_SHADER = new ShaderStateShard(() -> FxShaders.vfx);
    private static final TexturingStateShard VFX_INPUTS = new TexturingStateShard("poderes_vfx_inputs", FxRenderTypes::vfxInputs, () -> {
    });
    public static final RenderType VFX_ADD = create("poderes_vfx_add", DefaultVertexFormat.PARTICLE, VertexFormat.Mode.QUADS, 262144,
            false, false, CompositeState.builder()
                    .setShaderState(VFX_SHADER)
                    .setTransparencyState(LIGHTNING_TRANSPARENCY)
                    .setWriteMaskState(COLOR_WRITE)
                    .setCullState(NO_CULL)
                    .setTexturingState(VFX_INPUTS)
                    .createCompositeState(false));
    public static final RenderType VFX_ALPHA = create("poderes_vfx_alpha", DefaultVertexFormat.PARTICLE, VertexFormat.Mode.QUADS, 131072,
            false, true, CompositeState.builder()
                    .setShaderState(VFX_SHADER)
                    .setTransparencyState(TRANSLUCENT_TRANSPARENCY)
                    .setWriteMaskState(COLOR_WRITE)
                    .setCullState(NO_CULL)
                    .setTexturingState(VFX_INPUTS)
                    .createCompositeState(false));

    private static final ResourceLocation SOFT = ResourceLocation.fromNamespaceAndPath(PoderesMod.MODID, "textures/fx/soft.png");
    private static final ShaderStateShard FLAT_SHADER = new ShaderStateShard(GameRenderer::getPositionTexColorShader);
    public static final RenderType FLAT_ADD = create("poderes_flat_add", DefaultVertexFormat.POSITION_TEX_COLOR, VertexFormat.Mode.QUADS, 262144,
            false, false, CompositeState.builder()
                    .setShaderState(FLAT_SHADER)
                    .setTextureState(new TextureStateShard(SOFT, true, false))
                    .setTransparencyState(LIGHTNING_TRANSPARENCY)
                    .setWriteMaskState(COLOR_WRITE)
                    .setCullState(NO_CULL)
                    .createCompositeState(false));
    public static final RenderType FLAT_ALPHA = create("poderes_flat_alpha", DefaultVertexFormat.POSITION_TEX_COLOR, VertexFormat.Mode.QUADS, 131072,
            false, true, CompositeState.builder()
                    .setShaderState(FLAT_SHADER)
                    .setTextureState(new TextureStateShard(SOFT, true, false))
                    .setTransparencyState(TRANSLUCENT_TRANSPARENCY)
                    .setWriteMaskState(COLOR_WRITE)
                    .setCullState(NO_CULL)
                    .createCompositeState(false));

    // What souls_vfx needs each frame: the scene's depth (soft edges where a shape meets the ground) and the screen.
    private static void vfxInputs() {
        ShaderInstance shader = FxShaders.vfx;
        if (shader == null) {
            return;
        }
        var target = Minecraft.getInstance().getMainRenderTarget();
        int depth = FxPost.sceneDepth();
        RenderSystem.setShaderTexture(1, depth);
        shader.safeGetUniform("Screen").set((float) target.width, (float) target.height);
        shader.safeGetUniform("DepthRange").set(0.05f, Minecraft.getInstance().gameRenderer.getDepthFar());
        shader.safeGetUniform("SoftOn").set(depth > 0 ? 1f : 0f);
    }

    private FxRenderTypes(String name, VertexFormat format, VertexFormat.Mode mode, int bufferSize, boolean affectsCrumbling,
            boolean sortOnUpload, Runnable setup, Runnable clear) {
        super(name, format, mode, bufferSize, affectsCrumbling, sortOnUpload, setup, clear);
    }
}
