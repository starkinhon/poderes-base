package com.starkinhon.soulsend.cliente;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import com.starkinhon.soulsend.Personagens;

import net.minecraft.client.resources.PlayerSkin;

/** A pele de cada um dos seis, do jeito que o jogo pede. */
public final class Vestidos {
    private static final Map<String, PlayerSkin> PELES = new HashMap<>();
    private Vestidos() {}

    public static PlayerSkin pele(UUID quem) {
        Elencado e = Elencado.de(Personagens.de(quem));
        return e == null ? null : PELES.computeIfAbsent(e.id(), k -> new PlayerSkin(e.pele(), null, null, null, e.fino() ? PlayerSkin.Model.SLIM : PlayerSkin.Model.WIDE, true));
    }
}
