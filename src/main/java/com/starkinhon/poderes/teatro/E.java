package com.starkinhon.poderes.teatro;

/** Euler. */
public final class E {
    public double x, y, z;
    public String order = "XYZ";
    public E() {}
    public E(double x, double y, double z) { set(x, y, z); }
    public E(double x, double y, double z, Object o) { set(x, y, z, o); }
    public E set(double x, double y, double z) { this.x = x; this.y = y; this.z = z; return this; }
    public E set(double x, double y, double z, Object o) { if (o != null) order = (String) o; return set(x, y, z); }
    public E copy(E e) { order = e.order; return set(e.x, e.y, e.z); }
    public E clone() { return new E(x, y, z, order); }
    public E setFromQuaternion(Q q) { return setFromRotationMatrix(new M4().makeRotationFromQuaternion(q)); }
    public E setFromQuaternion(Q q, Object o) { if (o != null) order = (String) o; return setFromQuaternion(q); }
    public E setFromRotationMatrix(M4 m, Object o) { if (o != null) order = (String) o; return setFromRotationMatrix(m); }
    public E setFromRotationMatrix(M4 m) {
        double[] e = m.e;
        double a = e[0], b = e[4], c = e[8], d = e[1], f = e[5], g = e[9], h = e[2], i = e[6], j = e[10];
        switch (order) {
            case "XYZ" -> { y = as(c); if (Math.abs(c) < .9999999) { x = Js.atan2(-g, j); z = Js.atan2(-b, a); } else { x = Js.atan2(i, f); z = 0; } }
            case "YXZ" -> { x = as(-g); if (Math.abs(g) < .9999999) { y = Js.atan2(c, j); z = Js.atan2(d, f); } else { y = Js.atan2(-h, a); z = 0; } }
            case "ZYX" -> { y = as(-h); if (Math.abs(h) < .9999999) { x = Js.atan2(i, j); z = Js.atan2(d, a); } else { x = 0; z = Js.atan2(-b, f); } }
            case "ZXY" -> { x = as(i); if (Math.abs(i) < .9999999) { y = Js.atan2(-h, j); z = Js.atan2(-b, f); } else { y = 0; z = Js.atan2(d, a); } }
            case "YZX" -> { z = as(d); if (Math.abs(d) < .9999999) { x = Js.atan2(-g, f); y = Js.atan2(-h, a); } else { x = 0; y = Js.atan2(c, j); } }
            default -> { z = as(-b); if (Math.abs(b) < .9999999) { x = Js.atan2(i, f); y = Js.atan2(c, a); } else { x = Js.atan2(-g, j); y = 0; } }
        }
        return this;
    }
    private static double as(double v) { return Js.asin(Math.max(-1, Math.min(1, v))); }
}
