// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.rdama;

import com.starkinhon.poderes.teatro.*;

@SuppressWarnings({"unused", "RedundantCast", "unchecked"})
public final class Golpes_z {
    Palco m_palco;
    Golpes_pecas m_golpes_pecas;
    Golpes_vidro m_golpes_vidro;
    Golpes_dama m_golpes_dama;
    Mundo m_mundo;
    Poses m_poses;
    Comum m_comum;
    private static final Ps p1 = new Ps("su");
    private static final Ps p2 = new Ps("cl");
    private static final Ps p3 = new Ps("mx");
    private static final Ps p4 = new Ps("eo");
    private static final Ps p5 = new Ps("lento");
    private static final Ps p6 = new Ps("v");
    private static final Ps p7 = new Ps("TAU");
    private static final Ps p8 = new Ps("push");
    private static final Ps p9 = new Ps("comum");
    private static final Ps p10 = new Ps("U");
    private static final Ps p11 = new Ps("M");
    private static final Ps p12 = new Ps("z");
    private static final Ps p13 = new Ps("gy");
    private static final Ps p14 = new Ps("yaw");
    private static final Ps p15 = new Ps("fase");
    private static final Ps p16 = new Ps("frente");
    private static final Ps p17 = new Ps("p");
    private static final Ps p18 = new Ps("U");
    private static final Ps p19 = new Ps("ver");
    private static final Ps p20 = new Ps("velha");
    private static final Ps p21 = new Ps("th");
    private static final Ps p22 = new Ps("em");
    private static final Ps p23 = new Ps("limpo");
    private static final Ps p24 = new Ps("limpo");
    private static final Ps p25 = new Ps("corpo");
    private static final Ps p26 = new Ps("q");
    private static final Ps p27 = new Ps("uLarg");
    private static final Ps p28 = new Ps("value");
    private static final Ps p29 = new Ps("em");
    private static final Ps p30 = new Ps("em");
    private static final Ps p31 = new Ps("em");
    private static final Ps p32 = new Ps("em");
    private static final Ps p33 = new Ps("em");
    private static final Ps p34 = new Ps("em");
    private static final Ps p35 = new Ps("uDark");
    private static final Ps p36 = new Ps("value");
    private static final Ps p37 = new Ps("uBola");
    private static final Ps p38 = new Ps("value");
    private static final Ps p39 = new Ps("uBr");
    private static final Ps p40 = new Ps("value");
    private static final Ps p41 = new Ps("uAlc");
    private static final Ps p42 = new Ps("value");
    private static final Ps p43 = new Ps("uLuz");
    private static final Ps p44 = new Ps("value");
    private static final Forma F0 = Forma.de("t", "hip", "fr", "fl", "lean", "ra", "la", "re", "le", "hp", "ease");
    private static final Forma F1 = Forma.de("t", "hip", "fr", "fl", "lean", "ra", "la", "hp", "ease");
    private static final Forma F2 = Forma.de("t", "hip", "fr", "fl", "lean", "cy", "ra", "la", "re", "hp", "ease");
    private static final Forma F3 = Forma.de("t", "hip", "fr", "fl", "lean", "cy", "ra", "la", "re", "xr", "hp", "ease");
    private static final Forma F4 = Forma.de("skin", "path");
    private static final Forma F5 = Forma.de("novo");
    private static final Forma F6 = Forma.de("length");
    private static final Forma F7 = Forma.de("p", "v", "g", "t", "dura", "cai", "estica", "cor");
    private static final Forma F8 = Forma.de("p", "v", "g", "t", "dura", "s");
    private static final Forma F9 = Forma.de("p", "r", "t", "dura", "f");
    private static final Forma F10 = Forma.de("freq", "sem", "caco", "uVe", "uRaio", "uAbre", "uVida", "uLanca", "uGrav", "uFreio", "uQuente", "p");
    private static final Forma F11 = Forma.de("freq", "sem", "caco", "uVe", "parte", "uRaio", "uAbre", "uVida", "uLanca", "uGrav", "uFreio", "uQuente", "p");
    private static final Forma F12 = Forma.de("c", "n", "r", "t", "dura", "f");
    private static final Forma F13 = Forma.de("olho", "alvo", "D", "lado", "alto", "solto", "fov");
    private static final Forma F14 = Forma.de("alvo");
    private static final Forma F15 = Forma.de("olha", "D", "lado", "alto", "bate", "solto", "fov");
    private static final Forma F16 = Forma.de("s", "x", "z", "yaw", "vento", "sum", "res", "abre", "sobe");
    Jo C_2835;
    Jo V_2836;
    Jo D_2837;
    double TAU_2839 = Double.NaN;
    double INI_2840 = Double.NaN;
    double SUM_2841 = Double.NaN;
    double VEL_2842 = Double.NaN;
    V3 EN_2843;
    double FIM_2844 = Double.NaN;
    double PASSOS_2845 = Double.NaN;
    Arr PT_2846;
    Curva cur_2848;
    double LEN_2849 = Double.NaN;
    double DUR_2850 = Double.NaN;
    double PARA_2851 = Double.NaN;
    double BATE_2852 = Double.NaN;
    Jo P0_2865;
    Fn PO_2866;
    double B_2867 = Double.NaN;
    Fn PB_2868;
    Object dama_2869;
    Object fa_2870;
    Object po_2871;
    Object cla_2872;
    Object cac_2873;
    Object cac2_2874;
    Object an_2875;

    void liga(Tudo t) {
        m_palco = t.palco;
        m_golpes_pecas = t.golpes_pecas;
        m_golpes_vidro = t.golpes_vidro;
        m_golpes_dama = t.golpes_dama;
        m_mundo = t.mundo;
        m_poses = t.poses;
        m_comum = t.comum;
    }
    void inicia() {
        inicio0();
        inicio1();
    }

