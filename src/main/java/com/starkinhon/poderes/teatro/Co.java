package com.starkinhon.poderes.teatro;

/** Color: os três números passam como estão; número inteiro (0xRRGGBB) vira linear, como no three. */
public final class Co {
    public double r = 1, g = 1, b = 1;
    public Co() {}
    public Co(double r, double g, double b) { this.r = r; this.g = g; this.b = b; }
    public Co(Object o) { set(o); }
    public Co set(Object o) { if (o instanceof Co c) return copy(c); int h = o instanceof String t && t.startsWith("#") ? Integer.parseInt(t.length() == 4 ? "" + t.charAt(1) + t.charAt(1) + t.charAt(2) + t.charAt(2) + t.charAt(3) + t.charAt(3) : t.substring(1), 16) : (int) Js.n(o); return setRGB(lin((h >> 16 & 255) / 255.), lin((h >> 8 & 255) / 255.), lin((h & 255) / 255.)); }
    public Co set(double r, double g, double b) { return setRGB(r, g, b); }
    private static double lin(double c) { return c < .04045 ? c * .0773993808 : Js.pow(c * .9478672986 + .0521327014, 2.4); }
    public Co setRGB(double r, double g, double b) { this.r = r; this.g = g; this.b = b; return this; }
    public Co setScalar(double k) { return setRGB(k, k, k); }
    public Co copy(Object o) { if (o instanceof V3 v) return setRGB(v.x, v.y, v.z); Co c = (Co) o; return setRGB(c.r, c.g, c.b); }
    public Co clone() { return new Co(r, g, b); }
    public Co lerp(Co c, double k) { return setRGB(r + (c.r - r) * k, g + (c.g - g) * k, b + (c.b - b) * k); }
    public Co lerpColors(Co a, Co c, double k) { return setRGB(a.r + (c.r - a.r) * k, a.g + (c.g - a.g) * k, a.b + (c.b - a.b) * k); }
    public Co multiplyScalar(double k) { return setRGB(r * k, g * k, b * k); }
    public Co multiply(Co c) { return setRGB(r * c.r, g * c.g, b * c.b); }
    public Co add(Co c) { return setRGB(r + c.r, g + c.g, b + c.b); }
    public Arr toArray() { return Arr.nums(r, g, b); }
}
