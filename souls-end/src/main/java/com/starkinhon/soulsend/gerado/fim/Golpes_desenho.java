// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.fim;

import com.starkinhon.poderes.teatro.*;

@SuppressWarnings({"unused", "RedundantCast", "unchecked"})
public final class Golpes_desenho {


    private static final Forma F0 = Forma.de("4", "5", "6", "7", "8", "9", "10", "11", "12", "3");
    private static final Forma F1 = Forma.de("RUNAS", "NOMES", "pinta", "pintaAnel", "letras");
    private static final Forma F2 = Forma.de("d", "W", "H");
    Jo RUNAS_1183;
    Jo Desenho_1184;

    void liga(Tudo t) {

    }
    void inicia() {
        inicio0();
    }


    Num.U8 pinta_7173(double n_1185, double N_1186, Jo M_1187) {
return (Num.U8) (Tc.arte(((("r") + Js.s(n_1185)) + ("_")) + Js.s(N_1186), N_1186));
    }

    Num.U8 pintaAnel_7174(double n_1188, double N_1189, Jo M_1190) {
return (Num.U8) (Tc.arte(((("a") + Js.s(n_1188)) + ("_")) + Js.s(N_1189), N_1189));
    }

    Jo letras_7175(Jo M_1191) {
return (new Jo(F2, (Num.U8) (Tc.arte("l", 0.)), (Object) (256.), (Object) (160.)));
    }

    private void inicio0() {
{
this.RUNAS_1183 = new Jo(F0, (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.), (Object) (1.));
}
{
this.Desenho_1184 = new Jo(F1, this.RUNAS_1183, new Jo(), ((Fn) (e_, a_) -> this.pinta_7173(Js.n(Js.arg(a_, 0)),Js.n(Js.arg(a_, 1)),(Jo) (Js.arg(a_, 2)))), ((Fn) (e_, a_) -> this.pintaAnel_7174(Js.n(Js.arg(a_, 0)),Js.n(Js.arg(a_, 1)),(Jo) (Js.arg(a_, 2)))), ((Fn) (e_, a_) -> this.letras_7175((Jo) (Js.arg(a_, 0)))));
}
    }
}
