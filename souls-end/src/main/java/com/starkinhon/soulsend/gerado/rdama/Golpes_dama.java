// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.rdama;

import com.starkinhon.poderes.teatro.*;

@SuppressWarnings({"unused", "RedundantCast", "unchecked"})
public final class Golpes_dama {
    Golpes_pecas m_golpes_pecas;
    Golpes_vidro m_golpes_vidro;
    Palco m_palco;
    Fx m_fx;
    Cena m_cena;
    Golpes_glsl m_golpes_glsl;
    Rig m_rig;
    Comum m_comum;
    private static final Ps p1 = new Ps("v");
    private static final Ps p2 = new Ps("TAU");
    private static final Ps p3 = new Ps("su");
    private static final Ps p4 = new Ps("cl");
    private static final Ps p5 = new Ps("mx");
    private static final Ps p6 = new Ps("g");
    private static final Ps p7 = new Ps("position");
    private static final Ps p8 = new Ps("position");
    private static final Ps p9 = new Ps("q");
    private static final Ps p10 = new Ps("q");
    private static final Ps p11 = new Ps("m");
    private static final Ps p12 = new Ps("m");
    private static final Ps p13 = new Ps("m");
    private static final Ps p14 = new Ps("q");
    private static final Ps p15 = new Ps("uSumC");
    private static final Ps p16 = new Ps("value");
    private static final Ps p17 = new Ps("P");
    private static final Ps p18 = new Ps("body");
    private static final Ps p19 = new Ps("localToWorld");
    private static final Ps p20 = new Ps("localToWorld");
    private static final Ps p21 = new Ps("sub");
    private static final Ps p22 = new Ps("normalize");
    private static final Ps p23 = new Ps("localToWorld");
    private static final Ps p24 = new Ps("sub");
    private static final Ps p25 = new Ps("setY");
    private static final Ps p26 = new Ps("normalize");
    private static final Ps p27 = new Ps("z");
    private static final Ps p28 = new Ps("x");
    private static final Ps p29 = new Ps("g");
    private static final Ps p30 = new Ps("attributes");
    private static final Ps p31 = new Ps("position");
    private static final Ps p32 = new Ps("array");
    private static final Ps p33 = new Ps("P");
    private static final Ps p34 = new Ps("localToWorld");
    private static final Ps p35 = new Ps("P");
    private static final Ps p36 = new Ps("localToWorld");
    private static final Ps p37 = new Ps("clone");
    private static final Ps p38 = new Ps("addScaledVector");
    private static final Ps p39 = new Ps("y");
    private static final Ps p40 = new Ps("y");
    private static final Ps p41 = new Ps("addScaledVector");
    private static final Ps p42 = new Ps("y");
    private static final Ps p43 = new Ps("y");
    private static final Ps p44 = new Ps("y");
    private static final Ps p45 = new Ps("y");
    private static final Ps p46 = new Ps("clone");
    private static final Ps p47 = new Ps("lerp");
    private static final Ps p48 = new Ps("clone");
    private static final Ps p49 = new Ps("multiplyScalar");
    private static final Ps p50 = new Ps("addScaledVector");
    private static final Ps p51 = new Ps("x");
    private static final Ps p52 = new Ps("x");
    private static final Ps p53 = new Ps("z");
    private static final Ps p54 = new Ps("z");
    private static final Ps p55 = new Ps("x");
    private static final Ps p56 = new Ps("z");
    private static final Ps p57 = new Ps("z");
    private static final Ps p58 = new Ps("x");
    private static final Ps p59 = new Ps("x");
    private static final Ps p60 = new Ps("x");
    private static final Ps p61 = new Ps("g");
    private static final Ps p62 = new Ps("position");
    private static final Ps p63 = new Ps("y");
    private static final Ps p64 = new Ps("y");
    private static final Ps p65 = new Ps("z");
    private static final Ps p66 = new Ps("z");
    private static final Ps p67 = new Ps("g");
    private static final Ps p68 = new Ps("attributes");
    private static final Ps p69 = new Ps("position");
    private static final Ps p70 = new Ps("needsUpdate");
    private static final Ps p71 = new Ps("g");
    private static final Ps p72 = new Ps("computeVertexNormals");
    private static final Ps p73 = new Ps("ceuD");
    private static final Ps p74 = new Ps("ceuD");
    private static final Ps p75 = new Ps("saia");
    private static final Ps p76 = new Ps("corpo");
    private static final Ps p77 = new Ps("m");
    private static final Ps p78 = new Ps("uRim");
    private static final Ps p79 = new Ps("value");
    private static final Ps p80 = new Ps("s");
    private static final Ps p81 = new Ps("x");
    private static final Ps p82 = new Ps("y");
    private static final Ps p83 = new Ps("z");
    private static final Ps p84 = new Ps("yaw");
    private static final Ps p85 = new Ps("vento");
    private static final Ps p86 = new Ps("sobe");
    private static final Ps p87 = new Ps("sum");
    private static final Ps p88 = new Ps("res");
    private static final Ps p89 = new Ps("abre");
    private static final Ps p90 = new Ps("g");
    private static final Ps p91 = new Ps("m");
    private static final Ps p92 = new Ps("uSum");
    private static final Ps p93 = new Ps("value");
    private static final Ps p94 = new Ps("saia");
    private static final Ps p95 = new Ps("em");
    private static final Ps p96 = new Ps("corpo");
    private static final Ps p97 = new Ps("em");
    private static final Ps p98 = new Ps("vol");
    private static final Ps p99 = new Ps("uOuro");
    private static final Ps p100 = new Ps("value");
    private static final Ps p101 = new Ps("uCorL");
    private static final Ps p102 = new Ps("value");
    private static final Ps p103 = new Ps("uCorL2");
    private static final Ps p104 = new Ps("value");
    private static final Ps p105 = new Ps("uAmb");
    private static final Ps p106 = new Ps("value");
    private static final Ps p107 = new Ps("uFogE");
    private static final Ps p108 = new Ps("value");
    private static final Ps p109 = new Ps("uOndaC");
    private static final Ps p110 = new Ps("value");
    private static final Ps p111 = new Ps("uQ1");
    private static final Ps p112 = new Ps("value");
    private static final Ps p113 = new Ps("uQ2");
    private static final Ps p114 = new Ps("value");
    private static final Ps p115 = new Ps("uDes");
    private static final Ps p116 = new Ps("value");
    private static final Ps p117 = new Ps("uAceso");
    private static final Ps p118 = new Ps("value");
    private static final Forma F0 = Forma.de("uSumC");
    private static final Forma F1 = Forma.de("value");
    private static final Forma F2 = Forma.de("vertexShader", "fragmentShader", "uniforms", "side");
    private static final Forma F3 = Forma.de("ra", "la", "re", "le", "hip", "fr", "fl", "lean", "cy", "hp");
    private static final Forma F4 = Forma.de("Saia", "Dama", "PAR", "voa", "extra", "stand", "lugar", "ceuU", "comum");
    private static final Forma F5 = Forma.de("dono", "skin", "braco", "soNovo", "mapa", "ceu", "ceuD", "vol", "fog", "redondo");
    private static final Forma F6 = Forma.de("uCe", "uFla");
    Jo C_2592;
    Jo V_2593;
    double TAU_2595 = Double.NaN;
    String panoV_2607;
    double SA_2608 = Double.NaN;
    double SB_2609 = Double.NaN;
    Classe Saia_2612;
    String ceuD_2654;
    String ceuA_2655;
    Classe Dama_2659;
    Jo PAR_2673;
    Jo Da_2692;

