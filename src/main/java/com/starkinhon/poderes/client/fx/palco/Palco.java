package com.starkinhon.poderes.client.fx.palco;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.starkinhon.poderes.PoderesMod;
import com.starkinhon.poderes.client.fx.FxConfig;
import com.starkinhon.poderes.client.fx.FxPost;
import com.starkinhon.poderes.client.fx.FxShaders;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;

// The stage of the big effects: who is on (Ato), and the drawing of a frame. In order: the world lit by everybody's lights,
// then from the farthest to the nearest the solid shapes, the volume and the energy of each one, and at last the glow.
// A move comes in with registra(); it starts by itself at the move's first moment (Fx.effects on the server).
public final class Palco {
    private static final int MAX = 8;
    private static final int LUZES = 8;
    private static final int NIVEIS = 5;
    private static final double LONGE = 256;

    private record Golpe(ResourceLocation pasta, Supplier<Ato> novo, String comeco) {
    }

    private record Ativo(String golpe, Ato ato) {
    }

    private record Luz(float x, float y, float z, float r, float g, float b, float forca, float alcance) {
    }

    private static final Map<String, Golpe> GOLPES = new HashMap<>();
    private static final List<Ativo> ATIVOS = new ArrayList<>();
    private static final List<Luz> ACESAS = new ArrayList<>();
    private static final TextureTarget[] DESCE = new TextureTarget[NIVEIS];
    private static final TextureTarget[] SOBE = new TextureTarget[NIVEIS];
    private static TextureTarget hdr;
    private static TextureTarget fumaca;
    private static long ticks;
    private static float parcial;
    private static Vec3 camera = Vec3.ZERO;
    private static boolean solidos;

    private Palco() {
    }

    // golpe: the name given to Fx.effects. comeco: the moment that puts it on stage. pasta: <your mod>:<folder> of its shaders
    // (assets/<your mod>/fx/<folder>). Call it once, when the client starts.
    public static void registra(String golpe, String comeco, ResourceLocation pasta, Supplier<Ato> novo) {
        GOLPES.put(golpe, new Golpe(pasta, novo, comeco));
    }

    // The player's card, options and shader pack let this move have its big effect. If not, the "vfx" of its file marked
    // "reserva" play instead.
    public static boolean faz(String golpe) {
        Golpe g = GOLPES.get(golpe);
        return g != null && FxConfig.get(FxConfig.EFFECT_QUALITY) > 0 && !FxShaders.flat() && Gl.serve(g.pasta());
    }

    public static void momento(String golpe, String qual, Vec3 pos, Vec3 dir, int entidade, int tick, int dono) {
        if (!faz(golpe)) {
            return;
        }
        Golpe g = GOLPES.get(golpe);
        int de = dono >= 0 ? dono : entidade;
        if (!qual.equals(g.comeco())) {
            // the newest one of theirs: an older one may still be fading out
            for (int i = ATIVOS.size() - 1; i >= 0; i--) {
                Ativo a = ATIVOS.get(i);
                if (a.golpe().equals(golpe) && a.ato().dono == de) {
                    a.ato().momento(qual, pos, dir, tick);
                    return;
                }
            }
            return;
        }
        if (ATIVOS.size() >= MAX) {
            ATIVOS.removeFirst().ato().livra();
        }
        Ato novo = g.novo().get();
        novo.comeca(g.pasta(), de, pos, dir, agora());
        ATIVOS.add(new Ativo(golpe, novo));
    }

    // owner's move was cut off.
    public static void corta(int dono) {
        for (Ativo a : ATIVOS) {
            if (a.ato().dono == dono) {
                a.ato().corta(agora());
            }
        }
    }

    public static void limpa() {
        ATIVOS.forEach(a -> a.ato().livra());
        ATIVOS.clear();
    }

    public static void carrega(ResourceManager arquivos) {
        limpa();
        Gl.carrega(arquivos);
    }

    // Once a client tick, never while the game is paused.
    public static void tick() {
        ticks++;
        Gl.confere();
    }

    public static boolean ativo() {
        return !ATIVOS.isEmpty();
    }

    static float parcial() {
        return parcial;
    }

    private static double agora() {
        return (ticks + (double) parcial) / 20;
    }

    static void desenha(Ato a, String shader, Malha malha, Ato.Modo modo, Vals proprios) {
        solidos |= modo == Ato.Modo.SOLIDA;
        Gl.malha(Gl.em(a.pasta, shader), malha, modo, a.v, proprios);
    }

    static void luz(Ato a, Vector3f p, float r, float g, float b, float forca, float alcance) {
        if (forca > 0.001f && alcance > 0) {
            ACESAS.add(new Luz((float) (a.ancora.x - camera.x) + p.x, (float) (a.ancora.y - camera.y) + p.y, (float) (a.ancora.z - camera.z) + p.z,
                    r, g, b, forca, alcance));
        }
    }

