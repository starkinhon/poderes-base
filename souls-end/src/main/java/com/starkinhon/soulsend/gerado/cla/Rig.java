// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.cla;

import com.starkinhon.poderes.teatro.*;

@SuppressWarnings({"unused", "RedundantCast", "unchecked"})
public final class Rig {

    private static final Ps p1 = new Ps("face");
    private static final Ps p2 = new Ps("yaw");
    private static final Ps p3 = new Ps("cy");
    private static final Ps p4 = new Ps("lean");
    private static final Ps p5 = new Ps("tilt");
    private static final Ps p6 = new Ps("yaw");
    private static final Ps p7 = new Ps("cy");
    private static final Ps p8 = new Ps("hip");
    private static final Ps p9 = new Ps("fr");
    private static final Ps p10 = new Ps("fl");
    private static final Ps p11 = new Ps("r");
    private static final Ps p12 = new Ps("l");
    private static final Ps p13 = new Ps("body");
    private static final Ps p14 = new Ps("hp");
    private static final Ps p15 = new Ps("head");
    private static final Ps p16 = new Ps("clone");
    private static final Ps p17 = new Ps("r");
    private static final Ps p18 = new Ps("l");
    private static final Ps p19 = new Ps("foot");
    private static final Ps p20 = new Ps("hip");
    private static final Ps p21 = new Ps("pos");
    private static final Ps p22 = new Ps("gap");
    private static final Ps p23 = new Ps("knee");
    private static final Ps p24 = new Ps("bl");
    private static final Ps p25 = new Ps("ra");
    private static final Ps p26 = new Ps("re");
    private static final Ps p27 = new Ps("sr");
    private static final Ps p28 = new Ps("xr");
    private static final Ps p29 = new Ps("la");
    private static final Ps p30 = new Ps("le");
    private static final Ps p31 = new Ps("sl");
    private static final Ps p32 = new Ps("xl");
    private static final Ps p33 = new Ps("g2");
    private static final Ps p34 = new Ps("armR");
    private static final Ps p35 = new Ps("hand");
    private static final Ps p36 = new Ps("g2");
    private static final Ps p37 = new Ps("g2");
    private static final Ps p38 = new Ps("sh");
    private static final Ps p39 = new Ps("x");
    private static final Ps p40 = new Ps("hand");
    private static final Ps p41 = new Ps("elbow");
    private static final Ps p42 = new Ps("ed");
    private static final Ps p43 = new Ps("armR");
    private static final Ps p44 = new Ps("hand");
    private static final Ps p45 = new Ps("ra");
    private static final Ps p46 = new Ps("blade");
    private static final Ps p47 = new Ps("b2");
    private static final Ps p48 = new Ps("armL");
    private static final Ps p49 = new Ps("hand");
    private static final Ps p50 = new Ps("armL");
    private static final Ps p51 = new Ps("pos");
    private static final Ps p52 = new Ps("armL");
    private static final Ps p53 = new Ps("pos");
    private static final Ps p54 = new Ps("armL");
    private static final Ps p55 = new Ps("x");
    private static final Ps p56 = new Ps("blade2");
    private static final Ps p57 = new Ps("b2");
    private static final Ps p58 = new Ps("g2");
    private static final Ps p59 = new Ps("la");
    private static final Ps p60 = new Ps("la");
    private static final Ps p61 = new Ps("la");
    private static final Ps p62 = new Ps("la");
    private static final Ps p63 = new Ps("armL");
    private static final Ps p64 = new Ps("hand");
    private static final Ps p65 = new Ps("clone");
    private static final Ps p66 = new Ps("sub");
    private static final Ps p67 = new Ps("armL");
    private static final Ps p68 = new Ps("pos");
    private static final Ps p69 = new Ps("normalize");
    private static final Ps p70 = new Ps("armL");
    private static final Ps p71 = new Ps("pos");
    private static final Ps p72 = new Ps("clone");
    private static final Ps p73 = new Ps("addScaledVector");
    private static final Ps p74 = new Ps("armL");
    private static final Ps p75 = new Ps("x");
    private static final Ps p76 = new Ps("blade2");
    private static final Ps p77 = new Ps("esc");
    private static final Ps p78 = new Ps("esc");
    private static final Ps p79 = new Ps("blade");
    private static final Ps p80 = new Ps("pos");
    private static final Ps p81 = new Ps("tip");
    private static final Ps p82 = new Ps("blade");
    private static final Ps p83 = new Ps("pos");
    private static final Ps p84 = new Ps("base");
    private static final Ps p85 = new Ps("atrasoE");
    private static final Ps p86 = new Ps("t");
    private static final Ps p87 = new Ps("t");
    private static final Ps p88 = new Ps("t");
    private static final Ps p89 = new Ps("ease");
    private static final Ps p90 = new Ps("t");
    private static final Ps p91 = new Ps("t");
    private static final Ps p92 = new Ps("t");
    private static final Ps p93 = new Ps("map");
    private static final Forma F0 = Forma.de("linear", "in", "out", "inout");
    private static final Forma F1 = Forma.de("hip", "yaw", "cy", "lean", "tilt", "ra", "re", "bl", "ed", "la", "le", "hp", "fr", "fl", "sr", "sl", "xr", "xl", "g2");
    private static final Forma F2 = Forma.de("hip", "yaw", "cy", "lean", "tilt", "ra", "re", "bl", "ed", "la", "le", "hp", "fr", "fl", "sr", "sl", "xr", "xl", "g2", "face");
    private static final Forma F3 = Forma.de("fill", "solve", "chan", "dir");
    private static final Forma F4 = Forma.de("r", "l");
    private static final Forma F5 = Forma.de("p", "H");
    private static final Forma F6 = Forma.de("pos", "q");
    double D_168 = Double.NaN;
    Jo EASE_181;
    Jo LAG_186;
    Jo BASE_187;
    boolean COM_MINI_209;
    Jo api_287;

