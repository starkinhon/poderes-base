package com.starkinhon.poderes.teatro;

/** Textura de dados (2D ou 3D) ou de arquivo (nome). */
public final class Tex extends Base {
    public Jo image = new Jo();
    public double format = Tc.RGBAFormat, type = Tc.UnsignedByteType, minFilter = Tc.NearestFilter, magFilter = Tc.NearestFilter, wrapS = Tc.ClampToEdgeWrapping, wrapT = Tc.ClampToEdgeWrapping, wrapR = Tc.ClampToEdgeWrapping;
    public boolean needsUpdate, generateMipmaps, isTexture = true, flipY;
    public String nome;
    public Tex() {}
    public Tex(Object img) {}
    public static Tex dados(Object d, double w, double h) { Tex t = new Tex(); t.image.p("data", d); t.image.p("width", w); t.image.p("height", h); return t; }
    public static Tex dados(Object d, double w, double h, double formato) { Tex t = dados(d, w, h); t.format = formato; return t; }
    public static Tex dados(Object d, double w, double h, double formato, double tipo) { Tex t = dados(d, w, h, formato); t.type = tipo; return t; }
    public static Tex dados3(Object d, double w, double h, double p) { Tex t = dados(d, w, h); t.image.p("depth", p); return t; }
    public static Tex arquivo(Object nome) { Tex t = new Tex(); t.nome = Js.s(nome); return t; }
    /** A plaquinha de nome da prévia: no jogo quem mostra nome e vida é o jogo. */
    public static Tex tela(Object c) { Tex t = new Tex(); t.nome = "tela"; return t; }
    public Object dispose() { return null; }
}
