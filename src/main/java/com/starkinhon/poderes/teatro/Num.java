package com.starkinhon.poderes.teatro;

/** Listas de número cru (Float32Array e companhia), com a conversão de cada tipo. */
public abstract class Num {
    public final int length;
    Num(int n) { length = n; }
    public abstract double get(double i);
    public abstract double put(double i, double x);
    public abstract Num slice();
    abstract Num nova(int n);

    public Object set(Object o, double em) {
        int k = (int) em;
        if (o instanceof Num b) for (int i = 0; i < b.length; i++) put(k + i, b.get(i));
        else { Arr b = (Arr) o; for (int i = 0; i < b.n; i++) put(k + i, Js.n(b.a[i])); }
        return null;
    }
    public Object set(Object o) { return set(o, 0); }
    public Num fill(double x, double de, double ate) { for (int i = (int) de, f = (int) Math.min(ate, length); i < f; i++) put(i, x); return this; }
    public Num fill(double x) { for (int i = 0; i < length; i++) put(i, x); return this; }
    public Num slice(double a, double b) { int i = (int) a, n = (int) Math.min(b, length) - i; Num r = nova(n); for (int k = 0; k < n; k++) r.put(k, get(i + k)); return r; }
    public Arr lista() { Object[] r = new Object[length]; for (int i = 0; i < length; i++) r[i] = get(i); return new Arr(r); }
    public Num map(Object f) { Fn g = (Fn) f; Num r = nova(length); for (int i = 0; i < length; i++) r.put(i, Js.n(g.c(null, get(i), (double) i, this))); return r; }
    public Object forEach(Object f) { return lista().forEach(f); }
    public Object reduce(Object f, Object x) { return lista().reduce(f, x); }

    private static int tam(Object o) { return o instanceof Double d ? (int) (double) d : o instanceof Num b ? b.length : o instanceof Arr a ? a.n : 0; }
    private static <N extends Num> N enche(N n, Object o) { if (o != null && !(o instanceof Double)) n.set(o, 0); return n; }

    public static final class F32 extends Num {
        public final float[] a;
        public F32(float[] a) { super(a.length); this.a = a; }
        public F32(Object o) { this(new float[tam(o)]); enche(this, o); }
        public double get(double i) { return a[(int) i]; }
        public double put(double i, double x) { int k = (int) i; if (k >= 0 && k < a.length) a[k] = (float) x; return x; }
        public F32 slice() { return new F32(a.clone()); }
        F32 nova(int n) { return new F32(new float[n]); }
        @Override public F32 fill(double x) { java.util.Arrays.fill(a, (float) x); return this; }
    }
    public static final class U8 extends Num {
        public final byte[] a;
        public U8(byte[] a) { super(a.length); this.a = a; }
        public U8(Object o) { this(new byte[tam(o)]); enche(this, o); }
        public double get(double i) { return a[(int) i] & 255; }
        public double put(double i, double x) { int k = (int) i; if (k >= 0 && k < a.length) a[k] = (byte) Js.i32(x); return x; }
        public U8 slice() { return new U8(a.clone()); }
        U8 nova(int n) { return new U8(new byte[n]); }
        public static U8 from(Object o, Object f) { return new U8(f == null ? o : Js.lista(o).map(f)); }
        public static U8 from(Object o) { return new U8(o); }
    }
    public static final class I8 extends Num {
        public final byte[] a;
        public I8(Object o) { super(tam(o)); a = new byte[length]; enche(this, o); }
        public double get(double i) { return a[(int) i]; }
        public double put(double i, double x) { a[(int) i] = (byte) Js.i32(x); return x; }
        public I8 slice() { return new I8(this); }
        I8 nova(int n) { return new I8((Object) (double) n); }
    }
    public static final class I16 extends Num {
        public final short[] a;
        public I16(Object o) { super(tam(o)); a = new short[length]; enche(this, o); }
        public I16(short[] a) { super(a.length); this.a = a; }
        public double get(double i) { return a[(int) i]; }
        public double put(double i, double x) { a[(int) i] = (short) Js.i32(x); return x; }
        public I16 slice() { return new I16(a.clone()); }
        I16 nova(int n) { return new I16(new short[n]); }
    }
    public static final class U16 extends Num {
        public final short[] a;
        public U16(Object o) { super(tam(o)); a = new short[length]; enche(this, o); }
        public double get(double i) { return a[(int) i] & 65535; }
        public double put(double i, double x) { a[(int) i] = (short) Js.i32(x); return x; }
        public U16 slice() { return new U16(this); }
        U16 nova(int n) { return new U16((Object) (double) n); }
    }
    public static final class U32 extends Num {
        public final int[] a;
        public U32(Object o) { super(tam(o)); a = new int[length]; enche(this, o); }
        public double get(double i) { return a[(int) i] & 0xffffffffL; }
        public double put(double i, double x) { a[(int) i] = Js.i32(x); return x; }
        public U32 slice() { return new U32(this); }
        U32 nova(int n) { return new U32((Object) (double) n); }
    }
}
