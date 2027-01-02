package com.starkinhon.soulsend;

import java.util.List;
import java.util.Map;

import com.starkinhon.poderes.combat.Combat;
import com.starkinhon.poderes.combat.Fx;
import com.starkinhon.poderes.combat.Stun;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

/**
 * O que cada um faz e fala quando não está batendo: um gesto de dois segundos quando dá tempo (apanhou, acabou o gesto) e uma frase em cima da
 * cabeça quando acontece alguma coisa. Um de cada vez, com uma folga entre uma fala e a outra, e às vezes alguém responde. Não muda a luta, e
 * /soulsend personalidade desliga cala todos. Os textos ficam em soulsend.fala.(quem).(momento).(número), e os gestos em animations/gesto.*.json.
 */
final class Voz {
    /** Quantas frases cada um tem pra cada momento. Frase nova: o texto no lang e o número aqui. */
    private static final Map<String, Integer> FRASES = Map.ofEntries(
            Map.entry("fim.comeco", 3), Map.entry("fim.entrada", 2), Map.entry("fim.derrubou", 3), Map.entry("fim.desviou", 2), Map.entry("fim.cercado", 2), Map.entry("fim.pouca", 2), Map.entry("fim.venceu", 2), Map.entry("fim.noclarao", 2), Map.entry("fim.grande", 1),
            Map.entry("clarao.comeco", 2), Map.entry("clarao.entrada", 2), Map.entry("clarao.nofim", 2), Map.entry("clarao.acertou", 2), Map.entry("clarao.foge", 2), Map.entry("clarao.derrubou", 1), Map.entry("clarao.aliado", 1), Map.entry("clarao.pouca", 2), Map.entry("clarao.venceu", 1),
            Map.entry("vanguarda.comeco", 2), Map.entry("vanguarda.entrada", 2), Map.entry("vanguarda.aberto", 2), Map.entry("vanguarda.aliado", 2), Map.entry("vanguarda.derrubou", 1), Map.entry("vanguarda.pouca", 1), Map.entry("vanguarda.venceu", 2), Map.entry("vanguarda.acertou", 1),
            Map.entry("mestre.comeco", 2), Map.entry("mestre.entrada", 2), Map.entry("mestre.acertou", 2), Map.entry("mestre.grande", 2), Map.entry("mestre.derrubou", 2), Map.entry("mestre.pouca", 1), Map.entry("mestre.venceu", 1),
            Map.entry("trapaceiro.comeco", 2), Map.entry("trapaceiro.entrada", 2), Map.entry("trapaceiro.costas", 2), Map.entry("trapaceiro.desviou", 2), Map.entry("trapaceiro.derrubou", 1), Map.entry("trapaceiro.pouca", 2), Map.entry("trapaceiro.venceu", 1),
            Map.entry("dama.comeco", 2), Map.entry("dama.entrada", 2), Map.entry("dama.grande", 2), Map.entry("dama.desviou", 1), Map.entry("dama.aliado", 2), Map.entry("dama.derrubou", 1), Map.entry("dama.pouca", 1), Map.entry("dama.venceu", 1));
    /** Quem responde a cada frase: a resposta é a mesma chave com .resposta no fim. */
    private static final Map<String, String> RESPONDE = Map.of(
            "fim.comeco.1", "clarao", "fim.comeco.2", "clarao", "clarao.comeco.1", "fim", "mestre.comeco.1", "vanguarda", "trapaceiro.comeco.1", "dama",
            "fim.noclarao.1", "clarao", "fim.noclarao.2", "clarao", "clarao.nofim.1", "fim", "clarao.nofim.2", "fim");
    /** Folga entre duas falas dele, entre a de um e a de outro, e entre dois gestos; quanto a resposta demora. Em ticks. */
    private static final int MINHA = 260, NOSSA = 70, GESTO = 400, RESPOSTA = 50, ESPERA = 50, ESPERA_GESTO = 120;
    /** Com um inimigo mais perto que isso ninguém começa um gesto, e com um colado ele para. O Fim liga menos pra isso. */
    private double seguro() { return quem.equals("fim") ? 4.5 : 6; }
    private double colado() { return quem.equals("fim") ? 2.6 : 3.6; }

    private static final Map<String, Integer> DURA = Map.ofEntries(Map.entry("encara", 42), Map.entry("costas", 44), Map.entry("aponta", 40), Map.entry("pisa", 36), Map.entry("escudo", 38), Map.entry("avante", 36),
            Map.entry("elastico", 42), Map.entry("notas", 42), Map.entry("reverencia", 42), Map.entry("palmas", 42), Map.entry("mede", 42), Map.entry("luto", 42));
    private static final Map<String, String> ANTES = Map.of("fim", "encara", "clarao", "aponta", "vanguarda", "escudo", "mestre", "elastico", "trapaceiro", "reverencia", "dama", "mede");
    /** Na contagem da luta pronta, quem se mexe primeiro: em ticks. */
    private static final Map<String, Integer> VEZ = Map.of("fim", 5, "vanguarda", 9, "trapaceiro", 12, "clarao", 14, "mestre", 16, "dama", 17);

