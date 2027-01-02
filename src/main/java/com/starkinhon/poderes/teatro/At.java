package com.starkinhon.poderes.teatro;

/** BufferAttribute: um dado por vértice (ou por cópia, quando porCopia). versao sobe a cada needsUpdate, e é por ela que a placa de vídeo sabe o que reenviar. */
public final class At extends Base {
    public final Num array;
    public final double itemSize, count;
    public final boolean normalized, porCopia;
    public double usage = Tc.StaticDrawUsage;
    public boolean needsUpdate;
    /** Só este pedaço mudou (count -1 = tudo). */
    public final Jo updateRange = new Jo().com("offset", 0.).com("count", -1.);

    public At(Object a, double itens, boolean norm, boolean porCopia) { array = a instanceof Num m ? m : new Num.F32(a); itemSize = itens; count = array.length / itens; normalized = norm; this.porCopia = porCopia; }
    public static At de(Object a, double n) { return new At(a, n, false, false); }
    public static At de(Object a, double n, boolean norm) { return new At(a, n, norm, false); }
    public static At f32(Object a, double n) { return new At(new Num.F32(a), n, false, false); }
    public static At copia(Object a, double n) { return new At(a, n, false, true); }
    public static At copia(Object a, double n, boolean norm) { return new At(a, n, norm, true); }

    private int k(double i, int c) { return (int) i * (int) itemSize + c; }
    public double getX(double i) { return le(k(i, 0)); }
    public double getY(double i) { return le(k(i, 1)); }
    public double getZ(double i) { return le(k(i, 2)); }
    public double getW(double i) { return le(k(i, 3)); }
    private double le(int i) { double x = array.get(i); return !normalized ? x : array instanceof Num.U8 ? x / 255 : array instanceof Num.I8 ? Math.max(x / 127, -1) : array instanceof Num.U16 ? x / 65535 : x; }
    public At setX(double i, double x) { array.put(k(i, 0), x); return this; }
    public At setY(double i, double x) { array.put(k(i, 1), x); return this; }
    public At setZ(double i, double x) { array.put(k(i, 2), x); return this; }
    public At setW(double i, double x) { array.put(k(i, 3), x); return this; }
    public At setXY(double i, double x, double y) { int q = k(i, 0); array.put(q, x); array.put(q + 1, y); return this; }
    public At setXYZ(double i, double x, double y, double z) { int q = k(i, 0); array.put(q, x); array.put(q + 1, y); array.put(q + 2, z); return this; }
    public At setXYZW(double i, double x, double y, double z, double w) { int q = k(i, 0); array.put(q, x); array.put(q + 1, y); array.put(q + 2, z); array.put(q + 3, w); return this; }
    public At setUsage(double u) { usage = u; return this; }
    public At clone() { return new At(array.slice(), itemSize, normalized, porCopia); }
}
