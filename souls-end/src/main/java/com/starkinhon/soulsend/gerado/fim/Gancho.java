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


    Object f_7619(Jo n_6903) {
return this.m_golpes_mistica.monta_7098(this.m_palco.P_1070, n_6903);
    }

    Object f_7620() {
this.m_golpes_fim.todas_1265.tamanho(0.);
return null;
    }

    Object f_7621(double t_6904, Jo e_6905, Jo n_6906) {
this.m_golpes_mistica.quadro_7099(t_6904, e_6905, this.m_palco.P_1070, n_6906);
this.m_golpes_fim.luz_7092(this.m_fx.U_738);
return null;
    }

    private void inicio0() {
{
Js.nada((Fn) (p1.p(this.m_palco.Ganchos_1110, ((Fn) (e_, a_) -> this.f_7619((Jo) (Js.arg(a_, 0)))))));
}
{
Js.nada((Fn) (p2.p(this.m_palco.Ganchos_1110, ((Fn) (e_, a_) -> this.f_7620()))));
}
{
Js.nada((Fn) (p3.p(this.m_palco.Ganchos_1110, ((Fn) (e_, a_) -> this.f_7621(Js.n(Js.arg(a_, 0)),(Jo) (Js.arg(a_, 1)),(Jo) (Js.arg(a_, 2)))))));
}
    }
}
