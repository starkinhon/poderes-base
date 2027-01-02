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
    Jo F_2501;
    Jo Z_2502;
    double TAU_2503 = Double.NaN;
    Jo st_2504;
    Jo BA_2505;
    double REAL_2506 = Double.NaN;
    double INI_2507 = Double.NaN;
    double JU_2508 = Double.NaN;
    double T0_2509 = Double.NaN;
    double T1_2510 = Double.NaN;
    double FIM_2511 = Double.NaN;
    V3 E_2512;
    String HOLO_2513;
    String PEL_V_2517;
    String PEL_F_2518;
    Classe Pelicula_2519;
    double VC_2532 = Double.NaN;
    double ZI_2533 = Double.NaN;
    double PU_2534 = Double.NaN;
    double CAI_2535 = Double.NaN;
    V3 PARADO_2538;
    Jo ARMA_2553;
    Jo SOCO_2554;
    Jo POUSO_2555;
    Arr PARTES_2556;
    E eu_2557;
    Object pal_2573;
    Object rai_2574;
    Object rai1_2575;
    Object cen_2576;
    Object cla_2577;
    Jo fer_2578;
    Jo pel_2579;
    Jo u_2580;
    Jo B2_2581;
    V3 mao_2582;
    V3 O_2583;
    Object po_2584;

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

    private static final class Q7322 {
        Object eu_;
        Object P_2586;
        Jo U_2587;
        Jo M_2588;
        Fn r_2589;
        Fn rr_2590;
        V3 D_2593;
        Arr LR_2594;
        Arr K_2596;
        V3 B_2603;
        V3 O1_2604;
        double tp_2605;
        Fn no1_2606;
    }

    private static final class Q7333 {
        Object eu_;
        Object t_2623;
        Object e_2624;
        Object P_2625;
        Jo U_2626;
        V3 D_2627;
        double q_2628;
        double f_2629;
        double ca_2630;
        boolean ol_2631;
        Object p_2632;
        V3 c_2633;
        double x_2634;
        double s_2635;
        Jo a_2636;
        V3 m_2638;
        double g_2639;
        Arr gi_2640;
        double al_2641;
        double pe_2642;
    }

    V3 v_7308(double x_2498, double y_2499, double z_2500) {
return new V3(x_2498, y_2499, z_2500);
    }

    boolean copia_7315(Object b_2559, Object de_2560, Object onde_2561) {
if (((Tc.par(Js.s(de_2560) + ("_ok"), 0.)) < 0.5)) {
return false;
}
p96.p(b_2559, null);
this.PARTES_2556.forEach(((Fn) (eu7947, a7947) -> {
final Object k_2562 = Js.arg(a7947, 0);
final Object i_2563 = Js.arg(a7947, 1);
final Object o_2564 = Js.get(p97.g(b_2559), k_2562);
final Tudo.Ld_O n_2565 = (c_2566) -> {
return Tc.par(Js.soma(Js.soma(de_2560, i_2563), c_2566), 0.);
};
p99.c(p98.g(o_2564), (Object) (1.), (Object) (1.), (Object) (1.));
p101.c(p100.g(o_2564), (Object) (n_2565.c("x")), (Object) (n_2565.c("y")), (Object) (n_2565.c("z")));
p103.c(p102.g(o_2564), this.eu_2557.set(n_2565.c("a"), n_2565.c("b"), n_2565.c("c"), "ZYX"));
return null;
}));
this.m_palco.poe_7130((Jo) (b_2559), Js.n(p104.g(onde_2561)), Js.n(p105.g(onde_2561)), Js.n(p106.g(onde_2561)), Tc.par(Js.s(de_2560) + ("_giro"), 0.));
return true;
    }

    Jo holo_7316(Jo b_2515) {
final Mat m_2516 = (Mat) (p107.g(b_2515));
m_2516.fragmentShader = (String) (Js.texto((String) (Js.texto(m_2516.fragmentShader, "replace", new Object[]{"uniform float uVida", "uniform float uHolo,uCorta; uniform vec3 uHc,uHd; uniform float uVida"})), "replace", new Object[]{"o=vec4(neblina(", this.HOLO_2513}));
Js.nada((Jo) Js.assign(m_2516.uniforms, new Jo(F12, new Jo(F0, (Object) (0.)), new Jo(F0, (Object) (1000.)), new Jo(F0, this.v_7308(0., 0., 0.)), new Jo(F0, this.v_7308(0., 0., 1.)))));
Js.nada((Mat) Js.assign(m_2516, this.m_palco.ALFA_966));
m_2516.depthWrite = true;
Js.b(p108.p(m_2516, (Object) (true)));
return m_2516.uniforms;
    }

    Object lug_7317(double q_2540) {
if ((Js.b(this.REAL_2506))) {
return this.PARADO_2538.clone();
}
final double zs_2541 = this.ZI_2533 - (this.VC_2532 * (Math.min(q_2540, this.PU_2534 + this.CAI_2535)));
final double k_2542 = Math.max(0., (q_2540 - this.PU_2534) - this.CAI_2535);
final double z_2543 = zs_2541 - (1.5 * ((1. - (Js.exp((-k_2542) * 5.)))));
final double j_2544 = q_2540 - this.PU_2534;
return this.v_7308(0.35, ((j_2544 > 0.) && (j_2544 < this.CAI_2535)) ? ((7.1 * j_2544) - (((7.1 / this.CAI_2535) * j_2544) * j_2544)) : 0., z_2543);
    }

    Object alvo_7318(Jo b_2568, double q_2569) {
if ((Js.b(this.REAL_2506))) {
if (!((this.copia_7315(b_2568, "c", this.PARADO_2538)))) {
this.m_palco.pose_7131(b_2568, this.m_palco.um_7132(this.m_comum.PARADO_282));
this.m_palco.poe_7130(b_2568, this.PARADO_2538.x, this.PARADO_2538.y, this.PARADO_2538.z, Math.PI);
}
return this.PARADO_2538.clone();
}
final Object p_2570 = this.lug_7317(q_2569);
final double j_2571 = q_2569 - this.PU_2534;
Jo s_2572 = this.m_palco.corre_7133(q_2569, 1.);
if ((j_2571 > (-0.05))) {
s_2572 = this.mist_7319(s_2572, this.ARMA_2553, this.m_mundo.su_7054((j_2571 + 0.05) / 0.2));
s_2572 = this.mist_7319(s_2572, this.SOCO_2554, this.m_mundo.su_7054((j_2571 - 0.44) / 0.26));
s_2572 = this.mist_7319(s_2572, this.POUSO_2555, this.m_mundo.su_7054((((j_2571 - this.CAI_2535) + 0.08)) / 0.1));
s_2572 = this.mist_7319(s_2572, this.m_comum.PARADO_282, this.m_mundo.su_7054((((j_2571 - this.CAI_2535) - 0.55)) / 0.6));
}
this.m_palco.pose_7131(b_2568, this.m_palco.um_7132(s_2572));
this.m_palco.poe_7130(b_2568, p109.d(p_2570), p110.d(p_2570), p111.d(p_2570), Math.PI);
return p_2570;
    }

    Jo mist_7319(Jo a_2546, Jo b_2547, double u_2548) {
double dt0;
final Jo o_2549 = new Jo().copiaDe(a_2546);
for (String s8941 : Js.nomes(b_2547)) {
final String k_2550 = s8941;
Js.put(o_2549, k_2550, ((Js.get(b_2547, k_2550)) instanceof Arr) ? (((Arr) (Js.get(b_2547, k_2550))).map(((Fn) (eu7950, a7950) -> {
final Object x_2551 = Js.arg(a7950, 0);
final Object i_2552 = Js.arg(a7950, 1);
return (Object) (this.m_palco.mx_7123(Js.n(Js.get((Arr) (Js.get(a_2546, k_2550)), i_2552)), Js.n(x_2551), u_2548));
}))) : ((Object) (this.m_palco.mx_7123(!Double.isNaN((dt0 = Js.n(Js.get(a_2546, k_2550)))) ? dt0 : 0., Js.n(Js.get(b_2547, k_2550)), u_2548))));
}
return o_2549;
    }

    Object path_7320(Object t_2585) {
return this.lug_7317(this.rel_7334(Js.n(t_2585)));
    }

    Arr depois_7321() {
return new Arr();
    }

    Object estado_7327(double t_2609, Jo e_2610) {
p112.pd(e_2610, 0.);
p113.pd(e_2610, 0.);
p114.pd(e_2610, 0.);
p115.pd(e_2610, 0.);
return null;
    }

    Jo camera_7328(double t_2611, Jo e_2612, double k_2613) {
final double a_2614 = (this.m_palco.lento_7124((t_2611 - this.INI_2507) / 0.9)) * ((1. - (this.m_palco.lento_7124((t_2611 - this.T1_2510) / 0.9))));
final double c_2615 = (this.m_palco.lento_7124((t_2611 - this.T0_2509) / 0.7)) * ((1. - (this.m_palco.lento_7124((((t_2611 - this.T1_2510) + 0.2)) / 0.9))));
final Object p_2616 = this.lug_7317(this.rel_7334(t_2611));
return new Jo(F13, this.v_7308(0., 1.62, 0.), this.v_7308(Js.n((Js.b(this.REAL_2506)) ? (p116.g(p_2616)) : ((Object) (0.35))), 1.3 + ((0.8 * (p117.d(p_2616))) * 0.8), Math.max(6.5, p118.d(p_2616))), (Object) (4.2 + (k_2613 * ((((-0.5) * a_2614) - (0.5 * c_2615))))), (Object) (1.7 + ((k_2613 * 0.15) * a_2614)), (Object) (0.35), (Object) (1.), (Object) (70. + (k_2613 * (((((-5.) * a_2614) - (6. * c_2615)) + (7. * (((t_2611 > this.T0_2509) ? (Js.exp((-(t_2611 - this.T0_2509)) * 9.)) : 0.))))))));
    }

    Jo olhos_7329(Object t_2617) {
final Object p_2618 = this.lug_7317(this.rel_7334(Js.n(t_2617)));
return new Jo(F14, this.v_7308(Js.n(p119.g(p_2618)), 1.2 + ((Js.n(p120.g(p_2618))) * 0.8), Math.max(Js.n(p121.g(p_2618)), 6.)));
    }

    Jo contra_7330(double t_2619) {
final Object p_2620 = this.lug_7317(this.rel_7334(t_2619));
return new Jo(F15, p_2620, (Object) (1.), this.v_7308(0., 1.6, 0.), (Object) (3.6), (Object) (1.3), (Object) (0.3), (Object) (1.), (Object) (68.));
    }

    Object foco_7331(Object t_2621) {
return p122.c(this.lug_7317(this.rel_7334(Js.n(t_2621))), this.v_7308(0., 1., 0.));
    }

    double tremor_7332(double t_2622) {
return (t_2622 > this.T0_2509) ? (0.05 * (Js.exp((-(t_2622 - this.T0_2509)) * 12.))) : (0.005 * (this.m_mundo.su_7054((t_2622 - this.INI_2507) / 0.5)));
    }

    double rel_7334(double t_2537) {
return (t_2537 < this.T0_2509) ? t_2537 : ((t_2537 < this.T1_2510) ? this.T0_2509 : ((this.T0_2509 + t_2537) - this.T1_2510));
    }

    double M0_7335(double x_2644, double z_2645) {
return this.m_mundo.chao_7056(Math.floor(x_2644), z_2645);
    }

    private Object monta_7322_1(final Q7322 q7322) {

q7322.U_2587 = (Jo) (p28.g(q7322.P_2586));
q7322.M_2588 = (Jo) (p29.g(q7322.P_2586));
q7322.r_2589 = this.m_mundo.semente_7052((Object) (733.));
q7322.rr_2590 = ((Fn) (eu7323, a7323) -> {
final Object a_2591 = Js.arg(a7323, 0);
final Object b_2592 = Js.arg(a7323, 1);
return Js.soma(a_2591, (Object) ((((Js.n(b_2592)) - (Js.n(a_2591)))) * (Js.n(Js.ch(q7322.r_2589)))));
});
this.m_golpes_fim.lugar_7232(q7322.U_2587);
p32.pd((Jo) (p31.g(((Mat) (p30.g(this.m_palco.dono_817))).uniforms)), 0.12);
this.u_2580 = this.holo_7316(this.m_palco.inim_818);
this.pel_2579 = Js.novo(this.Pelicula_2519, this.m_palco.inim_818, this.u_2580);
this.B2_2581 = this.m_palco.gente_7141(p35.g((Jo) (p34.g(((Mat) (p33.g(this.m_palco.inim_818))).uniforms))), 4., (Object) null);
if ((Js.b(p36.g(this.m_palco.estado_797)))) {
this.m_palco.clipe_7129(this.m_palco.dono_817, "db.mao_alto", (Object) (40.), (Object) null);
} else {
this.m_palco.pose_7131(this.m_palco.dono_817, (Jo) (p37.c(this.m_poses.PosesFim_608, (Object) (26.))));
}
this.m_palco.poe_7130(this.m_palco.dono_817, 0., 0., 0., 0.);
this.mao_2582 = this.m_palco.naMao_7135(this.m_palco.dono_817, "armR", (Object) (0.), (Object) (-11.), (Object) (0.));
this.O_2583 = (this.mao_2582.clone()).add(this.v_7308(0., 0.1, 0.22));
q7322.D_2593 = (((V3) (p38.c(this.lug_7317(this.T0_2509), this.v_7308(0., 1., 0.)))).sub(this.O_2583)).normalize();
Js.nada((V3) (p39.p(q7322.eu_, q7322.D_2593)));
this.pal_2573 = Js.novo(this.m_golpes_fim.Runa_1276, q7322.P_2586, (Object) (5.), new Jo(F6, (Object) (10.), (Object) (0.008), (Object) (1.), (Object) (1.)));
q7322.LR_2594 = this.m_golpes_fim.coroa_7228(q7322.r_2589, new Jo(F7, this.O_2583, q7322.D_2593, (Object) (0.4), (Object) (this.JU_2508), (Object) (this.T0_2509 + 0.1), (Object) (0.045), (Object) (0.0062), (Object) (0.)));
q7322.LR_2594.forEach(((Fn) (eu7324, a7324) -> {
double dt0;
final Object l_2595 = Js.arg(a7324, 0);
p41.pd(l_2595, ((!Double.isNaN((dt0 = p40.d(l_2595))) ? dt0 : 1.)) * 1.35);
return null;
}));
this.rai_2574 = Js.novo(this.m_golpes_fim.Raios_1326, q7322.P_2586, q7322.LR_2594);
q7322.K_2596 = new Arr();
this.po_2584 = this.lug_7317(this.T0_2509);
{
double i_2597 = 0.;
for (; (i_2597 < 70.); i_2597 = i_2597 + 1.) {
final double a_2598 = (Js.n(Js.ch(q7322.r_2589))) * this.TAU_2503;
final double R0_2599 = Js.n(Js.ch(q7322.rr_2590, (Object) (0.45), (Object) (1.1)));
final V3 p_2600 = (this.O_2583.clone()).add(this.v_7308((Js.cos(a_2598)) * R0_2599, (Js.sin(a_2598)) * R0_2599, Js.n(Js.ch(q7322.rr_2590, (Object) (-0.2), (Object) (0.7)))));
q7322.K_2596.push(new Jo(F8, p_2600, (((this.O_2583.clone()).sub(p_2600)).multiplyScalar(2.5)).add(this.v_7308(-(Js.sin(a_2598)), Js.cos(a_2598), 0.)), (Object) (Js.n(Js.ch(q7322.rr_2590, (Object) (0.006), (Object) (0.015)))), (Object) ((this.INI_2507 + 0.1) + (1.1 * (Js.n(Js.ch(q7322.r_2589))))), (Object) (0.4), (Object) (0.)));
}
}
return Js.SEGUE;
    }

    private Object monta_7322_2(final Q7322 q7322) {

{
double i_2601 = 0.;
for (; (i_2601 < 60.); i_2601 = i_2601 + 1.) {
q7322.K_2596.push(new Jo(F8, ((V3) (p42.c(this.po_2584))).add(this.v_7308(Js.n(Js.ch(q7322.rr_2590, (Object) (-0.35), (Object) (0.35))), Js.n(Js.ch(q7322.rr_2590, (Object) (0.1), (Object) (1.8))), Js.n(Js.ch(q7322.rr_2590, (Object) (-0.2), (Object) (0.2))))), (this.m_golpes_fim.cone_7230(q7322.r_2589, q7322.D_2593, 1.1)).multiplyScalar(Js.n(Js.ch(q7322.rr_2590, (Object) (2.), (Object) (9.)))), (Object) (Js.n(Js.ch(q7322.rr_2590, (Object) (0.01), (Object) (0.03)))), (Object) (this.T0_2509 + (0.02 * (Js.n(Js.ch(q7322.r_2589))))), (Object) (Js.n(Js.ch(q7322.rr_2590, (Object) (0.25), (Object) (0.6)))), (Object) (2.)));
}
}
{
double i_2602 = 0.;
for (; (i_2602 < 90.); i_2602 = i_2602 + 1.) {
q7322.K_2596.push(new Jo(F8, ((V3) (p43.c(this.po_2584))).add(this.v_7308(Js.n(Js.ch(q7322.rr_2590, (Object) (-0.4), (Object) (0.4))), Js.n(Js.ch(q7322.rr_2590, (Object) (0.), (Object) (1.9))), Js.n(Js.ch(q7322.rr_2590, (Object) (-0.3), (Object) (0.3))))), this.v_7308(Js.n(Js.ch(q7322.rr_2590, (Object) (-3.), (Object) (3.))), Js.n(Js.ch(q7322.rr_2590, (Object) (-1.), (Object) (4.))), Js.n(Js.ch(q7322.rr_2590, (Object) (-3.), (Object) (3.)))), (Object) (Js.n(Js.ch(q7322.rr_2590, (Object) (0.01), (Object) (0.03)))), (Object) (this.T1_2510 + (0.12 * (Js.n(Js.ch(q7322.r_2589))))), (Object) (Js.n(Js.ch(q7322.rr_2590, (Object) (0.3), (Object) (0.8)))), (Object) (5.)));
}
}
this.cen_2576 = Js.novo(this.m_golpes_fim.Centelhas_1477, q7322.P_2586, q7322.K_2596);
this.cla_2577 = Js.novo(this.m_golpes_fim.Claroes_1484, q7322.P_2586, new Arr(new Jo(F9, this.O_2583, (Object) (0.7), (Object) (this.T0_2509 - 0.01), (Object) (0.16), (Object) (0.9)), new Jo(F9, ((V3) (p44.c(this.po_2584))).add(this.v_7308(0., 1., 0.)), (Object) (1.9), (Object) (this.T0_2509), (Object) (0.2), (Object) (0.8))));
q7322.B_2603 = this.m_palco.naMao_7135(this.m_palco.dono_817, "armR", (Object) (0.), (Object) (-3.), (Object) (0.));
if ((Js.b(p45.g(this.m_palco.estado_797)))) {
this.m_palco.clipe_7129(this.m_palco.dono_817, "db.palma_dir", (Object) (20.), (Object) (1.));
} else {
this.m_palco.pose_7131(this.m_palco.dono_817, (Jo) (p46.c(this.m_poses.PosesFim_608, (Object) (30.))));
}
this.m_palco.poe_7130(this.m_palco.dono_817, 0., 0., 0., 0.);
q7322.O1_2604 = ((this.m_palco.naMao_7135(this.m_palco.dono_817, "armR", (Object) (0.), (Object) (-11.), (Object) (0.))).clone()).add(this.v_7308(-0.22, -0.06, 0.75));
q7322.tp_2605 = ((this.T1_2510 + this.PU_2534) + this.CAI_2535) - this.T0_2509;
q7322.no1_2606 = ((Fn) (eu7325, a7325) -> {
final Object p_2607 = Js.arg(a7325, 0);
return ((((V3) (p47.c(p_2607))).sub(this.O_2583)).multiplyScalar(0.6)).add(q7322.O1_2604);
});
this.rai1_2575 = Js.novo(this.m_golpes_fim.Raios_1326, q7322.P_2586, q7322.LR_2594.map(((Fn) (eu7326, a7326) -> {
final Object l_2608 = Js.arg(a7326, 0);
return (new Jo().copiaDe(l_2608).com("a", (V3) (Js.ch(q7322.no1_2606, (V3) (p48.g(l_2608))))).com("b", (V3) (Js.ch(q7322.no1_2606, (V3) (p49.g(l_2608))))).com("px", (Object) ((p50.d(l_2608)) * 0.7)).com("arco", (Object) ((p51.d(l_2608)) * 0.6)));
})), (Object) (2.6));
return Js.SEGUE;
    }

    private Object monta_7322_3(final Q7322 q7322) {

this.fer_2578 = this.m_golpes_pretos.mao_7249((Jo) (q7322.P_2586), new Jo(F10, this.O_2583, q7322.B_2603, q7322.O1_2604, q7322.D_2593, this.po_2584, this.lug_7317(this.PU_2534 + this.CAI_2535), (Object) (q7322.tp_2605), (Object) (this.INI_2507), (Object) (this.T0_2509), (Object) (this.T1_2510), (Object) (this.FIM_2511)));
return Js.SEGUE;
    }

    private Object quadro_7333_1(final Q7333 q7333) {

q7333.U_2626 = (Jo) (p52.g(q7333.P_2625));
q7333.D_2627 = (V3) (p53.g(q7333.eu_));
q7333.q_2628 = (Js.n(q7333.t_2623)) - this.T0_2509;
q7333.f_2629 = (q7333.q_2628 < 0.) ? 0. : ((this.m_palco.eo_7125(q7333.q_2628 / 0.2, (Object) (2.))) * ((1. - (this.m_mundo.su_7054((((Js.n(q7333.t_2623)) - this.T1_2510)) / 0.3)))));
q7333.ca_2630 = this.m_mundo.su_7054((((Js.n(q7333.t_2623)) - this.INI_2507)) / 0.45);
q7333.ol_2631 = Js.eq((String) (p54.g(this.st_2504)), "olhos");
if (!((Js.b(p55.g(this.m_palco.estado_797))))) {
this.m_palco.pose_7131(this.m_palco.dono_817, (Jo) (p56.c(this.m_poses.PosesFim_608, (Object) (((Js.n(q7333.t_2623)) < this.T0_2509) ? (Math.min((Js.n(q7333.t_2623)) * 20., 29.)) : (30. + ((((Js.n(q7333.t_2623)) - this.T0_2509)) * 20.))))));
} else {
this.m_palco.clipe_7129(this.m_palco.dono_817, ((q7333.q_2628 < 0.) && !(q7333.ol_2631)) ? ("db.mao_alto") : ("db.palma_dir"), (Object) ((q7333.q_2628 < 0.) ? (Math.min((((Js.n(q7333.t_2623)) - this.INI_2507)) * 44., q7333.ol_2631 ? 20. : 40.)) : 24.), (Object) ((q7333.q_2628 < 0.) ? (this.m_mundo.su_7054((((Js.n(q7333.t_2623)) - this.INI_2507)) / 0.25)) : (1. - (this.m_mundo.su_7054(((((Js.n(q7333.t_2623)) - this.T0_2509) - 0.9)) / 0.6)))));
}
this.m_palco.poe_7130(this.m_palco.dono_817, 0., 0., 0., 0.);
q7333.p_2632 = this.alvo_7318(this.m_palco.inim_818, this.rel_7334(Js.n(q7333.t_2623)));
q7333.c_2633 = ((V3) (p57.c(q7333.p_2632))).add(this.v_7308(0., 1., 0.));
p59.pd((Jo) (p58.g(this.u_2580)), q7333.f_2629);
Js.nada(((V3) (p61.g((Jo) (p60.g(this.u_2580))))).copy(q7333.c_2633));
Js.nada(((V3) (p63.g((Jo) (p62.g(this.u_2580))))).copy(q7333.D_2627));
p64.c(this.pel_2579, (Object) (q7333.f_2629 * ((0.92 + (0.08 * (Js.sin((Js.n(q7333.t_2623)) * 9.)))))));
{
q7333.x_2634 = (-11.) + (6.6 * (Math.min(Js.n(q7333.t_2623), 2.5)));
q7333.s_2635 = this.m_mundo.su_7054((((Js.n(q7333.t_2623)) - 2.5)) / 0.35);
q7333.a_2636 = this.m_palco.corre_7133(Js.n(q7333.t_2623), 1. - q7333.s_2635);
this.m_palco.pose_7131(this.B2_2581, this.m_palco.um_7132(q7333.a_2636));
this.m_palco.poe_7130(this.B2_2581, q7333.x_2634, this.M0_7335(q7333.x_2634, 17.), 17., this.m_palco.mx_7123(Math.PI / 2., Math.PI * 1.06, q7333.s_2635));
if ((q7333.s_2635 > 0.)) {
this.m_palco.olha_7134(this.B2_2581, q7333.c_2633, 0.8 * q7333.s_2635);
}
}
q7333.m_2638 = this.m_palco.naMao_7135(this.m_palco.dono_817, "armR", (Object) (0.), (Object) (-11.), (Object) (0.));
if (q7333.ol_2631) {
q7333.m_2638.add(this.v_7308(-0.22, -0.06, 0.75));
} else {
q7333.m_2638.add(this.v_7308(0., (q7333.q_2628 < 0.) ? 0.1 : 0.04, 0.22));
}
q7333.g_2639 = Math.min(Js.n(q7333.t_2623), this.T0_2509);
q7333.gi_2640 = new Arr((Object) (q7333.g_2639 * 0.9), (Object) ((-q7333.g_2639) * 1.3), (Object) (q7333.g_2639 * 1.9), (Object) ((-q7333.g_2639) * 0.7));
q7333.al_2641 = 0.05;
q7333.pe_2642 = q7333.ol_2631 ? 0.6 : 1.;
return Js.SEGUE;
    }

    private Object quadro_7333_2(final Q7333 q7333) {

p65.c(this.pal_2573, ((Js.n(q7333.t_2623)) < this.INI_2507) ? ((Jo) null) : (new Jo(F11, q7333.m_2638, q7333.D_2627, (Object) ((0.4 * q7333.pe_2642) * ((1. + (0.22 * (((q7333.q_2628 > 0.) ? (Js.exp((-q7333.q_2628) * 10.)) : 0.)))))), (Js.b(p66.d(this.st_2504))) ? ((new Arr((Object) (0.), (Object) (0.07), (Object) (0.14), (Object) (0.2))).map(((Fn) (eu7336, a7336) -> {
final Object x_2643 = Js.arg(a7336, 0);
return (Object) (this.m_mundo.su_7054((((((Js.n(q7333.t_2623)) - this.JU_2508) + 0.06) - (Js.n(x_2643)))) / 0.24));
}))) : (new Arr((Object) (this.m_mundo.su_7054((((Js.n(q7333.t_2623)) - this.INI_2507)) / 0.4)), (Object) (this.m_mundo.su_7054(((((Js.n(q7333.t_2623)) - this.INI_2507) - 0.15)) / 0.4)), (Object) (this.m_mundo.su_7054(((((Js.n(q7333.t_2623)) - this.INI_2507) - 0.3)) / 0.35)), (Object) (this.m_mundo.su_7054(((((Js.n(q7333.t_2623)) - this.INI_2507) - 0.42)) / 0.3)))), q7333.gi_2640, new Arr((Object) (0.), (Object) (q7333.al_2641), (Object) (q7333.al_2641 * 2.), (Object) (q7333.al_2641 * 3.)), (Object) ((1.25 + ((((Js.b(p67.d(this.st_2504))) && ((Js.n(q7333.t_2623)) > this.JU_2508)) ? (0.8 * (Js.exp((-(((Js.n(q7333.t_2623)) - this.JU_2508))) * 7.))) : 0.))) + (((q7333.q_2628 > 0.) ? (1.1 * (Js.exp((-q7333.q_2628) * 7.))) : (0.12 * (Js.sin((Js.n(q7333.t_2623)) * 11.)))))), (Object) ((q7333.q_2628 > 0.) ? (q7333.q_2628 / 0.2) : (((((Js.n(q7333.t_2623)) - this.INI_2507)) % 0.7) / 0.5)), (Object) ((this.m_mundo.su_7054((q7333.q_2628 - 0.12) / 0.75)) * 0.999), (Object) (q7333.ol_2631 ? 0. : 1.))));
p68.c((q7333.ol_2631 ? this.rai1_2575 : this.rai_2574), q7333.t_2623);
Js.nada(((Mesh) (p69.g((q7333.ol_2631 ? this.rai_2574 : this.rai1_2575)))).visible = false);
p70.c(this.cen_2576, q7333.t_2623);
p71.c(this.cla_2577, q7333.t_2623);
p72.c(this.fer_2578, q7333.t_2623, (Object) (q7333.ol_2631));
p74.pd((Jo) (p73.g(q7333.U_2626)), 1.);
Js.nada(((V4) (((Arr) (p76.g((Jo) (p75.g(q7333.U_2626))))).get(0.))).set(q7333.m_2638.x, q7333.m_2638.y, q7333.m_2638.z + 0.2, (0.24 * q7333.ca_2630) * (((q7333.q_2628 < 0.) ? 1. : (Js.exp((-q7333.q_2628) * 4.))))));
Js.n(((Arr) (p78.g((Jo) (p77.g(q7333.U_2626))))).put(0., (Object) (3.)));
p80.pd((Jo) (p79.g(q7333.U_2626)), 0.);
Js.nada((((V3) (p82.g((Jo) (p81.g(q7333.U_2626))))).copy(q7333.m_2638)).add(this.v_7308(0., 0., 0.3)));
p84.pd((Jo) (p83.g(q7333.U_2626)), 0.4);
p86.pd((Jo) (p85.g(q7333.U_2626)), 5.);
p88.pd((Jo) (p87.g(q7333.U_2626)), (0.05 * q7333.ca_2630) * (((q7333.q_2628 < 0.) ? 1. : (Js.exp((-q7333.q_2628) * 4.)))));
Js.nada((((V3) (p90.g((Jo) (p89.g(q7333.U_2626))))).copy(q7333.c_2633)).add(this.v_7308(0., -0.3, 0.)));
p92.pd((Jo) (p91.g(q7333.U_2626)), 4.5);
p94.pd((Jo) (p93.g(q7333.U_2626)), (q7333.f_2629 * ((0.13 + (0.015 * (Js.sin((Js.n(q7333.t_2623)) * 13.)))))) + (((q7333.q_2628 > 0.) ? (0.5 * (Js.exp((-q7333.q_2628) * 9.))) : 0.)));
if (((q7333.q_2628 > 0.) && (q7333.q_2628 < 0.28))) {
this.m_palco.f_7149(q7333.c_2633, 2.6, 0.45 * ((1. - (q7333.q_2628 / 0.28))), 2., (Object) ((this.m_palco.eo_7125(q7333.q_2628 / 0.28, (Object) (2.))) * 0.95), (Object) (0.2));
}
return Js.SEGUE;
    }

    private Object quadro_7333_3(final Q7333 q7333) {

if ((Js.eq((String) (p95.g(this.st_2504)), "contra"))) {
this.m_palco.f_7153(new Arr((Object) (0.04), (Object) (0.42), (Object) (0.12)), 0.55 * q7333.f_2629);
}
return Js.SEGUE;
    }

    private void inicio0() {
{
this.F_2501 = this.m_golpes_fim.Fim_1501;
this.Z_2502 = this.m_golpes_glsl.G_1194;
this.TAU_2503 = Math.PI * 2.;
this.st_2504 = this.m_palco.estado_797;
this.BA_2505 = this.m_comum.BASE_284;
}
{
this.REAL_2506 = Tc.par("real", 0.);
}
{
this.INI_2507 = 0.2;
this.JU_2508 = 0.78;
this.T0_2509 = Tc.par("t0", 1.5);
this.T1_2510 = this.T0_2509 + 5.;
this.FIM_2511 = this.T1_2510 + 2.3;
this.E_2512 = this.v_7308(0., 0., 1.);
}
{
this.HOLO_2513 = "if(uHolo>.003){ float co=uCorta+(h1(floor(vW*16.))-.5)*.12-vW.y; if(co<0.) discard; float cx=exp(-co*7.)*step(uCorta,900.); float s=dot(vW-uHc,uHd)*.5+.5, fr=uHolo*1.3-s, k=ss(0.,.10,fr), be=uHolo<.999?exp(-abs(fr-.04)*16.):0.; vec3 vi=normalize(uCam-vW); float fz=pow(clamp(1.-abs(dot(n,vi)),0.,1.),1.6), lu=dot(t.rgb,vec3(.30,.55,.15));\n float li=ss(.30,.62,abs(fract(vW.y*19.-uT*1.3)-.5)*2.), fx=exp(-abs(fract(vW.y*.42-uT*.30)-.5)*16.), pi=.97+.03*sin(uT*37.); float h=(.10+.80*lu*lu+.28*fz)*(.56+.44*li)*pi+.16*fx+.75*cx;\n vec3 g=mix(vec3(.006,.075,.030),vec3(.045,.62,.15),ss(.05,.50,h)); g=mix(g,vec3(.62,1.25,.58),ss(.55,1.15,h)); g+=vec3(.5,1.3,.5)*be*1.2; c=mix(c,g,k); float a=mix(1.,.46+.24*li+.28*fz+.12*fx+.5*cx,k); a=min(a,1.); o=vec4(mix(neblina(c,vW,1.),c,k)*a,a); return; }\n o=vec4(neblina(";
}
{
this.PEL_V_2517 = ((String) (p6.g(this.Z_2502))) + ("uniform vec3 uCx,uHc,uHd; uniform float uGr,uF; out vec3 vO,vW,vN; out float vS; void main(){ vec3 w0=(modelMatrix*vec4(position,1.)).xyz; float n=gn(w0*3.1+vec3(0.,-uT*2.6,uT*.8))*.7+gn(w0*7.-vec3(0.,uT*4.2,0.))*.5; vec3 p=position+normalize(position-uCx+1e-4)*max(uGr*(1.+(CAPA==1?1.15:.35)*n),0.); vec4 w=modelMatrix*vec4(p,1.); vO=position; vW=w.xyz; vS=dot(w0-uHc,uHd)*.5+.5; vN=normalize(mat3(modelMatrix)*normal); gl_Position=projectionMatrix*viewMatrix*w; }");
}
    }

    private void inicio1() {
{
this.PEL_F_2518 = ((String) (p7.g(this.Z_2502))) + ("uniform float uHolo,uF,uCorta; in vec3 vO,vW,vN; in float vS; out vec4 o; void main(){ if(vW.y>uCorta) discard; float k=ss(0.,.12,uHolo*1.3-vS)*uF; if(k<.01) discard; vec3 g=floor(vW*30.)/30.;\n#if CAPA==1\n float n=gn(g*vec3(3.4,2.,3.4)+vec3(0.,-uT*2.8,0.))*.9+gn(g*7.5+vec3(uT*.8,-uT*4.2,0.))*.5; float a=ss(-.28,.14,n+.22)*k; o=vec4(en(.36+.34*n)*a,a*.9);\n#else\n vec3 q=g*vec3(2.1,1.5,2.1); q+=.45*vec3(gn(q*.9+vec3(0.,-uT*.5,3.)),gn(q*.9+vec3(7.,-uT*.4,0.)),gn(q*.9+vec3(1.,-uT*.5,11.))); float n=gn(q+vec3(0.,-uT*.75,0.)), m=gn(q*2.3+vec3(4.,-uT*1.3,0.)); float veio=pow(max(1.-abs(n)*11.,0.),1.7)+.5*pow(max(1.-abs(m)*16.,0.),1.6); float fz=pow(clamp(1.-abs(dot(normalize(vN),normalize(uCam-vW))),0.,1.),1.8); // as dobras do filme andam pra cima, como óleo na água\n float a=clamp(.05+.55*veio+.28*fz,0.,1.)*k; o=vec4(en(.30+.44*veio)*a,a*.6);\n#endif\n }");
}
{
this.Pelicula_2519 = new Classe(null)
.faz(((Fn) (eu7309, a7309) -> {
final Object b_2520 = Js.arg(a7309, 0);
final Object u_2521 = Js.arg(a7309, 1);
Js.nada((Arr) (p8.p(eu7309, new Arr())));
Js.nada((Jo) (p9.p(eu7309, new Jo(F0, (Object) (0.)))));
for (String s8868 : Js.nomes((Jo) (p10.g(b_2520)))) {
final String k_2522 = s8868;
final Mesh m_2523 = (Mesh) ((((O3) (Js.get((Jo) (p11.g(b_2520)), k_2522))).children).get(0.));
m_2523.geometry.computeBoundingBox();
final V3 c_2524 = (V3) (p12.c(m_2523.geometry.boundingBox, this.v_7308(0., 0., 0.)));
{
final Arr l8869 = new Arr(new Arr((Object) (1.), (Object) (1.5), (Object) (Tc.FrontSide), (Object) (6.)), new Arr((Object) (0.), (Object) (0.55), (Object) (Tc.BackSide), (Object) (7.)));
for (int i8869 = 0; i8869 < l8869.n; i8869++) {
final Object d8870 = l8869.a[i8869];
final double capa_2525 = Js.n(Js.get(d8870, 0.));
final double gr_2526 = Js.n(Js.get(d8870, 1.));
final double lado_2527 = Js.n(Js.get(d8870, 2.));
final double ord_2528 = Js.n(Js.get(d8870, 3.));
final Mesh q_2529 = new Mesh(m_2523.geometry, this.m_fx.mat_7114(new Jo().com("vertexShader", ("#define CAPA " + Js.s(capa_2525) + "\n") + this.PEL_V_2517).com("fragmentShader", ("#define CAPA " + Js.s(capa_2525) + "\n") + this.PEL_F_2518).com("uniforms", new Jo(F1, new Jo(F0, c_2524), new Jo(F0, (Object) (gr_2526)), (Jo) (p13.g(eu7309)), (Jo) (p14.g(u_2521)), (Jo) (p15.g(u_2521)), (Jo) (p16.g(u_2521)), (Jo) (p17.g(u_2521)))).com("side", (Object) (lado_2527)).copiaDe(this.m_palco.ALFA_966)));
q_2529.frustumCulled = false;
q_2529.renderOrder = ord_2528;
q_2529.visible = false;
Js.nada(((O3) (Js.get((Jo) (p18.g(b_2520)), k_2522))).add(q_2529));
Js.nada(((Arr) (p19.g(eu7309))).push(q_2529));
}
}
}
return null;
}))
.m("em", ((Fn) (eu7313, a7313) -> {
final Object f_2530 = Js.arg(a7313, 0);
p21.p((Jo) (p20.g(eu7313)), f_2530);
Js.nada(((Arr) (p22.g(eu7313))).forEach(((Fn) (eu7314, a7314) -> {
final Object q_2531 = Js.arg(a7314, 0);
return (Object) (Js.b(p23.p(q_2531, (Object) ((Js.n(f_2530)) > 0.01))));
})));
return null;
}));
}
{
this.VC_2532 = 7.4;
this.ZI_2533 = 18.4;
this.PU_2534 = 1.02;
this.CAI_2535 = 0.86;
}
{
this.PARADO_2538 = this.v_7308(Tc.par("ax", 0.), Tc.par("ay", 0.), Tc.par("az", 220.));
}
{
this.ARMA_2553 = new Jo().copiaDe(this.BA_2505).com("hip", new Arr((Object) (0.), (Object) (12.2), (Object) (0.))).com("lean", (Object) (-4.)).com("cy", (Object) (34.)).com("ra", new Arr((Object) (34.), (Object) (58.))).com("la", new Arr((Object) (-14.), (Object) (8.))).com("hp", (Object) (-6.)).com("fr", new Arr((Object) (-2.3), (Object) (3.4), (Object) (-5.6))).com("fl", new Arr((Object) (2.3), (Object) (5.6), (Object) (4.6)));
this.SOCO_2554 = new Jo().copiaDe(this.BA_2505).com("hip", new Arr((Object) (0.), (Object) (12.), (Object) (0.))).com("lean", (Object) (20.)).com("cy", (Object) (-26.)).com("ra", new Arr((Object) (-6.), (Object) (2.))).com("la", new Arr((Object) (-62.), (Object) (-34.))).com("hp", (Object) (-14.)).com("fr", new Arr((Object) (-2.3), (Object) (4.6), (Object) (4.2))).com("fl", new Arr((Object) (2.3), (Object) (2.6), (Object) (-6.4)));
this.POUSO_2555 = new Jo().copiaDe(this.BA_2505).com("hip", new Arr((Object) (0.), (Object) (8.6), (Object) (0.))).com("lean", (Object) (30.)).com("cy", (Object) (-20.)).com("ra", new Arr((Object) (10.), (Object) (-52.))).com("la", new Arr((Object) (-50.), (Object) (-40.))).com("hp", (Object) (-6.)).com("fr", new Arr((Object) (-2.8), (Object) (0.), (Object) (4.4))).com("fl", new Arr((Object) (2.8), (Object) (0.), (Object) (-5.)));
}
    }

    private void inicio2() {
{
this.PARTES_2556 = new Arr("head", "body", "armR", "armL", "legR", "legL");
this.eu_2557 = new E();
}
{
Js.nada((Jo) (p24.p(this.F_2501, new Jo(F2, ((Fn) (e_, a_) -> (Object) (this.copia_7315(Js.arg(a_, 0),Js.arg(a_, 1),Js.arg(a_, 2)))), ((Fn) (e_, a_) -> this.holo_7316((Jo) (Js.arg(a_, 0)))), this.Pelicula_2519, ((Fn) (e_, a_) -> this.lug_7317(Js.n(Js.arg(a_, 0)))), ((Fn) (e_, a_) -> this.alvo_7318((Jo) (Js.arg(a_, 0)),Js.n(Js.arg(a_, 1)))), ((Fn) (e_, a_) -> this.mist_7319((Jo) (Js.arg(a_, 0)),(Jo) (Js.arg(a_, 1)),Js.n(Js.arg(a_, 2)))), this.POUSO_2555, (Object) (this.T0_2509)))));
}
    }

    private void inicio3() {
{
Js.n(p25.c(this.m_palco.Golpes_799, new Jo().copiaDe((Jo) (p26.g(this.F_2501))).com("id", "congela").com("junta", new Jo(F3, "R", (Object) (0.38), (Object) (this.JU_2508), (Object) (this.T0_2509 + 0.8))).com("nome", "Congelar o tick").com("tecla", "X, segura e solta").com("mapa", "fim").com("fog", new Arr((Object) (120.), (Object) (230.))).com("rival", new Jo(F4, "alvo", ((Fn) (e_, a_) -> this.path_7320(Js.arg(a_, 0))))).com("FIM", (Object) (this.FIM_2511)).com("ceuU", this.m_golpes_fim.ceuU_7231()).com("volU", this.m_golpes_poeira.u_7171()).com("vol", (String) (p27.g(this.m_golpes_poeira.PoeiraAnel_1174))).com("bloom", (Object) (0.34)).com("semCeu", (Object) (1.)).com("marcas", new Arr(new Arr((Object) (this.INI_2507), "Segura o X"), new Arr((Object) (this.T0_2509), "Solta: congela"), new Arr((Object) (this.T1_2510), "O tick volta"))).com("aquece", new Arr((Object) (1.), (Object) (this.T0_2509 + 0.06), (Object) (3.))).com("sons", new Arr((Js.b(this.REAL_2506)) ? (new Arr("x_segura", (Object) (this.INI_2507), (Object) (1.), (Object) (this.T0_2509))) : (new Arr("x_segura", (Object) (this.INI_2507), (Object) (1.), (Object) (this.T0_2509), (Object) (1.3))), new Arr("x_congela", (Object) (this.T0_2509 - 0.005), (Object) (1.)), new Arr("x_preso", (Object) (this.T0_2509 + 0.4), (Object) (1.), (Object) (this.T1_2510)), new Arr("x_volta", (Object) (this.T1_2510 - 0.1), (Object) (1.)))).com("nota", new Jo(F5, "Segurando o X, ele ergue o braço e a runa se escreve na mão. Quando solta, quem está na mira para no tick em que estava: no meio do pulo, com o soco armado. Só ele para, o outro continua correndo. O corpo vira holograma verde com uma película que escorre por cima e treme na beirada. Quando o tempo acaba, o tick volta do mesmo ponto e o golpe dele termina.")).com("depois", ((Fn) (e_, a_) -> this.depois_7321())).com("monta", ((Fn) (eu7322, a7322) -> {
final Q7322 q7322 = new Q7322();
q7322.eu_ = eu7322;
q7322.P_2586 = Js.arg(a7322, 0);
this.monta_7322_1(q7322);
this.monta_7322_2(q7322);
this.monta_7322_3(q7322);
return null;
})).com("estado", ((Fn) (e_, a_) -> this.estado_7327(Js.n(Js.arg(a_, 0)),(Jo) (Js.arg(a_, 1))))).com("camera", ((Fn) (e_, a_) -> this.camera_7328(Js.n(Js.arg(a_, 0)),(Jo) (Js.arg(a_, 1)),Js.n(Js.arg(a_, 2))))).com("olhos", ((Fn) (e_, a_) -> this.olhos_7329(Js.arg(a_, 0)))).com("contra", ((Fn) (e_, a_) -> this.contra_7330(Js.n(Js.arg(a_, 0))))).com("orbL", new Arr((Object) (2.3), (Object) (0.1), (Object) (5.2))).com("foco", ((Fn) (e_, a_) -> this.foco_7331(Js.arg(a_, 0)))).com("tremor", ((Fn) (e_, a_) -> (Object) (this.tremor_7332(Js.n(Js.arg(a_, 0)))))).com("quadro", ((Fn) (eu7333, a7333) -> {
final Q7333 q7333 = new Q7333();
q7333.eu_ = eu7333;
q7333.t_2623 = Js.arg(a7333, 0);
q7333.e_2624 = Js.arg(a7333, 1);
q7333.P_2625 = Js.arg(a7333, 2);
this.quadro_7333_1(q7333);
this.quadro_7333_2(q7333);
this.quadro_7333_3(q7333);
return null;
}))));
}
    }
}
