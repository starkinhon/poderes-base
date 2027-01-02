// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.fim;

import com.starkinhon.poderes.teatro.*;

@SuppressWarnings({"unused", "RedundantCast", "unchecked"})
public final class Golpes_vento {
    Golpes_glsl m_golpes_glsl;
    Fx m_fx;
    Palco m_palco;
    private static final Ps p1 = new Ps("BASE");
    private static final Ps p2 = new Ps("fioV");
    private static final Ps p3 = new Ps("fioF");
    private static final Ps p4 = new Ps("casV");
    private static final Ps p5 = new Ps("casF");
    private static final Ps p6 = new Ps("bolV");
    private static final Ps p7 = new Ps("bolF");
    private static final Ps p8 = new Ps("p");
    private static final Ps p9 = new Ps("p");
    private static final Ps p10 = new Ps("p");
    private static final Ps p11 = new Ps("t");
    private static final Ps p12 = new Ps("R");
    private static final Ps p13 = new Ps("a");
    private static final Ps p14 = new Ps("arco");
    private static final Ps p15 = new Ps("sobe");
    private static final Ps p16 = new Ps("d");
    private static final Ps p17 = new Ps("d");
    private static final Ps p18 = new Ps("d");
    private static final Ps p19 = new Ps("L");
    private static final Ps p20 = new Ps("R");
    private static final Ps p21 = new Ps("g");
    private static final Ps p22 = new Ps("dura");
    private static final Ps p23 = new Ps("vel");
    private static final Ps p24 = new Ps("R");
    private static final Ps p25 = new Ps("fioV");
    private static final Ps p26 = new Ps("fioF");
    private static final Ps p27 = new Ps("p");
    private static final Ps p28 = new Ps("p");
    private static final Ps p29 = new Ps("p");
    private static final Ps p30 = new Ps("t");
    private static final Ps p31 = new Ps("v");
    private static final Ps p32 = new Ps("v");
    private static final Ps p33 = new Ps("v");
    private static final Ps p34 = new Ps("g");
    private static final Ps p35 = new Ps("dura");
    private static final Ps p36 = new Ps("pedra");
    private static final Ps p37 = new Ps("bolV");
    private static final Ps p38 = new Ps("bolF");
    private static final Ps p39 = new Ps("casV");
    private static final Ps p40 = new Ps("casF");
    private static final Ps p41 = new Ps("uF");
    private static final Ps p42 = new Ps("value");
    private static final Ps p43 = new Ps("uC");
    private static final Ps p44 = new Ps("value");
    private static final Ps p45 = new Ps("uD");
    private static final Ps p46 = new Ps("value");
    private static final Ps p47 = new Ps("uRa");
    private static final Ps p48 = new Ps("value");
    private static final Ps p49 = new Ps("uCo");
    private static final Ps p50 = new Ps("value");
    private static final Ps p51 = new Ps("t");
    private static final Ps p52 = new Ps("t");
    private static final Ps p53 = new Ps("dura");
    private static final Ps p54 = new Ps("uK");
    private static final Ps p55 = new Ps("value");
    private static final Ps p56 = new Ps("position");
    private static final Ps p57 = new Ps("position");
    private static final Forma F0 = Forma.de("transparent", "depthWrite", "side");
    private static final Forma F1 = Forma.de("Fios", "Bolos", "Casca");
    private static final Forma F2 = Forma.de("iA", "iB", "iC");
    private static final Forma F3 = Forma.de("uC", "uD", "uRa", "uCo", "uF");
    private static final Forma F4 = Forma.de("value");
    private static final Forma F5 = Forma.de("em");
    private static final Forma F6 = Forma.de("uK");
    Jo Vento_3516;
    String B_3925;
    String FORA_3926;
    Jo DE_3927;
    Jo G_3928;

    void liga(Tudo t) {
        m_golpes_glsl = t.golpes_glsl;
        m_fx = t.fx;
        m_palco = t.palco;
    }
    void inicia() {
        inicio0();
        inicio1();
    }


