package com.starkinhon.soulsend;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.BooleanSupplier;

import com.starkinhon.poderes.combat.Combat;
import com.starkinhon.poderes.combat.CombatMode;
import com.starkinhon.poderes.combat.Defense;
import com.starkinhon.poderes.combat.Freeze;
import com.starkinhon.poderes.combat.Fx;
import com.starkinhon.poderes.combat.Intangible;
import com.starkinhon.poderes.combat.Melee;
import com.starkinhon.poderes.combat.SkillSounds;
import com.starkinhon.poderes.combat.Stun;
import com.starkinhon.poderes.combat.UltPrep;
import com.starkinhon.poderes.movement.Movement;
import com.starkinhon.poderes.power.Ability;
import com.starkinhon.poderes.power.PowerData;
import com.starkinhon.poderes.power.PowerLogic;
import com.starkinhon.poderes.power.Powers;
import com.starkinhon.poderes.skill.TeleporteSpec;
import com.starkinhon.poderes.teatro.jogo.Atos;
import com.starkinhon.poderes.teatro.jogo.Atos.Ato;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/**
 * Como um dos seis pensa. Em cada tick ele vê quem está em volta e os golpes que vêm vindo, foge ou segura o que dá, escolhe o golpe que mais
 * vale naquela hora ({@link Jogadas}) e anda até o lugar de onde o personagem dele luta melhor. Ele só sabe o que um jogador saberia: não vê
 * quem está oculto, e leva um tempo pra reagir.
 */
final class Cabeca {
    /** As horas dos reflexos, em ticks: o mais rápido e o quanto varia. */
    private static final int REFLEXO = 4, VARIA = 5;
    /** O raio da luta pronta: passou disso, ele vai voltando. */
    private static final double CAMPO = 32;

    final Lutador eu;
    final RandomSource sorte;
    final Humor humor;
    final Voz voz;
    LivingEntity alvo;
    List<LivingEntity> inimigos = List.of(), aliados = List.of();
    double longe;
    boolean vejo;

    private int escolheu = -99, pausa, jogou = -99, socoAte, entra, lado = 1, trocaLado, parado, nasGuarda, fugindo, semVer;
    private Vec3 foge = Vec3.ZERO, antes = Vec3.ZERO;
    private float levou;
    private LivingEntity bateu;
    private int bateuEm = -999;

    /** O golpe que ele está fazendo: até quando segura a tecla, e o que ele faz enquanto o golpe acontece. */
    private BooleanSupplier segura;
    private Runnable durante;
    private int seguraAte, duranteAte;
    private boolean doSoco;

    Cabeca(Lutador eu) {
        this.eu = eu;
        sorte = eu.getRandom();
        humor = new Humor(this);
        voz = new Voz(this);
        lado = sorte.nextBoolean() ? 1 : -1;
    }

    int agora() { return eu.tickCount; }
    ServerLevel mundo() { return (ServerLevel) eu.level(); }

    void apanhou(LivingEntity quem, float quanto) {
        bateu = quem;
        bateuEm = agora();
        levou += quanto;
        voz.corta();
        Time.provocou(quem);
    }
    /** Quanto da vida ele perdeu nos últimos segundos. */
    double apanhando() { return levou / eu.getMaxHealth(); }
    LivingEntity quemBateu(int ticks) { return agora() - bateuEm <= ticks && bateu != null && bateu.isAlive() ? bateu : null; }

    // ---------- o tick ----------

