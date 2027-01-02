// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.dama;

import com.starkinhon.poderes.teatro.*;

@SuppressWarnings({"unused", "RedundantCast", "unchecked"})
public final class Fim_desenho {


    private static final Forma F0 = Forma.de("4", "5", "6", "7", "8", "9", "10", "11", "12", "3");
    private static final Forma F1 = Forma.de("RUNAS", "NOMES", "pinta", "pintaAnel", "letras");
    private static final Forma F2 = Forma.de("d", "W", "H");
    Jo RUNAS_2129;
    Jo Desenho_2130;

    void liga(Tudo t) {

    }
    void inicia() {
        inicio0();
    }


    Num.U8 pinta_3974(double n_2131, double N_2132, Jo M_2133) {
return (Num.U8) (Tc.arte(((("r") + Js.s(n_2131)) + ("_")) + Js.s(N_2132), N_2132));
    }

    Object pintaAnel_3975(Object n_2134, Object N_2135, Object M_2136) {
return Tc.arte(((("a") + Js.s(n_2134)) + ("_")) + Js.s(N_2135), Js.z(N_2135));
    }

    Jo letras_3976(Object M_2137) {
return (new Jo(F2, Tc.arte("l", 0.), (Object) (256.), (Object) (160.)));
    }

    private void inicio0() {
{
this.RUNAS_2129 = new Jo(F0, (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.));
}
{
this.Desenho_2130 = new Jo(F1, this.RUNAS_2129, new Jo(), ((Fn) (e_, a_) -> this.pinta_3974(Js.n(Js.arg(a_, 0)),Js.n(Js.arg(a_, 1)),(Jo) (Js.arg(a_, 2)))), ((Fn) (e_, a_) -> this.pintaAnel_3975(Js.arg(a_, 0),Js.arg(a_, 1),Js.arg(a_, 2))), ((Fn) (e_, a_) -> this.letras_3976(Js.arg(a_, 0))));
}
    }
}
