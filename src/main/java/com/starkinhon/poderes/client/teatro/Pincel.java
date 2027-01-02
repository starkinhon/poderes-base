package com.starkinhon.poderes.client.teatro;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL14;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL31;
import org.lwjgl.opengl.GL33;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

import com.starkinhon.poderes.teatro.Arr;
import com.starkinhon.poderes.teatro.At;
import com.starkinhon.poderes.teatro.Co;
import com.starkinhon.poderes.teatro.Geo;
import com.starkinhon.poderes.teatro.Jo;
import com.starkinhon.poderes.teatro.Js;
import com.starkinhon.poderes.teatro.M3;
import com.starkinhon.poderes.teatro.M4;
import com.starkinhon.poderes.teatro.Mat;
import com.starkinhon.poderes.teatro.Mesh;
import com.starkinhon.poderes.teatro.Num;
import com.starkinhon.poderes.teatro.O3;
import com.starkinhon.poderes.teatro.Ps;
import com.starkinhon.poderes.teatro.Tc;
import com.starkinhon.poderes.teatro.Tex;
import com.starkinhon.poderes.teatro.V2;
import com.starkinhon.poderes.teatro.V3;
import com.starkinhon.poderes.teatro.V4;

/**
 * Desenha na placa de vídeo as peças que o teatro monta, do mesmo jeito que o three desenha na prévia (ordem, mistura, lados, cópias).
 * É OpenGL puro: não conhece o Minecraft, então roda também na bancada de teste. Quem chama deixa o estado da placa em ordem antes e depois (Mesa).
 * Tudo aqui é do fio que desenha.
 */
public final class Pincel {
    private static final String TOPO = "#version 330 core\n";
    private static final String VERTICE = TOPO + "uniform mat4 modelMatrix,viewMatrix,projectionMatrix; uniform vec3 cameraPosition;\nin vec3 position; in vec3 normal; in vec2 uv;\n";
    private static final String COPIA = "in mat4 instanceMatrix;\n#define USE_INSTANCING\n";
    private static final String PONTO = TOPO + "uniform mat4 viewMatrix; uniform vec3 cameraPosition;\n";
    private static final Ps VALOR = new Ps("value");
    private static final int UNIDADES = 12;

    private record Uniform(String nome, int onde, int tipo, int quantos, int unidade, float[] foi, boolean[] ja) {}

    private static final class Programa {
        final String nome;
        int id, v, f;
        boolean pronto, quebrado;
        final long pedido = System.nanoTime();
        Uniform[] uniforms = {};
        final Map<String, Integer> lugar = new HashMap<>();
        Programa(String nome) { this.nome = nome; }
    }

    /** O material já casado com o programa dele: de cada uniform, a caixinha { value } que o golpe mexe. */
    private static final class Casado {
        Programa p;
        Jo[] caixa;
        Jo dono;
    }

    private static final class Dado { int id, bytes; Num de; }
    private static final class Foto { int id, alvo; boolean fora; Object de; int w, h; }
    private record Peca(Mesh m, int ordem, double z, int vez) {}

    private static final Map<String, Programa> PROGRAMAS = new HashMap<>();
    /** Lê uma imagem de arquivo (a pele de alguém) como { largura, altura, RGBA }. */
    public static Function<String, Object[]> imagens = n -> null;
    /** Pra onde vai o aviso de um shader que não compilou. */
    public static java.util.function.Consumer<String> aviso = System.err::println;

    /** As texturas dos blocos que voam: uma folha por bloco (GL_TEXTURE_2D_ARRAY). */
    public static int blocos;

    /** A poeira e as lascas saem na cor do chão do jogo (PO: escuro, claro, lasca), e não na areia das prévias. */
    public static boolean poDoJogo;
    public static final float[] PO = {.5f, .36f, .2f, .9f, .7f, .43f, .62f, .44f, .24f};
    private static final String[][] AREIA = {{"vec3(.50,.36,.20)", "vec3(.30,.22,.14)"}, {"vec3(.90,.70,.43)", "vec3(.66,.54,.38)"}, {"vec3(.62,.44,.24)", "vec3(.40,.28,.17)"}};
    private static String po(String f) {
        if (!poDoJogo) return f;
        String s = f;
        for (int i = 0; i < 3; i++) for (String a : AREIA[i]) s = s.replace(a, "uPo[" + i + "]");
        return s.equals(f) ? f : "uniform vec3 uPo[3];\n" + s;
    }

    private static int ruido, vazia, quadro, ultimoPrograma;
    private static final float[] TMP = new float[64 * 16];

    public static final double[] VISTA = new double[16], PROJ = new double[16];
    private static double cx, cy, cz;

    private Pincel() {}

    // ---------- programas ----------

    /** Medida de desenvolvimento (-Pfrio): um comentário novo em cada abertura, pra placa não reaproveitar o que já compilou antes. */
    private static final String FRIO = Boolean.getBoolean("poderes.frio") ? "\n// " + System.nanoTime() + "\n" : null;
    private static int parte(int tipo, String fonte) {
        int id = GL20.glCreateShader(tipo);
        GL20.glShaderSource(id, FRIO == null ? fonte : fonte + FRIO);
        GL20.glCompileShader(id);
        return id;
    }