    void liga(Tudo t) {

    }
    void inicia() {
        inicio0();
    }

    private static final class Q4657 {
        Object eu_;
        Arr ks_211;
        double t_212;
        Jo p_213;
        double face_215;
        double chest_216;
        Q R_217;
        Q Y_218;
        Q HY_219;
        V3 H_220;
        Fn J_221;
        Jo F_223;
        Fn at_230;
        Jo out_234;
        Fn M_235;
        Fn limb_238;
        V3 bx_261;
        V3 ed_278;
        V3 by_279;
        V3 x2_280;
        V3 y2_281;
        V3 dE_282;
        double m_283;
        Object x2_284;
        Object y2_285;
        Object dE_286;
    }

    double linear_4652(double u_182) {
return u_182;
    }

    double in_4653(double u_183) {
return Js.pow(u_183, 1.8);
    }

    double out_4654(double u_184) {
return 1. - (Js.pow(1. - u_184, 3.));
    }

    double inout_4655(double u_185) {
return (u_185 * u_185) * ((3. - (2. * u_185)));
    }

    Arr fill_4656(Arr keys_189) {
final Js.RO<Jo> p_190 = new Js.RO<Jo>(this.BASE_187);
return keys_189.map(((Fn) (eu5107, a5107) -> {
final Object k_191 = Js.arg(a5107, 0);
return p_190.v = new Jo().copiaDe(p_190.v).com("ease", "inout").com("nome", null).copiaDe(k_191);
}));
    }

    Jo solve_4657(Arr ks_211p, double t_212p) {
final Q4657 q4657 = new Q4657();
q4657.eu_ = null;
q4657.ks_211 = ks_211p;
q4657.t_212 = t_212p;
this.solve_4657_1(q4657);
this.solve_4657_2(q4657);
this.solve_4657_3(q4657);
this.solve_4657_4(q4657);
this.solve_4657_5(q4657);
return (Jo) (this.solve_4657_6(q4657));
    }

