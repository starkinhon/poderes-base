// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.rdama;

import com.starkinhon.poderes.teatro.*;

@SuppressWarnings({"unused", "RedundantCast", "unchecked"})
public final class Comum {
    Rig m_rig;
    private static final Ps p1 = new Ps("toFixed");
    private static final Ps p2 = new Ps("r");
    private static final Ps p3 = new Ps("l");
    private static final Ps p4 = new Ps("body");
    private static final Ps p5 = new Ps("pos");
    private static final Ps p6 = new Ps("set");
    private static final Ps p7 = new Ps("pos");
    private static final Ps p8 = new Ps("yaw");
    private static final Ps p9 = new Ps("cy");
    private static final Ps p10 = new Ps("passo");
    private static final Ps p11 = new Ps("forca");
    private static final Ps p12 = new Ps("nome");
    private static final Ps p13 = new Ps("toFixed");
    private static final Ps p14 = new Ps("lean");
    private static final Ps p15 = new Ps("hip");
    private static final Ps p16 = new Ps("hip");
    private static final Ps p17 = new Ps("hip");
    private static final Ps p18 = new Ps("ra");
    private static final Ps p19 = new Ps("ra");
    private static final Ps p20 = new Ps("la");
    private static final Ps p21 = new Ps("la");
    private static final Ps p22 = new Ps("nome");
    private static final Ps p23 = new Ps("meio");
    private static final Ps p24 = new Ps("forca");
    private static final Ps p25 = new Ps("passo");
    private static final Ps p26 = new Ps("baixa");
    private static final Ps p27 = new Ps("nomeSegura");
    private static final Ps p28 = new Ps("hip");
    private static final Ps p29 = new Ps("hip");
    private static final Ps p30 = new Ps("hip");
    private static final Ps p31 = new Ps("lean");
    private static final Ps p32 = new Ps("fr");
    private static final Ps p33 = new Ps("map");
    private static final Ps p34 = new Ps("fl");
    private static final Ps p35 = new Ps("map");
    private static final Ps p36 = new Ps("forEach");
    private static final Ps p37 = new Ps("soltar");
    private static final Ps p38 = new Ps("soltar");
    private static final Ps p39 = new Ps("t");
    private static final Ps p40 = new Ps("k");
    private static final Ps p41 = new Ps("forEach");
    private static final Ps p42 = new Ps("t");
    private static final Ps p43 = new Ps("soltar");
    private static final Ps p44 = new Ps("t");
    private static final Ps p45 = new Ps("toFixed");
    private static final Ps p46 = new Ps("t");
    private static final Ps p47 = new Ps("soltar");
    private static final Ps p48 = new Ps("k");
    private static final Ps p49 = new Ps("t");
    private static final Ps p50 = new Ps("soltar");
    private static final Ps p51 = new Ps("t");
    private static final Ps p52 = new Ps("t");
    private static final Ps p53 = new Ps("slice");
    private static final Ps p54 = new Ps("map");
    private static final Ps p55 = new Ps("t");
    private static final Ps p56 = new Ps("toFixed");
    private static final Ps p57 = new Ps("t");
    private static final Ps p58 = new Ps("map");
    private static final Ps p59 = new Ps("t");
    private static final Ps p60 = new Ps("t");
    private static final Ps p61 = new Ps("k");
    private static final Ps p62 = new Ps("k");
    private static final Ps p63 = new Ps("t");
    private static final Ps p64 = new Ps("k");
    private static final Forma F0 = Forma.de("hip", "fr", "fl", "ra", "la", "yaw", "cy", "lean", "tilt", "hp", "xr", "xl", "sr", "sl", "re", "le");
    private static final Forma F1 = Forma.de("yaw", "cy", "lean", "tilt", "hp", "xr", "xl", "sr", "sl", "re", "le");
    private static final Forma F2 = Forma.de("la", "le");
    private static final Forma F3 = Forma.de("B", "PARADO", "FIM", "BASE", "PASSO", "CINTURA", "maos", "treme", "dispara", "junta", "depois", "tecnica", "fimDe", "exporta");
    private static final Forma F4 = Forma.de("passo", "forca", "nome");
    private static final Forma F5 = Forma.de("id", "nome", "tecla", "chaves", "fim", "marcas");
    private static final Forma F6 = Forma.de("t", "n", "hit");
    private static final Forma F7 = Forma.de("t", "n");
    Jo B_280;
    double G_281 = Double.NaN;
    Jo PARADO_282;
    Jo FIM_283;
    Jo BASE_284;
    Jo CINTURA_288;
    Jo api_374;

