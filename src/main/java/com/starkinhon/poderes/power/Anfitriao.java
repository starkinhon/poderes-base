package com.starkinhon.poderes.power;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

// The bigger mod this one is a guest of, when there is one (Souls: End inside Souls: Battlegrounds). Alone, as it always
// was, nothing here does anything: everyone is ours and every question is answered "no".
//
// With a host, a player is either ours (one of our characters) or the host's. Ours fight, move and see the bars of this
// mod; the host's are left alone. The tier and the health of everyone are the host's, and what we do to its fighters
// (stun, guard break) is handed to it, since only it knows their moves.
public class Anfitriao {
    public static Anfitriao atual = new Anfitriao();

    public boolean tem() {
        return false;
    }

    // Whether this mod runs this body: its keys, moves, bars, stuns and guard. Both sides.
    public boolean nosso(Entity e) {
        return true;
    }

    // One of our characters was just put on: the host takes its own off.
    public void entrou(ServerPlayer p) {
    }

    public int tier(LivingEntity e) {
        return -1;
    }

    // True when the host took care of it.
    public boolean poeTier(ServerPlayer p, int tier) {
        return false;
    }

    public void atordoa(LivingEntity alvo, int ticks, boolean inteiro) {
    }

    public void esfria(LivingEntity alvo, int ticks) {
    }

    public boolean atordoado(LivingEntity alvo, boolean real) {
        return false;
    }

    public boolean exausto(LivingEntity alvo) {
        return false;
    }

    public boolean preso(Entity e) {
        return false;
    }

    // quem null = by nobody at all.
    public boolean intocavel(Entity e, Entity quem) {
        return false;
    }

    // 0 nothing, 1 blocks, 2 parries.
    public int guarda(LivingEntity alvo, Entity quem) {
        return 0;
    }

    public boolean quebraGuarda(LivingEntity alvo, LivingEntity quem) {
        return false;
    }

    public boolean bloqueiaAgarrao(LivingEntity alvo, LivingEntity quem) {
        return false;
    }

    public boolean ult(LivingEntity quem) {
        return false;
    }

    public boolean carregaUlt(LivingEntity alvo) {
        return false;
    }
}
