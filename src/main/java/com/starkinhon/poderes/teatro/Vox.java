package com.starkinhon.poderes.teatro;

/**
 * Os blocos em volta do golpe, na conta da prévia (um número por bloco). Lê do mundo só os pedaços de 16x16x16 que alguém pede,
 * e uma cópia divide com a original os pedaços que não mudaram.
 */
public final class Vox {
    /** Enche um pedaço com os blocos de verdade. Os cantos são em blocos desde o canto do espaço; devolve null se for só ar. */
    public interface Fonte { byte[] pedaco(int x, int y, int z); }

    private static final byte[] AR = new byte[4096];
    public final int w, d, h;
    private final int pw, pd, ph;
    private final byte[][] p;
    private final boolean[] meu;
    private final Fonte fonte;
    /** De quem esta é cópia, e os pedaços em que alguém já escreveu (aqui ou antes da cópia): os outros são o mundo como ele é. */
    private Vox mae;
    private final boolean[] mudado;
    /** As alturas já contadas; some quando um bloco muda. */
    private float[] altura;

    public Vox(int w, int d, int h, Fonte fonte) { this(w, d, h, fonte, null, null); }
    private Vox(int w, int d, int h, Fonte fonte, byte[][] p, boolean[] mudado) {
        this.w = w; this.d = d; this.h = h; this.fonte = fonte;
        pw = w + 15 >> 4; pd = d + 15 >> 4; ph = h + 15 >> 4;
        this.p = p == null ? new byte[pw * pd * ph][] : p;
        meu = new boolean[this.p.length];
        this.mudado = mudado == null ? new boolean[this.p.length] : mudado;
    }

    private byte[] pedaco(int k) {
        byte[] b = p[k];
        if (b != null) return b;
        if (mae != null && !mae.mudado[k]) return p[k] = mae.pedaco(k);
        b = fonte.pedaco((k % pw) << 4, (k / (pw * pd)) << 4, (k / pw % pd) << 4);
        return p[k] = b == null ? AR : b;
    }
    private byte[] em(int x, int y, int z) { return pedaco((x >> 4) + pw * ((z >> 4) + pd * (y >> 4))); }

    public double get(double i) {
        int k = (int) i;
        if (k < 0 || i != k) return Double.NaN;
        int y = k / (w * d), r = k - y * w * d, z = r / w, x = r - z * w;
        return y >= h ? Double.NaN : em(x, y, z)[(y & 15) << 8 | (z & 15) << 4 | x & 15] & 255;
    }
    public double put(double i, double v) {
        int k = (int) i;
        if (k < 0 || i != k) return v;
        int y = k / (w * d), r = k - y * w * d, z = r / w, x = r - z * w;
        if (y >= h) return v;
        int q = (x >> 4) + pw * ((z >> 4) + pd * (y >> 4));
        byte[] b = pedaco(q);
        if (!meu[q]) { b = p[q] = b.clone(); meu[q] = mudado[q] = true; }
        altura = null;
        b[(y & 15) << 8 | (z & 15) << 4 | x & 15] = (byte) Js.i32(v);
        return v;
    }
    /** A cópia: daqui pra frente nenhuma das duas mexe nos pedaços da outra. */
    public Vox slice() {
        for (int i = 0; i < p.length; i++) meu[i] = false;
        Vox v = new Vox(w, d, h, fonte, p.clone(), mudado.clone());
        v.mae = this;
        return v;
    }
    /** Os blocos que o golpe tira em alguma das fases: um bit por bloco, 128 por coluna. Só olha os pedaços que mudaram. */
    public static Num.U32 tirados(Arr fases) {
        Vox a = (Vox) ((Jo) fases.a[0]).g("v");
        Num.U32 r = new Num.U32((double) a.w * a.d * 4);
        for (int f = 1; f < fases.n; f++) {
            Vox b = (Vox) ((Jo) fases.a[f]).g("v");
            for (int k = 0; k < a.p.length; k++) {
                if (b.p[k] == a.p[k] || b.p[k] == null) continue;
                byte[] x = a.pedaco(k), y = b.p[k];
                int x0 = k % a.pw << 4, z0 = k / a.pw % a.pd << 4, y0 = k / (a.pw * a.pd) << 4;
                for (int i = 0; i < 4096; i++) if (x[i] != 0 && y[i] == 0) {
                    int px = x0 + (i & 15), pz = z0 + (i >> 4 & 15), py = y0 + (i >> 8);
                    if (px < a.w && pz < a.d && py < 128) r.a[(px + pz * a.w) * 4 + (py >> 5)] |= 1 << py;
                }
            }
        }
        return r;
    }
    public interface Mudou { void bloco(int x, int y, int z, int antes, int agora); }
    /** Chama f pra cada bloco diferente entre duas fases do mesmo golpe. */
    public static void mudou(Vox a, Vox b, Mudou f) {
        for (int k = 0; k < a.p.length; k++) {
            if (b.p[k] == a.p[k]) continue;
            byte[] x = a.pedaco(k), y = b.pedaco(k);
            if (x == y) continue;
            int x0 = k % a.pw << 4, z0 = k / a.pw % a.pd << 4, y0 = k / (a.pw * a.pd) << 4;
            for (int i = 0; i < 4096; i++) if (x[i] != y[i]) {
                int px = x0 + (i & 15), pz = z0 + (i >> 4 & 15), py = y0 + (i >> 8);
                if (px < a.w && pz < a.d && py < a.h) f.bloco(px, py, pz, x[i] & 255, y[i] & 255);
            }
        }
    }
    /** Altura do bloco mais alto de cada coluna (o pé de quem pisa nela). */
    public static Num.F32 alturas(Object o, double w, double d, double h, double oy) {
        Vox v = (Vox) o;
        float[] r = new float[v.w * v.d];
        java.util.Arrays.fill(r, (float) (oy + 1));
        // onde nada mudou desde a original, a altura é a mesma dela
        Vox m = v.mae;
        while (m != null && m.altura == null) m = m.mae;
        for (int pz = 0; pz < v.pd; pz++) for (int px = 0; px < v.pw; px++) {
            if (m != null && v.igual(m, px + v.pw * pz)) {
                for (int z = pz * 16; z < Math.min(pz * 16 + 16, v.d); z++) System.arraycopy(m.altura, px * 16 + v.w * z, r, px * 16 + v.w * z, Math.min(16, v.w - px * 16));
                continue;
            }
            int falta = 256;
            boolean[] ok = new boolean[256];
            for (int py = v.ph - 1; py >= 0 && falta > 0; py--) {
                byte[] b = v.pedaco(px + v.pw * (pz + v.pd * py));
                if (b == AR) continue;
                for (int c = 0; c < 256; c++) if (!ok[c]) {
                    int x = px * 16 + (c & 15), z = pz * 16 + (c >> 4);
                    if (x >= v.w || z >= v.d) { ok[c] = true; falta--; continue; }
                    for (int y = 15; y >= 0; y--) if (b[y << 8 | c] != 0 && py * 16 + y > 0 && py * 16 + y < v.h) { r[x + v.w * z] = (float) (py * 16 + y + oy + 1); ok[c] = true; falta--; break; }
                }
            }
        }
        v.altura = r.clone();
        return new Num.F32(r);
    }
    private boolean igual(Vox m, int coluna) {
        for (int k = coluna; k < p.length; k += pw * pd) if (p[k] != m.p[k] && (mudado[k] || m.mudado[k])) return false;
        return true;
    }
}
