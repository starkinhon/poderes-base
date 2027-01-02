package com.starkinhon.soulsend;

import static com.starkinhon.soulsend.Regras.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.starkinhon.poderes.ModAttachments;
import com.starkinhon.poderes.combat.Combat;
import com.starkinhon.poderes.combat.Intangible;
import com.starkinhon.poderes.combat.Stamina;
import com.starkinhon.poderes.combat.Stun;
import com.starkinhon.poderes.combat.Tasks;
import com.starkinhon.poderes.power.Ability;
import com.starkinhon.poderes.power.Power;
import com.starkinhon.poderes.power.PowerData;
import com.starkinhon.poderes.teatro.jogo.Atos;
import com.starkinhon.poderes.teatro.jogo.Atos.Ato;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.GameType;
import net.minecraft.world.phys.Vec3;

/** O Fim: canhão, chuva, o tick parado, apagar da dimensão, o agarrão e o passo da ferrugem. */
final class Fim {
    private Fim() {}

    static Power poder() {
        return new Power("fim", 0x5CFF60, 1, List.of(
                new Ability(90, 0, Fim::z), new Ability(280, 0, Fim::x), new Ability(300, 0, Fim::c), new Ability(900, 0, Portais::abre), new Ability(2400, 0, Decreto::b)),
                java.util.Arrays.asList(new Ability(300, 0, Fim::devora), new Ability(3000, 0, Fim::apaga), new Ability(120, 0, Fim::passo), new Ability(Casca.RECARGA, 0, Casca::usa), new Ability(1800, 0, Sifao::rouba)));
    }
    static boolean segura(LivingEntity c) { return c.getData(ModAttachments.POWER).abilityHeld; }
    static void limpa() { GELO.clear(); }
    static Atos.Pedido pede(LivingEntity c, String golpe) { return Atos.pede(c, "fim", golpe).par("real", 1); }

    // ---------- Z: o canhão, e segurando, a chuva ----------

    private static boolean z(LivingEntity c, ServerLevel m) {
        LivingEntity alvo = mira(c, 90);
        float giro = alvo != null ? giro(c.position(), alvo.position()) : c.getYRot();
        Ato a = pede(c, "canhao").giro(giro).par("alvo", alvo == null ? NINGUEM : Math.max(3, longe(c, alvo))).certo(1.12).solta(2.1).comeca();
        // continua segurando: as runas do braço viram a chuva
        a.em(.3, () -> { if (segura(c)) chuva(c, a); });
        a.em(1.12, () -> {
            Vec3 de = a.ponto(0, 1.4, .6), frente = a.ponto(0, 1.4, 1.6).subtract(de);
            for (LivingEntity v : Combat.alongLine(m, de, de.add(frente.scale(110)), 2.1, c)) {
                double longe = longe(c, v);
                fere(c, v, longe > 60 ? 54 : 76, 20, frente, 1.35, .32);
            }
        });
        return true;
    }

