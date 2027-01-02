// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.rvan;

import com.starkinhon.poderes.teatro.*;

@SuppressWarnings({"unused", "RedundantCast", "unchecked"})
public final class Golpes_glsl {
    Fx m_fx;
    private static final Ps p1 = new Ps("cordaV");
    private static final Ps p2 = new Ps("cordaF");
    private static final Ps p3 = new Ps("estV");
    private static final Ps p4 = new Ps("estF");
    private static final Ps p5 = new Ps("fagV");
    private static final Ps p6 = new Ps("fagF");
    private static final Ps p7 = new Ps("cacoV");
    private static final Ps p8 = new Ps("cacoF");
    private static final Ps p9 = new Ps("toqV");
    private static final Ps p10 = new Ps("toqF");
    private static final Ps p11 = new Ps("briV");
    private static final Ps p12 = new Ps("briF");
    private static final Ps p13 = new Ps("aroV");
    private static final Ps p14 = new Ps("aroF");
    private static final Ps p15 = new Ps("criV");
    private static final Ps p16 = new Ps("criF");
    private static final Ps p17 = new Ps("sinV");
    private static final Ps p18 = new Ps("sinF");
    private static final Ps p19 = new Ps("memV");
    private static final Ps p20 = new Ps("memF");
    private static final Ps p21 = new Ps("proV");
    private static final Ps p22 = new Ps("proF");
    private static final Ps p23 = new Ps("sisV");
    private static final Ps p24 = new Ps("sisF");
    private static final Ps p25 = new Ps("pilV");
    private static final Ps p26 = new Ps("pilF");
    private static final Ps p27 = new Ps("plaV");
    private static final Ps p28 = new Ps("plaF");
    private static final Ps p29 = new Ps("graV");
    private static final Ps p30 = new Ps("graF");
    private static final Ps p31 = new Ps("tirV");
    private static final Ps p32 = new Ps("tirF");
    private static final Ps p33 = new Ps("escV");
    private static final Ps p34 = new Ps("escF");
    private static final Ps p35 = new Ps("ceuD");
    private static final Ps p36 = new Ps("ceu");
    private static final Ps p37 = new Ps("poV");
    private static final Ps p38 = new Ps("poF");
    private static final Ps p39 = new Ps("laV");
    private static final Ps p40 = new Ps("laF");
    private static final Forma F0 = Forma.de("BASE", "FORA");
    String BASE_1934;
    String FORA_1935;
    Jo G_1936;
    String MAT__1937;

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
this.BASE_1934 = (this.m_fx.COMUM_506 + this.m_fx.RUIDO_508) + ("\n// celeste elétrico: azul fundo, celeste, gelo, branco acima de 1\nvec3 ce(float h){ vec3 k=mix(vec3(.006,.030,.090),vec3(.030,.26,.78),ss(0.,.28,h)); k=mix(k,vec3(.20,.92,1.50),ss(.24,.54,h)); return mix(k,vec3(2.1,2.35,2.5),ss(.56,1.,h)); }\n// prata: aço escuro, aço claro, branco\nvec3 pr(float h){ vec3 k=mix(vec3(.050,.062,.085),vec3(.42,.50,.60),ss(0.,.34,h)); k=mix(k,vec3(1.02,1.12,1.22),ss(.30,.62,h)); return mix(k,vec3(2.3,2.4,2.5),ss(.62,1.,h)); }\n// azul-royal e cobalto\nvec3 ro(float h){ vec3 k=mix(vec3(.004,.012,.085),vec3(.016,.16,.84),ss(0.,.32,h)); k=mix(k,vec3(.07,.60,1.60),ss(.28,.58,h)); return mix(k,vec3(1.8,2.2,2.5),ss(.62,1.,h)); }\n// dourado solar\nvec3 so(float h){ vec3 k=mix(vec3(.085,.030,.001),vec3(.80,.38,.012),ss(0.,.28,h)); k=mix(k,vec3(1.60,1.02,.14),ss(.24,.54,h)); return mix(k,vec3(2.5,2.25,1.45),ss(.58,1.,h)); }\n// carmesim, só na velocidade máxima\nvec3 ca(float h){ vec3 k=mix(vec3(.060,.001,.008),vec3(.86,.016,.055),ss(0.,.30,h)); k=mix(k,vec3(1.75,.19,.20),ss(.28,.60,h)); return mix(k,vec3(2.5,1.9,1.8),ss(.66,1.,h)); }\n// verde do inimigo de treino (o tiro que ele segura)\nvec3 ve(float h){ vec3 k=mix(vec3(.004,.05,.01),vec3(.05,.62,.10),ss(0.,.3,h)); k=mix(k,vec3(.5,1.6,.45),ss(.28,.6,h)); return mix(k,vec3(2.1,2.5,2.),ss(.62,1.,h)); }\nvec3 cor(float h, float c){ return c<.5?ce(h):c<1.5?pr(h):c<2.5?ro(h):c<3.5?so(h):c<4.5?ca(h):ve(h); }\nvoid eixos(vec3 n, out vec3 x, out vec3 z){ x=normalize(cross(abs(n.y)>.93?vec3(0.,0.,1.):vec3(0.,1.,0.),n)); z=cross(x,n); }\nfloat cris(float n, float l){ return pow(max(1.-abs(n)*l,0.),2.4); }\nfloat lente(vec3 w, float a, float b){ return ss(a,b,length(w-uCam)); }\n");
this.FORA_1935 = "gl_Position=vec4(2.,2.,2.,1.);";
}
{
this.G_1936 = new Jo(F0, this.BASE_1934, this.FORA_1935);
}
    }

    private void inicio1() {
{
Js.nada((String) (p1.p(this.G_1936, this.BASE_1934 + ("in vec4 iA,iB,iC; in vec2 iD; uniform float uK; out vec3 vN,vW,vE; out vec2 vU; flat out vec4 vI;\nvec3 cam(float u, vec3 X, vec3 Z, float q){ float A=iC.y*exp(-q*6.5), m=iC.z*3.14159; float s=sin(u*m)*cos(q*72.+iD.y*6.), s2=sin(u*m*2.+.4*iD.y)*sin(q*109.); return mix(iA.xyz,iB.xyz,u)+X*(s*A)+Z*(s2*A*.45); }\nvoid main(){ float q=uK-iA.w,k=q/iB.w,u=position.x,a=position.y; vI=vec4(k,iD.y,iC.w,q); vN=vW=vE=vec3(0.); vU=vec2(0.); if(k<=0.||k>=1.){ " + this.FORA_1935 + " return; }\n vec3 d=normalize(iB.xyz-iA.xyz),X,Z; eixos(d,X,Z); vec3 p=cam(u,X,Z,q), t=normalize(cam(u+.01,X,Z,q)-cam(u-.01,X,Z,q)+1e-6), P,Q; eixos(t,P,Q); float L=distance(iA.xyz,iB.xyz); vU=vec2(u*L,a);\n float no=abs(sin(u*iC.z*3.14159)), r=iC.x*(.55+.45*no)*pow(max(sin(3.14159*clamp(u,0.,1.)),0.),.35); r*=ss(0.,.05,(iD.x<=0.?1.:q/iD.x*1.06)-u);\n float mo=ss(.30,1.,k); r*=ss(0.,.22,1.-mo*1.12-no*mo*.55); r*=1.+1.3*exp(-q*16.);\n#if CAPA==1\n r=r*3.6+.02*step(1e-4,r);\n#endif\n r*=ss(1.2,4.5,length(p-uCam)); vN=P*cos(a)+Q*sin(a); vE=t; vW=p+vN*r; gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }"))));
}
{
Js.nada((String) (p2.p(this.G_1936, this.BASE_1934 + ("in vec3 vN,vW,vE; in vec2 vU; flat in vec4 vI; out vec4 o; void main(){ vec3 e=normalize(vE), rd=normalize(vW-uCam), c=rd-e*dot(rd,e), m=normalize(vN-e*dot(vN,e)+1e-5); float q=abs(dot(m,c/max(length(c),1e-4))), k=vI.x;\n#if CAPA==1\n float a=pow(q,2.8)*.30*(1.-k)*(1.+1.5*exp(-vI.w*12.)); o=vec4(cor(.36,vI.z)*a,a*.35);\n#else\n float n=gn(vec3(vU.x*2.2-uT*12.,cos(vU.y)*1.3,vI.y*9.)); float h=.42+.56*pow(q,1.5)-.30*k+.16*n, a=ss(0.,.45,q); o=vec4(cor(h,vI.z)*a,a*.9);\n#endif\n }"))));
}
{
Js.nada((String) (p3.p(this.G_1936, "in vec3 aN; in vec4 aQ; in float aL; out vec3 vN,vW; out vec4 vQ; out float vL; void main(){ vN=aN; vW=position; vQ=aQ; vL=aL; gl_Position=projectionMatrix*viewMatrix*vec4(position,1.); }")));
}
    }

    private void inicio2() {
{
Js.nada((String) (p4.p(this.G_1936, this.BASE_1934 + ("uniform float uTipo; in vec3 vN,vW; in vec4 vQ; in float vL; out vec4 o; void main(){ float u=vQ.x, a=vQ.y*6.28318, bo=abs(cos(a)), x=cos(a); float q=abs(dot(normalize(vN),normalize(vW-uCam))), pe=lente(vW,.6,2.6);\n // riscos finos penteados ao longo do voo: três tamanhos, e cada um corta numa hora\n float n=gn(vec3(vL*.20,x*3.4,1.)), n2=gn(vec3(vL*.33,x*9.5+n,4.)), n3=gn(vec3(vL*.6,x*22.,8.)); float fi=cris(n,2.7)*.55+cris(n2,2.5)*.60+cris(n3,2.3)*.35;\n float beira=ss(.80,.99,bo), corta=u*1.30+n*.40+n2*.24-beira*.16, viv=ss(1.02,.70,corta);\n float h=.16+.34*fi+.62*beira*(1.-.55*u)+.44*exp(-u*9.)-.08*u; float al=viv*(.07+.34*fi*(1.-.3*u)+.86*beira*(1.-.35*u)+.50*exp(-u*10.)); al*=ss(0.,.16,q+beira*.3)*vQ.z*pe; al=clamp(al,0.,1.);\n vec3 c=mix(ce(h),pr(h+.08),ss(.25,.9,fi)*.55); // celeste com fio de prata\n float ve2=vQ.w*ss(.50,.80,bo)*ss(.985,.90,bo)*ss(.9,.1,u); c=mix(c,ca(h*.72+.10),clamp(ve2*1.25,0.,.94)); al=max(al,ve2*viv*.72*pe*vQ.z); // carmesim só no miolo da beirada, só na velocidade máxima\n o=vec4(c*al,al*.72); }"))));
}
{
Js.nada((String) (p5.p(this.G_1936, this.BASE_1934 + ("in vec4 iA,iB,iC; in vec2 iD; uniform float uK; out vec3 vN,vW; flat out vec3 vI; void main(){ float q=uK-iA.w,k=q/iB.w,s=iC.z*70.; vN=vW=vec3(0.); vI=vec3(k,s,iD.x); if(k<=0.||k>=1.){ " + this.FORA_1935 + " return; }\n float g=iC.y, H=max(iA.y-iD.y,0.); vec3 v=iB.xyz, p=iA.xyz; float f=1.5; p.xz+=v.xz*(1.-exp(-q*f))/f; vec3 w=vec3(v.x*exp(-q*f),0.,v.z*exp(-q*f)); float tb=g>.1?(v.y+sqrt(max(v.y*v.y+2.*g*H,0.)))/g:99.;\n if(q<tb){ p.y+=v.y*q-.5*g*q*q; w.y=v.y-g*q; } else { float e=q-tb, vb=(g*tb-v.y)*.38; p.y=iD.y+max(vb*e-.5*g*e*e,0.)+.02; w.y=vb-g*e; if(vb*e-.5*g*e*e<0.) w.y=0.; w.xz*=.6; }\n float sp=length(w); vec3 d=w/max(sp,1e-3),X,Z; if(sp<.01) d=vec3(0.,1.,0.); eixos(d,X,Z); float t=iC.x*ss(0.,.04,k)*(1.-k*k), e=1.+sp*iC.w*.16/max(iC.x*8.,.22);\n#if CAPA==1\n t*=3.; e=e*.42+.4;\n#endif\n t*=ss(.4,2.5,length(p-uCam)); vN=normalize(X*position.x+d*position.y*.3+Z*position.z); vW=p+(X*position.x+Z*position.z)*t+d*position.y*t*e; gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }"))));
}
{
Js.nada((String) (p6.p(this.G_1936, this.BASE_1934 + ("in vec3 vN,vW; flat in vec3 vI; out vec4 o; void main(){\n#if CAPA==1\n float q=abs(dot(normalize(vN),normalize(vW-uCam))), a=pow(q,2.5)*.20*(1.-vI.x); o=vec4(cor(.38,vI.z)*a,a*.3);\n#else\n o=vec4(cor(1.02-.60*vI.x,vI.z),1.);\n#endif\n }"))));
}
    }

    private void inicio3() {
{
Js.nada((String) (p7.p(this.G_1936, this.BASE_1934 + ("in vec4 iA,iB,iC; in vec2 iD; uniform float uK; out vec3 vN,vW; flat out vec3 vI; void main(){ float q=uK-iA.w,k=q/iB.w; vN=vW=vec3(0.); vI=vec3(k,iC.z,iD.x); if(k<=0.||k>=1.){ " + this.FORA_1935 + " return; } float a=iC.z*40.+q*(5.+11.*iC.w), b=iC.w*77.+q*(4.+8.*iC.z); vec3 X=vec3(cos(a),sin(a)*cos(b),sin(a)*sin(b)), Y=normalize(cross(X,vec3(sin(b),.3,cos(b)))), Z=cross(X,Y); vec3 d=vec3(.55+1.5*iC.w,.10,.35+.6*iC.z)*iC.x*ss(0.,.05,k)*(1.-k*k*k); vec3 p=iA.xyz+iB.xyz*(1.-exp(-q*iD.y))/iD.y; p.y-=iC.y*q*q*.5; d*=ss(.5,3.,length(p-uCam)); vec3 m=position; m.x+=.35*m.z*(iC.z-.5); vN=X*normal.x*.1+Y*normal.y+Z*normal.z*.2; vW=p+X*m.x*d.x+Y*m.y*d.y+Z*m.z*d.z; gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }"))));
}
{
Js.nada((String) (p8.p(this.G_1936, this.BASE_1934 + ("in vec3 vN,vW; flat in vec3 vI; out vec4 o; void main(){ vec3 n=normalize(cross(dFdx(vW),dFdy(vW))+1e-9), d=normalize(vW-uCam); vec3 r=reflect(d,n); float g=pow(abs(dot(r,normalize(vec3(-.5,.7,-.4)))),7.), f=1.-abs(dot(n,d)); float h=.30+.75*g+.30*f*f-.34*vI.x; float a=mix(.58,1.,ss(.3,.7,h))*ss(1.,.8,vI.x); o=vec4(cor(h,vI.z)*a,a*.9); }"))));
}
{
Js.nada((String) (p9.p(this.G_1936, this.BASE_1934 + ("in vec4 iA,iB; uniform float uK; out vec3 vN,vW; flat out vec3 vI; void main(){ float q=uK-iA.w,k=q/iB.y; vN=normalize(position); vW=vec3(0.); vI=vec3(k,iB.z,iB.w); if(k<=0.||k>=1.){ " + this.FORA_1935 + " return; } float r=iB.x*(.35+.65*(1.-exp(-q*28.))); r=min(r,distance(iA.xyz,uCam)*.8); vW=iA.xyz+position*r; gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }"))));
}
{
Js.nada((String) (p10.p(this.G_1936, this.BASE_1934 + ("in vec3 vN,vW; flat in vec3 vI; out vec4 o; void main(){ float q=abs(dot(normalize(vN),normalize(vW-uCam))), g=pow(1.-vI.x,2.)*vI.y, a=pow(q,3.2)*g; o=vec4(cor(.42,vI.z)*a*.9+cor(1.,vI.z)*pow(q,17.)*g,clamp(a*.7,0.,1.)); }"))));
}
{
Js.nada((String) (p11.p(this.G_1936, this.BASE_1934 + ("in vec4 iA,iB,iC; uniform float uK; out float vU,vV; flat out vec2 vI; void main(){ float q=uK-iA.w,k=q/iB.w; vI=vec2(k,iC.z); vU=position.x; vV=position.y; if(k<=0.||k>=1.){ " + this.FORA_1935 + " return; } vec3 d=normalize(iB.xyz), s=normalize(cross(d,iA.xyz-uCam)); float L=iC.x*(1.-exp(-q*40.))*(1.-k*k); vec3 p=iA.xyz+d*position.x*L+s*position.y*iC.y*pow(max(1.-abs(position.x),0.),1.6)*(1.-k); gl_Position=projectionMatrix*viewMatrix*vec4(p,1.); }"))));
}
{
Js.nada((String) (p12.p(this.G_1936, this.BASE_1934 + ("in float vU,vV; flat in vec2 vI; out vec4 o; void main(){ float a=pow(max(1.-abs(vV),0.),1.5)*pow(max(1.-abs(vU),0.),.7)*(1.-vI.x); o=vec4(cor(.5+.5*a,vI.y)*a*1.1,a*.8); }"))));
}
    }

    private void inicio4() {
{
Js.nada((String) (p13.p(this.G_1936, this.BASE_1934 + ("in vec4 iA,iB,iC; uniform float uK; out vec3 vN,vW; out vec2 vU; flat out vec4 vI; void main(){ float q=uK-iA.w,k=q/iB.w,u=position.x*6.28318,a=position.y; vI=vec4(k,iC.w*9.,iC.z,0.); vU=vec2(u,a); vN=vW=vec3(0.); if(k<=0.||k>=1.){ " + this.FORA_1935 + " return; } vec3 e=normalize(iB.xyz),X,Z; eixos(e,X,Z); float R=iC.x*(1.-pow(1.-k,3.2)), on=sin(u*4.+iC.w*6.)*cos(q*60.)*exp(-q*7.); R*=1.+.035*on+.03*gn(vec3(cos(u),sin(u),iC.w*9.)*1.7); vec3 d=X*cos(u)+Z*sin(u); float no=abs(sin(u*4.+iC.w*6.)); float r=iC.y*(1.-.5*k)*ss(0.,.3,1.-k*1.05-no*ss(.35,1.,k)*.6); vec3 n=d*cos(a)+e*sin(a); vW=iA.xyz+d*R+d*cos(a)*r*2.3+e*(sin(a)*r+on*.10*iC.x); vN=normalize(d*cos(a)*.45+e*sin(a)); gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }"))));
}
{
Js.nada((String) (p14.p(this.G_1936, this.BASE_1934 + ("in vec3 vN,vW; in vec2 vU; flat in vec4 vI; out vec4 o; void main(){ float q=abs(dot(normalize(vN),normalize(vW-uCam))), fo=.5+.5*cos(vU.y), k=vI.x; float n=gn(vec3(cos(vU.x)*5.,sin(vU.x)*5.,vI.y)); float h=.34+.50*fo*fo+.24*q-.34*k+.18*n, a=ss(0.,.4,q)*(.35+.65*fo)*lente(vW,.5,2.5); o=vec4(cor(h,vI.z)*a,a*.8); }"))));
}
{
Js.nada((String) (p15.p(this.G_1936, this.BASE_1934 + ("uniform vec3 uCe,uEi; uniform float uRa,uAb,uK,uDur,uSem,uAch; out vec3 vN,vW; out vec3 vU; void main(){ float u=position.x*6.28318,v=position.y,k=uK/uDur; vec3 X,Z; eixos(uEi,X,Z); vec2 c=vec2(cos(u),sin(u)); float n=gn(vec3(c*1.6,uSem+uK)), n2=gn(vec3(c*6.,uSem-uK*2.)); float th=v*uAb*(1.+.16*n+.07*n2); vec3 d=X*c.x+Z*c.y; float R=uRa*(1.-uAch*v*v)*(1.+.03*sin(v*26.-uK*50.)*exp(-uK*3.)); vec3 p=uCe+uEi*cos(th)*R+d*sin(th)*R; p.y=max(p.y,.05); vU=vec3(u,v,R); vN=normalize(uEi*cos(th)+d*sin(th)); vW=p; gl_Position=projectionMatrix*viewMatrix*vec4(p,1.); }"))));
}
    }

    private void inicio5() {
{
Js.nada((String) (p16.p(this.G_1936, this.BASE_1934 + ("uniform float uK,uDur,uSem,uTom,uForca,uOur; in vec3 vN,vW,vU; out vec4 o; void main(){ float k=uK/uDur,v=vU.y; vec2 c=vec2(cos(vU.x),sin(vU.x)); float q=abs(dot(normalize(vN),normalize(vW-uCam))), fr=1.-q; float an=vU.z*.35;\n // riscos que saem do meio pra fora, e cristas em roda que correm atrás deles\n float n=gn(vec3(c*(3.2),v*1.8-uK*3.+uSem)), n2=gn(vec3(c*9.5,v*2.4-uK*5.+uSem)+n*.4), n3=gn(vec3(c*23.,v*3.-uK*7.)); float fi=cris(n,2.5)*.5+cris(n2,2.3)*.6+cris(n3,2.1)*.4;\n float ro2=pow(.5+.5*sin(v*34.-uK*46.+n*2.2),5.)*exp(-uK*2.2); float rasga=v*.75+n*.42+n2*.26+k*k*.95-.1, viv=ss(.98,.78,rasga), be=exp(-abs(rasga-.86)*13.);\n float h=.20+.36*pow(fr,1.7)+.34*fi+.40*ro2*(1.-k)+.5*be+.6*exp(-uK*12.)-.16*k; float a=viv*(.035+.48*pow(fr,2.1)+.40*fi*(.3+.7*ss(0.,.45,v))+.36*ro2+.55*be)*uForca*ss(1.,.66,k)*lente(vW,.8,4.); a=clamp(a,0.,1.);\n vec3 co=mix(mix(ce(h),pr(h+.16),.55),ro(h*.86+.06),ss(.45,1.,v+n*.25)*.9); co=mix(co,so(h),uOur*clamp(be*1.2+ro2+fi*.55*ss(.3,.9,v),0.,.95)); co=mix(co,vec3(.93,.92,.90)*(.55+.55*clamp(h,0.,1.)),uTom); a*=1.-.42*uTom; o=vec4(co*a,a*mix(.58,.8,uTom)); }"))));
}
{
Js.nada((String) (p17.p(this.G_1936, this.BASE_1934 + ("uniform vec3 uCe,uEi; uniform float uRa,uFu,uAmp,uFre,uK,uDur,uSem; out vec3 vN,vW,vU; void main(){ float u=position.x*6.28318,v=position.y; vec3 X,Z; eixos(uEi,X,Z); vec3 d=X*cos(u)+Z*sin(u); float n=gn(vec3(d*1.7+uSem)), R=uRa*(1.+.10*n), r=v*R; float fz=r*uFre*6.28318-uK*62.; float en=ss(0.,.10,v)*ss(1.02,.80,v)*exp(-uK*2.6);\n float z=uFu*(1.-pow(1.-v,2.4)), dz=uFu*2.4*pow(max(1.-v,1e-4),1.4)/max(R,.01), w=uAmp*en*sin(fz), dw=uAmp*en*cos(fz)*uFre*6.28318; vec2 tg=normalize(vec2(1.,dz+dw)); vec3 p=uCe+d*r+uEi*(z+w); vN=normalize(d*-tg.y+uEi*tg.x); vW=p; vU=vec3(u,v,r); gl_Position=projectionMatrix*viewMatrix*vec4(p,1.); }"))));
}
    }

    private void inicio6() {
{
Js.nada((String) (p18.p(this.G_1936, this.BASE_1934 + ("uniform float uRa,uFre,uK,uDur,uSem,uForca; in vec3 vN,vW,vU; out vec4 o; void main(){ float k=uK/uDur,v=vU.y,r=vU.z; vec2 c=vec2(cos(vU.x),sin(vU.x)); vec3 V=normalize(uCam-vW), N=normalize(vN); float q=abs(dot(N,V)), fr=1.-q, n=gn(vec3(c*2.6,v*1.4+uSem)), n2=gn(vec3(c*8.,r*.9-uK*5.+uSem)+n);\n float fz=r*uFre*6.28318-uK*62., fo=pow(.5+.5*sin(fz+1.2+n*.9),4.), fo2=pow(.5+.5*sin(fz*2.03+n2*1.4),6.)*.35; // cada ruga pega luz de um lado só\n float ap=max(length(vec2(dFdx(fz),dFdy(fz))),1e-4); fo=mix(fo,.27,ss(1.6,3.4,ap)); fo2*=ss(1.8,.8,ap);\n float ras=v*.62+n*.34+n2*.20+k*k*1.05, viv=ss(1.,.80,ras), be=exp(-abs(ras-.84)*12.)*ss(.25,.6,v), bo=exp(-abs(v-.93+.05*n2)*22.)*(1.-k);\n float h=.16+.46*fo+.22*fo2+.30*pow(fr,2.)+.40*bo+.22*exp(-uK*18.)+.3*be-.18*k; float a=viv*(.015+.34*fo*(.25+.75*ss(0.,.5,v))+.14*fo2+.14*pow(fr,2.6)+.40*bo+.28*be)*(.45+.55*ss(0.,.12,uK))*uForca*ss(1.,.62,k)*lente(vW,.7,3.); a=clamp(a,0.,1.);\n vec3 co=mix(pr(h+.10),ce(h),.38+.34*ss(.3,1.,v)+.2*n); o=vec4(co*a,a*.62); }"))));
}
{
Js.nada((String) (p19.p(this.G_1936, this.BASE_1934 + ("uniform vec3 uCe,uEi; uniform float uRa,uAb; uniform vec4 uHit[8]; out vec3 vN,vW; out vec2 vU; void main(){ float u=position.x*6.28318,v=position.y,th=v*uAb; vec3 X,Z; eixos(uEi,X,Z); vec2 c=vec2(cos(u),sin(u)); vec3 d=X*c.x+Z*c.y; vU=c*v; float s=0.; for(int i=0;i<8;i++){ float q=uT-uHit[i].z; if(q<0.||q>1.6) continue; float e=distance(vU,uHit[i].xy); s+=uHit[i].w*sin(e*20.-q*30.)*exp(-q*3.4)*exp(-e*1.3)*ss(q*2.3+.05,q*2.3-.15,e); } vec3 p=uCe-uEi*uRa*.72+uEi*cos(th)*uRa*(1.+.045*s)+d*sin(th)*uRa; vN=normalize(uEi*cos(th)+d*sin(th)); vW=p; gl_Position=projectionMatrix*viewMatrix*vec4(p,1.); }"))));
}
    }

    private void inicio7() {
{
Js.nada((String) (p20.p(this.G_1936, this.BASE_1934 + ("uniform vec4 uHit[8]; uniform float uForca,uCheio,uOur; in vec3 vN,vW; in vec2 vU; out vec4 o; void main(){ float r=length(vU), a0=atan(vU.y,vU.x); float s=0.,pe=0.,lu=0.; for(int i=0;i<8;i++){ float q=uT-uHit[i].z; if(q<0.||q>1.6) continue; float e=distance(vU,uHit[i].xy), w=uHit[i].w*exp(-q*2.7)*exp(-e*1.1)*ss(q*2.3+.06,q*2.3-.10,e); s+=w*sin(e*20.-q*30.); pe+=uHit[i].w*exp(-pow((e-q*2.3)*7.,2.))*exp(-q*3.2); lu+=uHit[i].w*exp(-e*e*26.)*exp(-q*11.); }\n float fr=1.-abs(dot(normalize(vN),normalize(vW-uCam))), n=gn(vec3(vU*3.2,uT*.7)), n2=gn(vec3(vU*8.,uT*1.3)+n);\n // as rodas do próprio escudo, sempre vibrando de leve; o que ele guarda deixa elas mais perto e mais fortes\n float pa=pow(.5+.5*sin(r*(21.+15.*uCheio)-uT*11.+n*1.1),6.)*(.26+.62*uCheio)*ss(.05,.25,r); float cr=pow(max(s,0.),1.5);\n float h=.16+.56*cr+.55*pe+.9*lu+.30*pa+.30*pow(fr,2.)+.10*n2; float bo=ss(.90,.975,r+n*.03)*ss(1.,.985,r); h+=.35*bo;\n float al=(.025+.66*cr+.62*pe+.9*lu+.42*pa+.20*pow(fr,2.)+.36*bo)*uForca*ss(1.,.96,r)*lente(vW,.5,2.2); al=clamp(al,0.,1.); vec3 c=mix(ce(h),pr(h+.12),ss(.5,1.1,h)*.5); c=mix(c,so(h),uOur*ss(.1,.8,pa*1.4+.5*bo+cr*.6)); o=vec4(c*al,al*.5); }"))));
}
{
Js.nada((String) (p21.p(this.G_1936, this.BASE_1934 + ("uniform vec3 uCe,uEi; uniform float uRa,uCo,uK,uSem; out vec3 vN,vW; out vec3 vU; vec3 f(float u,float v){ vec3 X,Z; eixos(uEi,X,Z); vec2 c=vec2(cos(u),sin(u)); float s=pow(v,.55), n=gn(vec3(c*1.7,v*2.6-uK*9.+uSem)), n2=gn(vec3(c*5.,v*6.-uK*16.+uSem)); float R=uRa*s*(1.+(.12*n+.07*n2)*ss(.1,1.,v)); vec3 p=uCe+uEi*(-uCo*v)+(X*c.x+Z*c.y)*R; p.y=max(p.y,.06); return p; }\nvoid main(){ float u=position.x*6.28318,v=position.y; vec3 p=f(u,v), a=f(u+.03,v)-p, b=f(u,v+.02)-p; vU=vec3(u,v,0.); vN=normalize(cross(a,b)+1e-6); vW=p; gl_Position=projectionMatrix*viewMatrix*vec4(p,1.); }"))));
}
    }

    private void inicio8() {
{
Js.nada((String) (p22.p(this.G_1936, this.BASE_1934 + ("uniform float uK,uSem,uForca,uTom; in vec3 vN,vW,vU; out vec4 o; void main(){ float v=vU.y; vec2 c=vec2(cos(vU.x),sin(vU.x)); float fr=1.-abs(dot(normalize(vN),normalize(vW-uCam))); float n=gn(vec3(c*2.8,v*2.2-uK*12.+uSem)), n2=gn(vec3(c*8.,v*3.-uK*20.)+n*.4), n3=gn(vec3(c*19.,v*3.6-uK*28.)); float fi=cris(n,2.5)*.5+cris(n2,2.3)*.65+cris(n3,2.1)*.45; float ras=v+n*.34+n2*.22, viv=ss(.98,.62,ras); float bi=exp(-v*9.);\n float h=.24+.40*fi+.30*fr*fr+.55*bi+.10*(1.-v); float a=viv*(.03+.50*fi*ss(0.,.12,v)+.34*pow(fr,2.2)+.34*bi)*uForca*lente(vW,.9,3.4); a=clamp(a,0.,1.); vec3 k=mix(ce(h),pr(h+.14),.62-.3*ss(.4,1.,v)); k=mix(k,vec3(.93,.92,.90)*(.55+.55*clamp(h,0.,1.)),uTom); o=vec4(k*a,a*mix(.5,.8,uTom)); }"))));
}
{
Js.nada((String) (p23.p(this.G_1936, this.BASE_1934 + ("uniform vec3 uCe; uniform float uRa,uK,uDur,uAltu,uSem; out vec3 vN,vW; out vec3 vU; void main(){ float u=position.x*6.28318,v=position.y,k=uK/uDur; vec2 d=vec2(cos(u),sin(u)); float n=gn(vec3(d*1.4,uSem)); float R=uRa*(1.+.014*n)+(1.-v)*-.9*(1.-v)+v*v*.35; vec3 p=uCe+vec3(d.x*R,v*uAltu+.05,d.y*R); vU=vec3(u,v,R); vN=vec3(d.x,0.,d.y); vW=p; gl_Position=projectionMatrix*viewMatrix*vec4(p,1.); }"))));
}
{
Js.nada((String) (p24.p(this.G_1936, this.BASE_1934 + ("uniform float uK,uDur,uSem,uForca,uAltu,uTom; in vec3 vN,vW,vU; out vec4 o; void main(){ float k=uK/uDur; float s=vU.x*vU.z, px=8.; float ce2=floor(s*px/2.)*2./px, f=fract(s*px/2.); float y=floor(vU.y*uAltu*px)/px; vec2 d=vec2(cos(ce2/vU.z),sin(ce2/vU.z)); float n=gn(vec3(d*2.3,uSem+uK*1.5)), n2=gn(vec3(d*11.,uSem+uK*4.)), n3=gn(vec3(d*34.,uSem-uK*6.)); float H=uAltu*clamp(.20+.48*abs(n)*1.7+.52*abs(n2)+.34*abs(n3),0.,1.)*(1.-.75*k*k); if(y>H) discard; float tp=exp(-(H-y)*6.), pe=exp(-y*3.2); float h=.20+.62*tp+.42*pe*(1.-k)-.10*k; float a=(.10+.80*tp+.55*pe)*step(f,.74)*uForca*ss(1.,.7,k)*lente(vW,.8,3.5); a=clamp(a,0.,1.); o=vec4(mix(cor(h,uTom),pr(h+.1),.35*tp)*a,a*.72); }"))));
}
{
Js.nada((String) (p25.p(this.G_1936, this.BASE_1934 + ("in vec4 iA,iB; uniform float uK; out vec3 vN,vW; out vec3 vU; flat out vec2 vI; void main(){ float q=uK-iA.w,k=q/iB.x,u=position.x*6.28318,v=position.y; vI=vec2(k,iB.w*9.); vN=vW=vU=vec3(0.); if(k<=0.||k>=1.){ " + this.FORA_1935 + " return; } float H=iB.y*(1.-pow(1.-min(k*2.2,1.),3.)), R=iB.z*(1.-.18*v)*(.5+.5*ss(0.,.12,k))*ss(1.,.72,k)\n#if CAPA==1\n *1.9\n#endif\n ; vec2 d=vec2(cos(u),sin(u)); R*=1.+.10*gn(vec3(d*1.4,v*3.-uK*2.+iB.w*9.)); vec3 p=iA.xyz+vec3(d.x*R,v*H,d.y*R); vU=vec3(u,v*H,H); vN=vec3(d.x,0.,d.y); vW=p; gl_Position=projectionMatrix*viewMatrix*vec4(p,1.); }"))));
}
    }

    private void inicio9() {
{
Js.nada((String) (p26.p(this.G_1936, this.BASE_1934 + ("uniform float uK; in vec3 vN,vW,vU; flat in vec2 vI; out vec4 o; void main(){ vec3 d=vW-uCam; float q=abs(dot(normalize(vN.xz),normalize(d.xz))), y=vU.y, v=y/max(vU.z,.01), k=vI.x; float al=ss(0.,.12,v)*pow(1.-v,1.2)*ss(1.,.7,k)*ss(0.,.08,k);\n#if CAPA==1\n float a=pow(q,2.6)*.26*al; o=vec4(so(.38)*a,a*.3);\n#else\n // fatias: cada uma com altura e vão sorteados, subindo\n float s=y*1.5-uK*5.2, c=floor(s), f=s-c, g=h1(vec3(c,vI.y,3.)); float fa=ss(0.,.10,f)*ss(.45+.5*g,.35+.5*g,f); float n=gn(vec3(cos(vU.x)*2.,sin(vU.x)*2.,y*1.2-uK*7.+vI.y)); float ve3=cris(gn(vec3(cos(vU.x)*3.4,sin(vU.x)*3.4,y*.30-uK*2.6+vI.y)),2.4); float h=.26+.42*q*q+.16*fa+.34*ve3+.16*n-.20*v, a=(.26+.20*fa*(1.-.5*v)+.42*ve3+.22*q*q)*ss(0.,.6,q)*al; a=clamp(a*1.15,0.,1.); o=vec4(mix(so(h),ro(h),ss(.55,1.,v)*.35)*a,a*.72);\n#endif\n }"))));
}
{
Js.nada((String) (p27.p(this.G_1936, this.BASE_1934 + ("in vec4 iA,iB; uniform float uK; uniform vec3 uGe[4]; out vec3 vN,vW; out vec2 vU; flat out vec2 vI; void main(){ float q=uK-iA.w,k=q/iB.z; vI=vec2(k,iB.x); vU=position.xy; vN=vW=vec3(0.); if(k<=0.||k>=1.){ " + this.FORA_1935 + " return; } vec3 c=uGe[int(iA.x+.5)]; float ab=ss(0.,.05,k)*ss(1.,.94,k), a=iB.x+uT*.9, w=position.x*.50*ab; float R=iB.w*(1.+.35*(1.-ab)); float an=a+w; vec3 d=vec3(cos(an),0.,sin(an)); vec3 p=c+d*R+vec3(0.,iB.y+position.y*.56*ab+.16*position.x+.05*sin(uT*2.+iB.x*3.),0.); vN=normalize(d+vec3(0.,.25*position.y,0.)); vW=p; gl_Position=projectionMatrix*viewMatrix*vec4(p,1.); }"))));
}
{
Js.nada((String) (p28.p(this.G_1936, this.BASE_1934 + ("in vec3 vN,vW; in vec2 vU; flat in vec2 vI; out vec4 o; void main(){ vec2 p=vU; p.x+=.22*p.y*p.y; vec2 b=abs(p); float d=max(b.x-.78,max(b.y-.86,b.x*.62+b.y-1.12)); if(d>0.) discard; float fr=1.-abs(dot(normalize(vN),normalize(vW-uCam))); float be=exp(d*15.), n=gn(vec3(vU*2.2+vI.y*3.,uT*.8)); float pas=exp(-abs(vU.y+1.3-mod(uT*1.3+vI.y,3.2))*5.); float h=.24+.52*be+.34*pas+.16*n+.15*fr, a=(.10+.66*be+.34*pas+.16*fr)*lente(vW,.7,2.2); o=vec4(so(h)*a,a*.6); }"))));
}
    }

    private void inicio10() {
{
Js.nada((String) (p29.p(this.G_1936, this.BASE_1934 + ("in vec4 iA,iB; uniform float uK,uFimG; uniform vec3 uGe[4]; out vec3 vN,vW; flat out vec2 vI; void main(){ float q=uK-iA.w; vN=vW=vec3(0.); vI=vec2(1.,0.); if(q<=0.){ " + this.FORA_1935 + " return; } float c=floor(q/iB.x), k=q/iB.x-c; if(iA.w+c*iB.x>uFimG){ " + this.FORA_1935 + " return; } float s=h1(vec3(c,iB.w*50.,iA.y)); vI=vec2(k,s); float a=iA.y+s*6.28+q*.8, R=iA.z*(.75+.6*s)*(1.-.35*k); vec3 p=uGe[int(iA.x+.5)]+vec3(cos(a)*R,iB.y*k*(.7+.6*s)+.05,sin(a)*R); float g=uT*(2.+3.*s)+s*40.; vec3 X=vec3(cos(g),0.,sin(g)),Z=vec3(-sin(g),0.,cos(g)); float t=iB.z*(.5+s)*ss(0.,.12,k)*ss(1.,.35,k)*ss(.4,2.,length(p-uCam)); vN=normalize(X*position.x+vec3(0.,position.y*.5,0.)+Z*position.z); vW=p+(X*position.x+Z*position.z*.35+vec3(0.,position.y*2.1,0.))*t; gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }"))));
}
{
Js.nada((String) (p30.p(this.G_1936, this.BASE_1934 + ("in vec3 vN,vW; flat in vec2 vI; out vec4 o; void main(){ vec3 n=normalize(cross(dFdx(vW),dFdy(vW))+1e-9); o=vec4(so(.95-.45*vI.x+.25*abs(n.x)),1.); }"))));
}
{
Js.nada((String) (p31.p(this.G_1936, this.BASE_1934 + ("uniform vec3 uCe,uEi; uniform float uRa; out vec3 vN,vW,vO; void main(){ vO=position; vec3 X,Z; eixos(uEi,X,Z); float n=gn(position*1.9+vec3(0.,0.,uT*6.)); float tr=position.z<0.?1.+2.6*position.z*position.z:1.; vec3 q=position*(1.+.16*n); vec3 p=uCe+(X*q.x+Z*q.y+uEi*q.z*tr)*uRa\n#if CAPA==1\n *1.9\n#endif\n ; vN=normalize(X*position.x+Z*position.y+uEi*position.z*.5); vW=p; gl_Position=projectionMatrix*viewMatrix*vec4(p,1.); }"))));
}
{
Js.nada((String) (p32.p(this.G_1936, this.BASE_1934 + ("in vec3 vN,vW,vO; out vec4 o; void main(){ float q=abs(dot(normalize(vN),normalize(vW-uCam)));\n#if CAPA==1\n float a=pow(q,2.8)*.30; o=vec4(ve(.36)*a,a*.3);\n#else\n float n=gn(vO*2.1+vec3(0.,0.,uT*5.)); float h=.32+.60*q*q+.3*cris(n,2.5); float a=ss(0.,.4,q); o=vec4(ve(h)*a,a*.9);\n#endif\n }"))));
}
{
Js.nada((String) (p33.p(this.G_1936, "in vec3 aC; in float aE,aK; uniform float uAbre; out vec3 vC,vW,vN,vL; out float vE; void main(){ vC=aC; vE=aE; vL=position; vec3 p=position; if(aK<50.){ float a=aK+uAbre*.55, c=cos(uAbre*.55), s=sin(uAbre*.55); p.xy=mat2(c,s,-s,c)*p.xy+vec2(cos(a),sin(a))*uAbre*5.5; p.z+=uAbre*(1.-mod(floor(aK/.7853+.1),2.)*1.1); } vec4 w=modelMatrix*vec4(p,1.); vW=w.xyz; vN=normalize(mat3(modelMatrix)*normal); gl_Position=projectionMatrix*viewMatrix*w; }")));
}
    }

    private void inicio11() {
{
Js.nada((String) (p34.p(this.G_1936, (this.BASE_1934 + this.m_fx.LUZ_507) + ("uniform float uCarga,uSol,uAbre; in vec3 vC,vW,vN,vL; in float vE; out vec4 o; void main(){ vec3 n=normalize(vN), d=normalize(vW-uCam); float face=.72+.26*n.y+.06*abs(n.z); vec3 c=ilumina(vC,vW,n,face,1.,.25); c+=vC*(.40*uDark)*face; vec3 r=reflect(d,n); vec3 p=floor(vL)+.5; float a=atan(p.y,p.x), bri=pow(max(1.-abs(sin(a*2.+r.x*2.4+r.y*1.6)),0.),6.)*ss(3.,7.,length(p.xy)); c+=vC*bri*.55*(1.-.5*uNoite)+vC*pow(max(dot(r,normalize(vec3(-.5,.7,-.4))),0.),12.)*.8; float pu=.5+.5*sin(length(p.xy)*1.1-uT*9.); if(vE>.01){ float h=.26+.50*uCarga+.16*pu*uCarga; c=mix(c,mix(ce(h),so(h),uSol),vE*(.55+.45*uCarga)); } o=vec4(neblina(c,vW,.25),1.); }"))));
}
{
Js.nada((String) (p35.p(this.G_1936, (((String) (Js.texto((String) (Js.texto(this.BASE_1934, "slice", new Object[]{(Object) (Js.n(Js.texto(this.BASE_1934, "indexOf", new Object[]{"// celeste"})))})), "replace", new Object[]{"float lente(", "float lenteC("}))) + this.m_fx.RUIDO_508) + ("uniform vec4 uCe;\nfloat fbq(vec3 p){ return .5+gn(p)*.46+gn(p*2.1+3.)*.27+gn(p*4.4+7.)*.15; }"))));
}
{
Js.nada((String) (p36.p(this.G_1936, "s=azul(d); if(d.y>.012) s=mix(s,vec3(1.),bloco(plano(d,104.))*some(d,104.)); s=mix(s,vec3(1.,.97,.82),solQ(d));\nif(uDark>.003){ float y=max(d.y,0.); vec3 f=mix(vec3(.16,.24,.46),vec3(.020,.045,.17),ss(0.,.55,y)); f+=vec3(.55,.34,.10)*exp(-y*11.)*.55;\n if(d.y>.012){ float al=(120.-uCam.y)/d.y; vec2 w=uCam.xz+d.xz*al, v=w-uCe.xy; float L=length(v), lon=ss(1200.,300.,al), an=atan(v.y,v.x); vec2 u=v/max(L,1.);\n  float n=fbq(vec3(w*.0065,uT*.02)), n2=fbq(vec3(w*.021,uT*.04+5.)); float fase=L*.105-uT*.55+(n-.5)*7.; float on=.5+.5*sin(fase), on2=.5+.5*sin(fase+.9); // segunda amostra pro lado da luz\n  float ab=ss(uCe.z,uCe.z-60.,L+(n-.5)*60.); float den=mix(ss(.42,.60,n*.55+n2*.45),ss(.34,.72,on*.62+n2*.55-.12),ab)*lon; float olho=ss(10.,26.,L+(n2-.5)*16.); den*=mix(1.,olho,ab);\n  float tom=clamp(.5+(on-on2)*1.1+(n2-.5)*1.3,0.,1.); tom=mix(floor(tom*4.+.5)/4.,tom,.4); vec3 cn=mix(vec3(.055,.085,.20),vec3(.34,.42,.62),tom);\n  float pe=exp(-L/130.)*uCe.w, cr=exp(-abs(L-uCe.z)*.05)*uCe.w; cn+=so(.42)*pe*(.25+.85*(1.-tom))*.8+so(.60)*cr*.5*tom; f=mix(f,cn,den*.95); f+=so(.5)*pe*(1.-olho)*.55*ab; }\n f=mix(f,uFogE*mix(1.,.6,uNoite),ss(.10,.0,d.y)*.85); s=mix(s,f*mix(1.,.62,uNoite),ss(0.,1.,uDark*1.25)); } s+=brilho(d);")));
}
{
this.MAT__1937 = "vec3 terra(vec3 b,vec3 n,vec3 w){ vec3 c=b*mix(vec3(1.),uAmb*1.05,uDark)*mix(vec3(1.),vec3(.17,.20,.28),uNoite); vec3 L=uBola-w; c+=(b*.9+.10)*uCorL*uLuz*(.25+.75*max(dot(n,normalize(L)),0.))/(1.+2.6*dot(L,L)/(uAlc*uAlc)); return c; }";
}
    }

    private void inicio12() {
{
Js.nada((String) (p37.p(this.G_1936, this.BASE_1934 + ("in vec4 iA,iB,iC; uniform float uK; out vec3 vN,vW,vO; out vec2 vI; void main(){ float q=uK-iA.w,k=q/iB.w; vI=vec2(k,iC.y*17.); vN=vW=vO=vec3(0.); if(k<=0.||k>=1.){ " + this.FORA_1935 + " return; } vec3 n=position; float s=iC.y*17., g=gn(n*1.35+s-vec3(0.,k*.9,0.))*.42+gn(n*2.9+s*1.7)*.16; vec3 e=vec3(.16,0.,0.), gr=vec3(gn((n+e.xyy)*1.35+s),gn((n+e.yxy)*1.35+s),gn((n+e.yyx)*1.35+s))-gn(n*1.35+s); float R=iC.x*(.3+.7*(1.-exp(-k*5.)))*(1.+.5*k)*ss(1.,.4,k)*ss(2.2,7.,length(iA.xyz-uCam)); vec3 p=iA.xyz+iB.xyz*(1.-exp(-q*3.))/3.+vec3(0.,.45*q,0.)+n*(1.+g)*R*vec3(1.+.3*sin(s),.75,1.+.3*cos(s*1.3)); p.y=max(p.y,iA.y); vN=normalize(n-gr*2.6); vO=n; vW=p; gl_Position=projectionMatrix*viewMatrix*vec4(p,1.); }"))));
}
{
Js.nada((String) (p38.p(this.G_1936, ((this.BASE_1934 + this.m_fx.LUZ_507) + this.MAT__1937) + ("in vec3 vN,vW,vO; in vec2 vI; out vec4 o; void main(){ float z=gn(vO*2.1+vI.y*2.)*.8+gn(vO*4.8+vI.y)*.4; if(z+1.75-1.75*pow(clamp(vI.x,0.,1.),2.2)<.1) discard; vec3 n=normalize(vN); float l=ss(-.5,.7,dot(n,normalize(vec3(-.4,.85,-.3)))+z*.24); l=mix(floor(l*3.+.5)/3.,l,.35); o=vec4(neblina(terra(mix(vec3(.46,.41,.35),vec3(.80,.74,.65),l),n,vW),vW,.25),1.); }"))));
}
{
Js.nada((String) (p39.p(this.G_1936, this.BASE_1934 + ("in vec4 iA,iB,iC; uniform float uK; out vec3 vN,vW; out float vI; void main(){ float q=uK-iA.w,k=q/iB.w; vI=iC.y; vN=vW=vec3(0.); if(k<=0.||k>=1.){ " + this.FORA_1935 + " return; } float a=iC.y*40.+q*(4.+9.*iC.z), b=iC.z*77.+q*(3.+6.*iC.w); vec3 X=vec3(cos(a),sin(a)*cos(b),sin(a)*sin(b)), Y=normalize(cross(X,vec3(sin(b),.3,cos(b)))), Z=cross(X,Y); vec3 d=vec3(.7+.9*iC.w,.35+.3*iC.y,.5+.4*iC.z)*iC.x*ss(1.,.7,k); vec3 p=iA.xyz+iB.xyz*(1.-exp(-q*.8))/.8; p.y-=11.*q*q; p.y=max(p.y,iA.y+.04); p+=X*position.x*d.x+Y*position.y*d.y+Z*position.z*d.z; vN=X*normal.x+Y*normal.y+Z*normal.z; vW=p; gl_Position=projectionMatrix*viewMatrix*vec4(p,1.); }"))));
}
{
Js.nada((String) (p40.p(this.G_1936, ((this.BASE_1934 + this.m_fx.LUZ_507) + this.MAT__1937) + ("in vec3 vN,vW; in float vI; out vec4 o; void main(){ vec3 n=normalize(vN); o=vec4(neblina(terra(mix(vec3(.62,.44,.24),vec3(.40,.38,.37),step(.6,vI))*(.72+.28*n.y),n,vW),vW,.25),1.); }"))));
}
    }
}
