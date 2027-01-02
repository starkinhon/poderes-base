package com.starkinhon.soulsend;

import static com.starkinhon.soulsend.Regras.*;

import java.util.Comparator;
import java.util.List;

import com.starkinhon.poderes.combat.Combat;
import com.starkinhon.poderes.combat.Freeze;
import com.starkinhon.poderes.combat.Stamina;
import com.starkinhon.poderes.combat.Stun;
import com.starkinhon.poderes.power.PowerData;
import com.starkinhon.poderes.teatro.jogo.Atos;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

/**
 * O jeito de cada um dos seis: que golpe vale quanto em cada situação, de onde ele gosta de lutar, e como se defende. As notas vão de 0 a 100 e
 * pouco; abaixo de uns 40 ele prefere guardar o golpe.
 */
final class Jogadas {
    private Jogadas() {}

    private static final int Z = 0, X = 1, C = 2, V = 3, B = PowerData.SLOT_EXTRA, SZ = PowerData.SLOT_SHIFT, SX = SZ + 1, SC = SZ + 2, SB = SZ + 4;

    /** O kit que está nas teclas: o dele, ou o que o Fim roubou. */
    private static String kit(Cabeca b) {
        String k = Estoque.ativo(b.eu.dados().power);
        return k.isEmpty() ? b.eu.personagem() : k;
    }
    private static boolean entre(double x, double a, double b) { return x >= a && x <= b; }

    static void escolhe(Cabeca b) {
        switch (kit(b)) {
            case "clarao" -> clarao(b);
            case "vanguarda" -> vanguarda(b);
            case "mestre" -> mestre(b);
            case "trapaceiro" -> trapaceiro(b);
            case "dama" -> dama(b);
            default -> fim(b);
        }
        if (!Estoque.ativo(b.eu.dados().power).isEmpty()) devolveKit(b);
    }

    /** De que distância ele gosta de lutar enquanto tem golpe pra usar. */
    static double distancia(Cabeca b) {
        return switch (kit(b)) {
            case "clarao" -> 14;
            case "vanguarda" -> 4.5;
            case "mestre" -> 9;
            case "trapaceiro" -> tem(b.eu, "oculto") ? 2 : 9;
            case "dama" -> tem(b.eu, "veu") ? 2.5 : 11;
            default -> b.perto(7) >= 2 ? 16 : 9;
        };
    }

    /** O lugar dele na luta; null = só cuidar da distância. */
    static Vec3 posto(Cabeca b, double quer) {
        LivingEntity eu = b.eu, v = b.alvo;
        Vec3 o = v.position();
        // escondido, ele vai pelas costas
        if (tem(eu, "oculto")) return o.subtract(Combat.flatLook(v).scale(2.2));
        if (!Time.equipe() || b.aliados.isEmpty()) {
            // cercado, sai pro lado onde tem menos gente
            if (b.perto(8) < 2) return null;
            Vec3 m = Vec3.ZERO;
            for (LivingEntity e : b.inimigos) if (e.distanceToSqr(eu) < 144) m = m.add(eu.position().subtract(e.position()).multiply(1, 0, 1).normalize());
            return m.lengthSqr() < .05 ? null : eu.position().add(m.normalize().scale(8));
        }
        Vec3 meio = Vec3.ZERO;
        for (LivingEntity a : b.aliados) meio = meio.add(a.position());
        meio = meio.scale(1. / b.aliados.size());
        Vec3 pra = meio.subtract(o).multiply(1, 0, 1);
        if (pra.lengthSqr() < 1) pra = eu.position().subtract(o).multiply(1, 0, 1);
        pra = pra.lengthSqr() < .01 ? Combat.flatLook(v) : pra.normalize();
        return switch (b.eu.personagem()) {
            // a parede: entre o Fim e quem está pior
            case "vanguarda" -> {
                if (b.humor.e(Humor.Qual.FURIA)) yield null;
                LivingEntity fraco = fraco(b, 30, .6);
                Vec3 d = fraco == null ? pra : fraco.position().subtract(o).multiply(1, 0, 1).normalize();
                yield o.add(d.scale(Math.min(quer, 3.5)));
            }
            // dois pelos lados e um por trás: um golpe em linha nunca pega todos
            case "mestre" -> o.add(pra.yRot((float) Math.toRadians(75)).scale(quer));
            case "clarao" -> o.add(pra.yRot((float) Math.toRadians(-60)).scale(quer));
            case "trapaceiro" -> o.add(pra.yRot((float) Math.toRadians(170)).scale(quer));
            case "dama" -> {
                LivingEntity fraco = fraco(b, 40, .5);
                yield fraco != null && longe(eu, fraco) > 12 ? fraco.position().add(pra.scale(2)) : o.add(pra.yRot((float) Math.toRadians(12)).scale(quer + 2));
            }
            default -> null;
        };
    }
    /** O aliado mais machucado dentro desse raio, se estiver abaixo dessa parte da vida. */
    private static LivingEntity fraco(Cabeca b, double r, double vida) {
        return b.aliados.stream().filter(a -> a.isAlive() && a.distanceTo(b.eu) < r && Time.vida(a) < vida).min(Comparator.comparingDouble(Time::vida)).orElse(null);
    }

