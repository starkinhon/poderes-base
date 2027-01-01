package com.starkinhon.poderesdev;

import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

// Test only, never in the released jar: with -Pteste=<name>, the client joins a local server and plays a script by itself
// (Roteiro); this half sets the place up on the server.
@Mod("poderesdev")
public class PoderesDev {
    private static boolean air;

    public PoderesDev(IEventBus bus) {
        NeoForge.EVENT_BUS.addListener((PlayerEvent.PlayerLoggedInEvent e) -> {
            if (e.getEntity() instanceof ServerPlayer p) {
                var server = p.server;
                server.getPlayerList().op(p.getGameProfile());
                for (String c : new String[] {"time set noon", "weather clear", "gamerule sendCommandFeedback false", "gamerule doDaylightCycle false", "kill @e[type=!player]",
                        "gamemode survival @a", "tp @a 0.5 -60 0.5 0 5", "fill -12 -60 16 12 -50 18 stone",
                        "summon poderes:dummy 0.5 -60 3.5 {Rotation:[180f,0f]}"}) {
                    server.getCommands().performPrefixedCommand(server.createCommandSourceStack(), c);
                }
            }
        });
        NeoForge.EVENT_BUS.addListener((net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post e) ->
                com.mojang.logging.LogUtils.getLogger().info("[DANO] {} levou {} de {} ({})", e.getEntity().getName().getString(), e.getNewDamage(),
                        e.getSource().getMsgId(), e.getEntity().position()));
        NeoForge.EVENT_BUS.addListener((net.neoforged.neoforge.event.entity.living.LivingFallEvent e) -> {
            if (e.getEntity() instanceof ServerPlayer p) {
                com.mojang.logging.LogUtils.getLogger().info("[QUEDA] {} blocos, superpulo={} cancelada={}", e.getDistance(),
                        com.starkinhon.poderes.movement.Movement.data(p).superJumpAirborne, e.isCanceled());
            }
        });
        NeoForge.EVENT_BUS.addListener((net.neoforged.neoforge.event.tick.ServerTickEvent.Post e) -> {
            for (ServerPlayer p : e.getServer().getPlayerList().getPlayers()) {
                var d = com.starkinhon.poderes.movement.Movement.data(p);
                if (d.superJumpAirborne != air) {
                    air = d.superJumpAirborne;
                    com.mojang.logging.LogUtils.getLogger().info("[PULO] airborne={} since={} pos={} chao={} flying={} vivo={}", air,
                            p.level().getGameTime() - d.superJumpAt, p.position(), p.onGround(), p.getAbilities().flying, p.isAlive());
                }
            }
        });
        if (FMLEnvironment.dist.isClient() && System.getProperty("poderes.teste") != null) {
            NeoForge.EVENT_BUS.addListener(Roteiro::tick);
        }
    }
}
