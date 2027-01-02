package com.starkinhon.soulsend;

import com.starkinhon.poderes.combat.Stun;
import com.starkinhon.poderes.power.PowerData;

import net.minecraft.world.entity.LivingEntity;

/**
 * O que cada um sente na luta, e como isso muda o jeito dele. Um humor por vez, e ele passa: o Vanguarda se enfurece quando um aliado cai, o Fim
 * brinca enquanto está ganhando e luta a sério no fim da vida, o Trapaceiro fica abusado ou assustado, o Clarão perde a paciência quando erra,
 * o Mestre quer juntar mais gente, e a Dama larga tudo por quem está morrendo.
 */
final class Humor {
    enum Qual { CALMO, FURIA, BRINCA, SERIO, ABUSADO, ASSUSTADO, IMPACIENTE, GANANCIA, AFLITA }

    private static final int FURIA = 200, ABUSO = 160, SUSTO = 120, PRESSA = 160, CONFERE = 100;

    private final Cabeca b;
    private final String quem;
    Qual qual = Qual.CALMO;
    private int ate;
    /** O golpe que ele ainda não sabe se acertou: quando foi, ou -1. */
    private int soltou = -1, qualGolpe = -1, erros;
    LivingEntity culpado, caindo;

    Humor(Cabeca b) {
        this.b = b;
        quem = b.eu.personagem();
    }
    boolean e(Qual q) { return qual == q; }
    private void fica(Qual q, int ticks) {
        qual = q;
        ate = b.agora() + ticks;
    }

    // ---------- o que acontece com ele ----------

    void golpeou(int slot) {
        if (corpo(slot) || soltou >= 0) return;
        soltou = b.agora();
        qualGolpe = slot;
    }
    private static boolean corpo(int slot) { return slot == PowerData.SLOT_STRONG || slot == PowerData.SLOT_BARRAGE || slot == PowerData.SLOT_DASH_ATTACK; }
    void acertou(LivingEntity v) {
        if (soltou >= 0) b.voz.acertou(v, qualGolpe);
        soltou = -1;
        erros = 0;
        if (e(Qual.IMPACIENTE)) ate = 0;
        if (quem.equals("trapaceiro") && !Regras.naFrente(v, b.eu.position(), -.25)) {
            if (!e(Qual.ABUSADO)) b.voz.pelasCostas();
            fica(Qual.ABUSADO, ABUSO);
        }
    }
    void aliadoCaiu(LivingEntity por) {
        if (!quem.equals("vanguarda") || por == null) return;
        culpado = por;
        fica(Qual.FURIA, FURIA);
    }

    void tick() {
        if (!Time.personalidade()) {
            qual = Qual.CALMO;
            return;
        }
        if (soltou >= 0 && b.agora() - soltou > CONFERE) {
            soltou = -1;
            if (b.alvo instanceof Lutador l) l.cabeca().voz.desviou();
            if (quem.equals("clarao") && ++erros >= 4) {
                erros = 0;
                fica(Qual.IMPACIENTE, PRESSA);
                b.voz.perdeuAPaciencia();
            }
        }
        double vida = Time.vida(b.eu);
        switch (quem) {
            case "fim" -> qual = vida < .35 ? Qual.SERIO : vida > .5 && b.alvo != null && vida > Time.vida(b.alvo) + .1 && b.apanhando() < .12 ? Qual.BRINCA : Qual.CALMO;
            case "trapaceiro" -> { if (b.apanhando() > .12 && !e(Qual.ASSUSTADO)) fica(Qual.ASSUSTADO, SUSTO); }
            case "mestre" -> qual = b.inimigos.stream().filter(x -> !(x instanceof Clone) && x.distanceTo(b.eu) < 28).count() > 1 ? Qual.GANANCIA : Qual.CALMO;
            case "dama" -> {
                caindo = null;
                for (LivingEntity a : b.aliados) if (a.isAlive() && Time.vida(a) < .3 && a.distanceTo(b.eu) < 40 && (caindo == null || Time.vida(a) < Time.vida(caindo))) caindo = a;
                // só enquanto tem o que fazer por ele
                qual = caindo != null && b.pronto(2) ? Qual.AFLITA : Qual.CALMO;
            }
            default -> {}
        }
        if (ate > 0 && b.agora() >= ate) {
            ate = 0;
            qual = Qual.CALMO;
        }
        if (e(Qual.FURIA) && culpado != null && !culpado.isAlive()) fica(Qual.CALMO, 0);
    }

    // ---------- o que muda ----------

    /** Quanto esse golpe ganha ou perde pelo humor; slot na ordem das teclas. */
    double nota(int slot) {
        return switch (qual) {
            case FURIA -> slot == 1 ? -60 : 16;
            case SERIO -> 10;
            case ABUSADO -> slot == 0 ? -25 : 10;
            case ASSUSTADO -> slot == 0 || slot == 2 || slot == PowerData.SLOT_EXTRA ? 25 : Regras.tem(b.eu, "oculto") ? -60 : -12;
            case IMPACIENTE -> slot == 2 ? 24 : 6;
            // sozinho embaixo do golpe grande não tem graça
            case GANANCIA -> slot != 3 ? 0 : Cabeca.cercam(b.alvo.position(), 11, b.inimigos) < 2 ? -22 : 12;
            case AFLITA -> slot == 2 || slot == 0 ? 10 : -60;
            default -> 0;
        };
    }
    double distancia(double d) {
        return switch (qual) {
            case FURIA -> 2.2;
            case BRINCA -> 7;
            case ABUSADO -> Math.min(d, 4);
            case ASSUSTADO -> 15;
            case IMPACIENTE -> 7;
            default -> d;
        };
    }
    int pausa(int p) {
        return switch (qual) {
            case FURIA, SERIO, IMPACIENTE -> p / 2;
            // olha a pessoa levantar antes de bater de novo
            case BRINCA -> p + 14 + b.sorte.nextInt(16);
            default -> p;
        };
    }
    double passo() { return e(Qual.BRINCA) ? .5 : 1; }
    /** Ganhando, ele não bate em quem está caído. */
    boolean poupa() { return e(Qual.BRINCA) && Stun.real(b.alvo); }
}
