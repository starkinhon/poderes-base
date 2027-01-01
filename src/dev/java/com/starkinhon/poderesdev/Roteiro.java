package com.starkinhon.poderesdev;

import java.util.List;
import java.util.Locale;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;
import com.starkinhon.poderes.ModAttachments;
import com.starkinhon.poderes.client.Keybinds;
import com.starkinhon.poderes.dummy.TrainingDummy;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import net.neoforged.neoforge.client.event.ClientTickEvent;

// The test script: keys by tick, a line in the log for each step, and screenshots in run/<client>/screenshots.
public final class Roteiro {
    private static final Logger LOG = LogUtils.getLogger();
    private static int t = -1;

    static void tick(ClientTickEvent.Pre event) {
        Minecraft mc = Minecraft.getInstance();
        mc.options.pauseOnLostFocus = false;
        if (mc.player == null || mc.level == null || mc.getOverlay() != null) {
            return;
        }
        if (mc.screen != null && t < 0) {
            mc.setScreen(null);
        }
        t++;
        if (t == 50) {
            // -Pteste=595 skips straight to that tick, combat mode on
            int from = Integer.getInteger("poderes.teste", 0);
            if (from > 50) {
                click(Keybinds.TOGGLE_COMBAT);
                t = from;
            }
        }
        var o = mc.options;
        switch (t) {
            case 1 -> mc.options.renderDistance().set(6);
            case 40 -> say("parado");
            case 50 -> click(Keybinds.TOGGLE_COMBAT);
            case 60 -> say("combate ligado");
            case 64, 72, 80, 88, 96, 104, 112 -> click(o.keyAttack);
            case 67 -> shot("combo1");
            case 75 -> shot("combo2");
            case 99 -> shot("combo5");
            case 105 -> say("combo");
            case 150 -> { cmd("tp @e[type=poderes:dummy] 0.5 -60 3.5 180 0"); cmd("tp @s 0.5 -60 0.5 0 5"); }
            case 155 -> click(Keybinds.CYCLE_ATTACK);
            case 160 -> down(Keybinds.USE_ATTACK);
            case 178 -> shot("forte_carga");
            case 200 -> up(Keybinds.USE_ATTACK);
            case 202 -> shot("forte_golpe1");
            case 204 -> shot("forte_golpe2");
            case 206 -> { shot("forte_golpe3"); say("forte saiu"); }
            case 209 -> shot("forte_voo");
            case 220 -> { say("forte"); shot("parede"); }
            case 260 -> { cmd("tp @e[type=poderes:dummy] 0.5 -60 3.5 180 0"); cmd("tp @s 0.5 -60 0.5 0 5"); }
            case 265 -> click(Keybinds.CYCLE_ATTACK);
            case 270 -> down(Keybinds.USE_ATTACK);
            case 285 -> shot("barragem");
            case 310 -> { up(Keybinds.USE_ATTACK); say("barragem"); }
            case 350 -> cmd("tp @s 0.5 -60 -14.5 0 0");
            case 352 -> { cmd("tp @e[type=poderes:dummy] 0.5 -60 3.5 180 0"); say("antes do teleporte"); }
            case 356 -> click(o.keySprint);
            case 360 -> click(o.keySprint);
            case 370 -> { say("depois do teleporte"); shot("teleporte"); }
            case 380 -> cmd("tp @s 0.5 -60 0.5 0 0");
            case 384 -> { down(o.keyUp); click(Keybinds.DASH); }
            case 388 -> up(o.keyUp);
            case 392 -> say("dash");
            case 420 -> { down(o.keyDown); down(o.keyJump); }
            case 423 -> { up(o.keyDown); up(o.keyJump); shot("esquiva"); }
            case 428 -> say("esquiva no ar");
            case 450 -> down(o.keyJump);
            case 452 -> up(o.keyJump);
            case 457 -> down(o.keyJump);
            case 459 -> { up(o.keyJump); say("pulo duplo"); }
            case 462 -> say("pulo duplo subindo");
            case 490 -> { cmd("summon poderes:dummy_attacker 3.5 -60 0.5"); cmd("kill @e[type=poderes:dummy]"); cmd("tp @s 1.5 -60 0.5 -90 5"); }
            case 500 -> down(Keybinds.GUARD);
            case 530 -> { shot("guarda"); say("guarda"); }
            case 590 -> { up(Keybinds.GUARD); cmd("kill @e[type=poderes:dummy_attacker]"); cmd("tp @s 0.5 -60 0.5 0 20"); }
            case 610 -> down(o.keyShift);
            case 614 -> down(o.keyJump);
            case 634 -> shot("super_pulo_carga");
            case 650 -> { up(o.keyJump); up(o.keyShift); }
            case 665 -> { say("super pulo"); shot("super_pulo"); }
            case 690 -> o.setCameraType(net.minecraft.client.CameraType.FIRST_PERSON);
            case 760 -> { say("caiu"); shot("primeira_pessoa"); }
            case 775 -> { if (Integer.getInteger("poderes.teste", 0) > 50) { LOG.info("[ROTEIRO] FIM"); mc.stop(); return; } o.setCameraType(net.minecraft.client.CameraType.THIRD_PERSON_BACK); cmd("tp @s 0.5 -60 0.5 0 5"); cmd("summon poderes:dummy 0.5 -60 2.5"); }
            case 785 -> down(Keybinds.GUARD);
            case 792 -> click(o.keyAttack);
            case 796 -> up(Keybinds.GUARD);
            case 802 -> { shot("agarrao"); say("agarrao"); }
            case 815 -> { shot("arremesso"); say("arremesso"); }
            case 850 -> { cmd("kill @e[type=poderes:dummy]"); cmd("summon poderes:dummy 0.5 -60 9.5"); cmd("tp @s 0.5 -60 0.5 0 5"); click(Keybinds.CYCLE_ATTACK); }
            case 860 -> { click(Keybinds.USE_ATTACK); say("vai dash ataque"); }
            case 866 -> shot("dash_ataque");
            case 885 -> say("dash ataque");
            case 900 -> cmd("poderes tier 0");
            case 905 -> cmd("poderes semrecarga true");
            case 910 -> { say("tier 0"); click(o.keyAttack); }
            // -Pteste=1000: the example addon (exemplo-addon), its jar in run/client/mods and run/server/mods
            case 1005 -> { cmd("poderes escolher exemplo"); cmd("poderes tier 3"); cmd("tp @s 0.5 -60 0.5 0 5"); cmd("tp @e[type=poderes:dummy,limit=1] 0.5 -60 4.5 180 0"); }
            case 1010 -> o.setCameraType(net.minecraft.client.CameraType.THIRD_PERSON_BACK);
            case 1020 -> { say("addon: antes do Z"); click(Keybinds.ABILITIES.get(0)); }
            case 1023 -> shot("addon1");
            case 1025 -> shot("addon2");
            case 1028 -> shot("addon3");
            case 1030 -> say("addon: depois do Z");
            // the big effect of the addon (X), by day and then by night
            case 1040 -> { cmd("poderes semrecarga true"); cmd("time set noon"); cmd("tp @s 0.5 -60 0.5 0 10"); cmd("tp @e[type=poderes:dummy,limit=1] 0.5 -60 9.5 180 0"); }
            case 1042 -> mc.reloadResourcePacks();
            case 1050 -> { say("addon: antes do X"); click(Keybinds.ABILITIES.get(1)); }
            case 1066 -> shot("estrela1");
            case 1076 -> shot("estrela2");
            case 1080 -> shot("estrela3");
            case 1084 -> shot("estrela4");
            case 1115 -> { shot("estrela5_fim"); say("addon: depois do X"); cmd("time set midnight"); cmd("tp @e[type=poderes:dummy,limit=1] 0.5 -60 9.5 180 0"); }
            case 1125 -> click(Keybinds.ABILITIES.get(1));
            case 1151 -> shot("estrela6_noite");
            case 1157 -> shot("estrela7_noite");
            case 1195 -> { LOG.info("[ROTEIRO] FIM"); mc.stop(); }
            case 915 -> { LOG.info("[ROTEIRO] FIM"); mc.stop(); }
            default -> {
            }
        }
    }

