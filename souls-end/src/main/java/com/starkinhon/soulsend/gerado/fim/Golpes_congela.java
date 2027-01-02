// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.fim;

import com.starkinhon.poderes.teatro.*;

@SuppressWarnings({"unused", "RedundantCast", "unchecked"})
public final class Golpes_congela {
    Palco m_palco;
    Golpes_fim m_golpes_fim;
    Golpes_glsl m_golpes_glsl;
    Comum m_comum;
    Fx m_fx;
    Golpes_poeira m_golpes_poeira;
    Mundo m_mundo;
    Poses m_poses;
    Golpes_pretos m_golpes_pretos;
    private static final Ps p1 = new Ps("su");
    private static final Ps p2 = new Ps("cl");
    private static final Ps p3 = new Ps("mx");
    private static final Ps p4 = new Ps("eo");
    private static final Ps p5 = new Ps("lento");
    private static final Ps p6 = new Ps("BASE");
    private static final Ps p7 = new Ps("BASE");
    private static final Ps p8 = new Ps("l");
    private static final Ps p9 = new Ps("f");
    private static final Ps p10 = new Ps("P");
    private static final Ps p11 = new Ps("P");
    private static final Ps p12 = new Ps("getCenter");
    private static final Ps p13 = new Ps("f");
    private static final Ps p14 = new Ps("uHolo");
    private static final Ps p15 = new Ps("uCorta");
    private static final Ps p16 = new Ps("uHc");
    private static final Ps p17 = new Ps("uHd");
    private static final Ps p18 = new Ps("P");
    private static final Ps p19 = new Ps("l");
    private static final Ps p20 = new Ps("f");
    private static final Ps p21 = new Ps("value");
    private static final Ps p22 = new Ps("l");
    private static final Ps p23 = new Ps("visible");
    private static final Ps p24 = new Ps("Gelo");
    private static final Ps p25 = new Ps("push");
    private static final Ps p26 = new Ps("comum");
    private static final Ps p27 = new Ps("glsl");
    private static final Ps p28 = new Ps("U");
    private static final Ps p29 = new Ps("M");
    private static final Ps p30 = new Ps("m");
    private static final Ps p31 = new Ps("uRim");
    private static final Ps p32 = new Ps("value");
    private static final Ps p33 = new Ps("m");
    private static final Ps p34 = new Ps("uMap");
    private static final Ps p35 = new Ps("value");
    private static final Ps p36 = new Ps("velha");
    private static final Ps p37 = new Ps("congela");
    private static final Ps p38 = new Ps("add");
    private static final Ps p39 = new Ps("D");
    private static final Ps p40 = new Ps("gr");
    private static final Ps p41 = new Ps("gr");
    private static final Ps p42 = new Ps("clone");
    private static final Ps p43 = new Ps("clone");
    private static final Ps p44 = new Ps("clone");
    private static final Ps p45 = new Ps("velha");
    private static final Ps p46 = new Ps("congela");
    private static final Ps p47 = new Ps("clone");
    private static final Ps p48 = new Ps("a");
    private static final Ps p49 = new Ps("b");
    private static final Ps p50 = new Ps("px");
    private static final Ps p51 = new Ps("arco");
    private static final Ps p52 = new Ps("U");
    private static final Ps p53 = new Ps("D");
    private static final Ps p54 = new Ps("ver");
    private static final Ps p55 = new Ps("velha");
    private static final Ps p56 = new Ps("congela");
    private static final Ps p57 = new Ps("clone");
    private static final Ps p58 = new Ps("uHolo");
    private static final Ps p59 = new Ps("value");
    private static final Ps p60 = new Ps("uHc");
    private static final Ps p61 = new Ps("value");
    private static final Ps p62 = new Ps("uHd");
    private static final Ps p63 = new Ps("value");
    private static final Ps p64 = new Ps("em");
    private static final Ps p65 = new Ps("em");
    private static final Ps p66 = new Ps("mist");
    private static final Ps p67 = new Ps("mist");
    private static final Ps p68 = new Ps("em");
    private static final Ps p69 = new Ps("m");
    private static final Ps p70 = new Ps("em");
    private static final Ps p71 = new Ps("em");
    private static final Ps p72 = new Ps("em");
    private static final Ps p73 = new Ps("uRaiN");
    private static final Ps p74 = new Ps("value");
    private static final Ps p75 = new Ps("uRai");
    private static final Ps p76 = new Ps("value");
    private static final Ps p77 = new Ps("uRaiA");
    private static final Ps p78 = new Ps("value");
    private static final Ps p79 = new Ps("uDark");
    private static final Ps p80 = new Ps("value");
    private static final Ps p81 = new Ps("uBola");
    private static final Ps p82 = new Ps("value");
    private static final Ps p83 = new Ps("uBr");
    private static final Ps p84 = new Ps("value");
    private static final Ps p85 = new Ps("uAlc");
    private static final Ps p86 = new Ps("value");
    private static final Ps p87 = new Ps("uLuz");
    private static final Ps p88 = new Ps("value");
    private static final Ps p89 = new Ps("uBola2");
    private static final Ps p90 = new Ps("value");
    private static final Ps p91 = new Ps("uAlc2");
    private static final Ps p92 = new Ps("value");
    private static final Ps p93 = new Ps("uLuz2");
    private static final Ps p94 = new Ps("value");
    private static final Ps p95 = new Ps("ver");
    private static final Ps p96 = new Ps("corpo");
    private static final Ps p97 = new Ps("P");
    private static final Ps p98 = new Ps("scale");
    private static final Ps p99 = new Ps("set");
    private static final Ps p100 = new Ps("position");
    private static final Ps p101 = new Ps("set");
    private static final Ps p102 = new Ps("quaternion");
    private static final Ps p103 = new Ps("setFromEuler");
    private static final Ps p104 = new Ps("x");
    private static final Ps p105 = new Ps("y");
    private static final Ps p106 = new Ps("z");
    private static final Ps p107 = new Ps("m");
    private static final Ps p108 = new Ps("needsUpdate");
    private static final Ps p109 = new Ps("x");
    private static final Ps p110 = new Ps("y");
    private static final Ps p111 = new Ps("z");
    private static final Ps p112 = new Ps("gy");
    private static final Ps p113 = new Ps("yaw");
    private static final Ps p114 = new Ps("fase");
    private static final Ps p115 = new Ps("frente");
    private static final Ps p116 = new Ps("x");
    private static final Ps p117 = new Ps("y");
    private static final Ps p118 = new Ps("z");
    private static final Ps p119 = new Ps("x");
    private static final Ps p120 = new Ps("y");
    private static final Ps p121 = new Ps("z");
    private static final Ps p122 = new Ps("add");
    private static final Forma F0 = Forma.de("value");
    private static final Forma F1 = Forma.de("uCx", "uGr", "uF", "uHolo", "uCorta", "uHc", "uHd");
    private static final Forma F2 = Forma.de("copia", "holo", "Pelicula", "lug", "alvo", "mist", "POUSO", "T0");
    private static final Forma F3 = Forma.de("lados", "t0", "t1", "volta");
    private static final Forma F4 = Forma.de("skin", "path");
    private static final Forma F5 = Forma.de("novo");
    private static final Forma F6 = Forma.de("ordem", "gross", "glow", "halo");
    private static final Forma F7 = Forma.de("c", "d", "R", "t0", "t1", "cada", "px", "solo");
    private static final Forma F8 = Forma.de("p", "v", "g", "t", "dura", "cai");
    private static final Forma F9 = Forma.de("p", "r", "t", "dura", "f");
    private static final Forma F10 = Forma.de("O", "B", "O1", "D", "po", "pp", "tp", "INI", "T0", "T1", "FIM");
    private static final Forma F11 = Forma.de("c", "d", "r", "ab", "gi", "z", "f", "pu", "mo", "perto");
    private static final Forma F12 = Forma.de("uHolo", "uCorta", "uHc", "uHd");
    private static final Forma F13 = Forma.de("olho", "alvo", "D", "lado", "alto", "solto", "fov");
    private static final Forma F14 = Forma.de("alvo");
    private static final Forma F15 = Forma.de("olho", "livre", "olha", "D", "lado", "alto", "solto", "fov");
    Jo F_2505;
    Jo Z_2506;
    double TAU_2507 = Double.NaN;
    Jo st_2508;
    Jo BA_2509;
    double REAL_2510 = Double.NaN;
    double INI_2511 = Double.NaN;
    double JU_2512 = Double.NaN;
    double T0_2513 = Double.NaN;
    double T1_2514 = Double.NaN;
    double FIM_2515 = Double.NaN;
    V3 E_2516;
    String HOLO_2517;
    String PEL_V_2521;
    String PEL_F_2522;
    Classe Pelicula_2523;
    double VC_2536 = Double.NaN;
    double ZI_2537 = Double.NaN;
    double PU_2538 = Double.NaN;
    double CAI_2539 = Double.NaN;
    V3 PARADO_2542;
    Jo ARMA_2557;
    Jo SOCO_2558;
    Jo POUSO_2559;
    Arr PARTES_2560;
    E eu_2561;
    Object pal_2577;
    Object rai_2578;
    Object rai1_2579;
    Object cen_2580;
    Object cla_2581;
    Jo fer_2582;
    Jo pel_2583;
    Jo u_2584;
    Jo B2_2585;
    V3 mao_2586;
    V3 O_2587;
    Object po_2588;

