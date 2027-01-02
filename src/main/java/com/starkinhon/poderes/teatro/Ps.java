package com.starkinhon.poderes.teatro;

/** Um lugar do código que lê, escreve ou chama ".nome": guarda onde achou da última vez. A lembrança é trocada inteira, então dois fios podem usar o mesmo lugar. */
public final class Ps {
    private record L(Forma f, int i, Object fixo) {}
    private static final L VAZIA = new L(null, -1, null);
    private final String k;
    private L a = VAZIA, b = VAZIA;
    private Forma deF, praF;

    public Ps(String k) { this.k = k; }

    private Object acha(Jo j) {
        Forma f = j.f;
        L l = b;
        if (l.f == f) return l.i >= 0 ? j.v[l.i] : l.fixo;
        int i = f.acha(k);
        b = a;
        a = l = new L(f, i, i < 0 && f.classe != null ? f.classe.acha(k) : null);
        return i >= 0 ? j.v[i] : l.fixo;
    }

    public Object g(Object o) {
        if (o instanceof Jo j) {
            L l = a;
            Object x = l.f == j.f ? l.i >= 0 ? j.v[l.i] : l.fixo : acha(j);
            return x instanceof Jo.Acesso q ? q.le(j) : x;
        }
        return Fora.g(o, k);
    }

    public double d(Object o) { Object x = g(o); return x instanceof Double d ? d : Js.n(x); }

    public Object p(Object o, Object x) {
        if (o instanceof Jo j) {
            L l = a;
            if (l.f == j.f && l.i >= 0 && !(j.v[l.i] instanceof Jo.Acesso)) { j.v[l.i] = x; return x; }
            Object y = acha(j);
            if (y instanceof Jo.Acesso q) { q.poe(j, x); return x; }
            int i = j.f.acha(k);
            if (i >= 0) j.v[i] = x; else j.nova(j.f.mais(k), x);
            return x;
        }
        Fora.p(o, k, x);
        return x;
    }

    public double pd(Object o, double x) { p(o, x); return x; }

    /** o.nome(...a) */
    public Object c(Object o, Object... a) {
        if (o instanceof Jo) {
            Object f = g(o);
            if (f == null) throw new IllegalStateException("não existe a função " + k);
            return ((Fn) f).c(o, a);
        }
        return Fora.c(o, k, a);
    }
}
