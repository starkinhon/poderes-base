// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.rvan;

import com.starkinhon.poderes.teatro.*;

@SuppressWarnings({"unused", "RedundantCast", "unchecked"})
public final class Luta_corre {

    private static final Ps p1 = new Ps("z");
    private static final Ps p2 = new Ps("r");
    private static final Ps p3 = new Ps("z");
    private static final Ps p4 = new Ps("l");
    private static final Ps p5 = new Ps("r");
    private static final Ps p6 = new Ps("l");
    private static final Ps p7 = new Ps("nome");
    private static final Ps p8 = new Ps("t");
    private static final Ps p9 = new Ps("t");
    private static final Ps p10 = new Ps("t");
    private static final Ps p11 = new Ps("t");
    private static final Ps p12 = new Ps("nome");
    private static final Ps p13 = new Ps("nome");
    private static final Ps p14 = new Ps("cy");
    private static final Ps p15 = new Ps("cy");
    private static final Ps p16 = new Ps("ra");
    private static final Ps p17 = new Ps("ra");
    private static final Ps p18 = new Ps("ra");
    private static final Ps p19 = new Ps("la");
    private static final Ps p20 = new Ps("tilt");
    private static final Ps p21 = new Ps("tilt");
    private static final Ps p22 = new Ps("h");
    private static final Ps p23 = new Ps("h");
    private static final Ps p24 = new Ps("vo");
    private static final Ps p25 = new Ps("yaw");
    private static final Ps p26 = new Ps("p");
    private static final Ps p27 = new Ps("fr");
    private static final Ps p28 = new Ps("fl");
    private static final Ps p29 = new Ps("t");
    private static final Ps p30 = new Ps("t");
    private static final Ps p31 = new Ps("t");
    private static final Ps p32 = new Ps("t");
    private static final Ps p33 = new Ps("t");
    private static final Ps p34 = new Ps("t");
    private static final Ps p35 = new Ps("t");
    private static final Ps p36 = new Ps("t");
    private static final Ps p37 = new Ps("z");
    private static final Ps p38 = new Ps("z");
    private static final Ps p39 = new Ps("z");
    private static final Ps p40 = new Ps("z");
    private static final Forma F0 = Forma.de("r", "l");
    private static final Forma F1 = Forma.de("z");
    private static final Forma F2 = Forma.de("t", "h", "yaw", "cy", "lean", "tilt", "hp", "ra", "re", "la", "le", "ar", "sv", "kr", "kl", "xl");
    private static final Forma F3 = Forma.de("t");
    private static final Forma F4 = Forma.de("t", "nome", "h", "cy", "lean", "hp", "ra", "re", "la", "le");
    private static final Forma F5 = Forma.de("t", "h", "cy", "lean", "hp", "ra", "re", "la", "le");
    private static final Forma F6 = Forma.de("t", "lean", "hp", "cy", "la", "le");
    private static final Forma F7 = Forma.de("t", "nome", "h", "cy", "lean", "tilt", "hp", "ra", "re", "la", "le", "yaw");
    private static final Forma F8 = Forma.de("t", "nome", "h", "cy", "lean", "tilt", "hp", "ra", "re", "la", "le", "yaw", "ar");
    private static final Forma F9 = Forma.de("t", "h", "yaw", "ar", "sv", "cy", "lean", "tilt");
    private static final Forma F10 = Forma.de("t", "nome", "h", "yaw", "ar", "sv", "cy", "lean", "tilt", "ra", "re", "la", "le");
    private static final Forma F11 = Forma.de("t", "h", "yaw", "ar", "sv", "kl", "kr");
    private static final Forma F12 = Forma.de("t", "nome", "h", "yaw", "ar", "sv", "cy", "lean", "tilt", "hp", "ra", "re", "la", "le");
    private static final Forma F13 = Forma.de("t", "nome", "h", "yaw", "cy", "lean", "tilt", "hp", "ra", "re", "la", "le", "xl");
    private static final Forma F14 = Forma.de("t", "h", "cy", "lean", "tilt", "ra", "re", "la", "xl");
    private static final Forma F15 = Forma.de("t", "nome", "h", "cy", "lean", "tilt", "hp", "ra", "re", "la", "xl");
    private static final Forma F16 = Forma.de("t", "h", "cy", "lean", "tilt", "hp", "ra", "re", "la", "le");
    private static final Forma F17 = Forma.de("A", "ed", "borda", "pz", "PE", "GIRA", "CRAVA", "SOLTA", "BL");
    private static final Forma F18 = Forma.de("t", "ease", "p");
    double BL_3358 = Double.NaN;
    double FIM_3359 = Double.NaN;
    double VEL_3360 = Double.NaN;
    double PASSO_3372 = Double.NaN;
    double N_3373 = Double.NaN;
    Arr Zs_3374;
    Jo PE_3382;
    Arr SW_3385;
    Arr K_3417;
    Arr C1_3418;
    Arr CT_3442;
    Arr A_3467;
    Arr ED_3474;
    Jo CorreV_3481;

