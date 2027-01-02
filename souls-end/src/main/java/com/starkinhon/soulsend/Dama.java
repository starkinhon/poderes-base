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
import com.starkinhon.poderes.combat.Stamina;
import com.starkinhon.poderes.combat.Stun;
import com.starkinhon.poderes.combat.UltPrep;
import com.starkinhon.poderes.power.Ability;
import com.starkinhon.poderes.power.Power;
import com.starkinhon.poderes.teatro.jogo.Atos;
import com.starkinhon.poderes.teatro.jogo.Atos.Ato;

import net.minecraft.core.Holder;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.network.PacketDistributor;

/** Dama Astral: o véu, o pulso, os domos e a tela que nada atravessa, o duelo sem ar e a implosão. */
final class Dama {
    private Dama() {}

    static Power poder() {
        return new Power("dama", 0x8FD8FF, 1, List.of(
                new Ability(260, 0, Dama::z), new Ability(150, 0, Dama::x), new Ability(300, 0, Dama::c), new Ability(600, 0, Dama::v)),
                java.util.Arrays.asList(null, new Ability(200, 0, Dama::sufoca), new Ability(300, 0, Dama::tela), null));
    }
    static boolean segura(LivingEntity c) { return c.getData(ModAttachments.POWER).abilityHeld; }
    private static void som(Ato a, String n, Vec3 p, double vol, double tom) {
        a.mundo.playSound(null, p.x, p.y, p.z, Holder.direct(SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(SoulsEnd.ID, "dama." + n))), SoundSource.PLAYERS, (float) vol, (float) tom);
    }
    private static double fora(double x, double p) { return 1 - Math.pow(1 - Math.max(0, Math.min(1, x)), p); }

    // ---------- Z: o véu ----------

    private static final String VEU = "veu";
    private static final Map<LivingEntity, Vec3> PASSO = new HashMap<>();
    static void limpa() { PASSO.clear(); DUELOS.clear(); }

    private static boolean z(LivingEntity c, ServerLevel m) {
        Ato a = Atos.pede(c, "dama", "z").par("passos", 0).par("alvo", NINGUEM).trecho(0, 1.7).certo(1).solta(1.05).comeca();
        a.em(1.05, () -> {
            Ocultos.some(c, 100);
            liga(c, VEU, 100);
            c.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 100, 1, false, false));
            PASSO.put(c, c.position());
        });
        // um brilho e um pouco de poeira a cada passo: é tudo que sobra dela
        a.entre(1.05, 6.05, t -> {
            if (!tem(c, VEU) || !c.onGround() || PASSO.get(c).distanceToSqr(c.position()) < 1.3) return;
            PASSO.put(c, c.position());
            m.sendParticles(new DustParticleOptions(new org.joml.Vector3f(.78f, .95f, 1), .35f), c.getX(), c.getY() + .7, c.getZ(), 4, .2, .45, .2, 0);
            var chao = m.getBlockState(c.getBlockPosBelowThatAffectsMyMovement());
            if (!chao.isAir()) m.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, chao), c.getX(), c.getY() + .05, c.getZ(), 3, .12, .02, .12, .02);
        });
        a.em(6.05, () -> reaparece(c));
        // Z de novo: a palma nas costas, que quebra o véu
        a.aoApertar(slot -> slot == 0 && tem(c, VEU) && (palma(c) || true));
        return true;
    }
    private static void reaparece(LivingEntity c) {
        PASSO.remove(c);
        desliga(c, VEU);
        Ocultos.volta(c);
        c.removeEffect(MobEffects.MOVEMENT_SPEED);
    }
    private static boolean palma(LivingEntity c) {
        LivingEntity alvo = mira(c, 5);
        if (alvo == null) return false;
        desliga(c, VEU);
        PASSO.remove(c);
        Ato a = Atos.pede(c, "dama", "z").par("passos", 0).alvo(alvo).origem(Atos.pes(alvo)).parte(.2, 0, 12).giro(giro(c.position(), alvo.position()) + 180).trecho(4.95, 7.3).solta(6.1).comeca();
        a.em(5.36, () -> {
            Ocultos.volta(c);
            c.removeEffect(MobEffects.MOVEMENT_SPEED);
            if (perto(a, a.ponto(.2, 0, 12), 3)) fere(c, alvo, 82, 26, null, .75, .15);
        });
        return true;
    }
    /** Qualquer ataque de dentro do véu sai mais forte, empurra de leve e encerra ele. */
    static void atacou(LivingEntity q, LivingIncomingDamageEvent e) {
        if (!tem(q, VEU)) return;
        LivingEntity v = e.getEntity();
        e.setAmount(e.getAmount() * 1.5f);
        reaparece(q);
        Combat.pushFrom(v, q.position(), .5, .12);
        for (Ato a : Atos.vivos()) if (a.dono == q) {
            som(a, "z_bate", v.position(), .8, 1);
            break;
        }
    }

    // ---------- X: o pulso ----------

    private static double largo(double z) { return mistura(1.3, 3.5, suave((z - 1.3) / 8)); }
    private static boolean x(LivingEntity c, ServerLevel m) {
        LivingEntity alvo = mira(c, 13);
        float giro = alvo != null ? giro(c.position(), alvo.position()) : c.getYRot();
        Vec3 o = Atos.pes(c), frente = Vec3.directionFromRotation(0, giro), olho = c.position().add(0, 1.3, 0);
        // quebra no limite ou no que estiver no caminho
        double zf = Math.max(3.5, Math.min(13.2, m.clip(new ClipContext(olho, olho.add(frente.scale(13.6)), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, c)).getLocation().distanceTo(olho) - .3));
        Atos.Pedido p = Atos.pede(c, "dama", "x").giro(giro).par("treino", 0).par("zf", zf).certo(.85).solta(1.9);
        int n = 0;
        for (LivingEntity v : Combat.inRadius(m, o.add(frente.scale(zf * .5)), zf * .5 + 3, c).stream().sorted(Comparator.comparingDouble(e -> e.distanceToSqr(c))).toList()) {
            Vec3 l = local(o, giro, v.position());
            if (n >= 3 || l.z < .8 || l.z > zf + .5 || Math.abs(l.x) > largo(l.z) + .4) continue;
            p.par("x" + n, l.x).par("z" + n++, l.z);
        }
        Ato a = p.par("n", n).comeca();
        Set<LivingEntity> ja = new HashSet<>();
        a.entre(.85, 1.3, t -> {
            double z = 1.3 + (zf - 1.3) * fora((t - .85) / .4, 1.5);
            for (LivingEntity v : roda(a, a.ponto(0, 1.5, zf * .5), zf * .5 + 4)) {
                Vec3 l = a.cena.praGolpe(v.position());
                if (l.z < .4 || l.z > z + .9 || Math.abs(l.x) > largo(l.z) + .5 || l.y > 5 || l.y < -3 || !ja.add(v)) continue;
                fere(c, v, 64, 30, frente.add(a.ponto(l.x * .05, 0, 0).subtract(a.cena.origem())), 1.45, .48);
            }
        });
        return true;
    }

    // ---------- C: os domos ----------

    private static final class Domo extends Barreira {
        final Vec3 centro;
        final double raio;
        final int lugares;
        Domo(LivingEntity c, Vec3 centro, double raio, int lugares) {
            super(c, raio + 5);
            this.centro = centro;
            this.raio = raio;
            this.lugares = lugares;
        }
        @Override double lado(Vec3 l) { return l.distanceTo(centro) - raio; }
        @Override Vec3 fora(Vec3 l) { return l.subtract(centro).normalize(); }
        @Override Vec3 meio() { return centro; }
        @Override void bateu(Vec3 l, double forca) {
            int i = proximo(lugares);
            Vec3 n = fora(l);
            ato.muda(Map.of("ht" + i, ato.agora(), "hx" + i, n.x, "hy" + i, n.y, "hz" + i, n.z));
            som(ato, "c_bate_" + (i % 6 + 1), ato.ponto(l.x, l.y, l.z), forca <= 0 ? .45 : 1, 1);
        }
    }
    private static boolean c(LivingEntity c, ServerLevel m) {
        Vec3 onde = mira(c, 24) instanceof LivingEntity v ? v.position() : Combat.raycastPoint(c, 22);
        double longe = longe(c, onde);
        Ato a = Atos.pede(c, "dama", "c").par("treino", 0).par("alvo", longe).pra(onde).certo(.8).solta(7.35).comeca();
        Domo d = new Domo(c, new Vec3(0, -.6, longe), 7, 14);
        dura(c, a, d, 1.3, 7.35, 1.75);
        // olhando pra baixo, pra si mesma, e segurando: o domo grande nasce nela
        if (c.getXRot() > 50) a.em(.22, () -> { if (segura(c)) domoNela(c, a); });
        a.entre(1.35, 7.35, t -> {
            if (a.tick() % 20 == 0) for (LivingEntity v : dentro(a, d)) if (v == c || Combat.friendly(c, v)) {
                v.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 60, 0, false, false));
                v.heal(v.getMaxHealth() * .015f);
            }
        });
        return true;
    }
    private static List<LivingEntity> dentro(Ato a, Domo d) {
        Vec3 o = a.ponto(d.centro.x, d.centro.y, d.centro.z);
        return a.mundo.getEntitiesOfClass(LivingEntity.class, AABB.ofSize(o, d.raio * 2, d.raio * 2, d.raio * 2), v -> v.isAlive() && !v.isSpectator() && v.position().distanceTo(o) < d.raio);
    }
    /** A casca fecha, segura e solta. Ela fica na pose enquanto segura a tecla; largou, volta a andar e o domo continua. */
    private static void dura(LivingEntity c, Ato a, Barreira b, double fecha, double abre, double livre) {
        b.ato = a;
        a.em(fecha, b::fecha).entre(fecha, abre, t -> b.tick()).em(abre, b::abre).seCortar(b::abre);
        boolean[] largou = {false};
        a.entre(.1, abre, t -> {
            largou[0] |= !segura(c);
            if (t > livre && largou[0]) a.devolve();
        });
    }
    private static void domoNela(LivingEntity c, Ato antes) {
        Ato a = Atos.pede(c, "dama", "c2").segue(antes).trecho(.22, 9).par("treino", 0).par("alvo", NINGUEM).certo(1.05).solta(7).comeca();
        Domo d = new Domo(c, new Vec3(0, -.8, 0), 12, 18);
        dura(c, a, d, 1.95, 7, 2.3);
        Set<LivingEntity> ja = new HashSet<>();
        a.entre(1.05, 1.7, t -> {
            double r = 12 * fora((t - 1.05) / .6, 2.2);
            for (LivingEntity v : dentro(a, d)) {
                double longe = longe(c, v);
                if (v == c || longe > r + .6 || !ja.add(v)) continue;
                boolean inimigo = Combat.isTarget(v, c), fim = Estoque.ehFim(v);
                // o Fim aguenta o empurrão e fica preso com ela; aliado sai sem se machucar
                double forca = fim ? .5 : .55 + .13 * (13.5 - longe), sobe = fim ? .1 : .42;
                Vec3 dir = new Vec3(v.getX() - c.getX(), 0, v.getZ() - c.getZ());
                if (dir.lengthSqr() < .01) dir = Combat.flatLook(c);
                if (inimigo) fere(c, v, 26, 14, dir, forca, sobe);
                else if (v instanceof ServerPlayer) Combat.push(v, dir, forca, sobe);
            }
        });
    }

    // ---------- Shift+C: a tela ----------

    private static final class Tela extends Barreira {
        boolean acabou;
        Tela(LivingEntity c) { super(c, 26); }
        private static double onde(Vec3 l) { return 7 - 4 * (l.x / 20) * (l.x / 20) - 1.5 * (l.y / 30) * (l.y / 30); }
        @Override double lado(Vec3 l) { return l.z - onde(l); }
        @Override boolean cobre(Vec3 l) { return Math.abs(l.x) < 20 && l.y < 30; }
        @Override Vec3 fora(Vec3 l) { return new Vec3(.02 * l.x, 0, 1).normalize(); }
        @Override Vec3 meio() { return new Vec3(0, 12, 5); }
        @Override void bateu(Vec3 l, double forca) {
            int i = proximo(12);
            // quanto mais forte o golpe, mais suga: um básico leva uns 4%, uma ultimate quase metade
            if (forca > 0) Stamina.drain(dona, Math.max(1, Math.min(60, 4 * Math.pow(forca / 30, 1.5))));
            ato.muda(Map.of("ht" + i, ato.agora(), "hx" + i, l.x, "hy" + i, Math.max(.6, l.y), "hr" + i, 1.9 + Math.min(6, forca / 26), "est", estamina()));
            som(ato, forca > 110 ? "c3_grande" : "c3_bate_" + (i % 6 + 1), ato.ponto(l.x, l.y, l.z), forca <= 0 ? .4 : 1, 1);
        }
        double estamina() { return Stamina.exhausted(dona) ? 0 : 100. * Stamina.get(dona) / Stamina.max(dona); }
    }
    private static boolean tela(LivingEntity c, ServerLevel m) {
        Tela b = new Tela(c);
        b.ato = Atos.pede(c, "dama", "c3").par("treino", 0).par("alvo", NINGUEM).par("tf", 1e6).par("est", b.estamina()).trecho(0, 45).certo(.9).solta(1e5).comeca();
        Ato a = b.ato;
        a.em(1.7, b::fecha).seCortar(b::abre);
        a.entre(1.7, 46, t -> {
            b.tick();
            boolean caiu = Stamina.exhausted(c);
            if (b.acabou || !caiu && (t < 2.2 || t < 44.5 && segura(c))) return;
            b.acabou = true;
            b.abre();
            // zerou a estamina: estoura e ela cai de joelho; largou a tecla: estoura e ela segue andando
            double tf = a.agora();
            Atos.pede(c, "dama", "c3").segue(a).par("tf", tf).par("cai", caiu ? 1 : 0).trecho(tf, tf + 3.2).solta(caiu ? tf + 2.2 : tf + .12).comeca();
        });
        return true;
    }

    // ---------- Shift+X: sem ar ----------

    private static final double GR = 1.01, IM = .14;
    private static final double[] POR_SEGUNDO = {2, 3, 4, 5, 6};
    private static final List<Duelo> DUELOS = new ArrayList<>();
    private static final class Duelo {
        LivingEntity dama, outro;
        Ato ato;
        int rodada, d, f, ganhas, venceu;
        double cede = .376;
        final List<Double> botDama = new ArrayList<>(), botOutro = new ArrayList<>();

        void conta() {
            Recados.Duelo p = new Recados.Duelo(dama.getId(), outro.getId(), rodada, d, f, ganhas, venceu);
            for (LivingEntity e : List.of(dama, outro)) if (e instanceof ServerPlayer q) PacketDistributor.sendToPlayer(q, p);
        }
        void aperto(boolean daDama) {
            if (daDama) d++;
            else f++;
            double t = ato.agora(), nova = suave((f - d + 2.5) / 6);
            ato.muda(Map.of(daDama ? "vd" : "vf", t, "ca", cede, "cb", nova, "ct", t));
            cede = nova;
            conta();
        }
        void rodada(int i) {
            rodada = i;
            d = f = 0;
            for (List<Double> l : List.of(botDama, botOutro)) {
                l.clear();
                if ((l == botDama ? dama : outro) instanceof ServerPlayer) continue;
                int n = 11 + dama.getRandom().nextInt(5);
                for (int j = 0; j < n; j++) l.add(GR + 2 * i + 2 * (j + .3 + .5 * dama.getRandom().nextDouble()) / n);
            }
            ato.muda(Map.of("ca", cede, "cb", .376, "ct", ato.agora()));
            cede = .376;
            conta();
        }
        void acaba(int quem) {
            venceu = quem;
            DUELOS.remove(this);
            conta();
        }
    }
    static boolean noDuelo(LivingEntity p) { return DUELOS.stream().anyMatch(d -> d.dama == p || d.outro == p); }
    static void aperta(ServerPlayer p) {
        for (Duelo d : List.copyOf(DUELOS)) if ((d.dama == p || d.outro == p) && d.venceu == 0) {
            // ninguém aperta mais de 20 vezes por segundo
            Regras.limita(p, "aperto", () -> d.aperto(d.dama == p));
            return;
        }
    }

    private static void avisa(LivingEntity c, String k) { if (c instanceof ServerPlayer p) p.displayClientMessage(Component.translatable("soulsend.dama." + k), true); }
    private static boolean sufoca(LivingEntity c, ServerLevel m) {
        if (tem(c, "sufocou")) {
            avisa(c, "uma_vez");
            return false;
        }
        LivingEntity alvo = mira(c, 12);
        if (alvo == null) return false;
        if (!Stamina.stunnable(alvo)) {
            avisa(c, "atordoado");
            return false;
        }
        double longe = Math.max(3.2, longe(c, alvo));
        boolean gente = alvo instanceof ServerPlayer, fim = Estoque.ehFim(alvo);
        Duelo d = new Duelo();
        d.dama = c;
        d.outro = alvo;
        Ato a = d.ato = contra(c, "dama", "x2", alvo, 3.2).par("real", 1).par("gente", gente ? 1 : 0).par("fim", fim ? 1 : 0).par("cb", .376).preso(0, GR + 10.5).certo(GR + 10).solta(GR + 10.4).comeca();
        Stun.apply(alvo, 30, true);
        a.seCortar(() -> { if (DUELOS.contains(d)) d.acaba(2); });
        a.em(GR, () -> {
            if (!perto(a, a.ponto(.3, 0, longe), 3)) {
                a.corta();
                return;
            }
            // a partir daqui está gasta até ela morrer
            liga(c, "sufocou", 1 << 30);
            DUELOS.add(d);
            d.rodada(0);
        });
        for (int i = 1; i <= 10; i++) {
            int s = i;
            a.em(GR + i, () -> sofre(c, alvo, POR_SEGUNDO[(s - 1) / 2]));
        }
        a.entre(GR, GR + 10, t -> {
            if (!alvo.isAlive()) {
                a.corta();
                return;
            }
            if (a.tick() % 10 == 0) Stun.apply(alvo, 30, true);
            while (!d.botDama.isEmpty() && d.botDama.get(0) <= t) {
                d.botDama.remove(0);
                d.aperto(true);
            }
            while (!d.botOutro.isEmpty() && d.botOutro.get(0) <= t) {
                d.botOutro.remove(0);
                d.aperto(false);
            }
        });
        for (int i = 0; i < 5; i++) {
            int r = i;
            a.em(GR + 2 * (i + 1) - .001, () -> {
                if (d.f > d.d) escapa(d, r);
                else {
                    d.ganhas++;
                    if (r == 4) d.acaba(1);
                    else d.rodada(r + 1);
                }
            });
        }
        return true;
    }
    /** Uma parte da vida toda dele, sem conta de força. */
    private static void sofre(LivingEntity c, LivingEntity v, double porcento) {
        float q = (float) (v.getMaxHealth() * porcento / 100 / Chefe.vidas(v));
        if (!v.isAlive()) return;
        if (v.getHealth() > q) {
            v.setHealth(v.getHealth() - q);
            v.level().broadcastDamageEvent(v, v.damageSources().mobAttack(c));
        } else golpeia(c, v, 1e4);
    }
    /** Ele apertou mais: a fita racha, e a magia joga ela longe. Quanto mais aguentou, mais forte volta. */
    private static void escapa(Duelo d, int rodada) {
        Ato a = d.ato;
        LivingEntity c = d.dama, v = d.outro;
        double t = a.agora(), esc = GR + 2 * (rodada + 1);
        d.acaba(2);
        Ato b = Atos.pede(c, "dama", "x2").segue(a).par("esc", esc).trecho(t, esc + 4.4).preso(t, esc + .9).solta(esc + IM + 2.1).comeca();
        v.removeEffect(com.starkinhon.poderes.ModEffects.ATORDOADO);
        b.em(esc + IM, () -> sofre(v, c, 25 + 5 * (rodada + 1)));
    }

    // ---------- V: a implosão ----------

    private static boolean v(LivingEntity c, ServerLevel m) {
        LivingEntity alvo = mira(c, 30);
        Vec3 onde = alvo != null ? alvo.position() : Combat.raycastPoint(c, 24);
        double zc = Math.max(10, longe(c, onde)), px = 1.1, co = 3.1, bo = 3.56;
        UltPrep.begin(c);
        Ato a = Atos.pede(c, "dama", "v").par("alvo", zc).pra(onde).certo(px).solta(6.3).comeca();
        a.em(px, () -> UltPrep.done(c)).seCortar(() -> UltPrep.done(c));
        List<LivingEntity> presos = new ArrayList<>();
        // arrastam o pé, perdem o chão e grudam no centro, como na prévia
        a.entre(px, co, t -> {
            for (LivingEntity v : roda(a, a.ponto(0, 3, zc), 9.3)) if (!presos.contains(v)) {
                int i = presos.size() % 3;
                presos.add(v);
                Vec3 l = a.cena.praGolpe(v.position());
                double a0 = Math.atan2(l.z - zc, l.x), d0 = Math.hypot(l.x, l.z - zc), y0 = l.y, sinal = i == 1 ? -1 : 1;
                a.leva(v, t, bo, q -> {
                    double k = suave((q - t - .1) / Math.min(1.25, Math.max(.3, co - t - .2))), ar = suave((q - t - .45) / .8), esm = Math.max(0, Math.min(1, (q - co) / .16));
                    double g = a0 + 1.5 * k * k * sinal + .9 * Math.max(0, q - t - 1.3), d = mistura(d0, Math.min(d0, 1.25), k) * (1 - .75 * esm), y = mistura(y0, 3.3 + .8 * (i - 1), ar);
                    return new Vec3(Math.cos(g) * d, y + (3.4 - y) * esm * .8, zc + Math.sin(g) * d);
                });
                Stun.apply(v, 50, true);
            }
        });
        a.em(bo, () -> {
            Vec3 o = a.ponto(0, 0, zc);
            for (LivingEntity v : presos) fere(c, v, 165, 30, v.position().subtract(o), .25, 0);
            for (LivingEntity v : roda(a, o.add(0, 3, 0), 11)) if (!presos.contains(v)) fere(c, v, 90, 20, v.position().subtract(o), 1.2, .5);
        });
        return true;
    }
}