    void liga(Tudo t) {
        m_golpes_pecas = t.golpes_pecas;
        m_golpes_vidro = t.golpes_vidro;
        m_palco = t.palco;
        m_fx = t.fx;
        m_cena = t.cena;
        m_golpes_glsl = t.golpes_glsl;
        m_rig = t.rig;
        m_comum = t.comum;
    }
    void inicia() {
        inicio0();
        inicio1();
        inicio2();
    }

    private static final class Q4796 {
        Object eu_;
        Object b_2620;
        Object t_2621;
        Object f_2622;
        Object sum_2623;
        double abre_2624;
        Object B_2625;
        double S_2626;
        Object O_2627;
        Object up_2628;
        Object fr_2629;
        V3 la_2630;
        Object p_2631;
        double L_2632;
        Arr pernas_2633;
    }

    Object saiaF_4795(Object Z_2611) {
return (this.m_golpes_pecas.Cla_2007) != null ? ((this.m_golpes_glsl.BASE_1936 + this.m_fx.LUZ_507) + ("uniform float uSumC; in vec2 vP; in vec3 vN,vW; out vec4 o; void main(){ float d=vW.y-uSumC+(texture(uN3,vW*.55+vec3(0.,uT*.3,0.)).r-.5)*.22; if(d<0.) discard; vec2 px=floor(vec2(vP.x*46.,vP.y*13.)); float dente=step(.5,fract(px.x/4.))*1.; if(px.y>11.5&&dente>.5) discard; vec3 n=normalize(vN); if(!gl_FrontFacing) n=-n; float h=h1(vec3(px,2.)); vec3 b=vec3(.91,.90,.88)*(.94+.08*h); if(!gl_FrontFacing) b=vec3(.20,.20,.44)*(.9+.2*h); else { if(px.y>=10.) b=vec3(.17,.17,.41)*(.92+.16*h); if(px.y==9.) b=vec3(.76,.84,.90); if(px.x<2.||px.x>43.) b=vec3(.78,.84,.90); if(px.y>=10.&&mod(px.x+px.y*2.,6.)<1.) b=vec3(.45,.80,.95); if(mod(px.x,9.)<1.&&px.y<9.) b*=.90; }\n float face=.76+.24*n.y+.06*abs(n.z); vec3 c=ilumina(b,vW,n,face*(.72+.28*ss(0.,.3,vP.y)),1.,.25); c+=b*(.30*uDark)*face; { float b=exp(-d*13.)*step(-50.,uSumC); c=mix(c,mix(vec3(.22,.72,1.15),vec3(1.05,1.5,1.7),ss(.62,.95,b)),b*.92); } o=vec4(neblina(c,vW,.25),1.); }")) : this.m_golpes_pecas.Cla_2007;
    }