    Jo Fios_7434(Jo P_3964, Arr L_3965) {
return this.peca_7997(P_3964, L_3965, this.faixa_7998(18., 2., ((Fn) (eu7999, a7999) -> {
final Object u_3966 = Js.arg(a7999, 0);
final Object w_3967 = Js.arg(a7999, 1);
return new Arr(u_3966, (Object) (((Js.n(w_3967)) * 2.) - 1.), (Object) (0.));
})), new Jo(F2, ((Fn) (eu8000, a8000) -> {
final Object l_3968 = Js.arg(a8000, 0);
return new Arr((Object) (((V3) (p8.g(l_3968))).x), (Object) (((V3) (p9.g(l_3968))).y), (Object) (((V3) (p10.g(l_3968))).z), (Object) (p11.d(l_3968)));
}), ((Fn) (eu8001, a8001) -> {
double dt0;
final Object l_3969 = Js.arg(a8001, 0);
return (Js.b(p20.g(l_3969))) ? (new Arr((Object) (p12.d(l_3969)), (Object) (p13.d(l_3969)), (Object) (p14.d(l_3969)), (Object) (Js.b((dt0 = p15.d(l_3969))) ? dt0 : 0.))) : (new Arr((Object) (((V3) (p16.g(l_3969))).x), (Object) (((V3) (p17.g(l_3969))).y), (Object) (((V3) (p18.g(l_3969))).z), (Object) (p19.d(l_3969))));
}), ((Fn) (eu8002, a8002) -> {
final Object l_3970 = Js.arg(a8002, 0);
return new Arr((Object) (p21.d(l_3970)), (Object) (p22.d(l_3970)), (Object) (p23.d(l_3970)), (Object) ((Js.b(p24.g(l_3970))) ? 1. : 0.));
})), (String) (p25.g(this.G_3928)), (String) (p26.g(this.G_3928)), new Jo().copiaDe(this.m_palco.ALFA_966).copiaDe(this.DE_3927), 9.);
    }

    Jo Bolos_7489(Jo P_3972, Arr L_3973) {
return this.peca_7997(P_3972, L_3973, Geo.esfera(1., 20., 14.), new Jo(F2, ((Fn) (eu8035, a8035) -> {
final Object l_3974 = Js.arg(a8035, 0);
return new Arr((Object) (((V3) (p27.g(l_3974))).x), (Object) (((V3) (p28.g(l_3974))).y), (Object) (((V3) (p29.g(l_3974))).z), (Object) (p30.d(l_3974)));
}), ((Fn) (eu8036, a8036) -> {
final Object l_3975 = Js.arg(a8036, 0);
return new Arr((Object) (((V3) (p31.g(l_3975))).x), (Object) (((V3) (p32.g(l_3975))).y), (Object) (((V3) (p33.g(l_3975))).z), (Object) (p34.d(l_3975)));
}), ((Fn) (eu8037, a8037) -> {
final Object l_3976 = Js.arg(a8037, 0);
final Object i_3977 = Js.arg(a8037, 1);
return new Arr((Object) (p35.d(l_3976)), (Object) ((((Js.n(i_3977)) * 0.618)) % 1.), (Object) ((Js.b(p36.g(l_3976))) ? 1. : 0.), (Object) (0.));
})), (String) (p37.g(this.G_3928)), (String) (p38.g(this.G_3928)), new Jo().copiaDe(this.m_palco.ALFA_966).com("side", (Object) (Tc.FrontSide)).com("depthWrite", (Object) (false)), 4.);
    }

