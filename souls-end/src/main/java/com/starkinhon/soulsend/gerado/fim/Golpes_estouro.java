// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.fim;

import com.starkinhon.poderes.teatro.*;

@SuppressWarnings({"unused", "RedundantCast", "unchecked"})
public final class Golpes_estouro {
    Golpes_glsl m_golpes_glsl;
    Palco m_palco;
    Fx m_fx;
    private static final Ps p1 = new Ps("su");
    private static final Ps p2 = new Ps("cl");
    private static final Ps p3 = new Ps("BASE");
    private static final Ps p4 = new Ps("BASE");
    private static final Ps p5 = new Ps("q");
    private static final Ps p6 = new Ps("q");
    private static final Ps p7 = new Ps("m");
    private static final Ps p8 = new Ps("m");
    private static final Ps p9 = new Ps("visible");
    private static final Ps p10 = new Ps("q");
    private static final Ps p11 = new Ps("uKb");
    private static final Ps p12 = new Ps("value");
    private static final Ps p13 = new Ps("q");
    private static final Ps p14 = new Ps("uPb");
    private static final Ps p15 = new Ps("value");
    private static final Ps p16 = new Ps("p");
    private static final Ps p17 = new Ps("q");
    private static final Ps p18 = new Ps("uRb");
    private static final Ps p19 = new Ps("R");
    private static final Ps p20 = new Ps("value");
    private static final Ps p21 = new Ps("BASE");
    private static final Ps p22 = new Ps("BASE");
    private static final Ps p23 = new Ps("q");
    private static final Ps p24 = new Ps("q");
    private static final Ps p25 = new Ps("m");
    private static final Ps p26 = new Ps("m");
    private static final Ps p27 = new Ps("q");
    private static final Ps p28 = new Ps("m");
    private static final Ps p29 = new Ps("q");
    private static final Ps p30 = new Ps("uPb");
    private static final Ps p31 = new Ps("value");
    private static final Ps p32 = new Ps("p");
    private static final Ps p33 = new Ps("uQ");
    private static final Ps p34 = new Ps("q");
    private static final Ps p35 = new Ps("value");
    private static final Ps p36 = new Ps("uRb");
    private static final Ps p37 = new Ps("R");
    private static final Ps p38 = new Ps("value");
    private static final Ps p39 = new Ps("uRa");
    private static final Ps p40 = new Ps("racha");
    private static final Ps p41 = new Ps("value");
    private static final Forma F0 = Forma.de("uPb", "uKb", "uRb");
    private static final Forma F1 = Forma.de("value");
    private static final Forma F2 = Forma.de("uPb", "uQ", "uRb", "uF", "uRa");
    private static final Forma F3 = Forma.de("Bola", "Vidro");
    Jo Z_5233;
    String BOLA_V_5240;
    String BOLA_F_5241;
    Classe Bola_5242;
    String VID_V_5251;
    String VID_F_5252;
    Classe Vidro_5253;
    Jo Estouro_5305;

    void liga(Tudo t) {
        m_golpes_glsl = t.golpes_glsl;
        m_palco = t.palco;
        m_fx = t.fx;
    }
    void inicia() {
        inicio0();
        inicio1();
        inicio2();
    }

    private static final class Q7345 {
        Object eu_;
        Object P_5254;
        Object r_5255;
        Object n_5256;
        Arr S_5257;
        Arr pos_5258;
        Arr C_5259;
        Arr R_5260;
        Arr e_5261;
        Geo g_5299;
    }

    V3 v_7341(double x_5237, double y_5238, double z_5239) {
return new V3(x_5237, y_5238, z_5239);
    }

