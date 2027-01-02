// O que o jogo manda pros golpes da Dama Astral. treino 0 = sem os atiradores da prévia: os impactos de verdade chegam enquanto
// o golpe acontece (ht i = quando, hx hy hz i = onde), e as mesmas listas da prévia passam a guardar eles.
const Z = 'golpes/z.js', X = 'golpes/x.js', X2 = 'golpes/x2.js', C = 'golpes/c.js', C2 = 'golpes/c2.js', C3 = 'golpes/c3.js', V = 'golpes/v.js';
// o estouro de um impacto de verdade: quatro revezam, e o lugar de cada um muda na hora
const estouros = 'if (!TREINO) POP = [0, 1, 2, 3].map(() => { const L = []; for (let i = 0; i < 30; i++) { const d = C.cone(r, v(0, 1, 0), 3.1); L.push({ p: v(0, 0, 0), v: d.multiplyScalar(rr(2, 9)), g: rr(.012, .036), t: .002, dura: rr(.18, .5), cai: 7, estica: 1.5, cor: i % 3 ? 3 : 2 }); } const f = new C.Faiscas(P, L); f.m.forEach(m => { m.frustumCulled = false; }); return f; });';
const solta = 'POP.forEach((f, j) => { let u = -1; REAIS.forEach((h, i) => { if (i % 4 === j && h.t <= t && (u < 0 || h.t > REAIS[u].t)) u = i; }); if (u >= 0) f.m.forEach(m => { m.position.copy(REAIS[u].p); }); f.em(u >= 0 ? t - REAIS[u].t : -1); });';
module.exports = [
  // Z: no jogo ela corre de verdade; daqui saem a onda que sobe e o golpe que quebra o véu
  [Z, 'FIM = 7.6;', "FIM = 7.6, PASSOS = THREE.par('passos', 1);"],
  [Z, 'for (let t = SUM + .1; t < PARA; t += .235)', 'for (let t = SUM + .1; t < (PASSOS ? PARA : 0); t += .235)'],
  // X: até três na frente (n), e até onde a parede vai
  [X, 'ZF = 13.2', "ZF = THREE.par('zf', 13.2), TREINO = THREE.par('treino', 1), N = THREE.par('n', 3)"],
  [X, 'v(2.5, 0, 10.6)], HT = AL.map(p => tDe(p.z - .5))', "v(2.5, 0, 10.6)].map((a, i) => v(THREE.par('x' + i, a.x), 0, THREE.par('z' + i, a.z))), HT = AL.map((p, i) => i < N ? tDe(p.z - .5) : 1e6), CAR = TREINO ? HT[0] : 1e6"],
  [X, 'fimm = 13.9 -', 'fimm = ZF + .7 -'],
  [X, 't: HT[0] + .015, dura: rr(.25, .7)', 't: CAR + .015, dura: rr(.25, .7)'],
  [X, 't: HT[0], dura: .22, f: .9, cor: 4', 't: CAR, dura: .22, f: .9, cor: 4'],
  [X, 'bola.em(b < 0 ?', 'bola.em(TREINO && b < 0 ?'],
  [X, "['x_carga', 0, 1, HT[0], 1.06]", "['x_carga', 0, TREINO, HT[0], 1.06]"],
  [X, 'U.uBola2.value.set(.45, 2, 7)', 'U.uBola2.value.set(TREINO ? .45 : AL[0].x, TREINO ? 2 : 1.5, TREINO ? 7 : AL[0].z - .6)'],
  // C: onde o domo nasce (alvo) e o que bate nele
  [C, 'CE = v(0, -.6, 9.5)', "TREINO = THREE.par('treino', 1), CE = v(0, -.6, THREE.par('alvo', 9.5))"],
  [C, 'AL = v(.7, 0, 9.2)', 'AL = v(.7, 0, CE.z - .3)'],
  [C, 'return { t, de, d, L, p,', 'return { t: TREINO ? t : 1e6, de, d, L, p,'],
  [C, 'ini: t - L / VB };', 'ini: TREINO ? t - L / VB : 1e6 };'],
  [C, 'const TP = 5.35,', 'let POP = []; const REAIS = TI; const TP = TREINO ? 5.35 : 1e6,'],
  [C, "PosesDama.c(t * 20, TI.map(k => k.t * 20),", "TREINO ? PosesDama.c(t * 20, TI.map(k => k.t * 20), TI.map(k => k.q ? 1 : -1), TI.map(k => .5 + k.r)) : PosesDama.c(calmo(t * 20), TI.map(k => calmo(t * 20) - (t - k.t) * 20),"],
  [C, 'let dama, domo, bolas,', '// sem o pedregulho ela não precisa se preparar pra ele: fica na pose de segurar\nfunction calmo(k) { return k > 94 && k < 129 ? 94 : k; }\nlet dama, domo, bolas,'],
  [C, 'ped = P.blocos(pL); ped.frustumCulled = false;', 'ped = P.blocos(pL); ped.frustumCulled = false; ' + estouros],
  [C, 'quadro(t, e, P) { const { U } = P,', "quadro(t, e, P) { if (!TREINO) { TI.forEach((k, i) => { const h = THREE.par('ht' + i, 1e6); if (h !== k.t) { k.t = h; k.n.set(THREE.par('hx' + i, 0), THREE.par('hy' + i, 1), THREE.par('hz' + i, 0)); k.p.copy(CE).addScaledVector(k.n, R); domo.bate(i, k.n, h); } }); " + solta + " } const { U } = P,"],
  [C, 'film.em(t > DE && t < TF + .6 ?', 'film.em(TREINO && t > DE && t < TF + .6 ?'],
  // C segurado: sem a explosão do Fim, que no jogo é a de quem estiver lá dentro
  [C2, 'CA = 2.1, EX_ = 3.7, FR = 5.1,', "TREINO = THREE.par('treino', 1), CA = TREINO ? 2.1 : 1e6, EX_ = TREINO ? 3.7 : 1e6, FR = TREINO ? 5.1 : 1e6,"],
  [C2, 'PosesDama.c2(t * 20)', 'PosesDama.c2(TREINO ? t * 20 : min(t * 20, 52))'],
  [C2, 'let dama, domo, an,', 'let POP = []; const REAIS = Array.from({ length: 18 }, () => ({ t: 1e6, p: v(0, 0, 0), n: v(0, 1, 0) }));\nlet dama, domo, an,'],
  [C2, 'if (hypot(a, b) > R - .95) return null;', 'if (!TREINO || hypot(a, b) > R - .95) return null;'],
  [C2, '{ sem: 8 }); },', '{ sem: 8 }); ' + estouros + ' },'],
  [C2, 'quadro(t, e, P) { const { U } = P,', "quadro(t, e, P) { if (!TREINO) { REAIS.forEach((k, i) => { const h = THREE.par('ht' + i, 1e6); if (h !== k.t || h > 1e5) { k.t = h; k.n.set(THREE.par('hx' + i, 0), THREE.par('hy' + i, 1), THREE.par('hz' + i, 0)); k.p.copy(CE).addScaledVector(k.n, R); domo.bate(i, k.n, h); } }); " + solta + " } const { U } = P,"],
  [C2, 'U.uAlc2.value = q > 0 ? 17 : 5;', 'U.uAlc2.value = q > 0 ? 17 : 5; if (!TREINO) { let fl = 0; REAIS.forEach(k => { const f = t > k.t ? exp(-(t - k.t) * 6) : 0; if (f > fl) { fl = f; U.uBola2.value.copy(k.p); } }); U.uCorL2.value.setRGB(.10, .42, 1.5); U.uLuz2.value = .38 * fl; U.uAlc2.value = 7; }'],
  // Shift+C: a tela dura enquanto ela segura; tf = quando estoura, est = a estamina dela
  [C3, 'CG = 5.5, VF = 7.05, H = 7.45, TF = 9.9,', "TREINO = THREE.par('treino', 1), CG = TREINO ? 5.5 : 1e6, VF = TREINO ? 7.05 : 1e6, H = TREINO ? 7.45 : 1e6, TF = THREE.par('tf', 9.9), CAI = THREE.par('cai', 1),"],
  [C3, 'return { t, p, L, ini: t - L / 62,', 'return { t: TREINO ? t : 1e6, p, L, ini: TREINO ? t - L / 62 : 1e6,'],
  [C3, 'TI.push({ t: TF, p, L, ini: TF - L / 62,', 'TI.push({ t: TREINO ? TF : 1e6, p, L, ini: TREINO ? TF - L / 62 : 1e6,'],
  [C3, 'const esta = (t, d = .22) => GA', "const REAIS = TI.slice(0, 12); let POP = []; const esta = (t, d = .22) => !TREINO ? THREE.par('est', 100) : GA"],
  [C3, 'PosesDama.c3(t * 20, TI.slice(0, 12).map(k => k.t * 20),', 'TREINO ? PosesDama.c3(t * 20, TI.slice(0, 12).map(k => k.t * 20), TI.map(k => -k.p.x / 12), TI.map(k => k.r / 3.4)) : PosesDama.c3(segura(t), TI.slice(0, 12).map(k => segura(t) - (t - k.t) * 20),'],
  [C3, 'let dama, tela, fa,', '// segurando a pose não anda; quando estoura, vai direto pro tranco\nfunction segura(t) { return t < TF ? min(t * 20, 60) : 198 + (t - TF) * 20; }\nlet dama, tela, fa,'],
  [C3, 'ru.em(ap > 0 && so < 1 ?', 'ru.em(TREINO && ap > 0 && so < 1 ?'],
  [C3, 'if (b < zw(a) + .7) return null;', 'if (!TREINO || b < zw(a) + .7) return null;'],
  [C3, "['c3_joelho', TF + .85, 1], ['c3_folego', TF + 1.4, 1]", "['c3_joelho', TF + .85, CAI], ['c3_folego', TF + 1.4, CAI]"],
  [C3, '{ sem: 8 }); },', '{ sem: 8 }); ' + estouros + ' },'],
  [C3, 'quadro(t, e, P) { const { U } = P,', "quadro(t, e, P) { if (!TREINO) { REAIS.forEach((k, i) => { const h = THREE.par('ht' + i, 1e6); if (h !== k.t) { k.t = h; k.r = THREE.par('hr' + i, 2.4); k.p.set(THREE.par('hx' + i, 0), THREE.par('hy' + i, 1), 0); k.p.z = zw(k.p.x, k.p.y); tela.bate(i, k.p.x, k.p.y, k.r * .8, h); } }); " + solta + " } const { U } = P,"],
  [C3, 'const ult = TI.filter(k => t > k.t).pop(),', 'let ult = TI.filter(k => t > k.t).pop(); if (!TREINO) REAIS.forEach(k => { if (t > k.t && (!ult || k.t > ult.t)) ult = k; }); const'],
  [C3, 'U.uCorL2.value.setRGB(.16, 1.25, .34);', 'if (TREINO) U.uCorL2.value.setRGB(.16, 1.25, .34); else U.uCorL2.value.setRGB(.10, .42, 1.5);'],
  // V: onde a bolha nasce
  [V, 'IMP = v(0, 0, 18), CE = v(0, 4.2, 18)', "ZC = THREE.par('alvo', 18), IMP = v(0, 0, ZC), CE = v(0, 4.2, ZC)"],
  [V, 'c: v(0, .25 + .1 * i, 18)', 'c: v(0, .25 + .1 * i, ZC)'],
  [V, '.lerp(v(0, 4.0, 18), c * k)', '.lerp(v(0, 4.0, ZC), c * k)'],
  // Shift+X: o duelo de verdade. vd e vf = o último aperto de cada um; ca cb ct = quanto a fita cedia, quanto cede e desde quando; esc = quando ele se solta
  [X2, 'AP = v(.3, 0, 5.4), BO = v(.3, 1.62, 5.1);', "REAL = THREE.par('real', 0), GENTE = THREE.par('gente', 1), DOFIM = THREE.par('fim', 1), ESC = THREE.par('esc', 1e6), AP = v(.3, 0, THREE.par('alvo', 5.4)), BO = v(.3, 1.62, AP.z - .3);"],
  [X2, 'const esc = t => GR + DL.escapa(t - GR),', 'const esc = t => REAL ? (t >= ESC ? ESC : Infinity) : GR + DL.escapa(t - GR),'],
  [X2, 'DL.desde(DL.D, t - GR) : 9,', "(REAL ? min(9, t - THREE.par('vd', -9)) : DL.desde(DL.D, t - GR)) : 9,"],
  [X2, 'DL.desde(DL.F, t - GR) : 9,', "(REAL ? min(9, t - THREE.par('vf', -9)) : DL.desde(DL.F, t - GR)) : 9,"],
  [X2, 'DL.cede(t - GR) : 0,', "(REAL ? mx(THREE.par('ca', 0), THREE.par('cb', .376), su((t - THREE.par('ct', 0)) / .2)) : DL.cede(t - GR)) : 0,"],
  [X2, 'K1 = fu ? kn * (1 - su(mg / .25)) : max(kn, .75 * sol) * (1 - lev),', 'K1 = GENTE * (fu ? kn * (1 - su(mg / .25)) : max(kn, .75 * sol) * (1 - lev)),'],
  // bicho não tem essa pose: a fita fica onde a cabeça dele está
  [X2, 'L = (q > 0 ?', 'L = GENTE * (q > 0 ?'],
  [X2, 'L.push([\'x2_magia\', e, 1]', "L.push(['x2_magia', e, DOFIM]"],
  [X2, 'brasa.visible = !!on;', 'if (!DOFIM) on = 0; brasa.visible = !!on;'],
  [X2, 'on = fu && mg < 1.5;', 'on = fu && mg < 1.5 && !!DOFIM;'],
  [X2, 'est.visible = fu && z > 0 && z < 1.2;', 'est.visible = fu && z > 0 && z < 1.2 && !!DOFIM;'],
  [X2, 'U.uLuz2.value = .42 * exp(-mg * 3.2);', 'U.uLuz2.value = .42 * DOFIM * exp(-mg * 3.2);'],
  [X2, 'lerp(v(.15, 1.42, 5.4), a)', 'lerp(v(.15, 1.42, AP.z), a)'],
  [X2, 'alvo: v(.15, 1.42, 5.4).lerp', 'alvo: v(.15, 1.42, AP.z).lerp'],
  // uma lista sem nada (ninguém na roda, chão sem bloco pra arrancar) não desenha nada, em vez de derrubar o golpe inteiro
  ['golpes/pecas.js', 'class Lista { constructor(P, L, geo, at, capas, vS, fS) { ', 'class Lista { constructor(P, L, geo, at, capas, vS, fS) { if (!L.length) { this.ini = 1e9; this.fim = -1e9; this.q = { uK: { value: -9 } }; this.m = []; return; } '],
];