    void liga(Tudo t) {

    }
    void inicia() {
        inicio0();
        inicio1();
        inicio2();
    }


    double vel_4779(double t_3371) {
return ((this.VEL_3360 * (this.ss_5180(3.6, 8.5, t_3371))) * ((1. - ((0.42 * (this.ss_5180(23.2, 24.8, t_3371))) * ((1. - (this.ss_5180(26., 30., t_3371)))))))) * ((1. - (0.2 * (this.ss_5180(33., 35., t_3371)))));
    }

    double pb_4782(double t_3381) {
return this.pz_4783(t_3381 + 0.4);
    }

    double pz_4783(double t_3377) {
final double x_3378 = Math.max(0., Math.min(this.N_3373, (this.FIM_3359 - t_3377) / this.PASSO_3372));
final double i_3379 = Math.min(this.N_3373 - 1., Math.floor(x_3378));
return (Js.n(this.Zs_3374.get(i_3379))) + ((((Js.n(this.Zs_3374.get(i_3379 + 1.))) - (Js.n(this.Zs_3374.get(i_3379))))) * (x_3378 - i_3379));
    }

    Jo chave_4789(double t_3454) {
final Jo k_3455 = new Jo(F18, (Object) (t_3454), "linear", new Arr((Object) (0.), (Object) (this.pz_4783(t_3454))));
{
final Arr l5693 = this.C1_3418;
for (int i5693 = 0; i5693 < l5693.n; i5693++) {
final String c_3456 = (String) (l5693.a[i5693]);
Js.put(k_3455, c_3456, ((Js.get((Jo) (this.K_3417.get(0.)), c_3456)) instanceof Arr) ? (((Arr) (Js.get((Jo) (this.K_3417.get(0.)), c_3456))).map(((Fn) (eu5182, a5182) -> {
final Object __3457 = Js.arg(a5182, 0);
final Object j_3458 = Js.arg(a5182, 1);
return (Object) (this.mono_5183(c_3456, t_3454, j_3458));
}))) : ((Object) (this.mono_5183(c_3456, t_3454, (Object) null))));
}
}
final double w_3459 = ((this.ss_5180(6., 8.5, t_3454)) * ((1. - (this.ss_5180(13.5, 16., t_3454))))) + ((this.ss_5180(28.5, 30., t_3454)) * ((1. - (this.ss_5180(32., 34., t_3454)))));
final Arr d5694 = this.onda_5184(t_3454);
final double s_3460 = Js.n(d5694.get(0.));
final double a_3461 = Js.n(d5694.get(1.));
p15.p(k_3455, Js.soma(p14.g(k_3455), (Object) ((15. * s_3460) * w_3459)));
Js.nada((Arr) (p18.p(k_3455, new Arr((Object) ((Js.n(((Arr) (p16.g(k_3455))).get(0.))) + ((6. * s_3460) * w_3459)), (Object) ((Js.n(((Arr) (p17.g(k_3455))).get(1.))) - ((34. * s_3460) * w_3459))))));
Js.nada(((Arr) (p19.g(k_3455))).put(1., Js.soma(Js.get((Arr) (p19.g(k_3455)), 1.), (Object) ((7. * s_3460) * w_3459))));
p21.pd(k_3455, (Js.n(p20.g(k_3455))) - ((4. * s_3460) * w_3459));
p23.p(k_3455, Js.soma(p22.g(k_3455), (Object) ((0.9 * a_3461) * w_3459)));
p24.pd(k_3455, this.ss_5180(4.6, 6., t_3454));
final double y_3462 = ((p25.d(k_3455)) * Math.PI) / 180.;
final Tudo.LArr_Arr loc_3463 = (f_3464) -> {
final double dx_3465 = Js.n(f_3464.get(0.));
final double dz_3466 = (Js.n(f_3464.get(2.))) - (Js.n(((Arr) (p26.g(k_3455))).get(1.)));
return new Arr((Object) ((dx_3465 * (Js.cos(y_3462))) - (dz_3466 * (Js.sin(y_3462)))), (Object) (Js.n(f_3464.get(1.))), (Object) ((dx_3465 * (Js.sin(y_3462))) + (dz_3466 * (Js.cos(y_3462)))));
};
Js.nada((Arr) (p27.p(k_3455, loc_3463.c(this.pe_5187("r", t_3454)))));
Js.nada((Arr) (p28.p(k_3455, loc_3463.c(this.pe_5187("l", t_3454)))));
return k_3455;
    }

