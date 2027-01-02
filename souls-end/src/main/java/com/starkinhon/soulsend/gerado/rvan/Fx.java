// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.rvan;

import com.starkinhon.poderes.teatro.*;

@SuppressWarnings({"unused", "RedundantCast", "unchecked"})
public final class Fx {
    Mundo m_mundo;
    private static final Ps p1 = new Ps("asfalto");
    private static final Ps p2 = new Ps("faixaB");
    private static final Ps p3 = new Ps("vidroA");
    private static final Ps p4 = new Ps("janela");
    private static final Ps p5 = new Ps("janela2");
    private static final Ps p6 = new Ps("vidroE");
    private static final Ps p7 = new Ps("vidro");
    private static final Ps p8 = new Ps("agua");
    private static final Ps p9 = new Ps("vidro");
    private static final Ps p10 = new Ps("vertexShader");
    private static final Ps p11 = new Ps("fragmentShader");
    private static final Ps p12 = new Ps("fragmentShader");
    private static final Ps p13 = new Ps("uniforms");
    private static final Ps p14 = new Ps("unpackAlignment");
    private static final Forma F0 = Forma.de("uT", "uTx", "uN3", "uAlt", "uCam", "uBola", "uBr", "uLuz", "uAlc", "uCorL", "uDark", "uRedem", "uImp", "uFrente", "uQuando", "uOnda", "uOndaF", "uBrasa", "uR", "uFog", "uBuraco", "uVento", "uCalor", "uGoku", "uForma", "uEixo", "uEsc", "uRaso", "uRacha", "uRachaF", "uAmb", "uFogD", "uFogE", "uDes", "uTinge", "uCinza", "uBola2", "uCorL2", "uLuz2", "uAlc2", "uSomb", "uSombD", "uSombF", "uOndaC", "uQ1", "uQ2", "uTreme", "uOuro", "uAceso", "uFio", "uEsf", "uBur", "uMapa", "uRuas", "uJanF", "uJan", "uRim", "uOla", "uFis", "uFisA", "uEscama", "uPoca", "uQuei", "uQueiD", "uFuli", "uNoite", "uCega", "uRai", "uRaiA", "uRaiN", "uMist", "uRnC", "uRnD", "uRnN", "uSegunda", "uOlaD", "uSelo", "uSeloF", "uPlaca");
    private static final Forma F1 = Forma.de("value");
    private static final Forma F2 = Forma.de("length");
    private static final Forma F3 = Forma.de("FIMCOR", "fimcor", "DIVIDE", "firme", "U", "mat", "ruido3", "G3", "MUNDO_V", "MUNDO_F", "GENTE_V", "GENTE_F", "MATO_V", "MATO_F", "BLOCO_V", "BLOCO_F", "CEU_V", "ceu", "TELA_V", "volume", "volumeCru", "RUIDO", "COMUM", "LUZ", "DESCE", "SOBE", "SAI", "MIST");
    Jo M_467;
    Jo U_504;
    String COMUM_506;
    String LUZ_507;
    String RUIDO_508;
    String COR_513;
    String MUNDO_F_530;
    String GENTE_F_531;
    String MATO_F_532;
    String BLOCO_F_533;
    String OLA_552;
    String MUNDO_V_553;
    String GENTE_V_554;
    String MATO_V_555;
    String BLOCO_V_556;
    String CEU_V_557;
    String TELA_V_564;
    String DESCE_569;
    String SOBE_570;
    String SAI_571;
    String MIST_572;
    String DIVIDE_573;
    Jo Fx_574;

    void liga(Tudo t) {
        m_mundo = t.mundo;
    }
    void inicia() {
        inicio0();
        inicio1();
        inicio2();
        inicio3();
        inicio4();
        inicio5();
        inicio6();
        inicio7();
        inicio8();
        inicio9();
        inicio10();
        inicio11();
        inicio12();
    }

    private static final class Q4427 {
        Object eu_;
        double n_470;
        double c_471;
        Num.U8 d_472;
        Fn r_473;
        Arr g_474;
        Fn f_478;
        Arr pr_480;
        double o_484;
        Tex t_503;
    }

    Arr fimcor_4424(Arr c_540) {
final double m_541 = Js.maxDe(Js.junta(Js.esp(c_540)));
final double n_542 = Js.minDe(Js.junta(Js.esp(c_540)));
if ((m_541 < 0.00001)) {
return Js.from(c_540);
}
final double s_543 = (m_541 - n_542) / m_541;
final double a_544 = this.degrau_4942(0.03, 0.5, s_543);
final double b_545 = this.degrau_4942(0.5, 0.97, s_543);
final Arr t_546 = (new Arr((Object) (0.8), (Object) (1.06), (Object) (0.64))).map(((Fn) (eu4943, a4943) -> {
Object x_547 = Js.arg(a4943, 0);
final Object i_548 = Js.arg(a4943, 1);
x_547 = Js.soma(x_547, (Object) ((((Js.n(Js.get(new Arr((Object) (0.27), (Object) (1.), (Object) (0.21)), i_548))) - (Js.n(x_547)))) * a_544));
return Js.soma(x_547, (Object) ((((Js.n(Js.get(new Arr((Object) (0.04), (Object) (0.92), (Object) (0.052)), i_548))) - (Js.n(x_547)))) * b_545));
}));
return t_546.map(((Fn) (eu4944, a4944) -> {
final Object x_549 = Js.arg(a4944, 0);
return (Object) (((Js.n(x_549)) * m_541) * 0.92);
}));
    }

    Jo firme_4425(Jo o_512) {
return (new Jo().copiaDe(o_512).com("vertexShader", this.seguro_4945((String) (p10.g(o_512)))).com("fragmentShader", this.seguro_4945((String) (p11.g(o_512)))));
    }

    Mat mat_4426(Jo o_551) {
Object Ot0 = null;
return new Mat(new Jo().com("glslVersion", Tc.GLSL3).copiaDe(this.firme_4425(new Jo().copiaDe(o_551).com("fragmentShader", this.veste_4946((String) (p12.g(o_551)))))).com("uniforms", new Jo().copiaDe(this.U_504).copiaDe((((Ot0 = (Jo) (p13.g(o_551)))) != null ? ((Jo) (Ot0)) : (new Jo())))));
    }

    Tex ruido3_4427() {
final Q4427 q4427 = new Q4427();
q4427.eu_ = null;
this.ruido3_4427_1(q4427);
return (Tex) (this.ruido3_4427_2(q4427));
    }

    String ceu_4428(String corpo_559, Object decl_560p) {
final String decl_560 = decl_560p == null ? ("") : ((String) (decl_560p));
return (String) (Js.texto(this.ceuDele_4952(corpo_559, decl_560 + this.COR_513), "replace", new Object[]{"s=mix(s,f*mix(", "s=mix(s,fimceu(f)*mix("}));
    }

    String volume_4429(String corpo_566) {
return this.COMUM_506 + ("uniform sampler2D uProf; uniform mat4 uIP,uIV; uniform vec4 uVS; uniform float uPiso; uniform int uPassos; in vec2 vT; out vec4 o;\nvec4 nz(vec3 p){ return texture(uN3,p); }\n" + corpo_566 + "\nvoid main(){ vec4 a=uIP*vec4(vT*2.-1.,1.,1.); vec3 rd=normalize(mat3(uIV)*(a.xyz/a.w)); float z=texture(uProf,vT).r; vec4 v=uIP*vec4(vT*2.-1.,z*2.-1.,1.); vec3 wp=(uIV*vec4(v.xyz/v.w,1.)).xyz; float cena=z>=1.?1e4:length(wp-uCam);\n vec3 oc=uCam-uVS.xyz; float b=dot(oc,rd), c=dot(oc,oc)-uVS.w*uVS.w, h=b*b-c; o=vec4(0.); if(h<0.) return; h=sqrt(h); float t0=max(-b-h,0.), t1=min(-b+h,cena); if(rd.y<0.) t1=min(t1,(uCam.y-uPiso)/-rd.y); if(rd.y>0.&&uCam.y<uPiso) t0=max(t0,(uPiso-uCam.y)/rd.y); if(t1<=t0) return;\n " + ((Js.b(Js.texto(corpo_566, "includes", new Object[]{"void recorta("}))) ? ("recorta(rd,t0,t1); if(t1<=t0) return;") : ("")) + " float dt=(t1-t0)/float(uPassos), t=t0+dt*fract(52.98*fract(dot(gl_FragCoord.xy,vec2(.0671,.00584)))); float T=1.; vec3 acc=vec3(0.);\n " + ((Js.b(Js.texto(corpo_566, "includes", new Object[]{"void recorta("}))) ? ("float gz=fract(52.98*fract(dot(gl_FragCoord.xy,vec2(.0671,.00584)))), Lz=t1-t0;") : ("")) + " for(int i=0;i<110;i++){ if(i>=uPassos||T<.03) break; " + ((Js.b(Js.texto(corpo_566, "includes", new Object[]{"void recorta("}))) ? ("float sz=(float(i)+gz)/float(uPassos); t=t0+Lz*pow(sz,1.7); dt=Lz*1.7*pow(sz,.7)/float(uPassos);") : ("")) + " float D=0.; vec3 C=vec3(0.); ponto(uCam+rd*t,t,D,C); t+=dt; if(D>.0004){ float al=1.-exp(-D*dt); acc+=T*al*C; T*=1.-al; } }\n acc*=mix(vec3(1.),vec3(.26,.30,.44),uNoite); o=vec4(acc,1.-T); o=vec4(mix(o.rgb,vec3(dot(o.rgb,vec3(.3,.55,.15))),uCinza),o.a); }");
    }

    String volumeCru_4430(Object corpo_568) {
return ((this.COMUM_506 + ("uniform sampler2D uProf; uniform mat4 uIP,uIV; uniform vec4 uVS; uniform float uPiso; uniform int uPassos; in vec2 vT; out vec4 o;\n")) + this.RUIDO_508) + ("float raio(out vec3 rd){ vec4 a=uIP*vec4(vT*2.-1.,1.,1.); rd=normalize(mat3(uIV)*(a.xyz/a.w)); float z=texture(uProf,vT).r; if(z>=1.) return 1e4; vec4 v=uIP*vec4(vT*2.-1.,z*2.-1.,1.); return length((uIV*vec4(v.xyz/v.w,1.)).xyz-uCam); }\nfloat grao(){ return fract(52.98*fract(dot(gl_FragCoord.xy,vec2(.0671,.00584)))); }\nvoid sai(vec3 acc, float T){ o=vec4(mix(acc,vec3(dot(acc,vec3(.3,.55,.15))),uCinza),1.-T); }\n" + Js.s(corpo_568));
    }

    double degrau_4942(double a_536, double b_537, double x_538) {
x_538 = Math.min(1., Math.max(0., (x_538 - a_536) / (b_537 - a_536)));
return (x_538 * x_538) * ((3. - (2. * x_538)));
    }

