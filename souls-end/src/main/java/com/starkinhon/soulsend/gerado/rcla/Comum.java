// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.rcla;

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


    double PASSO_4162(Object h_286, Object z_287) {
return Js.n(p1.c((Js.soma(z_287, (Object) (Math.sqrt(139. - ((Js.n(h_286)) * (Js.n(h_286))))))), (Object) (1.)));
    }

    Jo maos_4163(Object p_290, Object a4163_1) {
final Object r_291 = p2.g(a4163_1);
final Object l_292 = p3.g(a4163_1);
final Jo o_293 = new Jo().copiaDe(p_290);
{
final Arr l5289 = new Arr(new Arr(r_291, "armR", "ra", "xr"), new Arr(l_292, "armL", "la", "xl"));
for (int i5289 = 0; i5289 < l5289.n; i5289++) {
final Object d5290 = l5289.a[i5289];
final Object alvo_294 = Js.get(d5290, 0.);
final Object osso_295 = Js.get(d5290, 1.);
final Object a_296 = Js.get(d5290, 2.);
final Object x_297 = Js.get(d5290, 3.);
if (!((Js.b(alvo_294)))) {
continue;
}
final Jo s_298 = this.m_rig.solve_4159(this.m_rig.fill_4158(new Arr(new Jo().com("t", (Object) (0.)).copiaDe(o_293), new Jo().com("t", (Object) (9.)).copiaDe(o_293))), 5.);
final Object v_299 = p8.c(p7.c(p6.c(p5.g(p4.g(s_298))), Js.junta(Js.esp(alvo_294))), p9.g(Js.get(s_298, osso_295)));
final Object n_300 = p10.c(v_299);
final double c_301 = (Js.n((Js.soma(p11.g(o_293), p12.g(o_293))))) / this.G_281;
final double X_302 = ((Js.n(p13.g(v_299))) * (Js.cos(c_301))) - ((Js.n(p14.g(v_299))) * (Js.sin(c_301)));
final double Z_303 = ((Js.n(p15.g(v_299))) * (Js.sin(c_301))) + ((Js.n(p16.g(v_299))) * (Js.cos(c_301)));
Js.nada((Arr) (Js.put(o_293, a_296, new Arr((Object) (Js.n(Js.fixo(((Js.atan2(-X_302, Z_303)) * this.G_281), 1.))), (Object) (Js.n(Js.fixo(((Js.asin((Js.n(p17.g(v_299))) / (Js.n(n_300)))) * this.G_281), 1.)))))));
Js.n(Js.put(o_293, x_297, (Object) (Js.n(Js.fixo(Math.max(0.8, Math.min(1.24, (Js.n(n_300)) / 10.)), 3.)))));
}
}
return o_293;
    }

    Arr treme_4164(Object p_305, Object de_306, Object ate_307, Object a4164_3) {
Object Ot0 = null;
Object Ot1 = null;
final Object a4164_3d = a4164_3 == null ? (new Jo()) : a4164_3;
final Object passo_308 = (Ot0 = p18.g(a4164_3d)) == null ? ((Object) (2.)) : Ot0;
final Object forca_309 = (Ot1 = p19.g(a4164_3d)) == null ? ((Object) (1.)) : Ot1;
final Object nome_310 = p20.g(a4164_3d);
final Arr l_311 = new Arr();
final double n_312 = Math.max(1., Js.round((((Js.n(ate_307)) - (Js.n(de_306)))) / (Js.n(passo_308))));
{
double i_313 = 1.;
for (; (i_313 <= n_312); i_313 = i_313 + 1.) {
final double d_314 = (i_313 == n_312) ? 0. : ((((Js.b(i_313 % 2.)) ? 1. : (-1.))) * (Js.n(forca_309)));
l_311.push(new Jo().com("t", (Object) (Js.n(p21.c((Js.soma(de_306, (Object) (((((Js.n(ate_307)) - (Js.n(de_306)))) * i_313) / n_312))), (Object) (2.))))).com("nome", (i_313 == 1.) ? nome_310 : null).copiaDe(p_305).com("lean", Js.soma(p22.g(p_305), (Object) (0.7 * d_314))).com("hip", new Arr(Js.get(p23.g(p_305), 0.), (Object) ((Js.n(Js.get(p24.g(p_305), 1.))) - (0.1 * d_314)), Js.get(p25.g(p_305), 2.))).com("ra", new Arr(Js.get(p26.g(p_305), 0.), Js.soma(Js.get(p27.g(p_305), 1.), (Object) (0.8 * d_314)))).com("la", new Arr(Js.get(p28.g(p_305), 0.), Js.soma(Js.get(p29.g(p_305), 1.), (Object) (0.8 * d_314)))).com("ease", "inout"));
}
}
return l_311;
    }

    Arr dispara_4165(Object carga_316, Object golpe_317, Object segura_318, Object a4165_3) {
Object Ot0 = null;
Object Ot1 = null;
Object Ot2 = null;
Object Ot3 = null;
final Object nome_319 = p30.g(a4165_3);
final Object meio_320 = p31.g(a4165_3);
final Object forca_321 = (Ot0 = p32.g(a4165_3)) == null ? ((Object) (0.8)) : Ot0;
final Object passo_322 = (Ot1 = p33.g(a4165_3)) == null ? ((Object) (2.5)) : Ot1;
final Object baixa_323 = (Ot2 = p34.g(a4165_3)) == null ? (new Jo()) : Ot2;
final Object nomeSegura_324 = (Ot3 = p35.g(a4165_3)) == null ? ("Segura o feixe") : Ot3;
return new Arr(Js.junta(new Jo().com("t", (Object) (0.)).copiaDe(carga_316), Js.esp(((Js.b(meio_320)) ? (new Arr(new Jo().com("t", (Object) (1.)).copiaDe(meio_320).com("ease", "in"))) : (new Arr()))), new Jo().com("t", (Object) (2.)).com("nome", nome_319).copiaDe(golpe_317).com("xr", (Object) (1.2)).com("xl", (Object) (1.2)).com("ease", (Js.b(meio_320)) ? ("linear") : ("in")), new Jo().com("t", (Object) (5.)).copiaDe(golpe_317).com("hip", new Arr(Js.get(p36.g(golpe_317), 0.), (Object) ((Js.n(Js.get(p37.g(golpe_317), 1.))) - 0.2), (Object) ((Js.n(Js.get(p38.g(golpe_317), 2.))) - 0.9))).com("lean", (Object) ((Js.n(p39.g(golpe_317))) - 3.)).com("ease", "out"), new Jo().com("t", (Object) (9.)).copiaDe(golpe_317).com("ease", "inout"), Js.esp(this.treme_4164(golpe_317, (Object) (9.), segura_318, new Jo(F4, passo_322, forca_321, nomeSegura_324))), new Jo().com("t", Js.soma(segura_318, (Object) (6.))).com("nome", "Baixa os braços").copiaDe(this.BASE_284).com("hip", new Arr((Object) (0.), (Object) (10.4), (Object) (0.))).com("fr", p41.c(p40.g(golpe_317), ((Fn) (eu4585, a4585) -> {
final Object x_325 = Js.arg(a4585, 0);
final Object i_326 = Js.arg(a4585, 1);
return (Object) ((Js.eq(i_326, 2.)) ? ((Js.n(x_325)) * 0.5) : ((Js.n(x_325)) * 0.9));
}))).com("fl", p43.c(p42.g(golpe_317), ((Fn) (eu4586, a4586) -> {
final Object x_327 = Js.arg(a4586, 0);
final Object i_328 = Js.arg(a4586, 1);
return (Object) ((Js.eq(i_328, 2.)) ? ((Js.n(x_327)) * 0.5) : ((Js.n(x_327)) * 0.9));
}))).com("cy", (Object) (-4.)).com("lean", (Object) (10.)).com("ra", new Arr((Object) (14.), (Object) (-48.))).com("la", new Arr((Object) (-14.), (Object) (-48.))).com("hp", (Object) (-4.)).com("ease", "inout").copiaDe(baixa_323), new Jo().com("t", Js.soma(segura_318, (Object) (14.))).copiaDe(this.FIM_283)));
    }

    Arr junta_4166(Object partes_332) {
final Arr r_333 = new Arr();
p44.c(partes_332, ((Fn) (eu4587, a4587) -> {
Object Ot0 = null;
Object Ot1 = null;
final Object a4587_0 = Js.arg(a4587, 0);
final Object c_334 = Js.get(a4587_0, 0.);
final Object em_335 = Js.get(a4587_0, 1.);
final Object solta_336 = Js.get(a4587_0, 2.);
final Object i_337 = Js.arg(a4587, 1);
final Object prox_338 = (Ot1 = (Ot0 = Js.get(partes_332, Js.soma(i_337, (Object) (1.)))) == null ? null : Js.get(Ot0, 1.)) != null ? Ot1 : ((Object) (1000000000.));
final double pula_339 = (((p46.g(c_334)) != null) && (solta_336 != null)) ? (((Js.n(solta_336)) - (Js.n(em_335))) - (Js.n(p45.g(c_334)))) : 0.;
if ((Js.b(i_337))) {
while (((Js.b((double) r_333.n)) && ((Js.n(p47.g(r_333.get(((double) r_333.n) - 1.)))) >= (Js.n(em_335))))) {
r_333.pop();
}
}
p49.c(p48.g(c_334), ((Fn) (eu4588, a4588) -> {
Object Ot2 = null;
final Object k_340 = Js.arg(a4588, 0);
final Object j_341 = Js.arg(a4588, 1);
final boolean s_342 = (Js.n(p50.g(k_340))) > (Js.n(((Ot2 = p51.g(c_334)) != null ? Ot2 : ((Object) (1000000000.)))));
final double t_343 = Js.n(p53.c((Js.soma(Js.soma(p52.g(k_340), em_335), (Object) ((s_342 ? pula_339 : 0.)))), (Object) (2.)));
if ((t_343 >= (Js.n(prox_338)))) {
return null;
}
if ((((pula_339 < 0.) && !(s_342)) && ((Js.n(p54.g(k_340))) > (Js.n(Js.soma(p55.g(c_334), (Object) (pula_339))))))) {
return null;
}
r_333.push((Js.b(j_341)) ? (new Jo().copiaDe(k_340).com("t", (Object) (t_343))) : (new Jo().com("ease", "linear").copiaDe(k_340).com("t", (Object) ((Js.b(i_337)) ? (t_343 + 0.01) : t_343))));
return null;
}));
if (((pula_339 > 0.) && ((Js.n(prox_338)) > (Js.n(solta_336))))) {
final Object m_344 = ((Js.from(p56.g(c_334))).reverse()).find(((Fn) (eu4589, a4589) -> {
final Object k_345 = Js.arg(a4589, 0);
return (Object) ((Js.n(p57.g(k_345))) <= (Js.n(p58.g(c_334))));
}));
r_333.push(new Jo().copiaDe(m_344).com("nome", null).com("t", solta_336).com("ease", "linear"));
r_333.sort(((Fn) (eu4590, a4590) -> {
final Object a_346 = Js.arg(a4590, 0);
final Object b_347 = Js.arg(a4590, 1);
return (Object) ((Js.n(p59.g(a_346))) - (Js.n(p60.g(b_347))));
}));
}
return null;
}));
return r_333;
    }

    Object depois_4167(Object k_364, Object em_365, Object pula_366p) {
final double pula_366 = pula_366p == null ? 1. : (Js.n(pula_366p));
return p62.c(p61.c(k_364, (Object) (pula_366)), ((Fn) (eu4591, a4591) -> {
final Object o_367 = Js.arg(a4591, 0);
return (new Jo().copiaDe(o_367).com("t", (Object) (Js.n(p64.c((Js.soma(p63.g(o_367), em_365)), (Object) (2.))))));
}));
    }

    Jo tecnica_4168(Object alma_349, Object id_350, Object nome_351, Object tecla_352, Object partes_353, Object bate_354, Object mais_355p) {
final Arr mais_355 = mais_355p == null ? (new Arr()) : ((Arr) (mais_355p));
final Arr chaves_356 = this.junta_4166(partes_353);
return new Jo(F5, (Js.s(alma_349) + (".")) + Js.s(id_350), nome_351, tecla_352, chaves_356, p65.g(chaves_356.get(((double) chaves_356.n) - 1.)), (new Arr(Js.junta(Js.esp(p66.c(bate_354, ((Fn) (eu4592, a4592) -> {
final Object a4592_0 = Js.arg(a4592, 0);
final Object t_357 = Js.get(a4592_0, 0.);
final Object n_358 = Js.get(a4592_0, 1.);
return (new Jo(F6, t_357, n_358, (Object) (1.)));
}))), Js.esp(mais_355.map(((Fn) (eu4593, a4593) -> {
final Object a4593_0 = Js.arg(a4593, 0);
final Object t_359 = Js.get(a4593_0, 0.);
final Object n_360 = Js.get(a4593_0, 1.);
return (new Jo(F7, t_359, n_360));
})))))).sort(((Fn) (eu4594, a4594) -> {
final Object a_361 = Js.arg(a4594, 0);
final Object b_362 = Js.arg(a4594, 1);
return (Object) ((Js.n(p67.g(a_361))) - (Js.n(p68.g(b_362))));
})));
    }

    Object fimDe_4169(Object c_330) {
return p71.g(Js.get(p69.g(c_330), (Js.tam(p70.g(c_330))) - 1.));
    }

    Fn exporta_4170(Object C_369) {
return ((Fn) (eu4595, a4595) -> {
final Object grava_370 = Js.arg(a4595, 0);
for (String s5291 : Js.nomes(C_369)) {
final String n_371 = s5291;
final Object d5292 = Js.get(C_369, n_371);
final Object k_372 = p72.g(d5292);
final Jo o_373 = Js.semNomes(d5292, "k");
Js.ch(grava_370, n_371, k_372, this.fimDe_4169(Js.get(C_369, n_371)), new Jo().com("enxuga", (Object) (true)).copiaDe(o_373));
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
this.api_374 = new Jo(F3, this.B_280, this.PARADO_282, this.FIM_283, this.BASE_284, ((Fn) (e_, a_) -> (Object) (this.PASSO_4162(Js.arg(a_, 0),Js.arg(a_, 1)))), this.CINTURA_288, ((Fn) (e_, a_) -> this.maos_4163(Js.arg(a_, 0),Js.arg(a_, 1))), ((Fn) (e_, a_) -> this.treme_4164(Js.arg(a_, 0),Js.arg(a_, 1),Js.arg(a_, 2),Js.arg(a_, 3))), ((Fn) (e_, a_) -> this.dispara_4165(Js.arg(a_, 0),Js.arg(a_, 1),Js.arg(a_, 2),Js.arg(a_, 3))), ((Fn) (e_, a_) -> this.junta_4166(Js.arg(a_, 0))), ((Fn) (e_, a_) -> this.depois_4167(Js.arg(a_, 0),Js.arg(a_, 1),Js.arg(a_, 2))), ((Fn) (e_, a_) -> this.tecnica_4168(Js.arg(a_, 0),Js.arg(a_, 1),Js.arg(a_, 2),Js.arg(a_, 3),Js.arg(a_, 4),Js.arg(a_, 5),Js.arg(a_, 6))), ((Fn) (e_, a_) -> this.fimDe_4169(Js.arg(a_, 0))), ((Fn) (e_, a_) -> this.exporta_4170(Js.arg(a_, 0))));
}
    }
}
