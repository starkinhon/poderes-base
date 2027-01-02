// O que o jogo manda pros golpes do Fim. real 1 = no jogo (sem os figurantes da prévia).
// Soltar a tecla troca a cena de quem segura por outra em que t0 é aquela hora.
const Z = 'golpes/canhao.js', ZS = 'golpes/chuva.js', X = 'golpes/congela.js', XS = 'golpes/apaga.js', C = 'golpes/agarra.js', CS = 'golpes/passo.js', ZD = 'golpes/devora.js';
const REAL = "REAL = THREE.par('real', 0)";
module.exports = [
  // Z: a distância de quem ele mira
  [Z, 'FIM = 7, ZA = 14,', "FIM = 7, ZA = THREE.par('alvo', 14),"],

  // Z segurado: n inimigos; gx/gy/gz = onde cada um está agora, hx/hy/hz i_j = onde o laser j do inimigo i vai bater
  [ZS, 'const INI = .25, JU = .78, T0 = 2.75,', `const ${REAL}, N = THREE.par('n', 6), DE = THREE.par('de', 0); const INI = .25, JU = .78, T0 = THREE.par('t0', 2.75),`],
  [ZS, 'es: [1, -1, .4, -.3, 1, -1][i] }));', `es: [1, -1, .4, -.3, 1, -1][i], c: v(THREE.par('gx' + i, x), THREE.par('gy' + i, 0), THREE.par('gz' + i, z)) })).slice(0, N);
let ult = -1; const siga = t => { const k = ult < 0 ? 1 : 1 - exp(-max(0, t - ult) * 14); ult = t; for (const g of GE) g.c.lerp(v(THREE.par('gx' + g.i, g.x), THREE.par('gy' + g.i, 0), THREE.par('gz' + g.i, g.z)), k); };
const bate = (i, j) => v(THREE.par('hx' + i + '_' + j, GE[i].c.x), THREE.par('hy' + i + '_' + j, GE[i].c.y), THREE.par('hz' + i + '_' + j, GE[i].c.z));`],
  [ZS, 'const lugar = (g, t) => {', 'const lugar = (g, t) => { if (REAL) return g.c.clone();'],
  [ZS, 'const topo = (i, j, t) => lugar(GE[i], min(t, S(i, j) + .04))', 'const mirado = (i, j, t) => REAL ? lugar(GE[i], t).lerp(bate(i, j), su((t - S(i, j) + .3) / .3)) : lugar(GE[i], min(t, S(i, j) + .04)), ondeBate = (i, j) => REAL ? bate(i, j) : lugar(GE[i], H(i, j));\nconst topo = (i, j, t) => mirado(i, j, t)'],
  [ZS, 'rs = VEM.flatMap(', 'rs = VEM.slice(0, N).flatMap('],
  [ZS, "[0, 1, 2, 3, 4, 5].map(i => ['zs_abre_'", "[0, 1, 2, 3, 4, 5].slice(0, N).map(i => ['zs_abre_'"],
  [ZS, "[0, 1, 2, 3, 4, 5].map(i => ['zs_laser_'", "[0, 1, 2, 3, 4, 5].slice(0, N).map(i => ['zs_laser_'"],
  [ZS, 'const L = GE.map(g => { const p = lugar(g, 9); return { x: p.x, z: p.z, r: 2.25, i: g.i }; })', "const L = REAL ? GE.flatMap(g => [0, 1, 2].filter(j => H(g.i, j) > DE && THREE.par('hx' + g.i + '_' + j, 1e6) < 1e5).map(j => { const p = bate(g.i, j); return { x: p.x, z: p.z, r: 2.25, i: g.i, j }; })) : GE.map(g => { const p = lugar(g, 9); return { x: p.x, z: p.z, r: 2.25, i: g.i, j: 0 }; })"],
  [ZS, 'f = max(f, d < .9 ? 3 : d < 1.6 ? 2 : 1); q[M.col(x, z)] = min(q[M.col(x, z)], H(l.i, 0)', 'f = max(f, (d < .9 ? 3 : d < 1.6 ? 2 : 1) - l.j); q[M.col(x, z)] = min(q[M.col(x, z)], H(l.i, l.j)'],
  [ZS, 'M.talho([-16, 16, 2, 20],', 'M.talho(REAL ? [-44, 44, -44, 44] : [-16, 16, 2, 20],'],
  [ZS, 'return f ? M.hT[M.col(x, z)] - f : null;', 'return f > 0 ? M.hT[M.col(x, z)] - f : null;'],
  [ZS, 'g.rag = R.simula(', 'if (!REAL) g.rag = R.simula('],
  [ZS, 'const q = lugar(g, th), ch = v(q.x, .05, q.z)', 'const q = ondeBate(i, j), ch = v(q.x, q.y + .05, q.z)'],
  [ZS, 'b: v(q.x + cos(a) * e, .03, q.z + sin(a) * e)', 'b: v(q.x + cos(a) * e, q.y + .03, q.z + sin(a) * e)'],
  [ZS, 'bolo(v(q.x + cos(a) * 1.2, rr(.2, .5), q.z', 'bolo(v(q.x + cos(a) * 1.2, q.y + rr(.2, .5), q.z'],
  [ZS, 'SO.push({ p: [q.x + cos(a) * .6, .2 + .6 * r()', 'SO.push({ p: [q.x + cos(a) * .6, q.y + .2 + .6 * r()'],
  [ZS, 'N.push([[p.x, max(.12, p.y), p.z, t]', 'NB.push([[p.x, REAL ? p.y : max(.12, p.y), p.z, t]'],
  [ZS, 'N = [], SO = [], tam', 'NB = [], SO = [], tam'],
  [ZS, 'fum = Pretos.fumo(P, N);', 'fum = Pretos.fumo(P, NB);'],
  [ZS, 't0: H(g.i, 0) - T0 + .03, s: .22', 't0: (REAL ? cedo(g.i) : H(g.i, 0)) - T0 + .03, s: .22'],
  [ZS, 'let pal, chaoR, rs,', 'const cedo = i => { for (let j = 0; j < 3; j++) if (H(i, j) > DE) return H(i, j); return H(i, 2); };\nlet pal, chaoR, rs,'],
  [ZS, 'quadro(t, e, P) {', 'quadro(t, e, P) { if (REAL) siga(t);'],
  [ZS, 'PosesFim.chuva(t * 20)', 'PosesFim.chuva(t < T0 ? min(t * 20, 54) : 55 + (t - T0) * 20)'],
  [ZS, 'GE.forEach((g, i) => { const b = gs[i], p', 'GE.forEach((g, i) => { if (REAL) return; const b = gs[i], p'],
  [ZS, 'c = topo(i, jj, t).addScaledVector(D, .05), p = lugar(g, t)', 'c = topo(i, jj, t).addScaledVector(D, .05), p = mirado(i, jj, t)'],
  [ZS, 'q.uAte.value.set(p.x, .35, p.z)', 'q.uAte.value.set(p.x, p.y + .35, p.z)'],
  [ZS, 'luz.push([p.x, 1.3, p.z,', 'luz.push([p.x, p.y + 1.3, p.z,'],
  [ZS, 'P.olha(P.dono, v(.5, 1.9, 10), .6);', 'P.olha(P.dono, v(REAL ? 0 : .5, 1.9, 10), .6);'],

  // X: ax/ay/az = onde o alvo estava no tick em que parou. Ele para na pose em que estava
  [X, 'const INI = .2, JU = .78, T0 = 1.5, T1 = 6.5, FIM = 8.8,', `const ${REAL}; const INI = .2, JU = .78, T0 = THREE.par('t0', 1.5), T1 = T0 + 5, FIM = T1 + 2.3,`],
  [X, 'const lug = q => {', "const PARADO = v(THREE.par('ax', 0), THREE.par('ay', 0), THREE.par('az', 220)), lug = q => { if (REAL) return PARADO.clone();"],
  [X, 'const alvo = (b, q) => { const p = lug(q),', `// no jogo o corpo é o do jogador, na pose em que ele estava
const PARTES = ['head', 'body', 'armR', 'armL', 'legR', 'legL'], eu = new T.Euler();
const copia = b => { if (THREE.par('c_ok', 0) < .5) return false; b.corpo = null; PARTES.forEach((k, i) => { const o = b.P[k], n = c => THREE.par('c' + i + c, 0); o.scale.set(1, 1, 1); o.position.set(n('x'), n('y'), n('z')); o.quaternion.setFromEuler(eu.set(n('a'), n('b'), n('c'), 'ZYX')); }); P.poe(b, PARADO.x, PARADO.y, PARADO.z, THREE.par('c_giro', 0)); return true; };
const alvo = (b, q) => { if (REAL) { if (!copia(b)) { P.pose(b, P.um(Comum.PARADO)); P.poe(b, PARADO.x, PARADO.y, PARADO.z, PI); } return PARADO.clone(); } const p = lug(q),`],
  [X, 'F.Gelo = { holo,', 'F.Gelo = { copia, holo,'],
  [X, "['x_segura', INI, 1, T0, 1.3]", "REAL ? ['x_segura', INI, 1, T0] : ['x_segura', INI, 1, T0, 1.3]"],
  [X, 'alvo: v(.35, 1.3 + .8 * p.y * .8, max(6.5, p.z))', 'alvo: v(REAL ? p.x : .35, 1.3 + .8 * p.y * .8, max(6.5, p.z))'],
  [X, 'PosesFim.congela((ol && q < 0 ? max(t, min(1, t / JU) * T0) : t) * 20)', 'PosesFim.congela(t < T0 ? min(t * 20, 29) : 30 + (t - T0) * 20)'],
  [X, 'PosesFim.congela(T0 * 20)', 'PosesFim.congela(30)'],

  // Shift+X: gy = o chão embaixo de quem volta
  [XS, 'const INI = .35, JU = .8,', `const ${REAL}, GY = THREE.par('gy', 0); const INI = .35, JU = .8,`],
  [XS, 'const tc = Math.sqrt(2 * po.y / 20);', 'const tc = Math.sqrt(2 * max(0, po.y - GY) / 20);'],
  [XS, 'y = q > 0 ? max(0, po.y - 10 * q * q) : po.y; if (q <= 0) GE.alvo', "y = q > 0 ? max(GY, po.y - 10 * q * q) : po.y; if (REAL && t > T1) { P.pose(P.inim, P.um(CAI)); P.poe(P.inim, po.x, po.y, po.z, PI); } else if (q <= 0) GE.alvo"],
  [XS, 'GE.alvo(sp, GE.T0); if (q > .02)', 'if (!REAL) GE.alvo(sp, GE.T0); if (q > .02)'],

  // C: de0 = de onde ele voa (o alvo fica sempre no mesmo lugar); rumo e o que o corpo encontra no caminho vêm do mundo
  [C, 'LARGA = 3.05, Z0 = -27,', `LARGA = 3.05, ${REAL}, Z0 = THREE.par('de0', -27),`],
  [C, 'MI = i; const m = MIRAS[i];', "MI = i; const m = REAL ? { an: THREE.par('rumo', 0), ev: [0, 1, 2, 3, 4, 5].filter(i => THREE.par('ea' + i, -1) > 0).map(i => [THREE.par('et' + i, 0) > .5 ? 'muro' : 'gente', THREE.par('ea' + i, 1), 99]).concat([['chao', 29]]) } : MIRAS[i];"],
  [C, 'const estrago = M => {', 'const estrago = M => { if (REAL) { const a = M.tunel([LA.x, 1.7, LA.z], [RU.x, 0, RU.z], 30, 1.5, 1.5); return [M.talho([-46, 46, -32, 60], (x, z) => { const X = x + .5 - LA.x, Zz = z + .5 - LA.z, a = X * RU.x + Zz * RU.z, l = X * LD.x + Zz * LD.z, al = abs(l), n = M.hash(x, z, 5), h = M.hT[M.col(x, z)]; return a > 27.8 && a < 33.4 && al < 1.25 + .5 * n ? [h - Math.round(1.2 + .8 * su((a - 30.5) / 2) * (al < .9 ? 1 : 0)), h + 3] : null; }, a, { piso: (x, y, z) => M.V[M.idx(x, y, z)] })]; }'],
  [C, "t0: (a < 20 ? hit('muro').q", "t0: (REAL ? quando(min(a, 32)) : a < 20 ? hit('muro').q"],
  [C, 'if (!mata) outros = OUTROS.map(', 'if (!mata && !REAL) outros = OUTROS.map('],

  // Shift+C: de0 = de onde ele sai; fy = a altura do chão onde ele aparece
  [CS, 'const D0 = v(0, 0, -18), RN = v(0, 1.42, 1.6), D1 = v(0, 0, 4.9),', `const ${REAL}, FY = THREE.par('fy', 0); const D0 = v(0, 0, THREE.par('de0', -18)), RN = v(0, 1.42 + FY, 1.6), D1 = v(0, FY, 4.9),`],
  [CS, 'v(-.7 * sin(PI * u) ** 2 + .35 * sin(u * 11), 0, mx(', 'v(-.7 * sin(PI * u) ** 2 + .35 * sin(u * 11), FY * u, mx('],
  [CS, 'RN.clone().setY(0).lerp(D1', 'RN.clone().setY(FY).lerp(D1'],
  [CS, 'P.poe(d, p.x, 0, p.z, yawFim(t));', 'P.poe(d, p.x, p.y, p.z, yawFim(t));'],
  // Shift+Z: t0 = quando ele solta; vazio 1 = nada foi engolido, a runa só fecha. ht/hq i = quando e o que (0 flecha, 1 fogo, 2 energia)
  // a runa engoliu; cx/cy/cz e rb = onde nasce a do chão e o tamanho dela
  [ZD, 'CE = v(-.8, 0, 19), RB = 10.5;', `${REAL}, VAZIO = THREE.par('vazio', 0) > .5, CY = THREE.par('cy', 0), CE = v(THREE.par('cx', -.8), 0, THREE.par('cz', 19)), RB = THREE.par('rb', 10.5), so = p => p.setY(p.y + CY);`],
  [ZD, 'TC = 5.05, TR = 5.38, TV = 6.2, TF = 6.4, TP = 7.05, SOME = 8.95, FIM = 12.9,', "TC = THREE.par('t0', 5.05), TR = VAZIO ? TC + 40 : TC + .33, TV = TR + .82, TF = TR + 1.02, TP = TR + 1.67, SOME = TR + 3.57, APAGA = VAZIO ? TC - .7 : SOME, FIM = VAZIO ? TC + 2.2 : TC + 7.85,"],
  [ZD, 'return { i, t, q, g, tipo: g.tipo,', 'return { i, t: REAL ? 1e6 : t, q, g, tipo: g.tipo, pecas: [],'],
  [ZD, 'this.m = h.tipo === 0 ? [P.bota(flecha()', 'this.fl = h.tipo === 0 || REAL ? [P.bota(flecha()'],
  [ZD, 'side: T.DoubleSide }), 0)] : [[0, 6], [2, 5]].map(', 'side: T.DoubleSide }), 0)] : []; this.bo = h.tipo === 0 && !REAL ? [] : [[0, 6], [2, 5]].map('],
  [ZD, 'on = t > h.t - h.du && k < 1; this.m.forEach(m => m.visible = on);', 'on = t > h.t - (REAL ? 0 : h.du) && k < 1; this.fl.forEach(m => m.visible = on && h.tipo === 0); this.bo.forEach(m => m.visible = on && h.tipo !== 0); this.q.uTp.value = h.tipo;'],
  [ZD, '{ rb: RB + .6, fundo: 8, exp: 2.6, alto: 15,', '{ rb: RB + .6, fundo: 8 * RB / 10.5, exp: 2.6, alto: 15 * RB / 10.5,'],
  [ZD, 'M.cratera([CE.x, 0, CE.z]', 'M.cratera([CE.x, CY, CE.z]'],
  [ZD, 'v(CE.x, -7, CE.z), v(CE.x, 150, CE.z), { raio: 7,', 'v(CE.x, CY - 7, CE.z), v(CE.x, CY + 150, CE.z), { raio: 7 * RB / 10.5,'],
  [ZD, 'U.uImp.value.copy(CE);', 'U.uImp.value.copy(CE).setY(CY);'],
  [ZD, 'gs = GE.map((g, i) => {', 'gs = REAL ? [] : GE.map((g, i) => {'],
  // no jogo cada lugar da runa tem as peças dele, na hora zero, e elas tocam quando alguma coisa encosta ali
  [ZD, 'f = .85, pr = r() < .35 ? .85 : .1) => N.push(', 'f = .85, pr = r() < .35 ? .85 : .1) => (LO ? LO.N : N).push('],
  [ZD, 'sai = (p, d, t, ate, k = 1) => S.push(', 'sai = (p, d, t, ate, k = 1) => (LO ? LO.S : S).push('],
  [ZD, 'for (const h of H) { C.push({ p: h.para,', 'for (const h of H) { const geral = { L, K, C, N, S }, meu = REAL ? { L: [], K: [], C: [], N: [], S: [] } : geral; LO = meu; h.t = REAL ? 0 : h.t; const { L: HL, K: HK, C: HC } = meu; HC.push({ p: h.para,'],
  [ZD, 'rr(-1.2, 1.2); L.push({ a: h.para.clone()', 'rr(-1.2, 1.2); HL.push({ a: h.para.clone()'],
  [ZD, 'galhos: 3 }); } L.push({ a: C0.clone().add(v(0, 0, .1))', 'galhos: 3 }); } HL.push({ a: C0.clone().add(v(0, 0, .1))'],
  [ZD, 'e = rr(.5, 4); K.push({ p: h.para.clone()', 'e = rr(.5, 4); HK.push({ p: h.para.clone()'],
  [ZD, 'e = rr(.4, 2); K.push({ p: q.clone(), v: v(cos(a) * e, sin(a) * e, rr(-.5, 1)), g: rr(.006, .016), t: h.t + .3, dura: rr(.2, .45), cai: 2 }); } }', 'e = rr(.4, 2); HK.push({ p: q.clone(), v: v(cos(a) * e, sin(a) * e, rr(-.5, 1)), g: rr(.006, .016), t: h.t + .3, dura: rr(.2, .45), cai: 2 }); } LO = null; if (REAL) { h.pecas = [new F.Raios(P, meu.L), new F.Centelhas(P, meu.K), new F.Claroes(P, meu.C), Pretos.fumo(P, meu.N), Pretos.solta(P, meu.S, [], 4)]; h.t = 1e6; } }'],
  [ZD, 'let gra, gde,', 'let LO = null, gra, gde,'],
  // tudo da devolução é contado no plano e sobe junto pro chão de lá
  [ZD, 'const R = [], VEN = [],', 'const iK = K.length, iC = C.length, iN = N.length, iS = S.length, R = [], VEN = [],'],
  [ZD, 'C.push({ p: C0, r: 2.6, t: TC + .12, dura: .25, f: .9 }, {', 'const DC = { p: C0.clone().setY(C0.y - CY), r: 2.6, t: TC + .12, dura: .25, f: .9 }; C.push(DC, {'],
  [ZD, 'K.push({ p: no(a, RG * r() ** .5), v:', 'K.push({ p: no(a, RG * r() ** .5).setY(C0.y - CY + RG * r() * sin(a)), v:'],
  [ZD, 'rai = new F.Raios(P, L);', 'if (REAL) { R.forEach(x => { so(x.a); so(x.b); x.min = (x.min != null ? x.min : .03) + CY; }); VEN.forEach(x => so(x.p)); K.slice(iK).forEach(x => so(x.p)); C.slice(iC).forEach(x => { x.p = so(x.p.clone()); }); N.slice(iN).forEach(x => { x[0][1] += CY; }); S.slice(iS).forEach(x => { x.p[1] += CY; }); }\n    rai = new F.Raios(P, L);'],
  [ZD, 'c: v(CE.x, -1, CE.z), f: 7,', 'c: v(CE.x, CY - 1, CE.z), f: 7,'],
  [ZD, 'a + (t > h.t ? .035', 'a + (t > h.t && h.t < 1e5 ? .035'],
  [ZD, 'lerp(v(-.3, 2.4, 19), b * k).lerp(v(-.5, 11, 19), c * k * f)', 'lerp(v(REAL ? CE.x : -.3, CY + 2.4, CE.z), b * k * (VAZIO ? 0 : 1)).lerp(v(REAL ? CE.x : -.5, CY + 11, CE.z), c * k * f)'],
  [ZD, 'quadro(t, e, P) { const { U } = P,', `quadro(t, e, P) { if (REAL) H.forEach((h, i) => { h.t = THREE.par('ht' + i, 1e6); h.tipo = THREE.par('hq' + i, 0); h.pecas.forEach(x => x.em(t - h.t > 3.6 ? -9 : t - h.t)); }); const { U } = P,`],
  [ZD, 'ult = H.reduce((a, h) => t > h.t ? h : a, null)', 'ult = H.reduce((a, h) => t > h.t && (!a || h.t >= a.t) ? h : a, null)'],
  [ZD, 'PosesFim.devora(t * 20)', 'PosesFim.devora(t < TC ? t * 20 : 101 + (t - TC) * 20, REAL ? H.map(h => h.t * 20) : null)'],
  [ZD, 'GE.forEach((g, i) => { const b = gs[i]; if', 'GE.forEach((g, i) => { if (REAL) return; const b = gs[i]; if'],
  [ZD, 'gde.em(k < 0 || fimR >= 1 ? null : { c: CHAO.c,', 'gde.em(k < 0 || fimR >= 1 ? null : { c: so(CHAO.c.clone()),'],
  [ZD, 'c: v(CE.x, y + 1.6 * k, CE.z)', 'c: v(CE.x, CY + y + 1.6 * k, CE.z)'],
  [ZD, '{ c: naRuna(O, a, O.r * 1.19, .02),', '{ c: mao ? naRuna(O, a, O.r * 1.19, .02) : so(naRuna(O, a, O.r * 1.19, .02)),'],
  [ZD, 'f.q.uDe.value.copy(A); f.q.uMeio.value.copy(B); f.q.uAte.value.copy(Cc);', 'f.q.uDe.value.copy(so(A)); f.q.uMeio.value.copy(so(B)); f.q.uAte.value.copy(so(Cc));'],
  [ZD, '(1 - su((t - SOME - .8) / 2))', '(1 - su((t - APAGA - .8) / 2))'],
  [ZD, 'add(v(0, q > 0 ? 7 : .6 + 2.4 * cre,', 'add(v(0, (t < TR ? 0 : CY) + (q > 0 ? 7 : .6 + 2.4 * cre),'],
  [ZD, 'P.dobra(v(CE.x, 3, CE.z)', 'P.dobra(v(CE.x, CY + 3, CE.z)'],
  ['poses.js', 'poseD = t => { const s = fD(t); let w = 0; HD.forEach((h, i) => {', 'poseD = (t, reais) => { const s = fD(t); let w = 0; (reais || HD).forEach((h, i) => {'],
];