    /** Até quando alguém ainda está falando, no relógio do mundo. */
    private static long livre;
    private static String abre;
    static void limpa() { livre = 0; }

    private final Cabeca b;
    private final Lutador eu;
    private final String quem;
    private int falei = -9999, fiz = -9999, gestoAte, gestoDe;
    private String gesto, querGesto, querFala, resposta;
    private int gestoVence, falaVence, respondeEm;
    private boolean pouca, apresentou;
    private final java.util.Set<String> ditas = new java.util.HashSet<>();
    /** Quantos gestos e falas ele já fez, pros testes. */
    int gestos, falas;

    Voz(Cabeca b) {
        this.b = b;
        eu = b.eu;
        quem = eu.personagem();
    }
    private long hora() { return eu.level().getGameTime(); }
    private static boolean ligada() { return Time.personalidade(); }

    // ---------- o que acontece ----------

    /** A contagem do começo da luta: um abre a boca, outro responde, e cada um faz o gesto dele na sua vez. */
    void contagem(int t) {
        if (!ligada()) return;
        apresentou = true;
        boolean time = Time.equipe();
        if (t == 1 && quem.equals("fim")) abre = !time ? List.of("fim", "clarao", "trapaceiro", "mestre").get(b.sorte.nextInt(4)) : List.of("fim", "fim", "clarao", "mestre", "trapaceiro").get(b.sorte.nextInt(5));
        if (t == 8 && quem.equals(abre)) fala(time ? "comeco" : "entrada");
        if (t == VEZ.get(quem)) faz(ANTES.get(quem));
        if (gesto != null) para();
        responde();
    }
    /** Achou alguém pra brigar fora da luta pronta. */
    private void encontro() {
        if (apresentou || b.alvo == null || !b.vejo) return;
        apresentou = true;
        ditas.clear();
        quer(ANTES.get(quem));
        // o time só fala "a gente" se tem gente
        if (b.sorte.nextInt(3) != 0) fala("entrada");
    }
    /** Um golpe dele pegou (slot na ordem das teclas). */
    void acertou(LivingEntity v, int slot) {
        if (!ligada() || slot < 0) return;
        String nele = Personagens.qual(v);
        if (slot == 3 || slot == com.starkinhon.poderes.power.PowerData.SLOT_ULT) {
            fala("grande");
            if (quem.equals("mestre")) quer("notas");
        } else if (b.sorte.nextInt(3) == 0) {
            if (quem.equals("fim") && "clarao".equals(nele)) fala("noclarao");
            else if (quem.equals("clarao") && "fim".equals(nele)) fala("nofim");
            else fala("acertou");
        }
    }
    void pelasCostas() { if (b.sorte.nextInt(3) == 0) fala("costas"); }
    /** Um golpe do inimigo passou longe. */
    void desviou() {
        if (b.sorte.nextInt(3) != 0) return;
        fala("desviou");
        if (quem.equals("trapaceiro")) quer("palmas");
    }
    void perdeuAPaciencia() {
        fala("foge");
        quer("pisa");
    }
    void saiuDoCerco() { if (b.sorte.nextInt(4) == 0) fala("cercado"); }
    void derrubou() {
        insiste("derrubou");
        if (quem.equals("fim")) quer("costas");
        if (quem.equals("mestre")) quer("notas");
    }
    void aliadoCaiu() {
        insiste("aliado");
        if (quem.equals("dama")) quer("luto");
    }
    void venceu() {
        fiz = -9999;
        falei = -9999;
        // de um time fala um só
        if (!Time.equipe() || quem.equals("fim") || Time.aliados(eu).stream().noneMatch(a -> a instanceof Lutador l && a.isAlive() && l.getId() < eu.getId())) insiste("venceu");
        quer(switch (quem) { case "fim" -> "costas"; case "mestre" -> "notas"; default -> ANTES.get(quem); });
    }

    // ---------- falar ----------