    private static final double S0 = .10, VO = .22;
    private static final class Alvo {
        LivingEntity quem;
        Vec3 onde;
        Vec3 agora() { return quem == null ? onde : quem.position(); }
    }
    private static void chuva(LivingEntity c, Ato antes) {
        ServerLevel m = antes.mundo;
        List<Alvo> alvos = new ArrayList<>();
        for (LivingEntity v : Combat.inRadius(m, c.position(), 44, c).stream().filter(v -> Combat.isTarget(v, c) && c.hasLineOfSight(v)).sorted(Comparator.comparingDouble(v -> v.distanceToSqr(c))).limit(6).toList()) {
            Alvo a = new Alvo();
            a.quem = v;
            alvos.add(a);
        }
        // ninguém por perto: as três runas abrem em cima de onde ele mira
        if (alvos.isEmpty()) {
            Alvo a = new Alvo();
            a.onde = Combat.raycastPoint(c, 24);
            alvos.add(a);
        }
        Atos.Pedido p = pede(c, "chuva").segue(antes).par("n", alvos.size()).par("t0", 6).trecho(.3, 6);
        lugares(antes, alvos).forEach(p::par);
        Ato a = p.certo(6).solta(1e5).comeca();
        a.entre(.3, 6, t -> {
            if (a.tick() % 2 == 0) a.muda(lugares(a, alvos));
            if (t >= 1.95 && (!segura(c) || t > 5.9)) solta(c, a, alvos, t, 0, new HashMap<>());
        });
    }
    private static Map<String, Double> lugares(Ato a, List<Alvo> alvos) {
        Map<String, Double> q = new HashMap<>();
        for (int i = 0; i < alvos.size(); i++) {
            Vec3 l = a.cena.praGolpe(alvos.get(i).agora());
            q.put("gx" + i, l.x);
            q.put("gy" + i, l.y);
            q.put("gz" + i, l.z);
        }
        return q;
    }
    /** Uma leva de lasers (são três): cada um é mirado em onde a pessoa vai estar quando ele chegar. */
    private static void solta(LivingEntity c, Ato antes, List<Alvo> alvos, double t0, int leva, Map<String, Double> batidas) {
        double agora = antes.agora();
        Atos.Pedido p = pede(c, "chuva").segue(antes).par("t0", t0);
        for (int i = 0; i < alvos.size(); i++) {
            Alvo v = alvos.get(i);
            double falta = t0 + S0 + .12 * i + .62 * leva + VO - agora;
            Vec3 anda = v.quem == null ? Vec3.ZERO : new Vec3(v.quem.getX() - v.quem.xo, 0, v.quem.getZ() - v.quem.zo), onde = v.agora().add(anda.scale(Math.min(falta * 20, 14)));
            Vec3 l = antes.cena.praGolpe(new Vec3(onde.x, chao(antes.mundo, onde), onde.z));
            batidas.put("hx" + i + "_" + leva, l.x);
            batidas.put("hy" + i + "_" + leva, l.y);
            batidas.put("hz" + i + "_" + leva, l.z);
        }
        batidas.forEach(p::par);
        Ato a = p.trecho(agora, t0 + 4.6).certo(t0).solta(t0 + 1.5).comeca();
        // as batidas da leva de antes que ainda não chegaram continuam valendo
        for (int j = 0; j <= leva; j++) for (int i = 0; i < alvos.size(); i++) {
            double h = t0 + S0 + .12 * i + .62 * j + VO;
            if (h < agora) continue;
            Vec3 o = a.ponto(batidas.get("hx" + i + "_" + j), batidas.get("hy" + i + "_" + j), batidas.get("hz" + i + "_" + j));
            int ultima = j;
            a.em(h, () -> { for (LivingEntity v : roda(a, o.add(0, .8, 0), 2.5)) fere(c, v, 27, ultima == 2 ? 20 : 10, v.position().subtract(o), ultima == 2 ? .8 : .12, ultima == 2 ? .42 : .05); });
        }
        a.entre(agora, t0 + 2, t -> { if (a.tick() % 2 == 0) a.muda(lugares(a, alvos)); });
        if (leva < 2) a.em(t0 + .42 + .62 * leva, () -> solta(c, a, alvos, t0, leva + 1, batidas));
    }
    static double chao(ServerLevel m, Vec3 p) {
        Vec3 de = p.add(0, 1.2, 0);
        var b = m.clip(new ClipContext(de, de.subtract(0, 14, 0), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, net.minecraft.world.phys.shapes.CollisionContext.empty()));
        return b.getType() == net.minecraft.world.phys.HitResult.Type.MISS ? p.y : b.getLocation().y;
    }

    // ---------- Shift+Z: a runa devoradora ----------