    /** A placa compila em fios dela e diz quando acabou, sem parar o jogo? null = ainda não perguntei. */
    private static Boolean aoLado;
    static boolean aoLado() {
        if (aoLado == null) {
            var c = org.lwjgl.opengl.GL.getCapabilities();
            aoLado = c.GL_KHR_parallel_shader_compile || c.GL_ARB_parallel_shader_compile;
            if (c.GL_KHR_parallel_shader_compile) org.lwjgl.opengl.KHRParallelShaderCompile.glMaxShaderCompilerThreadsKHR(-1);
            else if (c.GL_ARB_parallel_shader_compile) org.lwjgl.opengl.ARBParallelShaderCompile.glMaxShaderCompilerThreadsARB(-1);
        }
        return aoLado;
    }
    private static final int ACABOU = 0x91B1;
    private static final long PACIENCIA = 3_000_000_000L;
    /** Ainda compilando: pedir o resultado agora pararia o jogo até acabar. */
    private static boolean compilando(Programa p) {
        return !p.pronto && aoLado() && GL20.glGetProgrami(p.id, ACABOU) == 0 && System.nanoTime() - p.pedido < PACIENCIA;
    }
    /** Quanto o jogo já ficou parado por causa de desenhos novos (nanossegundos), e quantos foram pedidos. Pro contador de efeito. */
    public static long parado;
    public static int pedidos;

    private static Programa pede(Mat m, boolean copias) {
        String k = (copias ? "I" : "") + m.vertexShader + "\n//@@\n" + m.fragmentShader;
        return PROGRAMAS.computeIfAbsent(k, x -> {
            long q = System.nanoTime();
            aoLado();
            Programa p = new Programa(m.fragmentShader.substring(Math.max(0, m.fragmentShader.length() - 90)).replace('\n', ' '));
            p.v = parte(GL20.GL_VERTEX_SHADER, VERTICE + (copias ? COPIA : "") + m.vertexShader);
            p.f = parte(GL20.GL_FRAGMENT_SHADER, PONTO + po(m.fragmentShader));
            p.id = GL20.glCreateProgram();
            GL20.glAttachShader(p.id, p.v);
            GL20.glAttachShader(p.id, p.f);
            GL20.glBindAttribLocation(p.id, 0, "position");
            GL20.glLinkProgram(p.id);
            pedidos++;
            parado += System.nanoTime() - q;
            return p;
        });
    }

    /** Manda um material pra compilar sem esperar por ele. Diz se ele já pode ser usado. */
    public static boolean adianta(Mat m, boolean copias) { return m == null || m.fragmentShader == null || !compilando(pede(m, copias)); }

    /** Quantos ainda não foram conferidos. Confere os que a placa já acabou; se ela não sabe dizer, um por chamada, pra não travar um quadro. */
    public static int confere() {
        int falta = 0;
        long q = System.nanoTime();
        boolean um = false;
        for (Programa p : PROGRAMAS.values()) if (!p.pronto) {
            if (um && (!aoLado() || System.nanoTime() - q > 2_000_000) || compilando(p)) falta++;
            else {
                termina(p);
                um = true;
            }
        }
        return falta;
    }

    public static int quebrados() { return (int) PROGRAMAS.values().stream().filter(p -> p.quebrado).count(); }

    private static void termina(Programa p) {
        long desde = System.nanoTime();
        p.pronto = true;
        if (GL20.glGetProgrami(p.id, GL20.GL_LINK_STATUS) == 0) {
            p.quebrado = true;
            aviso.accept("shader que não compilou: ..." + p.nome + "\n" + GL20.glGetShaderInfoLog(p.v) + GL20.glGetShaderInfoLog(p.f) + GL20.glGetProgramInfoLog(p.id));
        } else {
            List<Uniform> l = new ArrayList<>();
            int un = 0;
            try (MemoryStack s = MemoryStack.stackPush()) {
                IntBuffer q = s.mallocInt(1), t = s.mallocInt(1);
                for (int i = 0, n = GL20.glGetProgrami(p.id, GL20.GL_ACTIVE_UNIFORMS); i < n; i++) {
                    String nome = GL20.glGetActiveUniform(p.id, i, q, t);
                    int onde = GL20.glGetUniformLocation(p.id, nome), tipo = t.get(0);
                    if (onde < 0) continue;
                    boolean foto = tipo == GL20.GL_SAMPLER_2D || tipo == GL20.GL_SAMPLER_3D || tipo == GL30.GL_SAMPLER_2D_ARRAY || tipo == GL30.GL_UNSIGNED_INT_SAMPLER_2D;
                    l.add(new Uniform(nome.replace("[0]", ""), onde, tipo, q.get(0), foto ? un++ : -1, new float[cada(tipo) * q.get(0)], new boolean[1]));
                }
                for (int i = 0, n = GL20.glGetProgrami(p.id, GL20.GL_ACTIVE_ATTRIBUTES); i < n; i++) {
                    String nome = GL20.glGetActiveAttrib(p.id, i, q, t);
                    if (!nome.startsWith("gl_")) p.lugar.put(nome, GL20.glGetAttribLocation(p.id, nome));
                }
            }
            p.uniforms = l.toArray(new Uniform[0]);
        }
        GL20.glDeleteShader(p.v);
        GL20.glDeleteShader(p.f);
        parado += System.nanoTime() - desde;
    }

