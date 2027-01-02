package com.starkinhon.soulsend;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;

import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.TraceableEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.neoforged.neoforge.network.PacketDistributor;

/**
 * O grupo de amigos, com as mesmas regras do grupo do Livro dos Desafios do Souls: convite que o outro aceita e que
 * vence em dois minutos, e nenhum golpe pega em quem é do grupo. Quem cai do jogo continua no grupo e volta
 * nele; o lugar só é dado a outro se o grupo estiver cheio. Mora no servidor; o cliente só sabe os nomes.
 */
public final class Grupo {
    public static final int MAX = 6;
    private static final int CONVITE = 20 * 120;

    private record Convite(UUID de, long ate) {}

    /** Cada membro aponta para a mesma lista. */
    private static final Map<UUID, List<UUID>> GRUPOS = new HashMap<>();
    /** Quem foi convidado, e por quem: um convite por vez, vale o mais novo. */
    private static final Map<UUID, Convite> CONVITES = new HashMap<>();

    /** O que este cliente sabe: os outros do grupo dele e quem o convidou. */
    public static volatile List<String> meus = List.of();
    public static volatile String convite = "";

    private Grupo() {}

    private static MutableComponent texto(String k, Object... a) { return Component.translatable("soulsend.grupo." + k, a); }
    private static void avisa(ServerPlayer p, String k, Object... a) { p.displayClientMessage(texto(k, a), true); }
    private static ServerPlayer jogador(MinecraftServer s, UUID id) { return s.getPlayerList().getPlayer(id); }

    /** Os outros do grupo que estão no jogo. */
    public static List<ServerPlayer> outros(ServerPlayer p) {
        List<ServerPlayer> l = new ArrayList<>();
        for (UUID id : GRUPOS.getOrDefault(p.getUUID(), List.of())) {
            ServerPlayer q = jogador(p.server, id);
            if (q != null && q != p) l.add(q);
        }
        return l;
    }

    /** Quem está por trás: o dono do tiro, do clone, do bicho. */
    private static Entity manda(Entity e) {
        for (int i = 0; i < 4 && e != null && !(e instanceof ServerPlayer); i++) {
            Entity n = e instanceof Projectile t ? t.getOwner() : e instanceof OwnableEntity b ? b.getOwner() : e instanceof TraceableEntity t ? t.getOwner() : null;
            if (n == null || n == e) break;
            e = n;
        }
        return e;
    }
    public static boolean juntos(Entity a, Entity b) {
        if (GRUPOS.isEmpty() || !((a = manda(a)) instanceof ServerPlayer) || !((b = manda(b)) instanceof ServerPlayer) || a == b) return false;
        List<UUID> g = GRUPOS.get(a.getUUID());
        return g != null && g.contains(b.getUUID());
    }

