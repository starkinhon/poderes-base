// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.rtra;

import com.starkinhon.poderes.teatro.*;

@SuppressWarnings({"unused", "RedundantCast", "unchecked"})
public final class Golpes_glsl {
    Fx m_fx;
    private static final Ps p1 = new Ps("faisV");
    private static final Ps p2 = new Ps("faisF");
    private static final Ps p3 = new Ps("clarV");
    private static final Ps p4 = new Ps("clarF");
    private static final Ps p5 = new Ps("cordV");
    private static final Ps p6 = new Ps("cordF");
    private static final Ps p7 = new Ps("poV");
    private static final Ps p8 = new Ps("poF");
    private static final Ps p9 = new Ps("laV");
    private static final Ps p10 = new Ps("laF");
    private static final Ps p11 = new Ps("cacoV");
    private static final Ps p12 = new Ps("cacoF");
    private static final Ps p13 = new Ps("fanV");
    private static final Ps p14 = new Ps("fanF");
    private static final Ps p15 = new Ps("corteV");
    private static final Ps p16 = new Ps("corteF");
    private static final Ps p17 = new Ps("faixaV");
    private static final Ps p18 = new Ps("faixaF");
    private static final Ps p19 = new Ps("mosV");
    private static final Ps p20 = new Ps("mosF");
    private static final Ps p21 = new Ps("adaV");
    private static final Ps p22 = new Ps("adaF");
    private static final Ps p23 = new Ps("fitaV");
    private static final Ps p24 = new Ps("fitaF");
    private static final Ps p25 = new Ps("raizV");
    private static final Ps p26 = new Ps("raizF");
    private static final Ps p27 = new Ps("ceuD");
    private static final Ps p28 = new Ps("ceu");
    private static final Ps p29 = new Ps("vol");
    private static final Ps p30 = new Ps("volB");
    private static final Forma F0 = Forma.de("BASE", "FORA");
    String BASE_1924;
    String FORA_1925;
    Jo G_1926;
    String MAT__1927;
    String GLIFO_1928;