    private static int cada(int tipo) {
        return switch (tipo) {
            case GL20.GL_FLOAT_VEC2 -> 2;
            case GL20.GL_FLOAT_VEC3 -> 3;
            case GL20.GL_FLOAT_VEC4, GL20.GL_FLOAT_MAT2 -> 4;
            case GL20.GL_FLOAT_MAT3 -> 9;
            case GL20.GL_FLOAT_MAT4 -> 16;
            default -> 1;
        };
    }

    /** Liga o programa do material e manda o que mudou. false = não dá pra desenhar. */
    private static boolean usa(Mat m, boolean copias, M4 lugar) {
        Casado c = (Casado) m.placa;
        if (c == null || c.dono != m.uniforms) {
            c = new Casado();
            c.p = pede(m, copias);
            c.dono = m.uniforms;
            m.placa = c;
        }
        Programa p = c.p;
        if (compilando(p)) return false;
        if (!p.pronto) termina(p);
        if (p.quebrado) return false;
        if (c.caixa == null) {
            c.caixa = new Jo[p.uniforms.length];
            for (int i = 0; i < c.caixa.length; i++) c.caixa[i] = m.uniforms.g(p.uniforms[i].nome) instanceof Jo j ? j : null;
        }
        if (ultimoPrograma != p.id) { GL20.glUseProgram(p.id); ultimoPrograma = p.id; }
        for (int i = 0; i < p.uniforms.length; i++) {
            Uniform u = p.uniforms[i];
            if (c.caixa[i] == null) {
                switch (u.nome) {
                    case "modelMatrix" -> manda(u, poe(lugar.e));
                    case "viewMatrix" -> manda(u, poe(VISTA));
                    case "projectionMatrix" -> manda(u, poe(PROJ));
                    case "cameraPosition" -> { TMP[0] = (float) cx; TMP[1] = (float) cy; TMP[2] = (float) cz; manda(u, 3); }
                    case "uPo" -> { System.arraycopy(PO, 0, TMP, 0, 9); manda(u, 9); }
                    default -> { if (u.unidade >= 0) foto(u, null); }
                }
                continue;
            }
            Object x = VALOR.g(c.caixa[i]);
            if (u.unidade >= 0) foto(u, (Tex) x); else if (x != null) manda(u, poe(x, 0));
        }
        return true;
    }

    private static int poe(double[] e) { for (int i = 0; i < 16; i++) TMP[i] = (float) e[i]; return 16; }

    private static int poe(Object x, int k) {
        if (x instanceof Double d) { TMP[k] = (float) (double) d; return k + 1; }
        if (x instanceof V3 v) { TMP[k] = (float) v.x; TMP[k + 1] = (float) v.y; TMP[k + 2] = (float) v.z; return k + 3; }
        if (x instanceof V4 v) { TMP[k] = (float) v.x; TMP[k + 1] = (float) v.y; TMP[k + 2] = (float) v.z; TMP[k + 3] = (float) v.w; return k + 4; }
        if (x instanceof V2 v) { TMP[k] = (float) v.x; TMP[k + 1] = (float) v.y; return k + 2; }
        if (x instanceof Co v) { TMP[k] = (float) v.r; TMP[k + 1] = (float) v.g; TMP[k + 2] = (float) v.b; return k + 3; }
        if (x instanceof M4 m) { for (int i = 0; i < 16; i++) TMP[k + i] = (float) m.e[i]; return k + 16; }
        if (x instanceof M3 m) { for (int i = 0; i < 9; i++) TMP[k + i] = (float) m.e[i]; return k + 9; }
        if (x instanceof Boolean b) { TMP[k] = b ? 1 : 0; return k + 1; }
        if (x instanceof Arr a) { for (int i = 0; i < a.n; i++) k = poe(a.a[i], k); return k; }
        if (x instanceof Num a) { for (int i = 0; i < a.length; i++) TMP[k + i] = (float) a.get(i); return k + a.length; }
        return k;
    }

