package com.starkinhon.soulsend;

import java.io.IOException;
import java.io.InputStream;

import com.starkinhon.poderes.teatro.Tc;
import com.starkinhon.poderes.teatro.jogo.Elenco;

import com.starkinhon.poderes.combat.Combat;
import com.starkinhon.poderes.power.Powers;

import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.server.ServerStoppedEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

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
        Powers.register(Clarao.poder());
        Powers.register(Vanguarda.poder());
        Powers.register(Mestre.poder());
        Combat.mates = Grupo::juntos;
        bus.addListener(Recados::registra);
        var jogo = NeoForge.EVENT_BUS;
        jogo.addListener(Comandos::registra);
        jogo.addListener(net.neoforged.bus.api.EventPriority.HIGHEST, Regras::dano);
        jogo.addListener((ServerTickEvent.Post e) -> Grupo.tick(e.getServer()));
        jogo.addListener((ServerStoppedEvent e) -> {
            Grupo.limpa();
            Regras.limpa();
        });
        jogo.addListener((PlayerEvent.PlayerLoggedInEvent e) -> { if (e.getEntity() instanceof ServerPlayer p) Grupo.conta(p); });
        jogo.addListener((PlayerEvent.PlayerLoggedOutEvent e) -> { if (e.getEntity() instanceof ServerPlayer p) Grupo.sai(p, false); });
        jogo.addListener((LivingDeathEvent e) -> { if (e.getEntity() instanceof ServerPlayer p) Regras.morreu(p); });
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