    private static void say(String step) {
        var p = Minecraft.getInstance().player;
        var d = p.getData(ModAttachments.POWER);
        StringBuilder who = new StringBuilder();
        for (var e : Minecraft.getInstance().level.entitiesForRendering()) {
            if (e instanceof TrainingDummy) {
                who.append(String.format(Locale.ROOT, " %s@%.1f,%.1f,%.1f", e.getName().getString(), e.getX(), e.getY(), e.getZ()));
            }
        }
        LOG.info("[ROTEIRO] t={} {} | pos={} vel={} vida={}/{} combate={} estamina={}/{} tier={} recargas={} |{}", t, step,
                String.format(Locale.ROOT, "%.1f,%.1f,%.1f", p.getX(), p.getY(), p.getZ()), p.getDeltaMovement(), p.getHealth(), p.getMaxHealth(),
                d.combat, d.stamina, d.staminaMax, d.tier, java.util.Arrays.toString(d.cooldowns), who);
    }

    private static void cmd(String c) {
        Minecraft.getInstance().player.connection.sendCommand(c);
    }

    private static void click(KeyMapping k) {
        KeyMapping.click(k.getKey());
    }

    private static void down(KeyMapping k) {
        KeyMapping.click(k.getKey());
        k.setDown(true);
    }

    private static void up(KeyMapping k) {
        k.setDown(false);
    }

    private static void shot(String name) {
        Minecraft mc = Minecraft.getInstance();
        mc.execute(() -> Screenshot.grab(mc.gameDirectory, name + ".png", mc.getMainRenderTarget(), m -> {
        }));
    }

    private Roteiro() {
    }
}
