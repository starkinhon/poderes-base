// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.van;

import com.starkinhon.poderes.teatro.*;

@SuppressWarnings({"unused", "RedundantCast", "unchecked"})
public final class Poses_b {
    Luta_b m_luta_b;
    private static final Ps p1 = new Ps("M");
    private static final Ps p2 = new Ps("M0");
    private static final Ps p3 = new Ps("nome");
    private static final Ps p4 = new Ps("nome");
    private static final Ps p5 = new Ps("nome");
    private static final Ps p6 = new Ps("M");
    private static final Ps p7 = new Ps("fecha");
    private static final Ps p8 = new Ps("nome");
    private static final Ps p9 = new Ps("nome");
    private static final Ps p10 = new Ps("nome");
    private static final Ps p11 = new Ps("nome");
    private static final Ps p12 = new Ps("M0");
    private static final Ps p13 = new Ps("M");
    private static final Forma F0 = Forma.de("fr", "fl");
    private static final Forma F1 = Forma.de("h", "lean", "cy", "tilt", "hx", "hz", "hp", "fr", "fl", "ra", "re", "la", "le");
    private static final Forma F2 = Forma.de("h", "cy", "lean", "tilt", "hx", "hz", "hp", "ra", "re", "la", "le");
    private static final Forma F3 = Forma.de("h", "cy", "lean", "tilt", "hp", "hx", "hz", "ra", "re", "la", "le");
    private static final Forma F4 = Forma.de("h", "lean", "tilt");
    private static final Forma F5 = Forma.de("h", "lean", "tilt", "hp");
    private static final Forma F6 = Forma.de("h", "lean", "tilt", "hp", "la");
    private static final Forma F7 = Forma.de("t", "ease");
    private static final Forma F8 = Forma.de("t", "p", "ease");
    private static final Forma F9 = Forma.de("t", "nome", "p", "vo", "h", "lean", "cy", "tilt", "hp", "hx", "hz", "fr", "fl", "ra", "re", "la", "le", "ease");
    private static final Forma F10 = Forma.de("t", "p", "h", "lean", "ease");
    private static final Forma F11 = Forma.de("t", "nome", "p", "h", "lean", "cy", "tilt", "hp", "fr", "fl", "ra", "re", "la", "le", "ease");
    Jo L_3010;
    double R_3011 = Double.NaN;
    Jo BB_3012;
    Jo INI_3013;
    Jo GUA_3014;
    Jo CARA_D_3015;
    Jo CARA_E_3016;
    Jo BARR_3017;
    Arr PASSO_3018;
    Arr A_3037;

    void liga(Tudo t) {
        m_luta_b = t.luta_b;
    }
    void inicia() {
        inicio0();
        inicio1();
    }


    Arr leva_3651(double t_3020, double z_3021, Jo o_3022, Object i_3023p) {
final double i_3023 = i_3023p == null ? 0. : (Js.n(i_3023p));
return new Arr(new Jo(F7, (Object) (t_3020), "linear"), new Jo().com("t", (Object) (t_3020 + 0.8)).com("p", new Arr((Object) (0.), (Object) (z_3021))).copiaDe((Jo) (this.PASSO_3018.get(i_3023 % 2.))).copiaDe(o_3022).com("ease", "out"), new Jo(F8, (Object) (t_3020 + 1.9), new Arr((Object) (0.), (Object) (z_3021 - 0.3)), "linear"));
    }

