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

    static void registra(RegisterPayloadHandlersEvent e) {
        var r = e.registrar("1");
        r.playToClient(DoGrupo.TYPE, DoGrupo.CODEC, (p, c) -> c.enqueueWork(() -> {
            Grupo.meus = p.nomes;
            Grupo.convite = p.convite;
        }));
        r.playToClient(Oculto.TYPE, Oculto.CODEC, (p, c) -> c.enqueueWork(() -> Ocultos.noCliente(c.player().level(), p.quem, p.ticks)));
        r.playToServer(BotaoDoGrupo.TYPE, BotaoDoGrupo.CODEC, (p, c) -> c.enqueueWork(() -> Grupo.botao((ServerPlayer) c.player(), p.o, p.nome)));
    }
}
