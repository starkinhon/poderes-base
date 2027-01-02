// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.dama;

import com.starkinhon.poderes.teatro.*;

@SuppressWarnings({"unused", "RedundantCast", "unchecked"})
public final class Golpes_dama {
    Golpes_pecas m_golpes_pecas;
    Golpes_vidro m_golpes_vidro;
    Palco m_palco;
    Fx m_fx;
    Cena m_cena;
    Golpes_glsl m_golpes_glsl;
    Rig m_rig;
    Comum m_comum;
    private static final Ps p1 = new Ps("v");
    private static final Ps p2 = new Ps("TAU");
    private static final Ps p3 = new Ps("su");
    private static final Ps p4 = new Ps("cl");
    private static final Ps p5 = new Ps("mx");
    private static final Ps p6 = new Ps("g");
    private static final Ps p7 = new Ps("position");
    private static final Ps p8 = new Ps("position");
    private static final Ps p9 = new Ps("q");
    private static final Ps p10 = new Ps("q");
    private static final Ps p11 = new Ps("m");
    private static final Ps p12 = new Ps("m");
    private static final Ps p13 = new Ps("q");
    private static final Ps p14 = new Ps("uSumC");
    private static final Ps p15 = new Ps("value");
    private static final Ps p16 = new Ps("P");
    private static final Ps p17 = new Ps("body");
    private static final Ps p18 = new Ps("g");
    private static final Ps p19 = new Ps("position");
    private static final Ps p20 = new Ps("P");
    private static final Ps p21 = new Ps("P");
    private static final Ps p22 = new Ps("g");
    private static final Ps p23 = new Ps("g");
    private static final Ps p24 = new Ps("position");
    private static final Ps p25 = new Ps("g");
    private static final Ps p26 = new Ps("ceuD");
    private static final Ps p27 = new Ps("ceuD");
    private static final Ps p28 = new Ps("saia");
    private static final Ps p29 = new Ps("corpo");
    private static final Ps p30 = new Ps("m");
    private static final Ps p31 = new Ps("uRim");
    private static final Ps p32 = new Ps("value");
    private static final Ps p33 = new Ps("s");
    private static final Ps p34 = new Ps("x");
    private static final Ps p35 = new Ps("y");
    private static final Ps p36 = new Ps("z");
    private static final Ps p37 = new Ps("yaw");
    private static final Ps p38 = new Ps("vento");
    private static final Ps p39 = new Ps("sobe");
    private static final Ps p40 = new Ps("sum");
    private static final Ps p41 = new Ps("res");
    private static final Ps p42 = new Ps("abre");
    private static final Ps p43 = new Ps("g");
    private static final Ps p44 = new Ps("m");
    private static final Ps p45 = new Ps("uSum");
    private static final Ps p46 = new Ps("value");
    private static final Ps p47 = new Ps("saia");
    private static final Ps p48 = new Ps("em");
    private static final Ps p49 = new Ps("corpo");
    private static final Ps p50 = new Ps("em");
    private static final Ps p51 = new Ps("vol");
    private static final Ps p52 = new Ps("uOuro");
    private static final Ps p53 = new Ps("value");
    private static final Ps p54 = new Ps("uCorL");
    private static final Ps p55 = new Ps("value");
    private static final Ps p56 = new Ps("uCorL2");
    private static final Ps p57 = new Ps("value");
    private static final Ps p58 = new Ps("uAmb");
    private static final Ps p59 = new Ps("value");
    private static final Ps p60 = new Ps("uFogE");
    private static final Ps p61 = new Ps("value");
    private static final Ps p62 = new Ps("uOndaC");
    private static final Ps p63 = new Ps("value");
    private static final Ps p64 = new Ps("uQ1");
    private static final Ps p65 = new Ps("value");
    private static final Ps p66 = new Ps("uQ2");
    private static final Ps p67 = new Ps("value");
    private static final Ps p68 = new Ps("uDes");
    private static final Ps p69 = new Ps("value");
    private static final Ps p70 = new Ps("uAceso");
    private static final Ps p71 = new Ps("value");
    private static final Forma F0 = Forma.de("uSumC");
    private static final Forma F1 = Forma.de("value");
    private static final Forma F2 = Forma.de("vertexShader", "fragmentShader", "uniforms", "side");
    private static final Forma F3 = Forma.de("ra", "la", "re", "le", "hip", "fr", "fl", "lean", "cy", "hp");
    private static final Forma F4 = Forma.de("Saia", "Dama", "PAR", "voa", "extra", "stand", "lugar", "ceuU", "comum");
    private static final Forma F5 = Forma.de("dono", "skin", "braco", "soNovo", "mapa", "ceu", "ceuD", "vol", "fog", "redondo");
    private static final Forma F6 = Forma.de("uCe", "uFla");
    Jo C_1606;
    Jo V_1607;
    double TAU_1609 = Double.NaN;
    String panoV_1621;
    double SA_1622 = Double.NaN;
    double SB_1623 = Double.NaN;
    Classe Saia_1626;
    String ceuD_1668;
    String ceuA_1669;
    Classe Dama_1673;
    Jo PAR_1687;
    Jo Da_1706;

