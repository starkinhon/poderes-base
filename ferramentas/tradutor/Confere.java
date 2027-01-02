import com.starkinhon.poderes.teatro.*;
import java.nio.*;
import java.nio.file.*;
import java.util.*;

/** Passo 4: roda o Java traduzido nos mesmos instantes da prévia e compara tudo o que iria pra placa de vídeo. uso: java -cp ... Confere.java <personagem> <pasta do perfil> [golpes] */
public class Confere {
    static double n(Object x) {
        if (x instanceof Double d) return d;
        if (x == null) return 0;
        if (x instanceof Boolean b) return b ? 1 : 0;
        if (x instanceof Arr a) { double s = 0; for (int i = 0; i < a.n; i++) s += n(a.a[i]) * (1 + i * .37); return s; }
        if (x instanceof M4 m) { double s = 0; for (int i = 0; i < 16; i++) s += m.e[i] * (1 + i * .37); return s; }
        if (x instanceof Co c) return c.r + c.g * 1.3 + c.b * 1.7;
        if (x instanceof V2 v) return v.x + v.y * 1.3;
        if (x instanceof V3 v) return v.x + v.y * 1.3 + v.z * 1.7;
        if (x instanceof V4 v) return v.x + v.y * 1.3 + v.z * 1.7 + v.w * 2.1;
        if (x instanceof Q v) return v.x + v.y * 1.3 + v.z * 1.7 + v.w * 2.1;
        return 0;
    }
    static Jo geral;
    static double us(Jo u) { double s = 0; String[] k = u.nomes(); Arrays.sort(k); for (String q : k) if (geral == null || !geral.tem(q) && !q.equals("uMap")) s += n(((Jo) u.g(q)).g("value")); return s; }
    static List<Jo> D;
    static Jo det(Jo u) { Jo r = new Jo(); for (String k : u.nomes()) r.p(k, n(((Jo) u.g(k)).g("value"))); return r; }
    /** As peças diferentes: nome, o que saiu, o que era. */
    static String acha(Jo a, Jo b) { StringBuilder s = new StringBuilder(); for (String k : b.nomes()) { double x = Js.n(a.g(k)), y = b.g(k) == null ? Double.NaN : Js.n(b.g(k)); if (longe(x, y) && s.length() < 300) s.append(' ').append(k).append('=').append((float) x).append('/').append((float) y); } return s.toString(); }
    static void malhas(O3 o, List<double[]> L, List<String> N) {
        if (!o.visible) return;
        if (o instanceof Mesh m) {
            Geo g = m.geometry;
            double a = 0;
            String[] ks = g.attributes.nomes();
            Arrays.sort(ks);
            for (String k : ks) { At b = (At) g.attributes.g(k); double s = 0; int q = g.instanceCount > 0 && g.instanceCount < 1e9 && b.porCopia ? (int) (g.instanceCount * b.itemSize) : b.array.length; for (int i = 0; i < q; i++) s += i < b.array.length ? b.array.get(i) * (1 + (i % 13) * .1) : Double.NaN; a += s; }
            if (m instanceof Mesh.Varias v) for (int i = 0; i < v.instanceMatrix.array.length; i++) a += v.instanceMatrix.array.get(i) * (1 + (i % 13) * .1);
            if (D != null) { Jo d = det(m.material.uniforms); for (String k : ks) { At b = (At) g.attributes.g(k); double s = 0; int q = g.instanceCount > 0 && g.instanceCount < 1e9 && b.porCopia ? (int) (g.instanceCount * b.itemSize) : b.array.length; for (int i = 0; i < q; i++) s += b.array.get(i) * (1 + (i % 13) * .1); d.p(k, s); } D.add(d); }
            L.add(new double[]{n(m.matrixWorld), us(m.material.uniforms), a});
            String s = m.material.fragmentShader == null ? "" : m.material.fragmentShader;
            N.add(String.join(",", ks) + " " + (s.length() > 60 ? s.substring(s.length() - 60) : s).replace('\n', ' '));
        }
        for (int i = 0; i < o.children.n; i++) malhas((O3) o.children.a[i], L, N);
    }
    static Object ch(Jo o, String k, Object... a) { return ((Fn) o.g(k)).c(o, a); }
    static boolean longe(double a, double b) { return Double.isNaN(a) != Double.isNaN(b) || Math.abs(a - b) > 1e-3 + 2e-5 * Math.max(Math.abs(a), Math.abs(b)); }

