package com.starkinhon.poderes.teatro.jogo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.DoubleConsumer;

import com.starkinhon.poderes.ModAttachments;
import com.starkinhon.poderes.PoderesMod;
import com.starkinhon.poderes.combat.BlockRules;
import com.starkinhon.poderes.combat.Freeze;
import com.starkinhon.poderes.combat.Tasks;
import com.starkinhon.poderes.network.ModPayloads;
import com.starkinhon.poderes.teatro.Tex;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

/** Os golpes acontecendo no servidor: começa, conta pra quem está perto, quebra o chão na hora certa e leva os corpos. */
public final class Atos {
    private static final ExecutorService OFICINA = Executors.newFixedThreadPool(2, r -> {
        Thread t = new Thread(r, "Golpes do servidor");
        t.setDaemon(true);
        t.setPriority(Thread.NORM_PRIORITY - 1);
        return t;
    });
    private static final double LONGE = 256;
    private static final List<Ato> VIVOS = new ArrayList<>();
    private static int proximo = 1;

    private Atos() {}

    /** Um golpe no ar. As horas são sempre em segundos do golpe, as mesmas da prévia. */
    public static final class Ato {
        public final Cena cena;
        public final ServerLevel mundo;
        public final LivingEntity dono, alvo;
        private final long inicio;
        private final int cortes;
        private final double certo;
        private volatile Partitura partitura;
        private record Hora(double t, Runnable faz) {}
        private record Trecho(double de, double ate, DoubleConsumer faz) {}
        private final List<Hora> horas = new ArrayList<>();
        private final List<Trecho> trechos = new ArrayList<>();
        private double corte = -1;
        /** Onde ele estava ao apertar: vale até o golpe ficar montado, porque a cena pode começar longe do zero dela (o C do Clarão). */
        private final Vec3 deOnde;
        private Runnable aoCortar;
        private int feito = -1;
        private boolean trocado, livre;
        private final Map<String, Double> vivos;
        private java.util.function.IntPredicate aperta;
        private double soltaEm = -1;
        private Runnable solta;
        private final List<Runnable> larguem = new ArrayList<>();
        private final Set<LivingEntity> presos = new HashSet<>();
        private final List<java.util.function.Consumer<Ato>> prontos = new ArrayList<>();

        private Ato(Cena cena, ServerLevel mundo, LivingEntity dono, LivingEntity alvo, double certo) {
            this.cena = cena;
            this.mundo = mundo;
            this.dono = dono;
            this.alvo = alvo;
            this.certo = certo;
            vivos = new HashMap<>(cena.pares());
            inicio = mundo.getGameTime();
            deOnde = dono.position();
            cortes = dono.getData(ModAttachments.POWER).interrupts;
        }

