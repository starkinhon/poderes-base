package com.starkinhon.poderes.teatro;

/** Matrix4, por colunas. */
public final class M4 {
    public final double[] e = {1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1};
    public Object elements() { return Arr.nums(e); }
    public M4 identity() { return set(1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1); }
    /** Linha por linha, como no three. */
    public M4 set(double a, double b, double c, double d, double f, double g, double h, double i, double j, double k, double l, double m, double n, double o, double p, double q) {
        e[0] = a; e[4] = b; e[8] = c; e[12] = d; e[1] = f; e[5] = g; e[9] = h; e[13] = i; e[2] = j; e[6] = k; e[10] = l; e[14] = m; e[3] = n; e[7] = o; e[11] = p; e[15] = q;
        return this;
    }
    public M4 copy(M4 m) { System.arraycopy(m.e, 0, e, 0, 16); return this; }
    public M4 clone() { return new M4().copy(this); }
    public M4 makeBasis(V3 x, V3 y, V3 z) { return set(x.x, y.x, z.x, 0, x.y, y.y, z.y, 0, x.z, y.z, z.z, 0, 0, 0, 0, 1); }
    public M4 makeTranslation(double x, double y, double z) { return set(1, 0, 0, x, 0, 1, 0, y, 0, 0, 1, z, 0, 0, 0, 1); }
    public M4 makeScale(double x, double y, double z) { return set(x, 0, 0, 0, 0, y, 0, 0, 0, 0, z, 0, 0, 0, 0, 1); }
    public M4 makeRotationX(double t) { double c = Js.cos(t), s = Js.sin(t); return set(1, 0, 0, 0, 0, c, -s, 0, 0, s, c, 0, 0, 0, 0, 1); }
    public M4 makeRotationY(double t) { double c = Js.cos(t), s = Js.sin(t); return set(c, 0, s, 0, 0, 1, 0, 0, -s, 0, c, 0, 0, 0, 0, 1); }
    public M4 makeRotationZ(double t) { double c = Js.cos(t), s = Js.sin(t); return set(c, -s, 0, 0, s, c, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1); }
    public M4 makeRotationFromQuaternion(Q q) { return compose(new V3(), q, new V3(1, 1, 1)); }
    public M4 makeRotationFromEuler(E r) { return makeRotationFromQuaternion(new Q().setFromEuler(r)); }
    public M4 setPosition(V3 v) { e[12] = v.x; e[13] = v.y; e[14] = v.z; return this; }
    public M4 setPosition(double x, double y, double z) { e[12] = x; e[13] = y; e[14] = z; return this; }
    public M4 compose(V3 p, Q q, V3 s) {
        double x2 = q.x + q.x, y2 = q.y + q.y, z2 = q.z + q.z, xx = q.x * x2, xy = q.x * y2, xz = q.x * z2, yy = q.y * y2, yz = q.y * z2, zz = q.z * z2, wx = q.w * x2, wy = q.w * y2, wz = q.w * z2;
        e[0] = (1 - (yy + zz)) * s.x; e[1] = (xy + wz) * s.x; e[2] = (xz - wy) * s.x; e[3] = 0;
        e[4] = (xy - wz) * s.y; e[5] = (1 - (xx + zz)) * s.y; e[6] = (yz + wx) * s.y; e[7] = 0;
        e[8] = (xz + wy) * s.z; e[9] = (yz - wx) * s.z; e[10] = (1 - (xx + yy)) * s.z; e[11] = 0;
        e[12] = p.x; e[13] = p.y; e[14] = p.z; e[15] = 1;
        return this;
    }
    public M4 decompose(V3 p, Q q, V3 s) {
        s.setFromMatrixScale(this);
        if (determinant() < 0) s.x = -s.x;
        p.setFromMatrixPosition(this);
        M4 m = clone();
        for (int i = 0; i < 3; i++) { m.e[i] /= s.x; m.e[4 + i] /= s.y; m.e[8 + i] /= s.z; }
        q.setFromRotationMatrix(m);
        return this;
    }
    public M4 multiply(M4 b) { return multiplyMatrices(this, b); }
    public M4 premultiply(M4 a) { return multiplyMatrices(a, this); }
    public M4 multiplyMatrices(M4 A, M4 B) {
        double[] a = A.e, b = B.e, r = A == this || B == this ? new double[16] : e;
        for (int c = 0; c < 16; c += 4) { double x = b[c], y = b[c + 1], z = b[c + 2], w = b[c + 3]; for (int l = 0; l < 4; l++) r[c + l] = a[l] * x + a[4 + l] * y + a[8 + l] * z + a[12 + l] * w; }
        if (r != e) System.arraycopy(r, 0, e, 0, 16);
        return this;
    }
    public double determinant() { double[] i = new double[16]; return inv(e, i); }
    public M4 invert() { double[] r = new double[16]; double d = inv(e, r); if (d == 0) java.util.Arrays.fill(e, 0); else for (int i = 0; i < 16; i++) e[i] = r[i] / d; return this; }
    private static double inv(double[] m, double[] o) {
        o[0] = m[5] * m[10] * m[15] - m[5] * m[11] * m[14] - m[9] * m[6] * m[15] + m[9] * m[7] * m[14] + m[13] * m[6] * m[11] - m[13] * m[7] * m[10];
        o[4] = -m[4] * m[10] * m[15] + m[4] * m[11] * m[14] + m[8] * m[6] * m[15] - m[8] * m[7] * m[14] - m[12] * m[6] * m[11] + m[12] * m[7] * m[10];
        o[8] = m[4] * m[9] * m[15] - m[4] * m[11] * m[13] - m[8] * m[5] * m[15] + m[8] * m[7] * m[13] + m[12] * m[5] * m[11] - m[12] * m[7] * m[9];
        o[12] = -m[4] * m[9] * m[14] + m[4] * m[10] * m[13] + m[8] * m[5] * m[14] - m[8] * m[6] * m[13] - m[12] * m[5] * m[10] + m[12] * m[6] * m[9];
        o[1] = -m[1] * m[10] * m[15] + m[1] * m[11] * m[14] + m[9] * m[2] * m[15] - m[9] * m[3] * m[14] - m[13] * m[2] * m[11] + m[13] * m[3] * m[10];
        o[5] = m[0] * m[10] * m[15] - m[0] * m[11] * m[14] - m[8] * m[2] * m[15] + m[8] * m[3] * m[14] + m[12] * m[2] * m[11] - m[12] * m[3] * m[10];
        o[9] = -m[0] * m[9] * m[15] + m[0] * m[11] * m[13] + m[8] * m[1] * m[15] - m[8] * m[3] * m[13] - m[12] * m[1] * m[11] + m[12] * m[3] * m[9];
        o[13] = m[0] * m[9] * m[14] - m[0] * m[10] * m[13] - m[8] * m[1] * m[14] + m[8] * m[2] * m[13] + m[12] * m[1] * m[10] - m[12] * m[2] * m[9];
        o[2] = m[1] * m[6] * m[15] - m[1] * m[7] * m[14] - m[5] * m[2] * m[15] + m[5] * m[3] * m[14] + m[13] * m[2] * m[7] - m[13] * m[3] * m[6];
        o[6] = -m[0] * m[6] * m[15] + m[0] * m[7] * m[14] + m[4] * m[2] * m[15] - m[4] * m[3] * m[14] - m[12] * m[2] * m[7] + m[12] * m[3] * m[6];
        o[10] = m[0] * m[5] * m[15] - m[0] * m[7] * m[13] - m[4] * m[1] * m[15] + m[4] * m[3] * m[13] + m[12] * m[1] * m[7] - m[12] * m[3] * m[5];
        o[14] = -m[0] * m[5] * m[14] + m[0] * m[6] * m[13] + m[4] * m[1] * m[14] - m[4] * m[2] * m[13] - m[12] * m[1] * m[6] + m[12] * m[2] * m[5];
        o[3] = -m[1] * m[6] * m[11] + m[1] * m[7] * m[10] + m[5] * m[2] * m[11] - m[5] * m[3] * m[10] - m[9] * m[2] * m[7] + m[9] * m[3] * m[6];
        o[7] = m[0] * m[6] * m[11] - m[0] * m[7] * m[10] - m[4] * m[2] * m[11] + m[4] * m[3] * m[10] + m[8] * m[2] * m[7] - m[8] * m[3] * m[6];
        o[11] = -m[0] * m[5] * m[11] + m[0] * m[7] * m[9] + m[4] * m[1] * m[11] - m[4] * m[3] * m[9] - m[8] * m[1] * m[7] + m[8] * m[3] * m[5];
        o[15] = m[0] * m[5] * m[10] - m[0] * m[6] * m[9] - m[4] * m[1] * m[10] + m[4] * m[2] * m[9] + m[8] * m[1] * m[6] - m[8] * m[2] * m[5];
        return m[0] * o[0] + m[1] * o[4] + m[2] * o[8] + m[3] * o[12];
    }
    public M4 lookAt(V3 olho, V3 alvo, V3 cima) {
        V3 z = olho.clone().sub(alvo);
        if (z.lengthSq() == 0) z.z = 1;
        z.normalize();
        V3 x = new V3().crossVectors(cima, z);
        if (x.lengthSq() == 0) { if (Math.abs(cima.z) == 1) z.x += .0001; else z.z += .0001; z.normalize(); x.crossVectors(cima, z); }
        x.normalize();
        V3 y = new V3().crossVectors(z, x);
        e[0] = x.x; e[4] = y.x; e[8] = z.x; e[1] = x.y; e[5] = y.y; e[9] = z.y; e[2] = x.z; e[6] = y.z; e[10] = z.z;
        return this;
    }
    public M4 makePerspective(double l, double r, double t, double b, double n, double f) {
        return set(2 * n / (r - l), 0, (r + l) / (r - l), 0, 0, 2 * n / (t - b), (t + b) / (t - b), 0, 0, 0, -(f + n) / (f - n), -2 * f * n / (f - n), 0, 0, -1, 0);
    }
}
