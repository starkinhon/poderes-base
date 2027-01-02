package com.starkinhon.soulsend;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.starkinhon.poderes.combat.Combat;
import com.starkinhon.poderes.teatro.jogo.Atos;
import com.starkinhon.poderes.teatro.jogo.Elenco;

import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

/** /soulsend cena: mostra qualquer golpe sem regra nenhuma (gravar, conferir). Só operador. */
final class Comandos {
    private Comandos() {}

    static void registra(RegisterCommandsEvent e) {
        var golpe = Commands.argument("golpe", StringArgumentType.word()).executes(c -> cena(c.getSource().getPlayerOrException(), StringArgumentType.getString(c, "quem"), StringArgumentType.getString(c, "golpe"), 1, 0))
                .then(Commands.argument("forca", IntegerArgumentType.integer(1, 2)).executes(c -> cena(c.getSource().getPlayerOrException(), StringArgumentType.getString(c, "quem"), StringArgumentType.getString(c, "golpe"), IntegerArgumentType.getInteger(c, "forca"), 0))
                        .then(Commands.argument("modo", IntegerArgumentType.integer(0, 3)).executes(c -> cena(c.getSource().getPlayerOrException(), StringArgumentType.getString(c, "quem"), StringArgumentType.getString(c, "golpe"), IntegerArgumentType.getInteger(c, "forca"), IntegerArgumentType.getInteger(c, "modo")))));
        var chefe = Commands.literal("chefe").then(Commands.argument("jogador", EntityArgument.player()).executes(c -> chefe(EntityArgument.getPlayer(c, "jogador"), Chefe.VIDAS))
                .then(Commands.literal("desliga").executes(c -> chefe(EntityArgument.getPlayer(c, "jogador"), 0)))
                .then(Commands.argument("vidas", IntegerArgumentType.integer(1, 10)).executes(c -> chefe(EntityArgument.getPlayer(c, "jogador"), IntegerArgumentType.getInteger(c, "vidas")))));
        e.getDispatcher().register(Grupo.comando());
        e.getDispatcher().register(Commands.literal(SoulsEnd.ID).requires(s -> s.hasPermission(2)).then(chefe).then(Time.modos()).then(Time.personalidades()).then(Time.lutas()).then(Commands.literal("atordoa").executes(c -> atordoa(c.getSource().getPlayerOrException()))).then(Commands.literal("corpo").then(Commands.argument("personagem", StringArgumentType.word()).executes(c -> corpo(c.getSource().getPlayerOrException(), StringArgumentType.getString(c, "personagem"))))).then(Commands.literal("kit").then(Commands.argument("dono", StringArgumentType.word()).suggests((c, b) -> SharedSuggestionProvider.suggest(Estoque.DONOS, b)).executes(c -> { Estoque.treina(c.getSource().getPlayerOrException(), StringArgumentType.getString(c, "dono")); return 1; }))).then(Commands.literal("cena").then(Commands.argument("quem", StringArgumentType.word()).suggests((c, b) -> SharedSuggestionProvider.suggest(Elenco.nomes(), b)).then(golpe))));
    }
    private static int chefe(ServerPlayer p, int vidas) {
        Chefe.liga(p, vidas);
        return 1;
    }
    /** Atordoa de verdade por 8 s quem estiver perto: serve pra treinar o que só pega em atordoado. */
    private static int atordoa(ServerPlayer p) {
        for (var v : Combat.inRadius(p.serverLevel(), p.position(), 16, p)) com.starkinhon.poderes.combat.Stun.apply(v, 160, true);
        return 1;
    }
    /** Deixa um corpo caído onde você está olhando, pra treinar o Decreto sem ninguém morrer. */
    private static int corpo(ServerPlayer p, String cara) {
        Corpo.cai(p.serverLevel(), null, cara, cara, Combat.raycastPoint(p, 24), p.getYRot() + 180, p.getLookAngle().multiply(1, 0, 1).normalize().scale(3).add(0, 3, 0), 0, -1);
        return 1;
    }
    private static int cena(ServerPlayer p, String quem, String golpe, int forca, int modo) {
        Atos.pede(p, quem, golpe).pot(forca).modo(modo).alvo(Combat.raycastTarget(p, 40)).solta(60).comeca();
        return 1;
    }
}