    private static final class Q4819 {
        Object eu_;
        Jo P_2881;
        Jo U_2882;
        Jo M_2883;
        Fn r_2884;
        Fn rr_2885;
        Arr K_2888;
        Arr Q_2889;
        double lado_2895;
        V3 H_2905;
    }

    private static final class Q4826 {
        Object eu_;
        double t_2924;
        Jo e_2925;
        Jo P_2926;
        Jo U_2927;
        String ver_2928;
        V3 p_2929;
        boolean inv_2930;
        double cor_2931;
        Object s_2932;
        double yaw_2934;
        double y2_2935;
        double sum_2937;
        double res_2938;
        double q_2939;
        Jo I_2940;
        double pr_2941;
        double ol_2942;
        double b_2943;
        double d_2944;
        double k_2945;
        double l_2946;
        double q_2947;
    }

    Object path_4814() {
return this.EN_2843.clone();
    }

    Arr depois_4818() {
return new Arr();
    }

    Object monta_4819(Jo P_2881p) {
final Q4819 q4819 = new Q4819();
q4819.eu_ = null;
q4819.P_2881 = P_2881p;
this.monta_4819_1(q4819);
this.monta_4819_2(q4819);
this.monta_4819_3(q4819);
return null;
    }

    Object estado_4820(double t_2911, Jo e_2912) {
final V3 p_2913 = this.ponto_5245(t_2911);
p13.pd(e_2912, 0.);
p14.pd(e_2912, 0.);
p15.pd(e_2912, 0.);
p16.pd(e_2912, 0.);
Js.nada((V3) (p17.p(e_2912, p_2913)));
return null;
    }

    Jo camera_4821(double t_2914, Jo e_2915, double k_2916) {
final V3 p_2917 = this.ponto_5245(t_2914);
final double c_2918 = (this.m_mundo.su_4495((t_2914 - this.SUM_2841) / 0.6)) * ((1. - (this.m_mundo.su_4495((((t_2914 - this.BATE_2852) - 0.5)) / 1.))));
final double b_2919 = (t_2914 > this.BATE_2852) ? (Js.exp((-(t_2914 - this.BATE_2852)) * 5.)) : 0.;
return new Jo(F13, this.m_golpes_pecas.v_4674(p_2917.x, 1.62, p_2917.z), (this.EN_2843.clone()).setY(1.25), (Object) ((4.4 - ((0.9 * k_2916) * ((1. - (this.m_mundo.su_4495((t_2914 - this.SUM_2841) / 0.4)))))) + ((0.5 * c_2918) * k_2916)), (Object) (1.35), (Object) (0.35 + ((0.35 * c_2918) * k_2916)), (Object) (1.), (Object) (70. + (k_2916 * ((((7. * c_2918) * ((1. - (this.m_mundo.su_4495((t_2914 - this.PARA_2851) / 0.4))))) - (6. * b_2919))))));
    }

    Jo olhos_4822(Object t_2920) {
return new Jo(F14, (this.EN_2843.clone()).setY(1.4));
    }

    Jo contra_4823(double t_2921) {
final V3 p_2922 = this.ponto_5245(t_2921);
return new Jo(F15, (t_2921 < 3.6) ? (this.m_golpes_pecas.v_4674(this.m_palco.mx_4547(0., 4., this.m_mundo.su_4495((t_2921 - this.SUM_2841) / 1.)), 1.1, this.m_palco.mx_4547(0., 4., this.m_mundo.su_4495((t_2921 - this.SUM_2841) / 1.4)))) : (this.m_golpes_pecas.v_4674(this.m_palco.mx_4547(4., 6., this.m_mundo.su_4495((t_2921 - 3.6) / 0.8)), 1.1, this.m_palco.mx_4547(4., 10., this.m_mundo.su_4495((t_2921 - 3.6) / 0.8)))), (Object) (4.6), (Object) (1.3), (Object) (0.5), (Object) (1000000000.), (Object) (2.), (Object) (70.));
    }

    V3 foco_4824() {
return this.m_golpes_pecas.v_4674(3., 1., 8.);
    }

    double tremor_4825(double t_2923) {
return (t_2923 > this.BATE_2852) ? (0.1 * (Js.exp((-(t_2923 - this.BATE_2852)) * 9.))) : 0.;
    }

    Object quadro_4826(double t_2924p, Jo e_2925p, Jo P_2926p) {
final Q4826 q4826 = new Q4826();
q4826.eu_ = null;
q4826.t_2924 = t_2924p;
q4826.e_2925 = e_2925p;
q4826.P_2926 = P_2926p;
this.quadro_4826_1(q4826);
this.quadro_4826_2(q4826);
this.quadro_4826_3(q4826);
return null;
    }

    double sobeY_5244(double t_2877) {
return this.m_palco.mx_4547(-0.15, 2.35, this.m_mundo.su_4495((((t_2877 - this.INI_2840) - 0.12)) / (((this.SUM_2841 - this.INI_2840) - 0.1))));
    }

    V3 ponto_5245(double t_2861) {
return this.cur_2848.getPointAt(this.m_palco.cl_4546((this.and_5389(t_2861)) / this.LEN_2849, (Object) null, (Object) null));
    }

    double rumo_5246(double t_2863) {
final V3 d_2864 = this.cur_2848.getTangentAt(this.m_palco.cl_4546((this.and_5389(t_2863)) / this.LEN_2849, (Object) (0.), (Object) (0.985)));
return Js.atan2(d_2864.x, d_2864.z);
    }