    private Object f_7345_1(final Q7345 q7345) {

q7345.S_5257 = new Arr();
q7345.pos_5258 = new Arr();
q7345.C_5259 = new Arr();
q7345.R_5260 = new Arr();
q7345.e_5261 = new Arr();
{
double i_5262 = 0.;
for (; (i_5262 < (Js.n(q7345.n_5256))); i_5262 = i_5262 + 1.) {
final double y_5263 = (-0.12) + ((1.12 * (i_5262 + 0.5)) / (Js.n(q7345.n_5256)));
final double a_5264 = (i_5262 * 2.39996) + ((((Js.n(Js.ch(q7345.r_5255))) - 0.5)) * 0.9);
final V3 s_5265 = this.v_7341(0., 0., 0.);
final double yy_5266 = this.m_palco.cl_6902(y_5263 + ((((Js.n(Js.ch(q7345.r_5255))) - 0.5)) * 0.09), (Object) (-0.2), (Object) (1.));
final double k_5267 = Math.sqrt(1. - (yy_5266 * yy_5266));
q7345.S_5257.push(s_5265.set((Js.cos(a_5264)) * k_5267, yy_5266, (Js.sin(a_5264)) * k_5267));
}
}
return Js.SEGUE;
    }

    private Object f_7345_2(final Q7345 q7345) {

{
final Arr l8600 = q7345.S_5257;
for (int i8600 = 0; i8600 < l8600.n; i8600++) {
final V3 s_5268 = (V3) (l8600.a[i8600]);
final V3 u_5269 = ((this.v_7341(0., 0., 0.)).crossVectors(((Math.abs(s_5268.y)) > 0.9) ? (this.v_7341(1., 0., 0.)) : (this.v_7341(0., 1., 0.)), s_5268)).normalize();
final V3 w_5270 = (this.v_7341(0., 0., 0.)).crossVectors(s_5268, u_5269);
final double E_5271 = 0.22;
final Js.RO<Arr> p_5272 = new Js.RO<Arr>(new Arr(new Arr((Object) (-E_5271), (Object) (-E_5271)), new Arr((Object) (E_5271), (Object) (-E_5271)), new Arr((Object) (E_5271), (Object) (E_5271)), new Arr((Object) (-E_5271), (Object) (E_5271))));
{
final Arr l8601 = q7345.S_5257;
for (int i8601 = 0; i8601 < l8601.n; i8601++) {
final V3 q_5273 = (V3) (l8601.a[i8601]);
if (((Js.eq(q_5273, s_5268)) || ((q_5273.distanceTo(s_5268)) > 0.7))) {
continue;
}
final V3 d_5274 = (q_5273.clone()).sub(s_5268);
final double c0_5275 = d_5274.dot(s_5268);
final double cu_5276 = d_5274.dot(u_5269);
final double cw_5277 = d_5274.dot(w_5270);
final Tudo.Ld_Arr l_5278 = (a_5279) -> {
return (c0_5275 + ((Js.n(a_5279.get(0.))) * cu_5276)) + ((Js.n(a_5279.get(1.))) * cw_5277);
};
final Arr o_5280 = new Arr();
{
double i_5281 = 0.;
for (; (i_5281 < ((double) p_5272.v.n)); i_5281 = i_5281 + 1.) {
final Arr a_5282 = (Arr) (p_5272.v.get(i_5281));
final Arr b_5283 = (Arr) (p_5272.v.get((i_5281 + 1.) % ((double) p_5272.v.n)));
final double la_5284 = l_5278.c(a_5282);
final double lb_5285 = l_5278.c(b_5283);
if ((la_5284 <= 0.)) {
o_5280.push(a_5282);
}
if ((((la_5284 < 0.) && (lb_5285 > 0.)) || ((la_5284 > 0.) && (lb_5285 < 0.)))) {
final double k_5286 = la_5284 / (la_5284 - lb_5285);
o_5280.push(new Arr((Object) ((Js.n(a_5282.get(0.))) + ((((Js.n(b_5283.get(0.))) - (Js.n(a_5282.get(0.))))) * k_5286)), (Object) ((Js.n(a_5282.get(1.))) + ((((Js.n(b_5283.get(1.))) - (Js.n(a_5282.get(1.))))) * k_5286))));
}
}
}
p_5272.v = o_5280;
if (!((Js.b((double) p_5272.v.n)))) {
break;
}
}
}
if ((((double) p_5272.v.n) < 3.)) {
continue;
}
final Tudo.LV3_Arr pt_5287 = (a_5288) -> {
return ((s_5268.clone()).addScaledVector(u_5269, Js.n(a_5288.get(0.)))).addScaledVector(w_5270, Js.n(a_5288.get(1.)));
};
final V3 cx_5289 = pt_5287.c((new Arr((Object) (0.), (Object) (1.))).map(((Fn) (eu7350, a7350) -> {
final Object i_5290 = Js.arg(a7350, 0);
return (Object) ((Js.n(p_5272.v.reduce(((Fn) (eu7351, a7351) -> {
final Object t_5291 = Js.arg(a7351, 0);
final Object a_5292 = Js.arg(a7351, 1);
return Js.soma(t_5291, (Object) (Js.n(Js.get(a_5292, i_5290))));
}), (Object) (0.)))) / ((double) p_5272.v.n));
})));
final Arr rs_5293 = new Arr((Object) (Js.n(Js.ch(q7345.r_5255))), (Object) (Js.n(Js.ch(q7345.r_5255))), (Object) (Js.n(Js.ch(q7345.r_5255))));
final Tudo.LN_V3_d poe_5294 = (q_5295, k_5296) -> {
q7345.pos_5258.push((Object) (q_5295.x), (Object) (q_5295.y), (Object) (q_5295.z));
q7345.C_5259.push((Object) (cx_5289.x), (Object) (cx_5289.y), (Object) (cx_5289.z));
q7345.R_5260.push(Js.junta(Js.esp(rs_5293)));
q7345.e_5261.push((Object) (k_5296));
return null;
};
p_5272.v.forEach(((Fn) (eu7353, a7353) -> {
final Object a_5297 = Js.arg(a7353, 0);
final Object i_5298 = Js.arg(a7353, 1);
poe_5294.c(cx_5289, 1.);
poe_5294.c(pt_5287.c((Arr) (a_5297)), 0.);
poe_5294.c(pt_5287.c((Arr) (p_5272.v.get((Js.n((Js.soma(i_5298, (Object) (1.))))) % ((double) p_5272.v.n)))), 0.);
return null;
}));
}
}
return Js.SEGUE;
    }

