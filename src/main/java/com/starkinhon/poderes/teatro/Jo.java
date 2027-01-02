package com.starkinhon.poderes.teatro;

import java.util.Arrays;

/** Um objeto da prévia: { nome: valor }. */
public final class Jo {
    static final Object[] NADA = new Object[0];
    Forma f;
    Object[] v;

    public Jo() { f = Forma.VAZIA; v = NADA; }
    public Jo(Forma f, Object... v) { this.f = f; this.v = v; }
    Jo(Classe c) { f = c.raiz; v = new Object[8]; }

    /** Valor cru: pode ser um Acesso (get/set). */
    Object cru(String k) {
        int i = f.acha(k);
        return i >= 0 ? v[i] : f.classe != null ? f.classe.acha(k) : null;
    }

    public Object g(String k) {
        Object x = cru(k);
        return x instanceof Acesso a ? a.le(this) : x;
    }

    public Object p(String k, Object x) {
        int i = f.acha(k);
        if (i >= 0) {
            if (v[i] instanceof Acesso a) a.poe(this, x); else v[i] = x;
            return x;
        }
        if (f.classe != null && f.classe.acha(k) instanceof Acesso a) { a.poe(this, x); return x; }
        nova(f.mais(k), x);
        return x;
    }

    void nova(Forma g, Object x) {
        if (g.n > v.length) v = Arrays.copyOf(v, Math.max(4, g.n + (g.n >> 1)));
        v[g.n - 1] = x;
        f = g;
    }

    /** Define um get ou um set no próprio objeto. */
    public Jo acesso(String k, Fn le, Fn poe) {
        int i = f.acha(k);
        Acesso a = i >= 0 && v[i] instanceof Acesso b ? b : new Acesso();
        if (le != null) a.le = le;
        if (poe != null) a.poe = poe;
        if (i >= 0) v[i] = a; else nova(f.mais(k), a);
        return this;
    }

    /** O mesmo que p, mas devolve o objeto: é como o tradutor monta { ...a, k: v }. */
    public Jo com(String k, Object x) { p(k, x); return this; }

    public boolean tem(String k) { return f.acha(k) >= 0; }

    public Jo copiaDe(Object o) {
        if (o instanceof Jo j) for (String k : j.nomes()) p(k, j.g(k));
        else if (o instanceof Arr a) for (int i = 0; i < a.n; i++) p(Integer.toString(i), a.a[i]);
        else if (o != null && !(o instanceof Boolean)) throw new IllegalStateException("espalhar " + o.getClass());
        return this;
    }

    public boolean tira(String k) {
        if (f.acha(k) < 0) return true;
        String[] ns = f.nomes();
        Object[] w = v;
        f = f.classe != null ? f.classe.raiz : Forma.VAZIA;
        v = NADA;
        for (int i = 0; i < ns.length; i++) if (!ns[i].equals(k)) nova(f.mais(ns[i]), w[i]);
        return true;
    }

    /** Nomes na ordem do JavaScript: números primeiro, em ordem, depois os outros na ordem em que entraram. */
    public int quantos() { return f.n; }
    public String[] nomes() {
        String[] ns = f.nomes();
        boolean num = false;
        for (String s : ns) if (!s.isEmpty() && s.charAt(0) <= '9' && s.charAt(0) >= '0') { num = true; break; }
        if (num) Arrays.sort(ns, (a, b) -> {
            boolean x = inteiro(a), y = inteiro(b);
            return x && y ? Integer.compare(Integer.parseInt(a), Integer.parseInt(b)) : x ? -1 : y ? 1 : 0;
        });
        return ns;
    }

    static boolean inteiro(String s) {
        if (s.isEmpty() || s.length() > 9 || (s.length() > 1 && s.charAt(0) == '0')) return false;
        for (int i = 0; i < s.length(); i++) if (s.charAt(i) < '0' || s.charAt(i) > '9') return false;
        return true;
    }

    /** Um get/set. */
    static final class Acesso {
        Fn le, poe;
        Object le(Object o) { return le == null ? null : le.c(o, NADA); }
        void poe(Object o, Object x) { if (poe != null) poe.c(o, x); }
    }
}