    Jo corrida_5248(Object t_2948, Object k_2949) {
final double a_2950 = (Js.n(t_2948)) * 13.4;
final Tudo.LArr_O q_2951 = (s_2952) -> {
return new Arr((Object) ((Js.n(s_2952)) * 1.9), (Object) (((Math.max(0., Js.sin(a_2950 + ((((Js.n(s_2952)) > 0.) ? 0. : Math.PI))))) * 3.8) * (Js.n(k_2949))), (Object) ((((Js.cos(a_2950 + ((((Js.n(s_2952)) > 0.) ? 0. : Math.PI)))) * 6.6) * (Js.n(k_2949))) + 0.5));
};
final double w_2953 = ((Js.sin(a_2950)) * 20.) * (Js.n(k_2949));
return new Jo().copiaDe(this.m_comum.BASE_284).com("hip", new Arr((Object) (0.), (Object) (11.5 - ((0.5 * (Js.n(k_2949))) * (Math.abs(Js.cos(a_2950))))), (Object) (0.))).com("fr", q_2951.c((Object) (-1.))).com("fl", q_2951.c((Object) (1.))).com("lean", (Object) (20. * (Js.n(k_2949)))).com("ra", new Arr((Object) (34.), (Object) ((-64.) + w_2953))).com("la", new Arr((Object) (-34.), (Object) ((-64.) - w_2953))).com("re", (Object) (0.3)).com("le", (Object) (0.3)).com("hp", (Object) ((-8.) * (Js.n(k_2949)))).com("cy", (Object) ((5. * (Js.n(k_2949))) * (Js.sin(a_2950))));
    }

    double lerpA_5249(double a_2954, double b_2955, double k_2956) {
double d_2957 = b_2955 - a_2954;
d_2957 = Js.atan2(Js.sin(d_2957), Js.cos(d_2957));
return a_2954 + (d_2957 * k_2956);
    }

    double and_5389(double t_2854) {
final double q_2855 = t_2854 - this.SUM_2841;
final double a_2856 = 0.18;
double s_2857 = (q_2855 <= 0.) ? 0. : ((q_2855 < a_2856) ? (((this.VEL_2842 * q_2855) * q_2855) / (2. * a_2856)) : (this.VEL_2842 * ((q_2855 - (a_2856 / 2.)))));
final double fimm_2858 = this.LEN_2849 - 0.9;
if ((s_2857 > fimm_2858)) {
final double e_2859 = s_2857 - fimm_2858;
s_2857 = fimm_2858 + (0.9 * ((1. - (Js.exp((-e_2859) / 0.9)))));
}
return Math.min(s_2857, this.LEN_2849);
    }

    private Object monta_4819_1(final Q4819 q4819) {

q4819.U_2882 = (Jo) (p10.g(q4819.P_2881));
q4819.M_2883 = (Jo) (p11.g(q4819.P_2881));
q4819.r_2884 = this.m_mundo.semente_4493((Object) (5.));
q4819.rr_2885 = ((Fn) (eu5243, a5243) -> {
final Object a_2886 = Js.arg(a5243, 0);
final Object b_2887 = Js.arg(a5243, 1);
return Js.soma(a_2886, (Object) ((((Js.n(b_2887)) - (Js.n(a_2886)))) * (Js.n(Js.ch(q4819.r_2884)))));
});
this.m_golpes_dama.lugar_4805(q4819.U_2882);
this.dama_2869 = Js.novo(this.m_golpes_dama.Dama_2659, q4819.P_2881);
q4819.K_2888 = new Arr();
q4819.Q_2889 = new Arr();
{
double i_2890 = 0.;
for (; (i_2890 < 170.); i_2890 = i_2890 + 1.) {
final double t_2891 = (this.INI_2840 + 0.15) + ((((this.SUM_2841 - this.INI_2840) - 0.1)) * (i_2890 / 170.));
final double a_2892 = (Js.n(Js.ch(q4819.r_2884))) * this.m_golpes_pecas.TAU_1962;
final double y_2893 = this.sobeY_5244(t_2891);
final double R_2894 = Js.n(Js.ch(q4819.rr_2885, (Object) (0.2), (Object) (0.42)));
q4819.K_2888.push(new Jo(F7, this.m_golpes_pecas.v_4674((Js.cos(a_2892)) * R_2894, Math.max(0.05, y_2893 + (Js.n(Js.ch(q4819.rr_2885, (Object) (-0.08), (Object) (0.08))))), ((Js.sin(a_2892)) * R_2894) * 0.7), this.m_golpes_pecas.v_4674((Js.cos(a_2892)) * (Js.n(Js.ch(q4819.rr_2885, (Object) (0.2), (Object) (1.3)))), Js.n(Js.ch(q4819.rr_2885, (Object) (0.2), (Object) (1.5))), (Js.sin(a_2892)) * (Js.n(Js.ch(q4819.rr_2885, (Object) (0.2), (Object) (1.3))))), (Object) (Js.n(Js.ch(q4819.rr_2885, (Object) (0.006), (Object) (0.017)))), (Object) (t_2891), (Object) (Js.n(Js.ch(q4819.rr_2885, (Object) (0.3), (Object) (0.8)))), (Object) (-0.6), (Object) (0.5), (Object) (((i_2890 % 5.) == 0.) ? 2. : 3.)));
}
}
q4819.lado_2895 = 1.;
return Js.SEGUE;
    }

