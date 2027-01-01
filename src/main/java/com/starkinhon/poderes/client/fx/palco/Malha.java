package com.starkinhon.poderes.client.fx.palco;

import java.nio.FloatBuffer;
import java.nio.IntBuffer;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL31;
import org.lwjgl.opengl.GL33;
import org.lwjgl.system.MemoryUtil;

import com.mojang.blaze3d.platform.GlStateManager;

// A shape on the card. In the shader: position, normal and uv per point, and iA, iB, iC (four numbers each) per copy.
// Whoever makes one frees it (Ato.livra): the card's memory is not collected by Java.
public final class Malha {
    static final String[] ATRIBUTOS = {"position", "normal", "uv", "iA", "iB", "iC"};
    private static final int COPIA = 3;

    private final int[] faces;
    private final float[][] dados = new float[ATRIBUTOS.length][];
    private final boolean[] mudou = new boolean[ATRIBUTOS.length];
    private final int[] buffers = new int[ATRIBUTOS.length];
    private int vao;
    private int indices;
    private int copias;

    public Malha(float[] pontos, float[] normais, float[] uv, int[] faces) {
        this.faces = faces;
        poe(0, pontos);
        poe(1, normais);
        poe(2, uv);
    }

    private void poe(int qual, float[] dado) {
        dados[qual] = dado;
        mudou[qual] = dado != null;
    }

    // Draws many copies, each with its own numbers. a, b, c: four per copy (b and c may be null). Call it again with
    // other arrays only when they change: what moves by time is better worked out in the .vsh.
    public Malha copias(float[] a, float[] b, float[] c) {
        copias = a.length / 4;
        poe(COPIA, a);
        poe(COPIA + 1, b);
        poe(COPIA + 2, c);
        return this;
    }

    void desenha() {
        if (vao == 0) {
            vao = GlStateManager._glGenVertexArrays();
            GlStateManager._glBindVertexArray(vao);
            indices = GlStateManager._glGenBuffers();
            GlStateManager._glBindBuffer(GL15.GL_ELEMENT_ARRAY_BUFFER, indices);
            IntBuffer b = MemoryUtil.memAllocInt(faces.length);
            b.put(faces).flip();
            GL15.glBufferData(GL15.GL_ELEMENT_ARRAY_BUFFER, b, GL15.GL_STATIC_DRAW);
            MemoryUtil.memFree(b);
        } else {
            GlStateManager._glBindVertexArray(vao);
        }
        for (int i = 0; i < dados.length; i++) {
            if (mudou[i]) {
                manda(i);
            }
        }
        if (copias > 0) {
            GL31.glDrawElementsInstanced(GL11.GL_TRIANGLES, faces.length, GL11.GL_UNSIGNED_INT, 0L, copias);
        } else {
            GL11.glDrawElements(GL11.GL_TRIANGLES, faces.length, GL11.GL_UNSIGNED_INT, 0L);
        }
    }

    private void manda(int i) {
        boolean novo = buffers[i] == 0;
        if (novo) {
            buffers[i] = GlStateManager._glGenBuffers();
        }
        GlStateManager._glBindBuffer(GL15.GL_ARRAY_BUFFER, buffers[i]);
        FloatBuffer b = MemoryUtil.memAllocFloat(dados[i].length);
        b.put(dados[i]).flip();
        GL15.glBufferData(GL15.GL_ARRAY_BUFFER, b, i >= COPIA ? GL15.GL_DYNAMIC_DRAW : GL15.GL_STATIC_DRAW);
        MemoryUtil.memFree(b);
        mudou[i] = false;
        if (novo) {
            GL20.glEnableVertexAttribArray(i);
            GL20.glVertexAttribPointer(i, i >= COPIA ? 4 : i == 2 ? 2 : 3, GL11.GL_FLOAT, false, 0, 0L);
            if (i >= COPIA) {
                GL33.glVertexAttribDivisor(i, 1);
            }
        }
    }

    public void livra() {
        if (vao == 0) {
            return;
        }
        for (int i = 0; i < buffers.length; i++) {
            if (buffers[i] != 0) {
                GlStateManager._glDeleteBuffers(buffers[i]);
                buffers[i] = 0;
                mudou[i] = dados[i] != null;
            }
        }
        GlStateManager._glDeleteBuffers(indices);
        GlStateManager._glDeleteVertexArrays(vao);
        vao = 0;
    }