    Arr ed_4792(double t_3476) {
final Js.RD i_3477 = new Js.RD(0.);
while (((i_3477.v < (((double) this.ED_3474.n) - 2.)) && ((Js.n(((Arr) (this.ED_3474.get(i_3477.v + 1.))).get(0.))) <= t_3476))) {
i_3477.v = i_3477.v + 1.;
}
final double u_3478 = this.ss_5180(Js.n(((Arr) (this.ED_3474.get(i_3477.v))).get(0.)), Js.n(((Arr) (this.ED_3474.get(i_3477.v + 1.))).get(0.)), t_3476);
return ((Arr) (((Arr) (this.ED_3474.get(i_3477.v))).get(1.))).map(((Fn) (eu5188, a5188) -> {
final Object x_3479 = Js.arg(a5188, 0);
final Object j_3480 = Js.arg(a5188, 1);
return Js.soma(x_3479, (Object) ((((Js.n(Js.get((Arr) (((Arr) (this.ED_3474.get(i_3477.v + 1.))).get(1.)), j_3480))) - (Js.n(x_3479)))) * u_3478));
}));
    }

    double borda_4793(double t_3473) {
return this.ss_5180(14., 17., t_3473);
    }

    double ss_5180(double a_3367, double b_3368, double x_3369) {
x_3369 = Math.max(0., Math.min(1., (x_3369 - a_3367) / (b_3368 - a_3367)));
return (x_3369 * x_3369) * ((3. - (2. * x_3369)));
    }

