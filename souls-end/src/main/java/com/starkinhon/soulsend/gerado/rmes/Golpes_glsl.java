// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.rmes;

import com.starkinhon.poderes.teatro.*;

@SuppressWarnings({"unused", "RedundantCast", "unchecked"})
public final class Golpes_glsl {
    Fx m_fx;
    private static final Ps p1 = new Ps("tubV");
    private static final Ps p2 = new Ps("tubF");
    private static final Ps p3 = new Ps("voxV");
    private static final Ps p4 = new Ps("voxF");
    private static final Ps p5 = new Ps("ondV");
    private static final Ps p6 = new Ps("ondF");
    private static final Ps p7 = new Ps("risV");
    private static final Ps p8 = new Ps("rodV");
    private static final Ps p9 = new Ps("risF");
    private static final Ps p10 = new Ps("helV");
    private static final Ps p11 = new Ps("helF");
    private static final Ps p12 = new Ps("funV");
    private static final Ps p13 = new Ps("funF");
    private static final Ps p14 = new Ps("folV");
    private static final Ps p15 = new Ps("folF");
    private static final Ps p16 = new Ps("chaV");
    private static final Ps p17 = new Ps("chaF");
    private static final Ps p18 = new Ps("bolV");
    private static final Ps p19 = new Ps("bolF");
    private static final Ps p20 = new Ps("fenV");
    private static final Ps p21 = new Ps("fenF");
    private static final Ps p22 = new Ps("queV");
    private static final Ps p23 = new Ps("queF");
    private static final Ps p24 = new Ps("jorV");
    private static final Ps p25 = new Ps("jorF");
    private static final Ps p26 = new Ps("faisV");
    private static final Ps p27 = new Ps("faisF");
    private static final Ps p28 = new Ps("clarV");
    private static final Ps p29 = new Ps("clarF");
    private static final Ps p30 = new Ps("cordV");
    private static final Ps p31 = new Ps("cordF");
    private static final Ps p32 = new Ps("ceuD");
    private static final Ps p33 = new Ps("ceu");
    private static final Ps p34 = new Ps("vol");
    private static final Ps p35 = new Ps("poV");
    private static final Ps p36 = new Ps("poF");
    private static final Ps p37 = new Ps("laV");
    private static final Ps p38 = new Ps("laF");
    private static final Forma F0 = Forma.de("BASE", "FORA");
    String BASE_1934;
    String FORA_1935;
    Jo G_1936;
    String PANO_1937;
    String CHAPA_1938;
    String MAT__1939;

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
this.BASE_1934 = (this.m_fx.COMUM_506 + this.m_fx.RUIDO_508) + ("\n// plasma: cobalto\nvec3 ra4(float h, vec3 a, vec3 b, vec3 c, vec3 d){ vec3 k=mix(a,b,ss(0.,.30,h)); k=mix(k,c,ss(.26,.62,h)); return mix(k,d,ss(.60,1.,h)); }\nvec3 cor(float h, float c){ // 0 impacto celeste, 1 azul-neon, 2 vento cinza-gelo, 3 violeta, 4 o verde do inimigo\n if(c<.5) return ra4(h,vec3(.03,.10,.24),vec3(.20,.56,1.02),vec3(.72,1.18,1.45),vec3(2.1,2.25,2.35));\n if(c<1.5) return ra4(h,vec3(.004,.03,.16),vec3(.01,.24,1.05),vec3(.12,.95,1.75),vec3(1.9,2.35,2.5));\n if(c<2.5) return ra4(h,vec3(.16,.21,.28),vec3(.50,.60,.70),vec3(.84,.92,1.0),vec3(1.12,1.18,1.22));\n if(c<3.5) return ra4(h,vec3(.016,.004,.06),vec3(.12,.03,.44),vec3(.46,.20,1.30),vec3(1.55,1.35,2.3));\n return ra4(h,vec3(.0,.05,.012),vec3(.03,.50,.09),vec3(.36,1.45,.38),vec3(1.9,2.5,1.85)); }\nvec3 pl(float h){ return cor(h,1.); }\nvec3 h33(vec3 p){ return vec3(h1(p),h1(p+17.3),h1(p+41.9)); }\nvoid eixos(vec3 n, out vec3 x, out vec3 z){ x=normalize(cross(abs(n.y)>.93?vec3(0.,0.,1.):vec3(0.,1.,0.),n)); z=cross(x,n); }\nfloat cris(float n, float l){ return pow(max(1.-abs(n)*l,0.),2.4); }\n");
this.FORA_1935 = "gl_Position=vec4(2.,2.,2.,1.);";
}
{
this.G_1936 = new Jo(F0, this.BASE_1934, this.FORA_1935);
}
{
this.PANO_1937 = "vec3 pano(float s, float a, float te, float an, out float luz){ float px=floor(a*16.), k=h1(vec3(floor(s),px,3.)); vec3 c=mix(vec3(.050,.115,.46),vec3(.085,.20,.64),.25+.55*k); c=mix(c,vec3(.10,.30,.86),te*.45);\n float l=abs(a-.5)*2.; if(l>.80) c=vec3(.030,.036,.062)*(1.+.5*k); // faixa preta\n float f=fract(s*an), pr=step(1.5,mod(floor(s),3.))*step(mod(floor(s),3.),2.5), w=mix(.15*ss(.05,.3,te),mix(.96,.34,ss(0.,.5,te)),pr); float se=(1.-ss(w*.5,w*.5+.03,abs(f-.5)))*step(.02,w); float fl=(1.-ss(.03,.055,abs(l-.76)))*.9; luz=max(se*step(l,.80),fl)*(.35+.9*te); c=mix(c,vec3(.82,.90,1.)*(1.+.7*te),max(se*step(l,.80),fl)); return c; }\nvec3 borracha(vec3 c, vec3 n, vec3 w, float te, float brilho){ vec3 vi=normalize(w-uCam), r=reflect(vi,n); float s=pow(max(dot(r,normalize(vec3(-.62,.62,-.35))),0.),26.)*mix(1.,.25,uNoite), fr=pow(1.-abs(dot(n,vi)),3.); return c+vec3(.75,.88,1.)*s*brilho+vec3(.16,.48,1.0)*fr*(.10+.55*te); }";
}
{
Js.nada((String) (p1.p(this.G_1936, "in vec3 aN; in vec4 aQ; out vec3 vN,vW; out vec4 vQ; void main(){ vN=aN; vW=position; vQ=aQ; gl_Position=projectionMatrix*viewMatrix*vec4(position,1.); }")));
}
    }

    private void inicio1() {
{
Js.nada((String) (p2.p(this.G_1936, ((this.BASE_1934 + this.m_fx.LUZ_507) + this.PANO_1937) + ("in vec3 vN,vW; in vec4 vQ; out vec4 o; void main(){ vec3 n=normalize(vN); if(!gl_FrontFacing) n=-n; float te=clamp(vQ.z,0.,1.), lu; vec3 c=pano(vQ.x,fract(vQ.y),te,1.,lu); if(vQ.w>1.5){ float k=h1(vec3(floor(vQ.x*3.),floor(vQ.y*16.),5.)), b=vQ.x-8.05; if(b>0.){ c=mix(vec3(.27,.155,.095),vec3(.37,.22,.145),.3+.4*k+.2*te); lu=0.; if(b<.34){ c=vec3(.030,.036,.062); } else if(b<.46){ c=vec3(.25,1.1,1.5); lu=.6; } } } else if(vQ.w>.5){ float k=h1(vec3(floor(vQ.x*1.6),floor(vQ.y*16.),8.)); c=vec3(.86,.90,.97)*(.84+.16*k)*(fract(vQ.x*.8+vQ.y*2.)<.16?.72:1.); lu=0.; } float face=.74+.26*n.y+.06*abs(n.z); vec3 q=ilumina(c,vW,n,face,1.,.25); q+=c*.35*uDark*face; q=borracha(q,n,vW,te,.30+.5*te); q+=vec3(.55,.85,1.15)*lu*te*.55; o=vec4(neblina(q,vW,.25),1.); }"))));
}
{
Js.nada((String) (p3.p(this.G_1936, "in vec3 aC; in vec2 aE; out vec3 vC,vW,vN; out vec2 vE; void main(){ vC=aC; vE=aE; vec4 w=modelMatrix*vec4(position,1.); vW=w.xyz; vN=normalize(mat3(transpose(inverse(modelMatrix)))*normal); gl_Position=projectionMatrix*viewMatrix*w; }")));
}
{
Js.nada((String) (p4.p(this.G_1936, ((this.BASE_1934 + this.m_fx.LUZ_507) + this.PANO_1937) + ("uniform float uCarga,uBor; in vec3 vC,vW,vN; in vec2 vE; out vec4 o; void main(){ vec3 n=normalize(vN); float face=.74+.26*n.y+.06*abs(n.z); vec3 c=ilumina(vC,vW,n,face,1.,.25); c+=vC*.35*uDark*face; if(uBor>.01) c=borracha(c,n,vW,uCarga*.6,.3*uBor); if(vE.x>.01) c=mix(c,cor(.42+.45*uCarga,vE.y>.5?3.:1.),vE.x*(.25+.75*uCarga)); o=vec4(neblina(c,vW,.25),1.); }"))));
}
{
Js.nada((String) (p5.p(this.G_1936, this.BASE_1934 + ("in vec4 iA,iB,iC; in vec3 iD; uniform float uK; out vec3 vW,vN; out vec2 vU; flat out vec4 vI; void main(){ float q=uK-iA.w,k=q/iB.w; vI=vec4(k,iC.w*31.,iD.x,iD.y); vU=vec2(0.); vW=vN=vec3(0.); if(k<=0.||k>=1.){ " + this.FORA_1935 + " return; } float u=position.x*6.28318,v=position.y; vec3 n=normalize(iB.xyz),X,Y; eixos(n,X,Y); vec3 d=X*cos(u)+Y*sin(u); float g=gn(vec3(cos(u)*1.6,sin(u)*1.6,iC.w*31.+q*2.)), g2=gn(vec3(cos(u)*5.,sin(u)*5.,iC.w*17.)); float r=mix(iC.x,iC.y,1.-exp(-q*iD.z))*(1.+.05*g+.02*g2); float L=iC.z*(.35+.65*ss(0.,.25,k))*(1.+.5*g2); vec3 p=iA.xyz+d*max(r-L*v*.85,.0)-n*L*v*v*.9; if(p.y<.04&&iA.y>.0) p.y=.04; vU=vec2(u,v); vN=normalize(d*.4+n); vW=p; gl_Position=projectionMatrix*viewMatrix*vec4(p,1.); }"))));
}
    }

    private void inicio2() {
{
Js.nada((String) (p6.p(this.G_1936, this.BASE_1934 + ("in vec3 vW,vN; in vec2 vU; flat in vec4 vI; out vec4 o; void main(){ float k=vI.x,v=vU.y; vec2 c=vec2(cos(vU.x),sin(vU.x)); float n=gn(vec3(c*4.5,v*.7+vI.y)), n2=gn(vec3(c*12.,v*1.1+vI.y-uT*1.5)), n3=gn(vec3(c*27.,v*1.6+vI.y)); float ri=cris(n2,2.5)*.6+cris(n3,2.3)*.45; float la=exp(-v*16.)*(.75+.5*n); float ra=ss(1.,.72,v*.85+n*.35+n2*.2+k*k*1.05); float h=.34+.60*la+.30*ri*(1.-v)-.18*k; float a=ra*(la*1.05+(.10+.50*ri)*(1.-v)*(1.-v))*vI.w*(1.-k*k)*ss(.4,1.8,length(vW-uCam)); a=clamp(a,0.,1.); o=vec4(cor(h,vI.z)*a,a*.72); }"))));
}
{
Js.nada((String) (p7.p(this.G_1936, this.BASE_1934 + ("in vec4 iA,iB,iC; uniform float uK; out vec3 vN,vW; flat out vec2 vI; out float vU; void main(){ float q=uK-iA.w,k=q/iB.w; vI=vec2(k,iC.w); vN=vW=vec3(0.); vU=0.; if(k<=0.||k>=1.){ " + this.FORA_1935 + " return; } float u=position.x,a=position.y; vec3 d=normalize(iB.xyz),X,Y; eixos(d,X,Y); float L=length(iB.xyz), ca=1.-pow(1.-k,2.2), ra=pow(k,1.6), t=mix(ra,ca,u), s=iC.y*41.; vec3 c=iA.xyz+iB.xyz*t+(X*gn(vec3(t*2.2,s,1.))+Y*gn(vec3(t*2.2,s,7.)))*iC.z; float r=iC.x*pow(max(sin(3.14159*pow(u,.7)),0.),.8)*ss(0.,.12,k)*(1.-k*k); r*=ss(.5,2.5,length(c-uCam)); vN=X*cos(a)+Y*sin(a); vW=c+vN*r; vU=u; gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }"))));
}
{
Js.nada((String) (p8.p(this.G_1936, this.BASE_1934 + ("in vec4 iA,iB,iC; uniform float uK; uniform vec3 uAn; out vec3 vN,vW; flat out vec2 vI; out float vU; vec3 pt(float u,float q,float k){ float a=iB.y+iC.y*q+iB.z*u*ss(0.,.3,k), R=iB.x*(1.+.12*k+.05*sin(a*3.+iB.y)); return iA.xyz+uAn*0.+vec3(cos(a)*R,iC.z*(q/iB.w+.18*u)+.10*sin(a*2.+iB.y*3.),sin(a)*R); } void main(){ float q=uK-iA.w,k=q/iB.w; vI=vec2(k,iC.w); vN=vW=vec3(0.); vU=0.; if(k<=0.||k>=1.){ " + this.FORA_1935 + " return; } float u=position.x,a=position.y; vec3 c=pt(u,q,k), d=normalize(pt(u+.02,q,k)-pt(u-.02,q,k)+1e-6),X,Y; eixos(d,X,Y); float r=iC.x*pow(max(sin(3.14159*pow(u,1.5)),0.),.8)*ss(0.,.2,k)*ss(1.,.6,k); r*=ss(.8,3.,length(c-uCam)); vN=X*cos(a)+Y*sin(a); vW=c+vN*r; vU=u; gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }"))));
}
{
Js.nada((String) (p9.p(this.G_1936, this.BASE_1934 + ("in vec3 vN,vW; in float vU; flat in vec2 vI; out vec4 o; void main(){ float q=abs(dot(normalize(vN),normalize(vW-uCam))); float h=.40+.5*q*vU, a=ss(0.,.55,q)*(.28+.5*vU)*(1.-vI.x*.6); o=vec4(cor(h,vI.y)*a,a*.8); }"))));
}
{
Js.nada((String) (p10.p(this.G_1936, this.BASE_1934 + ("uniform vec3 uCe; uniform float uRa,uCh,uInc; out vec2 vP; out vec3 vW; void main(){ vP=position.xy; float r=length(vP); vW=uCe+vec3(vP.x*uRa,uCh*(1.-r*r)+.10*uRa*sin(atan(vP.y,vP.x)+uInc)*r*.5,vP.y*uRa); gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }"))));
}
    }

    private void inicio3() {
{
Js.nada((String) (p11.p(this.G_1936, this.BASE_1934 + ("uniform float uGi,uVel,uForca,uSem,uLag; in vec2 vP; in vec3 vW; out vec4 o; void main(){ float r=length(vP); o=vec4(0.); if(r>1.||r<.02) return; float a=atan(vP.y,vP.x), at=uGi-uLag*r, g=mod(at-a,3.14159)/3.14159; float w=a-uGi*.25; vec2 c=vec2(cos(w),sin(w)); float n=gn(vec3(c*(1.+r),r*9.+uSem)), n2=gn(vec3(c*1.7,r*23.+uSem-uT)), n3=gn(vec3(c*2.6,r*47.+uSem)); float ri=cris(n,2.3)*.55+cris(n2,2.2)*.6+cris(n3,2.)*.35;\n float ras=exp(-g*mix(9.,2.1,uVel)), pun=ss(.80,.90,r)*ss(1.,.96,r), fio=exp(-abs(r-.965)*60.); vec3 az=mix(vec3(.045,.12,.52),vec3(.14,.36,.98),clamp(ri*.8+ras*.35,0.,1.)); vec3 ve=cor(.55+.4*ri,2.); vec3 k=mix(ve,az,clamp(ras*1.25+.25,0.,1.)*ss(.86,.78,r)); k=mix(k,vec3(1.05,1.12,1.18),pun*(.35+.65*ras)); k=mix(k,vec3(1.1,1.2,1.3),fio*.8);\n float al=(.05+.34*ri*ss(.1,.5,r)*(.4+.6*ras)+.52*ras*ss(.05,.25,r)+.55*pun*(.25+.75*ras)+.55*fio)*uForca*ss(.8,3.,length(vW-uCam)); al=clamp(al,0.,.94); o=vec4(k*al*mix(1.,.55,uNoite*(1.-uLuz*.5)),al*.92); }"))));
}
{
Js.nada((String) (p12.p(this.G_1936, this.BASE_1934 + ("uniform vec3 uCe; uniform float uRa,uAlt2,uSem,uFase; out vec3 vN,vW; out vec2 vU; void main(){ float u=position.x*6.28318,v=position.y; vec2 d=vec2(cos(u),sin(u)); float g=gn(vec3(cos(u+uFase)*1.5,sin(u+uFase)*1.5,v*2.+uSem)); float R=uRa*(.30+.70*pow(v,.75))*(1.+.13*g); vec3 p=uCe+vec3(d.x*R,uAlt2*v,d.y*R); p.xz+=vec2(sin(v*3.+uT*3.),cos(v*3.+uT*3.))*.25*v; vU=vec2(u,v); vN=normalize(vec3(d.x,-.5,d.y)); vW=p; gl_Position=projectionMatrix*viewMatrix*vec4(p,1.); }"))));
}
{
Js.nada((String) (p13.p(this.G_1936, this.BASE_1934 + ("uniform float uForca,uSem,uFase,uMorre; in vec3 vN,vW; in vec2 vU; out vec4 o; void main(){ float v=vU.y,a=vU.x+uFase-v*3.2; vec2 c=vec2(cos(a),sin(a)); float n=gn(vec3(c*1.5,v*6.+uSem)), n2=gn(vec3(c*2.6,v*15.+uSem)+n*.4), n3=gn(vec3(c*4.,v*34.+uSem)); float ri=cris(n,2.2)*.5+cris(n2,2.)*.6+cris(n3,1.9)*.35; float fr=1.-abs(dot(normalize(vN),normalize(vW-uCam))); float viv=ss(1.,.62,v*.9+n*.34+uMorre*1.3)*ss(0.,.10,v); float al=viv*(.05+.55*ri*(.5+.5*fr)+.16*fr*fr)*uForca*ss(1.5,5.,length(vW-uCam)); al=clamp(al,0.,.9); vec3 k=mix(cor(.35+.5*ri,2.),vec3(.62,.50,.36),.45*ss(.55,.0,v)); o=vec4(k*al*mix(1.,.4,uNoite),al*.9); }"))));
}
    }

    private void inicio4() {
{
Js.nada((String) (p14.p(this.G_1936, this.BASE_1934 + ("in vec4 iA,iB; uniform float uK,uFim; uniform vec3 uCe; out vec3 vN,vW; out vec2 vP; flat out float vS; void main(){ float q=uK-iA.w; vS=iB.w; vP=position.xy; vN=vW=vec3(0.); if(q<=0.){ " + this.FORA_1935 + " return; } float f=max(uK-uFim,0.), s=iB.w*50.; float e=min(q,max(uFim-iA.w,0.)); float a=iA.y+iB.x*e, R=iA.x*(1.-.35*ss(0.,1.,e))+.5*gn(vec3(e*1.3,s,1.)), y=iA.z*ss(0.,.5,e)*0.+.05+min(iB.y*e,2.2+3.*fract(s))+.35*gn(vec3(e*1.7,s,5.)); vec3 p=uCe+vec3(cos(a)*R,y,sin(a)*R); if(f>0.){ vec3 t=vec3(cos(a),.25+.5*fract(s*3.),sin(a))*(9.+9.*fract(s*7.))+vec3(-sin(a),0.,cos(a))*6.; p+=t*(1.-exp(-f*1.8))/1.8; p.y=max(p.y-2.1*f*f*.5-.4*sin(f*4.+s),.05); } float r1=s+q*(5.+5.*fract(s*5.)), r2=s*2.+q*4.; vec3 X=vec3(cos(r1),sin(r1)*cos(r2),sin(r1)*sin(r2)), Y=normalize(cross(X,vec3(sin(r2),.4,cos(r2)))); float t=iB.z*ss(0.,.15,q)*ss(2.6,1.7,f)*ss(.8,2.5,length(p-uCam)); vN=cross(X,Y); vW=p+(X*position.x+Y*position.y*1.5+vN*position.x*position.x*.5)*t; gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }"))));
}
{
Js.nada((String) (p15.p(this.G_1936, (this.BASE_1934 + this.m_fx.LUZ_507) + ("in vec3 vN,vW; in vec2 vP; flat in float vS; out vec4 o; void main(){ vec2 p=floor(vP*4.+.5)/4.; if(abs(p.x)>.95-abs(p.y)*.85) discard; float k=fract(vS*13.); vec3 c=k<.45?vec3(.33,.52,.17):k<.75?vec3(.62,.47,.16):vec3(.52,.28,.13); c*=abs(p.x)<.13?.72:1.-.18*abs(p.y); vec3 n=normalize(vN); if(!gl_FrontFacing) n=-n; o=vec4(neblina(ilumina(c,vW,n,.75+.25*abs(n.y),1.,1.),vW),1.); }"))));
}
    }

    private void inicio5() {
{
this.CHAPA_1938 = "uniform vec4 uDe[8],uTam; uniform float uKt,uAbre,uTreme2,uDz; // uTam: meia largura, altura, raio da curva, base\nfloat de1(float q){ return q<0.?0.:q<.20?sin(min(q/.20,1.)*1.5708):q<.235?mix(1.,-.55,(q-.20)/.035):-.55*cos((q-.235)*34.)*exp(-(q-.235)*6.); }\nvec2 pano2(vec2 p){ float b=p.y*2.-1., u=1.-p.x*p.x; return vec2(p.x*uTam.x*(1.-.13*uAbre*(1.-b*b)), uTam.w+p.y*uTam.y+uAbre*u*(.46*(1.-p.y)*(1.-p.y)-.30*p.y*p.y)); } // as beiradas cedem entre as pontas presas\nvec3 folha(vec2 p){ vec2 q0=pano2(p); float x=q0.x,y=q0.y, R=uTam.z, th=x/R; vec3 o=vec3(sin(th)*R,y,cos(th)*R-R+mix(.16,.95,uAbre)); o.z-=.35*uAbre*pow(abs(p.y-.45)*1.6,2.)*.5;\n float d=0.; for(int i=0;i<8;i++){ if(uDe[i].w<.01) continue; float q=uKt-uDe[i].z; if(q<0.||q>2.2) continue; vec2 v=vec2(x,y)-uDe[i].xy; float r=length(v), f=de1(q); d+=uDe[i].w*f*(.55/(1.+r*r*9.)+.45*exp(-r*1.5)); if(q>.20) d+=uDe[i].w*.16*sin(r*7.-(q-.2)*34.)*exp(-(q-.2)*3.6)*exp(-r*.45)*ss(0.,1.2,(q-.2)*9.-r+1.2); }\n d+=uTreme2*sin(uT*41.+p.x*5.)*(p.x*p.x+.2)*.10; o.xz-=vec2(sin(th),cos(th))*d; o.y-=d*.10; // preso no peito: o meio desce até o tronco\n float tr=exp(-(x*x*9.+(y-1.06)*(y-1.06)*5.)); o.z=mix(o.z,.11,tr*.93)+uDz; return o; }";
}
{
Js.nada((String) (p16.p(this.G_1936, (this.BASE_1934 + this.CHAPA_1938) + ("out vec3 vN,vW; out vec2 vP,vX; void main(){ vec2 p=vec2(position.x*2.-1.,position.y); vec3 a=folha(p), b=folha(p+vec2(.012,0.))-folha(p-vec2(.012,0.)), c=folha(p+vec2(0.,.014))-folha(p-vec2(0.,.014)); vN=normalize(cross(b,c)+1e-7); vW=a; vP=p; vX=pano2(p); gl_Position=projectionMatrix*viewMatrix*vec4(a,1.); }"))));
}
    }

    private void inicio6() {
{
Js.nada((String) (p17.p(this.G_1936, ((this.BASE_1934 + this.m_fx.LUZ_507) + this.PANO_1937) + ("uniform vec4 uDe[8],uTam; uniform float uKt,uAbre; in vec3 vN,vW; in vec2 vP,vX; out vec4 o; void main(){ vec3 n=normalize(vN); bool fr=dot(n,vW-uCam)<0.; if(!fr) n=-n;\n // o mesmo pano dos braços: azul-royal, com as costuras em anel abertas em volta do peito\n vec2 e=vec2(vP.x,(vP.y-.36)/(vP.y>.36?.64:.36)); float rs=pow(pow(abs(e.x),3.2)+pow(abs(e.y),3.2),1./3.2), an=atan(e.y,e.x); vec2 ca=vec2(cos(an),sin(an)); float do1=gn(vec3(ca*5.,rs*1.1)), do2=gn(vec3(ca*11.,rs*1.7+4.)); vec3 X,Y; eixos(n,X,Y); n=normalize(n+(X*do1+Y*do2)*.34*uAbre*ss(.1,.5,rs)); // pregas que saem do peito\n vec3 sk=mix(vec3(.100,.225,.70),vec3(.060,.135,.50),ss(.35,1.,rs)); sk*=1.+.22*do1+.12*do2;\n // trama: a malha do pano aberta pela tensão\n vec2 g=vX*5.; float te=.38*uAbre, on=0., af=0.; for(int i=0;i<8;i++){ if(uDe[i].w<.01) continue; float q=uKt-uDe[i].z; if(q<0.||q>1.6) continue; float r=length(vX-uDe[i].xy), k=uDe[i].w; float f=q<.20?sin(q/.20*1.5708):exp(-(q-.20)*7.); af+=f*exp(-r*r*1.5/(k*k+.25))*min(k,1.3); if(q>.20){ float w=q-.20; for(int j=0;j<3;j++){ float R=(w-.055*float(j))*6.5; if(R>0.) on+=exp(-abs(r-R)*(15.-3.*float(j)))*exp(-w*3.)*(1.-.25*float(j))*min(k,1.3); } } }\n te=clamp(te+af*.8,0.,1.); float cs=h1(vec3(floor(g*2.),5.)); vec3 c=sk*(.90+.16*cs); c=mix(c,c*1.35+vec3(.0,.03,.10),.4*uAbre); vec2 tr=abs(fract(g)-.5); float li=max(1.-ss(.03,.06,tr.x),1.-ss(.03,.06,tr.y))*uAbre; c=mix(c,c*.66,li*.55);\n float bo=min((1.-abs(vP.x))*uTam.x,min(vP.y,1.-vP.y)*uTam.y), cst=0.; for(int j=0;j<2;j++){ float R0=.44+.41*float(j), lar=.010+.003*float(j); cst=max(cst,1.-ss(lar,lar+.012,abs(rs-R0-.012*do1))); } c=mix(c,vec3(.86,.93,1.)*(1.+.7*te),cst*uAbre); c=mix(c,vec3(.03,.036,.07),ss(.075,.06,bo)*uAbre);\n float face=.74+.26*n.y+.06*abs(n.z); vec3 q=ilumina(c,vW,n,face,1.,.25); q+=c*.35*uDark*face; q=borracha(q,n,vW,te*.8,.35+.5*te); // a luz da tensão vaza pela trama\n float fio=cris(gn(vec3(vX*2.3,uT*.5)),3.); q+=cor(.42+.2*af,1.)*af*(.26+.4*li+.3*fio); q=mix(q,vec3(.25,.95,1.35)*(.7+.6*af),clamp(af*.55,0.,.7)); q=mix(q,vec3(1.35,1.5,1.6),clamp(on*.9,0.,.9)); o=vec4(neblina(q,vW,.25),1.);\n#ifdef VE\n float al=clamp(.20+.30*li+.45*cst+.40*ss(.075,.06,bo)+.22*af+.5*on,0.,.8); o*=al; // nos olhos dele o pano é fino: dá pra mirar através\n#endif\n }"))));
}
    }

    private void inicio7() {
{
Js.nada((String) (p18.p(this.G_1936, this.BASE_1934 + ("in vec4 iA; in vec2 iB; out vec3 vN,vO,vW; flat out float vS; void main(){ vS=iB.y; vO=position; vec3 p=position*vec3(1.+.45*(1.-iB.x),1.+.45*(1.-iB.x),iB.x); float g=gn(position*2.+vec3(0.,uT*5.,iB.y*9.));\n#if CAPA==1\n p*=2.3;\n#endif\n vW=iA.xyz+p*iA.w*(1.+.14*g); vN=normalize(position); gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); if(iA.w<.001) " + this.FORA_1935 + " }"))));
}
{
Js.nada((String) (p19.p(this.G_1936, this.BASE_1934 + ("in vec3 vN,vO,vW; flat in float vS; out vec4 o; void main(){ float q=abs(dot(normalize(vN),normalize(vW-uCam)));\n#if CAPA==1\n float a=pow(q,2.8)*.34; o=vec4(cor(.38,4.)*a,a*.35);\n#else\n float n=gn(vO*2.2+vec3(uT*2.,-uT*3.,vS)), n2=gn(vO*5.+n); float h=.34+.50*q+.4*cris(n,2.4)+.2*cris(n2,2.); o=vec4(cor(h,4.),1.)*ss(0.,.15,q);\n#endif\n }"))));
}
{
Js.nada((String) (p20.p(this.G_1936, this.BASE_1934 + ("uniform vec3 uCe,uNo; uniform float uRa,uCh; out vec3 vN,vW,vO; void main(){ vec3 X,Z; eixos(uNo,X,Z); float g=gn(position*1.8+vec3(0.,uT*.7,0.)); vec3 k=position*vec3(1.,uCh,1.)*uRa*(1.+.05*g); vec3 nn=normalize(position/vec3(1.,uCh,1.)); vO=position; vW=uCe+X*k.x+uNo*k.y+Z*k.z; vN=X*nn.x+uNo*nn.y+Z*nn.z; gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }"))));
}
{
Js.nada((String) (p21.p(this.G_1936, this.BASE_1934 + ("uniform float uForca; in vec3 vN,vW,vO; out vec4 o; void main(){ float q=abs(dot(normalize(vN),normalize(vW-uCam))), a=atan(vO.z,vO.x); float n=gn(vec3(cos(a-uT*2.)*2.5,sin(a-uT*2.)*2.5,vO.y*3.)), n2=gn(vec3(cos(a-uT*3.)*7.,sin(a-uT*3.)*7.,vO.y*5.)); float b=1.-q+.10*n+.05*n2; vec3 c=cor(.16+.62*ss(.66,1.02,b),3.)*ss(.55,.88,b)*uForca; o=vec4(c,1.); }"))));
}
{
Js.nada((String) (p22.p(this.G_1936, this.BASE_1934 + ("uniform vec3 uCe,uNo; uniform float uRa; out vec2 vP; out vec3 vW; void main(){ vec3 X,Z; eixos(uNo,X,Z); vP=position.xy; float r=length(vP); vW=uCe+(X*vP.x+Z*vP.y)*uRa-uNo*uRa*.16*pow(1.-r,2.); gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }"))));
}
{
Js.nada((String) (p23.p(this.G_1936, this.BASE_1934 + ("uniform float uForca,uPu,uMio; in vec2 vP; in vec3 vW; out vec4 o; void main(){ float r=length(vP); o=vec4(0.); if(r>1.||r<uMio*.8) return; float a=atan(vP.y,vP.x)+1.9*log(r+.02)+uT*(1.6+1.2*uPu)/(r+.25)*.0+uT*3.1; vec2 c=vec2(cos(a),sin(a)); float l=log(r+.02); float n=gn(vec3(c*1.6,l*4.+uT*2.2)), n2=gn(vec3(c*3.4,l*9.+uT*3.4)+n*.5), n3=gn(vec3(c*6.5,l*18.+uT*4.6)); float ri=cris(n,2.5)*.65+cris(n2,2.3)*.6+cris(n3,2.1)*.35; float d=ss(1.,.35,r+.22*n)*ss(uMio*.85,uMio*1.15,r), be=exp(-abs(r-uMio*1.08)*16.); float h=.18+.44*ri*(1.2-r)+.55*be; float al=clamp((d*(.10+.62*ri)+be*.9)*uForca,0.,1.)*ss(1.,4.,length(vW-uCam)); vec3 k=mix(cor(h,3.),cor(h+.05,1.),ss(.35,.8,r+.25*n2)); o=vec4(k*al,al*.80); }"))));
}
    }

    private void inicio8() {
{
Js.nada((String) (p24.p(this.G_1936, this.BASE_1934 + ("uniform vec3 uCe; uniform float uRa,uAlt2,uK,uDur,uSem,uGiro; out vec3 vN,vW; out vec2 vU; void main(){ float u=position.x*6.28318,v=position.y, c=1.-exp(-uK*7.); vec2 d=vec2(cos(u),sin(u)); float y=v*uAlt2*c, g=gn(vec3(d*1.4,v*3.-uK*3.+uSem)), g2=gn(vec3(d*3.5,v*7.-uK*6.+uSem)); float R=uRa*(.42+1.1*exp(-v*9.)+.9*pow(v,2.2)+.25*g+.10*g2)*(.3+.7*ss(0.,.12,uK))*(1.-.55*ss(.35,1.,uK/uDur)); vec3 p=uCe+vec3(d.x*R,y,d.y*R); vU=vec2(u,v); vN=vec3(d.x,0.,d.y); vW=p; gl_Position=projectionMatrix*viewMatrix*vec4(p,1.); }"))));
}
{
Js.nada((String) (p25.p(this.G_1936, this.BASE_1934 + ("uniform float uK,uDur,uSem,uTom,uForca,uGiro; in vec3 vN,vW; in vec2 vU; out vec4 o; void main(){ float k=uK/uDur,v=vU.y,a=vU.x+v*2.2*uGiro+uK*2.*uGiro; vec2 c=vec2(cos(a),sin(a)); float q=abs(dot(normalize(vN),normalize(vec3(vW.x-uCam.x,0.,vW.z-uCam.z)))); float n=gn(vec3(c*1.7,v*2.2-uK*5.+uSem)), n2=gn(vec3(c*4.2,v*3.5-uK*9.+uSem)+n*.4), n3=gn(vec3(c*9.,v*5.-uK*13.)); float ri=cris(n,2.5)*.7+cris(n2,2.3)*.6+cris(n3,2.1)*.3; float viv=ss(0.,.16,v-k*1.25+.2+n*.20+n2*.12)*ss(1.,.72,v+n*.18); float h=.24+.5*ri+.30*q*exp(-uK*3.)-.2*k; float al=viv*(.10+.62*ri+.35*q*exp(-uK*4.))*uForca; al=clamp(al,0.,1.)*ss(0.,.3,q+.1)*ss(1.,5.,length(vW-uCam)); o=vec4(cor(h,uTom)*al,al*.72); }"))));
}
{
Js.nada((String) (p26.p(this.G_1936, this.BASE_1934 + ("in vec4 iA,iB,iC; in vec2 iD; uniform float uK; out vec3 vN,vW; flat out vec3 vI; void main(){ float q=uK-iA.w,k=q/iB.w,s=iC.z*70.; vN=vW=vec3(0.); vI=vec3(k,s,iD.x); if(k<=0.||k>=1.){ " + this.FORA_1935 + " return; } float f=iD.y; vec3 p=iA.xyz+iB.xyz*(1.-exp(-q*f))/f; p.y-=iC.y*q*q*.5; p+=vec3(gn(vec3(q*2.2,s,1.)),.0,gn(vec3(q*2.2,s,9.)))*.55*min(q*2.,1.); vec3 v=iB.xyz*exp(-q*f)-vec3(0.,iC.y*q,0.); float sp=length(v); vec3 d=v/max(sp,1e-3),X,Z; eixos(d,X,Z); float t=iC.x*ss(0.,.05,k)*(1.-k*k), e=1.+sp*iC.w*.16/max(iC.x*8.,.25);\n#if CAPA==1\n t*=2.9; e=e*.45+.4;\n#endif\n t*=ss(.4,2.5,length(p-uCam)); vN=normalize(X*position.x+d*position.y*.3+Z*position.z); vW=p+(X*position.x+Z*position.z)*t+d*position.y*t*e; gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }"))));
}
{
Js.nada((String) (p27.p(this.G_1936, this.BASE_1934 + ("in vec3 vN,vW; flat in vec3 vI; out vec4 o; void main(){\n#if CAPA==1\n float q=abs(dot(normalize(vN),normalize(vW-uCam))), a=pow(q,2.5)*.20*(1.-vI.x); o=vec4(cor(.36,vI.z)*a,a*.3);\n#else\n o=vec4(cor(1.02-.62*vI.x,vI.z),1.);\n#endif\n }"))));
}
    }

    private void inicio9() {
{
Js.nada((String) (p28.p(this.G_1936, this.BASE_1934 + ("in vec4 iA,iB; uniform float uK; out vec3 vN,vW; flat out vec3 vI; void main(){ float q=uK-iA.w,k=q/iB.y; vN=normalize(position); vW=vec3(0.); vI=vec3(k,iB.z,iB.w); if(k<=0.||k>=1.){ " + this.FORA_1935 + " return; } float r=iB.x*(.35+.65*(1.-exp(-q*26.))); r=min(r,distance(iA.xyz,uCam)*.8); vW=iA.xyz+position*r; gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }"))));
}
{
Js.nada((String) (p29.p(this.G_1936, this.BASE_1934 + ("in vec3 vN,vW; flat in vec3 vI; out vec4 o; void main(){ float q=abs(dot(normalize(vN),normalize(vW-uCam))), g=pow(1.-vI.x,2.)*vI.y, a=pow(q,3.2)*g; o=vec4(cor(.40,vI.z)*a*.9+cor(1.,vI.z)*pow(q,15.)*g,clamp(a*.7,0.,1.)); }"))));
}
{
Js.nada((String) (p30.p(this.G_1936, "in vec3 aN; in vec4 aQ; out vec3 vN,vW; out vec4 vQ; void main(){ vN=aN; vW=position; vQ=aQ; gl_Position=projectionMatrix*viewMatrix*vec4(position,1.); }")));
}
{
Js.nada((String) (p31.p(this.G_1936, this.BASE_1934 + ("uniform float uTipo; in vec3 vN,vW; in vec4 vQ; out vec4 o; void main(){ float q=abs(dot(normalize(vN),normalize(vW-uCam))), u=vQ.x; vec2 c=vec2(cos(vQ.y),sin(vQ.y)); float pe=ss(.3,1.8,length(vW-uCam));\n if(uTipo<.5){ float n=gn(vec3(u*16.+uT*22.,c*1.6+vQ.w*7.)); float h=.34+.60*pow(q,1.6)*(1.-.45*u)+.25*cris(n,2.5)-.30*u, a=ss(0.,.45,q)*ss(1.,.55,u+n*.25)*vQ.z*pe; o=vec4(cor(h,vQ.w)*a,a*.85); return; }\n // feixe do juízo: corpo azul que deixa ver os veios de raio descendo por dentro, em três tamanhos; borda viva, nunca um tubo branco\n if(uTipo>1.5){ float y=vW.y; float w=gn(vec3(y*.09+uT*5.,c*1.3)); float n=gn(vec3(y*.17+uT*13.,c*2.1+w*.9)), n2=gn(vec3(y*.42+uT*21.,c*4.4+n*1.2)), n3=gn(vec3(y*1.1+uT*34.,c*8.5+n2)); float fi=cris(n,5.)*.80+cris(n2,5.5)*.62+cris(n3,5.)*.25; float h=.10+.10*q*q+.60*fi+.12*w, a=(.62+.10*q+.4*clamp(fi,0.,1.))*ss(0.,.34,q+.16*n2)*ss(1.,.7,u)*vQ.z*pe; a=clamp(a,0.,1.); o=vec4(cor(h,3.)*a,a*.82); return; }\n // cometa: bainha transparente riscada, miolo claro na ponta\n float n=gn(vec3(u*5.+uT*13.,c*1.9)), n2=gn(vec3(u*11.+uT*25.,c*4.2)+n); float fi=cris(n,2.5)*.7+cris(n2,2.3)*.5; float corte=u*1.35+n*.45+n2*.2; float viv=ss(1.05,.72,corte); float h=.86*exp(-u*4.2)+.20+.45*fi*(1.-u)-.05*u, a=viv*(.20+.55*fi+.85*exp(-u*7.)+.30*pow(1.-q,2.))*vQ.z*pe; a=clamp(a,0.,1.)*ss(0.,.12,q); o=vec4(cor(h,vQ.w)*a,a*.62); }"))));
}
    }

    private void inicio10() {
{
Js.nada((String) (p32.p(this.G_1936, (((String) (Js.texto((String) (Js.texto(this.BASE_1934, "slice", new Object[]{(Object) (Js.n(Js.texto(this.BASE_1934, "indexOf", new Object[]{"// plasma: cobalto"})))})), "replace", new Object[]{"float fim(", "float fimC("}))) + this.m_fx.RUIDO_508) + ("uniform vec4 uCe,uFla;\nfloat fbq(vec3 p){ return .5+gn(p)*.46+gn(p*2.1+3.)*.27+gn(p*4.4+7.)*.15+gn(p*9.1+1.)*.07; }\nfloat gomo(vec3 p){ float n=gn(p), m=gn(p*2.3+5.), k=gn(p*5.+2.); return .5+.5*(1.-abs(n)*2.3)*.62+.5*(1.-abs(m)*2.1)*.27+k*.10; }"))));
}
{
Js.nada((String) (p33.p(this.G_1936, "s=azul(d); if(d.y>.012) s=mix(s,vec3(1.),bloco(plano(d,104.))*some(d,104.)); s=mix(s,vec3(1.,.97,.82),solQ(d));\nif(uFla.x>.003){ float y=max(d.y,0.); vec3 f=mix(vec3(.085,.060,.20),vec3(.006,.005,.026),ss(0.,.46,y)); f+=vec3(.16,.10,.44)*exp(-y*11.)*.5; f+=(estrelas(d)+.6*estrelas(d.zxy))*vec3(.8,.85,1.1)*ss(.05,.3,d.y);\n if(d.y>.012){ float al=(112.-uCam.y)/d.y; vec2 w=uCam.xz+d.xz*al,v=w-uCe.xy; float L=length(v), lon=ss(1000.,240.,al); float a=uFla.y*70./(L+36.)+uT*.03; vec2 g=mat2(cos(a),-sin(a),sin(a),cos(a))*v; vec2 e=v/max(L,1.); float esp=atan(g.y,g.x);\n  vec3 p=vec3(g*.0125,uT*.02); float n=gomo(p), nl=gomo(p+vec3(-normalize(g+.01)*.28,.05)), n2=fbq(p*.8+11.), es=gn(vec3(cos(esp*2.+log(L+9.)*3.5)*1.3,sin(esp*2.+log(L+9.)*3.5)*1.3,L*.011)); float tom=clamp(.42+(n-nl)*1.7+(n-.55)*.6+.25*es*uFla.y,0.,1.); tom=mix(floor(tom*4.+.5)/4.,tom,.45);\n  float furo=uCe.z>.5?ss(uCe.z*.72,uCe.z*1.3,L+(n-.5)*uCe.z*.8):1.; float cob=ss(.20,.46,n*.55+n2*.50+.16*es*uFla.y)*furo*lon; float ce=exp(-L*L/(uCe.z*uCe.z*6.+1500.));\n  vec3 cn=mix(vec3(.014,.011,.040),vec3(.17,.145,.34),tom)*(.75+.5*n2); cn+=vec3(.34,.20,.98)*ce*uCe.w*(.10+.8*tom*tom)+vec3(.9,.95,1.3)*ce*uFla.z*(.2+.8*tom); f=mix(f,cn,cob*.96);\n  if(uCe.z>.5){ float be=(L+(n-.5)*uCe.z*.8)/uCe.z-1.; f+=cor(.55,3.)*exp(-abs(be)*6.5)*uCe.w*.5*lon+cor(.7,1.)*exp(-abs(be+.03)*26.)*uCe.w*.35*lon; } }\n f=mix(f,uFogE*mix(1.,.6,uNoite),ss(.10,.0,d.y)*.85); s=mix(s,f*mix(1.,.62,uNoite),ss(0.,1.,uFla.x)); } s+=brilho(d)*.6;")));
}
    }

    private void inicio11() {
{
Js.nada((String) (p34.p(this.G_1936, this.m_fx.RUIDO_508 + ("uniform vec4 uNv,uNk; void ponto(vec3 p, float t, out float D, out vec3 C){ D=0.; C=vec3(0.); float q=uNk.x,k=q/uNk.y; if(k<=0.||k>=1.) return; vec3 v=(p-uNv.xyz)/uNv.w; if(v.y<-.25) return; float r=length(v.xz), ab=1.-exp(-q*3.2); \n // anel baixo que corre + cogumelo torto no meio\n float ra=.20+.66*ab, sob=uNk.w*(1.-exp(-q*1.1)); float an=length(vec2(r-ra,(v.y-.07)*1.25))/(.13+.13*ab), co=length(vec3(v.x,(v.y-sob*.62)*.80,v.z))/(.20+.24*ab), ta=max(r/(.10+.10*ab),(v.y-sob*.7)/.2); float b=min(min(an,co),max(ta,.55)); if(b>1.9) return;\n vec3 g=p*(3.1/uNv.w)*2.; float n=gn(g*1.0-vec3(0.,q*.9,0.))*.62+gn(g*2.2-vec3(0.,q*1.6,0.))*.36+gn(g*4.9-vec3(0.,q*2.1,0.))*.20; float d=1.05-b+n*1.15-k*k*1.7; if(d<=0.) return; D=ss(0.,.30,d)*(25./uNv.w)*ss(1.,.6,k)*ss(.6,3.,t);\n float nl=gn((g+vec3(-.5,.9,-.4))*1.0-vec3(0.,q*.9,0.)); float s=clamp(.50+(n-nl*.62)*.75+v.y*.55,0.,1.); s=mix(floor(s*3.+.5)/3.,s,.4); C=mix(mix(vec3(.13,.095,.10),vec3(.050,.046,.040),uOuro),mix(vec3(.62,.50,.44),vec3(.33,.315,.28),uOuro),s)*mix(1.,.62,uDark);\n float den=uNk.z*(1.+.9*uNoite)*exp(-length(v*vec3(1.,.9,1.))*1.9); float vei=pow(max(1.-abs(gn(g*1.3+vec3(0.,-uT*.8,3.)))*3.,0.),3.); C+=mix(vec3(.34,.13,1.15),vec3(1.10,.72,.07),uOuro)*den*(.5+1.5*ss(.7,.0,d))+mix(vec3(.9,.7,1.9),vec3(1.8,1.2,.4),uOuro)*den*vei*.9; }"))));
}
{
this.MAT__1939 = "vec3 terra(vec3 b,vec3 n,vec3 w){ vec3 c=b*mix(vec3(1.),uAmb*1.05,uDark)*mix(1.,.45,uNoite*(1.-uDark)); vec3 L=uBola-w; c+=(b*.9+.10)*uCorL*uLuz*(.25+.75*max(dot(n,normalize(L)),0.))/(1.+2.6*dot(L,L)/(uAlc*uAlc)); return c; }";
}
{
Js.nada((String) (p35.p(this.G_1936, this.BASE_1934 + ("in vec4 iA,iB,iC; uniform float uK; out vec3 vN,vW,vO; out vec2 vI; void main(){ float q=uK-iA.w,k=q/iB.w; vI=vec2(k,iC.y*17.); vN=vW=vO=vec3(0.); if(k<=0.||k>=1.){ " + this.FORA_1935 + " return; } vec3 n=position; float s=iC.y*17., g=gn(n*1.35+s-vec3(0.,k*.9,0.))*.42+gn(n*2.9+s*1.7)*.16; vec3 e=vec3(.16,0.,0.), gr=vec3(gn((n+e.xyy)*1.35+s),gn((n+e.yxy)*1.35+s),gn((n+e.yyx)*1.35+s))-gn(n*1.35+s); float R=iC.x*(.3+.7*(1.-exp(-k*5.)))*(1.+.5*k)*ss(1.,.4,k)*ss(1.6,4.5,length(iA.xyz-uCam)); vec3 p=iA.xyz+iB.xyz*(1.-exp(-q*3.))/3.+vec3(0.,.45*q,0.)+n*(1.+g)*R*vec3(1.+.3*sin(s),.75,1.+.3*cos(s*1.3)); p.y=max(p.y,iA.y); vN=normalize(n-gr*2.6); vO=n; vW=p; gl_Position=projectionMatrix*viewMatrix*vec4(p,1.); }"))));
}
    }

    private void inicio12() {
{
Js.nada((String) (p36.p(this.G_1936, ((this.BASE_1934 + this.m_fx.LUZ_507) + this.MAT__1939) + ("in vec3 vN,vW,vO; in vec2 vI; out vec4 o; void main(){ float z=gn(vO*2.1+vI.y*2.)*.8+gn(vO*4.8+vI.y)*.4; if(z+1.75-1.75*pow(clamp(vI.x,0.,1.),2.2)<.1) discard; vec3 n=normalize(vN); float l=ss(-.5,.7,dot(n,normalize(vec3(-.4,.85,-.3)))+z*.24); l=mix(floor(l*3.+.5)/3.,l,.35); o=vec4(neblina(terra(mix(TOM_A,TOM_B,l),n,vW),vW,.25),1.); }"))));
}
{
Js.nada((String) (p37.p(this.G_1936, this.BASE_1934 + ("in vec4 iA,iB,iC; uniform float uK; out vec3 vN,vW; out float vI; void main(){ float q=uK-iA.w,k=q/iB.w; vI=iC.y; vN=vW=vec3(0.); if(k<=0.||k>=1.){ " + this.FORA_1935 + " return; } float a=iC.y*40.+q*(4.+9.*iC.z), b=iC.z*77.+q*(3.+6.*iC.w); vec3 X=vec3(cos(a),sin(a)*cos(b),sin(a)*sin(b)), Y=normalize(cross(X,vec3(sin(b),.3,cos(b)))), Z=cross(X,Y); vec3 d=vec3(.7+.9*iC.w,.35+.3*iC.y,.5+.4*iC.z)*iC.x*ss(1.,.7,k); vec3 p=iA.xyz+iB.xyz*(1.-exp(-q*.8))/.8; p.y-=11.*q*q; p.y=max(p.y,iA.y+.04); p+=X*position.x*d.x+Y*position.y*d.y+Z*position.z*d.z; vN=X*normal.x+Y*normal.y+Z*normal.z; vW=p; gl_Position=projectionMatrix*viewMatrix*vec4(p,1.); }"))));
}
{
Js.nada((String) (p38.p(this.G_1936, ((this.BASE_1934 + this.m_fx.LUZ_507) + this.MAT__1939) + ("in vec3 vN,vW; in float vI; out vec4 o; void main(){ vec3 n=normalize(vN); o=vec4(neblina(terra(mix(TOM_C,vec3(.40,.38,.37),step(.6,vI))*(.72+.28*n.y),n,vW),vW,.25),1.); }"))));
}
    }
}