    Object chan_4658(Arr ks_199, String c_200, double t_201) {
Object Ot0 = null;
Object Ot1 = null;
final Object lag_202 = (((Js.eq(c_200, "la")) || (Js.eq(c_200, "le"))) || (Js.eq(c_200, "sl"))) ? (Js.b((Ot0 = p85.g((Jo) (ks_199.get(0.))))) ? Ot0 : ((Object) (0.))) : ((Object) (Js.b((Ot1 = Js.get(this.LAG_186, c_200))) ? (Js.n(Ot1)) : 0.));
t_201 = Math.max(p86.d((Jo) (ks_199.get(0.))), Math.min(p87.d((Jo) (ks_199.get(((double) ks_199.n) - 1.))), t_201 - (Js.n(lag_202))));
double i_203 = 0.;
while (((i_203 < (((double) ks_199.n) - 2.)) && ((p88.d((Jo) (ks_199.get(i_203 + 1.)))) <= t_201))) {
i_203 = i_203 + 1.;
}
final Jo a_204 = (Jo) (ks_199.get(i_203));
final Jo b_205 = (Jo) (ks_199.get(i_203 + 1.));
final double u_206 = Js.n(Js.chama(this.EASE_181, (String) (p89.g(b_205)), (Object) (Math.max(0., Math.min(1., ((t_201 - (p90.d(a_204)))) / (((p91.d(b_205)) - (p92.d(a_204)))))))));
final Object v_207 = this.mix_5122(Js.get(a_204, c_200), Js.get(b_205, c_200), u_206);
if (((Js.eq(c_200, "fr")) || (Js.eq(c_200, "fl")))) {
final double d_208 = Js.hypot((Js.n(((Arr) (Js.get(b_205, c_200))).get(0.))) - (Js.n(((Arr) (Js.get(a_204, c_200))).get(0.))), (Js.n(((Arr) (Js.get(b_205, c_200))).get(2.))) - (Js.n(((Arr) (Js.get(a_204, c_200))).get(2.))));
if (((((Js.n(((Arr) (Js.get(a_204, c_200))).get(1.))) < 0.1) && ((Js.n(((Arr) (Js.get(b_205, c_200))).get(1.))) < 0.1)) && (d_208 > 0.5))) {
Js.put(v_207, 1., Js.soma(Js.get(v_207, 1.), (Object) ((Math.min(3., d_208 * 0.35)) * (Js.sin(Math.PI * u_206)))));
}
}
return v_207;
    }

    V3 dir_4659(double y_179, double p_180) {
return this.V_5110((Object) ((-(Js.sin(y_179 * this.D_168))) * (Js.cos(p_180 * this.D_168))), (Object) (Js.sin(p_180 * this.D_168)), (Object) ((Js.cos(y_179 * this.D_168)) * (Js.cos(p_180 * this.D_168))));
    }

    Q qE_5109(double x_174, double y_175, double z_176, Object o_177) {
return (new Q()).setFromEuler(new E(x_174 * this.D_168, y_175 * this.D_168, z_176 * this.D_168, Js.b(o_177) ? o_177 : ("YXZ")));
    }

    V3 V_5110(Object x_170, Object y_171, Object z_172) {
return new V3(Js.z(x_170), Js.z(y_171), Js.z(z_172));
    }

    Object mix_5122(Object a_193, Object b_194, double u_195) {
return (a_193 instanceof Arr) ? ((Arr) (p93.c(a_193, ((Fn) (eu5452, a5452) -> {
final Object x_196 = Js.arg(a5452, 0);
final Object i_197 = Js.arg(a5452, 1);
return Js.soma(x_196, (Object) ((((Js.n(Js.get(b_194, i_197))) - (Js.n(x_196)))) * u_195));
})))) : (Js.soma(a_193, (Object) ((((Js.n(b_194)) - (Js.n(a_193)))) * u_195)));
    }