    void liga(Tudo t) {
        m_rig = t.rig;
    }
    void inicia() {
        inicio0();
    }


    double PASSO_4514(Object h_286, Object z_287) {
return Js.n(p1.c((Js.soma(z_287, (Object) (Math.sqrt(139. - ((Js.n(h_286)) * (Js.n(h_286))))))), (Object) (1.)));
    }

    Jo maos_4515(Jo p_290, Object a4515_1) {
final Arr r_291 = (Arr) (p2.g(a4515_1));
final Arr l_292 = (Arr) (p3.g(a4515_1));
final Jo o_293 = new Jo().copiaDe(p_290);
{
final Arr l5629 = new Arr(new Arr(r_291, "armR", "ra", "xr"), new Arr(l_292, "armL", "la", "xl"));
for (int i5629 = 0; i5629 < l5629.n; i5629++) {
final Object d5630 = l5629.a[i5629];
final Arr alvo_294 = (Arr) (Js.get(d5630, 0.));
final String osso_295 = (String) (Js.get(d5630, 1.));
final String a_296 = (String) (Js.get(d5630, 2.));
final String x_297 = (String) (Js.get(d5630, 3.));
if (!(((alvo_294) != null))) {
continue;
}
final Jo s_298 = this.m_rig.solve_4511(this.m_rig.fill_4510(new Arr(new Jo().com("t", (Object) (0.)).copiaDe(o_293), new Jo().com("t", (Object) (9.)).copiaDe(o_293))), 5.);
final V3 v_299 = ((V3) (p6.c(((V3) (p5.g((Jo) (p4.g(s_298))))).clone(), Js.junta(Js.esp(alvo_294))))).sub((V3) (p7.g((Jo) (Js.get(s_298, osso_295)))));
final double n_300 = v_299.length();
final double c_301 = (((p8.d(o_293)) + (p9.d(o_293)))) / this.G_281;
final double X_302 = (v_299.x * (Js.cos(c_301))) - (v_299.z * (Js.sin(c_301)));
final double Z_303 = (v_299.x * (Js.sin(c_301))) + (v_299.z * (Js.cos(c_301)));
Js.nada((Arr) (Js.put(o_293, a_296, new Arr((Object) (Js.n(Js.fixo(((Js.atan2(-X_302, Z_303)) * this.G_281), 1.))), (Object) (Js.n(Js.fixo(((Js.asin(v_299.y / n_300)) * this.G_281), 1.)))))));
Js.n(Js.put(o_293, x_297, (Object) (Js.n(Js.fixo(Math.max(0.8, Math.min(1.24, n_300 / 10.)), 3.)))));
}
}
return o_293;
    }

    Arr treme_4516(Object p_305, Object de_306, Object ate_307, Object a4516_3) {
Object Ot0 = null;
Object Ot1 = null;
final Object a4516_3d = a4516_3 == null ? (new Jo()) : a4516_3;
final Object passo_308 = (Ot0 = p10.g(a4516_3d)) == null ? ((Object) (2.)) : Ot0;
final Object forca_309 = (Ot1 = p11.g(a4516_3d)) == null ? ((Object) (1.)) : Ot1;
final Object nome_310 = p12.g(a4516_3d);
final Arr l_311 = new Arr();
final double n_312 = Math.max(1., Js.round((((Js.n(ate_307)) - (Js.n(de_306)))) / (Js.n(passo_308))));
{
double i_313 = 1.;
for (; (i_313 <= n_312); i_313 = i_313 + 1.) {
final double d_314 = (i_313 == n_312) ? 0. : ((((Js.b(i_313 % 2.)) ? 1. : (-1.))) * (Js.n(forca_309)));
l_311.push(new Jo().com("t", (Object) (Js.n(p13.c((Js.soma(de_306, (Object) (((((Js.n(ate_307)) - (Js.n(de_306)))) * i_313) / n_312))), (Object) (2.))))).com("nome", (i_313 == 1.) ? nome_310 : null).copiaDe(p_305).com("lean", Js.soma(p14.g(p_305), (Object) (0.7 * d_314))).com("hip", new Arr(Js.get(p15.g(p_305), 0.), (Object) ((Js.n(Js.get(p16.g(p_305), 1.))) - (0.1 * d_314)), Js.get(p17.g(p_305), 2.))).com("ra", new Arr(Js.get(p18.g(p_305), 0.), Js.soma(Js.get(p19.g(p_305), 1.), (Object) (0.8 * d_314)))).com("la", new Arr(Js.get(p20.g(p_305), 0.), Js.soma(Js.get(p21.g(p_305), 1.), (Object) (0.8 * d_314)))).com("ease", "inout"));
}
}
return l_311;
    }

