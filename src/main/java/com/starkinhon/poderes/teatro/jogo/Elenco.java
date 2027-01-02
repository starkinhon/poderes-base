package com.starkinhon.poderes.teatro.jogo;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;

import com.starkinhon.poderes.teatro.Jo;

/** Quem tem golpes traduzidos da prévia. Cada chamada devolve um palco novo: cada golpe no ar tem o dele. */
public final class Elenco {
    /** As duas portas de um personagem traduzido: o palco (Palco) e o mundo (Mundo). */
    public record Casa(Jo palco, Jo mundo) {}

    private static final Map<String, Supplier<Casa>> QUEM = new ConcurrentHashMap<>();

    private Elenco() {}

    private static final Map<String, String> MOD = new ConcurrentHashMap<>();

    /** mod = de quem são os sons (assets/mod/sounds.json, "quem.nome") e as runas (assets/mod/arte). */
    public static void registra(String mod, String quem, Supplier<Casa> nova) {
        MOD.put(quem, mod);
        QUEM.put(quem, nova);
    }
    private static final Map<String, String> SONS = new ConcurrentHashMap<>();
    /** quem usa os mesmos sons de outro. */
    public static void registra(String mod, String quem, String sons, Supplier<Casa> nova) {
        SONS.put(quem, sons);
        registra(mod, quem, nova);
    }
    public static String sons(String quem) { return SONS.getOrDefault(quem, quem); }
    public static String mod(String quem) { return MOD.get(quem); }
    public static Casa nova(String quem) {
        Supplier<Casa> s = QUEM.get(quem);
        if (s == null) throw new IllegalArgumentException("sem golpes de " + quem);
        return s.get();
    }
    public static java.util.Set<String> nomes() { return QUEM.keySet(); }
}
