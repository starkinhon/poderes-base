package com.starkinhon.soulsend;

import static com.starkinhon.soulsend.Regras.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.starkinhon.poderes.combat.BlockRules;
import com.starkinhon.poderes.combat.Combat;
import com.starkinhon.poderes.combat.Freeze;
import com.starkinhon.poderes.combat.UltPrep;
import com.starkinhon.poderes.teatro.jogo.Atos;
import com.starkinhon.poderes.teatro.jogo.Atos.Ato;
import com.starkinhon.poderes.teatro.jogo.Paleta;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * A ultimate do Fim. Ele trava uma roda de 54 blocos na mira, abre sete portais em cima de quem está nela, e os feixes perseguem essa
 * gente de verdade: o lugar de cada um é decidido aqui em cada tick e mandado pra cena. Depois vêm o pilar, a broca e a explosão.
 */
final class Portais {
    private Portais() {}

    // as mesmas horas e tamanhos da prévia (golpes/portais.js)
    private static final double AREA = 3.3, TB = 7, TF = 11, TP = 14.1, TD = 15.5, PF = 18.9, TX = 19.52, CG = .42, FR = .8, DE = 24, FIM = 27, RA = 54, CZ = 62, VO = 105, LARGO = 6.6;
    private static final double[][] PO = {{-3, 29}, {-35, 42}, {31, 38}, {-12, 60}, {17, 66}, {-36, 80}, {36, 82}};
    private static final double[] DESCE = {0, .16, .08, .3, .24, .38, .46};

    private static final class Feixe {
        double x, z, vx, vz, px, pz, tb;
        LivingEntity alvo;
    }

