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
    Jo Z_5321;
    String BOLA_V_5328;
    String BOLA_F_5329;
    Classe Bola_5330;
    String VID_V_5339;
    String VID_F_5340;
    Classe Vidro_5341;
    Jo Estouro_5393;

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

    private static final class Q7530 {
        Object eu_;
        Object P_5342;
        Object r_5343;
        Object n_5344;
        Arr S_5345;
        Arr pos_5346;
        Arr C_5347;
        Arr R_5348;
        Arr e_5349;
        Geo g_5387;
    }

    V3 v_7526(double x_5325, double y_5326, double z_5327) {
return new V3(x_5325, y_5326, z_5327);
    }

    private Object f_7530_1(final Q7530 q7530) {

q7530.S_5345 = new Arr();
q7530.pos_5346 = new Arr();
q7530.C_5347 = new Arr();
q7530.R_5348 = new Arr();
q7530.e_5349 = new Arr();
{
double i_5350 = 0.;
for (; (i_5350 < (Js.n(q7530.n_5344))); i_5350 = i_5350 + 1.) {
final double y_5351 = (-0.12) + ((1.12 * (i_5350 + 0.5)) / (Js.n(q7530.n_5344)));
final double a_5352 = (i_5350 * 2.39996) + ((((Js.n(Js.ch(q7530.r_5343))) - 0.5)) * 0.9);
final V3 s_5353 = this.v_7526(0., 0., 0.);
final double yy_5354 = this.m_palco.cl_7073(y_5351 + ((((Js.n(Js.ch(q7530.r_5343))) - 0.5)) * 0.09), (Object) (-0.2), (Object) (1.));
final double k_5355 = Math.sqrt(1. - (yy_5354 * yy_5354));
q7530.S_5345.push(s_5353.set((Js.cos(a_5352)) * k_5355, yy_5354, (Js.sin(a_5352)) * k_5355));
}
}
return Js.SEGUE;
    }

    private Object f_7530_2(final Q7530 q7530) {

{
final Arr l8833 = q7530.S_5345;
for (int i8833 = 0; i8833 < l8833.n; i8833++) {
final V3 s_5356 = (V3) (l8833.a[i8833]);
final V3 u_5357 = ((this.v_7526(0., 0., 0.)).crossVectors(((Math.abs(s_5356.y)) > 0.9) ? (this.v_7526(1., 0., 0.)) : (this.v_7526(0., 1., 0.)), s_5356)).normalize();
final V3 w_5358 = (this.v_7526(0., 0., 0.)).crossVectors(s_5356, u_5357);
final double E_5359 = 0.22;
final Js.RO<Arr> p_5360 = new Js.RO<Arr>(new Arr(new Arr((Object) (-E_5359), (Object) (-E_5359)), new Arr((Object) (E_5359), (Object) (-E_5359)), new Arr((Object) (E_5359), (Object) (E_5359)), new Arr((Object) (-E_5359), (Object) (E_5359))));
{
final Arr l8834 = q7530.S_5345;
for (int i8834 = 0; i8834 < l8834.n; i8834++) {
final V3 q_5361 = (V3) (l8834.a[i8834]);
if (((Js.eq(q_5361, s_5356)) || ((q_5361.distanceTo(s_5356)) > 0.7))) {
continue;
}
final V3 d_5362 = (q_5361.clone()).sub(s_5356);
final double c0_5363 = d_5362.dot(s_5356);
final double cu_5364 = d_5362.dot(u_5357);
final double cw_5365 = d_5362.dot(w_5358);
final Tudo.Ld_Arr l_5366 = (a_5367) -> {
return (c0_5363 + ((Js.n(a_5367.get(0.))) * cu_5364)) + ((Js.n(a_5367.get(1.))) * cw_5365);
};
final Arr o_5368 = new Arr();
{
double i_5369 = 0.;
for (; (i_5369 < ((double) p_5360.v.n)); i_5369 = i_5369 + 1.) {
final Arr a_5370 = (Arr) (p_5360.v.get(i_5369));
final Arr b_5371 = (Arr) (p_5360.v.get((i_5369 + 1.) % ((double) p_5360.v.n)));
final double la_5372 = l_5366.c(a_5370);
final double lb_5373 = l_5366.c(b_5371);
if ((la_5372 <= 0.)) {
o_5368.push(a_5370);
}
if ((((la_5372 < 0.) && (lb_5373 > 0.)) || ((la_5372 > 0.) && (lb_5373 < 0.)))) {
final double k_5374 = la_5372 / (la_5372 - lb_5373);
o_5368.push(new Arr((Object) ((Js.n(a_5370.get(0.))) + ((((Js.n(b_5371.get(0.))) - (Js.n(a_5370.get(0.))))) * k_5374)), (Object) ((Js.n(a_5370.get(1.))) + ((((Js.n(b_5371.get(1.))) - (Js.n(a_5370.get(1.))))) * k_5374))));
}
}
}
p_5360.v = o_5368;
if (!((Js.b((double) p_5360.v.n)))) {
break;
}
}
}
if ((((double) p_5360.v.n) < 3.)) {
continue;
}
final Tudo.LV3_Arr pt_5375 = (a_5376) -> {
return ((s_5356.clone()).addScaledVector(u_5357, Js.n(a_5376.get(0.)))).addScaledVector(w_5358, Js.n(a_5376.get(1.)));
};
final V3 cx_5377 = pt_5375.c((new Arr((Object) (0.), (Object) (1.))).map(((Fn) (eu7535, a7535) -> {
final Object i_5378 = Js.arg(a7535, 0);
return (Object) ((Js.n(p_5360.v.reduce(((Fn) (eu7536, a7536) -> {
final Object t_5379 = Js.arg(a7536, 0);
final Object a_5380 = Js.arg(a7536, 1);
return Js.soma(t_5379, (Object) (Js.n(Js.get(a_5380, i_5378))));
}), (Object) (0.)))) / ((double) p_5360.v.n));
})));
final Arr rs_5381 = new Arr((Object) (Js.n(Js.ch(q7530.r_5343))), (Object) (Js.n(Js.ch(q7530.r_5343))), (Object) (Js.n(Js.ch(q7530.r_5343))));
final Tudo.LN_V3_d poe_5382 = (q_5383, k_5384) -> {
q7530.pos_5346.push((Object) (q_5383.x), (Object) (q_5383.y), (Object) (q_5383.z));
q7530.C_5347.push((Object) (cx_5377.x), (Object) (cx_5377.y), (Object) (cx_5377.z));
q7530.R_5348.push(Js.junta(Js.esp(rs_5381)));
q7530.e_5349.push((Object) (k_5384));
return null;
};
p_5360.v.forEach(((Fn) (eu7538, a7538) -> {
final Object a_5385 = Js.arg(a7538, 0);
final Object i_5386 = Js.arg(a7538, 1);
poe_5382.c(cx_5377, 1.);
poe_5382.c(pt_5375.c((Arr) (a_5385)), 0.);
poe_5382.c(pt_5375.c((Arr) (p_5360.v.get((Js.n((Js.soma(i_5386, (Object) (1.))))) % ((double) p_5360.v.n)))), 0.);
return null;
}));
}
}
return Js.SEGUE;
    }

    private Object f_7530_3(final Q7530 q7530) {

q7530.g_5387 = new Geo();
{
final Arr l8835 = new Arr(new Arr("position", q7530.pos_5346, (Object) (3.)), new Arr("aC", q7530.C_5347, (Object) (3.)), new Arr("aR", q7530.R_5348, (Object) (3.)), new Arr("aE", q7530.e_5349, (Object) (1.)));
for (int i8835 = 0; i8835 < l8835.n; i8835++) {
final Object d8836 = l8835.a[i8835];
final String k_5388 = (String) (Js.get(d8836, 0.));
final Arr A_5389 = (Arr) (Js.get(d8836, 1.));
final double m_5390 = Js.n(Js.get(d8836, 2.));
q7530.g_5387.setAttribute(k_5388, At.f32(A_5389, m_5390));
}
}
Js.nada((Jo) (p23.p(q7530.eu_, new Jo(F2, new Jo(F1, this.v_7526(0., 0., 0.)), new Jo(F1, (Object) (0.)), new Jo(F1, (Object) (1.)), new Jo(F1, (Object) (0.8)), new Jo(F1, (Object) (0.))))));
Js.nada((Mesh) (p25.p(q7530.eu_, this.m_palco.bota_7088(q7530.g_5387, this.m_fx.mat_7065(new Jo().com("vertexShader", this.VID_V_5339).com("fragmentShader", this.VID_F_5340).com("uniforms", (Jo) (p24.g(q7530.eu_))).com("side", (Object) (Tc.DoubleSide)).copiaDe(this.m_palco.ALFA_966)), (Object) (8.), (Object) null))));
return Js.SEGUE;
    }

    private void inicio0() {
{
this.Z_5321 = this.m_golpes_glsl.G_1194;
}
{
this.BOLA_V_5328 = ((String) (p3.g(this.Z_5321))) + ("uniform vec3 uPb; uniform float uKb,uRb; out vec3 vD,vW; void main(){ vec3 d=normalize(position); float n=gn(d*1.9+vec3(0.,-uKb*.8,0.)), m=gn(d*4.6+vec3(0.,-uKb*1.5,3.)); float r=uRb*(1.+.20*n+.08*m); vD=d; vW=uPb+d*r*vec3(1.,1.+.10*ss(.4,2.,uKb),1.); gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }");
}
{
this.BOLA_F_5329 = ((String) (p4.g(this.Z_5321))) + ("in vec3 vD,vW; uniform float uKb; out vec4 o; void main(){ vec3 n=normalize(cross(dFdx(vW),dFdy(vW))+1e-9), rd=normalize(vW-uCam); float q=abs(dot(normalize(mix(n*sign(dot(n,vD)+1e-5),vD,.5)),rd)); vec3 p=(floor(vD*96.)+.5)/96.;\n float a1=gn(p*2.3+vec3(0.,-uKb*.7,0.)), a2=gn(p*5.4+vec3(a1*.9,-uKb*1.1,4.)), a3=gn(p*9.+vec3(2.,-uKb*1.6,a1)); float v1=pow(max(1.-abs(a2)*3.6,0.),3.), v2=pow(max(1.-abs(a3)*3.2,0.),3.);\n float k=uKb/2.1, frio=ss(.02,.55,k), placa=ss(-.02,.16,a1*.8+a2*.55-.30+.72*frio), veio=max(v1,.6*v2);\n float h=mix(.96,.33,ss(0.,.10,k))+.18*a1+.16*a2+.10*a3+.34*v1+.06*q; vec3 c=en(h); c=mix(c,TINTA*1.5+en(.22)*(.25+.75*pow(1.-q,2.))*.55,placa); c+=en(.86)*veio*placa*(1.-.55*ss(.5,1.,k));\n float fura=a1*.55+a2*.5+a3*.18+.78-1.75*ss(.16,1.,k)+.12*vD.y; if(fura<0.) discard; c+=en(.95)*ss(.10,0.,fura)*ss(.16,.22,k)*(1.-.5*k);\n float a=mix(.93,.80,frio)*ss(1.,6.,length(vW-uCam))*ss(1.,.9,k); o=vec4(c*a,a); }");
}
{
this.Bola_5330 = new Classe(null)
.faz(((Fn) (eu7525, a7525) -> {
final Object P_5331 = Js.arg(a7525, 0);
final Geo g_5332 = Geo.esfera(1., 128., 80.);
Js.nada((Jo) (p5.p(eu7525, new Jo(F0, new Jo(F1, this.v_7526(0., 0., 0.)), new Jo(F1, (Object) (0.)), new Jo(F1, (Object) (1.))))));
Js.nada((Arr) (p7.p(eu7525, (new Arr(new Arr((Object) (Tc.BackSide), (Object) (2.)), new Arr((Object) (Tc.FrontSide), (Object) (3.)))).map(((Fn) (eu7527, a7527) -> {
final Object a7527_0 = Js.arg(a7527, 0);
final double side_5333 = Js.n(Js.get(a7527_0, 0.));
final double o_5334 = Js.n(Js.get(a7527_0, 1.));
return this.m_palco.bota_7088(g_5332, this.m_fx.mat_7065(new Jo().com("vertexShader", this.BOLA_V_5328).com("fragmentShader", this.BOLA_F_5329).com("uniforms", (Jo) (p6.g(eu7525))).copiaDe(this.m_palco.ALFA_966).com("side", (Object) (side_5333)).com("depthWrite", (Object) (true))), (Object) (o_5334), (Object) null);
})))));
return null;
}))
.m("em", ((Fn) (eu7528, a7528) -> {
final Object k_5335 = Js.arg(a7528, 0);
final Object o_5336 = Js.arg(a7528, 1);
final boolean on_5337 = ((Js.n(k_5335)) > 0.) && ((Js.n(k_5335)) < 2.1);
Js.nada(((Arr) (p8.g(eu7528))).forEach(((Fn) (eu7529, a7529) -> {
final Object m_5338 = Js.arg(a7529, 0);
return (Object) (Js.b(p9.p(m_5338, (Object) (on_5337))));
})));
if (!(on_5337)) {
return null;
}
p12.p((Jo) (p11.g((Jo) (p10.g(eu7528)))), k_5335);
Js.nada(((V3) (p15.g((Jo) (p14.g((Jo) (p13.g(eu7528))))))).copy((V3) (p16.g(o_5336))));
p20.pd((Jo) (p18.g((Jo) (p17.g(eu7528)))), p19.d(o_5336));
return null;
}));
}
    }

    private void inicio1() {
{
this.VID_V_5339 = ((String) (p21.g(this.Z_5321))) + ("in vec3 aC,aR; in float aE; uniform vec3 uPb; uniform float uQ,uRb; out vec3 vW,vL; out float vE; flat out vec3 vI; vec3 gira(vec3 p, vec3 e, float a){ float c=cos(a), s=sin(a); return p*c+cross(e,p)*s+e*dot(e,p)*(1.-c); }\nvoid main(){ float q=max(uQ-aR.x*.10,0.), t=1.-ss(1.2+1.1*aR.y,2.2+1.2*aR.y,q); vec3 L=(position-aC)*uRb; L=gira(L,normalize(aR*2.-1.+.01),q*(1.2+4.*aR.z)*(aR.y>.5?1.:-1.)); vec3 P=aC*(uRb+(18.+46.*aR.y)*(1.-exp(-q*1.9))); P.y+=q*(5.+9.*aR.z)-9.5*q*q; P+=uPb; if(q>0.) P.y=max(P.y,.4); vL=L; vE=aE; vI=vec3(q,aR.x,aR.y); vW=P+L*t*(1.-.14*ss(0.,.2,q)); gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }");
}
{
this.VID_F_5340 = ((String) (p22.g(this.Z_5321))) + ("in vec3 vW,vL; in float vE; flat in vec3 vI; uniform float uF,uRa; out vec4 o; void main(){ vec3 rd=normalize(vW-uCam), n=normalize(cross(dFdx(vW),dFdy(vW))+1e-9); float fz=pow(clamp(1.-abs(dot(rd,n)),0.,1.),2.); vec3 R=reflect(rd,n); float br=ss(.55,.95,sin(dot(R,vec3(7.,11.,5.))+vI.y*6.)), w=fwidth(vE), fio=ss(.022+w,.008,vE), tr=ss(.075+w,.01,vE)*uRa;\n float h=.26+.30*fz+.34*br+.62*max(fio*uRa,tr), a=.07+.26*fz+.24*br*(.4+.6*vI.z)+.80*max(fio*(.25+.75*uRa),tr*.7); a=clamp(a,0.,.95)*uF*ss(2.,9.,length(vW-uCam)); o=vec4(en(h)*a,a*.85); }");
}
    }

    private void inicio2() {
{
this.Vidro_5341 = new Classe(null)
.faz(((Fn) (eu7530, a7530) -> {
final Q7530 q7530 = new Q7530();
q7530.eu_ = eu7530;
q7530.P_5342 = Js.arg(a7530, 0);
q7530.r_5343 = Js.arg(a7530, 1);
q7530.n_5344 = Js.arg(a7530, 2);
this.f_7530_1(q7530);
this.f_7530_2(q7530);
this.f_7530_3(q7530);
return null;
}))
.m("em", ((Fn) (eu7541, a7541) -> {
final Object o_5391 = Js.arg(a7541, 0);
Js.nada(((Mesh) (p26.g(eu7541))).visible = (!(!((Js.b(o_5391))))) && ((p27.d(o_5391)) < 3.5));
if (!((((Mesh) (p28.g(eu7541))).visible))) {
return null;
}
final Jo q_5392 = (Jo) (p29.g(eu7541));
Js.nada(((V3) (p31.g((Jo) (p30.g(q_5392))))).copy((V3) (p32.g(o_5391))));
p35.pd((Jo) (p33.g(q_5392)), p34.d(o_5391));
p38.pd((Jo) (p36.g(q_5392)), p37.d(o_5391));
p41.pd((Jo) (p39.g(q_5392)), p40.d(o_5391));
return null;
}));
}
{
this.Estouro_5393 = new Jo(F3, this.Bola_5330, this.Vidro_5341);
}
    }
}