    /** Só manda se for diferente do que o programa já tem. */
    private static void manda(Uniform u, int n) {
        float[] f = u.foi;
        boolean igual = u.ja[0];
        n = Math.min(n, f.length);
        for (int i = 0; i < n; i++) if (f[i] != TMP[i]) { igual = false; f[i] = TMP[i]; }
        if (igual) return;
        u.ja[0] = true;
        switch (u.tipo) {
            case GL11.GL_FLOAT -> GL20.glUniform1fv(u.onde, f);
            case GL20.GL_FLOAT_VEC2 -> GL20.glUniform2fv(u.onde, f);
            case GL20.GL_FLOAT_VEC3 -> GL20.glUniform3fv(u.onde, f);
            case GL20.GL_FLOAT_VEC4 -> GL20.glUniform4fv(u.onde, f);
            case GL20.GL_FLOAT_MAT3 -> GL20.glUniformMatrix3fv(u.onde, false, f);
            case GL20.GL_FLOAT_MAT4 -> GL20.glUniformMatrix4fv(u.onde, false, f);
            default -> GL20.glUniform1i(u.onde, Math.round(f[0]));
        }
    }

    // ---------- imagens ----------

    private static void foto(Uniform u, Tex t) {
        if (!u.ja[0]) { GL20.glUniform1i(u.onde, u.unidade); u.ja[0] = true; }
        int alvo = u.tipo == GL20.GL_SAMPLER_3D ? GL12.GL_TEXTURE_3D : u.tipo == GL30.GL_SAMPLER_2D_ARRAY ? GL30.GL_TEXTURE_2D_ARRAY : GL11.GL_TEXTURE_2D;
        GL13.glActiveTexture(GL13.GL_TEXTURE0 + u.unidade);
        int id = u.nome.equals("uN3") ? ruido() : alvo == GL30.GL_TEXTURE_2D_ARRAY ? blocos : t == null ? alvo == GL11.GL_TEXTURE_2D ? vazia() : 0 : id(t);
        GL11.glBindTexture(alvo, id);
    }

    /** Uma textura que já existe na placa (a tela, a profundidade), com cara de Tex. */
    public static Tex fora(Tex t, int id) {
        if (t == null) t = new Tex();
        Foto f = t.placa instanceof Foto q ? q : new Foto();
        f.id = id;
        f.fora = true;
        f.alvo = GL11.GL_TEXTURE_2D;
        t.placa = f;
        return t;
    }

    private static int vazia() {
        if (vazia == 0) {
            vazia = GL11.glGenTextures();
            GL11.glBindTexture(GL11.GL_TEXTURE_2D, vazia);
            ByteBuffer b = MemoryUtil.memCalloc(4);
            enfeita(GL11.GL_TEXTURE_2D, GL11.GL_NEAREST, GL11.GL_NEAREST, GL12.GL_CLAMP_TO_EDGE);
            GL11.glTexImage2D(GL11.GL_TEXTURE_2D, 0, GL11.GL_RGBA8, 1, 1, 0, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, b);
            MemoryUtil.memFree(b);
        }
        return vazia;
    }

    private static void enfeita(int alvo, int min, int mag, int borda) {
        GL11.glTexParameteri(alvo, GL11.GL_TEXTURE_MIN_FILTER, min);
        GL11.glTexParameteri(alvo, GL11.GL_TEXTURE_MAG_FILTER, mag);
        GL11.glTexParameteri(alvo, GL11.GL_TEXTURE_WRAP_S, borda);
        GL11.glTexParameteri(alvo, GL11.GL_TEXTURE_WRAP_T, borda);
        if (alvo == GL12.GL_TEXTURE_3D) GL11.glTexParameteri(alvo, GL12.GL_TEXTURE_WRAP_R, borda);
    }

    private static int filtro(double f) { return f == Tc.LinearFilter ? GL11.GL_LINEAR : f == Tc.LinearMipmapLinearFilter ? GL11.GL_LINEAR_MIPMAP_LINEAR : GL11.GL_NEAREST; }

