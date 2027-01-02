package com.starkinhon.soulsend;

import net.neoforged.neoforge.network.PacketDistributor;

/** No cliente: o duelo de apertar E em que este jogador está. */
public final class Apertos {
    private Apertos() {}

    public static boolean noDuelo() { return Recados.duelo != null && Recados.duelo.rodada() >= 0 && Recados.duelo.venceu() == 0; }
    public static void manda() { if (noDuelo()) PacketDistributor.sendToServer(new Recados.Aperto()); }
}
