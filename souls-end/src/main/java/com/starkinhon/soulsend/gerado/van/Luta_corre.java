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
    double BL_2356 = Double.NaN;
    double FIM_2357 = Double.NaN;
    double VEL_2358 = Double.NaN;
    double PASSO_2370 = Double.NaN;
    double N_2371 = Double.NaN;
    Arr Zs_2372;
    Jo PE_2380;
    Arr SW_2383;
    Arr K_2415;
    Arr C1_2416;
    Arr CT_2440;
    Arr A_2465;
    Arr ED_2472;
    Jo CorreV_2479;

    void liga(Tudo t) {

    }
    void inicia() {
        inicio0();
        inicio1();
        inicio2();
    }


    double vel_3555(double t_2369) {
return ((this.VEL_2358 * (this.ss_3849(3.6, 8.5, t_2369))) * ((1. - ((0.42 * (this.ss_3849(23.2, 24.8, t_2369))) * ((1. - (this.ss_3849(26., 30., t_2369)))))))) * ((1. - (0.2 * (this.ss_3849(33., 35., t_2369)))));
    }

    double pb_3558(double t_2379) {
return this.pz_3559(t_2379 + 0.4);
    }

    double pz_3559(double t_2375) {
final double x_2376 = Math.max(0., Math.min(this.N_2371, (this.FIM_2357 - t_2375) / this.PASSO_2370));
final double i_2377 = Math.min(this.N_2371 - 1., Math.floor(x_2376));
return (Js.n(this.Zs_2372.get(i_2377))) + ((((Js.n(this.Zs_2372.get(i_2377 + 1.))) - (Js.n(this.Zs_2372.get(i_2377))))) * (x_2376 - i_2377));
    }

    Jo chave_3565(double t_2452) {
final Jo k_2453 = new Jo(F18, (Object) (t_2452), "linear", new Arr((Object) (0.), (Object) (this.pz_3559(t_2452))));
{
final Arr l4215 = this.C1_2416;
for (int i4215 = 0; i4215 < l4215.n; i4215++) {
final String c_2454 = (String) (l4215.a[i4215]);
Js.put(k_2453, c_2454, ((Js.get((Jo) (this.K_2415.get(0.)), c_2454)) instanceof Arr) ? (((Arr) (Js.get((Jo) (this.K_2415.get(0.)), c_2454))).map(((Fn) (eu3851, a3851) -> {
final Object __2455 = Js.arg(a3851, 0);
final Object j_2456 = Js.arg(a3851, 1);
return (Object) (this.mono_3852(c_2454, t_2452, j_2456));
}))) : ((Object) (this.mono_3852(c_2454, t_2452, (Object) null))));
}
}
final double w_2457 = ((this.ss_3849(6., 8.5, t_2452)) * ((1. - (this.ss_3849(13.5, 16., t_2452))))) + ((this.ss_3849(28.5, 30., t_2452)) * ((1. - (this.ss_3849(32., 34., t_2452)))));
final Arr d4216 = this.onda_3853(t_2452);
final double s_2458 = Js.n(d4216.get(0.));
final double a_2459 = Js.n(d4216.get(1.));
p15.p(k_2453, Js.soma(p14.g(k_2453), (Object) ((15. * s_2458) * w_2457)));
Js.nada((Arr) (p18.p(k_2453, new Arr((Object) ((Js.n(((Arr) (p16.g(k_2453))).get(0.))) + ((6. * s_2458) * w_2457)), (Object) ((Js.n(((Arr) (p17.g(k_2453))).get(1.))) - ((34. * s_2458) * w_2457))))));
Js.nada(((Arr) (p19.g(k_2453))).put(1., Js.soma(Js.get((Arr) (p19.g(k_2453)), 1.), (Object) ((7. * s_2458) * w_2457))));
p21.pd(k_2453, (Js.n(p20.g(k_2453))) - ((4. * s_2458) * w_2457));
p23.p(k_2453, Js.soma(p22.g(k_2453), (Object) ((0.9 * a_2459) * w_2457)));
p24.pd(k_2453, this.ss_3849(4.6, 6., t_2452));
final double y_2460 = ((p25.d(k_2453)) * Math.PI) / 180.;
final Tudo.LArr_Arr loc_2461 = (f_2462) -> {
final double dx_2463 = Js.n(f_2462.get(0.));
final double dz_2464 = (Js.n(f_2462.get(2.))) - (Js.n(((Arr) (p26.g(k_2453))).get(1.)));
return new Arr((Object) ((dx_2463 * (Js.cos(y_2460))) - (dz_2464 * (Js.sin(y_2460)))), (Object) (Js.n(f_2462.get(1.))), (Object) ((dx_2463 * (Js.sin(y_2460))) + (dz_2464 * (Js.cos(y_2460)))));
};
Js.nada((Arr) (p27.p(k_2453, loc_2461.c(this.pe_3856("r", t_2452)))));
Js.nada((Arr) (p28.p(k_2453, loc_2461.c(this.pe_3856("l", t_2452)))));
return k_2453;
    }

    Arr ed_3568(double t_2474) {
final Js.RD i_2475 = new Js.RD(0.);
while (((i_2475.v < (((double) this.ED_2472.n) - 2.)) && ((Js.n(((Arr) (this.ED_2472.get(i_2475.v + 1.))).get(0.))) <= t_2474))) {
i_2475.v = i_2475.v + 1.;
}
final double u_2476 = this.ss_3849(Js.n(((Arr) (this.ED_2472.get(i_2475.v))).get(0.)), Js.n(((Arr) (this.ED_2472.get(i_2475.v + 1.))).get(0.)), t_2474);
return ((Arr) (((Arr) (this.ED_2472.get(i_2475.v))).get(1.))).map(((Fn) (eu3857, a3857) -> {
final Object x_2477 = Js.arg(a3857, 0);
final Object j_2478 = Js.arg(a3857, 1);
return Js.soma(x_2477, (Object) ((((Js.n(Js.get((Arr) (((Arr) (this.ED_2472.get(i_2475.v + 1.))).get(1.)), j_2478))) - (Js.n(x_2477)))) * u_2476));
}));
    }

    double borda_3569(double t_2471) {
return this.ss_3849(14., 17., t_2471);
    }

    double ss_3849(double a_2365, double b_2366, double x_2367) {
x_2367 = Math.max(0., Math.min(1., (x_2367 - a_2365) / (b_2366 - a_2365)));
return (x_2367 * x_2367) * ((3. - (2. * x_2367)));
    }

    double mono_3852(String c_2421, double t_2422, Object j_2423) {
double i_2424 = 0.;
while (((i_2424 < (((double) this.K_2415.n) - 2.)) && ((p29.d((Jo) (this.K_2415.get(i_2424 + 1.)))) <= t_2422))) {
i_2424 = i_2424 + 1.;
}
final Tudo.Ld_d g_2425 = (n_2426) -> {
return (j_2423 == null) ? (Js.n(Js.get((Jo) (this.K_2415.get(n_2426)), c_2421))) : (Js.n(Js.get((Arr) (Js.get((Jo) (this.K_2415.get(n_2426)), c_2421)), j_2423)));
};
final Jo a_2427 = (Jo) (this.K_2415.get(i_2424));
final Jo b_2428 = (Jo) (this.K_2415.get(i_2424 + 1.));
final double d_2429 = (p30.d(b_2428)) - (p31.d(a_2427));
final double q_2430 = Math.max(0., Math.min(1., ((t_2422 - (p32.d(a_2427)))) / d_2429));
final double s_2431 = (((g_2425.c(i_2424 + 1.)) - (g_2425.c(i_2424)))) / d_2429;
final Tudo.Ld_d inc_2432 = (n_2433) -> {
if (((n_2433 <= 0.) || (n_2433 >= (((double) this.K_2415.n) - 1.)))) {
return 0.;
}
final double x_2434 = (((g_2425.c(n_2433)) - (g_2425.c(n_2433 - 1.)))) / (((p33.d((Jo) (this.K_2415.get(n_2433)))) - (p34.d((Jo) (this.K_2415.get(n_2433 - 1.))))));
final double y_2435 = (((g_2425.c(n_2433 + 1.)) - (g_2425.c(n_2433)))) / (((p35.d((Jo) (this.K_2415.get(n_2433 + 1.)))) - (p36.d((Jo) (this.K_2415.get(n_2433))))));
return ((x_2434 * y_2435) <= 0.) ? 0. : (((2. * x_2434) * y_2435) / (x_2434 + y_2435));
};
final double m0_2436 = (inc_2432.c(i_2424)) * d_2429;
final double m1_2437 = (inc_2432.c(i_2424 + 1.)) * d_2429;
final double q2_2438 = q_2430 * q_2430;
final double q3_2439 = q2_2438 * q_2430;
return (((((((2. * q3_2439) - (3. * q2_2438)) + 1.)) * (g_2425.c(i_2424))) + ((((q3_2439 - (2. * q2_2438)) + q_2430)) * m0_2436)) + ((((3. * q2_2438) - (2. * q3_2439))) * (g_2425.c(i_2424 + 1.)))) + ((q3_2439 - q2_2438) * m1_2437);
    }

    Arr onda_3853(double t_2446) {
double i_2447 = 0.;
while (((i_2447 < (((double) this.CT_2440.n) - 2.)) && ((Js.n(((Arr) (this.CT_2440.get(i_2447 + 1.))).get(0.))) <= t_2446))) {
i_2447 = i_2447 + 1.;
}
final Arr a_2448 = (Arr) (this.CT_2440.get(i_2447));
final Arr b_2449 = (Arr) (this.CT_2440.get(i_2447 + 1.));
final double u_2450 = ((t_2446 - (Js.n(a_2448.get(0.))))) / (((Js.n(b_2449.get(0.))) - (Js.n(a_2448.get(0.)))));
return new Arr((Object) ((Js.n(a_2448.get(1.))) * (Js.cos(Math.PI * u_2450))), (Object) (-(Js.cos((2. * Math.PI) * (u_2450 - 0.12)))));
    }

    Arr pe_3856(String k_2401, double t_2402) {
final Arr L_2403 = (Arr) (Js.get(this.PE_2380, k_2401));
final double x_2404 = (Js.eq(k_2401, "r")) ? (-2.1) : 2.1;
{
double i_2405 = 0.;
for (; (i_2405 < ((double) L_2403.n)); i_2405 = i_2405 + 1.) {
final Arr a_2406 = (Arr) (L_2403.get(i_2405));
final Arr b_2407 = (Arr) (L_2403.get(i_2405 + 1.));
if (((t_2402 <= (Js.n(a_2406.get(1.)))) || !(((b_2407) != null)))) {
return new Arr((Object) (x_2404 * (((Js.b(i_2405)) ? 1. : 1.5))), (Object) (0.), (Object) (p37.d(a_2406)));
}
if ((t_2402 < (Js.n(b_2407.get(0.))))) {
if (((Js.n(b_2407.get(0.))) > 90.)) {
final double u_2408 = ((t_2402 - (Js.n(a_2406.get(1.))))) / ((this.FIM_2357 - (Js.n(a_2406.get(1.)))));
return new Arr((Object) (x_2404 * 1.4), (Object) ((2.4 * (Js.sin((Math.PI * 0.5) * (Math.min(1., u_2408 * 1.6))))) + (4. * (Js.sin(Math.PI * (Math.min(1., u_2408)))))), (Object) ((p38.d(a_2406)) + (((((this.pz_3559(this.FIM_2357)) + 5.) - (p39.d(a_2406)))) * (this.ss_3849(-0.2, 1., u_2408)))));
}
final double u_2409 = ((t_2402 - (Js.n(a_2406.get(1.))))) / (((Js.n(b_2407.get(0.))) - (Js.n(a_2406.get(1.)))));
final double r0_2410 = (p40.d(a_2406)) - (this.pb_3558(Js.n(a_2406.get(1.))));
final double r1_2411 = Js.n(b_2407.get(2.));
final Arr Q_2412 = this.SW_2383.map(((Fn) (eu3928, a3928) -> {
final Object s_2413 = Js.arg(a3928, 0);
final Object n_2414 = Js.arg(a3928, 1);
return new Arr((Object) (Js.n(Js.get(s_2413, 0.))), (Object) (Js.n(Js.get(s_2413, 1.))), (Object) ((Js.eq(n_2414, 0.)) ? r0_2410 : ((Js.eq(n_2414, 4.)) ? r1_2411 : (Js.n(Js.get(s_2413, 2.))))));
}));
return new Arr((Object) (x_2404), (Object) (Math.max(0., this.cr_3929(Q_2412, u_2409, 1.))), (Object) ((this.pb_3558(t_2402)) + (this.cr_3929(Q_2412, u_2409, 2.))));
}
}
}
return null;
    }

    double cr_3929(Arr Q_2385, double u_2386, double j_2387) {
double i_2388 = 0.;
while (((i_2388 < (((double) Q_2385.n) - 2.)) && ((Js.n(((Arr) (Q_2385.get(i_2388 + 1.))).get(0.))) <= u_2386))) {
i_2388 = i_2388 + 1.;
}
final Arr a_2389 = (Arr) (Q_2385.get(i_2388));
final Arr b_2390 = (Arr) (Q_2385.get(i_2388 + 1.));
final double d_2391 = (Js.n(b_2390.get(0.))) - (Js.n(a_2389.get(0.)));
final double q_2392 = ((u_2386 - (Js.n(a_2389.get(0.))))) / d_2391;
final Tudo.Ld_Arr_Arr m_2393 = (x_2394, y_2395) -> {
return (((x_2394) != null) && ((y_2395) != null)) ? (((((Js.n(y_2395.get(j_2387))) - (Js.n(x_2394.get(j_2387))))) / (((Js.n(y_2395.get(0.))) - (Js.n(x_2394.get(0.)))))) * d_2391) : 0.;
};
final double m0_2396 = m_2393.c((Arr) (Q_2385.get(i_2388 - 1.)), b_2390);
final double m1_2397 = m_2393.c(a_2389, (Arr) (Q_2385.get(i_2388 + 2.)));
final double q2_2398 = q_2392 * q_2392;
final double q3_2399 = q2_2398 * q_2392;
return (((((((2. * q3_2399) - (3. * q2_2398)) + 1.)) * (Js.n(a_2389.get(j_2387)))) + ((((q3_2399 - (2. * q2_2398)) + q_2392)) * m0_2396)) + ((((3. * q2_2398) - (2. * q3_2399))) * (Js.n(b_2390.get(j_2387))))) + ((q3_2399 - q2_2398) * m1_2397);
    }

    private void inicio0() {
{
this.BL_2356 = 17.07;
this.FIM_2357 = 35.2;
this.VEL_2358 = 0.6 * this.BL_2356;
}
{
this.PASSO_2370 = 0.05;
this.N_2371 = Js.round(this.FIM_2357 / this.PASSO_2370);
this.Zs_2372 = new Arr((Object) (-17.));
}
{
{
double i_2373 = 1.;
for (; (i_2373 <= this.N_2371); i_2373 = i_2373 + 1.) {
this.Zs_2372.push((Object) ((Js.n(this.Zs_2372.get(i_2373 - 1.))) - ((this.vel_3555(this.FIM_2357 - ((i_2373 - 0.5) * this.PASSO_2370))) * this.PASSO_2370)));
}
}
}
{
this.PE_2380 = new Jo(F0, new Arr(new Arr((Object) (-9.), (Object) (5.4), (Object) (-4.6)), new Arr((Object) (10.2), (Object) (11.5), (Object) (6.)), new Arr((Object) (16.6), (Object) (18.), (Object) (7.)), new Arr((Object) (27.4), (Object) (28.8), (Object) (6.)), new Arr((Object) (33.3), (Object) (40.), (Object) (0.))), new Arr(new Arr((Object) (-9.), (Object) (3.6), (Object) (2.4)), new Arr((Object) (7.), (Object) (8.3), (Object) (5.)), new Arr((Object) (13.4), (Object) (14.7), (Object) (6.)), new Arr((Object) (23.8), (Object) (26.), (Object) (7.)), new Arr((Object) (30.4), (Object) (31.7), (Object) (6.))));
}
{
for (String s4153 : Js.nomes(this.PE_2380)) {
final String k_2381 = s4153;
{
final Arr l4154 = (Arr) (Js.get(this.PE_2380, k_2381));
for (int i4154 = 0; i4154 < l4154.n; i4154++) {
final Arr p_2382 = (Arr) (l4154.a[i4154]);
p1.pd(p_2382, (this.pb_3558(Math.max(0., Js.n(p_2382.get(0.))))) + (Js.n(p_2382.get(2.))));
}
}
}
}
{
p3.pd((Arr) (((Arr) (p2.g(this.PE_2380))).get(4.)), (this.pz_3559(this.FIM_2357)) - 6.);
}
{
Js.nada(((Arr) (p4.g(this.PE_2380))).push((Arr) Js.assign(new Arr((Object) (99.), (Object) (99.), (Object) (0.)), new Jo(F1, (Object) (5.)))));
}
{
this.SW_2383 = new Arr(new Arr((Object) (0.), (Object) (0.), (Object) (0.)), new Arr((Object) (0.22), (Object) (6.5), (Object) (-11.5)), new Arr((Object) (0.5), (Object) (8.6), (Object) (-1.)), new Arr((Object) (0.8), (Object) (5.), (Object) (10.5)), new Arr((Object) (1.), (Object) (0.), (Object) (0.)));
}
    }

    private void inicio1() {
{
this.K_2415 = new Arr(new Jo(F2, (Object) (0.), (Object) (11.8), (Object) (-360.), (Object) (-8.), (Object) (2.), (Object) (0.), (Object) (0.), new Arr((Object) (16.), (Object) (-74.)), (Object) (0.), new Arr((Object) (-22.), (Object) (-62.)), (Object) (0.), (Object) (0.), (Object) (0.), new Arr((Object) (-2.5), (Object) (-8.), (Object) (-6.)), new Arr((Object) (2.5), (Object) (-7.), (Object) (5.)), (Object) (1.)), new Jo(F3, (Object) (1.2)), new Jo(F4, (Object) (3.8), "Abaixa", (Object) (8.6), (Object) (16.), (Object) (34.), (Object) (2.), new Arr((Object) (-24.), (Object) (-40.)), (Object) (0.7), new Arr((Object) (44.), (Object) (-36.)), (Object) (0.5)), new Jo(F4, (Object) (6.), "Arranca", (Object) (10.2), (Object) (-14.), (Object) (48.), (Object) (14.), new Arr((Object) (34.), (Object) (-50.)), (Object) (0.6), new Arr((Object) (30.), (Object) (-30.)), (Object) (0.6)), new Jo(F5, (Object) (9.5), (Object) (10.4), (Object) (0.), (Object) (41.), (Object) (14.), new Arr((Object) (18.), (Object) (-56.)), (Object) (0.7), new Arr((Object) (34.), (Object) (-32.)), (Object) (0.6)), new Jo(F6, (Object) (12.6), (Object) (36.), (Object) (10.), (Object) (0.), new Arr((Object) (36.), (Object) (-28.)), (Object) (0.6)), new Jo(F7, (Object) (16.4), "Enrola o escudo", (Object) (9.4), (Object) (-54.), (Object) (24.), (Object) (5.), (Object) (4.), new Arr((Object) (58.), (Object) (-30.)), (Object) (0.5), new Arr((Object) (64.), (Object) (-14.)), (Object) (0.2), (Object) (-366.)), new Jo(F8, (Object) (18.5), "Sai do chão", (Object) (11.), (Object) (-66.), (Object) (12.), (Object) (0.), (Object) (0.), new Arr((Object) (44.), (Object) (-16.)), (Object) (0.8), new Arr((Object) (72.), (Object) (-8.)), (Object) (0.1), (Object) (-326.), (Object) (0.)), new Jo(F9, (Object) (19.5), (Object) (14.4), (Object) (-272.), (Object) (1.), (Object) (1.), (Object) (-66.), (Object) (8.), (Object) (-7.)), new Jo(F10, (Object) (21.2), "Gira no ar", (Object) (16.6), (Object) (-150.), (Object) (1.), (Object) (1.), (Object) (-68.), (Object) (6.), (Object) (-10.), new Arr((Object) (40.), (Object) (-12.)), (Object) (0.9), new Arr((Object) (74.), (Object) (-4.)), (Object) (0.1)), new Jo(F11, (Object) (22.9), (Object) (13.6), (Object) (-36.), (Object) (1.), (Object) (0.4), new Arr((Object) (2.8), (Object) (-11.), (Object) (6.)), new Arr((Object) (-3.), (Object) (-8.4), (Object) (-6.))), new Jo(F12, (Object) (23.9), "Crava o pé", (Object) (9.), (Object) (-8.), (Object) (0.), (Object) (0.), (Object) (-64.), (Object) (20.), (Object) (4.), (Object) (2.), new Arr((Object) (40.), (Object) (-14.)), (Object) (0.6), new Arr((Object) (84.), (Object) (-6.)), (Object) (0.2)), new Jo(F13, (Object) (25.), "Solta o escudo", (Object) (8.4), (Object) (0.), (Object) (4.), (Object) (27.), (Object) (2.), (Object) (4.), new Arr((Object) (64.), (Object) (-18.)), (Object) (0.2), new Arr((Object) (-6.), (Object) (7.)), (Object) (0.), (Object) (1.25)), new Jo(F14, (Object) (26.3), (Object) (8.8), (Object) (54.), (Object) (30.), (Object) (-7.), new Arr((Object) (84.), (Object) (6.)), (Object) (0.), new Arr((Object) (-62.), (Object) (18.)), (Object) (1.1)), new Jo(F15, (Object) (28.2), "O giro vira corrida", (Object) (10.2), (Object) (46.), (Object) (36.), (Object) (-4.), (Object) (10.), new Arr((Object) (62.), (Object) (-14.)), (Object) (0.3), new Arr((Object) (-66.), (Object) (8.)), (Object) (1.)), new Jo(F16, (Object) (30.8), (Object) (10.6), (Object) (2.), (Object) (38.), (Object) (0.), (Object) (12.), new Arr((Object) (24.), (Object) (-52.)), (Object) (0.7), new Arr((Object) (-24.), (Object) (-46.)), (Object) (0.6)), new Jo(F5, (Object) (33.2), (Object) (10.2), (Object) (-32.), (Object) (24.), (Object) (4.), new Arr((Object) (48.), (Object) (-34.)), (Object) (0.8), new Arr((Object) (-28.), (Object) (-24.)), (Object) (0.6)), new Jo(F5, (Object) (this.FIM_2357), (Object) (10.4), (Object) (-58.), (Object) (8.), (Object) (-4.), new Arr((Object) (62.), (Object) (-18.)), (Object) (0.9), new Arr((Object) (-30.), (Object) (-14.)), (Object) (0.5)), new Jo(F3, (Object) (60.)));
}
{
this.C1_2416 = new Arr("h", "yaw", "cy", "lean", "tilt", "hp", "ra", "re", "la", "le", "ar", "sv", "kr", "kl", "xl");
}
{
{
Jo a_2417 = new Jo();
{
final Arr l4155 = this.K_2415;
for (int i4155 = 0; i4155 < l4155.n; i4155++) {
final Jo k_2418 = (Jo) (l4155.a[i4155]);
{
final Arr l4156 = this.C1_2416;
for (int i4156 = 0; i4156 < l4156.n; i4156++) {
final String c_2419 = (String) (l4156.a[i4156]);
if (((Js.get(k_2418, c_2419)) == null)) {
Js.put(k_2418, c_2419, Js.get(a_2417, c_2419));
}
}
}
a_2417 = k_2418;
}
}
}
}
{
this.CT_2440 = (new Arr(Js.junta(Js.esp((((Arr) (p5.g(this.PE_2380))).slice(1.)).map(((Fn) (eu3562, a3562) -> {
final Object p_2441 = Js.arg(a3562, 0);
return new Arr((Object) (Js.n(Js.get(p_2441, 0.))), (Object) (1.));
}))), Js.esp((((Arr) (p6.g(this.PE_2380))).slice(1., -1.)).map(((Fn) (eu3563, a3563) -> {
final Object p_2442 = Js.arg(a3563, 0);
return new Arr((Object) (Js.n(Js.get(p_2442, 0.))), (Object) (-1.));
})))))).sort(((Fn) (eu3564, a3564) -> {
final Object a_2443 = Js.arg(a3564, 0);
final Object b_2444 = Js.arg(a3564, 1);
return (Object) ((Js.n(Js.get(a_2443, 0.))) - (Js.n(Js.get(b_2444, 0.))));
}));
}
{
this.A_2465 = new Arr();
}
{
{
double t_2466 = 0.;
for (; (t_2466 < (this.FIM_2357 - 0.3)); t_2466 = t_2466 + 0.5) {
this.A_2465.push(this.chave_3565(t_2466));
}
}
}
    }

    private void inicio2() {
{
{
final Arr l4157 = this.K_2415;
for (int i4157 = 0; i4157 < l4157.n; i4157++) {
final Jo k_2467 = (Jo) (l4157.a[i4157]);
if ((Js.b((String) (p7.g(k_2467))))) {
Jo m_2468 = (Jo) (this.A_2465.get(0.));
{
final Arr l4158 = this.A_2465;
for (int i4158 = 0; i4158 < l4158.n; i4158++) {
final Jo a_2469 = (Jo) (l4158.a[i4158]);
if (((Math.abs((p8.d(a_2469)) - (p9.d(k_2467)))) < (Math.abs((p10.d(m_2468)) - (p11.d(k_2467)))))) {
m_2468 = a_2469;
}
}
}
Js.nada((String) (p13.p(m_2468, (String) (p12.g(k_2467)))));
}
}
}
}
{
this.ED_2472 = new Arr(new Arr((Object) (0.), new Arr((Object) (0.9), (Object) (0.1), (Object) (0.45))), new Arr((Object) (3.5), new Arr((Object) (0.7), (Object) (0.2), (Object) (0.7))), new Arr((Object) (12.), new Arr((Object) (0.7), (Object) (0.25), (Object) (0.7))), new Arr((Object) (16.), new Arr((Object) (0.15), (Object) (1.), (Object) (0.25))), new Arr((Object) (60.), new Arr((Object) (0.1), (Object) (1.), (Object) (0.2))));
}
{
this.CorreV_2479 = new Jo(F17, this.A_2465, ((Fn) (e_, a_) -> this.ed_3568(Js.n(Js.arg(a_, 0)))), ((Fn) (e_, a_) -> (Object) (this.borda_3569(Js.n(Js.arg(a_, 0))))), ((Fn) (e_, a_) -> (Object) (this.pz_3559(Js.n(Js.arg(a_, 0))))), this.PE_2380, (Object) (18.), (Object) (23.8), (Object) (25.), (Object) (this.BL_2356));
}
    }
}
