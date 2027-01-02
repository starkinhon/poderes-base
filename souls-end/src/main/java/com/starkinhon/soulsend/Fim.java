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
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.GameType;
import net.minecraft.world.phys.Vec3;

/** O Fim: canhão, chuva, o tick parado, apagar da dimensão, o agarrão e o passo da ferrugem. */
final class Fim {
    private Fim() {}

    static Power poder() {
        return new Power("fim", 0x5CFF60, 1, List.of(
                new Ability(90, 0, Fim::z), new Ability(280, 0, Fim::x), new Ability(300, 0, Fim::c), new Ability(900, 0, (c, m) -> false)),
                java.util.Arrays.asList(null, new Ability(3000, 0, Fim::apaga), new Ability(120, 0, Fim::passo), null));
    }
    static boolean segura(LivingEntity c) { return c.getData(ModAttachments.POWER).abilityHeld; }
    static void limpa() { GELO.clear(); }
    private static Atos.Pedido pede(LivingEntity c, String golpe) { return Atos.pede(c, "fim", golpe).par("real", 1); }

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
    private static double chao(ServerLevel m, Vec3 p) {
        Vec3 de = p.add(0, 1.2, 0);
        var b = m.clip(new ClipContext(de, de.subtract(0, 14, 0), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, net.minecraft.world.phys.shapes.CollisionContext.empty()));
        return b.getType() == net.minecraft.world.phys.HitResult.Type.MISS ? p.y : b.getLocation().y;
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
}