    private Object solve_4657_1(final Q4657 q4657) {

q4657.p_213 = new Jo();
for (String s5779 : Js.nomes(this.LAG_186)) {
final String c_214 = s5779;
Js.put(q4657.p_213, c_214, this.chan_4658(q4657.ks_211, c_214, q4657.t_212));
}
q4657.face_215 = p1.d((Jo) (q4657.ks_211.get(0.)));
q4657.chest_216 = (p2.d(q4657.p_213)) + (p3.d(q4657.p_213));
q4657.R_217 = this.qE_5109(p4.d(q4657.p_213), q4657.chest_216, p5.d(q4657.p_213), (Object) null);
q4657.Y_218 = this.qE_5109(0., q4657.chest_216, 0., (Object) null);
q4657.HY_219 = this.qE_5109(0., (p6.d(q4657.p_213)) + ((p7.d(q4657.p_213)) * 0.4), 0., (Object) null);
q4657.H_220 = (V3) (((Fn) (e_, a_) -> this.V_5110(Js.arg(a_, 0),Js.arg(a_, 1),Js.arg(a_, 2))).c(null, Js.junta(Js.esp((Arr) (p8.g(q4657.p_213))))));
q4657.J_221 = ((Fn) (eu5111, a5111) -> {
final Object s_222 = Js.arg(a5111, 0);
return ((this.V_5110((Object) ((Js.n(s_222)) * 1.9), (Object) (0.), (Object) (0.))).applyQuaternion(q4657.HY_219)).add(q4657.H_220);
});
q4657.F_223 = new Jo(F4, (V3) (((Fn) (e_, a_) -> this.V_5110(Js.arg(a_, 0),Js.arg(a_, 1),Js.arg(a_, 2))).c(null, Js.junta(Js.esp((Arr) (p9.g(q4657.p_213)))))), (V3) (((Fn) (e_, a_) -> this.V_5110(Js.arg(a_, 0),Js.arg(a_, 1),Js.arg(a_, 2))).c(null, Js.junta(Js.esp((Arr) (p10.g(q4657.p_213)))))));
{
double n_224 = 0.;
for (; (n_224 < 6.); n_224 = n_224 + 1.) {
{
final Arr l5780 = new Arr(new Arr((V3) (p11.g(q4657.F_223)), (Object) (-1.)), new Arr((V3) (p12.g(q4657.F_223)), (Object) (1.)));
for (int i5780 = 0; i5780 < l5780.n; i5780++) {
final Object d5781 = l5780.a[i5780];
final V3 f_225 = (V3) (Js.get(d5781, 0.));
final double s_226 = Js.n(Js.get(d5781, 1.));
final V3 j_227 = (V3) (Js.ch(q4657.J_221, (Object) (s_226)));
final double h_228 = Js.hypot(j_227.x - f_225.x, j_227.z - f_225.z);
final double m_229 = Math.sqrt(Math.max(0., 144. - (h_228 * h_228)));
if (((j_227.y - f_225.y) > (m_229 + 0.4))) {
q4657.H_220.y = q4657.H_220.y - (((j_227.y - f_225.y) - m_229) - 0.4);
}
}
}
}
}
q4657.at_230 = ((Fn) (eu5114, a5114) -> {
final Object x_231 = Js.arg(a5114, 0);
final Object y_232 = Js.arg(a5114, 1);
final Object z_233 = Js.arg(a5114, 2);
return ((this.V_5110(x_231, y_232, z_233)).applyQuaternion(q4657.R_217)).add(q4657.H_220);
});
q4657.out_234 = new Jo(F5, q4657.p_213, q4657.H_220);
q4657.M_235 = ((Fn) (eu5115, a5115) -> {
final Object pos_236 = Js.arg(a5115, 0);
final Object q_237 = Js.arg(a5115, 1);
return (new Jo(F6, pos_236, q_237));
});
Js.nada((Jo) (p13.p(q4657.out_234, (Jo) (Js.ch(q4657.M_235, (V3) (Js.ch(q4657.at_230, (Object) (0.), (Object) (12.), (Object) (0.))), q4657.R_217)))));
Js.nada((Jo) (p15.p(q4657.out_234, (Jo) (Js.ch(q4657.M_235, (V3) (Js.ch(q4657.at_230, (Object) (0.), (Object) (12.), (Object) (0.))), this.qE_5109(p14.d(q4657.p_213), q4657.chest_216 + (57.3 * (Js.sin((q4657.face_215 - q4657.chest_216) * this.D_168))), 0., (Object) null))))));
q4657.limb_238 = ((Fn) (eu5116, a5116) -> {
final Object top_239 = Js.arg(a5116, 0);
final Object d_240 = Js.arg(a5116, 1);
final Object fwd_241 = Js.arg(a5116, 2);
final V3 y_242 = (((V3) (p16.c(d_240))).negate()).normalize();
final V3 x_243 = ((this.V_5110((Object) null, (Object) null, (Object) null)).crossVectors(y_242, (V3) (fwd_241))).normalize();
final V3 z_244 = (this.V_5110((Object) null, (Object) null, (Object) null)).crossVectors(x_243, y_242);
return (Jo) (Js.ch(q4657.M_235, top_239, (new Q()).setFromRotationMatrix((new M4()).makeBasis(x_243, y_242, z_244))));
});
return Js.SEGUE;
    }