    Arr ergue_3652(double I_3029, double z_3030) {
return new Arr(new Jo(F7, (Object) (I_3029 - 5.4), "linear"), new Jo(F9, (Object) (I_3029 - 4.), "Aperta B", new Arr((Object) (0.), (Object) (z_3030 - 2.4)), (Object) (0.), (Object) (8.), (Object) (34.), (Object) (-30.), (Object) (8.), (Object) (4.), (Object) (0.), (Object) (0.), new Arr((Object) (-3.2), (Object) (0.), (Object) (-8.6)), new Arr((Object) (3.), (Object) (0.), (Object) (4.4)), new Arr((Object) (40.), (Object) (-84.)), (Object) (0.), new Arr((Object) (34.), (Object) (-52.)), (Object) (0.2), "out"), new Jo(F7, (Object) (I_3029 - 2.9), "linear"), new Jo().com("t", (Object) (I_3029 - 1.5)).com("nome", "Ergue o escudo").com("p", new Arr((Object) (0.), (Object) (z_3030))).copiaDe(this.GUA_3014).com("h", (Object) (9.6)).com("lean", (Object) (9.)).com("la", new Arr((Object) (20.), (Object) (6.))).com("ease", "in"), new Jo().com("t", (Object) (I_3029)).com("p", new Arr((Object) (0.), (Object) (z_3030))).copiaDe(this.GUA_3014).com("ease", "out"));
    }

    Arr devolve_3653(double I_3032, double z_3033) {
return new Arr(Js.junta(new Jo().com("t", (Object) (I_3032 + 0.8)).com("nome", "Aguenta a pancada").com("p", new Arr((Object) (0.), (Object) (z_3033 - 2.2))).copiaDe(this.GUA_3014).com("arrasta", (Object) (1.)).com("h", (Object) (8.4)).com("lean", (Object) (1.)).com("la", new Arr((Object) (20.), (Object) (0.))).com("le", (Object) (0.5)).com("hp", (Object) (6.)).com("ease", "out"), new Jo().com("t", (Object) (I_3032 + 3.)).com("p", new Arr((Object) (0.), (Object) (z_3033 - 2.2))).copiaDe(this.GUA_3014).com("arrasta", (Object) (1.)).com("h", (Object) (8.2)).com("lean", (Object) (5.)).com("la", new Arr((Object) (20.), (Object) (-4.))).com("le", (Object) (0.5)).com("hp", (Object) (4.)).com("ease", "inout"), new Jo().com("t", (Object) ((I_3032 + this.m_luta_b.RES_2942) - 1.2)).com("p", new Arr((Object) (0.), (Object) (z_3033 - 2.6))).copiaDe(this.GUA_3014).com("h", (Object) (7.8)).com("lean", (Object) (6.)).com("cy", (Object) (-14.)).com("la", new Arr((Object) (14.), (Object) (-6.))).com("le", (Object) (0.6)).com("hp", (Object) (2.)).com("ease", "inout"), new Jo().com("t", (Object) (I_3032 + this.m_luta_b.RES_2942)).com("p", new Arr((Object) (0.), (Object) (z_3033))).copiaDe(this.GUA_3014).com("h", (Object) (8.6)).com("lean", (Object) (18.)).com("cy", (Object) (-4.)).com("la", new Arr((Object) (20.), (Object) (-4.))).com("ease", "in"), new Jo().com("t", (Object) ((I_3032 + this.m_luta_b.RES_2942) + 1.1)).com("nome", "Devolve").com("p", new Arr((Object) (0.), (Object) (z_3033 + 3.2))).copiaDe(this.GUA_3014).com("fl", new Arr((Object) (3.), (Object) (0.), (Object) (7.))).com("h", (Object) (9.4)).com("lean", (Object) (27.)).com("cy", (Object) (10.)).com("la", new Arr((Object) (34.), (Object) (4.))).com("xl", (Object) (1.15)).com("ra", new Arr((Object) (2.), (Object) (-8.))).com("hp", (Object) (-10.)).com("ease", "out"), new Jo(F10, (Object) ((I_3032 + this.m_luta_b.RES_2942) + 3.), new Arr((Object) (0.), (Object) (z_3033 + 2.9)), (Object) (9.2), (Object) (24.), "inout"), new Jo(F7, (Object) ((I_3032 + this.m_luta_b.RES_2942) + 9.), "linear"), new Jo().com("t", (Object) ((I_3032 + this.m_luta_b.RES_2942) + 14.5)).com("nome", "Encara por cima").com("p", new Arr((Object) (0.), (Object) (z_3033 + 2.))).copiaDe(this.GUA_3014).com("h", (Object) (11.)).com("lean", (Object) (3.)).com("cy", (Object) (-8.)).com("hp", (Object) (-8.)).com("fr", new Arr((Object) (-3.), (Object) (0.), (Object) (-5.))).com("fl", new Arr((Object) (3.), (Object) (0.), (Object) (3.6))).com("ra", new Arr((Object) (24.), (Object) (-66.))).com("re", (Object) (0.2)).com("la", new Arr((Object) (20.), (Object) (-24.))).com("ease", "inout"), new Jo(F7, (Object) ((I_3032 + this.m_luta_b.RES_2942) + 18.), "linear"), Js.esp(this.desce_3656((I_3032 + this.m_luta_b.RES_2942) + 26., z_3033 + 2.))));
    }