    static Jo P, det; static Arr Q; static int qi, mal; static String dif, c, dir, id;
    /** Compara tudo o que está no ar agora com o que a prévia tinha no mesmo instante. */
    static void confere(String onde, double s) {
        try {
Arr q = (Arr) ((Arr) Q.a[qi++]).a[1];
                O3 cena = (O3) P.g("cena");
                cena.updateMatrixWorld(true);
                List<double[]> L = new ArrayList<>();
                List<String> N = new ArrayList<>();
                geral = (Jo) P.g("U"); malhas(cena, L, N); geral = null;
                Jo vol = (Jo) P.g("vol");
                double[] tot = {us((Jo) P.g("U")), us((Jo) P.g("PSA")), Js.b(vol.g("liga")) ? us((Jo) vol.g("u")) : 0};
                String x = null;
                for (int i = 0; i < 3 && x == null; i++) if (longe(tot[i], Js.z(q.a[i]))) x = new String[]{"U", "tela", "volume"}[i] + " " + tot[i] + " era " + Js.s(q.a[i]);
                Arr l = (Arr) q.a[3];
                if (x == null && l.n != L.size()) x = "malhas " + L.size() + " eram " + l.n;
                for (int i = 0; i < L.size() && x == null; i++) for (int j = 0; j < 3 && x == null; j++) if (longe(L.get(i)[j], ((Arr) l.a[i]).a[j] == null ? Double.NaN : Js.n(((Arr) l.a[i]).a[j]))) x = "malha " + i + " " + new String[]{"lugar", "uniforms", "dados"}[j] + " " + L.get(i)[j] + " era " + Js.s(((Arr) l.a[i]).a[j]) + " {" + N.get(i) + "}";
                if (x != null) { mal++; if (dif == null) {
                    dif = String.format("%s t=%.2f ", onde, s) + x;
                    if (det == null) det = (Jo) Js.json(Files.readString(Path.of(dir, c + ".json.det")));
                    D = new ArrayList<>(); malhas(cena, new ArrayList<>(), new ArrayList<>());
                    D.add(det((Jo) P.g("U"))); D.add(det((Jo) P.g("PSA"))); D.add(Js.b(vol.g("liga")) ? det((Jo) vol.g("u")) : new Jo());
                    Arr e2 = (Arr) ((Arr) det.g(id)).a[qi - 1];
                    int nn = 0; for (int i = 0; i < D.size() && i < e2.n && nn < 5; i++) { String z = acha(D.get(i), (Jo) e2.a[i]); if (!z.isEmpty()) { dif += "\n       " + (i < e2.n - 3 ? "malha " + i : "geral") + z; nn++; } }
                    D = null;
                } }
            
        } catch (java.io.IOException e) { throw new IllegalStateException(e); }
    }

