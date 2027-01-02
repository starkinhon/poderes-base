package com.starkinhon.poderes.teatro;

/** Coisa do motor em que a prévia pode pendurar um nome a mais (m.anda = ...). */
public abstract class Base {
    private Jo mais;
    Jo extra() { return mais == null ? mais = new Jo() : mais; }
    boolean tem(String k) { return mais != null && mais.tem(k); }
}
