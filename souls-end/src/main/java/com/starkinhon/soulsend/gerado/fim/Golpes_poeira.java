// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.fim;

import com.starkinhon.poderes.teatro.*;

@SuppressWarnings({"unused", "RedundantCast", "unchecked"})
public final class Golpes_poeira {
    Fx m_fx;
    private static final Ps p1 = new Ps("liga");
    private static final Ps p2 = new Ps("passos");
    private static final Ps p3 = new Ps("u");
    private static final Ps p4 = new Ps("uPo");
    private static final Ps p5 = new Ps("value");
    private static final Ps p6 = new Ps("u");
    private static final Ps p7 = new Ps("uPq");
    private static final Ps p8 = new Ps("value");
    private static final Ps p9 = new Ps("u");
    private static final Ps p10 = new Ps("uVS");
    private static final Ps p11 = new Ps("value");
    private static final Ps p12 = new Ps("u");
    private static final Ps p13 = new Ps("uPiso");
    private static final Ps p14 = new Ps("value");
    private static final Forma F0 = Forma.de("glsl", "u", "liga");
    private static final Forma F1 = Forma.de("uPo", "uPq");
    private static final Forma F2 = Forma.de("value");
    String ANEL_1173;
    Jo PoeiraAnel_1174;

    void liga(Tudo t) {
        m_fx = t.fx;
    }
    void inicia() {
        inicio0();
    }


    Jo u_7122() {
return (new Jo(F1, new Jo(F2, new V4(0., 0., 0., -1.)), new Jo(F2, new V4(1., 5., 1., 0.))));
    }

    Object liga_7123(Jo vol_1175, V3 c_1176, double q_1177, double dura_1178, double abre_1179, Object E_1180p, Object passos_1181p) {
final double E_1180 = E_1180p == null ? 1. : (Js.n(E_1180p));
final double passos_1181 = passos_1181p == null ? 14. : (Js.n(passos_1181p));
if (((q_1177 <= 0.) || (q_1177 > dura_1178))) {
return null;
}
Js.b(p1.p(vol_1175, (Object) (true)));
p2.pd(vol_1175, passos_1181);
final double R_1182 = 0.3 + (abre_1179 * ((1. - (Js.exp(((-q_1177) * 5.) / (Math.sqrt(dura_1178)))))));
Js.nada(((V4) (p5.g((Jo) (p4.g((Jo) (p3.g(vol_1175))))))).set(c_1176.x, c_1176.z, R_1182, q_1177));
Js.nada(((V4) (p8.g((Jo) (p7.g((Jo) (p6.g(vol_1175))))))).set(E_1180, abre_1179, dura_1178, c_1176.y));
Js.nada(((V4) (p11.g((Jo) (p10.g((Jo) (p9.g(vol_1175))))))).set(c_1176.x, c_1176.y + 0.6, c_1176.z, R_1182 + (3. * E_1180)));
p14.pd((Jo) (p13.g((Jo) (p12.g(vol_1175)))), -2.);
return null;
    }

    private void inicio0() {
{
this.ANEL_1173 = "uniform vec4 uPo,uPq; void fatia(float o,float d,float a,float b,inout float t0,inout float t1){ d=abs(d)<1e-5?1e-5:d; float u=(a-o)/d, v=(b-o)/d; t0=max(t0,min(u,v)); t1=min(t1,max(u,v)); }\nvoid recorta(vec3 rd, inout float t0, inout float t1){ float l=uPo.z+1.5*uPq.x; fatia(uCam.y,rd.y,uPq.w,uPq.w+1.5*uPq.x,t0,t1); fatia(uCam.x,rd.x,uPo.x-l,uPo.x+l,t0,t1); fatia(uCam.z,rd.z,uPo.y-l,uPo.y+l,t0,t1); }\nvoid ponto(vec3 p, float t, out float D, out vec3 C){ D=0.; C=vec3(0.); float E=uPq.x, k=uPo.w/uPq.z; if(k<0.||k>1.) return; vec2 v=p.xz-uPo.xy; float r=length(v), y=(p.y-uPq.w)/E; vec3 g=vec3(v*(1.-.25*k),p.y); float n=gn(vec3(g.xy/E*1.5,p.y/E*2.-uT*.6))*.8+gn(vec3(g.xy/E*3.9,p.y/E*4.4-uT)+4.)*.5; float al=.2+.75*(1.-exp(-uPo.w*5.)); vec2 q=vec2((r-uPo.z)/(E*(.3+.55*k)),(y-al*.35)/(al+.06)); float b=length(q); if(b>1.9) return; float d=ss(0.,.16,.9-b+n*1.2-k*1.7)*ss(1.,.4,k); if(d<.004) return; float s=floor(ss(-.45,.6,n+y*.5)*3.+.5)/3.; C=mix(vec3(.40,.35,.30),vec3(.84,.78,.70),s); D=d*4./E; }";
}
{
this.PoeiraAnel_1174 = new Jo(F0, this.m_fx.RUIDO_742 + this.ANEL_1173, ((Fn) (e_, a_) -> this.u_7122()), ((Fn) (e_, a_) -> this.liga_7123((Jo) (Js.arg(a_, 0)),(V3) (Js.arg(a_, 1)),Js.n(Js.arg(a_, 2)),Js.n(Js.arg(a_, 3)),Js.n(Js.arg(a_, 4)),Js.arg(a_, 5),Js.arg(a_, 6))));
}
    }
}
