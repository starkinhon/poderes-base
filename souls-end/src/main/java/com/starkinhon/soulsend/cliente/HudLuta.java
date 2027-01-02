package com.starkinhon.soulsend.cliente;

import static com.starkinhon.soulsend.cliente.Papel.*;

import com.starkinhon.poderes.ModAttachments;
import com.starkinhon.poderes.client.Keybinds;
import com.starkinhon.poderes.power.PowerData;
import com.starkinhon.soulsend.Dupla;
import com.starkinhon.soulsend.Kit;
import com.starkinhon.soulsend.Mini;
import com.starkinhon.soulsend.cliente.Elencado.Golpe;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.client.event.RenderGuiLayerEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;

/**
 * As teclas dos golpes, à direita: cada uma é a foto do próprio golpe. Com Shift a ficha vira pro golpe de trás, e na recarga a cor volta
 * de baixo pra cima. Embaixo, a ult no lugar da barra de experiência.
 */
final class HudLuta {
    private HudLuta() {}
    private static final int[] SLOTS = {0, 1, 2, 7, 3}, VIRADO = {8, 9, 10, 12, 11}, APAGADA = {70, 68, 80};
    private static final int[] ANTES = new int[PowerData.SLOT_COUNT], TOTAL = new int[PowerData.SLOT_COUNT];
    private static final java.util.Set<String> NO_DUELO = java.util.Set.of("hotbar", "player_health", "armor_level", "food_level", "vehicle_health", "air_level", "experience_bar", "experience_level", "jump_meter", "selected_item_name", "base_attacks", "stamina_bar");
    private static boolean shift;
    private static double virou = -9999, usou = -9999;
    private static int qual = -1;

    private static Elencado meu(Minecraft mc) { return mc.player == null || mc.player.isSpectator() ? null : Elencado.de(mc.player.getData(ModAttachments.POWER).power); }