    void liga(Tudo t) {
        m_golpes_pecas = t.golpes_pecas;
        m_golpes_vidro = t.golpes_vidro;
        m_palco = t.palco;
        m_fx = t.fx;
        m_cena = t.cena;
        m_golpes_glsl = t.golpes_glsl;
        m_rig = t.rig;
        m_comum = t.comum;
    }
    void inicia() {
        inicio0();
        inicio1();
        inicio2();
    }

    private static final class Q3920 {
        Object eu_;
        Object b_1634;
        Object t_1635;
        Object f_1636;
        Object sum_1637;
        double abre_1638;
        O3 B_1639;
        double S_1640;
        V3 O_1641;
        V3 up_1642;
        V3 fr_1643;
        V3 la_1644;
        Num p_1645;
        double L_1646;
        Arr pernas_1647;
    }

    Object saiaF_3919(Object Z_1625) {
return (this.m_golpes_pecas.Cla_1021) != null ? ((this.m_golpes_glsl.BASE_950 + this.m_fx.LUZ_507) + ("uniform float uSumC; in vec2 vP; in vec3 vN,vW; out vec4 o; void main(){ float d=vW.y-uSumC+(texture(uN3,vW*.55+vec3(0.,uT*.3,0.)).r-.5)*.22; if(d<0.) discard; vec2 px=floor(vec2(vP.x*46.,vP.y*13.)); float dente=step(.5,fract(px.x/4.))*1.; if(px.y>11.5&&dente>.5) discard; vec3 n=normalize(vN); if(!gl_FrontFacing) n=-n; float h=h1(vec3(px,2.)); vec3 b=vec3(.91,.90,.88)*(.94+.08*h); if(!gl_FrontFacing) b=vec3(.20,.20,.44)*(.9+.2*h); else { if(px.y>=10.) b=vec3(.17,.17,.41)*(.92+.16*h); if(px.y==9.) b=vec3(.76,.84,.90); if(px.x<2.||px.x>43.) b=vec3(.78,.84,.90); if(px.y>=10.&&mod(px.x+px.y*2.,6.)<1.) b=vec3(.45,.80,.95); if(mod(px.x,9.)<1.&&px.y<9.) b*=.90; }\n float face=.76+.24*n.y+.06*abs(n.z); vec3 c=ilumina(b,vW,n,face*(.72+.28*ss(0.,.3,vP.y)),1.,.25); c+=b*(.30*uDark)*face; { float b=exp(-d*13.)*step(-50.,uSumC); c=mix(c,mix(vec3(.22,.72,1.15),vec3(1.05,1.5,1.7),ss(.62,.95,b)),b*.92); } o=vec4(neblina(c,vW,.25),1.); }")) : this.m_golpes_pecas.Cla_1021;
    }

    V3 voa_3926(Jo b_1689, V3 p0_1690, V3 imp_1691, double q_1692, double f_1693, double up_1694) {
final V3 a_1695 = this.m_palco.joga_3745(p0_1690, imp_1691, q_1692, (Object) (f_1693), (Object) (up_1694));
this.m_palco.pose_3758(b_1689, this.m_rig.solve_3718(this.m_palco.pVoa_697, q_1692 * 20.));
this.m_palco.poe_3757(b_1689, a_1695.x, a_1695.y, a_1695.z, Js.atan2(imp_1691.x - a_1695.x, imp_1691.z - a_1695.z));
return a_1695;
    }

