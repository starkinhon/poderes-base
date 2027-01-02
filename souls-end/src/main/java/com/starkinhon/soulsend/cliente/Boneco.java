package com.starkinhon.soulsend.cliente;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** As caixas da pele em projeção reta, de trás pra frente. Cada canto = x, y, u, v, luz. */
final class Boneco {
    private Boneco() {}

    /** n: 0 perna direita, 1 esquerda, 2 tronco, 3 braço direito, 4 esquerdo, 5 cabeça. */
    private record Parte(int n, double[] c, double[] t, double[] p, int[] uv, int[] fora) {}
    private static List<Parte> partes(boolean fino) {
        double w = fino ? 3 : 4;
        return List.of(new Parte(0, v(-2, 6, 0), v(4, 12, 4), v(-2, 12, 0), new int[]{0, 16}, new int[]{0, 32}), new Parte(1, v(2, 6, 0), v(4, 12, 4), v(2, 12, 0), new int[]{16, 48}, new int[]{0, 48}),
                new Parte(2, v(0, 18, 0), v(8, 12, 4), v(0, 12, 0), new int[]{16, 16}, new int[]{16, 32}),
                new Parte(3, v(-4 - w / 2, 18, 0), v(w, 12, 4), v(-5, 22, 0), new int[]{40, 16}, new int[]{40, 32}), new Parte(4, v(4 + w / 2, 18, 0), v(w, 12, 4), v(5, 22, 0), new int[]{32, 48}, new int[]{48, 48}),
                new Parte(5, v(0, 28, 0), v(8, 8, 8), v(0, 24, 0), new int[]{0, 0}, new int[]{32, 0}));
    }
    private static final List<Parte> GROSSO = partes(false), FINO = partes(true);
    private static final double PIT = Math.toRadians(-5);
    private static final double[] LUZ = {1, .9, .78, .66, .5};

    private static double[] v(double x, double y, double z) { return new double[]{x, y, z}; }
    private static double[] giraX(double[] v, double a) { double c = Math.cos(a), s = Math.sin(a); return v(v[0], v[1] * c + v[2] * s, -v[1] * s + v[2] * c); }
    private static double[] giraY(double[] v, double a) { double c = Math.cos(a), s = Math.sin(a); return v(v[0] * c + v[2] * s, v[1], -v[0] * s + v[2] * c); }
    private static double[] giraZ(double[] v, double a) { double c = Math.cos(a), s = Math.sin(a); return v(v[0] * c - v[1] * s, v[0] * s + v[1] * c, v[2]); }
    private static double[] gira(int n, double[] v, Elencado.Pose p, double resp) {
        if (n == 3 || n == 4) {
            double[] q = n == 3 ? p.bd() : p.be();
            return giraZ(giraY(giraX(v, Math.toRadians(q[0]) + (resp - .5) * .05), Math.toRadians(q[1])), Math.toRadians(q[2]) * (n == 3 ? -1 : 1));
        }
        if (n < 2) {
            double[] q = n == 0 ? p.pd() : p.pe();
            return giraZ(giraX(v, Math.toRadians(q[0])), Math.toRadians(q[1]) * (n == 0 ? -1 : 1));
        }
        return n == 5 ? giraY(v, Math.toRadians(p.c())) : v;
    }
    private static double[] vira(double[] v, double yaw) { return giraX(giraY(v, yaw), PIT); }
    private static double[] mundo(Parte q, double[] v, Elencado.Pose p, double resp, double yaw) {
        double[] r = gira(q.n, v(v[0] - q.p[0], v[1] - q.p[1], v[2] - q.p[2]), p, resp);
        return vira(v(r[0] + q.p[0], r[1] + q.p[1] + (q.n < 2 ? 0 : resp * .35), r[2] + q.p[2]), yaw);
    }

    static float[] faces(boolean fino, double esc, double graus, Elencado.Pose p, double resp) {
        double yaw = Math.toRadians(graus);
        List<Parte> l = new ArrayList<>(fino ? FINO : GROSSO);
        l.sort(Comparator.comparingDouble(q -> mundo(q, q.c, p, resp, yaw)[2] + (q.n == 5 ? 1 : 0)));
        float[] r = new float[6 * 2 * 3 * 20];
        int k = 0;
        for (Parte q : l) for (int fora = 0; fora < 2; fora++) {
            double inf = fora == 0 ? 0 : q.n == 5 ? .5 : .27, w = q.t[0], h = q.t[1], d = q.t[2], W = w / 2 + inf, H = h / 2 + inf, P = d / 2 + inf;
            int[] uv = fora == 0 ? q.uv : q.fora;
            double u = uv[0], b = uv[1];
            double[][] faces = {
                    {-W, H, P, 2 * W, 0, 0, 0, -2 * H, 0, 0, 0, 1, u + d, b + d, w, h}, {-W, H, -P, 0, 0, 2 * P, 0, -2 * H, 0, -1, 0, 0, u, b + d, d, h},
                    {W, H, P, 0, 0, -2 * P, 0, -2 * H, 0, 1, 0, 0, u + d + w, b + d, d, h}, {W, H, -P, -2 * W, 0, 0, 0, -2 * H, 0, 0, 0, -1, u + 2 * d + w, b + d, w, h},
                    {-W, H, -P, 2 * W, 0, 0, 0, 0, 2 * P, 0, 1, 0, u + d, b, w, d}, {-W, -H, -P, 2 * W, 0, 0, 0, 0, 2 * P, 0, -1, 0, u + d + w, b, w, d}};
            for (double[] f : faces) {
                double[] n = vira(gira(q.n, v(f[9], f[10], f[11]), p, resp), yaw);
                if (n[2] <= .01 || k + 20 > r.length) continue;
                double luz = Papel.lim(.62 + n[1] * .34 + n[2] * .3 - n[0] * .12), tom = LUZ[luz > .93 ? 0 : luz > .82 ? 1 : luz > .7 ? 2 : luz > .55 ? 3 : 4];
                double[] a = mundo(q, v(f[0] + q.c[0], f[1] + q.c[1], f[2] + q.c[2]), p, resp, yaw), e = vira(gira(q.n, v(f[3], f[4], f[5]), p, resp), yaw), g = vira(gira(q.n, v(f[6], f[7], f[8]), p, resp), yaw);
                for (int i = 0; i < 4; i++) {
                    // uma folga pequena fecha a emenda entre as faces
                    double s = i == 2 || i == 3 ? 1.004 : -.004, z = i == 1 || i == 2 ? 1.004 : -.004;
                    r[k++] = (float) ((a[0] + e[0] * s + g[0] * z) * esc);
                    r[k++] = (float) (-(a[1] + e[1] * s + g[1] * z) * esc);
                    r[k++] = (float) ((f[12] + f[14] * (i > 1 ? 1 : 0)) / 64);
                    r[k++] = (float) ((f[13] + f[15] * (i == 1 || i == 2 ? 1 : 0)) / 64);
                    r[k++] = (float) tom;
                }
            }
        }
        return java.util.Arrays.copyOf(r, k);
    }
}
