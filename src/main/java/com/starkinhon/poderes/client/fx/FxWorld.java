package com.starkinhon.poderes.client.fx;

import java.util.List;

import org.joml.Matrix4fStack;
import org.joml.Vector3f;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.VertexSorting;

import it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;

// Draws the effects that live in the world, at the end of the level: first what has a body, then what only glows (into
// a layer of its own, which gets the bloom), then the screen passes (ScreenFx). A new power's renderer goes in active()
// and draw(): left out of active() it disappears whenever nothing else is on screen.
public final class FxWorld {
    private static final Object2ObjectLinkedOpenHashMap<RenderType, ByteBufferBuilder> FIXED = new Object2ObjectLinkedOpenHashMap<>();
    private static MultiBufferSource.BufferSource buffers;

    private FxWorld() {
    }

    static MultiBufferSource.BufferSource buffers() {
        if (buffers == null) {
            for (RenderType type : List.of(FxRenderTypes.SOLID, FxRenderTypes.VFX_ALPHA, FxRenderTypes.VFX_ADD, FxRenderTypes.FLAT_ALPHA, FxRenderTypes.FLAT_ADD)) {
                FIXED.put(type, new ByteBufferBuilder(type.bufferSize()));
            }
            buffers = MultiBufferSource.immediateWithBuffers(FIXED, new ByteBufferBuilder(16384));
        }
        return buffers;
    }

    private static boolean active() {
        return PunchFxRenderer.active() || FxPieces.active();
    }

    public static void onRenderLevel(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_LEVEL) {
            return;
        }
        FxPost.newFrame();
        ScreenFx.capture(event);
        boolean world = active();
        if (!world && !ScreenFx.needsScene()) {
            return;
        }
        boolean flat = FxShaders.flat();
        if (!flat) {
            FxPost.captureScene();
        }
        if (world) {
            draw(event, flat);
        }
        if (!flat) {
            ScreenFx.levelPasses();
        }
    }

    private static void draw(RenderLevelStageEvent event, boolean flat) {
        Matrix4fStack modelView = RenderSystem.getModelViewStack();
        modelView.pushMatrix();
        modelView.set(event.getModelViewMatrix());
        RenderSystem.applyModelViewMatrix();
        RenderSystem.backupProjectionMatrix();
        RenderSystem.setProjectionMatrix(event.getProjectionMatrix(), VertexSorting.DISTANCE_TO_ORIGIN);
        try {
            MultiBufferSource.BufferSource source = buffers();
            Vec3 camera = event.getCamera().getPosition();
            float partial = event.getPartialTick().getGameTimeDeltaPartialTick(false);
            double now = ScreenFx.now() + partial;
            FxDraw.begin(source, event.getCamera(), flat);
            PunchFxRenderer.render(camera, now, partial);
            FxPieces.render(camera, now);
            source.endBatch(FxRenderTypes.SOLID);
            if (flat) {
                source.endBatch(FxRenderTypes.FLAT_ALPHA);
                source.endBatch(FxRenderTypes.FLAT_ADD);
            } else {
                source.endBatch(FxRenderTypes.VFX_ALPHA);
                KiMesh.flush(false);
                FxPost.beginGlow();
                source.endBatch(FxRenderTypes.VFX_ADD);
                KiMesh.flush(true);
                FxPost.endGlow(FxConfig.on(FxConfig.BLOOM));
            }
            KiMesh.endFrame();
        } finally {
            RenderSystem.restoreProjectionMatrix();
            modelView.popMatrix();
            RenderSystem.applyModelViewMatrix();
        }
    }

    // Fixed random direction for part k (golden spiral jittered by the hash).
    static Vector3f sphere(int seed, int k) {
        float y = hash(seed, k, 20) * 2 - 1;
        float a = hash(seed, k, 21) * Mth.TWO_PI;
        float r = Mth.sqrt(Math.max(0, 1 - y * y));
        return new Vector3f(Mth.cos(a) * r, y, Mth.sin(a) * r);
    }

    static float hash(int seed, int k, int salt) {
        int h = seed * 374761393 + k * 668265263 + salt * 1274126177;
        h = (h ^ (h >>> 13)) * 1103515245;
        h ^= h >>> 16;
        return (h & 0xFFFFFF) / (float) 0x1000000;
    }

    static double d(Double value, double fallback) {
        return value == null ? fallback : value;
    }

    static int i(Integer value, int fallback) {
        return value == null ? fallback : value;
    }
}