    private Object solve_4657_2(final Q4657 q4657) {

{
final Arr l5782 = new Arr(new Arr("legR", (V3) (p17.g(q4657.F_223)), (Object) (-1.)), new Arr("legL", (V3) (p18.g(q4657.F_223)), (Object) (1.)));
for (int i5782 = 0; i5782 < l5782.n; i5782++) {
final Object d5783 = l5782.a[i5782];
final String n_245 = (String) (Js.get(d5783, 0.));
final V3 f_246 = (V3) (Js.get(d5783, 1.));
final double s_247 = Js.n(Js.get(d5783, 2.));
final V3 j_248 = (V3) (Js.ch(q4657.J_221, (Object) (s_247)));
final double d0_249 = j_248.distanceTo(f_246);
final double bend_250 = Math.max(0., Math.min(1., (12. - d0_249) / 4.));
final V3 fw_251 = (this.V_5110((Object) (0.), (Object) (0.), (Object) (1.))).applyQuaternion(q4657.HY_219);
final V3 knee_252 = (j_248.clone()).addScaledVector(fw_251, 2.4 * bend_250);
final V3 up_253 = ((knee_252.clone()).sub(f_246)).normalize();
final V3 top_254 = (f_246.clone()).addScaledVector(up_253, 12.);
V3 d_255 = (up_253.clone()).negate();
final V3 g_256 = (top_254.clone()).sub(j_248);
final double gl_257 = g_256.length();
final double MAX_258 = (f_246.y < 0.05) ? 5.5 : 3.4;
if ((gl_257 > MAX_258)) {
top_254.addScaledVector(g_256, (-(gl_257 - MAX_258)) / gl_257);
if ((((top_254.y + (d_255.y * 12.)) < 0.) && (top_254.y < 12.))) {
final V3 h_259 = this.V_5110((Object) (d_255.x), (Object) (0.), (Object) (d_255.z));
if (((h_259.length()) < 0.15)) {
Js.nada((h_259.copy(fw_251)).multiplyScalar(-1.));
}
h_259.normalize();
final double y_260 = (-top_254.y) / 12.;
d_255 = (h_259.multiplyScalar(Math.sqrt(1. - (y_260 * y_260)))).setY(y_260);
}
Js.nada((f_246.copy(top_254)).addScaledVector(d_255, 12.));
}
Js.nada((Jo) (Js.put(q4657.out_234, n_245, (Jo) (Js.ch(q4657.limb_238, top_254, d_255, fw_251)))));
Js.nada((V3) (p19.p((Jo) (Js.get(q4657.out_234, n_245)), f_246)));
Js.nada((V3) (p20.p((Jo) (Js.get(q4657.out_234, n_245)), j_248)));
p22.pd((Jo) (Js.get(q4657.out_234, n_245)), ((V3) (p21.g((Jo) (Js.get(q4657.out_234, n_245))))).distanceTo(j_248));
Js.nada((V3) (p23.p((Jo) (Js.get(q4657.out_234, n_245)), ((j_248.clone()).lerp(f_246, 0.5)).addScaledVector(fw_251, 5. * bend_250))));
}
}
return Js.SEGUE;
    }

    private Object solve_4657_3(final Q4657 q4657) {

q4657.bx_261 = ((V3) (((Fn) (e_, a_) -> this.dir_4659(Js.n(Js.arg(a_, 0)),Js.n(Js.arg(a_, 1)))).c(null, Js.junta(Js.esp((Arr) (p24.g(q4657.p_213))))))).applyQuaternion(q4657.Y_218);
return Js.SEGUE;
    }