    V3 voa_4802(Jo b_2675, V3 p0_2676, V3 imp_2677, double q_2678, double f_2679, double up_2680) {
final V3 a_2681 = this.m_palco.joga_4541(p0_2676, imp_2677, q_2678, (Object) (f_2679), (Object) (up_2680));
this.m_palco.pose_4554(b_2675, this.m_rig.solve_4511(this.m_palco.pVoa_733, q_2678 * 20.));
this.m_palco.poe_4553(b_2675, a_2681.x, a_2681.y, a_2681.z, Js.atan2(imp_2677.x - a_2681.x, imp_2677.z - a_2681.z));
return a_2681;
    }

    Arr extra_4803(double n_2683, Object L_2684p, Object w_2685p) {
final String L_2684 = L_2684p == null ? ("rival") : ((String) (L_2684p));
final double w_2685 = w_2685p == null ? 4. : (Js.n(w_2685p));
final Tex t_2686 = this.m_golpes_pecas.pele_4753(L_2684);
final Arr r_2687 = new Arr();
{
double i_2688 = 0.;
for (; (i_2688 < n_2683); i_2688 = i_2688 + 1.) {
r_2687.push(this.m_palco.gente_4542(t_2686, w_2685, (Object) (true)));
}
}
return r_2687;
    }

    Jo stand_4804(double t_2690, double i_2691) {
return (new Jo().copiaDe(this.m_comum.PARADO_282).com("hip", new Arr((Object) (0.), (Object) (11.8 - (0.12 * (Js.sin((t_2690 * 2.) + i_2691)))), (Object) (0.))).com("fr", new Arr((Object) (-2.6), (Object) (0.), (Object) (-1.4))).com("fl", new Arr((Object) (2.6), (Object) (0.), (Object) (2.))).com("lean", (Object) (6.)).com("ra", new Arr((Object) (24.), (Object) ((-52.) + (2. * (Js.sin((t_2690 * 2.) + i_2691)))))).com("la", new Arr((Object) (-26.), (Object) ((-46.) + (2. * (Js.sin(((t_2690 * 2.) + i_2691) + 1.)))))).com("re", (Object) (0.4)).com("le", (Object) (0.4)));
    }

