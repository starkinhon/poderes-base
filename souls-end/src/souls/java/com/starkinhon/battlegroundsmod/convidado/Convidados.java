package com.starkinhon.battlegroundsmod.convidado;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

/** Só as assinaturas da porta de entrada do Souls: Battlegrounds, pra compilar sem ele. Não vai no jar; no jogo vale a dele. */
public final class Convidados {
    public static final String PREFIXO = "convidado.";
    public interface Mod {
        String de(Player player);
        boolean escolhe(ServerPlayer player, String id);
        void atordoa(LivingEntity alvo, int ticks, boolean inteiro);
        void esfria(LivingEntity alvo, int ticks);
        boolean atordoado(LivingEntity alvo, boolean real);
        boolean exausto(LivingEntity alvo);
        boolean preso(Entity e);
        boolean intocavel(Entity e, Entity quem);
        void interrompe(LivingEntity alvo);
        void sela(LivingEntity alvo, int ticks);
        int guarda(LivingEntity alvo, Entity quem);
        boolean quebraGuarda(LivingEntity alvo, LivingEntity quem);
        boolean bloqueiaAgarrao(LivingEntity alvo, LivingEntity quem);
        boolean ult(LivingEntity quem);
        boolean juntos(Entity a, Entity b);
    }
    private static RuntimeException molde() { return new UnsupportedOperationException("molde do Souls"); }
    public static void entra(Mod m) { throw molde(); }
    public static boolean temAlma(Player p) { throw molde(); }
    public static int tier(LivingEntity e) { throw molde(); }
    public static void poeTier(ServerPlayer p, int tier) { throw molde(); }
    public static void largaAlma(ServerPlayer p) { throw molde(); }
    public static void atordoaAlma(LivingEntity alvo, int ticks, boolean inteiro) { throw molde(); }
    public static void esfriaAlma(LivingEntity alvo, int ticks) { throw molde(); }
    public static boolean almaAtordoada(LivingEntity alvo, boolean real) { throw molde(); }
    public static boolean almaExausta(LivingEntity alvo) { throw molde(); }
    public static boolean presoAqui(Entity e) { throw molde(); }
    public static boolean intocavelAqui(Entity e, Entity quem) { throw molde(); }
    public static int guardaDaAlma(LivingEntity alvo, Entity quem) { throw molde(); }
    public static boolean quebraGuardaDaAlma(LivingEntity alvo, LivingEntity quem) { throw molde(); }
    public static boolean almaBloqueiaAgarrao(LivingEntity alvo, LivingEntity quem) { throw molde(); }
    public static boolean ultDaAlma(LivingEntity quem) { throw molde(); }
    public static boolean carregaUlt(LivingEntity alvo) { throw molde(); }
    public static boolean amigos(Entity a, Entity b) { throw molde(); }
}