    // ---------- o que todos olham ----------

    private static boolean parado(LivingEntity v) { return Stun.real(v) || Freeze.isFrozen(v); }
    /** Quem está quase morrendo vale o golpe que fecha. */
    private static double fecha(Cabeca b, double dano) { return b.alvo.getHealth() < dano * forca(b.eu) * 1.1 ? 30 : 0; }
    /** Quantos inimigos cabem nesse raio em volta do alvo, contando ele. */
    private static int juntos(Cabeca b, double r) { return Cabeca.cercam(b.alvo.position(), r, b.inimigos); }

    // ---------- Clarão: bate de longe e fecha a conta ----------

    private static void clarao(Cabeca b) {
        boolean forma = tem(b.eu, "forma");
        double k = forma ? 2 : 1, d = b.longe;
        if (!forma && d > 7 && b.perto(7) == 0) b.op(B, 88);
        if (b.vejo && d < 32 * k) b.op(V, (parado(b.alvo) || b.presoPorAliado() ? 105 : 48) + fecha(b, 120 * k) + 8 * (juntos(b, 6 * k) - 1));
        if (b.vejo && d < 22 * k) b.op(Z, 56 + fecha(b, 55 * k) + (b.presoPorAliado() ? -40 : 0) + 5 * b.perto(20), 30);
        if (b.vejo && entre(d, 3, 18 * k)) b.op(X, 52 + fecha(b, 70 * k) + (b.presoPorAliado() ? -30 : 0) + (parado(b.alvo) ? 14 : 0));
        if (entre(d, 5, 40)) b.op(C, 50 + 9 * (juntos(b, 9) - 1) + (b.perto(5) > 0 ? 14 : 0) + (b.presoPorAliado() ? -20 : 0), null, 0, mergulho(b), 0);
    }
    /** No alto ele acompanha o alvo com o olhar e mergulha quando dá. */
    private static Runnable mergulho(Cabeca b) {
        int quando = b.agora() + 31 + b.sorte.nextInt(22);
        return () -> {
            b.encara(b.alvo.position().add(0, .4, 0), 40);
            if (b.agora() >= quando && b.vejo && (b.alvo.onGround() || b.agora() > quando + 14)) b.toca(C);
        };
    }

    // ---------- Vanguarda: a parede ----------

    private static void vanguarda(Cabeca b) {
        double d = b.longe;
        boolean solto = !b.presoPorAliado();
        if (b.vejo && d < 18 && solto) b.op(V, (parado(b.alvo) ? 104 : 46) + fecha(b, 190), 130);
        if (b.vejo && entre(d, 3, 25)) b.op(Z, 54 + 8 * (juntos(b, 8) - 1) + fecha(b, 48) + (b.facil() ? 10 : 0));
        LivingEntity a = fraco(b, 30, .55);
        // alguém do time apanhando de perto: ele tira o inimigo de cima
        boolean salva = a != null && a.distanceTo(b.alvo) < 6;
        if (b.vejo && entre(d, 2.4, 9.5) && solto) b.op(C, 52 + fecha(b, 62) + (salva ? 28 : 0) + (parado(b.alvo) ? 10 : 0));
        if (d < 5 && b.apanhando() > .05) b.op(X, 44 + 160 * b.apanhando(), null, 0, bastiao(b), 0);
    }
    /** Solta o bastião quando já juntou pancada e ninguém está mais batendo. */
    private static Runnable bastiao(Cabeca b) {
        int desde = b.agora();
        return () -> {
            b.encara(Combat.center(b.quemBateu(20) != null ? b.quemBateu(20) : b.alvo), 20);
            if (b.agora() > desde + 26 && b.quemBateu(9) == null && b.longe < 9) b.toca(X);
        };
    }

    // ---------- Mestre Estirado: puxa, prende e junta ----------