    Object lugar_4805(Jo U_2658) {
p100.pd((Jo) (p99.g(U_2658)), 0.);
Js.nada(((Co) (p102.g((Jo) (p101.g(U_2658))))).setRGB(0.36, 0.78, 1.15));
Js.nada(((Co) (p104.g((Jo) (p103.g(U_2658))))).setRGB(1.2, 0.55, 0.16));
Js.nada(((Co) (p106.g((Jo) (p105.g(U_2658))))).setRGB(0.34, 0.38, 0.58));
Js.nada(((Co) (p108.g((Jo) (p107.g(U_2658))))).setRGB(0.085, 0.125, 0.24));
Js.nada(((Co) (p110.g((Jo) (p109.g(U_2658))))).setRGB(0.45, 0.95, 1.2));
Js.nada(((Co) (p112.g((Jo) (p111.g(U_2658))))).setRGB(0.05, 0.3, 0.7));
Js.nada(((Co) (p114.g((Jo) (p113.g(U_2658))))).setRGB(0.7, 1.2, 1.4));
p116.pd((Jo) (p115.g(U_2658)), 0.22);
p118.pd((Jo) (p117.g(U_2658)), 0.);
return null;
    }

    Jo ceuU_4806() {
return (new Jo(F6, new Jo(F1, new V4(0., 20., 0., 0.)), new Jo(F1, new V4(0., 0., 1., 0.))));
    }

    private Object em_4796_1(final Q4796 q4796) {

Js.nada(((Mesh) (p12.g(q4796.eu_))).visible = false);
if ((((Mesh) (p13.g(q4796.eu_))) != null)) {
return null;
}
p16.p(p15.g(p14.g(q4796.eu_)), q4796.sum_2623);
q4796.B_2625 = p18.g(p17.g(q4796.b_2620));
q4796.S_2626 = this.m_cena.S_376;
q4796.O_2627 = p19.c(q4796.B_2625, this.m_golpes_pecas.v_4674(0., -8.6, 0.));
q4796.up_2628 = p22.c(p21.c(p20.c(q4796.B_2625, this.m_golpes_pecas.v_4674(0., -7.6, 0.)), q4796.O_2627));
q4796.fr_2629 = p26.c(p25.c(p24.c(p23.c(q4796.B_2625, this.m_golpes_pecas.v_4674(0., -8.6, 8.)), q4796.O_2627), (Object) (0.)));
q4796.la_2630 = this.m_golpes_pecas.v_4674(Js.n(p27.g(q4796.fr_2629)), 0., -(Js.n(p28.g(q4796.fr_2629))));
q4796.p_2631 = p32.g(p31.g(p30.g(p29.g(q4796.eu_))));
q4796.L_2632 = 0.66;
q4796.pernas_2633 = (new Arr("legR", "legL")).map(((Fn) (eu4797, a4797) -> {
final Object k_2634 = Js.arg(a4797, 0);
return new Arr(p34.c(Js.get(p33.g(q4796.b_2620), k_2634), this.m_golpes_pecas.v_4674(0., 0., 0.)), p36.c(Js.get(p35.g(q4796.b_2620), k_2634), this.m_golpes_pecas.v_4674(0., -12., 0.)));
}));
return Js.SEGUE;
    }