    Arr extra_3927(double n_1697, Object L_1698p, Object w_1699p) {
final String L_1698 = L_1698p == null ? ("rival") : ((String) (L_1698p));
final double w_1699 = w_1699p == null ? 4. : (Js.n(w_1699p));
final Tex t_1700 = this.m_golpes_pecas.pele_3877(L_1698);
final Arr r_1701 = new Arr();
{
double i_1702 = 0.;
for (; (i_1702 < n_1697); i_1702 = i_1702 + 1.) {
r_1701.push(this.m_palco.gente_3746(t_1700, w_1699, (Object) (true)));
}
}
return r_1701;
    }

    Jo stand_3928(double t_1704, double i_1705) {
return (new Jo().copiaDe(this.m_comum.PARADO_282).com("hip", new Arr((Object) (0.), (Object) (11.8 - (0.12 * (Js.sin((t_1704 * 2.) + i_1705)))), (Object) (0.))).com("fr", new Arr((Object) (-2.6), (Object) (0.), (Object) (-1.4))).com("fl", new Arr((Object) (2.6), (Object) (0.), (Object) (2.))).com("lean", (Object) (6.)).com("ra", new Arr((Object) (24.), (Object) ((-52.) + (2. * (Js.sin((t_1704 * 2.) + i_1705)))))).com("la", new Arr((Object) (-26.), (Object) ((-46.) + (2. * (Js.sin(((t_1704 * 2.) + i_1705) + 1.)))))).com("re", (Object) (0.4)).com("le", (Object) (0.4)));
    }

    Object lugar_3929(Jo U_1672) {
p53.pd((Jo) (p52.g(U_1672)), 0.);
Js.nada(((Co) (p55.g((Jo) (p54.g(U_1672))))).setRGB(0.36, 0.78, 1.15));
Js.nada(((Co) (p57.g((Jo) (p56.g(U_1672))))).setRGB(1.2, 0.55, 0.16));
Js.nada(((Co) (p59.g((Jo) (p58.g(U_1672))))).setRGB(0.34, 0.38, 0.58));
Js.nada(((Co) (p61.g((Jo) (p60.g(U_1672))))).setRGB(0.085, 0.125, 0.24));
Js.nada(((Co) (p63.g((Jo) (p62.g(U_1672))))).setRGB(0.45, 0.95, 1.2));
Js.nada(((Co) (p65.g((Jo) (p64.g(U_1672))))).setRGB(0.05, 0.3, 0.7));
Js.nada(((Co) (p67.g((Jo) (p66.g(U_1672))))).setRGB(0.7, 1.2, 1.4));
p69.pd((Jo) (p68.g(U_1672)), 0.22);
p71.pd((Jo) (p70.g(U_1672)), 0.);
return null;
    }

    Jo ceuU_3930() {
return (new Jo(F6, new Jo(F1, new V4(0., 20., 0., 0.)), new Jo(F1, new V4(0., 0., 1., 0.))));
    }

    private Object em_3920_1(final Q3920 q3920) {

Js.nada(((Mesh) (p12.g(q3920.eu_))).visible = true);
p15.p((Jo) (p14.g((Jo) (p13.g(q3920.eu_)))), q3920.sum_1637);
q3920.B_1639 = (O3) (p17.g((Jo) (p16.g(q3920.b_1634))));
q3920.S_1640 = this.m_cena.S_376;
q3920.O_1641 = q3920.B_1639.localToWorld(this.m_golpes_pecas.v_3798(0., -8.6, 0.));
q3920.up_1642 = ((q3920.B_1639.localToWorld(this.m_golpes_pecas.v_3798(0., -7.6, 0.))).sub(q3920.O_1641)).normalize();
q3920.fr_1643 = (((q3920.B_1639.localToWorld(this.m_golpes_pecas.v_3798(0., -8.6, 8.))).sub(q3920.O_1641)).setY(0.)).normalize();
q3920.la_1644 = this.m_golpes_pecas.v_3798(q3920.fr_1643.z, 0., -q3920.fr_1643.x);
q3920.p_1645 = ((At) (p19.g(((Geo) (p18.g(q3920.eu_))).attributes))).array;
q3920.L_1646 = 0.66;
q3920.pernas_1647 = (new Arr("legR", "legL")).map(((Fn) (eu3921, a3921) -> {
final Object k_1648 = Js.arg(a3921, 0);
return new Arr(((O3) (Js.get((Jo) (p20.g(q3920.b_1634)), k_1648))).localToWorld(this.m_golpes_pecas.v_3798(0., 0., 0.)), ((O3) (Js.get((Jo) (p21.g(q3920.b_1634)), k_1648))).localToWorld(this.m_golpes_pecas.v_3798(0., -12., 0.)));
}));
return Js.SEGUE;
    }