    void liga(Tudo t) {
        m_palco = t.palco;
        m_golpes_fim = t.golpes_fim;
        m_golpes_glsl = t.golpes_glsl;
        m_comum = t.comum;
        m_fx = t.fx;
        m_golpes_poeira = t.golpes_poeira;
        m_mundo = t.mundo;
        m_poses = t.poses;
        m_golpes_pretos = t.golpes_pretos;
    }
    void inicia() {
        inicio0();
        inicio1();
        inicio2();
        inicio3();
    }

    private static final class Q7339 {
        Object eu_;
        Object P_2590;
        Jo U_2591;
        Jo M_2592;
        Fn r_2593;
        Fn rr_2594;
        V3 D_2597;
        Arr LR_2598;
        Arr K_2600;
        V3 B_2607;
        V3 O1_2608;
        double tp_2609;
        Fn no1_2610;
    }

    private static final class Q7350 {
        Object eu_;
        Object t_2627;
        Object e_2628;
        Object P_2629;
        Jo U_2630;
        V3 D_2631;
        double q_2632;
        double f_2633;
        double ca_2634;
        boolean ol_2635;
        Object p_2636;
        V3 c_2637;
        double x_2638;
        double s_2639;
        Jo a_2640;
        V3 m_2642;
        double g_2643;
        Arr gi_2644;
        double al_2645;
        double pe_2646;
    }

    V3 v_7325(double x_2502, double y_2503, double z_2504) {
return new V3(x_2502, y_2503, z_2504);
    }

    boolean copia_7332(Object b_2563, Object de_2564, Object onde_2565) {
if (((Tc.par(Js.s(de_2564) + ("_ok"), 0.)) < 0.5)) {
return false;
}
p96.p(b_2563, null);
this.PARTES_2560.forEach(((Fn) (eu7967, a7967) -> {
final Object k_2566 = Js.arg(a7967, 0);
final Object i_2567 = Js.arg(a7967, 1);
final Object o_2568 = Js.get(p97.g(b_2563), k_2566);
final Tudo.Ld_O n_2569 = (c_2570) -> {
return Tc.par(Js.soma(Js.soma(de_2564, i_2567), c_2570), 0.);
};
p99.c(p98.g(o_2568), (Object) (1.), (Object) (1.), (Object) (1.));
p101.c(p100.g(o_2568), (Object) (n_2569.c("x")), (Object) (n_2569.c("y")), (Object) (n_2569.c("z")));
p103.c(p102.g(o_2568), this.eu_2561.set(n_2569.c("a"), n_2569.c("b"), n_2569.c("c"), "ZYX"));
return null;
}));
this.m_palco.poe_7146((Jo) (b_2563), Js.n(p104.g(onde_2565)), Js.n(p105.g(onde_2565)), Js.n(p106.g(onde_2565)), Tc.par(Js.s(de_2564) + ("_giro"), 0.));
return true;
    }

    Jo holo_7333(Jo b_2519) {
final Mat m_2520 = (Mat) (p107.g(b_2519));
m_2520.fragmentShader = (String) (Js.texto((String) (Js.texto(m_2520.fragmentShader, "replace", new Object[]{"uniform float uVida", "uniform float uHolo,uCorta; uniform vec3 uHc,uHd; uniform float uVida"})), "replace", new Object[]{"o=vec4(neblina(", this.HOLO_2517}));
Js.nada((Jo) Js.assign(m_2520.uniforms, new Jo(F12, new Jo(F0, (Object) (0.)), new Jo(F0, (Object) (1000.)), new Jo(F0, this.v_7325(0., 0., 0.)), new Jo(F0, this.v_7325(0., 0., 1.)))));
Js.nada((Mat) Js.assign(m_2520, this.m_palco.ALFA_966));
m_2520.depthWrite = true;
Js.b(p108.p(m_2520, (Object) (true)));
return m_2520.uniforms;
    }

    Object lug_7334(double q_2544) {
if ((Js.b(this.REAL_2510))) {
return this.PARADO_2542.clone();
}
final double zs_2545 = this.ZI_2537 - (this.VC_2536 * (Math.min(q_2544, this.PU_2538 + this.CAI_2539)));
final double k_2546 = Math.max(0., (q_2544 - this.PU_2538) - this.CAI_2539);
final double z_2547 = zs_2545 - (1.5 * ((1. - (Js.exp((-k_2546) * 5.)))));
final double j_2548 = q_2544 - this.PU_2538;
return this.v_7325(0.35, ((j_2548 > 0.) && (j_2548 < this.CAI_2539)) ? ((7.1 * j_2548) - (((7.1 / this.CAI_2539) * j_2548) * j_2548)) : 0., z_2547);
    }

