// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.rtra;

import com.starkinhon.poderes.teatro.*;

@SuppressWarnings({"unused", "RedundantCast", "unchecked"})
public final class Deles_desenho {


    private static final Forma F0 = Forma.de("4", "5", "6", "7", "8", "9", "10", "11", "12", "3");
    private static final Forma F1 = Forma.de("RUNAS", "NOMES", "pinta", "pintaAnel", "letras");
    private static final Forma F2 = Forma.de("d", "W", "H");
    Jo RUNAS_976;
    Jo Desenho_977;

    void liga(Tudo t) {

    }
    void inicia() {
        inicio0();
    }


    Num.U8 pinta_4266(double n_978, double N_979, Jo M_980) {
return (Num.U8) (Tc.arte(((("r") + Js.s(n_978)) + ("_")) + Js.s(N_979), N_979));
    }

    Object pintaAnel_4267(Object n_981, Object N_982, Object M_983) {
return Tc.arte(((("a") + Js.s(n_981)) + ("_")) + Js.s(N_982), Js.z(N_982));
    }

    Jo letras_4268(Jo M_984) {
return (new Jo(F2, (Num.U8) (Tc.arte("l", 0.)), (Object) (256.), (Object) (160.)));
    }

    private void inicio0() {
{
this.RUNAS_976 = new Jo(F0, (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.));
}
{
this.Desenho_977 = new Jo(F1, this.RUNAS_976, new Jo(), ((Fn) (e_, a_) -> this.pinta_4266(Js.n(Js.arg(a_, 0)),Js.n(Js.arg(a_, 1)),(Jo) (Js.arg(a_, 2)))), ((Fn) (e_, a_) -> this.pintaAnel_4267(Js.arg(a_, 0),Js.arg(a_, 1),Js.arg(a_, 2))), ((Fn) (e_, a_) -> this.letras_4268((Jo) (Js.arg(a_, 0)))));
}
    }
}
