package com.starkinhon.poderes.teatro;

/** CatmullRomCurve3 aberta. */
public final class Curva {
    public Arr points;
    public double arcLengthDivisions = 200;
    private final String tipo;
    private double[] comp;
    public Curva(Object p) { this(p, false, null); }
    public Curva(Object p, Object fechada, Object tipo) { points = (Arr) p; this.tipo = tipo == null ? "centripetal" : (String) tipo; if (Js.b(fechada)) throw new IllegalStateException("curva fechada"); }
    public Curva(Object p, Object fechada, Object tipo, Object tensao) { this(p, fechada, tipo); }
    private V3 pt(int i) { return (V3) points.a[i]; }

    public V3 getPoint(double t) {
        int l = points.n, i = (int) Math.floor((l - 1) * t);
        double w = (l - 1) * t - i;
        if (w == 0 && i == l - 1) { i = l - 2; w = 1; }
        V3 b = pt(i % l), c = pt((i + 1) % l), a = i > 0 ? pt((i - 1) % l) : new V3().subVectors(pt(0), pt(1)).add(pt(0)), d = i + 2 < l ? pt((i + 2) % l) : new V3().subVectors(pt(l - 1), pt(l - 2)).add(pt(l - 1));
        if (tipo.equals("catmullrom")) return new V3(hermite(b.x, c.x, .5 * (c.x - a.x), .5 * (d.x - b.x), w), hermite(b.y, c.y, .5 * (c.y - a.y), .5 * (d.y - b.y), w), hermite(b.z, c.z, .5 * (c.z - a.z), .5 * (d.z - b.z), w));
        double e = tipo.equals("chordal") ? .5 : .25, q0 = Js.pow(a.distanceToSquared(b), e), q1 = Js.pow(b.distanceToSquared(c), e), q2 = Js.pow(c.distanceToSquared(d), e);
        if (q1 < 1e-4) q1 = 1;
        if (q0 < 1e-4) q0 = q1;
        if (q2 < 1e-4) q2 = q1;
        return new V3(solta(a.x, b.x, c.x, d.x, q0, q1, q2, w), solta(a.y, b.y, c.y, d.y, q0, q1, q2, w), solta(a.z, b.z, c.z, d.z, q0, q1, q2, w));
    }
    private static double solta(double a, double b, double c, double d, double q0, double q1, double q2, double w) {
        double s = (b - a) / q0 - (c - a) / (q0 + q1) + (c - b) / q1, t = (c - b) / q1 - (d - b) / (q1 + q2) + (d - c) / q2;
        return hermite(b, c, s * q1, t * q1, w);
    }
    private static double hermite(double a, double b, double s, double t, double w) { double c2 = -3 * a + 3 * b - 2 * s - t, c3 = 2 * a - 2 * b + s + t; return a + s * w + c2 * w * w + c3 * w * w * w; }

    private double[] compr() {
        int n = (int) arcLengthDivisions;
        if (comp != null && comp.length == n + 1) return comp;
        double[] r = new double[n + 1];
        V3 u = getPoint(0);
        for (int i = 1; i <= n; i++) { V3 p = getPoint((double) i / n); r[i] = r[i - 1] + p.distanceTo(u); u = p; }
        return comp = r;
    }
    public double getLength() { double[] c = compr(); return c[c.length - 1]; }
    public double getUtoTmapping(double u) {
        double[] c = compr();
        int l = 0, h = c.length - 1, n = h;
        double alvo = u * c[n];
        while (l <= h) { int i = l + (h - l) / 2; double d = c[i] - alvo; if (d < 0) l = i + 1; else if (d > 0) h = i - 1; else { h = i; break; } }
        if (c[h] == alvo) return (double) h / n;
        return (h + (alvo - c[h]) / (c[h + 1] - c[h])) / n;
    }
    public V3 getPointAt(double u) { return getPoint(getUtoTmapping(u)); }
    public V3 getPointAt(double u, V3 v) { return v.copy(getPointAt(u)); }
    public V3 getTangent(double t) { return getPoint(Math.min(1, t + 1e-4)).sub(getPoint(Math.max(0, t - 1e-4))).normalize(); }
    public V3 getTangentAt(double u) { return getTangent(getUtoTmapping(u)); }
    public Arr getPoints(double n) { Arr r = new Arr(); for (int i = 0; i <= n; i++) r.push((Object) getPoint(i / n)); return r; }
    public Arr getSpacedPoints(double n) { Arr r = new Arr(); for (int i = 0; i <= n; i++) r.push((Object) getPointAt(i / n)); return r; }
}