    private static void mestre(Cabeca b) {
        double d = b.longe;
        boolean time = Time.equipe() && !b.aliados.isEmpty();
        if (b.vejo && entre(d, 6, 29)) b.op(V, 50 + 20 * (juntos(b, 11) - 1) + (time ? 34 : 0) + (parado(b.alvo) ? 24 : 0), 160);
        if (b.vejo && d < 14) b.op(X, 62 + fecha(b, 90), 60);
        if (b.vejo && entre(d, 4.5, 17)) b.op(Z, 54 + (time ? 6 : 0) + fecha(b, 46), 34);
        // se pendura pra chegar perto, ou pra não ficar longe do time
        if (b.vejo && entre(d, 9, 17) && !b.pronto(Z) && !b.presoPorAliado()) b.op(SZ, 46 + (parado(b.alvo) ? 20 : 0));
        if (d < 8 && !b.presoPorAliado()) b.op(B, 42 + (parado(b.alvo) ? 26 : 0) + 12 * (b.perto(8) - 1));
    }

    // ---------- Trapaceiro: some, aparece nas costas, e cura o time ----------

    private static void trapaceiro(Cabeca b) {
        LivingEntity eu = b.eu, v = b.alvo;
        double d = b.longe;
        boolean oculto = tem(eu, "oculto"), costas = !naFrente(v, eu.position(), -.25), fimDele = Estoque.ehFim(eu);
        int adaga = b.pronto(SZ) ? SZ : SX;
        if (b.vejo && d < 19 && !b.presoPorAliado()) b.op(adaga, costas ? 98 : oculto ? 20 : 40 + fecha(b, 55));
        if (b.vejo && entre(d, 2, 15)) b.op(X, 50 + fecha(b, 34) + 5 * (juntos(b, 6) - 1) + (costas ? 12 : 0) - (oculto ? 30 : 0));
        if (!oculto && d < 16) b.op(Z, 46 + 120 * b.apanhando() + (b.pronto(SZ) || b.pronto(SX) ? 12 : 0));
        int perto = Cabeca.cercam(eu.position(), 60, b.aliados);
        if (!oculto && d < 26) b.op(B, fimDele ? 84 : 48 + 12 * perto + (Time.vida(eu) < .6 ? 14 : 0));
        double falta = 1 - Time.vida(eu);
        for (LivingEntity a : b.aliados) if (a.distanceTo(eu) < 26) falta += 1.4 * (1 - Time.vida(a));
        int dentro = b.perto(11.5);
        if (dentro > 0 || falta > 1.4) b.op(V, 30 + 34 * falta + 13 * dentro, 110);
        volta(b);
    }
    /** A volta no tempo só compensa se ele apanhou nos últimos três segundos. */
    private static void volta(Cabeca b) { if (b.apanhando() > .1) b.op(C, 36 + 190 * b.apanhando()); }

    // ---------- Dama Astral: protege, e abre a janela pro time ----------

    private static void dama(Cabeca b) {
        LivingEntity eu = b.eu, v = b.alvo;
        double d = b.longe;
        boolean solto = !b.presoPorAliado(), veu = tem(eu, "veu"), costas = !naFrente(v, eu.position(), 0);
        if (veu) {
            // debaixo do véu: chega por trás e dá a palma
            if (d < 4.2 && b.vejo && (costas || b.desdeQueJogou() > 62)) {
                b.encara(Combat.center(v), 180);
                b.toca(Z);
            }
            return;
        }
        if (b.vejo && d < 11 && Stamina.stunnable(v) && solto && !tem(eu, "sufocou") && !(v instanceof Clone)) b.op(SX, 72 + 30 * Time.vida(v), 220);
        if (b.vejo && d < 29) b.op(V, (parado(v) ? 92 : 52) + 18 * (juntos(b, 9) - 1) + fecha(b, 165), 80);
        if (b.vejo && d < 12.5) b.op(X, 56 + fecha(b, 64) + (solto ? 0 : -50) + (b.perto(4) > 0 ? 14 : 0));
        if (d < 18 && b.perto(3.5) == 0) b.op(Z, 45 + 90 * b.apanhando());
        // o domo cura e fecha: nela quando cercam, no aliado que está caindo
        LivingEntity a = fraco(b, 22, .45);
        if (b.perto(7) >= (Time.equipe() ? 1 : 2) && Time.vida(eu) < .45) b.op(C, 80, eu.position().add(Combat.flatLook(eu).scale(.4)), 90, null, 0);
        else if (a != null && a.distanceTo(v) > 7.5 && a.distanceTo(eu) > 2) b.op(C, 84, a.position().add(0, .2, 0), 0, null, 0);
    }

    // ---------- o Fim ----------