    void pensa() {
        levou *= .975f;
        PowerData d = eu.dados();
        teclas(d);
        if (alvo != null && (!Time.inimigo(eu, alvo) || alvo.distanceToSqr(eu) > 200 * 200)) alvo = null;
        if (agora() - escolheu >= (alvo == null ? 5 : 15)) olhaEmVolta();
        if (alvo == null) {
            solta(d);
            if (!Freeze.isFrozen(eu) && !voz.tick(false)) descansa();
            return;
        }
        humor.tick();
        longe = Regras.longe(eu, alvo);
        vejo = eu.hasLineOfSight(alvo);
        semVer = vejo ? 0 : semVer + 1;
        if (durante != null && agora() < duranteAte) durante.run();
        else durante = null;
        if (Jogadas.escapa(this)) {
            larga();
            durante = null;
            voz.saiuDoCerco();
            return;
        }
        if (Freeze.isFrozen(eu)) {
            voz.corta();
            // a cena manda no corpo; o olhar continua nele
            if (durante == null) encara(Combat.center(alvo), 14);
            return;
        }
        if (!Stun.canAttack(eu)) {
            voz.corta();
            Defense.setGuard(eu, false);
            Jogadas.apanhando(this);
            return;
        }
        Perigo p = perigo();
        if (voz.tick(p != null)) return;
        boolean ocupado = p != null && reage(p);
        if (nasGuarda > 0 && --nasGuarda == 0) Defense.setGuard(eu, false);
        if (!ocupado && !Defense.isGuarding(eu) && d.busyTicks <= 0) ataca(d);
        anda();
    }
    private void teclas(PowerData d) {
        boolean s = segura != null && agora() < seguraAte && segura.getAsBoolean();
        if (!s) segura = null;
        d.abilityHeld = s && !doSoco;
        d.attackHeld = s && doSoco;
    }
    private void solta(PowerData d) {
        segura = null;
        d.abilityHeld = d.attackHeld = false;
        Defense.setGuard(eu, false);
    }
    private void descansa() {
        Vec3 v = eu.getDeltaMovement();
        // no time, quem não tem com quem brigar fica perto dos outros
        LivingEntity a = aliados.stream().min(Comparator.comparingDouble(eu::distanceToSqr)).orElse(null);
        if (a != null && a.distanceTo(eu) > 9) {
            encara(a.getEyePosition(), 12);
            vai(a.position().subtract(eu.position()), .8);
        } else eu.setDeltaMovement(v.x * .6, v.y, v.z * .6);
    }

    // ---------- ver ----------

    private void olhaEmVolta() {
        escolheu = agora();
        inimigos = mundo().getEntitiesOfClass(LivingEntity.class, eu.getBoundingBox().inflate(80, 50, 80), e -> Time.inimigo(eu, e));
        // ninguém por perto: a luta se espalhou, e ele vai atrás
        if (inimigos.isEmpty()) inimigos = Time.gente(mundo()).stream().filter(e -> e.distanceTo(eu) < 180 && Time.inimigo(eu, e)).toList();
        aliados = Time.aliados(eu);
        LivingEntity melhor = null;
        double nota = 1e9;
        for (LivingEntity e : inimigos) {
            double n = valor(e);
            if (n < nota) {
                nota = n;
                melhor = e;
            }
        }
        alvo = melhor;
    }
    /** Menor = mais vontade de brigar com ele. */
    private double valor(LivingEntity e) {
        double n = Math.min(70, e.distanceTo(eu)) * .9 + Time.vida(e) * 16;
        if (e == alvo) n -= 9;
        if (humor.e(Humor.Qual.FURIA) && e == humor.culpado) n -= 60;
        if (e == quemBateu(60)) n -= 9;
        if (Stun.real(e)) n -= 6;
        if (!eu.hasLineOfSight(e)) n += 8;
        if (e instanceof Clone c) n += c.morto() ? 12 : 3;
        if (intocavel(e)) n += 40;
        if (Time.equipe()) {
            // o time bate junto no mesmo; o Fim procura quem está sozinho e quem aguenta menos
            for (LivingEntity a : aliados) if (a instanceof Lutador l && l.cabeca().alvo == e) n -= 5;
            if (eu.personagem().equals("fim") && Personagens.gente(e)) {
                String q = Personagens.qual(e);
                n += q.equals("vanguarda") ? 7 : q.equals("dama") || q.equals("clarao") ? -5 : 0;
                if (cercam(e.position(), 9, inimigos) <= 1) n -= 6;
            }
        } else {
            // cada um por si: ninguém entra na briga de dois contra um de propósito
            for (LivingEntity o : inimigos) if (o instanceof Lutador l && l.cabeca().alvo == e) n += 12;
            // quem está ganhando é problema de todos
            n -= Time.vida(e) > Time.vida(eu) + .25 ? 10 : 0;
        }
        return n;
    }
    static int cercam(Vec3 onde, double r, List<LivingEntity> l) {
        int n = 0;
        for (LivingEntity e : l) if (e.isAlive() && e.position().distanceToSqr(onde) < r * r) n++;
        return n;
    }
    /** Os inimigos a essa distância dele. */
    int perto(double r) { return cercam(eu.position(), r, inimigos); }
    boolean intocavel(LivingEntity e) { return Intangible.untouchableBy(e, eu) || Fim.parado(e) && !eu.personagem().equals("fim"); }