    double mono_5183(String c_3423, double t_3424, Object j_3425) {
double i_3426 = 0.;
while (((i_3426 < (((double) this.K_3417.n) - 2.)) && ((p29.d((Jo) (this.K_3417.get(i_3426 + 1.)))) <= t_3424))) {
i_3426 = i_3426 + 1.;
}
final Tudo.Ld_d g_3427 = (n_3428) -> {
return (j_3425 == null) ? (Js.n(Js.get((Jo) (this.K_3417.get(n_3428)), c_3423))) : (Js.n(Js.get((Arr) (Js.get((Jo) (this.K_3417.get(n_3428)), c_3423)), j_3425)));
};
final Jo a_3429 = (Jo) (this.K_3417.get(i_3426));
final Jo b_3430 = (Jo) (this.K_3417.get(i_3426 + 1.));
final double d_3431 = (p30.d(b_3430)) - (p31.d(a_3429));
final double q_3432 = Math.max(0., Math.min(1., ((t_3424 - (p32.d(a_3429)))) / d_3431));
final double s_3433 = (((g_3427.c(i_3426 + 1.)) - (g_3427.c(i_3426)))) / d_3431;
final Tudo.Ld_d inc_3434 = (n_3435) -> {
if (((n_3435 <= 0.) || (n_3435 >= (((double) this.K_3417.n) - 1.)))) {
return 0.;
}
final double x_3436 = (((g_3427.c(n_3435)) - (g_3427.c(n_3435 - 1.)))) / (((p33.d((Jo) (this.K_3417.get(n_3435)))) - (p34.d((Jo) (this.K_3417.get(n_3435 - 1.))))));
final double y_3437 = (((g_3427.c(n_3435 + 1.)) - (g_3427.c(n_3435)))) / (((p35.d((Jo) (this.K_3417.get(n_3435 + 1.)))) - (p36.d((Jo) (this.K_3417.get(n_3435))))));
return ((x_3436 * y_3437) <= 0.) ? 0. : (((2. * x_3436) * y_3437) / (x_3436 + y_3437));
};
final double m0_3438 = (inc_3434.c(i_3426)) * d_3431;
final double m1_3439 = (inc_3434.c(i_3426 + 1.)) * d_3431;
final double q2_3440 = q_3432 * q_3432;
final double q3_3441 = q2_3440 * q_3432;
return (((((((2. * q3_3441) - (3. * q2_3440)) + 1.)) * (g_3427.c(i_3426))) + ((((q3_3441 - (2. * q2_3440)) + q_3432)) * m0_3438)) + ((((3. * q2_3440) - (2. * q3_3441))) * (g_3427.c(i_3426 + 1.)))) + ((q3_3441 - q2_3440) * m1_3439);
    }

    Arr onda_5184(double t_3448) {
double i_3449 = 0.;
while (((i_3449 < (((double) this.CT_3442.n) - 2.)) && ((Js.n(((Arr) (this.CT_3442.get(i_3449 + 1.))).get(0.))) <= t_3448))) {
i_3449 = i_3449 + 1.;
}
final Arr a_3450 = (Arr) (this.CT_3442.get(i_3449));
final Arr b_3451 = (Arr) (this.CT_3442.get(i_3449 + 1.));
final double u_3452 = ((t_3448 - (Js.n(a_3450.get(0.))))) / (((Js.n(b_3451.get(0.))) - (Js.n(a_3450.get(0.)))));
return new Arr((Object) ((Js.n(a_3450.get(1.))) * (Js.cos(Math.PI * u_3452))), (Object) (-(Js.cos((2. * Math.PI) * (u_3452 - 0.12)))));
    }

    Arr pe_5187(String k_3403, double t_3404) {
final Arr L_3405 = (Arr) (Js.get(this.PE_3382, k_3403));
final double x_3406 = (Js.eq(k_3403, "r")) ? (-2.1) : 2.1;
{
double i_3407 = 0.;
for (; (i_3407 < ((double) L_3405.n)); i_3407 = i_3407 + 1.) {
final Arr a_3408 = (Arr) (L_3405.get(i_3407));
final Arr b_3409 = (Arr) (L_3405.get(i_3407 + 1.));
if (((t_3404 <= (Js.n(a_3408.get(1.)))) || !(((b_3409) != null)))) {
return new Arr((Object) (x_3406 * (((Js.b(i_3407)) ? 1. : 1.5))), (Object) (0.), (Object) (p37.d(a_3408)));
}
if ((t_3404 < (Js.n(b_3409.get(0.))))) {
if (((Js.n(b_3409.get(0.))) > 90.)) {
final double u_3410 = ((t_3404 - (Js.n(a_3408.get(1.))))) / ((this.FIM_3359 - (Js.n(a_3408.get(1.)))));
return new Arr((Object) (x_3406 * 1.4), (Object) ((2.4 * (Js.sin((Math.PI * 0.5) * (Math.min(1., u_3410 * 1.6))))) + (4. * (Js.sin(Math.PI * (Math.min(1., u_3410)))))), (Object) ((p38.d(a_3408)) + (((((this.pz_4783(this.FIM_3359)) + 5.) - (p39.d(a_3408)))) * (this.ss_5180(-0.2, 1., u_3410)))));
}
final double u_3411 = ((t_3404 - (Js.n(a_3408.get(1.))))) / (((Js.n(b_3409.get(0.))) - (Js.n(a_3408.get(1.)))));
final double r0_3412 = (p40.d(a_3408)) - (this.pb_4782(Js.n(a_3408.get(1.))));
final double r1_3413 = Js.n(b_3409.get(2.));
final Arr Q_3414 = this.SW_3385.map(((Fn) (eu5293, a5293) -> {
final Object s_3415 = Js.arg(a5293, 0);
final Object n_3416 = Js.arg(a5293, 1);
return new Arr((Object) (Js.n(Js.get(s_3415, 0.))), (Object) (Js.n(Js.get(s_3415, 1.))), (Object) ((Js.eq(n_3416, 0.)) ? r0_3412 : ((Js.eq(n_3416, 4.)) ? r1_3413 : (Js.n(Js.get(s_3415, 2.))))));
}));
return new Arr((Object) (x_3406), (Object) (Math.max(0., this.cr_5294(Q_3414, u_3411, 1.))), (Object) ((this.pb_4782(t_3404)) + (this.cr_5294(Q_3414, u_3411, 2.))));
}
}
}
return null;
    }

