package com.starkinhon.soulsend.cliente;

import org.lwjgl.glfw.GLFW;

import com.mojang.blaze3d.platform.InputConstants;
import com.starkinhon.poderes.ModAttachments;
import com.starkinhon.poderes.client.PunchInput;
import com.starkinhon.soulsend.Apertos;
import com.starkinhon.soulsend.Grupo;
import com.starkinhon.soulsend.Mini;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.event.InputEvent;

/**
 * As teclas do mini machado: H chama ou puxa de volta, Shift+H devolve, e segurar o botão esquerdo olhando pra um aliado dá pra ele.
 * <p>Segurar o esquerdo também é o combo de socos. O que separa os dois é onde o botão desceu: em cima de um aliado, com o mini na mão, é
 * entrega, e nenhum soco sai até soltar; em qualquer outro lugar é combo, mesmo que um aliado passe na frente depois.
 */
final class TeclaMini {
    private TeclaMini() {}
    static final KeyMapping H = new KeyMapping("key.soulsend.mini", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_H, "key.categories.soulsend");
    /** Ticks de botão segurado até ele largar o machado. */
    private static final int SEGURA = 7;
    private static int conta, fora;
    private static boolean embaixo, dando;
    private static Player pra;

    private static String poder(LocalPlayer p) { return p.getData(ModAttachments.POWER).power; }
    static boolean clarao(LocalPlayer p) { return poder(p).equals("clarao"); }
    /** O aliado na mira, se ele tem o mini pra dar; é também o que a tela mostra. */
    static Player alvo(Minecraft mc) {
        LocalPlayer p = mc.player;
        if (p == null || mc.level == null || p.isSpectator() || Grupo.meus.isEmpty() || !clarao(p) || !Mini.comigo(p)) return null;
        Vec3 olho = p.getEyePosition(), d = p.getLookAngle();
        Player melhor = null;
        double menor = 1e9;
        for (Player q : mc.level.players()) {
            if (q == p || !q.isAlive() || q.isSpectator() || !Grupo.meus.contains(q.getGameProfile().getName())) continue;
            Vec3 v = q.position().add(0, q.getBbHeight() / 2, 0).subtract(olho);
            double reto = v.dot(d), lado = v.cross(d).length();
            if (reto <= 0 || reto > 24 || lado > .9 + reto * .02 || lado >= menor || !p.hasLineOfSight(q)) continue;
            menor = lado;
            melhor = q;
        }
        return melhor;
    }
    /** Quanto falta pra largar, de 0 a 1. */
    static double enche() { return dando ? Math.min(1, conta / (double) SEGURA) : 0; }

    static void registra() { PunchInput.busy = () -> dando; }
    static void clique(InputEvent.InteractionKeyMappingTriggered e) {
        if (!e.isAttack()) return;
        Minecraft mc = Minecraft.getInstance();
        if (!dando && !PunchInput.continuing && !embaixo && alvo(mc) instanceof Player q) {
            dando = true;
            pra = q;
            conta = fora = 0;
        }
        if (!dando) return;
        e.setCanceled(true);
        e.setSwingHand(false);
    }
    static void tick(Minecraft mc) {
        boolean chama = false;
        while (H.consumeClick()) chama = true;
        if (chama && mc.player != null && mc.screen == null && !mc.player.isSpectator() && clarao(mc.player)) Apertos.mini(mc.options.keyShift.isDown() ? 1 : 0, -1);
        embaixo = mc.player != null && mc.screen == null && mc.options.keyAttack.isDown();
        if (!dando) return;
        if (!embaixo) {
            dando = false;
            return;
        }
        if (pra == null) return;
        // a mira pode escorregar um instante
        if (alvo(mc) == pra) fora = 0;
        else if (++fora > 4) pra = null;
        if (pra != null && ++conta >= SEGURA) {
            Apertos.mini(2, pra.getId());
            pra = null;
        }
        if (pra == null) conta = 0;
    }
}