    static void desenha(GuiGraphics g, DeltaTracker d) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.options.hideGui) return;
        Elencado c = meu(mc);
        if (c == null) {
            if (!Dupla.junto() && mc.screen == null && !mc.player.isSpectator() && mc.player.getData(ModAttachments.POWER).power.isEmpty()) {
                Papel p = new Papel(g, false);
                p.escreve(Component.translatable("soulsend.tela.dica", NoCliente.TELA.getTranslatedKeyMessage()).getString(), p.w / 2, p.h / 2 + 24, BRANCO, 0, .9, TINTA);
                p.fim();
            }
            return;
        }
        if (HudDuelo.naTela()) return;
        PowerData dados = mc.player.getData(ModAttachments.POWER);
        int[][] r = c.cor();
        Papel p = new Papel(g, false);
        boolean agora = mc.screen == null && mc.options.keyShift.isDown();
        if (agora != shift) {
            shift = agora;
            virou = p.t;
        }
        for (int i = 0; i < ANTES.length; i++) {
            int q = dados.cooldowns[i];
            if (q > ANTES[i] + 1) {
                TOTAL[i] = q;
                if (q < PowerData.SPENT / 2 && c.golpe(i) != null && Kit.falta(mc.player) <= 0) {
                    usou = p.t;
                    qual = i;
                }
            }
            ANTES[i] = q;
        }
        double vv = lim((p.t - virou) / 220), cs = Math.max(.06, Math.abs(Math.cos(vv * Math.PI))), ult = lim(dados.ult / PowerData.MAX_ULT), y = Math.max(22, p.h / 2 - 88), x1 = p.w - 9;
        boolean lado = vv < .5 ? !shift : shift;
        p.escreve(c.nome().getString(), x1, y - 19, BRANCO, 1, 1, TINTA);
        // durante o roubo, cada tecla troca de dono na hora em que a técnica chega
        Elencado deles = Kit.rouboDe.isEmpty() ? null : Elencado.de("fim_" + Kit.rouboDe);
        double cena = (mc.level.getGameTime() - Kit.rouboEm + d.getGameTimeDeltaPartialTick(false)) / 20;
        if (deles == c) deles = null;
        for (int i = 0; i < 5; i++) {
            double ha = deles == null ? -1 : chegou(deles, SLOTS[i], cena), hb = deles == null ? -1 : chegou(deles, VIRADO[i], cena);
            Golpe a = (ha >= 0 ? deles : c).golpe(SLOTS[i]), b = soComMini(c, VIRADO[i]) && !Mini.comigo(mc.player) ? null : (hb >= 0 ? deles : c).golpe(VIRADO[i]), q = lado && b != null ? b : a;
            // com a vida no fim, a tecla da ult do Fim vira a Recusa, com ou sem Shift apertado, e o nome fica escrito
            boolean recusa = i == 4 && Kit.naRecusa(mc.player);
            if (recusa) q = b = c.golpes().get(c.golpes().size() - 1);
            double brilho = ha >= 0 && hb >= 0 ? Math.min(ha, hb) : Math.max(ha, hb);
            if (q == null) continue;
            boolean ul = i == 4, daUlt = ul && q == a && !dados.noCooldown;
            double t = ul ? 36 : 27, x = x1 - t - (ul ? 0 : 4.5), w = t * (b != null ? cs : 1), x0 = x + (t - w) / 2;
            int f = recusa ? 0 : dados.cooldowns[q.slot()];
            boolean gasta = f > PowerData.SPENT / 2, ok = f <= 0 && (!daUlt || ult >= 1);
            double falta = f <= 0 ? 0 : gasta ? 1 : lim((double) f / Math.max(1, TOTAL[q.slot()])), apaga = daUlt && ult < 1 ? Math.max(1 - ult, falta) : falta;
            p.cx(TINTA, x0 - 2.4, y - 2.4, w + 4.8, t + 4.8);
            p.cx(!ok ? APAGADA : ul ? mist(r[5], BRANCO, .5 + .5 * Math.sin(p.t / 160)) : r[5], x0 - 1.4, y - 1.4, w + 2.8, t + 2.8);
            p.img(q.icone(), x0, y, w, t, 1);
            if (brilho >= 0 && brilho < .5) p.cx(mist(BRANCO, r[5], brilho * 2), x0 - 1.4, y - 1.4, w + 2.8, t + 2.8, 1 - brilho * 2);
            if (apaga > 0) {
                p.cx(TINTA, x0, y, w, t * apaga, .8);
                if (!gasta) p.cx(r[6], x0, y + t * apaga, w, .8);
                if (w > t * .7 && !gasta) p.escreve(falta > 0 ? (f + 19) / 20 + "" : (int) (ult * 100) + "%", x + t / 2 + .5, y + t / 2 - 3.5, BRANCO, 0, 1, TINTA);
            }
            String tecla = (recusa ? "Shift+" : "") + Keybinds.nome(SLOTS[i]);
            double lt = Math.max(13, p.larg(tecla) + 7), kx = x - 2 - lt;
            p.tecla(tecla, kx, y + t / 2 - 7, ok ? PAPEL : CINZA);
            if (b != null) {
                double m = kx + lt / 2 - 3;
                p.cx(TINTA, m, y + t / 2 + 9, 6.5, 5);
                for (int j = 0; j < 3; j++) p.cx(lado ? r[5] : PAPEL, m + 2.7 - j, y + t / 2 + 9.8 + j, 1.2 + j * 2, 1);
            }
            if (recusa || shift && b != null && vv > .6 || qual == q.slot() && p.t - usou < 900) {
                String n = q.nome().getString();
                double lw = p.larg(n) + 12;
                p.cx(TINTA, kx - 6 - lw, y + t / 2 - 7, lw, 14, .85);
                p.escreve(n, kx - 12, y + t / 2 - 3.4, BRANCO, 1, 1);
            }
            y += t + 8;
        }
        // o mini machado: o H do Clarão, ou o TAB de quem recebeu
        boolean dele = TeclaMini.clarao(mc.player);
        if (dele || Roda.comMini(mc)) {
            Golpe q = dele ? c.golpe(Golpe.MINI) : Elencado.de(Mini.noKit(c.id()) ? Mini.sem(c.id()) : "mini_" + (c.id().startsWith("fim") ? "fim" : c.id())).golpe(0);
            String tecla = (dele ? TeclaMini.H : Roda.TAB).getTranslatedKeyMessage().getString().toUpperCase(java.util.Locale.ROOT);
            double t = 21, x = x1 - t - 7.5, lt = Math.max(13, p.larg(tecla) + 7);
            boolean tem = Mini.comigo(mc.player);
            p.cx(TINTA, x - 2.4, y - 2.4, t + 4.8, t + 4.8);
            p.cx(dele && tem ? mist(r[5], BRANCO, .5 + .5 * Math.sin(p.t / 400)) : r[5], x - 1.4, y - 1.4, t + 2.8, t + 2.8);
            p.img(q.icone(), x, y, t, t, 1);
            p.tecla(tecla, x - 2 - lt, y + t / 2 - 7, PAPEL);
        }
        if (TeclaMini.alvo(mc) instanceof net.minecraft.world.entity.player.Player q && mc.screen == null) {
            String n = Component.translatable("soulsend.mini.da", mc.options.keyAttack.getTranslatedKeyMessage(), q.getGameProfile().getName()).getString();
            double lw = p.larg(n) + 12, x = p.w / 2 - lw / 2, yy = p.h / 2 + 22;
            p.cx(TINTA, x, yy, lw, 14, .8);
            p.cx(r[4], x, yy + 12, lw * TeclaMini.enche(), 2);
            p.escreve(n, p.w / 2, yy + 3, BRANCO, 0, 1);
        }
        // quem está sem as técnicas: eu, ou quem eu roubei
        double eu = Kit.falta(mc.player);
        String deQuem = eu > 0 ? null : Kit.espera(mc.level), s = eu > 0 ? Component.translatable("soulsend.fim.sem_voce", (int) Math.ceil(eu)).getString() : deQuem == null ? null : Component.translatable("soulsend.fim.sem", (Object[]) deQuem.split("\\|")).getString();
        if (s != null) {
            double lw = p.larg(s) + 12, x = x1 - p.larg(c.nome().getString()) - 10, yy = Math.max(22, p.h / 2 - 88) - 22;
            p.cx(TINTA, x - lw, yy, lw, 14, .85);
            p.cx(eu > 0 ? new int[]{255, 92, 84} : r[5], x - lw, yy, 2, 14);
            p.escreve(s, x - 5, yy + 3.6, BRANCO, 1, 1);
        }
        p.fim();
    }

    /** Os Shifts do Vanguarda só existem com o mini machado junto do escudo. */
    private static boolean soComMini(Elencado c, int slot) { return Mini.sem(c.id()).equals("vanguarda") && slot >= PowerData.SLOT_SHIFT; }

    /** Há quantos segundos a técnica dessa tecla chegou; -1 = ainda não, ou ele não tem nada nessa tecla. */
    private static double chegou(Elencado deles, int slot, double cena) {
        int n = 0;
        for (int i = 0; i < deles.golpes().size(); i++) {
            Golpe g = deles.golpes().get(i);
            // as lâminas do Trapaceiro são uma técnica só nas duas teclas
            boolean mesma = i > 0 && deles.golpes().get(i - 1).arte().equals(g.arte());
            if (!mesma && i > 0) n++;
            if (g.slot() == slot && !g.segura()) return cena >= Golpe.chega(n) ? cena - Golpe.chega(n) : -1;
        }
        return -1;
    }

    /** A barra da ult fica no lugar da de experiência, com ou sem modo de combate. */
    static void camada(RenderGuiLayerEvent.Pre e) {
        // no duelo a tela é só dele
        if (HudDuelo.naTela() && NO_DUELO.contains(e.getName().getPath())) {
            e.setCanceled(true);
            return;
        }
        // o TAB do Fim é a roda das técnicas, não a lista de jogadores
        if (e.getName().equals(VanillaGuiLayers.TAB_LIST) && (Roda.minha() || Roda.comMini(Minecraft.getInstance()))) {
            e.setCanceled(true);
            return;
        }
        boolean barra = e.getName().equals(VanillaGuiLayers.EXPERIENCE_BAR);
        if (!barra && !e.getName().equals(VanillaGuiLayers.EXPERIENCE_LEVEL)) return;
        Minecraft mc = Minecraft.getInstance();
        Elencado c = meu(mc);
        if (c == null || mc.options.hideGui) return;
        e.setCanceled(true);
        if (!barra || mc.gameMode == null || !mc.gameMode.hasExperience()) return;
        Papel p = new Papel(e.getGuiGraphics(), false);
        int[][] r = c.cor();
        double x = p.w / 2 - 91, y = p.h - 29, u = lim(mc.player.getData(ModAttachments.POWER).ult / PowerData.MAX_ULT);
        p.cx(TINTA, x - 1, y, 184, 5);
        p.cx(new int[]{52, 50, 62}, x, y + 1, 182, 3);
        p.cx(u >= 1 ? mist(r[4], BRANCO, .25 + .25 * Math.sin(p.t / 160)) : r[4], x, y + 1, 182 * u, 3);
        p.cx(r[6], x, y + 1, 182 * u, 1);
        p.fim();
    }
}
