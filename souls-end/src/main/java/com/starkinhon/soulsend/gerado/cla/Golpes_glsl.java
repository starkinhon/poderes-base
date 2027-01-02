// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.cla;

import com.starkinhon.poderes.teatro.*;

@SuppressWarnings({"unused", "RedundantCast", "unchecked"})
public final class Golpes_glsl {
    Fx m_fx;
    private static final Ps p1 = new Ps("arcoV");
    private static final Ps p2 = new Ps("arcoF");
    private static final Ps p3 = new Ps("muroV");
    private static final Ps p4 = new Ps("muroF");
    private static final Ps p5 = new Ps("cupV");
    private static final Ps p6 = new Ps("cupF");
    private static final Ps p7 = new Ps("faisV");
    private static final Ps p8 = new Ps("faisF");
    private static final Ps p9 = new Ps("clarV");
    private static final Ps p10 = new Ps("clarF");
    private static final Ps p11 = new Ps("cordV");
    private static final Ps p12 = new Ps("cordF");
    private static final Ps p13 = new Ps("discoV");
    private static final Ps p14 = new Ps("discoF");
    private static final Ps p15 = new Ps("sinV");
    private static final Ps p16 = new Ps("sinF");
    private static final Ps p17 = new Ps("cordaV");
    private static final Ps p18 = new Ps("cordaF");
    private static final Ps p19 = new Ps("estV");
    private static final Ps p20 = new Ps("estF");
    private static final Ps p21 = new Ps("aroV");
    private static final Ps p22 = new Ps("aroF");
    private static final Ps p23 = new Ps("escV");
    private static final Ps p24 = new Ps("escF");
    private static final Ps p25 = new Ps("armaV");
    private static final Ps p26 = new Ps("armaF");
    private static final Ps p27 = new Ps("nucV");
    private static final Ps p28 = new Ps("nucF");
    private static final Ps p29 = new Ps("capaV");
    private static final Ps p30 = new Ps("capaF");
    private static final Ps p31 = new Ps("ceuD");
    private static final Ps p32 = new Ps("ceu");
    private static final Ps p33 = new Ps("vol");
    private static final Ps p34 = new Ps("poV");
    private static final Ps p35 = new Ps("poF");
    private static final Ps p36 = new Ps("laV");
    private static final Ps p37 = new Ps("laF");
    private static final Forma F0 = Forma.de("BASE", "FORA");
    String BASE_951;
    String FORA_952;
    Jo G_953;
    String VB_954;
    String MAT__955;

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
        inicio13();
        inicio14();
        inicio15();
    }


    private void inicio0() {
{
this.BASE_951 = (this.m_fx.COMUM_509 + this.m_fx.RUIDO_511) + ("\n// plasma: cobalto\n// ouro cósmico (Soberano da Tormenta): âmbar fundo, ouro, amarelo incandescente, branco estourado. uOuro 0..1 troca TODAS as rampas de uma vez\nvec3 au(float h){ vec3 k=mix(vec3(.045,.018,.001),vec3(.46,.235,.008),ss(0.,.24,h)); k=mix(k,vec3(1.32,.90,.045),ss(.20,.48,h)); k=mix(k,vec3(1.85,1.66,.38),ss(.44,.70,h)); return mix(k,vec3(2.45,2.42,1.85),ss(.68,1.,h)); }\n// plasma azul: cobalto fundo, safira, ciano, branco acima de 1\nvec3 pl(float h){ vec3 k=mix(vec3(.003,.010,.050),vec3(.018,.075,.52),ss(0.,.20,h)); k=mix(k,vec3(.035,.36,1.18),ss(.18,.42,h)); k=mix(k,vec3(.34,1.14,1.62),ss(.40,.68,h)); return mix(mix(k,vec3(2.05,2.30,2.50),ss(.66,1.,h)),au(h),uOuro); }\n// cobalto de alta voltagem\nvec3 ig(float h){ vec3 k=mix(vec3(.003,.010,.08),vec3(.012,.085,.66),ss(0.,.28,h)); k=mix(k,vec3(.05,.44,1.50),ss(.26,.56,h)); return mix(mix(k,vec3(1.55,2.15,2.5),ss(.60,1.,h)),au(h*.90),uOuro); }\n// azul-gelo: o destaque claro (arma)\nvec3 ou(float h){ vec3 k=mix(vec3(.004,.030,.07),vec3(.05,.42,.86),ss(0.,.34,h)); k=mix(k,vec3(.42,1.22,1.70),ss(.30,.64,h)); return mix(mix(k,vec3(1.9,2.3,2.5),ss(.62,1.,h)),au(h*1.05+.04),uOuro); }\nvec3 sa(float h){ vec3 k=mix(vec3(.004,.020,.12),vec3(.018,.13,.80),ss(0.,.30,h)); k=mix(k,vec3(.10,.68,1.60),ss(.26,.58,h)); return mix(mix(k,vec3(1.75,2.3,2.5),ss(.62,1.,h)),au(h*.96),uOuro); }\nvec3 cor(float h, float c){ return c<.5?pl(h):c<1.5?ig(h):c<2.5?ou(h):sa(h); }\nvec3 h33(vec3 p){ return vec3(h1(p),h1(p+17.3),h1(p+41.9)); }\nvoid eixos(vec3 n, out vec3 x, out vec3 z){ x=normalize(cross(abs(n.y)>.93?vec3(0.,0.,1.):vec3(0.,1.,0.),n)); z=cross(x,n); }\nfloat meio(vec3 n, vec3 w, vec3 e){ vec3 rd=normalize(w-uCam), q=rd-e*dot(rd,e), m=normalize(n-e*dot(n,e)+1e-5); return abs(dot(m,q/max(length(q),1e-4))); }\nfloat fim(vec3 w, vec3 e){ return 1.-ss(.90,.999,abs(dot(normalize(w-uCam),normalize(e)))); }\nfloat cris(float n, float l){ return pow(max(1.-abs(n)*l,0.),2.4); } // crista fina do ruído: é o fio de plasma\n");
this.FORA_952 = "gl_Position=vec4(2.,2.,2.,1.);";
}
{
this.G_953 = new Jo(F0, this.BASE_951, this.FORA_952);
}
    }

    private void inicio1() {
{
Js.nada((String) (p1.p(this.G_953, this.BASE_951 + ("in vec4 iA,iB,iC,iD,iE; uniform float uK; out vec3 vN,vW,vE; out vec2 vU; flat out vec4 vI; float K,S,LL;\nvec3 to(float u, float fr, float tr, float s){ float e=uK*tr+s, i=floor(e), m=ss(.35,1.,e-i); vec3 a=vec3(u*fr+s*3.1,s*7.7,i*5.3), b=a+vec3(0.,0.,5.3); return mix(vec3(gn(a),gn(a+21.),gn(a+43.)),vec3(gn(b),gn(b+21.),gn(b+43.)),m); }\nvec3 pai(float u){ float L=distance(iA.xyz,iB.xyz), pr=pow(max(sin(3.14159*u),0.),.7), am=iD.w; vec3 t=to(u,2.1,4.,S)*.20+to(u,6.3,9.,S+3.)*.085+to(u,17.,15.,S+7.)*.026; return mix(iA.xyz,iB.xyz,u)+iE.xyz*iC.y*4.*u*(1.-u)*(.30+1.05*K)+t*L*pr*am; }\nvec3 cam(float u){ if(iD.x<0.) return pai(u); vec3 o=pai(iD.x), d=normalize(pai(min(iD.x+.03,1.))-pai(max(iD.x-.03,0.))), x,z; eixos(d,x,z); float a=iD.z; vec3 r=normalize(d*.75+(x*cos(a)+z*sin(a))*1.05); vec3 t=to(u,2.7,7.,S+iD.z)*.24+to(u,9.,13.,S+iD.z+5.)*.08; return o+r*iD.y*u+t*iD.y*ss(0.,.3,u); }\nvoid main(){ float q=uK-iA.w; K=q/iB.w; S=iC.z*37.; float u=position.x,a=position.y; vI=vec4(K,S,iC.w,q); vU=vec2(0.); vN=vW=vE=vec3(0.); if(K<=0.||K>=1.){ " + this.FORA_952 + " return; }\n vec3 p=cam(u), t=normalize(cam(u+.012)-cam(u-.012)+1e-6), X,Z; eixos(t,X,Z); float L=iD.x<0.?distance(iA.xyz,iB.xyz):iD.y; vU=vec2(u*L,a);\n float r=iC.x*(.62+.75*gn(vec3(u*L*1.1/max(iC.x*9.,.2),S,uK*6.))+.25*gn(vec3(u*L*3./max(iC.x*9.,.2),S,uK*11.))); r=max(r,iC.x*.16);\n if(iD.x>=0.) r*=(1.-u*.92)*ss(0.,.05,u)*.9+.0; else r*=(.55+.45*ss(0.,.10,u))*(.55+.45*ss(1.,.9,u));\n r*=ss(0.,.04,iE.w<=0.?1.:q/iE.w*1.08-u); // a cabeça viajando\n float ga=ss(.52,1.,K); if(ga>0.) r*=clamp(1.28-ga*2.3*(.5+.5*sin(u*L*1.9/max(iC.x*9.,.3)+S)*cos(u*L*.83/max(iC.x*9.,.3)+S*2.)),0.,1.)*(1.-.55*ga); // arrebenta em gotas compridas\n r*=1.+.5*exp(-q*16.);\n#if CAPA==1\n r=r*4.2+iC.x*.35*step(.0001,r);\n#endif\n r*=ss(.25,1.8,length(p-uCam)); vE=t; vN=X*cos(a)+Z*sin(a); vW=p+vN*r; gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }"))));
}
    }

    private void inicio2() {
{
Js.nada((String) (p2.p(this.G_953, this.BASE_951 + ("in vec3 vN,vW,vE; in vec2 vU; flat in vec4 vI; out vec4 o; void main(){ vec3 e=normalize(vE); float q=meio(vN,vW,e), k=vI.x, f=(.62+.75*exp(-vI.w*9.))*(1.-.35*k);\n#if CAPA==1\n float h=pow(q,3.0)*.36*f*fim(vW,e); o=vec4(cor(.37,vI.z)*h,h*.34); return;\n#else\n vec2 c=vec2(cos(vU.y),sin(vU.y)); float n=gn(vec3(vU.x*1.6-uT*9.,c*1.5+vI.y)), n2=gn(vec3(vU.x*4.2-uT*17.,c*3.1)+n); float fi=cris(n,2.6)*.55+cris(n2,2.4)*.35;\n float h=.30+.62*pow(q,1.7)+.30*fi-.20*k+.14*(f-.6), a=ss(.0,.42,q)*(.86+.3*fi); h=mix(h,.42,ss(.35,0.,q)); a=clamp(a,0.,1.); o=vec4(cor(h,vI.z)*a*min(f*1.25,1.35),a*.92);\n#endif\n }"))));
}
{
Js.nada((String) (p3.p(this.G_953, this.BASE_951 + ("uniform vec3 uCe; uniform float uRa,uK,uDur,uAltu,uSem,uLe; out vec3 vN,vW; out vec3 vU; void main(){ float u=position.x*6.28318, v=position.y, k=uK/uDur; vec2 d=vec2(cos(u),sin(u)); float n=gn(vec3(d*2.1,uSem+uK*1.2)), n2=gn(vec3(d*7.,uSem-uK*3.));\n float H=uAltu*(.62+.55*n+.30*n2)*(1.-ss(.45,1.,k)*.8)*(.35+.65*ss(0.,.14,k)), at=uLe*(1.-v)*(1.-v); float R=uRa*(1.+.030*n+.012*n2)-at+H*.62*v*v; float y=H*pow(v,.72)+.05; vec3 p=uCe+vec3(d.x*R,y,d.y*R); p.y=max(p.y,uCe.y+.04); vU=vec3(u,v,R); vW=p; vN=normalize(vec3(d.x,-.5*v+.25,d.y)); gl_Position=projectionMatrix*viewMatrix*vec4(p,1.); }"))));
}
{
Js.nada((String) (p4.p(this.G_953, this.BASE_951 + ("uniform float uK,uDur,uSem,uTom,uForca; in vec3 vN,vW,vU; out vec4 o; void main(){ float k=uK/uDur, v=vU.y; vec2 d=vec2(cos(vU.x),sin(vU.x))*vU.z; \n float n=gn(vec3(d*.55,v*1.6-uT*3.2+uSem)), n2=gn(vec3(d*1.5,v*2.6-uT*6.)+n*.7), n3=gn(vec3(d*3.6,v*3.-uT*9.)+n2*.5); float fi=cris(n,2.7)*.65+cris(n2,2.3)*.55+cris(n3,2.2)*.28;\n float rasga=v*1.15+n*.55+n2*.30+k*k*.95; float viv=ss(1.,.74,rasga); float fr=abs(dot(normalize(vN),normalize(vW-uCam)));\n float pe=exp(-v*3.4); float h=.16+.66*pe*(1.-.7*k)+.42*fi*(1.-.4*k)-.12*v; h+=.28*exp(-abs(rasga-.86)*9.)*(1.-k); float a=viv*(.16+.62*pe+.62*fi)*mix(1.25,.75,fr)*uForca*ss(1.,.72,k)*ss(.5,2.6,length(vW-uCam))*ss(0.,.05,v+.02); a=clamp(a,0.,1.); h-=.10*uOuro; o=vec4(cor(h,uTom)*a,a*.72); }"))));
}
{
Js.nada((String) (p5.p(this.G_953, this.BASE_951 + ("uniform vec3 uCe; uniform float uRa,uK,uDur,uSem,uAch; out vec3 vN,vW,vD; void main(){ vec3 d=position; float n=gn(d*2.2+uSem+vec3(0.,-uK*.8,0.)), k=uK/uDur; vec3 p=uCe+d*vec3(1.,uAch,1.)*uRa*(1.+.07*n); vD=d; vN=normalize(d/vec3(1.,uAch,1.)); vW=p; gl_Position=projectionMatrix*viewMatrix*vec4(p,1.); }"))));
}
    }

    private void inicio3() {
{
Js.nada((String) (p6.p(this.G_953, this.BASE_951 + ("uniform float uK,uDur,uSem,uTom,uForca,uRa; in vec3 vN,vW,vD; out vec4 o; void main(){ float k=uK/uDur; vec3 d=normalize(vD); float fr=1.-abs(dot(normalize(vN),normalize(vW-uCam)));\n vec3 w=vec3(gn(d*1.7+uSem),gn(d*1.7+uSem+9.),gn(d*1.7+uSem+5.))*.55; float n=gn(d*3.1+w+vec3(0.,-uT*.9,uSem)), n2=gn(d*6.5+w*2.+vec3(0.,-uT*2.,uSem)), n3=gn(d*13.+w*3.-vec3(0.,uT*3.,0.)); float fi=cris(n,3.6)*.85+cris(n2,3.)*.50+cris(n3,2.6)*.22;\n float corte=d.y*.95+n*.42+n2*.22-1.45+k*2.75, viv=ss(.10,-.06,corte), br=exp(-abs(corte)*13.)*ss(.15,.3,k);\n float pe=exp(-max(d.y,0.)*5.5); float h=.14+.50*pow(fr,1.8)+.50*fi+.34*pe+.5*exp(-uK*7.)+.4*br-.16*k; float a=viv*(.05+.60*pow(fr,2.2)+.66*fi+.42*pe)+br*.8*viv; a=clamp(a*uForca,0.,1.)*ss(.6,4.,length(vW-uCam)); h-=.20*uOuro; o=vec4(cor(h,uTom)*a*(1.-.25*uOuro),a*mix(.62,.80,uOuro)); }"))));
}
{
Js.nada((String) (p7.p(this.G_953, this.BASE_951 + ("in vec4 iA,iB,iC; in vec2 iD; uniform float uK; out vec3 vN,vW; flat out vec3 vI; void main(){ float q=uK-iA.w,k=q/iB.w,s=iC.z*70.; vN=vW=vec3(0.); vI=vec3(k,s,iD.x); if(k<=0.||k>=1.){ " + this.FORA_952 + " return; } float f=iD.y; vec3 p=iA.xyz+iB.xyz*(1.-exp(-q*f))/f; p.y-=iC.y*q*q*.5; p+=vec3(gn(vec3(q*2.2,s,1.)),.0,gn(vec3(q*2.2,s,9.)))*.55*min(q*2.,1.); vec3 v=iB.xyz*exp(-q*f)-vec3(0.,iC.y*q,0.); float sp=length(v); vec3 d=v/max(sp,1e-3),X,Z; eixos(d,X,Z); float t=iC.x*ss(0.,.05,k)*(1.-k*k), e=1.+sp*iC.w*.16/max(iC.x*8.,.25);\n#if CAPA==1\n t*=2.9; e=e*.45+.4;\n#endif\n t*=ss(.4,2.5,length(p-uCam)); vN=normalize(X*position.x+d*position.y*.3+Z*position.z); vW=p+(X*position.x+Z*position.z)*t+d*position.y*t*e; gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }"))));
}
{
Js.nada((String) (p8.p(this.G_953, this.BASE_951 + ("in vec3 vN,vW; flat in vec3 vI; out vec4 o; void main(){\n#if CAPA==1\n float q=abs(dot(normalize(vN),normalize(vW-uCam))), a=pow(q,2.5)*.20*(1.-vI.x); o=vec4(cor(.36,vI.z)*a,a*.3);\n#else\n o=vec4(cor(1.02-.62*vI.x,vI.z),1.);\n#endif\n }"))));
}
{
Js.nada((String) (p9.p(this.G_953, this.BASE_951 + ("in vec4 iA,iB; uniform float uK; out vec3 vN,vW; flat out vec3 vI; void main(){ float q=uK-iA.w,k=q/iB.y; vN=normalize(position); vW=vec3(0.); vI=vec3(k,iB.z,iB.w); if(k<=0.||k>=1.){ " + this.FORA_952 + " return; } float r=iB.x*(.35+.65*(1.-exp(-q*26.))); r=min(r,distance(iA.xyz,uCam)*.8); vW=iA.xyz+position*r; gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }"))));
}
{
Js.nada((String) (p10.p(this.G_953, this.BASE_951 + ("in vec3 vN,vW; flat in vec3 vI; out vec4 o; void main(){ float q=abs(dot(normalize(vN),normalize(vW-uCam))), g=pow(1.-vI.x,2.)*vI.y, a=pow(q,3.2)*g; o=vec4(cor(.40,vI.z)*a*.9+cor(1.,vI.z)*pow(q,15.)*g,clamp(a*.7,0.,1.)); }"))));
}
    }

    private void inicio4() {
{
Js.nada((String) (p11.p(this.G_953, "in vec3 aN; in vec4 aQ; out vec3 vN,vW; out vec4 vQ; void main(){ vN=aN; vW=position; vQ=aQ; gl_Position=projectionMatrix*viewMatrix*vec4(position,1.); }")));
}
{
Js.nada((String) (p12.p(this.G_953, this.BASE_951 + ("uniform float uTipo; in vec3 vN,vW; in vec4 vQ; out vec4 o; void main(){ float q=abs(dot(normalize(vN),normalize(vW-uCam))), u=vQ.x; vec2 c=vec2(cos(vQ.y),sin(vQ.y)); float pe=ss(.3,1.8,length(vW-uCam));\n if(uTipo<.5){ float n=gn(vec3(u*16.+uT*22.,c*1.6+vQ.w*7.)); float h=.34+.60*pow(q,1.6)*(1.-.45*u)+.25*cris(n,2.5)-.30*u, a=ss(0.,.45,q)*ss(1.,.55,u+n*.25)*vQ.z*pe; o=vec4(cor(h,vQ.w)*a,a*.85); return; }\n // feixe do juízo: corpo azul que deixa ver os veios de raio descendo por dentro, em três tamanhos; borda viva, nunca um tubo branco\n if(uTipo>1.5){ float y=vW.y; float w=gn(vec3(y*.09+uT*5.,c*1.3)); float n=gn(vec3(y*.17+uT*13.,c*2.1+w*.9)), n2=gn(vec3(y*.42+uT*21.,c*4.4+n*1.2)), n3=gn(vec3(y*1.1+uT*34.,c*8.5+n2)); float fi=cris(n,5.)*.80+cris(n2,5.5)*.62+cris(n3,5.)*.25; float h=.10+.10*q*q+.60*fi+.12*w, a=(.62+.10*q+.4*clamp(fi,0.,1.))*ss(0.,.34,q+.16*n2)*ss(1.,.7,u)*vQ.z*pe; a=clamp(a,0.,1.); o=vec4(cor(h,3.)*a,a*.82); return; }\n // cometa: bainha transparente riscada, miolo claro na ponta\n float n=gn(vec3(u*5.+uT*13.,c*1.9)), n2=gn(vec3(u*11.+uT*25.,c*4.2)+n); float fi=cris(n,2.5)*.7+cris(n2,2.3)*.5; float corte=u*1.35+n*.45+n2*.2; float viv=ss(1.05,.72,corte); float h=.86*exp(-u*4.2)+.20+.45*fi*(1.-u)-.05*u, a=viv*(.20+.55*fi+.85*exp(-u*7.)+.30*pow(1.-q,2.))*vQ.z*pe; a=clamp(a,0.,1.)*ss(0.,.12,q); o=vec4(cor(h,vQ.w)*a,a*.62); }"))));
}
{
Js.nada((String) (p13.p(this.G_953, this.BASE_951 + ("uniform vec3 uCe,uX,uY; uniform float uRa,uCh,uGi; out vec2 vP; out vec3 vW; void main(){ vP=position.xy; float r=length(vP); vec3 z=normalize(cross(uX,uY)); vW=uCe+(uX*vP.x+uY*vP.y)*uRa+z*uCh*uRa*(1.-r*r)*.5; gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }"))));
}
    }

    private void inicio5() {
{
Js.nada((String) (p14.p(this.G_953, this.BASE_951 + ("uniform float uGi,uVel,uForca,uSem,uTom; in vec2 vP; in vec3 vW; out vec4 o; void main(){ float r=length(vP), a=atan(vP.y,vP.x); o=vec4(0.); if(r>1.) return; float g=mod(uGi-a,3.14159)/3.14159; // 0 em cima da lâmina, 1 meia volta atrás\n float w=a-uGi*.35; vec2 c=vec2(cos(w),sin(w)); float n=gn(vec3(c*(.9+r*.6),r*7.+uSem)), n2=gn(vec3(c*(1.4+r),r*17.-uT*2.+uSem)), n3=gn(vec3(c*2.2,r*34.+uSem)); // riscos em roda\n float ras=exp(-g*mix(7.,1.9,uVel)), fio=ss(.90,.965,r)*ss(1.,.985,r), anel=exp(-abs(r-.90)*26.), mio=exp(-r*5.);\n float ri=cris(n,2.4)*.6+cris(n2,2.3)*.6+cris(n3,2.)*.25; float h=.16+.40*ras*ss(.25,.9,r)+.34*ri*(.4+ras)+.55*fio*(.35+ras)+.22*anel+.45*mio; float al=(.035+.10*r*uVel+.42*ri*(.25+.75*ras)*ss(.18,.5,r)+.34*ras*ss(.55,.95,r)+.75*fio*(.3+.7*ras)+.18*anel+.4*mio)*uForca*ss(1.,.97,r)*ss(.5,2.,length(vW-uCam)); al=clamp(al,0.,1.); o=vec4(cor(h,uTom)*al,al*.55); }"))));
}
{
Js.nada((String) (p15.p(this.G_953, this.BASE_951 + ("uniform vec3 uCe,uEi; uniform float uRa,uFu,uAmp,uFre,uK,uDur,uSem; out vec3 vN,vW,vU; void main(){ float u=position.x*6.28318,v=position.y; vec3 X,Z; eixos(uEi,X,Z); vec3 d=X*cos(u)+Z*sin(u); float n=gn(vec3(d*1.7+uSem)), R=uRa*(1.+.10*n), r=v*R; float fz=r*uFre*6.28318-uK*62.+2.1*gn(vec3(cos(u)*2.6,sin(u)*2.6,uSem+r*.16)); float en=ss(0.,.10,v)*ss(1.02,.80,v)*exp(-uK*2.6);\n float z=uFu*(1.-pow(1.-v,2.4)), dz=uFu*2.4*pow(max(1.-v,1e-4),1.4)/max(R,.01), w=uAmp*en*sin(fz), dw=uAmp*en*cos(fz)*uFre*6.28318; vec2 tg=normalize(vec2(1.,dz+dw)); vec3 p=uCe+d*r+uEi*(z+w); vN=normalize(d*-tg.y+uEi*tg.x); vW=p; vU=vec3(u,v,r); gl_Position=projectionMatrix*viewMatrix*vec4(p,1.); }"))));
}
    }

    private void inicio6() {
{
Js.nada((String) (p16.p(this.G_953, this.BASE_951 + ("float lente(vec3 w, float a, float b){ return ss(a,b,length(w-uCam)); } vec3 pr(float h){ vec3 k=mix(vec3(.050,.062,.085),vec3(.42,.50,.60),ss(0.,.34,h)); k=mix(k,vec3(1.02,1.12,1.22),ss(.30,.62,h)); return mix(k,vec3(2.3,2.4,2.5),ss(.62,1.,h)); } uniform float uRa,uFre,uK,uDur,uSem,uForca; in vec3 vN,vW,vU; out vec4 o; void main(){ float k=uK/uDur,v=vU.y,r=vU.z; vec2 c=vec2(cos(vU.x),sin(vU.x)); vec3 V=normalize(uCam-vW), N=normalize(vN); float q=abs(dot(N,V)), fr=1.-q, n=gn(vec3(c*2.6,v*1.4+uSem)), n2=gn(vec3(c*8.,r*.9-uK*5.+uSem)+n);\n float fz=r*uFre*6.28318-uK*62.+2.1*gn(vec3(c*2.6,uSem+r*.16)), fo=pow(.5+.5*sin(fz+1.2+n*.9),4.), fo2=pow(.5+.5*sin(fz*2.03+n2*1.4),6.)*.35; // cada ruga pega luz de um lado só\n float ap=max(length(vec2(dFdx(fz),dFdy(fz))),1e-4); fo=mix(fo,.27,ss(1.6,3.4,ap)); fo2*=ss(1.8,.8,ap);\n float ras=v*.62+n*.34+n2*.20+k*k*1.05, viv=ss(1.,.80,ras), be=exp(-abs(ras-.84)*12.)*ss(.25,.6,v), bo=exp(-abs(v-.93+.05*n2)*22.)*(1.-k);\n float h=.16+.46*fo+.22*fo2+.30*pow(fr,2.)+.40*bo+.22*exp(-uK*18.)+.3*be-.18*k; float a=viv*(.015+.34*fo*(.25+.75*ss(0.,.5,v))+.14*fo2+.14*pow(fr,2.6)+.40*bo+.28*be)*(.45+.55*ss(0.,.12,uK))*uForca*ss(1.,.62,k)*lente(vW,.7,3.); a=clamp(a,0.,1.);\n vec3 co=mix(pr(h+.10),pl(h),.38+.34*ss(.3,1.,v)+.2*n); o=vec4(co*a,a*.62); }"))));
}
    }

    private void inicio7() {
{
this.VB_954 = (this.m_fx.COMUM_509 + this.m_fx.RUIDO_511) + ("\n// celeste elétrico: azul fundo, celeste, gelo, branco acima de 1\nvec3 ce(float h){ vec3 k=mix(vec3(.006,.030,.090),vec3(.030,.26,.78),ss(0.,.28,h)); k=mix(k,vec3(.20,.92,1.50),ss(.24,.54,h)); return mix(k,vec3(2.1,2.35,2.5),ss(.56,1.,h)); }\n// prata: aço escuro, aço claro, branco\nvec3 pr(float h){ vec3 k=mix(vec3(.050,.062,.085),vec3(.42,.50,.60),ss(0.,.34,h)); k=mix(k,vec3(1.02,1.12,1.22),ss(.30,.62,h)); return mix(k,vec3(2.3,2.4,2.5),ss(.62,1.,h)); }\n// azul-royal e cobalto\nvec3 ro(float h){ vec3 k=mix(vec3(.004,.012,.085),vec3(.016,.16,.84),ss(0.,.32,h)); k=mix(k,vec3(.07,.60,1.60),ss(.28,.58,h)); return mix(k,vec3(1.8,2.2,2.5),ss(.62,1.,h)); }\n// dourado solar\nvec3 so(float h){ vec3 k=mix(vec3(.085,.030,.001),vec3(.80,.38,.012),ss(0.,.28,h)); k=mix(k,vec3(1.60,1.02,.14),ss(.24,.54,h)); return mix(k,vec3(2.5,2.25,1.45),ss(.58,1.,h)); }\n// carmesim, só na velocidade máxima\nvec3 ca(float h){ vec3 k=mix(vec3(.060,.001,.008),vec3(.86,.016,.055),ss(0.,.30,h)); k=mix(k,vec3(1.75,.19,.20),ss(.28,.60,h)); return mix(k,vec3(2.5,1.9,1.8),ss(.66,1.,h)); }\n// verde do inimigo de treino (o tiro que ele segura)\nvec3 ve(float h){ vec3 k=mix(vec3(.004,.05,.01),vec3(.05,.62,.10),ss(0.,.3,h)); k=mix(k,vec3(.5,1.6,.45),ss(.28,.6,h)); return mix(k,vec3(2.1,2.5,2.),ss(.62,1.,h)); }\nvec3 cor(float h, float c){ return c<.5?ce(h):c<1.5?pr(h):c<2.5?ro(h):c<3.5?so(h):c<4.5?ca(h):ve(h); }\nvoid eixos(vec3 n, out vec3 x, out vec3 z){ x=normalize(cross(abs(n.y)>.93?vec3(0.,0.,1.):vec3(0.,1.,0.),n)); z=cross(x,n); }\nfloat cris(float n, float l){ return pow(max(1.-abs(n)*l,0.),2.4); }\nfloat lente(vec3 w, float a, float b){ return ss(a,b,length(w-uCam)); }\n");
}
    }

    private void inicio8() {
{
Js.nada((String) (p17.p(this.G_953, this.VB_954 + ("in vec4 iA,iB,iC; in vec2 iD; uniform float uK; out vec3 vN,vW,vE; out vec2 vU; flat out vec4 vI;\nvec3 cam(float u, vec3 X, vec3 Z, float q){ float A=iC.y*exp(-q*6.5), m=iC.z*3.14159; float s=sin(u*m)*cos(q*72.+iD.y*6.), s2=sin(u*m*2.+.4*iD.y)*sin(q*109.); return mix(iA.xyz,iB.xyz,u)+X*(s*A)+Z*(s2*A*.45); }\nvoid main(){ float q=uK-iA.w,k=q/iB.w,u=position.x,a=position.y; vI=vec4(k,iD.y,iC.w,q); vN=vW=vE=vec3(0.); vU=vec2(0.); if(k<=0.||k>=1.){ gl_Position=vec4(2.,2.,2.,1.); return; }\n vec3 d=normalize(iB.xyz-iA.xyz),X,Z; eixos(d,X,Z); vec3 p=cam(u,X,Z,q), t=normalize(cam(u+.01,X,Z,q)-cam(u-.01,X,Z,q)+1e-6), P,Q; eixos(t,P,Q); float L=distance(iA.xyz,iB.xyz); vU=vec2(u*L,a);\n float no=abs(sin(u*iC.z*3.14159)), r=iC.x*(.55+.45*no)*pow(max(sin(3.14159*clamp(u,0.,1.)),0.),.35); r*=ss(0.,.05,(iD.x<=0.?1.:q/iD.x*1.06)-u);\n float mo=ss(.30,1.,k); r*=ss(0.,.22,1.-mo*1.12-no*mo*.55); r*=1.+1.3*exp(-q*16.);\n#if CAPA==1\n r=r*3.6+.02*step(1e-4,r);\n#endif\n r*=ss(1.2,4.5,length(p-uCam)); vN=P*cos(a)+Q*sin(a); vE=t; vW=p+vN*r; gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }"))));
}
{
Js.nada((String) (p18.p(this.G_953, this.VB_954 + ("in vec3 vN,vW,vE; in vec2 vU; flat in vec4 vI; out vec4 o; void main(){ vec3 e=normalize(vE), rd=normalize(vW-uCam), c=rd-e*dot(rd,e), m=normalize(vN-e*dot(vN,e)+1e-5); float q=abs(dot(m,c/max(length(c),1e-4))), k=vI.x;\n#if CAPA==1\n float a=pow(q,2.8)*.30*(1.-k)*(1.+1.5*exp(-vI.w*12.)); o=vec4(cor(.36,vI.z)*a,a*.35);\n#else\n float n=gn(vec3(vU.x*2.2-uT*12.,cos(vU.y)*1.3,vI.y*9.)); float h=.42+.56*pow(q,1.5)-.30*k+.16*n, a=ss(0.,.45,q); o=vec4(cor(h,vI.z)*a,a*.9);\n#endif\n }"))));
}
{
Js.nada((String) (p19.p(this.G_953, "in vec3 aN; in vec4 aQ; in float aL; out vec3 vN,vW; out vec4 vQ; out float vL; void main(){ vN=aN; vW=position; vQ=aQ; vL=aL; gl_Position=projectionMatrix*viewMatrix*vec4(position,1.); }")));
}
    }

    private void inicio9() {
{
Js.nada((String) (p20.p(this.G_953, this.VB_954 + ("uniform float uTipo; in vec3 vN,vW; in vec4 vQ; in float vL; out vec4 o; void main(){ float u=vQ.x, a=vQ.y*6.28318, bo=abs(cos(a)), x=cos(a); float q=abs(dot(normalize(vN),normalize(vW-uCam))), pe=lente(vW,.6,2.6);\n // riscos finos penteados ao longo do voo: três tamanhos, e cada um corta numa hora\n float n=gn(vec3(vL*.20,x*3.4,1.)), n2=gn(vec3(vL*.33,x*9.5+n,4.)), n3=gn(vec3(vL*.6,x*22.,8.)); float fi=cris(n,2.7)*.55+cris(n2,2.5)*.60+cris(n3,2.3)*.35;\n float beira=ss(.80,.99,bo), corta=u*1.30+n*.40+n2*.24-beira*.16, viv=ss(1.02,.70,corta);\n float h=.16+.34*fi+.62*beira*(1.-.55*u)+.44*exp(-u*9.)-.08*u; float al=viv*(.07+.34*fi*(1.-.3*u)+.86*beira*(1.-.35*u)+.50*exp(-u*10.)); al*=ss(0.,.16,q+beira*.3)*vQ.z*pe; al=clamp(al,0.,1.);\n vec3 c=mix(ce(h),pr(h+.08),ss(.25,.9,fi)*.55); // celeste com fio de prata\n float ve2=vQ.w*ss(.50,.80,bo)*ss(.985,.90,bo)*ss(.9,.1,u); c=mix(c,ca(h*.72+.10),clamp(ve2*1.25,0.,.94)); al=max(al,ve2*viv*.72*pe*vQ.z); // carmesim só no miolo da beirada, só na velocidade máxima\n o=vec4(c*al,al*.72); }"))));
}
{
Js.nada((String) (p21.p(this.G_953, this.VB_954 + ("in vec4 iA,iB,iC; uniform float uK; out vec3 vN,vW; out vec2 vU; flat out vec4 vI; void main(){ float q=uK-iA.w,k=q/iB.w,u=position.x*6.28318,a=position.y; vI=vec4(k,iC.w*9.,iC.z,0.); vU=vec2(u,a); vN=vW=vec3(0.); if(k<=0.||k>=1.){ gl_Position=vec4(2.,2.,2.,1.); return; } vec3 e=normalize(iB.xyz),X,Z; eixos(e,X,Z); float R=iC.x*(1.-pow(1.-k,3.2)), on=sin(u*4.+iC.w*6.)*cos(q*60.)*exp(-q*7.); R*=1.+.035*on+.03*gn(vec3(cos(u),sin(u),iC.w*9.)*1.7); vec3 d=X*cos(u)+Z*sin(u); float no=abs(sin(u*4.+iC.w*6.)); float r=iC.y*(1.-.5*k)*ss(0.,.3,1.-k*1.05-no*ss(.35,1.,k)*.6); vec3 n=d*cos(a)+e*sin(a); vW=iA.xyz+d*R+d*cos(a)*r*2.3+e*(sin(a)*r+on*.10*iC.x); vN=normalize(d*cos(a)*.45+e*sin(a)); gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }"))));
}
{
Js.nada((String) (p22.p(this.G_953, this.VB_954 + ("in vec3 vN,vW; in vec2 vU; flat in vec4 vI; out vec4 o; void main(){ float q=abs(dot(normalize(vN),normalize(vW-uCam))), fo=.5+.5*cos(vU.y), k=vI.x; float n=gn(vec3(cos(vU.x)*5.,sin(vU.x)*5.,vI.y)); float h=.34+.50*fo*fo+.24*q-.34*k+.18*n, a=ss(0.,.4,q)*(.35+.65*fo)*lente(vW,.5,2.5); o=vec4(cor(h,vI.z)*a,a*.8); }"))));
}
    }

    private void inicio10() {
{
Js.nada((String) (p23.p(this.G_953, "in vec3 aC; in float aE,aK; uniform float uAbre; out vec3 vC,vW,vN,vL; out float vE; void main(){ vC=aC; vE=aE; vL=position; vec3 p=position; if(aK<50.){ float a=aK+uAbre*.55, c=cos(uAbre*.55), s=sin(uAbre*.55); p.xy=mat2(c,s,-s,c)*p.xy+vec2(cos(a),sin(a))*uAbre*5.5; p.z+=uAbre*(1.-mod(floor(aK/.7853+.1),2.)*1.1); } vec4 w=modelMatrix*vec4(p,1.); vW=w.xyz; vN=normalize(mat3(modelMatrix)*normal); gl_Position=projectionMatrix*viewMatrix*w; }")));
}
{
Js.nada((String) (p24.p(this.G_953, (this.BASE_951 + this.m_fx.LUZ_510) + ("uniform float uCarga,uSol,uAbre; in vec3 vC,vW,vN,vL; in float vE; out vec4 o; void main(){ vec3 n=normalize(vN), d=normalize(vW-uCam); float face=.72+.26*n.y+.06*abs(n.z); vec3 c=ilumina(vC,vW,n,face,1.,.25); c+=vC*(.40*uDark)*face; vec3 r=reflect(d,n); vec3 p=floor(vL)+.5; float a=atan(p.y,p.x), bri=pow(max(1.-abs(sin(a*2.+r.x*2.4+r.y*1.6)),0.),6.)*ss(3.,7.,length(p.xy)); c+=vC*bri*.55*(1.-.5*uNoite)+vC*pow(max(dot(r,normalize(vec3(-.5,.7,-.4))),0.),12.)*.8; float pu=.5+.5*sin(length(p.xy)*1.1-uT*9.); if(vE>.01){ float h=.26+.50*uCarga+.16*pu*uCarga; c=mix(c,pl(h),vE*(.55+.45*uCarga)); } o=vec4(neblina(c,vW,.25),1.); }"))));
}
{
Js.nada((String) (p25.p(this.G_953, "in vec3 aC; in vec2 aE; out vec3 vC,vW,vN,vL; out vec2 vE; void main(){ vC=aC; vE=aE; vL=position; vec4 w=modelMatrix*vec4(position,1.); vW=w.xyz; vN=normalize(mat3(modelMatrix)*normal); gl_Position=projectionMatrix*viewMatrix*w; }")));
}
    }

    private void inicio11() {
{
Js.nada((String) (p26.p(this.G_953, (this.BASE_951 + this.m_fx.LUZ_510) + ("uniform float uCarga,uSol; in vec3 vC,vW,vN,vL; in vec2 vE; out vec4 o; void main(){ vec3 n=normalize(vN); float face=.74+.26*n.y+.06*abs(n.z); vec3 c=ilumina(vC,vW,n,face,1.,.25); c+=vC*(.45*uDark)*face; vec3 p=floor(vL*1.)+.5; float pu=.5+.5*gn(vec3(p*.35)+vec3(-uT*2.2,0.,0.)); if(vE.x>.01) c=mix(c,pl(.50+.34*uCarga+.18*pu),vE.x*(.55+.45*uCarga)); if(vE.y>.01) c=mix(c,ou(.33+.18*uCarga*pu+.06*uCarga),vE.y*(.35+.65*uCarga));\n if(uSol>.003){ // camada líquida de sol: escorre do punho pra lâmina; por cima, runas de pixel gravadas que pulsam uma depois da outra\n  float R=length(vec2(vL.x-22.,vL.y)); bool an=vL.x>8.5; float f1=gn(vec3(vL.x*.16-uT*1.5,vL.y*.22,vL.z*.3)), f2=gn(vec3(vL.x*.42-uT*2.9,vL.y*.5+f1*1.6,vL.z*.5+uT*.4)), on=f1*.7+f2*.5; float cob=ss(-.62,-.30,on+uSol*1.0-.55-.02*vL.x*(1.-uSol)); // ela cobre aos poucos\n  float fr=1.-abs(dot(n,normalize(vW-uCam))), cr=cris(on,4.2); float h=.20+.20*on+.34*cr+.20*fr+.42*vE.x; \n  vec2 g=an?vec2(atan(vL.y,vL.x-22.)*9.,(R-6.3)*1.15):vec2(vL.x,(abs(n.z)>.5?vL.y:vL.z)*1.9+1.9); g*=vec2(1.7,1.55); vec2 ce=vec2(floor(g.x/6.),0.), px=floor(vec2(g.x-ce.x*6.,g.y)); float ru=0.;\n  if(px.x<4.&&px.y>=0.&&px.y<6.&&(an?abs(n.z)>.5:abs(n.x)<.5)){ vec3 s=vec3(ce.x,3.7,9.1); float A=h1(s),B=h1(s+5.),D=h1(s+9.); float x=px.x,y=px.y; // haste + dois ou três riscos tortos\n   if(x==floor(A*2.)*3.) ru=1.; if(abs(y-floor(x*(B>.5?1.:-1.)+(B>.5?1.:4.)))<.5) ru=1.; if(D>.4&&abs(y-floor(x*(A>.5?-1.:1.)+(A>.5?5.:2.)))<.5) ru=1.; if(D<.5&&x==2.&&y>1.&&y<5.) ru=1.; }\n  float bat=pow(.5+.5*sin(uT*5.2-ce.x*.9),3.); vec3 L=au(h); L=mix(L,au(.02+.10*on),ru*.0+ss(0.,1.,0.)); L=mix(L*mix(1.,.62,ru<.5&&px.y>=0.&&px.y<6.?1.:0.),au(.80+.3*bat)*(1.+.5*bat),ru); c=mix(c,L,cob*uSol*.94); }\n o=vec4(neblina(c,vW,.25),1.); }"))));
}
{
Js.nada((String) (p27.p(this.G_953, this.BASE_951 + ("uniform float uRn; out vec3 vN,vW,vO; void main(){ vO=position; float n=gn(position*1.7+vec3(0.,uT*2.,0.)); vec4 w=modelMatrix*vec4(position*uRn*(1.+.20*n),1.); vW=w.xyz; vN=normalize(mat3(modelMatrix)*position); gl_Position=projectionMatrix*viewMatrix*w; }"))));
}
{
Js.nada((String) (p28.p(this.G_953, this.BASE_951 + ("uniform float uCarga; in vec3 vN,vW,vO; out vec4 o; void main(){ float q=abs(dot(normalize(vN),normalize(vW-uCam)));\n#if CAPA==1\n float a=pow(q,2.8)*(.22+.34*uCarga); o=vec4(pl(.37)*a,a*.35);\n#else\n float n=gn(vO*1.9+vec3(uT*1.3,-uT*1.9,0.)), n2=gn(vO*4.+n-vec3(0.,uT*3.,0.)); float h=.30+.42*q+.45*cris(n,2.4)+.25*cris(n2,2.2)+.20*uCarga; o=vec4(pl(h),1.)*ss(0.,.12,q);\n#endif\n }"))));
}
    }

    private void inicio12() {
{
Js.nada((String) (p29.p(this.G_953, "in vec2 aP; out vec2 vP; out vec3 vN,vW; void main(){ vP=aP; vN=normal; vW=position; gl_Position=projectionMatrix*viewMatrix*vec4(position,1.); }")));
}
{
Js.nada((String) (p30.p(this.G_953, this.BASE_951 + ("uniform float uMonta,uForca; in vec2 vP; in vec3 vN,vW; out vec4 o; void main(){ float u=vP.x,v=vP.y; float n=gn(vec3(u*3.2,v*1.5-uT*1.3,1.)), n2=gn(vec3(u*8.5,v*2.6-uT*2.7,4.)+n*.6), n3=gn(vec3(u*19.,v*4.-uT*4.,7.)+n2*.4); float des=v*v*.95+n*.34+n2*.28*v+n3*.16*v; float lim=uMonta*1.25-v; float viv=ss(.90,.74,des)*ss(0.,.05,lim)*ss(0.,.02,u)*ss(1.,.98,u);\n float fr=abs(dot(normalize(vN),normalize(vW-uCam))), dob=pow(1.-fr,1.6); float fi=cris(n,2.8)*.5+cris(n2,2.5)*.5+cris(n3,2.2)*.3*v; float bo=exp(-abs(des-.80)*12.)+ss(.035,.008,min(u,1.-u))*.7; float h=.13+.20*dob+.36*fi*(.4+.8*v)+.46*bo+.5*exp(-max(lim,0.)*14.)+.10*v; vec3 c=sa(h*.80); float fo=ss(.034,.014,abs(min(u,1.-u)-.05))*ss(.72,.3,des); c=mix(c,ou(.50+.12*n),fo*.9); float a=viv*(.20+.16*ss(.35,.8,v)+.24*dob+.34*fi*(.35+.65*ss(.2,.7,v))+.5*bo); a=clamp(max(a,fo*viv)*uForca,0.,1.)*ss(.3,1.6,length(vW-uCam)); o=vec4(c*a,a*.86); }"))));
}
{
Js.nada((String) (p31.p(this.G_953, (((String) (Js.texto((String) (Js.texto(this.BASE_951, "slice", new Object[]{(Object) (Js.n(Js.texto(this.BASE_951, "indexOf", new Object[]{"// plasma: cobalto"})))})), "replace", new Object[]{"float fim(", "float fimC("}))) + this.m_fx.RUIDO_511) + ("uniform vec4 uCe,uFla;\nfloat fbq(vec3 p){ return .5+gn(p)*.46+gn(p*2.1+3.)*.27+gn(p*4.4+7.)*.15+gn(p*9.1+1.)*.07; }\nfloat gomo(vec3 p){ float n=gn(p), m=gn(p*2.3+5.), k=gn(p*5.+2.); return .5+.5*(1.-abs(n)*2.3)*.62+.5*(1.-abs(m)*2.1)*.27+k*.10; }"))));
}
    }

    private void inicio13() {
{
Js.nada((String) (p32.p(this.G_953, "s=azul(d); if(d.y>.012) s=mix(s,vec3(1.),bloco(plano(d,104.))*some(d,104.)); s=mix(s,vec3(1.,.97,.82),solQ(d));\nif(uDark>.003){ float y=max(d.y,0.); vec3 f=mix(vec3(.060,.095,.165),vec3(.006,.010,.026),ss(0.,.50,y)); f+=vec3(.10,.22,.42)*exp(-y*15.)*.55;\n if(d.y>.012){ float al=(112.-uCam.y)/d.y; vec2 w=uCam.xz+d.xz*al,v=w-uCe.xy; float L=length(v), lon=ss(1100.,260.,al); float a=46./(L+30.)+uT*.055+.30*exp(-L/60.)*uT*.2; vec2 g=mat2(cos(a),-sin(a),sin(a),cos(a))*v; vec3 p=vec3(g*.0135,uT*.028);\n  // duas camadas: a de cima clara e longe, a de baixo em gomos\n  float n=gomo(p), nl=gomo(p+vec3(-normalize(g+.01)*.26,.05)), n2=fbq(p*.8+11.); float tom=clamp(.40+(n-nl)*1.7+(n-.55)*.7,0.,1.); tom=mix(floor(tom*4.+.5)/4.,tom,.45);\n  float olho=uCe.z>.5?ss(uCe.z*.75,uCe.z*1.35,L+(n-.5)*uCe.z*.9):1.; float cob=ss(.10,.34,n*.6+n2*.55)*olho*lon;\n  vec3 cn=mix(vec3(.010,.014,.026),vec3(.105,.130,.185),tom); cn*=.75+.5*n2;\n  // relâmpago por dentro: três focos sorteados por batida\n  float fl=0.; for(int i=0;i<3;i++){ float q=uT*(1.7+.6*float(i))+float(i)*3.7, b=floor(q), t=q-b; vec2 c=uCe.xy+(vec2(h1(vec3(b,float(i),1.)),h1(vec3(b,float(i),7.)))-.5)*320.; float viv=step(.38,h1(vec3(b,float(i),13.)))*exp(-t*6.)*(.6+.4*step(.5,fract(t*9.))); fl+=viv*exp(-dot(w-c,w-c)/(1500.+1500.*h1(vec3(b,float(i),3.)))); }\n  cn+=mix(vec3(.10,.38,1.0)*.9+vec3(.10,.34,.95)*tom,vec3(1.25,.86,.10)*.9+vec3(.95,.72,.20)*tom,uOuro)*fl*uFla.x*(1.+1.2*uOuro)*(.35+.9*tom);\n  float ce=exp(-L*L/(uCe.z*uCe.z*7.+900.)), cl2=exp(-L*L/90000.)*uOuro*uFla.z; cn+=vec3(1.55,1.06,.13)*cl2*pow(tom,1.6)*(.35+1.5*ss(.42,.80,.5+gn(vec3(w*.011,uT*.55))+.25*gn(vec3(w*.03,uT*1.6)))); cn+=pl(.40)*ce*uCe.w*(.16+.62*tom*tom); cn+=mix(vec3(.30,.90,1.45),vec3(1.30,.95,.16),uOuro)*ce*uFla.z*(.2+.7*tom);\n  // veias que correm pela barriga da nuvem até o olho\n  float ve=cris(gn(vec3(g*.030,uT*.10)+n*.55),7.)*ss(.55,.0,abs(gn(vec3(g*.008,uT*.2))))*exp(-L/(90.+uCe.z)); cn+=pl(.66)*ve*uCe.w*.75;\n  f=mix(f,cn,cob*.97); // a beirada do olho acesa e o fundo claro dele\n  if(uCe.z>.5){ float be=(L+(n-.5)*uCe.z*.9)/uCe.z-1.05; f+=pl(.62)*exp(-abs(be)*6.)*uCe.w*.55*lon; f+=pl(.74)*ss(.1,-.9,be)*uCe.w*.85; } }\n f=mix(f,uFogE*mix(1.,.6,uNoite),ss(.10,.0,d.y)*.85); s=mix(s,f*mix(1.,.62,uNoite),ss(0.,1.,uDark*1.12)); } s+=brilho(d);")));
}
    }

    private void inicio14() {
{
Js.nada((String) (p33.p(this.G_953, this.m_fx.RUIDO_511 + ("uniform vec4 uNv,uNk; void ponto(vec3 p, float t, out float D, out vec3 C){ D=0.; C=vec3(0.); float q=uNk.x,k=q/uNk.y; if(k<=0.||k>=1.) return; vec3 v=(p-uNv.xyz)/uNv.w; if(v.y<-.25) return; float r=length(v.xz), ab=1.-exp(-q*3.2); \n // anel baixo que corre + cogumelo torto no meio\n float ra=.20+.66*ab, sob=uNk.w*(1.-exp(-q*1.1)); float an=length(vec2(r-ra,(v.y-.07)*1.25))/(.13+.13*ab), co=length(vec3(v.x,(v.y-sob*.62)*.80,v.z))/(.20+.24*ab), ta=max(r/(.10+.10*ab),(v.y-sob*.7)/.2); float b=min(min(an,co),max(ta,.55)); if(b>1.9) return;\n vec3 g=p*(3.1/uNv.w)*2.; float n=gn(g*1.0-vec3(0.,q*.9,0.))*.62+gn(g*2.2-vec3(0.,q*1.6,0.))*.36+gn(g*4.9-vec3(0.,q*2.1,0.))*.20; float d=1.05-b+n*1.15-k*k*1.7; if(d<=0.) return; D=ss(0.,.30,d)*(25./uNv.w)*ss(1.,.6,k)*ss(.6,3.,t);\n float nl=gn((g+vec3(-.5,.9,-.4))*1.0-vec3(0.,q*.9,0.)); float s=clamp(.50+(n-nl*.62)*.75+v.y*.55,0.,1.); s=mix(floor(s*3.+.5)/3.,s,.4); C=mix(mix(vec3(.045,.050,.066),vec3(.050,.046,.040),uOuro),mix(vec3(.30,.325,.385),vec3(.33,.315,.28),uOuro),s)*mix(1.,.62,uDark);\n float den=uNk.z*(1.+.9*uNoite)*exp(-length(v*vec3(1.,.9,1.))*1.9); float vei=pow(max(1.-abs(gn(g*1.3+vec3(0.,-uT*.8,3.)))*3.,0.),3.); C+=mix(vec3(.10,.46,1.25),vec3(1.10,.72,.07),uOuro)*den*(.5+1.5*ss(.7,.0,d))+mix(vec3(.5,1.2,1.7),vec3(1.8,1.2,.4),uOuro)*den*vei*.9; }"))));
}
{
this.MAT__955 = "vec3 terra(vec3 b,vec3 n,vec3 w){ vec3 c=b*mix(vec3(1.),uAmb*1.05,uDark)*mix(1.,.45,uNoite*(1.-uDark)); vec3 L=uBola-w; c+=(b*.9+.10)*uCorL*uLuz*(.25+.75*max(dot(n,normalize(L)),0.))/(1.+2.6*dot(L,L)/(uAlc*uAlc)); return c; }";
}
{
Js.nada((String) (p34.p(this.G_953, this.BASE_951 + ("in vec4 iA,iB,iC; uniform float uK; out vec3 vN,vW,vO; out vec2 vI; void main(){ float q=uK-iA.w,k=q/iB.w; vI=vec2(k,iC.y*17.); vN=vW=vO=vec3(0.); if(k<=0.||k>=1.){ " + this.FORA_952 + " return; } vec3 n=position; float s=iC.y*17., g=gn(n*1.35+s-vec3(0.,k*.9,0.))*.42+gn(n*2.9+s*1.7)*.16; vec3 e=vec3(.16,0.,0.), gr=vec3(gn((n+e.xyy)*1.35+s),gn((n+e.yxy)*1.35+s),gn((n+e.yyx)*1.35+s))-gn(n*1.35+s); float R=iC.x*(.3+.7*(1.-exp(-k*5.)))*(1.+.5*k)*ss(1.,.4,k)*ss(1.6,4.5,length(iA.xyz-uCam)); vec3 p=iA.xyz+iB.xyz*(1.-exp(-q*3.))/3.+vec3(0.,.45*q,0.)+n*(1.+g)*R*vec3(1.+.3*sin(s),.75,1.+.3*cos(s*1.3)); p.y=max(p.y,iA.y); vN=normalize(n-gr*2.6); vO=n; vW=p; gl_Position=projectionMatrix*viewMatrix*vec4(p,1.); }"))));
}
    }

    private void inicio15() {
{
Js.nada((String) (p35.p(this.G_953, ((this.BASE_951 + this.m_fx.LUZ_510) + this.MAT__955) + ("in vec3 vN,vW,vO; in vec2 vI; out vec4 o; void main(){ float z=gn(vO*2.1+vI.y*2.)*.8+gn(vO*4.8+vI.y)*.4; if(z+1.75-1.75*pow(clamp(vI.x,0.,1.),2.2)<.1) discard; vec3 n=normalize(vN); float l=ss(-.5,.7,dot(n,normalize(vec3(-.4,.85,-.3)))+z*.24); l=mix(floor(l*3.+.5)/3.,l,.35); o=vec4(neblina(terra(mix(vec3(.50,.36,.20),vec3(.90,.70,.43),l),n,vW),vW,.25),1.); }"))));
}
{
Js.nada((String) (p36.p(this.G_953, this.BASE_951 + ("in vec4 iA,iB,iC; uniform float uK; out vec3 vN,vW; out float vI; void main(){ float q=uK-iA.w,k=q/iB.w; vI=iC.y; vN=vW=vec3(0.); if(k<=0.||k>=1.){ " + this.FORA_952 + " return; } float a=iC.y*40.+q*(4.+9.*iC.z), b=iC.z*77.+q*(3.+6.*iC.w); vec3 X=vec3(cos(a),sin(a)*cos(b),sin(a)*sin(b)), Y=normalize(cross(X,vec3(sin(b),.3,cos(b)))), Z=cross(X,Y); vec3 d=vec3(.7+.9*iC.w,.35+.3*iC.y,.5+.4*iC.z)*iC.x*ss(1.,.7,k); vec3 p=iA.xyz+iB.xyz*(1.-exp(-q*.8))/.8; p.y-=11.*q*q; p.y=max(p.y,iA.y+.04); p+=X*position.x*d.x+Y*position.y*d.y+Z*position.z*d.z; vN=X*normal.x+Y*normal.y+Z*normal.z; vW=p; gl_Position=projectionMatrix*viewMatrix*vec4(p,1.); }"))));
}
{
Js.nada((String) (p37.p(this.G_953, ((this.BASE_951 + this.m_fx.LUZ_510) + this.MAT__955) + ("in vec3 vN,vW; in float vI; out vec4 o; void main(){ vec3 n=normalize(vN); o=vec4(neblina(terra(mix(vec3(.62,.44,.24),vec3(.40,.38,.37),step(.6,vI))*(.72+.28*n.y),n,vW),vW,.25),1.); }"))));
}
    }
}
