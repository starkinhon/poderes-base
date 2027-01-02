// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.rcla;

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

    double FLA_4107 = Double.NaN;
    Jo DELE_4108;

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


    Object f_4561(Jo g_4109) {
Object Ot0 = null;
Object Ot1 = null;
Object Ot2 = null;
final Jo t_4110 = ((Ot0 = (Jo) (Js.get(this.DELE_4108, (String) (p5.g(g_4109)))))) != null ? ((Jo) (Ot0)) : (new Jo());
Js.nada((String) (p6.p(g_4109, "fim")));
if ((Js.b(p7.g(t_4110)))) {
p9.p(g_4109, p8.g(t_4110));
}
if (((p10.g(t_4110)) != null)) {
p12.p(g_4109, p11.g(t_4110));
}
if ((Js.b(p13.g(t_4110)))) {
Js.nada((Fn) (p16.p(g_4109, ((Fn) (eu4863, a4863) -> {
final Object x_4111 = Js.arg(a4863, 0);
return (Object) (((Js.n(x_4111)) >= (Js.n(Js.get(p14.g(t_4110), 0.)))) && ((Js.n(x_4111)) < (Js.n(Js.get(p15.g(t_4110), 1.)))));
}))));
}
if ((Js.b(p17.g(t_4110)))) {
p19.p(g_4109, p18.g(t_4110));
}
final Object q0_4112 = Js.b((Ot1 = p20.g(g_4109))) ? Ot1 : (p21.g(g_4109));
p22.p(g_4109, q0_4112);
p23.p(g_4109, q0_4112);
final Object Te_4113 = (((Arr) (p25.g(t_4110))) != null) ? (Js.novo(this.m_deles_efeitos.Tempero_4036, this.m_palco.P_871, g_4109, (Arr) (p24.g(t_4110)))) : null;
final Object no_4114 = (Ot2 = p26.g(t_4110)) != null ? Ot2 : ((Object) (0.78));
Js.nada((Fn) (p47.p(g_4109, ((Fn) (eu4864, a4864) -> {
double dt3;
final Object tt_4115 = Js.arg(a4864, 0);
final Object e_4116 = Js.arg(a4864, 1);
final Object P__4117 = Js.arg(a4864, 2);
final Object r_4118 = p27.c(q0_4112, g_4109, tt_4115, e_4116, P__4117);
final Jo U_4119 = this.m_fx.U_504;
final double d_4120 = p29.d((Jo) (p28.g(U_4119)));
this.m_deles_fim.lugar_4298(U_4119);
p31.pd((Jo) (p30.g(U_4119)), d_4120);
final double am_4121 = ((this.m_mundo.su_4143((Js.n(tt_4115)) / 0.7)) * ((1. - (this.m_mundo.su_4143(((((Js.n(tt_4115)) - (p32.d(g_4109))) + 0.9)) / 0.9))))) * ((!Double.isNaN((dt3 = p33.d(e_4116))) ? dt3 : 1.));
p37.pd((Jo) (p34.g(U_4119)), Math.max(p36.d((Jo) (p35.g(U_4119))), (Js.n(no_4114)) * am_4121));
if ((((Js.b(this.FLA_4107)) && (Js.b(p38.g(g_4109)))) && (Js.b(p40.g(p39.g(g_4109)))))) {
final Object x_4122 = p43.g(p42.g(p41.g(g_4109)));
p45.pd(x_4122, Math.max(Js.n(p44.g(x_4122)), ((Js.n(no_4114)) * 1.15) * am_4121));
}
if ((Js.b(Te_4113))) {
p46.c(Te_4113, tt_4115, e_4116, P__4117);
}
return r_4118;
}))));
this.m_deles_mistica.monta_4299(this.m_palco.P_871, g_4109);
return null;
    }

    Object f_4562() {
this.m_deles_fim.todas_1057.tamanho(0.);
return null;
    }

    Object f_4563(double t_4128, Jo e_4129, Jo n_4130) {
this.larga_4865(t_4128, n_4130);
this.m_deles_mistica.quadro_4300(t_4128, e_4129, this.m_palco.P_871, n_4130);
this.m_deles_fim.luz_4293(this.m_fx.U_504);
return null;
    }

    Object larga_4865(double t_4124, Jo n_4125) {
Object Ot0 = null;
final double s_4126 = Tc.par("solta", 1000000000.);
if ((s_4126 > 100000000.)) {
return null;
}
if (!((Js.b(p48.g(n_4125))))) {
p50.p(n_4125, Js.b((Ot0 = p49.g(n_4125))) ? Ot0 : ((((Fn) (eu4919, a4919) -> {
return (Object) (false);
}))));
}
Js.nada((Fn) (p52.p(n_4125, ((Fn) (eu4920, a4920) -> {
boolean zt1;
final Object x_4127 = Js.arg(a4920, 0);
return (zt1 = (Js.n(x_4127)) >= (s_4126 + 0.1)) ? ((Object) (zt1)) : (p51.c(n_4125, x_4127));
}))));
return null;
    }

    private void inicio0() {
{
this.FLA_4107 = 0.;
this.DELE_4108 = (Jo) Js.json("{\"z\":{\"efeitos\":[[\"runa\",\"pe\",0.2,1.6,2.2],[\"fer\",[0,0.1,1.7],0.95,3.2],[\"fer\",\"alvo\",1.32,1.2]]},\"x\":{\"efeitos\":[[\"runa\",\"mR\",0.55,1,0.85],[\"fer\",\"mR\",1.5,0.8],[\"fer\",\"alvo\",1.7,1.3],[\"fer\",\"alvo\",2.79,1]]},\"c\":{\"efeitos\":[[\"runa\",\"pe\",0.1,1,2.1],[\"fer\",\"pe\",0.8,2.4],[\"runa\",\"pe\",2.5,1.5,7,{\"em\":3.9,\"n\":8}],[\"fer\",\"pe\",3.64,6.5,{\"em\":3.9}]]},\"v\":{\"efeitos\":[[\"runa\",\"pe\",0.5,3.9,2.7],[\"runa\",\"alvo\",1.2,3.1,8.5,{\"n\":9}],[\"fer\",\"alvo\",2.68,7],[\"fer\",\"alvo\",4.38,7]]},\"b\":{\"efeitos\":[[\"runa\",\"pe\",0.2,1.9,2.5],[\"fer\",\"pe\",1.17,4],[\"fer\",\"alvo\",4.05,1.4],[\"fer\",\"alvo\",5.65,1.6]]}}");
}
{
Js.nada((Fn) (p2.p(this.m_palco.Ganchos_913, ((Fn) (e_, a_) -> this.f_4561((Jo) (Js.arg(a_, 0)))))));
}
{
Js.nada((Fn) (p3.p(this.m_palco.Ganchos_913, ((Fn) (e_, a_) -> this.f_4562()))));
}
{
Js.nada((Fn) (p4.p(this.m_palco.Ganchos_913, ((Fn) (e_, a_) -> this.f_4563(Js.n(Js.arg(a_, 0)),(Jo) (Js.arg(a_, 1)),(Jo) (Js.arg(a_, 2)))))));
}
    }
}