    Object alvo_7335(Jo b_2572, double q_2573) {
if ((Js.b(this.REAL_2510))) {
if (!((this.copia_7332(b_2572, "c", this.PARADO_2542)))) {
this.m_palco.pose_7147(b_2572, this.m_palco.um_7148(this.m_comum.PARADO_282));
this.m_palco.poe_7146(b_2572, this.PARADO_2542.x, this.PARADO_2542.y, this.PARADO_2542.z, Math.PI);
}
return this.PARADO_2542.clone();
}
final Object p_2574 = this.lug_7334(q_2573);
final double j_2575 = q_2573 - this.PU_2538;
Jo s_2576 = this.m_palco.corre_7149(q_2573, 1.);
if ((j_2575 > (-0.05))) {
s_2576 = this.mist_7336(s_2576, this.ARMA_2557, this.m_mundo.su_7070((j_2575 + 0.05) / 0.2));
s_2576 = this.mist_7336(s_2576, this.SOCO_2558, this.m_mundo.su_7070((j_2575 - 0.44) / 0.26));
s_2576 = this.mist_7336(s_2576, this.POUSO_2559, this.m_mundo.su_7070((((j_2575 - this.CAI_2539) + 0.08)) / 0.1));
s_2576 = this.mist_7336(s_2576, this.m_comum.PARADO_282, this.m_mundo.su_7070((((j_2575 - this.CAI_2539) - 0.55)) / 0.6));
}
this.m_palco.pose_7147(b_2572, this.m_palco.um_7148(s_2576));
this.m_palco.poe_7146(b_2572, p109.d(p_2574), p110.d(p_2574), p111.d(p_2574), Math.PI);
return p_2574;
    }

    Jo mist_7336(Jo a_2550, Jo b_2551, double u_2552) {
double dt0;
final Jo o_2553 = new Jo().copiaDe(a_2550);
for (String s8968 : Js.nomes(b_2551)) {
final String k_2554 = s8968;
Js.put(o_2553, k_2554, ((Js.get(b_2551, k_2554)) instanceof Arr) ? (((Arr) (Js.get(b_2551, k_2554))).map(((Fn) (eu7970, a7970) -> {
final Object x_2555 = Js.arg(a7970, 0);
final Object i_2556 = Js.arg(a7970, 1);
return (Object) (this.m_palco.mx_7139(Js.n(Js.get((Arr) (Js.get(a_2550, k_2554)), i_2556)), Js.n(x_2555), u_2552));
}))) : ((Object) (this.m_palco.mx_7139(!Double.isNaN((dt0 = Js.n(Js.get(a_2550, k_2554)))) ? dt0 : 0., Js.n(Js.get(b_2551, k_2554)), u_2552))));
}
return o_2553;
    }

    Object path_7337(Object t_2589) {
return this.lug_7334(this.rel_7351(Js.n(t_2589)));
    }

    Arr depois_7338() {
return new Arr();
    }

    Object estado_7344(double t_2613, Jo e_2614) {
p112.pd(e_2614, 0.);
p113.pd(e_2614, 0.);
p114.pd(e_2614, 0.);
p115.pd(e_2614, 0.);
return null;
    }

    Jo camera_7345(double t_2615, Jo e_2616, double k_2617) {
final double a_2618 = (this.m_palco.lento_7140((t_2615 - this.INI_2511) / 0.9)) * ((1. - (this.m_palco.lento_7140((t_2615 - this.T1_2514) / 0.9))));
final double c_2619 = (this.m_palco.lento_7140((t_2615 - this.T0_2513) / 0.7)) * ((1. - (this.m_palco.lento_7140((((t_2615 - this.T1_2514) + 0.2)) / 0.9))));
final Object p_2620 = this.lug_7334(this.rel_7351(t_2615));
return new Jo(F13, this.v_7325(0., 1.62, 0.), this.v_7325(Js.n((Js.b(this.REAL_2510)) ? (p116.g(p_2620)) : ((Object) (0.35))), 1.3 + ((0.8 * (p117.d(p_2620))) * 0.8), Math.max(6.5, p118.d(p_2620))), (Object) (4.2 + (k_2617 * ((((-0.5) * a_2618) - (0.5 * c_2619))))), (Object) (1.7 + ((k_2617 * 0.15) * a_2618)), (Object) (0.35), (Object) (1.), (Object) (70. + (k_2617 * (((((-5.) * a_2618) - (6. * c_2619)) + (7. * (((t_2615 > this.T0_2513) ? (Js.exp((-(t_2615 - this.T0_2513)) * 9.)) : 0.))))))));
    }

    Jo olhos_7346(Object t_2621) {
final Object p_2622 = this.lug_7334(this.rel_7351(Js.n(t_2621)));
return new Jo(F14, this.v_7325(Js.n(p119.g(p_2622)), 1.2 + ((Js.n(p120.g(p_2622))) * 0.8), Math.max(Js.n(p121.g(p_2622)), 6.)));
    }

    Jo contra_7347(double t_2623) {
final Object p_2624 = this.lug_7334(this.rel_7351(t_2623));
return new Jo(F15, p_2624, (Object) (1.), this.v_7325(0., 1.6, 0.), (Object) (3.6), (Object) (1.3), (Object) (0.3), (Object) (1.), (Object) (68.));
    }

    Object foco_7348(Object t_2625) {
return p122.c(this.lug_7334(this.rel_7351(Js.n(t_2625))), this.v_7325(0., 1., 0.));
    }

    double tremor_7349(double t_2626) {
return (t_2626 > this.T0_2513) ? (0.05 * (Js.exp((-(t_2626 - this.T0_2513)) * 12.))) : (0.005 * (this.m_mundo.su_7070((t_2626 - this.INI_2511) / 0.5)));
    }

    double rel_7351(double t_2541) {
return (t_2541 < this.T0_2513) ? t_2541 : ((t_2541 < this.T1_2514) ? this.T0_2513 : ((this.T0_2513 + t_2541) - this.T1_2514));
    }

    double M0_7352(double x_2648, double z_2649) {
return this.m_mundo.chao_7072(Math.floor(x_2648), z_2649);
    }

