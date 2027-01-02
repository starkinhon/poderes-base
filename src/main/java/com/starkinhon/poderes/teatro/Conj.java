package com.starkinhon.poderes.teatro;

import java.util.LinkedHashSet;
import java.util.Set;

/** O Set do JavaScript. */
public final class Conj {
    private final Set<Object> m = new LinkedHashSet<>();
    public Conj() {}
    public Conj(Object l) { if (l != null) for (Object p : Js.lista(l).lista()) m.add(p); }
    public Conj add(Object k) { m.add(k); return this; }
    public boolean has(Object k) { return m.contains(k); }
    public boolean delete(Object k) { return m.remove(k); }
    public Object clear() { m.clear(); return null; }
    public double tamanho() { return m.size(); }
    public Arr values() { return new Arr(m.toArray()); }
    public Object forEach(Object f) { return values().forEach(f); }
}
