package com.starkinhon.soulsenddev;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import com.mojang.logging.LogUtils;
import com.starkinhon.poderes.combat.Defense;
import com.starkinhon.poderes.combat.Freeze;
import com.starkinhon.poderes.combat.Stun;
import com.starkinhon.poderes.teatro.jogo.Atos;
import com.starkinhon.soulsend.Lutador;

import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

/**
 * Lutas dos seis, uma atrás da outra e o mais rápido que a máquina aguentar, sem ninguém assistindo. -Pringue="normal 3 3,caotico 3": o que vai
 * depois de /soulsend luta, separado por vírgula. No fim de cada uma sai no log quem ganhou, quanto durou e o que cada um fez.
 */
final class Ringue {
    private Ringue() {}
    private static final org.slf4j.Logger LOG = LogUtils.getLogger();
    private static final int LIMITE = 20 * 360, LADO = 14;

    private static final class Conta {
        final Map<String, Integer> golpes = new TreeMap<>(), causas = new TreeMap<>(), dano = new TreeMap<>(), tempo = new TreeMap<>(), humor = new TreeMap<>();
        String voz = "";
        double deu, levou, longe;
        int vivo, tonto, preso, guarda, parado, socos, soco;
        Vec3 antes = Vec3.ZERO;
        float vida;
    }
    private static final Map<String, Conta> C = new TreeMap<>();
    private static final Map<Integer, String> QUEM = new HashMap<>();
    private static final Set<Integer> VISTOS = new HashSet<>();
    private static Deque<String> fila;
    private static String luta;
    private static int t, n, fim;
    private static long ns, pior, t0;