    private Object f_7345_3(final Q7345 q7345) {

q7345.g_5299 = new Geo();
{
final Arr l8602 = new Arr(new Arr("position", q7345.pos_5258, (Object) (3.)), new Arr("aC", q7345.C_5259, (Object) (3.)), new Arr("aR", q7345.R_5260, (Object) (3.)), new Arr("aE", q7345.e_5261, (Object) (1.)));
for (int i8602 = 0; i8602 < l8602.n; i8602++) {
final Object d8603 = l8602.a[i8602];
final String k_5300 = (String) (Js.get(d8603, 0.));
final Arr A_5301 = (Arr) (Js.get(d8603, 1.));
final double m_5302 = Js.n(Js.get(d8603, 2.));
q7345.g_5299.setAttribute(k_5300, At.f32(A_5301, m_5302));
}
}
Js.nada((Jo) (p23.p(q7345.eu_, new Jo(F2, new Jo(F1, this.v_7341(0., 0., 0.)), new Jo(F1, (Object) (0.)), new Jo(F1, (Object) (1.)), new Jo(F1, (Object) (0.8)), new Jo(F1, (Object) (0.))))));
Js.nada((Mesh) (p25.p(q7345.eu_, this.m_palco.bota_6917(q7345.g_5299, this.m_fx.mat_6894(new Jo().com("vertexShader", this.VID_V_5251).com("fragmentShader", this.VID_F_5252).com("uniforms", (Jo) (p24.g(q7345.eu_))).com("side", (Object) (Tc.DoubleSide)).copiaDe(this.m_palco.ALFA_965)), (Object) (8.), (Object) null))));
return Js.SEGUE;
    }