    Arr dispara_4517(Object carga_316, Object golpe_317, Object segura_318, Object a4517_3) {
Object Ot0 = null;
Object Ot1 = null;
Object Ot2 = null;
Object Ot3 = null;
final Object nome_319 = p22.g(a4517_3);
final Object meio_320 = p23.g(a4517_3);
final Object forca_321 = (Ot0 = p24.g(a4517_3)) == null ? ((Object) (0.8)) : Ot0;
final Object passo_322 = (Ot1 = p25.g(a4517_3)) == null ? ((Object) (2.5)) : Ot1;
final Object baixa_323 = (Ot2 = p26.g(a4517_3)) == null ? (new Jo()) : Ot2;
final Object nomeSegura_324 = (Ot3 = p27.g(a4517_3)) == null ? ("Segura o feixe") : Ot3;
return new Arr(Js.junta(new Jo().com("t", (Object) (0.)).copiaDe(carga_316), Js.esp(((Js.b(meio_320)) ? (new Arr(new Jo().com("t", (Object) (1.)).copiaDe(meio_320).com("ease", "in"))) : (new Arr()))), new Jo().com("t", (Object) (2.)).com("nome", nome_319).copiaDe(golpe_317).com("xr", (Object) (1.2)).com("xl", (Object) (1.2)).com("ease", (Js.b(meio_320)) ? ("linear") : ("in")), new Jo().com("t", (Object) (5.)).copiaDe(golpe_317).com("hip", new Arr(Js.get(p28.g(golpe_317), 0.), (Object) ((Js.n(Js.get(p29.g(golpe_317), 1.))) - 0.2), (Object) ((Js.n(Js.get(p30.g(golpe_317), 2.))) - 0.9))).com("lean", (Object) ((Js.n(p31.g(golpe_317))) - 3.)).com("ease", "out"), new Jo().com("t", (Object) (9.)).copiaDe(golpe_317).com("ease", "inout"), Js.esp(this.treme_4516(golpe_317, (Object) (9.), segura_318, new Jo(F4, passo_322, forca_321, nomeSegura_324))), new Jo().com("t", Js.soma(segura_318, (Object) (6.))).com("nome", "Baixa os braços").copiaDe(this.BASE_284).com("hip", new Arr((Object) (0.), (Object) (10.4), (Object) (0.))).com("fr", p33.c(p32.g(golpe_317), ((Fn) (eu5056, a5056) -> {
final Object x_325 = Js.arg(a5056, 0);
final Object i_326 = Js.arg(a5056, 1);
return (Object) ((Js.eq(i_326, 2.)) ? ((Js.n(x_325)) * 0.5) : ((Js.n(x_325)) * 0.9));
}))).com("fl", p35.c(p34.g(golpe_317), ((Fn) (eu5057, a5057) -> {
final Object x_327 = Js.arg(a5057, 0);
final Object i_328 = Js.arg(a5057, 1);
return (Object) ((Js.eq(i_328, 2.)) ? ((Js.n(x_327)) * 0.5) : ((Js.n(x_327)) * 0.9));
}))).com("cy", (Object) (-4.)).com("lean", (Object) (10.)).com("ra", new Arr((Object) (14.), (Object) (-48.))).com("la", new Arr((Object) (-14.), (Object) (-48.))).com("hp", (Object) (-4.)).com("ease", "inout").copiaDe(baixa_323), new Jo().com("t", Js.soma(segura_318, (Object) (14.))).copiaDe(this.FIM_283)));
    }

