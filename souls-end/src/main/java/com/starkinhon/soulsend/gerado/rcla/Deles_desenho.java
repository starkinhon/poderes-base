// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.rcla;

import com.starkinhon.poderes.teatro.*;

@SuppressWarnings({"unused", "RedundantCast", "unchecked"})
public final class Deles_desenho {


    private static final Forma F0 = Forma.de("4", "5", "6", "7", "8", "9", "10", "11", "12", "3");
    private static final Forma F1 = Forma.de("RUNAS", "NOMES", "pinta", "pintaAnel", "letras");
    private static final Forma F2 = Forma.de("d", "W", "H");
    Jo RUNAS_975;
    Jo Desenho_976;

    void liga(Tudo t) {

    }
    void inicia() {
        inicio0();
    }


    Num.U8 pinta_4239(double n_977, double N_978, Jo M_979) {
return (Num.U8) (Tc.arte(((("r") + Js.s(n_977)) + ("_")) + Js.s(N_978), N_978));
    }

    Object pintaAnel_4240(Object n_980, Object N_981, Object M_982) {
return Tc.arte(((("a") + Js.s(n_980)) + ("_")) + Js.s(N_981), Js.z(N_981));
    }

    Jo letras_4241(Jo M_983) {
return (new Jo(F2, (Num.U8) (Tc.arte("l", 0.)), (Object) (256.), (Object) (160.)));
    }

    private void inicio0() {
{
this.RUNAS_975 = new Jo(F0, (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.));
}
{
this.Desenho_976 = new Jo(F1, this.RUNAS_975, new Jo(), ((Fn) (e_, a_) -> this.pinta_4239(Js.n(Js.arg(a_, 0)),Js.n(Js.arg(a_, 1)),(Jo) (Js.arg(a_, 2)))), ((Fn) (e_, a_) -> this.pintaAnel_4240(Js.arg(a_, 0),Js.arg(a_, 1),Js.arg(a_, 2))), ((Fn) (e_, a_) -> this.letras_4241((Jo) (Js.arg(a_, 0)))));
}
    }
}