    public static void convida(ServerPlayer de, ServerPlayer para) {
        if (para == null || para == de) return;
        List<UUID> g = GRUPOS.get(de.getUUID());
        if (g != null && g.contains(para.getUUID())) {
            avisa(de, "ja_esta", para.getDisplayName());
            return;
        }
        if (g != null && gente(de.server, g).size() >= MAX) {
            avisa(de, "cheio", MAX);
            return;
        }
        CONVITES.put(para.getUUID(), new Convite(de.getUUID(), de.server.getTickCount() + CONVITE));
        String nome = de.getGameProfile().getName();
        Component sim = texto("aceitar").withStyle(s -> s.withColor(ChatFormatting.GREEN).withBold(true).withClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/grupo aceitar " + nome)).withHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, texto("aceitar.dica"))));
        Component nao = texto("recusar").withStyle(s -> s.withColor(ChatFormatting.RED).withBold(true).withClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/grupo recusar " + nome)));
        para.sendSystemMessage(texto("convidou", de.getDisplayName()).withStyle(ChatFormatting.GOLD).append(" ").append(sim).append(" ").append(nao));
        para.playNotifySound(SoundEvents.NOTE_BLOCK_BELL.value(), SoundSource.PLAYERS, 1, 1.2f);
        avisa(de, "enviado", para.getDisplayName());
        conta(para);
    }

    public static void aceita(ServerPlayer p, ServerPlayer de) {
        Convite c = CONVITES.get(p.getUUID());
        if (de == null || c == null || !c.de.equals(de.getUUID())) {
            avisa(p, "sem_convite");
            return;
        }
        CONVITES.remove(p.getUUID());
        List<UUID> g = GRUPOS.get(de.getUUID());
        if (g != null && g.size() >= MAX) {
            // quem caiu do jogo dá o lugar
            UUID fora = g.stream().filter(id -> jogador(p.server, id) == null).findFirst().orElse(null);
            if (fora != null) {
                g.remove(fora);
                GRUPOS.remove(fora);
            }
        }
        if (g != null && g.size() >= MAX) {
            avisa(p, "cheio", MAX);
            conta(p);
            return;
        }
        sai(p, false);
        // sair do grupo antigo pode ter desfeito justamente o de quem convidou
        g = GRUPOS.get(de.getUUID());
        if (g == null) {
            g = new ArrayList<>(List.of(de.getUUID()));
            GRUPOS.put(de.getUUID(), g);
        }
        g.add(p.getUUID());
        GRUPOS.put(p.getUUID(), g);
        for (ServerPlayer q : gente(p.server, g)) {
            q.sendSystemMessage(texto("entrou", p.getDisplayName()).withStyle(ChatFormatting.GREEN));
            q.playNotifySound(SoundEvents.PLAYER_LEVELUP, SoundSource.PLAYERS, .6f, 1.4f);
            conta(q);
        }
    }

    public static void recusa(ServerPlayer p) {
        Convite c = CONVITES.remove(p.getUUID());
        conta(p);
        ServerPlayer de = c == null ? null : jogador(p.server, c.de);
        if (de != null) de.displayClientMessage(texto("recusou", p.getDisplayName()), false);
    }

    /** Sai do grupo. Grupo de um só não é grupo. */
    public static void sai(ServerPlayer p, boolean avisar) {
        CONVITES.remove(p.getUUID());
        List<UUID> g = GRUPOS.remove(p.getUUID());
        if (g == null) return;
        g.remove(p.getUUID());
        if (g.size() == 1) GRUPOS.remove(g.get(0));
        for (ServerPlayer q : gente(p.server, g)) {
            q.sendSystemMessage(texto("saiu", p.getDisplayName()).withStyle(ChatFormatting.GRAY));
            conta(q);
        }
        if (avisar) avisa(p, "voce_saiu");
        conta(p);
    }
    /** Saiu do jogo, ou a internet caiu: o lugar dele no grupo fica guardado, e os outros só param de ver o nome. */
    static void caiu(ServerPlayer p) {
        CONVITES.remove(p.getUUID());
        List<UUID> g = GRUPOS.get(p.getUUID());
        // ainda aparece na lista do servidor nesta hora
        if (g != null) p.server.tell(new net.minecraft.server.TickTask(p.server.getTickCount() + 1, () -> gente(p.server, g).forEach(Grupo::conta)));
    }
    static void voltou(ServerPlayer p) {
        conta(p);
        List<UUID> g = GRUPOS.get(p.getUUID());
        if (g != null) for (ServerPlayer q : gente(p.server, g)) if (q != p) {
            q.sendSystemMessage(texto("voltou", p.getDisplayName()).withStyle(ChatFormatting.GREEN));
            conta(q);
        }
    }
    private static List<ServerPlayer> gente(MinecraftServer s, List<UUID> g) { return g.stream().map(id -> jogador(s, id)).filter(java.util.Objects::nonNull).toList(); }

    static void tick(MinecraftServer s) {
        if (CONVITES.isEmpty() || s.getTickCount() % 20 != 0) return;
        List<UUID> venceu = CONVITES.entrySet().stream().filter(e -> e.getValue().ate <= s.getTickCount()).map(Map.Entry::getKey).toList();
        for (UUID id : venceu) {
            CONVITES.remove(id);
            ServerPlayer p = jogador(s, id);
            if (p != null) conta(p);
        }
    }
    static void limpa() {
        GRUPOS.clear();
        CONVITES.clear();
    }

    /** Conta pro cliente dele como está o grupo. */
    static void conta(ServerPlayer p) {
        if (p.hasDisconnected()) return;
        Convite c = CONVITES.get(p.getUUID());
        ServerPlayer de = c == null ? null : jogador(p.server, c.de);
        PacketDistributor.sendToPlayer(p, new Recados.DoGrupo(outros(p).stream().map(q -> q.getGameProfile().getName()).toList(), de == null ? "" : de.getGameProfile().getName()));
    }

    /** Os botões do menu: 0 convida, 1 aceita, 2 recusa, 3 sai. */
    static void botao(ServerPlayer p, int o, String nome) {
        ServerPlayer q = p.server.getPlayerList().getPlayerByName(nome);
        switch (o) {
            case 0 -> convida(p, q);
            case 1 -> aceita(p, q);
            case 2 -> recusa(p);
            case 3 -> sai(p, true);
            default -> {}
        }
    }

    static LiteralArgumentBuilder<CommandSourceStack> comando() {
        return Commands.literal("grupo")
                .then(Commands.literal("convidar").then(Commands.argument("jogador", EntityArgument.player()).executes(c -> { convida(c.getSource().getPlayerOrException(), EntityArgument.getPlayer(c, "jogador")); return 1; })))
                .then(Commands.literal("aceitar").then(Commands.argument("jogador", StringArgumentType.word()).executes(c -> { botao(c.getSource().getPlayerOrException(), 1, StringArgumentType.getString(c, "jogador")); return 1; })))
                .then(Commands.literal("recusar").executes(c -> { recusa(c.getSource().getPlayerOrException()); return 1; }).then(Commands.argument("jogador", StringArgumentType.word()).executes(c -> { recusa(c.getSource().getPlayerOrException()); return 1; })))
                .then(Commands.literal("sair").executes(c -> { sai(c.getSource().getPlayerOrException(), true); return 1; }));
    }
}