        /** Faz uma coisa num instante do golpe. */
        public Ato em(double t, Runnable faz) { horas.add(new Hora(t, faz)); return this; }
        /** Faz quando o golpe acaba de ser montado: daí em diante dá pra perguntar as marcas dele. */
        public Ato pronto(java.util.function.Consumer<Ato> faz) { prontos.add(faz); return this; }
        /** O instante da marca i da prévia; só depois de pronto. */
        public double marca(int i) { return partitura.ensaio.marca(i); }
        /** Faz na hora da marca i. */
        public Ato naMarca(int i, double depois, Runnable faz) { return pronto(a -> a.em(a.marca(i) + depois, faz)); }
        /** Uma conta que o golpe deixou guardada nele; só depois de pronto. */
        public Object dado(String k) { return partitura.ensaio.golpe.g(k); }
        /** O alvo escapou: o corpo dele fica com ele, e a cena segue sem ele. */
        public void escapou() {
            larguem.forEach(Runnable::run);
            larguem.clear();
            livre = true;
            perto(mundo, cena.origem(), new ModPayloads.CenaCorta(cena.id(), -1));
        }
        /** Muda números da cena com ela no ar, pra todo mundo que está vendo. */
        public void muda(Map<String, Double> m) {
            vivos.putAll(m);
            perto(mundo, cena.origem(), new ModPayloads.CenaMuda(cena.id(), Map.copyOf(m)));
        }
        /** Quem usou volta a mandar no próprio corpo agora; a cena segue sozinha. */
        public void devolve() {
            if (solta == null) return;
            soltar();
            soltaEm = -1;
            muda(Map.of("solta", agora()));
        }
        /** O que fazer quando quem usou aperta de novo a tecla desse golpe (ou qualquer outra dele) enquanto ele acontece. */
        public Ato aoApertar(java.util.function.IntPredicate faz) { aperta = faz; return this; }
        /** Onde um ponto do golpe fica no mundo. */
        public Vec3 ponto(double x, double y, double z) { return cena.praMundo(x, y, z); }
        /** Faz uma coisa em todo tick de um trecho; recebe o instante. */
        public Ato entre(double de, double ate, DoubleConsumer faz) { trechos.add(new Trecho(de, ate, faz)); return this; }
        /** O que fazer se o golpe for cortado. */
        public Ato seCortar(Runnable faz) { aoCortar = faz; return this; }
        /** O corpo do alvo vai por onde a cena leva, de t0 a t1. */
        public Ato prende(double t0, double t1) {
            if (alvo != null) em(t0, () -> {
                if (livre) return;
                // a folga cobre as paradas de impacto; quem solta é a hora t1
                Runnable larga = Freeze.holdLookFree(alvo, (int) Math.ceil((t1 - t0) * 20) + 60, age -> firme(alvo, lugarAlvo()));
                segura(alvo, larga, t1);
            });
            return this;
        }

        /** Leva mais alguém junto, de t0 a t1: onde(t) é um lugar no espaço do golpe. */
        public Ato leva(LivingEntity quem, double t0, double t1, java.util.function.DoubleFunction<Vec3> onde) {
            return em(t0, () -> {
                Runnable larga = Freeze.holdLookFree(quem, (int) Math.ceil((t1 - t0) * 20) + 60, age -> {
                    Vec3 l = onde.apply(Math.min(agora(), t1));
                    return firme(quem, ponto(l.x, l.y, l.z));
                });
                segura(quem, larga, t1);
            });
        }
        private void segura(LivingEntity quem, Runnable larga, double ate) {
            presos.add(quem);
            Runnable tudo = () -> { larga.run(); presos.remove(quem); };
            larguem.add(tudo);
            em(ate, tudo);
        }
        /** O corpo dessa pessoa está na mão deste golpe agora. */
        public boolean segura(LivingEntity quem) { return presos.contains(quem); }

        public double agora() {
            double s = tick() / 20.;
            Partitura p = partitura;
            return p == null ? s + cena.pares().getOrDefault("de", 0.) : p.ensaio.tempo(s);
        }
        public int tick() { return (int) (mundo.getGameTime() - inicio); }
        /** Quem usou ainda está preso nos movimentos da cena. */
        public boolean mandaNoCorpo() { return solta != null && corte < 0 && !trocado; }
        public boolean cortado() { return corte >= 0; }
        public Vec3 lugarAlvo() {
            Partitura.Passo p = passo();
            return p == null ? alvo.position() : cena.praMundo(p.alvo().x, p.alvo().y, p.alvo().z);
        }
        /** Onde a cena deixa o corpo do alvo nesse instante dela; null = ainda não dá pra saber. */
        public Vec3 lugarAlvo(double t) {
            Partitura q = partitura;
            Partitura.Passo p = q == null ? null : q.passo((int) Math.round(q.ensaio.relogio(t) * 20));
            return p == null ? null : cena.praMundo(p.alvo().x, p.alvo().y, p.alvo().z);
        }
        public Vec3 lugarDono() {
            Partitura.Passo p = passo();
            return p == null ? deOnde : cena.praMundo(p.dono().x, p.dono().y, p.dono().z);
        }
        private Partitura.Passo passo() { Partitura p = partitura; return p == null ? null : p.passo(tick()); }

