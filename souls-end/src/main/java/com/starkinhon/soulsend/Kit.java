package com.starkinhon.soulsend;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.network.PacketDistributor;

/** No cliente: o que este jogador sabe dos kits roubados e de quem está sem as técnicas. */
public final class Kit {
    private Kit() {}

    public static List<String> meus = List.of();
    private record Selado(long ate, String nome) {}
    private static final Map<Integer, Selado> SELADOS = new HashMap<>();
    /** O roubo que está acontecendo: de quem, de que personagem e desde quando. */
    public static String rouboDe = "", rouboNome = "";
    public static long rouboEm;
    /** De quem foi o último roubo, pra contagem na tela do Fim. */
    private static String ultimo = "";

    static void selo(Level l, int quem, int ticks) {
        Entity e = l.getEntity(quem);
        if (ticks <= 0) SELADOS.remove(quem);
        else SELADOS.put(quem, new Selado(l.getGameTime() + ticks, e == null ? "" : e.getName().getString()));
    }
    static void roubo(Level l, String nome, String dono) {
        rouboDe = dono;
        if (!dono.isEmpty()) {
            rouboNome = ultimo = nome;
            rouboEm = l.getGameTime();
        }
    }
    /** Segundos que faltam pra essa pessoa recuperar as técnicas; 0 = está com elas. */
    public static double falta(Entity e) {
        Selado s = SELADOS.get(e.getId());
        return s == null ? 0 : Math.max(0, (s.ate - e.level().getGameTime()) / 20.);
    }
    /** Pra tela do Fim: quem ele roubou por último e quanto falta; null = já passou. */
    public static String espera(Level l) {
        for (Selado s : SELADOS.values()) if (s.nome.equals(ultimo) && s.ate > l.getGameTime()) return s.nome + "|" + (s.ate - l.getGameTime() + 19) / 20;
        return null;
    }
    public static void usa(String kit) { PacketDistributor.sendToServer(new Recados.TrocaKit(kit, false)); }
    public static void joga(String kit) { PacketDistributor.sendToServer(new Recados.TrocaKit(kit, true)); }
    /** No cliente: a Recusa já foi usada nesta luta. */
    static boolean recusou;
    /** No cliente: a tecla da explosão evasiva agora é a da Recusa. */
    public static boolean naRecusa(net.minecraft.world.entity.player.Player p) { return !recusou && p.getHealth() <= p.getMaxHealth() * Casca.NO_FIM && p.getData(com.starkinhon.poderes.ModAttachments.POWER).power.equals("fim"); }
    public static void esquece() {
        recusou = false;
        meus = List.of();
        SELADOS.clear();
        rouboDe = ultimo = "";
    }
}
