package com.starkinhon.poderes.client;

import com.starkinhon.poderes.ModAttachments;
import com.starkinhon.poderes.network.ModPayloads;
import com.starkinhon.poderes.power.PowerData;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.network.PacketDistributor;

// The base attack selector, every power has it: Dash Attack (see combat/DashAttack), Ataque Forte (charges while G is
// held) and Ataque de barragem (lasts longer while G is held). R picks the next one (Shift + R the one before), G uses;
// using one starts combat mode. Drawn above the
// hearts and food (and the held item's name), over the hotbar: a tag for each one, the picked one open with its name (Barras).
public final class BaseAttacks {
    // The ability slot each one uses.
    private static final int[] SLOTS = {PowerData.SLOT_DASH_ATTACK, PowerData.SLOT_STRONG, PowerData.SLOT_BARRAGE};
    private static final String[] NAMES = {"hud.poderes.dash", "hud.poderes.forte", "hud.poderes.barragem"};

    private static int selected = 0;
    private static boolean heldSent = false;
    // The top of the selector, the highest thing of the bottom stack, from the last frame (MIN_VALUE when it
    // was not drawn). StatusBars lifts vanilla's action bar message above it.
    static int stackTop = Integer.MIN_VALUE;

    private BaseAttacks() {
    }

    public static void cycle(boolean back) {
        selected = Math.floorMod(selected + (back ? -1 : 1), SLOTS.length);
    }

    public static void use() {
        PacketDistributor.sendToServer(new ModPayloads.UseAbility(SLOTS[selected]));
    }

    // Tells the server when the use key goes down or up, so a held Forte charges and a held Barragem lasts longer.
    public static void holdKey(boolean down) {
        if (down != heldSent && Minecraft.getInstance().getConnection() != null) {
            heldSent = down;
            PacketDistributor.sendToServer(new ModPayloads.AttackHold(down));
        }
    }

    public static void render(GuiGraphics graphics, DeltaTracker deltaTracker) {
        stackTop = Integer.MIN_VALUE;
        Minecraft minecraft = Minecraft.getInstance();
        var player = minecraft.player;
        if (minecraft.options.hideGui || player == null || player.isSpectator()) {
            return;
        }
        PowerData data = player.getData(ModAttachments.POWER);
        if (!com.starkinhon.poderes.combat.CombatMode.fighter(player)) {
            return;
        }
        Font font = minecraft.font;
        int center = graphics.guiWidth() / 2;
        // Right above whichever side of the status bars stands taller (hearts and armor on the left, food and air on the
        // right). The held item's name, which vanilla shows there, goes above this stack instead (Stark 2026-11-22).
        // leftHeight/rightHeight point at the next free row, 10 px above the last drawn one.
        int foot = graphics.guiHeight() - Math.max(minecraft.gui.leftHeight, minecraft.gui.rightHeight) + 7;
        float[] seconds = new float[SLOTS.length];
        for (int i = 0; i < SLOTS.length; i++) {
            seconds[i] = data.cooldowns[SLOTS[i]] / 20f;
        }
        stackTop = Barras.ataques(graphics, foot, NAMES, selected, seconds);
        itemName(graphics, font, minecraft, center, stackTop);
    }

    // True while this stack sits over the status bars: vanilla's held item name is cancelled (StatusBars) and drawn
    // above the stack by itemName, as vanilla draws it (rarity color, italic when renamed, fading out).
    static boolean movesItemName() {
        return stackTop != Integer.MIN_VALUE;
    }

    private static void itemName(GuiGraphics graphics, Font font, Minecraft minecraft, int center, int above) {
        net.minecraft.client.gui.Gui gui = minecraft.gui;
        net.minecraft.world.item.ItemStack stack = gui.lastToolHighlight;
        if (gui.toolHighlightTimer <= 0 || stack.isEmpty()) {
            return;
        }
        net.minecraft.network.chat.MutableComponent text = Component.empty().append(stack.getHoverName()).withStyle(stack.getRarity().color());
        if (stack.has(net.minecraft.core.component.DataComponents.CUSTOM_NAME)) {
            text.withStyle(net.minecraft.ChatFormatting.ITALIC);
        }
        int alpha = Math.min(255, (int) (gui.toolHighlightTimer * 256f / 10f));
        if (alpha <= 0) {
            return;
        }
        int w = font.width(text);
        int x = center - w / 2;
        int y = above - font.lineHeight - 4;
        graphics.fill(x - 2, y - 2, x + w + 2, y + font.lineHeight + 2, minecraft.options.getBackgroundColor(0));
        graphics.drawString(font, text, x, y, 0xFFFFFF | alpha << 24, true);
    }
}
