package com.starkinhon.soulsend;

import static com.starkinhon.soulsend.Regras.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import com.starkinhon.poderes.ModAttachments;
import com.starkinhon.poderes.combat.Combat;
import com.starkinhon.poderes.combat.Freeze;
import com.starkinhon.poderes.combat.Intangible;
import com.starkinhon.poderes.combat.Stun;
import com.starkinhon.poderes.power.PowerData;
import com.starkinhon.poderes.power.PowerLogic;
import com.starkinhon.poderes.teatro.jogo.Atos;
import com.starkinhon.poderes.teatro.jogo.Atos.Ato;

import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.network.PacketDistributor;

/**
 * Recusar a Morte, do Fim: sai sozinha no golpe que ia matar ele, ou antes, na tecla, com a vida no fim ({@link Casca}). O tick para pra todo mundo em volta, o corpo dele quebra, se
 * remonta com 35% da vida, e a volta do tick joga todos pra longe. Uma vez por luta: volta a valer quando ele morre de verdade ou passa
 * dois minutos sem brigar.
 */
final class Recusa {
    private Recusa() {}

    // as mesmas horas da prévia (golpes/recusa.js)
    private static final double TF = 1.72, TR = 4.75, TO = 6.45, FIM = 11.4, VIDA = .35, RAIO = 30, EMPURRA = 24;
    private static final int PAZ = 2400;

    /** Quem já usou, e a hora em que brigou pela última vez. */
    private static final Map<UUID, Long> USOU = new HashMap<>();
    private static final Set<UUID> AGORA = new HashSet<>(), CONTEI = new HashSet<>();

    static void briga(LivingEntity e) { if (e != null) USOU.computeIfPresent(e.getUUID(), (k, v) -> e.level().getGameTime()); }
    static void limpa() {
        USOU.clear();
        AGORA.clear();
        CONTEI.clear();
    }
    static boolean gasta(LivingEntity e) {
        Long t = USOU.get(e.getUUID());
        return t != null && e.level().getGameTime() - t < PAZ;
    }

    static void morre(LivingDeathEvent e) {
        if (!Personagens.gente(e.getEntity()) || e.getSource().is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            USOU.remove(e.getEntity().getUUID());
            return;
        }
        LivingEntity c = e.getEntity();
        if (AGORA.contains(c.getUUID())) {
            c.setHealth(Math.max(1, c.getHealth()));
            e.setCanceled(true);
            return;
        }
        if (!Estoque.ehFim(c) || gasta(c)) {
            USOU.remove(c.getUUID());
            return;
        }
        e.setCanceled(true);
        c.setHealth(1);
        comeca(c);
    }
    static boolean acontece(LivingEntity e) { return AGORA.contains(e.getUUID()); }
    static void comeca(LivingEntity c) {
        c.clearFire();
        USOU.put(c.getUUID(), c.level().getGameTime());
        if (c instanceof ServerPlayer p) conta(p);
        recusa(c, (ServerLevel) c.level());
    }
    /** O cliente precisa saber se ela ainda está guardada, pra trocar o ícone da tecla quando a vida chega no fim. */
    private static void conta(ServerPlayer p) {
        boolean g = gasta(p);
        if (g ? CONTEI.add(p.getUUID()) : CONTEI.remove(p.getUUID())) PacketDistributor.sendToPlayer(p, new Recados.Recusou(g));
    }
    static void saiu(ServerPlayer p) { CONTEI.remove(p.getUUID()); }
    static void tick(MinecraftServer s) {
        if (s.getTickCount() % 20 == 0) for (ServerPlayer p : s.getPlayerList().getPlayers()) {
            conta(p);
            // antes da 0.8.0 a tecla ficava gasta; agora ela é da Casca Partida
            int[] r = p.getData(ModAttachments.POWER).cooldowns;
            if (r[PowerData.SLOT_SHIFT_ULT] > PAZ) {
                r[PowerData.SLOT_SHIFT_ULT] = 0;
                PowerLogic.sync(p);
            }
        }
    }

    private static void recusa(LivingEntity c, ServerLevel m) {
        AGORA.add(c.getUUID());
        Vec3 o = Atos.pes(c);
        float giro = c.getYRot();
        List<LivingEntity> l = m.getEntitiesOfClass(LivingEntity.class, AABB.ofSize(o, RAIO * 2, RAIO * 2, RAIO * 2), e -> e != c && e.isAlive() && !e.isSpectator() && !(e instanceof ServerPlayer p && p.isCreative()) && e.distanceToSqr(o) < RAIO * RAIO);
        // o que cada um estava fazendo para ali; quem segurava o Fim solta
        for (Ato b : List.copyOf(Atos.vivos())) {
            if (b.dono == c || l.contains(b.dono)) b.corta();
            else if (b.alvo == c || l.contains(b.alvo)) b.escapou();
        }
        Freeze.freeAll(c);
        Atos.Pedido p = Fim.pede(c, "recusa").origem(o).giro(giro).trecho(TF, FIM).certo(TF).solta(TO + 1.1).preso(0, TO + .02).par("figura", 1).par("veem", 1);
        int n = 0;
        for (LivingEntity v : l) if (Personagens.gente(v) && n < 8) {
            Vec3 q = local(o, giro, v.position());
            p.par("gente" + n, v.getId()).par("gx" + n, q.x).par("gy" + n, q.y).par("gz" + n, q.z);
            n++;
        }
        Ato a = p.par("n", n).comeca();

        int ticks = (int) Math.ceil((TO - TF) * 20) + 4;
        List<Runnable> larga = new ArrayList<>();
        larga.add(Intangible.shield(c, ticks + 20));
        larga.add(Freeze.hold(c, ticks, age -> o));
        for (LivingEntity v : l) {
            Vec3 q = v.position();
            larga.add(Freeze.hold(v, ticks, age -> q));
        }
        // o que estava no ar também para, e segue de onde estava
        Map<Projectile, Vec3> tiros = new HashMap<>();
        for (Projectile t : m.getEntitiesOfClass(Projectile.class, AABB.ofSize(o, RAIO * 2, RAIO * 2, RAIO * 2), t -> t.isAlive() && !t.isNoGravity())) tiros.put(t, t.getDeltaMovement());
        tiros.keySet().forEach(t -> {
            t.setNoGravity(true);
            t.setDeltaMovement(Vec3.ZERO);
            t.hurtMarked = true;
        });
        Runnable volta = () -> {
            AGORA.remove(c.getUUID());
            larga.forEach(Runnable::run);
            larga.clear();
            tiros.forEach((t, v) -> {
                t.setNoGravity(false);
                t.setDeltaMovement(v);
                t.hurtMarked = true;
            });
            tiros.clear();
        };
        a.seCortar(volta);
        float vida = (float) (c.getMaxHealth() * VIDA);
        a.entre(TR, TO, t -> { if (c.isAlive()) c.setHealth(Math.max(c.getHealth(), vida * (float) ((t - TR) / (TO - .12 - TR)))); });
        a.em(TO + .02, () -> {
            volta.run();
            if (c.isAlive()) c.setHealth(Math.max(c.getHealth(), vida));
        });
        // a onda não fere: só tira todo mundo de perto
        onda(a, TO + .03, TO + .03 + EMPURRA / 34, t -> (t - TO) * 34 + 1, () -> o, 14, v -> {
            if (!Combat.isTarget(v, c)) return;
            double d = longe(v, o);
            Combat.pushFrom(v, o, mistura(2.1, .9, d / EMPURRA), mistura(.85, .45, d / EMPURRA));
            Stun.apply(v, 24);
        });
    }
}
