package com.starkinhon.soulsenddev;

import java.io.PrintWriter;
import java.lang.reflect.Field;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.lwjgl.opengl.GL11;

import com.starkinhon.poderes.client.teatro.Pincel;
import com.starkinhon.poderes.client.teatro.Teatro;
import com.starkinhon.poderes.teatro.Mesh;
import com.starkinhon.poderes.teatro.O3;
import com.starkinhon.poderes.teatro.jogo.Cena;
import com.starkinhon.poderes.teatro.jogo.Ensaio;

import net.minecraft.client.Minecraft;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.neoforge.client.event.RenderFrameEvent;
import net.neoforged.neoforge.client.event.sound.PlaySoundEvent;
import net.neoforged.neoforge.common.NeoForge;

/**
 * O contador de efeito: em cada quadro, quantas peças de cada golpe deviam estar na tela e quantas foram mesmo pra placa de vídeo.
 * O mesmo número sai da prévia por ferramentas/tradutor/contagem.js, que também compara os dois.
 *
 * <p>quadros.csv: hora, quanto o quadro demorou (ms), golpes no ar. efeitos.csv: hora, golpe, instante, peças visíveis, peças
 * desenhadas, cópias, erros da placa, o que faltou. sons.csv: hora, som, golpes no ar.
 */
final class Contador {
    private Contador() {}
    private static final Map<Mesh, Integer> FOI = new IdentityHashMap<>();
    private static long antes;
    /** O que cada golpe custou, na ordem em que apareceram: nome, quantos quadros, quanto demorou pra montar e o pior quadro. */
    private static final class Conta { String nome; long nasceu, montou; double soma, pior, piorT; int quadros, faltou; String falta = ""; final java.util.List<Double> sons = new java.util.ArrayList<>(); }
    private static final Map<Integer, Conta> CONTAS = new java.util.LinkedHashMap<>();
    private static final java.util.List<Double> PARADO = new java.util.ArrayList<>(), BRIGA = new java.util.ArrayList<>();
    private static int errosDaPlaca;
    private static long paradoAntes;
    private static double piorParado;
    private static int visiveis, desenhadas, copias;

