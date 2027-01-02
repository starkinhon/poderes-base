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
    Jo Z_5357;
    String BOLA_V_5364;
    String BOLA_F_5365;
    Classe Bola_5366;
    String VID_V_5375;
    String VID_F_5376;
    Classe Vidro_5377;
    Jo Estouro_5429;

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

    private static final class Q7576 {
        Object eu_;
        Object P_5378;
        Object r_5379;
        Object n_5380;
        Arr S_5381;
        Arr pos_5382;
        Arr C_5383;
        Arr R_5384;
        Arr e_5385;
        Geo g_5423;
    }

    V3 v_7572(double x_5361, double y_5362, double z_5363) {
return new V3(x_5361, y_5362, z_5363);
    }

    private Object f_7576_1(final Q7576 q7576) {

q7576.S_5381 = new Arr();
q7576.pos_5382 = new Arr();
q7576.C_5383 = new Arr();
q7576.R_5384 = new Arr();
q7576.e_5385 = new Arr();
{
double i_5386 = 0.;
for (; (i_5386 < (Js.n(q7576.n_5380))); i_5386 = i_5386 + 1.) {
final double y_5387 = (-0.12) + ((1.12 * (i_5386 + 0.5)) / (Js.n(q7576.n_5380)));
final double a_5388 = (i_5386 * 2.39996) + ((((Js.n(Js.ch(q7576.r_5379))) - 0.5)) * 0.9);
final V3 s_5389 = this.v_7572(0., 0., 0.);
final double yy_5390 = this.m_palco.cl_7117(y_5387 + ((((Js.n(Js.ch(q7576.r_5379))) - 0.5)) * 0.09), (Object) (-0.2), (Object) (1.));
final double k_5391 = Math.sqrt(1. - (yy_5390 * yy_5390));
q7576.S_5381.push(s_5389.set((Js.cos(a_5388)) * k_5391, yy_5390, (Js.sin(a_5388)) * k_5391));
}
}
return Js.SEGUE;
    }

    private Object f_7576_2(final Q7576 q7576) {

{
final Arr l8880 = q7576.S_5381;
for (int i8880 = 0; i8880 < l8880.n; i8880++) {
final V3 s_5392 = (V3) (l8880.a[i8880]);
final V3 u_5393 = ((this.v_7572(0., 0., 0.)).crossVectors(((Math.abs(s_5392.y)) > 0.9) ? (this.v_7572(1., 0., 0.)) : (this.v_7572(0., 1., 0.)), s_5392)).normalize();
final V3 w_5394 = (this.v_7572(0., 0., 0.)).crossVectors(s_5392, u_5393);
final double E_5395 = 0.22;
final Js.RO<Arr> p_5396 = new Js.RO<Arr>(new Arr(new Arr((Object) (-E_5395), (Object) (-E_5395)), new Arr((Object) (E_5395), (Object) (-E_5395)), new Arr((Object) (E_5395), (Object) (E_5395)), new Arr((Object) (-E_5395), (Object) (E_5395))));
{
final Arr l8881 = q7576.S_5381;
for (int i8881 = 0; i8881 < l8881.n; i8881++) {
final V3 q_5397 = (V3) (l8881.a[i8881]);
if (((Js.eq(q_5397, s_5392)) || ((q_5397.distanceTo(s_5392)) > 0.7))) {
continue;
}
final V3 d_5398 = (q_5397.clone()).sub(s_5392);
final double c0_5399 = d_5398.dot(s_5392);
final double cu_5400 = d_5398.dot(u_5393);
final double cw_5401 = d_5398.dot(w_5394);
final Tudo.Ld_Arr l_5402 = (a_5403) -> {
return (c0_5399 + ((Js.n(a_5403.get(0.))) * cu_5400)) + ((Js.n(a_5403.get(1.))) * cw_5401);
};
final Arr o_5404 = new Arr();
{
double i_5405 = 0.;
for (; (i_5405 < ((double) p_5396.v.n)); i_5405 = i_5405 + 1.) {
final Arr a_5406 = (Arr) (p_5396.v.get(i_5405));
final Arr b_5407 = (Arr) (p_5396.v.get((i_5405 + 1.) % ((double) p_5396.v.n)));
final double la_5408 = l_5402.c(a_5406);
final double lb_5409 = l_5402.c(b_5407);
if ((la_5408 <= 0.)) {
o_5404.push(a_5406);
}
if ((((la_5408 < 0.) && (lb_5409 > 0.)) || ((la_5408 > 0.) && (lb_5409 < 0.)))) {
final double k_5410 = la_5408 / (la_5408 - lb_5409);
o_5404.push(new Arr((Object) ((Js.n(a_5406.get(0.))) + ((((Js.n(b_5407.get(0.))) - (Js.n(a_5406.get(0.))))) * k_5410)), (Object) ((Js.n(a_5406.get(1.))) + ((((Js.n(b_5407.get(1.))) - (Js.n(a_5406.get(1.))))) * k_5410))));
}
}
}
p_5396.v = o_5404;
if (!((Js.b((double) p_5396.v.n)))) {
break;
}
}
}
if ((((double) p_5396.v.n) < 3.)) {
continue;
}
final Tudo.LV3_Arr pt_5411 = (a_5412) -> {
return ((s_5392.clone()).addScaledVector(u_5393, Js.n(a_5412.get(0.)))).addScaledVector(w_5394, Js.n(a_5412.get(1.)));
};
final V3 cx_5413 = pt_5411.c((new Arr((Object) (0.), (Object) (1.))).map(((Fn) (eu7581, a7581) -> {
final Object i_5414 = Js.arg(a7581, 0);
return (Object) ((Js.n(p_5396.v.reduce(((Fn) (eu7582, a7582) -> {
final Object t_5415 = Js.arg(a7582, 0);
final Object a_5416 = Js.arg(a7582, 1);
return Js.soma(t_5415, (Object) (Js.n(Js.get(a_5416, i_5414))));
}), (Object) (0.)))) / ((double) p_5396.v.n));
})));
final Arr rs_5417 = new Arr((Object) (Js.n(Js.ch(q7576.r_5379))), (Object) (Js.n(Js.ch(q7576.r_5379))), (Object) (Js.n(Js.ch(q7576.r_5379))));
final Tudo.LN_V3_d poe_5418 = (q_5419, k_5420) -> {
q7576.pos_5382.push((Object) (q_5419.x), (Object) (q_5419.y), (Object) (q_5419.z));
q7576.C_5383.push((Object) (cx_5413.x), (Object) (cx_5413.y), (Object) (cx_5413.z));
q7576.R_5384.push(Js.junta(Js.esp(rs_5417)));
q7576.e_5385.push((Object) (k_5420));
return null;
};
p_5396.v.forEach(((Fn) (eu7584, a7584) -> {
final Object a_5421 = Js.arg(a7584, 0);
final Object i_5422 = Js.arg(a7584, 1);
poe_5418.c(cx_5413, 1.);
poe_5418.c(pt_5411.c((Arr) (a_5421)), 0.);
poe_5418.c(pt_5411.c((Arr) (p_5396.v.get((Js.n((Js.soma(i_5422, (Object) (1.))))) % ((double) p_5396.v.n)))), 0.);
return null;
}));
}
}
return Js.SEGUE;
    }

    private Object f_7576_3(final Q7576 q7576) {

q7576.g_5423 = new Geo();
{
final Arr l8882 = new Arr(new Arr("position", q7576.pos_5382, (Object) (3.)), new Arr("aC", q7576.C_5383, (Object) (3.)), new Arr("aR", q7576.R_5384, (Object) (3.)), new Arr("aE", q7576.e_5385, (Object) (1.)));
for (int i8882 = 0; i8882 < l8882.n; i8882++) {
final Object d8883 = l8882.a[i8882];
final String k_5424 = (String) (Js.get(d8883, 0.));
final Arr A_5425 = (Arr) (Js.get(d8883, 1.));
final double m_5426 = Js.n(Js.get(d8883, 2.));
q7576.g_5423.setAttribute(k_5424, At.f32(A_5425, m_5426));
}
}
Js.nada((Jo) (p23.p(q7576.eu_, new Jo(F2, new Jo(F1, this.v_7572(0., 0., 0.)), new Jo(F1, (Object) (0.)), new Jo(F1, (Object) (1.)), new Jo(F1, (Object) (0.8)), new Jo(F1, (Object) (0.))))));
Js.nada((Mesh) (p25.p(q7576.eu_, this.m_palco.bota_7132(q7576.g_5423, this.m_fx.mat_7109(new Jo().com("vertexShader", this.VID_V_5375).com("fragmentShader", this.VID_F_5376).com("uniforms", (Jo) (p24.g(q7576.eu_))).com("side", (Object) (Tc.DoubleSide)).copiaDe(this.m_palco.ALFA_966)), (Object) (8.), (Object) null))));
return Js.SEGUE;
    }

    private void inicio0() {
{
this.Z_5357 = this.m_golpes_glsl.G_1194;
}
{
this.BOLA_V_5364 = ((String) (p3.g(this.Z_5357))) + ("uniform vec3 uPb; uniform float uKb,uRb; out vec3 vD,vW; void main(){ vec3 d=normalize(position); float n=gn(d*1.9+vec3(0.,-uKb*.8,0.)), m=gn(d*4.6+vec3(0.,-uKb*1.5,3.)); float r=uRb*(1.+.20*n+.08*m); vD=d; vW=uPb+d*r*vec3(1.,1.+.10*ss(.4,2.,uKb),1.); gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }");
}
{
this.BOLA_F_5365 = ((String) (p4.g(this.Z_5357))) + ("in vec3 vD,vW; uniform float uKb; out vec4 o; void main(){ vec3 n=normalize(cross(dFdx(vW),dFdy(vW))+1e-9), rd=normalize(vW-uCam); float q=abs(dot(normalize(mix(n*sign(dot(n,vD)+1e-5),vD,.5)),rd)); vec3 p=(floor(vD*96.)+.5)/96.;\n float a1=gn(p*2.3+vec3(0.,-uKb*.7,0.)), a2=gn(p*5.4+vec3(a1*.9,-uKb*1.1,4.)), a3=gn(p*9.+vec3(2.,-uKb*1.6,a1)); float v1=pow(max(1.-abs(a2)*3.6,0.),3.), v2=pow(max(1.-abs(a3)*3.2,0.),3.);\n float k=uKb/2.1, frio=ss(.02,.55,k), placa=ss(-.02,.16,a1*.8+a2*.55-.30+.72*frio), veio=max(v1,.6*v2);\n float h=mix(.96,.33,ss(0.,.10,k))+.18*a1+.16*a2+.10*a3+.34*v1+.06*q; vec3 c=en(h); c=mix(c,TINTA*1.5+en(.22)*(.25+.75*pow(1.-q,2.))*.55,placa); c+=en(.86)*veio*placa*(1.-.55*ss(.5,1.,k));\n float fura=a1*.55+a2*.5+a3*.18+.78-1.75*ss(.16,1.,k)+.12*vD.y; if(fura<0.) discard; c+=en(.95)*ss(.10,0.,fura)*ss(.16,.22,k)*(1.-.5*k);\n float a=mix(.93,.80,frio)*ss(1.,6.,length(vW-uCam))*ss(1.,.9,k); o=vec4(c*a,a); }");
}
{
this.Bola_5366 = new Classe(null)
.faz(((Fn) (eu7571, a7571) -> {
final Object P_5367 = Js.arg(a7571, 0);
final Geo g_5368 = Geo.esfera(1., 128., 80.);
Js.nada((Jo) (p5.p(eu7571, new Jo(F0, new Jo(F1, this.v_7572(0., 0., 0.)), new Jo(F1, (Object) (0.)), new Jo(F1, (Object) (1.))))));
Js.nada((Arr) (p7.p(eu7571, (new Arr(new Arr((Object) (Tc.BackSide), (Object) (2.)), new Arr((Object) (Tc.FrontSide), (Object) (3.)))).map(((Fn) (eu7573, a7573) -> {
final Object a7573_0 = Js.arg(a7573, 0);
final double side_5369 = Js.n(Js.get(a7573_0, 0.));
final double o_5370 = Js.n(Js.get(a7573_0, 1.));
return this.m_palco.bota_7132(g_5368, this.m_fx.mat_7109(new Jo().com("vertexShader", this.BOLA_V_5364).com("fragmentShader", this.BOLA_F_5365).com("uniforms", (Jo) (p6.g(eu7571))).copiaDe(this.m_palco.ALFA_966).com("side", (Object) (side_5369)).com("depthWrite", (Object) (true))), (Object) (o_5370), (Object) null);
})))));
return null;
}))
.m("em", ((Fn) (eu7574, a7574) -> {
final Object k_5371 = Js.arg(a7574, 0);
final Object o_5372 = Js.arg(a7574, 1);
final boolean on_5373 = ((Js.n(k_5371)) > 0.) && ((Js.n(k_5371)) < 2.1);
Js.nada(((Arr) (p8.g(eu7574))).forEach(((Fn) (eu7575, a7575) -> {
final Object m_5374 = Js.arg(a7575, 0);
return (Object) (Js.b(p9.p(m_5374, (Object) (on_5373))));
})));
if (!(on_5373)) {
return null;
}
p12.p((Jo) (p11.g((Jo) (p10.g(eu7574)))), k_5371);
Js.nada(((V3) (p15.g((Jo) (p14.g((Jo) (p13.g(eu7574))))))).copy((V3) (p16.g(o_5372))));
p20.pd((Jo) (p18.g((Jo) (p17.g(eu7574)))), p19.d(o_5372));
return null;
}));
}
    }

    private void inicio1() {
{
this.VID_V_5375 = ((String) (p21.g(this.Z_5357))) + ("in vec3 aC,aR; in float aE; uniform vec3 uPb; uniform float uQ,uRb; out vec3 vW,vL; out float vE; flat out vec3 vI; vec3 gira(vec3 p, vec3 e, float a){ float c=cos(a), s=sin(a); return p*c+cross(e,p)*s+e*dot(e,p)*(1.-c); }\nvoid main(){ float q=max(uQ-aR.x*.10,0.), t=1.-ss(1.2+1.1*aR.y,2.2+1.2*aR.y,q); vec3 L=(position-aC)*uRb; L=gira(L,normalize(aR*2.-1.+.01),q*(1.2+4.*aR.z)*(aR.y>.5?1.:-1.)); vec3 P=aC*(uRb+(18.+46.*aR.y)*(1.-exp(-q*1.9))); P.y+=q*(5.+9.*aR.z)-9.5*q*q; P+=uPb; if(q>0.) P.y=max(P.y,.4); vL=L; vE=aE; vI=vec3(q,aR.x,aR.y); vW=P+L*t*(1.-.14*ss(0.,.2,q)); gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }");
}
{
this.VID_F_5376 = ((String) (p22.g(this.Z_5357))) + ("in vec3 vW,vL; in float vE; flat in vec3 vI; uniform float uF,uRa; out vec4 o; void main(){ vec3 rd=normalize(vW-uCam), n=normalize(cross(dFdx(vW),dFdy(vW))+1e-9); float fz=pow(clamp(1.-abs(dot(rd,n)),0.,1.),2.); vec3 R=reflect(rd,n); float br=ss(.55,.95,sin(dot(R,vec3(7.,11.,5.))+vI.y*6.)), w=fwidth(vE), fio=ss(.022+w,.008,vE), tr=ss(.075+w,.01,vE)*uRa;\n float h=.26+.30*fz+.34*br+.62*max(fio*uRa,tr), a=.07+.26*fz+.24*br*(.4+.6*vI.z)+.80*max(fio*(.25+.75*uRa),tr*.7); a=clamp(a,0.,.95)*uF*ss(2.,9.,length(vW-uCam)); o=vec4(en(h)*a,a*.85); }");
}
    }

    private void inicio2() {
{
this.Vidro_5377 = new Classe(null)
.faz(((Fn) (eu7576, a7576) -> {
final Q7576 q7576 = new Q7576();
q7576.eu_ = eu7576;
q7576.P_5378 = Js.arg(a7576, 0);
q7576.r_5379 = Js.arg(a7576, 1);
q7576.n_5380 = Js.arg(a7576, 2);
this.f_7576_1(q7576);
this.f_7576_2(q7576);
this.f_7576_3(q7576);
return null;
}))
.m("em", ((Fn) (eu7587, a7587) -> {
final Object o_5427 = Js.arg(a7587, 0);
Js.nada(((Mesh) (p26.g(eu7587))).visible = (!(!((Js.b(o_5427))))) && ((p27.d(o_5427)) < 3.5));
if (!((((Mesh) (p28.g(eu7587))).visible))) {
return null;
}
final Jo q_5428 = (Jo) (p29.g(eu7587));
Js.nada(((V3) (p31.g((Jo) (p30.g(q_5428))))).copy((V3) (p32.g(o_5427))));
p35.pd((Jo) (p33.g(q_5428)), p34.d(o_5427));
p38.pd((Jo) (p36.g(q_5428)), p37.d(o_5427));
p41.pd((Jo) (p39.g(q_5428)), p40.d(o_5427));
return null;
}));
}
{
this.Estouro_5429 = new Jo(F3, this.Bola_5366, this.Vidro_5377);
}
    }
}
