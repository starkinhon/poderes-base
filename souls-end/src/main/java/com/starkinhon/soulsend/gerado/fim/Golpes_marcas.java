// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.fim;

import com.starkinhon.poderes.teatro.*;

@SuppressWarnings({"unused", "RedundantCast", "unchecked"})
public final class Golpes_marcas {
    Golpes_glsl m_golpes_glsl;
    Palco m_palco;
    Mundo m_mundo;
    Fx m_fx;
    Golpes_fim m_golpes_fim;
    private static final Ps p1 = new Ps("su");
    private static final Ps p2 = new Ps("BASE");
    private static final Ps p3 = new Ps("FORA");
    private static final Ps p4 = new Ps("marcaV");
    private static final Ps p5 = new Ps("BASE");
    private static final Ps p6 = new Ps("marcaF");
    private static final Ps p7 = new Ps("fim");
    private static final Ps p8 = new Ps("quando");
    private static final Ps p9 = new Ps("luz");
    private static final Ps p10 = new Ps("r");
    private static final Ps p11 = new Ps("maxR");
    private static final Ps p12 = new Ps("v");
    private static final Ps p13 = new Ps("L");
    private static final Ps p14 = new Ps("t");
    private static final Ps p15 = new Ps("corre");
    private static final Ps p16 = new Ps("b");
    private static final Ps p17 = new Ps("b");
    private static final Ps p18 = new Ps("a");
    private static final Ps p19 = new Ps("b");
    private static final Ps p20 = new Ps("b");
    private static final Ps p21 = new Ps("min");
    private static final Ps p22 = new Ps("fundo");
    private static final Ps p23 = new Ps("b");
    private static final Ps p24 = new Ps("a");
    private static final Ps p25 = new Ps("a");
    private static final Ps p26 = new Ps("a");
    private static final Ps p27 = new Ps("a");
    private static final Ps p28 = new Ps("a");
    private static final Ps p29 = new Ps("b");
    private static final Ps p30 = new Ps("a");
    private static final Ps p31 = new Ps("b");
    private static final Ps p32 = new Ps("t");
    private static final Ps p33 = new Ps("dura");
    private static final Ps p34 = new Ps("px");
    private static final Ps p35 = new Ps("px");
    private static final Ps p36 = new Ps("b");
    private static final Ps p37 = new Ps("b");
    private static final Ps p38 = new Ps("px");
    private static final Ps p39 = new Ps("b");
    private static final Ps p40 = new Ps("dura");
    private static final Ps p41 = new Ps("px");
    private static final Ps p42 = new Ps("px");
    private static final Ps p43 = new Ps("q");
    private static final Ps p44 = new Ps("U");
    private static final Ps p45 = new Ps("position");
    private static final Ps p46 = new Ps("n");
    private static final Ps p47 = new Ps("marcaV");
    private static final Ps p48 = new Ps("marcaF");
    private static final Ps p49 = new Ps("q");
    private static final Ps p50 = new Ps("m");
    private static final Ps p51 = new Ps("bateu");
    private static final Ps p52 = new Ps("batidas");
    private static final Ps p53 = new Ps("batidas");
    private static final Ps p54 = new Ps("px");
    private static final Ps p55 = new Ps("c");
    private static final Ps p56 = new Ps("n");
    private static final Ps p57 = new Ps("n");
    private static final Ps p58 = new Ps("px");
    private static final Ps p59 = new Ps("t");
    private static final Ps p60 = new Ps("q");
    private static final Ps p61 = new Ps("uK");
    private static final Ps p62 = new Ps("value");
    private static final Ps p63 = new Ps("m");
    private static final Ps p64 = new Ps("n");
    private static final Ps p65 = new Ps("U");
    private static final Ps p66 = new Ps("L");
    private static final Ps p67 = new Ps("t");
    private static final Ps p68 = new Ps("dura");
    private static final Ps p69 = new Ps("dura");
    private static final Ps p70 = new Ps("f");
    private static final Ps p71 = new Ps("f");
    private static final Ps p72 = new Ps("dura");
    private static final Ps p73 = new Ps("bateu");
    private static final Ps p74 = new Ps("alc");
    private static final Ps p75 = new Ps("alc");
    private static final Ps p76 = new Ps("uRaiN");
    private static final Ps p77 = new Ps("value");
    private static final Ps p78 = new Ps("uRai");
    private static final Ps p79 = new Ps("value");
    private static final Ps p80 = new Ps("p");
    private static final Ps p81 = new Ps("p");
    private static final Ps p82 = new Ps("p");
    private static final Ps p83 = new Ps("uRaiA");
    private static final Ps p84 = new Ps("value");
    private static final Ps p85 = new Ps("alc");
    private static final Ps p86 = new Ps("Marcas");
    private static final Ps p87 = new Ps("MARCA_GLSL");
    private static final Forma F0 = Forma.de("p", "t", "dura", "alc", "f");
    private static final Forma F1 = Forma.de("p", "c", "n", "t", "dura", "alc", "f", "px", "bateu");
    private static final Forma F2 = Forma.de("uK");
    private static final Forma F3 = Forma.de("value");
    private static final Forma F4 = Forma.de("length");
    private static final Forma F5 = Forma.de("p", "v", "g", "t", "dura", "cai", "estica");
    Jo Z_2139;
    double NL_2154 = Double.NaN;
    Jo G_2155;
    Classe Marcas_2156;