        /** Corta o golpe agora: a cena some, e o que ainda não aconteceu não acontece. */
        public void corta() {
            if (corte >= 0 || trocado) return;
            corte = agora();
            larga();
            if (aoCortar != null) aoCortar.run();
            perto(mundo, cena.origem(), new ModPayloads.CenaCorta(cena.id(), (float) corte));
        }

        private void larga() {
            horas.clear();
            trechos.clear();
            prontos.clear();
            soltar();
            larguem.forEach(Runnable::run);
            larguem.clear();
        }
        private void soltar() {
            if (solta != null) solta.run();
            solta = null;
        }

        private boolean passa() {
            if (trocado) return true;
            double t = agora();
            if (soltaEm >= 0 && t >= soltaEm) soltar();
            if (corte < 0 && (!dono.isAlive() || dono.isRemoved() || t < certo && dono.getData(ModAttachments.POWER).interrupts != cortes)) corta();
            if (corte >= 0) return true;
            if (partitura != null && !prontos.isEmpty()) {
                List<java.util.function.Consumer<Ato>> l = List.copyOf(prontos);
                prontos.clear();
                for (var f : l) f.accept(this);
            }
            // uma coisa marcada pode marcar outra, ou cortar o golpe
            for (Hora h : List.copyOf(horas)) if (t >= h.t && horas.remove(h)) h.faz.run();
            for (Trecho q : List.copyOf(trechos)) if (corte < 0 && t >= q.de && t < q.ate) q.faz.accept(t);
            Partitura p = partitura;
            if (p == null) return t > 120;
            int n = tick();
            while (feito < n && feito + 1 < p.ticks) {
                Partitura.Passo q = p.passo(feito + 1);
                if (q == null) break;
                feito++;
                quebra(mundo, q);
            }
            return feito + 1 >= p.ticks && horas.isEmpty() && prontos.isEmpty();
        }
    }

    /** O que um golpe precisa saber antes de começar. */
    public static final class Pedido {
        private final LivingEntity dono;
        private final String quem, golpe;
        private int pot = 1, modo;
        private LivingEntity alvo;
        private double certo, solta = -1;
        private Vec3 origem;
        private Float giro;
        private Vec3 parte = Vec3.ZERO;
        private Ato velho;
        private java.util.function.Predicate<ServerPlayer> publico = q -> true;
        private final Map<String, Double> pares = new HashMap<>();

        private Pedido(LivingEntity dono, String quem, String golpe) { this.dono = dono; this.quem = quem; this.golpe = golpe; }
        public Pedido pot(int p) { pot = p; return this; }
        public Pedido modo(int m) { modo = m; return this; }
        public Pedido alvo(LivingEntity a) { alvo = a; return this; }
        public Pedido origem(Vec3 o) { origem = o; return this; }
        public Pedido giro(float g) { giro = g; return this; }
        public Pedido par(String k, double v) { pares.put(k, v); return this; }
        /** Este golpe continua o outro: na tela, um entra no lugar do outro sem corte. */
        public Pedido troca(Ato a) { velho = a; return this; }
        /** Continua o outro no mesmo lugar e virado pro mesmo lado, com os mesmos números (o que for pedido depois muda). */
        public Pedido segue(Ato a) {
            velho = a;
            origem = a.cena.origem();
            giro = a.cena.giro();
            parte = Vec3.ZERO;
            pot = a.cena.pot();
            modo = a.cena.modo();
            alvo = a.alvo;
            a.vivos.forEach(pares::putIfAbsent);
            return this;
        }
        /** Só esses veem e ouvem. */
        public Pedido so(java.util.function.Predicate<ServerPlayer> quem) { publico = quem; return this; }
        /** Só um pedaço do golpe, em segundos dele. */
        public Pedido trecho(double de, double ate) { pares.put("de", de); pares.put("ate", ate); return this; }
        /** Onde, no espaço do golpe, quem usa está quando ele começa (quase sempre o zero). */
        public Pedido parte(double x, double y, double z) { parte = new Vec3(x, y, z); return this; }
        /** Vira o golpe pra esse lugar. */
        public Pedido pra(Vec3 p) { Vec3 d = p.subtract(dono.position()); giro = (float) Math.toDegrees(Math.atan2(-d.x, d.z)); return this; }
        /** Até esse instante, levar um golpe corta este; depois ele acontece de qualquer jeito. */
        public Pedido certo(double t) { certo = t; return this; }
        /** Quando quem usou volta a mandar no próprio corpo. */
        public Pedido solta(double t) { solta = t; return this; }
        /** De quando a quando o corpo do alvo é o da cena. */
        public Pedido preso(double t0, double t1) { pares.put("preso0", t0); pares.put("preso1", t1); return this; }