    private Object monta_4819_2(final Q4819 q4819) {

{
double t_2896 = this.SUM_2841 + 0.1;
for (; (t_2896 < (((Js.b(this.PASSOS_2845)) ? this.PARA_2851 : 0.))); t_2896 = t_2896 + 0.235) {
q4819.lado_2895 = -q4819.lado_2895;
final V3 p_2897 = this.ponto_5245(t_2896);
final double y_2898 = this.rumo_5246(t_2896);
final double fx_2899 = Js.sin(y_2898);
final double fz_2900 = Js.cos(y_2898);
final V3 q_2901 = this.m_golpes_pecas.v_4674(p_2897.x + ((fz_2900 * 0.14) * q4819.lado_2895), 0.02, p_2897.z - ((fx_2899 * 0.14) * q4819.lado_2895));
{
double i_2902 = 0.;
for (; (i_2902 < 4.); i_2902 = i_2902 + 1.) {
q4819.Q_2889.push(new Jo(F8, (q_2901.clone()).add(this.m_golpes_pecas.v_4674(Js.n(Js.ch(q4819.rr_2885, (Object) (-0.1), (Object) (0.1))), 0., Js.n(Js.ch(q4819.rr_2885, (Object) (-0.1), (Object) (0.1))))), this.m_golpes_pecas.v_4674(((-fx_2899) * (Js.n(Js.ch(q4819.rr_2885, (Object) (0.3), (Object) (1.3))))) + (Js.n(Js.ch(q4819.rr_2885, (Object) (-0.3), (Object) (0.3)))), Js.n(Js.ch(q4819.rr_2885, (Object) (0.2), (Object) (0.5))), ((-fz_2900) * (Js.n(Js.ch(q4819.rr_2885, (Object) (0.3), (Object) (1.3))))) + (Js.n(Js.ch(q4819.rr_2885, (Object) (-0.3), (Object) (0.3))))), (Object) (Js.n(Js.ch(q4819.rr_2885, (Object) (0.05), (Object) (0.12)))), (Object) (t_2896 + (0.01 * i_2902)), (Object) (Js.n(Js.ch(q4819.rr_2885, (Object) (0.35), (Object) (0.6)))), new Arr((Object) (Js.n(Js.ch(q4819.r_2884))), (Object) (Js.n(Js.ch(q4819.r_2884))), (Object) (Js.n(Js.ch(q4819.r_2884))))));
}
}
{
double i_2903 = 0.;
for (; (i_2903 < 5.); i_2903 = i_2903 + 1.) {
final double h_2904 = Js.n(Js.ch(q4819.rr_2885, (Object) (0.1), (Object) (1.5)));
q4819.K_2888.push(new Jo(F7, this.m_golpes_pecas.v_4674(p_2897.x + (Js.n(Js.ch(q4819.rr_2885, (Object) (-0.2), (Object) (0.2)))), h_2904, p_2897.z + (Js.n(Js.ch(q4819.rr_2885, (Object) (-0.2), (Object) (0.2))))), this.m_golpes_pecas.v_4674((-fx_2899) * (Js.n(Js.ch(q4819.rr_2885, (Object) (0.2), (Object) (1.)))), Js.n(Js.ch(q4819.rr_2885, (Object) (-0.1), (Object) (0.5))), (-fz_2900) * (Js.n(Js.ch(q4819.rr_2885, (Object) (0.2), (Object) (1.))))), (Object) (Js.n(Js.ch(q4819.rr_2885, (Object) (0.012), (Object) (0.026)))), (Object) (t_2896 + (Js.n(Js.ch(q4819.rr_2885, (Object) (0.), (Object) (0.14))))), (Object) (Js.n(Js.ch(q4819.rr_2885, (Object) (0.18), (Object) (0.5)))), (Object) (0.), (Object) (0.4), (Object) (((i_2903 % 3.) == 0.) ? 2. : 3.)));
}
}
}
}
q4819.H_2905 = this.m_golpes_pecas.v_4674(0.2, 1.25, 12.55);
{
double i_2906 = 0.;
for (; (i_2906 < 90.); i_2906 = i_2906 + 1.) {
final V3 d_2907 = this.m_golpes_pecas.cone_4752(q4819.r_2884, this.m_golpes_pecas.v_4674(0., 0.1, -1.), 1.3);
q4819.K_2888.push(new Jo(F7, q4819.H_2905.clone(), d_2907.multiplyScalar(Js.n(Js.ch(q4819.rr_2885, (Object) (3.), (Object) (13.)))), (Object) (Js.n(Js.ch(q4819.rr_2885, (Object) (0.01), (Object) (0.028)))), (Object) (this.BATE_2852 + (0.01 * (Js.n(Js.ch(q4819.r_2884))))), (Object) (Js.n(Js.ch(q4819.rr_2885, (Object) (0.2), (Object) (0.55)))), (Object) (7.), (Object) (1.2), (Object) (((i_2906 % 6.) == 0.) ? 2. : 0.)));
}
}
return Js.SEGUE;
    }