    void liga(Tudo t) {
        m_golpes_glsl = t.golpes_glsl;
        m_palco = t.palco;
        m_mundo = t.mundo;
        m_fx = t.fx;
        m_golpes_fim = t.golpes_fim;
    }
    void inicia() {
        inicio0();
        inicio1();
        inicio2();
    }

    private static final class Q7270 {
        Object eu_;
        Object P_2157;
        Object L_2158;
        double fim_2159;
        Object quando_2160;
        double luz_2161;
        Object r_2162;
        double maxR_2163;
        Jo M_2164;
        Arr W_2165;
        Fn fase_2166;
        Fn no_2172;
        Fn sol_2178;
        Fn cai_2183;
        Arr B_2190;
        Arr I_2191;
        double N_2225;
        Geo g_2226;
        Geo b_2227;
    }

    V3 v_7277(double x_2151, double y_2152, double z_2153) {
return new V3(x_2151, y_2152, z_2153);
    }

    private Object f_7270_1(final Q7270 q7270) {

q7270.M_2164 = this.m_mundo.Mundo_166;
q7270.W_2165 = this.m_palco.fases_814;
q7270.fase_2166 = ((Fn) (eu7272, a7272) -> {
final Object t_2167 = Js.arg(a7272, 0);
final Object x_2168 = Js.arg(a7272, 1);
final Object y_2169 = Js.arg(a7272, 2);
final Object z_2170 = Js.arg(a7272, 3);
double k_2171 = 0.;
while ((((k_2171 + 1.) < ((double) this.m_palco.fases_814.n)) && ((Js.n(t_2167)) >= (Js.n(Js.ch(q7270.quando_2160, (Object) (k_2171), x_2168, y_2169, z_2170)))))) {
k_2171 = k_2171 + 1.;
}
return (Object) (k_2171);
});
q7270.no_2172 = ((Fn) (eu7273, a7273) -> {
final Object k_2173 = Js.arg(a7273, 0);
final Object x_2174 = Js.arg(a7273, 1);
final Object y_2175 = Js.arg(a7273, 2);
final Object z_2176 = Js.arg(a7273, 3);
if (!((this.m_mundo.dentro_7075(Js.n(x_2174), Js.n(y_2175), Js.n(z_2176))))) {
return (Object) ((Js.n(y_2175)) < 0.);
}
final double b_2177 = ((Vox) (p12.g((Jo) (Js.get(this.m_palco.fases_814, k_2173))))).get(this.m_mundo.idx_7074(Js.n(x_2174), Js.n(y_2175), Js.n(z_2176)));
return (Object) (((!(!((Js.b(b_2177))))) && (b_2177 != 13.)) && (b_2177 != 9.));
});
q7270.sol_2178 = ((Fn) (eu7274, a7274) -> {
final Object x_2179 = Js.arg(a7274, 0);
final Object y_2180 = Js.arg(a7274, 1);
final Object z_2181 = Js.arg(a7274, 2);
final Object t_2182 = Js.arg(a7274, 3);
return (Object) (Js.b(Js.ch(q7270.no_2172, (Object) (Js.n(Js.ch(q7270.fase_2166, t_2182, x_2179, y_2180, z_2181))), x_2179, y_2180, z_2181)));
});
q7270.cai_2183 = ((Fn) (eu7275, a7275) -> {
Object x_2184 = Js.arg(a7275, 0);
Object y_2185 = Js.arg(a7275, 1);
Object z_2186 = Js.arg(a7275, 2);
final Object t_2187 = Js.arg(a7275, 3);
final double ate_2188 = Js.arg(a7275, 4) == null ? 14. : (Js.n(Js.arg(a7275, 4)));
x_2184 = (Object) (Math.floor(Js.n(x_2184)));
z_2186 = (Object) (Math.floor(Js.n(z_2186)));
y_2185 = (Object) (Math.floor(Js.n(y_2185)));
{
double i_2189 = 0.;
for (; (i_2189 < ate_2188); Js.nada((i_2189 = i_2189 + 1.) - 1), Js.nada((Js.n(y_2185 = (Object) ((Js.n(y_2185)) - 1.))) + 1)) {
if ((Js.b(Js.ch(q7270.sol_2178, x_2184, y_2185, z_2186, t_2187)))) {
return ((Js.b(i_2189)) || !((Js.b(Js.ch(q7270.sol_2178, x_2184, Js.soma(y_2185, (Object) (1.)), z_2186, t_2187))))) ? (Js.soma(y_2185, (Object) (1.))) : null;
}
}
}
return null;
});
q7270.B_2190 = (Arr) (p13.p(q7270.eu_, new Arr()));
q7270.I_2191 = new Arr();
return Js.SEGUE;
    }

