package com.starkinhon.poderes.teatro;

import java.util.Arrays;

/** Uma lista da prévia. Os métodos têm os nomes do JavaScript, e é o tradutor que os chama. */
public final class Arr {
    public Object[] a;
    public int n;
    private Jo mais;

    public Arr(Object... a) { this.a = a; n = a.length; }
    public static Arr de(Object... a) { return new Arr(a); }
    public static Arr vazia(double n) { Arr r = new Arr(new Object[(int) n]); return r; }
    public static Arr nums(double... d) { Object[] o = new Object[d.length]; for (int i = 0; i < o.length; i++) o[i] = d[i]; return new Arr(o); }

    public Object get(double i) { int k = (int) i; return k < 0 || k >= n || k != i ? null : a[k]; }
    public Object put(double i, Object x) {
        int k = (int) i;
        if (k != i || k < 0) throw new IndexOutOfBoundsException("lista[" + i + "]");
        if (k >= n) { cresce(k + 1); n = k + 1; }
        return a[k] = x;
    }
    private void cresce(int m) { if (m > a.length) a = Arrays.copyOf(a, Math.max(8, Math.max(m, a.length * 2))); }
    Jo mais() { return mais == null ? mais = new Jo() : mais; }
    Jo maisOuNada() { return mais; }

    public double tamanho(double k) { int m = (int) k; if (m > n) cresce(m); else Arrays.fill(a, m, n, null); n = m; return k; }
    public double push(Object... x) {
        cresce(n + x.length);
        System.arraycopy(x, 0, a, n, x.length);
        return n += x.length;
    }
    public double push(Object x) { cresce(n + 1); a[n++] = x; return n; }
    public Object pop() { if (n == 0) return null; Object x = a[--n]; a[n] = null; return x; }
    public Object shift() { if (n == 0) return null; Object x = a[0]; System.arraycopy(a, 1, a, 0, --n); a[n] = null; return x; }
    public double unshift(Object... x) { cresce(n + x.length); System.arraycopy(a, 0, a, x.length, n); System.arraycopy(x, 0, a, 0, x.length); return n += x.length; }
    public Arr concat(Object... x) { Arr r = slice(); for (Object o : x) if (o instanceof Arr b) r.push(b.lista()); else r.push(o); return r; }
    /** As casas usadas, sem cópia quando dá. */
    public Object[] lista() { return a.length == n ? a : Arrays.copyOf(a, n); }

    public Arr slice() { return new Arr(Arrays.copyOf(a, n)); }
    public Arr slice(double de) { return slice(de, n); }
    public Arr slice(double de, double ate) {
        int i = lado(de), j = lado(ate);
        return j <= i ? new Arr() : new Arr(Arrays.copyOfRange(a, i, j));
    }
    private int lado(double x) { return (int) (x < 0 ? Math.max(0, n + x) : Math.min(n, x)); }
    public Arr splice(double de) { return splice(de, n); }
    public Arr splice(double de, double q, Object... novos) {
        int i = lado(de), m = (int) Math.max(0, Math.min(q, n - i));
        Arr fora = new Arr(Arrays.copyOfRange(a, i, i + m));
        Object[] r = new Object[n - m + novos.length];
        System.arraycopy(a, 0, r, 0, i);
        System.arraycopy(novos, 0, r, i, novos.length);
        System.arraycopy(a, i + m, r, i + novos.length, n - i - m);
        a = r; n = r.length;
        return fora;
    }
    public Arr fill(Object x) { Arrays.fill(a, 0, n, x); return this; }
    public Arr reverse() { for (int i = 0, j = n - 1; i < j; i++, j--) { Object x = a[i]; a[i] = a[j]; a[j] = x; } return this; }

    public Arr map(Object f) { Fn g = (Fn) f; Object[] r = new Object[n]; for (int i = 0; i < r.length; i++) r[i] = g.c(null, a[i], (double) i, this); return new Arr(r); }
    public Object forEach(Object f) { Fn g = (Fn) f; for (int i = 0; i < n; i++) g.c(null, a[i], (double) i, this); return null; }
    public Arr filter(Object f) { Fn g = (Fn) f; Arr r = new Arr(); for (int i = 0; i < n; i++) { Object x = a[i]; if (Js.b(g.c(null, x, (double) i, this))) r.push(x); } return r; }
    public Arr flatMap(Object f) { Fn g = (Fn) f; Arr r = new Arr(); for (int i = 0; i < n; i++) { Object x = g.c(null, a[i], (double) i, this); if (x instanceof Arr b) r.push(b.lista()); else r.push(x); } return r; }
    public Arr flat() { Arr r = new Arr(); for (int i = 0; i < n; i++) if (a[i] instanceof Arr b) r.push(b.lista()); else r.push(a[i]); return r; }
    public Object reduce(Object f, Object x) { Fn g = (Fn) f; for (int i = 0; i < n; i++) x = g.c(null, x, a[i], (double) i, this); return x; }
    public Object reduce(Object f) { Fn g = (Fn) f; Object x = a[0]; for (int i = 1; i < n; i++) x = g.c(null, x, a[i], (double) i, this); return x; }
    public boolean some(Object f) { return findIndex(f) >= 0; }
    public boolean every(Object f) { Fn g = (Fn) f; for (int i = 0; i < n; i++) if (!Js.b(g.c(null, a[i], (double) i, this))) return false; return true; }
    public Object find(Object f) { int i = (int) findIndex(f); return i < 0 ? null : a[i]; }
    public double findIndex(Object f) { Fn g = (Fn) f; for (int i = 0; i < n; i++) if (Js.b(g.c(null, a[i], (double) i, this))) return i; return -1; }
    public double indexOf(Object x) { for (int i = 0; i < n; i++) if (Js.eq(a[i], x)) return i; return -1; }
    public boolean includes(Object x) { return indexOf(x) >= 0; }
    public String join(Object s) { StringBuilder b = new StringBuilder(); for (int i = 0; i < n; i++) { if (i > 0) b.append(s); if (a[i] != null) b.append(Js.s(a[i])); } return b.toString(); }
    public String join() { return join(","); }
    public Arr entries() { Object[] r = new Object[n]; for (int i = 0; i < n; i++) r[i] = new Arr((double) i, a[i]); return new Arr(r); }
    public Arr keys() { Object[] r = new Object[n]; for (int i = 0; i < n; i++) r[i] = (double) i; return new Arr(r); }

    /** Ordem estável por junção: igual à do navegador e não reclama de comparador torto. */
    public Arr sort(Object f) {
        Fn g = (Fn) f;
        Object[] x = lista().clone(), y = new Object[n];
        for (int w = 1; w < n; w *= 2) {
            for (int i = 0; i < n; i += 2 * w) {
                int m = Math.min(i + w, n), e = Math.min(i + 2 * w, n), p = i, q = m, k = i;
                while (p < m && q < e) y[k++] = Js.n(g.c(null, x[p], x[q])) <= 0 || Double.isNaN(Js.n(g.c(null, x[p], x[q]))) ? x[p++] : x[q++];
                while (p < m) y[k++] = x[p++];
                while (q < e) y[k++] = x[q++];
            }
            Object[] t = x; x = y; y = t;
        }
        System.arraycopy(x, 0, a, 0, n);
        return this;
    }
    public Arr sort() { return sort((Fn) (e, q) -> q[0] instanceof Double d && q[1] instanceof Double h ? (Double) (double) Js.s(d).compareTo(Js.s(h)) : (Double) (double) Js.s(q[0]).compareTo(Js.s(q[1]))); }
    @Override public String toString() { return join(","); }
}