    private Object solve_4657_4(final Q4657 q4657) {

{
final Arr l5784 = new Arr(new Arr("armR", (Arr) (p25.g(q4657.p_213)), (Object) (p26.d(q4657.p_213)), (Object) (-1.), (Arr) (p27.g(q4657.p_213)), (Object) (p28.d(q4657.p_213))), new Arr("armL", (Arr) (p29.g(q4657.p_213)), (Object) (p30.d(q4657.p_213)), (Object) (1.), (Arr) (p31.g(q4657.p_213)), (Object) (p32.d(q4657.p_213))));
for (int i5784 = 0; i5784 < l5784.n; i5784++) {
final Object d5785 = l5784.a[i5784];
final String n_262 = (String) (Js.get(d5785, 0.));
final Arr a_263 = (Arr) (Js.get(d5785, 1.));
final double e_264 = Js.n(Js.get(d5785, 2.));
final double s_265 = Js.n(Js.get(d5785, 3.));
final Arr o_266 = (Arr) (Js.get(d5785, 4.));
final double x_267 = Js.n(Js.get(d5785, 5.));
final V3 sh_268 = (V3) (Js.ch(q4657.at_230, (Object) ((s_265 * 5.) + (Js.n(o_266.get(0.)))), (Object) (10. + (Js.n(o_266.get(1.)))), (Object) (Js.n(o_266.get(2.)))));
final V3 top_269 = (sh_268.clone()).add(((this.V_5110((Object) (0.), (Object) (-1.6), (Object) (-1.8))).applyQuaternion(q4657.Y_218)).multiplyScalar(e_264));
Arr A_270 = a_263;
double X_271 = x_267;
if ((((s_265 > 0.) && ((p33.d(q4657.p_213)) > 0.)) && !(this.COM_MINI_209))) {
final V3 v_272 = ((((V3) (p35.g((Jo) (p34.g(q4657.out_234))))).clone()).addScaledVector(q4657.bx_261, -3.)).sub(top_269);
final double l_273 = v_272.length();
v_272.applyQuaternion((q4657.Y_218.clone()).invert());
final Arr w_274 = new Arr((Object) ((Js.atan2(-v_272.x, v_272.z)) / this.D_168), (Object) ((Js.asin(v_272.y / l_273)) / this.D_168));
A_270 = a_263.map(((Fn) (eu5121, a5121) -> {
final Object q_275 = Js.arg(a5121, 0);
final Object i_276 = Js.arg(a5121, 1);
return Js.soma(q_275, (Object) ((((Js.n(Js.get(w_274, i_276))) - (Js.n(q_275)))) * (p36.d(q4657.p_213))));
}));
X_271 = x_267 + ((((Math.max(0.85, Math.min(1.2, l_273 / 10.))) - x_267)) * (p37.d(q4657.p_213)));
}
final V3 d_277 = ((V3) (((Fn) (e_, a_) -> this.dir_4659(Js.n(Js.arg(a_, 0)),Js.n(Js.arg(a_, 1)))).c(null, Js.junta(Js.esp(A_270))))).applyQuaternion(q4657.Y_218);
Js.nada((Jo) (Js.put(q4657.out_234, n_262, (Jo) (Js.ch(q4657.M_235, top_269, (q4657.Y_218.clone()).multiply(this.qE_5109(-((90. + (Js.n(A_270.get(1.))))), -(Js.n(A_270.get(0.))), 0., (Object) null)))))));
Js.nada((V3) (p38.p((Jo) (Js.get(q4657.out_234, n_262)), sh_268)));
p39.pd((Jo) (Js.get(q4657.out_234, n_262)), X_271);
Js.nada((V3) (p40.p((Jo) (Js.get(q4657.out_234, n_262)), (top_269.clone()).addScaledVector(d_277, 10.))));
Js.nada((V3) (p41.p((Jo) (Js.get(q4657.out_234, n_262)), (top_269.clone()).addScaledVector(d_277, 4.5))));
}
}
return Js.SEGUE;
    }

