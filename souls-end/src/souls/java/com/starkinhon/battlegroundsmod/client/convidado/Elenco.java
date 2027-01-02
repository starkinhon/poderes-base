package com.starkinhon.battlegroundsmod.client.convidado;

import java.util.List;
import java.util.function.Supplier;

import net.minecraft.resources.ResourceLocation;

/** Assinatura do Souls: Battlegrounds (veja Convidados). */
public final class Elenco {
    public record Golpe(int slot, String nome, String desc, int recarga, ResourceLocation icone) {}
    public record Personagem(String id, String nome, String desc, float matiz, float cor, float[] pose, ResourceLocation pele, boolean fino,
            ResourceLocation fundo, ResourceLocation cristal, List<Golpe> golpes) {}
    public static void entra(String capitulo, Supplier<List<Personagem>> personagens) { throw new UnsupportedOperationException("molde do Souls"); }
}
