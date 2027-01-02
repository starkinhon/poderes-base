package com.starkinhon.soulsenddev;

import java.io.PrintWriter;
import java.lang.management.ManagementFactory;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import com.starkinhon.poderes.client.teatro.Teatro;
import com.starkinhon.poderes.teatro.jogo.Atos;
import com.starkinhon.poderes.teatro.jogo.Cena;

import net.minecraft.client.Minecraft;
import net.minecraft.world.level.GameType;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

/**
 * -Pmede=<pasta>: anota quanto cada tick do servidor pensou e em que instante está cada golpe na tela, pra achar o que engasga.
 * -Plan: o mundo aberto sozinho é aberto na LAN, na porta 25565, sem pedir conta.
 */
final class Medida {
    private Medida() {}
    private static PrintWriter servidor, cliente;
    private static long cpu, hora;

    private static PrintWriter abre(String n) {
        try {
            Path p = Path.of(System.getProperty("soulsend.mede"));
            Files.createDirectories(p);
            return new PrintWriter(Files.newBufferedWriter(p.resolve(n + ".csv")), true);
        } catch (java.io.IOException e) {
            throw new IllegalStateException(e);
        }
    }
    static void liga() {
        if (System.getProperty("soulsend.mede") != null) {
            var mx = ManagementFactory.getThreadMXBean();
            servidor = abre("servidor");
            NeoForge.EVENT_BUS.addListener(EventPriority.HIGHEST, (ServerTickEvent.Pre e) -> { cpu = mx.getCurrentThreadCpuTime(); hora = System.nanoTime(); });
            NeoForge.EVENT_BUS.addListener(EventPriority.LOWEST, (ServerTickEvent.Post e) -> {
                StringBuilder s = new StringBuilder();
                for (Atos.Ato a : Atos.vivos()) s.append(a.cena.quem()).append('.').append(a.cena.golpe()).append('@').append(a.tick()).append(' ');
                servidor.printf(java.util.Locale.ROOT, "%d,%.2f,%.2f,%s%n", e.getServer().overworld().getGameTime(), (mx.getCurrentThreadCpuTime() - cpu) / 1e6, (System.nanoTime() - hora) / 1e6, s);
            });
        }
        if (FMLEnvironment.dist.isClient()) Tela.liga();
    }

    private static final class Tela {
        static void liga() {
            boolean mede = System.getProperty("soulsend.mede") != null, lan = Boolean.getBoolean("soulsend.lan");
            if (mede) { cliente = abre("tela"); Contador.liga(abre("quadros"), abre("efeitos"), abre("sons"), abre("resumo")); }
            NeoForge.EVENT_BUS.addListener(EventPriority.LOWEST, (ClientTickEvent.Post e) -> {
                Minecraft mc = Minecraft.getInstance();
                if (mc.level == null || mc.player == null) return;
                if (lan && mc.hasSingleplayerServer() && !mc.getSingleplayerServer().isPublished()) {
                    mc.getSingleplayerServer().setUsesAuthentication(false);
                    mc.getSingleplayerServer().publishServer(GameType.SURVIVAL, true, 25565);
                }
                if (!mede) return;
                try {
                    Field f = Teatro.class.getDeclaredField("ATOS");
                    f.setAccessible(true);
                    for (Object a : (List<?>) f.get(null)) {
                        Field c = a.getClass().getDeclaredField("cena"), m = a.getClass().getDeclaredField("e");
                        Method r = a.getClass().getDeclaredMethod("relogio", float.class);
                        for (var x : new java.lang.reflect.AccessibleObject[]{c, m, r}) x.setAccessible(true);
                        Cena q = (Cena) c.get(a);
                        cliente.printf(java.util.Locale.ROOT, "%d,%d,%s.%s,%.2f,%d%n", System.currentTimeMillis(), q.id(), q.quem(), q.golpe(), (double) r.invoke(a, 0f) * 20, m.get(a) == null ? 0 : 1);
                    }
                } catch (ReflectiveOperationException erro) {
                    throw new IllegalStateException(erro);
                }
            });
        }
    }
}