    String seguro_4945(String s_510) {
return ("float pot(float a,float b){ return pow(max(abs(a),1e-7),b); } vec2 pot(vec2 a,vec2 b){ return pow(max(abs(a),1e-7),b); } vec3 pot(vec3 a,vec3 b){ return pow(max(abs(a),1e-7),b); }\nvec3 limpa(vec3 c){ return vec3(isnan(c.r)||isinf(c.r)?0.:c.r,isnan(c.g)||isinf(c.g)?0.:c.g,isnan(c.b)||isinf(c.b)?0.:c.b); }\n") + ((String) (Js.texto(s_510, "replace", new Object[]{Js.re("\\bpow\\(", "g"), "pot("})));
    }

    String veste_4946(String f_529) {
if (((((new Arr(this.MUNDO_F_530, this.GENTE_F_531, this.MATO_F_532, this.BLOCO_F_533)).includes(f_529)) || (Js.b(Js.texto(f_529, "includes", new Object[]{"TINTA"})))) || (Js.b(Js.texto(f_529, "includes", new Object[]{"fimcor("}))))) {
return f_529;
}
if (((Js.b(Js.texto(f_529, "includes", new Object[]{"uCena"}))) || (Js.b(Js.texto(f_529, "includes", new Object[]{"vec3 gCena"}))))) {
return f_529;
}
final String fun_534 = (Js.b(Js.texto(f_529, "includes", new Object[]{"uPassos"}))) ? ("o.rgb=fimfum(o.rgb,o.a);") : (((this.vezes_5248(f_529, "terra(")) > 1.) ? ("") : (((this.vezes_5248(f_529, "ilumina(")) > 1.) ? ("o.rgb=fimaco(o.rgb);") : ("o.rgb=fimcor(o.rgb);")));
if (!((Js.b(fun_534)))) {
return f_529;
}
return (this.ultimo_5249(this.junto_5250(f_529, this.COR_513), "void main(", "void mainDele(")) + ("\nvoid main(){ mainDele(); " + fun_534 + " }");
    }

    String ceuDele_4952(String corpo_562, String decl_563) {
Object Ot0 = null;
return Js.b((Ot0 = (corpo_562 = (String) (Js.texto((String) (Js.texto(corpo_562, "replaceAll", new Object[]{"vec3(1.),bloco(", "nuv(),bloco("})), "replaceAll", new Object[]{"vec3(1.,.97,.82),solQ", "astro(),solQ"}))))) ? ((this.COMUM_506 + decl_563) + ("in vec3 vD; out vec4 o;\nvec2 plano(vec3 d, float h){ return uCam.xz+d.xz*((h-uCam.y)/max(d.y,.012)); }\nfloat some(vec3 d, float h){ return ss(560.,150.,(h-uCam.y)/max(d.y,.012))*ss(.02,.1,d.y); }\nfloat bloco(vec2 c){ vec2 ce=floor((c+vec2(uT*1.2,0.))/11.); return ss(.53,.535,texture(uN3,vec3(ce*.036,.37)).r)*.8; }\nvec3 nuv(){ return mix(vec3(1.),vec3(.10,.12,.19),uNoite); } vec3 astro(){ return mix(vec3(1.,.97,.82),vec3(.88,.92,1.),uNoite); }\n// estrelas quadradas como as do jogo: uma por casa, em casas sorteadas de um cubo em volta\nfloat estrelas(vec3 d){ vec3 a=abs(d); float m=max(a.x,max(a.y,a.z)); vec3 q=d/m; vec2 u=a.x==m?q.yz:a.y==m?q.xz:q.xy; float l=a.x==m?1.+step(0.,d.x):a.y==m?3.+step(0.,d.y):5.+step(0.,d.z); vec2 g=u*34., c=floor(g), f=g-c; float h=h1(vec3(c+60.,l*7.)); if(h<.86) return 0.; vec2 o=.25+.5*vec2(h1(vec3(c+9.,l)),h1(vec3(c+31.,l+4.))); float t=.045+.07*fract(h*91.), k=.6+.4*sin(uT*(1.+3.*fract(h*37.))+h*400.); return max(abs(f.x-o.x),abs(f.y-o.y))<t?(.35+.65*fract(h*53.))*k:0.; }\nvec3 azul(vec3 d){ vec3 s=mix(uFogD,vec3(.44,.64,.98),pow(max(d.y,0.),.55)); if(uNoite<.01) return s; return mix(s,mix(vec3(.045,.06,.12),vec3(.006,.009,.026),pow(max(d.y,0.),.5))+estrelas(d)*ss(.0,.22,d.y),uNoite); }\nfloat solQ(vec3 d){ vec3 sol=normalize(vec3(-.62,.62,-.35)), sx=normalize(cross(sol,vec3(0.,1.,0.))),sy=cross(sx,sol); vec2 sp=vec2(dot(d,sx),dot(d,sy)); return dot(d,sol)>0.&&max(abs(sp.x),abs(sp.y))<.055?1.:0.; }\nfloat fb(vec3 p){ return texture(uN3,p).r*.55+texture(uN3,p*2.1+.3).g*.3+texture(uN3,p*4.3+.6).b*.15; }\nvec3 brilho(vec3 d){ if(uTinge>.5) return vec3(0.); float g=max(dot(d,normalize(uBola-uCam)),0.), k=max(dot(d,normalize(uBola2-uCam)),0.); return uCorL*uLuz*(.1+.25*uDark)*(pow(g,7.)*.42+pow(g,60.)*.5)+uCorL2*uLuz2*(.1+.25*uDark)*(pow(k,7.)*.42+pow(k,60.)*.5); }\nvoid main(){ vec3 d=normalize(vD); vec3 s; " + corpo_562 + " s=mix(s,vec3(dot(s,vec3(.3,.55,.15)))*vec3(.95,.94,1.),uCinza); o=vec4(s,1.); }")) : ((String) (Ot0));
    }

    double vezes_5248(String s_515, String k_516) {
return ((double) ((Arr) (Js.texto(s_515, "split", new Object[]{k_516}))).n) - 1.;
    }

    String ultimo_5249(String s_518, String a_519, String b_520) {
final double i_521 = Js.n(Js.texto(s_518, "lastIndexOf", new Object[]{a_519}));
return (i_521 < 0.) ? s_518 : ((((String) (Js.texto(s_518, "slice", new Object[]{(Object) (0.), (Object) (i_521)}))) + b_520) + ((String) (Js.texto(s_518, "slice", new Object[]{(Object) (i_521 + ((double) a_519.length()))}))));
    }

    String junto_5250(String s_523, String extra_524) {
final double i_525 = Js.n(Js.texto(s_523, "search", new Object[]{Js.re("\\bvec3 |\\bfloat |\\buniform |\\bin ", "")}));
final double k_526 = Js.n(Js.texto(s_523, "lastIndexOf", new Object[]{"precision ", (Object) (i_525)}));
final double j_527 = (k_526 >= 0.) ? ((Js.n(Js.texto(s_523, "indexOf", new Object[]{";", (Object) (k_526)}))) + 1.) : i_525;
return ((((String) (Js.texto(s_523, "slice", new Object[]{(Object) (0.), (Object) (Math.max(j_527, 0.))}))) + ("\n")) + extra_524) + ((String) (Js.texto(s_523, "slice", new Object[]{(Object) (Math.max(j_527, 0.))})));
    }

    private Object ruido3_4427_1(final Q4427 q4427) {

q4427.n_470 = 48.;
q4427.c_471 = 8.;
q4427.d_472 = new Num.U8((Object) (((q4427.n_470 * q4427.n_470) * q4427.n_470) * 4.));
q4427.r_473 = this.m_mundo.semente_4385((Object) (4242.));
q4427.g_474 = (new Arr((Object) (0.), (Object) (1.), (Object) (2.), (Object) (3.))).map(((Fn) (eu4947, a4947) -> {
return Js.from(new Jo(F2, (Object) ((q4427.c_471 * q4427.c_471) * q4427.c_471)), ((Fn) (eu4948, a4948) -> {
final double y_475 = ((Js.n(Js.ch(q4427.r_473))) * 2.) - 1.;
final double a_476 = (Js.n(Js.ch(q4427.r_473))) * 6.283;
final double s_477 = Math.sqrt(1. - (y_475 * y_475));
return new Arr((Object) ((Js.cos(a_476)) * s_477), (Object) (y_475), (Object) ((Js.sin(a_476)) * s_477));
}));
}));
q4427.f_478 = ((Fn) (eu4949, a4949) -> {
final Object u_479 = Js.arg(a4949, 0);
return (Object) ((((Js.n(u_479)) * (Js.n(u_479))) * (Js.n(u_479))) * ((((Js.n(u_479)) * ((((Js.n(u_479)) * 6.) - 15.))) + 10.)));
});
q4427.pr_480 = new Arr();
{
double i_481 = 0.;
for (; (i_481 < q4427.n_470); i_481 = i_481 + 1.) {
final double x_482 = (i_481 * q4427.c_471) / q4427.n_470;
final double a_483 = Math.floor(x_482);
q4427.pr_480.push(new Arr((Object) (a_483), (Object) ((a_483 + 1.) % q4427.c_471), (Object) (x_482 - a_483), Js.ch(q4427.f_478, (Object) (x_482 - a_483))));
}
}
q4427.o_484 = 0.;
{
double k_485 = 0.;
for (; (k_485 < q4427.n_470); k_485 = k_485 + 1.) {
{
double j_486 = 0.;
for (; (j_486 < q4427.n_470); j_486 = j_486 + 1.) {
{
double i_487 = 0.;
for (; (i_487 < q4427.n_470); i_487 = i_487 + 1.) {
final Object X_488 = q4427.pr_480.get(i_487);
final Object Y_489 = q4427.pr_480.get(j_486);
final Object Z_490 = q4427.pr_480.get(k_485);
{
double q_491 = 0.;
for (; (q_491 < 4.); q_491 = q_491 + 1.) {
final Object q0_492 = q4427.g_474.get(q_491);
final Tudo.Ld_O_O_O v_493 = (a_494, b_495, e_496) -> {
final Object h_497 = Js.get(q0_492, Js.soma(Js.get(X_488, a_494), (Object) (q4427.c_471 * (Js.n((Js.soma(Js.get(Y_489, b_495), (Object) (q4427.c_471 * (Js.n(Js.get(Z_490, e_496)))))))))));
return (((Js.n(Js.get(h_497, 0.))) * (((Js.n(Js.get(X_488, 2.))) - (Js.n(a_494))))) + ((Js.n(Js.get(h_497, 1.))) * (((Js.n(Js.get(Y_489, 2.))) - (Js.n(b_495)))))) + ((Js.n(Js.get(h_497, 2.))) * (((Js.n(Js.get(Z_490, 2.))) - (Js.n(e_496)))));
};
final Tudo.LO_O_O_O l_498 = (a_499, b_500, u_501) -> {
return Js.soma(a_499, (Object) ((((Js.n(b_500)) - (Js.n(a_499)))) * (Js.n(u_501))));
};
final Object w_502 = l_498.c(l_498.c(l_498.c((Object) (v_493.c((Object) (0.), (Object) (0.), (Object) (0.))), (Object) (v_493.c((Object) (1.), (Object) (0.), (Object) (0.))), Js.get(X_488, 3.)), l_498.c((Object) (v_493.c((Object) (0.), (Object) (1.), (Object) (0.))), (Object) (v_493.c((Object) (1.), (Object) (1.), (Object) (0.))), Js.get(X_488, 3.)), Js.get(Y_489, 3.)), l_498.c(l_498.c((Object) (v_493.c((Object) (0.), (Object) (0.), (Object) (1.))), (Object) (v_493.c((Object) (1.), (Object) (0.), (Object) (1.))), Js.get(X_488, 3.)), l_498.c((Object) (v_493.c((Object) (0.), (Object) (1.), (Object) (1.))), (Object) (v_493.c((Object) (1.), (Object) (1.), (Object) (1.))), Js.get(X_488, 3.)), Js.get(Y_489, 3.)), Js.get(Z_490, 3.));
q4427.d_472.put((q4427.o_484 = q4427.o_484 + 1.) - 1, Math.max(0., Math.min(255., 127.5 + ((Js.n(w_502)) * 165.))));
}
}
}
}
}
}
}
}
q4427.t_503 = Tex.dados3(q4427.d_472, q4427.n_470, q4427.n_470, q4427.n_470);
q4427.t_503.format = Tc.RGBAFormat;
return Js.SEGUE;
    }