    /** O número da textura na placa; manda os dados se for nova ou se o golpe mexeu. Deixa ela ligada na unidade de agora. */
    private static int id(Tex t) {
        Foto f = (Foto) t.placa;
        if (f != null && f.fora) return f.id;
        Object dados = t.image == null ? null : t.image.g("data");
        if (f != null && !t.needsUpdate && f.de == dados) return f.id;
        int w, h;
        Num d;
        if (t.nome != null) {
            if (f != null) return f.id;
            Object[] i = imagens.apply(t.nome);
            if (i == null) { f = new Foto(); f.id = vazia(); f.alvo = GL11.GL_TEXTURE_2D; t.placa = f; return f.id; }
            w = (Integer) i[0];
            h = (Integer) i[1];
            d = new Num.U8((byte[]) i[2]);
        } else {
            if (dados == null) return vazia();
            d = (Num) dados;
            w = (int) Js.n(t.image.g("width"));
            h = (int) Js.n(t.image.g("height"));
        }
        boolean nova = f == null;
        if (nova) { f = new Foto(); f.id = GL11.glGenTextures(); f.alvo = GL11.GL_TEXTURE_2D; t.placa = f; }
        f.de = dados;
        t.needsUpdate = false;
        GL11.glBindTexture(f.alvo, f.id);
        if (nova) enfeita(f.alvo, filtro(t.minFilter), filtro(t.magFilter), t.wrapS == Tc.RepeatWrapping ? GL11.GL_REPEAT : GL12.GL_CLAMP_TO_EDGE);
        boolean um = t.format == Tc.RedFormat, real = d instanceof Num.F32;
        int dentro = um ? real ? GL30.GL_R32F : GL30.GL_R8 : real ? GL30.GL_RGBA32F : GL11.GL_RGBA8, jeito = um ? GL11.GL_RED : GL11.GL_RGBA, tipo = real ? GL11.GL_FLOAT : GL11.GL_UNSIGNED_BYTE;
        cru();
        if (d instanceof Num.U32 n) GL11.glTexImage2D(f.alvo, 0, GL30.GL_RGBA32UI, w, h, 0, GL30.GL_RGBA_INTEGER, GL11.GL_UNSIGNED_INT, n.a);
        else if (real) {
            float[] a = ((Num.F32) d).a;
            if (nova || f.w != w || f.h != h) GL11.glTexImage2D(f.alvo, 0, dentro, w, h, 0, jeito, tipo, a); else GL11.glTexSubImage2D(f.alvo, 0, 0, 0, w, h, jeito, tipo, a);
        } else {
            byte[] a = ((Num.U8) d).a;
            ByteBuffer b = MemoryUtil.memAlloc(a.length).put(a).flip();
            GL11.glTexImage2D(f.alvo, 0, dentro, w, h, 0, jeito, tipo, b);
            MemoryUtil.memFree(b);
        }
        f.w = w;
        f.h = h;
        if (t.generateMipmaps || t.minFilter == Tc.LinearMipmapLinearFilter) GL30.glGenerateMipmap(f.alvo);
        return f.id;
    }

    /** O jogo deixa estes números como a última imagem dele precisou. */
    private static void cru() {
        GL11.glPixelStorei(GL11.GL_UNPACK_ROW_LENGTH, 0);
        GL11.glPixelStorei(GL11.GL_UNPACK_SKIP_ROWS, 0);
        GL11.glPixelStorei(GL11.GL_UNPACK_SKIP_PIXELS, 0);
        GL11.glPixelStorei(GL12.GL_UNPACK_SKIP_IMAGES, 0);
        GL11.glPixelStorei(GL12.GL_UNPACK_IMAGE_HEIGHT, 0);
        GL11.glPixelStorei(GL11.GL_UNPACK_ALIGNMENT, 1);
    }

    /** O ruído em 3D da prévia, número por número: 48 de lado, 8 células por volta, quatro canais. */
    private static int ruido() {
        if (ruido != 0) return ruido;
        int n = 48, c = 8;
        int[] s = {4242};
        float[][] g = new float[4 * c * c * c][];
        for (int i = 0; i < g.length; i++) {
            double y = sorte(s) * 2 - 1, a = sorte(s) * 6.283, r = Math.sqrt(1 - y * y);
            g[i] = new float[]{(float) (Math.cos(a) * r), (float) y, (float) (Math.sin(a) * r)};
        }
        ByteBuffer o = MemoryUtil.memAlloc(n * n * n * 4);
        double[] v = new double[8];
        for (int k = 0; k < n; k++) for (int j = 0; j < n; j++) for (int i = 0; i < n; i++) {
            double x = i * c / (double) n, y = j * c / (double) n, z = k * c / (double) n;
            int a = (int) x, b = (int) y, d = (int) z;
            for (int q = 0; q < 4; q++) {
                for (int e = 0; e < 8; e++) {
                    int ox = e & 1, oy = e >> 1 & 1, oz = e >> 2;
                    float[] h = g[c * c * c * q + (a + ox) % c + c * ((b + oy) % c + c * ((d + oz) % c))];
                    v[e] = h[0] * (x - a - ox) + h[1] * (y - b - oy) + h[2] * (z - d - oz);
                }
                double fx = curva(x - a), fy = curva(y - b), fz = curva(z - d);
                double baixo = mix(mix(v[0], v[1], fx), mix(v[2], v[3], fx), fy), alto = mix(mix(v[4], v[5], fx), mix(v[6], v[7], fx), fy);
                o.put((byte) (int) Math.clamp(127.5 + mix(baixo, alto, fz) * 165, 0, 255));
            }
        }
        o.flip();
        ruido = GL11.glGenTextures();
        GL11.glBindTexture(GL12.GL_TEXTURE_3D, ruido);
        enfeita(GL12.GL_TEXTURE_3D, GL11.GL_LINEAR, GL11.GL_LINEAR, GL11.GL_REPEAT);
        cru();
        GL12.glTexImage3D(GL12.GL_TEXTURE_3D, 0, GL11.GL_RGBA8, n, n, n, 0, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, o);
        MemoryUtil.memFree(o);
        return ruido;
    }
    private static double sorte(int[] s) {
        s[0] += 0x6D2B79F5;
        int t = s[0];
        t = (t ^ t >>> 15) * (t | 1);
        t ^= t + (t ^ t >>> 7) * (t | 61);
        return ((t ^ t >>> 14) & 0xffffffffL) / 4294967296.0;
    }
    private static double curva(double d) { return d * d * d * (d * (d * 6 - 15) + 10); }
    private static double mix(double a, double b, double t) { return a + (b - a) * t; }

