package com.starkinhon.poderes.teatro;

/** Mesh. */
public class Mesh extends O3 {
    public Geo geometry;
    public Mat material;
    public boolean isMesh = true;
    public Mesh(Object g, Object m) { geometry = (Geo) g; material = (Mat) m; }

    /** InstancedMesh. */
    public static final class Varias extends Mesh {
        public double count;
        public final At instanceMatrix;
        public boolean isInstancedMesh = true;
        public Varias(Object g, Object m, double n) {
            super(g, m);
            count = n;
            float[] f = new float[(int) n * 16];
            for (int i = 0; i < n; i++) f[i * 16] = f[i * 16 + 5] = f[i * 16 + 10] = f[i * 16 + 15] = 1;
            instanceMatrix = new At(new Num.F32(f), 16, false, true);
        }
        public Object setMatrixAt(double i, M4 m) { float[] f = ((Num.F32) instanceMatrix.array).a; int k = (int) i * 16; for (int j = 0; j < 16; j++) f[k + j] = (float) m.e[j]; return null; }
        public Object getMatrixAt(double i, M4 m) { float[] f = ((Num.F32) instanceMatrix.array).a; int k = (int) i * 16; for (int j = 0; j < 16; j++) m.e[j] = f[k + j]; return null; }
    }
}
