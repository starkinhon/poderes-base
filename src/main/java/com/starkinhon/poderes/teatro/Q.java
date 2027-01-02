package com.starkinhon.poderes.teatro;

/** Quaternion. */
public final class Q {
    public double x, y, z, w = 1;
    public Q() {}
    public Q(double x, double y, double z, double w) { set(x, y, z, w); }
    public Q set(double x, double y, double z, double w) { this.x = x; this.y = y; this.z = z; this.w = w; return this; }
    public Q copy(Q q) { return set(q.x, q.y, q.z, q.w); }
    public Q clone() { return new Q(x, y, z, w); }
    public Q identity() { return set(0, 0, 0, 1); }
    public Q setFromEuler(E e) {
        double a = Js.cos(e.x / 2), b = Js.cos(e.y / 2), c = Js.cos(e.z / 2), i = Js.sin(e.x / 2), j = Js.sin(e.y / 2), k = Js.sin(e.z / 2);
        return switch (e.order) {
            case "XYZ" -> set(i * b * c + a * j * k, a * j * c - i * b * k, a * b * k + i * j * c, a * b * c - i * j * k);
            case "YXZ" -> set(i * b * c + a * j * k, a * j * c - i * b * k, a * b * k - i * j * c, a * b * c + i * j * k);
            case "ZXY" -> set(i * b * c - a * j * k, a * j * c + i * b * k, a * b * k + i * j * c, a * b * c - i * j * k);
            case "ZYX" -> set(i * b * c - a * j * k, a * j * c + i * b * k, a * b * k - i * j * c, a * b * c + i * j * k);
            case "YZX" -> set(i * b * c + a * j * k, a * j * c + i * b * k, a * b * k - i * j * c, a * b * c - i * j * k);
            default -> set(i * b * c - a * j * k, a * j * c - i * b * k, a * b * k + i * j * c, a * b * c + i * j * k);
        };
    }
    public Q setFromAxisAngle(V3 v, double a) { double s = Js.sin(a / 2); return set(v.x * s, v.y * s, v.z * s, Js.cos(a / 2)); }
    public Q setFromRotationMatrix(M4 m) {
        double[] e = m.e;
        double a = e[0], b = e[4], c = e[8], d = e[1], f = e[5], g = e[9], h = e[2], i = e[6], j = e[10], t = a + f + j;
        if (t > 0) { double s = .5 / Math.sqrt(t + 1); return set((i - g) * s, (c - h) * s, (d - b) * s, .25 / s); }
        if (a > f && a > j) { double s = 2 * Math.sqrt(1 + a - f - j); return set(.25 * s, (b + d) / s, (c + h) / s, (i - g) / s); }
        if (f > j) { double s = 2 * Math.sqrt(1 + f - a - j); return set((b + d) / s, .25 * s, (g + i) / s, (c - h) / s); }
        double s = 2 * Math.sqrt(1 + j - a - f);
        return set((c + h) / s, (g + i) / s, .25 * s, (d - b) / s);
    }
    public Q setFromUnitVectors(V3 a, V3 b) {
        double r = a.dot(b) + 1;
        if (r < 2.220446049250313E-16) { r = 0; if (Math.abs(a.x) > Math.abs(a.z)) set(-a.y, a.x, 0, r); else set(0, -a.z, a.y, r); }
        else set(a.y * b.z - a.z * b.y, a.z * b.x - a.x * b.z, a.x * b.y - a.y * b.x, r);
        return normalize();
    }
    public double dot(Q q) { return x * q.x + y * q.y + z * q.z + w * q.w; }
    public double length() { return Math.sqrt(dot(this)); }
    public double angleTo(Q q) { return 2 * Js.acos(Math.abs(Math.max(-1, Math.min(1, dot(q))))); }
    public Q normalize() { double l = length(); if (l == 0) return set(0, 0, 0, 1); l = 1 / l; return set(x * l, y * l, z * l, w * l); }
    public Q conjugate() { return set(-x, -y, -z, w); }
    public Q invert() { return conjugate(); }
    public Q multiply(Q q) { return multiplyQuaternions(this, q); }
    public Q premultiply(Q q) { return multiplyQuaternions(q, this); }
    public Q multiplyQuaternions(Q a, Q b) {
        return set(a.x * b.w + a.w * b.x + a.y * b.z - a.z * b.y, a.y * b.w + a.w * b.y + a.z * b.x - a.x * b.z, a.z * b.w + a.w * b.z + a.x * b.y - a.y * b.x, a.w * b.w - a.x * b.x - a.y * b.y - a.z * b.z);
    }
    public Q slerpQuaternions(Q a, Q b, double t) { return copy(a).slerp(b, t); }
    public Q slerp(Q q, double t) {
        if (t == 0) return this;
        if (t == 1) return copy(q);
        double X = x, Y = y, Z = z, W = w, c = W * q.w + X * q.x + Y * q.y + Z * q.z;
        if (c < 0) { w = -q.w; x = -q.x; y = -q.y; z = -q.z; c = -c; } else copy(q);
        if (c >= 1) return set(X, Y, Z, W);
        double s2 = 1 - c * c;
        if (s2 <= 2.220446049250313E-16) { double s = 1 - t; return set(s * X + t * x, s * Y + t * y, s * Z + t * z, s * W + t * w).normalize(); }
        double s = Math.sqrt(s2), h = Js.atan2(s, c), a = Js.sin((1 - t) * h) / s, b = Js.sin(t * h) / s;
        return set(X * a + x * b, Y * a + y * b, Z * a + z * b, W * a + w * b);
    }
    public Arr toArray() { return Arr.nums(x, y, z, w); }
}
