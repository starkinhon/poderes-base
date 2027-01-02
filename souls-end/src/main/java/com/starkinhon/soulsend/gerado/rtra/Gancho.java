// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.rtra;

import com.starkinhon.poderes.teatro.*;

@SuppressWarnings({"unused", "RedundantCast", "unchecked"})
public final class Gancho {
    Palco m_palco;
    Deles_efeitos m_deles_efeitos;
    Fx m_fx;
    Deles_fim m_deles_fim;
    Mundo m_mundo;
    Deles_mistica m_deles_mistica;
    private static final Ps p1 = new Ps("su");
    private static final Ps p2 = new Ps("monta");
    private static final Ps p3 = new Ps("antes");
    private static final Ps p4 = new Ps("depois");
    private static final Ps p5 = new Ps("id");
    private static final Ps p6 = new Ps("skin");
    private static final Ps p7 = new Ps("junta");
    private static final Ps p8 = new Ps("junta");
    private static final Ps p9 = new Ps("junta");
    private static final Ps p10 = new Ps("larga");
    private static final Ps p11 = new Ps("larga");
    private static final Ps p12 = new Ps("larga");
    private static final Ps p13 = new Ps("semCorpo");
    private static final Ps p14 = new Ps("semCorpo");
    private static final Ps p15 = new Ps("semCorpo");
    private static final Ps p16 = new Ps("semCorpo");
    private static final Ps p17 = new Ps("acende");
    private static final Ps p18 = new Ps("acende");
    private static final Ps p19 = new Ps("acende");
    private static final Ps p20 = new Ps("_q");
    private static final Ps p21 = new Ps("quadro");
    private static final Ps p22 = new Ps("_q");
    private static final Ps p23 = new Ps("quadro");
    private static final Ps p24 = new Ps("efeitos");
    private static final Ps p25 = new Ps("efeitos");
    private static final Ps p26 = new Ps("ceu");
    private static final Ps p27 = new Ps("call");
    private static final Ps p28 = new Ps("uDes");
    private static final Ps p29 = new Ps("value");
    private static final Ps p30 = new Ps("uDes");
    private static final Ps p31 = new Ps("value");
    private static final Ps p32 = new Ps("FIM");
    private static final Ps p33 = new Ps("corta");
    private static final Ps p34 = new Ps("uDark");
    private static final Ps p35 = new Ps("uDark");
    private static final Ps p36 = new Ps("value");
    private static final Ps p37 = new Ps("value");
    private static final Ps p38 = new Ps("ceuU");
    private static final Ps p39 = new Ps("ceuU");
    private static final Ps p40 = new Ps("uFla");
    private static final Ps p41 = new Ps("ceuU");
    private static final Ps p42 = new Ps("uFla");
    private static final Ps p43 = new Ps("value");
    private static final Ps p44 = new Ps("x");
    private static final Ps p45 = new Ps("x");
    private static final Ps p46 = new Ps("em");
    private static final Ps p47 = new Ps("quadro");
    private static final Ps p48 = new Ps("_corpo");
    private static final Ps p49 = new Ps("semCorpo");
    private static final Ps p50 = new Ps("_corpo");
    private static final Ps p51 = new Ps("_corpo");
    private static final Ps p52 = new Ps("semCorpo");
    private static final Forma F0 = Forma.de("z", "x", "c", "v", "b");
    private static final Forma F1 = Forma.de("ceu", "efeitos", "semCorpo");
    private static final Forma F2 = Forma.de("efeitos");
    double FLA_4133 = Double.NaN;
    Jo DELE_4134;

    void liga(Tudo t) {
        m_palco = t.palco;
        m_deles_efeitos = t.deles_efeitos;
        m_fx = t.fx;
        m_deles_fim = t.deles_fim;
        m_mundo = t.mundo;
        m_deles_mistica = t.deles_mistica;
    }
    void inicia() {
        inicio0();
    }