    static void liga(PrintWriter quadros, PrintWriter efeitos, PrintWriter sons, PrintWriter resumo) {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> resumo(resumo)));
        Pincel.contador = (m, n) -> FOI.merge(m, n, Math::max);
        NeoForge.EVENT_BUS.addListener(EventPriority.LOWEST, (RenderFrameEvent.Post e) -> {
            long agora = System.nanoTime();
            double ms = (agora - antes) / 1e6;
            antes = agora;
            Minecraft mc = Minecraft.getInstance();
            if (mc.level == null || mc.player == null) return;
            if (!atos().isEmpty()) piorParado = Math.max(piorParado, (Pincel.parado - paradoAntes) / 1e6);
            paradoAntes = Pincel.parado;
            StringBuilder s = new StringBuilder();
            (atos().isEmpty() ? PARADO : BRIGA).add(ms);
            int erro = 0;
            for (int q = GL11.glGetError(), i = 0; q != 0 && i < 9; q = GL11.glGetError(), i++) erro = q;
            if (erro != 0) errosDaPlaca++;
            for (Object a : atos()) {
                Cena c = (Cena) le(a, "cena");
                Ensaio q = (Ensaio) le(a, "e");
                s.append(c.quem()).append('.').append(c.golpe());
                Conta k = CONTAS.computeIfAbsent(c.id(), i -> new Conta());
                if (k.nome == null) { k.nome = c.quem() + "." + c.golpe(); k.nasceu = agora; }
                k.soma += ms;
                k.quadros++;
                if (ms > k.pior) { k.pior = ms; k.piorT = (agora - k.nasceu) / 1e9; }
                if (q == null) {
                    s.append("? ");
                    continue;
                }
                if (k.montou == 0) k.montou = agora;
                double t = q.tempo(relogio(a, e.getPartialTick().getGameTimeDeltaPartialTick(true)));
                s.append(String.format(Locale.ROOT, "@%.2f ", t));
                visiveis = desenhadas = copias = 0;
                StringBuilder falta = new StringBuilder();
                conta((O3) q.palco.g("cena"), falta);
                if (desenhadas > 0 && desenhadas < visiveis) { k.faltou++; k.falta = falta.toString(); }
                if (desenhadas > 0) efeitos.printf(Locale.ROOT, "%d,%s.%s,%.3f,%d,%d,%d,%d,%s%n", System.currentTimeMillis(), c.quem(), c.golpe(), t, visiveis, desenhadas, copias, erro, falta);
            }
            FOI.clear();
            quadros.printf(Locale.ROOT, "%d,%.2f,%s%n", System.currentTimeMillis(), ms, s);
        });
        NeoForge.EVENT_BUS.addListener((PlaySoundEvent e) -> {
            if (e.getSound() == null || !e.getSound().getLocation().getNamespace().equals("soulsend")) return;
            StringBuilder s = new StringBuilder();
            for (Object a : atos()) if (le(a, "e") instanceof Ensaio q) s.append(((Cena) le(a, "cena")).golpe()).append(String.format(Locale.ROOT, "@%.2f ", q.tempo(relogio(a, 0))));
            String nome = e.getSound().getLocation().getPath();
            // o som mais perto desta hora com este nome, na lista da prévia: o quanto ele saiu adiantado ou atrasado
            for (Object a : atos()) if (le(a, "e") instanceof Ensaio q && q.golpe.g("sons") instanceof com.starkinhon.poderes.teatro.Arr l) {
                double t = q.tempo(relogio(a, 0)), melhor = 9;
                for (Object x : l.lista()) if (x instanceof com.starkinhon.poderes.teatro.Arr y && nome.endsWith(String.valueOf(y.a[0])) && y.a[1] instanceof Double h && Math.abs(t - h) < Math.abs(melhor)) melhor = t - h;
                Conta k = CONTAS.get(((Cena) le(a, "cena")).id());
                if (melhor < 9 && k != null) k.sons.add(melhor);
            }
            sons.println(System.currentTimeMillis() + "," + e.getSound().getLocation().getPath() + "," + s);
        });
    }
    /** O resumo, escrito quando o jogo fecha: cada golpe na ordem, a primeira vez marcada com 1. */
    private static void resumo(PrintWriter w) {
        w.printf(Locale.ROOT, "sem golpe: %s%ncom golpe: %s%nquadros com erro da placa: %d%ndesenhos pedidos: %d, jogo parado por eles: %.0f ms, no pior quadro: %.0f ms%n", tempos(PARADO), tempos(BRIGA), errosDaPlaca, Pincel.pedidos, Pincel.parado / 1e6, piorParado);
        Map<String, Integer> vez = new java.util.HashMap<>();
        for (Conta k : CONTAS.values()) w.printf(Locale.ROOT, "%-14s vez %d montou em %s ms, fps medio %.0f, pior quadro %.0f ms aos %.1f s, sem desenhar %d %s sons %d (pior atraso %.0f ms)%n", k.nome, vez.merge(k.nome, 1, Integer::sum),
                k.montou == 0 ? "NUNCA" : String.valueOf((k.montou - k.nasceu) / 1000000), 1000 * k.quadros / Math.max(1, k.soma), k.pior, k.piorT, k.faltou, k.falta, k.sons.size(), 1000 * k.sons.stream().mapToDouble(x -> x).reduce(0, (a, b) -> Math.abs(b) > Math.abs(a) ? b : a));
        w.close();
    }
    private static String tempos(List<Double> l) {
        if (l.isEmpty()) return "nada";
        double[] v = l.stream().mapToDouble(x -> x).sorted().toArray();
        double soma = java.util.Arrays.stream(v).sum();
        return String.format(Locale.ROOT, "%d quadros, %.0f fps, metade abaixo de %.1f ms, 99%% abaixo de %.1f ms, pior %.0f ms, acima de 50 ms: %d", v.length, 1000 * v.length / soma, v[v.length / 2], v[(int) (v.length * .99)], v[v.length - 1], java.util.Arrays.stream(v).filter(x -> x > 50).count());
    }
    private static void conta(O3 o, StringBuilder falta) {
        if (!o.visible) return;
        if (o instanceof Mesh m) {
            visiveis++;
            int n = FOI.getOrDefault(m, -1);
            if (n > 0) {
                desenhadas++;
                copias += n;
            } else if (falta.length() < 400) falta.append(n < 0 ? "fora " : "vazia ").append(m.material == null ? "sem material" : nome(m.material.fragmentShader)).append(" | ");
        }
        for (Object x : o.children.lista()) conta((O3) x, falta);
    }
    private static String nome(String f) { return f == null ? "sem desenho" : f.substring(Math.max(0, f.length() - 50)).replaceAll("[\\n,]", " "); }

    private static List<?> atos() {
        try {
            Field f = Teatro.class.getDeclaredField("ATOS");
            f.setAccessible(true);
            return List.copyOf((List<?>) f.get(null));
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(e);
        }
    }
    private static double relogio(Object a, float parcial) {
        try {
            var m = a.getClass().getDeclaredMethod("relogio", float.class);
            m.setAccessible(true);
            return (double) m.invoke(a, parcial);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(e);
        }
    }
    private static Object le(Object a, String k) {
        try {
            Field f = a.getClass().getDeclaredField(k);
            f.setAccessible(true);
            return f.get(a);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(e);
        }
    }
}