    /** O que ela já engoliu: quando, e o que era (0 flecha, 1 fogo, 2 energia). O lugar 11 é o do golpe grande. */
    private static final class Boca {
        final Map<String, Double> pares = new HashMap<>();
        int quantos, proximo, ultimo = -9;
        double peso;
    }
    private static boolean devora(LivingEntity c, ServerLevel m) {
        double ate = 5.05;
        Ato a = pede(c, "devora").par("vazio", 1).par("t0", ate).trecho(0, ate).certo(6).solta(1e5).comeca();
        Boca b = new Boca();
        Runnable[] fecha = {null};
        boolean[] foi = {false};
        a.em(.72, () -> fecha[0] = guarda(c, (quem, dano, tiro) -> {
            // só a frente, e só o que vem de longe: agarrão e golpe pelas costas passam
            if (foi[0] || !naFrente(c, (tiro != null ? tiro : quem).position(), .3) || tiro == null && quem.distanceTo(c) < 5) return false;
            engole(a, b, dano / forca(quem), tiro == null ? 2 : tiro.isOnFire() || tiro instanceof net.minecraft.world.entity.projectile.AbstractHurtingProjectile ? 1 : 0);
            if (tiro != null) tiro.discard();
            return true;
        }));
        Runnable abre = () -> { if (fecha[0] != null) fecha[0].run(); };
        a.seCortar(abre);
        a.entre(.74, ate, t -> {
            if (foi[0]) return;
            Vec3 boca = a.ponto(-.1, 1.72, 1.75), frente = a.ponto(-.1, 1.72, 2.75).subtract(boca);
            for (Projectile p : m.getEntitiesOfClass(Projectile.class, net.minecraft.world.phys.AABB.ofSize(boca, 9, 9, 9), p -> p.isAlive() && p.getOwner() != c)) {
                // ela para o tiro antes de ele passar, mesmo o que não ia acertar o corpo
                Vec3 de = p.position().subtract(boca), anda = p.getDeltaMovement();
                double z = de.dot(frente), v = -anda.dot(frente);
                if (v <= .02 || z < -.4 || z > v + .3) continue;
                Vec3 onde = de.add(anda.scale(Math.max(0, z) / v));
                if (onde.subtract(frente.scale(onde.dot(frente))).length() > 2.3) continue;
                engole(a, b, 24, p instanceof net.minecraft.world.entity.projectile.AbstractHurtingProjectile || p.isOnFire() ? 1 : 0);
                p.discard();
            }
            if (t < 1.2 || segura(c) && t < ate - .1) return;
            foi[0] = true;
            abre.run();
            devolve(c, a, b, t);
        });
        return true;
    }
    private static void engole(Ato a, Boca b, double dano, int tipo) {
        b.peso += Math.min(2.5, .5 + dano / 50);
        // um golpe que bate muitas vezes seguidas acende um símbolo por vez
        if (a.tick() - b.ultimo < 3) return;
        b.ultimo = a.tick();
        int i = dano > 90 || b.proximo == 11 ? 11 : b.proximo;
        b.proximo = (b.proximo + 1) % 12;
        b.quantos++;
        b.pares.put("ht" + i, a.agora());
        b.pares.put("hq" + i, (double) tipo);
        a.muda(b.pares);
        som(a, "sz_engole_" + (i + 1), a.ponto(0, 1.7, 1.7), .95);
    }
    static void som(Ato a, String n, Vec3 p, double vol) {
        a.mundo.playSound(null, p.x, p.y, p.z, net.minecraft.core.Holder.direct(net.minecraft.sounds.SoundEvent.createVariableRangeEvent(net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(SoulsEnd.ID, "fim." + n))), net.minecraft.sounds.SoundSource.PLAYERS, (float) vol, 1);
    }
    /** O que foi engolido volta de baixo pra cima, embaixo do grupo que couber na runa; o mais próximo nunca fica de fora. */
    private static void devolve(LivingEntity c, Ato antes, Boca b, double t) {
        Atos.Pedido p = pede(c, "devora").segue(antes).par("t0", t);
        b.pares.forEach(p::par);
        if (b.quantos == 0) {
            p.par("vazio", 1).trecho(t, t + 1.8).certo(t).solta(t + .35).comeca();
            if (c instanceof ServerPlayer q) q.displayClientMessage(net.minecraft.network.chat.Component.translatable("soulsend.fim.vazia"), true);
            return;
        }
        double k = Math.min(1, b.peso / 9), rb = mistura(6.5, 10.5, k);
        List<LivingEntity> l = Combat.inRadius(antes.mundo, c.position(), 46, c).stream().filter(v -> Combat.isTarget(v, c)).sorted(Comparator.comparingDouble(v -> longe(c, v))).toList();
        Vec3 onde;
        if (l.isEmpty()) onde = Combat.raycastPoint(c, 24);
        else {
            Vec3 perto = l.get(0).position(), soma = perto;
            int n = 1;
            for (LivingEntity v : l) {
                if (v == l.get(0)) continue;
                Vec3 novo = soma.add(v.position()).scale(1. / (n + 1));
                if (Math.hypot(novo.x - perto.x, novo.z - perto.z) > rb * .7 || Math.hypot(novo.x - v.getX(), novo.z - v.getZ()) > rb * .85) continue;
                soma = soma.add(v.position());
                n++;
            }
            onde = soma.scale(1. / n);
        }
        // nunca embaixo dele mesmo
        Vec3 d = new Vec3(onde.x - c.getX(), 0, onde.z - c.getZ());
        if (d.length() < rb + 2.5) onde = c.position().add((d.length() < .5 ? Combat.flatLook(c) : d.normalize()).scale(rb + 2.5)).add(0, onde.y - c.getY(), 0);
        Vec3 o = new Vec3(onde.x, Math.round(chao(antes.mundo, onde)), onde.z), q = antes.cena.praGolpe(o);
        Ato a = p.par("vazio", 0).par("rb", rb).par("cx", q.x).par("cy", q.y).par("cz", q.z).trecho(t, t + 7.85).certo(t).solta(t + 2.9).comeca();
        double tf = t + 1.35, tp = t + 2;
        a.em(tf + .05, () -> { for (LivingEntity v : roda(a, o, rb)) if (Math.abs(v.getY() - o.y) < 9) fere(c, v, 18, 16, null, 0, 0); });
        a.em(tp + .03, () -> {
            for (LivingEntity v : roda(a, o, rb + 7)) {
                if (v.getY() - o.y > 40 || v.getY() - o.y < -6) continue;
                Vec3 f = v.position().subtract(o), fora = new Vec3(f.x, 0, f.z).add(1e-4, 0, 0).normalize();
                if (Math.hypot(f.x, f.z) <= rb) fere(c, v, mistura(48, 120, k), 30, fora, .35, 1.55);
                else fere(c, v, 20, 12, fora, 1.1, .5);
            }
        });
        // quem entrar no pilar depois ainda se queima
        a.entre(tp + .25, t + 3.9, s -> { if (a.tick() % 5 == 0) for (LivingEntity v : roda(a, o, rb * .67)) fere(c, v, 7, 6, null, 0, .25); });
    }

