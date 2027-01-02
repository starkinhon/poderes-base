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
    Jo Z_2132;
    double NL_2147 = Double.NaN;
    Jo G_2148;
    Classe Marcas_2149;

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

    private static final class Q7118 {
        Object eu_;
        Object P_2150;
        Object L_2151;
        double fim_2152;
        Object quando_2153;
        double luz_2154;
        Object r_2155;
        double maxR_2156;
        Jo M_2157;
        Arr W_2158;
        Fn fase_2159;
        Fn no_2165;
        Fn sol_2171;
        Fn cai_2176;
        Arr B_2183;
        Arr I_2184;
        double N_2218;
        Geo g_2219;
        Geo b_2220;
    }

    V3 v_7125(double x_2144, double y_2145, double z_2146) {
return new V3(x_2144, y_2145, z_2146);
    }

    private Object f_7118_1(final Q7118 q7118) {

q7118.M_2157 = this.m_mundo.Mundo_166;
q7118.W_2158 = this.m_palco.fases_814;
q7118.fase_2159 = ((Fn) (eu7120, a7120) -> {
final Object t_2160 = Js.arg(a7120, 0);
final Object x_2161 = Js.arg(a7120, 1);
final Object y_2162 = Js.arg(a7120, 2);
final Object z_2163 = Js.arg(a7120, 3);
double k_2164 = 0.;
while ((((k_2164 + 1.) < ((double) this.m_palco.fases_814.n)) && ((Js.n(t_2160)) >= (Js.n(Js.ch(q7118.quando_2153, (Object) (k_2164), x_2161, y_2162, z_2163)))))) {
k_2164 = k_2164 + 1.;
}
return (Object) (k_2164);
});
q7118.no_2165 = ((Fn) (eu7121, a7121) -> {
final Object k_2166 = Js.arg(a7121, 0);
final Object x_2167 = Js.arg(a7121, 1);
final Object y_2168 = Js.arg(a7121, 2);
final Object z_2169 = Js.arg(a7121, 3);
if (!((this.m_mundo.dentro_6924(Js.n(x_2167), Js.n(y_2168), Js.n(z_2169))))) {
return (Object) ((Js.n(y_2168)) < 0.);
}
final double b_2170 = ((Vox) (p12.g((Jo) (Js.get(this.m_palco.fases_814, k_2166))))).get(this.m_mundo.idx_6923(Js.n(x_2167), Js.n(y_2168), Js.n(z_2169)));
return (Object) (((!(!((Js.b(b_2170))))) && (b_2170 != 13.)) && (b_2170 != 9.));
});
q7118.sol_2171 = ((Fn) (eu7122, a7122) -> {
final Object x_2172 = Js.arg(a7122, 0);
final Object y_2173 = Js.arg(a7122, 1);
final Object z_2174 = Js.arg(a7122, 2);
final Object t_2175 = Js.arg(a7122, 3);
return (Object) (Js.b(Js.ch(q7118.no_2165, (Object) (Js.n(Js.ch(q7118.fase_2159, t_2175, x_2172, y_2173, z_2174))), x_2172, y_2173, z_2174)));
});
q7118.cai_2176 = ((Fn) (eu7123, a7123) -> {
Object x_2177 = Js.arg(a7123, 0);
Object y_2178 = Js.arg(a7123, 1);
Object z_2179 = Js.arg(a7123, 2);
final Object t_2180 = Js.arg(a7123, 3);
final double ate_2181 = Js.arg(a7123, 4) == null ? 14. : (Js.n(Js.arg(a7123, 4)));
x_2177 = (Object) (Math.floor(Js.n(x_2177)));
z_2179 = (Object) (Math.floor(Js.n(z_2179)));
y_2178 = (Object) (Math.floor(Js.n(y_2178)));
{
double i_2182 = 0.;
for (; (i_2182 < ate_2181); Js.nada((i_2182 = i_2182 + 1.) - 1), Js.nada((Js.n(y_2178 = (Object) ((Js.n(y_2178)) - 1.))) + 1)) {
if ((Js.b(Js.ch(q7118.sol_2171, x_2177, y_2178, z_2179, t_2180)))) {
return ((Js.b(i_2182)) || !((Js.b(Js.ch(q7118.sol_2171, x_2177, Js.soma(y_2178, (Object) (1.)), z_2179, t_2180))))) ? (Js.soma(y_2178, (Object) (1.))) : null;
}
}
}
return null;
});
q7118.B_2183 = (Arr) (p13.p(q7118.eu_, new Arr()));
q7118.I_2184 = new Arr();
return Js.SEGUE;
    }

    private Object f_7118_2(final Q7118 q7118) {
Object Ot3 = null; double dt4;
{
final Arr l8689 = Js.lista(q7118.L_2151);
for (int i8689 = 0; i8689 < l8689.n; i8689++) {
final Jo l_2185 = (Jo) (l8689.a[i8689]);
final double chegou_2186 = (p14.d(l_2185)) + ((Js.b((Ot3 = p15.g(l_2185))) ? (Js.n(Ot3)) : 0.035));
V3 n_2187 = (V3) null;
double e_2188 = 2.;
if (((((V3) (p16.g(l_2185))).y) <= 0.12)) {
final Object h_2189 = Js.ch(q7118.cai_2176, (Object) (((V3) (p17.g(l_2185))).x), (Object) ((Math.max(((V3) (p18.g(l_2185))).y, 0.5)) + 0.6), (Object) (((V3) (p19.g(l_2185))).z), (Object) (chegou_2186));
if ((h_2189 != null)) {
Js.nada(((V3) (p20.g(l_2185))).y = Js.n(Js.soma(h_2189, (Object) (0.02))));
n_2187 = this.v_7125(0., 1., 0.);
p21.p(l_2185, Js.soma(h_2189, (Object) (0.01)));
p22.pd(l_2185, 1.);
}
} else {
final V3 d_2190 = (((V3) (p23.g(l_2185))).clone()).sub((V3) (p24.g(l_2185)));
final double D_2191 = d_2190.length();
d_2190.divideScalar(D_2191);
final Js.RO<Arr> u_2192 = new Js.RO<Arr>(new Arr((Object) (Math.floor(((V3) (p25.g(l_2185))).x)), (Object) (Math.floor(((V3) (p26.g(l_2185))).y)), (Object) (Math.floor(((V3) (p27.g(l_2185))).z))));
if (!((Js.b(Js.ch(q7118.sol_2171, Js.junta(Js.esp(u_2192.v), (Object) (chegou_2186))))))) {
{
double s_2193 = 0.1;
for (; (s_2193 < (D_2191 + 0.35)); s_2193 = s_2193 + 0.1) {
final V3 p_2194 = (((V3) (p28.g(l_2185))).clone()).addScaledVector(d_2190, s_2193);
final Arr w_2195 = new Arr((Object) (Math.floor(p_2194.x)), (Object) (Math.floor(p_2194.y)), (Object) (Math.floor(p_2194.z)));
if (((((Js.n(w_2195.get(0.))) == (Js.n(u_2192.v.get(0.)))) && ((Js.n(w_2195.get(1.))) == (Js.n(u_2192.v.get(1.))))) && ((Js.n(w_2195.get(2.))) == (Js.n(u_2192.v.get(2.)))))) {
continue;
}
if ((Js.b(Js.ch(q7118.sol_2171, Js.junta(Js.esp(w_2195), (Object) (chegou_2186)))))) {
e_2188 = (Js.n((((new Arr((Object) (0.), (Object) (1.), (Object) (2.))).filter(((Fn) (eu7126, a7126) -> {
final Object i_2196 = Js.arg(a7126, 0);
return (Object) ((Js.n(Js.get(w_2195, i_2196))) != (Js.n(Js.get(u_2192.v, i_2196))));
}))).sort(((Fn) (eu7127, a7127) -> {
final Object i_2197 = Js.arg(a7127, 0);
final Object j_2198 = Js.arg(a7127, 1);
return (Object) ((Math.abs(d_2190.getComponent(Js.z(j_2198)))) - (Math.abs(d_2190.getComponent(Js.z(i_2197)))));
}))).get(0.))) + 1.;
final double sg_2199 = Js.b((dt4 = -(Js.sign(d_2190.getComponent(e_2188 - 1.))))) ? dt4 : 1.;
n_2187 = (this.v_7125(0., 0., 0.)).setComponent(e_2188 - 1., sg_2199);
p_2194.setComponent(e_2188 - 1., (sg_2199 > 0.) ? ((Js.n(w_2195.get(e_2188 - 1.))) + 1.) : (Js.n(w_2195.get(e_2188 - 1.))));
Js.nada((((V3) (p29.g(l_2185))).copy(p_2194)).addScaledVector(n_2187, 0.02));
break;
}
u_2192.v = w_2195;
}
}
}
}
if (!(((n_2187) != null))) {
q7118.B_2183.push(new Jo(F0, (((V3) (p30.g(l_2185))).clone()).lerp((V3) (p31.g(l_2185)), 0.5), (Object) (p32.d(l_2185)), (Object) (p33.d(l_2185)), (Object) (1. + ((p34.d(l_2185)) * 45.)), (Object) (q7118.luz_2154 * 0.55)));
continue;
}
final double R_2200 = Math.min(q7118.maxR_2156, ((0.26 + ((p35.d(l_2185)) * 17.))) * ((0.75 + (0.6 * (Js.n(Js.ch(q7118.r_2155)))))));
final double px_2201 = (R_2200 > 1.3) ? 0.125 : 0.0625;
final double sem_2202 = Js.n(Js.ch(q7118.r_2155));
final double at_2203 = Math.min(q7118.fim_2152 - 0.02, q7118.fim_2152 - (0.9 * (Js.n(Js.ch(q7118.r_2155)))));
final double i0_2204 = e_2188 - 1.;
final Arr d8690 = (i0_2204 == 0.) ? (new Arr((Object) (2.), (Object) (1.))) : ((i0_2204 == 1.) ? (new Arr((Object) (0.), (Object) (2.))) : (new Arr((Object) (0.), (Object) (1.))));
final double iu_2205 = Js.n(d8690.get(0.));
final double iv_2206 = Js.n(d8690.get(1.));
final double sg_2207 = n_2187.getComponent(i0_2204);
final Arr c_2208 = (new Arr((Object) (0.), (Object) (1.), (Object) (2.))).map(((Fn) (eu7129, a7129) -> {
final Object i_2209 = Js.arg(a7129, 0);
return (Object) (((V3) (p36.g(l_2185))).getComponent(Js.z(i_2209)));
}));
Js.n(c_2208.put(i0_2204, (Object) (Js.round(Js.n(c_2208.get(i0_2204))))));
Js.n(c_2208.put(iu_2205, (Object) ((((Math.floor((Js.n(c_2208.get(iu_2205))) / px_2201)) + 0.5)) * px_2201)));
Js.n(c_2208.put(iv_2206, (Object) ((((Math.floor((Js.n(c_2208.get(iv_2206))) / px_2201)) + 0.5)) * px_2201)));
{
double a_2210 = Math.floor((Js.n(c_2208.get(iu_2205))) - R_2200);
for (; (a_2210 <= (Math.floor((Js.n(c_2208.get(iu_2205))) + R_2200))); a_2210 = a_2210 + 1.) {
{
double b_2211 = Math.floor((Js.n(c_2208.get(iv_2206))) - R_2200);
for (; (b_2211 <= (Math.floor((Js.n(c_2208.get(iv_2206))) + R_2200))); b_2211 = b_2211 + 1.) {
final Arr q_2212 = new Arr((Object) (0.), (Object) (0.), (Object) (0.));
Js.n(q_2212.put(iu_2205, (Object) (a_2210)));
Js.n(q_2212.put(iv_2206, (Object) (b_2211)));
Object pl_2213 = (Object) (Js.n(c_2208.get(i0_2204)));
if ((i0_2204 == 1.)) {
pl_2213 = Js.ch(q7118.cai_2176, (Object) (a_2210), Js.soma(pl_2213, (Object) (0.5)), (Object) (b_2211), (Object) (chegou_2186), (Object) (3.));
if ((pl_2213 == null)) {
continue;
}
Js.n(q_2212.put(1., (Object) ((Js.n(pl_2213)) - 1.)));
} else {
q_2212.put(i0_2204, (sg_2207 > 0.) ? ((Object) ((Js.n(pl_2213)) - 1.)) : pl_2213);
final Arr fo_2214 = Js.from(q_2212);
fo_2214.put(i0_2204, Js.soma(Js.get(fo_2214, i0_2204), (Object) (sg_2207)));
if ((!((Js.b(Js.ch(q7118.sol_2171, Js.junta(Js.esp(q_2212), (Object) (chegou_2186)))))) || (Js.b(Js.ch(q7118.sol_2171, Js.junta(Js.esp(fo_2214), (Object) (chegou_2186))))))) {
continue;
}
}
double some_2215 = at_2203;
{
double k_2216 = Js.n(Js.ch(q7118.fase_2159, Js.junta((Object) (chegou_2186), Js.esp(q_2212))));
for (; ((k_2216 + 1.) < ((double) this.m_palco.fases_814.n)); k_2216 = k_2216 + 1.) {
if (!((Js.b(Js.ch(q7118.no_2165, Js.junta((Object) (k_2216 + 1.), Js.esp(q_2212))))))) {
some_2215 = Math.min(some_2215, Js.n(Js.ch(q7118.quando_2153, Js.junta((Object) (k_2216), Js.esp(q_2212)))));
break;
}
}
}
if ((some_2215 < (chegou_2186 + 0.05))) {
continue;
}
final Arr C_2217 = new Arr((Object) (0.), (Object) (0.), (Object) (0.));
C_2217.put(i0_2204, pl_2213);
Js.n(C_2217.put(iu_2205, (Object) (a_2210 + 0.5)));
Js.n(C_2217.put(iv_2206, (Object) (b_2211 + 0.5)));
q7118.I_2184.push(new Arr(new Arr(Js.junta(Js.esp(C_2217), (Object) (chegou_2186))), new Arr((Object) ((a_2210 + 0.5) - (Js.n(c_2208.get(iu_2205)))), (Object) ((b_2211 + 0.5) - (Js.n(c_2208.get(iv_2206)))), (Object) (R_2200), (Object) (sem_2202)), new Arr((Object) (sg_2207 * e_2188), (Object) (some_2215), (Object) (px_2201), (Object) (0.8 + (0.3 * (Js.n(Js.ch(q7118.r_2155))))))));
}
}
}
}
q7118.B_2183.push(new Jo(F1, (((V3) (p37.g(l_2185))).clone()).addScaledVector(n_2187, 0.22 + ((p38.d(l_2185)) * 9.)), ((V3) (p39.g(l_2185))).clone(), n_2187, (Object) (chegou_2186), (Object) (p40.d(l_2185)), (Object) (1.1 + ((p41.d(l_2185)) * 62.)), (Object) (q7118.luz_2154), (Object) (p42.d(l_2185)), (Object) (1.)));
}
}
return Js.SEGUE;
    }

    private Object f_7118_3(final Q7118 q7118) {

Js.nada((Jo) (p43.p(q7118.eu_, new Jo(F2, new Jo(F3, (Object) (-9.))))));
Js.nada((Jo) (p44.p(q7118.eu_, this.m_fx.U_738)));
q7118.N_2218 = (double) q7118.I_2184.n;
q7118.g_2219 = Geo.copias();
q7118.b_2220 = Geo.plano(1., 1.);
q7118.g_2219.index = q7118.b_2220.index;
q7118.g_2219.setAttribute("position", (At) (p45.g(q7118.b_2220.attributes)));
Js.nada((new Arr("iA", "iB", "iC")).forEach(((Fn) (eu7130, a7130) -> {
final Object k_2221 = Js.arg(a7130, 0);
final Object i_2222 = Js.arg(a7130, 1);
return q7118.g_2219.setAttribute(k_2221, At.copia(new Num.F32(q7118.I_2184.flatMap(((Fn) (eu7131, a7131) -> {
final Object x_2223 = Js.arg(a7131, 0);
return (Arr) (Js.get(x_2223, i_2222));
}))), 4.));
})));
q7118.g_2219.instanceCount = q7118.N_2218;
p46.pd(q7118.eu_, q7118.N_2218);
Js.nada((Mesh) (p50.p(q7118.eu_, this.m_palco.bota_7002(q7118.g_2219, this.m_fx.mat_6979(new Jo().com("vertexShader", (String) (p47.g(this.G_2148))).com("fragmentShader", (String) (p48.g(this.G_2148))).com("uniforms", (Jo) (p49.g(q7118.eu_))).com("side", (Object) (Tc.DoubleSide)).copiaDe(this.m_palco.ALFA_966)), (Object) (1.), (Object) null))));
Js.nada((Arr) (p52.p(q7118.eu_, q7118.B_2183.filter(((Fn) (eu7132, a7132) -> {
final Object x_2224 = Js.arg(a7132, 0);
return p51.g(x_2224);
})))));
return Js.SEGUE;
    }

    private void inicio0() {
{
this.Z_2132 = this.m_golpes_glsl.G_1194;
this.NL_2147 = 8.;
}
{
this.G_2148 = new Jo();
}
{
Js.nada((String) (p4.p(this.G_2148, ((String) (p2.g(this.Z_2132))) + ("in vec4 iA,iB,iC; uniform float uK; out vec2 vL; out vec3 vW; flat out vec4 vI; flat out vec2 vJ; void main(){ float q=uK-iA.w; vI=vec4(iB.z,iB.w*61.,q,iC.w); vJ=vec2(ss(iC.y-1.1,iC.y,uK),iC.z); vL=iB.xy+position.xy; vW=vec3(0.); if(q<0.||uK>iC.y){ " + ((String) (p3.g(this.Z_2132))) + " return; }\n float e=abs(iC.x); vec3 n=e<1.5?vec3(1.,0.,0.):e<2.5?vec3(0.,1.,0.):vec3(0.,0.,1.), X=e<1.5?vec3(0.,0.,1.):vec3(1.,0.,0.), Y=e<1.5||e>2.5?vec3(0.,1.,0.):vec3(0.,0.,1.); vec3 p=iA.xyz+X*position.x+Y*position.y; p+=n*sign(iC.x)*(.006+.0007*length(p-uCam)); vW=p; gl_Position=projectionMatrix*viewMatrix*vec4(p,1.); }"))));
}
{
Js.nada((String) (p6.p(this.G_2148, ((String) (p5.g(this.Z_2132))) + ("in vec2 vL; in vec3 vW; flat in vec4 vI; flat in vec2 vJ; out vec4 o;\nfloat galho(float a, float r, float N, float s, float de, float px){ float x=(a/6.28318+.5)*N+s, id=mod(floor(x),N), h=h1(vec3(id,s,3.)), c=(h1(vec3(id,s,9.))-.5)*.5, L=de+(1.-de)*(.30+.70*h); float d=abs(fract(x)-.5-c)*6.28318/N*r*vI.x; return r>de&&r<L?step(d,max(px*.55,px*1.6*(1.-r/L))):0.; }\nvoid main(){ float px=vJ.y; vec2 g=(floor(vL/px)+.5)*px; float r=length(g)/vI.x, s=vI.y; o=vec4(0.); if(r>1.) discard; vec3 q=vec3(g/vI.x,s); float a=atan(g.y,g.x), to=gn(q*2.6)*1.5*ss(0.,.5,r)+gn(q*6.5+3.)*.55*ss(.1,.6,r), id=h1(vec3(floor(vL/px),s)); a=mod(a+to+3.14159,6.28318)-3.14159;\n float N=4.+floor(h1(vec3(s,1.,1.))*3.), v=max(galho(a,r,N,0.,0.,px),galho(a,r,N*2.,.25,.30,px)); float m=step(r,.15+.10*gn(q*5.)), f=step(id,(1.-r)*(1.-r)*.62);\n float nasce=step(r,vI.z/.07), t=max(vI.z-r*.12,0.), ca=exp(-t*1.5)*vI.w, bra=ca*(.82+.18*sin(uT*9.+id*6.)); float k=max(v,m); if(nasce<.5||max(k,f)<.5||id<vJ.x*1.02) discard;\n vec3 c=mix(vec3(.010,.013,.009),vec3(.085,.032,.009),step(.66,h1(vec3(floor(vL/px),s+5.)))*ss(.15,.6,1.-ca)); float al=k>.5?.93:.50; if(k>.5) c=mix(c,en(.22+.50*bra*(1.-.5*r)),ss(.05,.30,bra)); else c+=en(.3)*bra*.25;\n o=vec4(c*al,al)*(1.-ss(uFog.x*.8,uFog.y,length(vW-uCam))); }"))));
}
    }

    private void inicio1() {
{
this.Marcas_2149 = new Classe(null)
.faz(((Fn) (eu7118, a7118) -> {
final Q7118 q7118 = new Q7118();
q7118.eu_ = eu7118;
Object Ot0 = null;
Object Ot1 = null;
Object Ot2 = null;
Object Ot3 = null;
double dt4;
q7118.P_2150 = Js.arg(a7118, 0);
q7118.L_2151 = Js.arg(a7118, 1);
final Object a7118_2 = Js.arg(a7118, 2);
q7118.fim_2152 = Js.n(p7.g(a7118_2));
q7118.quando_2153 = (Ot0 = p8.g(a7118_2)) == null ? (((Fn) (eu7119, a7119) -> {
return (Object) (1000000000.);
})) : Ot0;
q7118.luz_2154 = (Ot1 = p9.g(a7118_2)) == null ? 0.3 : (Js.n(Ot1));
q7118.r_2155 = p10.g(a7118_2);
q7118.maxR_2156 = (Ot2 = p11.g(a7118_2)) == null ? 2.6 : (Js.n(Ot2));
this.f_7118_1(q7118);
this.f_7118_2(q7118);
this.f_7118_3(q7118);
return null;
}))
.m("fagulhas", ((Fn) (eu7133, a7133) -> {
final Object r_2225 = Js.arg(a7133, 0);
final double n_2226 = Js.arg(a7133, 1) == null ? 5. : (Js.n(Js.arg(a7133, 1)));
return ((Arr) (p53.g(eu7133))).flatMap(((Fn) (eu7134, a7134) -> {
final Object b_2227 = Js.arg(a7134, 0);
return Js.from(new Jo(F4, (Object) (n_2226)), ((Fn) (eu7135, a7135) -> {
final double e_2228 = 0.6 + ((p54.d(b_2227)) * 30.);
return new Jo(F5, (((V3) (p55.g(b_2227))).clone()).addScaledVector((V3) (p56.g(b_2227)), 0.03), (this.m_golpes_fim.cone_7095(r_2225, (V3) (p57.g(b_2227)), 1.3)).multiplyScalar(((1. + (3. * (Js.n(Js.ch(r_2225)))))) * e_2228), (Object) ((p58.d(b_2227)) * ((0.55 + (0.9 * (Js.n(Js.ch(r_2225))))))), (Object) ((p59.d(b_2227)) + (0.05 * (Js.n(Js.ch(r_2225))))), (Object) (0.2 + (0.45 * (Js.n(Js.ch(r_2225))))), (Object) (11.), (Object) (0.8));
}));
}));
}))
.m("em", ((Fn) (eu7136, a7136) -> {
final Object t_2229 = Js.arg(a7136, 0);
p62.p((Jo) (p61.g((Jo) (p60.g(eu7136)))), t_2229);
Js.nada(((Mesh) (p63.g(eu7136))).visible = ((p64.d(eu7136)) > 0.) && ((Js.n(t_2229)) > 0.));
final Jo U_2230 = (Jo) (p65.g(eu7136));
final Arr S_2231 = new Arr();
{
final Arr l8691 = (Arr) (p66.g(eu7136));
for (int i8691 = 0; i8691 < l8691.n; i8691++) {
final Jo b_2232 = (Jo) (l8691.a[i8691]);
final double q_2233 = (Js.n(t_2229)) - (p67.d(b_2232));
if (((q_2233 < 0.) || (q_2233 > ((p68.d(b_2232)) + 0.7)))) {
continue;
}
final double k_2234 = q_2233 / (p69.d(b_2232));
final double fk_2235 = (k_2234 * 3.) % 1.;
final double f_2236 = (k_2234 < 1.) ? (((p70.d(b_2232)) * ((0.45 + (0.75 * (Js.exp((-fk_2235) * 4.)))))) * ((1. - (0.3 * k_2234)))) : ((Js.b(p73.g(b_2232))) ? (((p71.d(b_2232)) * 0.26) * (Js.exp((-((q_2233 - (p72.d(b_2232))))) * 5.))) : 0.);
if ((f_2236 > 0.004)) {
S_2231.push(new Arr((Object) (f_2236), b_2232));
}
}
}
S_2231.sort(((Fn) (eu7138, a7138) -> {
final Object a_2237 = Js.arg(a7138, 0);
final Object b_2238 = Js.arg(a7138, 1);
return (Object) (((Js.n(Js.get(b_2238, 0.))) * (p74.d((Jo) (Js.get(b_2238, 1.))))) - ((Js.n(Js.get(a_2237, 0.))) * (p75.d((Jo) (Js.get(a_2237, 1.))))));
}));
final double n_2239 = p77.pd((Jo) (p76.g(U_2230)), Math.min(this.NL_2147, (double) S_2231.n));
{
double i_2240 = 0.;
for (; (i_2240 < n_2239); i_2240 = i_2240 + 1.) {
final Arr d8692 = (Arr) (S_2231.get(i_2240));
final double f_2241 = Js.n(d8692.get(0.));
final Jo b_2242 = (Jo) (d8692.get(1.));
Js.nada(((V4) (((Arr) (p79.g((Jo) (p78.g(U_2230))))).get(i_2240))).set(((V3) (p80.g(b_2242))).x, ((V3) (p81.g(b_2242))).y, ((V3) (p82.g(b_2242))).z, f_2241));
Js.n(((Arr) (p84.g((Jo) (p83.g(U_2230))))).put(i_2240, (Object) (p85.d(b_2242))));
}
}
return null;
}));
}
    }

    private void inicio2() {
{
Js.nada((Classe) (p86.p(this.m_golpes_fim.Fim_1501, this.Marcas_2149)));
}
{
Js.nada((Jo) (p87.p(this.m_golpes_fim.Fim_1501, this.G_2148)));
}
    }
}
