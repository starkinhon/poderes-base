package com.starkinhon.poderes.client.fx.palco;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.starkinhon.poderes.PoderesMod;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;

// The shaders under Palco: assets/<mod>/fx/<folder>/<name>.fsh (and .vsh), compiled as they are. The preview page reads
// the very same files: each side puts its own header on them (here: #version 150 and motor/comum.glsl).
// Minecraft's ShaderInstance can't take them: they use 3D noise, lists of numbers and copies of a shape.
final class Gl {
    private static final ResourceLocation MOTOR = ResourceLocation.fromNamespaceAndPath(PoderesMod.MODID, "motor");
    // Each picture has a texture unit of its own.
    private static final List<String> IMAGENS = List.of("uCena", "uProf", "uA", "uB", "uN3");

    private record Uniform(String nome, int onde, int tipo, int quantos) {
    }

    private record Programa(int id, List<Uniform> uniforms) {
    }

    private static final Map<ResourceLocation, Programa> PROGRAMAS = new HashMap<>();
    // Sent to the card and not asked about yet: the driver compiles them on its own threads meanwhile.
    private static final Map<ResourceLocation, int[]> ESPERA = new HashMap<>();
    private static final Set<ResourceLocation> QUEBRADAS = new HashSet<>();
    private static final Map<String, Integer> IMAGEM = new HashMap<>();
    private static int ruido;
    private static Malha tela;

    private Gl() {
    }

    // ---------- shaders ----------

    // The name of a shader of this folder.
    static ResourceLocation em(ResourceLocation pasta, String nome) {
        return pasta.withSuffix("/" + nome);
    }

    static ResourceLocation motor(String nome) {
        return em(MOTOR, nome);
    }

    // A shader of this folder (or of the engine itself) did not compile: who uses it stays with the simple look.
    static boolean serve(ResourceLocation pasta) {
        return !QUEBRADAS.contains(pasta) && !QUEBRADAS.contains(MOTOR);
    }

    // Every shader of every mod, while the loading screen is up: nobody stops in the middle of a fight to compile.
    static void carrega(ResourceManager arquivos) {
        PROGRAMAS.values().forEach(p -> GlStateManager.glDeleteProgram(p.id()));
        PROGRAMAS.clear();
        ESPERA.values().forEach(e -> GlStateManager.glDeleteProgram(e[0]));
        ESPERA.clear();
        QUEBRADAS.clear();
        for (ResourceLocation arquivo : arquivos.listResources("fx", id -> id.getPath().endsWith(".fsh")).keySet()) {
            if (arquivo.getNamespace().equals("soulsbattlegrounds")) {
                // Souls: Battlegrounds keeps its own hundreds of them in the same folder and runs them itself
                continue;
            }
            String p = arquivo.getPath();
            pede(arquivo.withPath(p.substring(3, p.length() - 4)));
        }
        PoderesMod.LOGGER.info("{} effect shaders sent to the card", ESPERA.size());
    }

    // The first frames after that: asks about them, so an error is known before the first fight.
    static void confere() {
        if (!ESPERA.isEmpty()) {
            List.copyOf(ESPERA.keySet()).forEach(Gl::programa);
        }
    }

    private static void pede(ResourceLocation nome) {
        try {
            int v = parte(GL20.GL_VERTEX_SHADER, vertice(nome)), f = parte(GL20.GL_FRAGMENT_SHADER, texto(nome, ".fsh")), id = GL20.glCreateProgram();
            GL20.glAttachShader(id, v);
            GL20.glAttachShader(id, f);
            for (int i = 0; i < Malha.ATRIBUTOS.length; i++) {
                GL20.glBindAttribLocation(id, i, Malha.ATRIBUTOS[i]);
            }
            GL20.glLinkProgram(id);
            ESPERA.put(nome, new int[] {id, v, f});
        } catch (IOException e) {
            falha(nome, e.toString());
        }
    }

    // Its own .vsh; without one, a whole-screen pass (vol*, and all of the engine's) or a plain shape (malha.vsh).
    private static String vertice(ResourceLocation nome) throws IOException {
        if (Minecraft.getInstance().getResourceManager().getResource(nome.withPath("fx/" + nome.getPath() + ".vsh")).isPresent()) {
            return texto(nome, ".vsh");
        }
        String so = nome.getPath().substring(nome.getPath().lastIndexOf('/') + 1);
        return texto(motor(so.startsWith("vol") || pasta(nome).equals(MOTOR) ? "tela" : "malha"), ".vsh");
    }