    /** Se um aliado está levando o corpo do alvo numa cena dos dois: empurrar ou agarrar agora estraga o golpe dele. */
    boolean presoPorAliado() {
        for (Ato a : Atos.vivos()) if (a.dono != eu && !a.cortado() && Combat.friendly(eu, a.dono) && (a.alvo == alvo && a.agora() < a.cena.pares().getOrDefault("preso1", -1.) && a.agora() > a.cena.pares().getOrDefault("preso0", 1e9) - .4 || segurandoNaArea(a))) return true;
        return false;
    }
    private boolean segurandoNaArea(Ato a) {
        String g = a.cena.quem() + a.cena.golpe();
        double t = a.agora();
        return (g.equals("mesv") && t > 1.5 && t < 7.7 || g.equals("damav") && t > .8 && t < 3.6) && alvo.position().distanceTo(a.ponto(0, 0, a.cena.pares().getOrDefault("alvo", 10.))) < 13;
    }
    /** Ele está preparando um golpe que ainda dá pra cortar. */
    boolean preparando(LivingEntity e) {
        if (UltPrep.preparing(e)) return true;
        for (Ato a : Atos.vivos()) if (a.dono == e && a.mandaNoCorpo() && a.agora() < .9 && a.tick() > REFLEXO) return true;
        return false;
    }

    /** O alvo não tem como sair do lugar agora: atordoado, ou no meio de um golpe comprido dele. */
    boolean facil() {
        if (Stun.real(alvo) || Freeze.isFrozen(alvo)) return true;
        for (Ato a : Atos.vivos()) if (a.dono == alvo && a.mandaNoCorpo() && a.tick() > REFLEXO) return true;
        return false;
    }

    private Perigo perigo() {
        Perigo pior = null;
        for (Ato a : List.copyOf(Atos.vivos())) {
            if (a.dono == eu || a.mundo != eu.level() || !Combat.isTarget(eu, a.dono) || Combat.friendly(a.dono, eu)) continue;
            // cada um percebe cada golpe no seu tempo; o que sai do nada, de quem está oculto, ele só percebe tarde
            if (a.tick() < REFLEXO + Math.floorMod(a.cena.id() * 31 + eu.getId() * 7, VARIA) + (Ocultos.esta(a.dono) ? 8 : 0)) continue;
            // e de vez em quando ele simplesmente não vê, como qualquer um
            if (Math.floorMod(a.cena.id() * 7919 + eu.getId() * 104729, 100) >= (Chefe.vidas(eu) > 1 ? 88 : 66)) continue;
            Perigo p = Perigo.de(a, eu);
            if (p != null && p.falta() < 1.6 && (pior == null || p.falta() - p.forca() / 300 < pior.falta() - pior.forca() / 300)) pior = p;
        }
        return pior;
    }
    /** true = está ocupado se salvando. */
    private boolean reage(Perigo p) {
        if (Jogadas.defende(this, p)) return true;
        double f = p.falta();
        foge = p.foge();
        fugindo = 4;
        boolean meta = p.area() ? f < 1.1 : f < .42;
        if (meta && corre(p.foge())) return true;
        // não deu pra sair: guarda de frente pra quem vem
        if (p.segura() && f < .3 && f > -.15 && !Defense.isGuarding(eu) && Defense.meter(eu) > .25) {
            encara(Combat.center(p.ato().dono), 180);
            guarda(12);
            return true;
        }
        return p.area() || f < .5;
    }
    void guarda(int ticks) {
        CombatMode.enter(eu);
        Defense.setGuard(eu, true);
        nasGuarda = Math.max(nasGuarda, ticks);
    }
    /** O dash, ou o desvio de lado quando o dash está gasto. */
    boolean corre(Vec3 pra) {
        if (pra.lengthSqr() < .01 || !chao(eu.position().add(pra.normalize().scale(6)))) pra = pra.reverse();
        Defense.setGuard(eu, false);
        double g = Math.toRadians(eu.getYRot()), s = Math.sin(g), c = Math.cos(g);
        float frente = (float) (-pra.x * s + pra.z * c), esq = (float) (pra.x * c + pra.z * s);
        if (Movement.tryPerform(eu, Movement.Kind.DASH, frente, esq)) return true;
        if (Math.abs(esq) > .5 && Movement.tryPerform(eu, Movement.Kind.DESVIO, 0, esq)) return true;
        return frente < -.5 && Movement.tryPerform(eu, Movement.Kind.ESQUIVA, -1, 0);
    }