    private Object ruido3_4427_2(final Q4427 q4427) {

q4427.t_503.type = Tc.UnsignedByteType;
q4427.t_503.minFilter = q4427.t_503.magFilter = Tc.LinearFilter;
q4427.t_503.wrapS = q4427.t_503.wrapT = q4427.t_503.wrapR = Tc.RepeatWrapping;
p14.pd(q4427.t_503, 4.);
q4427.t_503.needsUpdate = true;
return (Object) (q4427.t_503);

    }

    private void inicio0() {
{
this.M_467 = this.m_mundo.Mundo_166;
}
    }

    private void inicio1() {
{
this.U_504 = new Jo(F0, new Jo(F1, (Object) (0.)), new Jo(F1, (Object) null), new Jo(F1, (Object) null), new Jo(F1, (Object) null), new Jo(F1, new V3()), new Jo(F1, new V3(0., 18., 0.)), new Jo(F1, (Object) (1.)), new Jo(F1, (Object) (0.)), new Jo(F1, (Object) (30.)), new Jo(F1, new Co(0.29, 0.68, 1.)), new Jo(F1, (Object) (0.)), new Jo(F1, (Object) (0.)), new Jo(F1, new V3()), new Jo(F1, (Object) (-1.)), new Jo(F1, (Tex) (Js.ch(((Fn) (eu4419, a4419) -> {
final Tex x_505 = Tex.dados(new Num.F32(new Arr((Object) (999.))), 1., 1., Tc.RedFormat, Tc.FloatType);
x_505.needsUpdate = true;
return x_505;
})))), new Jo(F1, (Object) (-1.)), new Jo(F1, (Object) (0.)), new Jo(F1, (Object) (0.)), new Jo(F1, (Object) (15.)), new Jo(F1, new V2(74., 122.)), new Jo(F1, (Object) (-1.)), new Jo(F1, (Object) (0.)), new Jo(F1, new V2(0., 0.)), new Jo(F1, new V3()), new Jo(F1, (Object) (0.)), new Jo(F1, new V3(0., 0., 1.)), new Jo(F1, (Object) (0.8)), new Jo(F1, (Object) (-999.)), new Jo(F1, (Object) (0.)), new Jo(F1, (Object) (0.)), new Jo(F1, new Co(0.15, 0.225, 0.46)), new Jo(F1, new Co(0.72, 0.84, 0.98)), new Jo(F1, new Co(0.135, 0.17, 0.36)), new Jo(F1, (Object) (0.4)), new Jo(F1, (Object) (0.)), new Jo(F1, (Object) (0.)), new Jo(F1, new V3()), new Jo(F1, new Co(0.2, 0.4, 1.)), new Jo(F1, (Object) (0.)), new Jo(F1, (Object) (20.)), new Jo(F1, new V4(0., 0., 0., 1.)), new Jo(F1, new V3(0., -1., 0.)), new Jo(F1, (Object) (0.)), new Jo(F1, new Co(0.32, 0.8, 1.)), new Jo(F1, new Co(0.05, 0.24, 0.62)), new Jo(F1, new Co(0.5, 0.9, 1.)), new Jo(F1, (Object) (0.)), new Jo(F1, (Object) (0.)), new Jo(F1, (Object) (1.)), new Jo(F1, (Object) (0.)), new Jo(F1, (Object) (52.)), new Jo(F1, (Object) (0.)), new Jo(F1, new V4(-160., -120., 48., 320.)), new Jo(F1, new V4(0., 0., 0., 0.)), new Jo(F1, new V4(-999., 0., 0., 0.)), new Jo(F1, (Object) (1.)), new Jo(F1, (Object) (0.6)), new Jo(F1, new V3(0., 0., 6.)), new Jo(F1, new V2(0., 0.)), new Jo(F1, Js.from(new Jo(F2, (Object) (10.)), ((Fn) (eu4420, a4420) -> {
return new V2();
}))), new Jo(F1, new V2(0., 0.)), new Jo(F1, new V3(0., 0., 0.)), new Jo(F1, new V4(0., 0., 0., 0.)), new Jo(F1, new V4(0., 1., 0., 0.)), new Jo(F1, (Object) (0.)), new Jo(F1, (Object) (0.)), new Jo(F1, (Object) (0.)), new Jo(F1, Js.from(new Jo(F2, (Object) (8.)), ((Fn) (eu4421, a4421) -> {
return new V4();
}))), new Jo(F1, (Arr.vazia(8.)).fill((Object) (1.))), new Jo(F1, (Object) (0.)), new Jo(F1, (Object) (1.)), new Jo(F1, Js.from(new Jo(F2, (Object) (12.)), ((Fn) (eu4422, a4422) -> {
return new V4();
}))), new Jo(F1, Js.from(new Jo(F2, (Object) (12.)), ((Fn) (eu4423, a4423) -> {
return new V4();
}))), new Jo(F1, (Object) (0.)), new Jo(F1, (Object) (0.7)), new Jo(F1, new V3(0., 1., 0.)), new Jo(F1, new V4(0., 0., 14., 0.)), new Jo(F1, new V4(0., 0., 0., 0.)), new Jo(F1, new Co(0.8, 0.6, 1.06)));
}
    }

    private void inicio2() {
{
this.COMUM_506 = "precision highp float; precision highp sampler2DArray; precision highp sampler3D;\nuniform float uT,uBr,uLuz,uAlc,uDark,uRedem,uFrente,uOnda,uOndaF,uBrasa,uR,uBuraco,uVento; uniform vec3 uCam,uBola,uCorL,uImp,uGoku; uniform vec2 uFog; uniform sampler3D uN3; uniform sampler2D uAlt;\nuniform int uForma; uniform vec3 uEixo,uAmb,uFogD,uFogE,uBola2,uCorL2,uSombD,uOndaC,uQ1,uQ2; uniform vec4 uSomb; uniform float uRacha,uRachaF,uRaso,uEsc,uDes,uTinge,uCinza,uLuz2,uAlc2,uSombF,uTreme,uOuro;\nfloat h1(vec3 p){ p=fract(p*.1031); p+=dot(p,p.zyx+31.32); return fract((p.x+p.y)*p.z); }\nfloat ss(float a,float b,float x){ return smoothstep(a,b,x); }\nuniform vec4 uQuei,uQueiD; uniform float uFuli,uNoite,uCega,uMist; const vec3 LUAR=vec3(.25,.31,.50);\nfloat torra(vec2 p){ if(uQuei.w<.003) return 0.; vec2 v=p-uQuei.xy; float n=(texture(uN3,vec3(p*.055,.13)).r-.5)*7.+(texture(uN3,vec3(p*.21,.55)).g-.5)*3.4, s=dot(v,uQueiD.xy), l=abs(v.x*uQueiD.y-v.y*uQueiD.x), b=uQueiD.w>.5?length(v)-uQuei.z:max(l-.2-.50*max(s,0.),max(s-uQuei.z,1.2-s)); b+=n*ss(0.,9.,uQueiD.w>.5?uQuei.z:s); float k=ss(.6,-1.6,b); if(uFuli>.01) k=max(k,.66*ss(uFuli*(uQueiD.w>.5?1.:ss(-.5,9.,s))+.01,-.4,b+n*.5)); return k*uQuei.w; }\n// quando a frente do golpe chega neste bloco: 0 = bola abrindo, 1 = Decadência correndo pelo chão e subindo, 2 = ao longo do tiro\nuniform sampler2D uQuando; uniform vec4 uMapa; float frente(vec3 bl){ if(uForma==4){ float q=texelFetch(uQuando,clamp(ivec2(floor(bl.xz-uMapa.xy)),ivec2(0),textureSize(uQuando,0)-1),0).r; return q>900.?q:q+max(bl.y,0.)*.075+max(-bl.y-1.,0.)*.12+h1(bl)*.12; } if(uForma==3) return texelFetch(uQuando,clamp(ivec2(floor(bl.xz-uMapa.xy)),ivec2(0),textureSize(uQuando,0)-1),0).r; if(uForma==1){ float n=(texture(uN3,bl*.1125+.9).r-.5)*2.2, v=1.-abs(texture(uN3,bl*.0275+.4).g-.5)*2.4; return length(bl.xz-uImp.xz)*(.93+.2*n-.16*v*v)+max(bl.y-uImp.y,0.)*2.; } if(uForma==2) return dot(bl-uImp,uEixo)+h1(bl)*1.5; return length((vec3(bl.x,max(bl.y,uRaso),bl.z)-uImp)*vec3(1.,uEsc,1.))+h1(bl)*1.6; }\n";
}
    }