    Jo mole_3655(double t_3025, double z_3026, Jo o_3027) {
return (new Jo().com("t", (Object) (t_3025)).com("p", new Arr((Object) (0.), (Object) (z_3026))).copiaDe(this.BB_3012).com("h", (Object) (9.2)).com("lean", (Object) (30.)).com("cy", (Object) (4.)).com("tilt", (Object) (5.)).com("hp", (Object) (30.)).com("hx", (Object) (0.)).com("hz", (Object) (0.)).com("ra", new Arr((Object) (12.), (Object) (-84.))).com("re", (Object) (0.)).com("la", new Arr((Object) (-26.), (Object) (-62.))).com("le", (Object) (0.2)).copiaDe(o_3027));
    }

    Arr desce_3656(double t_3035, double z_3036) {
return new Arr(new Jo(F11, (Object) (t_3035), "Em guarda", new Arr((Object) (0.), (Object) (z_3036)), (Object) (11.6), (Object) (3.), (Object) (-12.), (Object) (0.), (Object) (0.), new Arr((Object) (-2.8), (Object) (0.), (Object) (-2.6)), new Arr((Object) (2.8), (Object) (0.), (Object) (2.)), new Arr((Object) (18.), (Object) (-72.)), (Object) (0.1), new Arr((Object) (-20.), (Object) (-60.)), (Object) (0.1), "inout"), new Jo(F7, (Object) (160.), "linear"));
    }

