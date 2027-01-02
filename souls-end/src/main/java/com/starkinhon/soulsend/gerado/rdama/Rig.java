// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.rdama;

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
    private static final Ps p36 = new Ps("clone");
    private static final Ps p37 = new Ps("addScaledVector");
    private static final Ps p38 = new Ps("sub");
    private static final Ps p39 = new Ps("length");
    private static final Ps p40 = new Ps("applyQuaternion");
    private static final Ps p41 = new Ps("x");
    private static final Ps p42 = new Ps("z");
    private static final Ps p43 = new Ps("y");
    private static final Ps p44 = new Ps("g2");
    private static final Ps p45 = new Ps("g2");
    private static final Ps p46 = new Ps("sh");
    private static final Ps p47 = new Ps("x");
    private static final Ps p48 = new Ps("hand");
    private static final Ps p49 = new Ps("elbow");
    private static final Ps p50 = new Ps("ed");
    private static final Ps p51 = new Ps("armR");
    private static final Ps p52 = new Ps("hand");
    private static final Ps p53 = new Ps("ra");
    private static final Ps p54 = new Ps("blade");
    private static final Ps p55 = new Ps("blade");
    private static final Ps p56 = new Ps("pos");
    private static final Ps p57 = new Ps("tip");
    private static final Ps p58 = new Ps("blade");
    private static final Ps p59 = new Ps("pos");
    private static final Ps p60 = new Ps("base");
    private static final Ps p61 = new Ps("atrasoE");
    private static final Ps p62 = new Ps("t");
    private static final Ps p63 = new Ps("t");
    private static final Ps p64 = new Ps("t");
    private static final Ps p65 = new Ps("ease");
    private static final Ps p66 = new Ps("t");
    private static final Ps p67 = new Ps("t");
    private static final Ps p68 = new Ps("t");
    private static final Ps p69 = new Ps("map");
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
    Jo api_279;

    void liga(Tudo t) {

    }
    void inicia() {
        inicio0();
    }

    private static final class Q4511 {
        Object eu_;
        Arr ks_210;
        double t_211;
        Jo p_212;
        double face_214;
        double chest_215;
        Q R_216;
        Q Y_217;
        Q HY_218;
        V3 H_219;
        Fn J_220;
        Jo F_222;
        Fn at_229;
        Jo out_233;
        Fn M_234;
        Fn limb_237;
        V3 bx_260;
        V3 ed_277;
        V3 by_278;
    }

    double linear_4506(double u_182) {
return u_182;
    }

    double in_4507(double u_183) {
return Js.pow(u_183, 1.8);
    }

    double out_4508(double u_184) {
return 1. - (Js.pow(1. - u_184, 3.));
    }

    double inout_4509(double u_185) {
return (u_185 * u_185) * ((3. - (2. * u_185)));
    }

    Arr fill_4510(Arr keys_189) {
final Js.RO<Jo> p_190 = new Js.RO<Jo>(this.BASE_187);
return keys_189.map(((Fn) (eu5038, a5038) -> {
final Object k_191 = Js.arg(a5038, 0);
return p_190.v = new Jo().copiaDe(p_190.v).com("ease", "inout").com("nome", null).copiaDe(k_191);
}));
    }

    Jo solve_4511(Arr ks_210p, double t_211p) {
final Q4511 q4511 = new Q4511();
q4511.eu_ = null;
q4511.ks_210 = ks_210p;
q4511.t_211 = t_211p;
this.solve_4511_1(q4511);
this.solve_4511_2(q4511);
this.solve_4511_3(q4511);
return (Jo) (this.solve_4511_4(q4511));
    }

    Object chan_4512(Arr ks_199, String c_200, double t_201) {
Object Ot0 = null;
final Object lag_202 = (((Js.eq(c_200, "la")) || (Js.eq(c_200, "le"))) || (Js.eq(c_200, "sl"))) ? (Js.b((Ot0 = p61.g((Jo) (ks_199.get(0.))))) ? Ot0 : ((Object) (0.))) : ((Object) (Js.n(Js.get(this.LAG_186, c_200))));
t_201 = Math.max(p62.d((Jo) (ks_199.get(0.))), Math.min(p63.d((Jo) (ks_199.get(((double) ks_199.n) - 1.))), t_201 - (Js.n(lag_202))));
double i_203 = 0.;
while (((i_203 < (((double) ks_199.n) - 2.)) && ((p64.d((Jo) (ks_199.get(i_203 + 1.)))) <= t_201))) {
i_203 = i_203 + 1.;
}
final Jo a_204 = (Jo) (ks_199.get(i_203));
final Jo b_205 = (Jo) (ks_199.get(i_203 + 1.));
final double u_206 = Js.n(Js.chama(this.EASE_181, (String) (p65.g(b_205)), (Object) (Math.max(0., Math.min(1., ((t_201 - (p66.d(a_204)))) / (((p67.d(b_205)) - (p68.d(a_204)))))))));
final Object v_207 = this.mix_5053(Js.get(a_204, c_200), Js.get(b_205, c_200), u_206);
if (((Js.eq(c_200, "fr")) || (Js.eq(c_200, "fl")))) {
final double d_208 = Js.hypot((Js.n(((Arr) (Js.get(b_205, c_200))).get(0.))) - (Js.n(((Arr) (Js.get(a_204, c_200))).get(0.))), (Js.n(((Arr) (Js.get(b_205, c_200))).get(2.))) - (Js.n(((Arr) (Js.get(a_204, c_200))).get(2.))));
if (((((Js.n(((Arr) (Js.get(a_204, c_200))).get(1.))) < 0.1) && ((Js.n(((Arr) (Js.get(b_205, c_200))).get(1.))) < 0.1)) && (d_208 > 0.5))) {
Js.put(v_207, 1., Js.soma(Js.get(v_207, 1.), (Object) ((Math.min(3., d_208 * 0.35)) * (Js.sin(Math.PI * u_206)))));
}
}
return v_207;
    }

    V3 dir_4513(double y_179, double p_180) {
return this.V_5041((Object) ((-(Js.sin(y_179 * this.D_168))) * (Js.cos(p_180 * this.D_168))), (Object) (Js.sin(p_180 * this.D_168)), (Object) ((Js.cos(y_179 * this.D_168)) * (Js.cos(p_180 * this.D_168))));
    }

    Q qE_5040(double x_174, double y_175, double z_176, Object o_177) {
return (new Q()).setFromEuler(new E(x_174 * this.D_168, y_175 * this.D_168, z_176 * this.D_168, Js.b(o_177) ? o_177 : ("YXZ")));
    }

    V3 V_5041(Object x_170, Object y_171, Object z_172) {
return new V3(Js.z(x_170), Js.z(y_171), Js.z(z_172));
    }

    Object mix_5053(Object a_193, Object b_194, double u_195) {
return (a_193 instanceof Arr) ? ((Arr) (p69.c(a_193, ((Fn) (eu5351, a5351) -> {
final Object x_196 = Js.arg(a5351, 0);
final Object i_197 = Js.arg(a5351, 1);
return Js.soma(x_196, (Object) ((((Js.n(Js.get(b_194, i_197))) - (Js.n(x_196)))) * u_195));
})))) : (Js.soma(a_193, (Object) ((((Js.n(b_194)) - (Js.n(a_193)))) * u_195)));
    }

    private Object solve_4511_1(final Q4511 q4511) {

q4511.p_212 = new Jo();
for (String s5622 : Js.nomes(this.LAG_186)) {
final String c_213 = s5622;
Js.put(q4511.p_212, c_213, this.chan_4512(q4511.ks_210, c_213, q4511.t_211));
}
q4511.face_214 = p1.d((Jo) (q4511.ks_210.get(0.)));
q4511.chest_215 = (p2.d(q4511.p_212)) + (p3.d(q4511.p_212));
q4511.R_216 = this.qE_5040(p4.d(q4511.p_212), q4511.chest_215, p5.d(q4511.p_212), (Object) null);
q4511.Y_217 = this.qE_5040(0., q4511.chest_215, 0., (Object) null);
q4511.HY_218 = this.qE_5040(0., (p6.d(q4511.p_212)) + ((p7.d(q4511.p_212)) * 0.4), 0., (Object) null);
q4511.H_219 = (V3) (((Fn) (e_, a_) -> this.V_5041(Js.arg(a_, 0),Js.arg(a_, 1),Js.arg(a_, 2))).c(null, Js.junta(Js.esp((Arr) (p8.g(q4511.p_212))))));
q4511.J_220 = ((Fn) (eu5042, a5042) -> {
final Object s_221 = Js.arg(a5042, 0);
return ((this.V_5041((Object) ((Js.n(s_221)) * 1.9), (Object) (0.), (Object) (0.))).applyQuaternion(q4511.HY_218)).add(q4511.H_219);
});
q4511.F_222 = new Jo(F4, (V3) (((Fn) (e_, a_) -> this.V_5041(Js.arg(a_, 0),Js.arg(a_, 1),Js.arg(a_, 2))).c(null, Js.junta(Js.esp((Arr) (p9.g(q4511.p_212)))))), (V3) (((Fn) (e_, a_) -> this.V_5041(Js.arg(a_, 0),Js.arg(a_, 1),Js.arg(a_, 2))).c(null, Js.junta(Js.esp((Arr) (p10.g(q4511.p_212)))))));
{
double n_223 = 0.;
for (; (n_223 < 6.); n_223 = n_223 + 1.) {
{
final Arr l5623 = new Arr(new Arr((V3) (p11.g(q4511.F_222)), (Object) (-1.)), new Arr((V3) (p12.g(q4511.F_222)), (Object) (1.)));
for (int i5623 = 0; i5623 < l5623.n; i5623++) {
final Object d5624 = l5623.a[i5623];
final V3 f_224 = (V3) (Js.get(d5624, 0.));
final double s_225 = Js.n(Js.get(d5624, 1.));
final V3 j_226 = (V3) (Js.ch(q4511.J_220, (Object) (s_225)));
final double h_227 = Js.hypot(j_226.x - f_224.x, j_226.z - f_224.z);
final double m_228 = Math.sqrt(Math.max(0., 144. - (h_227 * h_227)));
if (((j_226.y - f_224.y) > (m_228 + 0.4))) {
q4511.H_219.y = q4511.H_219.y - (((j_226.y - f_224.y) - m_228) - 0.4);
}
}
}
}
}
q4511.at_229 = ((Fn) (eu5045, a5045) -> {
final Object x_230 = Js.arg(a5045, 0);
final Object y_231 = Js.arg(a5045, 1);
final Object z_232 = Js.arg(a5045, 2);
return ((this.V_5041(x_230, y_231, z_232)).applyQuaternion(q4511.R_216)).add(q4511.H_219);
});
q4511.out_233 = new Jo(F5, q4511.p_212, q4511.H_219);
q4511.M_234 = ((Fn) (eu5046, a5046) -> {
final Object pos_235 = Js.arg(a5046, 0);
final Object q_236 = Js.arg(a5046, 1);
return (new Jo(F6, pos_235, q_236));
});
Js.nada((Jo) (p13.p(q4511.out_233, (Jo) (Js.ch(q4511.M_234, (V3) (Js.ch(q4511.at_229, (Object) (0.), (Object) (12.), (Object) (0.))), q4511.R_216)))));
Js.nada((Jo) (p15.p(q4511.out_233, (Jo) (Js.ch(q4511.M_234, (V3) (Js.ch(q4511.at_229, (Object) (0.), (Object) (12.), (Object) (0.))), this.qE_5040(p14.d(q4511.p_212), q4511.chest_215 + (57.3 * (Js.sin((q4511.face_214 - q4511.chest_215) * this.D_168))), 0., (Object) null))))));
q4511.limb_237 = ((Fn) (eu5047, a5047) -> {
final Object top_238 = Js.arg(a5047, 0);
final Object d_239 = Js.arg(a5047, 1);
final Object fwd_240 = Js.arg(a5047, 2);
final V3 y_241 = (((V3) (p16.c(d_239))).negate()).normalize();
final V3 x_242 = ((this.V_5041((Object) null, (Object) null, (Object) null)).crossVectors(y_241, (V3) (fwd_240))).normalize();
final V3 z_243 = (this.V_5041((Object) null, (Object) null, (Object) null)).crossVectors(x_242, y_241);
return (Jo) (Js.ch(q4511.M_234, top_238, (new Q()).setFromRotationMatrix((new M4()).makeBasis(x_242, y_241, z_243))));
});
return Js.SEGUE;
    }

    private Object solve_4511_2(final Q4511 q4511) {

{
final Arr l5625 = new Arr(new Arr("legR", (V3) (p17.g(q4511.F_222)), (Object) (-1.)), new Arr("legL", (V3) (p18.g(q4511.F_222)), (Object) (1.)));
for (int i5625 = 0; i5625 < l5625.n; i5625++) {
final Object d5626 = l5625.a[i5625];
final String n_244 = (String) (Js.get(d5626, 0.));
final V3 f_245 = (V3) (Js.get(d5626, 1.));
final double s_246 = Js.n(Js.get(d5626, 2.));
final V3 j_247 = (V3) (Js.ch(q4511.J_220, (Object) (s_246)));
final double d0_248 = j_247.distanceTo(f_245);
final double bend_249 = Math.max(0., Math.min(1., (12. - d0_248) / 4.));
final V3 fw_250 = (this.V_5041((Object) (0.), (Object) (0.), (Object) (1.))).applyQuaternion(q4511.HY_218);
final V3 knee_251 = (j_247.clone()).addScaledVector(fw_250, 2.4 * bend_249);
final V3 up_252 = ((knee_251.clone()).sub(f_245)).normalize();
final V3 top_253 = (f_245.clone()).addScaledVector(up_252, 12.);
V3 d_254 = (up_252.clone()).negate();
final V3 g_255 = (top_253.clone()).sub(j_247);
final double gl_256 = g_255.length();
final double MAX_257 = (f_245.y < 0.05) ? 5.5 : 3.4;
if ((gl_256 > MAX_257)) {
top_253.addScaledVector(g_255, (-(gl_256 - MAX_257)) / gl_256);
if ((((top_253.y + (d_254.y * 12.)) < 0.) && (top_253.y < 12.))) {
final V3 h_258 = this.V_5041((Object) (d_254.x), (Object) (0.), (Object) (d_254.z));
if (((h_258.length()) < 0.15)) {
Js.nada((h_258.copy(fw_250)).multiplyScalar(-1.));
}
h_258.normalize();
final double y_259 = (-top_253.y) / 12.;
d_254 = (h_258.multiplyScalar(Math.sqrt(1. - (y_259 * y_259)))).setY(y_259);
}
Js.nada((f_245.copy(top_253)).addScaledVector(d_254, 12.));
}
Js.nada((Jo) (Js.put(q4511.out_233, n_244, (Jo) (Js.ch(q4511.limb_237, top_253, d_254, fw_250)))));
Js.nada((V3) (p19.p((Jo) (Js.get(q4511.out_233, n_244)), f_245)));
Js.nada((V3) (p20.p((Jo) (Js.get(q4511.out_233, n_244)), j_247)));
p22.pd((Jo) (Js.get(q4511.out_233, n_244)), ((V3) (p21.g((Jo) (Js.get(q4511.out_233, n_244))))).distanceTo(j_247));
Js.nada((V3) (p23.p((Jo) (Js.get(q4511.out_233, n_244)), ((j_247.clone()).lerp(f_245, 0.5)).addScaledVector(fw_250, 5. * bend_249))));
}
}
return Js.SEGUE;
    }

    private Object solve_4511_3(final Q4511 q4511) {

q4511.bx_260 = ((V3) (((Fn) (e_, a_) -> this.dir_4513(Js.n(Js.arg(a_, 0)),Js.n(Js.arg(a_, 1)))).c(null, Js.junta(Js.esp((Arr) (p24.g(q4511.p_212))))))).applyQuaternion(q4511.Y_217);
{
final Arr l5627 = new Arr(new Arr("armR", (Arr) (p25.g(q4511.p_212)), (Object) (p26.d(q4511.p_212)), (Object) (-1.), (Arr) (p27.g(q4511.p_212)), (Object) (p28.d(q4511.p_212))), new Arr("armL", (Arr) (p29.g(q4511.p_212)), (Object) (p30.d(q4511.p_212)), (Object) (1.), (Arr) (p31.g(q4511.p_212)), (Object) (p32.d(q4511.p_212))));
for (int i5627 = 0; i5627 < l5627.n; i5627++) {
final Object d5628 = l5627.a[i5627];
final String n_261 = (String) (Js.get(d5628, 0.));
final Arr a_262 = (Arr) (Js.get(d5628, 1.));
final double e_263 = Js.n(Js.get(d5628, 2.));
final double s_264 = Js.n(Js.get(d5628, 3.));
final Arr o_265 = (Arr) (Js.get(d5628, 4.));
final double x_266 = Js.n(Js.get(d5628, 5.));
final V3 sh_267 = (V3) (Js.ch(q4511.at_229, (Object) ((s_264 * 5.) + (Js.n(o_265.get(0.)))), (Object) (10. + (Js.n(o_265.get(1.)))), (Object) (Js.n(o_265.get(2.)))));
final V3 top_268 = (sh_267.clone()).add(((this.V_5041((Object) (0.), (Object) (-1.6), (Object) (-1.8))).applyQuaternion(q4511.Y_217)).multiplyScalar(e_263));
Arr A_269 = a_262;
double X_270 = x_266;
if (((s_264 > 0.) && ((p33.d(q4511.p_212)) > 0.))) {
final Object v_271 = p38.c(p37.c(p36.c(p35.g(p34.g(q4511.out_233))), q4511.bx_260, (Object) (-3.)), top_268);
final Object l_272 = p39.c(v_271);
p40.c(v_271, (q4511.Y_217.clone()).invert());
final Arr w_273 = new Arr((Object) ((Js.atan2(-(Js.n(p41.g(v_271))), Js.n(p42.g(v_271)))) / this.D_168), (Object) ((Js.asin((Js.n(p43.g(v_271))) / (Js.n(l_272)))) / this.D_168));
A_269 = a_262.map(((Fn) (eu5052, a5052) -> {
final Object q_274 = Js.arg(a5052, 0);
final Object i_275 = Js.arg(a5052, 1);
return Js.soma(q_274, (Object) ((((Js.n(Js.get(w_273, i_275))) - (Js.n(q_274)))) * (Js.n(p44.g(q4511.p_212)))));
}));
X_270 = x_266 + ((((Math.max(0.85, Math.min(1.2, (Js.n(l_272)) / 10.))) - x_266)) * (Js.n(p45.g(q4511.p_212))));
}
final V3 d_276 = ((V3) (((Fn) (e_, a_) -> this.dir_4513(Js.n(Js.arg(a_, 0)),Js.n(Js.arg(a_, 1)))).c(null, Js.junta(Js.esp(A_269))))).applyQuaternion(q4511.Y_217);
Js.nada((Jo) (Js.put(q4511.out_233, n_261, (Jo) (Js.ch(q4511.M_234, top_268, (q4511.Y_217.clone()).multiply(this.qE_5040(-((90. + (Js.n(A_269.get(1.))))), -(Js.n(A_269.get(0.))), 0., (Object) null)))))));
Js.nada((V3) (p46.p((Jo) (Js.get(q4511.out_233, n_261)), sh_267)));
p47.pd((Jo) (Js.get(q4511.out_233, n_261)), X_270);
Js.nada((V3) (p48.p((Jo) (Js.get(q4511.out_233, n_261)), (top_268.clone()).addScaledVector(d_276, 10.))));
Js.nada((V3) (p49.p((Jo) (Js.get(q4511.out_233, n_261)), (top_268.clone()).addScaledVector(d_276, 4.5))));
}
}
return Js.SEGUE;
    }

    private Object solve_4511_4(final Q4511 q4511) {

q4511.ed_277 = ((V3) (((Fn) (e_, a_) -> this.V_5041(Js.arg(a_, 0),Js.arg(a_, 1),Js.arg(a_, 2))).c(null, Js.junta(Js.esp((Arr) (p50.g(q4511.p_212))))))).applyQuaternion(q4511.Y_217);
q4511.by_278 = q4511.ed_277.negate();
q4511.by_278.addScaledVector(q4511.bx_260, -(q4511.by_278.dot(q4511.bx_260)));
if (((q4511.by_278.lengthSq()) < 0.001)) {
q4511.by_278 = this.V_5041((Object) (0.), (Object) (1.), (Object) (0.));
}
q4511.by_278.normalize();
Js.nada((Jo) (p54.p(q4511.out_233, (Jo) (Js.ch(q4511.M_234, (((V3) (p52.g((Jo) (p51.g(q4511.out_233))))).clone()).addScaledVector(((V3) (((Fn) (e_, a_) -> this.dir_4513(Js.n(Js.arg(a_, 0)),Js.n(Js.arg(a_, 1)))).c(null, Js.junta(Js.esp((Arr) (p53.g(q4511.p_212))))))).applyQuaternion(q4511.Y_217), -0.6), (new Q()).setFromRotationMatrix((new M4()).makeBasis(q4511.bx_260, q4511.by_278, (this.V_5041((Object) null, (Object) null, (Object) null)).crossVectors(q4511.bx_260, q4511.by_278))))))));
Js.nada((V3) (p57.p(q4511.out_233, (((V3) (p56.g((Jo) (p55.g(q4511.out_233))))).clone()).addScaledVector(q4511.bx_260, 13.5))));
Js.nada((V3) (p60.p(q4511.out_233, (((V3) (p59.g((Jo) (p58.g(q4511.out_233))))).clone()).addScaledVector(q4511.bx_260, 5.))));
return (Object) (q4511.out_233);

    }

    private void inicio0() {
{
this.D_168 = Math.PI / 180.;
}
{
this.EASE_181 = new Jo(F0, ((Fn) (e_, a_) -> (Object) (this.linear_4506(Js.n(Js.arg(a_, 0))))), ((Fn) (e_, a_) -> (Object) (this.in_4507(Js.n(Js.arg(a_, 0))))), ((Fn) (e_, a_) -> (Object) (this.out_4508(Js.n(Js.arg(a_, 0))))), ((Fn) (e_, a_) -> (Object) (this.inout_4509(Js.n(Js.arg(a_, 0))))));
}
{
this.LAG_186 = new Jo(F1, (Object) (-0.5), (Object) (-0.3), (Object) (-0.5), (Object) (-0.3), (Object) (-0.3), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (-0.6), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (0.));
}
{
this.BASE_187 = new Jo(F2, new Arr((Object) (0.), (Object) (12.), (Object) (0.)), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (0.), new Arr((Object) (0.), (Object) (-86.)), (Object) (0.), new Arr((Object) (0.), (Object) (-40.)), new Arr((Object) (0.), (Object) (-1.), (Object) (0.)), new Arr((Object) (0.), (Object) (-86.)), (Object) (0.), (Object) (0.), new Arr((Object) (-2.2), (Object) (0.), (Object) (0.)), new Arr((Object) (2.2), (Object) (0.), (Object) (0.)), new Arr((Object) (0.), (Object) (0.), (Object) (0.)), new Arr((Object) (0.), (Object) (0.), (Object) (0.)), (Object) (1.), (Object) (1.), (Object) (0.), (Object) (0.));
}
{
this.api_279 = new Jo(F3, ((Fn) (e_, a_) -> this.fill_4510((Arr) (Js.arg(a_, 0)))), ((Fn) (e_, a_) -> this.solve_4511((Arr) (Js.arg(a_, 0)),Js.n(Js.arg(a_, 1)))), ((Fn) (e_, a_) -> this.chan_4512((Arr) (Js.arg(a_, 0)),(String) (Js.arg(a_, 1)),Js.n(Js.arg(a_, 2)))), ((Fn) (e_, a_) -> this.dir_4513(Js.n(Js.arg(a_, 0)),Js.n(Js.arg(a_, 1)))));
}
    }
}