    private void inicio3() {
{
this.LUZ_507 = "\nuniform vec4 uRai[8]; uniform float uRaiA[8]; uniform int uRaiN; uniform vec4 uRnC[12],uRnD[12]; uniform int uRnN;\n\n// luz da bola: cai com a distância, respeita a face do bloco e é tapada pelo que estiver no caminho (mapa de alturas)\nfloat tapa(vec3 p, vec3 b){ vec3 d=b-p; float L=length(d); d/=L; float s=1., t=.55, raio=max(uBr,.6)/L, fim=min(L-uBr*.5,(uMapa.z-p.y)/max(d.y,.015)); for(int i=0;i<13;i++){ if(t>fim||s<.02) break; vec3 q=p+d*t; float h=texture(uAlt,(q.xz-uMapa.xy)/uMapa.w).r; s=min(s,smoothstep(-1.,1.,(q.y-h)/(t*raio+.05))); t+=.5+t*.21; } return s; }\nvec3 ilumina(vec3 base, vec3 wp, vec3 n, float face, float ao, float sombra){\n  vec3 amb=mix(mix(vec3(1.),LUAR,uNoite),uAmb*mix(1.,.55,uNoite),uDark); base=mix(base,vec3(dot(base,vec3(.3,.55,.15))),max(uDes*uDark,.35*uNoite));\n  if(uSombF>.003){ vec3 v=wp-uSomb.xyz; float a=dot(v,uSombD); float q=length(v-uSombD*a); amb*=mix(vec3(1.),vec3(.2,.17,.22),uSombF*step(0.,a)*(1.-ss(uSomb.w*.6,uSomb.w*(1.05+a*.004),q))); }\n  vec3 c=base*face*ao*amb;\n  if(uLuz>.003){ vec3 p=(floor(wp*16.+n*.5)+.5)/16.; vec3 L=uBola-p; float d=max(length(L)-uBr*.7,.5); float nl=dot(n,normalize(L)); float f=uLuz/(1.+d*d/(uAlc*uAlc)*2.6)*ss(uAlc*4.2,uAlc*1.2,d); if(sombra>1.5||(sombra>.1&&sombra<.5)) f/=1.+f*.8; else if(f>.8) f=.8+.4*(1.-exp(-(f-.8)/.4)); float s=sombra>.5&&f>.03?tapa(p+n*.12,uBola):1.; float w=(max(nl,0.)*.85+.15*ss(-.6,.4,nl))*mix(.16,1.,s); vec3 e=uCorL*f*w; float br=dot(base,vec3(.3,.55,.15)); if(uTinge>.5){ float k=clamp(f*w*1.05,0.,.9), lu=mix(dot(c,vec3(.3,.55,.15)),dot(base,vec3(.3,.55,.15))*face*ao,uNoite); c=mix(c,uCorL*(lu*1.15+.16)+uCorL*uCorL*.12+c*.12,k); } else c+=mix(base,vec3(br),.74)*e*(sombra>1.5||(sombra>.1&&sombra<.5)?.95:2.1)*ao+e*.055*ao; }\n  if(uLuz2>.003){ vec3 p=(floor(wp*16.+n*.5)+.5)/16.; vec3 L=uBola2-p; float d=max(length(L)-.4,.5); float nl=dot(n,normalize(L)); float f=uLuz2/(1.+d*d/(uAlc2*uAlc2)*2.6)*ss(uAlc2*4.2,uAlc2*1.2,d); if(sombra>1.5||(sombra>.1&&sombra<.5)) f/=1.+f*.8; else if(f>.8) f=.8+.4*(1.-exp(-(f-.8)/.4)); float s=sombra>.5&&f>.03?tapa(p+n*.12,uBola2):1.; float w=(max(nl,0.)*.85+.15*ss(-.6,.4,nl))*mix(.16,1.,s); vec3 e=uCorL2*f*w; float br=dot(base,vec3(.3,.55,.15)); c+=mix(base,vec3(br),.74)*e*(sombra>1.5||(sombra>.1&&sombra<.5)?.95:2.1)*ao+e*.055*ao; }\n  if(uRaiN>0||uRnN>0){ vec3 p=(floor(wp*16.+n*.5)+.5)/16., e=vec3(0.); for(int i=0;i<8;i++){ if(i>=uRaiN) break; vec3 L=uRai[i].xyz-p; float d=length(L), A=uRaiA[i]; if(d>A*3.) continue; float nl=dot(n,L/max(d,.01)); e+=uCorL*uRai[i].w/(1.+2.6*d*d/(A*A))*ss(A*3.,A*.8,d)*(max(nl,0.)*.8+.2*ss(-.6,.4,nl)); }\n    float ru=0.; for(int i=0;i<12;i++){ if(i>=uRnN) break; vec3 N=uRnD[i].xyz, v=p-uRnC[i].xyz; float R=uRnC[i].w, A=min(3.+2.*R,30.); if(dot(v,v)>(R+A*2.6)*(R+A*2.6)) continue; float h=dot(v,N); vec3 pl=v-N*h; float l=length(pl); vec3 L=(l>R?pl*(R/l-1.):vec3(0.))-N*h; float d=length(L); float nl=dot(n,L/max(d,.05)), raso=mix(1.,.22+.78*ss(.3,2.5,abs(h)),ss(.7,.95,abs(dot(n,N)))*ss(R*1.02,R*.96,l)); // a runa deitada no chão não acende o próprio chão por igual: o desenho dela é que aparece\n      float pe=.35*A; ru+=uRnD[i].w*(.75/(1.+2.6*d*d/(A*A))+1.5/(1.+4.*d*d/(pe*pe)))*ss(A*2.6,A*.7,d)*(max(nl,0.)*.55+.45*ss(-.9,.5,nl))*raso; }\n    float g=max(e.g,0.), br=max(dot(c,vec3(.3,.55,.15)),dot(base,vec3(.3,.55,.15))*face*ao*.8), k=.80*(1.-exp(-g*3.2)); c=mix(c,uCorL*(br*(1.05+g*.9)+.02),k); if(ru>.003){ br=max(br,dot(base,vec3(.3,.55,.15))*(.5+.5*face)*ao*.8); c=mix(c,uCorL*(br*(.95+1.5*ru)+.035*ru),.86*(1.-exp(-ru*2.6))); } } // puxa o bloco pro verde em vez de somar: na areia de dia não vira amarelo\n  return c; }\nvec3 neblina(vec3 c, vec3 wp, float cz){ float d=length(wp-uCam); float f=ss(uFog.x,uFog.y,d); vec3 v=normalize(wp-uCam); vec3 fg=mix(mix(uFogD,vec3(.045,.06,.12),uNoite),uFogE*mix(1.,.6,uNoite),uDark); fg+=uCorL*.16*uLuz*uDark*pow(max(dot(v,normalize(uBola-uCam)),0.),6.); c=mix(c,fg,f); if(uCega>.003) c=mix(c,vec3(.010,.001,.003),uCega*ss(3.4,8.,d)); return mix(c,vec3(dot(c,vec3(.3,.55,.15)))*vec3(.95,.94,1.),uCinza*cz); }\nvec3 neblina(vec3 c, vec3 wp){ return neblina(c,wp,1.); }\n";
}
    }

    private void inicio4() {
{
this.RUIDO_508 = "\nfloat gn(vec3 p){ return (texture(uN3,p*.125).r-.5)*2.47; }\nconst mat3 ROT=mat3(0.00,0.80,0.60,-0.80,0.36,-0.48,-0.60,-0.48,0.64);\nfloat fbm3(vec3 p){ float s=0.,w=.5; for(int q=0;q<3;q++){ s+=w*gn(p); p=ROT*p*2.03; w*=.5; } return s; }\nfloat fbm4(vec3 p){ float s=0.,w=.5; for(int q=0;q<4;q++){ s+=w*gn(p); p=ROT*p*2.03; w*=.5; } return s; }\n";
}
{
this.COR_513 = "\n#define CEUK 0.45\nuniform float uSegunda;\nvec3 fimcor(vec3 c){ c=max(c,vec3(0.)); float m=max(c.r,max(c.g,c.b)), n=min(c.r,min(c.g,c.b)); if(m<1e-5) return c; float s=(m-n)/m, q=clamp((c.r-c.b)/m*1.6,0.,1.)*smoothstep(.25,.6,s);\n vec3 t=mix(vec3(.80,1.06,.64),vec3(.27,1.,.21),smoothstep(.03,.50,s)); t=mix(t,vec3(.040,.92,.052),smoothstep(.50,.97,s)); return t*m*.92*mix(1.,uSegunda,q); }\nvec3 fimaco(vec3 c){ float l=dot(c,vec3(.3,.55,.15)), m=max(c.r,max(c.g,c.b)), n=min(c.r,min(c.g,c.b)), s=(m-n)/max(m,1e-4); vec3 a=vec3(.020,.030,.024)+vec3(.30,.37,.325)*l*l*1.1; return mix(a,fimcor(c),smoothstep(.42,.72,s)*smoothstep(.10,.55,m)*.9); }\nvec3 fimfum(vec3 c, float a){ if(a<1e-4) return fimcor(c); vec3 k=c/a; float m=max(k.r,max(k.g,k.b)), n=min(k.r,min(k.g,k.b)), s=(m-n)/max(m,1e-4), l=dot(k,vec3(.3,.55,.15)); vec3 f=mix(vec3(.004,.010,.006),vec3(.070,.155,.085),clamp(l*1.5,0.,1.))+vec3(.006,.17,.065)*smoothstep(.0,.10,l)*(.35+.65*smoothstep(.02,.16,l))+vec3(.01,.26,.09)*(1.-a)*(1.-a); float e=smoothstep(.45,.8,s)*smoothstep(.25,.7,m); return mix(f,fimcor(k),e)*a; }\nvec3 fimceu(vec3 c){ float l=dot(c,vec3(.25,.42,.33)); return l*mix(vec3(.22,1.02,.42),vec3(.72,1.35,.60),smoothstep(.45,1.5,l))*.95*CEUK; }\n";
}
{
this.OLA_552 = "uniform vec3 uOla,uOlaD; float ola(vec2 p, vec2 c){ if(abs(uOla.y)<.01) return 0.; if(uOlaD.z>.01&&dot(normalize(p-c+1e-4),uOlaD.xy)<cos(uOlaD.z)) return 0.; float d=length(p-c)-uOla.x; return uOla.y*exp(-d*d/(uOla.z*uOla.z)*(d>0.?2.2:.8)); }\n";
}
{
this.MUNDO_V_553 = this.OLA_552 + ("uniform vec3 uImp; in vec3 aUv; in vec3 aN; in float aAo; out vec3 vUv,vW,vN; out float vA,vM; void main(){ vUv=aUv; vM=dot(aN,aN)>2.?1.:0.; vN=normalize(aN); vA=aAo*3.; vW=position; vec3 w=position; w.y+=ola(w.xz,uImp.xz); gl_Position=projectionMatrix*viewMatrix*vec4(w,1.); }");
}
    }