    private Object f_7270_2(final Q7270 q7270) {
Object Ot3 = null; double dt4;
{
final Arr l8890 = Js.lista(q7270.L_2158);
for (int i8890 = 0; i8890 < l8890.n; i8890++) {
final Jo l_2192 = (Jo) (l8890.a[i8890]);
final double chegou_2193 = (p14.d(l_2192)) + ((Js.b((Ot3 = p15.g(l_2192))) ? (Js.n(Ot3)) : 0.035));
V3 n_2194 = (V3) null;
double e_2195 = 2.;
if (((((V3) (p16.g(l_2192))).y) <= 0.12)) {
final Object h_2196 = Js.ch(q7270.cai_2183, (Object) (((V3) (p17.g(l_2192))).x), (Object) ((Math.max(((V3) (p18.g(l_2192))).y, 0.5)) + 0.6), (Object) (((V3) (p19.g(l_2192))).z), (Object) (chegou_2193));
if ((h_2196 != null)) {
Js.nada(((V3) (p20.g(l_2192))).y = Js.n(Js.soma(h_2196, (Object) (0.02))));
n_2194 = this.v_7277(0., 1., 0.);
p21.p(l_2192, Js.soma(h_2196, (Object) (0.01)));
p22.pd(l_2192, 1.);
}
} else {
final V3 d_2197 = (((V3) (p23.g(l_2192))).clone()).sub((V3) (p24.g(l_2192)));
final double D_2198 = d_2197.length();
d_2197.divideScalar(D_2198);
final Js.RO<Arr> u_2199 = new Js.RO<Arr>(new Arr((Object) (Math.floor(((V3) (p25.g(l_2192))).x)), (Object) (Math.floor(((V3) (p26.g(l_2192))).y)), (Object) (Math.floor(((V3) (p27.g(l_2192))).z))));
if (!((Js.b(Js.ch(q7270.sol_2178, Js.junta(Js.esp(u_2199.v), (Object) (chegou_2193))))))) {
{
double s_2200 = 0.1;
for (; (s_2200 < (D_2198 + 0.35)); s_2200 = s_2200 + 0.1) {
final V3 p_2201 = (((V3) (p28.g(l_2192))).clone()).addScaledVector(d_2197, s_2200);
final Arr w_2202 = new Arr((Object) (Math.floor(p_2201.x)), (Object) (Math.floor(p_2201.y)), (Object) (Math.floor(p_2201.z)));
if (((((Js.n(w_2202.get(0.))) == (Js.n(u_2199.v.get(0.)))) && ((Js.n(w_2202.get(1.))) == (Js.n(u_2199.v.get(1.))))) && ((Js.n(w_2202.get(2.))) == (Js.n(u_2199.v.get(2.)))))) {
continue;
}
if ((Js.b(Js.ch(q7270.sol_2178, Js.junta(Js.esp(w_2202), (Object) (chegou_2193)))))) {
e_2195 = (Js.n((((new Arr((Object) (0.), (Object) (1.), (Object) (2.))).filter(((Fn) (eu7278, a7278) -> {
final Object i_2203 = Js.arg(a7278, 0);
return (Object) ((Js.n(Js.get(w_2202, i_2203))) != (Js.n(Js.get(u_2199.v, i_2203))));
}))).sort(((Fn) (eu7279, a7279) -> {
final Object i_2204 = Js.arg(a7279, 0);
final Object j_2205 = Js.arg(a7279, 1);
return (Object) ((Math.abs(d_2197.getComponent(Js.z(j_2205)))) - (Math.abs(d_2197.getComponent(Js.z(i_2204)))));
}))).get(0.))) + 1.;
final double sg_2206 = Js.b((dt4 = -(Js.sign(d_2197.getComponent(e_2195 - 1.))))) ? dt4 : 1.;
n_2194 = (this.v_7277(0., 0., 0.)).setComponent(e_2195 - 1., sg_2206);
p_2201.setComponent(e_2195 - 1., (sg_2206 > 0.) ? ((Js.n(w_2202.get(e_2195 - 1.))) + 1.) : (Js.n(w_2202.get(e_2195 - 1.))));
Js.nada((((V3) (p29.g(l_2192))).copy(p_2201)).addScaledVector(n_2194, 0.02));
break;
}
u_2199.v = w_2202;
}
}
}
}
if (!(((n_2194) != null))) {
q7270.B_2190.push(new Jo(F0, (((V3) (p30.g(l_2192))).clone()).lerp((V3) (p31.g(l_2192)), 0.5), (Object) (p32.d(l_2192)), (Object) (p33.d(l_2192)), (Object) (1. + ((p34.d(l_2192)) * 45.)), (Object) (q7270.luz_2161 * 0.55)));
continue;
}
final double R_2207 = Math.min(q7270.maxR_2163, ((0.26 + ((p35.d(l_2192)) * 17.))) * ((0.75 + (0.6 * (Js.n(Js.ch(q7270.r_2162)))))));
final double px_2208 = (R_2207 > 1.3) ? 0.125 : 0.0625;
final double sem_2209 = Js.n(Js.ch(q7270.r_2162));
final double at_2210 = Math.min(q7270.fim_2159 - 0.02, q7270.fim_2159 - (0.9 * (Js.n(Js.ch(q7270.r_2162)))));
final double i0_2211 = e_2195 - 1.;
final Arr d8891 = (i0_2211 == 0.) ? (new Arr((Object) (2.), (Object) (1.))) : ((i0_2211 == 1.) ? (new Arr((Object) (0.), (Object) (2.))) : (new Arr((Object) (0.), (Object) (1.))));
final double iu_2212 = Js.n(d8891.get(0.));
final double iv_2213 = Js.n(d8891.get(1.));
final double sg_2214 = n_2194.getComponent(i0_2211);
final Arr c_2215 = (new Arr((Object) (0.), (Object) (1.), (Object) (2.))).map(((Fn) (eu7281, a7281) -> {
final Object i_2216 = Js.arg(a7281, 0);
return (Object) (((V3) (p36.g(l_2192))).getComponent(Js.z(i_2216)));
}));
Js.n(c_2215.put(i0_2211, (Object) (Js.round(Js.n(c_2215.get(i0_2211))))));
Js.n(c_2215.put(iu_2212, (Object) ((((Math.floor((Js.n(c_2215.get(iu_2212))) / px_2208)) + 0.5)) * px_2208)));
Js.n(c_2215.put(iv_2213, (Object) ((((Math.floor((Js.n(c_2215.get(iv_2213))) / px_2208)) + 0.5)) * px_2208)));
{
double a_2217 = Math.floor((Js.n(c_2215.get(iu_2212))) - R_2207);
for (; (a_2217 <= (Math.floor((Js.n(c_2215.get(iu_2212))) + R_2207))); a_2217 = a_2217 + 1.) {
{
double b_2218 = Math.floor((Js.n(c_2215.get(iv_2213))) - R_2207);
for (; (b_2218 <= (Math.floor((Js.n(c_2215.get(iv_2213))) + R_2207))); b_2218 = b_2218 + 1.) {
final Arr q_2219 = new Arr((Object) (0.), (Object) (0.), (Object) (0.));
Js.n(q_2219.put(iu_2212, (Object) (a_2217)));
Js.n(q_2219.put(iv_2213, (Object) (b_2218)));
Object pl_2220 = (Object) (Js.n(c_2215.get(i0_2211)));
if ((i0_2211 == 1.)) {
pl_2220 = Js.ch(q7270.cai_2183, (Object) (a_2217), Js.soma(pl_2220, (Object) (0.5)), (Object) (b_2218), (Object) (chegou_2193), (Object) (3.));
if ((pl_2220 == null)) {
continue;
}
Js.n(q_2219.put(1., (Object) ((Js.n(pl_2220)) - 1.)));
} else {
q_2219.put(i0_2211, (sg_2214 > 0.) ? ((Object) ((Js.n(pl_2220)) - 1.)) : pl_2220);
final Arr fo_2221 = Js.from(q_2219);
fo_2221.put(i0_2211, Js.soma(Js.get(fo_2221, i0_2211), (Object) (sg_2214)));
if ((!((Js.b(Js.ch(q7270.sol_2178, Js.junta(Js.esp(q_2219), (Object) (chegou_2193)))))) || (Js.b(Js.ch(q7270.sol_2178, Js.junta(Js.esp(fo_2221), (Object) (chegou_2193))))))) {
continue;
}
}
double some_2222 = at_2210;
{
double k_2223 = Js.n(Js.ch(q7270.fase_2166, Js.junta((Object) (chegou_2193), Js.esp(q_2219))));
for (; ((k_2223 + 1.) < ((double) this.m_palco.fases_814.n)); k_2223 = k_2223 + 1.) {
if (!((Js.b(Js.ch(q7270.no_2172, Js.junta((Object) (k_2223 + 1.), Js.esp(q_2219))))))) {
some_2222 = Math.min(some_2222, Js.n(Js.ch(q7270.quando_2160, Js.junta((Object) (k_2223), Js.esp(q_2219)))));
break;
}
}
}
if ((some_2222 < (chegou_2193 + 0.05))) {
continue;
}
final Arr C_2224 = new Arr((Object) (0.), (Object) (0.), (Object) (0.));
C_2224.put(i0_2211, pl_2220);
Js.n(C_2224.put(iu_2212, (Object) (a_2217 + 0.5)));
Js.n(C_2224.put(iv_2213, (Object) (b_2218 + 0.5)));
q7270.I_2191.push(new Arr(new Arr(Js.junta(Js.esp(C_2224), (Object) (chegou_2193))), new Arr((Object) ((a_2217 + 0.5) - (Js.n(c_2215.get(iu_2212)))), (Object) ((b_2218 + 0.5) - (Js.n(c_2215.get(iv_2213)))), (Object) (R_2207), (Object) (sem_2209)), new Arr((Object) (sg_2214 * e_2195), (Object) (some_2222), (Object) (px_2208), (Object) (0.8 + (0.3 * (Js.n(Js.ch(q7270.r_2162))))))));
}
}
}
}
q7270.B_2190.push(new Jo(F1, (((V3) (p37.g(l_2192))).clone()).addScaledVector(n_2194, 0.22 + ((p38.d(l_2192)) * 9.)), ((V3) (p39.g(l_2192))).clone(), n_2194, (Object) (chegou_2193), (Object) (p40.d(l_2192)), (Object) (1.1 + ((p41.d(l_2192)) * 62.)), (Object) (q7270.luz_2161), (Object) (p42.d(l_2192)), (Object) (1.)));
}
}
return Js.SEGUE;
    }