    private Object monta_7339_1(final Q7339 q7339) {

q7339.U_2591 = (Jo) (p28.g(q7339.P_2590));
q7339.M_2592 = (Jo) (p29.g(q7339.P_2590));
q7339.r_2593 = this.m_mundo.semente_7068((Object) (733.));
q7339.rr_2594 = ((Fn) (eu7340, a7340) -> {
final Object a_2595 = Js.arg(a7340, 0);
final Object b_2596 = Js.arg(a7340, 1);
return Js.soma(a_2595, (Object) ((((Js.n(b_2596)) - (Js.n(a_2595)))) * (Js.n(Js.ch(q7339.r_2593)))));
});
this.m_golpes_fim.lugar_7249(q7339.U_2591);
p32.pd((Jo) (p31.g(((Mat) (p30.g(this.m_palco.dono_817))).uniforms)), 0.12);
this.u_2584 = this.holo_7333(this.m_palco.inim_818);
this.pel_2583 = Js.novo(this.Pelicula_2523, this.m_palco.inim_818, this.u_2584);
this.B2_2585 = this.m_palco.gente_7157(p35.g((Jo) (p34.g(((Mat) (p33.g(this.m_palco.inim_818))).uniforms))), 4., (Object) null);
if ((Js.b(p36.g(this.m_palco.estado_797)))) {
this.m_palco.clipe_7145(this.m_palco.dono_817, "db.mao_alto", (Object) (40.), (Object) null);
} else {
this.m_palco.pose_7147(this.m_palco.dono_817, (Jo) (p37.c(this.m_poses.PosesFim_608, (Object) (26.))));
}
this.m_palco.poe_7146(this.m_palco.dono_817, 0., 0., 0., 0.);
this.mao_2586 = this.m_palco.naMao_7151(this.m_palco.dono_817, "armR", (Object) (0.), (Object) (-11.), (Object) (0.));
this.O_2587 = (this.mao_2586.clone()).add(this.v_7325(0., 0.1, 0.22));
q7339.D_2597 = (((V3) (p38.c(this.lug_7334(this.T0_2513), this.v_7325(0., 1., 0.)))).sub(this.O_2587)).normalize();
Js.nada((V3) (p39.p(q7339.eu_, q7339.D_2597)));
this.pal_2577 = Js.novo(this.m_golpes_fim.Runa_1277, q7339.P_2590, (Object) (5.), new Jo(F6, (Object) (10.), (Object) (0.008), (Object) (1.), (Object) (1.)));
q7339.LR_2598 = this.m_golpes_fim.coroa_7245(q7339.r_2593, new Jo(F7, this.O_2587, q7339.D_2597, (Object) (0.4), (Object) (this.JU_2512), (Object) (this.T0_2513 + 0.1), (Object) (0.045), (Object) (0.0062), (Object) (0.)));
q7339.LR_2598.forEach(((Fn) (eu7341, a7341) -> {
double dt0;
final Object l_2599 = Js.arg(a7341, 0);
p41.pd(l_2599, ((!Double.isNaN((dt0 = p40.d(l_2599))) ? dt0 : 1.)) * 1.35);
return null;
}));
this.rai_2578 = Js.novo(this.m_golpes_fim.Raios_1327, q7339.P_2590, q7339.LR_2598);
q7339.K_2600 = new Arr();
this.po_2588 = this.lug_7334(this.T0_2513);
{
double i_2601 = 0.;
for (; (i_2601 < 70.); i_2601 = i_2601 + 1.) {
final double a_2602 = (Js.n(Js.ch(q7339.r_2593))) * this.TAU_2507;
final double R0_2603 = Js.n(Js.ch(q7339.rr_2594, (Object) (0.45), (Object) (1.1)));
final V3 p_2604 = (this.O_2587.clone()).add(this.v_7325((Js.cos(a_2602)) * R0_2603, (Js.sin(a_2602)) * R0_2603, Js.n(Js.ch(q7339.rr_2594, (Object) (-0.2), (Object) (0.7)))));
q7339.K_2600.push(new Jo(F8, p_2604, (((this.O_2587.clone()).sub(p_2604)).multiplyScalar(2.5)).add(this.v_7325(-(Js.sin(a_2602)), Js.cos(a_2602), 0.)), (Object) (Js.n(Js.ch(q7339.rr_2594, (Object) (0.006), (Object) (0.015)))), (Object) ((this.INI_2511 + 0.1) + (1.1 * (Js.n(Js.ch(q7339.r_2593))))), (Object) (0.4), (Object) (0.)));
}
}
return Js.SEGUE;
    }

    private Object monta_7339_2(final Q7339 q7339) {

{
double i_2605 = 0.;
for (; (i_2605 < 60.); i_2605 = i_2605 + 1.) {
q7339.K_2600.push(new Jo(F8, ((V3) (p42.c(this.po_2588))).add(this.v_7325(Js.n(Js.ch(q7339.rr_2594, (Object) (-0.35), (Object) (0.35))), Js.n(Js.ch(q7339.rr_2594, (Object) (0.1), (Object) (1.8))), Js.n(Js.ch(q7339.rr_2594, (Object) (-0.2), (Object) (0.2))))), (this.m_golpes_fim.cone_7247(q7339.r_2593, q7339.D_2597, 1.1)).multiplyScalar(Js.n(Js.ch(q7339.rr_2594, (Object) (2.), (Object) (9.)))), (Object) (Js.n(Js.ch(q7339.rr_2594, (Object) (0.01), (Object) (0.03)))), (Object) (this.T0_2513 + (0.02 * (Js.n(Js.ch(q7339.r_2593))))), (Object) (Js.n(Js.ch(q7339.rr_2594, (Object) (0.25), (Object) (0.6)))), (Object) (2.)));
}
}
{
double i_2606 = 0.;
for (; (i_2606 < 90.); i_2606 = i_2606 + 1.) {
q7339.K_2600.push(new Jo(F8, ((V3) (p43.c(this.po_2588))).add(this.v_7325(Js.n(Js.ch(q7339.rr_2594, (Object) (-0.4), (Object) (0.4))), Js.n(Js.ch(q7339.rr_2594, (Object) (0.), (Object) (1.9))), Js.n(Js.ch(q7339.rr_2594, (Object) (-0.3), (Object) (0.3))))), this.v_7325(Js.n(Js.ch(q7339.rr_2594, (Object) (-3.), (Object) (3.))), Js.n(Js.ch(q7339.rr_2594, (Object) (-1.), (Object) (4.))), Js.n(Js.ch(q7339.rr_2594, (Object) (-3.), (Object) (3.)))), (Object) (Js.n(Js.ch(q7339.rr_2594, (Object) (0.01), (Object) (0.03)))), (Object) (this.T1_2514 + (0.12 * (Js.n(Js.ch(q7339.r_2593))))), (Object) (Js.n(Js.ch(q7339.rr_2594, (Object) (0.3), (Object) (0.8)))), (Object) (5.)));
}
}
this.cen_2580 = Js.novo(this.m_golpes_fim.Centelhas_1481, q7339.P_2590, q7339.K_2600);
this.cla_2581 = Js.novo(this.m_golpes_fim.Claroes_1488, q7339.P_2590, new Arr(new Jo(F9, this.O_2587, (Object) (0.7), (Object) (this.T0_2513 - 0.01), (Object) (0.16), (Object) (0.9)), new Jo(F9, ((V3) (p44.c(this.po_2588))).add(this.v_7325(0., 1., 0.)), (Object) (1.9), (Object) (this.T0_2513), (Object) (0.2), (Object) (0.8))));
q7339.B_2607 = this.m_palco.naMao_7151(this.m_palco.dono_817, "armR", (Object) (0.), (Object) (-3.), (Object) (0.));
if ((Js.b(p45.g(this.m_palco.estado_797)))) {
this.m_palco.clipe_7145(this.m_palco.dono_817, "db.palma_dir", (Object) (20.), (Object) (1.));
} else {
this.m_palco.pose_7147(this.m_palco.dono_817, (Jo) (p46.c(this.m_poses.PosesFim_608, (Object) (30.))));
}
this.m_palco.poe_7146(this.m_palco.dono_817, 0., 0., 0., 0.);
q7339.O1_2608 = ((this.m_palco.naMao_7151(this.m_palco.dono_817, "armR", (Object) (0.), (Object) (-11.), (Object) (0.))).clone()).add(this.v_7325(-0.22, -0.06, 0.75));
q7339.tp_2609 = ((this.T1_2514 + this.PU_2538) + this.CAI_2539) - this.T0_2513;
q7339.no1_2610 = ((Fn) (eu7342, a7342) -> {
final Object p_2611 = Js.arg(a7342, 0);
return ((((V3) (p47.c(p_2611))).sub(this.O_2587)).multiplyScalar(0.6)).add(q7339.O1_2608);
});
this.rai1_2579 = Js.novo(this.m_golpes_fim.Raios_1327, q7339.P_2590, q7339.LR_2598.map(((Fn) (eu7343, a7343) -> {
final Object l_2612 = Js.arg(a7343, 0);
return (new Jo().copiaDe(l_2612).com("a", (V3) (Js.ch(q7339.no1_2610, (V3) (p48.g(l_2612))))).com("b", (V3) (Js.ch(q7339.no1_2610, (V3) (p49.g(l_2612))))).com("px", (Object) ((p50.d(l_2612)) * 0.7)).com("arco", (Object) ((p51.d(l_2612)) * 0.6)));
})), (Object) (2.6));
return Js.SEGUE;
    }

