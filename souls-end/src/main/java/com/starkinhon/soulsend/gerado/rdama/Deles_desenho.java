// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.rdama;

import com.starkinhon.poderes.teatro.*;

@SuppressWarnings({"unused", "RedundantCast", "unchecked"})
public final class Deles_desenho {


    private static final Forma F0 = Forma.de("4", "5", "6", "7", "8", "9", "10", "11", "12", "3");
    private static final Forma F1 = Forma.de("RUNAS", "NOMES", "pinta", "pintaAnel", "letras");
    private static final Forma F2 = Forma.de("d", "W", "H");
    Jo RUNAS_977;
    Jo Desenho_978;

    void liga(Tudo t) {

    }
    void inicia() {
        inicio0();
    }


    Num.U8 pinta_4592(double n_979, double N_980, Jo M_981) {
return (Num.U8) (Tc.arte(((("r") + Js.s(n_979)) + ("_")) + Js.s(N_980), N_980));
    }

    Object pintaAnel_4593(Object n_982, Object N_983, Object M_984) {
return Tc.arte(((("a") + Js.s(n_982)) + ("_")) + Js.s(N_983), Js.z(N_983));
    }

    Jo letras_4594(Jo M_985) {
return (new Jo(F2, (Num.U8) (Tc.arte("l", 0.)), (Object) (256.), (Object) (160.)));
    }

    private void inicio0() {
{
this.RUNAS_977 = new Jo(F0, (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.));
}
{
this.Desenho_978 = new Jo(F1, this.RUNAS_977, new Jo(), ((Fn) (e_, a_) -> this.pinta_4592(Js.n(Js.arg(a_, 0)),Js.n(Js.arg(a_, 1)),(Jo) (Js.arg(a_, 2)))), ((Fn) (e_, a_) -> this.pintaAnel_4593(Js.arg(a_, 0),Js.arg(a_, 1),Js.arg(a_, 2))), ((Fn) (e_, a_) -> this.letras_4594((Jo) (Js.arg(a_, 0)))));
}
    }
}