    Arr junta_4518(Object partes_332) {
final Arr r_333 = new Arr();
p36.c(partes_332, ((Fn) (eu5058, a5058) -> {
Object Ot0 = null;
Object Ot1 = null;
final Object a5058_0 = Js.arg(a5058, 0);
final Object c_334 = Js.get(a5058_0, 0.);
final Object em_335 = Js.get(a5058_0, 1.);
final Object solta_336 = Js.get(a5058_0, 2.);
final Object i_337 = Js.arg(a5058, 1);
final Object prox_338 = (Ot1 = (Ot0 = Js.get(partes_332, Js.soma(i_337, (Object) (1.)))) == null ? null : Js.get(Ot0, 1.)) != null ? Ot1 : ((Object) (1000000000.));
final double pula_339 = (((p38.g(c_334)) != null) && (solta_336 != null)) ? (((Js.n(solta_336)) - (Js.n(em_335))) - (Js.n(p37.g(c_334)))) : 0.;
if ((Js.b(i_337))) {
while (((Js.b((double) r_333.n)) && ((Js.n(p39.g(r_333.get(((double) r_333.n) - 1.)))) >= (Js.n(em_335))))) {
r_333.pop();
}
}
p41.c(p40.g(c_334), ((Fn) (eu5059, a5059) -> {
Object Ot2 = null;
final Object k_340 = Js.arg(a5059, 0);
final Object j_341 = Js.arg(a5059, 1);
final boolean s_342 = (Js.n(p42.g(k_340))) > (Js.n(((Ot2 = p43.g(c_334)) != null ? Ot2 : ((Object) (1000000000.)))));
final double t_343 = Js.n(p45.c((Js.soma(Js.soma(p44.g(k_340), em_335), (Object) ((s_342 ? pula_339 : 0.)))), (Object) (2.)));
if ((t_343 >= (Js.n(prox_338)))) {
return null;
}
if ((((pula_339 < 0.) && !(s_342)) && ((Js.n(p46.g(k_340))) > (Js.n(Js.soma(p47.g(c_334), (Object) (pula_339))))))) {
return null;
}
r_333.push((Js.b(j_341)) ? (new Jo().copiaDe(k_340).com("t", (Object) (t_343))) : (new Jo().com("ease", "linear").copiaDe(k_340).com("t", (Object) ((Js.b(i_337)) ? (t_343 + 0.01) : t_343))));
return null;
}));
if (((pula_339 > 0.) && ((Js.n(prox_338)) > (Js.n(solta_336))))) {
final Object m_344 = ((Js.from(p48.g(c_334))).reverse()).find(((Fn) (eu5060, a5060) -> {
final Object k_345 = Js.arg(a5060, 0);
return (Object) ((Js.n(p49.g(k_345))) <= (Js.n(p50.g(c_334))));
}));
r_333.push(new Jo().copiaDe(m_344).com("nome", null).com("t", solta_336).com("ease", "linear"));
r_333.sort(((Fn) (eu5061, a5061) -> {
final Object a_346 = Js.arg(a5061, 0);
final Object b_347 = Js.arg(a5061, 1);
return (Object) ((Js.n(p51.g(a_346))) - (Js.n(p52.g(b_347))));
}));
}
return null;
}));
return r_333;
    }

    Object depois_4519(Object k_364, Object em_365, Object pula_366p) {
final double pula_366 = pula_366p == null ? 1. : (Js.n(pula_366p));
return p54.c(p53.c(k_364, (Object) (pula_366)), ((Fn) (eu5062, a5062) -> {
final Object o_367 = Js.arg(a5062, 0);
return (new Jo().copiaDe(o_367).com("t", (Object) (Js.n(p56.c((Js.soma(p55.g(o_367), em_365)), (Object) (2.))))));
}));
    }

    Jo tecnica_4520(Object alma_349, Object id_350, Object nome_351, Object tecla_352, Object partes_353, Object bate_354, Object mais_355p) {
final Arr mais_355 = mais_355p == null ? (new Arr()) : ((Arr) (mais_355p));
final Arr chaves_356 = this.junta_4518(partes_353);
return new Jo(F5, (Js.s(alma_349) + (".")) + Js.s(id_350), nome_351, tecla_352, chaves_356, p57.g(chaves_356.get(((double) chaves_356.n) - 1.)), (new Arr(Js.junta(Js.esp(p58.c(bate_354, ((Fn) (eu5063, a5063) -> {
final Object a5063_0 = Js.arg(a5063, 0);
final Object t_357 = Js.get(a5063_0, 0.);
final Object n_358 = Js.get(a5063_0, 1.);
return (new Jo(F6, t_357, n_358, (Object) (1.)));
}))), Js.esp(mais_355.map(((Fn) (eu5064, a5064) -> {
final Object a5064_0 = Js.arg(a5064, 0);
final Object t_359 = Js.get(a5064_0, 0.);
final Object n_360 = Js.get(a5064_0, 1.);
return (new Jo(F7, t_359, n_360));
})))))).sort(((Fn) (eu5065, a5065) -> {
final Object a_361 = Js.arg(a5065, 0);
final Object b_362 = Js.arg(a5065, 1);
return (Object) ((Js.n(p59.g(a_361))) - (Js.n(p60.g(b_362))));
})));
    }