    private static void fim(Cabeca b) {
        Lutador eu = b.eu;
        LivingEntity v = b.alvo;
        double d = b.longe;
        int n = (int) b.inimigos.stream().filter(e -> e.distanceTo(eu) < 50).count(), perto = b.perto(6), facil = b.facil() ? 22 : 0;
        boolean gente = Personagens.gente(v);
        if (Fim.parado(v)) {
            // congelado na frente dele: contra um time, apaga um da dimensão; senão castiga
            if (gente) b.op(SX, n >= 2 ? 120 : 40);
            if (d < 40) b.op(C, 70);
        }
        if (b.vejo && entre(d, 4, 40)) b.op(C, 54 + (Time.vida(v) < .15 ? 60 : 0) + facil + (gente ? 0 : -25), 80);
        if (d < 50) b.op(V, 62 + 9 * n);
        List<Corpo> caidos = Corpo.perto(b.mundo(), Atos.pes(eu), 14);
        if (!caidos.isEmpty() && perto == 0) b.op(B, 64 + 12 * caidos.size());
        // o time em linha leva um canhão só; espalhado, a chuva
        if (b.vejo && d > 3.5) {
            Vec3 o = Combat.center(eu), f = Combat.center(v).subtract(o).normalize();
            int linha = Combat.alongLine(b.mundo(), o, o.add(f.scale(60)), 2, eu).size();
            if (n >= 3 && linha < 2 && perto == 0 && d > 9 && facil == 0) b.op(Z, 50 + 6 * n, null, 34 + b.sorte.nextInt(16), null, 0);
            else b.op(Z, 54 + 14 * (linha - 1) + facil + fecha(b, 76));
        }
        if (b.vejo && d < 45 && perto == 0 && gente) b.op(X, 48 + (b.pronto(SX) && n >= 2 ? 34 : 0) + facil, null, 60, congela(b), 0);
        // o sifão é comprido: só em quem ficou sozinho com ele, e uma vez por dono
        if (b.vejo && d < 17 && gente && Estoque.DONOS.contains(Personagens.qual(v)) && !Estoque.selado(v) && !Estoque.tem(eu).contains(Personagens.qual(v)) && Cabeca.cercam(eu.position(), 16, b.inimigos) <= 1) b.op(SB, 76 + (parado(v) ? 16 : 0), 300);
        if (perto >= 2 || Time.vida(eu) < .35 && perto >= 1) b.op(SC, 50 + 10 * perto + 90 * b.apanhando(), saida(b), 0, null, 0);
        if (perto >= 3) b.op(SZ, 34 + 8 * perto, null, 40, engole(b), 0);
        // com um kit guardado, às vezes ele luta com as técnicas dos outros
        List<String> tem = Estoque.tem(eu);
        if (!tem.isEmpty() && b.desdeQueJogou() > 50 && b.sorte.nextInt(160) == 0) {
            TROCOU.put(eu, b.agora());
            Estoque.poe(eu, tem.get(b.sorte.nextInt(tem.size())));
        }
    }
    private static final java.util.Map<Lutador, Integer> TROCOU = new java.util.WeakHashMap<>();
    /** Gastou o que prestava do kit roubado, ou já faz tempo: volta pro dele. */
    private static void devolveKit(Cabeca b) {
        int gastos = 0;
        for (int i : new int[]{Z, X, C}) if (b.eu.dados().cooldowns[i] > 0) gastos++;
        if (gastos < 3 && b.agora() - TROCOU.getOrDefault(b.eu, b.agora()) < 360 || Atos.vivos().stream().anyMatch(a -> a.dono == b.eu && a.mandaNoCorpo())) {
            TROCOU.putIfAbsent(b.eu, b.agora());
            return;
        }
        TROCOU.remove(b.eu);
        Estoque.poe(b.eu, "");
    }
    /** Mira com a mão erguida e fecha quando o alvo está bem no meio. */
    private static Runnable congela(Cabeca b) {
        int desde = b.agora();
        return () -> {
            b.encara(Combat.center(b.alvo), 9);
            if (b.agora() > desde + 20 && b.vejo && mira(b.eu, 48) == b.alvo) b.larga();
        };
    }
    private static Runnable engole(Cabeca b) { return () -> b.encara(Combat.center(b.quemBateu(15) != null ? b.quemBateu(15) : b.alvo), 20); }
    /** Um ponto pro lado mais vazio em volta dele. */
    private static Vec3 saida(Cabeca b) {
        Vec3 eu = b.eu.position(), melhor = null;
        double nota = -1e9;
        for (int i = 0; i < 12; i++) {
            Vec3 f = new Vec3(Math.sin(i * Math.PI / 6), 0, Math.cos(i * Math.PI / 6)), p = eu.add(f.scale(15));
            if (!b.chao(p)) continue;
            double n = 0;
            for (LivingEntity e : b.inimigos) n += Math.min(20, e.position().distanceTo(p));
            if (n > nota) {
                nota = n;
                melhor = f;
            }
        }
        return b.eu.getEyePosition().add((melhor == null ? Combat.flatLook(b.eu) : melhor).scale(10));
    }

