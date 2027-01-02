package com.starkinhon.soulsend;

import java.util.List;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

/** O que o cliente e o servidor contam um pro outro. */
public final class Recados {
    private Recados() {}

    private static <T extends CustomPacketPayload> CustomPacketPayload.Type<T> tipo(String n) { return new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(SoulsEnd.ID, n)); }

    /** Servidor: quem está no seu grupo, e quem te convidou. */
    record DoGrupo(List<String> nomes, String convite) implements CustomPacketPayload {
        static final Type<DoGrupo> TYPE = tipo("grupo");
        static final StreamCodec<ByteBuf, DoGrupo> CODEC = StreamCodec.composite(ByteBufCodecs.STRING_UTF8.apply(ByteBufCodecs.list()), DoGrupo::nomes, ByteBufCodecs.STRING_UTF8, DoGrupo::convite, DoGrupo::new);
        @Override public Type<DoGrupo> type() { return TYPE; }
    }
    /** Cliente: um botão do grupo. */
    record BotaoDoGrupo(int o, String nome) implements CustomPacketPayload {
        static final Type<BotaoDoGrupo> TYPE = tipo("botao_do_grupo");
        static final StreamCodec<ByteBuf, BotaoDoGrupo> CODEC = StreamCodec.composite(ByteBufCodecs.VAR_INT, BotaoDoGrupo::o, ByteBufCodecs.STRING_UTF8, BotaoDoGrupo::nome, BotaoDoGrupo::new);
        @Override public Type<BotaoDoGrupo> type() { return TYPE; }
    }

    /** Servidor: alguém sumiu por esse tanto de ticks (0 = voltou). */
    record Oculto(int quem, int ticks) implements CustomPacketPayload {
        static final Type<Oculto> TYPE = tipo("oculto");
        static final StreamCodec<ByteBuf, Oculto> CODEC = StreamCodec.composite(ByteBufCodecs.VAR_INT, Oculto::quem, ByteBufCodecs.VAR_INT, Oculto::ticks, Oculto::new);
        @Override public Type<Oculto> type() { return TYPE; }
    }

    /** Cliente: um aperto de E no duelo. */
    record Aperto() implements CustomPacketPayload {
        static final Type<Aperto> TYPE = tipo("aperto");
        static final StreamCodec<ByteBuf, Aperto> CODEC = StreamCodec.unit(new Aperto());
        @Override public Type<Aperto> type() { return TYPE; }
    }
    /** Servidor: o duelo como está. rodada -1 = acabou; venceu: 0 ainda não, 1 a Dama, 2 o outro. dama e outro = entidades. */
    record Duelo(int dama, int outro, int rodada, int d, int f, int ganhas, int venceu) implements CustomPacketPayload {
        static final Type<Duelo> TYPE = tipo("duelo");
        static final StreamCodec<ByteBuf, Duelo> CODEC = StreamCodec.of((b, p) -> {
            for (int x : new int[]{p.dama, p.outro, p.rodada + 1, p.d, p.f, p.ganhas, p.venceu}) net.minecraft.network.VarInt.write(b, x);
        }, b -> new Duelo(net.minecraft.network.VarInt.read(b), net.minecraft.network.VarInt.read(b), net.minecraft.network.VarInt.read(b) - 1, net.minecraft.network.VarInt.read(b), net.minecraft.network.VarInt.read(b), net.minecraft.network.VarInt.read(b), net.minecraft.network.VarInt.read(b)));
        @Override public Type<Duelo> type() { return TYPE; }
    }
    /** No cliente: o duelo em que este jogador está, e quando a última notícia chegou (tick do mundo). */
    static Duelo duelo;
    static long dueloEm;

    /** Servidor: quem é quem. */
    record Quem(java.util.Map<java.util.UUID, String> quem) implements CustomPacketPayload {
        static final Type<Quem> TYPE = tipo("quem");
        static final StreamCodec<ByteBuf, Quem> CODEC = StreamCodec.composite(ByteBufCodecs.map(java.util.HashMap::new, net.minecraft.core.UUIDUtil.STREAM_CODEC, ByteBufCodecs.STRING_UTF8), q -> new java.util.HashMap<>(q.quem), Quem::new);
        @Override public Type<Quem> type() { return TYPE; }
    }
    /** Cliente: quero jogar desse. */
    record Escolhe(String id) implements CustomPacketPayload {
        static final Type<Escolhe> TYPE = tipo("escolhe");
        static final StreamCodec<ByteBuf, Escolhe> CODEC = StreamCodec.composite(ByteBufCodecs.STRING_UTF8, Escolhe::id, Escolhe::new);
        @Override public Type<Escolhe> type() { return TYPE; }
    }

    /** Servidor: os kits que o Fim tem guardados (o último é o que o toque no TAB traz). */
    record Kits(List<String> donos) implements CustomPacketPayload {
        static final Type<Kits> TYPE = tipo("kits");
        static final StreamCodec<ByteBuf, Kits> CODEC = StreamCodec.composite(ByteBufCodecs.STRING_UTF8.apply(ByteBufCodecs.list()), Kits::donos, Kits::new);
        @Override public Type<Kits> type() { return TYPE; }
    }
    /** Servidor: esse jogador está sem as técnicas por esse tanto de ticks (0 = recuperou). */
    record Selo(int quem, int ticks) implements CustomPacketPayload {
        static final Type<Selo> TYPE = tipo("selo");
        static final StreamCodec<ByteBuf, Selo> CODEC = StreamCodec.composite(ByteBufCodecs.VAR_INT, Selo::quem, ByteBufCodecs.VAR_INT, Selo::ticks, Selo::new);
        @Override public Type<Selo> type() { return TYPE; }
    }
    /** Servidor, pro Fim: o roubo que começou agora, de quem e de que personagem ("" = acabou ou foi cortado). */
    record Roubo(String nome, String dono) implements CustomPacketPayload {
        static final Type<Roubo> TYPE = tipo("roubo");
        static final StreamCodec<ByteBuf, Roubo> CODEC = StreamCodec.composite(ByteBufCodecs.STRING_UTF8, Roubo::nome, ByteBufCodecs.STRING_UTF8, Roubo::dono, Roubo::new);
        @Override public Type<Roubo> type() { return TYPE; }
    }
    /** Servidor, pro Fim: se a Recusa dele já foi usada nesta luta. */
    record Recusou(boolean sim) implements CustomPacketPayload {
        static final Type<Recusou> TYPE = tipo("recusou");
        static final StreamCodec<ByteBuf, Recusou> CODEC = StreamCodec.composite(ByteBufCodecs.BOOL, Recusou::sim, Recusou::new);
        @Override public Type<Recusou> type() { return TYPE; }
    }
    /** Cliente: o Fim troca de kit (joga = descarta esse). */
    record TrocaKit(String kit, boolean joga) implements CustomPacketPayload {
        static final Type<TrocaKit> TYPE = tipo("troca_kit");
        static final StreamCodec<ByteBuf, TrocaKit> CODEC = StreamCodec.composite(ByteBufCodecs.STRING_UTF8, TrocaKit::kit, ByteBufCodecs.BOOL, TrocaKit::joga, TrocaKit::new);
        @Override public Type<TrocaKit> type() { return TYPE; }
    }

    /** Servidor: um dos que lutam sozinhos falou isso (a chave do texto, depois de soulsend.fala.). */
    public record Frase(int quem, String chave) implements CustomPacketPayload {
        static final Type<Frase> TYPE = tipo("frase");
        static final StreamCodec<ByteBuf, Frase> CODEC = StreamCodec.composite(ByteBufCodecs.VAR_INT, Frase::quem, ByteBufCodecs.STRING_UTF8, Frase::chave, Frase::new);
        @Override public Type<Frase> type() { return TYPE; }
    }
    /** No cliente: o que cada um está falando, e desde quando (tick do mundo). */
    public record Dita(String chave, long desde) {}
    public static final java.util.Map<Integer, Dita> DITAS = new java.util.HashMap<>();
    /** Cliente: uma tecla do mini machado (Mini.CHAMA...); quem = a entidade que recebe, ou -1. */
    record DoMini(int o, int quem) implements CustomPacketPayload {
        static final Type<DoMini> TYPE = tipo("mini");
        static final StreamCodec<ByteBuf, DoMini> CODEC = StreamCodec.composite(ByteBufCodecs.VAR_INT, DoMini::o, ByteBufCodecs.VAR_INT, DoMini::quem, DoMini::new);
        @Override public Type<DoMini> type() { return TYPE; }
    }

    static void registra(RegisterPayloadHandlersEvent e) {
        var r = e.registrar("1");
        r.playToClient(DoGrupo.TYPE, DoGrupo.CODEC, (p, c) -> c.enqueueWork(() -> {
            Grupo.meus = p.nomes;
            Grupo.convite = p.convite;
        }));
        r.playToClient(Oculto.TYPE, Oculto.CODEC, (p, c) -> c.enqueueWork(() -> Ocultos.noCliente(c.player().level(), p.quem, p.ticks)));
        r.playToClient(Frase.TYPE, Frase.CODEC, (p, c) -> c.enqueueWork(() -> DITAS.put(p.quem, new Dita(p.chave, c.player().level().getGameTime()))));
        r.playToClient(Duelo.TYPE, Duelo.CODEC, (p, c) -> c.enqueueWork(() -> {
            duelo = p;
            dueloEm = c.player().level().getGameTime();
        }));
        r.playToClient(Quem.TYPE, Quem.CODEC, (p, c) -> c.enqueueWork(() -> Personagens.soube(p.quem)));
        r.playToServer(Escolhe.TYPE, Escolhe.CODEC, (p, c) -> c.enqueueWork(() -> Personagens.escolhe((ServerPlayer) c.player(), p.id)));
        r.playToClient(Kits.TYPE, Kits.CODEC, (p, c) -> c.enqueueWork(() -> Kit.meus = List.copyOf(p.donos)));
        r.playToClient(Selo.TYPE, Selo.CODEC, (p, c) -> c.enqueueWork(() -> Kit.selo(c.player().level(), p.quem, p.ticks)));
        r.playToClient(Roubo.TYPE, Roubo.CODEC, (p, c) -> c.enqueueWork(() -> Kit.roubo(c.player().level(), p.nome, p.dono)));
        r.playToClient(Recusou.TYPE, Recusou.CODEC, (p, c) -> c.enqueueWork(() -> Kit.recusou = p.sim));
        r.playToServer(TrocaKit.TYPE, TrocaKit.CODEC, (p, c) -> c.enqueueWork(() -> {
            if (p.joga) Estoque.joga((ServerPlayer) c.player(), p.kit);
            else Estoque.usa((ServerPlayer) c.player(), p.kit);
        }));
        r.playToServer(DoMini.TYPE, DoMini.CODEC, (p, c) -> c.enqueueWork(() -> Mini.tecla((ServerPlayer) c.player(), p.o, p.quem)));
        r.playToServer(Aperto.TYPE, Aperto.CODEC, (p, c) -> c.enqueueWork(() -> Dama.aperta((ServerPlayer) c.player())));
        r.playToServer(BotaoDoGrupo.TYPE, BotaoDoGrupo.CODEC, (p, c) -> c.enqueueWork(() -> Grupo.botao((ServerPlayer) c.player(), p.o, p.nome)));
    }
}
