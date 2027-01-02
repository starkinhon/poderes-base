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
final class Recados {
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

    static void registra(RegisterPayloadHandlersEvent e) {
        var r = e.registrar("1");
        r.playToClient(DoGrupo.TYPE, DoGrupo.CODEC, (p, c) -> c.enqueueWork(() -> {
            Grupo.meus = p.nomes;
            Grupo.convite = p.convite;
        }));
        r.playToClient(Oculto.TYPE, Oculto.CODEC, (p, c) -> c.enqueueWork(() -> Ocultos.noCliente(c.player().level(), p.quem, p.ticks)));
        r.playToClient(Duelo.TYPE, Duelo.CODEC, (p, c) -> c.enqueueWork(() -> {
            duelo = p;
            dueloEm = c.player().level().getGameTime();
        }));
        r.playToClient(Quem.TYPE, Quem.CODEC, (p, c) -> c.enqueueWork(() -> Personagens.soube(p.quem)));
        r.playToServer(Escolhe.TYPE, Escolhe.CODEC, (p, c) -> c.enqueueWork(() -> Personagens.escolhe((ServerPlayer) c.player(), p.id)));
        r.playToServer(Aperto.TYPE, Aperto.CODEC, (p, c) -> c.enqueueWork(() -> Dama.aperta((ServerPlayer) c.player())));
        r.playToServer(BotaoDoGrupo.TYPE, BotaoDoGrupo.CODEC, (p, c) -> c.enqueueWork(() -> Grupo.botao((ServerPlayer) c.player(), p.o, p.nome)));
    }
}
