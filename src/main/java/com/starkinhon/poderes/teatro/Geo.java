package com.starkinhon.poderes.teatro;

/** BufferGeometry, a versão com cópias (InstancedBufferGeometry) e as formas prontas do three, vértice por vértice na mesma ordem. */
public class Geo extends Base {
    public Jo attributes = new Jo();
    public At index;
    public double instanceCount = Double.POSITIVE_INFINITY;
    public boolean varias;
    public Object boundingBox, boundingSphere;
    public Jo drawRange = new Jo();

    public Geo() { drawRange.p("start", 0.); drawRange.p("count", Double.POSITIVE_INFINITY); }
    public static Geo copias() { Geo g = new Geo(); g.varias = true; return g; }

    public Geo setAttribute(Object k, Object a) { attributes.p((String) k, a); return this; }
    public Object getAttribute(Object k) { return attributes.g((String) k); }
    public Geo deleteAttribute(Object k) { attributes.tira((String) k); return this; }
    public Geo setIndex(Object i) { index = i == null ? null : i instanceof At a ? a : new At(new Num.U32(i), 1, false, false); return this; }
    public Object getIndex() { return index; }
    public Object setDrawRange(double a, double n) { drawRange.p("start", a); drawRange.p("count", n); return null; }
    private At pos() { return (At) attributes.g("position"); }
    public Object dispose() { return null; }
    public Geo clone() { Geo g = new Geo(); g.varias = varias; for (String k : attributes.nomes()) g.attributes.p(k, ((At) attributes.g(k)).clone()); g.index = index == null ? null : index.clone(); g.instanceCount = instanceCount; return g; }
    public Geo copy(Geo o) { Geo g = o.clone(); attributes = g.attributes; index = g.index; if (o.varias) instanceCount = o.instanceCount; return this; }

    public Geo applyMatrix4(M4 m) {
        At p = pos();
        V3 v = new V3();
        for (int i = 0; i < p.count; i++) { v.fromBufferAttribute(p, i).applyMatrix4(m); p.setXYZ(i, v.x, v.y, v.z); }
        if (attributes.g("normal") instanceof At n) { M3 q = new M3().getNormalMatrix(m); for (int i = 0; i < n.count; i++) { v.fromBufferAttribute(n, i).applyMatrix3(q).normalize(); n.setXYZ(i, v.x, v.y, v.z); } }
        return this;
    }
    public Geo translate(double x, double y, double z) { return applyMatrix4(new M4().makeTranslation(x, y, z)); }
    public Geo scale(double x, double y, double z) { return applyMatrix4(new M4().makeScale(x, y, z)); }
    public Geo rotateX(double a) { return applyMatrix4(new M4().makeRotationX(a)); }
    public Geo rotateY(double a) { return applyMatrix4(new M4().makeRotationY(a)); }
    public Geo rotateZ(double a) { return applyMatrix4(new M4().makeRotationZ(a)); }
    public Geo center() { computeBoundingBox(); V3 c = ((Caixa) boundingBox).getCenter(new V3()); return translate(-c.x, -c.y, -c.z); }
    public Object computeBoundingBox() { Caixa c = new Caixa(); At p = pos(); V3 v = new V3(); for (int i = 0; i < p.count; i++) { v.fromBufferAttribute(p, i); c.min.min(v); c.max.max(v); } boundingBox = c; return null; }
    public Object computeBoundingSphere() { return null; }

    public Geo toNonIndexed() {
        if (index == null) return this;
        Geo g = new Geo();
        for (String k : attributes.nomes()) {
            At a = (At) attributes.g(k);
            int t = (int) a.itemSize, n = index.array.length;
            Num r = a.array.nova(n * t);
            for (int i = 0; i < n; i++) { int q = (int) index.array.get(i) * t; for (int j = 0; j < t; j++) r.put(i * t + j, a.array.get(q + j)); }
            g.attributes.p(k, new At(r, t, a.normalized, false));
        }
        return g;
    }
    public Object computeVertexNormals() {
        At p = pos();
        At n = new At(new Num.F32(new float[(int) p.count * 3]), 3, false, false);
        attributes.p("normal", n);
        V3 a = new V3(), b = new V3(), c = new V3(), v = new V3();
        int m = index == null ? (int) p.count : index.array.length;
        for (int i = 0; i < m; i += 3) {
            int x = at(i), y = at(i + 1), z = at(i + 2);
            a.fromBufferAttribute(p, x); b.fromBufferAttribute(p, y); c.fromBufferAttribute(p, z);
            c.sub(b); a.sub(b); c.cross(a);
            if (index == null) { n.setXYZ(x, c.x, c.y, c.z); n.setXYZ(y, c.x, c.y, c.z); n.setXYZ(z, c.x, c.y, c.z); }
            else for (int k : new int[]{x, y, z}) { v.fromBufferAttribute(n, k).add(c); n.setXYZ(k, v.x, v.y, v.z); }
        }
        unit(n);
        return null;
    }
    private int at(int i) { return index == null ? i : (int) index.array.get(i); }
    private static void unit(At n) { V3 v = new V3(); for (int i = 0; i < n.count; i++) { v.fromBufferAttribute(n, i).normalize(); n.setXYZ(i, v.x, v.y, v.z); } }