    Object f_4609(Jo g_4135) {
Object Ot0 = null;
Object Ot1 = null;
Object Ot2 = null;
final Jo t_4136 = ((Ot0 = (Jo) (Js.get(this.DELE_4134, (String) (p5.g(g_4135)))))) != null ? ((Jo) (Ot0)) : (new Jo());
Js.nada((String) (p6.p(g_4135, "fim")));
if ((Js.b(p7.g(t_4136)))) {
p9.p(g_4135, p8.g(t_4136));
}
if (((p10.g(t_4136)) != null)) {
p12.p(g_4135, p11.g(t_4136));
}
if ((((Arr) (p13.g(t_4136))) != null)) {
Js.nada((Fn) (p16.p(g_4135, ((Fn) (eu4909, a4909) -> {
final Object x_4137 = Js.arg(a4909, 0);
return (Object) (((Js.n(x_4137)) >= (Js.n(((Arr) (p14.g(t_4136))).get(0.)))) && ((Js.n(x_4137)) < (Js.n(((Arr) (p15.g(t_4136))).get(1.)))));
}))));
}
if ((Js.b(p17.g(t_4136)))) {
p19.p(g_4135, p18.g(t_4136));
}
final Object q0_4138 = Js.b((Ot1 = p20.g(g_4135))) ? Ot1 : (p21.g(g_4135));
p22.p(g_4135, q0_4138);
p23.p(g_4135, q0_4138);
final Object Te_4139 = (((Arr) (p25.g(t_4136))) != null) ? (Js.novo(this.m_deles_efeitos.Tempero_4062, this.m_palco.P_871, g_4135, (Arr) (p24.g(t_4136)))) : null;
final double no_4140 = (Ot2 = p26.g(t_4136)) != null ? (Js.n(Ot2)) : 0.78;
Js.nada((Fn) (p47.p(g_4135, ((Fn) (eu4910, a4910) -> {
double dt3;
final Object tt_4141 = Js.arg(a4910, 0);
final Object e_4142 = Js.arg(a4910, 1);
final Object P__4143 = Js.arg(a4910, 2);
final Object r_4144 = p27.c(q0_4138, g_4135, tt_4141, e_4142, P__4143);
final Jo U_4145 = this.m_fx.U_504;
final double d_4146 = p29.d((Jo) (p28.g(U_4145)));
this.m_deles_fim.lugar_4325(U_4145);
p31.pd((Jo) (p30.g(U_4145)), d_4146);
final double am_4147 = ((this.m_mundo.su_4169((Js.n(tt_4141)) / 0.7)) * ((1. - (this.m_mundo.su_4169(((((Js.n(tt_4141)) - (p32.d(g_4135))) + 0.9)) / 0.9))))) * ((!Double.isNaN((dt3 = p33.d(e_4142))) ? dt3 : 1.));
p37.pd((Jo) (p34.g(U_4145)), Math.max(p36.d((Jo) (p35.g(U_4145))), no_4140 * am_4147));
if ((((Js.b(this.FLA_4133)) && (Js.b(p38.g(g_4135)))) && (Js.b(p40.g(p39.g(g_4135)))))) {
final Object x_4148 = p43.g(p42.g(p41.g(g_4135)));
p45.pd(x_4148, Math.max(Js.n(p44.g(x_4148)), (no_4140 * 1.15) * am_4147));
}
if ((Js.b(Te_4139))) {
p46.c(Te_4139, tt_4141, e_4142, P__4143);
}
return r_4144;
}))));
this.m_deles_mistica.monta_4326(this.m_palco.P_871, g_4135);
return null;
    }

    Object f_4610() {
this.m_deles_fim.todas_1058.tamanho(0.);
return null;
    }

    Object f_4611(double t_4154, Jo e_4155, Jo n_4156) {
this.larga_4911(t_4154, n_4156);
this.m_deles_mistica.quadro_4327(t_4154, e_4155, this.m_palco.P_871, n_4156);
this.m_deles_fim.luz_4320(this.m_fx.U_504);
return null;
    }

    Object larga_4911(double t_4150, Jo n_4151) {
Object Ot0 = null;
final double s_4152 = Tc.par("solta", 1000000000.);
if ((s_4152 > 100000000.)) {
return null;
}
if (!((Js.b(p48.g(n_4151))))) {
p50.p(n_4151, Js.b((Ot0 = p49.g(n_4151))) ? Ot0 : ((((Fn) (eu4953, a4953) -> {
return (Object) (false);
}))));
}
Js.nada((Fn) (p52.p(n_4151, ((Fn) (eu4954, a4954) -> {
boolean zt1;
final Object x_4153 = Js.arg(a4954, 0);
return (zt1 = (Js.n(x_4153)) >= (s_4152 + 0.1)) ? ((Object) (zt1)) : (p51.c(n_4151, x_4153));
}))));
return null;
    }

    private void inicio0() {
{
this.FLA_4133 = 0.;
this.DELE_4134 = new Jo(F0, new Jo(F1, (Object) (0.35), new Arr(), new Arr((Object) (-9.), (Object) (99.))), new Jo(F2, new Arr(new Arr("runa", "mR", (Object) (0.3), (Object) (0.75), (Object) (0.75)), new Arr("runa", "mR", (Object) (2.6), (Object) (0.8), (Object) (0.75)), new Arr("fer", "alvo", (Object) (3.89), (Object) (2.)))), new Jo(F2, new Arr(new Arr("runa", "pe", (Object) (3.35), (Object) (1.3), (Object) (2.1)), new Arr("fer", "pe", (Object) (3.42), (Object) (1.4)), new Arr("fer", "pe", (Object) (4.36), (Object) (2.)))), new Jo(F2, new Arr(new Arr("fer", "pe", (Object) (2.), (Object) (2.)), new Arr("fer", "alvo", (Object) (2.64), (Object) (1.2)), new Arr("fer", "alvo", (Object) (6.62), (Object) (1.4)))), new Jo(F1, (Object) (0.35), new Arr(), new Arr((Object) (-9.), (Object) (99.))));
}
{
Js.nada((Fn) (p2.p(this.m_palco.Ganchos_914, ((Fn) (e_, a_) -> this.f_4609((Jo) (Js.arg(a_, 0)))))));
}
{
Js.nada((Fn) (p3.p(this.m_palco.Ganchos_914, ((Fn) (e_, a_) -> this.f_4610()))));
}
{
Js.nada((Fn) (p4.p(this.m_palco.Ganchos_914, ((Fn) (e_, a_) -> this.f_4611(Js.n(Js.arg(a_, 0)),(Jo) (Js.arg(a_, 1)),(Jo) (Js.arg(a_, 2)))))));
}
    }
}
