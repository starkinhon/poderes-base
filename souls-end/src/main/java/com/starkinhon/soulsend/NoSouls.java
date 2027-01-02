package com.starkinhon.soulsend;

import com.starkinhon.battlegroundsmod.convidado.Convidados;
import com.starkinhon.poderes.PoderesMod;
import com.starkinhon.poderes.combat.Combat;
import com.starkinhon.poderes.combat.Defense;
import com.starkinhon.poderes.combat.Freeze;
import com.starkinhon.poderes.combat.Intangible;
import com.starkinhon.poderes.combat.Stamina;
import com.starkinhon.poderes.combat.Stun;
import com.starkinhon.poderes.power.Anfitriao;
import com.starkinhon.poderes.power.PowerLogic;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

/**
 * Junto do Souls: Battlegrounds: os seis entram de convidados, numa aba do Livro das Almas. Cada jogador é uma alma do Souls ou um dos
 * seis, nunca os dois; tier, vida, câmera e arenas ficam com o Souls. Só se carrega com o Souls instalado (Dupla.liga).
 */
final class NoSouls extends Anfitriao {
    static void entra() {
        Anfitriao.atual = new NoSouls();
        Convidados.entra(new Porta());
        var antes = Combat.mates;
        Combat.mates = (a, b) -> antes.test(a, b) || Convidados.amigos(a, b);
        // vestiu uma alma por qualquer caminho (livro, arena, história): deixa de ser um dos seis
        NeoForge.EVENT_BUS.addListener((PlayerTickEvent.Pre e) -> {
            if (e.getEntity() instanceof ServerPlayer p && Convidados.temAlma(p) && !quem(p).isEmpty()) Personagens.larga(p);
        });
    }

    private static String quem(Player p) { return p instanceof ServerPlayer s ? Personagens.qual(s) : Personagens.noCliente(p); }

    // ---------- o que a base pergunta ----------
    @Override public boolean tem() { return true; }
    @Override public boolean nosso(Entity e) {
        if (e instanceof Player p) return !quem(p).isEmpty();
        String de = BuiltInRegistries.ENTITY_TYPE.getKey(e.getType()).getNamespace();
        return de.equals(SoulsEnd.ID) || de.equals(PoderesMod.MODID);
    }
    @Override public void entrou(ServerPlayer p) { if (Convidados.temAlma(p)) Convidados.largaAlma(p); }
    @Override public int tier(LivingEntity e) { return Convidados.tier(e); }
    @Override public boolean poeTier(ServerPlayer p, int tier) { Convidados.poeTier(p, tier); return true; }
    @Override public boolean carregaUlt(LivingEntity alvo) { return Convidados.carregaUlt(alvo); }

    // quem apanhou é do Souls: é ele que atordoa, abre a guarda, e diz o que os golpes dele seguram
    @Override public void atordoa(LivingEntity alvo, int ticks, boolean inteiro) { Convidados.atordoaAlma(alvo, ticks, inteiro); }
    @Override public void esfria(LivingEntity alvo, int ticks) { Convidados.esfriaAlma(alvo, ticks); }
    @Override public boolean atordoado(LivingEntity alvo, boolean real) { return Convidados.almaAtordoada(alvo, real); }
    @Override public boolean exausto(LivingEntity alvo) { return Convidados.almaExausta(alvo); }
    @Override public boolean preso(Entity e) { return Convidados.presoAqui(e); }
    @Override public boolean intocavel(Entity e, Entity quem) { return Convidados.intocavelAqui(e, quem); }
    @Override public int guarda(LivingEntity alvo, Entity quem) { return Convidados.guardaDaAlma(alvo, quem); }
    @Override public boolean quebraGuarda(LivingEntity alvo, LivingEntity quem) { return Convidados.quebraGuardaDaAlma(alvo, quem); }
    @Override public boolean bloqueiaAgarrao(LivingEntity alvo, LivingEntity quem) { return Convidados.almaBloqueiaAgarrao(alvo, quem); }
    @Override public boolean ult(LivingEntity quem) { return Convidados.ultDaAlma(quem); }

    /** O que o Souls pergunta: sempre sobre os seis ou sobre os golpes deles. */
    private static final class Porta implements Convidados.Mod {
        @Override public String de(Player p) { return quem(p); }
        @Override public boolean escolhe(ServerPlayer p, String id) { return Personagens.escolhe(p, id); }
        @Override public void atordoa(LivingEntity alvo, int ticks, boolean inteiro) { Stun.apply(alvo, ticks, inteiro); }
        @Override public void esfria(LivingEntity alvo, int ticks) { Stun.cooldown(alvo, ticks); }
        @Override public boolean atordoado(LivingEntity alvo, boolean real) { return real ? Stun.real(alvo) : Stun.is(alvo); }
        @Override public boolean exausto(LivingEntity alvo) { return Stamina.exhausted(alvo); }
        @Override public boolean preso(Entity e) { return Freeze.holds(e); }
        @Override public boolean intocavel(Entity e, Entity quem) { return quem == null ? Intangible.own(e) : Intangible.ownBy(e, quem); }
        @Override public void interrompe(LivingEntity alvo) { PowerLogic.interrupt(alvo); }
        @Override public void sela(LivingEntity alvo, int ticks) { PowerLogic.seal(alvo, ticks); }
        @Override public int guarda(LivingEntity alvo, Entity quem) { return Defense.check(alvo, quem).ordinal(); }
        @Override public boolean quebraGuarda(LivingEntity alvo, LivingEntity quem) { return Defense.breakGuard(alvo, quem); }
        @Override public boolean bloqueiaAgarrao(LivingEntity alvo, LivingEntity quem) { return Defense.blockGrab(alvo, quem); }
        @Override public boolean ult(LivingEntity quem) { return Defense.ultNow(quem); }
        @Override public boolean juntos(Entity a, Entity b) { return Grupo.juntos(a, b); }
    }
}
