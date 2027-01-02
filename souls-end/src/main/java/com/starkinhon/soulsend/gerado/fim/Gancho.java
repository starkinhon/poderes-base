// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.fim;

import com.starkinhon.poderes.teatro.*;

@SuppressWarnings({"unused", "RedundantCast", "unchecked"})
public final class Gancho {
    Palco m_palco;
    Golpes_mistica m_golpes_mistica;
    Golpes_fim m_golpes_fim;
    Fx m_fx;
    private static final Ps p1 = new Ps("monta");
    private static final Ps p2 = new Ps("antes");
    private static final Ps p3 = new Ps("depois");
    private static final Ps p4 = new Ps("_corpo");
    private static final Ps p5 = new Ps("semCorpo");
    private static final Ps p6 = new Ps("_corpo");
    private static final Ps p7 = new Ps("_corpo");
    private static final Ps p8 = new Ps("semCorpo");



    void liga(Tudo t) {
        m_palco = t.palco;
        m_golpes_mistica = t.golpes_mistica;
        m_golpes_fim = t.golpes_fim;
        m_fx = t.fx;
    }
    void inicia() {
        inicio0();
    }


    Object f_7783(Jo n_7049) {
return this.m_golpes_mistica.monta_7250(this.m_palco.P_1070, n_7049);
    }

    Object f_7784() {
this.m_golpes_fim.todas_1265.tamanho(0.);
return null;
    }

    Object f_7785(double t_7055, Jo e_7056, Jo n_7057) {
this.larga_8292(t_7055, n_7057);
this.m_golpes_mistica.quadro_7251(t_7055, e_7056, this.m_palco.P_1070, n_7057);
this.m_golpes_fim.luz_7244(this.m_fx.U_738);
return null;
    }

    Object larga_8292(double t_7051, Jo n_7052) {
Object Ot0 = null;
final double s_7053 = Tc.par("solta", 1000000000.);
if ((s_7053 > 100000000.)) {
return null;
}
if (!((Js.b(p4.g(n_7052))))) {
p6.p(n_7052, Js.b((Ot0 = p5.g(n_7052))) ? Ot0 : ((((Fn) (eu8365, a8365) -> {
return (Object) (false);
}))));
}
Js.nada((Fn) (p8.p(n_7052, ((Fn) (eu8366, a8366) -> {
boolean zt1;
final Object x_7054 = Js.arg(a8366, 0);
return (zt1 = (Js.n(x_7054)) >= (s_7053 + 0.1)) ? ((Object) (zt1)) : (p7.c(n_7052, x_7054));
}))));
return null;
    }

    private void inicio0() {
{
Js.nada((Fn) (p1.p(this.m_palco.Ganchos_1110, ((Fn) (e_, a_) -> this.f_7783((Jo) (Js.arg(a_, 0)))))));
}
{
Js.nada((Fn) (p2.p(this.m_palco.Ganchos_1110, ((Fn) (e_, a_) -> this.f_7784()))));
}
{
Js.nada((Fn) (p3.p(this.m_palco.Ganchos_1110, ((Fn) (e_, a_) -> this.f_7785(Js.n(Js.arg(a_, 0)),(Jo) (Js.arg(a_, 1)),(Jo) (Js.arg(a_, 2)))))));
}
    }
}