    private Object em_4796_2(final Q4796 q4796) {

{
double j_2635 = 0.;
for (; (j_2635 <= this.SB_2609); j_2635 = j_2635 + 1.) {
final double w_2636 = j_2635 / this.SB_2609;
final Object c_2637 = p38.c(p37.c(q4796.O_2627), q4796.up_2628, (Object) (((-w_2636) * q4796.L_2632) * 0.35));
p40.pd(c_2637, (Js.n(p39.g(c_2637))) - ((w_2636 * q4796.L_2632) * 0.65));
p41.c(c_2637, q4796.fr_2629, (Object) ((((-0.5) * (Js.n(q4796.f_2622))) * w_2636) * w_2636));
final Arr pts_2638 = q4796.pernas_2633.map(((Fn) (eu4798, a4798) -> {
final Object a4798_0 = Js.arg(a4798, 0);
final Object a_2639 = Js.get(a4798_0, 0.);
final Object z_2640 = Js.get(a4798_0, 1.);
final double k_2641 = this.m_palco.cl_4546((((Js.n(p42.g(a_2639))) - (Js.n(p43.g(c_2637))))) / (Math.max(0.05, (Js.n(p44.g(a_2639))) - (Js.n(p45.g(z_2640))))), (Object) null, (Object) null);
return p47.c(p46.c(a_2639), z_2640, (Object) (k_2641));
}));
{
double i_2642 = 0.;
for (; (i_2642 <= this.SA_2608); i_2642 = i_2642 + 1.) {
final double a_2643 = (((((i_2642 / this.SA_2608) * 2.) - 1.)) * (((Math.PI - 0.42) - ((0.25 * q4796.abre_2624) * w_2636)))) + Math.PI;
final Object h_2644 = p50.c(p49.c(p48.c(q4796.fr_2629), (Object) (Js.cos(a_2643))), q4796.la_2630, (Object) (Js.sin(a_2643)));
final double e_2645 = 1. / (Js.pow((Js.pow((Math.abs(Js.cos(a_2643))) / 0.16, 3.)) + (Js.pow((Math.abs(Js.sin(a_2643))) / 0.272, 3.)), 1. / 3.));
double r_2646 = ((e_2645 + (w_2636 * ((0.13 + (0.16 * q4796.abre_2624))))) + ((0.022 * (Js.sin((a_2643 * 9.) + (w_2636 * 2.)))) * w_2636)) + (((0.03 * (Js.sin(((a_2643 * 3.) - ((Js.n(q4796.t_2621)) * 3.1)) + (w_2636 * 4.)))) * w_2636) * ((1. + (2. * (Js.n(q4796.f_2622))))));
{
final Arr l5616 = pts_2638;
for (int i5616 = 0; i5616 < l5616.n; i5616++) {
final Object q_2647 = l5616.a[i5616];
final double dx_2648 = (Js.n(p51.g(q_2647))) - (Js.n(p52.g(c_2637)));
final double dz_2649 = (Js.n(p53.g(q_2647))) - (Js.n(p54.g(c_2637)));
final double al_2650 = (dx_2648 * (Js.n(p55.g(h_2644)))) + (dz_2649 * (Js.n(p56.g(h_2644))));
final double pe_2651 = Math.abs((dx_2648 * (Js.n(p57.g(h_2644)))) - (dz_2649 * (Js.n(p58.g(h_2644)))));
r_2646 = Math.max(r_2646, (al_2650 + 0.165) - (pe_2651 * 0.35));
}
}
final double k_2652 = (((j_2635 * (this.SA_2608 + 1.)) + i_2642)) * 3.;
final double lev_2653 = ((q4796.abre_2624 * 0.12) * w_2636) * w_2636;
Js.put(q4796.p_2631, k_2652, Js.soma(p59.g(c_2637), (Object) ((Js.n(p60.g(h_2644))) * r_2646)));
Js.n(Js.put(q4796.p_2631, k_2652 + 1., (Object) (Math.max((Math.min(0., Js.n(p63.g(p62.g(p61.g(q4796.b_2620)))))) + 0.03, Js.n(Js.soma(Js.soma(p64.g(c_2637), (Object) (lev_2653)), (Object) ((0.03 * (Js.sin((a_2643 * 2.) - ((Js.n(q4796.t_2621)) * 2.3)))) * w_2636)))))));
Js.put(q4796.p_2631, k_2652 + 2., Js.soma(p65.g(c_2637), (Object) ((Js.n(p66.g(h_2644))) * r_2646)));
}
}
}
}
Js.b(p70.p(p69.g(p68.g(p67.g(q4796.eu_))), (Object) (true)));
p72.c(p71.g(q4796.eu_));
return Js.SEGUE;
    }