    private void inicio5() {
{
this.MUNDO_F_530 = (this.COMUM_506 + this.LUZ_507) + ("uniform sampler2DArray uTx; uniform vec3 uPlaca; uniform vec2 uFis,uFisA[10],uEscama; uniform vec3 uPoca; uniform vec4 uRuas,uJanF; uniform float uLado,uDepois,uJan,uAceso,uFio,uEsf,uBur; in vec3 vUv,vW,vN; in float vA,vM; out vec4 o;\n// as ruas viram fogo correndo pro Sukuna: x = até onde já acendeu (de fora pra dentro), y = força, z,w = pra onde corre\nvec3 h3(vec3 p){ return vec3(h1(p),h1(p+17.3),h1(p+41.9)); }\nvoid placa(vec3 p, out float ed, out float id){ vec3 i=floor(p), f=p-i; float a=9.,b=9.; id=0.; for(int x=-1;x<2;x++) for(int y=-1;y<2;y++) for(int z=-1;z<2;z++){ vec3 g=vec3(x,y,z), r=g+h3(i+g)*.92-f; float d=dot(r,r); if(d<a){ b=a; a=d; id=h1(i+g+5.); } else if(d<b) b=d; } ed=sqrt(b)-sqrt(a); }\nvec3 pele(float h){ vec3 c=vec3(.27,.014,.016); c=mix(c,vec3(.80,.085,.018),ss(.09,.13,h)); c=mix(c,vec3(.98,.36,.03),ss(.29,.33,h)); c=mix(c,vec3(1.04,.70,.12),ss(.52,.56,h)); return mix(c,vec3(1.16,1.04,.70),ss(.80,.84,h)); }\nvec3 ruas(vec3 c, vec3 t, int l, vec3 bl, float face){ vec2 v=vW.xz-uRuas.zw; float r=length(v), n0=texture(uN3,vec3(vW.xz*.013,.3)).r-.5; float a=ss(0.,9.,r-uRuas.x+n0*46.)*uRuas.y; if(a<.002) return c;\n if((l==" + Js.s(p1.d(this.m_mundo.TEX_33)) + "||l==" + Js.s(p2.d(this.m_mundo.TEX_33)) + ")&&vN.y>.5){ float wx=ss(-7.,7.,abs(v.x)-abs(v.y)); vec2 A=vec2(v.y,abs(v.x)), B=vec2(v.x,abs(v.y)); float n=mix(texture(uN3,vec3(B.x*.10,B.y*.022+uT*.33,.2)).r*.55+texture(uN3,vec3(B.x*.27,B.y*.06+uT*.62,.7)).g*.45,texture(uN3,vec3(A.x*.10,A.y*.022+uT*.33,.5)).r*.55+texture(uN3,vec3(A.x*.27,A.y*.06+uT*.62,.1)).g*.45,wx); float h=.20+(n-.42)*2.9-.80*(1.-uRuas.y)+.35*ss(.0,.25,a)*ss(.6,.2,a); return mix(c,pele(max(h,.12)),ss(.04,.12,a)); }\n // o que está em volta fica preto com a beirada acesa por baixo\n float n=texture(uN3,vec3(vW.xz*.05,vW.y*.03-uT*.16)).g; float sobe=vW.y<0.?.7:exp(-vW.y*(.20-.06*n))*(vN.y>.5?.25:1.); c*=mix(1.,.45,a); return c+mix(vec3(.9,.10,.02),vec3(1.,.46,.08),ss(.3,.9,sobe*1.5*n+.2))*sobe*(.35+.9*n)*a*(t*.6+.25)*1.5; }\n// as janelas acendem em fila quando a flecha passa: x = onde ela está (z), y = força, z = quanto dura\nvec3 janelas(vec3 c, int l){ if(abs(vN.y)>.5||!(l==" + Js.s(p3.d(this.m_mundo.TEX_33)) + "||l==" + Js.s(p4.d(this.m_mundo.TEX_33)) + "||l==" + Js.s(p5.d(this.m_mundo.TEX_33)) + "||l==" + Js.s(p6.d(this.m_mundo.TEX_33)) + "||l==" + Js.s(p7.d(this.m_mundo.TEX_33)) + ")) return c; vec3 b=floor(vW-vN*.5); float q=uJanF.x-b.z-h1(b)*7.; if(q<0.) return c; vec2 u=vec2(fract(abs(vN.x)>.5?vW.z:vW.x),fract(vW.y)); float lua=ss(.02,.10,u.y-.12)*ss(.0,.06,.44-length(vec2(u.x-.5,(u.y-.12)*.62))); float k=exp(-q/uJanF.z)*uJanF.y*step(.16,h1(b+3.)); return c+pele(.35+.65*k)*lua*k*1.25; }\nuniform vec4 uSelo,uSeloF;\n\n#define CEUK 1.00\nuniform float uSegunda;\nvec3 fimcor(vec3 c){ c=max(c,vec3(0.)); float m=max(c.r,max(c.g,c.b)), n=min(c.r,min(c.g,c.b)); if(m<1e-5) return c; float s=(m-n)/m, q=clamp((c.r-c.b)/m*1.6,0.,1.)*smoothstep(.25,.6,s);\n vec3 t=mix(vec3(.80,1.06,.64),vec3(.27,1.,.21),smoothstep(.03,.50,s)); t=mix(t,vec3(.040,.92,.052),smoothstep(.50,.97,s)); return t*m*.92*mix(1.,uSegunda,q); }\nvec3 fimaco(vec3 c){ float l=dot(c,vec3(.3,.55,.15)), m=max(c.r,max(c.g,c.b)), n=min(c.r,min(c.g,c.b)), s=(m-n)/max(m,1e-4); vec3 a=vec3(.020,.030,.024)+vec3(.30,.37,.325)*l*l*1.1; return mix(a,fimcor(c),smoothstep(.42,.72,s)*smoothstep(.10,.55,m)*.9); }\nvec3 fimfum(vec3 c, float a){ if(a<1e-4) return fimcor(c); vec3 k=c/a; float m=max(k.r,max(k.g,k.b)), n=min(k.r,min(k.g,k.b)), s=(m-n)/max(m,1e-4), l=dot(k,vec3(.3,.55,.15)); vec3 f=mix(vec3(.004,.010,.006),vec3(.070,.155,.085),clamp(l*1.5,0.,1.))+vec3(.006,.17,.065)*smoothstep(.0,.10,l)*(.35+.65*smoothstep(.02,.16,l))+vec3(.01,.26,.09)*(1.-a)*(1.-a); float e=smoothstep(.45,.8,s)*smoothstep(.25,.7,m); return mix(f,fimcor(k),e)*a; }\nvec3 fimceu(vec3 c){ float l=dot(c,vec3(.25,.42,.33)); return l*mix(vec3(.22,1.02,.42),vec3(.72,1.35,.60),smoothstep(.45,1.5,l))*.95*CEUK; }\n// o emblema do Vanguarda: o escudo visto de cima. Oito placas em espiral em volta de um octógono, quatro divisas apontando pra fora, régua na beirada.\n// uSelo: x, z, raio, até onde já desenhou | uSeloF: força, pulso do golpe, quanto já se desfez 0..1\nvec3 selo(vec3 c, vec3 w, vec3 bl){ vec2 p=(floor(w.xz*16.)+.5)/16.-uSelo.xy; float R=uSelo.z, r=length(p); if(r>R+1.2) return c; float k=r/R, a=atan(p.y,p.x); if(r>uSelo.w) return c;\n float h=h1(vec3(floor(p*2.),4.)); if(uSeloF.z>.001&&h*.45+.55*(1.-k)<uSeloF.z*1.05) return c;\n float px=.10, l=9., som=9.; // l: distância do traço mais perto; som: distância atrás da lâmina (a sombra de uma placa na outra)\n for(int i=0;i<8;i++){ float t=float(i)*.785398; vec2 o=R*.30*vec2(cos(t),sin(t)), d=vec2(cos(t+1.18),sin(t+1.18)), q=p-o; float s=dot(q,d), e=d.x*q.y-d.y*q.x+.030*s*s-.10*s; if(s>0.&&k<.90){ l=min(l,abs(e)-.015-.05*ss(9.,0.,s)); if(e<0.) som=min(som,-e); } }\n float oc=0.; { float s=mod(a+.3927,.785398)-.3927; oc=r*cos(s); } l=min(l,abs(oc-R*.30)-.07); l=min(l,abs(r-R*.90)-.03); l=min(l,abs(r-R)-.11);\n float ti=mod(a*32./6.28318,1.); if(k>.915&&k<.975) l=min(l,(abs(ti-.5)-(mod(floor(a*32./6.28318),4.)<.5?.22:.045))*r*.196);\n if(k<.29){ float q4=mod(a+.7854,1.5708)-.7854; vec2 v=r*vec2(cos(q4),sin(q4)); for(int i=0;i<2;i++){ float b=v.x+abs(v.y)*.9-R*(.235-.085*float(i)); if(abs(v.y)<R*.085) l=min(l,abs(b)-.06); } l=min(l,abs(r-R*.045)-.06); }\n float li=ss(px,-.02,l), gl=exp(-max(l,0.)*2.1), pulso=pow(.5+.5*cos(r*.9-uT*4.2),8.), fre=exp(-abs(uSelo.w-r)*1.1)*step(uSelo.w,R+6.); float n=texture(uN3,vec3(p*.05,uT*.05)).r-.5;\n float pla=k<.90&&oc>R*.30?exp(-som*.42):k<.29?.35:.0; float fo=uSeloF.x; float br=dot(c,vec3(.3,.55,.15));\n vec3 fundo=mix(vec3(.006,.018,.11),vec3(.02,.13,.66),clamp(pla*(.8+n)+.30*pulso,0.,1.))*(.7+.6*br); c=mix(c,fundo,fo*(k<1.?.86:0.)*(.75+.25*ss(1.,.8,k)));\n float nv=ss(3.2,.4,uSelo.w-r)*ss(R*1.06,R*1.0,uSelo.w); vec3 ou=mix(vec3(.94,.52,.05),vec3(1.40,1.02,.34),clamp(.10+.55*pulso+.35*uSeloF.y+.5*n,0.,1.))*(.72+.45*br); ou=mix(ou,vec3(.75,1.35,1.75),nv); c=mix(c,ou,li*fo); c+=mix(vec3(.85,.44,.05),vec3(.10,.5,1.1),nv)*gl*fo*(.09+.16*pulso+.3*fre*nv+.10*uSeloF.y)+vec3(.08,.28,1.)*pulso*fo*.12*step(k,1.); return c; }\nvoid main(){ vec3 bl=floor(vW-vN*.5)+.5; float dd=0.; if(vM>.5){ if(uLado<1.5||frente(bl)<uFrente||frente(bl+vN)>=uFrente) discard; } else if(uLado>.5){ dd=frente(bl); if(uForma!=1&&uLado>1.5) dd=min(dd,frente(bl+vN)); float lim=uForma==1?uFrente-12.:uForma==4?uFrente+(uLado<1.5?-1.1:.25):uFrente; if(uLado<1.5?dd<lim:dd>=lim+(uForma==3?0.:min(uFio,2.4)*.8)&&(uForma==2||bl.y>-1.)) discard; }\n int l=int(vUv.z+.5); vec3 t=texture(uTx,vec3(vUv.xy,float(l))).rgb; float face=vN.y>.5?1.:vN.y<-.5?.52:abs(vN.z)>.5?.8:.64; bool agua=l==" + Js.s(p8.d(this.m_mundo.TEX_33)) + ";\n // Decadência (Decay): seca 0,4 s antes de chegar, racha e vira pó meio segundo depois\n if(uForma==1&&uLado>.5&&uLado<1.5&&!agua){ float ag=(uFrente-dd)/24.; if(ag>-.4){ float k=ss(-.4,.45,ag); vec3 q=floor(vW*16.)/16.; float n=texture(uN3,q*.2375+.1).r*.6+texture(uN3,q*.5+.4).g*.4; float cr=1.-ss(0.,.045+.05*k,abs(n-.5)); float lu=dot(t,vec3(.3,.55,.15)); vec3 seco=vec3(.7,.66,.6)*(lu*1.3+.25)*(.9+.2*texture(uN3,q*.39).b); t=mix(mix(t,seco,k*.9),vec3(.07,.05,.04),cr*k); } }\n\n // Decadência em placas, como no anime: seca, racha em placas grandes, a luz vaza pelas rachas e as placas vão embora uma a uma\n vec3 vaza=vec3(0.); if(uForma==4&&uLado>.5&&uLado<1.5&&!agua){ float ag=uFrente-dd; if(ag>-.5){ vec3 q=(floor(vW*16.-vN*.5)+.5)/16.; float ed,id; placa(q*1.25+(texture(uN3,q*.21).rgb-.5)*1.1,ed,id); float some=.26+.62*id; if(ag>some) discard; float k=ss(-.5,.12,ag+.18*(id-.5)), w=max(.001,(.03+.15*ss(0.,.5,ag))*ss(-.35,-.05,ag)), cr=ss(w,w*.45,ed)*step(.004,w), qt=ss(.02,.30,ag); float lu=dot(t,vec3(.3,.55,.15)); vec3 seco=vec3(.74,.705,.68)*(lu*1.15+.30)*(.9+.2*id); seco*=mix(1.,.62,ss(some-.26,some,ag)); t=mix(t,seco,k*.94); t=mix(t,vec3(.085,.065,.075),cr*(1.-.5*qt)); vaza=uPlaca*(cr*qt*.92+exp(-ed*12.)*qt*.15); } }\n vec3 c=ilumina(t,vW,vN,face,vA>1.5?vA-2.:vA,1.)+vaza;\n if(l==" + Js.s(p9.d(this.m_mundo.TEX_33)) + "){ float q=step(.4,t.b)*uDark; c=mix(c,vec3(1.,.72,.34)*(.75+.25*h1(floor(vW*.34))),q*.85*uJan); }\n if(agua){ c*=mix(1.,.5,uDark); vec3 v=normalize(vW-uCam); vec3 n=normalize(vec3(texture(uN3,vec3(vW.xz*.06,uT*.05)).r-.5,2.6,texture(uN3,vec3(vW.zx*.06,uT*.05+.3)).g-.5)); vec3 r=reflect(v,n); float b=dot(r,normalize(uBola-vW)); c=mix(c,mix(vec3(.6,.76,.95),vec3(.06,.13,.28),uDark),.35*(1.-max(-v.y,0.))); c+=uCorL*uLuz*(pow(max(b,0.),90.)*1.6+pow(max(b,0.),9.)*.3); }\n // a onda da explosão correndo pelo chão, em blocos\n float dw=length(vW.xz-uImp.xz); if(uOndaF>.003){ float k=dw-uOnda; float a=exp(-abs(k)*(k>0.?1.6:.34))*uOndaF; a*=.55+.9*texture(uN3,vec3(vW.xz*.09,uT*.2)).r; c+=uOndaC*a*1.3+vec3(1.)*a*a*.5; }\n // fendas de escuridão: linhas tortas que saem do soco, pretas no meio, com a mancha comendo o bloco em volta\n if(uFis.y>.003&&!agua){ vec2 v=(floor(vW.xz*8.-vN.xz*.5)+.5)/8.-uImp.xz; float r=length(v), an=atan(v.y,v.x), q=99.; for(int i=0;i<10;i++){ float a=an-uFisA[i].x-.08*sin(r*.35+uFisA[i].y)-.04*sin(r*1.3+uFisA[i].y*2.); a=abs(mod(a+3.14159,6.28318)-3.14159); q=min(q,a*r); } float w=1.2*(1.-r/153.)+.4, vv=ss(uFis.x,uFis.x-5.,r)*ss(4.,7.,r)*uFis.y; float n=texture(uN3,vec3(v*.13,.4)).g-.5; float m=ss(w+2.4,w+.2,q+n*2.6)*vv, k=ss(w+.25,w-.15,q)*vv; float pul=exp(-abs(q-w)*3.)*ss(uFis.x-34.,uFis.x,r)*vv; c=mix(c,c*vec3(.16,.1,.2),m*.85); c=mix(c,vec3(.012,.004,.02),k); c+=vec3(.42,.12,.75)*pul*.9; }\n // escamas de dragão riscadas em ouro no chão, abrindo a partir do alvo\n if(uEscama.y>.003&&!agua&&vN.y>.5){ vec2 v=(floor(vW.xz*8.-vN.xz*.5)+.5)/8.-uImp.xz; float r=length(v), n=texture(uN3,vec3(v*.03,.6)).r-.5, vv=ss(uEscama.x,uEscama.x-6.,r+n*7.)*ss(52.,34.,r)*uEscama.y; if(vv>.002){ vec2 q=v+(texture(uN3,vec3(v*.045,.2)).rg-.5)*2.6; q/=3.4; float d=9., f0=floor(q.y*2.); for(int k=2;k>=0;k--){ float f=f0-float(k); vec2 e=vec2(q.x-.5*mod(f,2.),q.y-f*.5); e.x-=floor(e.x+.5); float L=length(e); if(L<1.&&e.y>=0.){ d=abs(L-.96)*3.4; break; } } float l=ss(.17,.05,d), fr=exp(-abs(uEscama.x-r-n*7.)*.22), pul=.7+.3*sin(uT*5.-r*.4); c=mix(c,vec3(1.,.74,.3)*(1.+fr*.8),l*vv*(.55+.45*fr)*pul); c+=vec3(1.,.55,.22)*exp(-d*2.2)*vv*(.12+.4*fr); } }\n // a sombra do Monarca: poça preta que gira e se abre pelo chão e pelas paredes, com a beirada azul acesa (x raio, y correndo, z força)\n if(uPoca.z>.003){ vec2 v=(floor(vW.xz*16.-vN.xz*.5)+.5)/16.-uImp.xz; float r=length(v); if(r<uPoca.x+14.){ float gi=uT*(.1+.55*uPoca.y)+9./(1.+r*.22), cg=cos(gi), sg=sin(gi); vec2 g=mat2(cg,-sg,sg,cg)*v; float n1=texture(uN3,vec3(g*.045,uT*.012)).r-.5, n2=texture(uN3,vec3(g*.14+n1*.4,uT*.03+.5)).g-.5; float be=r-uPoca.x+(n1*7.+n2*3.)*(.12+1.1*uPoca.y); float k=ss(0.,-1.1,be), alt=mix(1.,ss(5.5,.8,vW.y-uImp.y+n1*6.),1.-abs(vN.y)), z=uPoca.z*alt; float ve=pow(clamp(1.-abs(n1*2.+n2*.6)*4.4,0.,1.),6.), gl=exp(-pow((be+.35)/(.3+1.1*uPoca.y),2.)); vec3 q=vec3(.004,.008,.02)+vec3(.03,.32,1.)*ve*(.2+.8*uPoca.y)+vec3(.004,.02,.07)*ss(-.1,.25,n1); c=mix(c,q,k*z*.94); c+=vec3(.12,.55,1.15)*gl*z*(.5+.35*uPoca.y)*mix(.3,1.,uDark)+vec3(.01,.1,.32)*exp(-max(be,0.)*.5)*(1.-k)*z; } }\n // rachadura de lava correndo pelos blocos: galhos tortos que saem do ponto do toque e racham em volta\n if(uRachaF>.003&&!agua){ vec3 g=(floor(vW*8.-vN*.5)+.5)/8.; vec2 v=g.xz-uImp.xz; float d=length(v)+abs(g.y)*.6, an=atan(v.y,v.x)*2.2282; float n1=texture(uN3,vec3(g.xz*.021,.3)).r-.5, n2=texture(uN3,vec3(g.xz*.083,.7)).g-.5; float an2=an+(n1*2.6+n2*.7)*ss(0.,16.,d); float k=floor(an2+.5), of=(h1(vec3(k,5.,2.))-.5)*.5; float li=abs(an2-k-of)*d*.45; float w=(.42*(1.-d/150.)+.1)*ss(-4.,14.,d); float re=abs(texture(uN3,vec3(g.xz*.031,.12)).b-.5+n2*.12)*26.; float vivo=ss(uRacha,uRacha-9.,d+n2*10.); float zona=ss(150.,60.,d); float q=min(li-w,re-.16+d*.012); float l=ss(.06,-.12,q)*vivo; float ha=exp(-max(q,0.)*1.1)*vivo*zona*ss(-6.,26.,d); float pul=.85+.15*sin(uT*9.+d*.35); c=mix(c,mix(uQ1,uQ2,ss(.02,-.3,q)),l*uRachaF); c+=uQ1*ha*uRachaF*pul*(.35+.5*max(vN.y,0.)); }\n // chão torrado pelo fogo: escurece bloco por bloco, com veios de brasa que apagam devagar\n if(uQuei.w>.003&&!agua){ vec2 q=(floor(vW.xz*16.-vN.xz*.5)+.5)/16.; float k=torra(q)*mix(ss(6.,.5,vW.y-uQuei.z*.02),1.,step(.5,vN.y)); if(k>.002){ float g=dot(c,vec3(.3,.55,.15)), hb=h1(bl+3.); vec3 q3=floor(vW*8.)/8.; float a=texture(uN3,q3*.11+.2).g, b=texture(uN3,q3*.31+.6).b; float ve=pow(clamp(1.-abs(a-.5)*8.-abs(b-.5)*1.6,0.,1.),2.4); c=mix(c,vec3(.05,.038,.036)+vec3(.16,.11,.09)*min(g,1.)*(.6+.6*hb),k*.94); float br=uQueiD.z*(uFuli>.01?ss(.66,.95,k):k); c+=mix(vec3(.95,.13,.01),vec3(1.05,.62,.08),ss(.35,.9,ve*br))*ve*br*.8+vec3(.22,.022,.0)*br*(.2+.5*b); } }\n // a cratera nova sai quente e esfria bloco por bloco, da beirada pro fundo\n if(uDepois>.5&&uBrasa>.003){ float q=h1(bl+7.); float m=ss(uR*1.02,uR*.2,dw)*step(vN.y,2.); float v=texture(uN3,floor(vW*4.)/4.*.085).g; float veio=pow(1.-abs(v-.5)*2.,10.); float a=ss(q*.75+.02,q*.75+.24,uBrasa*(.45+.75*m))*m; c=mix(c,mix(uQ1,uQ2,uBrasa*.8),a*(.42+.4*q)); c+=mix(uQ1,uQ2,.75)*veio*m*uBrasa*1.1; }\n // tiro que apaga (forma 2): a parede cortada nasce acesa e esfria em veios, da entrada pro fim\n if((uForma>=2||uForma==0&&uFio>.5)&&uDepois>.5&&uFrente>0.&&uFrente<900.){ float dl=uForma==3?frente(bl+vec3(vN.x,0.,vN.z)):uForma==0?length(bl.xz-uImp.xz):dot(bl-uImp,uEixo), ag=(uFrente-dl)/uEsf, lat=uForma!=2?0.:length(bl-uImp-uEixo*dl); float rc=min(uR,2.+max(dl,0.)*.9); if(ag>0.&&(uFio>.5?(vA>1.5&&lat<uFio):(lat<rc+1.7&&lat>rc*.9-1.))&&dl>-2.){ float q=h1(bl+7.), v=texture(uN3,floor(vW*4.)/4.*.085).g, veio=pow(1.-abs(v-.5)*2.,9.); float k=uAceso*exp(-ag*(1.1+.7*q)); float bu=uForma==0&&uBur>.5?ss(uBur+1.,uBur-1.5,dl):0.; k*=1.-.72*bu; if(uForma==2) k*=1.-.85*ss(rc-.1,rc+1.7,lat); c=mix(c,mix(uQ1,uQ2,k),k*(.3+.35*q)); c+=mix(uQ1,uQ2,.6)*veio*k*1.2+uQ2*exp(-ag*9.)*.3*k; } }\n if(uRuas.y>.002){ c=ruas(c,t,l,bl,face); } if(uJanF.y>.002) c=janelas(c,l);\n if(uSeloF.x>.003&&vN.y>.5&&!agua) { vec3 k0=c, k1=selo(c,vW,bl); c=mix(k1,fimcor(k1),ss(.02,.14,length(k1-k0))); }\n o=vec4(neblina(c,vW),1.); }");
}
    }