    public static final class Caixa {
        public final V3 min = new V3(Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY), max = new V3(Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY);
        public V3 getCenter(V3 v) { return v.addVectors(min, max).multiplyScalar(.5); }
        public V3 getSize(V3 v) { return v.subVectors(max, min); }
    }

    // ---- formas prontas ----
    private static final class Faz {
        double[] p = new double[256], n = new double[256], u = new double[256];
        int[] i = new int[256];
        int np, nn, nu, ni;
        void p(double x, double y, double z) { if (np + 3 > p.length) p = java.util.Arrays.copyOf(p, np * 2 + 3); p[np++] = x; p[np++] = y; p[np++] = z; }
        void n(double x, double y, double z) { if (nn + 3 > n.length) n = java.util.Arrays.copyOf(n, nn * 2 + 3); n[nn++] = x; n[nn++] = y; n[nn++] = z; }
        void u(double x, double y) { if (nu + 2 > u.length) u = java.util.Arrays.copyOf(u, nu * 2 + 2); u[nu++] = x; u[nu++] = y; }
        void i(double... k) { for (double q : k) { if (ni == i.length) i = java.util.Arrays.copyOf(i, ni * 2); i[ni++] = (int) q; } }
        static At at(double[] d, int n, int t) { float[] f = new float[n]; for (int k = 0; k < n; k++) f[k] = (float) d[k]; return new At(new Num.F32(f), t, false, false); }
        Geo fim() {
            Geo g = new Geo();
            if (ni > 0) { Num.U32 x = new Num.U32((Object) (double) ni); System.arraycopy(i, 0, x.a, 0, ni); g.index = new At(x, 1, false, false); }
            g.attributes.p("position", at(p, np, 3));
            g.attributes.p("normal", at(n, nn, 3));
            g.attributes.p("uv", at(u, nu, 2));
            return g;
        }
    }

