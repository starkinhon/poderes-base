package com.starkinhon.poderes.client.teatro;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.starkinhon.poderes.PoderesMod;
import com.starkinhon.poderes.client.ShoulderCam;
import com.starkinhon.poderes.client.fx.FxPost;
import com.starkinhon.poderes.teatro.Arr;
import com.starkinhon.poderes.teatro.Cam;
import com.starkinhon.poderes.teatro.Jo;
import com.starkinhon.poderes.teatro.Js;
import com.starkinhon.poderes.teatro.M4;
import com.starkinhon.poderes.teatro.O3;
import com.starkinhon.poderes.teatro.Tex;
import com.starkinhon.poderes.teatro.V3;
import com.starkinhon.poderes.teatro.jogo.Cena;
import com.starkinhon.poderes.teatro.jogo.Elenco;
import com.starkinhon.poderes.teatro.jogo.Ensaio;
import com.starkinhon.poderes.teatro.jogo.Terreno;

import net.minecraft.client.Camera;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;

/**
 * Os golpes acontecendo na tela deste jogador. Cada um é montado numa linha à parte (os primeiros instantes de todo golpe são a
 * pessoa se preparando, e cobrem essa demora) e desenhado por cima do mundo pronto, com a câmera e os corpos da cena.
 *
 * <p>O que a cena manda em {@link Cena#pares()}: "solta" = segundo de golpe em que quem usou volta a mandar no próprio corpo e na
 * câmera; "preso0" e "preso1" = de quando a quando o corpo do alvo é o da cena.
 */
public final class Teatro {
    private static final ExecutorService OFICINA = Executors.newFixedThreadPool(2, r -> {
        Thread t = new Thread(r, "Golpes");
        t.setDaemon(true);
        t.setPriority(Thread.NORM_PRIORITY - 1);
        return t;
    });
    private static final List<Ato> ATOS = new ArrayList<>(), TROCADOS = new ArrayList<>();
    static {
        Pincel.poDoJogo = true;
        Pincel.aviso = m -> PoderesMod.LOGGER.error("{}", m);
    }
    private static final double ENTRA = .22, SAI = .4;

    private static final class Ato {
        Cena cena;
        long inicio;
        double relogio, ritmo = 1, media;
        CompletableFuture<Ensaio> espera;
        Ensaio e;
        Filme filme;
        /** Até quando vale esperar a placa compilar os desenhos deste golpe; 0 = ainda não pediu. */
        long prazo;
        Tex pele, peleAlvo;
        double corte = -1, solta, preso0, preso1, escuro;
        boolean alvoGente, emenda;
        /** Quem mais a cena desenha no lugar do jogo ("figura") e, com "veem", quem olha por ela enquanto está parado. */
        int[] figura = {};
        float yaw, pit;
        double[] piso;
        final List<Object[]> sons = new ArrayList<>();
        final List<Object[]> tocando = new ArrayList<>();
        /** O que mudou antes de o golpe ficar montado. */
        final java.util.Map<String, Double> mudou = new java.util.HashMap<>();

        /** Segundos desde o começo, no relógio do jogo. */
        double relogio(float parcial) { return Math.max(0, (relogio + parcial * ritmo) / 20); }
        /**
         * O relógio do golpe anda sozinho, um tick por tick. O do mundo é acertado pelo servidor uma vez por segundo e, com a ligação ruim,
         * pula pra frente e pra trás: aqui a diferença vira só um ritmo um pouco maior ou menor, que não se vê.
         */
        void anda(long mundo) {
            relogio += ritmo;
            double erro = mundo - inicio - relogio;
            if (Math.abs(erro) > 40) {
                relogio += erro;
                erro = media = 0;
            }
            media += (erro - media) * .08;
            ritmo = 1 + Mth.clamp(media * .04, -.12, .12);
        }
        double agora(float parcial) { return e.tempo(relogio(parcial)); }
        boolean acabou(double t) { return corte >= 0 ? t > corte + 1.6 : t > e.fim; }
        double soltaEm() { return corte >= 0 ? Math.min(solta, corte + .05) : solta; }
    }

    private Teatro() {}

    // ---------- do servidor ----------

