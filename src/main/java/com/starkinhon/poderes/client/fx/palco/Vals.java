package com.starkinhon.poderes.client.fx.palco;

import java.util.HashMap;
import java.util.Map;

import org.joml.Matrix4f;
import org.joml.Vector3f;

// The numbers a shader gets, by the name they have in it.
public final class Vals {
    private final Map<String, float[]> values = new HashMap<>();

    public Vals set(String name, float... v) {
        values.put(name, v);
        return this;
    }

    public Vals set(String name, Vector3f v) {
        return set(name, v.x, v.y, v.z);
    }

    public Vals set(String name, Matrix4f m) {
        return set(name, m.get(new float[16]));
    }

    public float[] get(String name) {
        return values.get(name);
    }
}
