// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.cla;

import com.starkinhon.poderes.teatro.*;

@SuppressWarnings({"unused", "RedundantCast", "unchecked"})
public final class Comum {
    Rig m_rig;
    private static final Ps p1 = new Ps("toFixed");
    private static final Ps p2 = new Ps("r");
    private static final Ps p3 = new Ps("l");
    private static final Ps p4 = new Ps("body");
    private static final Ps p5 = new Ps("pos");
    private static final Ps p6 = new Ps("clone");
    private static final Ps p7 = new Ps("set");
    private static final Ps p8 = new Ps("sub");
    private static final Ps p9 = new Ps("pos");
    private static final Ps p10 = new Ps("length");
    private static final Ps p11 = new Ps("yaw");
    private static final Ps p12 = new Ps("cy");
    private static final Ps p13 = new Ps("x");
    private static final Ps p14 = new Ps("z");
    private static final Ps p15 = new Ps("x");
    private static final Ps p16 = new Ps("z");
    private static final Ps p17 = new Ps("y");
    private static final Ps p18 = new Ps("passo");
    private static final Ps p19 = new Ps("forca");
    private static final Ps p20 = new Ps("nome");
    private static final Ps p21 = new Ps("toFixed");
    private static final Ps p22 = new Ps("lean");
    private static final Ps p23 = new Ps("hip");
    private static final Ps p24 = new Ps("hip");
    private static final Ps p25 = new Ps("hip");
    private static final Ps p26 = new Ps("ra");
    private static final Ps p27 = new Ps("ra");
    private static final Ps p28 = new Ps("la");
    private static final Ps p29 = new Ps("la");
    private static final Ps p30 = new Ps("nome");
    private static final Ps p31 = new Ps("meio");
    private static final Ps p32 = new Ps("forca");
    private static final Ps p33 = new Ps("passo");
    private static final Ps p34 = new Ps("baixa");
    private static final Ps p35 = new Ps("nomeSegura");
    private static final Ps p36 = new Ps("hip");
    private static final Ps p37 = new Ps("hip");
    private static final Ps p38 = new Ps("hip");
    private static final Ps p39 = new Ps("lean");
    private static final Ps p40 = new Ps("fr");
    private static final Ps p41 = new Ps("map");
    private static final Ps p42 = new Ps("fl");
    private static final Ps p43 = new Ps("map");
    private static final Ps p44 = new Ps("forEach");
    private static final Ps p45 = new Ps("soltar");
    private static final Ps p46 = new Ps("soltar");
    private static final Ps p47 = new Ps("t");
    private static final Ps p48 = new Ps("k");
    private static final Ps p49 = new Ps("forEach");
    private static final Ps p50 = new Ps("t");
    private static final Ps p51 = new Ps("soltar");
    private static final Ps p52 = new Ps("t");
    private static final Ps p53 = new Ps("toFixed");
    private static final Ps p54 = new Ps("t");
    private static final Ps p55 = new Ps("soltar");
    private static final Ps p56 = new Ps("k");
    private static final Ps p57 = new Ps("t");
    private static final Ps p58 = new Ps("soltar");
    private static final Ps p59 = new Ps("t");
    private static final Ps p60 = new Ps("t");
    private static final Ps p61 = new Ps("slice");
    private static final Ps p62 = new Ps("map");
    private static final Ps p63 = new Ps("t");
    private static final Ps p64 = new Ps("toFixed");
    private static final Ps p65 = new Ps("t");
    private static final Ps p66 = new Ps("map");
    private static final Ps p67 = new Ps("t");
    private static final Ps p68 = new Ps("t");
    private static final Ps p69 = new Ps("k");
    private static final Ps p70 = new Ps("k");
    private static final Ps p71 = new Ps("t");
    private static final Ps p72 = new Ps("k");
    private static final Forma F0 = Forma.de("hip", "fr", "fl", "ra", "la", "yaw", "cy", "lean", "tilt", "hp", "xr", "xl", "sr", "sl", "re", "le");
    private static final Forma F1 = Forma.de("yaw", "cy", "lean", "tilt", "hp", "xr", "xl", "sr", "sl", "re", "le");
    private static final Forma F2 = Forma.de("la", "le");
    private static final Forma F3 = Forma.de("B", "PARADO", "FIM", "BASE", "PASSO", "CINTURA", "maos", "treme", "dispara", "junta", "depois", "tecnica", "fimDe", "exporta");
    private static final Forma F4 = Forma.de("passo", "forca", "nome");
    private static final Forma F5 = Forma.de("id", "nome", "tecla", "chaves", "fim", "marcas");
    private static final Forma F6 = Forma.de("t", "n", "hit");
    private static final Forma F7 = Forma.de("t", "n");
    Jo B_283;
    double G_284 = Double.NaN;
    Jo PARADO_285;
    Jo FIM_286;
    Jo BASE_287;
    Jo CINTURA_291;
    Jo api_377;