    private Object monta_7339_3(final Q7339 q7339) {

this.fer_2582 = this.m_golpes_pretos.mao_7266((Jo) (q7339.P_2590), new Jo(F10, this.O_2587, q7339.B_2607, q7339.O1_2608, q7339.D_2597, this.po_2588, this.lug_7334(this.PU_2538 + this.CAI_2539), (Object) (q7339.tp_2609), (Object) (this.INI_2511), (Object) (this.T0_2513), (Object) (this.T1_2514), (Object) (this.FIM_2515)));
return Js.SEGUE;
    }

    private Object quadro_7350_1(final Q7350 q7350) {

q7350.U_2630 = (Jo) (p52.g(q7350.P_2629));
q7350.D_2631 = (V3) (p53.g(q7350.eu_));
q7350.q_2632 = (Js.n(q7350.t_2627)) - this.T0_2513;
q7350.f_2633 = (q7350.q_2632 < 0.) ? 0. : ((this.m_palco.eo_7141(q7350.q_2632 / 0.2, (Object) (2.))) * ((1. - (this.m_mundo.su_7070((((Js.n(q7350.t_2627)) - this.T1_2514)) / 0.3)))));
q7350.ca_2634 = this.m_mundo.su_7070((((Js.n(q7350.t_2627)) - this.INI_2511)) / 0.45);
q7350.ol_2635 = Js.eq((String) (p54.g(this.st_2508)), "olhos");
if (!((Js.b(p55.g(this.m_palco.estado_797))))) {
this.m_palco.pose_7147(this.m_palco.dono_817, (Jo) (p56.c(this.m_poses.PosesFim_608, (Object) (((Js.n(q7350.t_2627)) < this.T0_2513) ? (Math.min((Js.n(q7350.t_2627)) * 20., 29.)) : (30. + ((((Js.n(q7350.t_2627)) - this.T0_2513)) * 20.))))));
} else {
this.m_palco.clipe_7145(this.m_palco.dono_817, ((q7350.q_2632 < 0.) && !(q7350.ol_2635)) ? ("db.mao_alto") : ("db.palma_dir"), (Object) ((q7350.q_2632 < 0.) ? (Math.min((((Js.n(q7350.t_2627)) - this.INI_2511)) * 44., q7350.ol_2635 ? 20. : 40.)) : 24.), (Object) ((q7350.q_2632 < 0.) ? (this.m_mundo.su_7070((((Js.n(q7350.t_2627)) - this.INI_2511)) / 0.25)) : (1. - (this.m_mundo.su_7070(((((Js.n(q7350.t_2627)) - this.T0_2513) - 0.9)) / 0.6)))));
}
this.m_palco.poe_7146(this.m_palco.dono_817, 0., 0., 0., 0.);
q7350.p_2636 = this.alvo_7335(this.m_palco.inim_818, this.rel_7351(Js.n(q7350.t_2627)));
q7350.c_2637 = ((V3) (p57.c(q7350.p_2636))).add(this.v_7325(0., 1., 0.));
p59.pd((Jo) (p58.g(this.u_2584)), q7350.f_2633);
Js.nada(((V3) (p61.g((Jo) (p60.g(this.u_2584))))).copy(q7350.c_2637));
Js.nada(((V3) (p63.g((Jo) (p62.g(this.u_2584))))).copy(q7350.D_2631));
p64.c(this.pel_2583, (Object) (q7350.f_2633 * ((0.92 + (0.08 * (Js.sin((Js.n(q7350.t_2627)) * 9.)))))));
{
q7350.x_2638 = (-11.) + (6.6 * (Math.min(Js.n(q7350.t_2627), 2.5)));
q7350.s_2639 = this.m_mundo.su_7070((((Js.n(q7350.t_2627)) - 2.5)) / 0.35);
q7350.a_2640 = this.m_palco.corre_7149(Js.n(q7350.t_2627), 1. - q7350.s_2639);
this.m_palco.pose_7147(this.B2_2585, this.m_palco.um_7148(q7350.a_2640));
this.m_palco.poe_7146(this.B2_2585, q7350.x_2638, this.M0_7352(q7350.x_2638, 17.), 17., this.m_palco.mx_7139(Math.PI / 2., Math.PI * 1.06, q7350.s_2639));
if ((q7350.s_2639 > 0.)) {
this.m_palco.olha_7150(this.B2_2585, q7350.c_2637, 0.8 * q7350.s_2639);
}
}
q7350.m_2642 = this.m_palco.naMao_7151(this.m_palco.dono_817, "armR", (Object) (0.), (Object) (-11.), (Object) (0.));
if (q7350.ol_2635) {
q7350.m_2642.add(this.v_7325(-0.22, -0.06, 0.75));
} else {
q7350.m_2642.add(this.v_7325(0., (q7350.q_2632 < 0.) ? 0.1 : 0.04, 0.22));
}
q7350.g_2643 = Math.min(Js.n(q7350.t_2627), this.T0_2513);
q7350.gi_2644 = new Arr((Object) (q7350.g_2643 * 0.9), (Object) ((-q7350.g_2643) * 1.3), (Object) (q7350.g_2643 * 1.9), (Object) ((-q7350.g_2643) * 0.7));
q7350.al_2645 = 0.05;
q7350.pe_2646 = q7350.ol_2635 ? 0.6 : 1.;
return Js.SEGUE;
    }