    private Object em_3920_2(final Q3920 q3920) {

{
double j_1649 = 0.;
for (; (j_1649 <= this.SB_1623); j_1649 = j_1649 + 1.) {
final double w_1650 = j_1649 / this.SB_1623;
final V3 c_1651 = (q3920.O_1641.clone()).addScaledVector(q3920.up_1642, ((-w_1650) * q3920.L_1646) * 0.35);
c_1651.y = c_1651.y - ((w_1650 * q3920.L_1646) * 0.65);
c_1651.addScaledVector(q3920.fr_1643, (((-0.5) * (Js.n(q3920.f_1636))) * w_1650) * w_1650);
final Arr pts_1652 = q3920.pernas_1647.map(((Fn) (eu3922, a3922) -> {
final Object a3922_0 = Js.arg(a3922, 0);
final V3 a_1653 = (V3) (Js.get(a3922_0, 0.));
final V3 z_1654 = (V3) (Js.get(a3922_0, 1.));
final double k_1655 = this.m_palco.cl_3750((a_1653.y - c_1651.y) / (Math.max(0.05, a_1653.y - z_1654.y)), (Object) null, (Object) null);
return (a_1653.clone()).lerp(z_1654, k_1655);
}));
{
double i_1656 = 0.;
for (; (i_1656 <= this.SA_1622); i_1656 = i_1656 + 1.) {
final double a_1657 = (((((i_1656 / this.SA_1622) * 2.) - 1.)) * (((Math.PI - 0.42) - ((0.25 * q3920.abre_1638) * w_1650)))) + Math.PI;
final V3 h_1658 = ((q3920.fr_1643.clone()).multiplyScalar(Js.cos(a_1657))).addScaledVector(q3920.la_1644, Js.sin(a_1657));
final double e_1659 = 1. / (Js.pow((Js.pow((Math.abs(Js.cos(a_1657))) / 0.16, 3.)) + (Js.pow((Math.abs(Js.sin(a_1657))) / 0.272, 3.)), 1. / 3.));
double r_1660 = ((e_1659 + (w_1650 * ((0.13 + (0.16 * q3920.abre_1638))))) + ((0.022 * (Js.sin((a_1657 * 9.) + (w_1650 * 2.)))) * w_1650)) + (((0.03 * (Js.sin(((a_1657 * 3.) - ((Js.n(q3920.t_1635)) * 3.1)) + (w_1650 * 4.)))) * w_1650) * ((1. + (2. * (Js.n(q3920.f_1636))))));
{
final Arr l4600 = pts_1652;
for (int i4600 = 0; i4600 < l4600.n; i4600++) {
final V3 q_1661 = (V3) (l4600.a[i4600]);
final double dx_1662 = q_1661.x - c_1651.x;
final double dz_1663 = q_1661.z - c_1651.z;
final double al_1664 = (dx_1662 * h_1658.x) + (dz_1663 * h_1658.z);
final double pe_1665 = Math.abs((dx_1662 * h_1658.z) - (dz_1663 * h_1658.x));
r_1660 = Math.max(r_1660, (al_1664 + 0.165) - (pe_1665 * 0.35));
}
}
final double k_1666 = (((j_1649 * (this.SA_1622 + 1.)) + i_1656)) * 3.;
final double lev_1667 = ((q3920.abre_1638 * 0.12) * w_1650) * w_1650;
q3920.p_1645.put(k_1666, c_1651.x + (h_1658.x * r_1660));
q3920.p_1645.put(k_1666 + 1., Math.max((Math.min(0., (((O3) (p22.g(q3920.b_1634))).position).y)) + 0.03, (c_1651.y + lev_1667) + ((0.03 * (Js.sin((a_1657 * 2.) - ((Js.n(q3920.t_1635)) * 2.3)))) * w_1650)));
q3920.p_1645.put(k_1666 + 2., c_1651.z + (h_1658.z * r_1660));
}
}
}
}
Js.nada(((At) (p24.g(((Geo) (p23.g(q3920.eu_))).attributes))).needsUpdate = true);
Js.nada(((Geo) (p25.g(q3920.eu_))).computeVertexNormals());
return Js.SEGUE;
    }

