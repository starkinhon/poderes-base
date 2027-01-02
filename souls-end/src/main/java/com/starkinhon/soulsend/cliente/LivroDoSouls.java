package com.starkinhon.soulsend.cliente;

import java.util.List;

import com.starkinhon.battlegroundsmod.client.convidado.Elenco;
import com.starkinhon.battlegroundsmod.client.convidado.Teclas;
import com.starkinhon.poderes.client.TeclasDoAnfitriao;
import com.starkinhon.poderes.power.Ability;
import com.starkinhon.poderes.power.PowerLogic;
import com.starkinhon.poderes.power.Powers;

import net.minecraft.client.resources.language.I18n;

/** A aba Souls: End do Livro das Almas do Souls, e as teclas dele no lugar das nossas. Só se carrega com o Souls instalado. */
final class LivroDoSouls {
    private LivroDoSouls() {}

    static void entra() {
        TeclasDoAnfitriao.de = Teclas::de;
        Elenco.entra("Souls: End", () -> Elencado.TODOS.stream().map(LivroDoSouls::pagina).toList());
    }

    private static Elenco.Personagem pagina(Elencado e) {
        List<Elenco.Golpe> golpes = e.golpes().stream().filter(g -> !g.segura() && g.slot() != Elencado.Golpe.MINI).map(g -> {
            // o jeito de segurar a mesma tecla não tem quadrado no livro: vai no texto do golpe dela
            String desc = g.desc().getString();
            for (Elencado.Golpe s : e.golpes()) if (s.segura() && s.slot() == g.slot()) desc += " " + (s.slot() >= 8 ? s.nome().getString() + ": " + s.desc().getString() : I18n.get("soulsend.livro.segurando", s.nome().getString(), s.desc().getString()));
            Ability a = PowerLogic.ability(Powers.get(e.id()), g.slot());
            return new Elenco.Golpe(g.slot(), g.nome().getString(), desc, a == null ? 0 : a.cooldown(), g.icone());
        }).toList();
        return new Elenco.Personagem(e.id(), e.nome().getString(), e.frase().getString(), (float) e.matiz(), (float) e.tom(), pose(e.pose()), e.pele(), e.fino(),
                Elencado.tex("livro/" + e.id()), Elencado.tex("livro/alma_" + e.id()), golpes);
    }
    private static float[] pose(Elencado.Pose p) {
        double[] v = {p.bd()[0], p.bd()[1], p.bd()[2], p.be()[0], p.be()[1], p.be()[2], p.pd()[0], p.pd()[1], p.pe()[0], p.pe()[1], p.c()};
        float[] o = new float[v.length];
        for (int i = 0; i < v.length; i++) o[i] = (float) v[i];
        return o;
    }
}
