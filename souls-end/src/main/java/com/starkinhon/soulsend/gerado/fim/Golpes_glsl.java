// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.fim;

import com.starkinhon.poderes.teatro.*;

@SuppressWarnings({"unused", "RedundantCast", "unchecked"})
public final class Golpes_glsl {
    Fx m_fx;
    private static final Ps p1 = new Ps("runaV");
    private static final Ps p2 = new Ps("runaF");
    private static final Ps p3 = new Ps("raioV");
    private static final Ps p4 = new Ps("raioF");
    private static final Ps p5 = new Ps("feixeV");
    private static final Ps p6 = new Ps("feixeF");
    private static final Ps p7 = new Ps("tintaV");
    private static final Ps p8 = new Ps("tintaF");
    private static final Ps p9 = new Ps("heliceV");
    private static final Ps p10 = new Ps("heliceF");
    private static final Ps p11 = new Ps("soltaV");
    private static final Ps p12 = new Ps("soltaF");
    private static final Ps p13 = new Ps("centV");
    private static final Ps p14 = new Ps("centF");
    private static final Ps p15 = new Ps("clarV");
    private static final Ps p16 = new Ps("clarF");
    private static final Ps p17 = new Ps("ceuD");
    private static final Ps p18 = new Ps("ceu");
    private static final Ps p19 = new Ps("BASE");
    private static final Ps p20 = new Ps("FORA");