    // ---------- X: o tick dele para ----------

    /** Quem está parado, por quem, e com que velocidade ele volta. */
    private static final class Gelo {
        LivingEntity dono, quem;
        Ato ato;
        Vec3 onde, ia;
    }
    private static final List<Gelo> GELO = new ArrayList<>();
    static boolean parado(LivingEntity e) { return GELO.stream().anyMatch(g -> g.quem == e); }

    private static boolean x(LivingEntity c, ServerLevel m) {
        Ato a = pede(c, "congela").par("alvo", NINGUEM).par("t0", 3.2).trecho(0, 3.2).certo(3.2).solta(1e5).comeca();
        boolean[] foi = {false};
        a.entre(.9, 3.2, t -> {
            if (foi[0] || segura(c) && t < 3.1) return;
            foi[0] = true;
            para(c, a, t);
        });
        return true;
    }
    private static void para(LivingEntity c, Ato antes, double t) {
        LivingEntity v = mira(c, 48);
        Atos.Pedido p = pede(c, "congela").segue(antes).par("t0", t).trecho(t, t + 7.3).certo(t).solta(t + .8);
        if (v != null && (Intangible.untouchable(v) || parado(v) || !Combat.isTarget(v, c))) v = null;
        if (v != null) {
            p.pra(v.position());
            Vec3 l = local(antes.cena.origem(), giro(c.position(), v.position()), v.position());
            p.alvo(v).par("ax", l.x).par("ay", l.y).par("az", l.z).par("copia", 1).preso(t, t + 5);
        }
        Ato a = p.comeca();
        if (v == null) return;
        Gelo g = new Gelo();
        g.dono = c;
        g.quem = v;
        g.ato = a;
        g.onde = v.position();
        g.ia = v instanceof ServerPlayer ? new Vec3(v.getX() - v.xo, v.getY() - v.yo, v.getZ() - v.zo) : v.getDeltaMovement();
        corta(v);
        GELO.add(g);
        a.em(t + 5, () -> volta(g)).seCortar(() -> volta(g));
    }
    /** O que ele estava fazendo para junto. */
    private static void corta(LivingEntity v) { for (Ato a : List.copyOf(Atos.vivos())) if (a.dono == v) a.corta(); }
    private static void volta(Gelo g) {
        if (!GELO.remove(g)) return;
        g.quem.setDeltaMovement(g.ia);
        g.quem.hurtMarked = true;
    }

    // ---------- Shift+X: fora da dimensão por 20 segundos ----------

