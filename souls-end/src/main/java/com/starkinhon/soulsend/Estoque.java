package com.starkinhon.soulsend;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import com.starkinhon.poderes.ModAttachments;
import com.starkinhon.poderes.power.Power;
import com.starkinhon.poderes.power.PowerData;
import com.starkinhon.poderes.power.PowerLogic;
import com.starkinhon.poderes.power.Powers;
import com.starkinhon.poderes.teatro.jogo.Atos;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.network.PacketDistributor;

/**
 * As técnicas que o Fim roubou. Cada kit é um poder à parte ("fim_clarao"), com os golpes do dono; trocar de kit é trocar de poder, e a
 * recarga de cada um continua correndo enquanto ele usa outro.
 */
public final class Estoque {
    private Estoque() {}

    /** Os donos, na ordem da roda e da prévia. */
    public static final List<String> DONOS = List.of("clarao", "mestre", "vanguarda", "dama", "trapaceiro");
    private static final String GUARDADO = "soulsend.estoque";
    /** Quanto tempo o dono fica sem as técnicas depois do roubo. */
    static final int PRAZO = 400;

    static void registra() {
        for (String d : DONOS) {
            Power p = Powers.get(d), fim = Powers.get("fim");
            Powers.register(new Power("fim_" + d, fim.color(), fim.meleeMultiplier(), p.abilities(), d.equals("vanguarda") ? List.of() : p.shiftAbilities())); // os Shifts do Vanguarda pedem o mini machado do Clarão
        }
    }
    public static boolean ehFim(String poder) { return poder.equals("fim") || poder.startsWith("fim_"); }
    static boolean ehFim(LivingEntity e) { return ehFim(Mini.sem(e.getData(ModAttachments.POWER).power)); }
    /** O kit roubado que está nas teclas; "" = o dele mesmo. */
    public static String ativo(String poder) { return poder.startsWith("fim_") ? poder.substring(4) : ""; }

    // ---------- o que ele tem ----------

    private record Recarga(int[] falta, long quando) {}
    private static final Map<UUID, Map<String, Recarga>> RECARGAS = new HashMap<>();

    /** Fica com o jogador mesmo depois de morrer ou sair do mundo. */
    static List<String> tem(LivingEntity p) {
        List<String> r = new ArrayList<>();
        for (Tag t : p.getPersistentData().getCompound(Player.PERSISTED_NBT_TAG).getList(GUARDADO, Tag.TAG_STRING)) if (DONOS.contains(t.getAsString())) r.add(t.getAsString());
        return r;
    }
    private static void guarda(LivingEntity p, List<String> l) {
        CompoundTag c = p.getPersistentData().getCompound(Player.PERSISTED_NBT_TAG);
        ListTag t = new ListTag();
        for (String s : l) t.add(StringTag.valueOf(s));
        c.put(GUARDADO, t);
        p.getPersistentData().put(Player.PERSISTED_NBT_TAG, c);
        if (p instanceof ServerPlayer q) entrou(q);
    }
    static void ganha(LivingEntity p, String dono) {
        List<String> l = tem(p);
        // o último roubado é o que o toque no TAB traz
        l.remove(dono);
        l.add(dono);
        guarda(p, l);
    }
    static void entrou(ServerPlayer p) { PacketDistributor.sendToPlayer(p, new Recados.Kits(tem(p))); }

    static boolean ocupado(ServerPlayer p) {
        PowerData d = p.getData(ModAttachments.POWER);
        return !p.isAlive() || p.isSpectator() || d.busyTicks > 0 || Atos.vivos().stream().anyMatch(a -> a.dono == p && a.mandaNoCorpo());
    }
    private record Quer(String kit, int ate) {}
    private static final Map<UUID, Quer> QUERENDO = new HashMap<>();
    /** Troca as teclas: kit = de quem, ou "" pro kit dele. */
    static void usa(ServerPlayer p, String kit) {
        PowerData d = p.getData(ModAttachments.POWER);
        String antes = ativo(d.power);
        if (!ehFim(d.power) || kit.equals(antes) || !kit.isEmpty() && !tem(p).contains(kit)) return;
        if (ocupado(p)) {
            // no meio de um golpe: troca assim que ele acabar, se não demorar
            QUERENDO.put(p.getUUID(), new Quer(kit, p.server.getTickCount() + 30));
            return;
        }
        if (!kit.isEmpty()) ganha(p, kit);
        poe(p, kit);
    }
    static void poe(LivingEntity p, String kit) { veste(p, kit.isEmpty() ? "fim" : "fim_" + kit); }
    /** Troca de poder guardando a recarga do que sai. */
    static void veste(LivingEntity p, String poder) {
        PowerData d = p.getData(ModAttachments.POWER);
        long agora = p.getServer().overworld().getGameTime();
        Map<String, Recarga> m = RECARGAS.computeIfAbsent(p.getUUID(), k -> new LinkedHashMap<>());
        m.put(d.power, new Recarga(d.cooldowns.clone(), agora));
        Recarga r = m.get(poder);
        for (int i = 0; i < d.cooldowns.length; i++) if (!PowerLogic.isBaseAttack(i)) {
            int f = r == null ? 0 : r.falta[i];
            d.cooldowns[i] = f > PowerData.SPENT / 2 ? f : (int) Math.max(0, f - (agora - (r == null ? 0 : r.quando)));
        }
        d.power = poder;
        if (p instanceof ServerPlayer q) PowerLogic.sync(q);
    }
    /** A cópia quebra; o dono já tinha recuperado a dele. */
    static void joga(ServerPlayer p, String kit) {
        List<String> l = tem(p);
        if (!ehFim(p) || !l.contains(kit) || ocupado(p)) return;
        if (ativo(p.getData(ModAttachments.POWER).power).equals(kit)) poe(p, "");
        l.remove(kit);
        guarda(p, l);
        Map<String, Recarga> m = RECARGAS.get(p.getUUID());
        if (m != null) m.remove("fim_" + kit);
        Sifao.descarta(p, kit);
    }
    static void morreu(LivingEntity p) { RECARGAS.remove(p.getUUID()); }
    static void limpa() {
        RECARGAS.clear();
        SELADOS.clear();
        BICHOS.clear();
        QUERENDO.clear();
    }

