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
    Jo Z_2131;
    double NL_2146 = Double.NaN;
    Jo G_2147;
    Classe Marcas_2148;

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

    private static final class Q7089 {
        Object eu_;
        Object P_2149;
        Object L_2150;
        double fim_2151;
        Object quando_2152;
        double luz_2153;
        Object r_2154;
        double maxR_2155;
        Jo M_2156;
        Arr W_2157;
        Fn fase_2158;
        Fn no_2164;
        Fn sol_2170;
        Fn cai_2175;
        Arr B_2182;
        Arr I_2183;
        double N_2217;
        Geo g_2218;
        Geo b_2219;
    }

    V3 v_7096(double x_2143, double y_2144, double z_2145) {
return new V3(x_2143, y_2144, z_2145);
    }

    private Object f_7089_1(final Q7089 q7089) {

q7089.M_2156 = this.m_mundo.Mundo_166;
q7089.W_2157 = this.m_palco.fases_813;
q7089.fase_2158 = ((Fn) (eu7091, a7091) -> {
final Object t_2159 = Js.arg(a7091, 0);
final Object x_2160 = Js.arg(a7091, 1);
final Object y_2161 = Js.arg(a7091, 2);
final Object z_2162 = Js.arg(a7091, 3);
double k_2163 = 0.;
while ((((k_2163 + 1.) < ((double) this.m_palco.fases_813.n)) && ((Js.n(t_2159)) >= (Js.n(Js.ch(q7089.quando_2152, (Object) (k_2163), x_2160, y_2161, z_2162)))))) {
k_2163 = k_2163 + 1.;
}
return (Object) (k_2163);
});
q7089.no_2164 = ((Fn) (eu7092, a7092) -> {
final Object k_2165 = Js.arg(a7092, 0);
final Object x_2166 = Js.arg(a7092, 1);
final Object y_2167 = Js.arg(a7092, 2);
final Object z_2168 = Js.arg(a7092, 3);
if (!((this.m_mundo.dentro_6895(Js.n(x_2166), Js.n(y_2167), Js.n(z_2168))))) {
return (Object) ((Js.n(y_2167)) < 0.);
}
final double b_2169 = ((Vox) (p12.g((Jo) (Js.get(this.m_palco.fases_813, k_2165))))).get(this.m_mundo.idx_6894(Js.n(x_2166), Js.n(y_2167), Js.n(z_2168)));
return (Object) (((!(!((Js.b(b_2169))))) && (b_2169 != 13.)) && (b_2169 != 9.));
});
q7089.sol_2170 = ((Fn) (eu7093, a7093) -> {
final Object x_2171 = Js.arg(a7093, 0);
final Object y_2172 = Js.arg(a7093, 1);
final Object z_2173 = Js.arg(a7093, 2);
final Object t_2174 = Js.arg(a7093, 3);
return (Object) (Js.b(Js.ch(q7089.no_2164, (Object) (Js.n(Js.ch(q7089.fase_2158, t_2174, x_2171, y_2172, z_2173))), x_2171, y_2172, z_2173)));
});
q7089.cai_2175 = ((Fn) (eu7094, a7094) -> {
Object x_2176 = Js.arg(a7094, 0);
Object y_2177 = Js.arg(a7094, 1);
Object z_2178 = Js.arg(a7094, 2);
final Object t_2179 = Js.arg(a7094, 3);
final double ate_2180 = Js.arg(a7094, 4) == null ? 14. : (Js.n(Js.arg(a7094, 4)));
x_2176 = (Object) (Math.floor(Js.n(x_2176)));
z_2178 = (Object) (Math.floor(Js.n(z_2178)));
y_2177 = (Object) (Math.floor(Js.n(y_2177)));
{
double i_2181 = 0.;
for (; (i_2181 < ate_2180); Js.nada((i_2181 = i_2181 + 1.) - 1), Js.nada((Js.n(y_2177 = (Object) ((Js.n(y_2177)) - 1.))) + 1)) {
if ((Js.b(Js.ch(q7089.sol_2170, x_2176, y_2177, z_2178, t_2179)))) {
return ((Js.b(i_2181)) || !((Js.b(Js.ch(q7089.sol_2170, x_2176, Js.soma(y_2177, (Object) (1.)), z_2178, t_2179))))) ? (Js.soma(y_2177, (Object) (1.))) : null;
}
}
}
return null;
});
q7089.B_2182 = (Arr) (p13.p(q7089.eu_, new Arr()));
q7089.I_2183 = new Arr();
return Js.SEGUE;
    }

    private Object f_7089_2(final Q7089 q7089) {
Object Ot3 = null; double dt4;
{
final Arr l8649 = Js.lista(q7089.L_2150);
for (int i8649 = 0; i8649 < l8649.n; i8649++) {
final Jo l_2184 = (Jo) (l8649.a[i8649]);
final double chegou_2185 = (p14.d(l_2184)) + ((Js.b((Ot3 = p15.g(l_2184))) ? (Js.n(Ot3)) : 0.035));
V3 n_2186 = (V3) null;
double e_2187 = 2.;
if (((((V3) (p16.g(l_2184))).y) <= 0.12)) {
final Object h_2188 = Js.ch(q7089.cai_2175, (Object) (((V3) (p17.g(l_2184))).x), (Object) ((Math.max(((V3) (p18.g(l_2184))).y, 0.5)) + 0.6), (Object) (((V3) (p19.g(l_2184))).z), (Object) (chegou_2185));
if ((h_2188 != null)) {
Js.nada(((V3) (p20.g(l_2184))).y = Js.n(Js.soma(h_2188, (Object) (0.02))));
n_2186 = this.v_7096(0., 1., 0.);
p21.p(l_2184, Js.soma(h_2188, (Object) (0.01)));
p22.pd(l_2184, 1.);
}
} else {
final V3 d_2189 = (((V3) (p23.g(l_2184))).clone()).sub((V3) (p24.g(l_2184)));
final double D_2190 = d_2189.length();
d_2189.divideScalar(D_2190);
final Js.RO<Arr> u_2191 = new Js.RO<Arr>(new Arr((Object) (Math.floor(((V3) (p25.g(l_2184))).x)), (Object) (Math.floor(((V3) (p26.g(l_2184))).y)), (Object) (Math.floor(((V3) (p27.g(l_2184))).z))));
if (!((Js.b(Js.ch(q7089.sol_2170, Js.junta(Js.esp(u_2191.v), (Object) (chegou_2185))))))) {
{
double s_2192 = 0.1;
for (; (s_2192 < (D_2190 + 0.35)); s_2192 = s_2192 + 0.1) {
final V3 p_2193 = (((V3) (p28.g(l_2184))).clone()).addScaledVector(d_2189, s_2192);
final Arr w_2194 = new Arr((Object) (Math.floor(p_2193.x)), (Object) (Math.floor(p_2193.y)), (Object) (Math.floor(p_2193.z)));
if (((((Js.n(w_2194.get(0.))) == (Js.n(u_2191.v.get(0.)))) && ((Js.n(w_2194.get(1.))) == (Js.n(u_2191.v.get(1.))))) && ((Js.n(w_2194.get(2.))) == (Js.n(u_2191.v.get(2.)))))) {
continue;
}
if ((Js.b(Js.ch(q7089.sol_2170, Js.junta(Js.esp(w_2194), (Object) (chegou_2185)))))) {
e_2187 = (Js.n((((new Arr((Object) (0.), (Object) (1.), (Object) (2.))).filter(((Fn) (eu7097, a7097) -> {
final Object i_2195 = Js.arg(a7097, 0);
return (Object) ((Js.n(Js.get(w_2194, i_2195))) != (Js.n(Js.get(u_2191.v, i_2195))));
}))).sort(((Fn) (eu7098, a7098) -> {
final Object i_2196 = Js.arg(a7098, 0);
final Object j_2197 = Js.arg(a7098, 1);
return (Object) ((Math.abs(d_2189.getComponent(Js.z(j_2197)))) - (Math.abs(d_2189.getComponent(Js.z(i_2196)))));
}))).get(0.))) + 1.;
final double sg_2198 = Js.b((dt4 = -(Js.sign(d_2189.getComponent(e_2187 - 1.))))) ? dt4 : 1.;
n_2186 = (this.v_7096(0., 0., 0.)).setComponent(e_2187 - 1., sg_2198);
p_2193.setComponent(e_2187 - 1., (sg_2198 > 0.) ? ((Js.n(w_2194.get(e_2187 - 1.))) + 1.) : (Js.n(w_2194.get(e_2187 - 1.))));
Js.nada((((V3) (p29.g(l_2184))).copy(p_2193)).addScaledVector(n_2186, 0.02));
break;
}
u_2191.v = w_2194;
}
}
}
}
if (!(((n_2186) != null))) {
q7089.B_2182.push(new Jo(F0, (((V3) (p30.g(l_2184))).clone()).lerp((V3) (p31.g(l_2184)), 0.5), (Object) (p32.d(l_2184)), (Object) (p33.d(l_2184)), (Object) (1. + ((p34.d(l_2184)) * 45.)), (Object) (q7089.luz_2153 * 0.55)));
continue;
}
final double R_2199 = Math.min(q7089.maxR_2155, ((0.26 + ((p35.d(l_2184)) * 17.))) * ((0.75 + (0.6 * (Js.n(Js.ch(q7089.r_2154)))))));
final double px_2200 = (R_2199 > 1.3) ? 0.125 : 0.0625;
final double sem_2201 = Js.n(Js.ch(q7089.r_2154));
final double at_2202 = Math.min(q7089.fim_2151 - 0.02, q7089.fim_2151 - (0.9 * (Js.n(Js.ch(q7089.r_2154)))));
final double i0_2203 = e_2187 - 1.;
final Arr d8650 = (i0_2203 == 0.) ? (new Arr((Object) (2.), (Object) (1.))) : ((i0_2203 == 1.) ? (new Arr((Object) (0.), (Object) (2.))) : (new Arr((Object) (0.), (Object) (1.))));
final double iu_2204 = Js.n(d8650.get(0.));
final double iv_2205 = Js.n(d8650.get(1.));
final double sg_2206 = n_2186.getComponent(i0_2203);
final Arr c_2207 = (new Arr((Object) (0.), (Object) (1.), (Object) (2.))).map(((Fn) (eu7100, a7100) -> {
final Object i_2208 = Js.arg(a7100, 0);
return (Object) (((V3) (p36.g(l_2184))).getComponent(Js.z(i_2208)));
}));
Js.n(c_2207.put(i0_2203, (Object) (Js.round(Js.n(c_2207.get(i0_2203))))));
Js.n(c_2207.put(iu_2204, (Object) ((((Math.floor((Js.n(c_2207.get(iu_2204))) / px_2200)) + 0.5)) * px_2200)));
Js.n(c_2207.put(iv_2205, (Object) ((((Math.floor((Js.n(c_2207.get(iv_2205))) / px_2200)) + 0.5)) * px_2200)));
{
double a_2209 = Math.floor((Js.n(c_2207.get(iu_2204))) - R_2199);
for (; (a_2209 <= (Math.floor((Js.n(c_2207.get(iu_2204))) + R_2199))); a_2209 = a_2209 + 1.) {
{
double b_2210 = Math.floor((Js.n(c_2207.get(iv_2205))) - R_2199);
for (; (b_2210 <= (Math.floor((Js.n(c_2207.get(iv_2205))) + R_2199))); b_2210 = b_2210 + 1.) {
final Arr q_2211 = new Arr((Object) (0.), (Object) (0.), (Object) (0.));
Js.n(q_2211.put(iu_2204, (Object) (a_2209)));
Js.n(q_2211.put(iv_2205, (Object) (b_2210)));
Object pl_2212 = (Object) (Js.n(c_2207.get(i0_2203)));
if ((i0_2203 == 1.)) {
pl_2212 = Js.ch(q7089.cai_2175, (Object) (a_2209), Js.soma(pl_2212, (Object) (0.5)), (Object) (b_2210), (Object) (chegou_2185), (Object) (3.));
if ((pl_2212 == null)) {
continue;
}
Js.n(q_2211.put(1., (Object) ((Js.n(pl_2212)) - 1.)));
} else {
q_2211.put(i0_2203, (sg_2206 > 0.) ? ((Object) ((Js.n(pl_2212)) - 1.)) : pl_2212);
final Arr fo_2213 = Js.from(q_2211);
fo_2213.put(i0_2203, Js.soma(Js.get(fo_2213, i0_2203), (Object) (sg_2206)));
if ((!((Js.b(Js.ch(q7089.sol_2170, Js.junta(Js.esp(q_2211), (Object) (chegou_2185)))))) || (Js.b(Js.ch(q7089.sol_2170, Js.junta(Js.esp(fo_2213), (Object) (chegou_2185))))))) {
continue;
}
}
double some_2214 = at_2202;
{
double k_2215 = Js.n(Js.ch(q7089.fase_2158, Js.junta((Object) (chegou_2185), Js.esp(q_2211))));
for (; ((k_2215 + 1.) < ((double) this.m_palco.fases_813.n)); k_2215 = k_2215 + 1.) {
if (!((Js.b(Js.ch(q7089.no_2164, Js.junta((Object) (k_2215 + 1.), Js.esp(q_2211))))))) {
some_2214 = Math.min(some_2214, Js.n(Js.ch(q7089.quando_2152, Js.junta((Object) (k_2215), Js.esp(q_2211)))));
break;
}
}
}
if ((some_2214 < (chegou_2185 + 0.05))) {
continue;
}
final Arr C_2216 = new Arr((Object) (0.), (Object) (0.), (Object) (0.));
C_2216.put(i0_2203, pl_2212);
Js.n(C_2216.put(iu_2204, (Object) (a_2209 + 0.5)));
Js.n(C_2216.put(iv_2205, (Object) (b_2210 + 0.5)));
q7089.I_2183.push(new Arr(new Arr(Js.junta(Js.esp(C_2216), (Object) (chegou_2185))), new Arr((Object) ((a_2209 + 0.5) - (Js.n(c_2207.get(iu_2204)))), (Object) ((b_2210 + 0.5) - (Js.n(c_2207.get(iv_2205)))), (Object) (R_2199), (Object) (sem_2201)), new Arr((Object) (sg_2206 * e_2187), (Object) (some_2214), (Object) (px_2200), (Object) (0.8 + (0.3 * (Js.n(Js.ch(q7089.r_2154))))))));
}
}
}
}
q7089.B_2182.push(new Jo(F1, (((V3) (p37.g(l_2184))).clone()).addScaledVector(n_2186, 0.22 + ((p38.d(l_2184)) * 9.)), ((V3) (p39.g(l_2184))).clone(), n_2186, (Object) (chegou_2185), (Object) (p40.d(l_2184)), (Object) (1.1 + ((p41.d(l_2184)) * 62.)), (Object) (q7089.luz_2153), (Object) (p42.d(l_2184)), (Object) (1.)));
}
}
return Js.SEGUE;
    }

    private Object f_7089_3(final Q7089 q7089) {

Js.nada((Jo) (p43.p(q7089.eu_, new Jo(F2, new Jo(F3, (Object) (-9.))))));
Js.nada((Jo) (p44.p(q7089.eu_, this.m_fx.U_737)));
q7089.N_2217 = (double) q7089.I_2183.n;
q7089.g_2218 = Geo.copias();
q7089.b_2219 = Geo.plano(1., 1.);
q7089.g_2218.index = q7089.b_2219.index;
q7089.g_2218.setAttribute("position", (At) (p45.g(q7089.b_2219.attributes)));
Js.nada((new Arr("iA", "iB", "iC")).forEach(((Fn) (eu7101, a7101) -> {
final Object k_2220 = Js.arg(a7101, 0);
final Object i_2221 = Js.arg(a7101, 1);
return q7089.g_2218.setAttribute(k_2220, At.copia(new Num.F32(q7089.I_2183.flatMap(((Fn) (eu7102, a7102) -> {
final Object x_2222 = Js.arg(a7102, 0);
return (Arr) (Js.get(x_2222, i_2221));
}))), 4.));
})));
q7089.g_2218.instanceCount = q7089.N_2217;
p46.pd(q7089.eu_, q7089.N_2217);
Js.nada((Mesh) (p50.p(q7089.eu_, this.m_palco.bota_6973(q7089.g_2218, this.m_fx.mat_6950(new Jo().com("vertexShader", (String) (p47.g(this.G_2147))).com("fragmentShader", (String) (p48.g(this.G_2147))).com("uniforms", (Jo) (p49.g(q7089.eu_))).com("side", (Object) (Tc.DoubleSide)).copiaDe(this.m_palco.ALFA_965)), (Object) (1.), (Object) null))));
Js.nada((Arr) (p52.p(q7089.eu_, q7089.B_2182.filter(((Fn) (eu7103, a7103) -> {
final Object x_2223 = Js.arg(a7103, 0);
return p51.g(x_2223);
})))));
return Js.SEGUE;
    }

    private void inicio0() {
{
this.Z_2131 = this.m_golpes_glsl.G_1193;
this.NL_2146 = 8.;
}
{
this.G_2147 = new Jo();
}
{
Js.nada((String) (p4.p(this.G_2147, ((String) (p2.g(this.Z_2131))) + ("in vec4 iA,iB,iC; uniform float uK; out vec2 vL; out vec3 vW; flat out vec4 vI; flat out vec2 vJ; void main(){ float q=uK-iA.w; vI=vec4(iB.z,iB.w*61.,q,iC.w); vJ=vec2(ss(iC.y-1.1,iC.y,uK),iC.z); vL=iB.xy+position.xy; vW=vec3(0.); if(q<0.||uK>iC.y){ " + ((String) (p3.g(this.Z_2131))) + " return; }\n float e=abs(iC.x); vec3 n=e<1.5?vec3(1.,0.,0.):e<2.5?vec3(0.,1.,0.):vec3(0.,0.,1.), X=e<1.5?vec3(0.,0.,1.):vec3(1.,0.,0.), Y=e<1.5||e>2.5?vec3(0.,1.,0.):vec3(0.,0.,1.); vec3 p=iA.xyz+X*position.x+Y*position.y; p+=n*sign(iC.x)*(.006+.0007*length(p-uCam)); vW=p; gl_Position=projectionMatrix*viewMatrix*vec4(p,1.); }"))));
}
{
Js.nada((String) (p6.p(this.G_2147, ((String) (p5.g(this.Z_2131))) + ("in vec2 vL; in vec3 vW; flat in vec4 vI; flat in vec2 vJ; out vec4 o;\nfloat galho(float a, float r, float N, float s, float de, float px){ float x=(a/6.28318+.5)*N+s, id=mod(floor(x),N), h=h1(vec3(id,s,3.)), c=(h1(vec3(id,s,9.))-.5)*.5, L=de+(1.-de)*(.30+.70*h); float d=abs(fract(x)-.5-c)*6.28318/N*r*vI.x; return r>de&&r<L?step(d,max(px*.55,px*1.6*(1.-r/L))):0.; }\nvoid main(){ float px=vJ.y; vec2 g=(floor(vL/px)+.5)*px; float r=length(g)/vI.x, s=vI.y; o=vec4(0.); if(r>1.) discard; vec3 q=vec3(g/vI.x,s); float a=atan(g.y,g.x), to=gn(q*2.6)*1.5*ss(0.,.5,r)+gn(q*6.5+3.)*.55*ss(.1,.6,r), id=h1(vec3(floor(vL/px),s)); a=mod(a+to+3.14159,6.28318)-3.14159;\n float N=4.+floor(h1(vec3(s,1.,1.))*3.), v=max(galho(a,r,N,0.,0.,px),galho(a,r,N*2.,.25,.30,px)); float m=step(r,.15+.10*gn(q*5.)), f=step(id,(1.-r)*(1.-r)*.62);\n float nasce=step(r,vI.z/.07), t=max(vI.z-r*.12,0.), ca=exp(-t*1.5)*vI.w, bra=ca*(.82+.18*sin(uT*9.+id*6.)); float k=max(v,m); if(nasce<.5||max(k,f)<.5||id<vJ.x*1.02) discard;\n vec3 c=mix(vec3(.010,.013,.009),vec3(.085,.032,.009),step(.66,h1(vec3(floor(vL/px),s+5.)))*ss(.15,.6,1.-ca)); float al=k>.5?.93:.50; if(k>.5) c=mix(c,en(.22+.50*bra*(1.-.5*r)),ss(.05,.30,bra)); else c+=en(.3)*bra*.25;\n o=vec4(c*al,al)*(1.-ss(uFog.x*.8,uFog.y,length(vW-uCam))); }"))));
}
    }

    private void inicio1() {
{
this.Marcas_2148 = new Classe(null)
.faz(((Fn) (eu7089, a7089) -> {
final Q7089 q7089 = new Q7089();
q7089.eu_ = eu7089;
Object Ot0 = null;
Object Ot1 = null;
Object Ot2 = null;
Object Ot3 = null;
double dt4;
q7089.P_2149 = Js.arg(a7089, 0);
q7089.L_2150 = Js.arg(a7089, 1);
final Object a7089_2 = Js.arg(a7089, 2);
q7089.fim_2151 = Js.n(p7.g(a7089_2));
q7089.quando_2152 = (Ot0 = p8.g(a7089_2)) == null ? (((Fn) (eu7090, a7090) -> {
return (Object) (1000000000.);
})) : Ot0;
q7089.luz_2153 = (Ot1 = p9.g(a7089_2)) == null ? 0.3 : (Js.n(Ot1));
q7089.r_2154 = p10.g(a7089_2);
q7089.maxR_2155 = (Ot2 = p11.g(a7089_2)) == null ? 2.6 : (Js.n(Ot2));
this.f_7089_1(q7089);
this.f_7089_2(q7089);
this.f_7089_3(q7089);
return null;
}))
.m("fagulhas", ((Fn) (eu7104, a7104) -> {
final Object r_2224 = Js.arg(a7104, 0);
final double n_2225 = Js.arg(a7104, 1) == null ? 5. : (Js.n(Js.arg(a7104, 1)));
return ((Arr) (p53.g(eu7104))).flatMap(((Fn) (eu7105, a7105) -> {
final Object b_2226 = Js.arg(a7105, 0);
return Js.from(new Jo(F4, (Object) (n_2225)), ((Fn) (eu7106, a7106) -> {
final double e_2227 = 0.6 + ((p54.d(b_2226)) * 30.);
return new Jo(F5, (((V3) (p55.g(b_2226))).clone()).addScaledVector((V3) (p56.g(b_2226)), 0.03), (this.m_golpes_fim.cone_7066(r_2224, (V3) (p57.g(b_2226)), 1.3)).multiplyScalar(((1. + (3. * (Js.n(Js.ch(r_2224)))))) * e_2227), (Object) ((p58.d(b_2226)) * ((0.55 + (0.9 * (Js.n(Js.ch(r_2224))))))), (Object) ((p59.d(b_2226)) + (0.05 * (Js.n(Js.ch(r_2224))))), (Object) (0.2 + (0.45 * (Js.n(Js.ch(r_2224))))), (Object) (11.), (Object) (0.8));
}));
}));
}))
.m("em", ((Fn) (eu7107, a7107) -> {
final Object t_2228 = Js.arg(a7107, 0);
p62.p((Jo) (p61.g((Jo) (p60.g(eu7107)))), t_2228);
Js.nada(((Mesh) (p63.g(eu7107))).visible = ((p64.d(eu7107)) > 0.) && ((Js.n(t_2228)) > 0.));
final Jo U_2229 = (Jo) (p65.g(eu7107));
final Arr S_2230 = new Arr();
{
final Arr l8651 = (Arr) (p66.g(eu7107));
for (int i8651 = 0; i8651 < l8651.n; i8651++) {
final Jo b_2231 = (Jo) (l8651.a[i8651]);
final double q_2232 = (Js.n(t_2228)) - (p67.d(b_2231));
if (((q_2232 < 0.) || (q_2232 > ((p68.d(b_2231)) + 0.7)))) {
continue;
}
final double k_2233 = q_2232 / (p69.d(b_2231));
final double fk_2234 = (k_2233 * 3.) % 1.;
final double f_2235 = (k_2233 < 1.) ? (((p70.d(b_2231)) * ((0.45 + (0.75 * (Js.exp((-fk_2234) * 4.)))))) * ((1. - (0.3 * k_2233)))) : ((Js.b(p73.g(b_2231))) ? (((p71.d(b_2231)) * 0.26) * (Js.exp((-((q_2232 - (p72.d(b_2231))))) * 5.))) : 0.);
if ((f_2235 > 0.004)) {
S_2230.push(new Arr((Object) (f_2235), b_2231));
}
}
}
S_2230.sort(((Fn) (eu7109, a7109) -> {
final Object a_2236 = Js.arg(a7109, 0);
final Object b_2237 = Js.arg(a7109, 1);
return (Object) (((Js.n(Js.get(b_2237, 0.))) * (p74.d((Jo) (Js.get(b_2237, 1.))))) - ((Js.n(Js.get(a_2236, 0.))) * (p75.d((Jo) (Js.get(a_2236, 1.))))));
}));
final double n_2238 = p77.pd((Jo) (p76.g(U_2229)), Math.min(this.NL_2146, (double) S_2230.n));
{
double i_2239 = 0.;
for (; (i_2239 < n_2238); i_2239 = i_2239 + 1.) {
final Arr d8652 = (Arr) (S_2230.get(i_2239));
final double f_2240 = Js.n(d8652.get(0.));
final Jo b_2241 = (Jo) (d8652.get(1.));
Js.nada(((V4) (((Arr) (p79.g((Jo) (p78.g(U_2229))))).get(i_2239))).set(((V3) (p80.g(b_2241))).x, ((V3) (p81.g(b_2241))).y, ((V3) (p82.g(b_2241))).z, f_2240));
Js.n(((Arr) (p84.g((Jo) (p83.g(U_2229))))).put(i_2239, (Object) (p85.d(b_2241))));
}
}
return null;
}));
}
    }

    private void inicio2() {
{
Js.nada((Classe) (p86.p(this.m_golpes_fim.Fim_1500, this.Marcas_2148)));
}
{
Js.nada((Jo) (p87.p(this.m_golpes_fim.Fim_1500, this.G_2147)));
}
    }
}