    private void inicio0() {
{
this.Z_5233 = this.m_golpes_glsl.G_1193;
}
{
this.BOLA_V_5240 = ((String) (p3.g(this.Z_5233))) + ("uniform vec3 uPb; uniform float uKb,uRb; out vec3 vD,vW; void main(){ vec3 d=normalize(position); float n=gn(d*1.9+vec3(0.,-uKb*.8,0.)), m=gn(d*4.6+vec3(0.,-uKb*1.5,3.)); float r=uRb*(1.+.20*n+.08*m); vD=d; vW=uPb+d*r*vec3(1.,1.+.10*ss(.4,2.,uKb),1.); gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }");
}
{
this.BOLA_F_5241 = ((String) (p4.g(this.Z_5233))) + ("in vec3 vD,vW; uniform float uKb; out vec4 o; void main(){ vec3 n=normalize(cross(dFdx(vW),dFdy(vW))+1e-9), rd=normalize(vW-uCam); float q=abs(dot(normalize(mix(n*sign(dot(n,vD)+1e-5),vD,.5)),rd)); vec3 p=(floor(vD*96.)+.5)/96.;\n float a1=gn(p*2.3+vec3(0.,-uKb*.7,0.)), a2=gn(p*5.4+vec3(a1*.9,-uKb*1.1,4.)), a3=gn(p*9.+vec3(2.,-uKb*1.6,a1)); float v1=pow(max(1.-abs(a2)*3.6,0.),3.), v2=pow(max(1.-abs(a3)*3.2,0.),3.);\n float k=uKb/2.1, frio=ss(.02,.55,k), placa=ss(-.02,.16,a1*.8+a2*.55-.30+.72*frio), veio=max(v1,.6*v2);\n float h=mix(.96,.33,ss(0.,.10,k))+.18*a1+.16*a2+.10*a3+.34*v1+.06*q; vec3 c=en(h); c=mix(c,TINTA*1.5+en(.22)*(.25+.75*pow(1.-q,2.))*.55,placa); c+=en(.86)*veio*placa*(1.-.55*ss(.5,1.,k));\n float fura=a1*.55+a2*.5+a3*.18+.78-1.75*ss(.16,1.,k)+.12*vD.y; if(fura<0.) discard; c+=en(.95)*ss(.10,0.,fura)*ss(.16,.22,k)*(1.-.5*k);\n float a=mix(.93,.80,frio)*ss(1.,6.,length(vW-uCam))*ss(1.,.9,k); o=vec4(c*a,a); }");
}
{
this.Bola_5242 = new Classe(null)
.faz(((Fn) (eu7340, a7340) -> {
final Object P_5243 = Js.arg(a7340, 0);
final Geo g_5244 = Geo.esfera(1., 128., 80.);
Js.nada((Jo) (p5.p(eu7340, new Jo(F0, new Jo(F1, this.v_7341(0., 0., 0.)), new Jo(F1, (Object) (0.)), new Jo(F1, (Object) (1.))))));
Js.nada((Arr) (p7.p(eu7340, (new Arr(new Arr((Object) (Tc.BackSide), (Object) (2.)), new Arr((Object) (Tc.FrontSide), (Object) (3.)))).map(((Fn) (eu7342, a7342) -> {
final Object a7342_0 = Js.arg(a7342, 0);
final double side_5245 = Js.n(Js.get(a7342_0, 0.));
final double o_5246 = Js.n(Js.get(a7342_0, 1.));
return this.m_palco.bota_6917(g_5244, this.m_fx.mat_6894(new Jo().com("vertexShader", this.BOLA_V_5240).com("fragmentShader", this.BOLA_F_5241).com("uniforms", (Jo) (p6.g(eu7340))).copiaDe(this.m_palco.ALFA_965).com("side", (Object) (side_5245)).com("depthWrite", (Object) (true))), (Object) (o_5246), (Object) null);
})))));
return null;
}))
.m("em", ((Fn) (eu7343, a7343) -> {
final Object k_5247 = Js.arg(a7343, 0);
final Object o_5248 = Js.arg(a7343, 1);
final boolean on_5249 = ((Js.n(k_5247)) > 0.) && ((Js.n(k_5247)) < 2.1);
Js.nada(((Arr) (p8.g(eu7343))).forEach(((Fn) (eu7344, a7344) -> {
final Object m_5250 = Js.arg(a7344, 0);
return (Object) (Js.b(p9.p(m_5250, (Object) (on_5249))));
})));
if (!(on_5249)) {
return null;
}
p12.p((Jo) (p11.g((Jo) (p10.g(eu7343)))), k_5247);
Js.nada(((V3) (p15.g((Jo) (p14.g((Jo) (p13.g(eu7343))))))).copy((V3) (p16.g(o_5248))));
p20.pd((Jo) (p18.g((Jo) (p17.g(eu7343)))), p19.d(o_5248));
return null;
}));
}
    }

