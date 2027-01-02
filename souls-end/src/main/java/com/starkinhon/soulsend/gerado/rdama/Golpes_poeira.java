// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.rdama;

import com.starkinhon.poderes.teatro.*;

@SuppressWarnings({"unused", "RedundantCast", "unchecked"})
public final class Golpes_poeira {
    Fx m_fx;
    private static final Ps p1 = new Ps("liga");
    private static final Ps p2 = new Ps("passos");
    private static final Ps p3 = new Ps("u");
    private static final Ps p4 = new Ps("uPo");
    private static final Ps p5 = new Ps("value");
    private static final Ps p6 = new Ps("set");
    private static final Ps p7 = new Ps("x");
    private static final Ps p8 = new Ps("z");
    private static final Ps p9 = new Ps("u");
    private static final Ps p10 = new Ps("uPq");
    private static final Ps p11 = new Ps("value");
    private static final Ps p12 = new Ps("set");
    private static final Ps p13 = new Ps("y");
    private static final Ps p14 = new Ps("u");
    private static final Ps p15 = new Ps("uVS");
    private static final Ps p16 = new Ps("value");
    private static final Ps p17 = new Ps("set");
    private static final Ps p18 = new Ps("x");
    private static final Ps p19 = new Ps("y");
    private static final Ps p20 = new Ps("z");
    private static final Ps p21 = new Ps("u");
    private static final Ps p22 = new Ps("uPiso");
    private static final Ps p23 = new Ps("value");
    private static final Forma F0 = Forma.de("glsl", "u", "liga");
    private static final Forma F1 = Forma.de("uPo", "uPq");
    private static final Forma F2 = Forma.de("value");
    String ANEL_1926;
    Jo PoeiraAnel_1927;

    void liga(Tudo t) {
        m_fx = t.fx;
    }
    void inicia() {
        inicio0();
    }


    Jo u_4672() {
return (new Jo(F1, new Jo(F2, new V4(0., 0., 0., -1.)), new Jo(F2, new V4(1., 5., 1., 0.))));
    }

    Object liga_4673(Object vol_1928, Object c_1929, Object q_1930, Object dura_1931, Object abre_1932, Object E_1933p, Object passos_1934p) {
final double E_1933 = E_1933p == null ? 1. : (Js.n(E_1933p));
final double passos_1934 = passos_1934p == null ? 14. : (Js.n(passos_1934p));
if ((((Js.n(q_1930)) <= 0.) || ((Js.n(q_1930)) > (Js.n(dura_1931))))) {
return null;
}
Js.b(p1.p(vol_1928, (Object) (true)));
p2.pd(vol_1928, passos_1934);
final double R_1935 = 0.3 + ((Js.n(abre_1932)) * ((1. - (Js.exp(((-(Js.n(q_1930))) * 5.) / (Math.sqrt(Js.n(dura_1931))))))));
p6.c(p5.g(p4.g(p3.g(vol_1928))), p7.g(c_1929), p8.g(c_1929), (Object) (R_1935), q_1930);
p12.c(p11.g(p10.g(p9.g(vol_1928))), (Object) (E_1933), abre_1932, dura_1931, p13.g(c_1929));
p17.c(p16.g(p15.g(p14.g(vol_1928))), p18.g(c_1929), Js.soma(p19.g(c_1929), (Object) (0.6)), p20.g(c_1929), (Object) (R_1935 + (3. * E_1933)));
p23.pd(p22.g(p21.g(vol_1928)), -2.);
return null;
    }

    private void inicio0() {
{
this.ANEL_1926 = "uniform vec4 uPo,uPq; void fatia(float o,float d,float a,float b,inout float t0,inout float t1){ d=abs(d)<1e-5?1e-5:d; float u=(a-o)/d, v=(b-o)/d; t0=max(t0,min(u,v)); t1=min(t1,max(u,v)); }\nvoid recorta(vec3 rd, inout float t0, inout float t1){ float l=uPo.z+1.5*uPq.x; fatia(uCam.y,rd.y,uPq.w,uPq.w+1.5*uPq.x,t0,t1); fatia(uCam.x,rd.x,uPo.x-l,uPo.x+l,t0,t1); fatia(uCam.z,rd.z,uPo.y-l,uPo.y+l,t0,t1); }\nvoid ponto(vec3 p, float t, out float D, out vec3 C){ D=0.; C=vec3(0.); float E=uPq.x, k=uPo.w/uPq.z; if(k<0.||k>1.) return; vec2 v=p.xz-uPo.xy; float r=length(v), y=(p.y-uPq.w)/E; vec3 g=vec3(v*(1.-.25*k),p.y); float n=gn(vec3(g.xy/E*1.5,p.y/E*2.-uT*.6))*.8+gn(vec3(g.xy/E*3.9,p.y/E*4.4-uT)+4.)*.5; float al=.2+.75*(1.-exp(-uPo.w*5.)); vec2 q=vec2((r-uPo.z)/(E*(.3+.55*k)),(y-al*.35)/(al+.06)); float b=length(q); if(b>1.9) return; float d=ss(0.,.16,.9-b+n*1.2-k*1.7)*ss(1.,.4,k); if(d<.004) return; float s=floor(ss(-.45,.6,n+y*.5)*3.+.5)/3.; C=mix(vec3(.40,.35,.30),vec3(.84,.78,.70),s); D=d*4./E; }";
}
{
this.PoeiraAnel_1927 = new Jo(F0, this.m_fx.RUIDO_508 + this.ANEL_1926, ((Fn) (e_, a_) -> this.u_4672()), ((Fn) (e_, a_) -> this.liga_4673(Js.arg(a_, 0),Js.arg(a_, 1),Js.arg(a_, 2),Js.arg(a_, 3),Js.arg(a_, 4),Js.arg(a_, 5),Js.arg(a_, 6))));
}
    }
}