    double cr_5294(Arr Q_3387, double u_3388, double j_3389) {
double i_3390 = 0.;
while (((i_3390 < (((double) Q_3387.n) - 2.)) && ((Js.n(((Arr) (Q_3387.get(i_3390 + 1.))).get(0.))) <= u_3388))) {
i_3390 = i_3390 + 1.;
}
final Arr a_3391 = (Arr) (Q_3387.get(i_3390));
final Arr b_3392 = (Arr) (Q_3387.get(i_3390 + 1.));
final double d_3393 = (Js.n(b_3392.get(0.))) - (Js.n(a_3391.get(0.)));
final double q_3394 = ((u_3388 - (Js.n(a_3391.get(0.))))) / d_3393;
final Tudo.Ld_Arr_Arr m_3395 = (x_3396, y_3397) -> {
return (((x_3396) != null) && ((y_3397) != null)) ? (((((Js.n(y_3397.get(j_3389))) - (Js.n(x_3396.get(j_3389))))) / (((Js.n(y_3397.get(0.))) - (Js.n(x_3396.get(0.)))))) * d_3393) : 0.;
};
final double m0_3398 = m_3395.c((Arr) (Q_3387.get(i_3390 - 1.)), b_3392);
final double m1_3399 = m_3395.c(a_3391, (Arr) (Q_3387.get(i_3390 + 2.)));
final double q2_3400 = q_3394 * q_3394;
final double q3_3401 = q2_3400 * q_3394;
return (((((((2. * q3_3401) - (3. * q2_3400)) + 1.)) * (Js.n(a_3391.get(j_3389)))) + ((((q3_3401 - (2. * q2_3400)) + q_3394)) * m0_3398)) + ((((3. * q2_3400) - (2. * q3_3401))) * (Js.n(b_3392.get(j_3389))))) + ((q3_3401 - q2_3400) * m1_3399);
    }

