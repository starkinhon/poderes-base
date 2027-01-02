package com.starkinhon.soulsend;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import com.starkinhon.poderes.ModAttachments;
import com.starkinhon.poderes.combat.CombatMode;
import com.starkinhon.poderes.power.PowerData;
import com.starkinhon.poderes.power.PowerLogic;

import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.PacketDistributor;

/** Quem é quem: cada jogador é um dos seis (ou nenhum), e todo mundo precisa saber, pela pele e pelos nomes nas telas. */
public final class Personagens {
    private Personagens() {}

    private static final Set<String> SEIS = Set.of("fim", "clarao", "vanguarda", "mestre", "trapaceiro", "dama");

    /** No servidor, o que já foi contado pra todos. */
    private static final Map<UUID, String> CONTADO = new HashMap<>();
    /** No cliente, o que o servidor contou. */
    private static final Map<UUID, String> SEI = new HashMap<>();

    /** No cliente: o personagem dessa pessoa; "" = nenhum. */
    public static String de(UUID id) { return id == null ? "" : SEI.getOrDefault(id, ""); }
    static void soube(Map<UUID, String> m) { SEI.putAll(m); }
    public static void esquece() { SEI.clear(); }

    static String qual(ServerPlayer p) { return poder(p); }
    private static String poder(ServerPlayer p) {
        String s = p.getData(ModAttachments.POWER).power;
        return Estoque.ehFim(s) ? "fim" : SEIS.contains(s) ? s : "";
    }
    static void escolhe(ServerPlayer p, String id) {
        PowerData d = p.getData(ModAttachments.POWER);
        if (!SEIS.contains(id) || id.equals(poder(p)) || !p.isAlive()) return;
        // trocar no meio da luta zeraria as recargas
        if (CombatMode.fighting(p)) {
            p.displayClientMessage(Component.translatable("soulsend.tela.lutando"), true);
            return;
        }
        d.power = id;
        java.util.Arrays.fill(d.cooldowns, 0);
        PowerLogic.sync(p);
        conta(p);
        Estoque.entrou(p);
    }
    private static void conta(ServerPlayer p) {
        String s = poder(p);
        CONTADO.put(p.getUUID(), s);
        PacketDistributor.sendToAllPlayers(new Recados.Quem(Map.of(p.getUUID(), s)));
    }
    static void entrou(ServerPlayer p) {
        conta(p);
        PacketDistributor.sendToPlayer(p, new Recados.Quem(Map.copyOf(CONTADO)));
    }
    static void saiu(ServerPlayer p) { CONTADO.remove(p.getUUID()); }
    static void limpa() { CONTADO.clear(); }
    /** O comando também troca de poder. */
    static void tick(MinecraftServer s) {
        if (s.getTickCount() % 5 == 0) for (ServerPlayer p : s.getPlayerList().getPlayers()) if (!poder(p).equals(CONTADO.get(p.getUUID()))) conta(p);
    }
}
