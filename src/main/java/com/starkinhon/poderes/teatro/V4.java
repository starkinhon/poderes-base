package com.starkinhon.poderes.teatro;

/** Vector4. */
public final class V4 {
    public double x, y, z, w = 1;
    public V4() {}
    public V4(double x, double y, double z, double w) { this.x = x; this.y = y; this.z = z; this.w = w; }
    public V4(double x, double y, double z) { this(x, y, z, 1); }
    public V4 set(double x, double y, double z, double w) { this.x = x; this.y = y; this.z = z; this.w = w; return this; }
    public V4 copy(Object o) { if (o instanceof V3 v) return set(v.x, v.y, v.z, 1); V4 v = (V4) o; return set(v.x, v.y, v.z, v.w); }
    public V4 clone() { return new V4(x, y, z, w); }
    public V4 setW(double v) { w = v; return this; }
    public V4 setX(double v) { x = v; return this; }
    public V4 setY(double v) { y = v; return this; }
    public V4 setZ(double v) { z = v; return this; }
    public double getComponent(double i) { return i == 0 ? x : i == 1 ? y : i == 2 ? z : w; }
    public V4 setComponent(double i, double v) { if (i == 0) x = v; else if (i == 1) y = v; else if (i == 2) z = v; else w = v; return this; }
    public V4 multiplyScalar(double k) { return set(x * k, y * k, z * k, w * k); }
    public V4 lerp(V4 v, double k) { return set(x + (v.x - x) * k, y + (v.y - y) * k, z + (v.z - z) * k, w + (v.w - w) * k); }
    public V4 applyMatrix4(M4 m) { double[] e = m.e; return set(e[0] * x + e[4] * y + e[8] * z + e[12] * w, e[1] * x + e[5] * y + e[9] * z + e[13] * w, e[2] * x + e[6] * y + e[10] * z + e[14] * w, e[3] * x + e[7] * y + e[11] * z + e[15] * w); }
    public Arr toArray() { return Arr.nums(x, y, z, w); }
}