    private void inicio0() {
{
this.C_1606 = this.m_golpes_pecas.Cla_1021;
this.V_1607 = this.m_golpes_vidro.Vid_1604;
this.TAU_1609 = Js.n(p2.g(this.C_1606));
}
{
this.panoV_1621 = "in vec2 aP; out vec2 vP; out vec3 vN,vW; void main(){ vP=aP; vN=normal; vW=position; gl_Position=projectionMatrix*viewMatrix*vec4(position,1.); }";
}
{
this.SA_1622 = 44.;
this.SB_1623 = 14.;
}
{
this.Saia_1626 = new Classe(null)
.faz(((Fn) (eu3918, a3918) -> {
final Object P_1627 = Js.arg(a3918, 0);
final Geo g_1628 = (Geo) (p6.p(eu3918, Geo.plano(1., 1., this.SA_1622, this.SB_1623)));
final double n_1629 = ((At) (p7.g(g_1628.attributes))).count;
final Num.F32 a_1630 = new Num.F32((Object) (n_1629 * 2.));
{
double j_1631 = 0.;
double k_1632 = 0.;
for (; (j_1631 <= this.SB_1623); j_1631 = j_1631 + 1.) {
{
double i_1633 = 0.;
for (; (i_1633 <= this.SA_1622); Js.nada((i_1633 = i_1633 + 1.) - 1), Js.nada((k_1632 = k_1632 + 1.) - 1)) {
a_1630.set(new Arr((Object) (i_1633 / this.SA_1622), (Object) (j_1631 / this.SB_1623)), k_1632 * 2.);
}
}
}
}
g_1628.setAttribute("aP", At.de(a_1630, 2.));
Js.nada(((At) (p8.g(g_1628.attributes))).setUsage(Tc.DynamicDrawUsage));
Js.nada((Jo) (p9.p(eu3918, new Jo(F0, new Jo(F1, (Object) (-99.))))));
Js.nada((Mesh) (p11.p(eu3918, this.m_palco.bota_3763(g_1628, this.m_fx.mat_3738(new Jo(F2, this.panoV_1621, this.saiaF_3919((Object) null), (Jo) (p10.g(eu3918)), (Object) (Tc.DoubleSide))), (Object) (0.), (Object) null))));
return null;
}))
.m("em", ((Fn) (eu3920, a3920) -> {
final Q3920 q3920 = new Q3920();
q3920.eu_ = eu3920;
q3920.b_1634 = Js.arg(a3920, 0);
q3920.t_1635 = Js.arg(a3920, 1);
q3920.f_1636 = Js.arg(a3920, 2);
q3920.sum_1637 = Js.arg(a3920, 3);
q3920.abre_1638 = Js.arg(a3920, 4) == null ? 0. : (Js.n(Js.arg(a3920, 4)));
this.em_3920_1(q3920);
this.em_3920_2(q3920);
return null;
}));
}
    }