    private Object solve_4657_5(final Q4657 q4657) {

q4657.ed_278 = ((V3) (((Fn) (e_, a_) -> this.V_5110(Js.arg(a_, 0),Js.arg(a_, 1),Js.arg(a_, 2))).c(null, Js.junta(Js.esp((Arr) (p42.g(q4657.p_213))))))).applyQuaternion(q4657.Y_218);
q4657.by_279 = q4657.ed_278.negate();
q4657.by_279.addScaledVector(q4657.bx_261, -(q4657.by_279.dot(q4657.bx_261)));
if (((q4657.by_279.lengthSq()) < 0.001)) {
q4657.by_279 = this.V_5110((Object) (0.), (Object) (1.), (Object) (0.));
}
q4657.by_279.normalize();
Js.nada((Jo) (p46.p(q4657.out_234, (Jo) (Js.ch(q4657.M_235, (((V3) (p44.g((Jo) (p43.g(q4657.out_234))))).clone()).addScaledVector(((V3) (((Fn) (e_, a_) -> this.dir_4659(Js.n(Js.arg(a_, 0)),Js.n(Js.arg(a_, 1)))).c(null, Js.junta(Js.esp((Arr) (p45.g(q4657.p_213))))))).applyQuaternion(q4657.Y_218), -0.6), (new Q()).setFromRotationMatrix((new M4()).makeBasis(q4657.bx_261, q4657.by_279, (this.V_5110((Object) null, (Object) null, (Object) null)).crossVectors(q4657.bx_261, q4657.by_279))))))));
if ((((Arr) (p47.g((Jo) (q4657.ks_211.get(0.))))) != null)) {
q4657.x2_280 = ((V3) (((Fn) (e_, a_) -> this.dir_4659(Js.n(Js.arg(a_, 0)),Js.n(Js.arg(a_, 1)))).c(null, Js.junta(Js.esp(this.chan_4658(q4657.ks_211, "b2", q4657.t_212)))))).applyQuaternion(q4657.Y_218);
q4657.y2_281 = (((V3) (((Fn) (e_, a_) -> this.V_5110(Js.arg(a_, 0),Js.arg(a_, 1),Js.arg(a_, 2))).c(null, Js.junta(Js.esp(this.chan_4658(q4657.ks_211, "e2", q4657.t_212)))))).applyQuaternion(q4657.Y_218)).negate();
q4657.y2_281.addScaledVector(q4657.x2_280, -(q4657.y2_281.dot(q4657.x2_280)));
if (((q4657.y2_281.lengthSq()) < 0.001)) {
q4657.y2_281.set(0., 1., 0.);
}
q4657.y2_281.normalize();
q4657.dE_282 = ((((V3) (p49.g((Jo) (p48.g(q4657.out_234))))).clone()).sub((V3) (p51.g((Jo) (p50.g(q4657.out_234)))))).normalize();
Js.nada((Jo) (p56.p(q4657.out_234, (Jo) (Js.ch(q4657.M_235, (((V3) (p53.g((Jo) (p52.g(q4657.out_234))))).clone()).addScaledVector(q4657.dE_282, (10. * (p55.d((Jo) (p54.g(q4657.out_234))))) - 0.6), (new Q()).setFromRotationMatrix((new M4()).makeBasis(q4657.x2_280, q4657.y2_281, (this.V_5110((Object) null, (Object) null, (Object) null)).crossVectors(q4657.x2_280, q4657.y2_281))))))));
}
return Js.SEGUE;
    }