    void liga(Tudo t) {
        m_rig = t.rig;
    }
    void inicia() {
        inicio0();
    }


    double PASSO_4650(Object h_289, Object z_290) {
return Js.n(p1.c((Js.soma(z_290, (Object) (Math.sqrt(139. - ((Js.n(h_289)) * (Js.n(h_289))))))), (Object) (1.)));
    }

    Jo maos_4651(Object p_293, Object a4651_1) {
final Object r_294 = p2.g(a4651_1);
final Object l_295 = p3.g(a4651_1);
final Jo o_296 = new Jo().copiaDe(p_293);
{
final Arr l5775 = new Arr(new Arr(r_294, "armR", "ra", "xr"), new Arr(l_295, "armL", "la", "xl"));
for (int i5775 = 0; i5775 < l5775.n; i5775++) {
final Object d5776 = l5775.a[i5775];
final Object alvo_297 = Js.get(d5776, 0.);
final Object osso_298 = Js.get(d5776, 1.);
final Object a_299 = Js.get(d5776, 2.);
final Object x_300 = Js.get(d5776, 3.);
if (!((Js.b(alvo_297)))) {
continue;
}
final Jo s_301 = this.m_rig.solve_4647(this.m_rig.fill_4646(new Arr(new Jo().com("t", (Object) (0.)).copiaDe(o_296), new Jo().com("t", (Object) (9.)).copiaDe(o_296))), 5.);
final Object v_302 = p8.c(p7.c(p6.c(p5.g(p4.g(s_301))), Js.junta(Js.esp(alvo_297))), p9.g(Js.get(s_301, osso_298)));
final Object n_303 = p10.c(v_302);
final double c_304 = (Js.n((Js.soma(p11.g(o_296), p12.g(o_296))))) / this.G_284;
final double X_305 = ((Js.n(p13.g(v_302))) * (Js.cos(c_304))) - ((Js.n(p14.g(v_302))) * (Js.sin(c_304)));
final double Z_306 = ((Js.n(p15.g(v_302))) * (Js.sin(c_304))) + ((Js.n(p16.g(v_302))) * (Js.cos(c_304)));
Js.nada((Arr) (Js.put(o_296, a_299, new Arr((Object) (Js.n(Js.fixo(((Js.atan2(-X_305, Z_306)) * this.G_284), 1.))), (Object) (Js.n(Js.fixo(((Js.asin((Js.n(p17.g(v_302))) / (Js.n(n_303)))) * this.G_284), 1.)))))));
Js.n(Js.put(o_296, x_300, (Object) (Js.n(Js.fixo(Math.max(0.8, Math.min(1.24, (Js.n(n_303)) / 10.)), 3.)))));
}
}
return o_296;
    }

    Arr treme_4652(Object p_308, Object de_309, Object ate_310, Object a4652_3) {
Object Ot0 = null;
Object Ot1 = null;
final Object a4652_3d = a4652_3 == null ? (new Jo()) : a4652_3;
final Object passo_311 = (Ot0 = p18.g(a4652_3d)) == null ? ((Object) (2.)) : Ot0;
final Object forca_312 = (Ot1 = p19.g(a4652_3d)) == null ? ((Object) (1.)) : Ot1;
final Object nome_313 = p20.g(a4652_3d);
final Arr l_314 = new Arr();
final double n_315 = Math.max(1., Js.round((((Js.n(ate_310)) - (Js.n(de_309)))) / (Js.n(passo_311))));
{
double i_316 = 1.;
for (; (i_316 <= n_315); i_316 = i_316 + 1.) {
final double d_317 = (i_316 == n_315) ? 0. : ((((Js.b(i_316 % 2.)) ? 1. : (-1.))) * (Js.n(forca_312)));
l_314.push(new Jo().com("t", (Object) (Js.n(p21.c((Js.soma(de_309, (Object) (((((Js.n(ate_310)) - (Js.n(de_309)))) * i_316) / n_315))), (Object) (2.))))).com("nome", (i_316 == 1.) ? nome_313 : null).copiaDe(p_308).com("lean", Js.soma(p22.g(p_308), (Object) (0.7 * d_317))).com("hip", new Arr(Js.get(p23.g(p_308), 0.), (Object) ((Js.n(Js.get(p24.g(p_308), 1.))) - (0.1 * d_317)), Js.get(p25.g(p_308), 2.))).com("ra", new Arr(Js.get(p26.g(p_308), 0.), Js.soma(Js.get(p27.g(p_308), 1.), (Object) (0.8 * d_317)))).com("la", new Arr(Js.get(p28.g(p_308), 0.), Js.soma(Js.get(p29.g(p_308), 1.), (Object) (0.8 * d_317)))).com("ease", "inout"));
}
}
return l_314;
    }