    // ---------- o dono sem as técnicas ----------

    private static final Map<UUID, Long> SELADOS = new HashMap<>();

    /** Os selados que não são jogadores. */
    private static final Map<UUID, Lutador> BICHOS = new HashMap<>();
    private static LivingEntity selado(MinecraftServer s, UUID u) { return BICHOS.get(u) instanceof Lutador l ? l.isRemoved() ? null : l : s.getPlayerList().getPlayer(u); }

    static void sela(LivingEntity v, int ticks) {
        if (v instanceof Lutador l) BICHOS.put(l.getUUID(), l);
        long ate = v.getServer().overworld().getGameTime() + ticks;
        SELADOS.put(v.getUUID(), ate);
        PowerData d = v.getData(ModAttachments.POWER);
        for (int i = 0; i < d.cooldowns.length; i++) if (!PowerLogic.isBaseAttack(i) && d.cooldowns[i] < PowerData.SPENT / 2) d.cooldowns[i] = Math.max(d.cooldowns[i], ticks);
        if (v instanceof ServerPlayer p) PowerLogic.sync(p);
        for (ServerPlayer q : v.getServer().getPlayerList().getPlayers()) PacketDistributor.sendToPlayer(q, new Recados.Selo(v.getId(), ticks));
    }
    static boolean selado(LivingEntity v) { return SELADOS.containsKey(v.getUUID()); }
    /** Uma tecla de golpe de quem está selado: a técnica acende na mão e enferruja. */
    static boolean travado(ServerPlayer p, int slot) {
        if (!SELADOS.containsKey(p.getUUID())) return false;
        Sifao.falha(p);
        return true;
    }
    static void tick(MinecraftServer s) {
        for (UUID u : List.copyOf(QUERENDO.keySet())) {
            ServerPlayer p = s.getPlayerList().getPlayer(u);
            Quer q = QUERENDO.get(u);
            if (p != null && s.getTickCount() <= q.ate && ocupado(p)) continue;
            QUERENDO.remove(u);
            if (p != null && s.getTickCount() <= q.ate) usa(p, q.kit);
        }
        if (SELADOS.isEmpty()) return;
        long agora = s.overworld().getGameTime();
        for (UUID u : List.copyOf(SELADOS.keySet())) {
            LivingEntity p = selado(s, u);
            if (p == null) {
                if (BICHOS.remove(u) != null) SELADOS.remove(u);
                continue;
            }
            if (!p.isAlive()) solta(p);
            else if (agora >= SELADOS.get(u)) {
                SELADOS.remove(u);
                BICHOS.remove(u);
                Sifao.recupera(p);
            }
        }
    }
    private static void solta(LivingEntity p) {
        SELADOS.remove(p.getUUID());
        BICHOS.remove(p.getUUID());
        for (ServerPlayer q : p.getServer().getPlayerList().getPlayers()) PacketDistributor.sendToPlayer(q, new Recados.Selo(p.getId(), 0));
    }

    /** /soulsend kit: pra treinar sem ter de quem roubar. */
    static void treina(ServerPlayer p, String kit) {
        if (!ehFim(p)) {
            p.displayClientMessage(Component.translatable("soulsend.fim.so_ele"), true);
            return;
        }
        for (String d : DONOS) if (kit.equals(d) || kit.equals("todos")) ganha(p, d);
        if (DONOS.contains(kit)) usa(p, kit);
    }
}