    private static final String FORA = "soulsend_fora";
    private static boolean apaga(LivingEntity c, ServerLevel m) {
        Gelo g = GELO.stream().filter(q -> q.dono == c && q.quem.isAlive() && q.quem.distanceTo(c) < 60).min(Comparator.comparingDouble(q -> {
            Vec3 d = q.quem.position().subtract(c.position()).normalize();
            return -d.dot(c.getLookAngle());
        })).orElse(null);
        if (g == null) {
            if (c instanceof ServerPlayer p) p.displayClientMessage(net.minecraft.network.chat.Component.translatable("soulsend.fim.congelado"), true);
            return false;
        }
        LivingEntity v = g.quem;
        float giro = giro(c.position(), g.onde);
        Vec3 o = Atos.pes(c), l = local(o, giro, g.onde);
        GELO.remove(g);
        Ato a = pede(c, "apaga").troca(g.ato).alvo(v).origem(o).giro(giro).par("ax", l.x).par("ay", l.y).par("az", l.z).par("copia", 1).par("gy", chao(m, g.onde) - o.y).preso(0, 2.6).trecho(0, 6).certo(2.5).solta(3).comeca();
        a.em(2.55, () -> fora(c, v, a, g.onde)).seCortar(() -> {
            v.setDeltaMovement(g.ia);
            v.hurtMarked = true;
        });
        return true;
    }
    private static void fora(LivingEntity c, LivingEntity v, Ato a, Vec3 onde) {
        if (!v.isAlive()) return;
        GameType antes = v instanceof ServerPlayer p ? p.gameMode.getGameModeForPlayer() : null;
        if (v instanceof ServerPlayer p) {
            p.getPersistentData().putInt(FORA, antes.getId());
            p.setGameMode(GameType.SPECTATOR);
        } else {
            v.setInvisible(true);
            v.setInvulnerable(true);
        }
        Runnable fica = com.starkinhon.poderes.combat.Freeze.holdLookFree(v, 420, age -> onde);
        ServerLevel m = a.mundo;
        Tasks.addLasting(age -> {
            if (v.isRemoved() && !(v instanceof ServerPlayer)) return true;
            if (age == 391) {
                // o lugar cospe ele de volta sozinho, esteja o Fim onde estiver
                LivingEntity dono = c.isAlive() && c.level() == m ? c : v;
                Atos.Pedido p = Atos.pede(dono, "fim", "apaga");
                a.cena.pares().forEach((k, q) -> { if (!k.startsWith("preso") && !k.equals("troca") && !k.equals("copia")) p.par(k, q); });
                p.alvo(v).origem(a.cena.origem()).giro(a.cena.giro()).trecho(6.05, 9.8).solta(0).preso(6.55, 8).comeca();
            }
            if (age < 400) return false;
            fica.run();
            devolve(v);
            Stamina.drain(v, 100);
            PowerData d = v.getData(ModAttachments.POWER);
            d.ult = 0;
            if (v instanceof ServerPlayer p) {
                Stamina.sync(p);
                com.starkinhon.poderes.power.PowerLogic.sync(p);
            }
            return true;
        }, () -> devolve(v));
    }
    /** Tira do void quem ainda estiver nele (também quem saiu do mundo no meio). */
    static void devolve(LivingEntity v) {
        if (v instanceof ServerPlayer p) {
            if (!p.getPersistentData().contains(FORA)) return;
            p.setGameMode(GameType.byId(p.getPersistentData().getInt(FORA)));
            p.getPersistentData().remove(FORA);
        } else {
            v.setInvisible(false);
            v.setInvulnerable(false);
        }
    }

    // ---------- C: o agarrão ----------

