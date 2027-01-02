package com.starkinhon.soulsenddev;

import java.util.Locale;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

/** O teste que joga sozinho: uma lista de "tick comando" e de "tick foto nome" em run/roteiro.txt. */
@Mod("soulsenddev")
public final class SoulsEndDev {
    private static final Logger LOG = LogUtils.getLogger();

    public SoulsEndDev(IEventBus bus) {
        Medida.liga();
        Oficina.liga();
        Bots.liga();
        Ringue.liga();
        NeoForge.EVENT_BUS.addListener((PlayerEvent.PlayerLoggedInEvent e) -> {
            if (e.getEntity() instanceof ServerPlayer p) p.server.getPlayerList().op(p.getGameProfile());
        });
        // /gesto <gesto> <frase>: todos que lutam sozinhos fazem esse gesto e falam essa frase, pra conferir em foto
        NeoForge.EVENT_BUS.addListener((net.neoforged.neoforge.event.RegisterCommandsEvent e) -> e.getDispatcher().register(net.minecraft.commands.Commands.literal("gesto").then(net.minecraft.commands.Commands.argument("gesto", com.mojang.brigadier.arguments.StringArgumentType.word())
                .then(net.minecraft.commands.Commands.argument("frase", com.mojang.brigadier.arguments.StringArgumentType.word()).executes(c -> {
                    for (var q : c.getSource().getLevel().getAllEntities()) if (q instanceof com.starkinhon.soulsend.Lutador l) {
                        com.starkinhon.poderes.combat.Fx.animation(l, "gesto." + com.mojang.brigadier.arguments.StringArgumentType.getString(c, "gesto"));
                        net.neoforged.neoforge.network.PacketDistributor.sendToPlayersTrackingEntity(l, new com.starkinhon.soulsend.Recados.Frase(l.getId(), com.mojang.brigadier.arguments.StringArgumentType.getString(c, "frase")));
                    }
                    return 1;
                })))));
        if (System.getProperty("soulsend.ringue") == null) NeoForge.EVENT_BUS.addListener((net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post e) ->
                LOG.info("[DANO] {} levou {} de {}", e.getEntity().getName().getString(), e.getNewDamage(), e.getSource().getMsgId()));
        if (FMLEnvironment.dist.isClient() && System.getProperty("soulsend.teste") != null) Cliente.liga();
    }

    private static final class Cliente {
        private static int t = -1;
        private static java.util.List<String> linhas;

        static void liga() { NeoForge.EVENT_BUS.addListener(Cliente::tick); }

        static void tick(ClientTickEvent.Pre event) {
            Minecraft mc = Minecraft.getInstance();
            mc.options.pauseOnLostFocus = false;
            if (mc.player == null || mc.level == null || mc.getOverlay() != null) return;
            if (mc.screen != null && t < 0) mc.setScreen(null);
            // com mais de um jogador, os roteiros seguem o relógio do servidor pra andarem juntos
            int gente = Integer.getInteger("soulsend.gente", 1);
            if (gente > 1) {
                long g = mc.level.getGameTime();
                if (comeco < 0) {
                    if (mc.getConnection().getOnlinePlayers().size() < gente) return;
                    comeco = (g + 139) / 100 * 100;
                }
                while (t < g - comeco) passo(mc);
            } else passo(mc);
        }
        private static long comeco = -1;
        private static void passo(Minecraft mc) {
            t++;
            try {
                if (linhas == null) linhas = java.nio.file.Files.readAllLines(java.nio.file.Path.of(System.getProperty("soulsend.teste")));
            } catch (java.io.IOException e) {
                throw new IllegalStateException(e);
            }
            for (String l : linhas) {
                String[] q = l.trim().split(" ", 3);
                if (q.length < 2 || l.startsWith("#") || Integer.parseInt(q[0]) != t) continue;
                switch (q[1]) {
                    case "foto" -> Screenshot.grab(mc.gameDirectory, q[2] + ".png", mc.getMainRenderTarget(), m -> {});
                    case "solto" -> { mc.options.enableVsync().set(false); mc.options.framerateLimit().set(260); mc.options.pauseOnLostFocus = false; }
                    case "fps" -> LOG.info("[FPS] {} {}", t, mc.getFps());
                    case "tecla" -> tecla(mc, q[2], true);
                    case "solta" -> tecla(mc, q[2], false);
                    case "olha" -> { String[] a = q[2].split(" "); mc.player.setYRot(Float.parseFloat(a[0])); mc.player.setXRot(Float.parseFloat(a[1])); }
                    case "aperta" -> mc.keyboardHandler.keyPress(mc.getWindow().getWindow(), 69, 0, 1, 0);
                    case "fim" -> mc.stop();
                    case "fecha" -> mc.setScreen(null);
                    case "limpo" -> mc.options.hideGui = !mc.options.hideGui;
                    // clica x y: na tela aberta, contado em 640x360
                    case "clica" -> { String[] a = q[2].split(" "); if (mc.screen != null) mc.screen.mouseClicked(Double.parseDouble(a[0]) * mc.getWindow().getGuiScaledWidth() / 640, Double.parseDouble(a[1]) * mc.getWindow().getGuiScaledHeight() / 360, 0); }
                    case "mouse" -> { String[] a = q[2].split(" "); if (mc.screen != null) mc.screen.mouseMoved(Double.parseDouble(a[0]) * mc.getWindow().getGuiScaledWidth() / 640, Double.parseDouble(a[1]) * mc.getWindow().getGuiScaledHeight() / 360); }
                    case "camera" -> mc.options.setCameraType(net.minecraft.client.CameraType.valueOf(q[2].toUpperCase(Locale.ROOT)));
                    default -> mc.player.connection.sendCommand(q.length > 2 ? q[1] + " " + q[2] : q[1]);
                }
            }
        }
        private static void tecla(Minecraft mc, String nome, boolean desce) {
            for (var k : mc.options.keyMappings) if (k.getName().equals(nome)) {
                k.setDown(desce);
                // com uma tela aberta, quem escuta a tecla é ela
                if (!desce && mc.screen != null) mc.screen.keyReleased(k.getKey().getValue(), 0, 0);
                if (desce) net.minecraft.client.KeyMapping.click(k.getKey());
            }
        }
    }
}