    private void inicio0() {
{
this.C_2592 = this.m_golpes_pecas.Cla_2007;
this.V_2593 = this.m_golpes_vidro.Vid_2590;
this.TAU_2595 = Js.n(p2.g(this.C_2592));
}
{
this.panoV_2607 = "in vec2 aP; out vec2 vP; out vec3 vN,vW; void main(){ vP=aP; vN=normal; vW=position; gl_Position=projectionMatrix*viewMatrix*vec4(position,1.); }";
}
{
this.SA_2608 = 44.;
this.SB_2609 = 14.;
}
{
this.Saia_2612 = new Classe(null)
.faz(((Fn) (eu4794, a4794) -> {
final Object P_2613 = Js.arg(a4794, 0);
final Geo g_2614 = (Geo) (p6.p(eu4794, Geo.plano(1., 1., this.SA_2608, this.SB_2609)));
final double n_2615 = ((At) (p7.g(g_2614.attributes))).count;
final Num.F32 a_2616 = new Num.F32((Object) (n_2615 * 2.));
{
double j_2617 = 0.;
double k_2618 = 0.;
for (; (j_2617 <= this.SB_2609); j_2617 = j_2617 + 1.) {
{
double i_2619 = 0.;
for (; (i_2619 <= this.SA_2608); Js.nada((i_2619 = i_2619 + 1.) - 1), Js.nada((k_2618 = k_2618 + 1.) - 1)) {
a_2616.set(new Arr((Object) (i_2619 / this.SA_2608), (Object) (j_2617 / this.SB_2609)), k_2618 * 2.);
}
}
}
}
g_2614.setAttribute("aP", At.de(a_2616, 2.));
Js.nada(((At) (p8.g(g_2614.attributes))).setUsage(Tc.DynamicDrawUsage));
Js.nada((Jo) (p9.p(eu4794, new Jo(F0, new Jo(F1, (Object) (-99.))))));
Js.nada((Mesh) (p11.p(eu4794, this.m_palco.bota_4559(g_2614, this.m_fx.mat_4534(new Jo(F2, this.panoV_2607, this.saiaF_4795((Object) null), (Jo) (p10.g(eu4794)), (Object) (Tc.DoubleSide))), (Object) (0.), (Object) null))));
return null;
}))
.m("em", ((Fn) (eu4796, a4796) -> {
final Q4796 q4796 = new Q4796();
q4796.eu_ = eu4796;
q4796.b_2620 = Js.arg(a4796, 0);
q4796.t_2621 = Js.arg(a4796, 1);
q4796.f_2622 = Js.arg(a4796, 2);
q4796.sum_2623 = Js.arg(a4796, 3);
q4796.abre_2624 = Js.arg(a4796, 4) == null ? 0. : (Js.n(Js.arg(a4796, 4)));
{ final Object r_ = this.em_4796_1(q4796); if (r_ != Js.SEGUE) return r_; }
this.em_4796_2(q4796);
return null;
}));
}
    }

