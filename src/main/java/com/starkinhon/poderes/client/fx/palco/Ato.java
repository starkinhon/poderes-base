package com.starkinhon.poderes.client.fx.palco;

import org.joml.Vector3f;

import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

// One big effect on stage (Palco): a class of its own per move. Everything comes out of t, the seconds since it began, so
// it can be the preview page's formulas line by line. Places are in blocks from ancora, never in world coordinates: far from
// the world's origin those lose their decimals on the card.
public abstract class Ato {
    public enum Modo {
        // Writes depth: a stone, ice. Its .fsh gives the finished colour.
        SOLIDA,
        // Light added to what is there.
        SOMA,
        // Laid over what is there. The .fsh gives the colour already times its alpha.
        COBRE,
        // COBRE, only the faces turned away from the eye, or only the ones turned to it (a shell seen through: one, then the other).
        FUNDO, FRENTE
    }

    ResourceLocation pasta;
    private double nasceu;
    private double cortado = -1;

    // Whose move it is (-1: nobody known), where it began (on a whole block) and which way it went.
    public int dono = -1;
    public Vec3 ancora = Vec3.ZERO;
    public Vector3f rumo = new Vector3f(0, 0, 1);
    // Where it really began, from ancora.
    public Vector3f origem = new Vector3f();
    // Seconds since it began, and since it was cut off (-1: it was not).
    public float t;
    public float corte = -1;
    // The numbers all of its shaders get.
    public final Vals v = new Vals();
    // How much what is brighter than white spills around it.
    public float brilho = 0.3f;
    // The volume (vol.fsh) is drawn this frame, in how many steps, and the ball it fits in: only that piece of the screen is worked out.
    public boolean volume;
    public int passos = 40;
    public final Vector3f bola = new Vector3f();
    public float raio = 8;
    // How dark the place gets, 0 to 1, and how far from ancora.
    public float escuro;
    public float escuroAte = 60;

    void comeca(ResourceLocation pasta, int dono, Vec3 pos, Vec3 dir, double agora) {
        this.pasta = pasta;
        this.dono = dono;
        nasceu = agora;
        ancora = new Vec3(Math.floor(pos.x), Math.floor(pos.y + 0.01), Math.floor(pos.z));
        origem = de(pos);
        if (dir.lengthSqr() > 1.0e-6) {
            rumo = dir.normalize().toVector3f();
        }
        nasce();
    }

    void relogio(double agora) {
        t = (float) (agora - nasceu);
        corte = cortado < 0 ? -1 : (float) (agora - cortado);
    }

    void corta(double agora) {
        if (cortado < 0) {
            cortado = agora;
        }
    }

    boolean acabou() {
        return t > fim() || corte > 1;
    }

    // ---------- what each move says ----------

    // Once, before the first frame: its shapes and dice.
    public void nasce() {
    }

    // The server said another moment of the move ("acerto", "solta"...).
    public void momento(String qual, Vec3 pos, Vec3 dir, int ticks) {
    }

    // Every frame: works out this instant (v, volume, escuro) and its lights (luz).
    public abstract void quadro();

    // How many seconds it lasts.
    public abstract float fim();

    // Draws the solid shapes (desenha).
    public void solidos() {
    }

    // Draws the shapes that go over the volume: light, energy.
    public void energia() {
    }

    // Frees its shapes (Malha.livra).
    public void livra() {
    }

    // ---------- tools ----------

    // A shader of its folder on a shape. proprios: numbers only for this drawing (may be null).
    protected final void desenha(String shader, Malha malha, Modo modo, Vals proprios) {
        Palco.desenha(this, shader, malha, modo, proprios);
    }

    // Lights the blocks and bodies around pos this frame. forca about 1 is strong; alcance in blocks.
    protected final void luz(Vector3f pos, float r, float g, float b, float forca, float alcance) {
        Palco.luz(this, pos, r, g, b, forca, alcance);
    }

    // A world position, from ancora.
    protected final Vector3f de(Vec3 p) {
        return new Vector3f((float) (p.x - ancora.x), (float) (p.y - ancora.y), (float) (p.z - ancora.z));
    }

    // The owner's feet now, or where it began when they are gone.
    protected final Vector3f pes() {
        Entity e = Minecraft.getInstance().level == null ? null : Minecraft.getInstance().level.getEntity(dono);
        return e == null ? new Vector3f(origem) : de(e.getPosition(Palco.parcial()));
    }

    // 1 while it goes on, down to 0 in this many seconds once it is cut off. Multiply what shines by it.
    protected final float vivo(float segundos) {
        return corte < 0 ? 1 : 1 - suave(corte / segundos);
    }

    public static float prende(float x) {
        return Math.clamp(x, 0, 1);
    }

    // 0 to 1, slow at both ends.
    public static float suave(float x) {
        x = prende(x);
        return x * x * (3 - 2 * x);
    }

    // 0 to 1, out fast and braking.
    public static float freia(float x, float quanto) {
        return 1 - (float) Math.pow(1 - prende(x), quanto);
    }

    public static float mistura(float a, float b, float k) {
        return a + (b - a) * k;
    }
}