    String BASE_1192;
    String FORA_1193;
    Jo G_1194;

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
    }


    private void inicio0() {
{
this.BASE_1192 = (this.m_fx.COMUM_740 + this.m_fx.RUIDO_742) + ("\n// verde do Fim: fundo quase preto, verde escuro, neon, claro e miolo quase branco (acima de 1 é o que brilha)\nvec3 en(float h){ vec3 k=mix(vec3(.002,.035,.006),vec3(.008,.30,.022),ss(0.,.22,h)); k=mix(k,vec3(.045,.90,.055),ss(.20,.44,h)); k=mix(k,vec3(.40,1.42,.30),ss(.42,.68,h)); return mix(k,vec3(1.55,2.10,1.20),ss(.68,1.,h)); }\nconst vec3 TINTA=vec3(.0015,.006,.003);\nvec3 h33(vec3 p){ return vec3(h1(p),h1(p+17.3),h1(p+41.9)); }\nvoid eixos(vec3 n, out vec3 x, out vec3 z){ x=normalize(cross(abs(n.y)>.93?vec3(0.,0.,1.):vec3(0.,1.,0.),n)); z=cross(x,n); }\nfloat meio(vec3 n, vec3 w, vec3 e){ vec3 rd=normalize(w-uCam), q=rd-e*dot(rd,e), m=normalize(n-e*dot(n,e)+1e-5); return abs(dot(m,q/max(length(q),1e-4))); } // 1 no meio do tubo, 0 na beirada\nfloat fim(vec3 w, vec3 e){ return 1.-ss(.90,.999,abs(dot(normalize(w-uCam),normalize(e)))); } // tubo olhado de ponta: some\n");
this.FORA_1193 = "gl_Position=vec4(2.,2.,2.,1.);";
}
{
this.G_1194 = new Jo();
}
{
Js.nada((String) (p1.p(this.G_1194, this.BASE_1192 + ("uniform vec3 uO,uX,uY; uniform float uRa,uLado,uGross,uHalo; uniform vec4 uGi,uZ; out vec2 vP; out vec3 vW; flat out ivec2 vI;\nvoid main(){ int i=gl_InstanceID; if(i>0&&uLado<0.) i=17-i; int c=i==0?-1:(i-1)/4, f=i==0?0:(i-1)-c*4; vP=position.xy*(i==0&&uHalo>0.?1.9:1.04); vI=ivec2(c,uLado>0.?3-f:f); float a=c<0?0.:uGi[c], s=sin(a), k=cos(a); vec2 r=vec2(vP.x*k-vP.y*s,vP.x*s+vP.y*k); float z=c<0?-.012:uZ[c]+float(f)*uGross; vW=uO+(uX*r.x+uY*r.y+normalize(cross(uX,uY))*z)*uRa; gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }"))));
}
    }

    private void inicio1() {
{
Js.nada((String) (p2.p(this.G_1194, this.BASE_1192 + ("uniform sampler2D uRuna; uniform vec4 uAb; uniform float uMo,uForca,uPulso,uVeu,uPts,uSem,uRa,uPerto,uGlow,uHalo; in vec2 vP; in vec3 vW; flat in ivec2 vI; out vec4 o;\nvoid main(){ float N=float(textureSize(uRuna,0).x); vec2 uv=(vP*.5+.5)*N; vec2 gx=dFdx(uv), gy=dFdy(uv); float px=clamp(max(length(gx),length(gy)),1e-4,64.); float r=length(vP); o=vec4(0.); if(r>1.035&&!(vI.x<0&&uHalo>0.)) return;\n vec2 q=(floor(uv)+.5)/N*2.-1.; float rq=length(q); int c=max(vI.x,0); float perto=mix(1.,ss(.5,2.6,length(vW-uCam)),uPerto);\n // morte: uma frente sai do meio; atrás dela o verde vira tinta, a tinta entorta como na água e vai rareando\n float n1=gn(vec3(q*2.1,uSem)), n2=gn(vec3(q*5.3,uSem+4.)), fr=uMo*1.9-rq*.55-.12+n1*.10, kt=uMo<=0.?0.:ss(0.,.10,fr), ve=uMo<=0.?0.:clamp((fr-.16)/1.05,0.,1.);\n vec2 cu=vec2(gn(vec3(vP*1.7+9.,uSem+ve*.9)),gn(vec3(vP*1.7+31.,uSem+ve*.9)))*.20+vec2(gn(vec3(vP*4.3,uSem+ve*1.3)),gn(vec3(vP*4.3+17.,uSem+ve*1.3)))*.055; vec2 uw=uv+cu*ve*(.25+ve)*N*.5;\n float ab=uAb[c]; float an=atan(q.y,q.x)/6.28318;\n // a linha se escreve: de cada ponta da estrela pros lados no aro, da ponta pro meio na estrela\n float od=vI.x==1?clamp(1.-rq*1.15,0.,1.):abs(fract(an*uPts-.25*uPts)-.5)*2.; od=od*.86+.10*(n2*.5+.5); float nas=ab*1.15-od, viv=ss(0.,.03,nas), novo=ab<1.?exp(-max(nas,0.)*9.)*viv:0.;\n // runa no nível da do canhão em qualquer fundo: um véu verde dentro do disco segura a luz do dia, e o brilho vaza pra fora da beirada\n if(uGlow>.5&&vI.x<0&&uHalo>0.){ float D=ss(1.,.95,r), fo=exp(-max(r-.96,0.)*5.5)*ss(1.85,1.25,r), vv=ss(0.,.8,uAb.x)*(1.-ss(0.,.55,uMo))*uHalo, e=min(uForca,1.6)*(.92+.08*n1); o=vec4((mix(vec3(.05,.95,.07)*fo*.50,vec3(.004,.15,.018)+vec3(.02,.30,.03)*pow(min(r,1.),4.),D))*e,mix(fo*.42,.66+.10*n2,D))*vv*perto; return; }\n if(uGlow>.5&&(vI.x<0||vI.y>0)) return; // só luz: sem chapa e sem as fatias escuras de baixo\n if(vI.x<0){ float fx=ss(.770,.776,rq)*ss(.950,.944,rq); float a=(fx*.62+.34*ss(.0,.5,rq)*(.75+.5*n1)+.10)*uVeu*viv*ss(1.0,.97,r); a*=1.-.35*kt; a*=1.-ss(-.25,.55,ve*2.2-.7+n2*.5+n1*.5); o=vec4(mix(vec3(.001,.022,.005)+vec3(.0,.075,.010)*fx*(.7+.6*n2),TINTA,kt)*a,a)*perto; return; }\n vec2 g=uw-.5, i=floor(g), f=clamp((g-i-.5)/min(px,1.)+.5,0.,1.); vec4 tn=textureGrad(uRuna,(i+.5+f)/N,gx/N,gy/N), tl=textureGrad(uRuna,uw/N,gx/N,gy/N); float d=(tn[c]*2.-1.)*14., l=(tl[c]*2.-1.)*14.; float aa=.22+.6*max(px-.6,0.);\n float mi=ss(aa,-aa,d+.05), bo=ss(aa,-aa,d-1.05), es=ss(aa,-aa,d-2.05); float miA=1./(1.+max(px-1.,0.)*.5);\n if(vI.y>0){ float a=bo*viv*(1.-.25*float(vI.y))*ss(.9,.3,ve); a*=step(0.,n2*.6+.45-ve*1.5); o=vec4(mix(en(.16+.08*(3.-float(vI.y))),TINTA,kt)*a,a)*perto; return; }\n float pu=exp(-pow((rq-uPulso)*6.5,2.)), E=uForca*(1.+.55*pu)+1.2*novo;\n vec3 cor=en(.20)*es; cor=mix(cor,en(.50+.06*pu),bo); cor=mix(cor,en(.84+.10*pu+.1*novo),mi*miA); cor*=mix(.55,1.,clamp(E,0.,1.))*max(E,.0)/max(1.,1.); float so=exp(-max(l,0.)*.30)*ss(13.5,7.,l); vec3 br=en(.34)*exp(-max(l,0.)*.42)*ss(13.,6.,l)*(.42+.5*pu+novo)*E;\n float a=max(max(es*.94,so*.50*uVeu),0.); cor=mix(br,cor,es);\n if(uGlow>.5){ float e=min(E,1.5), gp=uHalo>0.?max(px*.8,1.):1., lp=l/gp; if(uHalo>0.) mi=max(mi,ss(aa,-aa,d-.42*max(px-1.,0.))); miA=mix(miA,1.,step(.01,uHalo)*.85); float h=(exp(-max(lp,0.)*.62)*(uHalo>0.?.42:.20)+exp(-max(lp,0.)*.24)*(uHalo>0.?.10:.03))*ss(13.8,5.,l)*e; cor=mix(en(.44)*h,mix(en(.52+.05*pu),en(.80+.07*step(.01,uHalo)+.10*pu),mi*miA)*mix(.80,1.,clamp(e-.5,0.,1.)),bo); a=mix(h*.75,1.,bo); // runa do chão: traço claro e brilho verde em volta, nada escuro\n  float so2=1.-ss(-.05,.30,ve*1.5-.35-n2*.5-n1*.3), fo=exp(-abs(fr-.03)*14.)*step(1e-4,uMo); o=vec4((cor+en(.60)*bo*fo*.5)*viv*so2,a*viv*so2)*perto; return; } // no fim ela se apaga comendo do meio pra fora, sem virar tinta\n // tinta: preto fechado no traço e a sombra dele em volta (o brilho preto)\n float some=ss(-.10,.14,n2*.62+n1*.35+.55-ve*1.45); vec3 ct=TINTA; float at=max(bo,so*.80)*some; float fio=exp(-abs(fr-.03)*22.)*step(1e-4,uMo);\n cor=mix(cor,ct*at,kt)+en(.72)*bo*fio*.9; a=mix(a,at,kt); o=vec4(cor*viv,a*viv)*perto; }"))));
}
    }

    private void inicio2() {
{
Js.nada((String) (p3.p(this.G_1194, this.BASE_1192 + ("in vec4 iP,iA,iB,iN; flat out vec2 vA,vB,vO,vN; flat out vec3 vG; flat out vec4 vI; out vec2 vS; out vec3 vW;\nvec2 tela(vec3 p, vec2 e, vec4 alt){ vec4 c=projectionMatrix*viewMatrix*vec4(p,1.); if(c.w<.12) c=alt; return c.xy/c.w*e; }\nvoid main(){ vec4 a=projectionMatrix*viewMatrix*vec4(iA.xyz,1.), b=projectionMatrix*viewMatrix*vec4(iB.xyz,1.); if(iN.w<=0.||(a.w<.12&&b.w<.12)){ " + this.FORA_1193 + " return; }\n if(a.w<.12) a=mix(a,b,(.12-a.w)/(b.w-a.w)); if(b.w<.12) b=mix(b,a,(.12-b.w)/(a.w-b.w));\n float esc=abs(projectionMatrix[1][1]); vec2 e=vec2(esc/abs(projectionMatrix[0][0]),1.); vA=a.xy/a.w*e; vB=b.xy/b.w*e; vO=tela(iP.xyz,e,a); vN=tela(iN.xyz,e,b);\n float ga=iP.w*esc/a.w*.5, gb=iP.w*esc/b.w*.5; vec2 m=vec2(.0015,.015); vG=vec3(clamp(ga,m.x,m.y),clamp(gb,m.x,m.y),fract(iP.w*71.3+iA.x*3.7+iA.y*5.1)); vI=vec4(iA.w,iB.w,iN.w,0.);\n vec2 d=vB-vA; float L=length(d); d=L>1e-5?d/L:vec2(1.,0.); vec2 n=vec2(-d.y,d.x); float H=max(vG.x,vG.y)*15., u=position.x; vS=mix(vA,vB,u*.5+.5)+d*u*H+n*position.y*H; vec4 c=u<0.?a:b; vW=u<0.?iA.xyz:iB.xyz; gl_Position=vec4(vS/e,c.z/c.w,1.); }"))));
}
{
Js.nada((String) (p4.p(this.G_1194, this.BASE_1192 + ("uniform float uPe; flat in vec2 vA,vB,vO,vN; flat in vec3 vG; flat in vec4 vI; in vec2 vS; in vec3 vW; out vec4 o;\nfloat seg(vec2 p, vec2 a, vec2 b){ vec2 d=b-a; return length(p-a-d*clamp(dot(p-a,d)/max(dot(d,d),1e-10),0.,1.)); }\nvoid main(){ vec2 d=vB-vA; float L=max(length(d),1e-5); d/=L; vec2 n=vec2(-d.y,d.x); float eu=seg(vS,vA,vB); o=vec4(0.); if(seg(vS,vO,vA)<eu-1e-6||seg(vS,vB,vN)<eu-1e-6) return;\n float u=clamp(dot(vS-vA,d)/L,0.,1.), g=mix(vG.x,vG.y,u), w=mix(vI.x,vI.y,u); vec2 q=vec2(dot(vS-vA,d),dot(vS-vA,n))/g; vec2 k=floor(q+vec2(0.,.5*step(.9,w)))+.5-vec2(0.,.5*step(.9,w)); // o pixel do raio acompanha o trecho, como desenho em pixel\n float dq=seg(vA+(d*k.x+n*k.y)*g,vA,vB)/g, ds=eu/g, f=vI.z; float mi=step(dq,w+.02), co=step(dq,w+1.05), be=step(dq,w+2.05);\n float pe=ss(.8,4.5,length(vW-uCam)*uPe); float ha=(exp(-max(ds-w,0.)*.34)*.62+exp(-max(ds-w,0.)*.95)*.5)*ss(14.,5.,ds)*min(f,1.3); vec3 c=en(.40)*ha*.80; float a=ha*.55;\n if(be>.5){ c=mix(en(.36),en(.56+.10*min(f,1.5)),co); c=mix(c,en(1.)*(.75+.45*f),mi*step(.01,w)); a=mix(.45,1.,co); c*=a; }\n o=vec4(c,a)*pe*ss(0.,.12,f); }"))));
}
    }

    private void inicio3() {
{
Js.nada((String) (p5.p(this.G_1194, this.BASE_1192 + ("uniform vec3 uDe,uAte,uMeio; out vec3 vE; uniform float uRaio,uCab,uRab,uK,uFino,uBoca; out vec3 vN,vW; out vec2 vQ; void main(){ vec3 e=uAte-uDe; float L=length(e); vec3 d=e/L,x,y; eixos(d,x,y); float a=position.y, c=min(uCab,L), z=mix(uRab,c,position.x); float w=gn(vec3(z*.30-uK*26.,cos(a)*.6,sin(a)*.6));\n float r=uRaio*(uBoca+(1.-uBoca)*(1.-exp(-z*.22)))*(1.+.13*w)*(1.+.55*exp(-uK*22.)); float cb=clamp((z-c+uRaio*3.)/(uRaio*3.),0.,1.); r*=sqrt(max(1.-cb*cb,0.)); r*=uRab>.01?ss(0.,14.,z-uRab):ss(-.02,.35,z); r*=uFino;\n#if CAPA==0\n r*=.50;\n#elif CAPA==2\n r=r*1.9;\n#endif\n vec3 ce=uDe+d*z; vE=d;\n#ifdef CURVO\n // teleguiado: sai reto da runa e dobra até o alvo\n { float u=z/L, m=1.-u; ce=uDe*m*m+uMeio*2.*m*u+uAte*u*u; vE=normalize((uMeio-uDe)*m+(uAte-uMeio)*u); x=normalize(cross(uMeio-uDe,uAte-uMeio)+cross(d,vec3(.31,.2,.93))*.02); x=normalize(x-vE*dot(x,vE)); y=cross(vE,x); }\n#endif\n r=min(r,max(.02,distance(ce,uCam)*.55)); vN=x*cos(a)+y*sin(a); vQ=vec2(z,a); vW=ce+vN*r; gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }"))));
}
{
Js.nada((String) (p6.p(this.G_1194, this.BASE_1192 + ("in vec3 vE; uniform vec3 uDe,uAte; uniform float uK,uForca,uRaio; in vec3 vN,vW; in vec2 vQ; out vec4 o; void main(){ vec3 e=normalize(vE); float q=meio(vN,vW,e), pt=mix(.55,1.,fim(vW,e))*ss(.3,1.6,length(vW-uCam));\n#if CAPA==2\n float h=pow(q,2.6)*.34*uForca*pt; o=vec4(en(.36)*h,h*.42); return;\n#else\n float T=7., az=40.; float z=(floor(vQ.x*T)+.5)/T, a=(floor(vQ.y/6.28318*az)+.5)/az*6.28318; vec2 c=vec2(cos(a),sin(a)); // pixel da casca\n float f=gn(vec3(z*.13-uK*15.,c*1.7)), f2=gn(vec3(z*.30-uK*27.,c*3.9)+f), ve=pow(max(1.-abs(f)*3.2,0.),2.)*.8+pow(max(1.-abs(f2)*2.8,0.),3.)*.7; float h,al;\n#if CAPA==0\n h=.60+.55*pow(q,1.3)+.22*f+.18*ve; al=ss(.0,.22,q);\n#else\n h=.13+.30*q+.46*ve; al=ss(0.,.26,q)*(.80+.2*f)+.5*ve*ss(.02,.3,q);\n // o preto entra no feixe: fitas de tinta que correm torcidas por dentro\n float ne=gn(vec3(z*.075-uK*7.,c*1.15+vec2(3.,7.))); float pr=ss(.20,.34,ne)*ss(.05,.35,q); h=mix(h,0.,pr); al=mix(al,.88,pr);\n#endif\n h=floor(h*9.+.5)/9.; al=clamp(al,0.,1.)*uForca*pt; o=vec4(en(h)*al,al*.92);\n#endif\n }"))));
}
    }

    private void inicio4() {
{
Js.nada((String) (p7.p(this.G_1194, this.BASE_1192 + ("in vec4 iA,iB,iC; uniform float uK; out vec3 vN,vW,vE; out vec2 vU; flat out vec3 vI; void main(){ float q=uK-iA.w, k=q/iC.z, u=position.x, a=position.y, s=iC.w*61.; vU=vec2(u,a); vN=vW=vE=vec3(0.); vI=vec3(k,s,q); if(k<=0.||k>=1.){ " + this.FORA_1193 + " return; }\n float cr=1.-pow(1.-clamp(k*2.4,0.,1.),2.6), L=iB.w*(.15+.85*cr); vec3 d=normalize(iB.xyz),X,Z; eixos(d,X,Z); float g=s*1.7; vec3 S=X*cos(g)+Z*sin(g), F=cross(d,S);\n // anda somando o rumo: a curva aperta cada vez mais pra ponta, e aperta mais com a idade\n vec3 p=iA.xyz; vec3 t=d; const int NP=18; float tot=u*float(NP); for(int i=0;i<NP;i++){ float w=clamp(tot-float(i),0.,1.); if(w<=0.) break; float m=(float(i)+.5)/float(NP); float th=iC.y*(.45+.75*k)*m*m*m*5.2+.55*sin(m*4.2+s+q*.35)+.25*sin(m*9.+s*2.-q*.5); t=normalize(d*cos(th)+S*sin(th)+F*.34*sin(m*3.1+s*3.+q*.22)*m); p+=t*L*w/float(NP)*(1.-.55*m*m); }\n p+=vec3(gn(vec3(p*.35+uK*.05)),gn(vec3(p.zxy*.35+uK*.05+8.)),gn(vec3(p.yzx*.35+uK*.05+5.)))*.40*k*u*min(iB.w*.5,1.6);\n vec3 N1,N2; eixos(t,N1,N2); float r=iC.x*(.22+1.05*pow(max(sin(3.14159*pow(u,.62)),0.),.8))*(1.+.35*gn(vec3(u*7.,s,q*.15)))*ss(0.,.05,k)*ss(1.,.80,u+.0001)*(1.-.75*ss(.45,1.,k)); r+=iC.x*.55*exp(-pow((u-.955)/.03,2.))*ss(.35,.55,k)*(1.-ss(.7,1.,k));\n#if CAPA==1\n r=r*3.6+.05*iC.x;\n#endif\n r*=ss(.3,2.4,length(p-uCam)); vE=t; vN=N1*cos(a)+N2*sin(a); vW=p+vN*r; gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }"))));
}
{
Js.nada((String) (p8.p(this.G_1194, this.BASE_1192 + ("in vec3 vN,vW,vE; in vec2 vU; flat in vec3 vI; uniform float uNoiteT; out vec4 o; void main(){ float q=meio(vN,vW,normalize(vE)), k=vI.x; vec3 g=floor(vW*18.)/18.; float n=gn(g*1.6+vI.y)*.6+gn(g*4.+vI.y)*.35; float so=ss(-.06,.06,n+.62-ss(.40,1.,k)*1.5);\n#if CAPA==1\n float a=pow(q,2.1)*.50*so*fim(vW,normalize(vE))*(1.-ss(.6,1.,k)); o=vec4(TINTA*a,a);\n#else\n float l=max(dot(normalize(vN),normalize(vec3(-.4,.8,-.35))),0.); float nasce=exp(-vI.z*5.); vec3 c=TINTA+vec3(.012,.034,.018)*pow(l,5.)*1.4+en(.5)*nasce*ss(.25,.0,vU.x)*.8; o=vec4(c*so,so);\n#endif\n }"))));
}
    }

    private void inicio5() {
{
Js.nada((String) (p9.p(this.G_1194, this.BASE_1192 + ("in vec4 iC; uniform vec3 uDe,uAte; uniform float uK,uRaio,uCab,uTC,uTV,uDura; out vec3 vN,vW,vE; out vec2 vU; flat out vec3 vI; out float vS; float D; vec3 E,X,Y;\nvec3 cam(float z){ float so=max(uK-uTC-z/uTV,0.), R=uRaio*(.35+.65*(1.-exp(-z*.22)))*1.25+.10; float a=iC.x+z*iC.y-uK*2.2*exp(-uK*1.1)+.8*gn(vec3(z*.12,iC.w,1.)); R*=1.+.28*gn(vec3(z*.21,iC.w,5.)); float e=1.-exp(-so*.9); vec3 p=uDe+E*z+(X*cos(a)+Y*sin(a))*R*(1.+e*.9); p+=(X*gn(vec3(z*.16,iC.w,so*.28))+Y*gn(vec3(z*.16,iC.w+9.,so*.28)))*e*2.6+(X*gn(vec3(z*.55,iC.w+3.,so*.5))+Y*gn(vec3(z*.55,iC.w+13.,so*.5))+E*gn(vec3(z*.55,iC.w+21.,so*.5)))*e*1.05; p.y+=.22*so*so*.5+.15*so; return p; }\nvoid main(){ vec3 e=uAte-uDe; D=length(e); E=e/D; eixos(E,X,Y); float u=position.x, a=position.y, z=.4+u*(D-.4), so=max(uK-uTC-z/uTV,0.); vU=vec2(z,a); vS=so/uDura; vI=vec3(0.,iC.w*9.,0.); vN=vW=vE=vec3(0.); if(uK<=0.||z>uCab||so>uDura){ " + this.FORA_1193 + " return; } vec3 p=cam(z), t=normalize(cam(z+.06)-cam(z-.06)+1e-6), N1,N2; eixos(t,N1,N2); float gr=ss(-.55,.45,gn(vec3(z*.19,iC.w,2.))+.25); float r=iC.z*gr*(.55+.45*(1.-exp(-z*.15)))*ss(0.,3.,z)*ss(D,D*.7,z)*(1.-.7*ss(.3,1.,vS));\n#if CAPA==1\n r=r*3.4+.01;\n#endif\n r*=ss(.3,2.8,length(p-uCam)); vE=t; vN=N1*cos(a)+N2*sin(a); vW=p+vN*r; gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }"))));
}
{
Js.nada((String) (p10.p(this.G_1194, this.BASE_1192 + ("in vec3 vN,vW,vE; in vec2 vU; in float vS; flat in vec3 vI; out vec4 o; void main(){ float q=meio(vN,vW,normalize(vE)); vec3 g=floor(vW*14.)/14.; float n=gn(g*1.3+vI.y)*.6+gn(g*3.4+vI.y)*.35, so=ss(-.06,.06,n+.66-ss(.25,1.,vS)*1.55);\n#if CAPA==1\n float a=pow(q,2.1)*.46*so*(1.-ss(.6,1.,vS))*fim(vW,normalize(vE)); o=vec4(TINTA*a,a);\n#else\n float l=max(dot(normalize(vN),normalize(vec3(-.4,.8,-.35))),0.); o=vec4((TINTA+vec3(.012,.034,.018)*pow(l,5.)*1.4)*so,so);\n#endif\n }"))));
}
    }

    private void inicio6() {
{
Js.nada((String) (p11.p(this.G_1194, this.BASE_1192 + ("in vec4 iA,iB,iC; uniform float uK; out vec2 vU; out vec3 vW; flat out vec4 vI; void main(){ float q=uK-iA.w, k=q/iC.x, s=iC.z*50.; vU=position.xy; vI=vec4(k,iC.y,s,q); vW=vec3(0.); if(k<=0.||k>=1.){ " + this.FORA_1193 + " return; }\n vec3 p=iA.xyz+iB.xyz*(1.-exp(-q*.9))/.9+vec3(.16*sin(q*.9+s),.10*q+.06*sin(q*1.3+s*2.),.16*cos(q*.7+s*1.3))*ss(0.,.8,q); float a=iC.w+.55*sin(q*.5+s)+.25*q*(h1(vec3(s))-.5), b=.5*sin(q*.42+s*1.7), c=.30*sin(q*.6+s*2.3); vec3 X=vec3(cos(a),0.,-sin(a)), Y=vec3(0.,1.,0.), Z=vec3(sin(a),0.,cos(a)); Y=Y*cos(b)+Z*sin(b); Z=cross(X,Y); vec3 X2=X*cos(c)+Y*sin(c), Y2=cross(Z,X2); float t=iB.w*ss(0.,.18,k)*(1.+.12*k)*ss(.5,2.6,length(p-uCam)); vW=p+(X2*position.x+Y2*position.y+Z*position.z)*t; gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }"))));
}
{
Js.nada((String) (p12.p(this.G_1194, this.BASE_1192 + ("uniform sampler2D uLetra; in vec2 vU; in vec3 vW; flat in vec4 vI; out vec4 o; float le(vec2 u){ float k=vI.y; vec2 c=vec2(mod(k,8.),floor(k/8.)); return (texture(uLetra,(c+clamp(u*.5+.5,.5/32.,31.5/32.))/vec2(8.,5.)).r*2.-1.)*14.; }\nvoid main(){ vec2 P=vU*1.55; float px=clamp(max(length(dFdx(P)),length(dFdy(P)))*16.,1e-4,64.); float k=vI.x, s=vI.z, ve=ss(.45,1.,k); P+=vec2(gn(vec3(P*1.3,s+k)),gn(vec3(P*1.3+7.,s+k)))*.30*ve; vec2 c=clamp(P,-.999,.999); float fo=length(P-c)*16.; float dl=le(c)+fo; vec2 g=(floor((c*.5+.5)*32.)+.5)/16.-1.; float dn=le(g)+fo*3.; float aa=.2+.5*max(px-.7,0.); float d=mix(dn,dl,ss(.6,1.3,px)); float n=gn(vec3(g*2.6,s))*.6+gn(vec3(g*6.,s+3.))*.35; float so=ss(-.08,.08,n+.62-ve*1.5); float m=ss(aa,-aa,d); float br=exp(-max(dl,0.)*.26)*ss(15.,6.,dl)*.74*(1.-ve); float a=max(m*so,br*mix(1.,so,.5))*ss(0.,.10,k); a*=ss(1.,.86,max(abs(vU.x),abs(vU.y))); o=vec4(TINTA*a,a); }"))));
}
    }

    private void inicio7() {
{
Js.nada((String) (p13.p(this.G_1194, this.BASE_1192 + ("in vec4 iA,iB,iC; uniform float uK; out vec3 vN,vW; flat out vec2 vI; void main(){ float q=uK-iA.w, k=q/iB.w, s=iC.z*70.; vN=normal; vW=vec3(0.); vI=vec2(k,s); if(k<=0.||k>=1.){ " + this.FORA_1193 + " return; } float f=2.4; vec3 p=iA.xyz+iB.xyz*(1.-exp(-q*f))/f; p.y-=iC.y*q*q*.5; p+=vec3(gn(vec3(q*1.6,s,1.)),gn(vec3(q*1.6,s,5.)),gn(vec3(q*1.6,s,9.)))*.5*min(q,1.); vec3 v=iB.xyz*exp(-q*f)-vec3(0.,iC.y*q,0.); float sp=length(v); vec3 d=v/max(sp,1e-3),X,Z; eixos(d,X,Z); float a=s+q*3.; vec3 A=X*cos(a)+Z*sin(a), B=cross(d,A); float t=iC.x*(1.-k*k)*ss(0.,.05,k)*(.75+.25*sin(q*31.+s)); float e=1.+iC.w*min(sp*.12,7.);\n#if CAPA==1\n t=t*1.5+iC.x*.22; e=(e*iC.x+iC.x*.5)/(1.5*iC.x);\n#endif\n t*=ss(.4,2.5,length(p-uCam)); vW=p+(d*position.y*e+A*position.x+B*position.z)*t; gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }"))));
}
{
Js.nada((String) (p14.p(this.G_1194, this.BASE_1192 + ("in vec3 vN,vW; flat in vec2 vI; out vec4 o; void main(){\n#if CAPA==0\n o=vec4(en(1.-.42*vI.x),1.);\n#else\n o=vec4(en(.45-.22*vI.x),1.);\n#endif\n }"))));
}
{
Js.nada((String) (p15.p(this.G_1194, this.BASE_1192 + ("in vec4 iA,iB; uniform float uK; out vec3 vN,vW; flat out vec3 vI; void main(){ float q=uK-iA.w, k=q/iB.y; vN=normalize(position); vW=vec3(0.); vI=vec3(k,iB.z,0.); if(k<=0.||k>=1.){ " + this.FORA_1193 + " return; } float r=iB.x*(.35+.65*(1.-exp(-q*26.))); r=min(r,distance(iA.xyz,uCam)*.8); vW=iA.xyz+position*r*vec3(1.,1.,1.+iB.w); gl_Position=projectionMatrix*viewMatrix*vec4(vW,1.); }"))));
}
{
Js.nada((String) (p16.p(this.G_1194, this.BASE_1192 + ("in vec3 vN,vW; flat in vec3 vI; out vec4 o; void main(){ float q=abs(dot(normalize(vN),normalize(vW-uCam))); float g=pow(1.-vI.x,2.)*vI.y; float a=pow(q,3.4)*g; o=vec4((en(.40)*a*.9+en(.98)*pow(q,16.)*g),clamp(a*.7,0.,1.)); }"))));
}
{
Js.nada((String) (p17.p(this.G_1194, (((String) (Js.texto((String) (Js.texto(this.BASE_1192, "slice", new Object[]{(Object) (Js.n(Js.texto(this.BASE_1192, "indexOf", new Object[]{"// verde do Fim"})))})), "replace", new Object[]{"float fim(", "float fimC("}))) + this.m_fx.RUIDO_742) + ("uniform sampler2D uRunaC; uniform vec4 uCe,uRasg,uGiC,uAbC; uniform float uRel;\nfloat fbq(vec3 p){ return .5+gn(p)*.5+gn(p*2.1+3.)*.27+gn(p*4.4+7.)*.13; }"))));
}
    }

    private void inicio8() {
{
Js.nada((String) (p18.p(this.G_1194, "s=azul(d); if(d.y>.012) s=mix(s,vec3(1.),bloco(plano(d,104.))*some(d,104.)); s=mix(s,vec3(1.,.97,.82),solQ(d));\nif(uDark>.003){ float y=max(d.y,0.); vec3 f=mix(vec3(.020,.115,.050),vec3(.001,.010,.006),ss(0.,.42,y)); f+=vec3(.05,.42,.10)*exp(-y*13.)*.30; f+=vec3(.55,1.,.62)*estrelas(d)*ss(.1,.4,y)*.8;\n if(d.y>.012){ float al=(120.-uCam.y)/d.y; vec2 w=uCam.xz+d.xz*al, v=w-uCe.xy; float L=length(v), a=.5*exp(-L/210.)+uT*.012, lon=ss(900.,240.,al); vec2 vg=mat2(cos(a),-sin(a),sin(a),cos(a))*v; vec3 p=vec3(vg*.0125,uT*.03); float n=fbq(p), nl=fbq(p+vec3(-normalize(v+.01)*.30,.06)); float tom=clamp(.42+(n-nl)*2.4,0.,1.); tom=mix(floor(tom*4.+.5)/4.,tom,.35);\n  // o rasgo: abre reto por cima do tiro, com a beirada da nuvem mordida e acesa\n  float ra=uRasg.y*(.55+.45*ss(0.,90.,w.y))*ss(uRasg.x+6.,uRasg.x-34.,w.y)*ss(-60.,-10.,w.y), bx=abs(w.x)-ra+(n-.5)*ra*1.3, cob=mix(1.,ss(-2.5,3.5,bx),step(.5,ra));\n  float nu=ss(.30,.50,n)*cob*lon; vec3 cn=mix(vec3(.0015,.008,.004),vec3(.020,.085,.038),tom); float cent=exp(-L*L/(uCe.z*uCe.z)*1.1); cn+=vec3(.02,.20,.045)*tom*tom*(cent*uCe.w*.9+.12);\n  // as 4 camadas da runa, cada uma numa altura da nuvem\n  float luz=0., tr=0.; for(int c=0;c<4;c++){ float A=(104.+float(c)*9.-uCam.y)/d.y; vec2 k=(uCam.xz+d.xz*A-uCe.xy)/uCe.z; float g=uGiC[c]; k=mat2(cos(g),-sin(g),sin(g),cos(g))*k; if(max(abs(k.x),abs(k.y))>.999) continue; k+=vec2(gn(p*3.)+gn(p*7.)*.5,gn(p*3.+9.)+gn(p*7.+5.)*.5)*.006; vec2 uv=k*.5+.5; float D=(textureLod(uRunaC,uv,clamp(log2(A/300.),0.,2.))[c]*2.-1.)*14.; float ab=ss(0.,.06,uAbC[c]*1.1-abs(fract(atan(k.y,k.x)/6.28318*6.)-.5)*2.); luz+=(exp(-max(D,0.)*.24)*.42)*ab; tr+=ss(.9,-.6,D)*ab; }\n  float fo=uCe.w*lon*cob*(.45+.75*ss(.25,.6,n)); f=mix(f,cn,nu*.97); f=mix(f,TINTA,clamp(luz,0.,1.)*uRasg.w*lon*.8); f+=(en(.34)*luz+en(.78)*min(tr,1.3)*.85)*fo*(1.-uRasg.w);\n  f+=(en(.42)*exp(-abs(bx)*.11)*.55+en(.9)*exp(-abs(bx)*.55)*.55)*uRasg.z*step(.5,ra)*lon*(.6+.6*n); if(ra>.5) f+=en(.3)*ss(2.,-ra,bx)*uRasg.z*.25*lon; }\n f=mix(f,uFogE*mix(1.,.6,uNoite),ss(.10,.0,d.y)*.85); s=mix(s,f*mix(1.,.62,uNoite),ss(0.,1.,uDark*1.12)); } s+=brilho(d);")));
}
{
Js.nada((String) (p19.p(this.G_1194, this.BASE_1192)));
}
{
Js.nada((String) (p20.p(this.G_1194, this.FORA_1193)));
}
    }
}