    private void inicio0() {
{
this.BL_3358 = 17.07;
this.FIM_3359 = 35.2;
this.VEL_3360 = (0.6 * this.BL_3358) * (Tc.par("corre", 1.));
}
{
this.PASSO_3372 = 0.05;
this.N_3373 = Js.round(this.FIM_3359 / this.PASSO_3372);
this.Zs_3374 = new Arr((Object) (-17.));
}
{
{
double i_3375 = 1.;
for (; (i_3375 <= this.N_3373); i_3375 = i_3375 + 1.) {
this.Zs_3374.push((Object) ((Js.n(this.Zs_3374.get(i_3375 - 1.))) - ((this.vel_4779(this.FIM_3359 - ((i_3375 - 0.5) * this.PASSO_3372))) * this.PASSO_3372)));
}
}
}
{
this.PE_3382 = new Jo(F0, new Arr(new Arr((Object) (-9.), (Object) (5.4), (Object) (-4.6)), new Arr((Object) (10.2), (Object) (11.5), (Object) (6.)), new Arr((Object) (16.6), (Object) (18.), (Object) (7.)), new Arr((Object) (27.4), (Object) (28.8), (Object) (6.)), new Arr((Object) (33.3), (Object) (40.), (Object) (0.))), new Arr(new Arr((Object) (-9.), (Object) (3.6), (Object) (2.4)), new Arr((Object) (7.), (Object) (8.3), (Object) (5.)), new Arr((Object) (13.4), (Object) (14.7), (Object) (6.)), new Arr((Object) (23.8), (Object) (26.), (Object) (7.)), new Arr((Object) (30.4), (Object) (31.7), (Object) (6.))));
}
{
for (String s5610 : Js.nomes(this.PE_3382)) {
final String k_3383 = s5610;
{
final Arr l5611 = (Arr) (Js.get(this.PE_3382, k_3383));
for (int i5611 = 0; i5611 < l5611.n; i5611++) {
final Arr p_3384 = (Arr) (l5611.a[i5611]);
p1.pd(p_3384, (this.pb_4782(Math.max(0., Js.n(p_3384.get(0.))))) + (Js.n(p_3384.get(2.))));
}
}
}
}
{
p3.pd((Arr) (((Arr) (p2.g(this.PE_3382))).get(4.)), (this.pz_4783(this.FIM_3359)) - 6.);
}
{
Js.nada(((Arr) (p4.g(this.PE_3382))).push((Arr) Js.assign(new Arr((Object) (99.), (Object) (99.), (Object) (0.)), new Jo(F1, (Object) (5.)))));
}
{
this.SW_3385 = new Arr(new Arr((Object) (0.), (Object) (0.), (Object) (0.)), new Arr((Object) (0.22), (Object) (6.5), (Object) (-11.5)), new Arr((Object) (0.5), (Object) (8.6), (Object) (-1.)), new Arr((Object) (0.8), (Object) (5.), (Object) (10.5)), new Arr((Object) (1.), (Object) (0.), (Object) (0.)));
}
    }

