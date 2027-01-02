package com.starkinhon.poderes.teatro.jogo;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;

import com.starkinhon.poderes.teatro.Arr;
import com.starkinhon.poderes.teatro.Fn;
import com.starkinhon.poderes.teatro.Jo;
import com.starkinhon.poderes.teatro.Js;
import com.starkinhon.poderes.teatro.Num;
import com.starkinhon.poderes.teatro.O3;
import com.starkinhon.poderes.teatro.Tex;
import com.starkinhon.poderes.teatro.V3;
import com.starkinhon.poderes.teatro.Vox;

import net.minecraft.core.BlockPos;

/**
 * O que um golpe faz com o mundo em cada tick, tirado do próprio golpe (o mesmo que os jogadores assistem): os blocos que saem ou mudam
 * quando a onda passa por eles, e onde estão quem usou e o alvo. É escrita numa linha à parte enquanto o golpe acontece.
 */
public final class Partitura {
    /** Um tick. As posições são do espaço do golpe; os giros, radianos dele. */
    public record Passo(long[] onde, byte[] novo, V3 dono, double giroDono, V3 alvo, double giroAlvo) {}

    private record Bloco(long onde, byte novo, float x, float y, float z, int coluna) {}

    /** Os blocos mudam um pouco antes: é o tempo da notícia chegar em quem assiste. */
    private static final int ANTES = 2;

    private final AtomicReferenceArray<Passo> passos;
    public final Ensaio ensaio;
    public final int ticks;

    Partitura(Ensaio e) {
        ensaio = e;
        ticks = (int) Math.ceil(e.relogio(e.fim) * 20) + 1;
        passos = new AtomicReferenceArray<>(ticks);
    }

    /** O tick n, ou null se ainda não foi escrito (ou já acabou). */
    public Passo passo(int n) { return n < 0 || n >= ticks ? null : passos.get(n); }

    void escreve(Terreno terreno) {
        Arr fases = (Arr) ensaio.palco.g("fases");
        List<List<Bloco>> falta = new ArrayList<>();
        for (int k = 0; k + 1 < fases.n; k++) {
            List<Bloco> l = new ArrayList<>();
            int[][] guarda = new int[Terreno.W * Terreno.D][];
            Vox.mudou((Vox) ((Jo) fases.a[k]).g("v"), (Vox) ((Jo) fases.a[k + 1]).g("v"), (x, y, z, antes, agora) -> {
                int c = x + z * Terreno.W, ly = ensaio.oy + y;
                int[] q = guarda[c];
                if (q == null) q = guarda[c] = terreno.colunas(Terreno.OX + x, Terreno.OZ + z);
                for (int i = 0; i < q.length; i += 2) l.add(new Bloco(BlockPos.asLong(q[i], terreno.y0 + ly, q[i + 1]), (byte) agora, Terreno.OX + x + .5f, ly + .5f, Terreno.OZ + z + .5f, c));
            });
            falta.add(l);
        }
        Jo u = (Jo) ensaio.palco.g("U");
        O3 dono = (O3) ((Jo) ensaio.palco.g("dono")).g("g"), alvo = (O3) ((Jo) ensaio.palco.g("inim")).g("g");
        Passo[] corpo = new Passo[ticks];
        if (ensaio.comeco > 0) {
            // o que o golpe já teria quebrado antes deste pedaço não é deste pedaço
            Jo e = ensaio.quadro(ensaio.comeco, -1, 0);
            int fase = (int) num(e.g("fase"));
            double frente = num(e.g("frente"));
            for (int k = 0; k < Math.min(fase, falta.size()); k++) falta.get(k).clear();
            if (fase < falta.size() && frente > 0) passou(falta.get(fase), new ArrayList<>(), u, frente);
        }
        for (int n = 0; n < ticks + ANTES; n++) {
            Jo e = ensaio.quadro(Math.min(ensaio.fim, ensaio.tempo(n / 20.)), -1, 0);
            if (n < ticks) {
                corpo[n] = new Passo(null, null, dono.position.clone(), giro(dono), alvo.position.clone(), giro(alvo));
                // nos golpes em que o corpo anda dentro da pose, o golpe diz onde os dois estão
                if (ensaio.golpe.g("lugares") instanceof Fn) {
                    Object q = Ensaio.chama(ensaio.golpe, "lugares", Math.min(ensaio.fim, ensaio.tempo(n / 20.)));
                    corpo[n] = new Passo(null, null, new V3(Ensaio.num(q, 0), Ensaio.num(q, 1), Ensaio.num(q, 2)), 0, new V3(Ensaio.num(q, 3), Ensaio.num(q, 4), Ensaio.num(q, 5)), Math.PI);
                }
            }
            List<Bloco> agora = new ArrayList<>();
            int fase = (int) num(e.g("fase"));
            double frente = num(e.g("frente"));
            for (int k = 0; k < Math.min(fase, falta.size()); k++) {
                agora.addAll(falta.get(k));
                falta.get(k).clear();
            }
            if (fase < falta.size() && frente > 0) passou(falta.get(fase), agora, u, frente);
            int em = n - ANTES;
            if (em < 0) continue;
            long[] onde = new long[agora.size()];
            byte[] novo = new byte[onde.length];
            for (int i = 0; i < onde.length; i++) {
                onde[i] = agora.get(i).onde;
                novo[i] = agora.get(i).novo;
            }
            Passo c = corpo[em];
            passos.set(em, new Passo(onde, novo, c.dono, c.giroDono, c.alvo, c.giroAlvo));
        }
    }
    private static double giro(O3 o) { var q = o.quaternion; return Math.atan2(2 * (q.x * q.z + q.w * q.y), 1 - 2 * (q.x * q.x + q.y * q.y)); }
    private static double num(Object x) { double v = x == null ? 0 : Js.n(x); return Double.isNaN(v) ? 0 : v; }
    private static Object valor(Jo u, String k) { return u.g(k) instanceof Jo c ? c.g("value") : null; }

    /** A mesma conta do shader do chão: até onde a onda chegou. */
    private static void passou(List<Bloco> falta, List<Bloco> agora, Jo u, double frente) {
        if (frente >= 900) {
            agora.addAll(falta);
            falta.clear();
            return;
        }
        int forma = (int) num(valor(u, "uForma"));
        V3 imp = (V3) valor(u, "uImp"), eixo = (V3) valor(u, "uEixo");
        double raso = num(valor(u, "uRaso")), esc = num(valor(u, "uEsc"));
        Num quando = forma >= 3 && valor(u, "uQuando") instanceof Tex t && t.image.g("data") instanceof Num d ? d : null;
        List<Bloco> fica = new ArrayList<>(falta.size());
        for (Bloco b : falta) {
            double d;
            if (quando != null) d = quando.get(b.coluna);
            else if (forma == 2) d = (b.x - imp.x) * eixo.x + (b.y - imp.y) * eixo.y + (b.z - imp.z) * eixo.z + sorte(b) * 1.5;
            else {
                double x = b.x - imp.x, y = (Math.max(b.y, raso) - imp.y) * esc, z = b.z - imp.z;
                d = Math.sqrt(x * x + y * y + z * z) + sorte(b) * 1.6;
            }
            (d < frente ? agora : fica).add(b);
        }
        falta.clear();
        falta.addAll(fica);
    }
    private static double sorte(Bloco b) {
        double x = parte(b.x * .1031), y = parte(b.y * .1031), z = parte(b.z * .1031), d = x * (z + 31.32) + y * (y + 31.32) + z * (x + 31.32);
        return parte((x + d + y + d) * (z + d));
    }
    private static double parte(double x) { return x - Math.floor(x); }
}