    private Object monta_4819_3(final Q4819 q4819) {

{
double i_2908 = 0.;
for (; (i_2908 < 26.); i_2908 = i_2908 + 1.) {
final double a_2909 = (Js.n(Js.ch(q4819.r_2884))) * this.m_golpes_pecas.TAU_1962;
q4819.Q_2889.push(new Jo(F8, this.m_golpes_pecas.v_4674(this.EN_2843.x + ((Js.cos(a_2909)) * 0.3), 0.02, this.EN_2843.z + ((Js.sin(a_2909)) * 0.3)), this.m_golpes_pecas.v_4674((Js.cos(a_2909)) * (Js.n(Js.ch(q4819.rr_2885, (Object) (1.), (Object) (3.4)))), Js.n(Js.ch(q4819.rr_2885, (Object) (0.2), (Object) (0.8))), ((Js.sin(a_2909)) * (Js.n(Js.ch(q4819.rr_2885, (Object) (1.), (Object) (3.4))))) - 1.5), (Object) (Js.n(Js.ch(q4819.rr_2885, (Object) (0.1), (Object) (0.24)))), (Object) (this.BATE_2852 + 0.02), (Object) (Js.n(Js.ch(q4819.rr_2885, (Object) (0.45), (Object) (0.9)))), new Arr((Object) (Js.n(Js.ch(q4819.r_2884))), (Object) (Js.n(Js.ch(q4819.r_2884))), (Object) (Js.n(Js.ch(q4819.r_2884))))));
}
}
this.fa_2870 = Js.novo(this.m_golpes_pecas.Faiscas_2073, q4819.P_2881, q4819.K_2888);
this.po_2871 = Js.novo(this.m_golpes_pecas.Poeiras_2085, q4819.P_2881, q4819.Q_2889);
this.cla_2872 = Js.novo(this.m_golpes_pecas.Claroes_2091, q4819.P_2881, new Arr(new Jo(F9, q4819.H_2905, (Object) (0.9), (Object) (this.BATE_2852 - 0.01), (Object) (0.16), (Object) (0.8))));
this.cac_2873 = Js.novo(this.m_golpes_vidro.Cacos_2553, q4819.P_2881, new Jo(F10, (Object) (3.), (Object) (9.), (Object) (1.), (Object) (0.3), (Object) (0.8), (Object) (0.), (Object) (0.9), (Object) (2.6), (Object) (1.6), (Object) (3.), (Object) (7.), this.m_golpes_pecas.v_4674(0.25, 1., 13.55)));
this.cac2_2874 = Js.novo(this.m_golpes_vidro.Cacos_2553, q4819.P_2881, new Jo(F11, (Object) (3.), (Object) (21.), (Object) (2.), (Object) (0.45), ((Fn) (eu5247, a5247) -> {
final Object a_2910 = Js.arg(a5247, 0);
return (Object) ((p12.d(a_2910)) < (-0.2));
}), (Object) (0.75), (Object) (0.05), (Object) (0.7), (Object) (6.), (Object) (2.), (Object) (3.4), (Object) (9.), this.m_golpes_pecas.v_4674(0.2, 1.25, 12.9)));
this.an_2875 = Js.novo(this.m_golpes_vidro.AneisAr_2530, q4819.P_2881, new Arr(new Jo(F12, this.m_golpes_pecas.v_4674(0.2, 1.25, 12.35), this.m_golpes_pecas.v_4674(0., 0., 1.), (Object) (1.9), (Object) (this.BATE_2852), (Object) (0.4), (Object) (1.)), new Jo(F12, this.m_golpes_pecas.v_4674(0.2, 1.25, 11.4), this.m_golpes_pecas.v_4674(0., 0., 1.), (Object) (1.3), (Object) (this.BATE_2852 + 0.06), (Object) (0.4), (Object) (0.7)), new Jo(F12, this.m_golpes_pecas.v_4674(0., 1., 0.), this.m_golpes_pecas.v_4674(0., 1., 0.), (Object) (1.5), (Object) (this.INI_2840 + 0.2), (Object) (0.6), (Object) (0.8)), new Jo(F12, this.m_golpes_pecas.v_4674(0., 2.1, 0.), this.m_golpes_pecas.v_4674(0., 1., 0.), (Object) (1.2), (Object) (this.SUM_2841 - 0.12), (Object) (0.5), (Object) (0.8))));
return Js.SEGUE;
    }

    private Object quadro_4826_1(final Q4826 q4826) {

q4826.U_2927 = (Jo) (p18.g(q4826.P_2926));
q4826.ver_2928 = (String) (p19.g(this.m_palco.estado_600));
q4826.p_2929 = this.ponto_5245(q4826.t_2924);
q4826.inv_2930 = (q4826.t_2924 > this.SUM_2841) && (q4826.t_2924 < this.BATE_2852);
q4826.cor_2931 = (this.m_mundo.su_4495((((q4826.t_2924 - this.SUM_2841) - 0.12)) / 0.2)) * ((1. - (this.m_mundo.su_4495((((q4826.t_2924 - this.PARA_2851) + 0.28)) / 0.25))));
q4826.s_2932 = !((Js.b(p20.g(this.m_palco.estado_600)))) ? (this.m_poses.poseZ_4809(q4826.t_2924 * 20., (Object) (q4826.cor_2931))) : ((q4826.t_2924 < (this.SUM_2841 + 0.2)) ? (Js.ch(this.PO_2866, (Object) (q4826.t_2924))) : ((q4826.t_2924 > (this.PARA_2851 - 0.2)) ? (Js.ch(this.PB_2868, (Object) (q4826.t_2924))) : (this.m_palco.um_4540(true ? (this.corrida_5248((Object) (q4826.t_2924), (Object) (q4826.cor_2931))) : (new Jo())))));
q4826.yaw_2934 = (q4826.t_2924 < this.SUM_2841) ? 0. : ((this.m_palco.mx_4547(this.rumo_5246(q4826.t_2924), Math.PI, 0.)) * 1.);
q4826.y2_2935 = (q4826.t_2924 > (this.PARA_2851 - 0.5)) ? (this.lerpA_5249(this.rumo_5246(Math.min(q4826.t_2924, this.PARA_2851 - 0.1)), Js.atan2(this.EN_2843.x - q4826.p_2929.x, this.EN_2843.z - q4826.p_2929.z), this.m_mundo.su_4495((((q4826.t_2924 - this.PARA_2851) + 0.5)) / 0.45))) : ((q4826.t_2924 < (this.SUM_2841 + 0.2)) ? (this.lerpA_5249(0., this.rumo_5246(q4826.t_2924), this.m_mundo.su_4495((((q4826.t_2924 - this.SUM_2841) + 0.1)) / 0.3))) : (this.rumo_5246(q4826.t_2924)));
q4826.sum_2937 = (q4826.t_2924 < (this.INI_2840 + 0.1)) ? (-99.) : ((q4826.t_2924 < (this.SUM_2841 + 0.1)) ? (this.sobeY_5244(q4826.t_2924)) : ((q4826.t_2924 < (this.BATE_2852 - 0.02)) ? 9. : ((q4826.t_2924 < (this.BATE_2852 + 0.2)) ? (this.m_palco.mx_4547(2.3, -0.3, this.m_palco.eo_4549((((q4826.t_2924 - this.BATE_2852) + 0.02)) / 0.2, (Object) (1.6)))) : (-99.))));
q4826.res_2938 = (q4826.inv_2930 && ((Js.eq(q4826.ver_2928, "dono")) || (Js.eq(q4826.ver_2928, "rosto")))) ? 0.3 : (q4826.inv_2930 ? 0. : ((q4826.t_2924 < this.BATE_2852) ? (((0.25 * ((1. - (this.m_mundo.su_4495((q4826.t_2924 - this.SUM_2841) / 0.25))))) * (((Js.eq(q4826.ver_2928, "dono")) ? 1. : 1.))) + (((Js.eq(q4826.ver_2928, "dono")) ? (0.3 * (this.m_mundo.su_4495((q4826.t_2924 - this.SUM_2841) / 0.25))) : 0.))) : 0.));
return Js.SEGUE;
    }

