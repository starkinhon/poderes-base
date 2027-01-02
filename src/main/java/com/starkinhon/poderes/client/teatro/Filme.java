package com.starkinhon.poderes.client.teatro;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;
import org.lwjgl.opengl.GL30;

import com.starkinhon.poderes.teatro.Arr;
import com.starkinhon.poderes.teatro.Fn;
import com.starkinhon.poderes.teatro.Jo;
import com.starkinhon.poderes.teatro.Js;
import com.starkinhon.poderes.teatro.M4;
import com.starkinhon.poderes.teatro.Mat;
import com.starkinhon.poderes.teatro.Mesh;
import com.starkinhon.poderes.teatro.O3;
import com.starkinhon.poderes.teatro.Tc;
import com.starkinhon.poderes.teatro.Tex;
import com.starkinhon.poderes.teatro.V2;
import com.starkinhon.poderes.teatro.V3;
import com.starkinhon.poderes.teatro.V4;
import com.starkinhon.poderes.teatro.Vox;

/**
 * A ordem em que um golpe vira imagem, a mesma da prévia: o chão e o céu por cima do que o jogo desenhou, as peças, o volume (em
 * metade do tamanho), o que fica na frente dele, o vidro, o brilho e a saída. Também é OpenGL puro, sem Minecraft.
 */
public final class Filme {
    /** O que o mundo de verdade tem de contar pro chão e pro céu, no espaço do golpe. */
    public static final class Lugar {
        /** Distância onde a névoa do jogo começa e acaba. */
        public double longe0 = 200, longe1 = 320;
        /** O pedacinho de bloco entre a origem do golpe e a grade do mundo. */
        public double desX, desY, desZ;
        /** Seno e cosseno do giro do golpe. */
        public double giroS, giroC = 1;
        /** 1 de dia, 0 na noite fechada. */
        public double dia = 1;
        /** Altura da nuvem do jogo, no espaço do golpe. */
        public double nuvem = 1e5;
        /** Quem está em pé na cena e o jogo mesmo desenhou: x, y, z e altura. */
        public final V4[] corpos = new V4[16];
        public int quantos;
        public Lugar() { for (int i = 0; i < 16; i++) corpos[i] = new V4(0, 0, 0, 0); }
    }

    private static final class Quadro { int fbo, cor, fundo, w, h; }

    private static final Quadro CENA = new Quadro(), MEIO = new Quadro(), VIDRO = new Quadro();
    private static final Quadro[] DESCE = new Quadro[6], SOBE = new Quadro[5];
    static {
        for (int i = 0; i < 6; i++) DESCE[i] = new Quadro();
        for (int i = 0; i < 5; i++) SOBE[i] = new Quadro();
    }

    /** Os desenhos de tela inteira de um golpe, com o que é dele. */
    public final Mat chao, ceu, vol, mist, desce, sobe, sai, copia;
    private final Jo palco;
    private final Tex tCena = new Tex(), tProf = new Tex(), tA = new Tex(), tB = new Tex(), tE = new Tex(), tG = new Tex(), tF = new Tex(), tTirado;

    /** palco = o objeto Palco traduzido, com o golpe já montado. */
    public Filme(Jo palco) {
        this.palco = palco;
        Vox antes = (Vox) ((Jo) ((Arr) palco.g("fases")).a[0]).g("v");
        tTirado = Tex.dados(Vox.tirados((Arr) palco.g("fases")), antes.w, antes.d);
        Jo p = (Jo) ((Fn) palco.g("passes")).c(palco);
        chao = (Mat) p.g("chao");
        ceu = (Mat) p.g("ceu");
        vol = (Mat) p.g("vol");
        mist = (Mat) p.g("mist");
        mist.blending = Tc.CustomBlending;
        mist.blendSrc = Tc.OneFactor;
        mist.blendDst = Tc.OneMinusSrcAlphaFactor;
        desce = (Mat) p.g("desce");
        sobe = (Mat) p.g("sobe");
        sai = (Mat) p.g("sai");
        copia = (Mat) p.g("copia");
    }

