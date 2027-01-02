package com.starkinhon.poderes.teatro;

/** Coisa do motor em que a prévia pode pendurar um nome a mais (m.anda = ...). */
public abstract class Base {
    /** O que a placa de vídeo guarda desta coisa (quem usa é o Pincel). */
    public Object placa;
    private Jo mais;
    Jo extra() { return mais == null ? mais = new Jo() : mais; }
    boolean tem(String k) { return mais != null && mais.tem(k); }
}
