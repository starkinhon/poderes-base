package com.starkinhon.poderes.client.fx.palco;

// Dice with a seed: the same seed gives the same throws here and in the preview page (motor.js, sorte).
public final class Sorte {
    private int s;

    public Sorte(int semente) {
        s = semente;
    }

    public double d() {
        s += 0x6D2B79F5;
        int t = (s ^ s >>> 15) * (1 | s);
        t = t + (t ^ t >>> 7) * (61 | t) ^ t;
        return ((t ^ t >>> 14) & 0xFFFFFFFFL) / 4294967296.0;
    }

    // From 0 to 1.
    public float f() {
        return (float) d();
    }

    public float entre(float a, float b) {
        return a + (b - a) * f();
    }
}
