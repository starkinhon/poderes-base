import com.starkinhon.poderes.client.teatro.*;
import com.starkinhon.poderes.teatro.*;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.*;
import java.nio.file.*;
import java.util.*;
import javax.imageio.ImageIO;
import org.lwjgl.glfw.*;
import org.lwjgl.opengl.*;
import org.lwjgl.system.MemoryUtil;

/**
 * Bancada, lado do jogo: compila todos os shaders de um personagem numa placa de verdade (ou no Mesa) e desenha os instantes que foto.js guardou,
 * com o desenhista do jogo por cima do mundo limpo. Mostra a diferença média de cada imagem e grava prévia | jogo | diferença.
 * uso: java -cp ... Bancada <personagem> <pasta do perfil> <pasta das fotos> <pasta das peles> [golpes]
 */
public class Bancada {
    static Object ch(Jo o, String k, Object... a) { return ((Fn) o.g(k)).c(o, a); }
    static byte[] le(Path p) { try { return Files.readAllBytes(p); } catch (Exception e) { return null; } }
    static int imagem(int dentro, int jeito, int tipo, int w, int h, byte[] d) {
        int id = GL11.glGenTextures();
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, id);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_NEAREST);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_NEAREST);
        ByteBuffer b = MemoryUtil.memAlloc(d.length).put(d).flip();
        GL11.glTexImage2D(GL11.GL_TEXTURE_2D, 0, dentro, w, h, 0, jeito, tipo, b);
        MemoryUtil.memFree(b);
        return id;
    }

    public static void main(String[] ar) throws Exception {
        String c = ar[0];
        Path perfil = Path.of(ar[1]), fotos = Path.of(ar[2]), peles = Path.of(ar[3]);
        Set<String> so = ar.length > 4 ? Set.of(ar[4].split(",")) : null;
        GLFW.glfwInit();
        GLFW.glfwWindowHint(GLFW.GLFW_VISIBLE, 0);
        GLFW.glfwWindowHint(GLFW.GLFW_CONTEXT_VERSION_MAJOR, 3);
        GLFW.glfwWindowHint(GLFW.GLFW_CONTEXT_VERSION_MINOR, 3);
        GLFW.glfwWindowHint(GLFW.GLFW_OPENGL_PROFILE, GLFW.GLFW_OPENGL_CORE_PROFILE);
        long jan = GLFW.glfwCreateWindow(64, 64, "bancada", 0, 0);
        if (jan == 0) throw new IllegalStateException("sem placa");
        GLFW.glfwMakeContextCurrent(jan);
        GL.createCapabilities();
        Set<String> runas = new TreeSet<>();
        Tc.leitor = n -> { byte[] b = le(fotos.resolve(n + ".bin")); if (b == null) runas.add(n); return b; };
        Pincel.aviso = s -> System.out.println(s.length() > 400 ? s.substring(0, 400) : s);
        Pincel.imagens = n -> {
            try {
                File f = peles.resolve(n + ".png").toFile();
                if (!f.exists()) { System.out.println("sem a pele " + n); return null; }
                BufferedImage i = ImageIO.read(f);
                int w = i.getWidth(), h = i.getHeight();
                byte[] b = new byte[w * h * 4];
                for (int y = 0; y < h; y++) for (int x = 0; x < w; x++) { int p = i.getRGB(x, h - 1 - y), k = (y * w + x) * 4; b[k] = (byte) (p >> 16); b[k + 1] = (byte) (p >> 8); b[k + 2] = (byte) p; b[k + 3] = (byte) (p >> 24); }
                return new Object[]{w, h, b};
            } catch (Exception e) { throw new IllegalStateException(e); }
        };
        byte[] bl = le(fotos.resolve("blocos.bin"));
        if (bl != null) {
            Pincel.blocos = GL11.glGenTextures();
            GL11.glBindTexture(GL30.GL_TEXTURE_2D_ARRAY, Pincel.blocos);
            GL11.glTexParameteri(GL30.GL_TEXTURE_2D_ARRAY, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_NEAREST);
            GL11.glTexParameteri(GL30.GL_TEXTURE_2D_ARRAY, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_NEAREST);
            ByteBuffer b = MemoryUtil.memAlloc(bl.length).put(bl).flip();
            GL12.glTexImage3D(GL30.GL_TEXTURE_2D_ARRAY, 0, GL11.GL_RGBA8, 16, 16, bl.length / 1024, 0, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, b);
        }
        Class<?> K = Class.forName("com.starkinhon.poderes.gerado." + c + ".Tudo");
        Object tudo = K.getConstructor().newInstance();
        Jo P = (Jo) K.getMethod("palco").invoke(tudo), M = (Jo) K.getMethod("mundo").invoke(tudo), st = (Jo) P.g("st");
        Jo ref = (Jo) Js.json(Files.readString(perfil.resolve(c + ".json.ref")));
        List<Path> L = new ArrayList<>();
        try (var s = Files.list(fotos)) { s.filter(p -> p.getFileName().toString().startsWith(c + "_") && p.toString().endsWith(".json")).sorted().forEach(L::add); }
        for (Object o : ((Arr) P.g("golpes")).lista()) {
            Jo g = (Jo) o;
            String id = (String) g.g("id");
            if (so != null && !so.contains(id)) continue;
            ByteBuffer B = ByteBuffer.wrap(Files.readAllBytes(perfil.resolve("mapa_" + Js.s(M.g("H")) + "_" + ((Jo) ref.g(id)).g("mapa") + ".bin"))).order(ByteOrder.LITTLE_ENDIAN);
            int w = B.getInt(0), d = B.getInt(4), h = B.getInt(8);
            Vox v = new Vox(w, d, h, (x, y, z) -> { byte[] b = new byte[4096]; for (int j = 0; j < 16; j++) for (int k = 0; k < 16; k++) for (int i = 0; i < 16; i++) if (x + i < w && y + j < h && z + k < d) b[j << 8 | k << 4 | i] = B.get(24 + x + i + w * (z + k + d * (y + j))); return b; });
            short[] t = new short[w * d];
            for (int i = 0; i < t.length; i++) t[i] = B.getShort(24 + w * d * h + i * 2);
            ch(M, "usa", v, new Num.I16(t), (double) w, (double) d, (double) B.getInt(12), (double) B.getInt(16), (double) B.getInt(20));
            ch(P, "monta", g, 1., true);
            ((Mat) ((Jo) P.g("dono")).g("m")).uniforms.p("uMap", new Jo().com("value", Tex.arquivo(g.g("skin"))));
            ((Mat) ((Jo) P.g("inim")).g("m")).uniforms.p("uMap", new Jo().com("value", Tex.arquivo(((Jo) g.g("rival")).g("skin"))));
            Filme f = new Filme(P);
            f.adianta();
            while (Pincel.confere() > 0) {}
            int fez = 0;
            for (Path p : L) {
                Jo q = (Jo) Js.json(Files.readString(p));
                if (!id.equals(q.g("id"))) continue;
                fez++;
                String nome = p.toString().replace(".json", "");
                int W = (int) Js.n(q.g("lar")), H = (int) Js.n(q.g("alt"));
                int cor = imagem(GL11.GL_RGBA8, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, W, H, le(Path.of(nome + ".cor"))), fundo = imagem(GL14.GL_DEPTH_COMPONENT32, GL11.GL_DEPTH_COMPONENT, GL11.GL_FLOAT, W, H, le(Path.of(nome + ".fundo")));
                int fbo = GL30.glGenFramebuffers();
                GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, fbo);
                int alvo = imagem(GL11.GL_RGBA8, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, W, H, new byte[W * H * 4]);
                GL30.glFramebufferTexture2D(GL30.GL_FRAMEBUFFER, GL30.GL_COLOR_ATTACHMENT0, GL11.GL_TEXTURE_2D, alvo, 0);
                int fundo2 = imagem(GL14.GL_DEPTH_COMPONENT32, GL11.GL_DEPTH_COMPONENT, GL11.GL_FLOAT, W, H, le(Path.of(nome + ".fundo")));
                GL30.glFramebufferTexture2D(GL30.GL_FRAMEBUFFER, GL30.GL_DEPTH_ATTACHMENT, GL11.GL_TEXTURE_2D, fundo2, 0);
                Filme.fundoDentro = GL14.GL_DEPTH_COMPONENT32;
                Cam cam = (Cam) P.g("cam");
                Arr mu = (Arr) ch(st(q), "x", q.g("mundo")), pr = (Arr) ch(st(q), "x", q.g("proj")), vi = (Arr) ch(st(q), "x", q.g("vista"));
                for (int i = 0; i < 16; i++) { cam.matrixWorld.e[i] = Js.n(mu.a[i]); cam.projectionMatrix.e[i] = Js.n(pr.a[i]); cam.matrixWorldInverse.e[i] = Js.n(vi.a[i]); }
                cam.projectionMatrixInverse.copy(cam.projectionMatrix).invert();
                cam.position.set(cam.matrixWorld.e[12], cam.matrixWorld.e[13], cam.matrixWorld.e[14]);
                Object e = null;
                e = ch(P, "quadro", q.g("t"), q.g("hit"), 0.);
                // pra achar de onde vem uma diferença: ZERA=uAlgo,uOutro desliga esses números do golpe
                if (System.getenv("ZERA") != null) for (String z : System.getenv("ZERA").split(",")) if (((Jo) P.g("U")).g(z) instanceof Jo cx && cx.g("value") instanceof Double) cx.p("value", 0.);
                Filme.Lugar l = new Filme.Lugar();
                l.longe0 = 1e6; l.longe1 = 2e6;
                long t0 = System.nanoTime();
                f.desenha(fbo, cor, fundo, W, H, cam.matrixWorldInverse, cam.projectionMatrix, cam.position, l);
                ByteBuffer out = MemoryUtil.memAlloc(W * H * 4);
                GL11.glReadPixels(0, 0, W, H, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, out);
                long ms = (System.nanoTime() - t0) / 1000000;
                BufferedImage de = ImageIO.read(new File(nome + ".png")), r = new BufferedImage(W * 3, H, BufferedImage.TYPE_INT_RGB);
                double soma = 0; int longe = 0;
                for (int y = 0; y < H; y++) for (int x = 0; x < W; x++) {
                    int k = ((H - 1 - y) * W + x) * 4, a = (out.get(k) & 255) << 16 | (out.get(k + 1) & 255) << 8 | out.get(k + 2) & 255, b = de.getRGB(x, y), z = 0, pior = 0;
                    for (int s = 0; s < 24; s += 8) { int dd = Math.abs((a >> s & 255) - (b >> s & 255)); z |= Math.min(255, dd * 4) << s; pior = Math.max(pior, dd); soma += dd; }
                    if (pior > 24) longe++;
                    r.setRGB(x, y, b); r.setRGB(W + x, y, a); r.setRGB(2 * W + x, y, z);
                }
                ImageIO.write(r, "jpg", new File(nome + ".jpg"));
                int er = GL11.glGetError();
                System.out.printf("%-28s dif média %.2f, longe %.1f%% dos pontos, %d ms%s%n", p.getFileName().toString().replace(".json", ""), soma / (W * H * 3.), 100. * longe / (W * H), ms, er != 0 ? " GL " + er : "");
                MemoryUtil.memFree(out);
                GL11.glDeleteTextures(new int[]{cor, fundo, fundo2, alvo});
                GL30.glDeleteFramebuffers(fbo);
            }
            f.solta();
        }
        System.out.println(c + ": " + Pincel.quebrados() + " shaders quebrados" + (runas.isEmpty() ? "" : ", faltam as runas " + String.join(",", runas)));
        System.exit(0);
    }
    /** JSON vira Arr ou Num, conforme o caso: aqui sempre Arr. */
    static Jo st(Jo q) { return new Jo().com("x", (Fn) (e, a) -> a[0] instanceof Num n ? n.lista() : a[0]); }
}
