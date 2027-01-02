// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.dama;

import com.starkinhon.poderes.teatro.*;

@SuppressWarnings({"unused", "RedundantCast", "unchecked"})
public final class Fim_desenho {


    private static final Forma F0 = Forma.de("4", "5", "6", "7", "8", "9", "10", "11", "12", "3");
    private static final Forma F1 = Forma.de("RUNAS", "NOMES", "pinta", "pintaAnel", "letras");
    private static final Forma F2 = Forma.de("d", "W", "H");
    Jo RUNAS_2122;
    Jo Desenho_2123;

    void liga(Tudo t) {

    }
    void inicia() {
        inicio0();
    }


    Num.U8 pinta_3895(double n_2124, double N_2125, Jo M_2126) {
return (Num.U8) (Tc.arte(((("r") + Js.s(n_2124)) + ("_")) + Js.s(N_2125), N_2125));
    }

    Object pintaAnel_3896(Object n_2127, Object N_2128, Object M_2129) {
return Tc.arte(((("a") + Js.s(n_2127)) + ("_")) + Js.s(N_2128), Js.z(N_2128));
    }

    Jo letras_3897(Object M_2130) {
return (new Jo(F2, Tc.arte("l", 0.), (Object) (256.), (Object) (160.)));
    }

    private void inicio0() {
{
this.RUNAS_2122 = new Jo(F0, (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.));
}
{
this.Desenho_2123 = new Jo(F1, this.RUNAS_2122, new Jo(), ((Fn) (e_, a_) -> this.pinta_3895(Js.n(Js.arg(a_, 0)),Js.n(Js.arg(a_, 1)),(Jo) (Js.arg(a_, 2)))), ((Fn) (e_, a_) -> this.pintaAnel_3896(Js.arg(a_, 0),Js.arg(a_, 1),Js.arg(a_, 2))), ((Fn) (e_, a_) -> this.letras_3897(Js.arg(a_, 0))));
}
    }
}