    private void insiste(String momento) {
        if (!fala(momento)) {
            querFala = momento;
            falaVence = b.agora() + ESPERA;
        }
    }
    /** false = agora não dá. */
    private boolean fala(String momento) {
        Integer n = FRASES.get(quem + "." + momento);
        if (n == null) return true;
        if (!ligada() || !eu.isAlive() || b.agora() - falei < MINHA || hora() < livre || Ocultos.esta(eu)) return false;
        int i = b.sorte.nextInt(n);
        for (int k = 0; k < n; k++) {
            String c = quem + "." + momento + "." + (1 + (i + k) % n);
            // a mesma frase duas vezes na mesma luta perde a graça
            if (!ditas.contains(c) && diz(c)) {
                ditas.add(c);
                return true;
            }
        }
        return true;
    }
    private boolean diz(String chave) {
        String outro = RESPONDE.get(chave);
        Lutador l = null;
        if (outro != null) {
            // a pergunta sem ninguém pra responder fica estranha
            for (Lutador q : Time.lutadores(b.mundo())) if (q.isAlive() && q.personagem().equals(outro) && q.distanceTo(eu) < 45) l = q;
            if (l == null) return false;
        }
        manda(chave);
        if (l != null) {
            Voz v = l.cabeca().voz;
            v.resposta = chave + ".resposta";
            v.respondeEm = l.tickCount + RESPOSTA;
            livre = hora() + RESPOSTA + NOSSA;
        }
        return true;
    }
    private void manda(String chave) {
        falei = b.agora();
        livre = hora() + NOSSA;
        querFala = null;
        falas++;
        PacketDistributor.sendToPlayersTrackingEntity(eu, new Recados.Frase(eu.getId(), chave));
    }
    private void responde() {
        if (resposta == null || b.agora() < respondeEm) return;
        if (ligada() && eu.isAlive() && !Ocultos.esta(eu)) manda(resposta);
        resposta = null;
    }

    // ---------- o gesto ----------

    private void quer(String g) {
        querGesto = g;
        gestoVence = b.agora() + ESPERA_GESTO;
    }
    private boolean seguro(double r) {
        for (LivingEntity e : b.inimigos) if (e.isAlive() && e.distanceTo(eu) < r && !Stun.real(e)) return false;
        return true;
    }
    private void faz(String g) {
        gesto = g;
        gestoDe = fiz = b.agora();
        gestoAte = gestoDe + DURA.get(g);
        querGesto = null;
        gestos++;
        Fx.animation(eu, "gesto." + g);
    }
    /** Acabou a graça: apanhou, ou tem que se mexer. */
    void corta() {
        if (gesto == null) return;
        gesto = null;
        Fx.animation(eu, "");
    }
    /** Em todo tick em que ele manda no corpo. true = está no meio do gesto, e só isso. */
    boolean tick(boolean perigo) {
        if (!ligada()) {
            corta();
            querGesto = querFala = null;
            return false;
        }
        encontro();
        if (b.alvo != null && !pouca && Time.vida(eu) < .3) {
            pouca = true;
            insiste("pouca");
        }
        if (Time.vida(eu) > .6) pouca = false;
        // o Fim parou: quem comanda chama
        if (quem.equals("vanguarda") && Time.equipe() && b.alvo != null && "fim".equals(Personagens.qual(b.alvo)) && Stun.real(b.alvo) && b.agora() - falei > MINHA * 2) {
            fala("aberto");
            if (b.longe > seguro() && b.longe < 20) quer("avante");
        }
        responde();
        if (querFala != null) {
            if (b.agora() > falaVence) querFala = null;
            else fala(querFala);
        }
        if (gesto != null) {
            if (b.agora() >= gestoAte) gesto = null;
            else if (perigo || !seguro(colado())) corta();
            else {
                para();
                return true;
            }
            return false;
        }
        if (querGesto == null) return false;
        if (b.agora() > gestoVence) querGesto = null;
        else if (!perigo && eu.onGround() && eu.hurtTime == 0 && b.agora() - fiz > GESTO && seguro(seguro()) && !Ocultos.esta(eu) && com.starkinhon.poderes.teatro.jogo.Atos.vivos().stream().noneMatch(a -> a.dono == eu && a.mandaNoCorpo())) {
            faz(querGesto);
            para();
            return true;
        }
        return false;
    }
    /** O corpo fica, o olhar segue o alvo. O passo do Fim quando encara é de verdade. */
    private void para() {
        int t = b.agora() - gestoDe;
        if (b.agora() >= gestoAte) gesto = null;
        Vec3 v = eu.getDeltaMovement(), f = gesto != null && gesto.equals("encara") && t >= 1 && t <= 8 ? Combat.flatLook(eu).scale(.09) : Vec3.ZERO;
        eu.setDeltaMovement(f.lengthSqr() > 0 ? f.x : v.x * .4, v.y, f.lengthSqr() > 0 ? f.z : v.z * .4);
        if (b.alvo != null) b.encara(Combat.center(b.alvo), 12);
    }
}