    Jo Casca_7490(Jo P_3979) {
final Jo q_3980 = new Jo(F3, new Jo(F4, new V3()), new Jo(F4, new V3(0., 0., 1.)), new Jo(F4, (Object) (1.)), new Jo(F4, (Object) (6.)), new Jo(F4, (Object) (0.)));
final Mesh m_3981 = this.m_palco.bota_7132(this.faixa_7998(30., 40., ((Fn) (eu8038, a8038) -> {
final Object u_3982 = Js.arg(a8038, 0);
final Object w_3983 = Js.arg(a8038, 1);
return new Arr(u_3982, (Object) ((Js.n(w_3983)) * 6.28319), (Object) (0.));
})), this.m_fx.mat_7109(new Jo().com("vertexShader", (String) (p39.g(this.G_3928))).com("fragmentShader", (String) (p40.g(this.G_3928))).com("uniforms", q_3980).copiaDe(this.m_palco.ALFA_966).copiaDe(this.DE_3927)), (Object) (8.), (Object) null);
return new Jo(F5, ((Fn) (eu8039, a8039) -> {
final Object f_3984 = Js.arg(a8039, 0);
final Object c_3985 = Js.arg(a8039, 1);
final Object d_3986 = Js.arg(a8039, 2);
final Object r_3987 = Js.arg(a8039, 3);
final Object co_3988 = Js.arg(a8039, 4);
m_3981.visible = (Js.n(f_3984)) > 0.01;
if (!(m_3981.visible)) {
return null;
}
p42.p((Jo) (p41.g(q_3980)), f_3984);
Js.nada(((V3) (p44.g((Jo) (p43.g(q_3980))))).copy(c_3985));
Js.nada(((V3) (p46.g((Jo) (p45.g(q_3980))))).copy(d_3986));
p48.p((Jo) (p47.g(q_3980)), r_3987);
p50.p((Jo) (p49.g(q_3980)), co_3988);
return null;
}));
    }

    Jo peca_7997(Jo P_3948, Arr L_3949, Geo geo_3950, Jo at_3951, String V_3952, String F_3953, Jo o_3954, double ordem_3955) {
final Jo q_3956 = new Jo(F6, new Jo(F4, (Object) (0.)));
final Mesh m_3957 = this.m_palco.bota_7132(this.junta_8300(geo_3950, L_3949, at_3951), this.m_fx.mat_7109(new Jo().com("vertexShader", V_3952).com("fragmentShader", F_3953).com("uniforms", q_3956).copiaDe(o_3954)), (Object) (ordem_3955), (Object) null);
final double t0_3958 = Js.minDe(Js.junta(Js.esp(L_3949.map(((Fn) (eu8301, a8301) -> {
final Object l_3959 = Js.arg(a8301, 0);
return (Object) (p51.d(l_3959));
})))));
final double t1_3960 = Js.maxDe(Js.junta(Js.esp(L_3949.map(((Fn) (eu8302, a8302) -> {
final Object l_3961 = Js.arg(a8302, 0);
return (Object) ((p52.d(l_3961)) + (p53.d(l_3961)));
})))));
return new Jo(F5, ((Fn) (eu8303, a8303) -> {
final Object t_3962 = Js.arg(a8303, 0);
p55.p((Jo) (p54.g(q_3956)), t_3962);
m_3957.visible = ((Js.n(t_3962)) > t0_3958) && ((Js.n(t_3962)) < t1_3960);
return null;
}));
    }

    Geo faixa_7998(double n_3936, double m_3937, Object f_3938) {
final Arr p_3939 = new Arr();
final Arr I_3940 = new Arr();
{
double i_3941 = 0.;
for (; (i_3941 <= n_3936); i_3941 = i_3941 + 1.) {
{
double j_3942 = 0.;
for (; (j_3942 <= m_3937); j_3942 = j_3942 + 1.) {
p_3939.push(Js.junta(Js.esp((Arr) (Js.ch(f_3938, (Object) (i_3941 / n_3936), (Object) (j_3942 / m_3937))))));
}
}
}
}
{
double i_3943 = 0.;
for (; (i_3943 < n_3936); i_3943 = i_3943 + 1.) {
{
double j_3944 = 0.;
for (; (j_3944 < m_3937); j_3944 = j_3944 + 1.) {
final double a_3945 = (i_3943 * (m_3937 + 1.)) + j_3944;
I_3940.push((Object) (a_3945), (Object) (a_3945 + 1.), (Object) ((a_3945 + m_3937) + 1.), (Object) (a_3945 + 1.), (Object) ((a_3945 + m_3937) + 2.), (Object) ((a_3945 + m_3937) + 1.));
}
}
}
}
final Geo g_3946 = new Geo();
g_3946.setAttribute("position", At.f32(p_3939, 3.));
g_3946.setIndex(I_3940);
return g_3946;
    }

