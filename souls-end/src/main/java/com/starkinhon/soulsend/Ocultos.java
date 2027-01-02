package com.starkinhon.soulsend;

import java.util.HashMap;
import java.util.Map;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.network.PacketDistributor;

/** Quem está sumido (Trapaceiro e Dama): o inimigo não vê nem ouve; ele mesmo e o grupo veem um vulto. */
public final class Ocultos {
    private static final String ESTADO = "oculto";
    /** No cliente: entidade e até quando, no relógio do mundo. */
    private static final Map<Integer, Long> VISTO = new HashMap<>();

    private Ocultos() {}

    static void some(LivingEntity e, int ticks) {
        Regras.liga(e, ESTADO, ticks);
        PacketDistributor.sendToPlayersTrackingEntityAndSelf(e, new Recados.Oculto(e.getId(), ticks));
        // quem já estava atrás dele perde o rastro
        for (Mob m : ((ServerLevel) e.level()).getEntitiesOfClass(Mob.class, e.getBoundingBox().inflate(40), m -> m.getTarget() == e)) m.setTarget(null);
    }
    static void volta(LivingEntity e) {
        if (!esta(e)) return;
        Regras.desliga(e, ESTADO);
        PacketDistributor.sendToPlayersTrackingEntityAndSelf(e, new Recados.Oculto(e.getId(), 0));
    }
    static boolean esta(LivingEntity e) { return !e.level().isClientSide && Regras.tem(e, ESTADO); }

    static void noCliente(net.minecraft.world.level.Level l, int id, int ticks) {
        if (ticks <= 0) VISTO.remove(id);
        else VISTO.put(id, l.getGameTime() + ticks);
    }
    /** No cliente. */
    public static boolean visto(Entity e) {
        if (VISTO.isEmpty()) return false;
        Long t = VISTO.get(e.getId());
        if (t == null) return false;
        if (t > e.level().getGameTime()) return true;
        VISTO.remove(e.getId());
        return false;
    }
    /** Se este é eu ou alguém do meu grupo. */
    public static boolean amigo(Entity e, Player eu) { return e == eu || e instanceof Lutador l && Time.amigoNoCliente(l, eu) || e instanceof Player p && Grupo.meus.contains(p.getGameProfile().getName()); }
    public static void esquece() { VISTO.clear(); }
}