    // ---------- a frame ----------

    // After the level and before the small effects; the scene was already copied (FxPost.captureScene).
    public static void quadro(RenderLevelStageEvent event) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null) {
            limpa();
            return;
        }
        parcial = event.getPartialTick().getGameTimeDeltaPartialTick(false);
        camera = event.getCamera().getPosition();
        double agora = agora();
        for (Iterator<Ativo> it = ATIVOS.iterator(); it.hasNext();) {
            Ato a = it.next().ato();
            a.relogio(agora);
            if (a.acabou()) {
                a.livra();
                it.remove();
            }
        }
        List<Ato> cena = new ArrayList<>();
        for (Ativo a : ATIVOS) {
            if (faz(a.golpe()) && a.ato().ancora.distanceTo(camera) < LONGE) {
                cena.add(a.ato());
            }
        }
        if (cena.isEmpty()) {
            return;
        }
        cena.sort(Comparator.comparingDouble(a -> -a.ancora.distanceToSqr(camera)));
        Gl.comeca();
        try {
            pinta(cena, event, level);
        } catch (RuntimeException e) {
            PoderesMod.LOGGER.error("The big effects failed to draw", e);
            limpa();
        } finally {
            Gl.termina();
        }
    }

    private static void pinta(List<Ato> cena, RenderLevelStageEvent event, ClientLevel level) {
        RenderTarget jogo = Minecraft.getInstance().getMainRenderTarget();
        int w = jogo.width, h = jogo.height;
        float dia = level.dimensionType().hasSkyLight() ? Ato.prende((level.getSkyDarken(parcial) - 0.2f) / 0.8f) : 1;
        ACESAS.clear();
        float brilho = 0;
        for (Ato a : cena) {
            comuns(a.v, a.ancora, event, w, h, dia).set("uT", a.t).set("uOrigem", a.origem).set("uRumo", a.rumo);
            a.quadro();
            a.v.set("uBola", a.bola.x, a.bola.y, a.bola.z, a.raio);
            brilho = Math.max(brilho, a.brilho);
        }

        hdr = Gl.quadro(hdr, w, h, true);
        hdr.copyDepthFrom(jogo);
        hdr.bindWrite(true);
        Gl.imagem("uCena", FxPost.sceneColor());
        Gl.imagem("uProf", FxPost.sceneDepth());
        Vals mundo = comuns(new Vals(), camera, event, w, h, dia);
        iluminacao(mundo, cena);
        Gl.tela(Gl.motor("cena"), mundo, null, false);

        solidos = false;
        for (Ato a : cena) {
            a.solidos();
            if (a.volume) {
                volume(a, w, h);
            }
            hdr.bindWrite(true);
            Gl.imagem("uProf", FxPost.sceneDepth());
            a.energia();
        }

        boolean bloom = FxConfig.on(FxConfig.BLOOM) && brilho > 0;
        if (bloom) {
            espalha(w, h, mundo);
        }
        jogo.bindWrite(true);
        Gl.imagem("uA", hdr.getColorTextureId());
        Gl.imagem("uB", (bloom ? SOBE[0] : hdr).getColorTextureId());
        Gl.tela(Gl.motor("sai"), mundo, new Vals().set("uBrilho", bloom ? brilho : 0), false);
        if (solidos) {
            // the small effects that come next hide behind our stones too
            jogo.copyDepthFrom(hdr);
            FxPost.refreshDepth();
        }
    }

    private static Vals comuns(Vals v, Vec3 ancora, RenderLevelStageEvent event, int w, int h, float dia) {
        Vector3f c = camera.subtract(ancora).toVector3f();
        Matrix4f vista = new Matrix4f(event.getModelViewMatrix()).translate(-c.x, -c.y, -c.z);
        return v.set("uCam", c).set("viewMatrix", vista).set("projectionMatrix", event.getProjectionMatrix())
                .set("uIP", new Matrix4f(event.getProjectionMatrix()).invert()).set("uIV", new Matrix4f(vista).invert())
                .set("uTela", w, h).set("uDia", dia);
    }

    private static void iluminacao(Vals v, List<Ato> cena) {
        ACESAS.sort(Comparator.comparingDouble(l -> -l.forca() * l.alcance() / (1 + Mth.length(l.x(), l.y(), l.z()) / 24)));
        int n = Math.min(LUZES, ACESAS.size());
        float[] onde = new float[LUZES * 4], cor = new float[LUZES * 4];
        for (int i = 0; i < n; i++) {
            Luz l = ACESAS.get(i);
            System.arraycopy(new float[] {l.x(), l.y(), l.z(), l.alcance()}, 0, onde, i * 4, 4);
            System.arraycopy(new float[] {l.r(), l.g(), l.b(), l.forca()}, 0, cor, i * 4, 4);
        }
        v.set("uLuzes", n).set("uLuzP", onde).set("uLuzC", cor).set("uEscuro", 0);
        float mais = 0;
        for (Ato a : cena) {
            if (a.escuro > mais) {
                mais = a.escuro;
                Vector3f p = a.ancora.subtract(camera).toVector3f();
                v.set("uEscuro", a.escuro).set("uEscuroP", p.x, p.y, p.z, a.escuroAte);
            }
        }
    }

    // At half the screen's size (a third on the light quality), stopped by whatever stands in front of it.
    private static void volume(Ato a, int w, int h) {
        float[] onde = recorte(a);
        if (onde[2] <= onde[0] || onde[3] <= onde[1]) {
            return;
        }
        boolean leve = FxConfig.get(FxConfig.EFFECT_QUALITY) < 2;
        int parte = (leve ? 3 : 2) + (h > 1200 ? 1 : 0);
        fumaca = Gl.quadro(fumaca, w / parte, h / parte, false);
        fumaca.setClearColor(0, 0, 0, 0);
        fumaca.clear(Minecraft.ON_OSX);
        fumaca.bindWrite(true);
        corta(fumaca, onde);
        Gl.imagem("uProf", hdr.getDepthTextureId());
        Gl.tela(Gl.em(a.pasta, "vol"), a.v, new Vals().set("uPassos", leve ? a.passos * 2 / 3 : a.passos), false);
        hdr.bindWrite(true);
        corta(hdr, onde);
        Gl.imagem("uProf", FxPost.sceneDepth());
        Gl.imagem("uA", fumaca.getColorTextureId());
        Gl.tela(Gl.motor("junta"), a.v, null, true);
        RenderSystem.disableScissor();
    }

    private static void corta(RenderTarget t, float[] o) {
        int x = Mth.floor(o[0] * t.width), y = Mth.floor(o[1] * t.height);
        RenderSystem.enableScissor(x, y, Math.max(1, Mth.ceil(o[2] * t.width) - x), Math.max(1, Mth.ceil(o[3] * t.height) - y));
    }

    // The piece of the screen its ball is on (0 to 1: left, bottom, right, top).
    private static float[] recorte(Ato a) {
        Vector3f c = new Matrix4f().set(a.v.get("viewMatrix")).transformPosition(new Vector3f(a.bola));
        Matrix4f p = new Matrix4f().set(a.v.get("projectionMatrix"));
        float r = a.raio;
        if (r - c.z < 0.05f) {
            return new float[4];
        }
        if (-c.z - r < 0.1f) {
            return new float[] {0, 0, 1, 1};
        }
        float[] o = {1, 1, 0, 0};
        for (int i = 0; i < 8; i++) {
            Vector4f q = p.transform(new Vector4f(c.x + ((i & 1) == 0 ? -r : r), c.y + ((i & 2) == 0 ? -r : r), c.z + ((i & 4) == 0 ? -r : r), 1));
            float x = Ato.prende(q.x / q.w * 0.5f + 0.5f), y = Ato.prende(q.y / q.w * 0.5f + 0.5f);
            o[0] = Math.min(o[0], x);
            o[1] = Math.min(o[1], y);
            o[2] = Math.max(o[2], x);
            o[3] = Math.max(o[3], y);
        }
        return o;
    }

    // The glow: only what the effects added to the world spills, never the world's own white.
    private static void espalha(int w, int h, Vals v) {
        int de = hdr.getColorTextureId(), dw = w, dh = h;
        for (int i = 0; i < NIVEIS; i++) {
            DESCE[i] = Gl.quadro(DESCE[i], w >> i + 1, h >> i + 1, false);
            DESCE[i].bindWrite(true);
            Gl.imagem("uA", de);
            Gl.tela(Gl.motor("desce"), v, new Vals().set("uPx", 1f / dw, 1f / dh).set("uPrimeiro", i == 0 ? 1 : 0), false);
            de = DESCE[i].getColorTextureId();
            dw = DESCE[i].width;
            dh = DESCE[i].height;
        }
        for (int i = NIVEIS - 2; i >= 0; i--) {
            SOBE[i] = Gl.quadro(SOBE[i], DESCE[i].width, DESCE[i].height, false);
            SOBE[i].bindWrite(true);
            Gl.imagem("uA", de);
            Gl.imagem("uB", DESCE[i].getColorTextureId());
            Gl.tela(Gl.motor("sobe"), v, new Vals().set("uPx", 1f / DESCE[i + 1].width, 1f / DESCE[i + 1].height), false);
            de = SOBE[i].getColorTextureId();
        }
    }
}