    private Object f_7270_3(final Q7270 q7270) {

Js.nada((Jo) (p43.p(q7270.eu_, new Jo(F2, new Jo(F3, (Object) (-9.))))));
Js.nada((Jo) (p44.p(q7270.eu_, this.m_fx.U_738)));
q7270.N_2225 = (double) q7270.I_2191.n;
q7270.g_2226 = Geo.copias();
q7270.b_2227 = Geo.plano(1., 1.);
q7270.g_2226.index = q7270.b_2227.index;
q7270.g_2226.setAttribute("position", (At) (p45.g(q7270.b_2227.attributes)));
Js.nada((new Arr("iA", "iB", "iC")).forEach(((Fn) (eu7282, a7282) -> {
final Object k_2228 = Js.arg(a7282, 0);
final Object i_2229 = Js.arg(a7282, 1);
return q7270.g_2226.setAttribute(k_2228, At.copia(new Num.F32(q7270.I_2191.flatMap(((Fn) (eu7283, a7283) -> {
final Object x_2230 = Js.arg(a7283, 0);
return (Arr) (Js.get(x_2230, i_2229));
}))), 4.));
})));
q7270.g_2226.instanceCount = q7270.N_2225;
p46.pd(q7270.eu_, q7270.N_2225);
Js.nada((Mesh) (p50.p(q7270.eu_, this.m_palco.bota_7153(q7270.g_2226, this.m_fx.mat_7130(new Jo().com("vertexShader", (String) (p47.g(this.G_2155))).com("fragmentShader", (String) (p48.g(this.G_2155))).com("uniforms", (Jo) (p49.g(q7270.eu_))).com("side", (Object) (Tc.DoubleSide)).copiaDe(this.m_palco.ALFA_966)), (Object) (1.), (Object) null))));
Js.nada((Arr) (p52.p(q7270.eu_, q7270.B_2190.filter(((Fn) (eu7284, a7284) -> {
final Object x_2231 = Js.arg(a7284, 0);
return p51.g(x_2231);
})))));
return Js.SEGUE;
    }