    public static Geo plano(double w, double h) { return plano(w, h, 1, 1); }
    public static Geo plano(double w, double h, double a, double b) {
        Faz f = new Faz();
        for (int y = 0; y <= b; y++) for (int x = 0; x <= a; x++) { f.p(x * (w / a) - w / 2, -(y * (h / b) - h / 2), 0); f.n(0, 0, 1); f.u(x / a, 1 - y / b); }
        for (int y = 0; y < b; y++) for (int x = 0; x < a; x++) { double q = x + (a + 1) * y, r = x + (a + 1) * (y + 1); f.i(q, r, q + 1, r, r + 1, q + 1); }
        return f.fim();
    }
    public static Geo caixa(double w, double h, double d) {
        Faz f = new Faz();
        lado(f, 2, 1, 0, -1, -1, d, h, w); lado(f, 2, 1, 0, 1, -1, d, h, -w); lado(f, 0, 2, 1, 1, 1, w, d, h);
        lado(f, 0, 2, 1, 1, -1, w, d, -h); lado(f, 0, 1, 2, 1, -1, w, h, d); lado(f, 0, 1, 2, -1, -1, w, h, -d);
        return f.fim();
    }
    private static void lado(Faz f, int a, int b, int c, double ua, double vb, double w, double h, double d) {
        int k = f.np / 3;
        for (int y = 0; y < 2; y++) for (int x = 0; x < 2; x++) {
            double[] v = new double[3], n = new double[3];
            v[a] = (x * w - w / 2) * ua; v[b] = (y * h - h / 2) * vb; v[c] = d / 2; n[c] = d > 0 ? 1 : -1;
            f.p(v[0], v[1], v[2]); f.n(n[0], n[1], n[2]); f.u(x, 1 - y);
        }
        f.i(k, k + 2, k + 1, k + 2, k + 3, k + 1);
    }
    public static Geo esfera(double r, double a, double b) { return esfera(r, a, b, 0, Math.PI * 2, 0, Math.PI); }
    public static Geo esfera(double r, double a, double b, double p0, double pl, double t0, double tl) {
        Faz f = new Faz();
        V3 n = new V3();
        double fim = Math.min(t0 + tl, Math.PI);
        for (int y = 0; y <= b; y++) {
            double v = y / b, o = y == 0 && t0 == 0 ? .5 / a : y == b && fim == Math.PI ? -.5 / a : 0;
            for (int x = 0; x <= a; x++) { double u = x / a; n.set(-r * Js.cos(p0 + u * pl) * Js.sin(t0 + v * tl), r * Js.cos(t0 + v * tl), r * Js.sin(p0 + u * pl) * Js.sin(t0 + v * tl)); f.p(n.x, n.y, n.z); n.normalize(); f.n(n.x, n.y, n.z); f.u(u + o, 1 - v); }
        }
        for (int y = 0; y < b; y++) for (int x = 0; x < a; x++) { double q = y * (a + 1) + x + 1, s = q - 1, t = (y + 1) * (a + 1) + x, w = t + 1; if (y != 0 || t0 > 0) f.i(q, s, w); if (y != b - 1 || fim < Math.PI) f.i(s, t, w); }
        return f.fim();
    }
    public static Geo anel(double r0, double r1, double a, double b) {
        Faz f = new Faz();
        double r = r0;
        for (int j = 0; j <= b; j++) { for (int i = 0; i <= a; i++) { double s = i / a * Math.PI * 2, x = r * Js.cos(s), y = r * Js.sin(s); f.p(x, y, 0); f.n(0, 0, 1); f.u((x / r1 + 1) / 2, (y / r1 + 1) / 2); } r += (r1 - r0) / b; }
        for (int j = 0; j < b; j++) for (int i = 0; i < a; i++) { double s = i + j * (a + 1), t = s + a + 1; f.i(s, t, s + 1, t, t + 1, s + 1); }
        return f.fim();
    }
    public static Geo rosca(double R, double t, double a, double b) { return rosca(R, t, a, b, Math.PI * 2); }
    public static Geo rosca(double R, double t, double a, double b, double arco) {
        Faz f = new Faz();
        for (int j = 0; j <= a; j++) for (int i = 0; i <= b; i++) {
            double u = i / b * arco, v = j / a * Math.PI * 2;
            V3 p = new V3((R + t * Js.cos(v)) * Js.cos(u), (R + t * Js.cos(v)) * Js.sin(u), t * Js.sin(v)), n = p.clone().sub(new V3(R * Js.cos(u), R * Js.sin(u), 0)).normalize();
            f.p(p.x, p.y, p.z); f.n(n.x, n.y, n.z); f.u(i / b, j / a);
        }
        for (int j = 1; j <= a; j++) for (int i = 1; i <= b; i++) { double q = (b + 1) * j + i - 1, s = (b + 1) * (j - 1) + i - 1, c = (b + 1) * (j - 1) + i, d = (b + 1) * j + i; f.i(q, s, d, s, c, d); }
        return f.fim();
    }
    public static Geo cilindro(double r1, double r2, double h, double a) { return cilindro(r1, r2, h, a, 1, false); }
    public static Geo cilindro(double r1, double r2, double h, double a, double b, boolean aberto) {
        Faz f = new Faz();
        double inc = (r2 - r1) / h;
        V3 n = new V3();
        for (int y = 0; y <= b; y++) for (int x = 0; x <= a; x++) { double v = y / b, r = v * (r2 - r1) + r1, t = x / a * Math.PI * 2; f.p(r * Js.sin(t), -v * h + h / 2, r * Js.cos(t)); n.set(Js.sin(t), inc, Js.cos(t)).normalize(); f.n(n.x, n.y, n.z); f.u(x / a, 1 - v); }
        for (int x = 0; x < a; x++) for (int y = 0; y < b; y++) { double p = y * (a + 1) + x, q = (y + 1) * (a + 1) + x; f.i(p, q, p + 1, q, q + 1, p + 1); }
        if (!aberto) for (int s = 1; s >= -1; s -= 2) {
            double r = s > 0 ? r1 : r2;
            if (r <= 0) continue;
            int c = f.np / 3;
            for (int x = 1; x <= a; x++) { f.p(0, h / 2 * s, 0); f.n(0, s, 0); f.u(.5, .5); }
            int e = f.np / 3;
            for (int x = 0; x <= a; x++) { double t = x / a * Math.PI * 2; f.p(r * Js.sin(t), h / 2 * s, r * Js.cos(t)); f.n(0, s, 0); f.u(Js.cos(t) * .5 + .5, Js.sin(t) * .5 * s + .5); }
            for (int x = 0; x < a; x++) if (s > 0) f.i(e + x, e + x + 1, c + x); else f.i(e + x + 1, e + x, c + x);
        }
        return f.fim();
    }
    public static Geo octaedro(double r, double d) { return poliedro(new double[]{1, 0, 0, -1, 0, 0, 0, 1, 0, 0, -1, 0, 0, 0, 1, 0, 0, -1}, new int[]{0, 2, 4, 0, 4, 3, 0, 3, 5, 0, 5, 2, 1, 2, 5, 1, 5, 3, 1, 3, 4, 1, 4, 2}, r, d); }
    public static Geo octaedro(double r) { return octaedro(r, 0); }
    public static Geo icosaedro(double r, double d) {
        double t = (1 + Math.sqrt(5)) / 2;
        return poliedro(new double[]{-1, t, 0, 1, t, 0, -1, -t, 0, 1, -t, 0, 0, -1, t, 0, 1, t, 0, -1, -t, 0, 1, -t, t, 0, -1, t, 0, 1, -t, 0, -1, -t, 0, 1}, new int[]{0, 11, 5, 0, 5, 1, 0, 1, 7, 0, 7, 10, 0, 10, 11, 1, 5, 9, 5, 11, 4, 11, 10, 2, 10, 7, 6, 7, 1, 8, 3, 9, 4, 3, 4, 2, 3, 2, 6, 3, 6, 8, 3, 8, 9, 4, 9, 5, 2, 4, 11, 6, 2, 10, 8, 6, 7, 9, 8, 1}, r, d);
    }
    private static Geo poliedro(double[] vs, int[] is, double raio, double detalhe) {
        Faz f = new Faz();
        int c = (int) detalhe + 1;
        for (int k = 0; k < is.length; k += 3) {
            V3 a = vt(vs, is[k]), b = vt(vs, is[k + 1]), d = vt(vs, is[k + 2]);
            V3[][] v = new V3[c + 1][];
            for (int i = 0; i <= c; i++) {
                V3 x = a.clone().lerp(d, (double) i / c), y = b.clone().lerp(d, (double) i / c);
                int l = c - i;
                v[i] = new V3[l + 1];
                for (int j = 0; j <= l; j++) v[i][j] = j == 0 && i == c ? x : x.clone().lerp(y, (double) j / l);
            }
            for (int i = 0; i < c; i++) for (int j = 0; j < 2 * (c - i) - 1; j++) {
                int q = j / 2;
                V3[] t = j % 2 == 0 ? new V3[]{v[i][q + 1], v[i + 1][q], v[i][q]} : new V3[]{v[i][q + 1], v[i + 1][q + 1], v[i + 1][q]};
                for (V3 p : t) { V3 w = p.clone().normalize().multiplyScalar(raio); f.p(w.x, w.y, w.z); }
            }
        }
        double[] p = f.p;
        for (int i = 0; i < f.np; i += 3) f.u(az(p[i], p[i + 2]) / 2 / Math.PI + .5, 1 - (Js.atan2(-p[i + 1], Math.sqrt(p[i] * p[i] + p[i + 2] * p[i + 2])) / Math.PI + .5));
        for (int i = 0, j = 0; i < f.np; i += 9, j += 6) {
            double z = az((p[i] + p[i + 3] + p[i + 6]) / 3, (p[i + 2] + p[i + 5] + p[i + 8]) / 3);
            for (int k = 0; k < 3; k++) { if (z < 0 && f.u[j + k * 2] == 1) f.u[j + k * 2] = 0; if (p[i + k * 3] == 0 && p[i + k * 3 + 2] == 0) f.u[j + k * 2] = z / 2 / Math.PI + .5; }
            double x0 = f.u[j], x1 = f.u[j + 2], x2 = f.u[j + 4];
            if (Js.max(x0, x1, x2) > .9 && Js.min(x0, x1, x2) < .1) { if (x0 < .2) f.u[j]++; if (x1 < .2) f.u[j + 2]++; if (x2 < .2) f.u[j + 4]++; }
        }
        f.n = p.clone(); f.nn = f.np;
        Geo g = f.fim();
        if (detalhe == 0) g.computeVertexNormals(); else unit((At) g.attributes.g("normal"));
        return g;
    }
    private static V3 vt(double[] v, int i) { return new V3(v[i * 3], v[i * 3 + 1], v[i * 3 + 2]); }
    private static double az(double x, double z) { return Js.atan2(z, -x); }
}
