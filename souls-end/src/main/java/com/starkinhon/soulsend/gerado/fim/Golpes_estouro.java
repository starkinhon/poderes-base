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
    Jo Z_5289;
    String BOLA_V_5296;
    String BOLA_F_5297;
    Classe Bola_5298;
    String VID_V_5307;
    String VID_F_5308;
    Classe Vidro_5309;
    Jo Estouro_5361;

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

    private static final class Q7404 {
        Object eu_;
        Object P_5310;
        Object r_5311;
        Object n_5312;
        Arr S_5313;
        Arr pos_5314;
        Arr C_5315;
        Arr R_5316;
        Arr e_5317;
        Geo g_5355;
    }

    V3 v_7400(double x_5293, double y_5294, double z_5295) {
return new V3(x_5293, y_5294, z_5295);
    }

    private Object f_7404_1(final Q7404 q7404) {

q7404.S_5313 = new Arr();
q7404.pos_5314 = new Arr();
q7404.C_5315 = new Arr();
q7404.R_5316 = new Arr();
q7404.e_5317 = new Arr();
{
double i_5318 = 0.;
for (; (i_5318 < (Js.n(q7404.n_5312))); i_5318 = i_5318 + 1.) {
final double y_5319 = (-0.12) + ((1.12 * (i_5318 + 0.5)) / (Js.n(q7404.n_5312)));
final double a_5320 = (i_5318 * 2.39996) + ((((Js.n(Js.ch(q7404.r_5311))) - 0.5)) * 0.9);
final V3 s_5321 = this.v_7400(0., 0., 0.);
final double yy_5322 = this.m_palco.cl_6958(y_5319 + ((((Js.n(Js.ch(q7404.r_5311))) - 0.5)) * 0.09), (Object) (-0.2), (Object) (1.));
final double k_5323 = Math.sqrt(1. - (yy_5322 * yy_5322));
q7404.S_5313.push(s_5321.set((Js.cos(a_5320)) * k_5323, yy_5322, (Js.sin(a_5320)) * k_5323));
}
}
return Js.SEGUE;
    }

    private Object f_7404_2(final Q7404 q7404) {

{
final Arr l8675 = q7404.S_5313;
for (int i8675 = 0; i8675 < l8675.n; i8675++) {
final V3 s_5324 = (V3) (l8675.a[i8675]);
final V3 u_5325 = ((this.v_7400(0., 0., 0.)).crossVectors(((Math.abs(s_5324.y)) > 0.9) ? (this.v_7400(1., 0., 0.)) : (this.v_7400(0., 1., 0.)), s_5324)).normalize();
final V3 w_5326 = (this.v_7400(0., 0., 0.)).crossVectors(s_5324, u_5325);
final double E_5327 = 0.22;
final Js.RO<Arr> p_5328 = new Js.RO<Arr>(new Arr(new Arr((Object) (-E_5327), (Object) (-E_5327)), new Arr((Object) (E_5327), (Object) (-E_5327)), new Arr((Object) (E_5327), (Object) (E_5327)), new Arr((Object) (-E_5327), (Object) (E_5327))));
{
final Arr l8676 = q7404.S_5313;
for (int i8676 = 0; i8676 < l8676.n; i8676++) {
final V3 q_5329 = (V3) (l8676.a[i8676]);
if (((Js.eq(q_5329, s_5324)) || ((q_5329.distanceTo(s_5324)) > 0.7))) {
continue;
}
final V3 d_5330 = (q_5329.clone()).sub(s_5324);
final double c0_5331 = d_5330.dot(s_5324);
final double cu_5332 = d_5330.dot(u_5325);
final double cw_5333 = d_5330.dot(w_5326);
final Tudo.Ld_Arr l_5334 = (a_5335) -> {
return (c0_5331 + ((Js.n(a_5335.get(0.))) * cu_5332)) + ((Js.n(a_5335.get(1.))) * cw_5333);
};
final Arr o_5336 = new Arr();
{
double i_5337 = 0.;
for (; (i_5337 < ((double) p_5328.v.n)); i_5337 = i_5337 + 1.) {
final Arr a_5338 = (Arr) (p_5328.v.get(i_5337));
final Arr b_5339 = (Arr) (p_5328.v.get((i_5337 + 1.) % ((double) p_5328.v.n)));
final double la_5340 = l_5334.c(a_5338);
final double lb_5341 = l_5334.c(b_5339);
if ((la_5340 <= 0.)) {
o_5336.push(a_5338);
}
if ((((la_5340 < 0.) && (lb_5341 > 0.)) || ((la_5340 > 0.) && (lb_5341 < 0.)))) {
final double k_5342 = la_5340 / (la_5340 - lb_5341);
o_5336.push(new Arr((Object) ((Js.n(a_5338.get(0.))) + ((((Js.n(b_5339.get(0.))) - (Js.n(a_5338.get(0.))))) * k_5342)), (Object) ((Js.n(a_5338.get(1.))) + ((((Js.n(b_5339.get(1.))) - (Js.n(a_5338.get(1.))))) * k_5342))));
}
}
}
p_5328.v = o_5336;
if (!((Js.b((double) p_5328.v.n)))) {
break;
}
}
}
if ((((double) p_5328.v.n) < 3.)) {
continue;
}
final Tudo.LV3_Arr pt_5343 = (a_5344) -> {
return ((s_5324.clone()).addScaledVector(u_5325, Js.n(a_5344.get(0.)))).addScaledVector(w_5326, Js.n(a_5344.get(1.)));
};
final V3 cx_5345 = pt_5343.c((new Arr((Object) (0.), (Object) (1.))).map(((Fn) (eu7409, a7409) -> {
final Object i_5346 = Js.arg(a7409, 0);
return (Object) ((Js.n(p_5328.v.reduce(((Fn) (eu7410, a7410) -> {
final Object t_5347 = Js.arg(a7410, 0);
final Object a_5348 = Js.arg(a7410, 1);
return Js.soma(t_5347, (Object) (Js.n(Js.get(a_5348, i_5346))));
}), (Object) (0.)))) / ((double) p_5328.v.n));
})));
final Arr rs_5349 = new Arr((Object) (Js.n(Js.ch(q7404.r_5311))), (Object) (Js.n(Js.ch(q7404.r_5311))), (Object) (Js.n(Js.ch(q7404.r_5311))));
final Tudo.LN_V3_d poe_5350 = (q_5351, k_5352) -> {
q7404.pos_5314.push((Object) (q_5351.x), (Object) (q_5351.y), (Object) (q_5351.z));
q7404.C_5315.push((Object) (cx_5345.x), (Object) (cx_5345.y), (Object) (cx_5345.z));
q7404.R_5316.push(Js.junta(Js.esp(rs_5349)));
q7404.e_5317.push((Object) (k_5352));
return null;
};
p_5328.v.forEach(((Fn) (eu7412, a7412) -> {
final Object a_5353 = Js.arg(a7412, 0);
final Object i_5354 = Js.arg(a7412, 1);
poe_5350.c(cx_5345, 1.);
poe_5350.c(pt_5343.c((Arr) (a_5353)), 0.);
poe_5350.c(pt_5343.c((Arr) (p_5328.v.get((Js.n((Js.soma(i_5354, (Object) (1.))))) % ((double) p_5328.v.n)))), 0.);
return null;
}));
}
}
return Js.SEGUE;
    }

    private Object f_7404_3(final Q7404 q7404) {

q7404.g_5355 = new Geo();
{
final Arr l8677 = new Arr(new Arr("position", q7404.pos_5314, (Object) (3.)), new Arr("aC", q7404.C_5315, (Object) (3.)), new Arr("aR", q7404.R_5316, (Object) (3.)), new Arr("aE", q7404.e_5317, (Object) (1.)));
for (int i8677 = 0; i8677 < l8677.n; i8677++) {
final Object d8678 = l8677.a[i8677];
final String k_5356 = (String) (Js.get(d8678, 0.));
final Arr A_5357 = (Arr) (Js.get(d8678, 1.));
final double m_5358 = Js.n(Js.get(d8678, 2.));
q7404.g_5355.setAttribute(k_5356, At.f32(A_5357, m_5358));
}
}
Js.nada((Jo) (p23.p(q7404.eu_, new Jo(F2, new Jo(F1, this.v_7400(0., 0., 0.)), new Jo(F1, (Object) (0.)), new Jo(F1, (Object) (1.)), new Jo(F1, (Object) (0.8)), new Jo(F1, (Object) (0.))))));
Js.nada((Mesh) (p25.p(q7404.eu_, this.m_palco.bota_6973(q7404.g_5355, this.m_fx.mat_6950(new Jo().com("vertexShader", this.VID_V_5307).com("fragmentShader", this.VID_F_5308).com("uniforms", (Jo) (p24.g(q7404.eu_))).com("side", (Object) (Tc.DoubleSide)).copiaDe(this.m_palco.ALFA_965)), (Object) (8.), (Object) null))));
return Js.SEGUE;
    }

    private void inicio0() {
{
this.Z_5289 = this.m_golpes_glsl.G_1193;
}
{
this.BOLA_V_5296 = ((String) (p3.g(this.Z_5289))) + ("uniform vec3 uPb; uniform float uKb,uRb; out vec3 vD,vW; void main(){ vec3 d=normalize(position); float n=gn(d*1.9+vec3(0.,-uKb*.8,0.)), m=gn(d*4.6+vec3(0.,-uKb*1.5,3.)); float r=uRb*(1.+.20*n+.08*m); vD=d; vW=uPb+d*r*vec3(1.,1.+.10*ss(.4,2.,uKb),1.); gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }");
}
{
this.BOLA_F_5297 = ((String) (p4.g(this.Z_5289))) + ("in vec3 vD,vW; uniform float uKb; out vec4 o; void main(){ vec3 n=normalize(cross(dFdx(vW),dFdy(vW))+1e-9), rd=normalize(vW-uCam); float q=abs(dot(normalize(mix(n*sign(dot(n,vD)+1e-5),vD,.5)),rd)); vec3 p=(floor(vD*96.)+.5)/96.;\n float a1=gn(p*2.3+vec3(0.,-uKb*.7,0.)), a2=gn(p*5.4+vec3(a1*.9,-uKb*1.1,4.)), a3=gn(p*9.+vec3(2.,-uKb*1.6,a1)); float v1=pow(max(1.-abs(a2)*3.6,0.),3.), v2=pow(max(1.-abs(a3)*3.2,0.),3.);\n float k=uKb/2.1, frio=ss(.02,.55,k), placa=ss(-.02,.16,a1*.8+a2*.55-.30+.72*frio), veio=max(v1,.6*v2);\n float h=mix(.96,.33,ss(0.,.10,k))+.18*a1+.16*a2+.10*a3+.34*v1+.06*q; vec3 c=en(h); c=mix(c,TINTA*1.5+en(.22)*(.25+.75*pow(1.-q,2.))*.55,placa); c+=en(.86)*veio*placa*(1.-.55*ss(.5,1.,k));\n float fura=a1*.55+a2*.5+a3*.18+.78-1.75*ss(.16,1.,k)+.12*vD.y; if(fura<0.) discard; c+=en(.95)*ss(.10,0.,fura)*ss(.16,.22,k)*(1.-.5*k);\n float a=mix(.93,.80,frio)*ss(1.,6.,length(vW-uCam))*ss(1.,.9,k); o=vec4(c*a,a); }");
}
{
this.Bola_5298 = new Classe(null)
.faz(((Fn) (eu7399, a7399) -> {
final Object P_5299 = Js.arg(a7399, 0);
final Geo g_5300 = Geo.esfera(1., 128., 80.);
Js.nada((Jo) (p5.p(eu7399, new Jo(F0, new Jo(F1, this.v_7400(0., 0., 0.)), new Jo(F1, (Object) (0.)), new Jo(F1, (Object) (1.))))));
Js.nada((Arr) (p7.p(eu7399, (new Arr(new Arr((Object) (Tc.BackSide), (Object) (2.)), new Arr((Object) (Tc.FrontSide), (Object) (3.)))).map(((Fn) (eu7401, a7401) -> {
final Object a7401_0 = Js.arg(a7401, 0);
final double side_5301 = Js.n(Js.get(a7401_0, 0.));
final double o_5302 = Js.n(Js.get(a7401_0, 1.));
return this.m_palco.bota_6973(g_5300, this.m_fx.mat_6950(new Jo().com("vertexShader", this.BOLA_V_5296).com("fragmentShader", this.BOLA_F_5297).com("uniforms", (Jo) (p6.g(eu7399))).copiaDe(this.m_palco.ALFA_965).com("side", (Object) (side_5301)).com("depthWrite", (Object) (true))), (Object) (o_5302), (Object) null);
})))));
return null;
}))
.m("em", ((Fn) (eu7402, a7402) -> {
final Object k_5303 = Js.arg(a7402, 0);
final Object o_5304 = Js.arg(a7402, 1);
final boolean on_5305 = ((Js.n(k_5303)) > 0.) && ((Js.n(k_5303)) < 2.1);
Js.nada(((Arr) (p8.g(eu7402))).forEach(((Fn) (eu7403, a7403) -> {
final Object m_5306 = Js.arg(a7403, 0);
return (Object) (Js.b(p9.p(m_5306, (Object) (on_5305))));
})));
if (!(on_5305)) {
return null;
}
p12.p((Jo) (p11.g((Jo) (p10.g(eu7402)))), k_5303);
Js.nada(((V3) (p15.g((Jo) (p14.g((Jo) (p13.g(eu7402))))))).copy((V3) (p16.g(o_5304))));
p20.pd((Jo) (p18.g((Jo) (p17.g(eu7402)))), p19.d(o_5304));
return null;
}));
}
    }

    private void inicio1() {
{
this.VID_V_5307 = ((String) (p21.g(this.Z_5289))) + ("in vec3 aC,aR; in float aE; uniform vec3 uPb; uniform float uQ,uRb; out vec3 vW,vL; out float vE; flat out vec3 vI; vec3 gira(vec3 p, vec3 e, float a){ float c=cos(a), s=sin(a); return p*c+cross(e,p)*s+e*dot(e,p)*(1.-c); }\nvoid main(){ float q=max(uQ-aR.x*.10,0.), t=1.-ss(1.2+1.1*aR.y,2.2+1.2*aR.y,q); vec3 L=(position-aC)*uRb; L=gira(L,normalize(aR*2.-1.+.01),q*(1.2+4.*aR.z)*(aR.y>.5?1.:-1.)); vec3 P=aC*(uRb+(18.+46.*aR.y)*(1.-exp(-q*1.9))); P.y+=q*(5.+9.*aR.z)-9.5*q*q; P+=uPb; if(q>0.) P.y=max(P.y,.4); vL=L; vE=aE; vI=vec3(q,aR.x,aR.y); vW=P+L*t*(1.-.14*ss(0.,.2,q)); gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }");
}
{
this.VID_F_5308 = ((String) (p22.g(this.Z_5289))) + ("in vec3 vW,vL; in float vE; flat in vec3 vI; uniform float uF,uRa; out vec4 o; void main(){ vec3 rd=normalize(vW-uCam), n=normalize(cross(dFdx(vW),dFdy(vW))+1e-9); float fz=pow(clamp(1.-abs(dot(rd,n)),0.,1.),2.); vec3 R=reflect(rd,n); float br=ss(.55,.95,sin(dot(R,vec3(7.,11.,5.))+vI.y*6.)), w=fwidth(vE), fio=ss(.022+w,.008,vE), tr=ss(.075+w,.01,vE)*uRa;\n float h=.26+.30*fz+.34*br+.62*max(fio*uRa,tr), a=.07+.26*fz+.24*br*(.4+.6*vI.z)+.80*max(fio*(.25+.75*uRa),tr*.7); a=clamp(a,0.,.95)*uF*ss(2.,9.,length(vW-uCam)); o=vec4(en(h)*a,a*.85); }");
}
    }

    private void inicio2() {
{
this.Vidro_5309 = new Classe(null)
.faz(((Fn) (eu7404, a7404) -> {
final Q7404 q7404 = new Q7404();
q7404.eu_ = eu7404;
q7404.P_5310 = Js.arg(a7404, 0);
q7404.r_5311 = Js.arg(a7404, 1);
q7404.n_5312 = Js.arg(a7404, 2);
this.f_7404_1(q7404);
this.f_7404_2(q7404);
this.f_7404_3(q7404);
return null;
}))
.m("em", ((Fn) (eu7415, a7415) -> {
final Object o_5359 = Js.arg(a7415, 0);
Js.nada(((Mesh) (p26.g(eu7415))).visible = (!(!((Js.b(o_5359))))) && ((p27.d(o_5359)) < 3.5));
if (!((((Mesh) (p28.g(eu7415))).visible))) {
return null;
}
final Jo q_5360 = (Jo) (p29.g(eu7415));
Js.nada(((V3) (p31.g((Jo) (p30.g(q_5360))))).copy((V3) (p32.g(o_5359))));
p35.pd((Jo) (p33.g(q_5360)), p34.d(o_5359));
p38.pd((Jo) (p36.g(q_5360)), p37.d(o_5359));
p41.pd((Jo) (p39.g(q_5360)), p40.d(o_5359));
return null;
}));
}
{
this.Estouro_5361 = new Jo(F3, this.Bola_5298, this.Vidro_5309);
}
    }
}