    // ---------- bater ----------

    private final List<Jogada> opcoes = new ArrayList<>();
    /** aim null = o alvo; controla = ticks em que esse golpe prende o alvo. */
    record Jogada(int slot, double nota, Vec3 mira, int segura, Runnable durante, int controla) {}

    /** Uma recarga pronta (e a barra, se for a ult). */
    boolean pronto(int slot) {
        PowerData d = eu.dados();
        return d.cooldowns[slot] <= 0 && !(Estoque.selado(eu) && !PowerLogic.isBaseAttack(slot)) && (!PowerData.isUlt(slot) || d.ult >= PowerData.MAX_ULT);
    }
    void op(int slot, double nota) { op(slot, nota, null, 0, null, 0); }
    void op(int slot, double nota, int controla) { op(slot, nota, null, 0, null, controla); }
    void op(int slot, double nota, Vec3 mira, int segura, Runnable durante, int controla) {
        if (nota <= 0 || !pronto(slot)) return;
        if (controla > 0) {
            // um controle em cima do outro é desperdício: espera o dele acabar
            if (!Time.podePrender(eu, alvo) || presoPorAliado()) return;
            if (Stun.real(alvo)) nota -= 25;
            else if (preparando(alvo)) nota += 22;
        }
        if (PowerData.isUlt(slot) && Time.ultDoTime(eu) && !presoPorAliado()) nota -= 45;
        nota += humor.nota(slot);
        opcoes.add(new Jogada(slot, nota + sorte.nextInt(14), mira, segura, durante, controla));
    }

    private void ataca(PowerData d) {
        if (humor.poupa()) return;
        if (--pausa > 0 && !Stun.real(alvo) || agora() % 2 != eu.getId() % 2) {
            soca(d);
            return;
        }
        if (intocavel(alvo)) return;
        opcoes.clear();
        Jogadas.escolhe(this);
        Jogada j = opcoes.stream().max(Comparator.comparingDouble(Jogada::nota)).orElse(null);
        if (j == null || j.nota < 38 || !usa(j.slot, j.mira, j.segura, j.durante)) {
            soca(d);
            return;
        }
        if (j.controla > 0) Time.prende(eu, alvo, j.controla);
        humor.golpeou(j.slot);
        // um golpe atrás do outro só quando é pra emendar; fora disso ele respira e luta com o corpo
        pausa = humor.pausa(Chefe.vidas(eu) > 1 ? 2 + sorte.nextInt(5) : 7 + sorte.nextInt(13));
        entra = Math.max(entra, 24 + sorte.nextInt(20));
    }
    /** Aperta a tecla mirando no alvo (ou num ponto). */
    boolean usa(int slot, Vec3 mira, int segurar, Runnable faz) {
        PowerData d = eu.dados();
        if (!pronto(slot)) return false;
        float yaw = eu.getYRot(), pit = eu.getXRot();
        encara(mira != null ? mira : Combat.center(alvo), 180);
        Defense.setGuard(eu, false);
        nasGuarda = 0;
        boolean base = PowerLogic.isBaseAttack(slot);
        d.abilityHeld = segurar > 0 && !base;
        d.attackHeld = segurar > 0 && base;
        if (!PowerLogic.cast(eu, slot)) {
            d.abilityHeld = d.attackHeld = false;
            eu.setYRot(yaw);
            eu.setXRot(pit);
            return false;
        }
        Ability a = PowerLogic.ability(Powers.get(d.power), slot);
        d.cooldowns[slot] = Math.max(d.cooldowns[slot], a.cooldown());
        if (PowerData.isUlt(slot)) {
            d.ult = 0;
            Time.soltouUlt(eu);
        }
        jogou = agora();
        doSoco = base;
        seguraAte = agora() + segurar;
        segura = segurar > 0 ? () -> true : null;
        durante = faz;
        duranteAte = agora() + 160;
        return true;
    }
    void larga() { segura = null; }
    /** Aperta de novo a tecla de um golpe que está acontecendo. */
    boolean toca(int slot) { return Atos.tecla(eu, slot); }

