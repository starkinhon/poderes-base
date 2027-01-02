// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.van;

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
    double BL_2372 = Double.NaN;
    double FIM_2373 = Double.NaN;
    double VEL_2374 = Double.NaN;
    double PASSO_2386 = Double.NaN;
    double N_2387 = Double.NaN;
    Arr Zs_2388;
    Jo PE_2396;
    Arr SW_2399;
    Arr K_2431;
    Arr C1_2432;
    Arr CT_2456;
    Arr A_2481;
    Arr ED_2488;
    Jo CorreV_2495;

    void liga(Tudo t) {

    }
    void inicia() {
        inicio0();
        inicio1();
        inicio2();
    }


    double vel_3584(double t_2385) {
return ((this.VEL_2374 * (this.ss_3881(3.6, 8.5, t_2385))) * ((1. - ((0.42 * (this.ss_3881(23.2, 24.8, t_2385))) * ((1. - (this.ss_3881(26., 30., t_2385)))))))) * ((1. - (0.2 * (this.ss_3881(33., 35., t_2385)))));
    }

    double pb_3587(double t_2395) {
return this.pz_3588(t_2395 + 0.4);
    }

    double pz_3588(double t_2391) {
final double x_2392 = Math.max(0., Math.min(this.N_2387, (this.FIM_2373 - t_2391) / this.PASSO_2386));
final double i_2393 = Math.min(this.N_2387 - 1., Math.floor(x_2392));
return (Js.n(this.Zs_2388.get(i_2393))) + ((((Js.n(this.Zs_2388.get(i_2393 + 1.))) - (Js.n(this.Zs_2388.get(i_2393))))) * (x_2392 - i_2393));
    }

    Jo chave_3594(double t_2468) {
final Jo k_2469 = new Jo(F18, (Object) (t_2468), "linear", new Arr((Object) (0.), (Object) (this.pz_3588(t_2468))));
{
final Arr l4249 = this.C1_2432;
for (int i4249 = 0; i4249 < l4249.n; i4249++) {
final String c_2470 = (String) (l4249.a[i4249]);
Js.put(k_2469, c_2470, ((Js.get((Jo) (this.K_2431.get(0.)), c_2470)) instanceof Arr) ? (((Arr) (Js.get((Jo) (this.K_2431.get(0.)), c_2470))).map(((Fn) (eu3883, a3883) -> {
final Object __2471 = Js.arg(a3883, 0);
final Object j_2472 = Js.arg(a3883, 1);
return (Object) (this.mono_3884(c_2470, t_2468, j_2472));
}))) : ((Object) (this.mono_3884(c_2470, t_2468, (Object) null))));
}
}
final double w_2473 = ((this.ss_3881(6., 8.5, t_2468)) * ((1. - (this.ss_3881(13.5, 16., t_2468))))) + ((this.ss_3881(28.5, 30., t_2468)) * ((1. - (this.ss_3881(32., 34., t_2468)))));
final Arr d4250 = this.onda_3885(t_2468);
final double s_2474 = Js.n(d4250.get(0.));
final double a_2475 = Js.n(d4250.get(1.));
p15.p(k_2469, Js.soma(p14.g(k_2469), (Object) ((15. * s_2474) * w_2473)));
Js.nada((Arr) (p18.p(k_2469, new Arr((Object) ((Js.n(((Arr) (p16.g(k_2469))).get(0.))) + ((6. * s_2474) * w_2473)), (Object) ((Js.n(((Arr) (p17.g(k_2469))).get(1.))) - ((34. * s_2474) * w_2473))))));
Js.nada(((Arr) (p19.g(k_2469))).put(1., Js.soma(Js.get((Arr) (p19.g(k_2469)), 1.), (Object) ((7. * s_2474) * w_2473))));
p21.pd(k_2469, (Js.n(p20.g(k_2469))) - ((4. * s_2474) * w_2473));
p23.p(k_2469, Js.soma(p22.g(k_2469), (Object) ((0.9 * a_2475) * w_2473)));
p24.pd(k_2469, this.ss_3881(4.6, 6., t_2468));
final double y_2476 = ((p25.d(k_2469)) * Math.PI) / 180.;
final Tudo.LArr_Arr loc_2477 = (f_2478) -> {
final double dx_2479 = Js.n(f_2478.get(0.));
final double dz_2480 = (Js.n(f_2478.get(2.))) - (Js.n(((Arr) (p26.g(k_2469))).get(1.)));
return new Arr((Object) ((dx_2479 * (Js.cos(y_2476))) - (dz_2480 * (Js.sin(y_2476)))), (Object) (Js.n(f_2478.get(1.))), (Object) ((dx_2479 * (Js.sin(y_2476))) + (dz_2480 * (Js.cos(y_2476)))));
};
Js.nada((Arr) (p27.p(k_2469, loc_2477.c(this.pe_3888("r", t_2468)))));
Js.nada((Arr) (p28.p(k_2469, loc_2477.c(this.pe_3888("l", t_2468)))));
return k_2469;
    }

    Arr ed_3597(double t_2490) {
final Js.RD i_2491 = new Js.RD(0.);
while (((i_2491.v < (((double) this.ED_2488.n) - 2.)) && ((Js.n(((Arr) (this.ED_2488.get(i_2491.v + 1.))).get(0.))) <= t_2490))) {
i_2491.v = i_2491.v + 1.;
}
final double u_2492 = this.ss_3881(Js.n(((Arr) (this.ED_2488.get(i_2491.v))).get(0.)), Js.n(((Arr) (this.ED_2488.get(i_2491.v + 1.))).get(0.)), t_2490);
return ((Arr) (((Arr) (this.ED_2488.get(i_2491.v))).get(1.))).map(((Fn) (eu3889, a3889) -> {
final Object x_2493 = Js.arg(a3889, 0);
final Object j_2494 = Js.arg(a3889, 1);
return Js.soma(x_2493, (Object) ((((Js.n(Js.get((Arr) (((Arr) (this.ED_2488.get(i_2491.v + 1.))).get(1.)), j_2494))) - (Js.n(x_2493)))) * u_2492));
}));
    }

    double borda_3598(double t_2487) {
return this.ss_3881(14., 17., t_2487);
    }

    double ss_3881(double a_2381, double b_2382, double x_2383) {
x_2383 = Math.max(0., Math.min(1., (x_2383 - a_2381) / (b_2382 - a_2381)));
return (x_2383 * x_2383) * ((3. - (2. * x_2383)));
    }

    double mono_3884(String c_2437, double t_2438, Object j_2439) {
double i_2440 = 0.;
while (((i_2440 < (((double) this.K_2431.n) - 2.)) && ((p29.d((Jo) (this.K_2431.get(i_2440 + 1.)))) <= t_2438))) {
i_2440 = i_2440 + 1.;
}
final Tudo.Ld_d g_2441 = (n_2442) -> {
return (j_2439 == null) ? (Js.n(Js.get((Jo) (this.K_2431.get(n_2442)), c_2437))) : (Js.n(Js.get((Arr) (Js.get((Jo) (this.K_2431.get(n_2442)), c_2437)), j_2439)));
};
final Jo a_2443 = (Jo) (this.K_2431.get(i_2440));
final Jo b_2444 = (Jo) (this.K_2431.get(i_2440 + 1.));
final double d_2445 = (p30.d(b_2444)) - (p31.d(a_2443));
final double q_2446 = Math.max(0., Math.min(1., ((t_2438 - (p32.d(a_2443)))) / d_2445));
final double s_2447 = (((g_2441.c(i_2440 + 1.)) - (g_2441.c(i_2440)))) / d_2445;
final Tudo.Ld_d inc_2448 = (n_2449) -> {
if (((n_2449 <= 0.) || (n_2449 >= (((double) this.K_2431.n) - 1.)))) {
return 0.;
}
final double x_2450 = (((g_2441.c(n_2449)) - (g_2441.c(n_2449 - 1.)))) / (((p33.d((Jo) (this.K_2431.get(n_2449)))) - (p34.d((Jo) (this.K_2431.get(n_2449 - 1.))))));
final double y_2451 = (((g_2441.c(n_2449 + 1.)) - (g_2441.c(n_2449)))) / (((p35.d((Jo) (this.K_2431.get(n_2449 + 1.)))) - (p36.d((Jo) (this.K_2431.get(n_2449))))));
return ((x_2450 * y_2451) <= 0.) ? 0. : (((2. * x_2450) * y_2451) / (x_2450 + y_2451));
};
final double m0_2452 = (inc_2448.c(i_2440)) * d_2445;
final double m1_2453 = (inc_2448.c(i_2440 + 1.)) * d_2445;
final double q2_2454 = q_2446 * q_2446;
final double q3_2455 = q2_2454 * q_2446;
return (((((((2. * q3_2455) - (3. * q2_2454)) + 1.)) * (g_2441.c(i_2440))) + ((((q3_2455 - (2. * q2_2454)) + q_2446)) * m0_2452)) + ((((3. * q2_2454) - (2. * q3_2455))) * (g_2441.c(i_2440 + 1.)))) + ((q3_2455 - q2_2454) * m1_2453);
    }

    Arr onda_3885(double t_2462) {
double i_2463 = 0.;
while (((i_2463 < (((double) this.CT_2456.n) - 2.)) && ((Js.n(((Arr) (this.CT_2456.get(i_2463 + 1.))).get(0.))) <= t_2462))) {
i_2463 = i_2463 + 1.;
}
final Arr a_2464 = (Arr) (this.CT_2456.get(i_2463));
final Arr b_2465 = (Arr) (this.CT_2456.get(i_2463 + 1.));
final double u_2466 = ((t_2462 - (Js.n(a_2464.get(0.))))) / (((Js.n(b_2465.get(0.))) - (Js.n(a_2464.get(0.)))));
return new Arr((Object) ((Js.n(a_2464.get(1.))) * (Js.cos(Math.PI * u_2466))), (Object) (-(Js.cos((2. * Math.PI) * (u_2466 - 0.12)))));
    }

    Arr pe_3888(String k_2417, double t_2418) {
final Arr L_2419 = (Arr) (Js.get(this.PE_2396, k_2417));
final double x_2420 = (Js.eq(k_2417, "r")) ? (-2.1) : 2.1;
{
double i_2421 = 0.;
for (; (i_2421 < ((double) L_2419.n)); i_2421 = i_2421 + 1.) {
final Arr a_2422 = (Arr) (L_2419.get(i_2421));
final Arr b_2423 = (Arr) (L_2419.get(i_2421 + 1.));
if (((t_2418 <= (Js.n(a_2422.get(1.)))) || !(((b_2423) != null)))) {
return new Arr((Object) (x_2420 * (((Js.b(i_2421)) ? 1. : 1.5))), (Object) (0.), (Object) (p37.d(a_2422)));
}
if ((t_2418 < (Js.n(b_2423.get(0.))))) {
if (((Js.n(b_2423.get(0.))) > 90.)) {
final double u_2424 = ((t_2418 - (Js.n(a_2422.get(1.))))) / ((this.FIM_2373 - (Js.n(a_2422.get(1.)))));
return new Arr((Object) (x_2420 * 1.4), (Object) ((2.4 * (Js.sin((Math.PI * 0.5) * (Math.min(1., u_2424 * 1.6))))) + (4. * (Js.sin(Math.PI * (Math.min(1., u_2424)))))), (Object) ((p38.d(a_2422)) + (((((this.pz_3588(this.FIM_2373)) + 5.) - (p39.d(a_2422)))) * (this.ss_3881(-0.2, 1., u_2424)))));
}
final double u_2425 = ((t_2418 - (Js.n(a_2422.get(1.))))) / (((Js.n(b_2423.get(0.))) - (Js.n(a_2422.get(1.)))));
final double r0_2426 = (p40.d(a_2422)) - (this.pb_3587(Js.n(a_2422.get(1.))));
final double r1_2427 = Js.n(b_2423.get(2.));
final Arr Q_2428 = this.SW_2399.map(((Fn) (eu3962, a3962) -> {
final Object s_2429 = Js.arg(a3962, 0);
final Object n_2430 = Js.arg(a3962, 1);
return new Arr((Object) (Js.n(Js.get(s_2429, 0.))), (Object) (Js.n(Js.get(s_2429, 1.))), (Object) ((Js.eq(n_2430, 0.)) ? r0_2426 : ((Js.eq(n_2430, 4.)) ? r1_2427 : (Js.n(Js.get(s_2429, 2.))))));
}));
return new Arr((Object) (x_2420), (Object) (Math.max(0., this.cr_3963(Q_2428, u_2425, 1.))), (Object) ((this.pb_3587(t_2418)) + (this.cr_3963(Q_2428, u_2425, 2.))));
}
}
}
return null;
    }

    double cr_3963(Arr Q_2401, double u_2402, double j_2403) {
double i_2404 = 0.;
while (((i_2404 < (((double) Q_2401.n) - 2.)) && ((Js.n(((Arr) (Q_2401.get(i_2404 + 1.))).get(0.))) <= u_2402))) {
i_2404 = i_2404 + 1.;
}
final Arr a_2405 = (Arr) (Q_2401.get(i_2404));
final Arr b_2406 = (Arr) (Q_2401.get(i_2404 + 1.));
final double d_2407 = (Js.n(b_2406.get(0.))) - (Js.n(a_2405.get(0.)));
final double q_2408 = ((u_2402 - (Js.n(a_2405.get(0.))))) / d_2407;
final Tudo.Ld_Arr_Arr m_2409 = (x_2410, y_2411) -> {
return (((x_2410) != null) && ((y_2411) != null)) ? (((((Js.n(y_2411.get(j_2403))) - (Js.n(x_2410.get(j_2403))))) / (((Js.n(y_2411.get(0.))) - (Js.n(x_2410.get(0.)))))) * d_2407) : 0.;
};
final double m0_2412 = m_2409.c((Arr) (Q_2401.get(i_2404 - 1.)), b_2406);
final double m1_2413 = m_2409.c(a_2405, (Arr) (Q_2401.get(i_2404 + 2.)));
final double q2_2414 = q_2408 * q_2408;
final double q3_2415 = q2_2414 * q_2408;
return (((((((2. * q3_2415) - (3. * q2_2414)) + 1.)) * (Js.n(a_2405.get(j_2403)))) + ((((q3_2415 - (2. * q2_2414)) + q_2408)) * m0_2412)) + ((((3. * q2_2414) - (2. * q3_2415))) * (Js.n(b_2406.get(j_2403))))) + ((q3_2415 - q2_2414) * m1_2413);
    }

    private void inicio0() {
{
this.BL_2372 = 17.07;
this.FIM_2373 = 35.2;
this.VEL_2374 = (0.6 * this.BL_2372) * (Tc.par("corre", 1.));
}
{
this.PASSO_2386 = 0.05;
this.N_2387 = Js.round(this.FIM_2373 / this.PASSO_2386);
this.Zs_2388 = new Arr((Object) (-17.));
}
{
{
double i_2389 = 1.;
for (; (i_2389 <= this.N_2387); i_2389 = i_2389 + 1.) {
this.Zs_2388.push((Object) ((Js.n(this.Zs_2388.get(i_2389 - 1.))) - ((this.vel_3584(this.FIM_2373 - ((i_2389 - 0.5) * this.PASSO_2386))) * this.PASSO_2386)));
}
}
}
{
this.PE_2396 = new Jo(F0, new Arr(new Arr((Object) (-9.), (Object) (5.4), (Object) (-4.6)), new Arr((Object) (10.2), (Object) (11.5), (Object) (6.)), new Arr((Object) (16.6), (Object) (18.), (Object) (7.)), new Arr((Object) (27.4), (Object) (28.8), (Object) (6.)), new Arr((Object) (33.3), (Object) (40.), (Object) (0.))), new Arr(new Arr((Object) (-9.), (Object) (3.6), (Object) (2.4)), new Arr((Object) (7.), (Object) (8.3), (Object) (5.)), new Arr((Object) (13.4), (Object) (14.7), (Object) (6.)), new Arr((Object) (23.8), (Object) (26.), (Object) (7.)), new Arr((Object) (30.4), (Object) (31.7), (Object) (6.))));
}
{
for (String s4187 : Js.nomes(this.PE_2396)) {
final String k_2397 = s4187;
{
final Arr l4188 = (Arr) (Js.get(this.PE_2396, k_2397));
for (int i4188 = 0; i4188 < l4188.n; i4188++) {
final Arr p_2398 = (Arr) (l4188.a[i4188]);
p1.pd(p_2398, (this.pb_3587(Math.max(0., Js.n(p_2398.get(0.))))) + (Js.n(p_2398.get(2.))));
}
}
}
}
{
p3.pd((Arr) (((Arr) (p2.g(this.PE_2396))).get(4.)), (this.pz_3588(this.FIM_2373)) - 6.);
}
{
Js.nada(((Arr) (p4.g(this.PE_2396))).push((Arr) Js.assign(new Arr((Object) (99.), (Object) (99.), (Object) (0.)), new Jo(F1, (Object) (5.)))));
}
{
this.SW_2399 = new Arr(new Arr((Object) (0.), (Object) (0.), (Object) (0.)), new Arr((Object) (0.22), (Object) (6.5), (Object) (-11.5)), new Arr((Object) (0.5), (Object) (8.6), (Object) (-1.)), new Arr((Object) (0.8), (Object) (5.), (Object) (10.5)), new Arr((Object) (1.), (Object) (0.), (Object) (0.)));
}
    }

    private void inicio1() {
{
this.K_2431 = new Arr(new Jo(F2, (Object) (0.), (Object) (11.8), (Object) (-360.), (Object) (-8.), (Object) (2.), (Object) (0.), (Object) (0.), new Arr((Object) (16.), (Object) (-74.)), (Object) (0.), new Arr((Object) (-22.), (Object) (-62.)), (Object) (0.), (Object) (0.), (Object) (0.), new Arr((Object) (-2.5), (Object) (-8.), (Object) (-6.)), new Arr((Object) (2.5), (Object) (-7.), (Object) (5.)), (Object) (1.)), new Jo(F3, (Object) (1.2)), new Jo(F4, (Object) (3.8), "Abaixa", (Object) (8.6), (Object) (16.), (Object) (34.), (Object) (2.), new Arr((Object) (-24.), (Object) (-40.)), (Object) (0.7), new Arr((Object) (44.), (Object) (-36.)), (Object) (0.5)), new Jo(F4, (Object) (6.), "Arranca", (Object) (10.2), (Object) (-14.), (Object) (48.), (Object) (14.), new Arr((Object) (34.), (Object) (-50.)), (Object) (0.6), new Arr((Object) (30.), (Object) (-30.)), (Object) (0.6)), new Jo(F5, (Object) (9.5), (Object) (10.4), (Object) (0.), (Object) (41.), (Object) (14.), new Arr((Object) (18.), (Object) (-56.)), (Object) (0.7), new Arr((Object) (34.), (Object) (-32.)), (Object) (0.6)), new Jo(F6, (Object) (12.6), (Object) (36.), (Object) (10.), (Object) (0.), new Arr((Object) (36.), (Object) (-28.)), (Object) (0.6)), new Jo(F7, (Object) (16.4), "Enrola o escudo", (Object) (9.4), (Object) (-54.), (Object) (24.), (Object) (5.), (Object) (4.), new Arr((Object) (58.), (Object) (-30.)), (Object) (0.5), new Arr((Object) (64.), (Object) (-14.)), (Object) (0.2), (Object) (-366.)), new Jo(F8, (Object) (18.5), "Sai do chão", (Object) (11.), (Object) (-66.), (Object) (12.), (Object) (0.), (Object) (0.), new Arr((Object) (44.), (Object) (-16.)), (Object) (0.8), new Arr((Object) (72.), (Object) (-8.)), (Object) (0.1), (Object) (-326.), (Object) (0.)), new Jo(F9, (Object) (19.5), (Object) (14.4), (Object) (-272.), (Object) (1.), (Object) (1.), (Object) (-66.), (Object) (8.), (Object) (-7.)), new Jo(F10, (Object) (21.2), "Gira no ar", (Object) (16.6), (Object) (-150.), (Object) (1.), (Object) (1.), (Object) (-68.), (Object) (6.), (Object) (-10.), new Arr((Object) (40.), (Object) (-12.)), (Object) (0.9), new Arr((Object) (74.), (Object) (-4.)), (Object) (0.1)), new Jo(F11, (Object) (22.9), (Object) (13.6), (Object) (-36.), (Object) (1.), (Object) (0.4), new Arr((Object) (2.8), (Object) (-11.), (Object) (6.)), new Arr((Object) (-3.), (Object) (-8.4), (Object) (-6.))), new Jo(F12, (Object) (23.9), "Crava o pé", (Object) (9.), (Object) (-8.), (Object) (0.), (Object) (0.), (Object) (-64.), (Object) (20.), (Object) (4.), (Object) (2.), new Arr((Object) (40.), (Object) (-14.)), (Object) (0.6), new Arr((Object) (84.), (Object) (-6.)), (Object) (0.2)), new Jo(F13, (Object) (25.), "Solta o escudo", (Object) (8.4), (Object) (0.), (Object) (4.), (Object) (27.), (Object) (2.), (Object) (4.), new Arr((Object) (64.), (Object) (-18.)), (Object) (0.2), new Arr((Object) (-6.), (Object) (7.)), (Object) (0.), (Object) (1.25)), new Jo(F14, (Object) (26.3), (Object) (8.8), (Object) (54.), (Object) (30.), (Object) (-7.), new Arr((Object) (84.), (Object) (6.)), (Object) (0.), new Arr((Object) (-62.), (Object) (18.)), (Object) (1.1)), new Jo(F15, (Object) (28.2), "O giro vira corrida", (Object) (10.2), (Object) (46.), (Object) (36.), (Object) (-4.), (Object) (10.), new Arr((Object) (62.), (Object) (-14.)), (Object) (0.3), new Arr((Object) (-66.), (Object) (8.)), (Object) (1.)), new Jo(F16, (Object) (30.8), (Object) (10.6), (Object) (2.), (Object) (38.), (Object) (0.), (Object) (12.), new Arr((Object) (24.), (Object) (-52.)), (Object) (0.7), new Arr((Object) (-24.), (Object) (-46.)), (Object) (0.6)), new Jo(F5, (Object) (33.2), (Object) (10.2), (Object) (-32.), (Object) (24.), (Object) (4.), new Arr((Object) (48.), (Object) (-34.)), (Object) (0.8), new Arr((Object) (-28.), (Object) (-24.)), (Object) (0.6)), new Jo(F5, (Object) (this.FIM_2373), (Object) (10.4), (Object) (-58.), (Object) (8.), (Object) (-4.), new Arr((Object) (62.), (Object) (-18.)), (Object) (0.9), new Arr((Object) (-30.), (Object) (-14.)), (Object) (0.5)), new Jo(F3, (Object) (60.)));
}
{
this.C1_2432 = new Arr("h", "yaw", "cy", "lean", "tilt", "hp", "ra", "re", "la", "le", "ar", "sv", "kr", "kl", "xl");
}
{
{
Jo a_2433 = new Jo();
{
final Arr l4189 = this.K_2431;
for (int i4189 = 0; i4189 < l4189.n; i4189++) {
final Jo k_2434 = (Jo) (l4189.a[i4189]);
{
final Arr l4190 = this.C1_2432;
for (int i4190 = 0; i4190 < l4190.n; i4190++) {
final String c_2435 = (String) (l4190.a[i4190]);
if (((Js.get(k_2434, c_2435)) == null)) {
Js.put(k_2434, c_2435, Js.get(a_2433, c_2435));
}
}
}
a_2433 = k_2434;
}
}
}
}
{
this.CT_2456 = (new Arr(Js.junta(Js.esp((((Arr) (p5.g(this.PE_2396))).slice(1.)).map(((Fn) (eu3591, a3591) -> {
final Object p_2457 = Js.arg(a3591, 0);
return new Arr((Object) (Js.n(Js.get(p_2457, 0.))), (Object) (1.));
}))), Js.esp((((Arr) (p6.g(this.PE_2396))).slice(1., -1.)).map(((Fn) (eu3592, a3592) -> {
final Object p_2458 = Js.arg(a3592, 0);
return new Arr((Object) (Js.n(Js.get(p_2458, 0.))), (Object) (-1.));
})))))).sort(((Fn) (eu3593, a3593) -> {
final Object a_2459 = Js.arg(a3593, 0);
final Object b_2460 = Js.arg(a3593, 1);
return (Object) ((Js.n(Js.get(a_2459, 0.))) - (Js.n(Js.get(b_2460, 0.))));
}));
}
{
this.A_2481 = new Arr();
}
{
{
double t_2482 = 0.;
for (; (t_2482 < (this.FIM_2373 - 0.3)); t_2482 = t_2482 + 0.5) {
this.A_2481.push(this.chave_3594(t_2482));
}
}
}
    }

    private void inicio2() {
{
{
final Arr l4191 = this.K_2431;
for (int i4191 = 0; i4191 < l4191.n; i4191++) {
final Jo k_2483 = (Jo) (l4191.a[i4191]);
if ((Js.b((String) (p7.g(k_2483))))) {
Jo m_2484 = (Jo) (this.A_2481.get(0.));
{
final Arr l4192 = this.A_2481;
for (int i4192 = 0; i4192 < l4192.n; i4192++) {
final Jo a_2485 = (Jo) (l4192.a[i4192]);
if (((Math.abs((p8.d(a_2485)) - (p9.d(k_2483)))) < (Math.abs((p10.d(m_2484)) - (p11.d(k_2483)))))) {
m_2484 = a_2485;
}
}
}
Js.nada((String) (p13.p(m_2484, (String) (p12.g(k_2483)))));
}
}
}
}
{
this.ED_2488 = new Arr(new Arr((Object) (0.), new Arr((Object) (0.9), (Object) (0.1), (Object) (0.45))), new Arr((Object) (3.5), new Arr((Object) (0.7), (Object) (0.2), (Object) (0.7))), new Arr((Object) (12.), new Arr((Object) (0.7), (Object) (0.25), (Object) (0.7))), new Arr((Object) (16.), new Arr((Object) (0.15), (Object) (1.), (Object) (0.25))), new Arr((Object) (60.), new Arr((Object) (0.1), (Object) (1.), (Object) (0.2))));
}
{
this.CorreV_2495 = new Jo(F17, this.A_2481, ((Fn) (e_, a_) -> this.ed_3597(Js.n(Js.arg(a_, 0)))), ((Fn) (e_, a_) -> (Object) (this.borda_3598(Js.n(Js.arg(a_, 0))))), ((Fn) (e_, a_) -> (Object) (this.pz_3588(Js.n(Js.arg(a_, 0))))), this.PE_2396, (Object) (18.), (Object) (23.8), (Object) (25.), (Object) (this.BL_2372));
}
    }
}