        public Ato comeca() {
            ServerLevel mundo = (ServerLevel) dono.level();
            if (solta >= 0) pares.put("solta", solta);
            if (velho != null) {
                pares.put("troca", (double) velho.cena.id());
                velho.trocado = true;
                velho.larga();
            }
            float g = giro != null ? giro : dono.getYRot();
            double co = Math.cos(Math.toRadians(g)), se = -Math.sin(Math.toRadians(g));
            Vec3 o = (origem != null ? origem : pes(dono)).subtract(parte.x * co + parte.z * se, parte.y, -parte.x * se + parte.z * co);
            Cena cena = new Cena(proximo++, quem, golpe, pot, modo, dono.getId(), alvo == null ? -1 : alvo.getId(), o, g, Map.copyOf(pares));
            Ato a = new Ato(cena, mundo, dono, alvo, certo);
            for (ServerPlayer q : mundo.players()) if (publico.test(q) && q.position().distanceToSqr(cena.origem()) < LONGE * LONGE) PacketDistributor.sendToPlayer(q, new ModPayloads.CenaComeca(cena, 0));
            Terreno terreno = new Terreno(mundo, cena);
            OFICINA.execute(() -> {
                try {
                    Partitura p = new Partitura(Ensaio.monta(cena, terreno, new Tex(), 4, new Tex(), 4));
                    a.partitura = p;
                    p.escreve(terreno);
                } catch (RuntimeException | Error e) {
                    PoderesMod.LOGGER.error("O golpe {} {} não montou no servidor", quem, golpe, e);
                }
            });
            if (solta > pares.getOrDefault("de", 0.)) a.solta = Freeze.holdLookFree(dono, (int) Math.ceil((solta - pares.getOrDefault("de", 0.)) * 20) + 60, age -> firme(dono, a.lugarDono()));
            a.soltaEm = solta;
            // uma hora depois do fim (99) quer dizer "não segura ninguém": marcada, ela deixava o golpe vivo até lá e puxava o alvo de volta
            if (pares.containsKey("preso0") && pares.get("preso0") < pares.getOrDefault("ate", 99.)) a.prende(pares.get("preso0"), pares.get("preso1"));
            VIVOS.add(a);
            Tasks.addLasting(age -> {
                boolean fim = a.passa();
                if (fim) {
                    VIVOS.remove(a);
                    a.larga();
                }
                return fim;
            }, () -> VIVOS.remove(a));
            return a;
        }
    }

    /** De quem é o golpe na tela: a mesma técnica pode ter outra cara na mão de outra pessoa (o Fim, com o que ele roubou). */
    public static java.util.function.BiFunction<LivingEntity, String, String> cara = (dono, quem) -> quem;
    public static Pedido pede(LivingEntity dono, String quem, String golpe) { return new Pedido(dono, cara.apply(dono, quem), golpe); }

