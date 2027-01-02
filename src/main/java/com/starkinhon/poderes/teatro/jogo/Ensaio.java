package com.starkinhon.poderes.teatro.jogo;

import com.starkinhon.poderes.teatro.Arr;
import com.starkinhon.poderes.teatro.Fn;
import com.starkinhon.poderes.teatro.Jo;
import com.starkinhon.poderes.teatro.Js;
import com.starkinhon.poderes.teatro.Tc;
import com.starkinhon.poderes.teatro.Tex;

/** Um golpe montado, pronto pra qualquer instante dele ser pedido. Não conhece nem o servidor nem a tela. */
public final class Ensaio {
    public final Cena cena;
    public final Jo palco, mundo, golpe;
    public final int oy;
    /** De quando a quando este pedaço vai, em segundos de golpe ("de" e "ate" da cena; sem eles, o golpe inteiro). */
    public final double comeco, fim;
    /** Os números que o jogo manda, que podem mudar com o golpe no ar (um impacto na barreira, um aperto no duelo). */
    public final java.util.Map<String, Double> vivos;
    private final double pulou;
    /** As paradas de impacto: {quando, quanto}. */
    private final double[][] paradas;

    private Ensaio(Cena cena, Jo palco, Jo mundo, Jo golpe, int oy, double fim) {
        this.cena = cena;
        this.palco = palco;
        this.mundo = mundo;
        this.golpe = golpe;
        this.oy = oy;
        vivos = new java.util.concurrent.ConcurrentHashMap<>(cena.pares());
        comeco = cena.pares().getOrDefault("de", 0.);
        this.fim = Math.min(fim, cena.pares().getOrDefault("ate", fim));
        Object p = golpe.g("paradas");
        paradas = p instanceof Arr a ? java.util.Arrays.stream(a.lista()).map(x -> new double[]{num(x, 0), num(x, 1)}).toArray(double[][]::new) : new double[0][];
        double q = comeco;
        for (double[] x : paradas) if (x[0] < comeco) q += x[1];
        pulou = q;
    }
    static double num(Object x, int i) { return x instanceof com.starkinhon.poderes.teatro.Num n ? Js.n(n.get(i)) : Js.n(((Arr) x).a[i]); }

    public static Object chama(Jo o, String k, Object... a) { return ((Fn) o.g(k)).c(o, a); }

    /** Demora de 0,1 a 0,5 segundo: chamar fora da linha principal. */
    public static Ensaio monta(Cena cena, Terreno terreno, Tex pele, double braco, Tex peleAlvo, double bracoAlvo, Tex... figurantes) {
        Elenco.Casa casa;
        Tc.PARES.set(cena.pares());
        try {
            casa = Elenco.nova(cena.quem());
        } finally {
            Tc.PARES.remove();
        }
        Jo p = casa.palco(), m = casa.mundo(), st = (Jo) p.g("st"), golpe = null;
        int h = (int) Js.n(m.g("H")), oy = h >= 94 ? -46 : -32;
        chama(m, "usa", terreno.blocos(h, oy), terreno.chao(h, oy), (double) Terreno.W, (double) Terreno.D, (double) Terreno.OX, (double) oy, (double) Terreno.OZ);
        for (Object g : ((Arr) p.g("golpes")).lista()) if (cena.golpe().equals(((Jo) g).g("id"))) golpe = (Jo) g;
        if (golpe == null) throw new IllegalArgumentException(cena.quem() + " não tem o golpe " + cena.golpe());
        st.p("pele", pele);
        st.p("braco", braco);
        // os figurantes da prévia usam a imagem do alvo: ela só entra nele depois de tudo montado, e cada um ganha a dele (ou nenhuma)
        st.p("peleR", new Tex());
        st.p("bracoR", bracoAlvo);
        st.p("modo", (double) cena.modo());
        st.p("forma", cena.pot() > 1);
        Ensaio e = new Ensaio(cena, p, m, golpe, oy, Js.n(chama(p, "monta", golpe, (double) cena.pot(), true)));
        veste((Jo) p.g("inim"), peleAlvo);
        int n = -2;
        for (Object x : ((com.starkinhon.poderes.teatro.O3) ((com.starkinhon.poderes.teatro.O3) ((Jo) p.g("dono")).g("g")).parent).children.lista())
            if (((com.starkinhon.poderes.teatro.O3) x).userData.g("base") != null && n++ >= 0 && n - 1 < figurantes.length) veste((com.starkinhon.poderes.teatro.O3) x, figurantes[n - 1]);
        return e;
    }

    private static void veste(Jo boneco, Tex pele) { ((Jo) ((com.starkinhon.poderes.teatro.Mat) boneco.g("m")).uniforms.g("uMap")).p("value", pele); }
    private static void veste(com.starkinhon.poderes.teatro.O3 g, Tex pele) {
        for (Object x : g.children.lista()) {
            if (x instanceof com.starkinhon.poderes.teatro.Mesh m && m.material.uniforms.g("uMap") instanceof Jo u && m.material.uniforms.g("uCheio") != null) {
                // o material é um só pro corpo inteiro
                u.p("value", pele);
                return;
            }
            veste((com.starkinhon.poderes.teatro.O3) x, pele);
        }
    }

    /** Segundos desde o começo em segundos de golpe: o golpe para um instante em cada pancada. */
    public double tempo(double s) {
        s += pulou;
        for (double[] p : paradas) {
            if (s <= p[0]) break;
            s = Math.max(p[0], s - p[1]);
        }
        return s;
    }
    /** O contrário: quando, no relógio do jogo, chega um instante do golpe. */
    public double relogio(double t) {
        double s = t;
        for (double[] p : paradas) if (p[0] < t) s += p[1];
        return s - pulou;
    }
    /** O instante da marca i da prévia ("Crava", "Pega o inimigo"...). */
    public double marca(int i) { return Js.n(((Arr) ((Arr) golpe.g("marcas")).a[i]).a[0]); }

    /** Monta o instante t. hit = quando quem usou levou um golpe que cortou este, ou negativo. */
    public Jo quadro(double t, double hit, double noite) { return pede("quadro", t, hit, noite); }
    /** A câmera da cena no instante t. */
    public Jo lente(double t, double hit) { return pede("lente", t, hit, 1., true); }
    private Jo pede(String k, Object... a) {
        Tc.PARES.set(vivos);
        try {
            return (Jo) chama(palco, k, a);
        } finally {
            Tc.PARES.remove();
        }
    }
}