    Object fimDe_4521(Object c_330) {
return p63.g(Js.get(p61.g(c_330), (Js.tam(p62.g(c_330))) - 1.));
    }

    Fn exporta_4522(Object C_369) {
return ((Fn) (eu5066, a5066) -> {
final Object grava_370 = Js.arg(a5066, 0);
for (String s5631 : Js.nomes(C_369)) {
final String n_371 = s5631;
final Object d5632 = Js.get(C_369, n_371);
final Object k_372 = p64.g(d5632);
final Jo o_373 = Js.semNomes(d5632, "k");
Js.ch(grava_370, n_371, k_372, this.fimDe_4521(Js.get(C_369, n_371)), new Jo().com("enxuga", (Object) (true)).copiaDe(o_373));
}
return null;
});
    }

    private void inicio0() {
{
this.B_280 = this.m_rig.api_279;
this.G_281 = 180. / Math.PI;
}
{
this.PARADO_282 = new Jo(F0, new Arr((Object) (0.), (Object) (11.9), (Object) (0.)), new Arr((Object) (-2.2), (Object) (0.), (Object) (0.6)), new Arr((Object) (2.2), (Object) (0.), (Object) (-0.6)), new Arr((Object) (30.), (Object) (-84.)), new Arr((Object) (-30.), (Object) (-84.)), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (1.), (Object) (1.), new Arr((Object) (0.), (Object) (0.), (Object) (0.)), new Arr((Object) (0.), (Object) (0.), (Object) (0.)), (Object) (0.), (Object) (0.));
}
{
this.FIM_283 = new Jo().copiaDe(this.PARADO_282).com("ease", "inout");
}
{
this.BASE_284 = new Jo(F1, (Object) (0.), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (1.), (Object) (1.), new Arr((Object) (0.), (Object) (0.), (Object) (0.)), new Arr((Object) (0.), (Object) (0.), (Object) (0.)), (Object) (0.), (Object) (0.));
}
{
this.CINTURA_288 = new Jo(F2, new Arr((Object) (-128.), (Object) (-52.)), (Object) (0.8));
}
{
this.api_374 = new Jo(F3, this.B_280, this.PARADO_282, this.FIM_283, this.BASE_284, ((Fn) (e_, a_) -> (Object) (this.PASSO_4514(Js.arg(a_, 0),Js.arg(a_, 1)))), this.CINTURA_288, ((Fn) (e_, a_) -> this.maos_4515((Jo) (Js.arg(a_, 0)),Js.arg(a_, 1))), ((Fn) (e_, a_) -> this.treme_4516(Js.arg(a_, 0),Js.arg(a_, 1),Js.arg(a_, 2),Js.arg(a_, 3))), ((Fn) (e_, a_) -> this.dispara_4517(Js.arg(a_, 0),Js.arg(a_, 1),Js.arg(a_, 2),Js.arg(a_, 3))), ((Fn) (e_, a_) -> this.junta_4518(Js.arg(a_, 0))), ((Fn) (e_, a_) -> this.depois_4519(Js.arg(a_, 0),Js.arg(a_, 1),Js.arg(a_, 2))), ((Fn) (e_, a_) -> this.tecnica_4520(Js.arg(a_, 0),Js.arg(a_, 1),Js.arg(a_, 2),Js.arg(a_, 3),Js.arg(a_, 4),Js.arg(a_, 5),Js.arg(a_, 6))), ((Fn) (e_, a_) -> this.fimDe_4521(Js.arg(a_, 0))), ((Fn) (e_, a_) -> this.exporta_4522(Js.arg(a_, 0))));
}
    }
}