    private void inicio0() {
{
this.Z_2139 = this.m_golpes_glsl.G_1194;
this.NL_2154 = 8.;
}
{
this.G_2155 = new Jo();
}
{
Js.nada((String) (p4.p(this.G_2155, ((String) (p2.g(this.Z_2139))) + ("in vec4 iA,iB,iC; uniform float uK; out vec2 vL; out vec3 vW; flat out vec4 vI; flat out vec2 vJ; void main(){ float q=uK-iA.w; vI=vec4(iB.z,iB.w*61.,q,iC.w); vJ=vec2(ss(iC.y-1.1,iC.y,uK),iC.z); vL=iB.xy+position.xy; vW=vec3(0.); if(q<0.||uK>iC.y){ " + ((String) (p3.g(this.Z_2139))) + " return; }\n float e=abs(iC.x); vec3 n=e<1.5?vec3(1.,0.,0.):e<2.5?vec3(0.,1.,0.):vec3(0.,0.,1.), X=e<1.5?vec3(0.,0.,1.):vec3(1.,0.,0.), Y=e<1.5||e>2.5?vec3(0.,1.,0.):vec3(0.,0.,1.); vec3 p=iA.xyz+X*position.x+Y*position.y; p+=n*sign(iC.x)*(.006+.0007*length(p-uCam)); vW=p; gl_Position=projectionMatrix*viewMatrix*vec4(p,1.); }"))));
}
{
Js.nada((String) (p6.p(this.G_2155, ((String) (p5.g(this.Z_2139))) + ("in vec2 vL; in vec3 vW; flat in vec4 vI; flat in vec2 vJ; out vec4 o;\nfloat galho(float a, float r, float N, float s, float de, float px){ float x=(a/6.28318+.5)*N+s, id=mod(floor(x),N), h=h1(vec3(id,s,3.)), c=(h1(vec3(id,s,9.))-.5)*.5, L=de+(1.-de)*(.30+.70*h); float d=abs(fract(x)-.5-c)*6.28318/N*r*vI.x; return r>de&&r<L?step(d,max(px*.55,px*1.6*(1.-r/L))):0.; }\nvoid main(){ float px=vJ.y; vec2 g=(floor(vL/px)+.5)*px; float r=length(g)/vI.x, s=vI.y; o=vec4(0.); if(r>1.) discard; vec3 q=vec3(g/vI.x,s); float a=atan(g.y,g.x), to=gn(q*2.6)*1.5*ss(0.,.5,r)+gn(q*6.5+3.)*.55*ss(.1,.6,r), id=h1(vec3(floor(vL/px),s)); a=mod(a+to+3.14159,6.28318)-3.14159;\n float N=4.+floor(h1(vec3(s,1.,1.))*3.), v=max(galho(a,r,N,0.,0.,px),galho(a,r,N*2.,.25,.30,px)); float m=step(r,.15+.10*gn(q*5.)), f=step(id,(1.-r)*(1.-r)*.62);\n float nasce=step(r,vI.z/.07), t=max(vI.z-r*.12,0.), ca=exp(-t*1.5)*vI.w, bra=ca*(.82+.18*sin(uT*9.+id*6.)); float k=max(v,m); if(nasce<.5||max(k,f)<.5||id<vJ.x*1.02) discard;\n vec3 c=mix(vec3(.010,.013,.009),vec3(.085,.032,.009),step(.66,h1(vec3(floor(vL/px),s+5.)))*ss(.15,.6,1.-ca)); float al=k>.5?.93:.50; if(k>.5) c=mix(c,en(.22+.50*bra*(1.-.5*r)),ss(.05,.30,bra)); else c+=en(.3)*bra*.25;\n o=vec4(c*al,al)*(1.-ss(uFog.x*.8,uFog.y,length(vW-uCam))); }"))));
}
    }