    private Object quadro_4826_2(final Q4826 q4826) {

if (((p21.d(q4826.e_2925)) < 0.)) {
p22.c(this.dama_2869, (Object) (q4826.t_2924), new Jo(F16, q4826.s_2932, (Object) (q4826.p_2929.x), (Object) (q4826.p_2929.z), (Object) (q4826.y2_2935), (Object) (0.1 + (0.75 * q4826.cor_2931)), (Object) ((Js.b(p23.g(this.m_palco.estado_600))) ? (-99.) : q4826.sum_2937), (Object) ((Js.b(p24.g(this.m_palco.estado_600))) ? 0. : q4826.res_2938), (Object) ((q4826.t_2924 < this.SUM_2841) ? (0.5 * (this.m_mundo.su_4495((q4826.t_2924 - this.INI_2840) / 0.4))) : ((q4826.t_2924 > this.BATE_2852) ? (0.5 * (Js.exp((-(q4826.t_2924 - this.BATE_2852)) * 2.))) : 0.)), (Object) ((q4826.t_2924 < this.SUM_2841) ? (0.35 * (this.m_mundo.su_4495((q4826.t_2924 - this.INI_2840) / 0.5))) : 0.)));
}
p28.pd((Jo) (p27.g((Jo) (p26.g((Jo) (p25.g(this.dama_2869)))))), 0.38);
{
q4826.q_2939 = q4826.t_2924 - this.BATE_2852;
q4826.I_2940 = this.m_palco.inim_622;
if ((q4826.q_2939 < 0.)) {
q4826.pr_2941 = this.m_mundo.su_4495((((q4826.t_2924 - this.SUM_2841) - 0.1)) / 0.4);
q4826.ol_2942 = q4826.pr_2941 * (((1.05 * (Js.sin((q4826.t_2924 - this.SUM_2841) * 2.1))) + (0.25 * (Js.sin((q4826.t_2924 - this.SUM_2841) * 5.3)))));
q4826.b_2943 = Math.PI + (q4826.ol_2942 * 0.55);
this.m_palco.pose_4554(this.m_palco.inim_622, this.m_palco.um_4540(new Jo().copiaDe(this.m_golpes_dama.stand_4804(q4826.t_2924, 0.)).com("cy", (Object) (q4826.ol_2942 * 18.)).com("lean", (Object) (6. + (5. * q4826.pr_2941))).com("hp", (Object) ((4. * q4826.pr_2941) * (Js.sin(q4826.t_2924 * 3.))))));
this.m_palco.poe_4553(this.m_palco.inim_622, this.EN_2843.x, 0., this.EN_2843.z, q4826.b_2943);
} else {
q4826.d_2944 = 3.1 * ((1. - (Js.exp((-q4826.q_2939) * 3.6))));
q4826.k_2945 = Js.exp((-q4826.q_2939) * 4.);
q4826.l_2946 = this.m_mundo.su_4495((q4826.q_2939 - 0.9) / 0.6);
this.m_palco.pose_4554(this.m_palco.inim_622, this.m_palco.um_4540(new Jo().copiaDe(this.m_comum.BASE_284).com("hip", new Arr((Object) (0.), (Object) (11.6 - ((2.6 * (this.m_mundo.su_4495(q4826.q_2939 / 0.25))) * (1. - q4826.l_2946))), (Object) (0.))).com("fr", new Arr((Object) (-2.6), (Object) (0.), (Object) (3. - (2. * q4826.l_2946)))).com("fl", new Arr((Object) (2.6), (Object) (1.6 * q4826.k_2945), (Object) ((-4.5) + (3. * q4826.l_2946)))).com("lean", (Object) (((44. * (this.m_mundo.su_4495(q4826.q_2939 / 0.1))) * (1. - q4826.l_2946)) + 6.)).com("ra", new Arr((Object) (40.), (Object) (this.m_palco.mx_4547(20., -60., this.m_mundo.su_4495(q4826.q_2939 / 0.7))))).com("la", new Arr((Object) (-40.), (Object) (this.m_palco.mx_4547(26., -60., this.m_mundo.su_4495(q4826.q_2939 / 0.7))))).com("hp", (Object) ((-34.) * q4826.k_2945))));
this.m_palco.poe_4553(this.m_palco.inim_622, this.EN_2843.x, 0., this.EN_2843.z - q4826.d_2944, Math.PI);
}
}
p29.c(this.fa_2870, (Object) (q4826.t_2924));
p30.c(this.po_2871, (Object) (q4826.t_2924));
p31.c(this.cla_2872, (Object) (q4826.t_2924));
p32.c(this.cac_2873, (Object) ((q4826.t_2924 - this.BATE_2852) + 0.02));
p33.c(this.cac2_2874, (Object) (q4826.t_2924 - this.BATE_2852));
p34.c(this.an_2875, (Object) (q4826.t_2924));
p36.pd((Jo) (p35.g(q4826.U_2927)), 0.);
q4826.q_2947 = q4826.t_2924 - this.BATE_2852;
return Js.SEGUE;
    }