    Arr dispara_4653(Object carga_319, Object golpe_320, Object segura_321, Object a4653_3) {
Object Ot0 = null;
Object Ot1 = null;
Object Ot2 = null;
Object Ot3 = null;
final Object nome_322 = p30.g(a4653_3);
final Object meio_323 = p31.g(a4653_3);
final Object forca_324 = (Ot0 = p32.g(a4653_3)) == null ? ((Object) (0.8)) : Ot0;
final Object passo_325 = (Ot1 = p33.g(a4653_3)) == null ? ((Object) (2.5)) : Ot1;
final Object baixa_326 = (Ot2 = p34.g(a4653_3)) == null ? (new Jo()) : Ot2;
final Object nomeSegura_327 = (Ot3 = p35.g(a4653_3)) == null ? ("Segura o feixe") : Ot3;
return new Arr(Js.junta(new Jo().com("t", (Object) (0.)).copiaDe(carga_319), Js.esp(((Js.b(meio_323)) ? (new Arr(new Jo().com("t", (Object) (1.)).copiaDe(meio_323).com("ease", "in"))) : (new Arr()))), new Jo().com("t", (Object) (2.)).com("nome", nome_322).copiaDe(golpe_320).com("xr", (Object) (1.2)).com("xl", (Object) (1.2)).com("ease", (Js.b(meio_323)) ? ("linear") : ("in")), new Jo().com("t", (Object) (5.)).copiaDe(golpe_320).com("hip", new Arr(Js.get(p36.g(golpe_320), 0.), (Object) ((Js.n(Js.get(p37.g(golpe_320), 1.))) - 0.2), (Object) ((Js.n(Js.get(p38.g(golpe_320), 2.))) - 0.9))).com("lean", (Object) ((Js.n(p39.g(golpe_320))) - 3.)).com("ease", "out"), new Jo().com("t", (Object) (9.)).copiaDe(golpe_320).com("ease", "inout"), Js.esp(this.treme_4652(golpe_320, (Object) (9.), segura_321, new Jo(F4, passo_325, forca_324, nomeSegura_327))), new Jo().com("t", Js.soma(segura_321, (Object) (6.))).com("nome", "Baixa os braços").copiaDe(this.BASE_287).com("hip", new Arr((Object) (0.), (Object) (10.4), (Object) (0.))).com("fr", p41.c(p40.g(golpe_320), ((Fn) (eu5114, a5114) -> {
final Object x_328 = Js.arg(a5114, 0);
final Object i_329 = Js.arg(a5114, 1);
return (Object) ((Js.eq(i_329, 2.)) ? ((Js.n(x_328)) * 0.5) : ((Js.n(x_328)) * 0.9));
}))).com("fl", p43.c(p42.g(golpe_320), ((Fn) (eu5115, a5115) -> {
final Object x_330 = Js.arg(a5115, 0);
final Object i_331 = Js.arg(a5115, 1);
return (Object) ((Js.eq(i_331, 2.)) ? ((Js.n(x_330)) * 0.5) : ((Js.n(x_330)) * 0.9));
}))).com("cy", (Object) (-4.)).com("lean", (Object) (10.)).com("ra", new Arr((Object) (14.), (Object) (-48.))).com("la", new Arr((Object) (-14.), (Object) (-48.))).com("hp", (Object) (-4.)).com("ease", "inout").copiaDe(baixa_326), new Jo().com("t", Js.soma(segura_321, (Object) (14.))).copiaDe(this.FIM_286)));
    }