    // ---------- defesa ----------

    /** O golpe próprio que responde a esse perigo; true = usou. */
    static boolean defende(Cabeca b, Perigo p) {
        LivingEntity dele = p.ato().dono;
        double f = p.falta();
        Vec3 nele = Combat.center(dele);
        boolean distante = b.eu.distanceTo(dele) > 6;
        switch (kit(b)) {
            case "vanguarda" -> {
                if (p.segura() && entre(f, .4, 1.7) && p.forca() > 40 && b.usa(X, nele, 0, bastiao(b))) return true;
                return !distante && p.forca() > 55 && entre(f, 0, .8) && b.usa(B, nele, 0, null);
            }
            case "mestre" -> { return p.segura() && entre(f, .33, 1.8) && p.forca() > 40 && b.usa(C, nele, 0, null); }
            case "trapaceiro" -> { return p.forca() > 50 && f < .7 && !tem(b.eu, "oculto") && b.sorte.nextInt(3) == 0 && b.usa(Z, null, 0, null); }
            case "dama" -> {
                // a tela fecha em 1,7 s: serve pro que demora, com o time atrás
                boolean portais = p.ato().cena.golpe().equals("portais");
                return distante && (portais || entre(f, 1.75, 4)) && b.usa(SC, nele, 90, () -> b.encara(nele, 12));
            }
            case "fim" -> {
                if (distante && p.segura() && !p.area() && p.forca() > 60 && entre(f, .35, 1.2) && b.usa(SZ, nele, 30, engole(b))) return true;
                // some por dentro do golpe que não dá pra segurar
                return p.forca() > 80 && entre(f, .2, .8) && b.usa(SC, b.eu.getEyePosition().add(p.foge().scale(10)), 0, null);
            }
            default -> { return false; }
        }
    }
    /** O Shift+V do Fim, que sai até agarrado: pra quem segura ele, e pra quando cercam ele atordoado. */
    static boolean escapa(Cabeca b) {
        Lutador eu = b.eu;
        PowerData d = eu.dados();
        // ninguém acha a saída no mesmo instante em que é pego
        if (!d.power.equals("fim") || Estoque.selado(eu) || b.sorte.nextInt(8) != 0) return false;
        boolean fraco = eu.getHealth() <= eu.getMaxHealth() * Casca.NO_FIM && !Recusa.gasta(eu);
        if (!fraco && d.cooldowns[PowerData.SLOT_SHIFT_ULT] > 0) return false;
        boolean agarrado = Atos.vivos().stream().anyMatch(a -> a.dono != eu && a.segura(eu));
        if (!agarrado && !(Stun.real(eu) && b.perto(6.5) >= 2) || Recusa.acontece(eu) || Dama.noDuelo(eu)) return false;
        if (fraco) Recusa.comeca(eu);
        else {
            Casca.usa(eu, b.mundo());
            d.cooldowns[PowerData.SLOT_SHIFT_ULT] = Casca.RECARGA;
        }
        return true;
    }
    /** Atordoado ou no meio de uma sequência de socos: só o que sai mesmo assim. */
    static void apanhando(Cabeca b) {
        LivingEntity q = b.quemBateu(25);
        if (q == null) return;
        boolean real = Stun.real(b.eu);
        Vec3 nele = Combat.center(q);
        // ninguém acha a saída no mesmo instante em que apanha
        if (b.sorte.nextInt(5) != 0) return;
        switch (kit(b)) {
            case "vanguarda" -> {
                if (b.longe < 6 && (real || b.apanhando() > .05) && b.usa(B, nele, 0, null)) return;
                if (!real && b.apanhando() > .04) b.usa(X, nele, 0, bastiao(b));
            }
            case "mestre" -> { if (!real && b.apanhando() > .04) b.usa(C, nele, 0, null); }
            case "trapaceiro" -> { if (!real && b.apanhando() > .1) b.usa(C, null, 0, null); }
            case "fim" -> {
                if (b.apanhando() < .05) return;
                if (b.usa(SC, saida(b), 0, null)) return;
                if (b.perto(7) >= 2) b.usa(SZ, nele, 40, engole(b));
            }
            default -> {}
        }
    }

}
