package com.starkinhon.poderes.teatro;

/** Matrix3, por colunas. */
public final class M3 {
    public final double[] e = {1, 0, 0, 0, 1, 0, 0, 0, 1};
    public M3 setFromMatrix4(M4 m) { for (int c = 0; c < 3; c++) for (int l = 0; l < 3; l++) e[c * 3 + l] = m.e[c * 4 + l]; return this; }
    public M3 getNormalMatrix(M4 m) {
        setFromMatrix4(m);
        double a = e[0], b = e[1], c = e[2], d = e[3], f = e[4], g = e[5], h = e[6], i = e[7], j = e[8];
        double A = j * f - g * i, B = g * h - j * d, C = i * d - f * h, q = a * A + b * B + c * C;
        q = q == 0 ? 0 : 1 / q;
        // inversa transposta
        e[0] = A * q; e[3] = (c * i - j * b) * q; e[6] = (g * b - c * f) * q;
        e[1] = B * q; e[4] = (j * a - c * h) * q; e[7] = (c * d - g * a) * q;
        e[2] = C * q; e[5] = (b * h - i * a) * q; e[8] = (f * a - b * d) * q;
        return this;
    }
}