    Arr junta_4654(Object partes_335) {
final Arr r_336 = new Arr();
p44.c(partes_335, ((Fn) (eu5116, a5116) -> {
Object Ot0 = null;
Object Ot1 = null;
final Object a5116_0 = Js.arg(a5116, 0);
final Object c_337 = Js.get(a5116_0, 0.);
final Object em_338 = Js.get(a5116_0, 1.);
final Object solta_339 = Js.get(a5116_0, 2.);
final Object i_340 = Js.arg(a5116, 1);
final Object prox_341 = (Ot1 = (Ot0 = Js.get(partes_335, Js.soma(i_340, (Object) (1.)))) == null ? null : Js.get(Ot0, 1.)) != null ? Ot1 : ((Object) (1000000000.));
final double pula_342 = (((p46.g(c_337)) != null) && (solta_339 != null)) ? (((Js.n(solta_339)) - (Js.n(em_338))) - (Js.n(p45.g(c_337)))) : 0.;
if ((Js.b(i_340))) {
while (((Js.b((double) r_336.n)) && ((Js.n(p47.g(r_336.get(((double) r_336.n) - 1.)))) >= (Js.n(em_338))))) {
r_336.pop();
}
}
p49.c(p48.g(c_337), ((Fn) (eu5117, a5117) -> {
Object Ot2 = null;
final Object k_343 = Js.arg(a5117, 0);
final Object j_344 = Js.arg(a5117, 1);
final boolean s_345 = (Js.n(p50.g(k_343))) > (Js.n(((Ot2 = p51.g(c_337)) != null ? Ot2 : ((Object) (1000000000.)))));
final double t_346 = Js.n(p53.c((Js.soma(Js.soma(p52.g(k_343), em_338), (Object) ((s_345 ? pula_342 : 0.)))), (Object) (2.)));
if ((t_346 >= (Js.n(prox_341)))) {
return null;
}
if ((((pula_342 < 0.) && !(s_345)) && ((Js.n(p54.g(k_343))) > (Js.n(Js.soma(p55.g(c_337), (Object) (pula_342))))))) {
return null;
}
r_336.push((Js.b(j_344)) ? (new Jo().copiaDe(k_343).com("t", (Object) (t_346))) : (new Jo().com("ease", "linear").copiaDe(k_343).com("t", (Object) ((Js.b(i_340)) ? (t_346 + 0.01) : t_346))));
return null;
}));
if (((pula_342 > 0.) && ((Js.n(prox_341)) > (Js.n(solta_339))))) {
final Object m_347 = ((Js.from(p56.g(c_337))).reverse()).find(((Fn) (eu5118, a5118) -> {
final Object k_348 = Js.arg(a5118, 0);
return (Object) ((Js.n(p57.g(k_348))) <= (Js.n(p58.g(c_337))));
}));
r_336.push(new Jo().copiaDe(m_347).com("nome", null).com("t", solta_339).com("ease", "linear"));
r_336.sort(((Fn) (eu5119, a5119) -> {
final Object a_349 = Js.arg(a5119, 0);
final Object b_350 = Js.arg(a5119, 1);
return (Object) ((Js.n(p59.g(a_349))) - (Js.n(p60.g(b_350))));
}));
}
return null;
}));
return r_336;
    }

    Object depois_4655(Object k_367, Object em_368, Object pula_369p) {
final double pula_369 = pula_369p == null ? 1. : (Js.n(pula_369p));
return p62.c(p61.c(k_367, (Object) (pula_369)), ((Fn) (eu5120, a5120) -> {
final Object o_370 = Js.arg(a5120, 0);
return (new Jo().copiaDe(o_370).com("t", (Object) (Js.n(p64.c((Js.soma(p63.g(o_370), em_368)), (Object) (2.))))));
}));
    }