    // ---------- formas ----------

    private static int tipo(Num n) {
        return n instanceof Num.F32 ? GL11.GL_FLOAT : n instanceof Num.U8 ? GL11.GL_UNSIGNED_BYTE : n instanceof Num.I8 ? GL11.GL_BYTE : n instanceof Num.I16 ? GL11.GL_SHORT : n instanceof Num.U16 ? GL11.GL_UNSIGNED_SHORT : GL11.GL_UNSIGNED_INT;
    }
    private static int tam(Num n) { return n instanceof Num.F32 || n instanceof Num.U32 ? 4 : n instanceof Num.U8 || n instanceof Num.I8 ? 1 : 2; }

    /** Põe o dado na placa (ou só o pedaço que mudou). Deixa ele ligado em alvo. */
    private static void dado(At a, int alvo) {
        Dado d = (Dado) a.placa;
        if (d != null && !a.needsUpdate) { GL15.glBindBuffer(alvo, d.id); return; }
        boolean novo = d == null;
        if (novo) { d = new Dado(); d.id = GL15.glGenBuffers(); a.placa = d; }
        a.needsUpdate = false;
        GL15.glBindBuffer(alvo, d.id);
        int cada = tam(a.array), de = 0, n = a.array.length;
        int q = (int) Js.n(a.updateRange.g("count"));
        if (!novo && q >= 0) { de = (int) Js.n(a.updateRange.g("offset")); n = Math.min(q, n - de); }
        int uso = a.usage == Tc.DynamicDrawUsage || !novo ? GL15.GL_STREAM_DRAW : GL15.GL_STATIC_DRAW;
        boolean tudo = n == a.array.length;
        if (!tudo && n <= 0) return;
        // trocar tudo de uma vez num espaço novo não faz a placa esperar o quadro passado
        if (a.array instanceof Num.F32 f) {
            if (tudo) GL15.glBufferData(alvo, f.a, uso); else { FloatBuffer b = MemoryUtil.memAllocFloat(n).put(f.a, de, n).flip(); GL15.glBufferSubData(alvo, (long) de * 4, b); MemoryUtil.memFree(b); }
            return;
        }
        if (a.array instanceof Num.U32 f) { GL15.glBufferData(alvo, f.a, uso); return; }
        if (cada == 2) {
            short[] s = a.array instanceof Num.I16 i ? i.a : ((Num.U16) a.array).a;
            GL15.glBufferData(alvo, s, uso);
            return;
        }
        byte[] s = a.array instanceof Num.U8 i ? i.a : ((Num.I8) a.array).a;
        ByteBuffer b = MemoryUtil.memAlloc(s.length).put(s).flip();
        GL15.glBufferData(alvo, b, uso);
        MemoryUtil.memFree(b);
    }

    private static final class Forma {
        final Map<Programa, Integer> vao = new IdentityHashMap<>();
        At[] tem;
        String[] nomes;
    }

    /** Quantas cópias foram desenhadas. */
    private static int desenha(Mesh m, Programa p) {
        Geo g = m.geometry;
        Mesh.Varias v = m instanceof Mesh.Varias x ? x : null;
        Forma f = g.placa instanceof Forma q ? q : null;
        if (f == null) { f = new Forma(); g.placa = f; }
        // o golpe trocou um dado inteiro por outro: refaz a ligação
        String[] nomes = f.nomes;
        boolean mudou = nomes == null || nomes.length != g.attributes.quantos();
        if (!mudou) for (int i = 0; i < nomes.length && !mudou; i++) mudou = g.attributes.g(nomes[i]) != f.tem[i];
        if (mudou) {
            for (int id : f.vao.values()) GL30.glDeleteVertexArrays(id);
            f.vao.clear();
            f.nomes = nomes = g.attributes.nomes();
            f.tem = new At[nomes.length];
            for (int i = 0; i < nomes.length; i++) f.tem[i] = (At) g.attributes.g(nomes[i]);
        }
        Integer vao = f.vao.get(p);
        boolean novo = vao == null;
        if (novo) { vao = GL30.glGenVertexArrays(); f.vao.put(p, vao); }
        GL30.glBindVertexArray(vao);
        double copias = v != null ? v.count : g.varias ? g.instanceCount : 1;
        for (int i = 0; i < nomes.length; i++) {
            At a = f.tem[i];
            if (a.porCopia && v == null) copias = Math.min(copias, a.count);
            Integer onde = p.lugar.get(nomes[i]);
            if (onde == null || !novo && !a.needsUpdate) continue;
            dado(a, GL15.GL_ARRAY_BUFFER);
            if (novo) {
                GL20.glEnableVertexAttribArray(onde);
                GL20.glVertexAttribPointer(onde, (int) a.itemSize, tipo(a.array), a.normalized, 0, 0);
                if (a.porCopia) GL33.glVertexAttribDivisor(onde, 1);
            }
        }
        if (v != null && p.lugar.get("instanceMatrix") instanceof Integer onde && (novo || v.instanceMatrix.needsUpdate)) {
            dado(v.instanceMatrix, GL15.GL_ARRAY_BUFFER);
            if (novo) for (int i = 0; i < 4; i++) { GL20.glEnableVertexAttribArray(onde + i); GL20.glVertexAttribPointer(onde + i, 4, GL11.GL_FLOAT, false, 64, 16L * i); GL33.glVertexAttribDivisor(onde + i, 1); }
        }
        if (g.index != null && (novo || g.index.needsUpdate)) dado(g.index, GL15.GL_ELEMENT_ARRAY_BUFFER);
        int total = g.index != null ? g.index.array.length : f.tem.length == 0 ? 0 : (int) ((At) g.attributes.g("position")).count;
        int de = (int) Js.n(g.drawRange.g("start")), n = (int) Math.min(Js.n(g.drawRange.g("count")), total - de), c = (int) Math.min(copias, 1 << 20);
        if (n <= 0 || c <= 0) return 0;
        boolean muitas = v != null || g.varias;
        if (g.index != null) {
            int t = tipo(g.index.array);
            long o = (long) de * tam(g.index.array);
            if (muitas) GL31.glDrawElementsInstanced(GL11.GL_TRIANGLES, n, t, o, c); else GL11.glDrawElements(GL11.GL_TRIANGLES, n, t, o);
        } else if (muitas) GL31.glDrawArraysInstanced(GL11.GL_TRIANGLES, de, n, c); else GL11.glDrawArrays(GL11.GL_TRIANGLES, de, n);
        return c;
    }

