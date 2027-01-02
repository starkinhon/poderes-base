package com.starkinhon.poderes;

import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.starkinhon.poderes.power.Power;
import com.starkinhon.poderes.power.PowerData;
import com.starkinhon.poderes.power.PowerLogic;
import com.starkinhon.poderes.power.Powers;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

// /poderes tier <0-10> [jogador]: how strong a player is, 0 (god) to 10 (human).
// /poderes escolher <poder|nenhum> [jogador]: which power a player has (the ones in power/Powers, addons' too).
// /poderes semrecarga <true|false>: no cooldowns and no ult cost, for testing and recording.
public final class PoderesCommand {
    private static final String NONE = "nenhum";

    private PoderesCommand() {
    }

    public static void register(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("poderes").requires(s -> s.hasPermission(2))
                .then(Commands.literal("tier").then(Commands.argument("valor", IntegerArgumentType.integer(0, 10))
                        .executes(c -> tier(c.getSource().getPlayerOrException(), IntegerArgumentType.getInteger(c, "valor")))
                        .then(Commands.argument("jogador", EntityArgument.player())
                                .executes(c -> tier(EntityArgument.getPlayer(c, "jogador"), IntegerArgumentType.getInteger(c, "valor"))))))
                .then(Commands.literal("escolher").then(Commands.argument("poder", StringArgumentType.word())
                        .suggests((c, b) -> {
                            b.suggest(NONE);
                            Powers.all().forEach(power -> b.suggest(power.id()));
                            return b.buildFuture();
                        })
                        .executes(c -> choose(c.getSource().getPlayerOrException(), StringArgumentType.getString(c, "poder"), c.getSource()))
                        .then(Commands.argument("jogador", EntityArgument.player())
                                .executes(c -> choose(EntityArgument.getPlayer(c, "jogador"), StringArgumentType.getString(c, "poder"), c.getSource())))))
                .then(Commands.literal("semrecarga").then(Commands.argument("ligado", BoolArgumentType.bool())
                        .executes(c -> {
                            ServerPlayer player = c.getSource().getPlayerOrException();
                            PowerData data = player.getData(ModAttachments.POWER);
                            data.noCooldown = BoolArgumentType.getBool(c, "ligado");
                            java.util.Arrays.fill(data.cooldowns, 0);
                            PowerLogic.sync(player);
                            player.displayClientMessage(Component.translatable(
                                    data.noCooldown ? "message.poderes.no_cooldown_on" : "message.poderes.no_cooldown_off"), false);
                            return 1;
                        }))));
    }

    private static int choose(ServerPlayer player, String id, CommandSourceStack source) {
        Power power = Powers.get(id);
        if (power == null && !NONE.equals(id)) {
            source.sendFailure(Component.translatable("message.poderes.unknown_power", id));
            return 0;
        }
        PowerData data = player.getData(ModAttachments.POWER);
        data.power = power == null ? "" : id;
        java.util.Arrays.fill(data.cooldowns, 0);
        PowerLogic.sync(player);
        if (power != null) {
            com.starkinhon.poderes.power.Anfitriao.atual.entrou(player);
        }
        player.displayClientMessage(power == null ? Component.translatable("message.poderes.power_none")
                : Component.translatable("message.poderes.power", power.name()), false);
        return 1;
    }

    private static int tier(ServerPlayer player, int tier) {
        if (com.starkinhon.poderes.power.Anfitriao.atual.poeTier(player, tier)) {
            player.setHealth(player.getMaxHealth());
            player.displayClientMessage(Component.translatable("message.poderes.tier", tier, Component.translatable("tier.poderes." + tier)), false);
            return 1;
        }
        player.getData(ModAttachments.POWER).tier = tier;
        com.starkinhon.poderes.power.Tiers.apply(player);
        player.setHealth(player.getMaxHealth());
        PowerLogic.sync(player);
        player.displayClientMessage(Component.translatable("message.poderes.tier", tier, Component.translatable("tier.poderes." + tier)), false);
        return 1;
    }
}