    private static ResourceLocation pasta(ResourceLocation nome) {
        return nome.withPath(nome.getPath().substring(0, Math.max(0, nome.getPath().lastIndexOf('/'))));
    }

    private static int parte(int tipo, String fonte) {
        int id = GL20.glCreateShader(tipo);
        GL20.glShaderSource(id, fonte);
        GL20.glCompileShader(id);
        return id;
    }

    private static String texto(ResourceLocation nome, String fim) throws IOException {
        return "#version 150\n" + le(motor("comum"), ".glsl") + "\n#line 1\n" + le(nome, fim);
    }

    private static String le(ResourceLocation nome, String fim) throws IOException {
        try (InputStream in = Minecraft.getInstance().getResourceManager().open(nome.withPath("fx/" + nome.getPath() + fim))) {
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    private static void falha(ResourceLocation nome, String erro) {
        QUEBRADAS.add(pasta(nome));
        PROGRAMAS.remove(nome);
        PoderesMod.LOGGER.error("The effect shader {} failed; the effects of its folder stay simple: {}", nome, erro);
    }

    private static Programa programa(ResourceLocation nome) {
        Programa pronto = PROGRAMAS.get(nome);
        if (pronto != null || QUEBRADAS.contains(pasta(nome))) {
            return pronto;
        }
        if (!ESPERA.containsKey(nome)) {
            pede(nome);
        }
        int[] e = ESPERA.remove(nome);
        if (e == null) {
            return null;
        }
        int id = e[0];
        boolean certo = GL20.glGetProgrami(id, GL20.GL_LINK_STATUS) != 0;
        String erro = certo ? "" : GL20.glGetShaderInfoLog(e[1]) + GL20.glGetShaderInfoLog(e[2]) + GL20.glGetProgramInfoLog(id);
        GL20.glDeleteShader(e[1]);
        GL20.glDeleteShader(e[2]);
        if (!certo) {
            GlStateManager.glDeleteProgram(id);
            falha(nome, erro);
            return null;
        }
        List<Uniform> uniforms = new ArrayList<>();
        try (MemoryStack stack = MemoryStack.stackPush()) {
            IntBuffer quantos = stack.mallocInt(1), tipo = stack.mallocInt(1);
            for (int i = 0; i < GL20.glGetProgrami(id, GL20.GL_ACTIVE_UNIFORMS); i++) {
                String u = GL20.glGetActiveUniform(id, i, quantos, tipo);
                uniforms.add(new Uniform(u.replace("[0]", ""), GL20.glGetUniformLocation(id, u), tipo.get(0), quantos.get(0)));
            }
        }
        Programa novo = new Programa(id, uniforms);
        PROGRAMAS.put(nome, novo);
        return novo;
    }

    // ---------- drawing ----------

    // The picture a sampler reads, until it is changed.
    static void imagem(String nome, int textura) {
        IMAGEM.put(nome, textura);
    }

    // proprios go over comuns. What neither says is zero.
    private static boolean usa(ResourceLocation nome, Vals comuns, Vals proprios) {
        Programa p = programa(nome);
        if (p == null) {
            return false;
        }
        GlStateManager._glUseProgram(p.id());
        for (Uniform u : p.uniforms()) {
            if (u.tipo() == GL20.GL_SAMPLER_2D || u.tipo() == GL20.GL_SAMPLER_3D) {
                int unidade = Math.max(0, IMAGENS.indexOf(u.nome()));
                GL20.glUniform1i(u.onde(), unidade);
                RenderSystem.activeTexture(GL13.GL_TEXTURE0 + unidade);
                if (u.tipo() == GL20.GL_SAMPLER_3D) {
                    GL11.glBindTexture(GL12.GL_TEXTURE_3D, ruido());
                } else {
                    GlStateManager._bindTexture(IMAGEM.getOrDefault(u.nome(), 0));
                }
                continue;
            }
            float[] v = proprios == null ? null : proprios.get(u.nome());
            if (v == null) {
                v = comuns.get(u.nome());
            }
            manda(u, v);
        }
        return true;
    }

    private static void manda(Uniform u, float[] v) {
        int cada = switch (u.tipo()) {
            case GL20.GL_FLOAT_VEC2 -> 2;
            case GL20.GL_FLOAT_VEC3 -> 3;
            case GL20.GL_FLOAT_VEC4 -> 4;
            case GL20.GL_FLOAT_MAT4 -> 16;
            default -> 1;
        };
        if (u.tipo() == GL11.GL_INT || u.tipo() == GL20.GL_BOOL) {
            GL20.glUniform1i(u.onde(), v == null ? 0 : Math.round(v[0]));
            return;
        }
        try (MemoryStack stack = MemoryStack.stackPush()) {
            FloatBuffer b = stack.callocFloat(cada * u.quantos());
            for (int i = 0; v != null && i < Math.min(v.length, b.capacity()); i++) {
                b.put(i, v[i]);
            }
            switch (cada) {
                case 2 -> GL20.glUniform2fv(u.onde(), b);
                case 3 -> GL20.glUniform3fv(u.onde(), b);
                case 4 -> GL20.glUniform4fv(u.onde(), b);
                case 16 -> GL20.glUniformMatrix4fv(u.onde(), false, b);
                default -> GL20.glUniform1fv(u.onde(), b);
            }
        }
    }

    // One pass over the picture bound now. mistura: laid over what is there instead of in its place.
    static void tela(ResourceLocation shader, Vals comuns, Vals proprios, boolean mistura) {
        if (!usa(shader, comuns, proprios)) {
            return;
        }
        if (tela == null) {
            tela = Malha.quadro();
        }
        RenderSystem.disableDepthTest();
        RenderSystem.depthMask(false);
        estado(mistura ? Ato.Modo.COBRE : Ato.Modo.SOLIDA);
        tela.desenha();
    }

    static void malha(ResourceLocation shader, Malha malha, Ato.Modo modo, Vals comuns, Vals proprios) {
        if (!usa(shader, comuns, proprios)) {
            return;
        }
        RenderSystem.enableDepthTest();
        RenderSystem.depthFunc(GL11.GL_LEQUAL);
        RenderSystem.depthMask(modo == Ato.Modo.SOLIDA);
        estado(modo);
        boolean lado = modo == Ato.Modo.FUNDO || modo == Ato.Modo.FRENTE;
        if (lado) {
            RenderSystem.enableCull();
            GL11.glCullFace(modo == Ato.Modo.FUNDO ? GL11.GL_FRONT : GL11.GL_BACK);
        }
        malha.desenha();
        if (lado) {
            GL11.glCullFace(GL11.GL_BACK);
            RenderSystem.disableCull();
        }
    }

    private static void estado(Ato.Modo modo) {
        if (modo == Ato.Modo.SOLIDA) {
            RenderSystem.disableBlend();
            return;
        }
        RenderSystem.enableBlend();
        RenderSystem.blendFunc(GlStateManager.SourceFactor.ONE,
                modo == Ato.Modo.SOMA ? GlStateManager.DestFactor.ONE : GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
    }

    static void comeca() {
        RenderSystem.assertOnRenderThread();
        RenderSystem.disableCull();
    }

    // Everything the game expects to find as it left it.
    static void termina() {
        GlStateManager._glUseProgram(0);
        GlStateManager._glBindVertexArray(0);
        GlStateManager._glBindBuffer(GL15.GL_ARRAY_BUFFER, 0);
        for (int i = 0; i < IMAGENS.size(); i++) {
            RenderSystem.activeTexture(GL13.GL_TEXTURE0 + i);
            if (IMAGENS.get(i).equals("uN3")) {
                GL11.glBindTexture(GL12.GL_TEXTURE_3D, 0);
            }
            GlStateManager._bindTexture(0);
        }
        RenderSystem.activeTexture(GL13.GL_TEXTURE0);
        BufferUploader.invalidate();
        ShaderInstance usado = RenderSystem.getShader();
        if (usado != null) {
            usado.clear();
        }
        RenderSystem.disableScissor();
        RenderSystem.enableCull();
        RenderSystem.depthFunc(GL11.GL_LEQUAL);
        RenderSystem.depthMask(true);
        RenderSystem.enableDepthTest();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableBlend();
        Minecraft.getInstance().getMainRenderTarget().bindWrite(true);
    }

    // ---------- pictures ----------

    // Half-float colours: light over 1 is not lost before the glow.
    static TextureTarget quadro(TextureTarget t, int w, int h, boolean fundo) {
        w = Math.max(2, w);
        h = Math.max(2, h);
        if (t != null && t.width == w && t.height == h) {
            return t;
        }
        if (t == null) {
            t = new TextureTarget(w, h, fundo, Minecraft.ON_OSX);
        } else {
            t.resize(w, h, Minecraft.ON_OSX);
        }
        t.setFilterMode(GL11.GL_LINEAR);
        GlStateManager._bindTexture(t.getColorTextureId());
        GlStateManager._texImage2D(GL11.GL_TEXTURE_2D, 0, GL30.GL_RGBA16F, w, h, 0, GL11.GL_RGBA, GL11.GL_FLOAT, null);
        GlStateManager._bindTexture(0);
        return t;
    }

    // Smooth 3D noise that repeats without a seam: 48 cubed, 8 cells a turn, four independent channels.
    private static int ruido() {
        if (ruido != 0) {
            return ruido;
        }
        int n = 48, c = 8;
        Sorte sorte = new Sorte(4242);
        float[][] g = new float[4 * c * c * c][];
        for (int i = 0; i < g.length; i++) {
            double y = sorte.d() * 2 - 1, a = sorte.d() * 6.283, s = Math.sqrt(1 - y * y);
            g[i] = new float[] {(float) (Math.cos(a) * s), (float) y, (float) (Math.sin(a) * s)};
        }
        ByteBuffer out = MemoryUtil.memAlloc(n * n * n * 4);
        float[] v = new float[8];
        for (int k = 0; k < n; k++) {
            for (int j = 0; j < n; j++) {
                for (int i = 0; i < n; i++) {
                    float x = i * c / (float) n, y = j * c / (float) n, z = k * c / (float) n;
                    int a = (int) x, b = (int) y, d = (int) z;
                    for (int q = 0; q < 4; q++) {
                        for (int o = 0; o < 8; o++) {
                            int ox = o & 1, oy = o >> 1 & 1, oz = o >> 2;
                            float[] h = g[c * c * c * q + (a + ox) % c + c * ((b + oy) % c + c * ((d + oz) % c))];
                            v[o] = h[0] * (x - a - ox) + h[1] * (y - b - oy) + h[2] * (z - d - oz);
                        }
                        float fx = curva(x - a), fy = curva(y - b), fz = curva(z - d);
                        float baixo = mix(mix(v[0], v[1], fx), mix(v[2], v[3], fx), fy), alto = mix(mix(v[4], v[5], fx), mix(v[6], v[7], fx), fy);
                        out.put((byte) (int) Math.clamp(127.5f + mix(baixo, alto, fz) * 165, 0, 255));
                    }
                }
            }
        }
        out.flip();
        ruido = GL11.glGenTextures();
        GL11.glBindTexture(GL12.GL_TEXTURE_3D, ruido);
        for (int p : new int[] {GL11.GL_TEXTURE_WRAP_S, GL11.GL_TEXTURE_WRAP_T, GL12.GL_TEXTURE_WRAP_R}) {
            GL11.glTexParameteri(GL12.GL_TEXTURE_3D, p, GL11.GL_REPEAT);
        }
        GL11.glTexParameteri(GL12.GL_TEXTURE_3D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR);
        GL11.glTexParameteri(GL12.GL_TEXTURE_3D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
        GL11.glTexParameteri(GL12.GL_TEXTURE_3D, GL12.GL_TEXTURE_MAX_LEVEL, 0);
        // the game leaves these as its last upload wanted them
        for (int p : new int[] {GL11.GL_UNPACK_ROW_LENGTH, GL11.GL_UNPACK_SKIP_ROWS, GL11.GL_UNPACK_SKIP_PIXELS, GL12.GL_UNPACK_SKIP_IMAGES, GL12.GL_UNPACK_IMAGE_HEIGHT}) {
            GlStateManager._pixelStore(p, 0);
        }
        GlStateManager._pixelStore(GL11.GL_UNPACK_ALIGNMENT, 4);
        GL12.glTexImage3D(GL12.GL_TEXTURE_3D, 0, GL11.GL_RGBA8, n, n, n, 0, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, out);
        MemoryUtil.memFree(out);
        return ruido;
    }

    private static float curva(float d) {
        return d * d * d * (d * (d * 6 - 15) + 10);
    }

    private static float mix(float a, float b, float t) {
        return a + (b - a) * t;
    }
}
