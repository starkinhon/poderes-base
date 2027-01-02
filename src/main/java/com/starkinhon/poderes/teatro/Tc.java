package com.starkinhon.poderes.teatro;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** As constantes do three e o que a prévia pede de fora (imagens prontas). */
public final class Tc {
    private Tc() {}
    public static final double FrontSide = 0, BackSide = 1, DoubleSide = 2, NormalBlending = 1, AdditiveBlending = 2, CustomBlending = 5, ZeroFactor = 200, OneFactor = 201, SrcAlphaFactor = 204, OneMinusSrcAlphaFactor = 205;
    public static final double NearestFilter = 1003, LinearFilter = 1006, LinearMipmapLinearFilter = 1008, RepeatWrapping = 1000, ClampToEdgeWrapping = 1001, UnsignedByteType = 1009, FloatType = 1015, RGBAFormat = 1023, RedFormat = 1028, StaticDrawUsage = 35044, DynamicDrawUsage = 35048;
    public static final String GLSL3 = "300 es", SRGBColorSpace = "srgb";

    /** Quem lê as runas já desenhadas (arte/<nome>.bin). */
    public static volatile java.util.function.Function<String, byte[]> leitor = n -> null;
    private static final Map<String, Num.U8> ARTE = new ConcurrentHashMap<>();
    public static Object arte(Object nome, double n) {
        return ARTE.computeIfAbsent(Js.s(nome), k -> { byte[] b = leitor.apply(k); return new Num.U8(b != null ? b : new byte[n > 0 ? (int) (n * n * 4) : 256 * 160 * 4]); });
    }
    private static final Map<String, Object> GUARDADO = new ConcurrentHashMap<>();
    /** Uma conta pesada que dá sempre o mesmo resultado (o recorte de uma casca): feita uma vez só. Quem usa não pode mudar o que recebe. */
    public static Object guarda(Object nome, Object conta) {
        Object x = GUARDADO.get(Js.s(nome));
        if (x == null) GUARDADO.put(Js.s(nome), x = ((Fn) conta).c(null));
        return x;
    }
    /** Os números que o jogo manda pra um golpe antes de montar (a distância do alvo). Valem só na linha de execução que está montando. */
    public static final ThreadLocal<Map<String, Double>> PARES = new ThreadLocal<>();
    public static double par(Object nome, double daPrevia) {
        Map<String, Double> m = PARES.get();
        Double v = m == null ? null : m.get(Js.s(nome));
        return v == null ? daPrevia : v;
    }
    /** No jogo cada bloco é a própria camada da textura de blocos; fora dele quem responde é a tabela da prévia. */
    public static volatile boolean blocosDoJogo;
    public static double camada(double b, double face) { return blocosDoJogo ? b : -1; }
    public static Object pele(Object nome) { return Tex.arquivo(nome); }
    public static Object ja(Object x, Object f) { return Js.ja(x, f); }
    public static Object alturas(Object v, double w, double d, double h, double oy) { return Vox.alturas(v, w, d, h, oy); }
}
