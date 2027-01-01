package com.starkinhon.poderes;

import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.starkinhon.poderes.power.PowerData;
import com.starkinhon.poderes.power.PowerLogic;

import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

// /poderes tier <0-10> [jogador]: how strong a player is, 0 (god) to 10 (human).
// /poderes semrecarga <true|false>: no cooldowns and no ult cost, for testing and recording.
public final class PoderesCommand {
    private PoderesCommand() {
    }

    public static void register(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("poderes").requires(s -> s.hasPermission(2))
                .then(Commands.literal("tier").then(Commands.argument("valor", IntegerArgumentType.integer(0, 10))
                        .executes(c -> tier(c.getSource().getPlayerOrException(), IntegerArgumentType.getInteger(c, "valor")))
                        .then(Commands.argument("jogador", EntityArgument.player())
                                .executes(c -> tier(EntityArgument.getPlayer(c, "jogador"), IntegerArgumentType.getInteger(c, "valor"))))))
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

    private static int tier(ServerPlayer player, int tier) {
        player.getData(ModAttachments.POWER).tier = tier;
        com.starkinhon.poderes.power.Tiers.apply(player);
        player.setHealth(player.getMaxHealth());
        PowerLogic.sync(player);
        player.displayClientMessage(Component.translatable("message.poderes.tier", tier, Component.translatable("tier.poderes." + tier)), false);
        return 1;
    }
}
