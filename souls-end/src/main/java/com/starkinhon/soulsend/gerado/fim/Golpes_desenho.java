// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.fim;

import com.starkinhon.poderes.teatro.*;

@SuppressWarnings({"unused", "RedundantCast", "unchecked"})
public final class Golpes_desenho {


    private static final Forma F0 = Forma.de("4", "5", "6", "7", "8", "9", "10", "11", "12", "3");
    private static final Forma F1 = Forma.de("RUNAS", "NOMES", "pinta", "pintaAnel", "letras");
    private static final Forma F2 = Forma.de("d", "W", "H");
    Jo RUNAS_1182;
    Jo Desenho_1183;

    void liga(Tudo t) {

    }
    void inicia() {
        inicio0();
    }


    Num.U8 pinta_6953(double n_1184, double N_1185, Jo M_1186) {
return (Num.U8) (Tc.arte(((("r") + Js.s(n_1184)) + ("_")) + Js.s(N_1185), N_1185));
    }

    Num.U8 pintaAnel_6954(double n_1187, double N_1188, Jo M_1189) {
return (Num.U8) (Tc.arte(((("a") + Js.s(n_1187)) + ("_")) + Js.s(N_1188), N_1188));
    }

    Jo letras_6955(Jo M_1190) {
return (new Jo(F2, (Num.U8) (Tc.arte("l", 0.)), (Object) (256.), (Object) (160.)));
    }

    private void inicio0() {
{
this.RUNAS_1182 = new Jo(F0, (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.));
}
{
this.Desenho_1183 = new Jo(F1, this.RUNAS_1182, new Jo(), ((Fn) (e_, a_) -> this.pinta_6953(Js.n(Js.arg(a_, 0)),Js.n(Js.arg(a_, 1)),(Jo) (Js.arg(a_, 2)))), ((Fn) (e_, a_) -> this.pintaAnel_6954(Js.n(Js.arg(a_, 0)),Js.n(Js.arg(a_, 1)),(Jo) (Js.arg(a_, 2)))), ((Fn) (e_, a_) -> this.letras_6955((Jo) (Js.arg(a_, 0)))));
}
    }
}