    private Object solve_4657_6(final Q4657 q4657) {

if ((!((((Arr) (p57.g((Jo) (q4657.ks_211.get(0.))))) != null)) && this.COM_MINI_209)) {
q4657.m_283 = 78. - (88. * (Js.n(p58.g(q4657.p_213))));
q4657.x2_284 = (this.dir_4659(Js.n(Js.get(p59.g(q4657.p_213), 0.)), Js.n(Js.soma(Js.get(p60.g(q4657.p_213), 1.), (Object) (q4657.m_283))))).applyQuaternion(q4657.Y_218);
q4657.y2_285 = (this.dir_4659(Js.n(Js.get(p61.g(q4657.p_213), 0.)), Js.n(Js.soma(Js.soma(Js.get(p62.g(q4657.p_213), 1.), (Object) (q4657.m_283)), (Object) (90.))))).applyQuaternion(q4657.Y_218);
q4657.dE_286 = p69.c(p66.c(p65.c(p64.g(p63.g(q4657.out_234))), p68.g(p67.g(q4657.out_234))));
p76.p(q4657.out_234, Js.ch(q4657.M_235, p73.c(p72.c(p71.g(p70.g(q4657.out_234))), q4657.dE_286, (Object) ((10. * (Js.n(p75.g(p74.g(q4657.out_234))))) - 0.6)), (new Q()).setFromRotationMatrix((new M4()).makeBasis((V3) (q4657.x2_284), (V3) (q4657.y2_285), (this.V_5110((Object) null, (Object) null, (Object) null)).crossVectors((V3) (q4657.x2_284), (V3) (q4657.y2_285))))));
}
if ((((Arr) (p77.g((Jo) (q4657.ks_211.get(0.))))) != null)) {
p78.p(q4657.p_213, this.chan_4658(q4657.ks_211, "esc", q4657.t_212));
}
Js.nada((V3) (p81.p(q4657.out_234, (((V3) (p80.g((Jo) (p79.g(q4657.out_234))))).clone()).addScaledVector(q4657.bx_261, 13.5))));
Js.nada((V3) (p84.p(q4657.out_234, (((V3) (p83.g((Jo) (p82.g(q4657.out_234))))).clone()).addScaledVector(q4657.bx_261, 5.))));
return (Object) (q4657.out_234);

    }

    private void inicio0() {
{
this.D_168 = Math.PI / 180.;
}
{
this.EASE_181 = new Jo(F0, ((Fn) (e_, a_) -> (Object) (this.linear_4652(Js.n(Js.arg(a_, 0))))), ((Fn) (e_, a_) -> (Object) (this.in_4653(Js.n(Js.arg(a_, 0))))), ((Fn) (e_, a_) -> (Object) (this.out_4654(Js.n(Js.arg(a_, 0))))), ((Fn) (e_, a_) -> (Object) (this.inout_4655(Js.n(Js.arg(a_, 0))))));
}
{
this.LAG_186 = new Jo(F1, (Object) (-0.5), (Object) (-0.3), (Object) (-0.5), (Object) (-0.3), (Object) (-0.3), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (-0.6), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (0.));
}
{
this.BASE_187 = new Jo(F2, new Arr((Object) (0.), (Object) (12.), (Object) (0.)), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (0.), new Arr((Object) (0.), (Object) (-86.)), (Object) (0.), new Arr((Object) (0.), (Object) (-40.)), new Arr((Object) (0.), (Object) (-1.), (Object) (0.)), new Arr((Object) (0.), (Object) (-86.)), (Object) (0.), (Object) (0.), new Arr((Object) (-2.2), (Object) (0.), (Object) (0.)), new Arr((Object) (2.2), (Object) (0.), (Object) (0.)), new Arr((Object) (0.), (Object) (0.), (Object) (0.)), new Arr((Object) (0.), (Object) (0.), (Object) (0.)), (Object) (1.), (Object) (1.), (Object) (0.), (Object) (0.));
}
{
this.COM_MINI_209 = (Tc.par("mini", 0.)) > 0.5;
}
{
this.api_287 = new Jo(F3, ((Fn) (e_, a_) -> this.fill_4656((Arr) (Js.arg(a_, 0)))), ((Fn) (e_, a_) -> this.solve_4657((Arr) (Js.arg(a_, 0)),Js.n(Js.arg(a_, 1)))), ((Fn) (e_, a_) -> this.chan_4658((Arr) (Js.arg(a_, 0)),(String) (Js.arg(a_, 1)),Js.n(Js.arg(a_, 2)))), ((Fn) (e_, a_) -> this.dir_4659(Js.n(Js.arg(a_, 0)),Js.n(Js.arg(a_, 1)))));
}
    }
}