    static boolean abre(LivingEntity c, ServerLevel m) {
        LivingEntity v = mira(c, 100);
        Atos.Pedido p = Fim.pede(c, "portais").certo(0).solta(DE + 1.8);
        if (v != null) p.pra(v.position());
        Vec3 o = Atos.pes(c);
        float giro = v != null ? giro(o, v.position()) : c.getYRot();
        // os portais abrem em cima de quem já está lá; os que sobram ficam nos lugares da prévia
        Feixe[] f = new Feixe[7];
        for (int i = 0; i < 7; i++) {
            f[i] = new Feixe();
            f[i].px = PO[i][0];
            f[i].pz = PO[i][1];
            f[i].tb = TB + DESCE[i];
        }
        Set<Integer> usado = new HashSet<>();
        for (LivingEntity q : gente(m, c, o.add(local(Vec3.ZERO, -giro, new Vec3(0, 0, CZ))), RA)) {
            Vec3 l = local(o, giro, q.position());
            int melhor = -1;
            for (int i = 0; i < 7; i++) if (!usado.contains(i) && (melhor < 0 || Math.hypot(f[i].px - l.x, f[i].pz - l.z) < Math.hypot(f[melhor].px - l.x, f[melhor].pz - l.z))) melhor = i;
            if (melhor < 0) break;
            usado.add(melhor);
            // um pouco pro lado, pro feixe ter de vir até a pessoa
            f[melhor].px = Mth.clamp(l.x + 5 * Math.cos(melhor * 2.4), -46, 46);
            f[melhor].pz = Mth.clamp(l.z + 5 * Math.sin(melhor * 2.4), 20, 104);
        }
        for (int i = 0; i < 7; i++) {
            p.par("px" + i, f[i].px).par("pz" + i, f[i].pz);
            f[i].x = f[i].px + 6.5 * Math.cos(i * 2.4);
            f[i].z = f[i].pz + 6.5 * Math.sin(i * 2.4) + 2;
        }
        UltPrep.begin(c);
        c.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, (int) (DE * 20), 2, false, false));
        Ato a = p.giro(giro).comeca();
        Runnable acaba = () -> {
            UltPrep.done(c);
            c.removeEffect(MobEffects.DAMAGE_RESISTANCE);
        };
        a.seCortar(acaba).em(DE, acaba);
        Vec3 ce = a.ponto(0, 0, CZ);
        prisao(a, c, ce);
        feixes(a, c, f);
        fim(a, c, ce);
        return true;
    }

    private static List<LivingEntity> gente(ServerLevel m, LivingEntity c, Vec3 ce, double r) {
        return m.getEntitiesOfClass(LivingEntity.class, AABB.ofSize(ce, r * 2, 200, r * 2), e -> Combat.isTarget(e, c) && Math.hypot(e.getX() - ce.x, e.getZ() - ce.z) <= r).stream().sorted(Comparator.comparingDouble(e -> e.distanceToSqr(c))).toList();
    }

    /** Da hora em que a roda trava até o fim da explosão, quem está dentro não sai de jeito nenhum; quem entra, fica. */
    private static void prisao(Ato a, LivingEntity c, Vec3 ce) {
        Set<LivingEntity> dentro = new HashSet<>();
        a.entre(AREA, TX + 1.5, t -> {
            dentro.addAll(gente(a.mundo, c, ce, RA - .8));
            dentro.removeIf(e -> !e.isAlive() || e.isRemoved() || e.level() != a.mundo || e.isSpectator());
            for (LivingEntity e : dentro) {
                double dx = e.getX() - ce.x, dz = e.getZ() - ce.z, d = Math.hypot(dx, dz);
                if (d <= RA - .6) continue;
                // o golpe que ia levando a pessoa pra fora para na beirada
                for (Ato b : List.copyOf(Atos.vivos())) if (b != a) {
                    if (b.dono == e) b.corta();
                    else if (b.alvo == e) b.escapou();
                }
                double k = (RA - 1.2) / d, x = ce.x + dx * k, z = ce.z + dz * k, y = e.getY();
                if (e instanceof ServerPlayer q) q.teleportTo(x, y, z);
                else e.setPos(x, y, z);
                e.setDeltaMovement(-dx / d * .25, Math.min(.1, e.getDeltaMovement().y), -dz / d * .25);
                e.hurtMarked = true;
            }
        });
    }

    private static void feixes(Ato a, LivingEntity c, Feixe[] f) {
        Map<LivingEntity, Integer> pego = new HashMap<>();
        Map<Long, int[]> vala = new HashMap<>();
        Vec3 ce = a.ponto(0, 0, CZ);
        a.entre(TB - .6, TF, t -> {
            List<LivingEntity> l = gente(a.mundo, c, ce, RA);
            // no máximo dois feixes atrás da mesma pessoa; o resto varre a área
            Map<LivingEntity, Integer> quantos = new HashMap<>();
            for (Feixe b : f) if (b.alvo != null && (!l.contains(b.alvo) || a.tick() - pego.getOrDefault(b.alvo, -99) < 14)) b.alvo = null;
            for (Feixe b : f) if (b.alvo != null) quantos.merge(b.alvo, 1, Integer::sum);
            Map<String, Double> pares = new HashMap<>();
            for (int j = 0; j < 7; j++) {
                Feixe b = f[j];
                if (b.alvo == null) {
                    b.alvo = l.stream().filter(v -> {
                        Vec3 q = a.cena.praGolpe(v.position());
                        return quantos.getOrDefault(v, 0) < 2 && a.tick() - pego.getOrDefault(v, -99) >= 14 && Math.hypot(q.x - b.px, q.z - b.pz) < 33;
                    }).min(Comparator.comparingDouble(v -> {
                        Vec3 q = a.cena.praGolpe(v.position());
                        return Math.hypot(q.x - b.x, q.z - b.z);
                    })).orElse(null);
                    if (b.alvo != null) quantos.merge(b.alvo, 1, Integer::sum);
                }
                double ax, az;
                if (b.alvo != null) {
                    Vec3 q = a.cena.praGolpe(b.alvo.position());
                    ax = q.x;
                    az = q.z;
                } else {
                    ax = b.px + 17 * Math.cos(t * 1.1 + j * 2);
                    az = b.pz + 17 * Math.sin(t * 1.1 + j * 2);
                }
                boolean ativo = t >= b.tb;
                double dx = ax - b.x, dz = az - b.z, d = Math.hypot(dx, dz) + .01, ve = ativo ? 8.6 * suave((t - b.tb) / .5) * Math.min(1, d) : 0, e = 1 - Math.exp(-4 / 20.);
                b.vx += (dx / d * ve - b.vx) * e;
                b.vz += (dz / d * ve - b.vz) * e;
                b.x += b.vx / 20;
                b.z += b.vz / 20;
                double rx = b.x - b.px, rz = b.z - b.pz, r = Math.hypot(rx, rz);
                if (r > 27) {
                    b.x -= rx / r * (r - 27);
                    b.z -= rz / r * (r - 27);
                }
                pares.put("bx" + j, b.x);
                pares.put("bz" + j, b.z);
                if (t < b.tb + .08) continue;
                Vec3 w = a.ponto(b.x, 0, b.z);
                cava(a.mundo, w, vala);
                if (t < b.tb + .2) continue;
                for (LivingEntity v : l) {
                    if (Math.hypot(v.getX() - w.x, v.getZ() - w.z) > 3.9 || a.tick() - pego.getOrDefault(v, -99) < 16) continue;
                    pego.put(v, a.tick());
                    Vec3 de = a.ponto(b.x - b.vx * .35, 0, b.z - b.vz * .35), dir = new Vec3(v.getX() - de.x, 0, v.getZ() - de.z).add(1e-4, 0, 0).normalize();
                    fere(c, v, 34, 16, dir, 1.35, .95);
                    v.igniteForSeconds(2);
                }
            }
            a.muda(pares);
        });
    }
    /** A vala que um feixe abre embaixo dele. vala = de cada coluna, o chão que era e quanto já desceu. */
    private static void cava(ServerLevel m, Vec3 w, Map<Long, int[]> vala) {
        if (!BlockRules.canBreak(m)) return;
        BlockPos.MutableBlockPos p = new BlockPos.MutableBlockPos();
        int r = (int) Math.ceil(LARGO) + 1, bx = Mth.floor(w.x), bz = Mth.floor(w.z);
        for (int x = bx - r; x <= bx + r; x++) for (int z = bz - r; z <= bz + r; z++) {
            double d = Math.hypot(x + .5 - w.x, z + .5 - w.z) / (LARGO * (.86 + .3 * sorte(x, z, 5)));
            if (d > 1 || !m.hasChunk(x >> 4, z >> 4)) continue;
            int fundo = (int) Math.round(8.5 * Math.sqrt(1 - d * d) + 1.3 * sorte(x, z, 8));
            if (fundo < 1) continue;
            int[] q = vala.get(BlockPos.asLong(x, 0, z));
            int alto = m.getHeight(Heightmap.Types.WORLD_SURFACE, x, z);
            if (q == null) vala.put(BlockPos.asLong(x, 0, z), q = new int[]{m.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z) - 1, 0});
            if (fundo <= q[1]) continue;
            int novo = Math.max(q[0] - fundo, m.getMinBuildHeight() + 2);
            for (int y = alto; y > novo; y--) {
                BlockState s = m.getBlockState(p.set(x, y, z));
                if (s.isAir() || BlockRules.dissolve(m, p, s) || BlockRules.tough(m, p, s)) continue;
                BlockRules.air(m, p);
            }
            q[1] = fundo;
            BlockState s = m.getBlockState(p.set(x, novo, z));
            if (!s.isAir() && !BlockRules.tough(m, p, s) && Paleta.firme(Paleta.numero(s))) m.setBlock(p, Paleta.bloco(sorte(x, z, 11) < .5 ? Paleta.QUEIMADO : Paleta.PEDRA), Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE);
        }
    }
    private static double sorte(int x, int z, int k) {
        double v = Math.sin(x * 127.1 + z * 311.7 + k * 74.7) * 43758.5453;
        return v - Math.floor(v);
    }

    private static void fim(Ato a, LivingEntity c, Vec3 ce) {
        // o pilar: quem está embaixo toma quase tudo, e a onda derruba os outros
        pancada(a, c, TP, ce, 92, d -> d < 25 ? 80 : mistura(40, 22, (d - 25) / 67), 1.5, 1.05);
        a.entre(TP + .4, PF, t -> { if (a.tick() % 6 == 0) for (LivingEntity v : gente(a.mundo, c, ce, 23.5)) fere(c, v, 9, 8, null, 0, 0); });
        // a luz cai no buraco e puxa todo mundo um pouco
        a.entre(PF, TX - .05, t -> {
            for (LivingEntity v : gente(a.mundo, c, ce, RA)) {
                Vec3 d = ce.subtract(v.position()).multiply(1, 0, 1);
                if (d.length() > 4) Combat.push(v, d.normalize(), .22, 0);
            }
        });
        pancada(a, c, TX, ce, 92, d -> d < 47 ? 120 : mistura(70, 30, (d - 47) / 45), 1.7, 1.2);
        // o tick congela: os corpos param no ar e continuam de onde estavam
        a.em(TX + CG, () -> {
            List<LivingEntity> l = gente(a.mundo, c, ce, 110);
            List<Vec3> ia = new ArrayList<>(), onde = new ArrayList<>();
            List<Runnable> larga = new ArrayList<>();
            for (LivingEntity v : l) {
                Vec3 q = v.position();
                onde.add(q);
                ia.add(v instanceof ServerPlayer ? new Vec3(v.getX() - v.xo, v.getY() - v.yo, v.getZ() - v.zo) : v.getDeltaMovement());
                larga.add(Freeze.holdLookFree(v, (int) (FR * 20) + 4, age -> q));
            }
            a.em(TX + CG + FR, () -> {
                for (int i = 0; i < l.size(); i++) {
                    larga.get(i).run();
                    l.get(i).setDeltaMovement(ia.get(i));
                    l.get(i).hurtMarked = true;
                }
            });
        });
    }
    private static void pancada(Ato a, LivingEntity c, double t0, Vec3 ce, double ate, java.util.function.DoubleUnaryOperator dano, double forca, double sobe) {
        Set<LivingEntity> ja = new HashSet<>();
        a.entre(t0 + .03, t0 + ate / VO + .1, t -> {
            for (LivingEntity v : gente(a.mundo, c, ce, (t - t0) * VO)) {
                if (!ja.add(v)) continue;
                double d = Math.hypot(v.getX() - ce.x, v.getZ() - ce.z);
                if (d > ate) continue;
                Vec3 dir = new Vec3(v.getX() - ce.x, 0, v.getZ() - ce.z).add(1e-4, 0, 0).normalize();
                fere(c, v, dano.applyAsDouble(d), 30, dir, forca * (1 - .4 * d / ate), sobe);
            }
        });
    }
}