    Geo junta_8300(Geo geo_3930, Arr L_3931, Jo at_3932) {
final Geo g_3933 = Geo.copias();
g_3933.index = geo_3930.index;
Js.nada((At) (p57.p(g_3933.attributes, (At) (p56.g(geo_3930.attributes)))));
for (String s9012 : Js.nomes(at_3932)) {
final String k_3934 = s9012;
g_3933.setAttribute(k_3934, At.copia(new Num.F32(L_3931.flatMap(Js.get(at_3932, k_3934))), 4.));
}
g_3933.instanceCount = (double) L_3931.n;
return g_3933;
    }

    private void inicio0() {
{
this.B_3925 = (String) (p1.g(this.m_golpes_glsl.G_1194));
this.FORA_3926 = "gl_Position=vec4(2.,2.,2.,1.);";
this.DE_3927 = new Jo(F0, (Object) (true), (Object) (false), (Object) (Tc.DoubleSide));
}
{
this.G_3928 = new Jo();
}
{
Js.nada((String) (p2.p(this.G_3928, this.B_3925 + ("in vec4 iA,iB,iC; uniform float uK; out vec2 vU; flat out float vF; vec3 em(float u,float q){ if(iC.w>.5){ float a=iB.y+iC.z*q-iB.z*(1.-u); return iA.xyz+vec3(sin(a)*iB.x,iB.w*(u-.5),cos(a)*iB.x); } return iA.xyz+iB.xyz*(iC.z*q+iB.w*(u-1.)*min(1.,q/iC.y*4.)); }\nvoid main(){ float q=uK-iA.w, k=q/iC.y, u=position.x; vU=vec2(u,position.y); vF=k; if(k<=0.||k>=1.){ " + this.FORA_3926 + " return; } vec3 p=em(u,q), t=normalize(em(u+.02,q)-em(u-.02,q)), s=normalize(cross(t,p-uCam)+1e-5); float d=length(p-uCam), g=max(iC.x,d*.0011)*sin(3.1416*pow(u,.7))*(1.-k*k); gl_Position=projectionMatrix*viewMatrix*vec4(p+s*g*position.y,1.); }"))));
}
{
Js.nada((String) (p3.p(this.G_3928, this.B_3925 + ("in vec2 vU; flat in float vF; out vec4 o; void main(){ float a=.72*ss(0.,.18,vU.x)*ss(1.,.9,vU.x)*(1.-vF)*ss(1.,.35,abs(vU.y)); o=vec4(mix(vec3(.84,.97,.88),vec3(1.),vU.x)*mix(1.,.62,uNoite)*a,a*.9); }"))));
}
{
Js.nada((String) (p4.p(this.G_3928, this.B_3925 + ("uniform vec3 uC,uD; uniform float uRa,uCo; out vec3 vQ; out vec3 vW,vN; void main(){ float u=position.x, a=position.y; vec3 x=normalize(cross(vec3(0.,1.,0.),uD)), y=cross(uD,x), r=x*cos(a)+y*sin(a); float R=uRa*(pow(u+.004,.42)*(1.+.55*u))*(1.+.10*gn(vec3(cos(a)*2.,sin(a)*2.,u*4.+uT*11.))); vQ=vec3(u,cos(a),sin(a)); vW=uC+uD*(uRa*.95-u*uCo)+r*R; vN=r; gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }"))));
}
{
Js.nada((String) (p5.p(this.G_3928, this.B_3925 + ("uniform float uF; in vec3 vQ,vW,vN; out vec4 o; void main(){ float u=floor(vQ.x*48.)/48.; vec2 a=floor(vQ.yz*9.)/9.; float n=gn(vec3(vQ.yz*5.5,u*1.4+uT*6.5))+.45*gn(vec3(a*3.,u*5.+uT*15.)), l=ss(.06+.30*u,.34+.34*u,n), nariz=exp(-vQ.x*11.)*.55, bo=1.-abs(dot(normalize(vN),normalize(uCam-vW))); float al=(l*.62+nariz*(.35+.65*bo))*ss(1.,.35,vQ.x)*uF*ss(.5,2.2,length(vW-uCam)); if(al<.008) discard; o=vec4(mix(vec3(.80,.95,.84),vec3(1.),nariz+.5*l)*mix(1.,.62,uNoite)*al,al*.85); }"))));
}
    }

