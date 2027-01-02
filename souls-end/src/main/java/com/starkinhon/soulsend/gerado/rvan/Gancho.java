// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.rvan;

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
    private static final Forma F1 = Forma.de("efeitos");
    private static final Forma F2 = Forma.de("n");
    double FLA_4351 = Double.NaN;
    Jo DELE_4352;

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


    Object f_4893(Jo g_4353) {
Object Ot0 = null;
Object Ot1 = null;
Object Ot2 = null;
final Jo t_4354 = ((Ot0 = (Jo) (Js.get(this.DELE_4352, (String) (p5.g(g_4353)))))) != null ? ((Jo) (Ot0)) : (new Jo());
Js.nada((String) (p6.p(g_4353, "fim")));
if ((Js.b(p7.g(t_4354)))) {
p9.p(g_4353, p8.g(t_4354));
}
if (((p10.g(t_4354)) != null)) {
p12.p(g_4353, p11.g(t_4354));
}
if ((Js.b(p13.g(t_4354)))) {
Js.nada((Fn) (p16.p(g_4353, ((Fn) (eu5241, a5241) -> {
final Object x_4355 = Js.arg(a5241, 0);
return (Object) (((Js.n(x_4355)) >= (Js.n(Js.get(p14.g(t_4354), 0.)))) && ((Js.n(x_4355)) < (Js.n(Js.get(p15.g(t_4354), 1.)))));
}))));
}
if ((Js.b(p17.g(t_4354)))) {
p19.p(g_4353, p18.g(t_4354));
}
final Object q0_4356 = Js.b((Ot1 = p20.g(g_4353))) ? Ot1 : (p21.g(g_4353));
p22.p(g_4353, q0_4356);
p23.p(g_4353, q0_4356);
final Object Te_4357 = (((Arr) (p25.g(t_4354))) != null) ? (Js.novo(this.m_deles_efeitos.Tempero_4280, this.m_palco.P_871, g_4353, (Arr) (p24.g(t_4354)))) : null;
final Object no_4358 = (Ot2 = p26.g(t_4354)) != null ? Ot2 : ((Object) (0.78));
Js.nada((Fn) (p47.p(g_4353, ((Fn) (eu5242, a5242) -> {
double dt3;
final Object tt_4359 = Js.arg(a5242, 0);
final Object e_4360 = Js.arg(a5242, 1);
final Object P__4361 = Js.arg(a5242, 2);
final Object r_4362 = p27.c(q0_4356, g_4353, tt_4359, e_4360, P__4361);
final Jo U_4363 = this.m_fx.U_504;
final double d_4364 = p29.d((Jo) (p28.g(U_4363)));
this.m_deles_fim.lugar_4542(U_4363);
p31.pd((Jo) (p30.g(U_4363)), d_4364);
final double am_4365 = ((this.m_mundo.su_4387((Js.n(tt_4359)) / 0.7)) * ((1. - (this.m_mundo.su_4387(((((Js.n(tt_4359)) - (p32.d(g_4353))) + 0.9)) / 0.9))))) * ((!Double.isNaN((dt3 = p33.d(e_4360))) ? dt3 : 1.));
p37.pd((Jo) (p34.g(U_4363)), Math.max(p36.d((Jo) (p35.g(U_4363))), (Js.n(no_4358)) * am_4365));
if ((((Js.b(this.FLA_4351)) && (Js.b(p38.g(g_4353)))) && (Js.b(p40.g(p39.g(g_4353)))))) {
final Object x_4366 = p43.g(p42.g(p41.g(g_4353)));
p45.pd(x_4366, Math.max(Js.n(p44.g(x_4366)), ((Js.n(no_4358)) * 1.15) * am_4365));
}
if ((Js.b(Te_4357))) {
p46.c(Te_4357, tt_4359, e_4360, P__4361);
}
return r_4362;
}))));
this.m_deles_mistica.monta_4543(this.m_palco.P_871, g_4353);
return null;
    }

    Object f_4894() {
this.m_deles_fim.todas_1057.tamanho(0.);
return null;
    }

    Object f_4895(double t_4372, Jo e_4373, Jo n_4374) {
this.larga_5243(t_4372, n_4374);
this.m_deles_mistica.quadro_4544(t_4372, e_4373, this.m_palco.P_871, n_4374);
this.m_deles_fim.luz_4537(this.m_fx.U_504);
return null;
    }

    Object larga_5243(double t_4368, Jo n_4369) {
Object Ot0 = null;
final double s_4370 = Tc.par("solta", 1000000000.);
if ((s_4370 > 100000000.)) {
return null;
}
if (!((Js.b(p48.g(n_4369))))) {
p50.p(n_4369, Js.b((Ot0 = p49.g(n_4369))) ? Ot0 : ((((Fn) (eu5298, a5298) -> {
return (Object) (false);
}))));
}
Js.nada((Fn) (p52.p(n_4369, ((Fn) (eu5299, a5299) -> {
boolean zt1;
final Object x_4371 = Js.arg(a5299, 0);
return (zt1 = (Js.n(x_4371)) >= (s_4370 + 0.1)) ? ((Object) (zt1)) : (p51.c(n_4369, x_4371));
}))));
return null;
    }

    private void inicio0() {
{
this.FLA_4351 = 0.;
this.DELE_4352 = new Jo(F0, new Jo(F1, new Arr(new Arr("runa", "mR", (Object) (0.15), (Object) (0.65), (Object) (0.8)), new Arr("fer", "alvo", (Object) (1.), (Object) (1.3)), new Arr("fer", "mR", (Object) (1.92), (Object) (0.6)))), new Jo(F1, new Arr(new Arr("runa", "peito", (Object) (0.25), (Object) (2.2), (Object) (1.9), new Jo(F2, (Object) (8.))), new Arr("fer", "peito", (Object) (2.6), (Object) (3.)))), new Jo(F1, new Arr(new Arr("runa", "pe", (Object) (0.1), (Object) (0.8), (Object) (1.7)), new Arr("fer", "pe", (Object) (0.5), (Object) (1.8)), new Arr("fer", "pe", (Object) (1.02), (Object) (1.8)))), new Jo(F1, new Arr(new Arr("runa", "pe", (Object) (0.05), (Object) (0.8), (Object) (1.7)), new Arr("fer", "alvo", (Object) (1.92), (Object) (0.8)), new Arr("fer", "alvo", (Object) (4.4), (Object) (1.1)), new Arr("fer", "alvo", (Object) (5.47), (Object) (2.4)))), new Jo(F1, new Arr(new Arr("runa", "peito", (Object) (0.35), (Object) (1.25), (Object) (1.2), new Jo(F2, (Object) (8.))))));
}
{
Js.nada((Fn) (p2.p(this.m_palco.Ganchos_913, ((Fn) (e_, a_) -> this.f_4893((Jo) (Js.arg(a_, 0)))))));
}
{
Js.nada((Fn) (p3.p(this.m_palco.Ganchos_913, ((Fn) (e_, a_) -> this.f_4894()))));
}
{
Js.nada((Fn) (p4.p(this.m_palco.Ganchos_913, ((Fn) (e_, a_) -> this.f_4895(Js.n(Js.arg(a_, 0)),(Jo) (Js.arg(a_, 1)),(Jo) (Js.arg(a_, 2)))))));
}
    }
}