    Jo tecnica_4656(Object alma_352, Object id_353, Object nome_354, Object tecla_355, Object partes_356, Object bate_357, Object mais_358p) {
final Arr mais_358 = mais_358p == null ? (new Arr()) : ((Arr) (mais_358p));
final Arr chaves_359 = this.junta_4654(partes_356);
return new Jo(F5, (Js.s(alma_352) + (".")) + Js.s(id_353), nome_354, tecla_355, chaves_359, p65.g(chaves_359.get(((double) chaves_359.n) - 1.)), (new Arr(Js.junta(Js.esp(p66.c(bate_357, ((Fn) (eu5121, a5121) -> {
final Object a5121_0 = Js.arg(a5121, 0);
final Object t_360 = Js.get(a5121_0, 0.);
final Object n_361 = Js.get(a5121_0, 1.);
return (new Jo(F6, t_360, n_361, (Object) (1.)));
}))), Js.esp(mais_358.map(((Fn) (eu5122, a5122) -> {
final Object a5122_0 = Js.arg(a5122, 0);
final Object t_362 = Js.get(a5122_0, 0.);
final Object n_363 = Js.get(a5122_0, 1.);
return (new Jo(F7, t_362, n_363));
})))))).sort(((Fn) (eu5123, a5123) -> {
final Object a_364 = Js.arg(a5123, 0);
final Object b_365 = Js.arg(a5123, 1);
return (Object) ((Js.n(p67.g(a_364))) - (Js.n(p68.g(b_365))));
})));
    }

    Object fimDe_4657(Object c_333) {
return p71.g(Js.get(p69.g(c_333), (Js.tam(p70.g(c_333))) - 1.));
    }

    Fn exporta_4658(Object C_372) {
return ((Fn) (eu5124, a5124) -> {
final Object grava_373 = Js.arg(a5124, 0);
for (String s5777 : Js.nomes(C_372)) {
final String n_374 = s5777;
final Object d5778 = Js.get(C_372, n_374);
final Object k_375 = p72.g(d5778);
final Jo o_376 = Js.semNomes(d5778, "k");
Js.ch(grava_373, n_374, k_375, this.fimDe_4657(Js.get(C_372, n_374)), new Jo().com("enxuga", (Object) (true)).copiaDe(o_376));
}
return null;
});
    }

    private void inicio0() {
{
this.B_283 = this.m_rig.api_282;
this.G_284 = 180. / Math.PI;
}
{
this.PARADO_285 = new Jo(F0, new Arr((Object) (0.), (Object) (11.9), (Object) (0.)), new Arr((Object) (-2.2), (Object) (0.), (Object) (0.6)), new Arr((Object) (2.2), (Object) (0.), (Object) (-0.6)), new Arr((Object) (30.), (Object) (-84.)), new Arr((Object) (-30.), (Object) (-84.)), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (1.), (Object) (1.), new Arr((Object) (0.), (Object) (0.), (Object) (0.)), new Arr((Object) (0.), (Object) (0.), (Object) (0.)), (Object) (0.), (Object) (0.));
}
{
this.FIM_286 = new Jo().copiaDe(this.PARADO_285).com("ease", "inout");
}
{
this.BASE_287 = new Jo(F1, (Object) (0.), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (1.), (Object) (1.), new Arr((Object) (0.), (Object) (0.), (Object) (0.)), new Arr((Object) (0.), (Object) (0.), (Object) (0.)), (Object) (0.), (Object) (0.));
}
{
this.CINTURA_291 = new Jo(F2, new Arr((Object) (-128.), (Object) (-52.)), (Object) (0.8));
}
{
this.api_377 = new Jo(F3, this.B_283, this.PARADO_285, this.FIM_286, this.BASE_287, ((Fn) (e_, a_) -> (Object) (this.PASSO_4650(Js.arg(a_, 0),Js.arg(a_, 1)))), this.CINTURA_291, ((Fn) (e_, a_) -> this.maos_4651(Js.arg(a_, 0),Js.arg(a_, 1))), ((Fn) (e_, a_) -> this.treme_4652(Js.arg(a_, 0),Js.arg(a_, 1),Js.arg(a_, 2),Js.arg(a_, 3))), ((Fn) (e_, a_) -> this.dispara_4653(Js.arg(a_, 0),Js.arg(a_, 1),Js.arg(a_, 2),Js.arg(a_, 3))), ((Fn) (e_, a_) -> this.junta_4654(Js.arg(a_, 0))), ((Fn) (e_, a_) -> this.depois_4655(Js.arg(a_, 0),Js.arg(a_, 1),Js.arg(a_, 2))), ((Fn) (e_, a_) -> this.tecnica_4656(Js.arg(a_, 0),Js.arg(a_, 1),Js.arg(a_, 2),Js.arg(a_, 3),Js.arg(a_, 4),Js.arg(a_, 5),Js.arg(a_, 6))), ((Fn) (e_, a_) -> this.fimDe_4657(Js.arg(a_, 0))), ((Fn) (e_, a_) -> this.exporta_4658(Js.arg(a_, 0))));
}
    }
}
