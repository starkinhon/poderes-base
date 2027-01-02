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
    Jo Z_5323;
    String BOLA_V_5330;
    String BOLA_F_5331;
    Classe Bola_5332;
    String VID_V_5341;
    String VID_F_5342;
    Classe Vidro_5343;
    Jo Estouro_5395;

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

    private static final class Q7540 {
        Object eu_;
        Object P_5344;
        Object r_5345;
        Object n_5346;
        Arr S_5347;
        Arr pos_5348;
        Arr C_5349;
        Arr R_5350;
        Arr e_5351;
        Geo g_5389;
    }

    V3 v_7536(double x_5327, double y_5328, double z_5329) {
return new V3(x_5327, y_5328, z_5329);
    }

    private Object f_7540_1(final Q7540 q7540) {

q7540.S_5347 = new Arr();
q7540.pos_5348 = new Arr();
q7540.C_5349 = new Arr();
q7540.R_5350 = new Arr();
q7540.e_5351 = new Arr();
{
double i_5352 = 0.;
for (; (i_5352 < (Js.n(q7540.n_5346))); i_5352 = i_5352 + 1.) {
final double y_5353 = (-0.12) + ((1.12 * (i_5352 + 0.5)) / (Js.n(q7540.n_5346)));
final double a_5354 = (i_5352 * 2.39996) + ((((Js.n(Js.ch(q7540.r_5345))) - 0.5)) * 0.9);
final V3 s_5355 = this.v_7536(0., 0., 0.);
final double yy_5356 = this.m_palco.cl_7083(y_5353 + ((((Js.n(Js.ch(q7540.r_5345))) - 0.5)) * 0.09), (Object) (-0.2), (Object) (1.));
final double k_5357 = Math.sqrt(1. - (yy_5356 * yy_5356));
q7540.S_5347.push(s_5355.set((Js.cos(a_5354)) * k_5357, yy_5356, (Js.sin(a_5354)) * k_5357));
}
}
return Js.SEGUE;
    }

    private Object f_7540_2(final Q7540 q7540) {

{
final Arr l8846 = q7540.S_5347;
for (int i8846 = 0; i8846 < l8846.n; i8846++) {
final V3 s_5358 = (V3) (l8846.a[i8846]);
final V3 u_5359 = ((this.v_7536(0., 0., 0.)).crossVectors(((Math.abs(s_5358.y)) > 0.9) ? (this.v_7536(1., 0., 0.)) : (this.v_7536(0., 1., 0.)), s_5358)).normalize();
final V3 w_5360 = (this.v_7536(0., 0., 0.)).crossVectors(s_5358, u_5359);
final double E_5361 = 0.22;
final Js.RO<Arr> p_5362 = new Js.RO<Arr>(new Arr(new Arr((Object) (-E_5361), (Object) (-E_5361)), new Arr((Object) (E_5361), (Object) (-E_5361)), new Arr((Object) (E_5361), (Object) (E_5361)), new Arr((Object) (-E_5361), (Object) (E_5361))));
{
final Arr l8847 = q7540.S_5347;
for (int i8847 = 0; i8847 < l8847.n; i8847++) {
final V3 q_5363 = (V3) (l8847.a[i8847]);
if (((Js.eq(q_5363, s_5358)) || ((q_5363.distanceTo(s_5358)) > 0.7))) {
continue;
}
final V3 d_5364 = (q_5363.clone()).sub(s_5358);
final double c0_5365 = d_5364.dot(s_5358);
final double cu_5366 = d_5364.dot(u_5359);
final double cw_5367 = d_5364.dot(w_5360);
final Tudo.Ld_Arr l_5368 = (a_5369) -> {
return (c0_5365 + ((Js.n(a_5369.get(0.))) * cu_5366)) + ((Js.n(a_5369.get(1.))) * cw_5367);
};
final Arr o_5370 = new Arr();
{
double i_5371 = 0.;
for (; (i_5371 < ((double) p_5362.v.n)); i_5371 = i_5371 + 1.) {
final Arr a_5372 = (Arr) (p_5362.v.get(i_5371));
final Arr b_5373 = (Arr) (p_5362.v.get((i_5371 + 1.) % ((double) p_5362.v.n)));
final double la_5374 = l_5368.c(a_5372);
final double lb_5375 = l_5368.c(b_5373);
if ((la_5374 <= 0.)) {
o_5370.push(a_5372);
}
if ((((la_5374 < 0.) && (lb_5375 > 0.)) || ((la_5374 > 0.) && (lb_5375 < 0.)))) {
final double k_5376 = la_5374 / (la_5374 - lb_5375);
o_5370.push(new Arr((Object) ((Js.n(a_5372.get(0.))) + ((((Js.n(b_5373.get(0.))) - (Js.n(a_5372.get(0.))))) * k_5376)), (Object) ((Js.n(a_5372.get(1.))) + ((((Js.n(b_5373.get(1.))) - (Js.n(a_5372.get(1.))))) * k_5376))));
}
}
}
p_5362.v = o_5370;
if (!((Js.b((double) p_5362.v.n)))) {
break;
}
}
}
if ((((double) p_5362.v.n) < 3.)) {
continue;
}
final Tudo.LV3_Arr pt_5377 = (a_5378) -> {
return ((s_5358.clone()).addScaledVector(u_5359, Js.n(a_5378.get(0.)))).addScaledVector(w_5360, Js.n(a_5378.get(1.)));
};
final V3 cx_5379 = pt_5377.c((new Arr((Object) (0.), (Object) (1.))).map(((Fn) (eu7545, a7545) -> {
final Object i_5380 = Js.arg(a7545, 0);
return (Object) ((Js.n(p_5362.v.reduce(((Fn) (eu7546, a7546) -> {
final Object t_5381 = Js.arg(a7546, 0);
final Object a_5382 = Js.arg(a7546, 1);
return Js.soma(t_5381, (Object) (Js.n(Js.get(a_5382, i_5380))));
}), (Object) (0.)))) / ((double) p_5362.v.n));
})));
final Arr rs_5383 = new Arr((Object) (Js.n(Js.ch(q7540.r_5345))), (Object) (Js.n(Js.ch(q7540.r_5345))), (Object) (Js.n(Js.ch(q7540.r_5345))));
final Tudo.LN_V3_d poe_5384 = (q_5385, k_5386) -> {
q7540.pos_5348.push((Object) (q_5385.x), (Object) (q_5385.y), (Object) (q_5385.z));
q7540.C_5349.push((Object) (cx_5379.x), (Object) (cx_5379.y), (Object) (cx_5379.z));
q7540.R_5350.push(Js.junta(Js.esp(rs_5383)));
q7540.e_5351.push((Object) (k_5386));
return null;
};
p_5362.v.forEach(((Fn) (eu7548, a7548) -> {
final Object a_5387 = Js.arg(a7548, 0);
final Object i_5388 = Js.arg(a7548, 1);
poe_5384.c(cx_5379, 1.);
poe_5384.c(pt_5377.c((Arr) (a_5387)), 0.);
poe_5384.c(pt_5377.c((Arr) (p_5362.v.get((Js.n((Js.soma(i_5388, (Object) (1.))))) % ((double) p_5362.v.n)))), 0.);
return null;
}));
}
}
return Js.SEGUE;
    }

    private Object f_7540_3(final Q7540 q7540) {

q7540.g_5389 = new Geo();
{
final Arr l8848 = new Arr(new Arr("position", q7540.pos_5348, (Object) (3.)), new Arr("aC", q7540.C_5349, (Object) (3.)), new Arr("aR", q7540.R_5350, (Object) (3.)), new Arr("aE", q7540.e_5351, (Object) (1.)));
for (int i8848 = 0; i8848 < l8848.n; i8848++) {
final Object d8849 = l8848.a[i8848];
final String k_5390 = (String) (Js.get(d8849, 0.));
final Arr A_5391 = (Arr) (Js.get(d8849, 1.));
final double m_5392 = Js.n(Js.get(d8849, 2.));
q7540.g_5389.setAttribute(k_5390, At.f32(A_5391, m_5392));
}
}
Js.nada((Jo) (p23.p(q7540.eu_, new Jo(F2, new Jo(F1, this.v_7536(0., 0., 0.)), new Jo(F1, (Object) (0.)), new Jo(F1, (Object) (1.)), new Jo(F1, (Object) (0.8)), new Jo(F1, (Object) (0.))))));
Js.nada((Mesh) (p25.p(q7540.eu_, this.m_palco.bota_7098(q7540.g_5389, this.m_fx.mat_7075(new Jo().com("vertexShader", this.VID_V_5341).com("fragmentShader", this.VID_F_5342).com("uniforms", (Jo) (p24.g(q7540.eu_))).com("side", (Object) (Tc.DoubleSide)).copiaDe(this.m_palco.ALFA_966)), (Object) (8.), (Object) null))));
return Js.SEGUE;
    }

    private void inicio0() {
{
this.Z_5323 = this.m_golpes_glsl.G_1194;
}
{
this.BOLA_V_5330 = ((String) (p3.g(this.Z_5323))) + ("uniform vec3 uPb; uniform float uKb,uRb; out vec3 vD,vW; void main(){ vec3 d=normalize(position); float n=gn(d*1.9+vec3(0.,-uKb*.8,0.)), m=gn(d*4.6+vec3(0.,-uKb*1.5,3.)); float r=uRb*(1.+.20*n+.08*m); vD=d; vW=uPb+d*r*vec3(1.,1.+.10*ss(.4,2.,uKb),1.); gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }");
}
{
this.BOLA_F_5331 = ((String) (p4.g(this.Z_5323))) + ("in vec3 vD,vW; uniform float uKb; out vec4 o; void main(){ vec3 n=normalize(cross(dFdx(vW),dFdy(vW))+1e-9), rd=normalize(vW-uCam); float q=abs(dot(normalize(mix(n*sign(dot(n,vD)+1e-5),vD,.5)),rd)); vec3 p=(floor(vD*96.)+.5)/96.;\n float a1=gn(p*2.3+vec3(0.,-uKb*.7,0.)), a2=gn(p*5.4+vec3(a1*.9,-uKb*1.1,4.)), a3=gn(p*9.+vec3(2.,-uKb*1.6,a1)); float v1=pow(max(1.-abs(a2)*3.6,0.),3.), v2=pow(max(1.-abs(a3)*3.2,0.),3.);\n float k=uKb/2.1, frio=ss(.02,.55,k), placa=ss(-.02,.16,a1*.8+a2*.55-.30+.72*frio), veio=max(v1,.6*v2);\n float h=mix(.96,.33,ss(0.,.10,k))+.18*a1+.16*a2+.10*a3+.34*v1+.06*q; vec3 c=en(h); c=mix(c,TINTA*1.5+en(.22)*(.25+.75*pow(1.-q,2.))*.55,placa); c+=en(.86)*veio*placa*(1.-.55*ss(.5,1.,k));\n float fura=a1*.55+a2*.5+a3*.18+.78-1.75*ss(.16,1.,k)+.12*vD.y; if(fura<0.) discard; c+=en(.95)*ss(.10,0.,fura)*ss(.16,.22,k)*(1.-.5*k);\n float a=mix(.93,.80,frio)*ss(1.,6.,length(vW-uCam))*ss(1.,.9,k); o=vec4(c*a,a); }");
}
{
this.Bola_5332 = new Classe(null)
.faz(((Fn) (eu7535, a7535) -> {
final Object P_5333 = Js.arg(a7535, 0);
final Geo g_5334 = Geo.esfera(1., 128., 80.);
Js.nada((Jo) (p5.p(eu7535, new Jo(F0, new Jo(F1, this.v_7536(0., 0., 0.)), new Jo(F1, (Object) (0.)), new Jo(F1, (Object) (1.))))));
Js.nada((Arr) (p7.p(eu7535, (new Arr(new Arr((Object) (Tc.BackSide), (Object) (2.)), new Arr((Object) (Tc.FrontSide), (Object) (3.)))).map(((Fn) (eu7537, a7537) -> {
final Object a7537_0 = Js.arg(a7537, 0);
final double side_5335 = Js.n(Js.get(a7537_0, 0.));
final double o_5336 = Js.n(Js.get(a7537_0, 1.));
return this.m_palco.bota_7098(g_5334, this.m_fx.mat_7075(new Jo().com("vertexShader", this.BOLA_V_5330).com("fragmentShader", this.BOLA_F_5331).com("uniforms", (Jo) (p6.g(eu7535))).copiaDe(this.m_palco.ALFA_966).com("side", (Object) (side_5335)).com("depthWrite", (Object) (true))), (Object) (o_5336), (Object) null);
})))));
return null;
}))
.m("em", ((Fn) (eu7538, a7538) -> {
final Object k_5337 = Js.arg(a7538, 0);
final Object o_5338 = Js.arg(a7538, 1);
final boolean on_5339 = ((Js.n(k_5337)) > 0.) && ((Js.n(k_5337)) < 2.1);
Js.nada(((Arr) (p8.g(eu7538))).forEach(((Fn) (eu7539, a7539) -> {
final Object m_5340 = Js.arg(a7539, 0);
return (Object) (Js.b(p9.p(m_5340, (Object) (on_5339))));
})));
if (!(on_5339)) {
return null;
}
p12.p((Jo) (p11.g((Jo) (p10.g(eu7538)))), k_5337);
Js.nada(((V3) (p15.g((Jo) (p14.g((Jo) (p13.g(eu7538))))))).copy((V3) (p16.g(o_5338))));
p20.pd((Jo) (p18.g((Jo) (p17.g(eu7538)))), p19.d(o_5338));
return null;
}));
}
    }

    private void inicio1() {
{
this.VID_V_5341 = ((String) (p21.g(this.Z_5323))) + ("in vec3 aC,aR; in float aE; uniform vec3 uPb; uniform float uQ,uRb; out vec3 vW,vL; out float vE; flat out vec3 vI; vec3 gira(vec3 p, vec3 e, float a){ float c=cos(a), s=sin(a); return p*c+cross(e,p)*s+e*dot(e,p)*(1.-c); }\nvoid main(){ float q=max(uQ-aR.x*.10,0.), t=1.-ss(1.2+1.1*aR.y,2.2+1.2*aR.y,q); vec3 L=(position-aC)*uRb; L=gira(L,normalize(aR*2.-1.+.01),q*(1.2+4.*aR.z)*(aR.y>.5?1.:-1.)); vec3 P=aC*(uRb+(18.+46.*aR.y)*(1.-exp(-q*1.9))); P.y+=q*(5.+9.*aR.z)-9.5*q*q; P+=uPb; if(q>0.) P.y=max(P.y,.4); vL=L; vE=aE; vI=vec3(q,aR.x,aR.y); vW=P+L*t*(1.-.14*ss(0.,.2,q)); gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }");
}
{
this.VID_F_5342 = ((String) (p22.g(this.Z_5323))) + ("in vec3 vW,vL; in float vE; flat in vec3 vI; uniform float uF,uRa; out vec4 o; void main(){ vec3 rd=normalize(vW-uCam), n=normalize(cross(dFdx(vW),dFdy(vW))+1e-9); float fz=pow(clamp(1.-abs(dot(rd,n)),0.,1.),2.); vec3 R=reflect(rd,n); float br=ss(.55,.95,sin(dot(R,vec3(7.,11.,5.))+vI.y*6.)), w=fwidth(vE), fio=ss(.022+w,.008,vE), tr=ss(.075+w,.01,vE)*uRa;\n float h=.26+.30*fz+.34*br+.62*max(fio*uRa,tr), a=.07+.26*fz+.24*br*(.4+.6*vI.z)+.80*max(fio*(.25+.75*uRa),tr*.7); a=clamp(a,0.,.95)*uF*ss(2.,9.,length(vW-uCam)); o=vec4(en(h)*a,a*.85); }");
}
    }

    private void inicio2() {
{
this.Vidro_5343 = new Classe(null)
.faz(((Fn) (eu7540, a7540) -> {
final Q7540 q7540 = new Q7540();
q7540.eu_ = eu7540;
q7540.P_5344 = Js.arg(a7540, 0);
q7540.r_5345 = Js.arg(a7540, 1);
q7540.n_5346 = Js.arg(a7540, 2);
this.f_7540_1(q7540);
this.f_7540_2(q7540);
this.f_7540_3(q7540);
return null;
}))
.m("em", ((Fn) (eu7551, a7551) -> {
final Object o_5393 = Js.arg(a7551, 0);
Js.nada(((Mesh) (p26.g(eu7551))).visible = (!(!((Js.b(o_5393))))) && ((p27.d(o_5393)) < 3.5));
if (!((((Mesh) (p28.g(eu7551))).visible))) {
return null;
}
final Jo q_5394 = (Jo) (p29.g(eu7551));
Js.nada(((V3) (p31.g((Jo) (p30.g(q_5394))))).copy((V3) (p32.g(o_5393))));
p35.pd((Jo) (p33.g(q_5394)), p34.d(o_5393));
p38.pd((Jo) (p36.g(q_5394)), p37.d(o_5393));
p41.pd((Jo) (p39.g(q_5394)), p40.d(o_5393));
return null;
}));
}
{
this.Estouro_5395 = new Jo(F3, this.Bola_5332, this.Vidro_5343);
}
    }
}