    private void inicio6() {
{
this.GENTE_V_554 = "out vec2 vUv; out vec3 vW,vN,vO,vL; flat out mat3 vM; void main(){ vUv=uv; vO=position; vL=normal; vM=mat3(modelMatrix); vec4 w=modelMatrix*vec4(position,1.); vW=w.xyz; vN=normalize(mat3(modelMatrix)*normal); gl_Position=projectionMatrix*viewMatrix*w; }";
}
    }

    private void inicio7() {
{
this.GENTE_F_531 = (this.COMUM_506 + this.LUZ_507) + ("uniform sampler2D uMap; uniform vec3 uTinta; uniform float uVida,uCheio,uRim,uPedra,uMetal; uniform vec4 uCo[40]; uniform int uCoN; in vec2 vUv; in vec3 vW,vN,vO,vL; flat in mat3 vM; out vec4 o;\n// luz dos raios que passam rente ao corpo: cada ponto do raio acende a pele do lado dele, em degraus do pixel da skin\nvec3 raios(vec3 c, vec3 t, vec3 n){ vec3 p=vW+vM*(floor(vO-vL*.5)+.5+vL*.5-vO); float e=0., q=0.; for(int i=0;i<40;i++){ if(i>=uCoN) break; vec3 L=uCo[i].xyz-p; float d=length(L), nl=dot(n,L/max(d,.01)), w=uCo[i].w*(max(nl,0.)*.82+.18*ss(-.35,.5,nl)); e+=w/(1.+d*d*26.); q+=w/(1.+d*d*300.); }\n float l=dot(t,vec3(.3,.55,.15)); vec3 a=mix(t,vec3(l),.72)*1.9+.12; e=1.-exp(-e*.8); q=1.-exp(-q*.9); return c*.75+a*uCorL*e*1.55+a*vec3(1.25,1.1,.72)*q*q*1.3+uCorL*e*.02; }\nvoid main(){ vec4 t=texture(uMap,vUv); if(t.a<.3) discard; vec3 n=normalize(vN); if(!gl_FrontFacing) n=-n; float face=.72+.28*n.y+.06*abs(n.z);\n vec3 c=ilumina(t.rgb*uTinta,vW,n,face,1.,uCheio>.5?.25:2.);\n if(uCheio>.5){ c+=t.rgb*uTinta*(uRim*uDark)*face+uCorL*uLuz*.05; }\n if(uMetal>.003){ float mxx=max(t.r,max(t.g,t.b)), sat=mxx-min(t.r,min(t.g,t.b)); if(sat<.25){ vec3 px=(floor(vO*2.)+.5)/2., hh=vec3(h1(px+5.),h1(px+15.),h1(px+25.))-.5, m=normalize(n+hh*.16), vi=normalize(vW-uCam), re=reflect(vi,m); float fr=pow(1.-abs(dot(vi,m)),2.5), fu=texture(uN3,re*.16+vec3(px.x*.012,px.y*.012-uT*.018,px.z*.012)).g, ch=ss(.46,.66,fu), al=pow(max(dot(re,normalize(vec3(-.35,.8,.45))),0.),22.); c+=uMetal*(mix(vec3(.006,.022,.012),vec3(.030,.23,.095),ch)*(.20+.95*fr)+vec3(.50,.62,.54)*al*.34*(1.-.55*uDark)*(1.-.6*uNoite)); } }\n if(uCoN>0) c=raios(c,t.rgb*uTinta,n);\n if(uVida>.003){ vec3 p=floor(vO*2.)/2.; float a=h1(p+3.); if(a<uVida*1.15-.15) discard; float k=ss(0.,.35,uVida); c=mix(c,vec3(.7,.66,.6)*(dot(c,vec3(.3,.55,.15))*1.2+.2),k); }\n if(uPedra>.003){ vec3 p=floor(vO*2.)/2.; float sobe=ss(0.,.12,uPedra*1.25-h1(floor(vO*.9)+2.)*.22); float g=dot(t.rgb,vec3(.3,.55,.15)), a=h1(p+9.), v=abs(texture(uN3,vO*.034+.3).g-.5); vec3 pd=vec3(.60,.59,.57)*(.72+.45*g)*(.86+.26*a)*(.84+.34*n.y+.12*n.x); pd*=mix(1.,.45,ss(.016,.004,v)); c=mix(c,pd*mix(1.,.40,uNoite),sobe); }\n o=vec4(neblina(c,vW,uCheio>.5?.25:1.),1.); }");
}
    }