    static void liga() {
        String q = System.getProperty("soulsend.ringue");
        if (q == null) return;
        fila = new ArrayDeque<>(List.of(q.split(",")));
        NeoForge.EVENT_BUS.addListener((ServerTickEvent.Pre e) -> t0 = System.nanoTime());
        NeoForge.EVENT_BUS.addListener((ServerTickEvent.Post e) -> tick(e.getServer(), System.nanoTime() - t0));
        NeoForge.EVENT_BUS.addListener((LivingDamageEvent.Post e) -> {
            if (luta == null) return;
            if (e.getEntity() instanceof Lutador v) {
                Conta c = C.computeIfAbsent(v.personagem(), k -> new Conta());
                c.levou += e.getNewDamage();
                c.causas.merge(e.getSource().getEntity() instanceof Lutador l ? l.personagem() : e.getSource().getEntity() != null ? e.getSource().getEntity().getType().toShortString() : e.getSource().getMsgId(), (int) e.getNewDamage(), Integer::sum);
            }
            if (e.getSource().getEntity() instanceof Lutador l && e.getEntity() instanceof Lutador) {
                Conta c = C.computeIfAbsent(l.personagem(), k -> new Conta());
                c.deu += e.getNewDamage();
                String g = "corpo";
                for (var a : Atos.vivos()) if (a.dono == l) {
                    g = nome(a);
                    if (g.equals(System.getProperty("soulsend.espia"))) LOG.info(String.format(Locale.ROOT, "[ESPIA] %d %.2f %s %.1f de %.1f longe %.0f", a.cena.id(), a.agora(), ((Lutador) e.getEntity()).personagem(), e.getNewDamage(), e.getOriginalDamage(), e.getEntity().distanceTo(l)));
                }
                c.dano.merge(g, (int) e.getNewDamage(), Integer::sum);
            }
        });
    }
    private static List<Lutador> todos(ServerLevel m) {
        List<Lutador> r = new java.util.ArrayList<>();
        for (var e : m.getAllEntities()) if (e instanceof Lutador l && l.isAlive()) r.add(l);
        return r;
    }
    private static void tick(MinecraftServer s, long gasto) {
        ServerLevel m = s.overworld();
        if (s.getTickCount() == 20) {
            for (int x = -LADO; x <= LADO; x++) for (int z = -LADO; z <= LADO; z++) m.setChunkForced(x, z, true);
            m.getGameRules().getRule(net.minecraft.world.level.GameRules.RULE_DOMOBSPAWNING).set(false, s);
            s.tickRateManager().requestGameToSprint(10_000_000);
        }
        if (s.getTickCount() < 120) return;
        if (luta == null) {
            if (fim++ < 60) return;
            if (fila.isEmpty()) {
                s.halt(false);
                return;
            }
            luta = fila.poll().trim();
            n++;
            t = 0;
            fim = 0;
            ns = pior = 0;
            C.clear();
            s.getCommands().performPrefixedCommand(s.createCommandSourceStack().withPosition(new Vec3(.5, m.getHeight(net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING, 0, 0), .5 - 18)).withRotation(new Vec2(0, 0)), "soulsend luta " + luta);
            return;
        }
        t++;
        ns += gasto;
        if (t > 80) pior = Math.max(pior, gasto);
        espera();
        List<Lutador> l = todos(m);
        for (Lutador e : l) olha(e);
        for (var a : Atos.vivos()) if (a.dono instanceof Lutador d && VISTOS.add(a.cena.id())) C.computeIfAbsent(d.personagem(), k -> new Conta()).golpes.merge(nome(a), 1, Integer::sum);
        boolean time = luta.startsWith("normal"), acabou = time ? l.stream().map(e -> e.personagem().equals("fim")).distinct().count() < 2 : l.size() < 2;
        if (!acabou && t < LIMITE) return;
        StringBuilder b = new StringBuilder(String.format(Locale.ROOT, "[RINGUE] %d %s: %s em %.0f s, sobrou %s, %.2f ms por tick, pior %.0f%n", n, luta, l.isEmpty() ? "ninguém" : t >= LIMITE ? "EMPATE" : l.size() > 1 || !l.get(0).personagem().equals("fim") ? time ? "TIME" : l.get(0).personagem() : "fim", t / 20., l.stream().map(e -> e.personagem() + String.format(Locale.ROOT, " %.0f%%", e.getHealth() / e.getMaxHealth() * 100)).toList(), ns / 1e6 / t, pior / 1e6));
        C.forEach((k, c) -> b.append(String.format(Locale.ROOT, "   %-10s vivo %3.0f s  deu %4.0f levou %4.0f  tonto %2d%% preso %2d%% guarda %2d%% parado %2d%% longe %2.0f  socos %d %s%n              dano %s  levou de %s  tempo %s  humor %s  %s%n", k, c.vivo / 20., c.deu, c.levou, c.tonto * 100 / Math.max(1, c.vivo), c.preso * 100 / Math.max(1, c.vivo), c.guarda * 100 / Math.max(1, c.vivo), c.parado * 100 / Math.max(1, c.vivo), c.longe, c.socos, c.golpes, c.dano, c.causas, c.tempo, c.humor, c.voz)));
        if (t >= LIMITE) for (Lutador e : l) b.append(String.format(Locale.ROOT, "   parado %s em %s, livre %s, %s%n", e.personagem(), e.position(), Stun.canAttack(e), e.cabecaDiz()));
        LOG.info(b.toString());
        s.getCommands().performPrefixedCommand(s.createCommandSourceStack(), "soulsend luta para");
        luta = null;
    }
    private static java.lang.reflect.Field pronta;
    /** Um golpe é montado noutra linha em uns milésimos; com o relógio correndo, a luta passaria na frente dele. */
    private static void espera() {
        try {
            if (pronta == null) (pronta = Atos.Ato.class.getDeclaredField("partitura")).setAccessible(true);
            long ate = System.nanoTime() + 3_000_000_000L;
            for (var a : List.copyOf(Atos.vivos())) while (pronta.get(a) == null && System.nanoTime() < ate) Thread.sleep(1);
        } catch (ReflectiveOperationException | InterruptedException e) {
            throw new IllegalStateException(e);
        }
    }
    private static String nome(Atos.Ato a) { return a.cena.quem().startsWith("r") ? a.cena.quem() + "." + a.cena.golpe() : a.cena.golpe(); }
    private static void olha(Lutador e) {
        Conta c = C.computeIfAbsent(e.personagem(), k -> new Conta());
        c.vivo++;
        if (Stun.real(e)) c.tonto++;
        if (Freeze.isFrozen(e)) c.preso++;
        else if (e.position().distanceToSqr(c.antes) < .0009) c.parado++;
        String faz = Freeze.isFrozen(e) ? "preso?" : Stun.real(e) ? "tonto" : Stun.is(e) ? "apanha" : "livre";
        if (Freeze.isFrozen(e)) for (var a : Atos.vivos()) if (a.dono == e && a.mandaNoCorpo()) faz = nome(a); else if (a.alvo == e && !a.cortado() && faz.equals("preso?")) faz = "!" + a.cena.quem() + "." + a.cena.golpe();
        c.humor.merge(e.humor(), 1, Integer::sum);
        c.voz = e.voz();
        c.tempo.merge(faz, 1, Integer::sum);
        if (Defense.isGuarding(e)) c.guarda++;
        if (e.getData(com.starkinhon.poderes.ModAttachments.POWER).punchDelay > c.soco) c.socos++;
        c.soco = e.getData(com.starkinhon.poderes.ModAttachments.POWER).punchDelay;
        c.antes = e.position();
        c.longe = Math.max(c.longe, Math.hypot(e.getX(), e.getZ()));
        if (e.getY() < e.level().getMinBuildHeight() - 2 && e.tickCount % 20 == 0) LOG.warn("[RINGUE] {} caiu do mundo", e.personagem());
    }
}