    private Object quadro_7350_2(final Q7350 q7350) {

p65.c(this.pal_2577, ((Js.n(q7350.t_2627)) < this.INI_2511) ? ((Jo) null) : (new Jo(F11, q7350.m_2642, q7350.D_2631, (Object) ((0.4 * q7350.pe_2646) * ((1. + (0.22 * (((q7350.q_2632 > 0.) ? (Js.exp((-q7350.q_2632) * 10.)) : 0.)))))), (Js.b(p66.d(this.st_2508))) ? ((new Arr((Object) (0.), (Object) (0.07), (Object) (0.14), (Object) (0.2))).map(((Fn) (eu7353, a7353) -> {
final Object x_2647 = Js.arg(a7353, 0);
return (Object) (this.m_mundo.su_7070((((((Js.n(q7350.t_2627)) - this.JU_2512) + 0.06) - (Js.n(x_2647)))) / 0.24));
}))) : (new Arr((Object) (this.m_mundo.su_7070((((Js.n(q7350.t_2627)) - this.INI_2511)) / 0.4)), (Object) (this.m_mundo.su_7070(((((Js.n(q7350.t_2627)) - this.INI_2511) - 0.15)) / 0.4)), (Object) (this.m_mundo.su_7070(((((Js.n(q7350.t_2627)) - this.INI_2511) - 0.3)) / 0.35)), (Object) (this.m_mundo.su_7070(((((Js.n(q7350.t_2627)) - this.INI_2511) - 0.42)) / 0.3)))), q7350.gi_2644, new Arr((Object) (0.), (Object) (q7350.al_2645), (Object) (q7350.al_2645 * 2.), (Object) (q7350.al_2645 * 3.)), (Object) ((1.25 + ((((Js.b(p67.d(this.st_2508))) && ((Js.n(q7350.t_2627)) > this.JU_2512)) ? (0.8 * (Js.exp((-(((Js.n(q7350.t_2627)) - this.JU_2512))) * 7.))) : 0.))) + (((q7350.q_2632 > 0.) ? (1.1 * (Js.exp((-q7350.q_2632) * 7.))) : (0.12 * (Js.sin((Js.n(q7350.t_2627)) * 11.)))))), (Object) ((q7350.q_2632 > 0.) ? (q7350.q_2632 / 0.2) : (((((Js.n(q7350.t_2627)) - this.INI_2511)) % 0.7) / 0.5)), (Object) ((this.m_mundo.su_7070((q7350.q_2632 - 0.12) / 0.75)) * 0.999), (Object) (q7350.ol_2635 ? 0. : 1.))));
p68.c((q7350.ol_2635 ? this.rai1_2579 : this.rai_2578), q7350.t_2627);
Js.nada(((Mesh) (p69.g((q7350.ol_2635 ? this.rai_2578 : this.rai1_2579)))).visible = false);
p70.c(this.cen_2580, q7350.t_2627);
p71.c(this.cla_2581, q7350.t_2627);
p72.c(this.fer_2582, q7350.t_2627, (Object) (q7350.ol_2635));
p74.pd((Jo) (p73.g(q7350.U_2630)), 1.);
Js.nada(((V4) (((Arr) (p76.g((Jo) (p75.g(q7350.U_2630))))).get(0.))).set(q7350.m_2642.x, q7350.m_2642.y, q7350.m_2642.z + 0.2, (0.24 * q7350.ca_2634) * (((q7350.q_2632 < 0.) ? 1. : (Js.exp((-q7350.q_2632) * 4.))))));
Js.n(((Arr) (p78.g((Jo) (p77.g(q7350.U_2630))))).put(0., (Object) (3.)));
p80.pd((Jo) (p79.g(q7350.U_2630)), 0.);
Js.nada((((V3) (p82.g((Jo) (p81.g(q7350.U_2630))))).copy(q7350.m_2642)).add(this.v_7325(0., 0., 0.3)));
p84.pd((Jo) (p83.g(q7350.U_2630)), 0.4);
p86.pd((Jo) (p85.g(q7350.U_2630)), 5.);
p88.pd((Jo) (p87.g(q7350.U_2630)), (0.05 * q7350.ca_2634) * (((q7350.q_2632 < 0.) ? 1. : (Js.exp((-q7350.q_2632) * 4.)))));
Js.nada((((V3) (p90.g((Jo) (p89.g(q7350.U_2630))))).copy(q7350.c_2637)).add(this.v_7325(0., -0.3, 0.)));
p92.pd((Jo) (p91.g(q7350.U_2630)), 4.5);
p94.pd((Jo) (p93.g(q7350.U_2630)), (q7350.f_2633 * ((0.13 + (0.015 * (Js.sin((Js.n(q7350.t_2627)) * 13.)))))) + (((q7350.q_2632 > 0.) ? (0.5 * (Js.exp((-q7350.q_2632) * 9.))) : 0.)));
if (((q7350.q_2632 > 0.) && (q7350.q_2632 < 0.28))) {
this.m_palco.f_7165(q7350.c_2637, 2.6, 0.45 * ((1. - (q7350.q_2632 / 0.28))), 2., (Object) ((this.m_palco.eo_7141(q7350.q_2632 / 0.28, (Object) (2.))) * 0.95), (Object) (0.2));
}
return Js.SEGUE;
    }

    private Object quadro_7350_3(final Q7350 q7350) {

if ((Js.eq((String) (p95.g(this.st_2508)), "contra"))) {
this.m_palco.f_7169(new Arr((Object) (0.04), (Object) (0.42), (Object) (0.12)), 0.55 * q7350.f_2633);
}
return Js.SEGUE;
    }