    private void inicio1() {
{
this.K_3417 = new Arr(new Jo(F2, (Object) (0.), (Object) (11.8), (Object) (-360.), (Object) (-8.), (Object) (2.), (Object) (0.), (Object) (0.), new Arr((Object) (16.), (Object) (-74.)), (Object) (0.), new Arr((Object) (-22.), (Object) (-62.)), (Object) (0.), (Object) (0.), (Object) (0.), new Arr((Object) (-2.5), (Object) (-8.), (Object) (-6.)), new Arr((Object) (2.5), (Object) (-7.), (Object) (5.)), (Object) (1.)), new Jo(F3, (Object) (1.2)), new Jo(F4, (Object) (3.8), "Abaixa", (Object) (8.6), (Object) (16.), (Object) (34.), (Object) (2.), new Arr((Object) (-24.), (Object) (-40.)), (Object) (0.7), new Arr((Object) (44.), (Object) (-36.)), (Object) (0.5)), new Jo(F4, (Object) (6.), "Arranca", (Object) (10.2), (Object) (-14.), (Object) (48.), (Object) (14.), new Arr((Object) (34.), (Object) (-50.)), (Object) (0.6), new Arr((Object) (30.), (Object) (-30.)), (Object) (0.6)), new Jo(F5, (Object) (9.5), (Object) (10.4), (Object) (0.), (Object) (41.), (Object) (14.), new Arr((Object) (18.), (Object) (-56.)), (Object) (0.7), new Arr((Object) (34.), (Object) (-32.)), (Object) (0.6)), new Jo(F6, (Object) (12.6), (Object) (36.), (Object) (10.), (Object) (0.), new Arr((Object) (36.), (Object) (-28.)), (Object) (0.6)), new Jo(F7, (Object) (16.4), "Enrola o escudo", (Object) (9.4), (Object) (-54.), (Object) (24.), (Object) (5.), (Object) (4.), new Arr((Object) (58.), (Object) (-30.)), (Object) (0.5), new Arr((Object) (64.), (Object) (-14.)), (Object) (0.2), (Object) (-366.)), new Jo(F8, (Object) (18.5), "Sai do chão", (Object) (11.), (Object) (-66.), (Object) (12.), (Object) (0.), (Object) (0.), new Arr((Object) (44.), (Object) (-16.)), (Object) (0.8), new Arr((Object) (72.), (Object) (-8.)), (Object) (0.1), (Object) (-326.), (Object) (0.)), new Jo(F9, (Object) (19.5), (Object) (14.4), (Object) (-272.), (Object) (1.), (Object) (1.), (Object) (-66.), (Object) (8.), (Object) (-7.)), new Jo(F10, (Object) (21.2), "Gira no ar", (Object) (16.6), (Object) (-150.), (Object) (1.), (Object) (1.), (Object) (-68.), (Object) (6.), (Object) (-10.), new Arr((Object) (40.), (Object) (-12.)), (Object) (0.9), new Arr((Object) (74.), (Object) (-4.)), (Object) (0.1)), new Jo(F11, (Object) (22.9), (Object) (13.6), (Object) (-36.), (Object) (1.), (Object) (0.4), new Arr((Object) (2.8), (Object) (-11.), (Object) (6.)), new Arr((Object) (-3.), (Object) (-8.4), (Object) (-6.))), new Jo(F12, (Object) (23.9), "Crava o pé", (Object) (9.), (Object) (-8.), (Object) (0.), (Object) (0.), (Object) (-64.), (Object) (20.), (Object) (4.), (Object) (2.), new Arr((Object) (40.), (Object) (-14.)), (Object) (0.6), new Arr((Object) (84.), (Object) (-6.)), (Object) (0.2)), new Jo(F13, (Object) (25.), "Solta o escudo", (Object) (8.4), (Object) (0.), (Object) (4.), (Object) (27.), (Object) (2.), (Object) (4.), new Arr((Object) (64.), (Object) (-18.)), (Object) (0.2), new Arr((Object) (-6.), (Object) (7.)), (Object) (0.), (Object) (1.25)), new Jo(F14, (Object) (26.3), (Object) (8.8), (Object) (54.), (Object) (30.), (Object) (-7.), new Arr((Object) (84.), (Object) (6.)), (Object) (0.), new Arr((Object) (-62.), (Object) (18.)), (Object) (1.1)), new Jo(F15, (Object) (28.2), "O giro vira corrida", (Object) (10.2), (Object) (46.), (Object) (36.), (Object) (-4.), (Object) (10.), new Arr((Object) (62.), (Object) (-14.)), (Object) (0.3), new Arr((Object) (-66.), (Object) (8.)), (Object) (1.)), new Jo(F16, (Object) (30.8), (Object) (10.6), (Object) (2.), (Object) (38.), (Object) (0.), (Object) (12.), new Arr((Object) (24.), (Object) (-52.)), (Object) (0.7), new Arr((Object) (-24.), (Object) (-46.)), (Object) (0.6)), new Jo(F5, (Object) (33.2), (Object) (10.2), (Object) (-32.), (Object) (24.), (Object) (4.), new Arr((Object) (48.), (Object) (-34.)), (Object) (0.8), new Arr((Object) (-28.), (Object) (-24.)), (Object) (0.6)), new Jo(F5, (Object) (this.FIM_3359), (Object) (10.4), (Object) (-58.), (Object) (8.), (Object) (-4.), new Arr((Object) (62.), (Object) (-18.)), (Object) (0.9), new Arr((Object) (-30.), (Object) (-14.)), (Object) (0.5)), new Jo(F3, (Object) (60.)));
}
{
this.C1_3418 = new Arr("h", "yaw", "cy", "lean", "tilt", "hp", "ra", "re", "la", "le", "ar", "sv", "kr", "kl", "xl");
}
{
{
Jo a_3419 = new Jo();
{
final Arr l5612 = this.K_3417;
for (int i5612 = 0; i5612 < l5612.n; i5612++) {
final Jo k_3420 = (Jo) (l5612.a[i5612]);
{
final Arr l5613 = this.C1_3418;
for (int i5613 = 0; i5613 < l5613.n; i5613++) {
final String c_3421 = (String) (l5613.a[i5613]);
if (((Js.get(k_3420, c_3421)) == null)) {
Js.put(k_3420, c_3421, Js.get(a_3419, c_3421));
}
}
}
a_3419 = k_3420;
}
}
}
}
{
this.CT_3442 = (new Arr(Js.junta(Js.esp((((Arr) (p5.g(this.PE_3382))).slice(1.)).map(((Fn) (eu4786, a4786) -> {
final Object p_3443 = Js.arg(a4786, 0);
return new Arr((Object) (Js.n(Js.get(p_3443, 0.))), (Object) (1.));
}))), Js.esp((((Arr) (p6.g(this.PE_3382))).slice(1., -1.)).map(((Fn) (eu4787, a4787) -> {
final Object p_3444 = Js.arg(a4787, 0);
return new Arr((Object) (Js.n(Js.get(p_3444, 0.))), (Object) (-1.));
})))))).sort(((Fn) (eu4788, a4788) -> {
final Object a_3445 = Js.arg(a4788, 0);
final Object b_3446 = Js.arg(a4788, 1);
return (Object) ((Js.n(Js.get(a_3445, 0.))) - (Js.n(Js.get(b_3446, 0.))));
}));
}
{
this.A_3467 = new Arr();
}
{
{
double t_3468 = 0.;
for (; (t_3468 < (this.FIM_3359 - 0.3)); t_3468 = t_3468 + 0.5) {
this.A_3467.push(this.chave_4789(t_3468));
}
}
}
    }