    // ---------- desenhar ----------

    /** De onde se olha: as contas do three (mundo do golpe pra câmera, e a projeção), e o ponto da câmera. */
    public static void camera(M4 vista, M4 proj, V3 olho) {
        System.arraycopy(vista.e, 0, VISTA, 0, 16);
        System.arraycopy(proj.e, 0, PROJ, 0, 16);
        cx = olho.x;
        cy = olho.y;
        cz = olho.z;
    }

    private static final M4 EU = new M4();

    private static void mistura(Mat m) {
        if (m.blending == Tc.CustomBlending) {
            GL11.glEnable(GL11.GL_BLEND);
            GL14.glBlendEquation(GL14.GL_FUNC_ADD);
            GL11.glBlendFunc(fator(m.blendSrc), fator(m.blendDst));
        } else if (m.blending == Tc.AdditiveBlending) {
            GL11.glEnable(GL11.GL_BLEND);
            GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE);
        } else if (m.transparent && m.blending == Tc.NormalBlending) {
            GL11.glEnable(GL11.GL_BLEND);
            GL14.glBlendFuncSeparate(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA, GL11.GL_ONE, GL11.GL_ONE_MINUS_SRC_ALPHA);
        } else GL11.glDisable(GL11.GL_BLEND);
    }
    private static int fator(double f) { return f == Tc.ZeroFactor ? GL11.GL_ZERO : f == Tc.OneFactor ? GL11.GL_ONE : f == Tc.SrcAlphaFactor ? GL11.GL_SRC_ALPHA : GL11.GL_ONE_MINUS_SRC_ALPHA; }

    /** Uma passada de tela inteira no quadro ligado agora. */
    public static boolean tela(Mat m) {
        if (!usa(m, false, EU)) return false;
        GL11.glDisable(GL11.GL_DEPTH_TEST);
        GL11.glDepthMask(false);
        GL11.glDisable(GL11.GL_CULL_FACE);
        mistura(m);
        if (quadro == 0) {
            quadro = GL30.glGenVertexArrays();
            GL30.glBindVertexArray(quadro);
            GL15.glBindBuffer(GL15.GL_ARRAY_BUFFER, GL15.glGenBuffers());
            GL15.glBufferData(GL15.GL_ARRAY_BUFFER, new float[]{-1, -1, 0, 3, -1, 0, -1, 3, 0}, GL15.GL_STATIC_DRAW);
            GL20.glEnableVertexAttribArray(0);
            GL20.glVertexAttribPointer(0, 3, GL11.GL_FLOAT, false, 0, 0);
        }
        GL30.glBindVertexArray(quadro);
        GL11.glDrawArrays(GL11.GL_TRIANGLES, 0, 3);
        return true;
    }

    private static final List<Peca> OPACAS = new ArrayList<>(), VIDROS = new ArrayList<>();
    private static final double[] PV = new double[16];

    private static void junta(O3 o, int camada) {
        if (!o.visible) return;
        if (o instanceof Mesh m && m.material != null && m.material.visible && m.material.fragmentShader != null && ((int) Js.n(m.layers.g("mask")) & 1 << camada) != 0) {
            double[] e = m.matrixWorld.e;
            double x = e[12], y = e[13], z = e[14], w = PV[3] * x + PV[7] * y + PV[11] * z + PV[15];
            List<Peca> l = m.material.transparent ? VIDROS : OPACAS;
            l.add(new Peca(m, (int) Math.round(m.renderOrder * 1000), (PV[2] * x + PV[6] * y + PV[10] * z + PV[14]) / w, l.size()));
        }
        Arr c = o.children;
        for (int i = 0, n = c.n; i < n; i++) junta((O3) c.a[i], camada);
    }

    /** Todas as peças de uma camada, com profundidade: primeiro as cheias, de perto pra longe, depois as que misturam, de longe pra perto. */
    public static void pecas(O3 cena, int camada) {
        for (int c = 0; c < 4; c++) for (int l = 0; l < 4; l++) PV[c * 4 + l] = PROJ[l] * VISTA[c * 4] + PROJ[4 + l] * VISTA[c * 4 + 1] + PROJ[8 + l] * VISTA[c * 4 + 2] + PROJ[12 + l] * VISTA[c * 4 + 3];
        OPACAS.clear();
        VIDROS.clear();
        junta(cena, camada);
        OPACAS.sort((a, b) -> a.ordem != b.ordem ? Integer.compare(a.ordem, b.ordem) : a.z != b.z ? Double.compare(a.z, b.z) : Integer.compare(a.vez, b.vez));
        VIDROS.sort((a, b) -> a.ordem != b.ordem ? Integer.compare(a.ordem, b.ordem) : a.z != b.z ? Double.compare(b.z, a.z) : Integer.compare(a.vez, b.vez));
        for (Peca p : OPACAS) peca(p.m);
        for (Peca p : VIDROS) peca(p.m);
        OPACAS.clear();
        VIDROS.clear();
    }

    /** Só pra conferir: recebe cada peça e quantas cópias dela foram mesmo pra placa (0 = não desenhou). */
    public static java.util.function.ObjIntConsumer<Mesh> contador;

    private static void peca(Mesh m) {
        Mat t = m.material;
        if (!usa(t, m instanceof Mesh.Varias, m.matrixWorld)) {
            if (contador != null) contador.accept(m, 0);
            return;
        }
        if (t.depthTest) { GL11.glEnable(GL11.GL_DEPTH_TEST); GL11.glDepthFunc(GL11.GL_LEQUAL); } else GL11.glDisable(GL11.GL_DEPTH_TEST);
        GL11.glDepthMask(t.depthWrite);
        if (t.side == Tc.DoubleSide) GL11.glDisable(GL11.GL_CULL_FACE);
        else {
            GL11.glEnable(GL11.GL_CULL_FACE);
            GL11.glCullFace(t.side == Tc.BackSide != m.matrixWorld.determinant() < 0 ? GL11.GL_FRONT : GL11.GL_BACK);
        }
        mistura(t);
        int n = desenha(m, ((Casado) t.placa).p);
        if (contador != null) contador.accept(m, n);
    }

    /** Antes do primeiro desenho do quadro: outro programa pode ter entrado no meio. */
    public static void comeca() { ultimoPrograma = 0; }

    /** Solta tudo o que foi ligado. */
    public static void termina() {
        GL20.glUseProgram(0);
        ultimoPrograma = 0;
        GL30.glBindVertexArray(0);
        GL15.glBindBuffer(GL15.GL_ARRAY_BUFFER, 0);
        for (int i = UNIDADES - 1; i >= 0; i--) {
            GL13.glActiveTexture(GL13.GL_TEXTURE0 + i);
            GL11.glBindTexture(GL12.GL_TEXTURE_3D, 0);
            GL11.glBindTexture(GL30.GL_TEXTURE_2D_ARRAY, 0);
            GL11.glBindTexture(GL11.GL_TEXTURE_2D, 0);
        }
        GL11.glPixelStorei(GL11.GL_UNPACK_ALIGNMENT, 4);
        GL11.glCullFace(GL11.GL_BACK);
    }

    /** O golpe acabou: devolve a memória da placa. */
    public static void solta(O3 cena) {
        cena.traverse((com.starkinhon.poderes.teatro.Fn) (e, a) -> {
            if (a[0] instanceof Mesh m && m.geometry != null) {
                if (m.geometry.placa instanceof Forma f) { for (int id : f.vao.values()) GL30.glDeleteVertexArrays(id); m.geometry.placa = null; }
                for (String k : m.geometry.attributes.nomes()) solta((At) m.geometry.attributes.g(k));
                if (m.geometry.index != null) solta(m.geometry.index);
                if (m instanceof Mesh.Varias v) solta(v.instanceMatrix);
                if (m.material != null) solta(m.material.uniforms);
            }
            return null;
        });
    }
    private static void solta(At a) { if (a.placa instanceof Dado d) { GL15.glDeleteBuffers(d.id); a.placa = null; a.needsUpdate = false; } }
    public static void solta(Jo uniforms) {
        for (String k : uniforms.nomes()) if (uniforms.g(k) instanceof Jo c && VALOR.g(c) instanceof Tex t && t.placa instanceof Foto f) {
            if (!f.fora && f.id != vazia) GL11.glDeleteTextures(f.id);
            if (!f.fora) t.placa = null;
        }
    }
}
