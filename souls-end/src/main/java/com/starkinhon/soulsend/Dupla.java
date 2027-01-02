package com.starkinhon.soulsend;

import com.starkinhon.poderes.PoderesMod;

import net.neoforged.fml.ModList;

/** O Souls: Battlegrounds está instalado junto? Aqui não entra nenhuma classe dele: sem o Souls, o mod segue sozinho como sempre. */
public final class Dupla {
    private static Boolean junto;
    private Dupla() {}

    public static boolean junto() {
        if (junto == null) {
            junto = ModList.get().isLoaded("soulsbattlegrounds") && temPorta();
            if (junto) NoSouls.entra();
        }
        return junto;
    }
    /** Um Souls de antes da aba não tem por onde entrar. */
    private static boolean temPorta() {
        try {
            Class.forName("com.starkinhon.battlegroundsmod.convidado.Convidados", false, Dupla.class.getClassLoader());
            return true;
        } catch (ClassNotFoundException e) {
            PoderesMod.LOGGER.warn("Souls: Battlegrounds antigo demais pra receber o Souls: End; os dois vao brigar pelas mesmas teclas. Atualize o Souls.");
            return false;
        }
    }
}
