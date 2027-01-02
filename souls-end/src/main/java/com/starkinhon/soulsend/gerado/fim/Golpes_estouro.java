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
    Jo Z_5362;
    String BOLA_V_5369;
    String BOLA_F_5370;
    Classe Bola_5371;
    String VID_V_5380;
    String VID_F_5381;
    Classe Vidro_5382;
    Jo Estouro_5434;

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

    private static final class Q7593 {
        Object eu_;
        Object P_5383;
        Object r_5384;
        Object n_5385;
        Arr S_5386;
        Arr pos_5387;
        Arr C_5388;
        Arr R_5389;
        Arr e_5390;
        Geo g_5428;
    }

    V3 v_7589(double x_5366, double y_5367, double z_5368) {
return new V3(x_5366, y_5367, z_5368);
    }

    private Object f_7593_1(final Q7593 q7593) {

q7593.S_5386 = new Arr();
q7593.pos_5387 = new Arr();
q7593.C_5388 = new Arr();
q7593.R_5389 = new Arr();
q7593.e_5390 = new Arr();
{
double i_5391 = 0.;
for (; (i_5391 < (Js.n(q7593.n_5385))); i_5391 = i_5391 + 1.) {
final double y_5392 = (-0.12) + ((1.12 * (i_5391 + 0.5)) / (Js.n(q7593.n_5385)));
final double a_5393 = (i_5391 * 2.39996) + ((((Js.n(Js.ch(q7593.r_5384))) - 0.5)) * 0.9);
final V3 s_5394 = this.v_7589(0., 0., 0.);
final double yy_5395 = this.m_palco.cl_7134(y_5392 + ((((Js.n(Js.ch(q7593.r_5384))) - 0.5)) * 0.09), (Object) (-0.2), (Object) (1.));
final double k_5396 = Math.sqrt(1. - (yy_5395 * yy_5395));
q7593.S_5386.push(s_5394.set((Js.cos(a_5393)) * k_5396, yy_5395, (Js.sin(a_5393)) * k_5396));
}
}
return Js.SEGUE;
    }

    private Object f_7593_2(final Q7593 q7593) {

{
final Arr l8906 = q7593.S_5386;
for (int i8906 = 0; i8906 < l8906.n; i8906++) {
final V3 s_5397 = (V3) (l8906.a[i8906]);
final V3 u_5398 = ((this.v_7589(0., 0., 0.)).crossVectors(((Math.abs(s_5397.y)) > 0.9) ? (this.v_7589(1., 0., 0.)) : (this.v_7589(0., 1., 0.)), s_5397)).normalize();
final V3 w_5399 = (this.v_7589(0., 0., 0.)).crossVectors(s_5397, u_5398);
final double E_5400 = 0.22;
final Js.RO<Arr> p_5401 = new Js.RO<Arr>(new Arr(new Arr((Object) (-E_5400), (Object) (-E_5400)), new Arr((Object) (E_5400), (Object) (-E_5400)), new Arr((Object) (E_5400), (Object) (E_5400)), new Arr((Object) (-E_5400), (Object) (E_5400))));
{
final Arr l8907 = q7593.S_5386;
for (int i8907 = 0; i8907 < l8907.n; i8907++) {
final V3 q_5402 = (V3) (l8907.a[i8907]);
if (((Js.eq(q_5402, s_5397)) || ((q_5402.distanceTo(s_5397)) > 0.7))) {
continue;
}
final V3 d_5403 = (q_5402.clone()).sub(s_5397);
final double c0_5404 = d_5403.dot(s_5397);
final double cu_5405 = d_5403.dot(u_5398);
final double cw_5406 = d_5403.dot(w_5399);
final Tudo.Ld_Arr l_5407 = (a_5408) -> {
return (c0_5404 + ((Js.n(a_5408.get(0.))) * cu_5405)) + ((Js.n(a_5408.get(1.))) * cw_5406);
};
final Arr o_5409 = new Arr();
{
double i_5410 = 0.;
for (; (i_5410 < ((double) p_5401.v.n)); i_5410 = i_5410 + 1.) {
final Arr a_5411 = (Arr) (p_5401.v.get(i_5410));
final Arr b_5412 = (Arr) (p_5401.v.get((i_5410 + 1.) % ((double) p_5401.v.n)));
final double la_5413 = l_5407.c(a_5411);
final double lb_5414 = l_5407.c(b_5412);
if ((la_5413 <= 0.)) {
o_5409.push(a_5411);
}
if ((((la_5413 < 0.) && (lb_5414 > 0.)) || ((la_5413 > 0.) && (lb_5414 < 0.)))) {
final double k_5415 = la_5413 / (la_5413 - lb_5414);
o_5409.push(new Arr((Object) ((Js.n(a_5411.get(0.))) + ((((Js.n(b_5412.get(0.))) - (Js.n(a_5411.get(0.))))) * k_5415)), (Object) ((Js.n(a_5411.get(1.))) + ((((Js.n(b_5412.get(1.))) - (Js.n(a_5411.get(1.))))) * k_5415))));
}
}
}
p_5401.v = o_5409;
if (!((Js.b((double) p_5401.v.n)))) {
break;
}
}
}
if ((((double) p_5401.v.n) < 3.)) {
continue;
}
final Tudo.LV3_Arr pt_5416 = (a_5417) -> {
return ((s_5397.clone()).addScaledVector(u_5398, Js.n(a_5417.get(0.)))).addScaledVector(w_5399, Js.n(a_5417.get(1.)));
};
final V3 cx_5418 = pt_5416.c((new Arr((Object) (0.), (Object) (1.))).map(((Fn) (eu7598, a7598) -> {
final Object i_5419 = Js.arg(a7598, 0);
return (Object) ((Js.n(p_5401.v.reduce(((Fn) (eu7599, a7599) -> {
final Object t_5420 = Js.arg(a7599, 0);
final Object a_5421 = Js.arg(a7599, 1);
return Js.soma(t_5420, (Object) (Js.n(Js.get(a_5421, i_5419))));
}), (Object) (0.)))) / ((double) p_5401.v.n));
})));
final Arr rs_5422 = new Arr((Object) (Js.n(Js.ch(q7593.r_5384))), (Object) (Js.n(Js.ch(q7593.r_5384))), (Object) (Js.n(Js.ch(q7593.r_5384))));
final Tudo.LN_V3_d poe_5423 = (q_5424, k_5425) -> {
q7593.pos_5387.push((Object) (q_5424.x), (Object) (q_5424.y), (Object) (q_5424.z));
q7593.C_5388.push((Object) (cx_5418.x), (Object) (cx_5418.y), (Object) (cx_5418.z));
q7593.R_5389.push(Js.junta(Js.esp(rs_5422)));
q7593.e_5390.push((Object) (k_5425));
return null;
};
p_5401.v.forEach(((Fn) (eu7601, a7601) -> {
final Object a_5426 = Js.arg(a7601, 0);
final Object i_5427 = Js.arg(a7601, 1);
poe_5423.c(cx_5418, 1.);
poe_5423.c(pt_5416.c((Arr) (a_5426)), 0.);
poe_5423.c(pt_5416.c((Arr) (p_5401.v.get((Js.n((Js.soma(i_5427, (Object) (1.))))) % ((double) p_5401.v.n)))), 0.);
return null;
}));
}
}
return Js.SEGUE;
    }

    private Object f_7593_3(final Q7593 q7593) {

q7593.g_5428 = new Geo();
{
final Arr l8908 = new Arr(new Arr("position", q7593.pos_5387, (Object) (3.)), new Arr("aC", q7593.C_5388, (Object) (3.)), new Arr("aR", q7593.R_5389, (Object) (3.)), new Arr("aE", q7593.e_5390, (Object) (1.)));
for (int i8908 = 0; i8908 < l8908.n; i8908++) {
final Object d8909 = l8908.a[i8908];
final String k_5429 = (String) (Js.get(d8909, 0.));
final Arr A_5430 = (Arr) (Js.get(d8909, 1.));
final double m_5431 = Js.n(Js.get(d8909, 2.));
q7593.g_5428.setAttribute(k_5429, At.f32(A_5430, m_5431));
}
}
Js.nada((Jo) (p23.p(q7593.eu_, new Jo(F2, new Jo(F1, this.v_7589(0., 0., 0.)), new Jo(F1, (Object) (0.)), new Jo(F1, (Object) (1.)), new Jo(F1, (Object) (0.8)), new Jo(F1, (Object) (0.))))));
Js.nada((Mesh) (p25.p(q7593.eu_, this.m_palco.bota_7149(q7593.g_5428, this.m_fx.mat_7126(new Jo().com("vertexShader", this.VID_V_5380).com("fragmentShader", this.VID_F_5381).com("uniforms", (Jo) (p24.g(q7593.eu_))).com("side", (Object) (Tc.DoubleSide)).copiaDe(this.m_palco.ALFA_966)), (Object) (8.), (Object) null))));
return Js.SEGUE;
    }

    private void inicio0() {
{
this.Z_5362 = this.m_golpes_glsl.G_1194;
}
{
this.BOLA_V_5369 = ((String) (p3.g(this.Z_5362))) + ("uniform vec3 uPb; uniform float uKb,uRb; out vec3 vD,vW; void main(){ vec3 d=normalize(position); float n=gn(d*1.9+vec3(0.,-uKb*.8,0.)), m=gn(d*4.6+vec3(0.,-uKb*1.5,3.)); float r=uRb*(1.+.20*n+.08*m); vD=d; vW=uPb+d*r*vec3(1.,1.+.10*ss(.4,2.,uKb),1.); gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }");
}
{
this.BOLA_F_5370 = ((String) (p4.g(this.Z_5362))) + ("in vec3 vD,vW; uniform float uKb; out vec4 o; void main(){ vec3 n=normalize(cross(dFdx(vW),dFdy(vW))+1e-9), rd=normalize(vW-uCam); float q=abs(dot(normalize(mix(n*sign(dot(n,vD)+1e-5),vD,.5)),rd)); vec3 p=(floor(vD*96.)+.5)/96.;\n float a1=gn(p*2.3+vec3(0.,-uKb*.7,0.)), a2=gn(p*5.4+vec3(a1*.9,-uKb*1.1,4.)), a3=gn(p*9.+vec3(2.,-uKb*1.6,a1)); float v1=pow(max(1.-abs(a2)*3.6,0.),3.), v2=pow(max(1.-abs(a3)*3.2,0.),3.);\n float k=uKb/2.1, frio=ss(.02,.55,k), placa=ss(-.02,.16,a1*.8+a2*.55-.30+.72*frio), veio=max(v1,.6*v2);\n float h=mix(.96,.33,ss(0.,.10,k))+.18*a1+.16*a2+.10*a3+.34*v1+.06*q; vec3 c=en(h); c=mix(c,TINTA*1.5+en(.22)*(.25+.75*pow(1.-q,2.))*.55,placa); c+=en(.86)*veio*placa*(1.-.55*ss(.5,1.,k));\n float fura=a1*.55+a2*.5+a3*.18+.78-1.75*ss(.16,1.,k)+.12*vD.y; if(fura<0.) discard; c+=en(.95)*ss(.10,0.,fura)*ss(.16,.22,k)*(1.-.5*k);\n float a=mix(.93,.80,frio)*ss(1.,6.,length(vW-uCam))*ss(1.,.9,k); o=vec4(c*a,a); }");
}
{
this.Bola_5371 = new Classe(null)
.faz(((Fn) (eu7588, a7588) -> {
final Object P_5372 = Js.arg(a7588, 0);
final Geo g_5373 = Geo.esfera(1., 128., 80.);
Js.nada((Jo) (p5.p(eu7588, new Jo(F0, new Jo(F1, this.v_7589(0., 0., 0.)), new Jo(F1, (Object) (0.)), new Jo(F1, (Object) (1.))))));
Js.nada((Arr) (p7.p(eu7588, (new Arr(new Arr((Object) (Tc.BackSide), (Object) (2.)), new Arr((Object) (Tc.FrontSide), (Object) (3.)))).map(((Fn) (eu7590, a7590) -> {
final Object a7590_0 = Js.arg(a7590, 0);
final double side_5374 = Js.n(Js.get(a7590_0, 0.));
final double o_5375 = Js.n(Js.get(a7590_0, 1.));
return this.m_palco.bota_7149(g_5373, this.m_fx.mat_7126(new Jo().com("vertexShader", this.BOLA_V_5369).com("fragmentShader", this.BOLA_F_5370).com("uniforms", (Jo) (p6.g(eu7588))).copiaDe(this.m_palco.ALFA_966).com("side", (Object) (side_5374)).com("depthWrite", (Object) (true))), (Object) (o_5375), (Object) null);
})))));
return null;
}))
.m("em", ((Fn) (eu7591, a7591) -> {
final Object k_5376 = Js.arg(a7591, 0);
final Object o_5377 = Js.arg(a7591, 1);
final boolean on_5378 = ((Js.n(k_5376)) > 0.) && ((Js.n(k_5376)) < 2.1);
Js.nada(((Arr) (p8.g(eu7591))).forEach(((Fn) (eu7592, a7592) -> {
final Object m_5379 = Js.arg(a7592, 0);
return (Object) (Js.b(p9.p(m_5379, (Object) (on_5378))));
})));
if (!(on_5378)) {
return null;
}
p12.p((Jo) (p11.g((Jo) (p10.g(eu7591)))), k_5376);
Js.nada(((V3) (p15.g((Jo) (p14.g((Jo) (p13.g(eu7591))))))).copy((V3) (p16.g(o_5377))));
p20.pd((Jo) (p18.g((Jo) (p17.g(eu7591)))), p19.d(o_5377));
return null;
}));
}
    }

    private void inicio1() {
{
this.VID_V_5380 = ((String) (p21.g(this.Z_5362))) + ("in vec3 aC,aR; in float aE; uniform vec3 uPb; uniform float uQ,uRb; out vec3 vW,vL; out float vE; flat out vec3 vI; vec3 gira(vec3 p, vec3 e, float a){ float c=cos(a), s=sin(a); return p*c+cross(e,p)*s+e*dot(e,p)*(1.-c); }\nvoid main(){ float q=max(uQ-aR.x*.10,0.), t=1.-ss(1.2+1.1*aR.y,2.2+1.2*aR.y,q); vec3 L=(position-aC)*uRb; L=gira(L,normalize(aR*2.-1.+.01),q*(1.2+4.*aR.z)*(aR.y>.5?1.:-1.)); vec3 P=aC*(uRb+(18.+46.*aR.y)*(1.-exp(-q*1.9))); P.y+=q*(5.+9.*aR.z)-9.5*q*q; P+=uPb; if(q>0.) P.y=max(P.y,.4); vL=L; vE=aE; vI=vec3(q,aR.x,aR.y); vW=P+L*t*(1.-.14*ss(0.,.2,q)); gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }");
}
{
this.VID_F_5381 = ((String) (p22.g(this.Z_5362))) + ("in vec3 vW,vL; in float vE; flat in vec3 vI; uniform float uF,uRa; out vec4 o; void main(){ vec3 rd=normalize(vW-uCam), n=normalize(cross(dFdx(vW),dFdy(vW))+1e-9); float fz=pow(clamp(1.-abs(dot(rd,n)),0.,1.),2.); vec3 R=reflect(rd,n); float br=ss(.55,.95,sin(dot(R,vec3(7.,11.,5.))+vI.y*6.)), w=fwidth(vE), fio=ss(.022+w,.008,vE), tr=ss(.075+w,.01,vE)*uRa;\n float h=.26+.30*fz+.34*br+.62*max(fio*uRa,tr), a=.07+.26*fz+.24*br*(.4+.6*vI.z)+.80*max(fio*(.25+.75*uRa),tr*.7); a=clamp(a,0.,.95)*uF*ss(2.,9.,length(vW-uCam)); o=vec4(en(h)*a,a*.85); }");
}
    }

    private void inicio2() {
{
this.Vidro_5382 = new Classe(null)
.faz(((Fn) (eu7593, a7593) -> {
final Q7593 q7593 = new Q7593();
q7593.eu_ = eu7593;
q7593.P_5383 = Js.arg(a7593, 0);
q7593.r_5384 = Js.arg(a7593, 1);
q7593.n_5385 = Js.arg(a7593, 2);
this.f_7593_1(q7593);
this.f_7593_2(q7593);
this.f_7593_3(q7593);
return null;
}))
.m("em", ((Fn) (eu7604, a7604) -> {
final Object o_5432 = Js.arg(a7604, 0);
Js.nada(((Mesh) (p26.g(eu7604))).visible = (!(!((Js.b(o_5432))))) && ((p27.d(o_5432)) < 3.5));
if (!((((Mesh) (p28.g(eu7604))).visible))) {
return null;
}
final Jo q_5433 = (Jo) (p29.g(eu7604));
Js.nada(((V3) (p31.g((Jo) (p30.g(q_5433))))).copy((V3) (p32.g(o_5432))));
p35.pd((Jo) (p33.g(q_5433)), p34.d(o_5432));
p38.pd((Jo) (p36.g(q_5433)), p37.d(o_5432));
p41.pd((Jo) (p39.g(q_5433)), p40.d(o_5432));
return null;
}));
}
{
this.Estouro_5434 = new Jo(F3, this.Bola_5371, this.Vidro_5382);
}
    }
}
