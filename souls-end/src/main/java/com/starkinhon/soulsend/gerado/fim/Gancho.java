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



    void liga(Tudo t) {
        m_palco = t.palco;
        m_golpes_mistica = t.golpes_mistica;
        m_golpes_fim = t.golpes_fim;
        m_fx = t.fx;
    }
    void inicia() {
        inicio0();
    }


    Object f_7520(Jo n_6818) {
return this.m_golpes_mistica.monta_7013(this.m_palco.P_1069, n_6818);
    }

    Object f_7521() {
this.m_golpes_fim.todas_1264.tamanho(0.);
return null;
    }

    Object f_7522(double t_6819, Jo e_6820, Jo n_6821) {
this.m_golpes_mistica.quadro_7014(t_6819, e_6820, this.m_palco.P_1069, n_6821);
this.m_golpes_fim.luz_7007(this.m_fx.U_737);
return null;
    }

    private void inicio0() {
{
Js.nada((Fn) (p1.p(this.m_palco.Ganchos_1109, ((Fn) (e_, a_) -> this.f_7520((Jo) (Js.arg(a_, 0)))))));
}
{
Js.nada((Fn) (p2.p(this.m_palco.Ganchos_1109, ((Fn) (e_, a_) -> this.f_7521()))));
}
{
Js.nada((Fn) (p3.p(this.m_palco.Ganchos_1109, ((Fn) (e_, a_) -> this.f_7522(Js.n(Js.arg(a_, 0)),(Jo) (Js.arg(a_, 1)),(Jo) (Js.arg(a_, 2)))))));
}
    }
}