    public static void comeca(Cena cena, int idade) {
        Minecraft mc = Minecraft.getInstance();
        ClientLevel mundo = mc.level;
        if (mundo == null) return;
        Ato a = new Ato();
        a.cena = cena;
        a.inicio = mundo.getGameTime() - idade;
        a.relogio = idade;
        Entity dono = mundo.getEntity(cena.dono()), alvo = mundo.getEntity(cena.alvo());
        a.alvoGente = gente.apply(alvo) != null;
        a.pele = pele(dono);
        a.peleAlvo = pele(alvo);
        // gente0, gente1... = quem empresta a pele pros figurantes
        List<Tex> figurantes = new ArrayList<>();
        for (int i = 0; cena.pares().get("gente" + i) instanceof Double g; i++) figurantes.add(pele(mundo.getEntity(g.intValue())));
        if (cena.pares().containsKey("figura")) a.figura = java.util.stream.IntStream.range(0, figurantes.size()).map(i -> cena.pares().get("gente" + i).intValue()).toArray();
        double braco = braco(dono), bracoAlvo = braco(alvo);
        a.preso0 = cena.pares().getOrDefault("preso0", 1e9);
        a.preso1 = cena.pares().getOrDefault("preso1", -1.);
        if (dono == mc.player && mc.player != null) {
            a.yaw = mc.player.getYRot();
            a.pit = mc.player.getXRot();
        }
        Terreno terreno = new Terreno(mundo, cena);
        a.piso = Peles.cor(terreno.piso());
        a.espera = CompletableFuture.supplyAsync(() -> Ensaio.monta(cena, terreno, a.pele, braco, a.peleAlvo, bracoAlvo, figurantes.toArray(Tex[]::new)), OFICINA);
        ATOS.add(a);
        aquece(cena.quem());
    }
    /** O golpe foi interrompido nesse segundo dele. */
    public static void corta(int id, float t) {
        for (Ato a : ATOS) if (a.cena.id() == id && a.corte < 0) {
            if (t < 0) {
                a.preso0 = 1e9;
                continue;
            }
            a.corte = t;
            for (Object[] s : a.tocando) ((SomDoGolpe) s[0]).some(3);
            sonsDoCorte(a);
        }
    }
    /** O golpe cortado tem sons dele: { nome, quanto depois, volume }. */
    private static void sonsDoCorte(Ato a) {
        a.sons.clear();
        if (a.e != null && a.e.golpe.g("sonsHit") instanceof Arr l) for (Object x : l.lista()) {
            Object[] s = ((Arr) x).lista();
            a.sons.add(new Object[]{s[0], a.corte + Js.n(s[1]), s.length > 2 ? s[2] : 1.});
        }
    }
    /** O jogo mudou números de um golpe que está acontecendo. */
    public static void muda(int id, java.util.Map<String, Double> m) {
        for (Ato a : ATOS) if (a.cena.id() == id) {
            a.mudou.putAll(m);
            aplica(a);
        }
    }
    private static void aplica(Ato a) {
        if (a.e == null || a.mudou.isEmpty()) return;
        a.e.vivos.putAll(a.mudou);
        a.solta = a.mudou.getOrDefault("solta", a.solta);
        a.mudou.clear();
    }
    private static final java.util.Map<Integer, double[]> POSES = new java.util.HashMap<>();
    /** "copia": o corpo do alvo na cena começa na pose em que o jogador estava, parte por parte (c0x.. = lugar, c0a.. = giro, no jeito da cena). */
    private static void copia(Ato a, AbstractClientPlayer q, String nome) {
        double[] v = POSES.get(q.getId());
        if (v == null || v[0] < q.level().getGameTime() - 3) {
            v = new double[38];
            if (!(Minecraft.getInstance().getEntityRenderDispatcher().getRenderer(q) instanceof net.minecraft.client.renderer.entity.player.PlayerRenderer r)) return;
            net.minecraft.client.model.PlayerModel<AbstractClientPlayer> m = r.getModel();
            m.attackTime = q.getAttackAnim(1);
            m.riding = q.isPassenger();
            m.young = false;
            m.crouching = q.isCrouching();
            m.prepareMobModel(q, q.walkAnimation.position(), Math.min(1, q.walkAnimation.speed()), 1);
            m.setupAnim(q, q.walkAnimation.position(), Math.min(1, q.walkAnimation.speed()), q.tickCount, Mth.wrapDegrees(q.yHeadRot - q.yBodyRot), q.getXRot());
            net.minecraft.client.model.geom.ModelPart[] l = {m.head, m.body, m.rightArm, m.leftArm, m.rightLeg, m.leftLeg};
            for (int i = 0; i < 6; i++) {
                double[] z = {l[i].x, 24 - l[i].y, -l[i].z, l[i].xRot, -l[i].yRot, -l[i].zRot};
                System.arraycopy(z, 0, v, 2 + i * 6, 6);
            }
            v[1] = q.yBodyRot;
        }
        v[0] = q.level().getGameTime();
        POSES.put(q.getId(), v);
        if (a.e.vivos.containsKey(nome + "_ok")) return;
        for (int i = 0; i < 6; i++) for (int j = 0; j < 6; j++) a.e.vivos.put(nome + i + "xyzabc".charAt(j), v[2 + i * 6 + j]);
        a.e.vivos.put(nome + "_giro", Math.toRadians(a.cena.giro() - v[1]));
        a.e.vivos.put(nome + "_ok", 1.);
    }
    public static void limpa() {
        POSES.clear();
        for (Ato a : ATOS) desfaz(a);
        ATOS.clear();
    }

