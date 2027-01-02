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
    Jo Z_2135;
    double NL_2150 = Double.NaN;
    Jo G_2151;
    Classe Marcas_2152;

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

    private static final class Q7265 {
        Object eu_;
        Object P_2153;
        Object L_2154;
        double fim_2155;
        Object quando_2156;
        double luz_2157;
        Object r_2158;
        double maxR_2159;
        Jo M_2160;
        Arr W_2161;
        Fn fase_2162;
        Fn no_2168;
        Fn sol_2174;
        Fn cai_2179;
        Arr B_2186;
        Arr I_2187;
        double N_2221;
        Geo g_2222;
        Geo b_2223;
    }

    V3 v_7272(double x_2147, double y_2148, double z_2149) {
return new V3(x_2147, y_2148, z_2149);
    }

    private Object f_7265_1(final Q7265 q7265) {

q7265.M_2160 = this.m_mundo.Mundo_166;
q7265.W_2161 = this.m_palco.fases_814;
q7265.fase_2162 = ((Fn) (eu7267, a7267) -> {
final Object t_2163 = Js.arg(a7267, 0);
final Object x_2164 = Js.arg(a7267, 1);
final Object y_2165 = Js.arg(a7267, 2);
final Object z_2166 = Js.arg(a7267, 3);
double k_2167 = 0.;
while ((((k_2167 + 1.) < ((double) this.m_palco.fases_814.n)) && ((Js.n(t_2163)) >= (Js.n(Js.ch(q7265.quando_2156, (Object) (k_2167), x_2164, y_2165, z_2166)))))) {
k_2167 = k_2167 + 1.;
}
return (Object) (k_2167);
});
q7265.no_2168 = ((Fn) (eu7268, a7268) -> {
final Object k_2169 = Js.arg(a7268, 0);
final Object x_2170 = Js.arg(a7268, 1);
final Object y_2171 = Js.arg(a7268, 2);
final Object z_2172 = Js.arg(a7268, 3);
if (!((this.m_mundo.dentro_7071(Js.n(x_2170), Js.n(y_2171), Js.n(z_2172))))) {
return (Object) ((Js.n(y_2171)) < 0.);
}
final double b_2173 = ((Vox) (p12.g((Jo) (Js.get(this.m_palco.fases_814, k_2169))))).get(this.m_mundo.idx_7070(Js.n(x_2170), Js.n(y_2171), Js.n(z_2172)));
return (Object) (((!(!((Js.b(b_2173))))) && (b_2173 != 13.)) && (b_2173 != 9.));
});
q7265.sol_2174 = ((Fn) (eu7269, a7269) -> {
final Object x_2175 = Js.arg(a7269, 0);
final Object y_2176 = Js.arg(a7269, 1);
final Object z_2177 = Js.arg(a7269, 2);
final Object t_2178 = Js.arg(a7269, 3);
return (Object) (Js.b(Js.ch(q7265.no_2168, (Object) (Js.n(Js.ch(q7265.fase_2162, t_2178, x_2175, y_2176, z_2177))), x_2175, y_2176, z_2177)));
});
q7265.cai_2179 = ((Fn) (eu7270, a7270) -> {
Object x_2180 = Js.arg(a7270, 0);
Object y_2181 = Js.arg(a7270, 1);
Object z_2182 = Js.arg(a7270, 2);
final Object t_2183 = Js.arg(a7270, 3);
final double ate_2184 = Js.arg(a7270, 4) == null ? 14. : (Js.n(Js.arg(a7270, 4)));
x_2180 = (Object) (Math.floor(Js.n(x_2180)));
z_2182 = (Object) (Math.floor(Js.n(z_2182)));
y_2181 = (Object) (Math.floor(Js.n(y_2181)));
{
double i_2185 = 0.;
for (; (i_2185 < ate_2184); Js.nada((i_2185 = i_2185 + 1.) - 1), Js.nada((Js.n(y_2181 = (Object) ((Js.n(y_2181)) - 1.))) + 1)) {
if ((Js.b(Js.ch(q7265.sol_2174, x_2180, y_2181, z_2182, t_2183)))) {
return ((Js.b(i_2185)) || !((Js.b(Js.ch(q7265.sol_2174, x_2180, Js.soma(y_2181, (Object) (1.)), z_2182, t_2183))))) ? (Js.soma(y_2181, (Object) (1.))) : null;
}
}
}
return null;
});
q7265.B_2186 = (Arr) (p13.p(q7265.eu_, new Arr()));
q7265.I_2187 = new Arr();
return Js.SEGUE;
    }

    private Object f_7265_2(final Q7265 q7265) {
Object Ot3 = null; double dt4;
{
final Arr l8881 = Js.lista(q7265.L_2154);
for (int i8881 = 0; i8881 < l8881.n; i8881++) {
final Jo l_2188 = (Jo) (l8881.a[i8881]);
final double chegou_2189 = (p14.d(l_2188)) + ((Js.b((Ot3 = p15.g(l_2188))) ? (Js.n(Ot3)) : 0.035));
V3 n_2190 = (V3) null;
double e_2191 = 2.;
if (((((V3) (p16.g(l_2188))).y) <= 0.12)) {
final Object h_2192 = Js.ch(q7265.cai_2179, (Object) (((V3) (p17.g(l_2188))).x), (Object) ((Math.max(((V3) (p18.g(l_2188))).y, 0.5)) + 0.6), (Object) (((V3) (p19.g(l_2188))).z), (Object) (chegou_2189));
if ((h_2192 != null)) {
Js.nada(((V3) (p20.g(l_2188))).y = Js.n(Js.soma(h_2192, (Object) (0.02))));
n_2190 = this.v_7272(0., 1., 0.);
p21.p(l_2188, Js.soma(h_2192, (Object) (0.01)));
p22.pd(l_2188, 1.);
}
} else {
final V3 d_2193 = (((V3) (p23.g(l_2188))).clone()).sub((V3) (p24.g(l_2188)));
final double D_2194 = d_2193.length();
d_2193.divideScalar(D_2194);
final Js.RO<Arr> u_2195 = new Js.RO<Arr>(new Arr((Object) (Math.floor(((V3) (p25.g(l_2188))).x)), (Object) (Math.floor(((V3) (p26.g(l_2188))).y)), (Object) (Math.floor(((V3) (p27.g(l_2188))).z))));
if (!((Js.b(Js.ch(q7265.sol_2174, Js.junta(Js.esp(u_2195.v), (Object) (chegou_2189))))))) {
{
double s_2196 = 0.1;
for (; (s_2196 < (D_2194 + 0.35)); s_2196 = s_2196 + 0.1) {
final V3 p_2197 = (((V3) (p28.g(l_2188))).clone()).addScaledVector(d_2193, s_2196);
final Arr w_2198 = new Arr((Object) (Math.floor(p_2197.x)), (Object) (Math.floor(p_2197.y)), (Object) (Math.floor(p_2197.z)));
if (((((Js.n(w_2198.get(0.))) == (Js.n(u_2195.v.get(0.)))) && ((Js.n(w_2198.get(1.))) == (Js.n(u_2195.v.get(1.))))) && ((Js.n(w_2198.get(2.))) == (Js.n(u_2195.v.get(2.)))))) {
continue;
}
if ((Js.b(Js.ch(q7265.sol_2174, Js.junta(Js.esp(w_2198), (Object) (chegou_2189)))))) {
e_2191 = (Js.n((((new Arr((Object) (0.), (Object) (1.), (Object) (2.))).filter(((Fn) (eu7273, a7273) -> {
final Object i_2199 = Js.arg(a7273, 0);
return (Object) ((Js.n(Js.get(w_2198, i_2199))) != (Js.n(Js.get(u_2195.v, i_2199))));
}))).sort(((Fn) (eu7274, a7274) -> {
final Object i_2200 = Js.arg(a7274, 0);
final Object j_2201 = Js.arg(a7274, 1);
return (Object) ((Math.abs(d_2193.getComponent(Js.z(j_2201)))) - (Math.abs(d_2193.getComponent(Js.z(i_2200)))));
}))).get(0.))) + 1.;
final double sg_2202 = Js.b((dt4 = -(Js.sign(d_2193.getComponent(e_2191 - 1.))))) ? dt4 : 1.;
n_2190 = (this.v_7272(0., 0., 0.)).setComponent(e_2191 - 1., sg_2202);
p_2197.setComponent(e_2191 - 1., (sg_2202 > 0.) ? ((Js.n(w_2198.get(e_2191 - 1.))) + 1.) : (Js.n(w_2198.get(e_2191 - 1.))));
Js.nada((((V3) (p29.g(l_2188))).copy(p_2197)).addScaledVector(n_2190, 0.02));
break;
}
u_2195.v = w_2198;
}
}
}
}
if (!(((n_2190) != null))) {
q7265.B_2186.push(new Jo(F0, (((V3) (p30.g(l_2188))).clone()).lerp((V3) (p31.g(l_2188)), 0.5), (Object) (p32.d(l_2188)), (Object) (p33.d(l_2188)), (Object) (1. + ((p34.d(l_2188)) * 45.)), (Object) (q7265.luz_2157 * 0.55)));
continue;
}
final double R_2203 = Math.min(q7265.maxR_2159, ((0.26 + ((p35.d(l_2188)) * 17.))) * ((0.75 + (0.6 * (Js.n(Js.ch(q7265.r_2158)))))));
final double px_2204 = (R_2203 > 1.3) ? 0.125 : 0.0625;
final double sem_2205 = Js.n(Js.ch(q7265.r_2158));
final double at_2206 = Math.min(q7265.fim_2155 - 0.02, q7265.fim_2155 - (0.9 * (Js.n(Js.ch(q7265.r_2158)))));
final double i0_2207 = e_2191 - 1.;
final Arr d8882 = (i0_2207 == 0.) ? (new Arr((Object) (2.), (Object) (1.))) : ((i0_2207 == 1.) ? (new Arr((Object) (0.), (Object) (2.))) : (new Arr((Object) (0.), (Object) (1.))));
final double iu_2208 = Js.n(d8882.get(0.));
final double iv_2209 = Js.n(d8882.get(1.));
final double sg_2210 = n_2190.getComponent(i0_2207);
final Arr c_2211 = (new Arr((Object) (0.), (Object) (1.), (Object) (2.))).map(((Fn) (eu7276, a7276) -> {
final Object i_2212 = Js.arg(a7276, 0);
return (Object) (((V3) (p36.g(l_2188))).getComponent(Js.z(i_2212)));
}));
Js.n(c_2211.put(i0_2207, (Object) (Js.round(Js.n(c_2211.get(i0_2207))))));
Js.n(c_2211.put(iu_2208, (Object) ((((Math.floor((Js.n(c_2211.get(iu_2208))) / px_2204)) + 0.5)) * px_2204)));
Js.n(c_2211.put(iv_2209, (Object) ((((Math.floor((Js.n(c_2211.get(iv_2209))) / px_2204)) + 0.5)) * px_2204)));
{
double a_2213 = Math.floor((Js.n(c_2211.get(iu_2208))) - R_2203);
for (; (a_2213 <= (Math.floor((Js.n(c_2211.get(iu_2208))) + R_2203))); a_2213 = a_2213 + 1.) {
{
double b_2214 = Math.floor((Js.n(c_2211.get(iv_2209))) - R_2203);
for (; (b_2214 <= (Math.floor((Js.n(c_2211.get(iv_2209))) + R_2203))); b_2214 = b_2214 + 1.) {
final Arr q_2215 = new Arr((Object) (0.), (Object) (0.), (Object) (0.));
Js.n(q_2215.put(iu_2208, (Object) (a_2213)));
Js.n(q_2215.put(iv_2209, (Object) (b_2214)));
Object pl_2216 = (Object) (Js.n(c_2211.get(i0_2207)));
if ((i0_2207 == 1.)) {
pl_2216 = Js.ch(q7265.cai_2179, (Object) (a_2213), Js.soma(pl_2216, (Object) (0.5)), (Object) (b_2214), (Object) (chegou_2189), (Object) (3.));
if ((pl_2216 == null)) {
continue;
}
Js.n(q_2215.put(1., (Object) ((Js.n(pl_2216)) - 1.)));
} else {
q_2215.put(i0_2207, (sg_2210 > 0.) ? ((Object) ((Js.n(pl_2216)) - 1.)) : pl_2216);
final Arr fo_2217 = Js.from(q_2215);
fo_2217.put(i0_2207, Js.soma(Js.get(fo_2217, i0_2207), (Object) (sg_2210)));
if ((!((Js.b(Js.ch(q7265.sol_2174, Js.junta(Js.esp(q_2215), (Object) (chegou_2189)))))) || (Js.b(Js.ch(q7265.sol_2174, Js.junta(Js.esp(fo_2217), (Object) (chegou_2189))))))) {
continue;
}
}
double some_2218 = at_2206;
{
double k_2219 = Js.n(Js.ch(q7265.fase_2162, Js.junta((Object) (chegou_2189), Js.esp(q_2215))));
for (; ((k_2219 + 1.) < ((double) this.m_palco.fases_814.n)); k_2219 = k_2219 + 1.) {
if (!((Js.b(Js.ch(q7265.no_2168, Js.junta((Object) (k_2219 + 1.), Js.esp(q_2215))))))) {
some_2218 = Math.min(some_2218, Js.n(Js.ch(q7265.quando_2156, Js.junta((Object) (k_2219), Js.esp(q_2215)))));
break;
}
}
}
if ((some_2218 < (chegou_2189 + 0.05))) {
continue;
}
final Arr C_2220 = new Arr((Object) (0.), (Object) (0.), (Object) (0.));
C_2220.put(i0_2207, pl_2216);
Js.n(C_2220.put(iu_2208, (Object) (a_2213 + 0.5)));
Js.n(C_2220.put(iv_2209, (Object) (b_2214 + 0.5)));
q7265.I_2187.push(new Arr(new Arr(Js.junta(Js.esp(C_2220), (Object) (chegou_2189))), new Arr((Object) ((a_2213 + 0.5) - (Js.n(c_2211.get(iu_2208)))), (Object) ((b_2214 + 0.5) - (Js.n(c_2211.get(iv_2209)))), (Object) (R_2203), (Object) (sem_2205)), new Arr((Object) (sg_2210 * e_2191), (Object) (some_2218), (Object) (px_2204), (Object) (0.8 + (0.3 * (Js.n(Js.ch(q7265.r_2158))))))));
}
}
}
}
q7265.B_2186.push(new Jo(F1, (((V3) (p37.g(l_2188))).clone()).addScaledVector(n_2190, 0.22 + ((p38.d(l_2188)) * 9.)), ((V3) (p39.g(l_2188))).clone(), n_2190, (Object) (chegou_2189), (Object) (p40.d(l_2188)), (Object) (1.1 + ((p41.d(l_2188)) * 62.)), (Object) (q7265.luz_2157), (Object) (p42.d(l_2188)), (Object) (1.)));
}
}
return Js.SEGUE;
    }

    private Object f_7265_3(final Q7265 q7265) {

Js.nada((Jo) (p43.p(q7265.eu_, new Jo(F2, new Jo(F3, (Object) (-9.))))));
Js.nada((Jo) (p44.p(q7265.eu_, this.m_fx.U_738)));
q7265.N_2221 = (double) q7265.I_2187.n;
q7265.g_2222 = Geo.copias();
q7265.b_2223 = Geo.plano(1., 1.);
q7265.g_2222.index = q7265.b_2223.index;
q7265.g_2222.setAttribute("position", (At) (p45.g(q7265.b_2223.attributes)));
Js.nada((new Arr("iA", "iB", "iC")).forEach(((Fn) (eu7277, a7277) -> {
final Object k_2224 = Js.arg(a7277, 0);
final Object i_2225 = Js.arg(a7277, 1);
return q7265.g_2222.setAttribute(k_2224, At.copia(new Num.F32(q7265.I_2187.flatMap(((Fn) (eu7278, a7278) -> {
final Object x_2226 = Js.arg(a7278, 0);
return (Arr) (Js.get(x_2226, i_2225));
}))), 4.));
})));
q7265.g_2222.instanceCount = q7265.N_2221;
p46.pd(q7265.eu_, q7265.N_2221);
Js.nada((Mesh) (p50.p(q7265.eu_, this.m_palco.bota_7149(q7265.g_2222, this.m_fx.mat_7126(new Jo().com("vertexShader", (String) (p47.g(this.G_2151))).com("fragmentShader", (String) (p48.g(this.G_2151))).com("uniforms", (Jo) (p49.g(q7265.eu_))).com("side", (Object) (Tc.DoubleSide)).copiaDe(this.m_palco.ALFA_966)), (Object) (1.), (Object) null))));
Js.nada((Arr) (p52.p(q7265.eu_, q7265.B_2186.filter(((Fn) (eu7279, a7279) -> {
final Object x_2227 = Js.arg(a7279, 0);
return p51.g(x_2227);
})))));
return Js.SEGUE;
    }

    private void inicio0() {
{
this.Z_2135 = this.m_golpes_glsl.G_1194;
this.NL_2150 = 8.;
}
{
this.G_2151 = new Jo();
}
{
Js.nada((String) (p4.p(this.G_2151, ((String) (p2.g(this.Z_2135))) + ("in vec4 iA,iB,iC; uniform float uK; out vec2 vL; out vec3 vW; flat out vec4 vI; flat out vec2 vJ; void main(){ float q=uK-iA.w; vI=vec4(iB.z,iB.w*61.,q,iC.w); vJ=vec2(ss(iC.y-1.1,iC.y,uK),iC.z); vL=iB.xy+position.xy; vW=vec3(0.); if(q<0.||uK>iC.y){ " + ((String) (p3.g(this.Z_2135))) + " return; }\n float e=abs(iC.x); vec3 n=e<1.5?vec3(1.,0.,0.):e<2.5?vec3(0.,1.,0.):vec3(0.,0.,1.), X=e<1.5?vec3(0.,0.,1.):vec3(1.,0.,0.), Y=e<1.5||e>2.5?vec3(0.,1.,0.):vec3(0.,0.,1.); vec3 p=iA.xyz+X*position.x+Y*position.y; p+=n*sign(iC.x)*(.006+.0007*length(p-uCam)); vW=p; gl_Position=projectionMatrix*viewMatrix*vec4(p,1.); }"))));
}
{
Js.nada((String) (p6.p(this.G_2151, ((String) (p5.g(this.Z_2135))) + ("in vec2 vL; in vec3 vW; flat in vec4 vI; flat in vec2 vJ; out vec4 o;\nfloat galho(float a, float r, float N, float s, float de, float px){ float x=(a/6.28318+.5)*N+s, id=mod(floor(x),N), h=h1(vec3(id,s,3.)), c=(h1(vec3(id,s,9.))-.5)*.5, L=de+(1.-de)*(.30+.70*h); float d=abs(fract(x)-.5-c)*6.28318/N*r*vI.x; return r>de&&r<L?step(d,max(px*.55,px*1.6*(1.-r/L))):0.; }\nvoid main(){ float px=vJ.y; vec2 g=(floor(vL/px)+.5)*px; float r=length(g)/vI.x, s=vI.y; o=vec4(0.); if(r>1.) discard; vec3 q=vec3(g/vI.x,s); float a=atan(g.y,g.x), to=gn(q*2.6)*1.5*ss(0.,.5,r)+gn(q*6.5+3.)*.55*ss(.1,.6,r), id=h1(vec3(floor(vL/px),s)); a=mod(a+to+3.14159,6.28318)-3.14159;\n float N=4.+floor(h1(vec3(s,1.,1.))*3.), v=max(galho(a,r,N,0.,0.,px),galho(a,r,N*2.,.25,.30,px)); float m=step(r,.15+.10*gn(q*5.)), f=step(id,(1.-r)*(1.-r)*.62);\n float nasce=step(r,vI.z/.07), t=max(vI.z-r*.12,0.), ca=exp(-t*1.5)*vI.w, bra=ca*(.82+.18*sin(uT*9.+id*6.)); float k=max(v,m); if(nasce<.5||max(k,f)<.5||id<vJ.x*1.02) discard;\n vec3 c=mix(vec3(.010,.013,.009),vec3(.085,.032,.009),step(.66,h1(vec3(floor(vL/px),s+5.)))*ss(.15,.6,1.-ca)); float al=k>.5?.93:.50; if(k>.5) c=mix(c,en(.22+.50*bra*(1.-.5*r)),ss(.05,.30,bra)); else c+=en(.3)*bra*.25;\n o=vec4(c*al,al)*(1.-ss(uFog.x*.8,uFog.y,length(vW-uCam))); }"))));
}
    }

    private void inicio1() {
{
this.Marcas_2152 = new Classe(null)
.faz(((Fn) (eu7265, a7265) -> {
final Q7265 q7265 = new Q7265();
q7265.eu_ = eu7265;
Object Ot0 = null;
Object Ot1 = null;
Object Ot2 = null;
Object Ot3 = null;
double dt4;
q7265.P_2153 = Js.arg(a7265, 0);
q7265.L_2154 = Js.arg(a7265, 1);
final Object a7265_2 = Js.arg(a7265, 2);
q7265.fim_2155 = Js.n(p7.g(a7265_2));
q7265.quando_2156 = (Ot0 = p8.g(a7265_2)) == null ? (((Fn) (eu7266, a7266) -> {
return (Object) (1000000000.);
})) : Ot0;
q7265.luz_2157 = (Ot1 = p9.g(a7265_2)) == null ? 0.3 : (Js.n(Ot1));
q7265.r_2158 = p10.g(a7265_2);
q7265.maxR_2159 = (Ot2 = p11.g(a7265_2)) == null ? 2.6 : (Js.n(Ot2));
this.f_7265_1(q7265);
this.f_7265_2(q7265);
this.f_7265_3(q7265);
return null;
}))
.m("fagulhas", ((Fn) (eu7280, a7280) -> {
final Object r_2228 = Js.arg(a7280, 0);
final double n_2229 = Js.arg(a7280, 1) == null ? 5. : (Js.n(Js.arg(a7280, 1)));
return ((Arr) (p53.g(eu7280))).flatMap(((Fn) (eu7281, a7281) -> {
final Object b_2230 = Js.arg(a7281, 0);
return Js.from(new Jo(F4, (Object) (n_2229)), ((Fn) (eu7282, a7282) -> {
final double e_2231 = 0.6 + ((p54.d(b_2230)) * 30.);
return new Jo(F5, (((V3) (p55.g(b_2230))).clone()).addScaledVector((V3) (p56.g(b_2230)), 0.03), (this.m_golpes_fim.cone_7242(r_2228, (V3) (p57.g(b_2230)), 1.3)).multiplyScalar(((1. + (3. * (Js.n(Js.ch(r_2228)))))) * e_2231), (Object) ((p58.d(b_2230)) * ((0.55 + (0.9 * (Js.n(Js.ch(r_2228))))))), (Object) ((p59.d(b_2230)) + (0.05 * (Js.n(Js.ch(r_2228))))), (Object) (0.2 + (0.45 * (Js.n(Js.ch(r_2228))))), (Object) (11.), (Object) (0.8));
}));
}));
}))
.m("em", ((Fn) (eu7283, a7283) -> {
final Object t_2232 = Js.arg(a7283, 0);
p62.p((Jo) (p61.g((Jo) (p60.g(eu7283)))), t_2232);
Js.nada(((Mesh) (p63.g(eu7283))).visible = ((p64.d(eu7283)) > 0.) && ((Js.n(t_2232)) > 0.));
final Jo U_2233 = (Jo) (p65.g(eu7283));
final Arr S_2234 = new Arr();
{
final Arr l8883 = (Arr) (p66.g(eu7283));
for (int i8883 = 0; i8883 < l8883.n; i8883++) {
final Jo b_2235 = (Jo) (l8883.a[i8883]);
final double q_2236 = (Js.n(t_2232)) - (p67.d(b_2235));
if (((q_2236 < 0.) || (q_2236 > ((p68.d(b_2235)) + 0.7)))) {
continue;
}
final double k_2237 = q_2236 / (p69.d(b_2235));
final double fk_2238 = (k_2237 * 3.) % 1.;
final double f_2239 = (k_2237 < 1.) ? (((p70.d(b_2235)) * ((0.45 + (0.75 * (Js.exp((-fk_2238) * 4.)))))) * ((1. - (0.3 * k_2237)))) : ((Js.b(p73.g(b_2235))) ? (((p71.d(b_2235)) * 0.26) * (Js.exp((-((q_2236 - (p72.d(b_2235))))) * 5.))) : 0.);
if ((f_2239 > 0.004)) {
S_2234.push(new Arr((Object) (f_2239), b_2235));
}
}
}
S_2234.sort(((Fn) (eu7285, a7285) -> {
final Object a_2240 = Js.arg(a7285, 0);
final Object b_2241 = Js.arg(a7285, 1);
return (Object) (((Js.n(Js.get(b_2241, 0.))) * (p74.d((Jo) (Js.get(b_2241, 1.))))) - ((Js.n(Js.get(a_2240, 0.))) * (p75.d((Jo) (Js.get(a_2240, 1.))))));
}));
final double n_2242 = p77.pd((Jo) (p76.g(U_2233)), Math.min(this.NL_2150, (double) S_2234.n));
{
double i_2243 = 0.;
for (; (i_2243 < n_2242); i_2243 = i_2243 + 1.) {
final Arr d8884 = (Arr) (S_2234.get(i_2243));
final double f_2244 = Js.n(d8884.get(0.));
final Jo b_2245 = (Jo) (d8884.get(1.));
Js.nada(((V4) (((Arr) (p79.g((Jo) (p78.g(U_2233))))).get(i_2243))).set(((V3) (p80.g(b_2245))).x, ((V3) (p81.g(b_2245))).y, ((V3) (p82.g(b_2245))).z, f_2244));
Js.n(((Arr) (p84.g((Jo) (p83.g(U_2233))))).put(i_2243, (Object) (p85.d(b_2245))));
}
}
return null;
}));
}
    }

    private void inicio2() {
{
Js.nada((Classe) (p86.p(this.m_golpes_fim.Fim_1501, this.Marcas_2152)));
}
{
Js.nada((Jo) (p87.p(this.m_golpes_fim.Fim_1501, this.G_2151)));
}
    }
}
