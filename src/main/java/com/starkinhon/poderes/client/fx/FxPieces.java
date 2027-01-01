package com.starkinhon.poderes.client.fx;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.joml.Vector3f;

import com.starkinhon.poderes.skill.VfxSpec.Efeito;

import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

// The light pieces of the base's moments (parry, blocked hit, guard break, throw, teleport), by the "tipo" of the
// skill's JSON: clarao (a burst of light), anel (a shock ring across the move), estrela (thin rays shot
// out of a point) and faiscas (sparks thrown out).
public final class FxPieces {
    private record Piece(Efeito e, Vec3 pos, Vector3f dir, long start, int life, int seed) {
    }

    // Draws one piece. at: where it is, already relative to the camera (yours to change). dir: the move's direction (don't
    // change it). age: ticks since it was born, smooth. t: age / life, 0 to 1. seed: for FxWorld.hash and sphere.
    @FunctionalInterface
    public interface Drawing {
        void draw(Efeito e, Vector3f at, Vector3f dir, float age, float t, int seed);
    }

    private static final Map<String, Drawing> EXTRA = new ConcurrentHashMap<>();
    private static final List<Piece> PIECES = new ArrayList<>();
    private static int seeds;

    private FxPieces() {
    }

    // A new "tipo" for the "vfx" list of the skill files. Call it once, when the client starts.
    public static void register(String tipo, Drawing drawing) {
        EXTRA.put(tipo, drawing);
    }

    static boolean knows(String tipo) {
        return EXTRA.containsKey(tipo);
    }

    static void add(Efeito e, Vec3 pos, Vec3 dir, int life) {
        Vector3f d = dir.lengthSqr() < 1.0E-6 ? new Vector3f(0, 0, 1) : dir.normalize().toVector3f();
        PIECES.add(new Piece(e, pos, d, ScreenFx.now(), life, ++seeds * 7919));
    }

    static boolean active() {
        return !PIECES.isEmpty();
    }

    static void clear() {
        PIECES.clear();
    }

    static void render(Vec3 camera, double now) {
        PIECES.removeIf(p -> now - p.start() >= p.life() || now < p.start() - 1);
        for (Piece p : PIECES) {
            float age = (float) Math.max(0, now - p.start());
            draw(p, p.pos().subtract(camera).toVector3f(), age, age / p.life());
        }
    }

    private static void draw(Piece p, Vector3f at, float age, float t) {
        Efeito e = p.e();
        at.add(new Vector3f(p.dir()).mul((float) FxWorld.d(e.deslocamento(), 0))).add(0, (float) FxWorld.d(e.altura(), 0), 0);
        float[] cor = FxDraw.rgb(FxDraw.parse(e.cor(), 0xFFFFFF));
        float[] cor2 = FxDraw.rgb(FxDraw.parse(e.cor2(), 0xFFFFFF));
        float size = (float) FxWorld.d(e.tamanho(), 2);
        float fade = (1 - t) * (1 - t);
        switch (e.tipo()) {
            case "clarao" -> {
                // Blows up fast, then dies away.
                float grow = 0.35f + 0.65f * easeOut(Math.min(1, t * 4));
                float rays = Mth.clamp(FxWorld.i(e.quantidade(), 6) / 32f, 0, 1);
                FxDraw.billboard(at, size * grow * 2.2f, age * 0.01f, FxDraw.FLARE, rays, cor, fade, true);
                FxDraw.billboard(at, size * grow, 0, FxDraw.SOFT, 0.8f, cor2, fade * 1.2f, true);
            }
            case "estrela" -> {
                int count = FxWorld.i(e.quantidade(), 24);
                float length = (float) FxWorld.d(e.comprimento(), 8) * (0.3f + 0.7f * easeOut(Math.min(1, t * 2.5f)));
                for (int k = 0; k < count; k++) {
                    Vector3f ray = FxWorld.sphere(p.seed(), k);
                    float l = length * (0.5f + 0.7f * FxWorld.hash(p.seed(), k, 3));
                    Vector3f from = new Vector3f(ray).mul(l * 0.15f).add(at);
                    Vector3f to = new Vector3f(ray).mul(l).add(at);
                    FxDraw.ribbon(from, to, size * 0.12f * (0.6f + FxWorld.hash(p.seed(), k, 4)), FxDraw.STREAK, 0.7f, cor, fade, true);
                }
            }
            case "anel" -> {
                float radius = (float) FxWorld.d(e.raio(), 4) * easeOut(t);
                float thick = Mth.clamp(size / Math.max(0.5f, radius * 2), 0.03f, 1);
                FxDraw.disk(at, p.dir(), radius * 2, FxDraw.RING, thick, cor, 1 - t, true);
            }
            case "faiscas" -> {
                // Thrown out and falling, drawn as streaks along their speed.
                int count = FxWorld.i(e.quantidade(), 30);
                float speed = (float) FxWorld.d(e.velocidade(), 0.6);
                float length = (float) FxWorld.d(e.comprimento(), 1.2);
                for (int k = 0; k < count; k++) {
                    float life = 0.5f + 0.5f * FxWorld.hash(p.seed(), k, 5);
                    if (t > life) {
                        continue;
                    }
                    Vector3f v = FxWorld.sphere(p.seed(), k).add(0, 0.5f, 0).mul(speed * (0.5f + FxWorld.hash(p.seed(), k, 6)));
                    Vector3f pos = new Vector3f(v).mul(age).add(at).add(0, -0.02f * age * age, 0);
                    Vector3f tail = new Vector3f(v).add(0, -0.04f * age, 0).normalize().mul(-length).add(pos);
                    FxDraw.ribbon(tail, pos, size * 0.06f, FxDraw.STREAK, 0.9f, FxDraw.mix(cor2, cor, t / life), 1 - t / life, true);
                }
            }
            default -> {
                Drawing drawing = EXTRA.get(e.tipo());
                if (drawing != null) {
                    drawing.draw(e, at, p.dir(), age, t, p.seed());
                }
            }
        }
    }

    private static float easeOut(float t) {
        float u = 1 - t;
        return 1 - u * u * u;
    }
}