    private void inicio8() {
{
this.MATO_V_555 = ((("uniform vec3 uPoca; uniform vec2 uCalor; in vec4 aP; in vec3 aC; out vec2 vUv; out vec3 vW,vC; out float vS; ") + this.COMUM_506) + this.OLA_552) + ("void main(){ vUv=uv; vS=aP.w; vC=aC; float a=aP.w*6.283; vec3 p=position; p.xz=mat2(cos(a),-sin(a),sin(a),cos(a))*p.xz; p*=(.75+.5*fract(aP.w*7.3))*ss(1.6,3.2,length(aP.xyz+vec3(0.,.4,0.)-uCam)); vec3 w=p+aP.xyz; vec2 d=aP.xz-uBola.xz; float L=length(d)+.01; float k=uVento*exp(-L/34.)*(.65+.35*sin(uT*9.+L*.7+aP.w*20.)); if(uCalor.y>.003){ float x=length(aP.xz-uImp.xz)-uCalor.x; k+=uCalor.y*exp(-abs(x)*(x>0.?1.5:.55)); } float s=sin(uT*1.6+aP.x*.4+aP.z*.3)*.05; w.xz+=(d/L*k*.62+vec2(s,s*.6))*uv.y; w.y-=k*.22*uv.y; if(uPoca.z>.003) w.y-=1.3*uPoca.z*ss(uPoca.x+.5,uPoca.x-4.,length(aP.xz-uImp.xz)); vec3 fb=floor(aP.xyz)+vec3(.5,-.5,.5); float dd=frente(fb); if(uFrente>0.&&dd<uFrente-(uForma==1?4.:uForma==4?.12:0.)&&(uForma>=3||(uForma==2?length(cross(fb-uImp,uEixo))<min(uR,2.+max(dd,0.)*.9):length(fb.xz-uImp.xz)<uR*(uForma==1?1.:1.12)))) w.y-=80.; w.y+=ola(aP.xz,uImp.xz); { float kq=torra(aP.xz); vC=mix(vC,vec3(.07,.055,.05),kq); w.y-=.42*kq*uv.y; } vW=w; gl_Position=projectionMatrix*viewMatrix*vec4(w,1.); }");
}
{
this.MATO_F_532 = (this.COMUM_506 + this.LUZ_507) + ("in vec2 vUv; in vec3 vW,vC; in float vS; out vec4 o; void main(){ float c=floor(vUv.x*14.), h=h1(vec3(c,floor(vS*97.),3.)); float y=floor(vUv.y*14.)/14.; if(y>h*.95-.05||mod(c+floor(vS*40.),3.)<.5) discard; vec3 b=vC*(.62+.5*y)*(.9+.2*h1(vec3(c,y*14.,vS))); o=vec4(neblina(ilumina(b,vW,vec3(0.,1.,0.),1.,1.,1.),vW),1.); }");
}
{
this.BLOCO_V_556 = "in vec3 aUv; in vec3 aN; in float aCam; out vec3 vUv,vW,vN; void main(){ vUv=vec3(aUv.xy,aCam); mat4 m=modelMatrix*instanceMatrix; vec4 w=m*vec4(position*smoothstep(1.2,6.,distance(m[3].xyz,cameraPosition)),1.); vW=w.xyz; vN=normalize(mat3(m)*aN); gl_Position=projectionMatrix*viewMatrix*w; }";
}
{
this.BLOCO_F_533 = (this.COMUM_506 + this.LUZ_507) + ("uniform sampler2DArray uTx; in vec3 vUv,vW,vN; out vec4 o; void main(){ vec3 n=normalize(vN); vec3 t=texture(uTx,vUv).rgb; o=vec4(neblina(ilumina(t,vW,n,.76+.24*n.y,1.,1.),vW),1.); }");
}
{
this.CEU_V_557 = "out vec3 vD; void main(){ vD=position; vec4 p=projectionMatrix*mat4(mat3(viewMatrix))*vec4(position,1.); gl_Position=p.xyww; }";
}
{
this.TELA_V_564 = "out vec2 vT; void main(){ vT=position.xy*.5+.5; gl_Position=vec4(position.xy,0.,1.); }";
}
    }

    private void inicio9() {
{
this.DESCE_569 = "precision highp float; uniform sampler2D uA; uniform vec2 uPx; uniform float uLim,uAz; in vec2 vT; out vec4 o; void main(){ vec3 c=limpa(texture(uA,vT).rgb)*.5; for(int i=0;i<4;i++){ vec2 d=vec2(i<2?-1.:1.,i%2==0?-1.:1.); c+=limpa(texture(uA,vT+d*uPx).rgb)*.125; } if(uLim>0.){ c=min(c,vec3(3.)); float m=max(c.r,max(c.g,c.b)); float mi=min(c.r,min(c.g,c.b)); float s=(m-mi)/max(m,.001); c*=smoothstep(uLim,uLim+.35,m*(.72+.5*s*uAz)); } o=vec4(c,1.); }";
}
{
this.SOBE_570 = "precision highp float; uniform sampler2D uA,uB; uniform vec2 uPx; uniform float uK; in vec2 vT; out vec4 o; void main(){ vec3 c=texture(uA,vT).rgb*4.; for(int i=-1;i<2;i++) for(int j=-1;j<2;j++){ if(i==0&&j==0) continue; c+=texture(uA,vT+vec2(i,j)*uPx).rgb*(abs(i)+abs(j)==2?1.:2.); } o=vec4(texture(uB,vT).rgb+c/16.*uK,1.); }";
}
    }