    private void inicio1() {
{
Js.nada((String) (p6.p(this.G_3928, this.B_3925 + ("in vec4 iA,iB,iC; uniform float uK; out vec3 vN,vO,vW; flat out vec3 vI; void main(){ float q=uK-iA.w, k=q/iC.x, s=iC.y*61.; vI=vec3(k,s,iC.z); vN=vO=vW=vec3(0.); if(k<=0.||k>=1.){ " + this.FORA_3926 + " return; } vec3 n=position; vec2 e=vec2(.16,0.); float g=gn(n*1.35+s-vec3(0.,k*.9,0.))*.34+gn(n*3.1+s*1.7)*.22+gn(n*6.3+s)*.09; vec3 gr=vec3(gn((n+e.xyy)*1.35+s),gn((n+e.yxy)*1.35+s),gn((n+e.yyx)*1.35+s))-gn(n*1.35+s);\n float R=1.6*iB.w*(.25+.75*(1.-exp(-k*6.)))*(1.+.5*k)*ss(1.,.3,k); vec3 p=iA.xyz+iB.xyz*(1.-exp(-q*3.))/3.+vec3(0.,.35*q,0.)+n*(1.+g)*R*vec3(1.+.25*sin(s),.8,1.+.25*cos(s*1.3)); vN=normalize(n-gr*2.4); vO=n; vW=p; gl_Position=projectionMatrix*viewMatrix*vec4(p,1.); }"))));
}
{
Js.nada((String) (p7.p(this.G_3928, ((this.m_fx.COMUM_740 + this.m_fx.LUZ_741) + this.m_fx.RUIDO_742) + ("in vec3 vN,vO,vW; flat in vec3 vI; out vec4 o; void main(){ float z=gn(vO*2.1+vI.y)*.7+gn(vO*4.8+vI.y)*.45+gn(vO*10.+vI.y)*.25;  vec3 n=normalize(vN); float l=ss(-.5,.7,dot(n,normalize(vec3(-.4,.85,-.3)))+z*.24); l=mix(floor(l*5.+.5)/5.,l,.5); vec3 c=mix(mix(vec3(.60,.43,.22),vec3(.93,.75,.46),l),mix(vec3(.47,.44,.40),vec3(.80,.77,.71),l),vI.z); float q=max(dot(normalize(vO),normalize(uCam-vW)),0.), al=ss(.10,.80,q+z*.30)*.74*(1.-pow(vI.x,1.6))*ss(1.2,3.6,length(vW-uCam)); if(al<.01) discard; o=vec4(neblina(ilumina(c,vW,n,1.,1.,.3),vW)*al,al); }"))));
}
{
this.Vento_3516 = new Jo(F1, ((Fn) (e_, a_) -> this.Fios_7434((Jo) (Js.arg(a_, 0)),(Arr) (Js.arg(a_, 1)))), ((Fn) (e_, a_) -> this.Bolos_7489((Jo) (Js.arg(a_, 0)),(Arr) (Js.arg(a_, 1)))), ((Fn) (e_, a_) -> this.Casca_7490((Jo) (Js.arg(a_, 0)))));
}
    }
}
