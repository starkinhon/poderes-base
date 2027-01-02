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
    double BL_2369 = Double.NaN;
    double FIM_2370 = Double.NaN;
    double VEL_2371 = Double.NaN;
    double PASSO_2383 = Double.NaN;
    double N_2384 = Double.NaN;
    Arr Zs_2385;
    Jo PE_2393;
    Arr SW_2396;
    Arr K_2428;
    Arr C1_2429;
    Arr CT_2453;
    Arr A_2478;
    Arr ED_2485;
    Jo CorreV_2492;

    void liga(Tudo t) {

    }
    void inicia() {
        inicio0();
        inicio1();
        inicio2();
    }


    double vel_3581(double t_2382) {
return ((this.VEL_2371 * (this.ss_3878(3.6, 8.5, t_2382))) * ((1. - ((0.42 * (this.ss_3878(23.2, 24.8, t_2382))) * ((1. - (this.ss_3878(26., 30., t_2382)))))))) * ((1. - (0.2 * (this.ss_3878(33., 35., t_2382)))));
    }

    double pb_3584(double t_2392) {
return this.pz_3585(t_2392 + 0.4);
    }

    double pz_3585(double t_2388) {
final double x_2389 = Math.max(0., Math.min(this.N_2384, (this.FIM_2370 - t_2388) / this.PASSO_2383));
final double i_2390 = Math.min(this.N_2384 - 1., Math.floor(x_2389));
return (Js.n(this.Zs_2385.get(i_2390))) + ((((Js.n(this.Zs_2385.get(i_2390 + 1.))) - (Js.n(this.Zs_2385.get(i_2390))))) * (x_2389 - i_2390));
    }

    Jo chave_3591(double t_2465) {
final Jo k_2466 = new Jo(F18, (Object) (t_2465), "linear", new Arr((Object) (0.), (Object) (this.pz_3585(t_2465))));
{
final Arr l4246 = this.C1_2429;
for (int i4246 = 0; i4246 < l4246.n; i4246++) {
final String c_2467 = (String) (l4246.a[i4246]);
Js.put(k_2466, c_2467, ((Js.get((Jo) (this.K_2428.get(0.)), c_2467)) instanceof Arr) ? (((Arr) (Js.get((Jo) (this.K_2428.get(0.)), c_2467))).map(((Fn) (eu3880, a3880) -> {
final Object __2468 = Js.arg(a3880, 0);
final Object j_2469 = Js.arg(a3880, 1);
return (Object) (this.mono_3881(c_2467, t_2465, j_2469));
}))) : ((Object) (this.mono_3881(c_2467, t_2465, (Object) null))));
}
}
final double w_2470 = ((this.ss_3878(6., 8.5, t_2465)) * ((1. - (this.ss_3878(13.5, 16., t_2465))))) + ((this.ss_3878(28.5, 30., t_2465)) * ((1. - (this.ss_3878(32., 34., t_2465)))));
final Arr d4247 = this.onda_3882(t_2465);
final double s_2471 = Js.n(d4247.get(0.));
final double a_2472 = Js.n(d4247.get(1.));
p15.p(k_2466, Js.soma(p14.g(k_2466), (Object) ((15. * s_2471) * w_2470)));
Js.nada((Arr) (p18.p(k_2466, new Arr((Object) ((Js.n(((Arr) (p16.g(k_2466))).get(0.))) + ((6. * s_2471) * w_2470)), (Object) ((Js.n(((Arr) (p17.g(k_2466))).get(1.))) - ((34. * s_2471) * w_2470))))));
Js.nada(((Arr) (p19.g(k_2466))).put(1., Js.soma(Js.get((Arr) (p19.g(k_2466)), 1.), (Object) ((7. * s_2471) * w_2470))));
p21.pd(k_2466, (Js.n(p20.g(k_2466))) - ((4. * s_2471) * w_2470));
p23.p(k_2466, Js.soma(p22.g(k_2466), (Object) ((0.9 * a_2472) * w_2470)));
p24.pd(k_2466, this.ss_3878(4.6, 6., t_2465));
final double y_2473 = ((p25.d(k_2466)) * Math.PI) / 180.;
final Tudo.LArr_Arr loc_2474 = (f_2475) -> {
final double dx_2476 = Js.n(f_2475.get(0.));
final double dz_2477 = (Js.n(f_2475.get(2.))) - (Js.n(((Arr) (p26.g(k_2466))).get(1.)));
return new Arr((Object) ((dx_2476 * (Js.cos(y_2473))) - (dz_2477 * (Js.sin(y_2473)))), (Object) (Js.n(f_2475.get(1.))), (Object) ((dx_2476 * (Js.sin(y_2473))) + (dz_2477 * (Js.cos(y_2473)))));
};
Js.nada((Arr) (p27.p(k_2466, loc_2474.c(this.pe_3885("r", t_2465)))));
Js.nada((Arr) (p28.p(k_2466, loc_2474.c(this.pe_3885("l", t_2465)))));
return k_2466;
    }

    Arr ed_3594(double t_2487) {
final Js.RD i_2488 = new Js.RD(0.);
while (((i_2488.v < (((double) this.ED_2485.n) - 2.)) && ((Js.n(((Arr) (this.ED_2485.get(i_2488.v + 1.))).get(0.))) <= t_2487))) {
i_2488.v = i_2488.v + 1.;
}
final double u_2489 = this.ss_3878(Js.n(((Arr) (this.ED_2485.get(i_2488.v))).get(0.)), Js.n(((Arr) (this.ED_2485.get(i_2488.v + 1.))).get(0.)), t_2487);
return ((Arr) (((Arr) (this.ED_2485.get(i_2488.v))).get(1.))).map(((Fn) (eu3886, a3886) -> {
final Object x_2490 = Js.arg(a3886, 0);
final Object j_2491 = Js.arg(a3886, 1);
return Js.soma(x_2490, (Object) ((((Js.n(Js.get((Arr) (((Arr) (this.ED_2485.get(i_2488.v + 1.))).get(1.)), j_2491))) - (Js.n(x_2490)))) * u_2489));
}));
    }

    double borda_3595(double t_2484) {
return this.ss_3878(14., 17., t_2484);
    }

    double ss_3878(double a_2378, double b_2379, double x_2380) {
x_2380 = Math.max(0., Math.min(1., (x_2380 - a_2378) / (b_2379 - a_2378)));
return (x_2380 * x_2380) * ((3. - (2. * x_2380)));
    }

    double mono_3881(String c_2434, double t_2435, Object j_2436) {
double i_2437 = 0.;
while (((i_2437 < (((double) this.K_2428.n) - 2.)) && ((p29.d((Jo) (this.K_2428.get(i_2437 + 1.)))) <= t_2435))) {
i_2437 = i_2437 + 1.;
}
final Tudo.Ld_d g_2438 = (n_2439) -> {
return (j_2436 == null) ? (Js.n(Js.get((Jo) (this.K_2428.get(n_2439)), c_2434))) : (Js.n(Js.get((Arr) (Js.get((Jo) (this.K_2428.get(n_2439)), c_2434)), j_2436)));
};
final Jo a_2440 = (Jo) (this.K_2428.get(i_2437));
final Jo b_2441 = (Jo) (this.K_2428.get(i_2437 + 1.));
final double d_2442 = (p30.d(b_2441)) - (p31.d(a_2440));
final double q_2443 = Math.max(0., Math.min(1., ((t_2435 - (p32.d(a_2440)))) / d_2442));
final double s_2444 = (((g_2438.c(i_2437 + 1.)) - (g_2438.c(i_2437)))) / d_2442;
final Tudo.Ld_d inc_2445 = (n_2446) -> {
if (((n_2446 <= 0.) || (n_2446 >= (((double) this.K_2428.n) - 1.)))) {
return 0.;
}
final double x_2447 = (((g_2438.c(n_2446)) - (g_2438.c(n_2446 - 1.)))) / (((p33.d((Jo) (this.K_2428.get(n_2446)))) - (p34.d((Jo) (this.K_2428.get(n_2446 - 1.))))));
final double y_2448 = (((g_2438.c(n_2446 + 1.)) - (g_2438.c(n_2446)))) / (((p35.d((Jo) (this.K_2428.get(n_2446 + 1.)))) - (p36.d((Jo) (this.K_2428.get(n_2446))))));
return ((x_2447 * y_2448) <= 0.) ? 0. : (((2. * x_2447) * y_2448) / (x_2447 + y_2448));
};
final double m0_2449 = (inc_2445.c(i_2437)) * d_2442;
final double m1_2450 = (inc_2445.c(i_2437 + 1.)) * d_2442;
final double q2_2451 = q_2443 * q_2443;
final double q3_2452 = q2_2451 * q_2443;
return (((((((2. * q3_2452) - (3. * q2_2451)) + 1.)) * (g_2438.c(i_2437))) + ((((q3_2452 - (2. * q2_2451)) + q_2443)) * m0_2449)) + ((((3. * q2_2451) - (2. * q3_2452))) * (g_2438.c(i_2437 + 1.)))) + ((q3_2452 - q2_2451) * m1_2450);
    }

    Arr onda_3882(double t_2459) {
double i_2460 = 0.;
while (((i_2460 < (((double) this.CT_2453.n) - 2.)) && ((Js.n(((Arr) (this.CT_2453.get(i_2460 + 1.))).get(0.))) <= t_2459))) {
i_2460 = i_2460 + 1.;
}
final Arr a_2461 = (Arr) (this.CT_2453.get(i_2460));
final Arr b_2462 = (Arr) (this.CT_2453.get(i_2460 + 1.));
final double u_2463 = ((t_2459 - (Js.n(a_2461.get(0.))))) / (((Js.n(b_2462.get(0.))) - (Js.n(a_2461.get(0.)))));
return new Arr((Object) ((Js.n(a_2461.get(1.))) * (Js.cos(Math.PI * u_2463))), (Object) (-(Js.cos((2. * Math.PI) * (u_2463 - 0.12)))));
    }

    Arr pe_3885(String k_2414, double t_2415) {
final Arr L_2416 = (Arr) (Js.get(this.PE_2393, k_2414));
final double x_2417 = (Js.eq(k_2414, "r")) ? (-2.1) : 2.1;
{
double i_2418 = 0.;
for (; (i_2418 < ((double) L_2416.n)); i_2418 = i_2418 + 1.) {
final Arr a_2419 = (Arr) (L_2416.get(i_2418));
final Arr b_2420 = (Arr) (L_2416.get(i_2418 + 1.));
if (((t_2415 <= (Js.n(a_2419.get(1.)))) || !(((b_2420) != null)))) {
return new Arr((Object) (x_2417 * (((Js.b(i_2418)) ? 1. : 1.5))), (Object) (0.), (Object) (p37.d(a_2419)));
}
if ((t_2415 < (Js.n(b_2420.get(0.))))) {
if (((Js.n(b_2420.get(0.))) > 90.)) {
final double u_2421 = ((t_2415 - (Js.n(a_2419.get(1.))))) / ((this.FIM_2370 - (Js.n(a_2419.get(1.)))));
return new Arr((Object) (x_2417 * 1.4), (Object) ((2.4 * (Js.sin((Math.PI * 0.5) * (Math.min(1., u_2421 * 1.6))))) + (4. * (Js.sin(Math.PI * (Math.min(1., u_2421)))))), (Object) ((p38.d(a_2419)) + (((((this.pz_3585(this.FIM_2370)) + 5.) - (p39.d(a_2419)))) * (this.ss_3878(-0.2, 1., u_2421)))));
}
final double u_2422 = ((t_2415 - (Js.n(a_2419.get(1.))))) / (((Js.n(b_2420.get(0.))) - (Js.n(a_2419.get(1.)))));
final double r0_2423 = (p40.d(a_2419)) - (this.pb_3584(Js.n(a_2419.get(1.))));
final double r1_2424 = Js.n(b_2420.get(2.));
final Arr Q_2425 = this.SW_2396.map(((Fn) (eu3959, a3959) -> {
final Object s_2426 = Js.arg(a3959, 0);
final Object n_2427 = Js.arg(a3959, 1);
return new Arr((Object) (Js.n(Js.get(s_2426, 0.))), (Object) (Js.n(Js.get(s_2426, 1.))), (Object) ((Js.eq(n_2427, 0.)) ? r0_2423 : ((Js.eq(n_2427, 4.)) ? r1_2424 : (Js.n(Js.get(s_2426, 2.))))));
}));
return new Arr((Object) (x_2417), (Object) (Math.max(0., this.cr_3960(Q_2425, u_2422, 1.))), (Object) ((this.pb_3584(t_2415)) + (this.cr_3960(Q_2425, u_2422, 2.))));
}
}
}
return null;
    }

    double cr_3960(Arr Q_2398, double u_2399, double j_2400) {
double i_2401 = 0.;
while (((i_2401 < (((double) Q_2398.n) - 2.)) && ((Js.n(((Arr) (Q_2398.get(i_2401 + 1.))).get(0.))) <= u_2399))) {
i_2401 = i_2401 + 1.;
}
final Arr a_2402 = (Arr) (Q_2398.get(i_2401));
final Arr b_2403 = (Arr) (Q_2398.get(i_2401 + 1.));
final double d_2404 = (Js.n(b_2403.get(0.))) - (Js.n(a_2402.get(0.)));
final double q_2405 = ((u_2399 - (Js.n(a_2402.get(0.))))) / d_2404;
final Tudo.Ld_Arr_Arr m_2406 = (x_2407, y_2408) -> {
return (((x_2407) != null) && ((y_2408) != null)) ? (((((Js.n(y_2408.get(j_2400))) - (Js.n(x_2407.get(j_2400))))) / (((Js.n(y_2408.get(0.))) - (Js.n(x_2407.get(0.)))))) * d_2404) : 0.;
};
final double m0_2409 = m_2406.c((Arr) (Q_2398.get(i_2401 - 1.)), b_2403);
final double m1_2410 = m_2406.c(a_2402, (Arr) (Q_2398.get(i_2401 + 2.)));
final double q2_2411 = q_2405 * q_2405;
final double q3_2412 = q2_2411 * q_2405;
return (((((((2. * q3_2412) - (3. * q2_2411)) + 1.)) * (Js.n(a_2402.get(j_2400)))) + ((((q3_2412 - (2. * q2_2411)) + q_2405)) * m0_2409)) + ((((3. * q2_2411) - (2. * q3_2412))) * (Js.n(b_2403.get(j_2400))))) + ((q3_2412 - q2_2411) * m1_2410);
    }

    private void inicio0() {
{
this.BL_2369 = 17.07;
this.FIM_2370 = 35.2;
this.VEL_2371 = (0.6 * this.BL_2369) * (Tc.par("corre", 1.));
}
{
this.PASSO_2383 = 0.05;
this.N_2384 = Js.round(this.FIM_2370 / this.PASSO_2383);
this.Zs_2385 = new Arr((Object) (-17.));
}
{
{
double i_2386 = 1.;
for (; (i_2386 <= this.N_2384); i_2386 = i_2386 + 1.) {
this.Zs_2385.push((Object) ((Js.n(this.Zs_2385.get(i_2386 - 1.))) - ((this.vel_3581(this.FIM_2370 - ((i_2386 - 0.5) * this.PASSO_2383))) * this.PASSO_2383)));
}
}
}
{
this.PE_2393 = new Jo(F0, new Arr(new Arr((Object) (-9.), (Object) (5.4), (Object) (-4.6)), new Arr((Object) (10.2), (Object) (11.5), (Object) (6.)), new Arr((Object) (16.6), (Object) (18.), (Object) (7.)), new Arr((Object) (27.4), (Object) (28.8), (Object) (6.)), new Arr((Object) (33.3), (Object) (40.), (Object) (0.))), new Arr(new Arr((Object) (-9.), (Object) (3.6), (Object) (2.4)), new Arr((Object) (7.), (Object) (8.3), (Object) (5.)), new Arr((Object) (13.4), (Object) (14.7), (Object) (6.)), new Arr((Object) (23.8), (Object) (26.), (Object) (7.)), new Arr((Object) (30.4), (Object) (31.7), (Object) (6.))));
}
{
for (String s4184 : Js.nomes(this.PE_2393)) {
final String k_2394 = s4184;
{
final Arr l4185 = (Arr) (Js.get(this.PE_2393, k_2394));
for (int i4185 = 0; i4185 < l4185.n; i4185++) {
final Arr p_2395 = (Arr) (l4185.a[i4185]);
p1.pd(p_2395, (this.pb_3584(Math.max(0., Js.n(p_2395.get(0.))))) + (Js.n(p_2395.get(2.))));
}
}
}
}
{
p3.pd((Arr) (((Arr) (p2.g(this.PE_2393))).get(4.)), (this.pz_3585(this.FIM_2370)) - 6.);
}
{
Js.nada(((Arr) (p4.g(this.PE_2393))).push((Arr) Js.assign(new Arr((Object) (99.), (Object) (99.), (Object) (0.)), new Jo(F1, (Object) (5.)))));
}
{
this.SW_2396 = new Arr(new Arr((Object) (0.), (Object) (0.), (Object) (0.)), new Arr((Object) (0.22), (Object) (6.5), (Object) (-11.5)), new Arr((Object) (0.5), (Object) (8.6), (Object) (-1.)), new Arr((Object) (0.8), (Object) (5.), (Object) (10.5)), new Arr((Object) (1.), (Object) (0.), (Object) (0.)));
}
    }

    private void inicio1() {
{
this.K_2428 = new Arr(new Jo(F2, (Object) (0.), (Object) (11.8), (Object) (-360.), (Object) (-8.), (Object) (2.), (Object) (0.), (Object) (0.), new Arr((Object) (16.), (Object) (-74.)), (Object) (0.), new Arr((Object) (-22.), (Object) (-62.)), (Object) (0.), (Object) (0.), (Object) (0.), new Arr((Object) (-2.5), (Object) (-8.), (Object) (-6.)), new Arr((Object) (2.5), (Object) (-7.), (Object) (5.)), (Object) (1.)), new Jo(F3, (Object) (1.2)), new Jo(F4, (Object) (3.8), "Abaixa", (Object) (8.6), (Object) (16.), (Object) (34.), (Object) (2.), new Arr((Object) (-24.), (Object) (-40.)), (Object) (0.7), new Arr((Object) (44.), (Object) (-36.)), (Object) (0.5)), new Jo(F4, (Object) (6.), "Arranca", (Object) (10.2), (Object) (-14.), (Object) (48.), (Object) (14.), new Arr((Object) (34.), (Object) (-50.)), (Object) (0.6), new Arr((Object) (30.), (Object) (-30.)), (Object) (0.6)), new Jo(F5, (Object) (9.5), (Object) (10.4), (Object) (0.), (Object) (41.), (Object) (14.), new Arr((Object) (18.), (Object) (-56.)), (Object) (0.7), new Arr((Object) (34.), (Object) (-32.)), (Object) (0.6)), new Jo(F6, (Object) (12.6), (Object) (36.), (Object) (10.), (Object) (0.), new Arr((Object) (36.), (Object) (-28.)), (Object) (0.6)), new Jo(F7, (Object) (16.4), "Enrola o escudo", (Object) (9.4), (Object) (-54.), (Object) (24.), (Object) (5.), (Object) (4.), new Arr((Object) (58.), (Object) (-30.)), (Object) (0.5), new Arr((Object) (64.), (Object) (-14.)), (Object) (0.2), (Object) (-366.)), new Jo(F8, (Object) (18.5), "Sai do chão", (Object) (11.), (Object) (-66.), (Object) (12.), (Object) (0.), (Object) (0.), new Arr((Object) (44.), (Object) (-16.)), (Object) (0.8), new Arr((Object) (72.), (Object) (-8.)), (Object) (0.1), (Object) (-326.), (Object) (0.)), new Jo(F9, (Object) (19.5), (Object) (14.4), (Object) (-272.), (Object) (1.), (Object) (1.), (Object) (-66.), (Object) (8.), (Object) (-7.)), new Jo(F10, (Object) (21.2), "Gira no ar", (Object) (16.6), (Object) (-150.), (Object) (1.), (Object) (1.), (Object) (-68.), (Object) (6.), (Object) (-10.), new Arr((Object) (40.), (Object) (-12.)), (Object) (0.9), new Arr((Object) (74.), (Object) (-4.)), (Object) (0.1)), new Jo(F11, (Object) (22.9), (Object) (13.6), (Object) (-36.), (Object) (1.), (Object) (0.4), new Arr((Object) (2.8), (Object) (-11.), (Object) (6.)), new Arr((Object) (-3.), (Object) (-8.4), (Object) (-6.))), new Jo(F12, (Object) (23.9), "Crava o pé", (Object) (9.), (Object) (-8.), (Object) (0.), (Object) (0.), (Object) (-64.), (Object) (20.), (Object) (4.), (Object) (2.), new Arr((Object) (40.), (Object) (-14.)), (Object) (0.6), new Arr((Object) (84.), (Object) (-6.)), (Object) (0.2)), new Jo(F13, (Object) (25.), "Solta o escudo", (Object) (8.4), (Object) (0.), (Object) (4.), (Object) (27.), (Object) (2.), (Object) (4.), new Arr((Object) (64.), (Object) (-18.)), (Object) (0.2), new Arr((Object) (-6.), (Object) (7.)), (Object) (0.), (Object) (1.25)), new Jo(F14, (Object) (26.3), (Object) (8.8), (Object) (54.), (Object) (30.), (Object) (-7.), new Arr((Object) (84.), (Object) (6.)), (Object) (0.), new Arr((Object) (-62.), (Object) (18.)), (Object) (1.1)), new Jo(F15, (Object) (28.2), "O giro vira corrida", (Object) (10.2), (Object) (46.), (Object) (36.), (Object) (-4.), (Object) (10.), new Arr((Object) (62.), (Object) (-14.)), (Object) (0.3), new Arr((Object) (-66.), (Object) (8.)), (Object) (1.)), new Jo(F16, (Object) (30.8), (Object) (10.6), (Object) (2.), (Object) (38.), (Object) (0.), (Object) (12.), new Arr((Object) (24.), (Object) (-52.)), (Object) (0.7), new Arr((Object) (-24.), (Object) (-46.)), (Object) (0.6)), new Jo(F5, (Object) (33.2), (Object) (10.2), (Object) (-32.), (Object) (24.), (Object) (4.), new Arr((Object) (48.), (Object) (-34.)), (Object) (0.8), new Arr((Object) (-28.), (Object) (-24.)), (Object) (0.6)), new Jo(F5, (Object) (this.FIM_2370), (Object) (10.4), (Object) (-58.), (Object) (8.), (Object) (-4.), new Arr((Object) (62.), (Object) (-18.)), (Object) (0.9), new Arr((Object) (-30.), (Object) (-14.)), (Object) (0.5)), new Jo(F3, (Object) (60.)));
}
{
this.C1_2429 = new Arr("h", "yaw", "cy", "lean", "tilt", "hp", "ra", "re", "la", "le", "ar", "sv", "kr", "kl", "xl");
}
{
{
Jo a_2430 = new Jo();
{
final Arr l4186 = this.K_2428;
for (int i4186 = 0; i4186 < l4186.n; i4186++) {
final Jo k_2431 = (Jo) (l4186.a[i4186]);
{
final Arr l4187 = this.C1_2429;
for (int i4187 = 0; i4187 < l4187.n; i4187++) {
final String c_2432 = (String) (l4187.a[i4187]);
if (((Js.get(k_2431, c_2432)) == null)) {
Js.put(k_2431, c_2432, Js.get(a_2430, c_2432));
}
}
}
a_2430 = k_2431;
}
}
}
}
{
this.CT_2453 = (new Arr(Js.junta(Js.esp((((Arr) (p5.g(this.PE_2393))).slice(1.)).map(((Fn) (eu3588, a3588) -> {
final Object p_2454 = Js.arg(a3588, 0);
return new Arr((Object) (Js.n(Js.get(p_2454, 0.))), (Object) (1.));
}))), Js.esp((((Arr) (p6.g(this.PE_2393))).slice(1., -1.)).map(((Fn) (eu3589, a3589) -> {
final Object p_2455 = Js.arg(a3589, 0);
return new Arr((Object) (Js.n(Js.get(p_2455, 0.))), (Object) (-1.));
})))))).sort(((Fn) (eu3590, a3590) -> {
final Object a_2456 = Js.arg(a3590, 0);
final Object b_2457 = Js.arg(a3590, 1);
return (Object) ((Js.n(Js.get(a_2456, 0.))) - (Js.n(Js.get(b_2457, 0.))));
}));
}
{
this.A_2478 = new Arr();
}
{
{
double t_2479 = 0.;
for (; (t_2479 < (this.FIM_2370 - 0.3)); t_2479 = t_2479 + 0.5) {
this.A_2478.push(this.chave_3591(t_2479));
}
}
}
    }

    private void inicio2() {
{
{
final Arr l4188 = this.K_2428;
for (int i4188 = 0; i4188 < l4188.n; i4188++) {
final Jo k_2480 = (Jo) (l4188.a[i4188]);
if ((Js.b((String) (p7.g(k_2480))))) {
Jo m_2481 = (Jo) (this.A_2478.get(0.));
{
final Arr l4189 = this.A_2478;
for (int i4189 = 0; i4189 < l4189.n; i4189++) {
final Jo a_2482 = (Jo) (l4189.a[i4189]);
if (((Math.abs((p8.d(a_2482)) - (p9.d(k_2480)))) < (Math.abs((p10.d(m_2481)) - (p11.d(k_2480)))))) {
m_2481 = a_2482;
}
}
}
Js.nada((String) (p13.p(m_2481, (String) (p12.g(k_2480)))));
}
}
}
}
{
this.ED_2485 = new Arr(new Arr((Object) (0.), new Arr((Object) (0.9), (Object) (0.1), (Object) (0.45))), new Arr((Object) (3.5), new Arr((Object) (0.7), (Object) (0.2), (Object) (0.7))), new Arr((Object) (12.), new Arr((Object) (0.7), (Object) (0.25), (Object) (0.7))), new Arr((Object) (16.), new Arr((Object) (0.15), (Object) (1.), (Object) (0.25))), new Arr((Object) (60.), new Arr((Object) (0.1), (Object) (1.), (Object) (0.2))));
}
{
this.CorreV_2492 = new Jo(F17, this.A_2478, ((Fn) (e_, a_) -> this.ed_3594(Js.n(Js.arg(a_, 0)))), ((Fn) (e_, a_) -> (Object) (this.borda_3595(Js.n(Js.arg(a_, 0))))), ((Fn) (e_, a_) -> (Object) (this.pz_3585(Js.n(Js.arg(a_, 0))))), this.PE_2393, (Object) (18.), (Object) (23.8), (Object) (25.), (Object) (this.BL_2369));
}
    }
}
