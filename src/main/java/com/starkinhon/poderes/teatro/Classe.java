package com.starkinhon.poderes.teatro;

import java.util.HashMap;
import java.util.Map;

/** Uma classe escrita na prévia (não confundir com as do motor, como V3). */
public final class Classe {
    final Classe mae;
    final Forma raiz = new Forma(null, null, this);
    private final Map<String, Object> q = new HashMap<>();
    /** O que foi guardado na própria classe (Adaga.geo = ...). */
    final Jo fixo = new Jo();
    private Fn faz;

    public Classe(Object mae) { this.mae = (Classe) mae; }
    public Classe faz(Fn f) { faz = f; return this; }
    public Classe m(String k, Fn f) { q.put(k, f); return this; }
    public Classe acesso(String k, Fn le, Fn poe) {
        Jo.Acesso a = (Jo.Acesso) q.computeIfAbsent(k, x -> new Jo.Acesso());
        if (le != null) a.le = le;
        if (poe != null) a.poe = poe;
        return this;
    }

    public Object acha(String k) {
        for (Classe c = this; c != null; c = c.mae) { Object x = c.q.get(k); if (x != null) return x; }
        return null;
    }

    /** O construtor: sem um próprio, usa o da mãe. */
    public Object inicia(Object eu, Object... a) {
        for (Classe c = this; c != null; c = c.mae) if (c.faz != null) { c.faz.c(eu, a); break; }
        return null;
    }

    public Jo nova(Object... a) { Jo o = new Jo(this); inicia(o, a); return o; }
}