    /** Uma tecla de golpe chegou: true = algum golpe que já está acontecendo ficou com ela. */
    public static boolean tecla(LivingEntity quem, int slot) {
        for (Ato a : List.copyOf(VIVOS)) if (a.dono == quem && a.aperta != null && !a.trocado && a.corte < 0 && a.aperta.test(slot)) return true;
        return false;
    }
    public static List<Ato> vivos() { return VIVOS; }
    public static void limpa() { VIVOS.clear(); }

    /** O chão debaixo de quem usa, com a altura no bloco inteiro: o golpe todo é contado a partir daí. */
    public static Vec3 pes(LivingEntity e) {
        int y = Mth.floor(e.getY() + .5);
        BlockPos.MutableBlockPos p = new BlockPos.MutableBlockPos();
        for (int i = 0; i < 6; i++) if (!e.level().getBlockState(p.set(e.getBlockX(), y - 1 - i, e.getBlockZ())).getCollisionShape(e.level(), p).isEmpty()) return new Vec3(e.getX(), y - i, e.getZ());
        return new Vec3(e.getX(), y, e.getZ());
    }

    /**
     * A cena fecha no buraco que ela mesma cava, e o bloco que não quebra continua lá: no mundo plano a cratera do Clarão passa da
     * rocha-matriz, e quem parava no fundo dela caía pra fora do mundo. Aqui ninguém é levado pra baixo do último chão que não quebra.
     */
    private static Vec3 firme(LivingEntity e, Vec3 p) {
        Level l = e.level();
        int fundo = l.getMinBuildHeight();
        if (p.y >= fundo + 8) return p;
        double piso = fundo;
        BlockPos.MutableBlockPos q = new BlockPos.MutableBlockPos();
        double w = e.getBbWidth() / 2 - 1e-4;
        for (int i = 0; i < 4; i++) for (int y = fundo + 7; y + 1 > piso; y--) {
            q.set(Mth.floor(p.x + (i % 2 == 0 ? -w : w)), y, Mth.floor(p.z + (i < 2 ? -w : w)));
            BlockState b = l.getBlockState(q);
            if (b.getDestroySpeed(l, q) < 0 && !b.getCollisionShape(l, q).isEmpty()) piso = y + 1;
        }
        return p.y >= piso ? p : new Vec3(p.x, piso, p.z);
    }

    private static void perto(ServerLevel mundo, Vec3 o, net.minecraft.network.protocol.common.custom.CustomPacketPayload p) {
        for (ServerPlayer q : mundo.players()) if (q.position().distanceToSqr(o) < LONGE * LONGE) PacketDistributor.sendToPlayer(q, p);
    }

    private static void quebra(ServerLevel mundo, Partitura.Passo q) {
        if (q.onde().length == 0 || !BlockRules.canBreak(mundo)) return;
        BlockPos.MutableBlockPos p = new BlockPos.MutableBlockPos();
        for (int i = 0; i < q.onde().length; i++) {
            p.set(q.onde()[i]);
            if (!mundo.hasChunk(p.getX() >> 4, p.getZ() >> 4)) continue;
            BlockState s = mundo.getBlockState(p);
            if (q.novo()[i] == 0) {
                if (s.isAir() || BlockRules.dissolve(mundo, p, s) || BlockRules.tough(mundo, p, s)) continue;
                BlockRules.air(mundo, p);
            } else if (!s.isAir() && !BlockRules.tough(mundo, p, s)) {
                // o que o golpe pinta é o chão do buraco: só troca bloco cheio por bloco cheio
                if (Paleta.firme(Paleta.numero(s))) mundo.setBlock(p, Paleta.bloco(q.novo()[i]), Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE);
            }
        }
    }
    public static boolean noChao(LivingEntity e) { Level l = e.level(); return e.onGround() || !l.getBlockState(e.blockPosition().below()).isAir() || !l.getBlockState(e.blockPosition().below(2)).isAir(); }
}