    private Object quadro_4826_3(final Q4826 q4826) {

Js.nada(((V3) (p38.g((Jo) (p37.g(q4826.U_2927))))).copy((q4826.q_2947 > (-0.05)) ? (this.m_golpes_pecas.v_4674(0.2, 1.3, 12.7)) : (this.m_golpes_pecas.v_4674(0., Math.max(0.2, this.sobeY_5244(q4826.t_2924)), 0.3))));
p40.pd((Jo) (p39.g(q4826.U_2927)), 0.3);
p42.pd((Jo) (p41.g(q4826.U_2927)), (q4826.q_2947 > (-0.05)) ? 6. : 2.6);
p44.pd((Jo) (p43.g(q4826.U_2927)), (q4826.q_2947 > 0.) ? (0.5 * (Js.exp((-q4826.q_2947) * 8.))) : ((0.22 * (this.m_mundo.su_4495((q4826.t_2924 - this.INI_2840) / 0.2))) * ((1. - (this.m_mundo.su_4495((((q4826.t_2924 - this.SUM_2841) + 0.1)) / 0.2))))));
this.m_palco.f_4571(new Arr((Object) (0.9), (Object) (0.97), (Object) (1.)), 0.12, 2., q4826.q_2947 * 20.);
if (((q4826.q_2947 > 0.) && (q4826.q_2947 < 0.3))) {
this.m_palco.f_4570(this.m_golpes_pecas.v_4674(0.2, 1.2, 12.3), 3.4, 0.5 * ((1. - (q4826.q_2947 / 0.3))), 2., (Object) ((this.m_palco.eo_4549(q4826.q_2947 / 0.3, (Object) (2.))) * 0.9), (Object) (0.2));
}
return Js.SEGUE;
    }

    private void inicio0() {
{
this.C_2835 = this.m_golpes_pecas.Cla_2007;
this.V_2836 = this.m_golpes_vidro.Vid_2590;
this.D_2837 = this.m_golpes_dama.Da_2692;
this.TAU_2839 = Js.n(p7.g(this.C_2835));
}
{
this.INI_2840 = 0.3;
this.SUM_2841 = 1.05;
this.VEL_2842 = 5.612 * 1.4;
this.EN_2843 = this.m_golpes_pecas.v_4674(0.2, 0., 12.);
this.FIM_2844 = 7.6;
this.PASSOS_2845 = Tc.par("passos", 1.);
}
{
this.PT_2846 = (new Arr(new Arr((Object) (0.), (Object) (0.)), new Arr((Object) (1.2), (Object) (0.8)), new Arr((Object) (4.6), (Object) (3.4)), new Arr((Object) (7.2), (Object) (7.4)), new Arr((Object) (7.7), (Object) (12.)), new Arr((Object) (5.6), (Object) (16.4)), new Arr((Object) (2.6), (Object) (17.4)), new Arr((Object) (0.9), (Object) (15.6)), new Arr((Object) (0.25), (Object) (13.55)))).map(((Fn) (eu4813, a4813) -> {
final Object p_2847 = Js.arg(a4813, 0);
return this.m_golpes_pecas.v_4674(Js.n(Js.get(p_2847, 0.)), 0., Js.n(Js.get(p_2847, 1.)));
}));
this.cur_2848 = new Curva(this.PT_2846, (Object) (false), "centripetal");
this.LEN_2849 = this.cur_2848.getLength();
this.DUR_2850 = this.LEN_2849 / this.VEL_2842;
}
{
this.PARA_2851 = (this.SUM_2841 + this.DUR_2850) + 0.18;
this.BATE_2852 = this.PARA_2851 + 0.55;
}
{
this.P0_2865 = this.m_golpes_dama.PAR_2673;
this.PO_2866 = this.m_golpes_pecas.chaves_4754(new Arr(new Jo().com("t", (Object) (0.)).copiaDe(this.P0_2865), new Jo().com("t", (Object) (this.INI_2840 * 20.)).copiaDe(this.P0_2865), new Jo(F0, (Object) (12.), new Arr((Object) (0.), (Object) (11.4), (Object) (0.)), new Arr((Object) (-2.), (Object) (0.), (Object) (1.6)), new Arr((Object) (2.), (Object) (0.), (Object) (-1.8)), (Object) (4.), new Arr((Object) (-32.), (Object) (-34.)), new Arr((Object) (32.), (Object) (-30.)), (Object) (0.5), (Object) (0.5), (Object) (10.), "inout"), new Jo(F0, (Object) ((this.SUM_2841 * 20.) - 1.), new Arr((Object) (0.), (Object) (11.9), (Object) (0.)), new Arr((Object) (-2.), (Object) (0.), (Object) (1.6)), new Arr((Object) (2.), (Object) (0.), (Object) (-1.8)), (Object) (-5.), new Arr((Object) (26.), (Object) (52.)), new Arr((Object) (-26.), (Object) (52.)), (Object) (0.), (Object) (0.), (Object) (-12.), "inout"), new Jo(F1, (Object) ((this.SUM_2841 * 20.) + 3.), new Arr((Object) (0.), (Object) (10.9), (Object) (0.6)), new Arr((Object) (-2.), (Object) (0.), (Object) (-4.)), new Arr((Object) (2.), (Object) (0.), (Object) (3.6)), (Object) (16.), new Arr((Object) (40.), (Object) (-50.)), new Arr((Object) (-40.), (Object) (-50.)), (Object) (-4.), "inout")));
}
{
this.B_2867 = this.BATE_2852 * 20.;
this.PB_2868 = this.m_golpes_pecas.chaves_4754(new Arr(new Jo().com("t", (Object) ((this.PARA_2851 * 20.) - 4.)).copiaDe(this.P0_2865).com("lean", (Object) (8.)), new Jo(F2, (Object) (this.B_2867 - 5.), new Arr((Object) (0.), (Object) (10.6), (Object) (-1.4)), new Arr((Object) (-2.4), (Object) (0.), (Object) (-4.6)), new Arr((Object) (2.4), (Object) (0.), (Object) (2.6)), (Object) (-6.), (Object) (34.), new Arr((Object) (66.), (Object) (-6.)), new Arr((Object) (-10.), (Object) (8.)), (Object) (0.9), (Object) (0.), "inout"), new Jo(F3, (Object) (this.B_2867 - 0.6), new Arr((Object) (0.), (Object) (10.2), (Object) (2.4)), new Arr((Object) (-2.6), (Object) (0.), (Object) (-4.6)), new Arr((Object) (2.4), (Object) (0.), (Object) (6.)), (Object) (16.), (Object) (-26.), new Arr((Object) (-22.), (Object) (4.)), new Arr((Object) (-58.), (Object) (-40.)), (Object) (0.), (Object) (1.12), (Object) (-4.), "in"), new Jo(F3, (Object) (this.B_2867 + 7.), new Arr((Object) (0.), (Object) (10.1), (Object) (2.5)), new Arr((Object) (-2.6), (Object) (0.), (Object) (-4.6)), new Arr((Object) (2.4), (Object) (0.), (Object) (6.)), (Object) (18.), (Object) (-28.), new Arr((Object) (-24.), (Object) (2.)), new Arr((Object) (-60.), (Object) (-42.)), (Object) (0.), (Object) (1.08), (Object) (-4.), "inout"), new Jo().com("t", (Object) (this.B_2867 + 26.)).copiaDe(this.P0_2865).com("ease", "inout"), new Jo().com("t", (Object) (this.B_2867 + 60.)).copiaDe(this.P0_2865).com("ra", new Arr((Object) (22.), (Object) (-74.))).com("ease", "inout")));
}
    }

