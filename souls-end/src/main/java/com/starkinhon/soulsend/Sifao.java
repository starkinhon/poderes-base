package com.starkinhon.soulsend;

import static com.starkinhon.soulsend.Regras.*;

import com.starkinhon.poderes.ModAttachments;
import com.starkinhon.poderes.ModEffects;
import com.starkinhon.poderes.combat.Stun;
import com.starkinhon.poderes.teatro.jogo.Atos;
import com.starkinhon.poderes.teatro.jogo.Atos.Ato;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

/** Shift+B do Fim: o feixe prende em outro jogador e puxa as técnicas dele, uma por uma. As horas são as de golpes/sifao.js. */
final class Sifao {
    private Sifao() {}

    private static final int[] TECNICAS = {5, 6, 5, 7, 5};
    private static final double TL = 1.95;
    /** Acabou de roubar tudo; as runas entram nos braços; ele tenta e falha; o selo quebra. */
    private static double t1(int d) { return 2.75 + .95 * (TECNICAS[d] - 1) + 1.35 + .45; }
    private static double t2(int d) { return t1(d) + 1.55; }
    private static double tf(int d) { return t2(d) + 1.15; }
    private static double tb(int d) { return tf(d) + 1.5 + 2.6; }

    static boolean rouba(LivingEntity c, ServerLevel m) {
        LivingEntity alvo = mira(c, 18);
        int d = Personagens.gente(alvo) ? Estoque.DONOS.indexOf(Personagens.qual(alvo)) : -1;
        if (d < 0 || Estoque.selado(alvo)) {
            if (c instanceof ServerPlayer p) p.displayClientMessage(Component.translatable(d < 0 ? "soulsend.fim.sifao" : "soulsend.fim.vazio"), true);
            return false;
        }
        LivingEntity v = alvo;
        String dono = Estoque.DONOS.get(d);
        double longe = Math.max(4.5, longe(c, v)), alto = v.getY() - Atos.pes(c).y, t1 = t1(d), tf = tf(d);
        Ato a = Fim.pede(c, "sifao").alvo(v).pra(v.position()).par("dele", d).par("ax", 0).par("ay", Math.abs(alto) < .05 ? 0 : alto).par("az", longe)
                .trecho(0, tf + 2.65).preso(TL, tf + 1.8).certo(t1).solta(t2(d) + 1.25).comeca();
        roubo(c, v.getName().getString(), dono);
        boolean[] pegou = {false};
        a.seCortar(() -> {
            roubo(c, "", "");
            // o feixe arrebentou: o alvo volta a se mexer na hora, com todas as técnicas
            if (!pegou[0]) return;
            v.removeEffect(ModEffects.ATORDOADO);
            v.getData(ModAttachments.POWER).realStunUntil = 0;
        });
        a.em(TL - .05, () -> {
            if (!perto(a, a.ponto(0, alto, longe), 4.5)) {
                a.corta();
                return;
            }
            pegou[0] = true;
            Stun.apply(v, (int) ((tf + 1.8 - TL) * 20), true);
        });
        // saiu do mundo ou morreu no meio: o feixe não tem mais de quem puxar
        a.entre(TL, t1 - .05, t -> { if (!v.isAlive() || v instanceof ServerPlayer q && q.hasDisconnected() || v.level() != m) a.corta(); });
        a.em(t1, () -> {
            Estoque.ganha(c, dono);
            Estoque.sela(v, Estoque.PRAZO);
        });
        a.em(t2(d) + 1.3, () -> {
            roubo(c, "", "");
            if (c.isAlive() && Estoque.ehFim(c)) Estoque.poe(c, dono);
        });
        return true;
    }

    private static void roubo(LivingEntity c, String de, String dono) { if (c instanceof ServerPlayer p) PacketDistributor.sendToPlayer(p, new Recados.Roubo(de, dono)); }

    /** A cena desse pedaço em volta de onde a pessoa está: na prévia o alvo fica a 9 blocos, virado pro Fim. */
    private static Atos.Pedido nele(LivingEntity v, int d, int volta) {
        return Fim.pede(v, "sifao").par("dele", d).par("volta", volta).par("ax", 0).par("az", 9).giro(v.getYRot() + 180).parte(0, 0, 9).solta(.001);
    }
    static void falha(ServerPlayer v) {
        int d = Estoque.DONOS.indexOf(Personagens.qual(v));
        if (d < 0) return;
        if (!tem(v, "falhou")) {
            liga(v, "falhou", 22);
            nele(v, d, 2).trecho(tf(d) + .2, tf(d) + 2.6).comeca();
        }
        v.displayClientMessage(Component.translatable("soulsend.fim.roubado"), true);
    }
    static void recupera(LivingEntity v) {
        int d = Estoque.DONOS.indexOf(Personagens.qual(v));
        for (ServerPlayer q : v.getServer().getPlayerList().getPlayers()) PacketDistributor.sendToPlayer(q, new Recados.Selo(v.getId(), 0));
        if (d >= 0) nele(v, d, 1).trecho(tb(d) - .1, tb(d) + 3.1).comeca();
    }
    static void descarta(ServerPlayer p, String dono) {
        Fim.pede(p, "descarta").par("dele", Estoque.DONOS.indexOf(dono)).par("ax", 0).trecho(0, 5.35).solta(3.1).comeca();
    }
}
