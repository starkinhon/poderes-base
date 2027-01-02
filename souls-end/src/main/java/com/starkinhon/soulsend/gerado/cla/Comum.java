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
    Jo B_288;
    double G_289 = Double.NaN;
    Jo PARADO_290;
    Jo FIM_291;
    Jo BASE_292;
    Jo CINTURA_296;
    Jo api_382;

    void liga(Tudo t) {
        m_rig = t.rig;
    }
    void inicia() {
        inicio0();
    }


    double PASSO_4660(Object h_294, Object z_295) {
return Js.n(p1.c((Js.soma(z_295, (Object) (Math.sqrt(139. - ((Js.n(h_294)) * (Js.n(h_294))))))), (Object) (1.)));
    }

    Jo maos_4661(Object p_298, Object a4661_1) {
final Object r_299 = p2.g(a4661_1);
final Object l_300 = p3.g(a4661_1);
final Jo o_301 = new Jo().copiaDe(p_298);
{
final Arr l5786 = new Arr(new Arr(r_299, "armR", "ra", "xr"), new Arr(l_300, "armL", "la", "xl"));
for (int i5786 = 0; i5786 < l5786.n; i5786++) {
final Object d5787 = l5786.a[i5786];
final Object alvo_302 = Js.get(d5787, 0.);
final Object osso_303 = Js.get(d5787, 1.);
final Object a_304 = Js.get(d5787, 2.);
final Object x_305 = Js.get(d5787, 3.);
if (!((Js.b(alvo_302)))) {
continue;
}
final Jo s_306 = this.m_rig.solve_4657(this.m_rig.fill_4656(new Arr(new Jo().com("t", (Object) (0.)).copiaDe(o_301), new Jo().com("t", (Object) (9.)).copiaDe(o_301))), 5.);
final Object v_307 = p8.c(p7.c(p6.c(p5.g(p4.g(s_306))), Js.junta(Js.esp(alvo_302))), p9.g(Js.get(s_306, osso_303)));
final Object n_308 = p10.c(v_307);
final double c_309 = (Js.n((Js.soma(p11.g(o_301), p12.g(o_301))))) / this.G_289;
final double X_310 = ((Js.n(p13.g(v_307))) * (Js.cos(c_309))) - ((Js.n(p14.g(v_307))) * (Js.sin(c_309)));
final double Z_311 = ((Js.n(p15.g(v_307))) * (Js.sin(c_309))) + ((Js.n(p16.g(v_307))) * (Js.cos(c_309)));
Js.nada((Arr) (Js.put(o_301, a_304, new Arr((Object) (Js.n(Js.fixo(((Js.atan2(-X_310, Z_311)) * this.G_289), 1.))), (Object) (Js.n(Js.fixo(((Js.asin((Js.n(p17.g(v_307))) / (Js.n(n_308)))) * this.G_289), 1.)))))));
Js.n(Js.put(o_301, x_305, (Object) (Js.n(Js.fixo(Math.max(0.8, Math.min(1.24, (Js.n(n_308)) / 10.)), 3.)))));
}
}
return o_301;
    }

    Arr treme_4662(Object p_313, Object de_314, Object ate_315, Object a4662_3) {
Object Ot0 = null;
Object Ot1 = null;
final Object a4662_3d = a4662_3 == null ? (new Jo()) : a4662_3;
final Object passo_316 = (Ot0 = p18.g(a4662_3d)) == null ? ((Object) (2.)) : Ot0;
final Object forca_317 = (Ot1 = p19.g(a4662_3d)) == null ? ((Object) (1.)) : Ot1;
final Object nome_318 = p20.g(a4662_3d);
final Arr l_319 = new Arr();
final double n_320 = Math.max(1., Js.round((((Js.n(ate_315)) - (Js.n(de_314)))) / (Js.n(passo_316))));
{
double i_321 = 1.;
for (; (i_321 <= n_320); i_321 = i_321 + 1.) {
final double d_322 = (i_321 == n_320) ? 0. : ((((Js.b(i_321 % 2.)) ? 1. : (-1.))) * (Js.n(forca_317)));
l_319.push(new Jo().com("t", (Object) (Js.n(p21.c((Js.soma(de_314, (Object) (((((Js.n(ate_315)) - (Js.n(de_314)))) * i_321) / n_320))), (Object) (2.))))).com("nome", (i_321 == 1.) ? nome_318 : null).copiaDe(p_313).com("lean", Js.soma(p22.g(p_313), (Object) (0.7 * d_322))).com("hip", new Arr(Js.get(p23.g(p_313), 0.), (Object) ((Js.n(Js.get(p24.g(p_313), 1.))) - (0.1 * d_322)), Js.get(p25.g(p_313), 2.))).com("ra", new Arr(Js.get(p26.g(p_313), 0.), Js.soma(Js.get(p27.g(p_313), 1.), (Object) (0.8 * d_322)))).com("la", new Arr(Js.get(p28.g(p_313), 0.), Js.soma(Js.get(p29.g(p_313), 1.), (Object) (0.8 * d_322)))).com("ease", "inout"));
}
}
return l_319;
    }

    Arr dispara_4663(Object carga_324, Object golpe_325, Object segura_326, Object a4663_3) {
Object Ot0 = null;
Object Ot1 = null;
Object Ot2 = null;
Object Ot3 = null;
final Object nome_327 = p30.g(a4663_3);
final Object meio_328 = p31.g(a4663_3);
final Object forca_329 = (Ot0 = p32.g(a4663_3)) == null ? ((Object) (0.8)) : Ot0;
final Object passo_330 = (Ot1 = p33.g(a4663_3)) == null ? ((Object) (2.5)) : Ot1;
final Object baixa_331 = (Ot2 = p34.g(a4663_3)) == null ? (new Jo()) : Ot2;
final Object nomeSegura_332 = (Ot3 = p35.g(a4663_3)) == null ? ("Segura o feixe") : Ot3;
return new Arr(Js.junta(new Jo().com("t", (Object) (0.)).copiaDe(carga_324), Js.esp(((Js.b(meio_328)) ? (new Arr(new Jo().com("t", (Object) (1.)).copiaDe(meio_328).com("ease", "in"))) : (new Arr()))), new Jo().com("t", (Object) (2.)).com("nome", nome_327).copiaDe(golpe_325).com("xr", (Object) (1.2)).com("xl", (Object) (1.2)).com("ease", (Js.b(meio_328)) ? ("linear") : ("in")), new Jo().com("t", (Object) (5.)).copiaDe(golpe_325).com("hip", new Arr(Js.get(p36.g(golpe_325), 0.), (Object) ((Js.n(Js.get(p37.g(golpe_325), 1.))) - 0.2), (Object) ((Js.n(Js.get(p38.g(golpe_325), 2.))) - 0.9))).com("lean", (Object) ((Js.n(p39.g(golpe_325))) - 3.)).com("ease", "out"), new Jo().com("t", (Object) (9.)).copiaDe(golpe_325).com("ease", "inout"), Js.esp(this.treme_4662(golpe_325, (Object) (9.), segura_326, new Jo(F4, passo_330, forca_329, nomeSegura_332))), new Jo().com("t", Js.soma(segura_326, (Object) (6.))).com("nome", "Baixa os braços").copiaDe(this.BASE_292).com("hip", new Arr((Object) (0.), (Object) (10.4), (Object) (0.))).com("fr", p41.c(p40.g(golpe_325), ((Fn) (eu5125, a5125) -> {
final Object x_333 = Js.arg(a5125, 0);
final Object i_334 = Js.arg(a5125, 1);
return (Object) ((Js.eq(i_334, 2.)) ? ((Js.n(x_333)) * 0.5) : ((Js.n(x_333)) * 0.9));
}))).com("fl", p43.c(p42.g(golpe_325), ((Fn) (eu5126, a5126) -> {
final Object x_335 = Js.arg(a5126, 0);
final Object i_336 = Js.arg(a5126, 1);
return (Object) ((Js.eq(i_336, 2.)) ? ((Js.n(x_335)) * 0.5) : ((Js.n(x_335)) * 0.9));
}))).com("cy", (Object) (-4.)).com("lean", (Object) (10.)).com("ra", new Arr((Object) (14.), (Object) (-48.))).com("la", new Arr((Object) (-14.), (Object) (-48.))).com("hp", (Object) (-4.)).com("ease", "inout").copiaDe(baixa_331), new Jo().com("t", Js.soma(segura_326, (Object) (14.))).copiaDe(this.FIM_291)));
    }

    Arr junta_4664(Object partes_340) {
final Arr r_341 = new Arr();
p44.c(partes_340, ((Fn) (eu5127, a5127) -> {
Object Ot0 = null;
Object Ot1 = null;
final Object a5127_0 = Js.arg(a5127, 0);
final Object c_342 = Js.get(a5127_0, 0.);
final Object em_343 = Js.get(a5127_0, 1.);
final Object solta_344 = Js.get(a5127_0, 2.);
final Object i_345 = Js.arg(a5127, 1);
final Object prox_346 = (Ot1 = (Ot0 = Js.get(partes_340, Js.soma(i_345, (Object) (1.)))) == null ? null : Js.get(Ot0, 1.)) != null ? Ot1 : ((Object) (1000000000.));
final double pula_347 = (((p46.g(c_342)) != null) && (solta_344 != null)) ? (((Js.n(solta_344)) - (Js.n(em_343))) - (Js.n(p45.g(c_342)))) : 0.;
if ((Js.b(i_345))) {
while (((Js.b((double) r_341.n)) && ((Js.n(p47.g(r_341.get(((double) r_341.n) - 1.)))) >= (Js.n(em_343))))) {
r_341.pop();
}
}
p49.c(p48.g(c_342), ((Fn) (eu5128, a5128) -> {
Object Ot2 = null;
final Object k_348 = Js.arg(a5128, 0);
final Object j_349 = Js.arg(a5128, 1);
final boolean s_350 = (Js.n(p50.g(k_348))) > (Js.n(((Ot2 = p51.g(c_342)) != null ? Ot2 : ((Object) (1000000000.)))));
final double t_351 = Js.n(p53.c((Js.soma(Js.soma(p52.g(k_348), em_343), (Object) ((s_350 ? pula_347 : 0.)))), (Object) (2.)));
if ((t_351 >= (Js.n(prox_346)))) {
return null;
}
if ((((pula_347 < 0.) && !(s_350)) && ((Js.n(p54.g(k_348))) > (Js.n(Js.soma(p55.g(c_342), (Object) (pula_347))))))) {
return null;
}
r_341.push((Js.b(j_349)) ? (new Jo().copiaDe(k_348).com("t", (Object) (t_351))) : (new Jo().com("ease", "linear").copiaDe(k_348).com("t", (Object) ((Js.b(i_345)) ? (t_351 + 0.01) : t_351))));
return null;
}));
if (((pula_347 > 0.) && ((Js.n(prox_346)) > (Js.n(solta_344))))) {
final Object m_352 = ((Js.from(p56.g(c_342))).reverse()).find(((Fn) (eu5129, a5129) -> {
final Object k_353 = Js.arg(a5129, 0);
return (Object) ((Js.n(p57.g(k_353))) <= (Js.n(p58.g(c_342))));
}));
r_341.push(new Jo().copiaDe(m_352).com("nome", null).com("t", solta_344).com("ease", "linear"));
r_341.sort(((Fn) (eu5130, a5130) -> {
final Object a_354 = Js.arg(a5130, 0);
final Object b_355 = Js.arg(a5130, 1);
return (Object) ((Js.n(p59.g(a_354))) - (Js.n(p60.g(b_355))));
}));
}
return null;
}));
return r_341;
    }

    Object depois_4665(Object k_372, Object em_373, Object pula_374p) {
final double pula_374 = pula_374p == null ? 1. : (Js.n(pula_374p));
return p62.c(p61.c(k_372, (Object) (pula_374)), ((Fn) (eu5131, a5131) -> {
final Object o_375 = Js.arg(a5131, 0);
return (new Jo().copiaDe(o_375).com("t", (Object) (Js.n(p64.c((Js.soma(p63.g(o_375), em_373)), (Object) (2.))))));
}));
    }

    Jo tecnica_4666(Object alma_357, Object id_358, Object nome_359, Object tecla_360, Object partes_361, Object bate_362, Object mais_363p) {
final Arr mais_363 = mais_363p == null ? (new Arr()) : ((Arr) (mais_363p));
final Arr chaves_364 = this.junta_4664(partes_361);
return new Jo(F5, (Js.s(alma_357) + (".")) + Js.s(id_358), nome_359, tecla_360, chaves_364, p65.g(chaves_364.get(((double) chaves_364.n) - 1.)), (new Arr(Js.junta(Js.esp(p66.c(bate_362, ((Fn) (eu5132, a5132) -> {
final Object a5132_0 = Js.arg(a5132, 0);
final Object t_365 = Js.get(a5132_0, 0.);
final Object n_366 = Js.get(a5132_0, 1.);
return (new Jo(F6, t_365, n_366, (Object) (1.)));
}))), Js.esp(mais_363.map(((Fn) (eu5133, a5133) -> {
final Object a5133_0 = Js.arg(a5133, 0);
final Object t_367 = Js.get(a5133_0, 0.);
final Object n_368 = Js.get(a5133_0, 1.);
return (new Jo(F7, t_367, n_368));
})))))).sort(((Fn) (eu5134, a5134) -> {
final Object a_369 = Js.arg(a5134, 0);
final Object b_370 = Js.arg(a5134, 1);
return (Object) ((Js.n(p67.g(a_369))) - (Js.n(p68.g(b_370))));
})));
    }

    Object fimDe_4667(Object c_338) {
return p71.g(Js.get(p69.g(c_338), (Js.tam(p70.g(c_338))) - 1.));
    }

    Fn exporta_4668(Object C_377) {
return ((Fn) (eu5135, a5135) -> {
final Object grava_378 = Js.arg(a5135, 0);
for (String s5788 : Js.nomes(C_377)) {
final String n_379 = s5788;
final Object d5789 = Js.get(C_377, n_379);
final Object k_380 = p72.g(d5789);
final Jo o_381 = Js.semNomes(d5789, "k");
Js.ch(grava_378, n_379, k_380, this.fimDe_4667(Js.get(C_377, n_379)), new Jo().com("enxuga", (Object) (true)).copiaDe(o_381));
}
return null;
});
    }

    private void inicio0() {
{
this.B_288 = this.m_rig.api_287;
this.G_289 = 180. / Math.PI;
}
{
this.PARADO_290 = new Jo(F0, new Arr((Object) (0.), (Object) (11.9), (Object) (0.)), new Arr((Object) (-2.2), (Object) (0.), (Object) (0.6)), new Arr((Object) (2.2), (Object) (0.), (Object) (-0.6)), new Arr((Object) (30.), (Object) (-84.)), new Arr((Object) (-30.), (Object) (-84.)), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (1.), (Object) (1.), new Arr((Object) (0.), (Object) (0.), (Object) (0.)), new Arr((Object) (0.), (Object) (0.), (Object) (0.)), (Object) (0.), (Object) (0.));
}
{
this.FIM_291 = new Jo().copiaDe(this.PARADO_290).com("ease", "inout");
}
{
this.BASE_292 = new Jo(F1, (Object) (0.), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (0.), (Object) (1.), (Object) (1.), new Arr((Object) (0.), (Object) (0.), (Object) (0.)), new Arr((Object) (0.), (Object) (0.), (Object) (0.)), (Object) (0.), (Object) (0.));
}
{
this.CINTURA_296 = new Jo(F2, new Arr((Object) (-128.), (Object) (-52.)), (Object) (0.8));
}
{
this.api_382 = new Jo(F3, this.B_288, this.PARADO_290, this.FIM_291, this.BASE_292, ((Fn) (e_, a_) -> (Object) (this.PASSO_4660(Js.arg(a_, 0),Js.arg(a_, 1)))), this.CINTURA_296, ((Fn) (e_, a_) -> this.maos_4661(Js.arg(a_, 0),Js.arg(a_, 1))), ((Fn) (e_, a_) -> this.treme_4662(Js.arg(a_, 0),Js.arg(a_, 1),Js.arg(a_, 2),Js.arg(a_, 3))), ((Fn) (e_, a_) -> this.dispara_4663(Js.arg(a_, 0),Js.arg(a_, 1),Js.arg(a_, 2),Js.arg(a_, 3))), ((Fn) (e_, a_) -> this.junta_4664(Js.arg(a_, 0))), ((Fn) (e_, a_) -> this.depois_4665(Js.arg(a_, 0),Js.arg(a_, 1),Js.arg(a_, 2))), ((Fn) (e_, a_) -> this.tecnica_4666(Js.arg(a_, 0),Js.arg(a_, 1),Js.arg(a_, 2),Js.arg(a_, 3),Js.arg(a_, 4),Js.arg(a_, 5),Js.arg(a_, 6))), ((Fn) (e_, a_) -> this.fimDe_4667(Js.arg(a_, 0))), ((Fn) (e_, a_) -> this.exporta_4668(Js.arg(a_, 0))));
}
    }
}
