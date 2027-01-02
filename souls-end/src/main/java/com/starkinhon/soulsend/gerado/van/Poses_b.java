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
    Jo L_3007;
    double R_3008 = Double.NaN;
    Jo BB_3009;
    Jo INI_3010;
    Jo GUA_3011;
    Jo CARA_D_3012;
    Jo CARA_E_3013;
    Jo BARR_3014;
    Arr PASSO_3015;
    Arr A_3034;

    void liga(Tudo t) {
        m_luta_b = t.luta_b;
    }
    void inicia() {
        inicio0();
        inicio1();
    }


    Arr leva_3648(double t_3017, double z_3018, Jo o_3019, Object i_3020p) {
final double i_3020 = i_3020p == null ? 0. : (Js.n(i_3020p));
return new Arr(new Jo(F7, (Object) (t_3017), "linear"), new Jo().com("t", (Object) (t_3017 + 0.8)).com("p", new Arr((Object) (0.), (Object) (z_3018))).copiaDe((Jo) (this.PASSO_3015.get(i_3020 % 2.))).copiaDe(o_3019).com("ease", "out"), new Jo(F8, (Object) (t_3017 + 1.9), new Arr((Object) (0.), (Object) (z_3018 - 0.3)), "linear"));
    }

    Arr ergue_3649(double I_3026, double z_3027) {
return new Arr(new Jo(F7, (Object) (I_3026 - 5.4), "linear"), new Jo(F9, (Object) (I_3026 - 4.), "Aperta B", new Arr((Object) (0.), (Object) (z_3027 - 2.4)), (Object) (0.), (Object) (8.), (Object) (34.), (Object) (-30.), (Object) (8.), (Object) (4.), (Object) (0.), (Object) (0.), new Arr((Object) (-3.2), (Object) (0.), (Object) (-8.6)), new Arr((Object) (3.), (Object) (0.), (Object) (4.4)), new Arr((Object) (40.), (Object) (-84.)), (Object) (0.), new Arr((Object) (34.), (Object) (-52.)), (Object) (0.2), "out"), new Jo(F7, (Object) (I_3026 - 2.9), "linear"), new Jo().com("t", (Object) (I_3026 - 1.5)).com("nome", "Ergue o escudo").com("p", new Arr((Object) (0.), (Object) (z_3027))).copiaDe(this.GUA_3011).com("h", (Object) (9.6)).com("lean", (Object) (9.)).com("la", new Arr((Object) (20.), (Object) (6.))).com("ease", "in"), new Jo().com("t", (Object) (I_3026)).com("p", new Arr((Object) (0.), (Object) (z_3027))).copiaDe(this.GUA_3011).com("ease", "out"));
    }

    Arr devolve_3650(double I_3029, double z_3030) {
return new Arr(Js.junta(new Jo().com("t", (Object) (I_3029 + 0.8)).com("nome", "Aguenta a pancada").com("p", new Arr((Object) (0.), (Object) (z_3030 - 2.2))).copiaDe(this.GUA_3011).com("arrasta", (Object) (1.)).com("h", (Object) (8.4)).com("lean", (Object) (1.)).com("la", new Arr((Object) (20.), (Object) (0.))).com("le", (Object) (0.5)).com("hp", (Object) (6.)).com("ease", "out"), new Jo().com("t", (Object) (I_3029 + 3.)).com("p", new Arr((Object) (0.), (Object) (z_3030 - 2.2))).copiaDe(this.GUA_3011).com("arrasta", (Object) (1.)).com("h", (Object) (8.2)).com("lean", (Object) (5.)).com("la", new Arr((Object) (20.), (Object) (-4.))).com("le", (Object) (0.5)).com("hp", (Object) (4.)).com("ease", "inout"), new Jo().com("t", (Object) ((I_3029 + this.m_luta_b.RES_2939) - 1.2)).com("p", new Arr((Object) (0.), (Object) (z_3030 - 2.6))).copiaDe(this.GUA_3011).com("h", (Object) (7.8)).com("lean", (Object) (6.)).com("cy", (Object) (-14.)).com("la", new Arr((Object) (14.), (Object) (-6.))).com("le", (Object) (0.6)).com("hp", (Object) (2.)).com("ease", "inout"), new Jo().com("t", (Object) (I_3029 + this.m_luta_b.RES_2939)).com("p", new Arr((Object) (0.), (Object) (z_3030))).copiaDe(this.GUA_3011).com("h", (Object) (8.6)).com("lean", (Object) (18.)).com("cy", (Object) (-4.)).com("la", new Arr((Object) (20.), (Object) (-4.))).com("ease", "in"), new Jo().com("t", (Object) ((I_3029 + this.m_luta_b.RES_2939) + 1.1)).com("nome", "Devolve").com("p", new Arr((Object) (0.), (Object) (z_3030 + 3.2))).copiaDe(this.GUA_3011).com("fl", new Arr((Object) (3.), (Object) (0.), (Object) (7.))).com("h", (Object) (9.4)).com("lean", (Object) (27.)).com("cy", (Object) (10.)).com("la", new Arr((Object) (34.), (Object) (4.))).com("xl", (Object) (1.15)).com("ra", new Arr((Object) (2.), (Object) (-8.))).com("hp", (Object) (-10.)).com("ease", "out"), new Jo(F10, (Object) ((I_3029 + this.m_luta_b.RES_2939) + 3.), new Arr((Object) (0.), (Object) (z_3030 + 2.9)), (Object) (9.2), (Object) (24.), "inout"), new Jo(F7, (Object) ((I_3029 + this.m_luta_b.RES_2939) + 9.), "linear"), new Jo().com("t", (Object) ((I_3029 + this.m_luta_b.RES_2939) + 14.5)).com("nome", "Encara por cima").com("p", new Arr((Object) (0.), (Object) (z_3030 + 2.))).copiaDe(this.GUA_3011).com("h", (Object) (11.)).com("lean", (Object) (3.)).com("cy", (Object) (-8.)).com("hp", (Object) (-8.)).com("fr", new Arr((Object) (-3.), (Object) (0.), (Object) (-5.))).com("fl", new Arr((Object) (3.), (Object) (0.), (Object) (3.6))).com("ra", new Arr((Object) (24.), (Object) (-66.))).com("re", (Object) (0.2)).com("la", new Arr((Object) (20.), (Object) (-24.))).com("ease", "inout"), new Jo(F7, (Object) ((I_3029 + this.m_luta_b.RES_2939) + 18.), "linear"), Js.esp(this.desce_3653((I_3029 + this.m_luta_b.RES_2939) + 26., z_3030 + 2.))));
    }

    Jo mole_3652(double t_3022, double z_3023, Jo o_3024) {
return (new Jo().com("t", (Object) (t_3022)).com("p", new Arr((Object) (0.), (Object) (z_3023))).copiaDe(this.BB_3009).com("h", (Object) (9.2)).com("lean", (Object) (30.)).com("cy", (Object) (4.)).com("tilt", (Object) (5.)).com("hp", (Object) (30.)).com("hx", (Object) (0.)).com("hz", (Object) (0.)).com("ra", new Arr((Object) (12.), (Object) (-84.))).com("re", (Object) (0.)).com("la", new Arr((Object) (-26.), (Object) (-62.))).com("le", (Object) (0.2)).copiaDe(o_3024));
    }

    Arr desce_3653(double t_3032, double z_3033) {
return new Arr(new Jo(F11, (Object) (t_3032), "Em guarda", new Arr((Object) (0.), (Object) (z_3033)), (Object) (11.6), (Object) (3.), (Object) (-12.), (Object) (0.), (Object) (0.), new Arr((Object) (-2.8), (Object) (0.), (Object) (-2.6)), new Arr((Object) (2.8), (Object) (0.), (Object) (2.)), new Arr((Object) (18.), (Object) (-72.)), (Object) (0.1), new Arr((Object) (-20.), (Object) (-60.)), (Object) (0.1), "inout"), new Jo(F7, (Object) (160.), "linear"));
    }

    private void inicio0() {
{
this.L_3007 = this.m_luta_b.LutaB_3006;
this.R_3008 = this.m_luta_b.RES_2939;
}
{
Js.nada((Arr) (p2.p(this.L_3007, (Arr) (p1.g(this.L_3007)))));
}
{
this.BB_3009 = new Jo(F0, new Arr((Object) (-3.4), (Object) (0.), (Object) (-4.8)), new Arr((Object) (3.), (Object) (0.), (Object) (4.2)));
}
{
this.INI_3010 = new Jo().com("vo", (Object) (1.)).com("t", (Object) (0.)).com("p", new Arr((Object) (0.), (Object) (0.))).com("h", (Object) (10.9)).com("yaw", (Object) (0.)).com("cy", (Object) (-14.)).com("lean", (Object) (7.)).com("tilt", (Object) (0.)).com("hp", (Object) (0.)).com("hx", (Object) (0.)).com("hz", (Object) (0.)).copiaDe(this.BB_3009).com("ra", new Arr((Object) (20.), (Object) (-48.))).com("re", (Object) (0.7)).com("la", new Arr((Object) (-18.), (Object) (-56.))).com("le", (Object) (0.2));
}
{
this.GUA_3011 = new Jo(F1, (Object) (9.3), (Object) (14.), (Object) (-6.), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (-2.), new Arr((Object) (-3.2), (Object) (0.), (Object) (-6.6)), new Arr((Object) (3.), (Object) (0.), (Object) (5.2)), new Arr((Object) (-30.), (Object) (-16.)), (Object) (0.2), new Arr((Object) (22.), (Object) (-9.)), (Object) (0.));
}
{
this.CARA_D_3012 = new Jo(F2, (Object) (10.5), (Object) (36.), (Object) (-15.), (Object) (-9.), (Object) (40.), (Object) (-14.), (Object) (-18.), new Arr((Object) (52.), (Object) (-14.)), (Object) (0.), new Arr((Object) (-40.), (Object) (-16.)), (Object) (0.));
this.CARA_E_3013 = new Jo(F2, (Object) (10.3), (Object) (-38.), (Object) (-13.), (Object) (9.), (Object) (-40.), (Object) (14.), (Object) (-16.), new Arr((Object) (48.), (Object) (-30.)), (Object) (0.), new Arr((Object) (-30.), (Object) (4.)), (Object) (0.));
}
{
this.BARR_3014 = new Jo(F3, (Object) (9.), (Object) (8.), (Object) (40.), (Object) (2.), (Object) (30.), (Object) (0.), (Object) (0.), new Arr((Object) (-22.), (Object) (-40.)), (Object) (0.4), new Arr((Object) (14.), (Object) (-46.)), (Object) (0.3));
}
{
this.PASSO_3015 = new Arr(new Jo(F0, new Arr((Object) (-3.4), (Object) (0.), (Object) (-6.6)), new Arr((Object) (3.), (Object) (0.), (Object) (3.4))), new Jo(F0, new Arr((Object) (-3.2), (Object) (0.), (Object) (-4.)), new Arr((Object) (3.), (Object) (1.2), (Object) (5.))));
}
{
this.A_3034 = new Arr();
}
{
{
final double I_3035 = 27.;
final Arr H_3036 = new Arr(new Arr((Object) (5.), this.CARA_D_3012), new Arr((Object) (8.), this.BARR_3014), new Arr((Object) (11.), new Jo().copiaDe(this.CARA_D_3012).com("h", (Object) (9.8))), new Arr((Object) (14.), new Jo().copiaDe(this.CARA_E_3013).com("h", (Object) (9.8))), new Arr((Object) (17.), new Jo().copiaDe(this.BARR_3014).com("h", (Object) (8.2)).com("lean", (Object) (46.))), new Arr((Object) (20.), new Jo().copiaDe(this.CARA_E_3013).com("h", (Object) (8.8)).com("lean", (Object) (-6.)).com("hp", (Object) (-8.))));
Js.nada((Arr) (this.A_3034.put(0., new Arr(Js.junta(this.INI_3010, Js.esp(H_3036.flatMap(((Fn) (eu3647, a3647) -> {
final Object a3647_0 = Js.arg(a3647, 0);
final double t_3037 = Js.n(Js.get(a3647_0, 0.));
final Jo o_3038 = (Jo) (Js.get(a3647_0, 1.));
final Object i_3039 = Js.arg(a3647, 1);
return this.leva_3648(t_3037, (-3.) * (Js.n((Js.soma(i_3039, (Object) (1.))))), o_3038, i_3039);
}))), Js.esp(this.ergue_3649(I_3035, -19.)), Js.esp(this.devolve_3650(I_3035, -19.)))))));
Js.nada((String) (p3.p((Jo) (((Arr) (this.A_3034.get(0.))).get(2.)), "Apanha")));
}
}
{
{
final double I_3040 = 31.;
final Jo FORTE_3041 = new Jo().copiaDe(this.CARA_D_3012).com("h", (Object) (10.8)).com("cy", (Object) (56.)).com("lean", (Object) (-28.)).com("tilt", (Object) (-12.)).com("hx", (Object) (48.)).com("hp", (Object) (-28.)).com("fr", new Arr((Object) (-3.2), (Object) (0.), (Object) (-7.))).com("fl", new Arr((Object) (2.8), (Object) (2.6), (Object) (5.6)));
final Tudo.LArr_d tonto_3042 = (z_3043) -> {
return new Arr(this.mole_3652(11., z_3043, new Jo(F4, (Object) (8.2), (Object) (34.), (Object) (-7.))), this.mole_3652(15.5, z_3043, new Jo(F5, (Object) (7.6), (Object) (38.), (Object) (5.), (Object) (34.))), this.mole_3652(22., z_3043 - 1., new Jo(F6, (Object) (8.3), (Object) (31.), (Object) (-4.), (Object) (24.), new Arr((Object) (-20.), (Object) (-58.)))));
};
Js.nada((Arr) (this.A_3034.put(1., new Arr(Js.junta(this.INI_3010, Js.esp(this.leva_3648(7., -9., FORTE_3041, (Object) null)), Js.esp(tonto_3042.c(-10.)), Js.esp(this.ergue_3649(I_3040, -12.)), Js.esp(this.devolve_3650(I_3040, -12.)))))));
Js.nada((String) (p4.p((Jo) (((Arr) (this.A_3034.get(1.))).get(2.)), "Apanha")));
Js.nada((String) (p5.p((Jo) (((Arr) (this.A_3034.get(1.))).get(5.)), "Atordoado")));
final double X_3044 = p7.d((Jo) (((Arr) (p6.g(this.L_3007))).get(3.)));
Js.nada((Arr) (this.A_3034.put(3., new Arr(Js.junta(this.INI_3010, Js.esp(this.leva_3648(7., -9., FORTE_3041, (Object) null)), Js.esp(tonto_3042.c(-10.)), Js.esp(this.ergue_3649(I_3040, -12.)), new Jo().com("t", (Object) (I_3040 + 7.)).com("p", new Arr((Object) (0.), (Object) (-12.))).copiaDe(this.GUA_3011).com("h", (Object) (9.)).com("lean", (Object) (16.)).com("ease", "inout"), new Jo(F7, (Object) (I_3040 + 12.), "linear"), new Jo().com("t", (Object) (I_3040 + 15.5)).com("nome", "Espia por cima").com("p", new Arr((Object) (0.), (Object) (-12.))).copiaDe(this.GUA_3011).com("h", (Object) (10.5)).com("lean", (Object) (8.)).com("la", new Arr((Object) (21.), (Object) (-22.))).com("hp", (Object) (-4.)).com("ease", "inout"), new Jo().com("t", (Object) (X_3044)).com("p", new Arr((Object) (0.), (Object) (-12.))).copiaDe(this.GUA_3011).com("h", (Object) (10.6)).com("lean", (Object) (7.)).com("la", new Arr((Object) (20.), (Object) (-24.))).com("hp", (Object) (-4.)).com("ease", "inout"), Js.esp(this.desce_3653(X_3044 + 10., -12.)))))));
Js.nada((String) (p8.p((Jo) (((Arr) (this.A_3034.get(3.))).get(2.)), "Apanha")));
Js.nada((String) (p9.p((Jo) (((Arr) (this.A_3034.get(3.))).get(5.)), "Atordoado")));
}
}
    }

    private void inicio1() {
{
{
final double I_3045 = 33.;
Js.nada((Arr) (this.A_3034.put(2., new Arr(Js.junta(this.INI_3010, Js.esp(this.leva_3648(6., -8., new Jo().copiaDe(this.CARA_E_3013).com("cy", (Object) (-50.)).com("lean", (Object) (-22.)).com("hx", (Object) (-46.)), (Object) (1.))), this.mole_3652(10., -9., new Jo(F4, (Object) (8.6), (Object) (30.), (Object) (7.))), this.mole_3652(14.5, -9., new Jo(F5, (Object) (7.8), (Object) (37.), (Object) (-5.), (Object) (32.))), this.mole_3652(23., -10., new Jo(F6, (Object) (8.5), (Object) (29.), (Object) (4.), (Object) (16.), new Arr((Object) (-20.), (Object) (-58.)))), Js.esp(this.ergue_3649(I_3045, -11.)), Js.esp(this.devolve_3650(I_3045, -11.)))))));
Js.nada((String) (p10.p((Jo) (((Arr) (this.A_3034.get(2.))).get(2.)), "Apanha")));
Js.nada((String) (p11.p((Jo) (((Arr) (this.A_3034.get(2.))).get(5.)), "Atordoado")));
}
}
{
Js.nada((Arr) (p13.p(this.L_3007, ((Arr) (p12.g(this.L_3007))).map(((Fn) (eu3654, a3654) -> {
final Object m_3046 = Js.arg(a3654, 0);
final Object i_3047 = Js.arg(a3654, 1);
return (new Jo().copiaDe(m_3046).com("A", (Arr) (Js.get(this.A_3034, i_3047))).com("velho", m_3046));
})))));
}
    }
}
