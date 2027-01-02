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
    private static final Ps p38 = new Ps("D");
    private static final Ps p39 = new Ps("gr");
    private static final Ps p40 = new Ps("gr");
    private static final Ps p41 = new Ps("velha");
    private static final Ps p42 = new Ps("congela");
    private static final Ps p43 = new Ps("clone");
    private static final Ps p44 = new Ps("a");
    private static final Ps p45 = new Ps("b");
    private static final Ps p46 = new Ps("px");
    private static final Ps p47 = new Ps("arco");
    private static final Ps p48 = new Ps("U");
    private static final Ps p49 = new Ps("D");
    private static final Ps p50 = new Ps("ver");
    private static final Ps p51 = new Ps("velha");
    private static final Ps p52 = new Ps("congela");
    private static final Ps p53 = new Ps("uHolo");
    private static final Ps p54 = new Ps("value");
    private static final Ps p55 = new Ps("uHc");
    private static final Ps p56 = new Ps("value");
    private static final Ps p57 = new Ps("uHd");
    private static final Ps p58 = new Ps("value");
    private static final Ps p59 = new Ps("em");
    private static final Ps p60 = new Ps("em");
    private static final Ps p61 = new Ps("mist");
    private static final Ps p62 = new Ps("mist");
    private static final Ps p63 = new Ps("em");
    private static final Ps p64 = new Ps("m");
    private static final Ps p65 = new Ps("em");
    private static final Ps p66 = new Ps("em");
    private static final Ps p67 = new Ps("em");
    private static final Ps p68 = new Ps("uRaiN");
    private static final Ps p69 = new Ps("value");
    private static final Ps p70 = new Ps("uRai");
    private static final Ps p71 = new Ps("value");
    private static final Ps p72 = new Ps("uRaiA");
    private static final Ps p73 = new Ps("value");
    private static final Ps p74 = new Ps("uDark");
    private static final Ps p75 = new Ps("value");
    private static final Ps p76 = new Ps("uBola");
    private static final Ps p77 = new Ps("value");
    private static final Ps p78 = new Ps("uBr");
    private static final Ps p79 = new Ps("value");
    private static final Ps p80 = new Ps("uAlc");
    private static final Ps p81 = new Ps("value");
    private static final Ps p82 = new Ps("uLuz");
    private static final Ps p83 = new Ps("value");
    private static final Ps p84 = new Ps("uBola2");
    private static final Ps p85 = new Ps("value");
    private static final Ps p86 = new Ps("uAlc2");
    private static final Ps p87 = new Ps("value");
    private static final Ps p88 = new Ps("uLuz2");
    private static final Ps p89 = new Ps("value");
    private static final Ps p90 = new Ps("ver");
    private static final Ps p91 = new Ps("m");
    private static final Ps p92 = new Ps("needsUpdate");
    private static final Ps p93 = new Ps("gy");
    private static final Ps p94 = new Ps("yaw");
    private static final Ps p95 = new Ps("fase");
    private static final Ps p96 = new Ps("frente");
    private static final Forma F0 = Forma.de("value");
    private static final Forma F1 = Forma.de("uCx", "uGr", "uF", "uHolo", "uCorta", "uHc", "uHd");
    private static final Forma F2 = Forma.de("holo", "Pelicula", "lug", "alvo", "mist", "POUSO", "T0");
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
    Jo F_2497;
    Jo Z_2498;
    double TAU_2499 = Double.NaN;
    Jo st_2500;
    Jo BA_2501;
    double INI_2502 = Double.NaN;
    double JU_2503 = Double.NaN;
    double T0_2504 = Double.NaN;
    double T1_2505 = Double.NaN;
    double FIM_2506 = Double.NaN;
    V3 E_2507;
    String HOLO_2508;
    String PEL_V_2512;
    String PEL_F_2513;
    Classe Pelicula_2514;
    double VC_2527 = Double.NaN;
    double ZI_2528 = Double.NaN;
    double PU_2529 = Double.NaN;
    double CAI_2530 = Double.NaN;
    Jo ARMA_2547;
    Jo SOCO_2548;
    Jo POUSO_2549;
    Object pal_2556;
    Object rai_2557;
    Object rai1_2558;
    Object cen_2559;
    Object cla_2560;
    Jo fer_2561;
    Jo pel_2562;
    Jo u_2563;
    Jo B2_2564;
    V3 mao_2565;
    V3 O_2566;
    V3 po_2567;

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
    }

    private static final class Q7101 {
        Object eu_;
        Object P_2569;
        Jo U_2570;
        Jo M_2571;
        Fn r_2572;
        Fn rr_2573;
        V3 D_2576;
        Arr LR_2577;
        Arr K_2579;
        V3 B_2586;
        V3 O1_2587;
        double tp_2588;
        Fn no1_2589;
    }

    private static final class Q7112 {
        Object eu_;
        Object t_2606;
        Object e_2607;
        Object P_2608;
        Jo U_2609;
        V3 D_2610;
        double q_2611;
        double f_2612;
        double ca_2613;
        boolean ol_2614;
        V3 p_2615;
        V3 c_2616;
        double x_2617;
        double s_2618;
        Jo a_2619;
        V3 m_2621;
        double g_2622;
        Arr gi_2623;
        double al_2624;
        double pe_2625;
    }

    V3 v_7088(double x_2494, double y_2495, double z_2496) {
return new V3(x_2494, y_2495, z_2496);
    }

    Jo holo_7095(Jo b_2510) {
final Mat m_2511 = (Mat) (p91.g(b_2510));
m_2511.fragmentShader = (String) (Js.texto((String) (Js.texto(m_2511.fragmentShader, "replace", new Object[]{"uniform float uVida", "uniform float uHolo,uCorta; uniform vec3 uHc,uHd; uniform float uVida"})), "replace", new Object[]{"o=vec4(neblina(", this.HOLO_2508}));
Js.nada((Jo) Js.assign(m_2511.uniforms, new Jo(F12, new Jo(F0, (Object) (0.)), new Jo(F0, (Object) (1000.)), new Jo(F0, this.v_7088(0., 0., 0.)), new Jo(F0, this.v_7088(0., 0., 1.)))));
Js.nada((Mat) Js.assign(m_2511, this.m_palco.ALFA_965));
m_2511.depthWrite = true;
Js.b(p92.p(m_2511, (Object) (true)));
return m_2511.uniforms;
    }

    V3 lug_7096(double q_2534) {
final double zs_2535 = this.ZI_2528 - (this.VC_2527 * (Math.min(q_2534, this.PU_2529 + this.CAI_2530)));
final double k_2536 = Math.max(0., (q_2534 - this.PU_2529) - this.CAI_2530);
final double z_2537 = zs_2535 - (1.5 * ((1. - (Js.exp((-k_2536) * 5.)))));
final double j_2538 = q_2534 - this.PU_2529;
return this.v_7088(0.35, ((j_2538 > 0.) && (j_2538 < this.CAI_2530)) ? ((7.1 * j_2538) - (((7.1 / this.CAI_2530) * j_2538) * j_2538)) : 0., z_2537);
    }

    V3 alvo_7097(Jo b_2551, double q_2552) {
final V3 p_2553 = this.lug_7096(q_2552);
final double j_2554 = q_2552 - this.PU_2529;
Jo s_2555 = this.m_palco.corre_6913(q_2552, 1.);
if ((j_2554 > (-0.05))) {
s_2555 = this.mist_7098(s_2555, this.ARMA_2547, this.m_mundo.su_6834((j_2554 + 0.05) / 0.2));
s_2555 = this.mist_7098(s_2555, this.SOCO_2548, this.m_mundo.su_6834((j_2554 - 0.44) / 0.26));
s_2555 = this.mist_7098(s_2555, this.POUSO_2549, this.m_mundo.su_6834((((j_2554 - this.CAI_2530) + 0.08)) / 0.1));
s_2555 = this.mist_7098(s_2555, this.m_comum.PARADO_282, this.m_mundo.su_6834((((j_2554 - this.CAI_2530) - 0.55)) / 0.6));
}
this.m_palco.pose_6911(b_2551, this.m_palco.um_6912(s_2555));
this.m_palco.poe_6910(b_2551, p_2553.x, p_2553.y, p_2553.z, Math.PI);
return p_2553;
    }

    Jo mist_7098(Jo a_2540, Jo b_2541, double u_2542) {
double dt0;
final Jo o_2543 = new Jo().copiaDe(a_2540);
for (String s8653 : Js.nomes(b_2541)) {
final String k_2544 = s8653;
Js.put(o_2543, k_2544, ((Js.get(b_2541, k_2544)) instanceof Arr) ? (((Arr) (Js.get(b_2541, k_2544))).map(((Fn) (eu7705, a7705) -> {
final Object x_2545 = Js.arg(a7705, 0);
final Object i_2546 = Js.arg(a7705, 1);
return (Object) (this.m_palco.mx_6903(Js.n(Js.get((Arr) (Js.get(a_2540, k_2544)), i_2546)), Js.n(x_2545), u_2542));
}))) : ((Object) (this.m_palco.mx_6903(!Double.isNaN((dt0 = Js.n(Js.get(a_2540, k_2544)))) ? dt0 : 0., Js.n(Js.get(b_2541, k_2544)), u_2542))));
}
return o_2543;
    }

    V3 path_7099(Object t_2568) {
return this.lug_7096(this.rel_7113(Js.n(t_2568)));
    }

    Arr depois_7100() {
return new Arr();
    }

    Object estado_7106(double t_2592, Jo e_2593) {
p93.pd(e_2593, 0.);
p94.pd(e_2593, 0.);
p95.pd(e_2593, 0.);
p96.pd(e_2593, 0.);
return null;
    }

    Jo camera_7107(double t_2594, Jo e_2595, double k_2596) {
final double a_2597 = (this.m_palco.lento_6904((t_2594 - this.INI_2502) / 0.9)) * ((1. - (this.m_palco.lento_6904((t_2594 - this.T1_2505) / 0.9))));
final double c_2598 = (this.m_palco.lento_6904((t_2594 - this.T0_2504) / 0.7)) * ((1. - (this.m_palco.lento_6904((((t_2594 - this.T1_2505) + 0.2)) / 0.9))));
final V3 p_2599 = this.lug_7096(this.rel_7113(t_2594));
return new Jo(F13, this.v_7088(0., 1.62, 0.), this.v_7088(0.35, 1.3 + ((0.8 * p_2599.y) * 0.8), Math.max(6.5, p_2599.z)), (Object) (4.2 + (k_2596 * ((((-0.5) * a_2597) - (0.5 * c_2598))))), (Object) (1.7 + ((k_2596 * 0.15) * a_2597)), (Object) (0.35), (Object) (1.), (Object) (70. + (k_2596 * (((((-5.) * a_2597) - (6. * c_2598)) + (7. * (((t_2594 > this.T0_2504) ? (Js.exp((-(t_2594 - this.T0_2504)) * 9.)) : 0.))))))));
    }

    Jo olhos_7108(Object t_2600) {
final V3 p_2601 = this.lug_7096(this.rel_7113(Js.n(t_2600)));
return new Jo(F14, this.v_7088(p_2601.x, 1.2 + (p_2601.y * 0.8), Math.max(p_2601.z, 6.)));
    }

    Jo contra_7109(double t_2602) {
final V3 p_2603 = this.lug_7096(this.rel_7113(t_2602));
return new Jo(F15, p_2603, (Object) (1.), this.v_7088(0., 1.6, 0.), (Object) (3.6), (Object) (1.3), (Object) (0.3), (Object) (1.), (Object) (68.));
    }

    V3 foco_7110(Object t_2604) {
return (this.lug_7096(this.rel_7113(Js.n(t_2604)))).add(this.v_7088(0., 1., 0.));
    }

    double tremor_7111(double t_2605) {
return (t_2605 > this.T0_2504) ? (0.05 * (Js.exp((-(t_2605 - this.T0_2504)) * 12.))) : (0.005 * (this.m_mundo.su_6834((t_2605 - this.INI_2502) / 0.5)));
    }

    double rel_7113(double t_2532) {
return (t_2532 < this.T0_2504) ? t_2532 : ((t_2532 < this.T1_2505) ? this.T0_2504 : ((this.T0_2504 + t_2532) - this.T1_2505));
    }

    double M0_7114(double x_2627, double z_2628) {
return this.m_mundo.chao_6836(Math.floor(x_2627), z_2628);
    }

    private Object monta_7101_1(final Q7101 q7101) {

q7101.U_2570 = (Jo) (p28.g(q7101.P_2569));
q7101.M_2571 = (Jo) (p29.g(q7101.P_2569));
q7101.r_2572 = this.m_mundo.semente_6832((Object) (733.));
q7101.rr_2573 = ((Fn) (eu7102, a7102) -> {
final Object a_2574 = Js.arg(a7102, 0);
final Object b_2575 = Js.arg(a7102, 1);
return Js.soma(a_2574, (Object) ((((Js.n(b_2575)) - (Js.n(a_2574)))) * (Js.n(Js.ch(q7101.r_2572)))));
});
this.m_golpes_fim.lugar_7012(q7101.U_2570);
p32.pd((Jo) (p31.g(((Mat) (p30.g(this.m_palco.dono_816))).uniforms)), 0.12);
this.u_2563 = this.holo_7095(this.m_palco.inim_817);
this.pel_2562 = Js.novo(this.Pelicula_2514, this.m_palco.inim_817, this.u_2563);
this.B2_2564 = this.m_palco.gente_6921(p35.g((Jo) (p34.g(((Mat) (p33.g(this.m_palco.inim_817))).uniforms))), 4., (Object) null);
if ((Js.b(p36.g(this.m_palco.estado_796)))) {
this.m_palco.clipe_6909(this.m_palco.dono_816, "db.mao_alto", (Object) (40.), (Object) null);
} else {
this.m_palco.pose_6911(this.m_palco.dono_816, (Jo) (p37.c(this.m_poses.PosesFim_607, (Object) (26.))));
}
this.m_palco.poe_6910(this.m_palco.dono_816, 0., 0., 0., 0.);
this.mao_2565 = this.m_palco.naMao_6915(this.m_palco.dono_816, "armR", (Object) (0.), (Object) (-11.), (Object) (0.));
this.O_2566 = (this.mao_2565.clone()).add(this.v_7088(0., 0.1, 0.22));
q7101.D_2576 = (((this.lug_7096(this.T0_2504)).add(this.v_7088(0., 1., 0.))).sub(this.O_2566)).normalize();
Js.nada((V3) (p38.p(q7101.eu_, q7101.D_2576)));
this.pal_2556 = Js.novo(this.m_golpes_fim.Runa_1275, q7101.P_2569, (Object) (5.), new Jo(F6, (Object) (10.), (Object) (0.008), (Object) (1.), (Object) (1.)));
q7101.LR_2577 = this.m_golpes_fim.coroa_7008(q7101.r_2572, new Jo(F7, this.O_2566, q7101.D_2576, (Object) (0.4), (Object) (this.JU_2503), (Object) (this.T0_2504 + 0.1), (Object) (0.045), (Object) (0.0062), (Object) (0.)));
q7101.LR_2577.forEach(((Fn) (eu7103, a7103) -> {
double dt0;
final Object l_2578 = Js.arg(a7103, 0);
p40.pd(l_2578, ((!Double.isNaN((dt0 = p39.d(l_2578))) ? dt0 : 1.)) * 1.35);
return null;
}));
this.rai_2557 = Js.novo(this.m_golpes_fim.Raios_1325, q7101.P_2569, q7101.LR_2577);
q7101.K_2579 = new Arr();
this.po_2567 = this.lug_7096(this.T0_2504);
{
double i_2580 = 0.;
for (; (i_2580 < 70.); i_2580 = i_2580 + 1.) {
final double a_2581 = (Js.n(Js.ch(q7101.r_2572))) * this.TAU_2499;
final double R0_2582 = Js.n(Js.ch(q7101.rr_2573, (Object) (0.45), (Object) (1.1)));
final V3 p_2583 = (this.O_2566.clone()).add(this.v_7088((Js.cos(a_2581)) * R0_2582, (Js.sin(a_2581)) * R0_2582, Js.n(Js.ch(q7101.rr_2573, (Object) (-0.2), (Object) (0.7)))));
q7101.K_2579.push(new Jo(F8, p_2583, (((this.O_2566.clone()).sub(p_2583)).multiplyScalar(2.5)).add(this.v_7088(-(Js.sin(a_2581)), Js.cos(a_2581), 0.)), (Object) (Js.n(Js.ch(q7101.rr_2573, (Object) (0.006), (Object) (0.015)))), (Object) ((this.INI_2502 + 0.1) + (1.1 * (Js.n(Js.ch(q7101.r_2572))))), (Object) (0.4), (Object) (0.)));
}
}
return Js.SEGUE;
    }

    private Object monta_7101_2(final Q7101 q7101) {

{
double i_2584 = 0.;
for (; (i_2584 < 60.); i_2584 = i_2584 + 1.) {
q7101.K_2579.push(new Jo(F8, (this.po_2567.clone()).add(this.v_7088(Js.n(Js.ch(q7101.rr_2573, (Object) (-0.35), (Object) (0.35))), Js.n(Js.ch(q7101.rr_2573, (Object) (0.1), (Object) (1.8))), Js.n(Js.ch(q7101.rr_2573, (Object) (-0.2), (Object) (0.2))))), (this.m_golpes_fim.cone_7010(q7101.r_2572, q7101.D_2576, 1.1)).multiplyScalar(Js.n(Js.ch(q7101.rr_2573, (Object) (2.), (Object) (9.)))), (Object) (Js.n(Js.ch(q7101.rr_2573, (Object) (0.01), (Object) (0.03)))), (Object) (this.T0_2504 + (0.02 * (Js.n(Js.ch(q7101.r_2572))))), (Object) (Js.n(Js.ch(q7101.rr_2573, (Object) (0.25), (Object) (0.6)))), (Object) (2.)));
}
}
{
double i_2585 = 0.;
for (; (i_2585 < 90.); i_2585 = i_2585 + 1.) {
q7101.K_2579.push(new Jo(F8, (this.po_2567.clone()).add(this.v_7088(Js.n(Js.ch(q7101.rr_2573, (Object) (-0.4), (Object) (0.4))), Js.n(Js.ch(q7101.rr_2573, (Object) (0.), (Object) (1.9))), Js.n(Js.ch(q7101.rr_2573, (Object) (-0.3), (Object) (0.3))))), this.v_7088(Js.n(Js.ch(q7101.rr_2573, (Object) (-3.), (Object) (3.))), Js.n(Js.ch(q7101.rr_2573, (Object) (-1.), (Object) (4.))), Js.n(Js.ch(q7101.rr_2573, (Object) (-3.), (Object) (3.)))), (Object) (Js.n(Js.ch(q7101.rr_2573, (Object) (0.01), (Object) (0.03)))), (Object) (this.T1_2505 + (0.12 * (Js.n(Js.ch(q7101.r_2572))))), (Object) (Js.n(Js.ch(q7101.rr_2573, (Object) (0.3), (Object) (0.8)))), (Object) (5.)));
}
}
this.cen_2559 = Js.novo(this.m_golpes_fim.Centelhas_1476, q7101.P_2569, q7101.K_2579);
this.cla_2560 = Js.novo(this.m_golpes_fim.Claroes_1483, q7101.P_2569, new Arr(new Jo(F9, this.O_2566, (Object) (0.7), (Object) (this.T0_2504 - 0.01), (Object) (0.16), (Object) (0.9)), new Jo(F9, (this.po_2567.clone()).add(this.v_7088(0., 1., 0.)), (Object) (1.9), (Object) (this.T0_2504), (Object) (0.2), (Object) (0.8))));
q7101.B_2586 = this.m_palco.naMao_6915(this.m_palco.dono_816, "armR", (Object) (0.), (Object) (-3.), (Object) (0.));
if ((Js.b(p41.g(this.m_palco.estado_796)))) {
this.m_palco.clipe_6909(this.m_palco.dono_816, "db.palma_dir", (Object) (20.), (Object) (1.));
} else {
this.m_palco.pose_6911(this.m_palco.dono_816, (Jo) (p42.c(this.m_poses.PosesFim_607, (Object) (this.T0_2504 * 20.))));
}
this.m_palco.poe_6910(this.m_palco.dono_816, 0., 0., 0., 0.);
q7101.O1_2587 = ((this.m_palco.naMao_6915(this.m_palco.dono_816, "armR", (Object) (0.), (Object) (-11.), (Object) (0.))).clone()).add(this.v_7088(-0.22, -0.06, 0.75));
q7101.tp_2588 = ((this.T1_2505 + this.PU_2529) + this.CAI_2530) - this.T0_2504;
q7101.no1_2589 = ((Fn) (eu7104, a7104) -> {
final Object p_2590 = Js.arg(a7104, 0);
return ((((V3) (p43.c(p_2590))).sub(this.O_2566)).multiplyScalar(0.6)).add(q7101.O1_2587);
});
this.rai1_2558 = Js.novo(this.m_golpes_fim.Raios_1325, q7101.P_2569, q7101.LR_2577.map(((Fn) (eu7105, a7105) -> {
final Object l_2591 = Js.arg(a7105, 0);
return (new Jo().copiaDe(l_2591).com("a", (V3) (Js.ch(q7101.no1_2589, (V3) (p44.g(l_2591))))).com("b", (V3) (Js.ch(q7101.no1_2589, (V3) (p45.g(l_2591))))).com("px", (Object) ((p46.d(l_2591)) * 0.7)).com("arco", (Object) ((p47.d(l_2591)) * 0.6)));
})), (Object) (2.6));
return Js.SEGUE;
    }

    private Object monta_7101_3(final Q7101 q7101) {

this.fer_2561 = this.m_golpes_pretos.mao_7029((Jo) (q7101.P_2569), new Jo(F10, this.O_2566, q7101.B_2586, q7101.O1_2587, q7101.D_2576, this.po_2567, this.lug_7096(this.PU_2529 + this.CAI_2530), (Object) (q7101.tp_2588), (Object) (this.INI_2502), (Object) (this.T0_2504), (Object) (this.T1_2505), (Object) (this.FIM_2506)));
return Js.SEGUE;
    }

    private Object quadro_7112_1(final Q7112 q7112) {

q7112.U_2609 = (Jo) (p48.g(q7112.P_2608));
q7112.D_2610 = (V3) (p49.g(q7112.eu_));
q7112.q_2611 = (Js.n(q7112.t_2606)) - this.T0_2504;
q7112.f_2612 = (q7112.q_2611 < 0.) ? 0. : ((this.m_palco.eo_6905(q7112.q_2611 / 0.2, (Object) (2.))) * ((1. - (this.m_mundo.su_6834((((Js.n(q7112.t_2606)) - this.T1_2505)) / 0.3)))));
q7112.ca_2613 = this.m_mundo.su_6834((((Js.n(q7112.t_2606)) - this.INI_2502)) / 0.45);
q7112.ol_2614 = Js.eq((String) (p50.g(this.st_2500)), "olhos");
if (!((Js.b(p51.g(this.m_palco.estado_796))))) {
this.m_palco.pose_6911(this.m_palco.dono_816, (Jo) (p52.c(this.m_poses.PosesFim_607, (Object) ((Js.n(((q7112.ol_2614 && (q7112.q_2611 < 0.)) ? ((Object) (Math.max(Js.n(q7112.t_2606), (Math.min(1., (Js.n(q7112.t_2606)) / this.JU_2503)) * this.T0_2504))) : q7112.t_2606))) * 20.))));
} else {
this.m_palco.clipe_6909(this.m_palco.dono_816, ((q7112.q_2611 < 0.) && !(q7112.ol_2614)) ? ("db.mao_alto") : ("db.palma_dir"), (Object) ((q7112.q_2611 < 0.) ? (Math.min((((Js.n(q7112.t_2606)) - this.INI_2502)) * 44., q7112.ol_2614 ? 20. : 40.)) : 24.), (Object) ((q7112.q_2611 < 0.) ? (this.m_mundo.su_6834((((Js.n(q7112.t_2606)) - this.INI_2502)) / 0.25)) : (1. - (this.m_mundo.su_6834(((((Js.n(q7112.t_2606)) - this.T0_2504) - 0.9)) / 0.6)))));
}
this.m_palco.poe_6910(this.m_palco.dono_816, 0., 0., 0., 0.);
q7112.p_2615 = this.alvo_7097(this.m_palco.inim_817, this.rel_7113(Js.n(q7112.t_2606)));
q7112.c_2616 = (q7112.p_2615.clone()).add(this.v_7088(0., 1., 0.));
p54.pd((Jo) (p53.g(this.u_2563)), q7112.f_2612);
Js.nada(((V3) (p56.g((Jo) (p55.g(this.u_2563))))).copy(q7112.c_2616));
Js.nada(((V3) (p58.g((Jo) (p57.g(this.u_2563))))).copy(q7112.D_2610));
p59.c(this.pel_2562, (Object) (q7112.f_2612 * ((0.92 + (0.08 * (Js.sin((Js.n(q7112.t_2606)) * 9.)))))));
{
q7112.x_2617 = (-11.) + (6.6 * (Math.min(Js.n(q7112.t_2606), 2.5)));
q7112.s_2618 = this.m_mundo.su_6834((((Js.n(q7112.t_2606)) - 2.5)) / 0.35);
q7112.a_2619 = this.m_palco.corre_6913(Js.n(q7112.t_2606), 1. - q7112.s_2618);
this.m_palco.pose_6911(this.B2_2564, this.m_palco.um_6912(q7112.a_2619));
this.m_palco.poe_6910(this.B2_2564, q7112.x_2617, this.M0_7114(q7112.x_2617, 17.), 17., this.m_palco.mx_6903(Math.PI / 2., Math.PI * 1.06, q7112.s_2618));
if ((q7112.s_2618 > 0.)) {
this.m_palco.olha_6914(this.B2_2564, q7112.c_2616, 0.8 * q7112.s_2618);
}
}
q7112.m_2621 = this.m_palco.naMao_6915(this.m_palco.dono_816, "armR", (Object) (0.), (Object) (-11.), (Object) (0.));
if (q7112.ol_2614) {
q7112.m_2621.add(this.v_7088(-0.22, -0.06, 0.75));
} else {
q7112.m_2621.add(this.v_7088(0., (q7112.q_2611 < 0.) ? 0.1 : 0.04, 0.22));
}
q7112.g_2622 = Math.min(Js.n(q7112.t_2606), this.T0_2504);
q7112.gi_2623 = new Arr((Object) (q7112.g_2622 * 0.9), (Object) ((-q7112.g_2622) * 1.3), (Object) (q7112.g_2622 * 1.9), (Object) ((-q7112.g_2622) * 0.7));
q7112.al_2624 = 0.05;
q7112.pe_2625 = q7112.ol_2614 ? 0.6 : 1.;
return Js.SEGUE;
    }

    private Object quadro_7112_2(final Q7112 q7112) {

p60.c(this.pal_2556, ((Js.n(q7112.t_2606)) < this.INI_2502) ? ((Jo) null) : (new Jo(F11, q7112.m_2621, q7112.D_2610, (Object) ((0.4 * q7112.pe_2625) * ((1. + (0.22 * (((q7112.q_2611 > 0.) ? (Js.exp((-q7112.q_2611) * 10.)) : 0.)))))), (Js.b(p61.d(this.st_2500))) ? ((new Arr((Object) (0.), (Object) (0.07), (Object) (0.14), (Object) (0.2))).map(((Fn) (eu7115, a7115) -> {
final Object x_2626 = Js.arg(a7115, 0);
return (Object) (this.m_mundo.su_6834((((((Js.n(q7112.t_2606)) - this.JU_2503) + 0.06) - (Js.n(x_2626)))) / 0.24));
}))) : (new Arr((Object) (this.m_mundo.su_6834((((Js.n(q7112.t_2606)) - this.INI_2502)) / 0.4)), (Object) (this.m_mundo.su_6834(((((Js.n(q7112.t_2606)) - this.INI_2502) - 0.15)) / 0.4)), (Object) (this.m_mundo.su_6834(((((Js.n(q7112.t_2606)) - this.INI_2502) - 0.3)) / 0.35)), (Object) (this.m_mundo.su_6834(((((Js.n(q7112.t_2606)) - this.INI_2502) - 0.42)) / 0.3)))), q7112.gi_2623, new Arr((Object) (0.), (Object) (q7112.al_2624), (Object) (q7112.al_2624 * 2.), (Object) (q7112.al_2624 * 3.)), (Object) ((1.25 + ((((Js.b(p62.d(this.st_2500))) && ((Js.n(q7112.t_2606)) > this.JU_2503)) ? (0.8 * (Js.exp((-(((Js.n(q7112.t_2606)) - this.JU_2503))) * 7.))) : 0.))) + (((q7112.q_2611 > 0.) ? (1.1 * (Js.exp((-q7112.q_2611) * 7.))) : (0.12 * (Js.sin((Js.n(q7112.t_2606)) * 11.)))))), (Object) ((q7112.q_2611 > 0.) ? (q7112.q_2611 / 0.2) : (((((Js.n(q7112.t_2606)) - this.INI_2502)) % 0.7) / 0.5)), (Object) ((this.m_mundo.su_6834((q7112.q_2611 - 0.12) / 0.75)) * 0.999), (Object) (q7112.ol_2614 ? 0. : 1.))));
p63.c((q7112.ol_2614 ? this.rai1_2558 : this.rai_2557), q7112.t_2606);
Js.nada(((Mesh) (p64.g((q7112.ol_2614 ? this.rai_2557 : this.rai1_2558)))).visible = false);
p65.c(this.cen_2559, q7112.t_2606);
p66.c(this.cla_2560, q7112.t_2606);
p67.c(this.fer_2561, q7112.t_2606, (Object) (q7112.ol_2614));
p69.pd((Jo) (p68.g(q7112.U_2609)), 1.);
Js.nada(((V4) (((Arr) (p71.g((Jo) (p70.g(q7112.U_2609))))).get(0.))).set(q7112.m_2621.x, q7112.m_2621.y, q7112.m_2621.z + 0.2, (0.24 * q7112.ca_2613) * (((q7112.q_2611 < 0.) ? 1. : (Js.exp((-q7112.q_2611) * 4.))))));
Js.n(((Arr) (p73.g((Jo) (p72.g(q7112.U_2609))))).put(0., (Object) (3.)));
p75.pd((Jo) (p74.g(q7112.U_2609)), 0.);
Js.nada((((V3) (p77.g((Jo) (p76.g(q7112.U_2609))))).copy(q7112.m_2621)).add(this.v_7088(0., 0., 0.3)));
p79.pd((Jo) (p78.g(q7112.U_2609)), 0.4);
p81.pd((Jo) (p80.g(q7112.U_2609)), 5.);
p83.pd((Jo) (p82.g(q7112.U_2609)), (0.05 * q7112.ca_2613) * (((q7112.q_2611 < 0.) ? 1. : (Js.exp((-q7112.q_2611) * 4.)))));
Js.nada((((V3) (p85.g((Jo) (p84.g(q7112.U_2609))))).copy(q7112.c_2616)).add(this.v_7088(0., -0.3, 0.)));
p87.pd((Jo) (p86.g(q7112.U_2609)), 4.5);
p89.pd((Jo) (p88.g(q7112.U_2609)), (q7112.f_2612 * ((0.13 + (0.015 * (Js.sin((Js.n(q7112.t_2606)) * 13.)))))) + (((q7112.q_2611 > 0.) ? (0.5 * (Js.exp((-q7112.q_2611) * 9.))) : 0.)));
if (((q7112.q_2611 > 0.) && (q7112.q_2611 < 0.28))) {
this.m_palco.f_6929(q7112.c_2616, 2.6, 0.45 * ((1. - (q7112.q_2611 / 0.28))), 2., (Object) ((this.m_palco.eo_6905(q7112.q_2611 / 0.28, (Object) (2.))) * 0.95), (Object) (0.2));
}
return Js.SEGUE;
    }

    private Object quadro_7112_3(final Q7112 q7112) {

if ((Js.eq((String) (p90.g(this.st_2500)), "contra"))) {
this.m_palco.f_6933(new Arr((Object) (0.04), (Object) (0.42), (Object) (0.12)), 0.55 * q7112.f_2612);
}
return Js.SEGUE;
    }

    private void inicio0() {
{
this.F_2497 = this.m_golpes_fim.Fim_1500;
this.Z_2498 = this.m_golpes_glsl.G_1193;
this.TAU_2499 = Math.PI * 2.;
this.st_2500 = this.m_palco.estado_796;
this.BA_2501 = this.m_comum.BASE_284;
}
{
this.INI_2502 = 0.2;
this.JU_2503 = 0.78;
this.T0_2504 = 1.5;
this.T1_2505 = 6.5;
this.FIM_2506 = 8.8;
this.E_2507 = this.v_7088(0., 0., 1.);
}
{
this.HOLO_2508 = "if(uHolo>.003){ float co=uCorta+(h1(floor(vW*16.))-.5)*.12-vW.y; if(co<0.) discard; float cx=exp(-co*7.)*step(uCorta,900.); float s=dot(vW-uHc,uHd)*.5+.5, fr=uHolo*1.3-s, k=ss(0.,.10,fr), be=uHolo<.999?exp(-abs(fr-.04)*16.):0.; vec3 vi=normalize(uCam-vW); float fz=pow(clamp(1.-abs(dot(n,vi)),0.,1.),1.6), lu=dot(t.rgb,vec3(.30,.55,.15));\n float li=ss(.30,.62,abs(fract(vW.y*19.-uT*1.3)-.5)*2.), fx=exp(-abs(fract(vW.y*.42-uT*.30)-.5)*16.), pi=.97+.03*sin(uT*37.); float h=(.10+.80*lu*lu+.28*fz)*(.56+.44*li)*pi+.16*fx+.75*cx;\n vec3 g=mix(vec3(.006,.075,.030),vec3(.045,.62,.15),ss(.05,.50,h)); g=mix(g,vec3(.62,1.25,.58),ss(.55,1.15,h)); g+=vec3(.5,1.3,.5)*be*1.2; c=mix(c,g,k); float a=mix(1.,.46+.24*li+.28*fz+.12*fx+.5*cx,k); a=min(a,1.); o=vec4(mix(neblina(c,vW,1.),c,k)*a,a); return; }\n o=vec4(neblina(";
}
{
this.PEL_V_2512 = ((String) (p6.g(this.Z_2498))) + ("uniform vec3 uCx,uHc,uHd; uniform float uGr,uF; out vec3 vO,vW,vN; out float vS; void main(){ vec3 w0=(modelMatrix*vec4(position,1.)).xyz; float n=gn(w0*3.1+vec3(0.,-uT*2.6,uT*.8))*.7+gn(w0*7.-vec3(0.,uT*4.2,0.))*.5; vec3 p=position+normalize(position-uCx+1e-4)*max(uGr*(1.+(CAPA==1?1.15:.35)*n),0.); vec4 w=modelMatrix*vec4(p,1.); vO=position; vW=w.xyz; vS=dot(w0-uHc,uHd)*.5+.5; vN=normalize(mat3(modelMatrix)*normal); gl_Position=projectionMatrix*viewMatrix*w; }");
}
{
this.PEL_F_2513 = ((String) (p7.g(this.Z_2498))) + ("uniform float uHolo,uF,uCorta; in vec3 vO,vW,vN; in float vS; out vec4 o; void main(){ if(vW.y>uCorta) discard; float k=ss(0.,.12,uHolo*1.3-vS)*uF; if(k<.01) discard; vec3 g=floor(vW*30.)/30.;\n#if CAPA==1\n float n=gn(g*vec3(3.4,2.,3.4)+vec3(0.,-uT*2.8,0.))*.9+gn(g*7.5+vec3(uT*.8,-uT*4.2,0.))*.5; float a=ss(-.28,.14,n+.22)*k; o=vec4(en(.36+.34*n)*a,a*.9);\n#else\n vec3 q=g*vec3(2.1,1.5,2.1); q+=.45*vec3(gn(q*.9+vec3(0.,-uT*.5,3.)),gn(q*.9+vec3(7.,-uT*.4,0.)),gn(q*.9+vec3(1.,-uT*.5,11.))); float n=gn(q+vec3(0.,-uT*.75,0.)), m=gn(q*2.3+vec3(4.,-uT*1.3,0.)); float veio=pow(max(1.-abs(n)*11.,0.),1.7)+.5*pow(max(1.-abs(m)*16.,0.),1.6); float fz=pow(clamp(1.-abs(dot(normalize(vN),normalize(uCam-vW))),0.,1.),1.8); // as dobras do filme andam pra cima, como óleo na água\n float a=clamp(.05+.55*veio+.28*fz,0.,1.)*k; o=vec4(en(.30+.44*veio)*a,a*.6);\n#endif\n }");
}
    }

    private void inicio1() {
{
this.Pelicula_2514 = new Classe(null)
.faz(((Fn) (eu7089, a7089) -> {
final Object b_2515 = Js.arg(a7089, 0);
final Object u_2516 = Js.arg(a7089, 1);
Js.nada((Arr) (p8.p(eu7089, new Arr())));
Js.nada((Jo) (p9.p(eu7089, new Jo(F0, (Object) (0.)))));
for (String s8579 : Js.nomes((Jo) (p10.g(b_2515)))) {
final String k_2517 = s8579;
final Mesh m_2518 = (Mesh) ((((O3) (Js.get((Jo) (p11.g(b_2515)), k_2517))).children).get(0.));
m_2518.geometry.computeBoundingBox();
final V3 c_2519 = (V3) (p12.c(m_2518.geometry.boundingBox, this.v_7088(0., 0., 0.)));
{
final Arr l8580 = new Arr(new Arr((Object) (1.), (Object) (1.5), (Object) (Tc.FrontSide), (Object) (6.)), new Arr((Object) (0.), (Object) (0.55), (Object) (Tc.BackSide), (Object) (7.)));
for (int i8580 = 0; i8580 < l8580.n; i8580++) {
final Object d8581 = l8580.a[i8580];
final double capa_2520 = Js.n(Js.get(d8581, 0.));
final double gr_2521 = Js.n(Js.get(d8581, 1.));
final double lado_2522 = Js.n(Js.get(d8581, 2.));
final double ord_2523 = Js.n(Js.get(d8581, 3.));
final Mesh q_2524 = new Mesh(m_2518.geometry, this.m_fx.mat_6894(new Jo().com("vertexShader", ("#define CAPA " + Js.s(capa_2520) + "\n") + this.PEL_V_2512).com("fragmentShader", ("#define CAPA " + Js.s(capa_2520) + "\n") + this.PEL_F_2513).com("uniforms", new Jo(F1, new Jo(F0, c_2519), new Jo(F0, (Object) (gr_2521)), (Jo) (p13.g(eu7089)), (Jo) (p14.g(u_2516)), (Jo) (p15.g(u_2516)), (Jo) (p16.g(u_2516)), (Jo) (p17.g(u_2516)))).com("side", (Object) (lado_2522)).copiaDe(this.m_palco.ALFA_965)));
q_2524.frustumCulled = false;
q_2524.renderOrder = ord_2523;
q_2524.visible = false;
Js.nada(((O3) (Js.get((Jo) (p18.g(b_2515)), k_2517))).add(q_2524));
Js.nada(((Arr) (p19.g(eu7089))).push(q_2524));
}
}
}
return null;
}))
.m("em", ((Fn) (eu7093, a7093) -> {
final Object f_2525 = Js.arg(a7093, 0);
p21.p((Jo) (p20.g(eu7093)), f_2525);
Js.nada(((Arr) (p22.g(eu7093))).forEach(((Fn) (eu7094, a7094) -> {
final Object q_2526 = Js.arg(a7094, 0);
return (Object) (Js.b(p23.p(q_2526, (Object) ((Js.n(f_2525)) > 0.01))));
})));
return null;
}));
}
{
this.VC_2527 = 7.4;
this.ZI_2528 = 18.4;
this.PU_2529 = 1.02;
this.CAI_2530 = 0.86;
}
{
this.ARMA_2547 = new Jo().copiaDe(this.BA_2501).com("hip", new Arr((Object) (0.), (Object) (12.2), (Object) (0.))).com("lean", (Object) (-4.)).com("cy", (Object) (34.)).com("ra", new Arr((Object) (34.), (Object) (58.))).com("la", new Arr((Object) (-14.), (Object) (8.))).com("hp", (Object) (-6.)).com("fr", new Arr((Object) (-2.3), (Object) (3.4), (Object) (-5.6))).com("fl", new Arr((Object) (2.3), (Object) (5.6), (Object) (4.6)));
this.SOCO_2548 = new Jo().copiaDe(this.BA_2501).com("hip", new Arr((Object) (0.), (Object) (12.), (Object) (0.))).com("lean", (Object) (20.)).com("cy", (Object) (-26.)).com("ra", new Arr((Object) (-6.), (Object) (2.))).com("la", new Arr((Object) (-62.), (Object) (-34.))).com("hp", (Object) (-14.)).com("fr", new Arr((Object) (-2.3), (Object) (4.6), (Object) (4.2))).com("fl", new Arr((Object) (2.3), (Object) (2.6), (Object) (-6.4)));
this.POUSO_2549 = new Jo().copiaDe(this.BA_2501).com("hip", new Arr((Object) (0.), (Object) (8.6), (Object) (0.))).com("lean", (Object) (30.)).com("cy", (Object) (-20.)).com("ra", new Arr((Object) (10.), (Object) (-52.))).com("la", new Arr((Object) (-50.), (Object) (-40.))).com("hp", (Object) (-6.)).com("fr", new Arr((Object) (-2.8), (Object) (0.), (Object) (4.4))).com("fl", new Arr((Object) (2.8), (Object) (0.), (Object) (-5.)));
}
{
Js.nada((Jo) (p24.p(this.F_2497, new Jo(F2, ((Fn) (e_, a_) -> this.holo_7095((Jo) (Js.arg(a_, 0)))), this.Pelicula_2514, ((Fn) (e_, a_) -> this.lug_7096(Js.n(Js.arg(a_, 0)))), ((Fn) (e_, a_) -> this.alvo_7097((Jo) (Js.arg(a_, 0)),Js.n(Js.arg(a_, 1)))), ((Fn) (e_, a_) -> this.mist_7098((Jo) (Js.arg(a_, 0)),(Jo) (Js.arg(a_, 1)),Js.n(Js.arg(a_, 2)))), this.POUSO_2549, (Object) (this.T0_2504)))));
}
    }

    private void inicio2() {
{
Js.n(p25.c(this.m_palco.Golpes_798, new Jo().copiaDe((Jo) (p26.g(this.F_2497))).com("id", "congela").com("junta", new Jo(F3, "R", (Object) (0.38), (Object) (this.JU_2503), (Object) (this.T0_2504 + 0.8))).com("nome", "Congelar o tick").com("tecla", "X, segura e solta").com("mapa", "fim").com("fog", new Arr((Object) (120.), (Object) (230.))).com("rival", new Jo(F4, "alvo", ((Fn) (e_, a_) -> this.path_7099(Js.arg(a_, 0))))).com("FIM", (Object) (this.FIM_2506)).com("ceuU", this.m_golpes_fim.ceuU_7011()).com("volU", this.m_golpes_poeira.u_6951()).com("vol", (String) (p27.g(this.m_golpes_poeira.PoeiraAnel_1173))).com("bloom", (Object) (0.34)).com("semCeu", (Object) (1.)).com("marcas", new Arr(new Arr((Object) (this.INI_2502), "Segura o X"), new Arr((Object) (this.T0_2504), "Solta: congela"), new Arr((Object) (this.T1_2505), "O tick volta"))).com("aquece", new Arr((Object) (1.), (Object) (this.T0_2504 + 0.06), (Object) (3.))).com("sons", new Arr(new Arr("x_segura", (Object) (this.INI_2502), (Object) (1.), (Object) (this.T0_2504), (Object) (1.3)), new Arr("x_congela", (Object) (this.T0_2504 - 0.005), (Object) (1.)), new Arr("x_preso", (Object) (this.T0_2504 + 0.4), (Object) (1.), (Object) (this.T1_2505)), new Arr("x_volta", (Object) (this.T1_2505 - 0.1), (Object) (1.)))).com("nota", new Jo(F5, "Segurando o X, ele ergue o braço e a runa se escreve na mão. Quando solta, quem está na mira para no tick em que estava: no meio do pulo, com o soco armado. Só ele para, o outro continua correndo. O corpo vira holograma verde com uma película que escorre por cima e treme na beirada. Quando o tempo acaba, o tick volta do mesmo ponto e o golpe dele termina.")).com("depois", ((Fn) (e_, a_) -> this.depois_7100())).com("monta", ((Fn) (eu7101, a7101) -> {
final Q7101 q7101 = new Q7101();
q7101.eu_ = eu7101;
q7101.P_2569 = Js.arg(a7101, 0);
this.monta_7101_1(q7101);
this.monta_7101_2(q7101);
this.monta_7101_3(q7101);
return null;
})).com("estado", ((Fn) (e_, a_) -> this.estado_7106(Js.n(Js.arg(a_, 0)),(Jo) (Js.arg(a_, 1))))).com("camera", ((Fn) (e_, a_) -> this.camera_7107(Js.n(Js.arg(a_, 0)),(Jo) (Js.arg(a_, 1)),Js.n(Js.arg(a_, 2))))).com("olhos", ((Fn) (e_, a_) -> this.olhos_7108(Js.arg(a_, 0)))).com("contra", ((Fn) (e_, a_) -> this.contra_7109(Js.n(Js.arg(a_, 0))))).com("orbL", new Arr((Object) (2.3), (Object) (0.1), (Object) (5.2))).com("foco", ((Fn) (e_, a_) -> this.foco_7110(Js.arg(a_, 0)))).com("tremor", ((Fn) (e_, a_) -> (Object) (this.tremor_7111(Js.n(Js.arg(a_, 0)))))).com("quadro", ((Fn) (eu7112, a7112) -> {
final Q7112 q7112 = new Q7112();
q7112.eu_ = eu7112;
q7112.t_2606 = Js.arg(a7112, 0);
q7112.e_2607 = Js.arg(a7112, 1);
q7112.P_2608 = Js.arg(a7112, 2);
this.quadro_7112_1(q7112);
this.quadro_7112_2(q7112);
this.quadro_7112_3(q7112);
return null;
}))));
}
    }
}