    private void inicio1() {
{
Js.n(p8.c(this.m_palco.Golpes_602, new Jo().copiaDe((Jo) (p9.g(this.D_2837))).com("id", "z").com("nome", "Z").com("tecla", "véu de refração").com("rival", new Jo(F4, "rival", ((Fn) (e_, a_) -> this.path_4814()))).com("FIM", (Object) (this.FIM_2844)).com("ceuU", this.m_golpes_dama.ceuU_4806()).com("volU", this.m_golpes_pecas.volU_4748()).com("bloom", (Object) (0.3)).com("marcas", new Arr(new Arr((Object) (this.INI_2840), "A onda sobe"), new Arr((Object) (this.SUM_2841), "Sumiu: 5 s, 40% mais rápida"), new Arr((Object) (this.BATE_2852), "Ataca e reaparece"))).com("aquece", new Arr((Object) (0.8), (Object) (2.), (Object) (this.BATE_2852 + 0.05))).com("nota", new Jo(F5, "Uma onda de vidro sobe pelo corpo dela e, por onde passa, ela deixa de existir. Na câmera Dama Astral sobra um contorno bem fraco, pra quem joga não se perder. Em Inimigo e em Livre ela some 100%: só dá pra ver a poeira e o brilho de cada passo. O golpe invisível sai com dano bônus, empurra de leve e encerra o véu.")).acesso("sons", ((Fn) (eu4815, a4815) -> {
return new Arr(Js.junta(new Arr("z_veu", (Object) (this.INI_2840), (Object) (1.), (Object) (this.SUM_2841), (Object) (0.75)), new Arr("z_some", (Object) (this.SUM_2841 - 0.01), (Object) (1.)), new Arr("z_vulto", (Object) (this.SUM_2841), (Object) (1.), (Object) (this.PARA_2851), (Object) (3.76)), Js.esp(Js.from(new Jo(F6, (Object) (Math.max(0., Math.ceil((((this.PARA_2851 - this.SUM_2841) - 0.1)) / 0.235)))), ((Fn) (eu4816, a4816) -> {
final Object __2878 = Js.arg(a4816, 0);
final Object i_2879 = Js.arg(a4816, 1);
return new Arr(("z_passo_") + Js.s((((Js.n(i_2879)) % 6.) + 1.)), (Object) ((this.SUM_2841 + 0.1) + (0.235 * (Js.n(i_2879)))), (Object) ((Js.b((Js.n(i_2879)) % 2.)) ? 0.8 : 1.));
}))), new Arr("z_arma", (Object) (this.PARA_2851), (Object) (1.), (Object) (this.BATE_2852), (Object) (0.55)), new Arr("z_bate", (Object) (this.BATE_2852 - 0.01), (Object) (1.)), new Arr("z_arrasta", (Object) (this.BATE_2852 + 0.12), (Object) (1.))));
}), null).acesso("sons", null, ((Fn) (eu4817, a4817) -> {
final Object __2880 = Js.arg(a4817, 0);
return null;
})).com("depois", ((Fn) (e_, a_) -> this.depois_4818())).com("monta", ((Fn) (e_, a_) -> this.monta_4819((Jo) (Js.arg(a_, 0))))).com("estado", ((Fn) (e_, a_) -> this.estado_4820(Js.n(Js.arg(a_, 0)),(Jo) (Js.arg(a_, 1))))).com("camera", ((Fn) (e_, a_) -> this.camera_4821(Js.n(Js.arg(a_, 0)),(Jo) (Js.arg(a_, 1)),Js.n(Js.arg(a_, 2))))).com("olhos", ((Fn) (e_, a_) -> this.olhos_4822(Js.arg(a_, 0)))).com("contra", ((Fn) (e_, a_) -> this.contra_4823(Js.n(Js.arg(a_, 0))))).com("orbL", new Arr((Object) (-2.), (Object) (0.34), (Object) (17.))).com("foco", ((Fn) (e_, a_) -> this.foco_4824())).com("tremor", ((Fn) (e_, a_) -> (Object) (this.tremor_4825(Js.n(Js.arg(a_, 0)))))).com("quadro", ((Fn) (e_, a_) -> this.quadro_4826(Js.n(Js.arg(a_, 0)),(Jo) (Js.arg(a_, 1)),(Jo) (Js.arg(a_, 2)))))));
}
    }
}
