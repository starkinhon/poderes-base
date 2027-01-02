package com.starkinhon.poderes.teatro;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** O desenho de um objeto: que nome mora em que casa. Objetos feitos do mesmo jeito dividem a mesma Forma, e a leitura vira um índice. */
public final class Forma {
    public static final Forma VAZIA = new Forma(null, null, null);
    final Forma mae;
    final String nome;
    final int n;
    final Classe classe;
    private final Map<String, Forma> filhas = new ConcurrentHashMap<>();
    private final Map<String, Integer> onde = new ConcurrentHashMap<>();

    Forma(Forma mae, String nome, Classe classe) {
        this.mae = mae;
        this.nome = nome;
        this.classe = mae == null ? classe : mae.classe;
        n = mae == null ? 0 : mae.n + 1;
    }

    Forma mais(String k) {
        Forma f = filhas.get(k);
        return f != null ? f : filhas.computeIfAbsent(k, q -> new Forma(this, q, null));
    }

    int acha(String k) {
        Integer i = onde.get(k);
        if (i != null) return i;
        int r = -1;
        for (Forma f = this; f.mae != null; f = f.mae) if (f.nome.equals(k)) { r = f.n - 1; break; }
        onde.put(k, r);
        return r;
    }

    public static Forma de(String... nomes) {
        Forma f = VAZIA;
        for (String k : nomes) f = f.mais(k);
        return f;
    }

    String[] nomes() {
        String[] r = new String[n];
        for (Forma f = this; f.mae != null; f = f.mae) r[f.n - 1] = f.nome;
        return r;
    }
}
