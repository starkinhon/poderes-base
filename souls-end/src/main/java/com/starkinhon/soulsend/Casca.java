package com.starkinhon.soulsend;

import static com.starkinhon.soulsend.Regras.*;

import java.util.Comparator;
import java.util.List;

import com.starkinhon.poderes.ModAttachments;
import com.starkinhon.poderes.combat.Combat;
import com.starkinhon.poderes.combat.Defense;
import com.starkinhon.poderes.combat.Freeze;
import com.starkinhon.poderes.combat.Intangible;
import com.starkinhon.poderes.combat.Stun;
import com.starkinhon.poderes.power.PowerData;
import com.starkinhon.poderes.power.PowerLogic;
import com.starkinhon.poderes.teatro.jogo.Atos;
import com.starkinhon.poderes.teatro.jogo.Atos.Ato;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

/**
 * Shift+V do Fim. Normal é a Casca Partida, a explosão evasiva: sai apanhando, atordoado, congelado ou agarrado, joga todo mundo longe e
 * quase não machuca. Com a vida no fim ({@link #NO_FIM}) e a {@link Recusa} ainda guardada, a mesma tecla é ela.
 * <p>Não passa pelas regras das outras teclas (PowerLogic.tryUse): elas barram quem está preso, e a tecla é a de uma ult.
 */
final class Casca {
    private Casca() {}

    static final int RECARGA = 400;
    static final float NO_FIM = .05f;
    // as mesmas horas da prévia (golpes/rompe.js)
    private static final double TS = 1.5, TE = 1.74, FIM = 6, RAIO = 6.5;

    /** true = a tecla era esta, e já foi cuidada. */
    static boolean tecla(ServerPlayer c, int tecla) {
        PowerData d = c.getData(ModAttachments.POWER);
        if (tecla != PowerData.SLOT_SHIFT_ULT || !d.power.equals("fim")) return false;
        // no meio da Recusa e no duelo da Dama o corpo é da cena até ela acabar
        if (Recusa.acontece(c) || Dama.noDuelo(c)) return true;
        if (c.getHealth() <= c.getMaxHealth() * NO_FIM && !Recusa.gasta(c)) {
            Recusa.comeca(c);
            return true;
        }
        if (d.cooldowns[tecla] > 0) return true;
        PowerLogic.enterCombat(c);
        rompe(c);
        if (!d.noCooldown) d.cooldowns[tecla] = RECARGA;
        PowerLogic.sync(c);
        return true;
    }

    /** Quem não é jogador (uma IA) entra por aqui, pela lista de golpes. */
    static boolean usa(LivingEntity c, ServerLevel m) {
        rompe(c);
        return true;
    }
    private static void rompe(LivingEntity c) {
        // o que ele mesmo estava fazendo para, e quem segurava ele solta
        for (Ato b : List.copyOf(Atos.vivos())) {
            if (b.dono == c && b.mandaNoCorpo()) b.corta();
            else if (b.segura(c)) b.corta(); // a mão que segurava abre: o resto daquele golpe não acontece
        }
        PowerLogic.interrupt(c);
        Freeze.freeAll(c);
        Stun.end(c);
        Defense.setGuard(c, false);
        c.removeEffect(MobEffects.MOVEMENT_SLOWDOWN);

        Vec3 o = Atos.pes(c);
        float giro = c.getYRot();
        List<LivingEntity> perto = Combat.inRadius(Combat.level(c), Combat.center(c), RAIO, c).stream().sorted(Comparator.comparingDouble(v -> v.distanceToSqr(c))).limit(5).toList();
        Atos.Pedido p = Fim.pede(c, "rompe").origem(o).giro(giro).par("n", perto.size()).trecho(TS, FIM).certo(TS).solta(TE + .3);
        for (int i = 0; i < perto.size(); i++) {
            Vec3 q = local(o, giro, perto.get(i).position());
            p.par("ax" + i, q.x).par("ay" + i, q.y).par("az" + i, q.z);
        }
        Ato a = p.comeca();
        // da tecla até ele estar livre nada pega nele
        Runnable larga = Intangible.shield(c, 14);
        a.seCortar(larga);
        a.em(TE, () -> {
            for (LivingEntity v : Combat.inRadius(a.mundo, o.add(0, 1, 0), RAIO, c)) {
                double u = Math.min(1, longe(v, o) / RAIO);
                fere(c, v, 12, 16, v.position().subtract(o), mistura(2.3, 1.3, u), mistura(.75, .5, u));
            }
        });
    }
}
