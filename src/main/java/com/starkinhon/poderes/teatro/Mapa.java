package com.starkinhon.poderes.teatro;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/** O Map do JavaScript. Objetos são a própria identidade; número e texto, o valor. */
public final class Mapa {
    private final Map<Object, Object> m = new LinkedHashMap<>();
    public Mapa() {}
    public Mapa(Object l) { if (l != null) for (Object p : Js.lista(l).lista()) m.put(((Arr) p).get(0), ((Arr) p).get(1)); }
    public Object get(Object k) { return m.get(k); }
    public Mapa set(Object k, Object x) { m.put(k, x); return this; }
    public boolean has(Object k) { return m.containsKey(k); }
    public boolean delete(Object k) { boolean h = m.containsKey(k); m.remove(k); return h; }
    public Object clear() { m.clear(); return null; }
    public double tamanho() { return m.size(); }
    public Arr values() { return new Arr(m.values().toArray()); }
    public Arr keys() { return new Arr(m.keySet().toArray()); }
    public Arr entries() { Arr r = new Arr(); for (var e : m.entrySet()) r.push((Object) new Arr(e.getKey(), e.getValue())); return r; }
    public Object forEach(Object f) { for (var e : new ArrayList<>(m.entrySet())) ((Fn) f).c(null, e.getValue(), e.getKey(), this); return null; }
}
