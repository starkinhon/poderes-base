package com.starkinhon.soulsenddev;

import com.starkinhon.poderes.teatro.Arr;
import com.starkinhon.poderes.teatro.Jo;
import com.starkinhon.poderes.teatro.Tc;
import com.starkinhon.poderes.teatro.Tex;
import com.starkinhon.poderes.teatro.jogo.Cena;
import com.starkinhon.poderes.teatro.jogo.Elenco;
import com.starkinhon.poderes.teatro.jogo.Ensaio;
import com.starkinhon.poderes.teatro.jogo.Terreno;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

/** -Poficina: o servidor abre, monta cada golpe cinco vezes sozinho, conta quanto demorou e fecha. */
final class Oficina {
    private Oficina() {}
    static void liga() {
        if (System.getProperty("soulsend.oficina") == null) return;
        NeoForge.EVENT_BUS.addListener((ServerTickEvent.Post e) -> {
            if (e.getServer().getTickCount() != 40) return;
            ServerLevel m = e.getServer().overworld();
            for (int i = -11; i <= 11; i++) for (int j = -11; j <= 11; j++) m.getChunk(i, j);
            Terreno t = new Terreno(m, cena("fim", "", m));
            new Thread(() -> {
                try {
                    if ("varia".equals(System.getProperty("soulsend.oficina"))) varia(t);
                    else conta(t, m);
                } catch (Throwable erro) {
                    erro.printStackTrace();
                }
                e.getServer().halt(false);
            }, "Oficina").start();
        });
    }
    private static Cena cena(String quem, String g, ServerLevel m) { return new Cena(-1, quem, g, 1, 0, -1, -1, new Vec3(.5, -60, .5), 0, java.util.Map.of()); }
    /** -Poficina=varia: cada golpe com de nenhum a oito envolvidos, perto e longe, fraco e forte. Só diz os que não montaram. */
    private static void varia(Terreno t) {
        int fez = 0, caiu = 0;
        for (String quem : Elenco.nomes()) for (Object g : ((Arr) Elenco.nova(quem).palco().g("golpes")).lista()) {
            String id = (String) ((Jo) g).g("id");
            for (double n : new double[]{0, 1, 2, 3, 8}) for (double longe : new double[]{2, 45}) {
                java.util.Map<String, Double> p = new java.util.HashMap<>(java.util.Map.of("n", n, "alvo", longe, "real", 1., "treino", 0.));
                fez++;
                try {
                    Ensaio e = Ensaio.monta(new Cena(-1, quem, id, n > 1 ? 2 : 1, 0, -1, -1, new Vec3(.5, longe > 9 ? 40 : -60, .5), 0, p), t, new Tex(), 4, new Tex(), 4);
                    for (double q = e.comeco; q < e.fim; q += .4) e.quadro(q, -1, 0);
                } catch (RuntimeException | Error erro) {
                    caiu++;
                    StackTraceElement onde = java.util.Arrays.stream(erro.getStackTrace()).filter(x -> x.getClassName().contains("gerado")).findFirst().orElse(null);
                    System.out.println("[VARIA] " + quem + "." + id + " n " + n + " alvo " + longe + ": " + erro + " em " + onde);
                }
            }
        }
        System.out.println("[VARIA] " + fez + " montados, " + caiu + " caíram");
    }
    private static void conta(Terreno t, ServerLevel m) {
        String so = System.getProperty("soulsend.oficina");
        double soma = 0;
        for (String quem : so.isEmpty() ? Elenco.nomes() : java.util.List.of(so.split(","))) for (Object g : ((Arr) Elenco.nova(quem).palco().g("golpes")).lista()) {
            String id = (String) ((Jo) g).g("id");
            Cena c = cena(quem, id, m);
            double[] nova = new double[5], monta = new double[5], chao = new double[5], quadro = new double[5];
            for (int i = 0; i < 5; i++) {
                long a = System.nanoTime();
                Elenco.nova(quem);
                long b = System.nanoTime();
                t.chao(94, -46);
                long d = System.nanoTime();
                Ensaio e = Ensaio.monta(c, t, new Tex(), 4, new Tex(), 4);
                long f = System.nanoTime();
                int n = 0;
                for (double q = e.comeco; q < e.fim; q += .05, n++) e.quadro(q, -1, 0);
                long h = System.nanoTime();
                nova[i] = (b - a) / 1e6;
                chao[i] = (d - b) / 1e6;
                monta[i] = (f - d) / 1e6;
                quadro[i] = (h - f) / 1e6 / Math.max(1, n);
            }
            for (double[] v : new double[][]{nova, chao, monta, quadro}) java.util.Arrays.sort(v);
            soma += monta[2];
            System.out.printf(java.util.Locale.ROOT, "[OFICINA] %s.%s nova %.0f chao %.0f monta %.0f (pior %.0f) quadro %.2f%n", quem, id, nova[2], chao[2], monta[2], monta[4], quadro[2]);
        }
        System.out.printf(java.util.Locale.ROOT, "[OFICINA] soma %.0f%n", soma);
    }
}