    private void inicio0() {
{
this.F_2505 = this.m_golpes_fim.Fim_1505;
this.Z_2506 = this.m_golpes_glsl.G_1194;
this.TAU_2507 = Math.PI * 2.;
this.st_2508 = this.m_palco.estado_797;
this.BA_2509 = this.m_comum.BASE_284;
}
{
this.REAL_2510 = Tc.par("real", 0.);
}
{
this.INI_2511 = 0.2;
this.JU_2512 = 0.78;
this.T0_2513 = Tc.par("t0", 1.5);
this.T1_2514 = this.T0_2513 + 5.;
this.FIM_2515 = this.T1_2514 + 2.3;
this.E_2516 = this.v_7325(0., 0., 1.);
}
{
this.HOLO_2517 = "if(uHolo>.003){ float co=uCorta+(h1(floor(vW*16.))-.5)*.12-vW.y; if(co<0.) discard; float cx=exp(-co*7.)*step(uCorta,900.); float s=dot(vW-uHc,uHd)*.5+.5, fr=uHolo*1.3-s, k=ss(0.,.10,fr), be=uHolo<.999?exp(-abs(fr-.04)*16.):0.; vec3 vi=normalize(uCam-vW); float fz=pow(clamp(1.-abs(dot(n,vi)),0.,1.),1.6), lu=dot(t.rgb,vec3(.30,.55,.15));\n float li=ss(.30,.62,abs(fract(vW.y*19.-uT*1.3)-.5)*2.), fx=exp(-abs(fract(vW.y*.42-uT*.30)-.5)*16.), pi=.97+.03*sin(uT*37.); float h=(.10+.80*lu*lu+.28*fz)*(.56+.44*li)*pi+.16*fx+.75*cx;\n vec3 g=mix(vec3(.006,.075,.030),vec3(.045,.62,.15),ss(.05,.50,h)); g=mix(g,vec3(.62,1.25,.58),ss(.55,1.15,h)); g+=vec3(.5,1.3,.5)*be*1.2; c=mix(c,g,k); float a=mix(1.,.46+.24*li+.28*fz+.12*fx+.5*cx,k); a=min(a,1.); o=vec4(mix(neblina(c,vW,1.),c,k)*a,a); return; }\n o=vec4(neblina(";
}
{
this.PEL_V_2521 = ((String) (p6.g(this.Z_2506))) + ("uniform vec3 uCx,uHc,uHd; uniform float uGr,uF; out vec3 vO,vW,vN; out float vS; void main(){ vec3 w0=(modelMatrix*vec4(position,1.)).xyz; float n=gn(w0*3.1+vec3(0.,-uT*2.6,uT*.8))*.7+gn(w0*7.-vec3(0.,uT*4.2,0.))*.5; vec3 p=position+normalize(position-uCx+1e-4)*max(uGr*(1.+(CAPA==1?1.15:.35)*n),0.); vec4 w=modelMatrix*vec4(p,1.); vO=position; vW=w.xyz; vS=dot(w0-uHc,uHd)*.5+.5; vN=normalize(mat3(modelMatrix)*normal); gl_Position=projectionMatrix*viewMatrix*w; }");
}
    }

    private void inicio1() {
{
this.PEL_F_2522 = ((String) (p7.g(this.Z_2506))) + ("uniform float uHolo,uF,uCorta; in vec3 vO,vW,vN; in float vS; out vec4 o; void main(){ if(vW.y>uCorta) discard; float k=ss(0.,.12,uHolo*1.3-vS)*uF; if(k<.01) discard; vec3 g=floor(vW*30.)/30.;\n#if CAPA==1\n float n=gn(g*vec3(3.4,2.,3.4)+vec3(0.,-uT*2.8,0.))*.9+gn(g*7.5+vec3(uT*.8,-uT*4.2,0.))*.5; float a=ss(-.28,.14,n+.22)*k; o=vec4(en(.36+.34*n)*a,a*.9);\n#else\n vec3 q=g*vec3(2.1,1.5,2.1); q+=.45*vec3(gn(q*.9+vec3(0.,-uT*.5,3.)),gn(q*.9+vec3(7.,-uT*.4,0.)),gn(q*.9+vec3(1.,-uT*.5,11.))); float n=gn(q+vec3(0.,-uT*.75,0.)), m=gn(q*2.3+vec3(4.,-uT*1.3,0.)); float veio=pow(max(1.-abs(n)*11.,0.),1.7)+.5*pow(max(1.-abs(m)*16.,0.),1.6); float fz=pow(clamp(1.-abs(dot(normalize(vN),normalize(uCam-vW))),0.,1.),1.8); // as dobras do filme andam pra cima, como óleo na água\n float a=clamp(.05+.55*veio+.28*fz,0.,1.)*k; o=vec4(en(.30+.44*veio)*a,a*.6);\n#endif\n }");
}
{
this.Pelicula_2523 = new Classe(null)
.faz(((Fn) (eu7326, a7326) -> {
final Object b_2524 = Js.arg(a7326, 0);
final Object u_2525 = Js.arg(a7326, 1);
Js.nada((Arr) (p8.p(eu7326, new Arr())));
Js.nada((Jo) (p9.p(eu7326, new Jo(F0, (Object) (0.)))));
for (String s8895 : Js.nomes((Jo) (p10.g(b_2524)))) {
final String k_2526 = s8895;
final Mesh m_2527 = (Mesh) ((((O3) (Js.get((Jo) (p11.g(b_2524)), k_2526))).children).get(0.));
m_2527.geometry.computeBoundingBox();
final V3 c_2528 = (V3) (p12.c(m_2527.geometry.boundingBox, this.v_7325(0., 0., 0.)));
{
final Arr l8896 = new Arr(new Arr((Object) (1.), (Object) (1.5), (Object) (Tc.FrontSide), (Object) (6.)), new Arr((Object) (0.), (Object) (0.55), (Object) (Tc.BackSide), (Object) (7.)));
for (int i8896 = 0; i8896 < l8896.n; i8896++) {
final Object d8897 = l8896.a[i8896];
final double capa_2529 = Js.n(Js.get(d8897, 0.));
final double gr_2530 = Js.n(Js.get(d8897, 1.));
final double lado_2531 = Js.n(Js.get(d8897, 2.));
final double ord_2532 = Js.n(Js.get(d8897, 3.));
final Mesh q_2533 = new Mesh(m_2527.geometry, this.m_fx.mat_7130(new Jo().com("vertexShader", ("#define CAPA " + Js.s(capa_2529) + "\n") + this.PEL_V_2521).com("fragmentShader", ("#define CAPA " + Js.s(capa_2529) + "\n") + this.PEL_F_2522).com("uniforms", new Jo(F1, new Jo(F0, c_2528), new Jo(F0, (Object) (gr_2530)), (Jo) (p13.g(eu7326)), (Jo) (p14.g(u_2525)), (Jo) (p15.g(u_2525)), (Jo) (p16.g(u_2525)), (Jo) (p17.g(u_2525)))).com("side", (Object) (lado_2531)).copiaDe(this.m_palco.ALFA_966)));
q_2533.frustumCulled = false;
q_2533.renderOrder = ord_2532;
q_2533.visible = false;
Js.nada(((O3) (Js.get((Jo) (p18.g(b_2524)), k_2526))).add(q_2533));
Js.nada(((Arr) (p19.g(eu7326))).push(q_2533));
}
}
}
return null;
}))
.m("em", ((Fn) (eu7330, a7330) -> {
final Object f_2534 = Js.arg(a7330, 0);
p21.p((Jo) (p20.g(eu7330)), f_2534);
Js.nada(((Arr) (p22.g(eu7330))).forEach(((Fn) (eu7331, a7331) -> {
final Object q_2535 = Js.arg(a7331, 0);
return (Object) (Js.b(p23.p(q_2535, (Object) ((Js.n(f_2534)) > 0.01))));
})));
return null;
}));
}
{
this.VC_2536 = 7.4;
this.ZI_2537 = 18.4;
this.PU_2538 = 1.02;
this.CAI_2539 = 0.86;
}
{
this.PARADO_2542 = this.v_7325(Tc.par("ax", 0.), Tc.par("ay", 0.), Tc.par("az", 220.));
}
{
this.ARMA_2557 = new Jo().copiaDe(this.BA_2509).com("hip", new Arr((Object) (0.), (Object) (12.2), (Object) (0.))).com("lean", (Object) (-4.)).com("cy", (Object) (34.)).com("ra", new Arr((Object) (34.), (Object) (58.))).com("la", new Arr((Object) (-14.), (Object) (8.))).com("hp", (Object) (-6.)).com("fr", new Arr((Object) (-2.3), (Object) (3.4), (Object) (-5.6))).com("fl", new Arr((Object) (2.3), (Object) (5.6), (Object) (4.6)));
this.SOCO_2558 = new Jo().copiaDe(this.BA_2509).com("hip", new Arr((Object) (0.), (Object) (12.), (Object) (0.))).com("lean", (Object) (20.)).com("cy", (Object) (-26.)).com("ra", new Arr((Object) (-6.), (Object) (2.))).com("la", new Arr((Object) (-62.), (Object) (-34.))).com("hp", (Object) (-14.)).com("fr", new Arr((Object) (-2.3), (Object) (4.6), (Object) (4.2))).com("fl", new Arr((Object) (2.3), (Object) (2.6), (Object) (-6.4)));
this.POUSO_2559 = new Jo().copiaDe(this.BA_2509).com("hip", new Arr((Object) (0.), (Object) (8.6), (Object) (0.))).com("lean", (Object) (30.)).com("cy", (Object) (-20.)).com("ra", new Arr((Object) (10.), (Object) (-52.))).com("la", new Arr((Object) (-50.), (Object) (-40.))).com("hp", (Object) (-6.)).com("fr", new Arr((Object) (-2.8), (Object) (0.), (Object) (4.4))).com("fl", new Arr((Object) (2.8), (Object) (0.), (Object) (-5.)));
}
    }