    private void inicio0() {
{
this.L_3010 = this.m_luta_b.LutaB_3009;
this.R_3011 = this.m_luta_b.RES_2942;
}
{
Js.nada((Arr) (p2.p(this.L_3010, (Arr) (p1.g(this.L_3010)))));
}
{
this.BB_3012 = new Jo(F0, new Arr((Object) (-3.4), (Object) (0.), (Object) (-4.8)), new Arr((Object) (3.), (Object) (0.), (Object) (4.2)));
}
{
this.INI_3013 = new Jo().com("vo", (Object) (1.)).com("t", (Object) (0.)).com("p", new Arr((Object) (0.), (Object) (0.))).com("h", (Object) (10.9)).com("yaw", (Object) (0.)).com("cy", (Object) (-14.)).com("lean", (Object) (7.)).com("tilt", (Object) (0.)).com("hp", (Object) (0.)).com("hx", (Object) (0.)).com("hz", (Object) (0.)).copiaDe(this.BB_3012).com("ra", new Arr((Object) (20.), (Object) (-48.))).com("re", (Object) (0.7)).com("la", new Arr((Object) (-18.), (Object) (-56.))).com("le", (Object) (0.2));
}
{
this.GUA_3014 = new Jo(F1, (Object) (9.3), (Object) (14.), (Object) (-6.), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (-2.), new Arr((Object) (-3.2), (Object) (0.), (Object) (-6.6)), new Arr((Object) (3.), (Object) (0.), (Object) (5.2)), new Arr((Object) (-30.), (Object) (-16.)), (Object) (0.2), new Arr((Object) (22.), (Object) (-9.)), (Object) (0.));
}
{
this.CARA_D_3015 = new Jo(F2, (Object) (10.5), (Object) (36.), (Object) (-15.), (Object) (-9.), (Object) (40.), (Object) (-14.), (Object) (-18.), new Arr((Object) (52.), (Object) (-14.)), (Object) (0.), new Arr((Object) (-40.), (Object) (-16.)), (Object) (0.));
this.CARA_E_3016 = new Jo(F2, (Object) (10.3), (Object) (-38.), (Object) (-13.), (Object) (9.), (Object) (-40.), (Object) (14.), (Object) (-16.), new Arr((Object) (48.), (Object) (-30.)), (Object) (0.), new Arr((Object) (-30.), (Object) (4.)), (Object) (0.));
}
{
this.BARR_3017 = new Jo(F3, (Object) (9.), (Object) (8.), (Object) (40.), (Object) (2.), (Object) (30.), (Object) (0.), (Object) (0.), new Arr((Object) (-22.), (Object) (-40.)), (Object) (0.4), new Arr((Object) (14.), (Object) (-46.)), (Object) (0.3));
}
{
this.PASSO_3018 = new Arr(new Jo(F0, new Arr((Object) (-3.4), (Object) (0.), (Object) (-6.6)), new Arr((Object) (3.), (Object) (0.), (Object) (3.4))), new Jo(F0, new Arr((Object) (-3.2), (Object) (0.), (Object) (-4.)), new Arr((Object) (3.), (Object) (1.2), (Object) (5.))));
}
{
this.A_3037 = new Arr();
}
{
{
final double I_3038 = 27.;
final Arr H_3039 = new Arr(new Arr((Object) (5.), this.CARA_D_3015), new Arr((Object) (8.), this.BARR_3017), new Arr((Object) (11.), new Jo().copiaDe(this.CARA_D_3015).com("h", (Object) (9.8))), new Arr((Object) (14.), new Jo().copiaDe(this.CARA_E_3016).com("h", (Object) (9.8))), new Arr((Object) (17.), new Jo().copiaDe(this.BARR_3017).com("h", (Object) (8.2)).com("lean", (Object) (46.))), new Arr((Object) (20.), new Jo().copiaDe(this.CARA_E_3016).com("h", (Object) (8.8)).com("lean", (Object) (-6.)).com("hp", (Object) (-8.))));
Js.nada((Arr) (this.A_3037.put(0., new Arr(Js.junta(this.INI_3013, Js.esp(H_3039.flatMap(((Fn) (eu3650, a3650) -> {
final Object a3650_0 = Js.arg(a3650, 0);
final double t_3040 = Js.n(Js.get(a3650_0, 0.));
final Jo o_3041 = (Jo) (Js.get(a3650_0, 1.));
final Object i_3042 = Js.arg(a3650, 1);
return this.leva_3651(t_3040, (-3.) * (Js.n((Js.soma(i_3042, (Object) (1.))))), o_3041, i_3042);
}))), Js.esp(this.ergue_3652(I_3038, -19.)), Js.esp(this.devolve_3653(I_3038, -19.)))))));
Js.nada((String) (p3.p((Jo) (((Arr) (this.A_3037.get(0.))).get(2.)), "Apanha")));
}
}
{
{
final double I_3043 = 31.;
final Jo FORTE_3044 = new Jo().copiaDe(this.CARA_D_3015).com("h", (Object) (10.8)).com("cy", (Object) (56.)).com("lean", (Object) (-28.)).com("tilt", (Object) (-12.)).com("hx", (Object) (48.)).com("hp", (Object) (-28.)).com("fr", new Arr((Object) (-3.2), (Object) (0.), (Object) (-7.))).com("fl", new Arr((Object) (2.8), (Object) (2.6), (Object) (5.6)));
final Tudo.LArr_d tonto_3045 = (z_3046) -> {
return new Arr(this.mole_3655(11., z_3046, new Jo(F4, (Object) (8.2), (Object) (34.), (Object) (-7.))), this.mole_3655(15.5, z_3046, new Jo(F5, (Object) (7.6), (Object) (38.), (Object) (5.), (Object) (34.))), this.mole_3655(22., z_3046 - 1., new Jo(F6, (Object) (8.3), (Object) (31.), (Object) (-4.), (Object) (24.), new Arr((Object) (-20.), (Object) (-58.)))));
};
Js.nada((Arr) (this.A_3037.put(1., new Arr(Js.junta(this.INI_3013, Js.esp(this.leva_3651(7., -9., FORTE_3044, (Object) null)), Js.esp(tonto_3045.c(-10.)), Js.esp(this.ergue_3652(I_3043, -12.)), Js.esp(this.devolve_3653(I_3043, -12.)))))));
Js.nada((String) (p4.p((Jo) (((Arr) (this.A_3037.get(1.))).get(2.)), "Apanha")));
Js.nada((String) (p5.p((Jo) (((Arr) (this.A_3037.get(1.))).get(5.)), "Atordoado")));
final double X_3047 = p7.d((Jo) (((Arr) (p6.g(this.L_3010))).get(3.)));
Js.nada((Arr) (this.A_3037.put(3., new Arr(Js.junta(this.INI_3013, Js.esp(this.leva_3651(7., -9., FORTE_3044, (Object) null)), Js.esp(tonto_3045.c(-10.)), Js.esp(this.ergue_3652(I_3043, -12.)), new Jo().com("t", (Object) (I_3043 + 7.)).com("p", new Arr((Object) (0.), (Object) (-12.))).copiaDe(this.GUA_3014).com("h", (Object) (9.)).com("lean", (Object) (16.)).com("ease", "inout"), new Jo(F7, (Object) (I_3043 + 12.), "linear"), new Jo().com("t", (Object) (I_3043 + 15.5)).com("nome", "Espia por cima").com("p", new Arr((Object) (0.), (Object) (-12.))).copiaDe(this.GUA_3014).com("h", (Object) (10.5)).com("lean", (Object) (8.)).com("la", new Arr((Object) (21.), (Object) (-22.))).com("hp", (Object) (-4.)).com("ease", "inout"), new Jo().com("t", (Object) (X_3047)).com("p", new Arr((Object) (0.), (Object) (-12.))).copiaDe(this.GUA_3014).com("h", (Object) (10.6)).com("lean", (Object) (7.)).com("la", new Arr((Object) (20.), (Object) (-24.))).com("hp", (Object) (-4.)).com("ease", "inout"), Js.esp(this.desce_3656(X_3047 + 10., -12.)))))));
Js.nada((String) (p8.p((Jo) (((Arr) (this.A_3037.get(3.))).get(2.)), "Apanha")));
Js.nada((String) (p9.p((Jo) (((Arr) (this.A_3037.get(3.))).get(5.)), "Atordoado")));
}
}
    }

