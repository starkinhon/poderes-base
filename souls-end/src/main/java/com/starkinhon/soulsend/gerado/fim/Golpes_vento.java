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
    Jo Vento_3486;
    String B_3891;
    String FORA_3892;
    Jo DE_3893;
    Jo G_3894;

    void liga(Tudo t) {
        m_golpes_glsl = t.golpes_glsl;
        m_fx = t.fx;
        m_palco = t.palco;
    }
    void inicia() {
        inicio0();
        inicio1();
    }


    Jo Fios_7267(Jo P_3930, Arr L_3931) {
return this.peca_7818(P_3930, L_3931, this.faixa_7819(18., 2., ((Fn) (eu7820, a7820) -> {
final Object u_3932 = Js.arg(a7820, 0);
final Object w_3933 = Js.arg(a7820, 1);
return new Arr(u_3932, (Object) (((Js.n(w_3933)) * 2.) - 1.), (Object) (0.));
})), new Jo(F2, ((Fn) (eu7821, a7821) -> {
final Object l_3934 = Js.arg(a7821, 0);
return new Arr((Object) (((V3) (p8.g(l_3934))).x), (Object) (((V3) (p9.g(l_3934))).y), (Object) (((V3) (p10.g(l_3934))).z), (Object) (p11.d(l_3934)));
}), ((Fn) (eu7822, a7822) -> {
double dt0;
final Object l_3935 = Js.arg(a7822, 0);
return (Js.b(p20.g(l_3935))) ? (new Arr((Object) (p12.d(l_3935)), (Object) (p13.d(l_3935)), (Object) (p14.d(l_3935)), (Object) (Js.b((dt0 = p15.d(l_3935))) ? dt0 : 0.))) : (new Arr((Object) (((V3) (p16.g(l_3935))).x), (Object) (((V3) (p17.g(l_3935))).y), (Object) (((V3) (p18.g(l_3935))).z), (Object) (p19.d(l_3935))));
}), ((Fn) (eu7823, a7823) -> {
final Object l_3936 = Js.arg(a7823, 0);
return new Arr((Object) (p21.d(l_3936)), (Object) (p22.d(l_3936)), (Object) (p23.d(l_3936)), (Object) ((Js.b(p24.g(l_3936))) ? 1. : 0.));
})), (String) (p25.g(this.G_3894)), (String) (p26.g(this.G_3894)), new Jo().copiaDe(this.m_palco.ALFA_965).copiaDe(this.DE_3893), 9.);
    }

    Jo Bolos_7319(Jo P_3938, Arr L_3939) {
return this.peca_7818(P_3938, L_3939, Geo.esfera(1., 20., 14.), new Jo(F2, ((Fn) (eu7856, a7856) -> {
final Object l_3940 = Js.arg(a7856, 0);
return new Arr((Object) (((V3) (p27.g(l_3940))).x), (Object) (((V3) (p28.g(l_3940))).y), (Object) (((V3) (p29.g(l_3940))).z), (Object) (p30.d(l_3940)));
}), ((Fn) (eu7857, a7857) -> {
final Object l_3941 = Js.arg(a7857, 0);
return new Arr((Object) (((V3) (p31.g(l_3941))).x), (Object) (((V3) (p32.g(l_3941))).y), (Object) (((V3) (p33.g(l_3941))).z), (Object) (p34.d(l_3941)));
}), ((Fn) (eu7858, a7858) -> {
final Object l_3942 = Js.arg(a7858, 0);
final Object i_3943 = Js.arg(a7858, 1);
return new Arr((Object) (p35.d(l_3942)), (Object) ((((Js.n(i_3943)) * 0.618)) % 1.), (Object) ((Js.b(p36.g(l_3942))) ? 1. : 0.), (Object) (0.));
})), (String) (p37.g(this.G_3894)), (String) (p38.g(this.G_3894)), new Jo().copiaDe(this.m_palco.ALFA_965).com("side", (Object) (Tc.FrontSide)).com("depthWrite", (Object) (false)), 4.);
    }

    Jo Casca_7320(Jo P_3945) {
final Jo q_3946 = new Jo(F3, new Jo(F4, new V3()), new Jo(F4, new V3(0., 0., 1.)), new Jo(F4, (Object) (1.)), new Jo(F4, (Object) (6.)), new Jo(F4, (Object) (0.)));
final Mesh m_3947 = this.m_palco.bota_6973(this.faixa_7819(30., 40., ((Fn) (eu7859, a7859) -> {
final Object u_3948 = Js.arg(a7859, 0);
final Object w_3949 = Js.arg(a7859, 1);
return new Arr(u_3948, (Object) ((Js.n(w_3949)) * 6.28319), (Object) (0.));
})), this.m_fx.mat_6950(new Jo().com("vertexShader", (String) (p39.g(this.G_3894))).com("fragmentShader", (String) (p40.g(this.G_3894))).com("uniforms", q_3946).copiaDe(this.m_palco.ALFA_965).copiaDe(this.DE_3893)), (Object) (8.), (Object) null);
return new Jo(F5, ((Fn) (eu7860, a7860) -> {
final Object f_3950 = Js.arg(a7860, 0);
final Object c_3951 = Js.arg(a7860, 1);
final Object d_3952 = Js.arg(a7860, 2);
final Object r_3953 = Js.arg(a7860, 3);
final Object co_3954 = Js.arg(a7860, 4);
m_3947.visible = (Js.n(f_3950)) > 0.01;
if (!(m_3947.visible)) {
return null;
}
p42.p((Jo) (p41.g(q_3946)), f_3950);
Js.nada(((V3) (p44.g((Jo) (p43.g(q_3946))))).copy(c_3951));
Js.nada(((V3) (p46.g((Jo) (p45.g(q_3946))))).copy(d_3952));
p48.p((Jo) (p47.g(q_3946)), r_3953);
p50.p((Jo) (p49.g(q_3946)), co_3954);
return null;
}));
    }

    Jo peca_7818(Jo P_3914, Arr L_3915, Geo geo_3916, Jo at_3917, String V_3918, String F_3919, Jo o_3920, double ordem_3921) {
final Jo q_3922 = new Jo(F6, new Jo(F4, (Object) (0.)));
final Mesh m_3923 = this.m_palco.bota_6973(this.junta_8104(geo_3916, L_3915, at_3917), this.m_fx.mat_6950(new Jo().com("vertexShader", V_3918).com("fragmentShader", F_3919).com("uniforms", q_3922).copiaDe(o_3920)), (Object) (ordem_3921), (Object) null);
final double t0_3924 = Js.minDe(Js.junta(Js.esp(L_3915.map(((Fn) (eu8105, a8105) -> {
final Object l_3925 = Js.arg(a8105, 0);
return (Object) (p51.d(l_3925));
})))));
final double t1_3926 = Js.maxDe(Js.junta(Js.esp(L_3915.map(((Fn) (eu8106, a8106) -> {
final Object l_3927 = Js.arg(a8106, 0);
return (Object) ((p52.d(l_3927)) + (p53.d(l_3927)));
})))));
return new Jo(F5, ((Fn) (eu8107, a8107) -> {
final Object t_3928 = Js.arg(a8107, 0);
p55.p((Jo) (p54.g(q_3922)), t_3928);
m_3923.visible = ((Js.n(t_3928)) > t0_3924) && ((Js.n(t_3928)) < t1_3926);
return null;
}));
    }

    Geo faixa_7819(double n_3902, double m_3903, Object f_3904) {
final Arr p_3905 = new Arr();
final Arr I_3906 = new Arr();
{
double i_3907 = 0.;
for (; (i_3907 <= n_3902); i_3907 = i_3907 + 1.) {
{
double j_3908 = 0.;
for (; (j_3908 <= m_3903); j_3908 = j_3908 + 1.) {
p_3905.push(Js.junta(Js.esp((Arr) (Js.ch(f_3904, (Object) (i_3907 / n_3902), (Object) (j_3908 / m_3903))))));
}
}
}
}
{
double i_3909 = 0.;
for (; (i_3909 < n_3902); i_3909 = i_3909 + 1.) {
{
double j_3910 = 0.;
for (; (j_3910 < m_3903); j_3910 = j_3910 + 1.) {
final double a_3911 = (i_3909 * (m_3903 + 1.)) + j_3910;
I_3906.push((Object) (a_3911), (Object) (a_3911 + 1.), (Object) ((a_3911 + m_3903) + 1.), (Object) (a_3911 + 1.), (Object) ((a_3911 + m_3903) + 2.), (Object) ((a_3911 + m_3903) + 1.));
}
}
}
}
final Geo g_3912 = new Geo();
g_3912.setAttribute("position", At.f32(p_3905, 3.));
g_3912.setIndex(I_3906);
return g_3912;
    }

    Geo junta_8104(Geo geo_3896, Arr L_3897, Jo at_3898) {
final Geo g_3899 = Geo.copias();
g_3899.index = geo_3896.index;
Js.nada((At) (p57.p(g_3899.attributes, (At) (p56.g(geo_3896.attributes)))));
for (String s8804 : Js.nomes(at_3898)) {
final String k_3900 = s8804;
g_3899.setAttribute(k_3900, At.copia(new Num.F32(L_3897.flatMap(Js.get(at_3898, k_3900))), 4.));
}
g_3899.instanceCount = (double) L_3897.n;
return g_3899;
    }

    private void inicio0() {
{
this.B_3891 = (String) (p1.g(this.m_golpes_glsl.G_1193));
this.FORA_3892 = "gl_Position=vec4(2.,2.,2.,1.);";
this.DE_3893 = new Jo(F0, (Object) (true), (Object) (false), (Object) (Tc.DoubleSide));
}
{
this.G_3894 = new Jo();
}
{
Js.nada((String) (p2.p(this.G_3894, this.B_3891 + ("in vec4 iA,iB,iC; uniform float uK; out vec2 vU; flat out float vF; vec3 em(float u,float q){ if(iC.w>.5){ float a=iB.y+iC.z*q-iB.z*(1.-u); return iA.xyz+vec3(sin(a)*iB.x,iB.w*(u-.5),cos(a)*iB.x); } return iA.xyz+iB.xyz*(iC.z*q+iB.w*(u-1.)*min(1.,q/iC.y*4.)); }\nvoid main(){ float q=uK-iA.w, k=q/iC.y, u=position.x; vU=vec2(u,position.y); vF=k; if(k<=0.||k>=1.){ " + this.FORA_3892 + " return; } vec3 p=em(u,q), t=normalize(em(u+.02,q)-em(u-.02,q)), s=normalize(cross(t,p-uCam)+1e-5); float d=length(p-uCam), g=max(iC.x,d*.0011)*sin(3.1416*pow(u,.7))*(1.-k*k); gl_Position=projectionMatrix*viewMatrix*vec4(p+s*g*position.y,1.); }"))));
}
{
Js.nada((String) (p3.p(this.G_3894, this.B_3891 + ("in vec2 vU; flat in float vF; out vec4 o; void main(){ float a=.72*ss(0.,.18,vU.x)*ss(1.,.9,vU.x)*(1.-vF)*ss(1.,.35,abs(vU.y)); o=vec4(mix(vec3(.84,.97,.88),vec3(1.),vU.x)*mix(1.,.62,uNoite)*a,a*.9); }"))));
}
{
Js.nada((String) (p4.p(this.G_3894, this.B_3891 + ("uniform vec3 uC,uD; uniform float uRa,uCo; out vec3 vQ; out vec3 vW,vN; void main(){ float u=position.x, a=position.y; vec3 x=normalize(cross(vec3(0.,1.,0.),uD)), y=cross(uD,x), r=x*cos(a)+y*sin(a); float R=uRa*(pow(u+.004,.42)*(1.+.55*u))*(1.+.10*gn(vec3(cos(a)*2.,sin(a)*2.,u*4.+uT*11.))); vQ=vec3(u,cos(a),sin(a)); vW=uC+uD*(uRa*.95-u*uCo)+r*R; vN=r; gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }"))));
}
{
Js.nada((String) (p5.p(this.G_3894, this.B_3891 + ("uniform float uF; in vec3 vQ,vW,vN; out vec4 o; void main(){ float u=floor(vQ.x*48.)/48.; vec2 a=floor(vQ.yz*9.)/9.; float n=gn(vec3(vQ.yz*5.5,u*1.4+uT*6.5))+.45*gn(vec3(a*3.,u*5.+uT*15.)), l=ss(.06+.30*u,.34+.34*u,n), nariz=exp(-vQ.x*11.)*.55, bo=1.-abs(dot(normalize(vN),normalize(uCam-vW))); float al=(l*.62+nariz*(.35+.65*bo))*ss(1.,.35,vQ.x)*uF*ss(.5,2.2,length(vW-uCam)); if(al<.008) discard; o=vec4(mix(vec3(.80,.95,.84),vec3(1.),nariz+.5*l)*mix(1.,.62,uNoite)*al,al*.85); }"))));
}
    }

    private void inicio1() {
{
Js.nada((String) (p6.p(this.G_3894, this.B_3891 + ("in vec4 iA,iB,iC; uniform float uK; out vec3 vN,vO,vW; flat out vec3 vI; void main(){ float q=uK-iA.w, k=q/iC.x, s=iC.y*61.; vI=vec3(k,s,iC.z); vN=vO=vW=vec3(0.); if(k<=0.||k>=1.){ " + this.FORA_3892 + " return; } vec3 n=position; vec2 e=vec2(.16,0.); float g=gn(n*1.35+s-vec3(0.,k*.9,0.))*.34+gn(n*3.1+s*1.7)*.22+gn(n*6.3+s)*.09; vec3 gr=vec3(gn((n+e.xyy)*1.35+s),gn((n+e.yxy)*1.35+s),gn((n+e.yyx)*1.35+s))-gn(n*1.35+s);\n float R=1.6*iB.w*(.25+.75*(1.-exp(-k*6.)))*(1.+.5*k)*ss(1.,.3,k); vec3 p=iA.xyz+iB.xyz*(1.-exp(-q*3.))/3.+vec3(0.,.35*q,0.)+n*(1.+g)*R*vec3(1.+.25*sin(s),.8,1.+.25*cos(s*1.3)); vN=normalize(n-gr*2.4); vO=n; vW=p; gl_Position=projectionMatrix*viewMatrix*vec4(p,1.); }"))));
}
{
Js.nada((String) (p7.p(this.G_3894, ((this.m_fx.COMUM_739 + this.m_fx.LUZ_740) + this.m_fx.RUIDO_741) + ("in vec3 vN,vO,vW; flat in vec3 vI; out vec4 o; void main(){ float z=gn(vO*2.1+vI.y)*.7+gn(vO*4.8+vI.y)*.45+gn(vO*10.+vI.y)*.25;  vec3 n=normalize(vN); float l=ss(-.5,.7,dot(n,normalize(vec3(-.4,.85,-.3)))+z*.24); l=mix(floor(l*5.+.5)/5.,l,.5); vec3 c=mix(mix(vec3(.60,.43,.22),vec3(.93,.75,.46),l),mix(vec3(.47,.44,.40),vec3(.80,.77,.71),l),vI.z); float q=max(dot(normalize(vO),normalize(uCam-vW)),0.), al=ss(.10,.80,q+z*.30)*.74*(1.-pow(vI.x,1.6))*ss(1.2,3.6,length(vW-uCam)); if(al<.01) discard; o=vec4(neblina(ilumina(c,vW,n,1.,1.,.3),vW)*al,al); }"))));
}
{
this.Vento_3486 = new Jo(F1, ((Fn) (e_, a_) -> this.Fios_7267((Jo) (Js.arg(a_, 0)),(Arr) (Js.arg(a_, 1)))), ((Fn) (e_, a_) -> this.Bolos_7319((Jo) (Js.arg(a_, 0)),(Arr) (Js.arg(a_, 1)))), ((Fn) (e_, a_) -> this.Casca_7320((Jo) (Js.arg(a_, 0)))));
}
    }
}
