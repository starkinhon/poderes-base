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
    Jo Z_5366;
    String BOLA_V_5373;
    String BOLA_F_5374;
    Classe Bola_5375;
    String VID_V_5384;
    String VID_F_5385;
    Classe Vidro_5386;
    Jo Estouro_5438;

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

    private static final class Q7825 {
        Object eu_;
        Object P_5387;
        Object r_5388;
        Object n_5389;
        Arr S_5390;
        Arr pos_5391;
        Arr C_5392;
        Arr R_5393;
        Arr e_5394;
        Geo g_5432;
    }

    V3 v_7821(double x_5370, double y_5371, double z_5372) {
return new V3(x_5370, y_5371, z_5372);
    }

    private Object f_7825_1(final Q7825 q7825) {

q7825.S_5390 = new Arr();
q7825.pos_5391 = new Arr();
q7825.C_5392 = new Arr();
q7825.R_5393 = new Arr();
q7825.e_5394 = new Arr();
{
double i_5395 = 0.;
for (; (i_5395 < (Js.n(q7825.n_5389))); i_5395 = i_5395 + 1.) {
final double y_5396 = (-0.12) + ((1.12 * (i_5395 + 0.5)) / (Js.n(q7825.n_5389)));
final double a_5397 = (i_5395 * 2.39996) + ((((Js.n(Js.ch(q7825.r_5388))) - 0.5)) * 0.9);
final V3 s_5398 = this.v_7821(0., 0., 0.);
final double yy_5399 = this.m_palco.cl_7365(y_5396 + ((((Js.n(Js.ch(q7825.r_5388))) - 0.5)) * 0.09), (Object) (-0.2), (Object) (1.));
final double k_5400 = Math.sqrt(1. - (yy_5399 * yy_5399));
q7825.S_5390.push(s_5398.set((Js.cos(a_5397)) * k_5400, yy_5399, (Js.sin(a_5397)) * k_5400));
}
}
return Js.SEGUE;
    }

    private Object f_7825_2(final Q7825 q7825) {

{
final Arr l9190 = q7825.S_5390;
for (int i9190 = 0; i9190 < l9190.n; i9190++) {
final V3 s_5401 = (V3) (l9190.a[i9190]);
final V3 u_5402 = ((this.v_7821(0., 0., 0.)).crossVectors(((Math.abs(s_5401.y)) > 0.9) ? (this.v_7821(1., 0., 0.)) : (this.v_7821(0., 1., 0.)), s_5401)).normalize();
final V3 w_5403 = (this.v_7821(0., 0., 0.)).crossVectors(s_5401, u_5402);
final double E_5404 = 0.22;
final Js.RO<Arr> p_5405 = new Js.RO<Arr>(new Arr(new Arr((Object) (-E_5404), (Object) (-E_5404)), new Arr((Object) (E_5404), (Object) (-E_5404)), new Arr((Object) (E_5404), (Object) (E_5404)), new Arr((Object) (-E_5404), (Object) (E_5404))));
{
final Arr l9191 = q7825.S_5390;
for (int i9191 = 0; i9191 < l9191.n; i9191++) {
final V3 q_5406 = (V3) (l9191.a[i9191]);
if (((Js.eq(q_5406, s_5401)) || ((q_5406.distanceTo(s_5401)) > 0.7))) {
continue;
}
final V3 d_5407 = (q_5406.clone()).sub(s_5401);
final double c0_5408 = d_5407.dot(s_5401);
final double cu_5409 = d_5407.dot(u_5402);
final double cw_5410 = d_5407.dot(w_5403);
final Tudo.Ld_Arr l_5411 = (a_5412) -> {
return (c0_5408 + ((Js.n(a_5412.get(0.))) * cu_5409)) + ((Js.n(a_5412.get(1.))) * cw_5410);
};
final Arr o_5413 = new Arr();
{
double i_5414 = 0.;
for (; (i_5414 < ((double) p_5405.v.n)); i_5414 = i_5414 + 1.) {
final Arr a_5415 = (Arr) (p_5405.v.get(i_5414));
final Arr b_5416 = (Arr) (p_5405.v.get((i_5414 + 1.) % ((double) p_5405.v.n)));
final double la_5417 = l_5411.c(a_5415);
final double lb_5418 = l_5411.c(b_5416);
if ((la_5417 <= 0.)) {
o_5413.push(a_5415);
}
if ((((la_5417 < 0.) && (lb_5418 > 0.)) || ((la_5417 > 0.) && (lb_5418 < 0.)))) {
final double k_5419 = la_5417 / (la_5417 - lb_5418);
o_5413.push(new Arr((Object) ((Js.n(a_5415.get(0.))) + ((((Js.n(b_5416.get(0.))) - (Js.n(a_5415.get(0.))))) * k_5419)), (Object) ((Js.n(a_5415.get(1.))) + ((((Js.n(b_5416.get(1.))) - (Js.n(a_5415.get(1.))))) * k_5419))));
}
}
}
p_5405.v = o_5413;
if (!((Js.b((double) p_5405.v.n)))) {
break;
}
}
}
if ((((double) p_5405.v.n) < 3.)) {
continue;
}
final Tudo.LV3_Arr pt_5420 = (a_5421) -> {
return ((s_5401.clone()).addScaledVector(u_5402, Js.n(a_5421.get(0.)))).addScaledVector(w_5403, Js.n(a_5421.get(1.)));
};
final V3 cx_5422 = pt_5420.c((new Arr((Object) (0.), (Object) (1.))).map(((Fn) (eu7830, a7830) -> {
final Object i_5423 = Js.arg(a7830, 0);
return (Object) ((Js.n(p_5405.v.reduce(((Fn) (eu7831, a7831) -> {
final Object t_5424 = Js.arg(a7831, 0);
final Object a_5425 = Js.arg(a7831, 1);
return Js.soma(t_5424, (Object) (Js.n(Js.get(a_5425, i_5423))));
}), (Object) (0.)))) / ((double) p_5405.v.n));
})));
final Arr rs_5426 = new Arr((Object) (Js.n(Js.ch(q7825.r_5388))), (Object) (Js.n(Js.ch(q7825.r_5388))), (Object) (Js.n(Js.ch(q7825.r_5388))));
final Tudo.LN_V3_d poe_5427 = (q_5428, k_5429) -> {
q7825.pos_5391.push((Object) (q_5428.x), (Object) (q_5428.y), (Object) (q_5428.z));
q7825.C_5392.push((Object) (cx_5422.x), (Object) (cx_5422.y), (Object) (cx_5422.z));
q7825.R_5393.push(Js.junta(Js.esp(rs_5426)));
q7825.e_5394.push((Object) (k_5429));
return null;
};
p_5405.v.forEach(((Fn) (eu7833, a7833) -> {
final Object a_5430 = Js.arg(a7833, 0);
final Object i_5431 = Js.arg(a7833, 1);
poe_5427.c(cx_5422, 1.);
poe_5427.c(pt_5420.c((Arr) (a_5430)), 0.);
poe_5427.c(pt_5420.c((Arr) (p_5405.v.get((Js.n((Js.soma(i_5431, (Object) (1.))))) % ((double) p_5405.v.n)))), 0.);
return null;
}));
}
}
return Js.SEGUE;
    }

    private Object f_7825_3(final Q7825 q7825) {

q7825.g_5432 = new Geo();
{
final Arr l9192 = new Arr(new Arr("position", q7825.pos_5391, (Object) (3.)), new Arr("aC", q7825.C_5392, (Object) (3.)), new Arr("aR", q7825.R_5393, (Object) (3.)), new Arr("aE", q7825.e_5394, (Object) (1.)));
for (int i9192 = 0; i9192 < l9192.n; i9192++) {
final Object d9193 = l9192.a[i9192];
final String k_5433 = (String) (Js.get(d9193, 0.));
final Arr A_5434 = (Arr) (Js.get(d9193, 1.));
final double m_5435 = Js.n(Js.get(d9193, 2.));
q7825.g_5432.setAttribute(k_5433, At.f32(A_5434, m_5435));
}
}
Js.nada((Jo) (p23.p(q7825.eu_, new Jo(F2, new Jo(F1, this.v_7821(0., 0., 0.)), new Jo(F1, (Object) (0.)), new Jo(F1, (Object) (1.)), new Jo(F1, (Object) (0.8)), new Jo(F1, (Object) (0.))))));
Js.nada((Mesh) (p25.p(q7825.eu_, this.m_palco.bota_7380(q7825.g_5432, this.m_fx.mat_7357(new Jo().com("vertexShader", this.VID_V_5384).com("fragmentShader", this.VID_F_5385).com("uniforms", (Jo) (p24.g(q7825.eu_))).com("side", (Object) (Tc.DoubleSide)).copiaDe(this.m_palco.ALFA_966)), (Object) (8.), (Object) null))));
return Js.SEGUE;
    }

    private void inicio0() {
{
this.Z_5366 = this.m_golpes_glsl.G_1194;
}
{
this.BOLA_V_5373 = ((String) (p3.g(this.Z_5366))) + ("uniform vec3 uPb; uniform float uKb,uRb; out vec3 vD,vW; void main(){ vec3 d=normalize(position); float n=gn(d*1.9+vec3(0.,-uKb*.8,0.)), m=gn(d*4.6+vec3(0.,-uKb*1.5,3.)); float r=uRb*(1.+.20*n+.08*m); vD=d; vW=uPb+d*r*vec3(1.,1.+.10*ss(.4,2.,uKb),1.); gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }");
}
{
this.BOLA_F_5374 = ((String) (p4.g(this.Z_5366))) + ("in vec3 vD,vW; uniform float uKb; out vec4 o; void main(){ vec3 n=normalize(cross(dFdx(vW),dFdy(vW))+1e-9), rd=normalize(vW-uCam); float q=abs(dot(normalize(mix(n*sign(dot(n,vD)+1e-5),vD,.5)),rd)); vec3 p=(floor(vD*96.)+.5)/96.;\n float a1=gn(p*2.3+vec3(0.,-uKb*.7,0.)), a2=gn(p*5.4+vec3(a1*.9,-uKb*1.1,4.)), a3=gn(p*9.+vec3(2.,-uKb*1.6,a1)); float v1=pow(max(1.-abs(a2)*3.6,0.),3.), v2=pow(max(1.-abs(a3)*3.2,0.),3.);\n float k=uKb/2.1, frio=ss(.02,.55,k), placa=ss(-.02,.16,a1*.8+a2*.55-.30+.72*frio), veio=max(v1,.6*v2);\n float h=mix(.96,.33,ss(0.,.10,k))+.18*a1+.16*a2+.10*a3+.34*v1+.06*q; vec3 c=en(h); c=mix(c,TINTA*1.5+en(.22)*(.25+.75*pow(1.-q,2.))*.55,placa); c+=en(.86)*veio*placa*(1.-.55*ss(.5,1.,k));\n float fura=a1*.55+a2*.5+a3*.18+.78-1.75*ss(.16,1.,k)+.12*vD.y; if(fura<0.) discard; c+=en(.95)*ss(.10,0.,fura)*ss(.16,.22,k)*(1.-.5*k);\n float a=mix(.93,.80,frio)*ss(1.,6.,length(vW-uCam))*ss(1.,.9,k); o=vec4(c*a,a); }");
}
{
this.Bola_5375 = new Classe(null)
.faz(((Fn) (eu7820, a7820) -> {
final Object P_5376 = Js.arg(a7820, 0);
final Geo g_5377 = Geo.esfera(1., 128., 80.);
Js.nada((Jo) (p5.p(eu7820, new Jo(F0, new Jo(F1, this.v_7821(0., 0., 0.)), new Jo(F1, (Object) (0.)), new Jo(F1, (Object) (1.))))));
Js.nada((Arr) (p7.p(eu7820, (new Arr(new Arr((Object) (Tc.BackSide), (Object) (2.)), new Arr((Object) (Tc.FrontSide), (Object) (3.)))).map(((Fn) (eu7822, a7822) -> {
final Object a7822_0 = Js.arg(a7822, 0);
final double side_5378 = Js.n(Js.get(a7822_0, 0.));
final double o_5379 = Js.n(Js.get(a7822_0, 1.));
return this.m_palco.bota_7380(g_5377, this.m_fx.mat_7357(new Jo().com("vertexShader", this.BOLA_V_5373).com("fragmentShader", this.BOLA_F_5374).com("uniforms", (Jo) (p6.g(eu7820))).copiaDe(this.m_palco.ALFA_966).com("side", (Object) (side_5378)).com("depthWrite", (Object) (true))), (Object) (o_5379), (Object) null);
})))));
return null;
}))
.m("em", ((Fn) (eu7823, a7823) -> {
final Object k_5380 = Js.arg(a7823, 0);
final Object o_5381 = Js.arg(a7823, 1);
final boolean on_5382 = ((Js.n(k_5380)) > 0.) && ((Js.n(k_5380)) < 2.1);
Js.nada(((Arr) (p8.g(eu7823))).forEach(((Fn) (eu7824, a7824) -> {
final Object m_5383 = Js.arg(a7824, 0);
return (Object) (Js.b(p9.p(m_5383, (Object) (on_5382))));
})));
if (!(on_5382)) {
return null;
}
p12.p((Jo) (p11.g((Jo) (p10.g(eu7823)))), k_5380);
Js.nada(((V3) (p15.g((Jo) (p14.g((Jo) (p13.g(eu7823))))))).copy((V3) (p16.g(o_5381))));
p20.pd((Jo) (p18.g((Jo) (p17.g(eu7823)))), p19.d(o_5381));
return null;
}));
}
    }

    private void inicio1() {
{
this.VID_V_5384 = ((String) (p21.g(this.Z_5366))) + ("in vec3 aC,aR; in float aE; uniform vec3 uPb; uniform float uQ,uRb; out vec3 vW,vL; out float vE; flat out vec3 vI; vec3 gira(vec3 p, vec3 e, float a){ float c=cos(a), s=sin(a); return p*c+cross(e,p)*s+e*dot(e,p)*(1.-c); }\nvoid main(){ float q=max(uQ-aR.x*.10,0.), t=1.-ss(1.2+1.1*aR.y,2.2+1.2*aR.y,q); vec3 L=(position-aC)*uRb; L=gira(L,normalize(aR*2.-1.+.01),q*(1.2+4.*aR.z)*(aR.y>.5?1.:-1.)); vec3 P=aC*(uRb+(18.+46.*aR.y)*(1.-exp(-q*1.9))); P.y+=q*(5.+9.*aR.z)-9.5*q*q; P+=uPb; if(q>0.) P.y=max(P.y,.4); vL=L; vE=aE; vI=vec3(q,aR.x,aR.y); vW=P+L*t*(1.-.14*ss(0.,.2,q)); gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }");
}
{
this.VID_F_5385 = ((String) (p22.g(this.Z_5366))) + ("in vec3 vW,vL; in float vE; flat in vec3 vI; uniform float uF,uRa; out vec4 o; void main(){ vec3 rd=normalize(vW-uCam), n=normalize(cross(dFdx(vW),dFdy(vW))+1e-9); float fz=pow(clamp(1.-abs(dot(rd,n)),0.,1.),2.); vec3 R=reflect(rd,n); float br=ss(.55,.95,sin(dot(R,vec3(7.,11.,5.))+vI.y*6.)), w=fwidth(vE), fio=ss(.022+w,.008,vE), tr=ss(.075+w,.01,vE)*uRa;\n float h=.26+.30*fz+.34*br+.62*max(fio*uRa,tr), a=.07+.26*fz+.24*br*(.4+.6*vI.z)+.80*max(fio*(.25+.75*uRa),tr*.7); a=clamp(a,0.,.95)*uF*ss(2.,9.,length(vW-uCam)); o=vec4(en(h)*a,a*.85); }");
}
    }

    private void inicio2() {
{
this.Vidro_5386 = new Classe(null)
.faz(((Fn) (eu7825, a7825) -> {
final Q7825 q7825 = new Q7825();
q7825.eu_ = eu7825;
q7825.P_5387 = Js.arg(a7825, 0);
q7825.r_5388 = Js.arg(a7825, 1);
q7825.n_5389 = Js.arg(a7825, 2);
this.f_7825_1(q7825);
this.f_7825_2(q7825);
this.f_7825_3(q7825);
return null;
}))
.m("em", ((Fn) (eu7836, a7836) -> {
final Object o_5436 = Js.arg(a7836, 0);
Js.nada(((Mesh) (p26.g(eu7836))).visible = (!(!((Js.b(o_5436))))) && ((p27.d(o_5436)) < 3.5));
if (!((((Mesh) (p28.g(eu7836))).visible))) {
return null;
}
final Jo q_5437 = (Jo) (p29.g(eu7836));
Js.nada(((V3) (p31.g((Jo) (p30.g(q_5437))))).copy((V3) (p32.g(o_5436))));
p35.pd((Jo) (p33.g(q_5437)), p34.d(o_5436));
p38.pd((Jo) (p36.g(q_5437)), p37.d(o_5436));
p41.pd((Jo) (p39.g(q_5437)), p40.d(o_5436));
return null;
}));
}
{
this.Estouro_5438 = new Jo(F3, this.Bola_5375, this.Vidro_5386);
}
    }
}