    private void soca(PowerData d) {
        if (intocavel(alvo) || alvo.getY() - eu.getY() > 3.2) return;
        if (Regras.tem(eu, "oculto")) return;
        if (longe > 5 && longe < 10 && entra > 0 && vejo && sorte.nextInt(8) == 0 && pronto(PowerData.SLOT_DASH_ATTACK)) {
            usa(PowerData.SLOT_DASH_ATTACK, null, 0, null);
            return;
        }
        if (longe > 4.4 || !vejo) return;
        entra = Math.max(entra, 8);
        boolean aberto = Stun.real(alvo) && !presoPorAliado();
        if (aberto && longe < 3.4 && pronto(PowerData.SLOT_STRONG) && usa(PowerData.SLOT_STRONG, null, 6 + sorte.nextInt(14), null)) return;
        if (longe < 3 && pronto(PowerData.SLOT_BARRAGE) && sorte.nextInt(aberto ? 6 : 40) == 0 && usa(PowerData.SLOT_BARRAGE, null, 24 + sorte.nextInt(20), null)) return;
        if (agora() >= socoAte) {
            encara(Combat.center(alvo), 180);
            if (Melee.normalHit(eu, alvo)) socoAte = agora() + 2 + sorte.nextInt(3);
        }
        // entre um soco e outro, às vezes guarda o que vem
        else if (!aberto && d.punchDelay > 3 && sorte.nextInt(30) == 0 && alvo.distanceTo(eu) < 4) guarda(7 + sorte.nextInt(8));
    }

    // ---------- andar ----------

    void encara(Vec3 p, float passo) {
        Vec3 d = p.subtract(eu.getEyePosition());
        float yaw = (float) Math.toDegrees(Math.atan2(-d.x, d.z)), pit = (float) -Math.toDegrees(Math.atan2(d.y, Math.hypot(d.x, d.z)));
        eu.setYRot(Mth.approachDegrees(eu.getYRot(), yaw, passo));
        eu.setXRot(Mth.clamp(Mth.approachDegrees(eu.getXRot(), pit, passo), -90, 90));
        eu.yHeadRot = eu.getYRot();
        eu.yBodyRot = Mth.approachDegrees(eu.yBodyRot, eu.getYRot(), Math.max(14, passo * .5f));
    }