    void liga(Tudo t) {
        m_fx = t.fx;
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


    private void inicio0() {
{
this.BASE_1924 = (this.m_fx.COMUM_506 + this.m_fx.RUIDO_508) + ("\n// quatro rampas: esmeralda (magia), neon (fio da lâmina), ouro (tempo), verde-água (faísca e cura). Miolo acima de 1 é o que brilha\nuniform float uPal; // 1 = verde-floresta, jade e ouro velho (teste do Stark); 0 = as cores de antes\nvec3 emV(float h){ vec3 k=mix(vec3(.001,.022,.012),vec3(.008,.20,.095),ss(0.,.22,h)); k=mix(k,vec3(.035,.82,.36),ss(.18,.44,h)); k=mix(k,vec3(.42,1.62,.86),ss(.40,.68,h)); return mix(k,vec3(1.95,2.50,2.10),ss(.66,1.,h)); }\nvec3 neV(float h){ vec3 k=mix(vec3(.004,.040,.004),vec3(.030,.36,.045),ss(0.,.24,h)); k=mix(k,vec3(.17,1.22,.17),ss(.20,.46,h)); k=mix(k,vec3(.88,1.92,.68),ss(.42,.70,h)); return mix(k,vec3(2.3,2.6,2.0),ss(.68,1.,h)); }\nvec3 ouV(float h){ vec3 k=mix(vec3(.040,.018,.001),vec3(.40,.20,.010),ss(0.,.24,h)); k=mix(k,vec3(1.22,.78,.085),ss(.20,.48,h)); k=mix(k,vec3(1.75,1.46,.50),ss(.44,.70,h)); return mix(k,vec3(2.5,2.4,1.9),ss(.68,1.,h)); }\nvec3 agV(float h){ vec3 k=mix(vec3(.001,.028,.028),vec3(.008,.26,.22),ss(0.,.24,h)); k=mix(k,vec3(.08,.98,.82),ss(.20,.46,h)); k=mix(k,vec3(.66,1.78,1.52),ss(.42,.70,h)); return mix(k,vec3(2.1,2.6,2.5),ss(.68,1.,h)); }\nvec3 emN(float h){ vec3 k=mix(vec3(.001,.009,.005),vec3(.005,.060,.029),ss(0.,.22,h)); k=mix(k,vec3(.014,.205,.092),ss(.16,.42,h)); k=mix(k,vec3(.17,.80,.40),ss(.40,.66,h)); k=mix(k,vec3(1.45,1.04,.30),ss(.66,.84,h)); return mix(k,vec3(2.3,1.85,.92),ss(.84,1.,h)); } // o miolo do verde é ouro quente\nvec3 ouN(float h){ vec3 k=mix(vec3(.026,.012,.002),vec3(.19,.095,.011),ss(0.,.24,h)); k=mix(k,vec3(.60,.41,.075),ss(.20,.48,h)); k=mix(k,vec3(1.24,.92,.27),ss(.44,.72,h)); return mix(k,vec3(2.2,1.75,.80),ss(.70,1.,h)); }\nvec3 agN(float h){ vec3 k=mix(vec3(.001,.014,.010),vec3(.006,.105,.066),ss(0.,.24,h)); k=mix(k,vec3(.030,.42,.25),ss(.20,.48,h)); k=mix(k,vec3(.30,1.08,.66),ss(.44,.72,h)); return mix(k,vec3(1.35,1.85,1.25),ss(.70,1.,h)); }\nvec3 em(float h){ return uPal>.5?emN(h):emV(h); } vec3 ne(float h){ return uPal>.5?emN(h):neV(h); } vec3 ou(float h){ return uPal>.5?ouN(h):ouV(h); } vec3 ag(float h){ return uPal>.5?agN(h):agV(h); }\nvec3 pl(float h){ return em(h); }\nvec3 cor(float h, float c){ return c<.5?em(h):c<1.5?ne(h):c<2.5?ou(h):ag(h); }\nvec3 h33(vec3 p){ return vec3(h1(p),h1(p+17.3),h1(p+41.9)); }\nvoid eixos(vec3 n, out vec3 x, out vec3 z){ x=normalize(cross(abs(n.y)>.93?vec3(0.,0.,1.):vec3(0.,1.,0.),n)); z=cross(x,n); }\nfloat meio(vec3 n, vec3 w, vec3 e){ vec3 rd=normalize(w-uCam), q=rd-e*dot(rd,e), m=normalize(n-e*dot(n,e)+1e-5); return abs(dot(m,q/max(length(q),1e-4))); }\nfloat fim(vec3 w, vec3 e){ return 1.-ss(.90,.999,abs(dot(normalize(w-uCam),normalize(e)))); }\nfloat cris(float n, float l){ return pow(max(1.-abs(n)*l,0.),2.4); } // crista fina do ruído: é o fio de plasma\n");
this.FORA_1925 = "gl_Position=vec4(2.,2.,2.,1.);";
}
    }

    private void inicio1() {
{
this.G_1926 = new Jo(F0, this.BASE_1924, this.FORA_1925);
}
{
Js.nada((String) (p1.p(this.G_1926, this.BASE_1924 + ("in vec4 iA,iB,iC; in vec2 iD; uniform float uK; out vec3 vN,vW; flat out vec3 vI; void main(){ float q=uK-iA.w,k=q/iB.w,s=iC.z*70.; vN=vW=vec3(0.); bool est=iD.x>3.5; vI=vec3(k,s,est?2.:iD.x); if(k<=0.||k>=1.||(est&&uPal<.5)){ " + this.FORA_1925 + " return; } float f=iD.y; vec3 p=iA.xyz+iB.xyz*(1.-exp(-q*f))/f; p.y-=iC.y*q*q*.5; p+=vec3(gn(vec3(q*2.2,s,1.)),.0,gn(vec3(q*2.2,s,9.)))*.55*min(q*2.,1.); vec3 v=iB.xyz*exp(-q*f)-vec3(0.,iC.y*q,0.); float sp=length(v); vec3 d=v/max(sp,1e-3),X,Z; eixos(d,X,Z); float t=iC.x*ss(0.,.05,k)*(1.-k*k)*(est?.22+1.1*pow(.5+.5*sin(uT*(5.+fract(s)*9.)+s*9.),4.):1.), e=1.+sp*iC.w*.16/max(iC.x*8.,.25);\n#if CAPA==1\n t*=2.9; e=e*.45+.4;\n#endif\n t*=ss(.4,2.5,length(p-uCam)); vN=normalize(X*position.x+d*position.y*.3+Z*position.z); vW=p+(X*position.x+Z*position.z)*t+d*position.y*t*e; gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }"))));
}
{
Js.nada((String) (p2.p(this.G_1926, this.BASE_1924 + ("in vec3 vN,vW; flat in vec3 vI; out vec4 o; void main(){\n#if CAPA==1\n float q=abs(dot(normalize(vN),normalize(vW-uCam))), a=pow(q,2.5)*.20*(1.-vI.x); o=vec4(cor(.36,vI.z)*a,a*.3);\n#else\n o=vec4(cor(1.02-.62*vI.x,vI.z),1.);\n#endif\n }"))));
}
{
Js.nada((String) (p3.p(this.G_1926, this.BASE_1924 + ("in vec4 iA,iB; uniform float uK; out vec3 vN,vW; flat out vec3 vI; void main(){ float q=uK-iA.w,k=q/iB.y; vN=normalize(position); vW=vec3(0.); vI=vec3(k,iB.z,iB.w); if(k<=0.||k>=1.){ " + this.FORA_1925 + " return; } float r=iB.x*(.35+.65*(1.-exp(-q*26.))); r=min(r,distance(iA.xyz,uCam)*.8); vW=iA.xyz+position*r; gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }"))));
}
{
Js.nada((String) (p4.p(this.G_1926, this.BASE_1924 + ("in vec3 vN,vW; flat in vec3 vI; out vec4 o; void main(){ float q=abs(dot(normalize(vN),normalize(vW-uCam))), g=pow(1.-vI.x,2.)*vI.y, a=pow(q,3.2)*g; o=vec4(cor(uPal>.5?.52:.40,vI.z)*a*.9+cor(1.,vI.z)*pow(q,15.)*g*(1.-.25*uPal),clamp(a*.7,0.,1.)); }"))));
}
{
Js.nada((String) (p5.p(this.G_1926, "in vec3 aN; in vec4 aQ; out vec3 vN,vW; out vec4 vQ; void main(){ vN=aN; vW=position; vQ=aQ; gl_Position=projectionMatrix*viewMatrix*vec4(position,1.); }")));
}
    }

    private void inicio2() {
{
Js.nada((String) (p6.p(this.G_1926, this.BASE_1924 + ("uniform float uTipo; in vec3 vN,vW; in vec4 vQ; out vec4 o; void main(){ float q=abs(dot(normalize(vN),normalize(vW-uCam))), u=vQ.x; vec2 c=vec2(cos(vQ.y),sin(vQ.y)); float pe=ss(.3,1.8,length(vW-uCam));\n if(uTipo<.5){ float n=gn(vec3(u*16.+uT*22.,c*1.6+vQ.w*7.)); float h=.34+.60*pow(q,1.6)*(1.-.45*u)+.25*cris(n,2.5)-.30*u, a=ss(0.,.45,q)*ss(1.,.55,u+n*.25)*vQ.z*pe; o=vec4(cor(h,vQ.w)*a,a*.85); return; }\n // feixe do juízo: corpo azul que deixa ver os veios de raio descendo por dentro, em três tamanhos; borda viva, nunca um tubo branco\n if(uTipo>1.5){ float y=vW.y; float w=gn(vec3(y*.09+uT*5.,c*1.3)); float n=gn(vec3(y*.17+uT*13.,c*2.1+w*.9)), n2=gn(vec3(y*.42+uT*21.,c*4.4+n*1.2)), n3=gn(vec3(y*1.1+uT*34.,c*8.5+n2)); float fi=cris(n,5.)*.80+cris(n2,5.5)*.62+cris(n3,5.)*.25; float h=.10+.10*q*q+.60*fi+.12*w, a=(.62+.10*q+.4*clamp(fi,0.,1.))*ss(0.,.34,q+.16*n2)*ss(1.,.7,u)*vQ.z*pe; a=clamp(a,0.,1.); o=vec4(cor(h,3.)*a,a*.82); return; }\n // cometa: bainha transparente riscada, miolo claro na ponta\n float n=gn(vec3(u*5.+uT*13.,c*1.9)), n2=gn(vec3(u*11.+uT*25.,c*4.2)+n); float fi=cris(n,2.5)*.7+cris(n2,2.3)*.5; float corte=u*1.35+n*.45+n2*.2; float viv=ss(1.05,.72,corte); float h=.86*exp(-u*4.2)+.20+.45*fi*(1.-u)-.05*u, a=viv*(.20+.55*fi+.85*exp(-u*7.)+.30*pow(1.-q,2.))*vQ.z*pe; a=clamp(a,0.,1.)*ss(0.,.12,q); o=vec4(cor(h,vQ.w)*a,a*.62); }"))));
}
{
this.MAT__1927 = "vec3 terra(vec3 b,vec3 n,vec3 w){ vec3 c=b*mix(vec3(1.),uAmb*1.05,uDark)*mix(1.,.45,uNoite*(1.-uDark)); vec3 L=uBola-w; c+=(b*.9+.10)*uCorL*uLuz*(.25+.75*max(dot(n,normalize(L)),0.))/(1.+2.6*dot(L,L)/(uAlc*uAlc)); return c; }";
}
{
Js.nada((String) (p7.p(this.G_1926, this.BASE_1924 + ("in vec4 iA,iB,iC; uniform float uK; out vec3 vN,vW,vO; out vec2 vI; void main(){ float q=uK-iA.w,k=q/iB.w; vI=vec2(k,iC.y*17.); vN=vW=vO=vec3(0.); if(k<=0.||k>=1.){ " + this.FORA_1925 + " return; } vec3 n=position; float s=iC.y*17., g=gn(n*1.35+s-vec3(0.,k*.9,0.))*.42+gn(n*2.9+s*1.7)*.16; vec3 e=vec3(.16,0.,0.), gr=vec3(gn((n+e.xyy)*1.35+s),gn((n+e.yxy)*1.35+s),gn((n+e.yyx)*1.35+s))-gn(n*1.35+s); float R=iC.x*(.3+.7*(1.-exp(-k*5.)))*(1.+.5*k)*ss(1.,.4,k)*ss(1.6,4.5,length(iA.xyz-uCam)); vec3 p=iA.xyz+iB.xyz*(1.-exp(-q*3.))/3.+vec3(0.,.45*q,0.)+n*(1.+g)*R*vec3(1.+.3*sin(s),.75,1.+.3*cos(s*1.3)); p.y=max(p.y,iA.y); vN=normalize(n-gr*2.6); vO=n; vW=p; gl_Position=projectionMatrix*viewMatrix*vec4(p,1.); }"))));
}
    }

    private void inicio3() {
{
Js.nada((String) (p8.p(this.G_1926, ((this.BASE_1924 + this.m_fx.LUZ_507) + this.MAT__1927) + ("in vec3 vN,vW,vO; in vec2 vI; out vec4 o; void main(){ float z=gn(vO*2.1+vI.y*2.)*.8+gn(vO*4.8+vI.y)*.4; if(z+1.75-1.75*pow(clamp(vI.x,0.,1.),2.2)<.1) discard; vec3 n=normalize(vN); float l=ss(-.5,.7,dot(n,normalize(vec3(-.4,.85,-.3)))+z*.24); l=mix(floor(l*3.+.5)/3.,l,.35); o=vec4(neblina(terra(mix(vec3(.50,.36,.20),vec3(.90,.70,.43),l),n,vW),vW,.25),1.); }"))));
}
{
Js.nada((String) (p9.p(this.G_1926, this.BASE_1924 + ("in vec4 iA,iB,iC; uniform float uK; out vec3 vN,vW; out float vI; void main(){ float q=uK-iA.w,k=q/iB.w; vI=iC.y; vN=vW=vec3(0.); if(k<=0.||k>=1.){ " + this.FORA_1925 + " return; } float a=iC.y*40.+q*(4.+9.*iC.z), b=iC.z*77.+q*(3.+6.*iC.w); vec3 X=vec3(cos(a),sin(a)*cos(b),sin(a)*sin(b)), Y=normalize(cross(X,vec3(sin(b),.3,cos(b)))), Z=cross(X,Y); vec3 d=vec3(.7+.9*iC.w,.35+.3*iC.y,.5+.4*iC.z)*iC.x*ss(1.,.7,k); vec3 p=iA.xyz+iB.xyz*(1.-exp(-q*.8))/.8; p.y-=11.*q*q; p.y=max(p.y,iA.y+.04); p+=X*position.x*d.x+Y*position.y*d.y+Z*position.z*d.z; vN=X*normal.x+Y*normal.y+Z*normal.z; vW=p; gl_Position=projectionMatrix*viewMatrix*vec4(p,1.); }"))));
}
{
Js.nada((String) (p10.p(this.G_1926, ((this.BASE_1924 + this.m_fx.LUZ_507) + this.MAT__1927) + ("in vec3 vN,vW; in float vI; out vec4 o; void main(){ vec3 n=normalize(vN); o=vec4(neblina(terra(mix(vec3(.62,.44,.24),vec3(.40,.38,.37),step(.6,vI))*(.72+.28*n.y),n,vW),vW,.25),1.); }"))));
}
{
this.GLIFO_1928 = "float seg(vec2 p,vec2 a,vec2 b){ vec2 e=b-a, w=p-a; return length(w-e*clamp(dot(w,e)/dot(e,e),0.,1.)); }\nfloat glifo(vec2 p,float id){ float A=h1(vec3(id,1.7,3.)),B=h1(vec3(id,5.1,8.)),C=h1(vec3(id,9.3,2.)),D=h1(vec3(id,2.2,7.)), s=A>.5?1.:-1., d=9.; p.x*=s;\n if(B>.28) d=seg(p,vec2(-.02,-.86),vec2(-.02,.86*(C>.5?1.:.35)));\n vec2 c=vec2(0.,(C-.5)*.55); float r=.34+.24*D, da=abs(length(p-c)-r); d=min(d,B>.62?max(da,-(p.x-c.x)-.02):max(da,(p.y-c.y)*(D>.5?1.:-1.)-.10));\n if(A>.35) d=min(d,abs(length((p-vec2(.16,c.y-.1))*vec2(1.,1.15))-r*.55)+step(.16,-p.x)*.3);\n if(C>.3) d=min(d,length(p-vec2(.50*(D>.5?1.:-.9),-.66+.3*A))-.075);\n if(D>.55) d=min(d,seg(p,vec2(-.46,.60-.5*A),vec2(.46,.44-.5*A))); return d; }\n";
}
    }

    private void inicio4() {
{
Js.nada((String) (p11.p(this.G_1926, this.BASE_1924 + ("in vec3 aC,aR,aD,aO,aM; in vec4 aB; uniform float uK,uRa,uFo; uniform vec2 uVo; uniform vec3 uEmp; out vec4 vB; out vec3 vW,vN; out vec2 vUv; flat out vec4 vI;\nvec3 roda(vec3 w,vec3 x,float g){ float c=cos(g),s=sin(g); return w*c+cross(x,w)*s+x*dot(x,w)*(1.-c); }\nvoid main(){ float q=max(uK,0.), v=clamp((uK-uVo.x-aR.x*.42*uVo.y)/(uVo.y*.58),0.,1.); v=v*v*(3.-2.*v)*.25+v*v*v*.75; vec3 ax=normalize(aR*2.-1.+.013), d=normalize(aM+(aR-.5)*1.5+vec3(0.,.25,0.));\n float an=(1.-exp(-q*1.5))*(2.5+7.*aR.z); vec3 C=aC+(d*uFo*(.25+1.1*aR.y*aR.y)+uEmp*(.3+aR.z))*(1.-exp(-q*2.6))/2.6; C.y-=.42*q*q*(.3+aR.x)*(1.-v); C.y=max(C.y,.05);\n C+=aM*uRa*.030*(.4+aR.y); vec3 ar=vec3(-(aD-C).z,0.,(aD-C).x)*.22*sin(3.14159*v); C=mix(C,aD,v)+ar; vec3 o=mix(roda(position,ax,an),aO,v*v); o*=mix(1.,.62,sin(3.14159*v)); o*=uK<0.?1.-.05*uRa:1.;\n vB=aB; vUv=uv; vW=C+o; vN=roda(aM,ax,an*(1.-v)); vI=vec4(aR.x,aR.y,v,q); gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }"))));
}
{
Js.nada((String) (p12.p(this.G_1926, (this.BASE_1924 + this.m_fx.LUZ_507) + ("uniform sampler2D uMap; uniform float uRa,uPele,uVis; uniform vec2 uVo; in vec4 vB; in vec3 vW,vN; in vec2 vUv; flat in vec4 vI; out vec4 o; void main(){ float b=min(min(vB.x,vB.y),min(vB.z,vB.w)), fw=max(fwidth(b),.002); vec3 n=normalize(vN), vi=normalize(vW-uCam); if(dot(n,vi)>0.) n=-n; vec4 t=texture(uMap,vUv);\n float fr=1.-abs(dot(n,vi)), li=ss(.085+fw,.015,b); vec3 rf=reflect(vi,n); float es=pow(max(rf.y*.5+.5,0.),3.), ba=ss(.06,.0,abs(fract(dot(rf,vec3(1.7,2.3,1.1))*1.3+vI.x*3.)-.5)-.07); // faixa de luz que corre no vidro quando ele gira\n float lu=dot(t.rgb,vec3(.3,.55,.15)); float pe=uPele*exp(-vI.w*2.4)*(1.-vI.z)+uPele*vI.z*vI.z; vec3 vid=em(.16+.20*lu+.26*fr+(.34-.14*uPal)*ba+.22*es)*.95; vid=mix(vid,ou(.36+.40*ba),step(.86,vI.y)*.85); vec3 c=mix(vid,ilumina(t.rgb,vW,n,.78+.22*n.y,1.,.25),pe);\n c+=mix(em(.62),ou(.66),step(.72,vI.x))*li*(.55+.45*uRa); float a=clamp(mix(.40+.35*fr+.5*ba+li,1.,pe),0.,1.)*ss(.25,1.2,length(vW-uCam))*uVis; o=vec4(c*a,a*mix(.80,1.,pe)); }"))));
}
{
Js.nada((String) (p13.p(this.G_1926, this.BASE_1924 + ("uniform vec3 uDe; out vec2 vUv; out vec3 vW,vN,vO; void main(){ vUv=uv; vO=position; vec4 w=modelMatrix*vec4(position,1.); w.xyz+=uDe; vW=w.xyz; vN=normalize(mat3(modelMatrix)*normal); gl_Position=projectionMatrix*viewMatrix*w; }"))));
}
    }

    private void inicio5() {
{
Js.nada((String) (p14.p(this.G_1926, this.BASE_1924 + ("uniform sampler2D uMap; uniform float uAl,uFa,uDi,uTom,uSem,uPe,uPeY; in vec2 vUv; in vec3 vW,vN,vO; out vec4 o; void main(){ vec4 t=texture(uMap,vUv); if(t.a<.3) discard; float y=vW.y-uPeY;\n if(uFa>.5){ float fx=floor(y*7.+h1(vec3(floor(uT*15.),uSem,2.))*3.), h=h1(vec3(fx,floor(uT*15.),9.)); if(floor(h*4.)+1.!=uFa) discard; }\n vec3 vi=normalize(vW-uCam),n=normalize(vN); float fr=pow(1.-abs(dot(n,vi)),1.5), lu=dot(t.rgb,vec3(.3,.55,.15)); float f=gn(vec3(vW.x*2.1,vW.y*1.3-uT*1.8+uSem,vW.z*2.1)), f2=gn(vec3(vW.x*5.,vW.y*2.6-uT*3.1,vW.z*5.+uSem)+f);\n float di=uDi*2.5-y*.62+f*.5+f2*.25, viv=ss(.62,.42,di), be=exp(-abs(di-.44)*11.)*step(.001,uDi); vec3 L=abs(fract(vO*.25+.001)-.5); float fio=cris(f,3.2)*.5+cris(f2,3.)*.3;\n if(uPal>.5){ vec3 q=vec3(vW.x*1.6,vW.y*.8-uT*.55+uSem,vW.z*1.6); q+=vec3(gn(q*.9+3.),gn(q*.9+11.),gn(q*.9+23.))*.9; float ja=cris(gn(q*1.3),4.2), am=cris(gn(vec3(q.x*2.1,q.y*1.1,q.z*2.1)+5.),6.5); vec3 ce=floor(vO*.8+uSem), fc=fract(vO*.8+uSem)-.5; float hs=h1(ce+.5), es=step(.80,hs)*ss(.42,.05,length(fc))*pow(.5+.5*sin(uT*(3.+8.*hs)+hs*90.),5.);\n  vec3 C=mix(vec3(.004,.024,.013),vec3(.012,.092,.044),.20+.8*lu)+vec3(.07,.58,.29)*(.75*fr+.60*ja)+ou(.60)*(am*.85+.10*fr)+ou(.78)*be*1.1+ou(.95)*es*1.3; float a=clamp((.44+.30*lu+.34*fr+.30*ja+.45*am+es+be)*viv*min(uAl*1.9,1.),0.,1.)*ss(.5,1.8,length(vW-uCam)); if(a<.004) discard; o=vec4(C*a,a*.90); return; }\n float h=.20+.34*lu+.34*fr+.30*fio+.55*be; float a=(.30+.42*lu+.40*fr+.45*fio+be)*viv*uAl; a=clamp(a,0.,1.)*ss(.5,1.8,length(vW-uCam)); if(a<.004) discard; o=vec4(mix(cor(h,uTom),ou(.5+.3*be),be*.7)*a,a*.74); }"))));
}
{
Js.nada((String) (p15.p(this.G_1926, "uniform vec3 uCe,uX,uY; out vec2 vQ; out vec3 vW; void main(){ vQ=position.xy*2.; vW=uCe+uX*vQ.x+uY*vQ.y; gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }")));
}
    }

    private void inicio6() {
{
Js.nada((String) (p16.p(this.G_1926, this.BASE_1924 + ("uniform float uAb,uMo,uAn,uSem,uTom,uLa; in vec2 vQ; in vec3 vW; out vec4 o; void main(){ float x=vQ.x,y=abs(vQ.y),pw=max(fwidth(vQ.y),.001),u=max(1.-x*x,0.), po=ss(uAn*2.-.96,uAn*2.-1.04,x)*ss(uMo*2.-1.04,uMo*2.-.96,x+1.*step(uMo,.001));\n float W=uAb*uLa*pow(max(1.-abs(x),0.),.8)*(1.+.3*gn(vec3(x*6.,uSem,2.))); float fi=ss(pw*1.5+.010*u,0.,y)*pow(u,1.3), de=ss(W+pw,W-pw,y)*step(.004,W), ha=exp(-max(y-W,0.)*9.)*u*u, bo=exp(-abs(y-W)*38.)*step(.004,W)*u; float n=gn(vec3(x*4.,y*7.-uT*2.,uSem));\n if(uPal>.5){ float pr=1.-y/max(W,.001), f1=cris(gn(vec3(x*2.2+uSem,y*16./max(uLa,.2),uT*1.5)),2.6), f2=cris(gn(vec3(x*5.+uSem,y*30.,uT*2.+4.)),2.8), nu=clamp(ss(.62,.98,pr+.22*n)+.45*f1*ss(.15,.6,pr),0.,1.); vec3 b=mix(em(.25+.24*f1+.18*f2+.08*n),ou(.70+.12*f2),nu); float ab=ss(.03,.0,W); vec3 c=ou(.92)*fi*mix(.45,.9,ab)+b*de+em(.50)*bo*.9+em(.30)*ha*.8; float a=clamp(max(max(fi,de),max(bo*.8,ha*.42)),0.,1.)*po, pe=ss(.4,1.6,length(vW-uCam)); if(a<.003) discard; o=vec4(c*po*pe,a*.95*pe); return; }\n vec3 c=cor(1.,uTom)*fi+cor(.86+.2*n,uTom)*de+ou(.62)*bo*.9+cor(.40,uTom)*ha*.55; float a=clamp(max(max(fi,de),max(bo*.7,ha*.30)),0.,1.)*po; c*=po; if(a<.003) discard; o=vec4(c*ss(.4,1.6,length(vW-uCam)),a*.9); }"))));
}
{
Js.nada((String) (p17.p(this.G_1926, "uniform mat4 uMo; uniform float uRr,uHh; out vec2 vQ; out vec3 vW; void main(){ float a=position.x*6.2831853; vQ=position.xy; vec4 w=uMo*vec4(cos(a)*uRr,(position.y-.5)*uHh,sin(a)*uRr,1.); vW=w.xyz; gl_Position=projectionMatrix*viewMatrix*w; }")));
}
{
Js.nada((String) (p18.p(this.G_1926, (this.BASE_1924 + this.GLIFO_1928) + ("uniform float uNc,uSem,uSo,uDs,uTom,uForca; in vec2 vQ; in vec3 vW; out vec4 o; void main(){ float x=vQ.x*uNc, c=floor(x), fw=max(fwidth(vQ.y)*2.4,.01); vec2 p=vec2((fract(x)-.5)*2.,(vQ.y-.5)*2.); float vi=ss(c/uNc,c/uNc+.10,uSo*1.12)*ss(c/uNc,c/uNc-.10,uDs*1.12-.10*step(uDs,.001)); if(vi<.003) discard;\n float d=glifo(p*vec2(1.05,1.45),c+uSem*31.), l=ss(.07+fw,.07-fw*.5,d), ha=exp(-max(d,0.)*6.5)*.34, y=abs(p.y), tr=ss(.035+fw,.02,abs(y-.93))+ss(.03+fw,.01,abs(y-.80))*.5*step(.25,fract(x*3.)); float pu=.72+.28*sin(uT*4.-c*1.3); vec3 C=cor(.78*pu+.1,uTom)*l+cor(.42,uTom)*ha+cor(.50,0.)*tr; float a=clamp(l+ha*.7+tr*.8,0.,1.)*vi*uForca*ss(.6,2.4,length(vW-uCam)); o=vec4(C*vi*uForca*ss(.6,2.4,length(vW-uCam)),a*.8); }"))));
}
{
Js.nada((String) (p19.p(this.G_1926, "uniform mat4 uMo; uniform float uRr; out vec2 vP; out vec3 vW; void main(){ vP=position.xy; vec4 w=uMo*vec4(position.x*uRr,0.,position.y*uRr,1.); vW=w.xyz; gl_Position=projectionMatrix*viewMatrix*w; }")));
}
    }

    private void inicio7() {
{
Js.nada((String) (p20.p(this.G_1926, (this.BASE_1924 + this.GLIFO_1928) + ("uniform float uGi,uSo,uDs,uTi,uForca,uPul; in vec2 vP; in vec3 vW; out vec4 o; const float TAU=6.2831853; float lin(float d,float w,float f){ return ss(w+f,max(w-f,0.),abs(d)); }\nvoid main(){ float r=length(vP), f=max(fwidth(r),.0008)*1.1, a=atan(vP.y,vP.x); if(r>1.) discard; float gr=uTi>.5?.0045:.010; float g=0.,e=0.,ha=0.; // g ouro, e esmeralda\n g+=lin(r-.975,gr*1.5,f)+lin(r-.935,gr*.6,f)*.8; e+=lin(r-.775,gr,f); ha+=exp(-abs(r-.975)*(uTi>.5?60.:26.))*.5;\n { float n=uTi>.5?32.:16., x=(a-uGi)/TAU*n, c=floor(x); vec2 p=vec2((fract(x)-.5)*2.,(r-.855)/.068); float q=glifo(p*vec2(.95*r*TAU/n/.136*1.15,1.1),mod(c,n)+3.), fq=f/.068; g+=ss(.10+fq,.10-fq*.5,q)*step(abs(p.y),1.05)*(.7+.3*sin(uT*3.-c)); ha+=exp(-max(q,0.)*6.)*.20*ss(1.1,.9,abs(p.y)); } // sinais\n { float x=(a+uGi*1.7)/TAU*60., c=mod(floor(x+.5),60.), L=mod(c,5.)<.5?.095:.045, w=abs(fract(x+.5)-.5)/60.*TAU*r; e+=ss(gr*(L>.06?1.7:.8)+f,0.,w)*step(r,.765)*step(.765-L,r); } // minutos\n if(uTi>.5){ g+=lin(r-.60,gr*.8,f); float s=0.; for(int i=0;i<7;i++){ float b=float(i)*TAU/7.-uGi*.6; s=max(s,lin(dot(vP,vec2(cos(b),sin(b)))-.60*cos(TAU*3./14.),gr*.8,f)); s=max(s,.6*lin(dot(vP,vec2(cos(b+.45),sin(b+.45)))-.60*cos(TAU*2./14.),gr*.5,f)); } e+=s*step(r,.60); \n  float de=.235+.030*ss(-.35,.35,sin(a*14.+uGi*9.)); g+=lin(r-de,gr,f)+lin(r-.155,gr*.7,f); \n  for(int i=0;i<7;i++){ float b=float(i)*TAU/7.-uGi*.6; vec2 c=vec2(cos(b),sin(b))*.60; float q=length(vP-c); g+=lin(q-.055,gr*.8,f)+ss(.022+f,.022-f,q); } }\n else { float de=.60+.035*ss(-.35,.35,sin(a*24.-uGi*12.)); g+=lin(r-de,gr*.9,f); }\n // ponteiros: correm pra trás\n for(int i=0;i<2;i++){ float b=-uGi*(i==0?4.:1.3)+float(i)*2.1, L=i==0?.74:.50, t=dot(vP,vec2(cos(b),sin(b))), l=abs(dot(vP,vec2(-sin(b),cos(b)))), i0=uTi>.5?.02:.62; if(t>i0&&t<L){ float w=(i==0?.014:.020)*(1.-(t-i0)/(L-i0))+.002; g+=ss(w+f,w-f,l)*1.2; } }\n float va=fract((a+TAU*.25)/TAU), vi=ss(va,va+.05,uSo*1.06)*ss(va,va-.05,uDs*1.06-.05*step(uDs,.001)); float pu=exp(-abs(r-uPul)*16.)*step(.001,uPul); g=min(g,1.3); e=min(e,1.2);\n float fo=uForca*vi*ss(.4,2.5,length(vW-uCam)); float fu=uPal*ss(1.,.93,r)*(uTi>.5?.50:.0)*(.75+.5*gn(vec3(vP*3.,uT*.3))); vec3 C=ou(.60+.26*pu)*g+em(.58+.3*pu)*e+vec3(.004,.030,.016)*fu+ou(.36)*ha+em(.30)*(.10+.5*pu)*ss(1.,.9,r)*uTi; float A=clamp(g+e+ha*.6+(.10+.25*pu)*uTi+fu,0.,1.); o=vec4(C*fo,A*fo*.82); }"))));
}
    }

    private void inicio8() {
{
Js.nada((String) (p21.p(this.G_1926, this.BASE_1924 + ("in float aS; out vec3 vN,vW,vO; out float vS; void main(){ vS=aS; vO=position; vec3 p=position;\n#if CAPA==1\n p+=normalize(normal+vec3(0.,0.,0.))*.055;\n#endif\n vec4 w=modelMatrix*vec4(p,1.); vW=w.xyz; vN=normalize(mat3(modelMatrix)*normal); gl_Position=projectionMatrix*viewMatrix*w; }"))));
}
{
Js.nada((String) (p22.p(this.G_1926, this.BASE_1924 + ("uniform float uAl,uQu; in vec3 vN,vW,vO; in float vS; out vec4 o; void main(){ vec3 n=normalize(vN),vi=normalize(vW-uCam); float fr=abs(dot(n,vi));\n#if CAPA==1\n float a=pow(fr,2.2)*.20*uAl; o=vec4(ne(.40)*a,a*.4); return;\n#else\n float f=gn(vec3(vO.z*5.-uT*6.,vO.xy*14.)), es=pow(max(reflect(vi,n).y*.5+.5,0.),4.); float h=mix(.84,.44,ss(.05,.9,vS))+.25*es+.14*f+.25*uQu; vec3 c=uPal>.5?mix(em(mix(.50,.27,ss(.05,.9,vS))+.16*es+.20*uQu)+ou(.66)*cris(f,3.4)*.95+ou(.8)*pow(fr,9.)*.35,ou(.50+.3*es),step(1.5,vS)):mix(ne(h),ou(.58+.3*es),step(1.5,vS)); float a=(vS>1.5?1.:.90)*uAl; o=vec4(c*a,a);\n#endif\n }"))));
}
{
Js.nada((String) (p23.p(this.G_1926, "in vec4 aQ; out vec4 vQ; out vec3 vW; void main(){ vQ=aQ; vW=position; gl_Position=projectionMatrix*viewMatrix*vec4(position,1.); }")));
}
{
Js.nada((String) (p24.p(this.G_1926, this.BASE_1924 + ("in vec4 vQ; in vec3 vW; out vec4 o; void main(){ float u=vQ.x,y=vQ.y, n=gn(vec3(u*3.-uT*2.,y*5.,vQ.w*9.)), n2=gn(vec3(u*7.-uT*5.,y*13.,vQ.w*5.)); float fi=exp(-abs(y-.72)*13.), co=ss(-1.,.72,y)*ss(1.,.80,y), ri=cris(n2,2.2); float viv=ss(1.,.62,u*1.1+n*.28+(1.-co)*.25); if(uPal>.5){ float w=gn(vec3(u*2.6-uT*.7,y*1.5,vQ.w*4.))*.35, f1=cris(gn(vec3(u*1.6-uT*.8,(y+w)*5.5,vQ.w*7.)),3.4), f2=cris(gn(vec3(u*3.1-uT*1.4,(y+w)*11.,vQ.w*3.+5.)),3.2), nu=exp(-abs(y-.62-w*.25)*9.)*(1.-.7*u); vec3 C=mix(em(.20+.30*f1+.24*f2),ou(.72+.25*f1),clamp(nu+.40*f1*f2,0.,1.)); float a=clamp(viv*(.42*co+.75*f1*co+.45*f2*co+.95*nu)*vQ.z*ss(.5,2.2,length(vW-uCam)),0.,1.); o=vec4(C*a,a*.92); return; } float h=.30+.62*fi*(1.-u)+.28*ri*co-.12*u; float a=viv*(.85*fi+.32*co*co+.35*ri*co)*vQ.z*ss(.5,2.2,length(vW-uCam)); a=clamp(a,0.,1.); o=vec4(cor(h,vQ.w)*a,a*.62); }"))));
}
    }

    private void inicio9() {
{
Js.nada((String) (p25.p(this.G_1926, this.BASE_1924 + ("in vec3 aN,aG; in vec4 aQ,aT; in float aH; uniform float uK,uFim,uFi2,uPf,uDir; uniform vec3 uMa[2]; out vec3 vN,vW; out vec4 vQ; out float vP; void main(){ float u=aQ.x, he=(uK-aT.x)/aT.y; he=he<=0.?0.:1.-pow(1.-min(he,1.),1.7); float vo=clamp((uK-uFim-.12*fract(aT.z*7.))/uFi2,0.,1.); he*=1.-vo*vo; vN=aN; vW=position; vQ=aQ; vP=0.; if(he<=0.001||u>he+.02){ " + this.FORA_1925 + " return; }\n float s=u*aT.w, r=aQ.z*(.30+.70*ss(0.,.10,he-u))*ss(-.02,.02,he-u); float pu=pow(max(.5+.5*sin(s*1.25+uK*9.*uDir+aT.z*6.28),0.),9.)*uPf*ss(.95,.8,vo); r*=1.+.75*pu; r*=1.+.28*gn(vec3(s*2.6,aT.z*9.,1.)); vP=pu;\n vec3 c=position+vec3(gn(vec3(s*.55,uK*.9,aT.z*7.)),gn(vec3(s*.55,uK*.9,aT.z*7.+30.)),gn(vec3(s*.55,uK*.9,aT.z*7.+60.)))*aG.x*sin(3.14159*min(u*1.25,1.)); c+=uMa[int(aH+.5)]*pow(1.-u,3.);\n#if CAPA==1\n r=r*3.3+.03;\n#endif\n r*=ss(.25,3.4,length(c-uCam)); vW=c+aN*r; gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }"))));
}
{
Js.nada((String) (p26.p(this.G_1926, this.BASE_1924 + ("uniform float uDir; in vec3 vN,vW; in vec4 vQ; in float vP; out vec4 o; void main(){ float q=abs(dot(normalize(vN),normalize(vW-uCam))), c=vQ.w;\n#if CAPA==1\n float a=pow(q,2.8)*(.17+.34*vP); o=vec4(mix(cor(.38,c),uDir<0.?ag(.52):ou(.5),vP*.6)*a,a*.38);\n#else\n float s=vQ.x*26., an=vQ.y; float n=gn(vec3(s*.9+uT*1.1,cos(an+s*.8)*1.6,sin(an+s*.8)*1.6)), n2=gn(vec3(s*2.2+uT*2.3,cos(an-s*.6)*3.4,sin(an-s*.6)*3.4)+n); float fi=cris(n,3.)*.5+cris(n2,2.8)*.35; // casca torcida\n float h=.20+.34*q*q+.40*fi+.14*n; vec3 C=mix(cor(h,c),uDir<0.?ag(.74+.25*q):ou(.80+.25*q),vP*.92); float a=ss(0.,.28,q)*.96; o=vec4(C*a,a*.95);\n#endif\n }"))));
}
{
Js.nada((String) (p27.p(this.G_1926, (((String) (Js.texto((String) (Js.texto(this.BASE_1924, "slice", new Object[]{(Object) (Js.n(Js.texto(this.BASE_1924, "indexOf", new Object[]{"// quatro rampas"})))})), "replace", new Object[]{"float fim(", "float fimC("}))) + this.m_fx.RUIDO_508) + ("uniform vec4 uTe; float nuvT(vec3 p){ return .5+gn(p)*.48+gn(p*2.1+3.)*.28+gn(p*4.4+7.)*.15; }"))));
}
    }

    private void inicio10() {
{
Js.nada((String) (p28.p(this.G_1926, "s=azul(d); if(d.y>.012) s=mix(s,vec3(1.),bloco(plano(d,104.))*some(d,104.)); s=mix(s,vec3(1.,.97,.82),solQ(d));\nif(uDark>.003){ float y=max(d.y,0.); vec3 f=mix(vec3(.040,.110,.088),vec3(.004,.014,.014),ss(0.,.50,y)); f+=vec3(.16,.20,.07)*exp(-y*14.)*.55; f+=vec3(.55,.9,.7)*estrelas(d)*ss(.25,.7,y)*.5*uDark;\n if(d.y>.012){ float al=(118.-uCam.y)/d.y; vec2 w=uCam.xz+d.xz*al; float lon=ss(1000.,240.,al); vec3 p=vec3(w*.0105,uT*.03); float n=nuvT(p), nl=nuvT(p+vec3(.22,.14,.05)); float tom=clamp(.42+(n-nl)*2.1,0.,1.); tom=mix(floor(tom*4.+.5)/4.,tom,.4); float cob=ss(.46,.66,n)*lon*(1.-.55*uTe.x); f=mix(f,mix(vec3(.006,.022,.020),vec3(.070,.150,.115),tom),cob*.9); }\n if(uTe.x>.003){ float R=acos(clamp(d.y,-1.,1.)), a=atan(d.z,d.x)+uTe.z*exp(-R*2.2)*2.5; float sr=max(sin(R),.02), fo=0.,fe=0.,br=0.; // urdume: fios do alto até o horizonte, cada um com a sua grossura e o seu passo\n  for(int k=0;k<2;k++){ float N=k==0?84.:39., x=(a+(k==0?0.:.07))/6.2831853*N+gn(vec3(cos(a)*2.,sin(a)*2.,R*1.6+uT*.12+float(k)*5.))*.75, c=floor(x), h=h1(vec3(mod(c+N*4.,N),float(k),4.)), di=abs(fract(x)-.5-(h-.5)*.5)/N*6.2831853*sr, g=(.0009+.0022*h*h)*(k==0?1.:1.7); float pu=pow(.5+.5*sin(R*9.+uT*(2.+3.*h)+h*40.),12.)*uTe.w; float l=ss(g*2.2,g*.3,di)*(.30+.45*h+1.4*pu)+exp(-di*(k==0?150.:90.))*(.10+.45*pu); l*=ss(.04,.35,R); if(fract(h*13.)<.42) fo+=l; else fe+=l; br+=pu*exp(-di*60.); }\n  // trama: passa por cima de um fio e por baixo do outro\n  float yr=(1.5708-R)*15.+gn(vec3(cos(a)*3.,sin(a)*3.,uT*.1))*.9, cy=floor(yr), dy=abs(fract(yr)-.5)/15., al2=mod(floor(a/6.2831853*84.)+cy,2.), hy=h1(vec3(cy,3.,8.)); float ate=ss(0.,-.10,(1.5708-R)-uTe.y*1.62+.10*gn(vec3(cos(a)*4.,sin(a)*4.,3.))); float tr=(ss(.0042,.0010,dy)*(.25+.75*al2)+exp(-dy*120.)*.12)*ate*(.35+.65*hy); fo+=tr*step(.55,hy); fe+=tr*step(hy,.55);\n  float no=exp(-R*7.)*.9+exp(-R*2.4)*.22; f*=1.-.35*uTe.x*ate; f+=(ou(.56)*fo+em(.52)*fe+ou(.50)*no*(.5+.5*uTe.w)+em(.34)*no)*uTe.x*ss(-.02,.07,d.y); }\n f=mix(f,uFogE*mix(1.,.6,uNoite),ss(.10,.0,d.y)*.85); s=mix(s,f*mix(1.,.66,uNoite),ss(0.,1.,uDark*1.12)); } s+=brilho(d);")));
}
    }

    private void inicio11() {
{
Js.nada((String) (p29.p(this.G_1926, (((String) (Js.texto(this.BASE_1924, "slice", new Object[]{(Object) (Js.n(Js.texto(this.BASE_1924, "indexOf", new Object[]{"// quatro rampas"})))}))) + this.m_fx.RUIDO_508) + ("uniform vec4 uNv,uNk; void ponto(vec3 p,float t,out float D,out vec3 C){ D=0.; C=vec3(0.); float q=uNk.x,k=q/uNk.y; if(k<=0.||k>=1.) return; float su=ss(.66,1.,k), ab=(1.-exp(-q*5.))*(1.-.80*su*su); vec3 v=(p-uNv.xyz)/uNv.w; if(v.y<-.3) return; v.y*=uNk.w; float r=length(v)/max(ab,.02); if(r>1.55) return;\n float an=(1.9-min(r,1.6))*(.55*q+5.*su*su)+.0; float c=cos(an),s=sin(an); vec3 g=vec3(c*v.x-s*v.z,v.y,s*v.x+c*v.z)*uNv.w/max(ab,.3)*.62; float n=gn(g*.85-vec3(0.,q*.55,0.))*.66+gn(g*1.9-vec3(0.,q*1.,0.))*.38+gn(g*4.3+vec3(q*.7,0.,0.))*.20; float go=1.-abs(gn(g*.9+7.))*1.6;\n float d=.84-r+n*.95+.22*go-.55*su; if(d<=0.) return; D=ss(0.,.20,d)*(30./uNv.w)*ss(.35,1.6,t); float nl=gn((g+vec3(-.5,.8,-.4))*.85-vec3(0.,q*.55,0.)); float s2=clamp(.46+(n-nl*.66)*.85+v.y*.55,0.,1.); if(uPal>.5){ vec3 w=g+vec3(gn(g*.7+vec3(0.,uT*.16,2.)),gn(g*.7+vec3(5.,-uT*.12,0.)),gn(g*.7+9.))*.9; float s3=clamp(.46+(n-nl*.66)*.85+v.y*.55,0.,1.); C=mix(vec3(.0012,.0050,.0030),vec3(.018,.072,.034),s3*s3)*mix(1.45,1.,uDark);\n float de=uNk.z*exp(-r*1.5), gl=(de+.40*ss(0.,.3,d))*mix(1.,3.,uNoite), am=cris(gn(vec3(w.x*.9,w.y*2.3,w.z*.9)+vec3(0.,-uT*.35,3.)),8.5), ja=cris(gn(vec3(w.x*1.5,w.y*1.9,w.z*1.5)+vec3(uT*.22,0.,9.)),6.), fi=cris(gn(w*3.4+vec3(0.,uT*.4,0.)),7.); C+=vec3(.010,.155,.070)*de*(.35+1.3*ss(.6,.0,d))+vec3(.12,.92,.46)*(ja*1.25+fi*.5*ja)*gl+vec3(.035,.42,.19)*(am*1.5+fi*.5*am)*gl; D*=.9; return; }\n s2=mix(floor(s2*3.+.5)/3.,s2,.35); C=mix(vec3(.004,.009,.007),vec3(.072,.135,.050),s2*s2)*mix(1.35,1.0,uDark);\n float de=uNk.z*exp(-r*1.7), ve=cris(gn(g*1.25+vec3(0.,-uT*.7,3.)),3.2), vo=cris(gn(g*1.7+vec3(uT*.5,0.,9.)),5.); C+=vec3(.03,.62,.28)*de*(.35+1.5*ss(.6,.0,d))+em(.62)*ve*de*.9+ou(.60)*vo*de*(.6+.9*step(.3,sin(uT*17.+r*9.))); }"))));
}
    }

    private void inicio12() {
{
Js.nada((String) (p30.p(this.G_1926, (((String) (Js.texto(this.BASE_1924, "slice", new Object[]{(Object) (Js.n(Js.texto(this.BASE_1924, "indexOf", new Object[]{"// quatro rampas"})))}))) + this.m_fx.RUIDO_508) + ("uniform vec4 uNv,uNk,uNa[5]; void ponto(vec3 p,float t,out float D,out vec3 C){ D=0.; C=vec3(0.); float m=-9.,r=9.,q=0.; for(int i=0;i<5;i++){ float a=uNk.x-uNa[i].w, k=a/uNk.y; if(k<=0.||k>=1.) continue; float su=ss(.62,1.,k), ab=(1.-exp(-a*5.))*(1.-.70*su*su); vec3 v=(p-uNa[i].xyz)/uNv.w; if(v.y<-.34) continue; v.y*=uNk.w; float l=length(v)/max(ab,.02), e=.84-l-.62*su; if(e>m){ m=e; r=l; q=a; } } if(m<-1.15) return;\n vec3 g=(p-uNv.xyz)*.62; float w=.35*uNk.x; g.xz=mat2(cos(w),-sin(w),sin(w),cos(w))*g.xz; float n=gn(g*.85-vec3(0.,q*.55,0.))*.66+gn(g*1.9-vec3(0.,q,0.))*.38+gn(g*4.3+vec3(q*.7,0.,0.))*.20, go=1.-abs(gn(g*.9+7.))*1.6, d=m+n*.95+.22*go; if(d<=0.) return; D=ss(0.,.20,d)*(30./uNv.w)*.8*ss(.35,1.6,t); float nl=gn((g+vec3(-.5,.8,-.4))*.85-vec3(0.,q*.55,0.)), s2=clamp(.46+(n-nl*.66)*.85+(p.y-uNv.y)/uNv.w*.55,0.,1.); if(uPal>.5){ vec3 w=g+vec3(gn(g*.7+vec3(0.,uT*.16,2.)),gn(g*.7+vec3(5.,-uT*.12,0.)),gn(g*.7+9.))*.9; float s3=clamp(.46+(n-nl*.66)*.85+(p.y-uNv.y)/uNv.w*.55,0.,1.); C=mix(vec3(.0012,.0050,.0030),vec3(.018,.072,.034),s3*s3)*mix(1.45,1.,uDark);\n float de=uNk.z*exp(-r*1.5), gl=(de+.40*ss(0.,.3,d))*mix(1.,3.,uNoite), am=cris(gn(vec3(w.x*.9,w.y*2.3,w.z*.9)+vec3(0.,-uT*.35,3.)),8.5), ja=cris(gn(vec3(w.x*1.5,w.y*1.9,w.z*1.5)+vec3(uT*.22,0.,9.)),6.), fi=cris(gn(w*3.4+vec3(0.,uT*.4,0.)),7.); C+=vec3(.010,.155,.070)*de*(.35+1.3*ss(.6,.0,d))+vec3(.12,.92,.46)*(ja*1.25+fi*.5*ja)*gl+vec3(.035,.42,.19)*(am*1.5+fi*.5*am)*gl; D*=.9; return; }\n s2=mix(floor(s2*3.+.5)/3.,s2,.35); C=mix(vec3(.004,.009,.007),vec3(.072,.135,.050),s2*s2)*mix(1.35,1.0,uDark);\n float de=uNk.z*exp(-r*1.7), ve=cris(gn(g*1.25+vec3(0.,-uT*.7,3.)),3.2), vo=cris(gn(g*1.7+vec3(uT*.5,0.,9.)),5.); C+=vec3(.03,.62,.28)*de*(.35+1.5*ss(.6,.0,d))+em(.62)*ve*de*.9+ou(.60)*vo*de*(.6+.9*step(.3,sin(uT*17.+r*9.))); }"))));
}
    }
}
