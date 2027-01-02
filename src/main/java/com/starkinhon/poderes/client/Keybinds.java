package com.starkinhon.poderes.client;

import java.util.List;

import org.lwjgl.glfw.GLFW;

import com.mojang.blaze3d.platform.InputConstants;
import com.starkinhon.poderes.ModAttachments;
import com.starkinhon.poderes.combat.CombatMode;
import com.starkinhon.poderes.network.ModPayloads;
import com.starkinhon.poderes.power.Power;
import com.starkinhon.poderes.power.PowerData;
import com.starkinhon.poderes.power.Powers;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.neoforged.neoforge.network.PacketDistributor;

// The power's skills (Z, X, C, V: index in ABILITIES = ability slot; B for a fifth one; with Shift held their variants)
// and the base fighting keys: R picks the base attack (Shift + R goes back), G uses it, F holds the guard, Left Alt
// dashes, K turns combat mode on or off.
public final class Keybinds {
    private static final String CATEGORY = "key.categories.poderes";

    public static final List<KeyMapping> ABILITIES = List.of(
            key("ability_1", GLFW.GLFW_KEY_Z),
            key("ability_2", GLFW.GLFW_KEY_X),
            key("ability_3", GLFW.GLFW_KEY_C),
            key("ultimate", GLFW.GLFW_KEY_V));
    public static final KeyMapping EXTRA_ABILITY = key("ability_4", GLFW.GLFW_KEY_B);
    public static final KeyMapping CYCLE_ATTACK = key("cycle_attack", GLFW.GLFW_KEY_R);
    public static final KeyMapping USE_ATTACK = key("use_attack", GLFW.GLFW_KEY_G);
    public static final KeyMapping GUARD = key("guard", GLFW.GLFW_KEY_F);
    public static final KeyMapping DASH = key("dash", GLFW.GLFW_KEY_LEFT_ALT);
    public static final KeyMapping TOGGLE_COMBAT = key("toggle_combat", GLFW.GLFW_KEY_K);

    public static final List<KeyMapping> ALL = List.of(ABILITIES.get(0), ABILITIES.get(1), ABILITIES.get(2), ABILITIES.get(3),
            EXTRA_ABILITY, CYCLE_ATTACK, USE_ATTACK, GUARD, DASH, TOGGLE_COMBAT);

    // Whether the server was last told a skill key is down.
    private static boolean abilityHeld;
    // Whether each key was down last tick. Holding a key makes the system repeat its press; only a press of a key that
    // was up counts, so holding a key is one use, never many.
    private static final boolean[] WAS_DOWN = new boolean[8];
    private static final int EXTRA_INDEX = 4;
    private static final int TOGGLE_INDEX = 5;
    private static final int CYCLE_INDEX = 6;
    private static final int USE_INDEX = 7;

    private Keybinds() {
    }

    private static KeyMapping key(String name, int defaultKey) {
        KeyMapping host = TeclasDoAnfitriao.de.apply(name);
        return host != null ? host : new KeyMapping("key.poderes." + name, InputConstants.Type.KEYSYM, defaultKey, CATEGORY);
    }

    /** The key of a skill slot (PowerData), as the player has it set; Shift variants answer with the key alone. */
    public static String nome(int slot) {
        boolean extra = slot == PowerData.SLOT_EXTRA || slot == PowerData.SLOT_SHIFT_EXTRA;
        return (extra ? EXTRA_ABILITY : ABILITIES.get(slot % PowerData.SLOT_SHIFT)).getTranslatedKeyMessage().getString().toUpperCase(java.util.Locale.ROOT);
    }

    // A real press of the key this tick (not the system repeating it while held). The clicks are always drained.
    private static boolean pressed(KeyMapping key, int index) {
        boolean wasDown = WAS_DOWN[index];
        WAS_DOWN[index] = key.isDown();
        boolean clicked = false;
        while (key.consumeClick()) {
            clicked = true;
        }
        return clicked && !wasDown;
    }

    public static void tick() {
        Minecraft minecraft = Minecraft.getInstance();
        boolean ready = minecraft.player != null && minecraft.screen == null;
        if (minecraft.player != null && !com.starkinhon.poderes.power.Anfitriao.atual.nosso(minecraft.player)) {
            // the keys are the host's now: nothing is read, and what was held counts as let go
            for (int i = 0; i < WAS_DOWN.length; i++) {
                WAS_DOWN[i] = true;
            }
            if (abilityHeld && minecraft.getConnection() != null) {
                abilityHeld = false;
                PacketDistributor.sendToServer(new ModPayloads.AbilityHold(false));
            }
            BaseAttacks.holdKey(false);
            return;
        }
        // Down before the use, so a charged skill knows the key is held from its first tick.
        boolean held = ready && (EXTRA_ABILITY.isDown() || ABILITIES.stream().anyMatch(KeyMapping::isDown));
        if (held != abilityHeld && minecraft.getConnection() != null) {
            abilityHeld = held;
            PacketDistributor.sendToServer(new ModPayloads.AbilityHold(held));
        }
        Power power = ready ? Powers.get(minecraft.player.getData(ModAttachments.POWER).power) : null;
        boolean shift = power != null && minecraft.options.keyShift.isDown();
        for (int key = 0; key < ABILITIES.size(); key++) {
            if (pressed(ABILITIES.get(key), key) && ready) {
                PacketDistributor.sendToServer(new ModPayloads.UseAbility(power == null ? key : power.keySlot(key, shift)));
            }
        }
        if (pressed(EXTRA_ABILITY, EXTRA_INDEX) && ready) {
            PacketDistributor.sendToServer(new ModPayloads.UseAbility(power == null ? PowerData.SLOT_EXTRA : power.keySlot(4, shift)));
        }
        boolean fighter = ready && CombatMode.fighter(minecraft.player);
        if (pressed(TOGGLE_COMBAT, TOGGLE_INDEX) && fighter) {
            PacketDistributor.sendToServer(new ModPayloads.ToggleCombat());
        }
        if (pressed(CYCLE_ATTACK, CYCLE_INDEX) && fighter) {
            BaseAttacks.cycle(minecraft.options.keyShift.isDown());
        }
        // Down before the use, so the server already knows the key is held when the attack starts.
        BaseAttacks.holdKey(fighter && USE_ATTACK.isDown());
        if (pressed(USE_ATTACK, USE_INDEX) && fighter) {
            BaseAttacks.use();
        }
    }
}