    private void inicio1() {
{
this.ceuD_2654 = ((String) (Js.texto((String) (p73.g(this.m_golpes_glsl.G_1938)), "slice", new Object[]{(Object) (0.), (Object) (Js.n(Js.texto((String) (p74.g(this.m_golpes_glsl.G_1938)), "indexOf", new Object[]{"float fbq("})))}))) + ("\nfloat estr(vec2 q, float esc, float s, float ris){ q*=esc; vec2 c=floor(q), f=q-c-.5; float h=h1(vec3(c,s)); if(h<.80) return 0.; vec2 o=(vec2(h1(vec3(c,s+3.)),h1(vec3(c,s+7.)))-.5)*.6; vec2 d=abs(f-o); d.y/=1.+ris*9.; float r=(.05+.06*fract(h*71.))*(1.-.62*ris); return ss(r,r*.45,max(d.x,d.y))*(.35+.65*fract(h*31.))*(.7+.3*sin(uT*(1.+2.*fract(h*17.))+h*90.)); }");
}
{
this.ceuA_2655 = "s=azul(d); if(d.y>.012) s=mix(s,vec3(1.),bloco(plano(d,104.))*some(d,104.)); s=mix(s,vec3(1.,.97,.82),solQ(d));\nif(uDark>.003){ float y=max(d.y,0.); vec3 A=normalize(vec3(uCe.x-uCam.x,46.,uCe.y-uCam.z)),X,Z; eixos(A,X,Z); float a=acos(clamp(dot(d,A),-1.,1.)), ph=atan(dot(d,Z),dot(d,X)); ph+=uCe.z*.55/(a+.22)+uT*.01; float cp=cos(ph),sp=sin(ph); vec3 g=normalize(A*cos(a)+(X*cp+Z*sp)*sin(a));\n vec3 f=mix(vec3(.075,.125,.27),vec3(.010,.014,.052),ss(0.,.62,y)); f+=vec3(.06,.12,.26)*exp(-y*9.);\n // véus: cortinas finas de cor que só aparecem onde dobram\n float n=gn(g*vec3(1.7,2.6,1.7)+vec3(0.,uT*.03,2.)), n2=gn(g*vec3(3.9,5.2,3.9)+n*1.3+vec3(0.,uT*.05,7.)), n3=gn(g*9.+n2*1.2); float ve=pow(max(1.-abs(n+n2*.45)*2.6,0.),4.), vf=pow(max(1.-abs(n2+n3*.3)*3.,0.),5.); float al=ss(.03,.35,y);\n f+=(mix(vec3(.10,.42,.78),vec3(.42,.34,.86),.5+.5*sin(n*6.+g.x*3.))*(ve*.50+vf*.22)+vec3(.03,.06,.15)*ss(-.2,.5,n))*al*uFla.z;\n float es=0.; vec3 m=abs(g); vec2 q=m.y>=max(m.x,m.z)?g.xz/m.y:m.x>m.z?g.yz/m.x+4.*sign(g.x):g.xy/m.z+9.*sign(g.z); es=(estr(q,13.,1.,0.)+estr(q,27.,5.,0.)*.7+estr(q,48.,8.,0.)*.45)*(1.-.75*uCe.z);\n if(uCe.z>.01){ float rt=a+uT*(.25+.9*uCe.z)*.6; es+=(estr(vec2(ph*7./6.28318*3.,rt*2.2),3.,13.,1.)+estr(vec2(ph*13./6.28318*3.,rt*3.4+.3),3.,17.,1.))*uCe.z*ss(.06,.4,a)*.9; } // riscos correndo pro alvo\n f+=vec3(.80,.94,1.15)*es*ss(.0,.16,y)*1.1; f+=pl(.50)*exp(-a*5.)*uCe.w*.5+pl(.85)*exp(-a*19.)*uCe.w*.8;\n if(uFla.y>.003){ float x=a-uFla.x; f+=(pl(.72)*exp(-abs(x)*26.)+pris3(ph*3.+a*8.)*exp(-abs(x)*6.)*step(x,0.)*.35)*uFla.y*al; }\n f=mix(f,uFogE*mix(1.,.6,uNoite),ss(.10,.0,d.y)*.85); s=mix(s,f*mix(1.,.72,uNoite),ss(0.,1.,uDark*1.12)); } s+=brilho(d);";
}
    }