    private void inicio2() {
{
{
final Arr l5614 = this.K_3417;
for (int i5614 = 0; i5614 < l5614.n; i5614++) {
final Jo k_3469 = (Jo) (l5614.a[i5614]);
if ((Js.b((String) (p7.g(k_3469))))) {
Jo m_3470 = (Jo) (this.A_3467.get(0.));
{
final Arr l5615 = this.A_3467;
for (int i5615 = 0; i5615 < l5615.n; i5615++) {
final Jo a_3471 = (Jo) (l5615.a[i5615]);
if (((Math.abs((p8.d(a_3471)) - (p9.d(k_3469)))) < (Math.abs((p10.d(m_3470)) - (p11.d(k_3469)))))) {
m_3470 = a_3471;
}
}
}
Js.nada((String) (p13.p(m_3470, (String) (p12.g(k_3469)))));
}
}
}
}
{
this.ED_3474 = new Arr(new Arr((Object) (0.), new Arr((Object) (0.9), (Object) (0.1), (Object) (0.45))), new Arr((Object) (3.5), new Arr((Object) (0.7), (Object) (0.2), (Object) (0.7))), new Arr((Object) (12.), new Arr((Object) (0.7), (Object) (0.25), (Object) (0.7))), new Arr((Object) (16.), new Arr((Object) (0.15), (Object) (1.), (Object) (0.25))), new Arr((Object) (60.), new Arr((Object) (0.1), (Object) (1.), (Object) (0.2))));
}
{
this.CorreV_3481 = new Jo(F17, this.A_3467, ((Fn) (e_, a_) -> this.ed_4792(Js.n(Js.arg(a_, 0)))), ((Fn) (e_, a_) -> (Object) (this.borda_4793(Js.n(Js.arg(a_, 0))))), ((Fn) (e_, a_) -> (Object) (this.pz_4783(Js.n(Js.arg(a_, 0))))), this.PE_3382, (Object) (18.), (Object) (23.8), (Object) (25.), (Object) (this.BL_3358));
}
    }
}