    private void anda() {
        encara(Combat.center(alvo), 26);
        if (eu.isInWater() || eu.isInLava()) eu.setDeltaMovement(eu.getDeltaMovement().add(0, .05, 0));
        if (fugindo > 0) {
            fugindo--;
            vai(foge, 1);
            return;
        }
        if (entra > 0) entra--;
        if (--trocaLado <= 0) {
            trocaLado = 12 + sorte.nextInt(26);
            if (sorte.nextInt(3) != 0) lado = -lado;
            if (sorte.nextInt(4) == 0 && longe < 14) pula();
        }
        if (entra <= 0 && sorte.nextInt(55) == 0) entra = 26 + sorte.nextInt(30);
        Vec3 ate = alvo.position().subtract(eu.position()).multiply(1, 0, 1), f = longe < .01 ? Combat.flatLook(eu) : ate.scale(1 / longe), l = new Vec3(-f.z, 0, f.x);
        boolean aberto = Stun.real(alvo) && !presoPorAliado() && !intocavel(alvo);
        boolean medo = humor.e(Humor.Qual.ASSUSTADO);
        double quer = !medo && !humor.e(Humor.Qual.BRINCA) && (entra > 0 || aberto || semTecnica()) ? 2.2 : humor.distancia(Jogadas.distancia(this));
        if (intocavel(alvo)) quer = Math.max(quer, 7);
        Vec3 posto = quer > 2.5 || Time.equipe() ? Jogadas.posto(this, quer) : null, anda;
        if (posto != null) {
            Vec3 d = posto.subtract(eu.position()).multiply(1, 0, 1);
            double n = d.length();
            anda = n < .6 ? Vec3.ZERO : d.scale(Math.min(1, n * .4) / n);
            anda = anda.add(l.scale(lado * (n < 4 ? .6 : .15)));
        } else anda = f.scale(Mth.clamp((longe - quer) * .6, -.8, 1)).add(l.scale(lado * (longe > 9 ? .25 : .7)));
        // não gruda em ninguém do time: um golpe em área pega menos gente
        for (LivingEntity a : aliados) {
            double d = a.distanceTo(eu);
            if (d < 3.5 && d > .01) anda = anda.add(eu.position().subtract(a.position()).multiply(1, 0, 1).scale((3.5 - d) / d * .35));
        }
        Vec3 c = Time.centro(eu);
        if (c != null) {
            Vec3 d = c.subtract(eu.position()).multiply(1, 0, 1);
            double n = d.length();
            if (n > CAMPO) anda = anda.add(d.scale(Math.min(1.6, (n - CAMPO) / 10) / n));
        }
        if (humor.e(Humor.Qual.AFLITA)) {
            anda = humor.caindo.position().subtract(eu.position()).multiply(1, 0, 1);
            if (anda.length() > 9 && sorte.nextInt(12) == 0) corre(anda);
            anda = anda.length() < 3 ? Vec3.ZERO : anda.normalize();
        }
        vai(anda, humor.passo());
        aproxima();
    }
    /** As técnicas que dão pra usar de longe acabaram. */
    private boolean semTecnica() {
        for (int i = 0; i < 3; i++) if (eu.dados().cooldowns[i] < 30) return false;
        return true;
    }
    /** Longe demais, ou sem conseguir chegar: dash, e o teleporte do Ctrl duas vezes, com a recarga de um jogador. */
    private void aproxima() {
        boolean preso = eu.position().distanceToSqr(antes) < .002;
        antes = eu.position();
        parado = preso && longe > 5 ? parado + 1 : Math.max(0, parado - 2);
        if (longe > 18 && vejo && sorte.nextInt(25) == 0) corre(alvo.position().subtract(eu.position()).multiply(1, 0, 1));
        if (longe > 30 || parado > 25 || semVer > 60 || eu.getY() < alvo.getY() - 8 && semVer > 20) if (teleporta()) parado = semVer = 0;
    }
    boolean teleporta() {
        TeleporteSpec s = TeleporteSpec.get();
        long t = eu.level().getGameTime();
        if (t < Movement.data(eu).teleportReadyAt || !Movement.free(eu) || alvo.distanceTo(eu) > s.alcance() || UltPrep.blocks(eu, alvo) || !alvo.onGround() || dentroDeOutra()) return false;
        // quem luta de longe chega de longe
        double d = s.distanciaFrente() + Math.max(0, Jogadas.distancia(this) - 5);
        Vec3 frente = Combat.flatLook(alvo);
        for (double g : new double[]{0, 40, -40, 80, -80, 180}) for (double y : new double[]{0, 1, -1, 2, -2}) {
            Vec3 p = alvo.position().add(frente.yRot((float) Math.toRadians(g)).scale(d)).add(0, y, 0);
            if (!mundo().noCollision(eu, eu.getDimensions(eu.getPose()).makeBoundingBox(p)) || !chao(p)) continue;
            Movement.data(eu).teleportReadyAt = t + s.recargaTicks();
            Vec3 de = eu.position().add(0, 1, 0), pra = p.add(0, 1, 0), olha = Combat.center(alvo).subtract(pra).normalize();
            eu.teleportTo(p.x, p.y, p.z);
            eu.setDeltaMovement(Vec3.ZERO);
            encara(Combat.center(alvo), 180);
            SkillSounds.play(mundo(), s.sons(), "saida", 0, 0, o -> de, List.of());
            SkillSounds.play(mundo(), s.sons(), "chegada", 0, 0, o -> pra, List.of());
            Fx.effects(mundo(), "padrao.teleporte", false, "saida", de, olha);
            Fx.effects(mundo(), "padrao.teleporte", false, "chegada", pra, olha);
            return true;
        }
        return false;
    }
    /** Ele está de um lado de uma barreira da Dama e o alvo do outro: nada atravessa. */
    private boolean dentroDeOutra() {
        for (Barreira b : Barreira.VIVAS) if (b.ato.mundo == eu.level() && b.lado(b.ato.cena.praGolpe(eu.position())) < 0 != b.lado(b.ato.cena.praGolpe(alvo.position())) < 0) return true;
        return false;
    }