    /** A pele de um bicho que não é jogador mas tem corpo de um; null = não tem. */
    public static java.util.function.Function<Entity, PlayerSkin> molde = e -> null;
    /** O corpo de jogador com que esse alguém é desenhado: ele mesmo, ou o de um bicho que luta feito gente; null = não tem. */
    public static java.util.function.Function<Entity, AbstractClientPlayer> gente = e -> e instanceof AbstractClientPlayer p ? p : null;
    private static PlayerSkin veste(Entity e) { return e instanceof AbstractClientPlayer p ? p.getSkin() : e == null ? null : molde.apply(e); }
    private static Tex pele(Entity e) { return veste(e) instanceof PlayerSkin p ? Peles.pele(p.texture()) : new Tex(); }
    private static double braco(Entity e) { return veste(e) instanceof PlayerSkin p && p.model() == PlayerSkin.Model.SLIM ? 3 : 4; }

    private static void desfaz(Ato a) {
        for (Object[] s : a.tocando) ((SomDoGolpe) s[0]).some(8);
        if (a.filme != null) {
            Mesa.antes();
            a.filme.solta();
            Mesa.depois();
        }
    }

    // ---------- a cada tick ----------

    public static void tick() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null) return;
        if (mc.player != null) aquece(palco.apply(mc.player.getData(com.starkinhon.poderes.ModAttachments.POWER).power));
        aquecePlaca();
        if (!mc.isPaused() && mc.level.tickRateManager().runsNormally()) for (Ato a : ATOS) a.anda(mc.level.getGameTime());
        for (int i = ATOS.size() - 1; i >= 0; i--) {
            Ato a = ATOS.get(i);
            if (TROCADOS.contains(a)) continue;
            if (a.e == null) {
                if (!a.espera.isDone() || !compilado(a)) continue;
                if (!pronto(a)) {
                    ATOS.remove(i);
                    continue;
                }
            }
            double t = a.agora(0);
            if (a.cena.pares().containsKey("copia") && preso(a, t + .05) && gente.apply(mc.level.getEntity(a.cena.alvo())) instanceof AbstractClientPlayer q) copia(a, q, "c");
            if (preso(a, t + .05)) for (int k = 0; k < a.figura.length; k++) if (gente.apply(mc.level.getEntity(a.figura[k])) instanceof AbstractClientPlayer q) copia(a, q, "f" + k + "_");
            if (a.acabou(t)) {
                desfaz(a);
                ATOS.remove(i);
            } else sons(a, t);
        }
        ATOS.removeAll(TROCADOS);
        TROCADOS.clear();
    }
    /**
     * Os desenhos do golpe já podem ser usados? Um golpe que aparece um pouco depois quase não se nota, porque começa com a pessoa se
     * preparando; o jogo parado até a placa compilar tudo se nota muito.
     */
    private static boolean compilado(Ato a) {
        if (a.espera.isCompletedExceptionally()) return true;
        if (a.filme == null) {
            a.filme = new Filme(a.espera.join().palco);
            a.prazo = System.nanoTime() + 1_200_000_000L;
        }
        Mesa.antes();
        try {
            return a.filme.adianta() || System.nanoTime() > a.prazo;
        } finally {
            Mesa.depois();
        }
    }
    private static boolean pronto(Ato a) {
        try {
            a.e = a.espera.join();
        } catch (RuntimeException erro) {
            PoderesMod.LOGGER.error("O golpe {} {} não montou", a.cena.quem(), a.cena.golpe(), erro);
            return false;
        }
        if (a.relogio(0) > .35) PoderesMod.LOGGER.info("O golpe {} {} apareceu {} s depois", a.cena.quem(), a.cena.golpe(), a.relogio(0));
        a.solta = a.cena.pares().getOrDefault("solta", a.e.fim);
        aplica(a);
        Double troca = a.cena.pares().get("troca");
        if (troca != null) for (Ato b : List.copyOf(ATOS)) if (b.cena.id() == troca.intValue()) {
            a.emenda = true;
            desfaz(b);
            TROCADOS.add(b);
        }
        Object s = a.e.golpe.g("sons");
        if (s instanceof Arr l) for (Object x : l.lista()) a.sons.add(((Arr) x).lista());
        if (a.corte >= 0) sonsDoCorte(a);
        return true;
    }

    private static void sons(Ato a, double t) {
        {
            for (int i = a.sons.size() - 1; i >= 0; i--) {
                Object[] s = a.sons.get(i);
                // { nome, quando, volume, até quando, fim da carga }: com o último, a carga acaba certinho na pancada
                double q = Js.n(s[1]), vol = Js.n(s[2]), ate = s.length > 3 && s[3] != null ? Js.n(s[3]) : Double.NaN, carga = s.length > 4 && s[4] != null ? Js.n(s[4]) : 0;
                if (carga > 0) q = Math.max(q, ate - carga);
                if (t + .025 < q) continue;
                a.sons.remove(i);
                if (t > q + .6 || q < a.e.comeco - .05) continue;
                String quem = a.cena.quem();
                SomDoGolpe som = new SomDoGolpe(ResourceLocation.fromNamespaceAndPath(Elenco.mod(quem), Elenco.sons(quem) + "." + s[0]), (float) Math.min(1, vol * .8), a.cena.dono() == eu() ? null : a.cena.praMundo(0, 1.5, 0));
                Minecraft.getInstance().getSoundManager().play(som);
                a.tocando.add(new Object[]{som, carga > 0 ? Double.NaN : ate});
            }
        }
        for (Object[] s : a.tocando) if (t >= (double) s[1]) ((SomDoGolpe) s[0]).some(5);
        a.tocando.removeIf(s -> ((SomDoGolpe) s[0]).isStopped());
    }
    private static int eu() { LocalPlayer p = Minecraft.getInstance().player; return p == null ? -1 : p.getId(); }

    // ---------- corpos ----------

    /** Este corpo está sendo desenhado por uma cena: o jogo não desenha o dele. */
    public static boolean emCena(Entity e, float parcial) {
        for (Ato a : ATOS) {
            if (a.e == null) continue;
            double t = a.agora(parcial);
            if (e.getId() == a.cena.dono() && t < a.soltaEm()) return true;
            if (e.getId() == a.cena.alvo() && a.alvoGente && preso(a, t)) return true;
            if (figura(a, e.getId()) && preso(a, t)) return true;
        }
        return false;
    }
    /** A arma dele está voando pela cena e o corpo já é dele de novo: a da mão não pode aparecer, senão são duas. Quem diz é a cena (estado.armaFora). */
    public static boolean armaFora(Entity e) {
        for (Ato a : ATOS) if (a.e != null && a.cena.dono() == e.getId() && a.agora(1) >= a.soltaEm() && !a.acabou(a.agora(1)) && Js.b(((Jo) a.e.palco.g("st")).g("armaFora"))) return true;
        return false;
    }
    /** Onde pisa, no mundo, quem está usando esse golpe agora, e em que instante dele está. */
    public record EmCena(Vec3 pes, double t) {}
    public static List<EmCena> quemFaz(String quem, String golpe, float parcial) {
        List<EmCena> r = new ArrayList<>();
        for (Ato a : ATOS) if (a.e != null && a.corte < 0 && a.cena.quem().equals(quem) && a.cena.golpe().equals(golpe)) {
            com.starkinhon.poderes.teatro.V3 p = ((O3) ((Jo) a.e.palco.g("dono")).g("g")).position;
            r.add(new EmCena(a.cena.praMundo(p.x, p.y, p.z), a.agora(parcial)));
        }
        return r;
    }
    private static final String[] CORPO = {"head", "body", "armR", "armL", "legR", "legL"};
    /** Como a cena está desenhando o corpo do alvo agora: cabeça, tronco, braços e pernas, cada um com lugar no mundo e giro (x, y, z, w); null = não está. */
    public static double[] corpoDoAlvo(int cena, float parcial) {
        for (Ato a : ATOS) if (a.cena.id() == cena && a.e != null && preso(a, a.agora(parcial))) {
            Jo p = (Jo) ((Jo) a.e.palco.g("inim")).g("P");
            double[] r = new double[42];
            org.joml.Quaterniond vira = new org.joml.Quaterniond().rotationY(Math.toRadians(-a.cena.giro()));
            for (int i = 0; i < 6; i++) {
                O3 o = (O3) p.g(CORPO[i]);
                com.starkinhon.poderes.teatro.V3 l = o.getWorldPosition(new com.starkinhon.poderes.teatro.V3());
                com.starkinhon.poderes.teatro.Q q = o.getWorldQuaternion(new com.starkinhon.poderes.teatro.Q());
                Vec3 m = a.cena.praMundo(l.x, l.y, l.z);
                org.joml.Quaterniond g = vira.mul(new org.joml.Quaterniond(q.x, q.y, q.z, q.w), new org.joml.Quaterniond());
                double[] z = {m.x, m.y, m.z, g.x, g.y, g.z, g.w};
                System.arraycopy(z, 0, r, i * 7, 7);
            }
            return r;
        }
        return null;
    }
    private static boolean figura(Ato a, int id) {
        for (int i : a.figura) if (i == id) return true;
        return false;
    }
    /** Essa pessoa não usou o golpe, mas vê pela câmera dele. */
    private static boolean assiste(Ato a, int id) { return a.cena.pares().containsKey("veem") && a.corte < 0 && figura(a, id); }
    private static boolean preso(Ato a, double t) { return t >= a.preso0 && t < a.preso1 && a.corte < 0; }

    // ---------- câmera ----------

    public record Lente(Vec3 onde, float yaw, float pit, double peso) {}

    /** A câmera que a cena pede pra quem está usando o golpe, já misturada com a de sempre (onde, yaw, pit); null = ninguém pede. */
    public static Lente lente(Camera camera, float parcial) {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer p = mc.player;
        pesoFov = 0;
        if (p == null || mc.level == null) return null;
        for (int i = ATOS.size() - 1; i >= 0; i--) {
            Ato a = ATOS.get(i);
            boolean so = a.cena.dono() != p.getId();
            if (a.e == null || so && !assiste(a, p.getId())) continue;
            double t = a.agora(parcial), solta = so ? a.preso1 : a.soltaEm(), peso = (a.emenda ? 1 : suave(a.relogio(parcial) / ENTRA)) * (1 - suave((t - solta) / SAI));
            if (peso <= 0) continue;
            Jo st = (Jo) a.e.palco.g("st");
            st.p("yaw", so ? 0. : Math.toRadians(-Mth.wrapDegrees(p.getViewYRot(parcial) - a.yaw)));
            st.p("pit", so ? 0. : Math.toRadians(a.pit - p.getViewXRot(parcial)));
            Jo c = a.e.lente(t, a.corte);
            V3 de = (V3) c.g("p"), pra = (V3) c.g("q");
            double treme = Js.n(c.g("a"));
            Vec3 o = a.cena.praMundo(de.x + treme * n(t, 1, 47), de.y + treme * n(t, 4, 53), de.z + treme * n(t, 7, 41)), q = a.cena.praMundo(pra.x, pra.y, pra.z), d = q.subtract(a.cena.praMundo(de.x, de.y, de.z));
            if (!Js.b(c.g("cinema"))) {
                Vec3 olho = p.getEyePosition(parcial), fora = o.subtract(olho);
                if (fora.length() < 16) o = olho.add(fora.scale(ShoulderCam.freeFraction(mc, p, olho, fora)));
            }
            float yaw = (float) Math.toDegrees(Math.atan2(-d.x, d.z)), pit = (float) -Math.toDegrees(Math.atan2(d.y, Math.hypot(d.x, d.z)));
            Vec3 antes = camera.getPosition();
            fov = Js.n(c.g("fov"));
            pesoFov = peso;
            return new Lente(antes.lerp(o, peso), Mth.rotLerp((float) peso, camera.getYRot(), yaw), Mth.lerp((float) peso, camera.getXRot(), pit), peso);
        }
        return null;
    }
    private static double fov = 70, pesoFov;
    public static double fov(double doJogo) { return pesoFov <= 0 ? doJogo : Mth.lerp(pesoFov, doJogo, fov); }

    private static double n(double t, double k, double f) { return Math.sin(t * f + k) * .6 + Math.sin(t * f * 1.73 + k * 2.1) * .4; }
    private static double suave(double x) { x = Mth.clamp(x, 0, 1); return x * x * (3 - 2 * x); }

    /** A cena mostra o corpo de quem usa: em primeira pessoa a câmera sai da cabeça enquanto ela dura. */
    public static boolean deFora() {
        for (Ato a : ATOS) if (a.e != null && (a.cena.dono() == eu() && a.agora(1) < a.soltaEm() + SAI || assiste(a, eu()) && a.agora(1) < a.preso1 + SAI)) return true;
        return false;
    }

    // ---------- desenho ----------

    public static boolean ativo() {
        for (Ato a : ATOS) if (a.e != null) return true;
        return false;
    }

    public static void desenha(RenderLevelStageEvent event) {
        Minecraft mc = Minecraft.getInstance();
        float parcial = event.getPartialTick().getGameTimeDeltaPartialTick(true);
        Camera camera = event.getCamera();
        for (Ato a : List.copyOf(ATOS)) {
            if (a.e == null) continue;
            double t = a.agora(parcial);
            if (a.acabou(t)) continue;
            try {
                um(mc, a, t, parcial, camera, event.getModelViewMatrix(), event.getProjectionMatrix());
            } catch (RuntimeException erro) {
                PoderesMod.LOGGER.error("O golpe {} {} parou em {} s", a.cena.quem(), a.cena.golpe(), t, erro);
                desfaz(a);
                ATOS.remove(a);
            }
        }
    }

    private static void um(Minecraft mc, Ato a, double t, float parcial, Camera camera, Matrix4f vista, Matrix4f proj) {
        Cena c = a.cena;
        double s = c.seno(), co = c.cosseno();
        Vec3 olho = camera.getPosition();
        M4 v = new M4(), p = new M4();
        poe(v, vista);
        poe(p, proj);
        // do espaço do golpe pro da câmera: gira, e anda até onde o golpe começou
        M4 l = new M4();
        double[] e = l.e;
        e[0] = co;
        e[2] = -s;
        e[8] = s;
        e[10] = co;
        e[12] = c.origem().x - olho.x;
        e[13] = c.origem().y - olho.y;
        e[14] = c.origem().z - olho.z;
        v.multiply(l);
        Vec3 o = c.praGolpe(olho);
        Cam cam = (Cam) a.e.palco.g("cam");
        cam.matrixWorldInverse.copy(v);
        cam.matrixWorld.copy(v).invert();
        cam.projectionMatrix.copy(p);
        cam.projectionMatrixInverse.copy(p).invert();
        cam.position.set(o.x, o.y, o.z);

        double luz = dia(mc.level, parcial);
        a.e.quadro(t, a.corte, 1 - luz);
        divideEscuro(a);
        ((O3) ((Jo) a.e.palco.g("dono")).g("g")).visible &= t < a.soltaEm();
        ((O3) ((Jo) a.e.palco.g("inim")).g("g")).visible &= a.alvoGente && preso(a, t);

        Filme.Lugar lu = new Filme.Lugar();
        lu.longe0 = RenderSystem.getShaderFogStart();
        lu.longe1 = Math.max(lu.longe0 + 1, RenderSystem.getShaderFogEnd());
        if (lu.longe1 < 48) {
            // no fim do desenho a névoa já é outra: vale a distância de visão
            lu.longe1 = mc.gameRenderer.getRenderDistance();
            lu.longe0 = lu.longe1 * .8;
        }
        lu.desX = Mth.frac(c.origem().x);
        lu.desY = Mth.frac(c.origem().y);
        lu.desZ = Mth.frac(c.origem().z);
        lu.giroS = s;
        lu.giroC = co;
        lu.dia = luz;
        float nuvem = mc.level.effects().getCloudHeight();
        if (!Float.isNaN(nuvem) && mc.options.getCloudsType() != net.minecraft.client.CloudStatus.OFF) lu.nuvem = nuvem - c.origem().y;
        for (Entity q : mc.level.entitiesForRendering()) {
            if (lu.quantos >= 16) break;
            if (!(q instanceof LivingEntity) || q == mc.player && !camera.isDetached() || q.distanceToSqr(c.origem()) > 80 * 80 || emCena(q, parcial)) continue;
            Vec3 d = c.praGolpe(q.getPosition(parcial));
            lu.corpos[lu.quantos++].set(d.x, d.y, d.z, q.getBbHeight());
        }

        FxPost.captureScene();
        RenderTarget tela = mc.getMainRenderTarget();
        if (tela.isStencilEnabled()) {
            Filme.fundoDentro = GL30.GL_DEPTH32F_STENCIL8;
            Filme.fundoJeito = GL30.GL_DEPTH_STENCIL;
            Filme.fundoTipo = GL30.GL_FLOAT_32_UNSIGNED_INT_24_8_REV;
        } else {
            Filme.fundoDentro = Filme.fundoJeito = GL11.GL_DEPTH_COMPONENT;
            Filme.fundoTipo = GL11.GL_FLOAT;
        }
        Mesa.antes();
        try {
            Peles.blocos();
            // a parte clara da poeira é mais clara e um pouco mais cinza que o chão de onde ela saiu
            double media = (a.piso[0] + a.piso[1] + a.piso[2]) / 3;
            for (int i = 0; i < 3; i++) {
                Pincel.PO[i] = (float) (a.piso[i] * .78);
                Pincel.PO[3 + i] = (float) Math.min(.95, (a.piso[i] * .8 + media * .2) * 1.4);
                Pincel.PO[6 + i] = (float) (a.piso[i] * .95);
            }
            a.filme.desenha(tela.frameBufferId, FxPost.sceneColor(), FxPost.sceneDepth(), tela.width, tela.height, v, p, cam.position, lu);
        } finally {
            Mesa.depois();
        }
    }
    /**
     * Cada golpe escurece o lugar como se fosse o único. Com vários ao mesmo tempo isso se multiplicaria até ficar tudo preto: aqui eles
     * dividem, e quem escurece mais fica com quase tudo. Sozinho, o golpe fica igual ao da prévia.
     */
    private static void divideEscuro(Ato a) {
        Jo u = (Jo) ((Jo) a.e.palco.g("U")).g("uDark");
        double d = Mth.clamp(Js.z(u.g("value")), 0, 1), soma = 0;
        a.escuro = d;
        if (d < .001) return;
        for (Ato b : ATOS) if (b.e != null) soma += Math.pow(b.escuro, 4);
        u.p("value", d * Math.pow(d, 4) / soma);
    }
    private static void poe(M4 m, Matrix4f de) {
        float[] f = de.get(new float[16]);
        for (int i = 0; i < 16; i++) m.e[i] = f[i];
    }
    /** 1 de dia, 0 de noite; debaixo de outro céu vale o meio do caminho. */
    private static double dia(ClientLevel mundo, float parcial) {
        if (!mundo.dimensionType().hasSkyLight()) return .4;
        return Mth.clamp((mundo.getSkyDarken(parcial) - .2) / .8, 0, 1);
    }

    // ---------- adiantado ----------

    /*
     * A primeira vez que um golpe aparece custa caro: o Java ainda não conhece as contas dele e a placa de vídeo ainda não compilou os
     * desenhos. Por isso, quando alguém escolhe um personagem (ou usa o primeiro golpe dele), todos os golpes dele são montados e
     * ensaiados uma vez escondidos, um de cada vez, numa linha de pouca prioridade.
     */
    private static final ExecutorService AQUECE = Executors.newSingleThreadExecutor(r -> {
        Thread t = new Thread(r, "Golpes, ensaio");
        t.setDaemon(true);
        t.setPriority(Thread.MIN_PRIORITY);
        return t;
    });
    private static final java.util.Set<String> QUENTES = new java.util.HashSet<>();
    private static final class Fila {
        final String quem;
        final Terreno terreno;
        final Vec3 onde;
        /** Os golpes que faltam; null = ainda não perguntei quais são. */
        java.util.ArrayDeque<String> golpes;
        int feitos;
        long custou;
        Fila(String quem, Terreno terreno, Vec3 onde) { this.quem = quem; this.terreno = terreno; this.onde = onde; }
        Cena cena(String golpe) { return new Cena(-1, quem, golpe, 1, 0, -1, -1, onde, 0, java.util.Map.of()); }
    }
    /** Quem falta ensaiar: os personagens que alguém já está usando passam na frente dos outros. */
    private static final java.util.LinkedHashMap<String, Fila> COM_PRESSA = new java.util.LinkedHashMap<>(), DEPOIS = new java.util.LinkedHashMap<>();
    private static final java.util.concurrent.BlockingQueue<Ensaio> PRONTOS = new java.util.concurrent.ArrayBlockingQueue<>(2);

    /** Poder -> nome dos golpes dele no {@link Elenco}, quando não é o mesmo. */
    public static java.util.function.UnaryOperator<String> palco = p -> p;
    public static void aquece(String quem) { aquece(quem, true); }
    /** pressa = alguém já está usando esse personagem; sem ela, fica pra quando os com pressa acabarem. */
    public static void aquece(String quem, boolean pressa) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null || !Elenco.nomes().contains(quem)) return;
        synchronized (COM_PRESSA) {
            if (!QUENTES.add(quem)) {
                if (pressa && DEPOIS.remove(quem) instanceof Fila f) COM_PRESSA.put(quem, f);
                return;
            }
            Vec3 onde = new Vec3(mc.player.getX(), Mth.floor(mc.player.getY()), mc.player.getZ());
            (pressa ? COM_PRESSA : DEPOIS).put(quem, new Fila(quem, new Terreno(mc.level, new Cena(-1, quem, "", 1, 0, -1, -1, onde, 0, java.util.Map.of())), onde));
        }
        AQUECE.execute(Teatro::ensaiaTudo);
    }
    private static void ensaiaTudo() {
        while (true) {
            Fila f;
            synchronized (COM_PRESSA) {
                var daVez = COM_PRESSA.isEmpty() ? DEPOIS : COM_PRESSA;
                if (daVez.isEmpty()) return;
                f = daVez.values().iterator().next();
                if (f.golpes != null && f.golpes.isEmpty()) {
                    daVez.remove(f.quem);
                    PoderesMod.LOGGER.info("{}: {} golpes ensaiados, {} s de conta", f.quem, f.feitos, f.custou / 1e9);
                    continue;
                }
            }
            long q = System.nanoTime();
            if (f.golpes == null) {
                f.golpes = new java.util.ArrayDeque<>();
                for (Object g : ((Arr) Elenco.nova(f.quem).palco().g("golpes")).lista()) f.golpes.add((String) ((Jo) g).g("id"));
                continue;
            }
            String id = f.golpes.poll();
            try {
                Ensaio e = Ensaio.monta(f.cena(id), f.terreno, new Tex(), 4, new Tex(), 4);
                for (double t = 0; t < e.fim; t += .1) {
                    e.quadro(t, -1, 0);
                    e.lente(t, -1);
                }
                f.custou += System.nanoTime() - q;
                PRONTOS.put(e);
                f.feitos++;
            } catch (InterruptedException fim) {
                return;
            } catch (RuntimeException erro) {
                PoderesMod.LOGGER.warn("O ensaio de {} {} parou", f.quem, id, erro);
            }
        }
    }
    /**
     * A parte do ensaio que é da placa de vídeo. Com golpe na tela ela só continua se a placa souber compilar ao lado, sem parar o jogo:
     * numa luta sem descanso, esperar a tela ficar vazia deixaria metade dos personagens sem ensaio.
     */
    private static void aquecePlaca() {
        if (Pincel.confere() > 0 || !ATOS.isEmpty() && !Pincel.aoLado()) return;
        Ensaio e = PRONTOS.poll();
        if (e == null) return;
        Mesa.antes();
        try {
            Filme f = new Filme(e.palco);
            f.adianta();
            f.solta();
        } finally {
            Mesa.depois();
        }
    }

    /** Recursos recarregados: as texturas mudaram. */
    public static void recarrega() { Peles.esquece(); }
}
