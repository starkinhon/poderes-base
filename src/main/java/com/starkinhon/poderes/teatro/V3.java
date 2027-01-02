package com.starkinhon.poderes.teatro;

/** Vector3. */
public final class V3 {
    public double x, y, z;
    public V3() {}
    public V3(double x, double y, double z) { this.x = x; this.y = y; this.z = z; }
    public V3(double x, double y) { this(x, y, 0); }
    public V3(double x) { this(x, 0, 0); }
    public V3 set(double x, double y, double z) { this.x = x; this.y = y; this.z = z; return this; }
    public V3 setScalar(double k) { return set(k, k, k); }
    public V3 setX(double v) { x = v; return this; }
    public V3 setY(double v) { y = v; return this; }
    public V3 setZ(double v) { z = v; return this; }
    public double getComponent(double i) { return i == 0 ? x : i == 1 ? y : z; }
    public V3 setComponent(double i, double v) { if (i == 0) x = v; else if (i == 1) y = v; else z = v; return this; }
    public V3 copy(Object o) { if (o instanceof Co c) return set(c.r, c.g, c.b); V3 v = (V3) o; x = v.x; y = v.y; z = v.z; return this; }
    public V3 clone() { return new V3(x, y, z); }
    public V3 add(V3 v) { x += v.x; y += v.y; z += v.z; return this; }
    public V3 addScalar(double k) { x += k; y += k; z += k; return this; }
    public V3 addVectors(V3 a, V3 b) { return set(a.x + b.x, a.y + b.y, a.z + b.z); }
    public V3 addScaledVector(V3 v, double k) { x += v.x * k; y += v.y * k; z += v.z * k; return this; }
    public V3 sub(V3 v) { x -= v.x; y -= v.y; z -= v.z; return this; }
    public V3 subVectors(V3 a, V3 b) { return set(a.x - b.x, a.y - b.y, a.z - b.z); }
    public V3 multiply(V3 v) { x *= v.x; y *= v.y; z *= v.z; return this; }
    public V3 divide(V3 v) { x /= v.x; y /= v.y; z /= v.z; return this; }
    public V3 multiplyScalar(double k) { x *= k; y *= k; z *= k; return this; }
    public V3 divideScalar(double k) { return multiplyScalar(1 / k); }
    public V3 negate() { x = -x; y = -y; z = -z; return this; }
    public V3 min(V3 v) { return set(Math.min(x, v.x), Math.min(y, v.y), Math.min(z, v.z)); }
    public V3 max(V3 v) { return set(Math.max(x, v.x), Math.max(y, v.y), Math.max(z, v.z)); }
    public double dot(V3 v) { return x * v.x + y * v.y + z * v.z; }
    public double lengthSq() { return x * x + y * y + z * z; }
    public double length() { return Math.sqrt(x * x + y * y + z * z); }
    public V3 normalize() { double l = length(); return divideScalar(l == 0 || l != l ? 1 : l); }
    public V3 setLength(double l) { return normalize().multiplyScalar(l); }
    public V3 lerp(V3 v, double k) { x += (v.x - x) * k; y += (v.y - y) * k; z += (v.z - z) * k; return this; }
    public V3 lerpVectors(V3 a, V3 b, double k) { return set(a.x + (b.x - a.x) * k, a.y + (b.y - a.y) * k, a.z + (b.z - a.z) * k); }
    public V3 cross(V3 v) { return crossVectors(this, v); }
    public V3 crossVectors(V3 a, V3 b) { return set(a.y * b.z - a.z * b.y, a.z * b.x - a.x * b.z, a.x * b.y - a.y * b.x); }
    public double distanceTo(V3 v) { return Math.sqrt(distanceToSquared(v)); }
    public double distanceToSquared(V3 v) { double a = x - v.x, b = y - v.y, c = z - v.z; return a * a + b * b + c * c; }
    public double angleTo(V3 v) { double d = Math.sqrt(lengthSq() * v.lengthSq()); return d == 0 ? Math.PI / 2 : Js.acos(Math.max(-1, Math.min(1, dot(v) / d))); }
    public V3 applyQuaternion(Q q) {
        double tx = 2 * (q.y * z - q.z * y), ty = 2 * (q.z * x - q.x * z), tz = 2 * (q.x * y - q.y * x);
        return set(x + q.w * tx + q.y * tz - q.z * ty, y + q.w * ty + q.z * tx - q.x * tz, z + q.w * tz + q.x * ty - q.y * tx);
    }
    public V3 applyEuler(E e) { return applyQuaternion(new Q().setFromEuler(e)); }
    public V3 applyAxisAngle(V3 e, double a) { return applyQuaternion(new Q().setFromAxisAngle(e, a)); }
    public V3 applyMatrix3(M3 m) { double[] e = m.e; return set(e[0] * x + e[3] * y + e[6] * z, e[1] * x + e[4] * y + e[7] * z, e[2] * x + e[5] * y + e[8] * z); }
    public V3 applyMatrix4(M4 m) {
        double[] e = m.e;
        double w = 1 / (e[3] * x + e[7] * y + e[11] * z + e[15]);
        return set((e[0] * x + e[4] * y + e[8] * z + e[12]) * w, (e[1] * x + e[5] * y + e[9] * z + e[13]) * w, (e[2] * x + e[6] * y + e[10] * z + e[14]) * w);
    }
    public V3 transformDirection(M4 m) { double[] e = m.e; return set(e[0] * x + e[4] * y + e[8] * z, e[1] * x + e[5] * y + e[9] * z, e[2] * x + e[6] * y + e[10] * z).normalize(); }
    public V3 project(Cam c) { return applyMatrix4(c.matrixWorldInverse).applyMatrix4(c.projectionMatrix); }
    public V3 setFromMatrixPosition(M4 m) { return set(m.e[12], m.e[13], m.e[14]); }
    public V3 setFromMatrixColumn(M4 m, double c) { int i = (int) c * 4; return set(m.e[i], m.e[i + 1], m.e[i + 2]); }
    public V3 setFromMatrixScale(M4 m) { double[] e = m.e; return set(Math.sqrt(e[0] * e[0] + e[1] * e[1] + e[2] * e[2]), Math.sqrt(e[4] * e[4] + e[5] * e[5] + e[6] * e[6]), Math.sqrt(e[8] * e[8] + e[9] * e[9] + e[10] * e[10])); }
    public V3 fromBufferAttribute(At a, double i) { return set(a.getX(i), a.getY(i), a.getZ(i)); }
    public V3 fromArray(Object a) { return set(Js.getD(a, 0), Js.getD(a, 1), Js.getD(a, 2)); }
    public Arr toArray() { return Arr.nums(x, y, z); }
    public boolean equals(V3 v) { return x == v.x && y == v.y && z == v.z; }
    @Override public String toString() { return "(" + x + ", " + y + ", " + z + ")"; }
}