    private void inicio1() {
{
this.VID_V_5251 = ((String) (p21.g(this.Z_5233))) + ("in vec3 aC,aR; in float aE; uniform vec3 uPb; uniform float uQ,uRb; out vec3 vW,vL; out float vE; flat out vec3 vI; vec3 gira(vec3 p, vec3 e, float a){ float c=cos(a), s=sin(a); return p*c+cross(e,p)*s+e*dot(e,p)*(1.-c); }\nvoid main(){ float q=max(uQ-aR.x*.10,0.), t=1.-ss(1.2+1.1*aR.y,2.2+1.2*aR.y,q); vec3 L=(position-aC)*uRb; L=gira(L,normalize(aR*2.-1.+.01),q*(1.2+4.*aR.z)*(aR.y>.5?1.:-1.)); vec3 P=aC*(uRb+(18.+46.*aR.y)*(1.-exp(-q*1.9))); P.y+=q*(5.+9.*aR.z)-9.5*q*q; P+=uPb; if(q>0.) P.y=max(P.y,.4); vL=L; vE=aE; vI=vec3(q,aR.x,aR.y); vW=P+L*t*(1.-.14*ss(0.,.2,q)); gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }");
}
{
this.VID_F_5252 = ((String) (p22.g(this.Z_5233))) + ("in vec3 vW,vL; in float vE; flat in vec3 vI; uniform float uF,uRa; out vec4 o; void main(){ vec3 rd=normalize(vW-uCam), n=normalize(cross(dFdx(vW),dFdy(vW))+1e-9); float fz=pow(clamp(1.-abs(dot(rd,n)),0.,1.),2.); vec3 R=reflect(rd,n); float br=ss(.55,.95,sin(dot(R,vec3(7.,11.,5.))+vI.y*6.)), w=fwidth(vE), fio=ss(.022+w,.008,vE), tr=ss(.075+w,.01,vE)*uRa;\n float h=.26+.30*fz+.34*br+.62*max(fio*uRa,tr), a=.07+.26*fz+.24*br*(.4+.6*vI.z)+.80*max(fio*(.25+.75*uRa),tr*.7); a=clamp(a,0.,.95)*uF*ss(2.,9.,length(vW-uCam)); o=vec4(en(h)*a,a*.85); }");
}
    }

    private void inicio2() {
{
this.Vidro_5253 = new Classe(null)
.faz(((Fn) (eu7345, a7345) -> {
final Q7345 q7345 = new Q7345();
q7345.eu_ = eu7345;
q7345.P_5254 = Js.arg(a7345, 0);
q7345.r_5255 = Js.arg(a7345, 1);
q7345.n_5256 = Js.arg(a7345, 2);
this.f_7345_1(q7345);
this.f_7345_2(q7345);
this.f_7345_3(q7345);
return null;
}))
.m("em", ((Fn) (eu7356, a7356) -> {
final Object o_5303 = Js.arg(a7356, 0);
Js.nada(((Mesh) (p26.g(eu7356))).visible = (!(!((Js.b(o_5303))))) && ((p27.d(o_5303)) < 3.5));
if (!((((Mesh) (p28.g(eu7356))).visible))) {
return null;
}
final Jo q_5304 = (Jo) (p29.g(eu7356));
Js.nada(((V3) (p31.g((Jo) (p30.g(q_5304))))).copy((V3) (p32.g(o_5303))));
p35.pd((Jo) (p33.g(q_5304)), p34.d(o_5303));
p38.pd((Jo) (p36.g(q_5304)), p37.d(o_5303));
p41.pd((Jo) (p39.g(q_5304)), p40.d(o_5303));
return null;
}));
}
{
this.Estouro_5305 = new Jo(F3, this.Bola_5242, this.Vidro_5253);
}
    }
}