    private void inicio1() {
{
this.Marcas_2156 = new Classe(null)
.faz(((Fn) (eu7270, a7270) -> {
final Q7270 q7270 = new Q7270();
q7270.eu_ = eu7270;
Object Ot0 = null;
Object Ot1 = null;
Object Ot2 = null;
Object Ot3 = null;
double dt4;
q7270.P_2157 = Js.arg(a7270, 0);
q7270.L_2158 = Js.arg(a7270, 1);
final Object a7270_2 = Js.arg(a7270, 2);
q7270.fim_2159 = Js.n(p7.g(a7270_2));
q7270.quando_2160 = (Ot0 = p8.g(a7270_2)) == null ? (((Fn) (eu7271, a7271) -> {
return (Object) (1000000000.);
})) : Ot0;
q7270.luz_2161 = (Ot1 = p9.g(a7270_2)) == null ? 0.3 : (Js.n(Ot1));
q7270.r_2162 = p10.g(a7270_2);
q7270.maxR_2163 = (Ot2 = p11.g(a7270_2)) == null ? 2.6 : (Js.n(Ot2));
this.f_7270_1(q7270);
this.f_7270_2(q7270);
this.f_7270_3(q7270);
return null;
}))
.m("fagulhas", ((Fn) (eu7285, a7285) -> {
final Object r_2232 = Js.arg(a7285, 0);
final double n_2233 = Js.arg(a7285, 1) == null ? 5. : (Js.n(Js.arg(a7285, 1)));
return ((Arr) (p53.g(eu7285))).flatMap(((Fn) (eu7286, a7286) -> {
final Object b_2234 = Js.arg(a7286, 0);
return Js.from(new Jo(F4, (Object) (n_2233)), ((Fn) (eu7287, a7287) -> {
final double e_2235 = 0.6 + ((p54.d(b_2234)) * 30.);
return new Jo(F5, (((V3) (p55.g(b_2234))).clone()).addScaledVector((V3) (p56.g(b_2234)), 0.03), (this.m_golpes_fim.cone_7247(r_2232, (V3) (p57.g(b_2234)), 1.3)).multiplyScalar(((1. + (3. * (Js.n(Js.ch(r_2232)))))) * e_2235), (Object) ((p58.d(b_2234)) * ((0.55 + (0.9 * (Js.n(Js.ch(r_2232))))))), (Object) ((p59.d(b_2234)) + (0.05 * (Js.n(Js.ch(r_2232))))), (Object) (0.2 + (0.45 * (Js.n(Js.ch(r_2232))))), (Object) (11.), (Object) (0.8));
}));
}));
}))
.m("em", ((Fn) (eu7288, a7288) -> {
final Object t_2236 = Js.arg(a7288, 0);
p62.p((Jo) (p61.g((Jo) (p60.g(eu7288)))), t_2236);
Js.nada(((Mesh) (p63.g(eu7288))).visible = ((p64.d(eu7288)) > 0.) && ((Js.n(t_2236)) > 0.));
final Jo U_2237 = (Jo) (p65.g(eu7288));
final Arr S_2238 = new Arr();
{
final Arr l8892 = (Arr) (p66.g(eu7288));
for (int i8892 = 0; i8892 < l8892.n; i8892++) {
final Jo b_2239 = (Jo) (l8892.a[i8892]);
final double q_2240 = (Js.n(t_2236)) - (p67.d(b_2239));
if (((q_2240 < 0.) || (q_2240 > ((p68.d(b_2239)) + 0.7)))) {
continue;
}
final double k_2241 = q_2240 / (p69.d(b_2239));
final double fk_2242 = (k_2241 * 3.) % 1.;
final double f_2243 = (k_2241 < 1.) ? (((p70.d(b_2239)) * ((0.45 + (0.75 * (Js.exp((-fk_2242) * 4.)))))) * ((1. - (0.3 * k_2241)))) : ((Js.b(p73.g(b_2239))) ? (((p71.d(b_2239)) * 0.26) * (Js.exp((-((q_2240 - (p72.d(b_2239))))) * 5.))) : 0.);
if ((f_2243 > 0.004)) {
S_2238.push(new Arr((Object) (f_2243), b_2239));
}
}
}
S_2238.sort(((Fn) (eu7290, a7290) -> {
final Object a_2244 = Js.arg(a7290, 0);
final Object b_2245 = Js.arg(a7290, 1);
return (Object) (((Js.n(Js.get(b_2245, 0.))) * (p74.d((Jo) (Js.get(b_2245, 1.))))) - ((Js.n(Js.get(a_2244, 0.))) * (p75.d((Jo) (Js.get(a_2244, 1.))))));
}));
final double n_2246 = p77.pd((Jo) (p76.g(U_2237)), Math.min(this.NL_2154, (double) S_2238.n));
{
double i_2247 = 0.;
for (; (i_2247 < n_2246); i_2247 = i_2247 + 1.) {
final Arr d8893 = (Arr) (S_2238.get(i_2247));
final double f_2248 = Js.n(d8893.get(0.));
final Jo b_2249 = (Jo) (d8893.get(1.));
Js.nada(((V4) (((Arr) (p79.g((Jo) (p78.g(U_2237))))).get(i_2247))).set(((V3) (p80.g(b_2249))).x, ((V3) (p81.g(b_2249))).y, ((V3) (p82.g(b_2249))).z, f_2248));
Js.n(((Arr) (p84.g((Jo) (p83.g(U_2237))))).put(i_2247, (Object) (p85.d(b_2249))));
}
}
return null;
}));
}
    }

    private void inicio2() {
{
Js.nada((Classe) (p86.p(this.m_golpes_fim.Fim_1505, this.Marcas_2156)));
}
{
Js.nada((Jo) (p87.p(this.m_golpes_fim.Fim_1505, this.G_2155)));
}
    }
}
