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

    public Vox(int w, int d, int h, Fonte fonte) { this(w, d, h, fonte, null); }
    private Vox(int w, int d, int h, Fonte fonte, byte[][] p) {
        this.w = w; this.d = d; this.h = h; this.fonte = fonte;
        pw = w + 15 >> 4; pd = d + 15 >> 4; ph = h + 15 >> 4;
        this.p = p == null ? new byte[pw * pd * ph][] : p;
        meu = new boolean[this.p.length];
    }

    private byte[] pedaco(int k) {
        byte[] b = p[k];
        if (b != null) return b;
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
        if (!meu[q]) { b = p[q] = b.clone(); meu[q] = true; }
        b[(y & 15) << 8 | (z & 15) << 4 | x & 15] = (byte) Js.i32(v);
        return v;
    }
    /** A cópia: daqui pra frente nenhuma das duas mexe nos pedaços da outra. */
    public Vox slice() {
        for (int i = 0; i < p.length; i++) meu[i] = false;
        return new Vox(w, d, h, fonte, p.clone());
    }
    /** Altura do bloco mais alto de cada coluna (o pé de quem pisa nela). */
    public static Num.F32 alturas(Object o, double w, double d, double h, double oy) {
        Vox v = (Vox) o;
        float[] r = new float[v.w * v.d];
        java.util.Arrays.fill(r, (float) (oy + 1));
        for (int pz = 0; pz < v.pd; pz++) for (int px = 0; px < v.pw; px++) {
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
        return new Num.F32(r);
    }
}
