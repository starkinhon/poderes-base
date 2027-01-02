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
    Jo Z_5318;
    String BOLA_V_5325;
    String BOLA_F_5326;
    Classe Bola_5327;
    String VID_V_5336;
    String VID_F_5337;
    Classe Vidro_5338;
    Jo Estouro_5390;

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

    private static final class Q7444 {
        Object eu_;
        Object P_5339;
        Object r_5340;
        Object n_5341;
        Arr S_5342;
        Arr pos_5343;
        Arr C_5344;
        Arr R_5345;
        Arr e_5346;
        Geo g_5384;
    }

    V3 v_7440(double x_5322, double y_5323, double z_5324) {
return new V3(x_5322, y_5323, z_5324);
    }

    private Object f_7444_1(final Q7444 q7444) {

q7444.S_5342 = new Arr();
q7444.pos_5343 = new Arr();
q7444.C_5344 = new Arr();
q7444.R_5345 = new Arr();
q7444.e_5346 = new Arr();
{
double i_5347 = 0.;
for (; (i_5347 < (Js.n(q7444.n_5341))); i_5347 = i_5347 + 1.) {
final double y_5348 = (-0.12) + ((1.12 * (i_5347 + 0.5)) / (Js.n(q7444.n_5341)));
final double a_5349 = (i_5347 * 2.39996) + ((((Js.n(Js.ch(q7444.r_5340))) - 0.5)) * 0.9);
final V3 s_5350 = this.v_7440(0., 0., 0.);
final double yy_5351 = this.m_palco.cl_6987(y_5348 + ((((Js.n(Js.ch(q7444.r_5340))) - 0.5)) * 0.09), (Object) (-0.2), (Object) (1.));
final double k_5352 = Math.sqrt(1. - (yy_5351 * yy_5351));
q7444.S_5342.push(s_5350.set((Js.cos(a_5349)) * k_5352, yy_5351, (Js.sin(a_5349)) * k_5352));
}
}
return Js.SEGUE;
    }

    private Object f_7444_2(final Q7444 q7444) {

{
final Arr l8715 = q7444.S_5342;
for (int i8715 = 0; i8715 < l8715.n; i8715++) {
final V3 s_5353 = (V3) (l8715.a[i8715]);
final V3 u_5354 = ((this.v_7440(0., 0., 0.)).crossVectors(((Math.abs(s_5353.y)) > 0.9) ? (this.v_7440(1., 0., 0.)) : (this.v_7440(0., 1., 0.)), s_5353)).normalize();
final V3 w_5355 = (this.v_7440(0., 0., 0.)).crossVectors(s_5353, u_5354);
final double E_5356 = 0.22;
final Js.RO<Arr> p_5357 = new Js.RO<Arr>(new Arr(new Arr((Object) (-E_5356), (Object) (-E_5356)), new Arr((Object) (E_5356), (Object) (-E_5356)), new Arr((Object) (E_5356), (Object) (E_5356)), new Arr((Object) (-E_5356), (Object) (E_5356))));
{
final Arr l8716 = q7444.S_5342;
for (int i8716 = 0; i8716 < l8716.n; i8716++) {
final V3 q_5358 = (V3) (l8716.a[i8716]);
if (((Js.eq(q_5358, s_5353)) || ((q_5358.distanceTo(s_5353)) > 0.7))) {
continue;
}
final V3 d_5359 = (q_5358.clone()).sub(s_5353);
final double c0_5360 = d_5359.dot(s_5353);
final double cu_5361 = d_5359.dot(u_5354);
final double cw_5362 = d_5359.dot(w_5355);
final Tudo.Ld_Arr l_5363 = (a_5364) -> {
return (c0_5360 + ((Js.n(a_5364.get(0.))) * cu_5361)) + ((Js.n(a_5364.get(1.))) * cw_5362);
};
final Arr o_5365 = new Arr();
{
double i_5366 = 0.;
for (; (i_5366 < ((double) p_5357.v.n)); i_5366 = i_5366 + 1.) {
final Arr a_5367 = (Arr) (p_5357.v.get(i_5366));
final Arr b_5368 = (Arr) (p_5357.v.get((i_5366 + 1.) % ((double) p_5357.v.n)));
final double la_5369 = l_5363.c(a_5367);
final double lb_5370 = l_5363.c(b_5368);
if ((la_5369 <= 0.)) {
o_5365.push(a_5367);
}
if ((((la_5369 < 0.) && (lb_5370 > 0.)) || ((la_5369 > 0.) && (lb_5370 < 0.)))) {
final double k_5371 = la_5369 / (la_5369 - lb_5370);
o_5365.push(new Arr((Object) ((Js.n(a_5367.get(0.))) + ((((Js.n(b_5368.get(0.))) - (Js.n(a_5367.get(0.))))) * k_5371)), (Object) ((Js.n(a_5367.get(1.))) + ((((Js.n(b_5368.get(1.))) - (Js.n(a_5367.get(1.))))) * k_5371))));
}
}
}
p_5357.v = o_5365;
if (!((Js.b((double) p_5357.v.n)))) {
break;
}
}
}
if ((((double) p_5357.v.n) < 3.)) {
continue;
}
final Tudo.LV3_Arr pt_5372 = (a_5373) -> {
return ((s_5353.clone()).addScaledVector(u_5354, Js.n(a_5373.get(0.)))).addScaledVector(w_5355, Js.n(a_5373.get(1.)));
};
final V3 cx_5374 = pt_5372.c((new Arr((Object) (0.), (Object) (1.))).map(((Fn) (eu7449, a7449) -> {
final Object i_5375 = Js.arg(a7449, 0);
return (Object) ((Js.n(p_5357.v.reduce(((Fn) (eu7450, a7450) -> {
final Object t_5376 = Js.arg(a7450, 0);
final Object a_5377 = Js.arg(a7450, 1);
return Js.soma(t_5376, (Object) (Js.n(Js.get(a_5377, i_5375))));
}), (Object) (0.)))) / ((double) p_5357.v.n));
})));
final Arr rs_5378 = new Arr((Object) (Js.n(Js.ch(q7444.r_5340))), (Object) (Js.n(Js.ch(q7444.r_5340))), (Object) (Js.n(Js.ch(q7444.r_5340))));
final Tudo.LN_V3_d poe_5379 = (q_5380, k_5381) -> {
q7444.pos_5343.push((Object) (q_5380.x), (Object) (q_5380.y), (Object) (q_5380.z));
q7444.C_5344.push((Object) (cx_5374.x), (Object) (cx_5374.y), (Object) (cx_5374.z));
q7444.R_5345.push(Js.junta(Js.esp(rs_5378)));
q7444.e_5346.push((Object) (k_5381));
return null;
};
p_5357.v.forEach(((Fn) (eu7452, a7452) -> {
final Object a_5382 = Js.arg(a7452, 0);
final Object i_5383 = Js.arg(a7452, 1);
poe_5379.c(cx_5374, 1.);
poe_5379.c(pt_5372.c((Arr) (a_5382)), 0.);
poe_5379.c(pt_5372.c((Arr) (p_5357.v.get((Js.n((Js.soma(i_5383, (Object) (1.))))) % ((double) p_5357.v.n)))), 0.);
return null;
}));
}
}
return Js.SEGUE;
    }

    private Object f_7444_3(final Q7444 q7444) {

q7444.g_5384 = new Geo();
{
final Arr l8717 = new Arr(new Arr("position", q7444.pos_5343, (Object) (3.)), new Arr("aC", q7444.C_5344, (Object) (3.)), new Arr("aR", q7444.R_5345, (Object) (3.)), new Arr("aE", q7444.e_5346, (Object) (1.)));
for (int i8717 = 0; i8717 < l8717.n; i8717++) {
final Object d8718 = l8717.a[i8717];
final String k_5385 = (String) (Js.get(d8718, 0.));
final Arr A_5386 = (Arr) (Js.get(d8718, 1.));
final double m_5387 = Js.n(Js.get(d8718, 2.));
q7444.g_5384.setAttribute(k_5385, At.f32(A_5386, m_5387));
}
}
Js.nada((Jo) (p23.p(q7444.eu_, new Jo(F2, new Jo(F1, this.v_7440(0., 0., 0.)), new Jo(F1, (Object) (0.)), new Jo(F1, (Object) (1.)), new Jo(F1, (Object) (0.8)), new Jo(F1, (Object) (0.))))));
Js.nada((Mesh) (p25.p(q7444.eu_, this.m_palco.bota_7002(q7444.g_5384, this.m_fx.mat_6979(new Jo().com("vertexShader", this.VID_V_5336).com("fragmentShader", this.VID_F_5337).com("uniforms", (Jo) (p24.g(q7444.eu_))).com("side", (Object) (Tc.DoubleSide)).copiaDe(this.m_palco.ALFA_966)), (Object) (8.), (Object) null))));
return Js.SEGUE;
    }

    private void inicio0() {
{
this.Z_5318 = this.m_golpes_glsl.G_1194;
}
{
this.BOLA_V_5325 = ((String) (p3.g(this.Z_5318))) + ("uniform vec3 uPb; uniform float uKb,uRb; out vec3 vD,vW; void main(){ vec3 d=normalize(position); float n=gn(d*1.9+vec3(0.,-uKb*.8,0.)), m=gn(d*4.6+vec3(0.,-uKb*1.5,3.)); float r=uRb*(1.+.20*n+.08*m); vD=d; vW=uPb+d*r*vec3(1.,1.+.10*ss(.4,2.,uKb),1.); gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }");
}
{
this.BOLA_F_5326 = ((String) (p4.g(this.Z_5318))) + ("in vec3 vD,vW; uniform float uKb; out vec4 o; void main(){ vec3 n=normalize(cross(dFdx(vW),dFdy(vW))+1e-9), rd=normalize(vW-uCam); float q=abs(dot(normalize(mix(n*sign(dot(n,vD)+1e-5),vD,.5)),rd)); vec3 p=(floor(vD*96.)+.5)/96.;\n float a1=gn(p*2.3+vec3(0.,-uKb*.7,0.)), a2=gn(p*5.4+vec3(a1*.9,-uKb*1.1,4.)), a3=gn(p*9.+vec3(2.,-uKb*1.6,a1)); float v1=pow(max(1.-abs(a2)*3.6,0.),3.), v2=pow(max(1.-abs(a3)*3.2,0.),3.);\n float k=uKb/2.1, frio=ss(.02,.55,k), placa=ss(-.02,.16,a1*.8+a2*.55-.30+.72*frio), veio=max(v1,.6*v2);\n float h=mix(.96,.33,ss(0.,.10,k))+.18*a1+.16*a2+.10*a3+.34*v1+.06*q; vec3 c=en(h); c=mix(c,TINTA*1.5+en(.22)*(.25+.75*pow(1.-q,2.))*.55,placa); c+=en(.86)*veio*placa*(1.-.55*ss(.5,1.,k));\n float fura=a1*.55+a2*.5+a3*.18+.78-1.75*ss(.16,1.,k)+.12*vD.y; if(fura<0.) discard; c+=en(.95)*ss(.10,0.,fura)*ss(.16,.22,k)*(1.-.5*k);\n float a=mix(.93,.80,frio)*ss(1.,6.,length(vW-uCam))*ss(1.,.9,k); o=vec4(c*a,a); }");
}
{
this.Bola_5327 = new Classe(null)
.faz(((Fn) (eu7439, a7439) -> {
final Object P_5328 = Js.arg(a7439, 0);
final Geo g_5329 = Geo.esfera(1., 128., 80.);
Js.nada((Jo) (p5.p(eu7439, new Jo(F0, new Jo(F1, this.v_7440(0., 0., 0.)), new Jo(F1, (Object) (0.)), new Jo(F1, (Object) (1.))))));
Js.nada((Arr) (p7.p(eu7439, (new Arr(new Arr((Object) (Tc.BackSide), (Object) (2.)), new Arr((Object) (Tc.FrontSide), (Object) (3.)))).map(((Fn) (eu7441, a7441) -> {
final Object a7441_0 = Js.arg(a7441, 0);
final double side_5330 = Js.n(Js.get(a7441_0, 0.));
final double o_5331 = Js.n(Js.get(a7441_0, 1.));
return this.m_palco.bota_7002(g_5329, this.m_fx.mat_6979(new Jo().com("vertexShader", this.BOLA_V_5325).com("fragmentShader", this.BOLA_F_5326).com("uniforms", (Jo) (p6.g(eu7439))).copiaDe(this.m_palco.ALFA_966).com("side", (Object) (side_5330)).com("depthWrite", (Object) (true))), (Object) (o_5331), (Object) null);
})))));
return null;
}))
.m("em", ((Fn) (eu7442, a7442) -> {
final Object k_5332 = Js.arg(a7442, 0);
final Object o_5333 = Js.arg(a7442, 1);
final boolean on_5334 = ((Js.n(k_5332)) > 0.) && ((Js.n(k_5332)) < 2.1);
Js.nada(((Arr) (p8.g(eu7442))).forEach(((Fn) (eu7443, a7443) -> {
final Object m_5335 = Js.arg(a7443, 0);
return (Object) (Js.b(p9.p(m_5335, (Object) (on_5334))));
})));
if (!(on_5334)) {
return null;
}
p12.p((Jo) (p11.g((Jo) (p10.g(eu7442)))), k_5332);
Js.nada(((V3) (p15.g((Jo) (p14.g((Jo) (p13.g(eu7442))))))).copy((V3) (p16.g(o_5333))));
p20.pd((Jo) (p18.g((Jo) (p17.g(eu7442)))), p19.d(o_5333));
return null;
}));
}
    }

    private void inicio1() {
{
this.VID_V_5336 = ((String) (p21.g(this.Z_5318))) + ("in vec3 aC,aR; in float aE; uniform vec3 uPb; uniform float uQ,uRb; out vec3 vW,vL; out float vE; flat out vec3 vI; vec3 gira(vec3 p, vec3 e, float a){ float c=cos(a), s=sin(a); return p*c+cross(e,p)*s+e*dot(e,p)*(1.-c); }\nvoid main(){ float q=max(uQ-aR.x*.10,0.), t=1.-ss(1.2+1.1*aR.y,2.2+1.2*aR.y,q); vec3 L=(position-aC)*uRb; L=gira(L,normalize(aR*2.-1.+.01),q*(1.2+4.*aR.z)*(aR.y>.5?1.:-1.)); vec3 P=aC*(uRb+(18.+46.*aR.y)*(1.-exp(-q*1.9))); P.y+=q*(5.+9.*aR.z)-9.5*q*q; P+=uPb; if(q>0.) P.y=max(P.y,.4); vL=L; vE=aE; vI=vec3(q,aR.x,aR.y); vW=P+L*t*(1.-.14*ss(0.,.2,q)); gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }");
}
{
this.VID_F_5337 = ((String) (p22.g(this.Z_5318))) + ("in vec3 vW,vL; in float vE; flat in vec3 vI; uniform float uF,uRa; out vec4 o; void main(){ vec3 rd=normalize(vW-uCam), n=normalize(cross(dFdx(vW),dFdy(vW))+1e-9); float fz=pow(clamp(1.-abs(dot(rd,n)),0.,1.),2.); vec3 R=reflect(rd,n); float br=ss(.55,.95,sin(dot(R,vec3(7.,11.,5.))+vI.y*6.)), w=fwidth(vE), fio=ss(.022+w,.008,vE), tr=ss(.075+w,.01,vE)*uRa;\n float h=.26+.30*fz+.34*br+.62*max(fio*uRa,tr), a=.07+.26*fz+.24*br*(.4+.6*vI.z)+.80*max(fio*(.25+.75*uRa),tr*.7); a=clamp(a,0.,.95)*uF*ss(2.,9.,length(vW-uCam)); o=vec4(en(h)*a,a*.85); }");
}
    }

    private void inicio2() {
{
this.Vidro_5338 = new Classe(null)
.faz(((Fn) (eu7444, a7444) -> {
final Q7444 q7444 = new Q7444();
q7444.eu_ = eu7444;
q7444.P_5339 = Js.arg(a7444, 0);
q7444.r_5340 = Js.arg(a7444, 1);
q7444.n_5341 = Js.arg(a7444, 2);
this.f_7444_1(q7444);
this.f_7444_2(q7444);
this.f_7444_3(q7444);
return null;
}))
.m("em", ((Fn) (eu7455, a7455) -> {
final Object o_5388 = Js.arg(a7455, 0);
Js.nada(((Mesh) (p26.g(eu7455))).visible = (!(!((Js.b(o_5388))))) && ((p27.d(o_5388)) < 3.5));
if (!((((Mesh) (p28.g(eu7455))).visible))) {
return null;
}
final Jo q_5389 = (Jo) (p29.g(eu7455));
Js.nada(((V3) (p31.g((Jo) (p30.g(q_5389))))).copy((V3) (p32.g(o_5388))));
p35.pd((Jo) (p33.g(q_5389)), p34.d(o_5388));
p38.pd((Jo) (p36.g(q_5389)), p37.d(o_5388));
p41.pd((Jo) (p39.g(q_5389)), p40.d(o_5388));
return null;
}));
}
{
this.Estouro_5390 = new Jo(F3, this.Bola_5327, this.Vidro_5338);
}
    }
}
