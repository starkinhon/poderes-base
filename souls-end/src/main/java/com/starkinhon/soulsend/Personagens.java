package com.starkinhon.soulsend;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import com.starkinhon.poderes.ModAttachments;
import com.starkinhon.poderes.combat.CombatMode;
import com.starkinhon.poderes.combat.Defense;
import com.starkinhon.poderes.power.Anfitriao;
import com.starkinhon.poderes.power.PowerData;
import com.starkinhon.poderes.power.PowerLogic;

import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.network.PacketDistributor;

/** Quem é quem: cada jogador é um dos seis (ou nenhum), e todo mundo precisa saber, pela pele e pelos nomes nas telas. */
public final class Personagens {
    private Personagens() {}

    public static final Set<String> SEIS = Set.of("fim", "clarao", "vanguarda", "mestre", "trapaceiro", "dama");

    /** No servidor, o que já foi contado pra todos. */
    private static final Map<UUID, String> CONTADO = new HashMap<>();
    /** No cliente, o que o servidor contou. */
    private static final Map<UUID, String> SEI = new HashMap<>();

    /** No cliente: o personagem dessa pessoa; "" = nenhum. */
    public static String de(UUID id) { return id == null ? "" : SEI.getOrDefault(id, ""); }
    static void soube(Map<UUID, String> m) { SEI.putAll(m); }
    public static void esquece() { SEI.clear(); }

    /** Quem luta feito gente: jogador, ou um dos seis lutando sozinho. */
    static boolean gente(net.minecraft.world.entity.Entity e) { return e instanceof ServerPlayer || e instanceof Lutador; }
    static String qual(LivingEntity p) { return poder(p); }
    private static String poder(LivingEntity p) {
        String s = Mini.sem(p.getData(ModAttachments.POWER).power);
        return Estoque.ehFim(s) ? "fim" : SEIS.contains(s) ? s : "";
    }
    /** No cliente, na hora: do próprio jogador vale o que ele veste agora, dos outros o que o servidor contou. */
    static String noCliente(Player p) {
        String s = Mini.sem(p.getData(ModAttachments.POWER).power);
        return Estoque.ehFim(s) ? "fim" : SEIS.contains(s) ? s : p.isLocalPlayer() ? "" : de(p.getUUID());
    }
    /** "" = volta a não ser nenhum dos seis. false = agora não dá. */
    static boolean escolhe(ServerPlayer p, String id) {
        PowerData d = p.getData(ModAttachments.POWER);
        if (!id.isEmpty() && !SEIS.contains(id) || !p.isAlive()) return false;
        if (id.equals(poder(p))) return true;
        // trocar no meio da luta zeraria as recargas
        if (CombatMode.fighting(p)) {
            p.displayClientMessage(Component.translatable("soulsend.tela.lutando"), true);
            return false;
        }
        if (id.isEmpty()) {
            larga(p);
            return true;
        }
        d.power = id;
        java.util.Arrays.fill(d.cooldowns, 0);
        PowerLogic.sync(p);
        conta(p);
        Estoque.entrou(p);
        Anfitriao.atual.entrou(p);
        return true;
    }
    /** Deixa de ser um dos seis na hora, até no meio da luta: o que ele estava fazendo para. */
    static void larga(ServerPlayer p) {
        PowerData d = p.getData(ModAttachments.POWER);
        PowerLogic.interrupt(p);
        Defense.forget(p);
        CombatMode.leave(p);
        d.power = "";
        d.ult = 0;
        d.resetCombat();
        PowerLogic.sync(p);
        conta(p);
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