    /** Anda nessa direção (tamanho 1 = correndo), subindo no que estiver na frente e sem cair de lugar alto. */
    void vai(Vec3 dir, double quanto) {
        if (dir.lengthSqr() > 1) dir = dir.normalize();
        Vec3 v = eu.getDeltaMovement();
        double vel = .28 * eu.getAttributeValue(Attributes.MOVEMENT_SPEED) / .1 * quanto;
        vel = Math.min(.62, vel);
        boolean solo = eu.onGround();
        if (solo && dir.lengthSqr() > .05) {
            Vec3 p = eu.position().add(dir.normalize().scale(1.6));
            if (!chao(p) && (alvo == null || alvo.getY() > eu.getY() - 6)) {
                lado = -lado;
                dir = dir.scale(-.5);
            }
        }
        // no ar, e logo depois de um tranco, ele manda pouco no corpo
        double manda = eu.hurtTime > 4 ? .05 : solo ? .5 : .12;
        if (solo || v.horizontalDistance() < vel * 1.3 || eu.hurtTime == 0) eu.setDeltaMovement(Mth.lerp(manda, v.x, dir.x * vel), v.y, Mth.lerp(manda, v.z, dir.z * vel));
        if (eu.horizontalCollision && dir.lengthSqr() > .05) pula();
        else if (!solo && eu.horizontalCollision) Movement.tryPerform(eu, Movement.Kind.PULO_DUPLO, 1, 0);
    }
    void pula() {
        if (eu.onGround()) {
            eu.setDeltaMovement(eu.getDeltaMovement().multiply(1, 0, 1).add(0, .42, 0));
            eu.hasImpulse = true;
        } else if (eu.getDeltaMovement().y < .05) Movement.tryPerform(eu, Movement.Kind.PULO_DUPLO, 1, 0);
    }
    /** Tem onde pisar ali, no máximo uns 9 blocos abaixo. */
    boolean chao(Vec3 p) { return mundo().clip(new ClipContext(p.add(0, 1.2, 0), p.subtract(0, 9, 0), ClipContext.Block.COLLIDER, ClipContext.Fluid.ANY, eu)).getType() != HitResult.Type.MISS; }

    /** Tem tiro vindo na direção dele. */
    boolean tiroVindo() {
        return !mundo().getEntitiesOfClass(Projectile.class, eu.getBoundingBox().inflate(9), t -> t.getOwner() != eu && !Combat.friendly(t.getOwner(), eu) && t.getDeltaMovement().dot(eu.position().subtract(t.position())) > 0).isEmpty();
    }
    String diz() { return "alvo " + (alvo == null ? "nenhum de " + inimigos.size() : alvo.getType().toShortString() + " a " + Math.round(longe)) + (vejo ? "" : ", sem ver há " + semVer) + ", golpe há " + desdeQueJogou(); }
    int desdeQueJogou() { return agora() - jogou; }
}
