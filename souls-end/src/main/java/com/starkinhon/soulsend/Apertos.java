package com.starkinhon.soulsend;

import net.neoforged.neoforge.network.PacketDistributor;

/** No cliente: o que as telas e as teclas sabem do servidor e mandam pra ele. */
public final class Apertos {
    private Apertos() {}

    public static boolean noDuelo() { return Recados.duelo != null && Recados.duelo.rodada() >= 0 && Recados.duelo.venceu() == 0; }
    public static void manda() { if (noDuelo()) PacketDistributor.sendToServer(new Recados.Aperto()); }

    /** O duelo como o servidor contou por último; rodada -1 ou venceu > 0 = acabou. */
    public record Duelo(int dama, int outro, int rodada, int d, int f, int ganhas, int venceu) {}
    public static Duelo duelo() {
        Recados.Duelo d = Recados.duelo;
        return d == null ? null : new Duelo(d.dama(), d.outro(), d.rodada(), d.d(), d.f(), d.ganhas(), d.venceu());
    }
    public static void esqueceDuelo() { Recados.duelo = null; }
    /** 0 chama ou puxa, 1 devolve pro céu, 2 dá pra essa pessoa, 3 troca de técnicas. */
    public static void mini(int o, int quem) { PacketDistributor.sendToServer(new Recados.DoMini(o, quem)); }
    public static void escolhe(String id) { PacketDistributor.sendToServer(new Recados.Escolhe(id)); }
    /** 0 convida, 1 aceita, 2 recusa, 3 sai. */
    public static void grupo(int o, String nome) { PacketDistributor.sendToServer(new Recados.BotaoDoGrupo(o, nome)); }
}