    private void inicio1() {
{
this.ceuD_1668 = ((String) (Js.texto((String) (p26.g(this.m_golpes_glsl.G_952)), "slice", new Object[]{(Object) (0.), (Object) (Js.n(Js.texto((String) (p27.g(this.m_golpes_glsl.G_952)), "indexOf", new Object[]{"float fbq("})))}))) + ("\nfloat estr(vec2 q, float esc, float s, float ris){ q*=esc; vec2 c=floor(q), f=q-c-.5; float h=h1(vec3(c,s)); if(h<.80) return 0.; vec2 o=(vec2(h1(vec3(c,s+3.)),h1(vec3(c,s+7.)))-.5)*.6; vec2 d=abs(f-o); d.y/=1.+ris*9.; float r=(.05+.06*fract(h*71.))*(1.-.62*ris); return ss(r,r*.45,max(d.x,d.y))*(.35+.65*fract(h*31.))*(.7+.3*sin(uT*(1.+2.*fract(h*17.))+h*90.)); }");
}
{
this.ceuA_1669 = "s=azul(d); if(d.y>.012) s=mix(s,vec3(1.),bloco(plano(d,104.))*some(d,104.)); s=mix(s,vec3(1.,.97,.82),solQ(d));\nif(uDark>.003){ float y=max(d.y,0.); vec3 A=normalize(vec3(uCe.x-uCam.x,46.,uCe.y-uCam.z)),X,Z; eixos(A,X,Z); float a=acos(clamp(dot(d,A),-1.,1.)), ph=atan(dot(d,Z),dot(d,X)); ph+=uCe.z*.55/(a+.22)+uT*.01; float cp=cos(ph),sp=sin(ph); vec3 g=normalize(A*cos(a)+(X*cp+Z*sp)*sin(a));\n vec3 f=mix(vec3(.075,.125,.27),vec3(.010,.014,.052),ss(0.,.62,y)); f+=vec3(.06,.12,.26)*exp(-y*9.);\n // véus: cortinas finas de cor que só aparecem onde dobram\n float n=gn(g*vec3(1.7,2.6,1.7)+vec3(0.,uT*.03,2.)), n2=gn(g*vec3(3.9,5.2,3.9)+n*1.3+vec3(0.,uT*.05,7.)), n3=gn(g*9.+n2*1.2); float ve=pow(max(1.-abs(n+n2*.45)*2.6,0.),4.), vf=pow(max(1.-abs(n2+n3*.3)*3.,0.),5.); float al=ss(.03,.35,y);\n f+=(mix(vec3(.10,.42,.78),vec3(.42,.34,.86),.5+.5*sin(n*6.+g.x*3.))*(ve*.50+vf*.22)+vec3(.03,.06,.15)*ss(-.2,.5,n))*al*uFla.z;\n float es=0.; vec3 m=abs(g); vec2 q=m.y>=max(m.x,m.z)?g.xz/m.y:m.x>m.z?g.yz/m.x+4.*sign(g.x):g.xy/m.z+9.*sign(g.z); es=(estr(q,13.,1.,0.)+estr(q,27.,5.,0.)*.7+estr(q,48.,8.,0.)*.45)*(1.-.75*uCe.z);\n if(uCe.z>.01){ float rt=a+uT*(.25+.9*uCe.z)*.6; es+=(estr(vec2(ph*7./6.28318*3.,rt*2.2),3.,13.,1.)+estr(vec2(ph*13./6.28318*3.,rt*3.4+.3),3.,17.,1.))*uCe.z*ss(.06,.4,a)*.9; } // riscos correndo pro alvo\n f+=vec3(.80,.94,1.15)*es*ss(.0,.16,y)*1.1; f+=pl(.50)*exp(-a*5.)*uCe.w*.5+pl(.85)*exp(-a*19.)*uCe.w*.8;\n if(uFla.y>.003){ float x=a-uFla.x; f+=(pl(.72)*exp(-abs(x)*26.)+pris3(ph*3.+a*8.)*exp(-abs(x)*6.)*step(x,0.)*.35)*uFla.y*al; }\n f=mix(f,uFogE*mix(1.,.6,uNoite),ss(.10,.0,d.y)*.85); s=mix(s,f*mix(1.,.72,uNoite),ss(0.,1.,uDark*1.12)); } s+=brilho(d);";
}
    }