    private void inicio1() {
{
{
final double I_3048 = 33.;
Js.nada((Arr) (this.A_3037.put(2., new Arr(Js.junta(this.INI_3013, Js.esp(this.leva_3651(6., -8., new Jo().copiaDe(this.CARA_E_3016).com("cy", (Object) (-50.)).com("lean", (Object) (-22.)).com("hx", (Object) (-46.)), (Object) (1.))), this.mole_3655(10., -9., new Jo(F4, (Object) (8.6), (Object) (30.), (Object) (7.))), this.mole_3655(14.5, -9., new Jo(F5, (Object) (7.8), (Object) (37.), (Object) (-5.), (Object) (32.))), this.mole_3655(23., -10., new Jo(F6, (Object) (8.5), (Object) (29.), (Object) (4.), (Object) (16.), new Arr((Object) (-20.), (Object) (-58.)))), Js.esp(this.ergue_3652(I_3048, -11.)), Js.esp(this.devolve_3653(I_3048, -11.)))))));
Js.nada((String) (p10.p((Jo) (((Arr) (this.A_3037.get(2.))).get(2.)), "Apanha")));
Js.nada((String) (p11.p((Jo) (((Arr) (this.A_3037.get(2.))).get(5.)), "Atordoado")));
}
}
{
Js.nada((Arr) (p13.p(this.L_3010, ((Arr) (p12.g(this.L_3010))).map(((Fn) (eu3657, a3657) -> {
final Object m_3049 = Js.arg(a3657, 0);
final Object i_3050 = Js.arg(a3657, 1);
return (new Jo().copiaDe(m_3049).com("A", (Arr) (Js.get(this.A_3037, i_3050))).com("velho", m_3049));
})))));
}
    }
}