    // ---------- ready shapes, all of radius 1 (the same ones as in the preview page, motor.js) ----------

    // A square standing up, from -1 to 1.
    public static Malha quadro() {
        return new Malha(new float[] {-1, -1, 0, 1, -1, 0, 1, 1, 0, -1, 1, 0}, new float[] {0, 0, 1, 0, 0, 1, 0, 0, 1, 0, 0, 1},
                new float[] {0, 0, 1, 0, 1, 1, 0, 1}, new int[] {0, 1, 2, 0, 2, 3});
    }

    // A square lying on the ground.
    public static Malha chao() {
        return new Malha(new float[] {-1, 0, 1, 1, 0, 1, 1, 0, -1, -1, 0, -1}, new float[] {0, 1, 0, 0, 1, 0, 0, 1, 0, 0, 1, 0},
                new float[] {0, 0, 1, 0, 1, 1, 0, 1}, new int[] {0, 1, 2, 0, 2, 3});
    }

    // uv: round it and from the bottom up.
    public static Malha esfera(int lados, int aneis) {
        return grade(lados, aneis, (u, v, p) -> {
            double a = u * Math.PI * 2, b = (v - 0.5) * Math.PI;
            p[0] = p[3] = (float) (Math.sin(a) * Math.cos(b));
            p[1] = p[4] = (float) Math.sin(b);
            p[2] = p[5] = (float) (Math.cos(a) * Math.cos(b));
        });
    }

    // Open at both ends, along z from 0 to 1. uv: round it and along it.
    public static Malha tubo(int lados, int partes) {
        return grade(lados, partes, (u, v, p) -> {
            double a = u * Math.PI * 2;
            p[0] = p[3] = (float) Math.cos(a);
            p[1] = p[4] = (float) Math.sin(a);
            p[2] = (float) v;
            p[5] = 0;
        });
    }

    // Eight flat faces, sharp: stones, ice, splinters (stretch each copy its own way in the .vsh).
    public static Malha lasca() {
        float[][] v = {{1, 0, 0}, {0, 0, 1}, {-1, 0, 0}, {0, 0, -1}};
        float[] p = new float[72], n = new float[72], uv = new float[48];
        int[] f = new int[24];
        for (int i = 0; i < 8; i++) {
            float[] a = v[i % 4], b = v[(i + 1) % 4], c = {0, i < 4 ? 1 : -1, 0};
            float[][] t = i < 4 ? new float[][] {a, b, c} : new float[][] {b, a, c};
            for (int k = 0; k < 3; k++) {
                for (int j = 0; j < 3; j++) {
                    p[i * 9 + k * 3 + j] = t[k][j];
                    n[i * 9 + k * 3 + j] = (a[j] + b[j] + c[j]) * 0.57735f;
                }
                uv[i * 6 + k * 2] = k == 1 ? 1 : 0;
                uv[i * 6 + k * 2 + 1] = k == 2 ? 1 : 0;
                f[i * 3 + k] = i * 3 + k;
            }
        }
        return new Malha(p, n, uv, f);
    }

    @FunctionalInterface
    public interface Ponto {
        // u and v from 0 to 1; p: x, y, z and the normal's x, y, z.
        void em(float u, float v, float[] p);
    }

    // Any surface that can be said as a grid: a slash, a wave, a ribbon.
    public static Malha grade(int nu, int nv, Ponto forma) {
        int n = (nu + 1) * (nv + 1);
        float[] p = new float[n * 3], nr = new float[n * 3], uv = new float[n * 2], um = new float[6];
        int[] f = new int[nu * nv * 6];
        int q = 0;
        for (int j = 0; j <= nv; j++) {
            for (int i = 0; i <= nu; i++) {
                int o = j * (nu + 1) + i;
                uv[o * 2] = i / (float) nu;
                uv[o * 2 + 1] = j / (float) nv;
                forma.em(uv[o * 2], uv[o * 2 + 1], um);
                System.arraycopy(um, 0, p, o * 3, 3);
                System.arraycopy(um, 3, nr, o * 3, 3);
                if (i < nu && j < nv) {
                    for (int k : new int[] {o, o + 1, o + nu + 1, o + 1, o + nu + 2, o + nu + 1}) {
                        f[q++] = k;
                    }
                }
            }
        }
        return new Malha(p, nr, uv, f);
    }
}