    private void inicio2() {
{
this.Dama_2659 = new Classe(null)
.faz(((Fn) (eu4800, a4800) -> {
final Object P_2660 = Js.arg(a4800, 0);
Js.nada((Jo) (p75.p(eu4800, Js.novo(this.Saia_2612, P_2660))));
p76.p(eu4800, Js.novo(this.m_golpes_vidro.Corpo_2560, P_2660, this.m_palco.dono_621, (Object) (3.), (Object) (0.3)));
p79.pd((Jo) (p78.g(((Mat) (p77.g(this.m_palco.dono_621))).uniforms)), 0.32);
return null;
}))
.m("em", ((Fn) (eu4801, a4801) -> {
Object Ot0 = null;
Object Ot1 = null;
Object Ot2 = null;
Object Ot3 = null;
Object Ot4 = null;
Object Ot5 = null;
Object Ot6 = null;
Object Ot7 = null;
Object Ot8 = null;
final Object t_2661 = Js.arg(a4801, 0);
final Object a4801_1 = Js.arg(a4801, 1);
final Jo s_2662 = (Jo) (p80.g(a4801_1));
final double x_2663 = (Ot0 = p81.g(a4801_1)) == null ? 0. : (Js.n(Ot0));
final double y_2664 = (Ot1 = p82.g(a4801_1)) == null ? 0. : (Js.n(Ot1));
final double z_2665 = (Ot2 = p83.g(a4801_1)) == null ? 0. : (Js.n(Ot2));
final double yaw_2666 = (Ot3 = p84.g(a4801_1)) == null ? 0. : (Js.n(Ot3));
final double vento_2667 = (Ot4 = p85.g(a4801_1)) == null ? 0.12 : (Js.n(Ot4));
final double sobe_2668 = (Ot5 = p86.g(a4801_1)) == null ? 0. : (Js.n(Ot5));
final double sum_2669 = (Ot6 = p87.g(a4801_1)) == null ? (-99.) : (Js.n(Ot6));
final double res_2670 = (Ot7 = p88.g(a4801_1)) == null ? 0. : (Js.n(Ot7));
final double abre_2671 = (Ot8 = p89.g(a4801_1)) == null ? 0. : (Js.n(Ot8));
final Jo D_2672 = this.m_palco.dono_621;
this.m_palco.pose_4554(this.m_palco.dono_621, s_2662);
this.m_palco.poe_4553(this.m_palco.dono_621, x_2663, y_2664, z_2665, yaw_2666);
Js.nada(((O3) (p90.g(this.m_palco.dono_621))).updateWorldMatrix(true, true));
p93.pd((Jo) (p92.g(((Mat) (p91.g(this.m_palco.dono_621))).uniforms)), sum_2669);
p95.c((Jo) (p94.g(eu4801)), this.m_palco.dono_621, t_2661, (Object) (vento_2667), (Object) (sum_2669), (Object) (abre_2671));
p97.c((Jo) (p96.g(eu4801)), (Object) (sum_2669), (Object) (res_2670));
return null;
}));
}
{
this.PAR_2673 = new Jo(F3, new Arr((Object) (22.), (Object) (-76.)), new Arr((Object) (-22.), (Object) (-76.)), (Object) (0.15), (Object) (0.15), new Arr((Object) (0.), (Object) (11.9), (Object) (0.)), new Arr((Object) (-1.9), (Object) (0.), (Object) (0.8)), new Arr((Object) (1.9), (Object) (0.), (Object) (-0.8)), (Object) (0.), (Object) (0.), (Object) (0.));
}
{
this.Da_2692 = new Jo(F4, this.Saia_2612, this.Dama_2659, this.PAR_2673, ((Fn) (e_, a_) -> this.voa_4802((Jo) (Js.arg(a_, 0)),(V3) (Js.arg(a_, 1)),(V3) (Js.arg(a_, 2)),Js.n(Js.arg(a_, 3)),Js.n(Js.arg(a_, 4)),Js.n(Js.arg(a_, 5)))), ((Fn) (e_, a_) -> this.extra_4803(Js.n(Js.arg(a_, 0)),Js.arg(a_, 1),Js.arg(a_, 2))), ((Fn) (e_, a_) -> this.stand_4804(Js.n(Js.arg(a_, 0)),Js.n(Js.arg(a_, 1)))), ((Fn) (e_, a_) -> this.lugar_4805((Jo) (Js.arg(a_, 0)))), ((Fn) (e_, a_) -> this.ceuU_4806()), new Jo(F5, "Dama Astral", "dama", (Object) (3.), (Object) (1.), "fim", this.ceuA_2655, this.ceuD_2654 + ("\nvec3 pris3(float x){ return mix(vec3(.46,.98,1.18),vec3(.92,.76,1.22),.5+.5*cos(x)); }"), (String) (p98.g(this.m_golpes_glsl.G_1938)), new Arr((Object) (110.), (Object) (220.)), (Object) (true)));
}
    }
}
