package com.starkinhon.poderes.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;

// The flat bars of the fight on the screen: in first person the stamina and the charge (tubes on the left) and the
// guard (under the crosshair); always the ult (in place of the XP bar) and the base attack selector over the hearts.
final class Barras {
    private static final int INK = 0x0B0D12;
    private static final int WHITE = 0xF4F6FA;
    private static final int RED = 0xFF4D4D;
    private static final int TUBE_HEIGHT = 104;

    private Barras() {
    }

    static void estamina(GuiGraphics g, float shown, float trail, boolean exhausted, boolean low, float alpha) {
        int x = 22;
        int y = g.guiHeight() / 2 - TUBE_HEIGHT / 2;
        int color = exhausted ? 0xA32A2A : low ? RED : WHITE;
        tube(g, x, y, 5, alpha);
        fillUp(g, x, y, 5, trail, GuiDraw.argb(Math.round(90 * alpha), 0xFFFFFF), GuiDraw.argb(Math.round(90 * alpha), 0xFFFFFF));
        fillUp(g, x, y, 5, shown, GuiDraw.argb(Math.round(255 * alpha), color), GuiDraw.argb(Math.round(255 * alpha), GuiDraw.mix(color, INK, 0.35f)));
        for (int i = 1; i < 4; i++) {
            int my = y + TUBE_HEIGHT * i / 4;
            g.fill(x, my, x + 5, my + 1, GuiDraw.argb(Math.round(140 * alpha), INK));
        }
    }

    // colors: [dark, light]. full: fully charged and still held.
    static void carga(GuiGraphics g, float shown, boolean full, float flash, int[] colors, float alpha) {
        int x = 33;
        int y = g.guiHeight() / 2 - TUBE_HEIGHT / 2;
        float bright = Math.min(1, flash * 0.7f + (full ? 0.35f : 0));
        tube(g, x, y, 4, alpha);
        fillUp(g, x, y, 4, shown, GuiDraw.argb(Math.round(255 * alpha), GuiDraw.mix(colors[1], 0xFFFFFF, bright)),
                GuiDraw.argb(Math.round(255 * alpha), GuiDraw.mix(colors[0], 0xFFFFFF, bright * 0.6f)));
    }

    // Shrinks to the middle as the guard wears out.
    static void guarda(GuiGraphics g, float shown, int color, boolean broken, float alpha) {
        int half = 22;
        int cx = g.guiWidth() / 2;
        int y = g.guiHeight() / 2 + 12;
        g.fill(cx - half - 1, y - 1, cx + half + 1, y + 3, GuiDraw.argb(Math.round(150 * alpha), INK));
        g.fill(cx - half, y, cx + half, y + 2, GuiDraw.argb(Math.round((broken ? 150 : 40) * alpha), broken ? RED : 0xFFFFFF));
        int w = Math.round(half * Mth.clamp(shown, 0, 1));
        if (w > 0) {
            g.fill(cx - w, y, cx + w, y + 2, GuiDraw.argb(Math.round(255 * alpha), color));
        }
    }

    // Where vanilla has the XP bar, in the power's color.
    static void ult(GuiGraphics g, float value, int color) {
        int x = g.guiWidth() / 2 - 91;
        int y = g.guiHeight() - 29;
        boolean full = value >= 1;
        float pulse = full ? 0.5f + 0.5f * Mth.sin(net.minecraft.Util.getMillis() / 180f) : 0;
        g.fill(x - 1, y - 1, x + 183, y + 5, GuiDraw.argb(190, INK));
        g.fill(x, y, x + 182, y + 4, GuiDraw.argb(45, 0xFFFFFF));
        int w = Math.round(182 * value);
        if (w > 0) {
            g.fillGradient(x, y, x + w, y + 4, GuiDraw.argb(255, GuiDraw.mix(color, 0xFFFFFF, 0.35f + 0.35f * pulse)),
                    GuiDraw.argb(255, GuiDraw.mix(color, 0xFFFFFF, 0.3f * pulse)));
        }
        for (int i = 1; i < 10; i++) {
            g.fill(x + 182 * i / 10, y, x + 182 * i / 10 + 1, y + 4, GuiDraw.argb(110, INK));
        }
        Font font = Minecraft.getInstance().font;
        String text = (int) (value * 100) + "%";
        g.drawString(font, text, x + 186, y - 2, full ? 0xFFFFFFFF : 0xFFB8BEC8, true);
    }

    // A tag for each attack, the picked one lit, the others with how long they still take. Returns its top.
    static int ataques(GuiGraphics g, int foot, String[] names, int selected, float[] seconds) {
        Font font = Minecraft.getInstance().font;
        int gap = 2;
        int pad = 5;
        int total = gap * (names.length - 1);
        int[] widths = new int[names.length];
        String[] text = new String[names.length];
        for (int i = 0; i < names.length; i++) {
            String name = Component.translatable(names[i]).getString();
            text[i] = seconds[i] > 0 ? String.format(java.util.Locale.ROOT, "%.1f", seconds[i]) : name;
            widths[i] = font.width(name) + pad * 2;
            total += widths[i];
        }
        int top = foot - 13;
        int x = g.guiWidth() / 2 - total / 2;
        for (int i = 0; i < names.length; i++) {
            boolean on = i == selected;
            boolean cooling = seconds[i] > 0;
            g.fill(x, top, x + widths[i], top + 12, GuiDraw.argb(on ? 205 : 130, INK));
            if (on) {
                g.fill(x, top + 11, x + widths[i], top + 12, 0xFF000000 | (cooling ? RED : WHITE));
            }
            int color = cooling ? 0xFFFF7A7A : on ? 0xFFFFFFFF : 0xFF8E96A3;
            g.drawString(font, text[i], x + (widths[i] - font.width(text[i])) / 2, top + 2, color, false);
            x += widths[i] + gap;
        }
        return top;
    }

    private static void tube(GuiGraphics g, int x, int y, int width, float alpha) {
        g.fill(x - 1, y - 1, x + width + 1, y + TUBE_HEIGHT + 1, GuiDraw.argb(Math.round(160 * alpha), INK));
        g.fill(x, y, x + width, y + TUBE_HEIGHT, GuiDraw.argb(Math.round(30 * alpha), 0xFFFFFF));
    }

    private static void fillUp(GuiGraphics g, int x, int y, int width, float value, int top, int bottom) {
        int h = Math.round(TUBE_HEIGHT * Mth.clamp(value, 0, 1));
        if (h > 0) {
            g.fillGradient(x, y + TUBE_HEIGHT - h, x + width, y + TUBE_HEIGHT, top, bottom);
        }
    }
}