    private static final double ZA = 13.95, VOA = .68, PEGA = 1.15, SOLTA = 3.45, JOGA = 4.22, VEL = 44, FZ = 14.05;
    private static boolean c(LivingEntity c, ServerLevel m) {
        LivingEntity v = mira(c, 42);
        boolean mata = v != null && v.getHealth() < v.getMaxHealth() * .15;
        String golpe = mata ? "quebra" : "agarra";
        double longe = v == null ? 26 : Math.max(4, longe(c, v));
        Atos.Pedido p = pede(c, golpe).par("de0", ZA - longe).parte(0, 0, ZA - longe).trecho(0, 1.2).certo(PEGA).solta(1.2);
        if (v != null) p.pra(v.position());
        Ato a = p.comeca();
        // na hora de sair do chão ele mira de novo, já contando com pra onde o alvo está indo
        a.em(VOA - .03, () -> voa(c, v, a, golpe, mata));
        return true;
    }
    private static void voa(LivingEntity c, LivingEntity v, Ato antes, String golpe, boolean mata) {
        boolean vale = v != null && v.isAlive() && longe(c, v) < 48 && Math.abs(v.getY() - c.getY()) < 9 && !Intangible.untouchable(v);
        double t = antes.agora(), fim = mata ? 5 : 5.75;
        Atos.Pedido p = pede(c, golpe).segue(antes).certo(PEGA);
        Vec3 o = Atos.pes(c);
        if (vale) {
            Vec3 onde = v.position().add(new Vec3(v.getX() - v.xo, 0, v.getZ() - v.zo).scale(9));
            double longe = Math.max(3.5, Math.hypot(onde.x - c.getX(), onde.z - c.getZ()));
            p.alvo(v).origem(new Vec3(o.x, Math.abs(v.getY() - o.y) < .6 ? o.y : v.getY(), o.z)).pra(onde).parte(0, 0, ZA - longe).par("de0", ZA - longe).preso(PEGA, fim).trecho(t, mata ? 6.96 : 8.5).solta(mata ? 4.6 : JOGA + .75);
        } else p.trecho(t, PEGA + .3).solta(PEGA);
        Ato a = p.comeca();
        if (!vale) return;
        a.em(PEGA - .02, () -> {
            // errou: passa direto
            if (!perto(a, a.ponto(0, 0, ZA), 3.4)) a.corta();
            else corta(v);
        });
        if (mata) a.em(3.11, () -> golpeia(c, v, 1e6));
        else {
            for (int i = 0; i < 6; i++) a.em(2.12 + .24 * i, () -> golpeia(c, v, 7));
            a.em(SOLTA - .25, () -> joga(c, v, a));
        }
    }
    /** O arremesso: reto, pra onde ele estiver olhando agora, com o que o corpo encontra pela frente. */
    private static void joga(LivingEntity c, LivingEntity v, Ato antes) {
        Vec3 d = c.getLookAngle(), dir = new Vec3(d.x, 0, d.z).normalize(), la = local(Vec3.ZERO, antes.cena.giro(), dir);
        double rumo = Math.atan2(la.x, la.z), t = antes.agora();
        Vec3 de = antes.ponto(Math.sin(rumo) * 1.95, 1.55, FZ + Math.cos(rumo) * 1.95);
        record Batida(double longe, LivingEntity quem) {}
        List<Batida> l = new ArrayList<>();
        boolean dentro = false;
        double sai = -9;
        for (double x = .6; x < 27; x += .4) {
            BlockPos b = BlockPos.containing(de.add(dir.scale(x)));
            boolean cheio = !antes.mundo.getBlockState(b).getCollisionShape(antes.mundo, b).isEmpty();
            if (cheio && !dentro && x > sai + 4.6) {
                l.add(new Batida(x, null));
                sai = x;
            }
            dentro = cheio;
        }
        for (LivingEntity q : Combat.alongLine(antes.mundo, de, de.add(dir.scale(28)), 1.9, c)) if (q != v && Combat.isTarget(q, c)) l.add(new Batida(Mth.clamp(q.position().subtract(de).dot(dir), .6, 28), q));
        l.sort(Comparator.comparingDouble(Batida::longe));
        Atos.Pedido p = pede(c, "agarra").segue(antes).par("rumo", rumo).trecho(t, 8.5).preso(t, 5.75).certo(PEGA).solta(JOGA + .75);
        List<Batida> vale = new ArrayList<>();
        double ultimo = 0;
        for (Batida b : l) if (vale.size() < 6 && b.longe > ultimo + .3) {
            p.par("et" + vale.size(), b.quem == null ? 1 : 0).par("ea" + vale.size(), b.longe);
            vale.add(b);
            ultimo = b.longe;
        }
        Ato a = p.comeca();
        // os choques que faltavam
        for (int i = 0; i < 6; i++) if (2.12 + .24 * i > t) a.em(2.12 + .24 * i, () -> golpeia(c, v, 7));
        double q = JOGA, x = 0;
        for (Batida b : vale) {
            q += (b.longe - x) / VEL;
            x = b.longe;
            a.em(q, () -> {
                golpeia(c, v, b.quem == null ? 16 : 10);
                if (b.quem != null) fere(c, b.quem, 48, 24, dir, 1.3, .5);
            });
            q += b.quem == null ? .055 : .035;
        }
        a.em(q + (29 - x) / VEL, () -> {
            golpeia(c, v, 26);
            Stun.apply(v, 40);
        });
    }