    private void inicio2() {
{
this.Dama_1673 = new Classe(null)
.faz(((Fn) (eu3924, a3924) -> {
final Object P_1674 = Js.arg(a3924, 0);
Js.nada((Jo) (p28.p(eu3924, Js.novo(this.Saia_1626, P_1674))));
p29.p(eu3924, Js.novo(this.m_golpes_vidro.Corpo_1574, P_1674, this.m_palco.dono_585, (Object) (3.), (Object) (0.3)));
p32.pd((Jo) (p31.g(((Mat) (p30.g(this.m_palco.dono_585))).uniforms)), 0.32);
return null;
}))
.m("em", ((Fn) (eu3925, a3925) -> {
Object Ot0 = null;
Object Ot1 = null;
Object Ot2 = null;
Object Ot3 = null;
Object Ot4 = null;
Object Ot5 = null;
Object Ot6 = null;
Object Ot7 = null;
Object Ot8 = null;
final Object t_1675 = Js.arg(a3925, 0);
final Object a3925_1 = Js.arg(a3925, 1);
final Jo s_1676 = (Jo) (p33.g(a3925_1));
final double x_1677 = (Ot0 = p34.g(a3925_1)) == null ? 0. : (Js.n(Ot0));
final double y_1678 = (Ot1 = p35.g(a3925_1)) == null ? 0. : (Js.n(Ot1));
final double z_1679 = (Ot2 = p36.g(a3925_1)) == null ? 0. : (Js.n(Ot2));
final double yaw_1680 = (Ot3 = p37.g(a3925_1)) == null ? 0. : (Js.n(Ot3));
final double vento_1681 = (Ot4 = p38.g(a3925_1)) == null ? 0.12 : (Js.n(Ot4));
final double sobe_1682 = (Ot5 = p39.g(a3925_1)) == null ? 0. : (Js.n(Ot5));
final double sum_1683 = (Ot6 = p40.g(a3925_1)) == null ? (-99.) : (Js.n(Ot6));
final double res_1684 = (Ot7 = p41.g(a3925_1)) == null ? 0. : (Js.n(Ot7));
final double abre_1685 = (Ot8 = p42.g(a3925_1)) == null ? 0. : (Js.n(Ot8));
final Jo D_1686 = this.m_palco.dono_585;
this.m_palco.pose_3758(this.m_palco.dono_585, s_1676);
this.m_palco.poe_3757(this.m_palco.dono_585, x_1677, y_1678, z_1679, yaw_1680);
Js.nada(((O3) (p43.g(this.m_palco.dono_585))).updateWorldMatrix(true, true));
p46.pd((Jo) (p45.g(((Mat) (p44.g(this.m_palco.dono_585))).uniforms)), sum_1683);
p48.c((Jo) (p47.g(eu3925)), this.m_palco.dono_585, t_1675, (Object) (vento_1681), (Object) (sum_1683), (Object) (abre_1685));
p50.c((Jo) (p49.g(eu3925)), (Object) (sum_1683), (Object) (res_1684));
return null;
}));
}
{
this.PAR_1687 = new Jo(F3, new Arr((Object) (22.), (Object) (-76.)), new Arr((Object) (-22.), (Object) (-76.)), (Object) (0.15), (Object) (0.15), new Arr((Object) (0.), (Object) (11.9), (Object) (0.)), new Arr((Object) (-1.9), (Object) (0.), (Object) (0.8)), new Arr((Object) (1.9), (Object) (0.), (Object) (-0.8)), (Object) (0.), (Object) (0.), (Object) (0.));
}
{
this.Da_1706 = new Jo(F4, this.Saia_1626, this.Dama_1673, this.PAR_1687, ((Fn) (e_, a_) -> this.voa_3926((Jo) (Js.arg(a_, 0)),(V3) (Js.arg(a_, 1)),(V3) (Js.arg(a_, 2)),Js.n(Js.arg(a_, 3)),Js.n(Js.arg(a_, 4)),Js.n(Js.arg(a_, 5)))), ((Fn) (e_, a_) -> this.extra_3927(Js.n(Js.arg(a_, 0)),Js.arg(a_, 1),Js.arg(a_, 2))), ((Fn) (e_, a_) -> this.stand_3928(Js.n(Js.arg(a_, 0)),Js.n(Js.arg(a_, 1)))), ((Fn) (e_, a_) -> this.lugar_3929((Jo) (Js.arg(a_, 0)))), ((Fn) (e_, a_) -> this.ceuU_3930()), new Jo(F5, "Dama Astral", "dama", (Object) (3.), (Object) (1.), "fim", this.ceuA_1669, this.ceuD_1668 + ("\nvec3 pris3(float x){ return mix(vec3(.46,.98,1.18),vec3(.92,.76,1.22),.5+.5*cos(x)); }"), (String) (p51.g(this.m_golpes_glsl.G_952)), new Arr((Object) (110.), (Object) (220.)), (Object) (true)));
}
    }
}
