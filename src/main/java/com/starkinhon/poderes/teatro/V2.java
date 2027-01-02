package com.starkinhon.poderes.teatro;

/** Vector2. */
public final class V2 {
    public double x, y;
    public V2() {}
    public V2(double x, double y) { this.x = x; this.y = y; }
    public V2 set(double x, double y) { this.x = x; this.y = y; return this; }
    public V2 copy(Object o) { V2 v = (V2) o; x = v.x; y = v.y; return this; }
    public V2 clone() { return new V2(x, y); }
    public V2 add(V2 v) { x += v.x; y += v.y; return this; }
    public V2 sub(V2 v) { x -= v.x; y -= v.y; return this; }
    public V2 multiplyScalar(double k) { x *= k; y *= k; return this; }
    public double length() { return Math.sqrt(x * x + y * y); }
    public V2 normalize() { double l = length(); return l > 0 ? multiplyScalar(1 / l) : this; }
    public double dot(V2 v) { return x * v.x + y * v.y; }
}