    /** Adianta a compilação de tudo o que este golpe desenha. true = já está tudo pronto. */
    public boolean adianta() {
        boolean[] ok = {true};
        for (Mat m : new Mat[]{chao, ceu, vol, mist, desce, sobe, sai, copia}) ok[0] &= Pincel.adianta(m, false);
        ((O3) palco.g("cena")).traverse((Fn) (e, a) -> { if (a[0] instanceof Mesh m) ok[0] &= Pincel.adianta(m.material, m instanceof Mesh.Varias); return null; });
        return ok[0];
    }

    private static void poe(Mat m, String k, Object v) {
        if (m.uniforms.g(k) instanceof Jo c) c.p("value", v); else m.uniforms.p(k, new Jo().com("value", v));
    }

    private static int imagem(int w, int h, int dentro, int jeito, int tipo, int filtro, int velha) {
        int id = velha != 0 ? velha : GL11.glGenTextures();
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, id);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, filtro);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, filtro);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_S, GL12.GL_CLAMP_TO_EDGE);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_T, GL12.GL_CLAMP_TO_EDGE);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL12.GL_TEXTURE_MAX_LEVEL, 0);
        GL11.glTexImage2D(GL11.GL_TEXTURE_2D, 0, dentro, w, h, 0, jeito, tipo, 0L);
        return id;
    }

    /** O formato da profundidade tem de ser o do jogo, senão a cópia de um pro outro não passa. */
    public static int fundoDentro = GL11.GL_DEPTH_COMPONENT, fundoJeito = GL11.GL_DEPTH_COMPONENT, fundoTipo = GL11.GL_FLOAT;

    private static Quadro cabe(Quadro q, int w, int h, boolean fundo) {
        w = Math.max(2, w);
        h = Math.max(2, h);
        if (q.w == w && q.h == h) return q;
        if (q.fbo == 0) q.fbo = GL30.glGenFramebuffers();
        q.w = w;
        q.h = h;
        q.cor = imagem(w, h, GL30.GL_RGBA16F, GL11.GL_RGBA, GL11.GL_FLOAT, GL11.GL_LINEAR, q.cor);
        GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, q.fbo);
        GL30.glFramebufferTexture2D(GL30.GL_FRAMEBUFFER, GL30.GL_COLOR_ATTACHMENT0, GL11.GL_TEXTURE_2D, q.cor, 0);
        if (fundo) {
            q.fundo = imagem(w, h, fundoDentro, fundoJeito, fundoTipo, GL11.GL_NEAREST, q.fundo);
            GL30.glFramebufferTexture2D(GL30.GL_FRAMEBUFFER, fundoJeito == GL30.GL_DEPTH_STENCIL ? GL30.GL_DEPTH_STENCIL_ATTACHMENT : GL30.GL_DEPTH_ATTACHMENT, GL11.GL_TEXTURE_2D, q.fundo, 0);
        }
        return q;
    }

    private static void liga(Quadro q) {
        GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, q.fbo);
        GL11.glViewport(0, 0, q.w, q.h);
    }

    /**
     * Desenha o instante que o golpe acabou de montar (Palco.quadro já rodou com a câmera certa).
     * tela: o quadro do jogo, de onde sai a profundidade e pra onde vai o resultado. cor e fundo: as texturas da cena como o jogo deixou.
     * brilho: quanto a noite puxa a saída (uGan da prévia).
     */
    public void desenha(int tela, int cor, int fundo, int w, int h, M4 vista, M4 proj, V3 olho, Lugar l) {
        Pincel.comeca();
        Pincel.camera(vista, proj, olho);
        O3 cena = (O3) palco.g("cena");
        cena.updateMatrixWorld();
        Jo u = (Jo) palco.g("U"), golpe = (Jo) palco.g("golpe");
        M4 ip = proj.clone().invert(), iv = vista.clone().invert();

        cabe(CENA, w, h, true);
        GL30.glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, tela);
        GL30.glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, CENA.fbo);
        GL30.glBlitFramebuffer(0, 0, w, h, 0, 0, w, h, GL11.GL_COLOR_BUFFER_BIT | GL11.GL_DEPTH_BUFFER_BIT, GL11.GL_NEAREST);
        liga(CENA);

        // o mundo e o céu
        Pincel.fora(tCena, cor);
        Pincel.fora(tProf, fundo);
        for (Mat m : new Mat[]{chao, ceu}) {
            poe(m, "uCena", tCena);
            poe(m, "uProf", tProf);
            poe(m, "uIP", ip);
            poe(m, "uIV", iv);
            poe(m, "uGiro", new V2(l.giroS, l.giroC));
            poe(m, "uLonge", new V2(l.longe0, l.longe1));
            poe(m, "uDesl", new V3(l.desX, l.desY, l.desZ));
            poe(m, "uDia", l.dia);
            poe(m, "uTirado", tTirado);
            poe(m, "uGanho", 1 / (.35 + .65 * l.dia));
            poe(m, "uNuvem", l.nuvem);
            poe(m, "uCorpos", (double) l.quantos);
            poe(m, "uCorpo", new Arr((Object[]) l.corpos));
        }
        Pincel.tela(chao);
        Pincel.tela(ceu);

        // as peças, menos as que estão mais perto que o volume
        Jo v = (Jo) palco.g("vol");
        boolean temVol = vol != null && Js.b(v.g("liga")), naFrente = false;
        V4 vs = temVol ? (V4) ((Jo) ((Jo) v.g("u")).g("uVS")).g("value") : null;
        double cv = temVol ? dist(olho, vs.x, vs.y, vs.z) : 0;
        for (Object g : cena.children.lista()) for (Object x : ((O3) g).children.lista()) {
            O3 o = (O3) x;
            Object em = o.userData.g("em");
            if (!Js.b(em)) continue;
            boolean f = temVol && o.visible && (!(em instanceof V3 e) || dist(olho, e.x, e.y, e.z) < cv);
            o.layers.p("mask", f ? 8. : 1.);
            naFrente |= f;
        }
        Pincel.pecas(cena, 0);

        if (temVol) {
            double div = golpe != null && Js.b(golpe.g("volDiv")) ? Js.n(golpe.g("volDiv")) : 2;
            cabe(MEIO, (int) Math.round(w / div), (int) Math.round(h / div), false);
            Pincel.fora(tF, CENA.fundo);
            poe(vol, "uProf", tF);
            poe(vol, "uIP", ip);
            poe(vol, "uIV", iv);
            poe(vol, "uPassos", Js.b(v.g("passos")) ? v.g("passos") : (Object) 60.);
            double[] c = caixa(vs, vista, proj);
            liga(MEIO);
            if (c != null) {
                GL11.glDisable(GL11.GL_SCISSOR_TEST);
                GL11.glClearColor(0, 0, 0, 0);
                GL11.glClear(GL11.GL_COLOR_BUFFER_BIT);
                corta(c, MEIO);
            }
            Pincel.tela(vol);
            Pincel.fora(tE, MEIO.cor);
            poe(mist, "uE", tE);
            liga(CENA);
            if (c != null) corta(c, CENA);
            Pincel.tela(mist);
            GL11.glDisable(GL11.GL_SCISSOR_TEST);
        }
        if (naFrente) Pincel.pecas(cena, 3);

        // o vidro entorta o que já está desenhado
        if (copia != null && temVidro(cena)) {
            cabe(VIDRO, w, h, false);
            Pincel.fora(tA, CENA.cor);
            Pincel.fora(tF, CENA.fundo);
            poe(copia, "uA", tA);
            poe(copia, "uPr", tF);
            poe(copia, "uIP", ip);
            liga(VIDRO);
            Pincel.tela(copia);
            ((Jo) u.g("uCena")).p("value", Pincel.fora(tG, VIDRO.cor));
            if (u.g("uTela") instanceof Jo t) ((V2) t.g("value")).set(w, h);
            liga(CENA);
            Pincel.pecas(cena, 4);
        }

        // o brilho
        poe(desce, "uAz", golpe != null && Js.b(golpe.g("brilhoSo")) ? 0. : 1.);
        Quadro de = CENA;
        for (int i = 0; i < 6; i++) {
            cabe(DESCE[i], w >> i + 1, h >> i + 1, false);
            poe(desce, "uA", Pincel.fora(tA, de.cor));
            poe(desce, "uPx", new V2(1. / de.w, 1. / de.h));
            poe(desce, "uLim", i == 0 ? .8 : 0.);
            liga(DESCE[i]);
            Pincel.tela(desce);
            de = DESCE[i];
        }
        poe(sobe, "uK", .82);
        for (int i = 4; i >= 0; i--) {
            cabe(SOBE[i], DESCE[i].w, DESCE[i].h, false);
            poe(sobe, "uA", Pincel.fora(tA, de.cor));
            poe(sobe, "uB", Pincel.fora(tB, DESCE[i].cor));
            poe(sobe, "uPx", new V2(1. / de.w, 1. / de.h));
            liga(SOBE[i]);
            Pincel.tela(sobe);
            de = SOBE[i];
        }

        // a saída, com as dobras de tela do golpe
        Jo psa = (Jo) palco.g("PSA");
        for (String k : psa.nomes()) poe(sai, k, ((Jo) psa.g(k)).g("value"));
        poe(sai, "uA", Pincel.fora(tA, CENA.cor));
        poe(sai, "uB", Pincel.fora(tB, de.cor));
        poe(sai, "uPr", Pincel.fora(tF, CENA.fundo));
        poe(sai, "uK", golpe != null && golpe.g("bloom") != null ? golpe.g("bloom") : (Object) .3);
        poe(sai, "uAsp", w / (double) h);
        poe(sai, "uGan", 1 + 1.5 * (1 - l.dia));
        GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, tela);
        GL11.glViewport(0, 0, w, h);
        Pincel.tela(sai);
        Pincel.termina();

        // quem vier depois (outro golpe) enxerga os corpos e as peças cheias deste
        GL30.glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, CENA.fbo);
        GL30.glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, tela);
        GL11.glDepthMask(true);
        GL30.glBlitFramebuffer(0, 0, w, h, 0, 0, w, h, GL11.GL_DEPTH_BUFFER_BIT, GL11.GL_NEAREST);
        GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, tela);
    }

    private static double dist(V3 a, double x, double y, double z) { return Math.sqrt((a.x - x) * (a.x - x) + (a.y - y) * (a.y - y) + (a.z - z) * (a.z - z)); }

    private static boolean temVidro(O3 o) {
        if (!o.visible) return false;
        if (Js.b(o.userData.g("vidro"))) return true;
        for (Object x : o.children.lista()) if (temVidro((O3) x)) return true;
        return false;
    }

    private static void corta(double[] c, Quadro q) {
        GL11.glEnable(GL11.GL_SCISSOR_TEST);
        GL11.glScissor((int) Math.floor(c[0] * q.w), (int) Math.floor(c[1] * q.h), (int) Math.ceil(c[2] * q.w) + 2, (int) Math.ceil(c[3] * q.h) + 2);
    }

    /** O pedaço da tela onde o volume pode aparecer; null = pode ser a tela toda. */
    private static double[] caixa(V4 s, M4 vista, M4 proj) {
        V3 p = new V3(s.x, s.y, s.z).applyMatrix4(vista);
        double r = s.w * 1.05, d = -p.z;
        if (d < r * 1.15 + .1) return null;
        double[] x = lado(p.x, proj.e[0], r, d), y = lado(p.y, proj.e[5], r, d);
        return new double[]{x[0], y[0], Math.max(0, x[1] - x[0]), Math.max(0, y[1] - y[0])};
    }
    private static double[] lado(double c, double k, double r, double d) {
        double a = Math.atan2(c, d), b = Math.asin(Math.min(1, r / Math.hypot(c, d)));
        return new double[]{Math.max(0, .5 + k * Math.tan(Math.max(-1.5, a - b)) / 2), Math.min(1, .5 + k * Math.tan(Math.min(1.5, a + b)) / 2)};
    }

    public void solta() {
        Pincel.solta((O3) palco.g("cena"));
        for (Mat m : new Mat[]{chao, ceu, vol}) if (m != null) Pincel.solta(m.uniforms);
    }
}
