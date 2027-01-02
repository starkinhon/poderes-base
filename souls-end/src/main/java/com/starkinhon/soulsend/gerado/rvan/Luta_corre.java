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
    double BL_3355 = Double.NaN;
    double FIM_3356 = Double.NaN;
    double VEL_3357 = Double.NaN;
    double PASSO_3369 = Double.NaN;
    double N_3370 = Double.NaN;
    Arr Zs_3371;
    Jo PE_3379;
    Arr SW_3382;
    Arr K_3414;
    Arr C1_3415;
    Arr CT_3439;
    Arr A_3464;
    Arr ED_3471;
    Jo CorreV_3478;

    void liga(Tudo t) {

    }
    void inicia() {
        inicio0();
        inicio1();
        inicio2();
    }


    double vel_4776(double t_3368) {
return ((this.VEL_3357 * (this.ss_5177(3.6, 8.5, t_3368))) * ((1. - ((0.42 * (this.ss_5177(23.2, 24.8, t_3368))) * ((1. - (this.ss_5177(26., 30., t_3368)))))))) * ((1. - (0.2 * (this.ss_5177(33., 35., t_3368)))));
    }

    double pb_4779(double t_3378) {
return this.pz_4780(t_3378 + 0.4);
    }

    double pz_4780(double t_3374) {
final double x_3375 = Math.max(0., Math.min(this.N_3370, (this.FIM_3356 - t_3374) / this.PASSO_3369));
final double i_3376 = Math.min(this.N_3370 - 1., Math.floor(x_3375));
return (Js.n(this.Zs_3371.get(i_3376))) + ((((Js.n(this.Zs_3371.get(i_3376 + 1.))) - (Js.n(this.Zs_3371.get(i_3376))))) * (x_3375 - i_3376));
    }

    Jo chave_4786(double t_3451) {
final Jo k_3452 = new Jo(F18, (Object) (t_3451), "linear", new Arr((Object) (0.), (Object) (this.pz_4780(t_3451))));
{
final Arr l5690 = this.C1_3415;
for (int i5690 = 0; i5690 < l5690.n; i5690++) {
final String c_3453 = (String) (l5690.a[i5690]);
Js.put(k_3452, c_3453, ((Js.get((Jo) (this.K_3414.get(0.)), c_3453)) instanceof Arr) ? (((Arr) (Js.get((Jo) (this.K_3414.get(0.)), c_3453))).map(((Fn) (eu5179, a5179) -> {
final Object __3454 = Js.arg(a5179, 0);
final Object j_3455 = Js.arg(a5179, 1);
return (Object) (this.mono_5180(c_3453, t_3451, j_3455));
}))) : ((Object) (this.mono_5180(c_3453, t_3451, (Object) null))));
}
}
final double w_3456 = ((this.ss_5177(6., 8.5, t_3451)) * ((1. - (this.ss_5177(13.5, 16., t_3451))))) + ((this.ss_5177(28.5, 30., t_3451)) * ((1. - (this.ss_5177(32., 34., t_3451)))));
final Arr d5691 = this.onda_5181(t_3451);
final double s_3457 = Js.n(d5691.get(0.));
final double a_3458 = Js.n(d5691.get(1.));
p15.p(k_3452, Js.soma(p14.g(k_3452), (Object) ((15. * s_3457) * w_3456)));
Js.nada((Arr) (p18.p(k_3452, new Arr((Object) ((Js.n(((Arr) (p16.g(k_3452))).get(0.))) + ((6. * s_3457) * w_3456)), (Object) ((Js.n(((Arr) (p17.g(k_3452))).get(1.))) - ((34. * s_3457) * w_3456))))));
Js.nada(((Arr) (p19.g(k_3452))).put(1., Js.soma(Js.get((Arr) (p19.g(k_3452)), 1.), (Object) ((7. * s_3457) * w_3456))));
p21.pd(k_3452, (Js.n(p20.g(k_3452))) - ((4. * s_3457) * w_3456));
p23.p(k_3452, Js.soma(p22.g(k_3452), (Object) ((0.9 * a_3458) * w_3456)));
p24.pd(k_3452, this.ss_5177(4.6, 6., t_3451));
final double y_3459 = ((p25.d(k_3452)) * Math.PI) / 180.;
final Tudo.LArr_Arr loc_3460 = (f_3461) -> {
final double dx_3462 = Js.n(f_3461.get(0.));
final double dz_3463 = (Js.n(f_3461.get(2.))) - (Js.n(((Arr) (p26.g(k_3452))).get(1.)));
return new Arr((Object) ((dx_3462 * (Js.cos(y_3459))) - (dz_3463 * (Js.sin(y_3459)))), (Object) (Js.n(f_3461.get(1.))), (Object) ((dx_3462 * (Js.sin(y_3459))) + (dz_3463 * (Js.cos(y_3459)))));
};
Js.nada((Arr) (p27.p(k_3452, loc_3460.c(this.pe_5184("r", t_3451)))));
Js.nada((Arr) (p28.p(k_3452, loc_3460.c(this.pe_5184("l", t_3451)))));
return k_3452;
    }

    Arr ed_4789(double t_3473) {
final Js.RD i_3474 = new Js.RD(0.);
while (((i_3474.v < (((double) this.ED_3471.n) - 2.)) && ((Js.n(((Arr) (this.ED_3471.get(i_3474.v + 1.))).get(0.))) <= t_3473))) {
i_3474.v = i_3474.v + 1.;
}
final double u_3475 = this.ss_5177(Js.n(((Arr) (this.ED_3471.get(i_3474.v))).get(0.)), Js.n(((Arr) (this.ED_3471.get(i_3474.v + 1.))).get(0.)), t_3473);
return ((Arr) (((Arr) (this.ED_3471.get(i_3474.v))).get(1.))).map(((Fn) (eu5185, a5185) -> {
final Object x_3476 = Js.arg(a5185, 0);
final Object j_3477 = Js.arg(a5185, 1);
return Js.soma(x_3476, (Object) ((((Js.n(Js.get((Arr) (((Arr) (this.ED_3471.get(i_3474.v + 1.))).get(1.)), j_3477))) - (Js.n(x_3476)))) * u_3475));
}));
    }

    double borda_4790(double t_3470) {
return this.ss_5177(14., 17., t_3470);
    }

    double ss_5177(double a_3364, double b_3365, double x_3366) {
x_3366 = Math.max(0., Math.min(1., (x_3366 - a_3364) / (b_3365 - a_3364)));
return (x_3366 * x_3366) * ((3. - (2. * x_3366)));
    }

    double mono_5180(String c_3420, double t_3421, Object j_3422) {
double i_3423 = 0.;
while (((i_3423 < (((double) this.K_3414.n) - 2.)) && ((p29.d((Jo) (this.K_3414.get(i_3423 + 1.)))) <= t_3421))) {
i_3423 = i_3423 + 1.;
}
final Tudo.Ld_d g_3424 = (n_3425) -> {
return (j_3422 == null) ? (Js.n(Js.get((Jo) (this.K_3414.get(n_3425)), c_3420))) : (Js.n(Js.get((Arr) (Js.get((Jo) (this.K_3414.get(n_3425)), c_3420)), j_3422)));
};
final Jo a_3426 = (Jo) (this.K_3414.get(i_3423));
final Jo b_3427 = (Jo) (this.K_3414.get(i_3423 + 1.));
final double d_3428 = (p30.d(b_3427)) - (p31.d(a_3426));
final double q_3429 = Math.max(0., Math.min(1., ((t_3421 - (p32.d(a_3426)))) / d_3428));
final double s_3430 = (((g_3424.c(i_3423 + 1.)) - (g_3424.c(i_3423)))) / d_3428;
final Tudo.Ld_d inc_3431 = (n_3432) -> {
if (((n_3432 <= 0.) || (n_3432 >= (((double) this.K_3414.n) - 1.)))) {
return 0.;
}
final double x_3433 = (((g_3424.c(n_3432)) - (g_3424.c(n_3432 - 1.)))) / (((p33.d((Jo) (this.K_3414.get(n_3432)))) - (p34.d((Jo) (this.K_3414.get(n_3432 - 1.))))));
final double y_3434 = (((g_3424.c(n_3432 + 1.)) - (g_3424.c(n_3432)))) / (((p35.d((Jo) (this.K_3414.get(n_3432 + 1.)))) - (p36.d((Jo) (this.K_3414.get(n_3432))))));
return ((x_3433 * y_3434) <= 0.) ? 0. : (((2. * x_3433) * y_3434) / (x_3433 + y_3434));
};
final double m0_3435 = (inc_3431.c(i_3423)) * d_3428;
final double m1_3436 = (inc_3431.c(i_3423 + 1.)) * d_3428;
final double q2_3437 = q_3429 * q_3429;
final double q3_3438 = q2_3437 * q_3429;
return (((((((2. * q3_3438) - (3. * q2_3437)) + 1.)) * (g_3424.c(i_3423))) + ((((q3_3438 - (2. * q2_3437)) + q_3429)) * m0_3435)) + ((((3. * q2_3437) - (2. * q3_3438))) * (g_3424.c(i_3423 + 1.)))) + ((q3_3438 - q2_3437) * m1_3436);
    }

    Arr onda_5181(double t_3445) {
double i_3446 = 0.;
while (((i_3446 < (((double) this.CT_3439.n) - 2.)) && ((Js.n(((Arr) (this.CT_3439.get(i_3446 + 1.))).get(0.))) <= t_3445))) {
i_3446 = i_3446 + 1.;
}
final Arr a_3447 = (Arr) (this.CT_3439.get(i_3446));
final Arr b_3448 = (Arr) (this.CT_3439.get(i_3446 + 1.));
final double u_3449 = ((t_3445 - (Js.n(a_3447.get(0.))))) / (((Js.n(b_3448.get(0.))) - (Js.n(a_3447.get(0.)))));
return new Arr((Object) ((Js.n(a_3447.get(1.))) * (Js.cos(Math.PI * u_3449))), (Object) (-(Js.cos((2. * Math.PI) * (u_3449 - 0.12)))));
    }

    Arr pe_5184(String k_3400, double t_3401) {
final Arr L_3402 = (Arr) (Js.get(this.PE_3379, k_3400));
final double x_3403 = (Js.eq(k_3400, "r")) ? (-2.1) : 2.1;
{
double i_3404 = 0.;
for (; (i_3404 < ((double) L_3402.n)); i_3404 = i_3404 + 1.) {
final Arr a_3405 = (Arr) (L_3402.get(i_3404));
final Arr b_3406 = (Arr) (L_3402.get(i_3404 + 1.));
if (((t_3401 <= (Js.n(a_3405.get(1.)))) || !(((b_3406) != null)))) {
return new Arr((Object) (x_3403 * (((Js.b(i_3404)) ? 1. : 1.5))), (Object) (0.), (Object) (p37.d(a_3405)));
}
if ((t_3401 < (Js.n(b_3406.get(0.))))) {
if (((Js.n(b_3406.get(0.))) > 90.)) {
final double u_3407 = ((t_3401 - (Js.n(a_3405.get(1.))))) / ((this.FIM_3356 - (Js.n(a_3405.get(1.)))));
return new Arr((Object) (x_3403 * 1.4), (Object) ((2.4 * (Js.sin((Math.PI * 0.5) * (Math.min(1., u_3407 * 1.6))))) + (4. * (Js.sin(Math.PI * (Math.min(1., u_3407)))))), (Object) ((p38.d(a_3405)) + (((((this.pz_4780(this.FIM_3356)) + 5.) - (p39.d(a_3405)))) * (this.ss_5177(-0.2, 1., u_3407)))));
}
final double u_3408 = ((t_3401 - (Js.n(a_3405.get(1.))))) / (((Js.n(b_3406.get(0.))) - (Js.n(a_3405.get(1.)))));
final double r0_3409 = (p40.d(a_3405)) - (this.pb_4779(Js.n(a_3405.get(1.))));
final double r1_3410 = Js.n(b_3406.get(2.));
final Arr Q_3411 = this.SW_3382.map(((Fn) (eu5290, a5290) -> {
final Object s_3412 = Js.arg(a5290, 0);
final Object n_3413 = Js.arg(a5290, 1);
return new Arr((Object) (Js.n(Js.get(s_3412, 0.))), (Object) (Js.n(Js.get(s_3412, 1.))), (Object) ((Js.eq(n_3413, 0.)) ? r0_3409 : ((Js.eq(n_3413, 4.)) ? r1_3410 : (Js.n(Js.get(s_3412, 2.))))));
}));
return new Arr((Object) (x_3403), (Object) (Math.max(0., this.cr_5291(Q_3411, u_3408, 1.))), (Object) ((this.pb_4779(t_3401)) + (this.cr_5291(Q_3411, u_3408, 2.))));
}
}
}
return null;
    }

    double cr_5291(Arr Q_3384, double u_3385, double j_3386) {
double i_3387 = 0.;
while (((i_3387 < (((double) Q_3384.n) - 2.)) && ((Js.n(((Arr) (Q_3384.get(i_3387 + 1.))).get(0.))) <= u_3385))) {
i_3387 = i_3387 + 1.;
}
final Arr a_3388 = (Arr) (Q_3384.get(i_3387));
final Arr b_3389 = (Arr) (Q_3384.get(i_3387 + 1.));
final double d_3390 = (Js.n(b_3389.get(0.))) - (Js.n(a_3388.get(0.)));
final double q_3391 = ((u_3385 - (Js.n(a_3388.get(0.))))) / d_3390;
final Tudo.Ld_Arr_Arr m_3392 = (x_3393, y_3394) -> {
return (((x_3393) != null) && ((y_3394) != null)) ? (((((Js.n(y_3394.get(j_3386))) - (Js.n(x_3393.get(j_3386))))) / (((Js.n(y_3394.get(0.))) - (Js.n(x_3393.get(0.)))))) * d_3390) : 0.;
};
final double m0_3395 = m_3392.c((Arr) (Q_3384.get(i_3387 - 1.)), b_3389);
final double m1_3396 = m_3392.c(a_3388, (Arr) (Q_3384.get(i_3387 + 2.)));
final double q2_3397 = q_3391 * q_3391;
final double q3_3398 = q2_3397 * q_3391;
return (((((((2. * q3_3398) - (3. * q2_3397)) + 1.)) * (Js.n(a_3388.get(j_3386)))) + ((((q3_3398 - (2. * q2_3397)) + q_3391)) * m0_3395)) + ((((3. * q2_3397) - (2. * q3_3398))) * (Js.n(b_3389.get(j_3386))))) + ((q3_3398 - q2_3397) * m1_3396);
    }

    private void inicio0() {
{
this.BL_3355 = 17.07;
this.FIM_3356 = 35.2;
this.VEL_3357 = (0.6 * this.BL_3355) * (Tc.par("corre", 1.));
}
{
this.PASSO_3369 = 0.05;
this.N_3370 = Js.round(this.FIM_3356 / this.PASSO_3369);
this.Zs_3371 = new Arr((Object) (-17.));
}
{
{
double i_3372 = 1.;
for (; (i_3372 <= this.N_3370); i_3372 = i_3372 + 1.) {
this.Zs_3371.push((Object) ((Js.n(this.Zs_3371.get(i_3372 - 1.))) - ((this.vel_4776(this.FIM_3356 - ((i_3372 - 0.5) * this.PASSO_3369))) * this.PASSO_3369)));
}
}
}
{
this.PE_3379 = new Jo(F0, new Arr(new Arr((Object) (-9.), (Object) (5.4), (Object) (-4.6)), new Arr((Object) (10.2), (Object) (11.5), (Object) (6.)), new Arr((Object) (16.6), (Object) (18.), (Object) (7.)), new Arr((Object) (27.4), (Object) (28.8), (Object) (6.)), new Arr((Object) (33.3), (Object) (40.), (Object) (0.))), new Arr(new Arr((Object) (-9.), (Object) (3.6), (Object) (2.4)), new Arr((Object) (7.), (Object) (8.3), (Object) (5.)), new Arr((Object) (13.4), (Object) (14.7), (Object) (6.)), new Arr((Object) (23.8), (Object) (26.), (Object) (7.)), new Arr((Object) (30.4), (Object) (31.7), (Object) (6.))));
}
{
for (String s5607 : Js.nomes(this.PE_3379)) {
final String k_3380 = s5607;
{
final Arr l5608 = (Arr) (Js.get(this.PE_3379, k_3380));
for (int i5608 = 0; i5608 < l5608.n; i5608++) {
final Arr p_3381 = (Arr) (l5608.a[i5608]);
p1.pd(p_3381, (this.pb_4779(Math.max(0., Js.n(p_3381.get(0.))))) + (Js.n(p_3381.get(2.))));
}
}
}
}
{
p3.pd((Arr) (((Arr) (p2.g(this.PE_3379))).get(4.)), (this.pz_4780(this.FIM_3356)) - 6.);
}
{
Js.nada(((Arr) (p4.g(this.PE_3379))).push((Arr) Js.assign(new Arr((Object) (99.), (Object) (99.), (Object) (0.)), new Jo(F1, (Object) (5.)))));
}
{
this.SW_3382 = new Arr(new Arr((Object) (0.), (Object) (0.), (Object) (0.)), new Arr((Object) (0.22), (Object) (6.5), (Object) (-11.5)), new Arr((Object) (0.5), (Object) (8.6), (Object) (-1.)), new Arr((Object) (0.8), (Object) (5.), (Object) (10.5)), new Arr((Object) (1.), (Object) (0.), (Object) (0.)));
}
    }

    private void inicio1() {
{
this.K_3414 = new Arr(new Jo(F2, (Object) (0.), (Object) (11.8), (Object) (-360.), (Object) (-8.), (Object) (2.), (Object) (0.), (Object) (0.), new Arr((Object) (16.), (Object) (-74.)), (Object) (0.), new Arr((Object) (-22.), (Object) (-62.)), (Object) (0.), (Object) (0.), (Object) (0.), new Arr((Object) (-2.5), (Object) (-8.), (Object) (-6.)), new Arr((Object) (2.5), (Object) (-7.), (Object) (5.)), (Object) (1.)), new Jo(F3, (Object) (1.2)), new Jo(F4, (Object) (3.8), "Abaixa", (Object) (8.6), (Object) (16.), (Object) (34.), (Object) (2.), new Arr((Object) (-24.), (Object) (-40.)), (Object) (0.7), new Arr((Object) (44.), (Object) (-36.)), (Object) (0.5)), new Jo(F4, (Object) (6.), "Arranca", (Object) (10.2), (Object) (-14.), (Object) (48.), (Object) (14.), new Arr((Object) (34.), (Object) (-50.)), (Object) (0.6), new Arr((Object) (30.), (Object) (-30.)), (Object) (0.6)), new Jo(F5, (Object) (9.5), (Object) (10.4), (Object) (0.), (Object) (41.), (Object) (14.), new Arr((Object) (18.), (Object) (-56.)), (Object) (0.7), new Arr((Object) (34.), (Object) (-32.)), (Object) (0.6)), new Jo(F6, (Object) (12.6), (Object) (36.), (Object) (10.), (Object) (0.), new Arr((Object) (36.), (Object) (-28.)), (Object) (0.6)), new Jo(F7, (Object) (16.4), "Enrola o escudo", (Object) (9.4), (Object) (-54.), (Object) (24.), (Object) (5.), (Object) (4.), new Arr((Object) (58.), (Object) (-30.)), (Object) (0.5), new Arr((Object) (64.), (Object) (-14.)), (Object) (0.2), (Object) (-366.)), new Jo(F8, (Object) (18.5), "Sai do chão", (Object) (11.), (Object) (-66.), (Object) (12.), (Object) (0.), (Object) (0.), new Arr((Object) (44.), (Object) (-16.)), (Object) (0.8), new Arr((Object) (72.), (Object) (-8.)), (Object) (0.1), (Object) (-326.), (Object) (0.)), new Jo(F9, (Object) (19.5), (Object) (14.4), (Object) (-272.), (Object) (1.), (Object) (1.), (Object) (-66.), (Object) (8.), (Object) (-7.)), new Jo(F10, (Object) (21.2), "Gira no ar", (Object) (16.6), (Object) (-150.), (Object) (1.), (Object) (1.), (Object) (-68.), (Object) (6.), (Object) (-10.), new Arr((Object) (40.), (Object) (-12.)), (Object) (0.9), new Arr((Object) (74.), (Object) (-4.)), (Object) (0.1)), new Jo(F11, (Object) (22.9), (Object) (13.6), (Object) (-36.), (Object) (1.), (Object) (0.4), new Arr((Object) (2.8), (Object) (-11.), (Object) (6.)), new Arr((Object) (-3.), (Object) (-8.4), (Object) (-6.))), new Jo(F12, (Object) (23.9), "Crava o pé", (Object) (9.), (Object) (-8.), (Object) (0.), (Object) (0.), (Object) (-64.), (Object) (20.), (Object) (4.), (Object) (2.), new Arr((Object) (40.), (Object) (-14.)), (Object) (0.6), new Arr((Object) (84.), (Object) (-6.)), (Object) (0.2)), new Jo(F13, (Object) (25.), "Solta o escudo", (Object) (8.4), (Object) (0.), (Object) (4.), (Object) (27.), (Object) (2.), (Object) (4.), new Arr((Object) (64.), (Object) (-18.)), (Object) (0.2), new Arr((Object) (-6.), (Object) (7.)), (Object) (0.), (Object) (1.25)), new Jo(F14, (Object) (26.3), (Object) (8.8), (Object) (54.), (Object) (30.), (Object) (-7.), new Arr((Object) (84.), (Object) (6.)), (Object) (0.), new Arr((Object) (-62.), (Object) (18.)), (Object) (1.1)), new Jo(F15, (Object) (28.2), "O giro vira corrida", (Object) (10.2), (Object) (46.), (Object) (36.), (Object) (-4.), (Object) (10.), new Arr((Object) (62.), (Object) (-14.)), (Object) (0.3), new Arr((Object) (-66.), (Object) (8.)), (Object) (1.)), new Jo(F16, (Object) (30.8), (Object) (10.6), (Object) (2.), (Object) (38.), (Object) (0.), (Object) (12.), new Arr((Object) (24.), (Object) (-52.)), (Object) (0.7), new Arr((Object) (-24.), (Object) (-46.)), (Object) (0.6)), new Jo(F5, (Object) (33.2), (Object) (10.2), (Object) (-32.), (Object) (24.), (Object) (4.), new Arr((Object) (48.), (Object) (-34.)), (Object) (0.8), new Arr((Object) (-28.), (Object) (-24.)), (Object) (0.6)), new Jo(F5, (Object) (this.FIM_3356), (Object) (10.4), (Object) (-58.), (Object) (8.), (Object) (-4.), new Arr((Object) (62.), (Object) (-18.)), (Object) (0.9), new Arr((Object) (-30.), (Object) (-14.)), (Object) (0.5)), new Jo(F3, (Object) (60.)));
}
{
this.C1_3415 = new Arr("h", "yaw", "cy", "lean", "tilt", "hp", "ra", "re", "la", "le", "ar", "sv", "kr", "kl", "xl");
}
{
{
Jo a_3416 = new Jo();
{
final Arr l5609 = this.K_3414;
for (int i5609 = 0; i5609 < l5609.n; i5609++) {
final Jo k_3417 = (Jo) (l5609.a[i5609]);
{
final Arr l5610 = this.C1_3415;
for (int i5610 = 0; i5610 < l5610.n; i5610++) {
final String c_3418 = (String) (l5610.a[i5610]);
if (((Js.get(k_3417, c_3418)) == null)) {
Js.put(k_3417, c_3418, Js.get(a_3416, c_3418));
}
}
}
a_3416 = k_3417;
}
}
}
}
{
this.CT_3439 = (new Arr(Js.junta(Js.esp((((Arr) (p5.g(this.PE_3379))).slice(1.)).map(((Fn) (eu4783, a4783) -> {
final Object p_3440 = Js.arg(a4783, 0);
return new Arr((Object) (Js.n(Js.get(p_3440, 0.))), (Object) (1.));
}))), Js.esp((((Arr) (p6.g(this.PE_3379))).slice(1., -1.)).map(((Fn) (eu4784, a4784) -> {
final Object p_3441 = Js.arg(a4784, 0);
return new Arr((Object) (Js.n(Js.get(p_3441, 0.))), (Object) (-1.));
})))))).sort(((Fn) (eu4785, a4785) -> {
final Object a_3442 = Js.arg(a4785, 0);
final Object b_3443 = Js.arg(a4785, 1);
return (Object) ((Js.n(Js.get(a_3442, 0.))) - (Js.n(Js.get(b_3443, 0.))));
}));
}
{
this.A_3464 = new Arr();
}
{
{
double t_3465 = 0.;
for (; (t_3465 < (this.FIM_3356 - 0.3)); t_3465 = t_3465 + 0.5) {
this.A_3464.push(this.chave_4786(t_3465));
}
}
}
    }

    private void inicio2() {
{
{
final Arr l5611 = this.K_3414;
for (int i5611 = 0; i5611 < l5611.n; i5611++) {
final Jo k_3466 = (Jo) (l5611.a[i5611]);
if ((Js.b((String) (p7.g(k_3466))))) {
Jo m_3467 = (Jo) (this.A_3464.get(0.));
{
final Arr l5612 = this.A_3464;
for (int i5612 = 0; i5612 < l5612.n; i5612++) {
final Jo a_3468 = (Jo) (l5612.a[i5612]);
if (((Math.abs((p8.d(a_3468)) - (p9.d(k_3466)))) < (Math.abs((p10.d(m_3467)) - (p11.d(k_3466)))))) {
m_3467 = a_3468;
}
}
}
Js.nada((String) (p13.p(m_3467, (String) (p12.g(k_3466)))));
}
}
}
}
{
this.ED_3471 = new Arr(new Arr((Object) (0.), new Arr((Object) (0.9), (Object) (0.1), (Object) (0.45))), new Arr((Object) (3.5), new Arr((Object) (0.7), (Object) (0.2), (Object) (0.7))), new Arr((Object) (12.), new Arr((Object) (0.7), (Object) (0.25), (Object) (0.7))), new Arr((Object) (16.), new Arr((Object) (0.15), (Object) (1.), (Object) (0.25))), new Arr((Object) (60.), new Arr((Object) (0.1), (Object) (1.), (Object) (0.2))));
}
{
this.CorreV_3478 = new Jo(F17, this.A_3464, ((Fn) (e_, a_) -> this.ed_4789(Js.n(Js.arg(a_, 0)))), ((Fn) (e_, a_) -> (Object) (this.borda_4790(Js.n(Js.arg(a_, 0))))), ((Fn) (e_, a_) -> (Object) (this.pz_4780(Js.n(Js.arg(a_, 0))))), this.PE_3379, (Object) (18.), (Object) (23.8), (Object) (25.), (Object) (this.BL_3355));
}
    }
}
