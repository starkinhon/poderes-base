package com.starkinhon.soulsend;

import java.io.IOException;
import java.io.InputStream;

import com.starkinhon.poderes.teatro.Tc;
import com.starkinhon.poderes.teatro.jogo.Elenco;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;

/** Souls: End. Os golpes de cada personagem vêm das prévias aprovadas, traduzidos (pacote gerado); aqui ficam as regras deles. */
@Mod(SoulsEnd.ID)
public final class SoulsEnd {
    public static final String ID = "soulsend";

    public SoulsEnd(IEventBus bus) {
        Tc.leitor = SoulsEnd::runa;
        Elenco.registra(ID, "cla", () -> { var t = new com.starkinhon.soulsend.gerado.cla.Tudo(); return new Elenco.Casa(t.palco(), t.mundo()); });
        Elenco.registra(ID, "van", () -> { var t = new com.starkinhon.soulsend.gerado.van.Tudo(); return new Elenco.Casa(t.palco(), t.mundo()); });
        Elenco.registra(ID, "mes", () -> { var t = new com.starkinhon.soulsend.gerado.mes.Tudo(); return new Elenco.Casa(t.palco(), t.mundo()); });
        Elenco.registra(ID, "tra", () -> { var t = new com.starkinhon.soulsend.gerado.tra.Tudo(); return new Elenco.Casa(t.palco(), t.mundo()); });
        Elenco.registra(ID, "dama", () -> { var t = new com.starkinhon.soulsend.gerado.dama.Tudo(); return new Elenco.Casa(t.palco(), t.mundo()); });
        Elenco.registra(ID, "fim", () -> { var t = new com.starkinhon.soulsend.gerado.fim.Tudo(); return new Elenco.Casa(t.palco(), t.mundo()); });
        NeoForge.EVENT_BUS.addListener(Comandos::registra);
    }

    /** As runas do Fim já pintadas (assets/soulsend/arte). */
    private static byte[] runa(String nome) {
        try (InputStream f = SoulsEnd.class.getResourceAsStream("/assets/" + ID + "/arte/" + nome + ".bin")) {
            return f == null ? null : f.readAllBytes();
        } catch (IOException e) {
            return null;
        }
    }
}