    // ---------- Shift+C: o passo da ferrugem ----------

    private static boolean passo(LivingEntity c, ServerLevel m) {
        Corpo morto = corpoNaMira(c, m);
        if (morto != null) return troca(c, morto);
        Vec3 d = c.getLookAngle(), dir = new Vec3(d.x, 0, d.z).normalize(), o = c.position();
        // até onde dá pra chegar com chão embaixo e espaço pro corpo
        Vec3 fim = null;
        double longe = 0;
        for (double x = 5; x <= 23; x += .5) {
            Vec3 p = o.add(dir.scale(x));
            for (int s = 0; s <= 12; s++) {
                double y = Math.floor(o.y) + (s % 2 == 0 ? -s / 2 : (s + 1) / 2);
                Vec3 q = new Vec3(p.x, y, p.z);
                if (!m.noCollision(c, c.getDimensions(c.getPose()).makeBoundingBox(q).deflate(.05)) || m.getBlockState(BlockPos.containing(q).below()).getCollisionShape(m, BlockPos.containing(q).below()).isEmpty()) continue;
                fim = q;
                longe = x;
                break;
            }
        }
        if (fim == null) return false;
        double de0 = 4.9 - longe;
        Runnable[] ileso = {null};
        Ato a = pede(c, "passo").giro(c.getYRot()).par("de0", de0).parte(0, 0, de0).par("fy", fim.y - Atos.pes(c).y).trecho(0, 2.95).certo(.95).solta(2.5).comeca();
        a.em(.95, () -> ileso[0] = Intangible.shield(c, 30));
        a.em(1.85, () -> { if (ileso[0] != null) ileso[0].run(); });
        // quem estiver no caminho respira ferrugem
        Set<LivingEntity> ja = new HashSet<>();
        a.entre(1.18, 1.75, t -> { for (LivingEntity v : roda(a, a.lugarDono().add(0, .6, 0), 1.7)) if (ja.add(v)) fere(c, v, 22, 8, null, .3, .08); });
        return true;
    }
    /** O corpo caído que está na mira, com uma folga de um bloco e meio. */
    private static Corpo corpoNaMira(LivingEntity c, ServerLevel m) {
        Vec3 olho = c.getEyePosition(), d = c.getLookAngle();
        return Corpo.perto(m, c.position(), 40).stream().filter(q -> {
            Vec3 v = q.position().add(0, .25, 0).subtract(olho);
            return v.dot(d) > 1.5 && v.cross(d).length() < 1.5 && m.clip(new ClipContext(olho, q.position().add(0, .4, 0), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, c)).getType() == net.minecraft.world.phys.HitResult.Type.MISS;
        }).min(Comparator.comparingDouble(q -> q.position().subtract(olho).cross(d).lengthSqr())).orElse(null);
    }
    /** Mirando num corpo que é dele, os dois trocam de lugar na hora. */
    private static boolean troca(LivingEntity c, Corpo morto) {
        double tx = 4.05;
        Vec3 o = Atos.pes(c), pra = morto.position(), l = local(o, c.getYRot(), pra);
        float vira = giro(pra, o);
        morto.chamado = true;
        Runnable[] ileso = {null};
        Ato a = pede(c, "passo").parte(0, 0, 4.9).par("corpo", 1).par("cox", l.x).par("coy", l.y).par("coz", l.z + 4.9).trecho(2.8, 7.2).certo(tx - .1).solta(tx + .7).comeca();
        a.seCortar(() -> morto.chamado = false);
        a.em(tx - .1, () -> ileso[0] = Intangible.shield(c, 12));
        a.em(tx, () -> {
            // o corpo aparece em pé onde ele estava, e cai
            morto.outroLugar(o, c.getYRot(), new Vec3(0, .8, 0).add(Combat.flatLook(c).scale(-.8)));
            c.setYRot(vira);
            c.setYHeadRot(vira);
            if (c instanceof ServerPlayer p) p.connection.teleport(pra.x, pra.y, pra.z, vira, 6);
        });
        a.em(tx + .5, () -> { if (ileso[0] != null) ileso[0].run(); });
        return true;
    }
}