    private void inicio10() {
{
this.SAI_571 = "precision highp float; uniform sampler2D uA,uB,uE,uPr; uniform float uK,uAsp,uBlur,uGan; uniform vec4 uW[4],uWm[4],uFlash,uImpC,uVin; in vec2 vT; out vec4 o;\nvec3 le(vec2 p){ return limpa(texture(uA,p).rgb)+texture(uB,p).rgb*uK; }\nvoid main(){ vec2 off=vec2(0.); float mxo=.05, pz=texture(uPr,vT).r, mz=0.; for(int i=0;i<4;i++){ float f=uW[i].w; if(f<.0005||pz<uWm[i].w) continue; mz=max(mz,uWm[i].w); vec2 d=(vT-uW[i].xy)*vec2(uAsp,1.); float L=length(d), r=L/uW[i].z; vec2 u=d/max(L,1e-5); float m=uWm[i].x; vec2 w=vec2(0.);\n  if(m<.5){ if(r<1.) w=-d*(1.-r)*.45*(1.-smoothstep(.65,1.,r)); }\n  else if(m<1.5){ if(r<1.) w=vec2(-u.y,u.x)*(1.-r)*(1.-r)*uW[i].z*.35; }\n  else if(m<2.5){ float x=(r-uWm[i].y)/max(uWm[i].z,.01); w=u*x*exp(-x*x)*uW[i].z*.12; }\n  else if(m>3.5){ if(r<1.){ float q=uWm[i].y, k=(1.-r)*(1.-r)*(1.+2.*r); vec2 z=d/uW[i].z; w=vec2(sin(z.y*9.+q*5.3+sin(z.x*5.+q*2.1)*1.3)+.5*sin(z.y*17.-q*7.1+z.x*6.),.45*sin(z.x*8.+z.y*6.+q*4.1))*k*uW[i].z*.045; } }\n  else { float x=max(r,.0); float k=smoothstep(1.,.45,x)*smoothstep(uWm[i].y*.55,uWm[i].y,x); w=-u*uW[i].z*k*.16/max(x,.2)+vec2(-u.y,u.x)*uW[i].z*k*.07; mxo=.09; }\n  off+=w*f; }\n float pl=length(off); if(pl>mxo) off*=mxo/pl; vec2 at=clamp(vT+off/vec2(uAsp,1.),.001,.999); if(pl>.0004&&texture(uPr,at).r<mz){ at=vT; pl=0.; off*=0.; } vec2 sp=off*(mxo>.06?.03:.08); vec3 c=pl>.0004?vec3(le(at+sp).r,le(at).g,le(at-sp).b):le(at);\n if(uBlur>.01){ vec3 s=c, B0=texture(uB,vT).rgb*uK; float w=1.; vec2 d=(vec2(.5)-vT)*.1*uBlur*smoothstep(.05,.6,length(vT-.5)); d*=.85+.3*fract(52.98*fract(dot(gl_FragCoord.xy,vec2(.0671,.00584)))); for(int i=1;i<6;i++){ float k=1.-float(i)/7.; s+=(limpa(texture(uA,vT+d*float(i)/5.).rgb)+B0)*k; w+=k; } c=s/w; }\n float m=max(c.r,max(c.g,c.b)); if(m>.82){ float n=.82+.18*(1.-exp(-(m-.82)/.42)); vec3 k=c*n/m; c=mix(k,vec3(n),smoothstep(1.,2.6,m)*.75); }\n c=mix(c,uVin.rgb,uVin.a*smoothstep(.35,.85,length(vT-.5))); if(uImpC.a>.5){ float l=dot(c,vec3(.3,.55,.15))*uGan; float a=smoothstep(.36,.42,l), b=smoothstep(.62,.68,l); c=uImpC.a<1.5?mix(vec3(.02),vec3(1.),a):uImpC.a<2.5?mix(mix(vec3(.02),uImpC.rgb,a),vec3(1.),b):mix(vec3(1.),vec3(.02),a); }\n c=mix(c,uFlash.rgb,uFlash.a); o=vec4(c,1.); }";
}
{
this.MIST_572 = "precision highp float; uniform sampler2D uE; in vec2 vT; out vec4 o; void main(){ vec2 p=1./vec2(textureSize(uE,0)); o=texture(uE,vT)*.28; for(int i=0;i<4;i++){ vec2 d=vec2(i<2?-1.:1.,i%2==0?-1.:1.); o+=texture(uE,vT+d*p*.75)*.18; } }";
}
    }

    private void inicio11() {
{
this.DIVIDE_573 = "precision highp float; precision highp sampler3D;\nuniform sampler2D uA,uB,uProf; uniform mat4 uIP,uIV; uniform vec3 uCam,uPA,uPB,uCor1,uCor2; uniform float uT,uDiv,uChoque; uniform sampler3D uN3; in vec2 vT; out vec4 o;\nfloat ss(float a,float b,float x){ return smoothstep(a,b,x); }\nfloat nuvem(vec3 q){ float x=texture(uN3,q*.62).r*.58+texture(uN3,q*1.37+.31).g*.28+texture(uN3,q*2.9+.62).b*.14; return x; }\n// whose side: more than zero is A's. A straight line between the two when they are even, a curve closing round the one who is losing\nfloat lado(vec2 p, out float r){ vec2 m=(uPA.xz+uPB.xz)*.5, e=uPB.xz-uPA.xz; float D=length(e); e=D>.01?e/D:vec2(0.,1.); float L=max(D*.5,40.); r=length(p-m); return (length(p-m-e*L)-length(p-m+e*L)+uDiv*2.6*L)*sqrt(r*r+L*L)/(2.*L); }\nvoid main(){ float z=texture(uProf,vT).r; vec4 q=uIP*vec4(vT*2.-1.,z*2.-1.,1.); vec3 w=(uIV*vec4(q.xyz/q.w,1.)).xyz, v=w-uCam; float dist=length(v); vec3 d=v/dist; vec3 a=texture(uA,vT).rgb, b=texture(uB,vT).rgb; gl_FragDepth=z; float r;\n // far away the ground goes with the sky behind it\n float ceu=z>=1.?1.:0.; vec3 c;\n if(ceu<.5){ vec2 p=(floor(w.xz*8.)+.5)/8.; float s=lado(p,r); float n=texture(uN3,vec3(p*.021,uT*.05)).r-.5, n2=texture(uN3,vec3(p*.09,uT*.13+.4)).g-.5; s+=(n*13.+n2*4.)*(1.+r*.01); float m=ss(-1.2,1.2,s), k=uChoque*(.55+.9*texture(uN3,vec3(p*.05,uT*.6)).b);\n  c=mix(b,a,m); float be=exp(-abs(s)*.55); c*=1.-.45*be*uChoque; c+=(uCor1*exp(-max(s,0.)*.42)*m+uCor2*exp(-max(-s,0.)*.42)*(1.-m))*k*.42; }\n else { float h=max(uCam.y+70.,112.); float y=max(d.y,.012); vec2 p=uCam.xz+d.xz*((h-uCam.y)/y); float R=length(p-uCam.xz); p=uCam.xz+(p-uCam.xz)*(R>900.?900./R:1.); float s0=lado(p,r); float esc=1./(70.+R*.42), am=(34.+R*.34);\n  // two walls of cloud rolling into each other: big round heads, a lit side and a dark side, slow\n  vec3 e=vec3(d.xz*1.05/(d.y+.6),d.y*.55), t3=vec3(0.,0.,uT*.03); vec3 g=e+(texture(uN3,e*.45+t3).rgb-.5)*.34;\n  float n=nuvem(g+t3), n3=texture(uN3,g*5.3+.2).r-.5; float s=s0/am+(n-.5)*2.5+n3*.16; float m=ss(-.03,.03,s);\n  vec2 me=(uPA.xz+uPB.xz)*.5-uCam.xz, ei=normalize(uPB.xz-uPA.xz); vec3 pra=vec3(ei*.075*(s>0.?1.:-1.),-.03); float re=clamp((nuvem(g+t3+pra*1.7)-n)*-2.7+.40,0.,1.); float tom=mix(floor(re*4.+.5)/4.,re,.35);\n  float fx=exp(-pow(abs(s0/am)*1.05,2.4))*uChoque; c=mix(b,a,m); vec3 lu=mix(uCor2,uCor1,m); vec3 nu=mix(lu*.05+vec3(.012,.008,.02),lu*.62+.05,tom*tom); float corpo=ss(1.25,.35,abs(s))*fx; c=mix(c,nu,corpo*.93);\n  // the edge where they touch burns in the colour of each side\n  c+=(uCor1*m+uCor2*(1.-m))*(exp(-abs(s)*13.)*1.1+exp(-abs(s)*3.4)*.3)*fx;\n  // lightning jumping across, never the same twice\n  float pa=floor(uT*7.), f=fract(uT*7.); vec3 j=vec3(fract(sin(pa*12.9)*437.5),fract(sin(pa*78.2)*437.5),fract(sin(pa*3.7)*437.5)); float ra=abs(texture(uN3,g*1.05+j).b-.5+(texture(uN3,g*3.7+j.yzx).r-.5)*.33); float vi=ss(.52,.62,texture(uN3,e*.5+j.zxy).g); float fi=ss(.016,.004,ra)*vi*exp(-abs(s)*1.7)*fx*(1.-f*.75); c+=mix(lu,vec3(1.),.65)*fi*2.2+lu*exp(-ra*34.)*vi*.7*exp(-abs(s)*2.2)*fx*(1.-f)*.55; }\n o=vec4(max(c,vec3(0.)),1.); }";
}
    }

    private void inicio12() {
{
this.Fx_574 = new Jo(F3, this.COR_513, ((Fn) (e_, a_) -> this.fimcor_4424((Arr) (Js.arg(a_, 0)))), this.DIVIDE_573, ((Fn) (e_, a_) -> this.firme_4425((Jo) (Js.arg(a_, 0)))), this.U_504, ((Fn) (e_, a_) -> this.mat_4426((Jo) (Js.arg(a_, 0)))), ((Fn) (e_, a_) -> this.ruido3_4427()), Tc.GLSL3, this.MUNDO_V_553, this.MUNDO_F_530, this.GENTE_V_554, this.GENTE_F_531, this.MATO_V_555, this.MATO_F_532, this.BLOCO_V_556, this.BLOCO_F_533, this.CEU_V_557, ((Fn) (e_, a_) -> this.ceu_4428((String) (Js.arg(a_, 0)),Js.arg(a_, 1))), this.TELA_V_564, ((Fn) (e_, a_) -> this.volume_4429((String) (Js.arg(a_, 0)))), ((Fn) (e_, a_) -> this.volumeCru_4430(Js.arg(a_, 0))), this.RUIDO_508, this.COMUM_506, this.LUZ_507, this.DESCE_569, this.SOBE_570, this.SAI_571, this.MIST_572);
}
    }
}