    private void inicio2() {
{
this.PARTES_2560 = new Arr("head", "body", "armR", "armL", "legR", "legL");
this.eu_2561 = new E();
}
{
Js.nada((Jo) (p24.p(this.F_2505, new Jo(F2, ((Fn) (e_, a_) -> (Object) (this.copia_7332(Js.arg(a_, 0),Js.arg(a_, 1),Js.arg(a_, 2)))), ((Fn) (e_, a_) -> this.holo_7333((Jo) (Js.arg(a_, 0)))), this.Pelicula_2523, ((Fn) (e_, a_) -> this.lug_7334(Js.n(Js.arg(a_, 0)))), ((Fn) (e_, a_) -> this.alvo_7335((Jo) (Js.arg(a_, 0)),Js.n(Js.arg(a_, 1)))), ((Fn) (e_, a_) -> this.mist_7336((Jo) (Js.arg(a_, 0)),(Jo) (Js.arg(a_, 1)),Js.n(Js.arg(a_, 2)))), this.POUSO_2559, (Object) (this.T0_2513)))));
}
    }

    private void inicio3() {
{
Js.n(p25.c(this.m_palco.Golpes_799, new Jo().copiaDe((Jo) (p26.g(this.F_2505))).com("id", "congela").com("junta", new Jo(F3, "R", (Object) (0.38), (Object) (this.JU_2512), (Object) (this.T0_2513 + 0.8))).com("nome", "Congelar o tick").com("tecla", "X, segura e solta").com("mapa", "fim").com("fog", new Arr((Object) (120.), (Object) (230.))).com("rival", new Jo(F4, "alvo", ((Fn) (e_, a_) -> this.path_7337(Js.arg(a_, 0))))).com("FIM", (Object) (this.FIM_2515)).com("ceuU", this.m_golpes_fim.ceuU_7248()).com("volU", this.m_golpes_poeira.u_7187()).com("vol", (String) (p27.g(this.m_golpes_poeira.PoeiraAnel_1174))).com("bloom", (Object) (0.34)).com("semCeu", (Object) (1.)).com("marcas", new Arr(new Arr((Object) (this.INI_2511), "Segura o X"), new Arr((Object) (this.T0_2513), "Solta: congela"), new Arr((Object) (this.T1_2514), "O tick volta"))).com("aquece", new Arr((Object) (1.), (Object) (this.T0_2513 + 0.06), (Object) (3.))).com("sons", new Arr((Js.b(this.REAL_2510)) ? (new Arr("x_segura", (Object) (this.INI_2511), (Object) (1.), (Object) (this.T0_2513))) : (new Arr("x_segura", (Object) (this.INI_2511), (Object) (1.), (Object) (this.T0_2513), (Object) (1.3))), new Arr("x_congela", (Object) (this.T0_2513 - 0.005), (Object) (1.)), new Arr("x_preso", (Object) (this.T0_2513 + 0.4), (Object) (1.), (Object) (this.T1_2514)), new Arr("x_volta", (Object) (this.T1_2514 - 0.1), (Object) (1.)))).com("nota", new Jo(F5, "Segurando o X, ele ergue o braço e a runa se escreve na mão. Quando solta, quem está na mira para no tick em que estava: no meio do pulo, com o soco armado. Só ele para, o outro continua correndo. O corpo vira holograma verde com uma película que escorre por cima e treme na beirada. Quando o tempo acaba, o tick volta do mesmo ponto e o golpe dele termina.")).com("depois", ((Fn) (e_, a_) -> this.depois_7338())).com("monta", ((Fn) (eu7339, a7339) -> {
final Q7339 q7339 = new Q7339();
q7339.eu_ = eu7339;
q7339.P_2590 = Js.arg(a7339, 0);
this.monta_7339_1(q7339);
this.monta_7339_2(q7339);
this.monta_7339_3(q7339);
return null;
})).com("estado", ((Fn) (e_, a_) -> this.estado_7344(Js.n(Js.arg(a_, 0)),(Jo) (Js.arg(a_, 1))))).com("camera", ((Fn) (e_, a_) -> this.camera_7345(Js.n(Js.arg(a_, 0)),(Jo) (Js.arg(a_, 1)),Js.n(Js.arg(a_, 2))))).com("olhos", ((Fn) (e_, a_) -> this.olhos_7346(Js.arg(a_, 0)))).com("contra", ((Fn) (e_, a_) -> this.contra_7347(Js.n(Js.arg(a_, 0))))).com("orbL", new Arr((Object) (2.3), (Object) (0.1), (Object) (5.2))).com("foco", ((Fn) (e_, a_) -> this.foco_7348(Js.arg(a_, 0)))).com("tremor", ((Fn) (e_, a_) -> (Object) (this.tremor_7349(Js.n(Js.arg(a_, 0)))))).com("quadro", ((Fn) (eu7350, a7350) -> {
final Q7350 q7350 = new Q7350();
q7350.eu_ = eu7350;
q7350.t_2627 = Js.arg(a7350, 0);
q7350.e_2628 = Js.arg(a7350, 1);
q7350.P_2629 = Js.arg(a7350, 2);
this.quadro_7350_1(q7350);
this.quadro_7350_2(q7350);
this.quadro_7350_3(q7350);
return null;
}))));
}
    }
}