    public static void main(String[] ar) throws Exception {
        c = ar[0]; dir = ar[1];
        Set<String> so = ar.length > 2 ? Set.of(ar[2].split(",")) : null;
        Jo ref = (Jo) Js.json(Files.readString(Path.of(dir, c + ".json.ref")));
        Class<?> K = Class.forName("com.starkinhon.poderes.gerado." + c + ".Tudo");
        long t0 = System.nanoTime();
        Object tudo = K.getConstructor().newInstance();
        P = (Jo) K.getMethod("palco").invoke(tudo); Jo M = (Jo) K.getMethod("mundo").invoke(tudo), st = (Jo) P.g("st");
        System.out.printf("%s nasce em %d ms%n", c, (System.nanoTime() - t0) / 1000000);
        String mapa = null;
        ByteBuffer bin = null;
        int ruins = 0, bons = 0;
        for (Object o : ((Arr) P.g("golpes")).lista()) {
            Jo g = (Jo) o;
            for (int pot = 1; pot <= (Js.b(g.g("temForma")) ? 2 : 1); pot++) for (int mo = 0; mo < (g.g("modo") != null ? 4 : 1); mo++) {
                id = g.g("id") + (pot > 1 ? "*" : "") + (mo > 0 ? mo : "");
                if (so != null && !so.contains(g.g("id"))) continue;
                Jo r = (Jo) ref.g(id);
                if (r == null) { System.out.println(id + " sem referência"); continue; }
                try {
                    String mp = "mapa_" + Js.s(M.g("H")) + "_" + r.g("mapa") + ".bin";
                    if (!mp.equals(mapa)) { mapa = mp; bin = ByteBuffer.wrap(Files.readAllBytes(Path.of(dir, mp))).order(ByteOrder.LITTLE_ENDIAN); }
                    int w = bin.getInt(0), d = bin.getInt(4), h = bin.getInt(8);
                    final ByteBuffer B = bin;
                    Vox v = new Vox(w, d, h, (x, y, z) -> { byte[] b = new byte[4096]; boolean tem = false; for (int j = 0; j < 16; j++) for (int k = 0; k < 16; k++) for (int i = 0; i < 16; i++) if (x + i < w && y + j < h && z + k < d) { byte q = B.get(24 + x + i + w * (z + k + d * (y + j))); b[j << 8 | k << 4 | i] = q; tem |= q != 0; } return tem ? b : null; });
                    short[] t = new short[w * d];
                    for (int i = 0; i < t.length; i++) t[i] = bin.getShort(24 + w * d * h + i * 2);
                    ch(M, "usa", v, new Num.I16(t), (double) w, (double) d, (double) bin.getInt(12), (double) bin.getInt(16), (double) bin.getInt(20));
                    st.p("forma", pot > 1); st.p("modo", (double) mo);
                    long a = System.nanoTime();
                    double FIM = Js.n(ch(P, "monta", g, (double) pot, true));
                    long mont = System.nanoTime() - a;
                    Q = (Arr) r.g("q");
                    int k = 0; qi = 0; mal = 0;
                    dif = null;
                    Cam cam = (Cam) P.g("cam");
                    { Jo ps = (Jo) ch(P, "passes"), rp = (Jo) r.g("ps"); for (String q : rp.nomes()) { Mat m = (Mat) ps.g(q); int hh = 7; for (char z : (m.vertexShader + "\n//@@\n" + m.fragmentShader).toCharArray()) hh = hh * 31 + z; if (hh != (int) Js.n(rp.g(q))) System.out.println("SHADER " + id + " " + q); } }
                    List<Long> T = new ArrayList<>();
                    for (String ver : new String[]{"dono", "olhos"}) {
                        st.p("ver", ver);
                        boolean dono = ver.equals("dono");
                        for (double s = 0; s <= FIM; s += dono ? 1 / 30. : 1 / 8.) {
                            cam.position.set(1.2, 2.1, -4); cam.lookAt(new V3(0, 1.4, 12)); cam.updateProjectionMatrix(); cam.updateMatrixWorld();
                            long b = System.nanoTime();
                            Object e = ch(P, "quadro", s, -1., 0.);
                            ch(P, "camera", s, e, 1.); ch(P, "lente", s, -1., 1., false); ch(P, "lente", s, -1., 1., true); ch(P, "contra", s, e); ch(P, "tremor", s, e);
                            if (dono) T.add(System.nanoTime() - b);
                            if (k++ % 10 == 0) confere(ver, s);
                        }
                    }
                    for (double s = .3; s < FIM; s += .37) for (double d2 : new double[]{.05, .6}) { ch(P, "quadro", s + d2, s, 1.); if (k++ % 5 == 0) confere("hit", s); }
                    Collections.sort(T);
                    System.out.printf("%s %s %d/%d instantes iguais, monta %d ms, quadro %.2f ms (p95 %.2f, pior %.1f)%s%n", mal == 0 ? "ok  " : "RUIM", id, qi - mal, qi, mont / 1000000, T.get(T.size() / 2) / 1e6, T.get(T.size() * 95 / 100) / 1e6, T.get(T.size() - 1) / 1e6, dif == null ? "" : "\n       " + dif);
                    if (mal == 0) bons++; else ruins++;
                } catch (Throwable e) {
                    ruins++;
                    StringBuilder b = new StringBuilder("ERRO " + id + " " + e);
                    int q = 0;
                    for (StackTraceElement x : e.getStackTrace()) if (q < 7 && x.getClassName().contains("poderes")) { b.append(" | ").append(x.getFileName()).append(':').append(x.getLineNumber()); q++; }
                    System.out.println(b.length() > 600 ? b.substring(0, 600) : b);
                }
            }
        }
        System.out.println(c + ": " + bons + " golpes iguais, " + ruins + " com diferença");
    }
}
