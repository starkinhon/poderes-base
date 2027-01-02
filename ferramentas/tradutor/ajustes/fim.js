// O que o jogo manda pros golpes do Fim. real 1 = no jogo (sem os figurantes da prévia).
// Soltar a tecla troca a cena de quem segura por outra em que t0 é aquela hora.
const Z = 'golpes/canhao.js', ZS = 'golpes/chuva.js', X = 'golpes/congela.js', XS = 'golpes/apaga.js', C = 'golpes/agarra.js', CS = 'golpes/passo.js', ZD = 'golpes/devora.js', V = 'golpes/portais.js', VS = 'golpes/recusa.js', B = 'golpes/decreto.js', RG = 'golpes/ragdoll.js', SF = 'golpes/sifao.js', RO = 'golpes/rompe.js';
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
const copia = (b, de, onde) => { if (THREE.par(de + '_ok', 0) < .5) return false; b.corpo = null; PARTES.forEach((k, i) => { const o = b.P[k], n = c => THREE.par(de + i + c, 0); o.scale.set(1, 1, 1); o.position.set(n('x'), n('y'), n('z')); o.quaternion.setFromEuler(eu.set(n('a'), n('b'), n('c'), 'ZYX')); }); P.poe(b, onde.x, onde.y, onde.z, THREE.par(de + '_giro', 0)); return true; };
const alvo = (b, q) => { if (REAL) { if (!copia(b, 'c', PARADO)) { P.pose(b, P.um(Comum.PARADO)); P.poe(b, PARADO.x, PARADO.y, PARADO.z, PI); } return PARADO.clone(); } const p = lug(q),`],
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
  // mirando num corpo caído (corpo 1): só a troca; co x/y/z = onde ele está. Os corpos são os do mundo
  [CS, 'CO = v(3.4, 0, 13),', "TROCA = THREE.par('corpo', 0) > .5, CO = v(THREE.par('cox', 3.4), THREE.par('coy', 0), THREE.par('coz', 13)), depoisDa = l => TROCA ? l.filter(x => x.t >= TM) : l,"],
  [CS, 'V0 = p[0].clone().add(p[3]).multiplyScalar(.5); }', 'V0 = TROCA ? CO.clone().setY(CO.y + .2) : p[0].clone().add(p[3]).multiplyScalar(.5); }'],
  [CS, 'PV = V0.clone().setY(.35);', 'PV = V0.clone().setY(CO.y + .35);'],
  [CS, 'L.push(...F.coroa(r, { c: v(V0.x, .06, V0.z)', 'L.push(...F.coroa(r, { c: v(V0.x, CO.y + .06, V0.z)'],
  [CS, '[[rA, v(V0.x, .06, V0.z)]', '[[rA, v(V0.x, CO.y + .06, V0.z)]'],
  [CS, 'C.push({ p: c.clone().setY(1), r: 2.5', 'C.push({ p: c.clone().setY(c.y + 1), r: 2.5'],
  [CS, "lasca(v(c.x + cos(a) * .3, y, c.z + sin(a) * .3), v(cos(a) * e, rr(-.2, 3)", "lasca(v(c.x + cos(a) * .3, c.y + y, c.z + sin(a) * .3), v(cos(a) * e, rr(-.2, 3)"],
  [CS, 'K.push({ p: v(c.x, .2 + 1.6 * r(), c.z)', 'K.push({ p: v(c.x, c.y + .2 + 1.6 * r(), c.z)'],
  [CS, 'bolo(v(c.x + cos(a) * .9, rr(.12, .5), c.z', 'bolo(v(c.x + cos(a) * .9, c.y + rr(.12, .5), c.z'],
  [CS, 'g: .014, t: BATE, dura: .2, vel: 11', 'g: .014, t: REAL ? 60 : BATE, dura: .2, vel: 11'],
  [CS, 'rai = new F.Raios(P, L); cen = new F.Centelhas(P, K); cla = new F.Claroes(P, C); fum = Pretos.fumo(P, N, 1, 1); fer = Pretos.solta(P, SO,', 'rai = new F.Raios(P, depoisDa(L)); cen = new F.Centelhas(P, depoisDa(K)); cla = new F.Claroes(P, depoisDa(C)); fum = Pretos.fumo(P, TROCA ? N.filter(x => x[0][3] >= TM) : N, 1, 1); fer = Pretos.solta(P, depoisDa(SO),'],
  [CS, "['sc_soco', BATE - .005, 1], ['sc_cai', BATE + .5, 1]]", "...(REAL ? [] : [['sc_soco', BATE - .005, 1]]), ['sc_cai', BATE + .5, 1]]"],
  [CS, 'olho: CO.clone().setY(1.62), alvo: v(D1.x, 1.35, D1.z), D: 4.6', 'olho: CO.clone().setY(CO.y + 1.62), alvo: v(D1.x, 1.35, D1.z), D: 4.6'],
  [CS, '.05 * exp(-(t - BATE) * 9) : 0)', '(REAL ? 0 : .05) * exp(-(t - BATE) * 9) : 0)'],
  [CS, 'u.uCpA.value.set(0, mx(.3, -.2, (t - TX) / .3)', 'u.uCpA.value.set(0, CO.y + mx(.3, -.2, (t - TX) / .3)'],
  [CS, 'const dk = su((t - INI) / .5) * (1 - .15', "const dk = (TROCA ? su((t - TM + .2) / .3) : su((t - INI) / .5)) * (1 - .15"],
  [CS, 'P.dobra(c.clone().setY(1), 2.6, .42', 'P.dobra(c.clone().setY(c.y + 1), 2.6, .42'],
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
  // V: px/pz i = onde abre o portal i (em cima de quem estava na área); bx/bz i = onde o feixe i está agora. Os feixes perseguem gente de
  // verdade, então tudo o que sai do chão por onde eles passam é contado de um lugar qualquer e muda pra debaixo do feixe na hora de nascer
  [V, '.map(([x, z, y, r, n], i) => ({ i, c: v(x, y, z),', `.map(([x, z, y, r, n], i) => ({ i, c: v(THREE.par('px' + i, x), y, THREE.par('pz' + i, z)),`],
  [V, 'const SOBE = .5,', `const ${REAL}; const SOBE = .5,`],
  [V, 'const PERS = (() => { const g', 'const PERS = REAL ? { g: [], b: PO.map(p => ({ tr: [[p.c.x, p.c.z]] })) } : (() => { const g'],
  [V, 'const noChao = (j, t) => { const', `const BV = PO.map(p => ({ x: p.c.x, z: p.c.z })); let ub = -1, NASCE = [], iN = 0, FU = null, mexeu = false;
const siga = t => { const k = ub < 0 ? 1 : 1 - exp(-max(0, t - ub) * 16); ub = t; BV.forEach((b, j) => { b.x += (THREE.par('bx' + j, b.x) - b.x) * k; b.z += (THREE.par('bz' + j, b.z) - b.z) * k; }); };
// o chão que o feixe acabou de abrir
const abre = t => { PO.forEach((p, j) => { if (t < p.tb + .03 || t > TF) return; const { x, z } = BV[j], R = 6.6; for (let Z = floor(z - R - 1); Z <= z + R + 1; Z++) for (let X = floor(x - R - 1); X <= x + R + 1; X++) { const d = hypot(X + .5 - x, Z + .5 - z) / (R * (.86 + .3 * Mundo.hash(X, Z, 5))); if (d > 1) continue; const c = col(X, Z), f = 8.5 * sqrt(1 - d * d) + 1.3 * Mundo.hash(X, Z, 8); if (t - TB + .09 * d < Q[c]) { Q[c] = t - TB + .09 * d; mexeu = true; } if (f > FU[c]) { FU[c] = f; if (f >= .75) H1[c] = H0[c] - Math.round(f); } } }); if (mexeu) { mexeu = false; W0.tx.needsUpdate = true; } };
// uma peça (at = os lugares dela, i = qual) que nasce em t no chão do feixe j
const muda = (at, i, j, t) => { NASCE.push({ t, j, f: d => { at.array[i * 4] += d.x; at.array[i * 4 + 1] += d.y; at.array[i * 4 + 2] += d.z; at.needsUpdate = true; } }); };
const mudaTudo = (ms, L) => { for (const m of ms) for (const q of L) muda(m.geometry.attributes.iA, q.i, q.j, q.t); };
const nasce = t => { while (iN < NASCE.length && NASCE[iN].t <= t) { const n = NASCE[iN++], c = noChao(n.j, t); n.f(c.sub(v(PO[n.j].c.x, H0[col(PO[n.j].c.x, PO[n.j].c.z)] + 1, PO[n.j].c.z))); } };
const noChao = (j, t) => { if (REAL) return v(BV[j].x, chao(BV[j].x, BV[j].z, t), BV[j].z); const`],
  [V, 'PERS.b.forEach((b, j) => b.tr.forEach(([x, z], n) => {', 'if (!REAL) PERS.b.forEach((b, j) => b.tr.forEach(([x, z], n) => {'],
  [V, 'H1 = a.t; H2 = b.t;', 'H1 = REAL ? a.t.slice() : a.t; H2 = b.t; FU = fu;'],
  [V, 'gs = GE.map((p, i) => {', 'gs = REAL ? [] : GE.map((p, i) => {'],
  [V, 'const A = [], L = [], X = [];', 'const A = [], L = [], X = [], KT = [], CT = [], NT = [], ST = []; NASCE = []; iN = 0;'],
  [V, 'arco: rr(.6, 3.6), min: -14 }); } }); raL = new F.Raios(P, L);', 'arco: rr(.6, 3.6), min: -14 }); if (REAL) { const l = L[L.length - 1]; NASCE.push({ t, j, f: d => { l.a.add(d); l.b.x += d.x; l.b.z += d.z; l.b.y = chao(l.b.x, l.b.z, l.t) + .04; } }); } } }); raL = new F.Raios(P, L);'],
  [V, 'const c = noChao(j, t); sol(c, CIMA, 1.5, 6, 11, 42, t, .24, { es: .045, cai: 24, vida: 1.3 }); }', 'const c = noChao(j, t), i0 = K.length; sol(c, CIMA, 1.5, 6, 11, 42, t, .24, { es: .045, cai: 24, vida: 1.3 }); if (REAL) for (let i = i0; i < K.length; i++) KT.push({ i, j, t }); }'],
  [V, 't += .16) C.push({ p: noChao(j, t).add(v(0, 1, 0)), r: rr(6, 8.4), t, dura: .24, f: .6 }); });', 't += .16) { C.push({ p: noChao(j, t).add(v(0, 1, 0)), r: rr(6, 8.4), t, dura: .24, f: .6 }); if (REAL) CT.push({ i: C.length - 1, j, t }); } });'],
  [V, 'cla = new F.Claroes(P, C);', 'cla = new F.Claroes(P, C); if (REAL) { mudaTudo(cen.m, KT); mudaTudo(cla.m.slice(0, 1), CT); }'],
  [V, '[rr(2.4, 4.2), r(), r() < .4 ? .8 : .1, rr(.55, .8)]]);', '[rr(2.4, 4.2), r(), r() < .4 ? .8 : .1, rr(.55, .8)]]); if (REAL) NT.push({ i: N.length - 1, j, t });'],
  [V, 'g: ty > 1 ? .035 : tam() * 3.6, ty }); } } });', 'g: ty > 1 ? .035 : tam() * 3.6, ty }); if (REAL) ST.push({ i: S.length - 1, j, t }); } } });'],
  [V, '{ t: TX + .03, c: v(CE.x, 0, CE.z), f: 46, R: 90 }], FIM);', `{ t: TX + .03, c: v(CE.x, 0, CE.z), f: 46, R: 90 }], FIM);
    if (REAL) { const de = []; NT.forEach(q => { de[q.i] = q; }); const seg = ids => ids.map((n, i) => ({ n, i })).filter(q => de[q.n]).map(q => ({ i: q.i, j: de[q.n].j, t: de[q.n].t })); mudaTudo(fum.f.m, NT); const ca = fum.k; if (ca.m) mudaTudo([ca.m], seg(ca.dePo)); if (ca.l) mudaTudo(ca.l.m, seg(ca.deLe)); mudaTudo(fer.l.m, ST); }`],
  [V, 'vo1 = P.voam(P.fases[1].tirados, 620,', `const solto = () => { const l = [], w = P.fases[0].v; for (let i = 0; i < 2600; i++) { const a = r() * TAU, e = 50 * sqrt(r()), x = floor(CE.x + cos(a) * e), z = floor(CE.z + sin(a) * e), y = H0[col(x, z)], b = w[Mundo.idx(x, y, z)]; if (b) l.push([x, y, z, b]); } return l; };
    vo1 = P.voam(REAL ? solto() : P.fases[1].tirados, 620,`],
  [V, 'return d < 84 ? TP - TB + d / VO : 1e9; } });', `return d < 84 ? TP - TB + d / VO : 1e9; } });
    if (REAL) { vo1.userData.L.forEach((b, i) => { const j = i % 7, tb = PO[j].tb + .08, t = tb + (TF - tb - .05) * r(), ang = r() * TAU, e = 5.4 * sqrt(r()); b.t0 = t - TB; b.leva = 1e9; NASCE.push({ t, j, f: () => { const x = BV[j].x + cos(ang) * e, z = BV[j].z + sin(ang) * e, q = v(x, H0[col(x, z)] - 1 - 2 * r(), z), ve = b.ve.clone(); b.p.copy(q); let tt = 0; while (tt < 7) { tt += .02; ve.y -= .42; q.addScaledVector(ve, .02); const h = chao(q.x, q.z, t) + b.s / 2; if (ve.y < 0 && q.y < h) { q.y = h - .02; break; } } b.q.copy(q); b.tl = tt; b.leva = TP - TB + hypot(q.x - CE.x, q.z - CE.z) / VO; } }); }); NASCE.sort((a, b) => a.t - b.t); }`],
  [V, 'p = alvo(9, t).p; return', 'p = REAL ? noChao(0, t) : alvo(9, t).p; return'],
  [V, 'T0 = t; corpo(t, P); t = tw(t);', 'T0 = t; if (REAL) { siga(t); if (t > TB - .5) { if (t < TF + .1) abre(t); nasce(t); } } corpo(t, P); t = tw(t);'],
  // Shift+B: dele = de quem ele rouba (na ordem da lista VIT), ax/ay/az = onde está. volta 1 = só a hora em que o dono recupera, 2 = só a técnica que falha na mão dele
  [SF, "let quem = 'clarao';", `const ${REAL}, VOLTA = THREE.par('volta', 0), SO = REAL && VOLTA < .5; let quem = Object.keys(VIT)[THREE.par('dele', 0)];`],
  [SF, 'const ALVO = v(.4, 0, 9),', "const ALVO = v(THREE.par('ax', .4), THREE.par('ay', 0), THREE.par('az', 9)),"],
  [SF, 'Object.assign(g1, { FIM: TB + 3.2,', 'Object.assign(g1, { FIM: SO || VOLTA > 1.5 ? TF + 2.7 : TB + 3.2,'],
  [SF, 'poe(P.inim, PRESO, ALVO.x, .5, ALVO.z, PI);', 'poe(P.inim, PRESO, ALVO.x, .5 + ALVO.y, ALVO.z, PI);'],
  [SF, '...F.coroa(r, { c: v(ALVO.x, .06, ALVO.z)', '...F.coroa(r, { c: v(ALVO.x, ALVO.y + .06, ALVO.z)'],
  [SF, 'const sl = v(ALVO.x, .9, ALVO.z - .5);', 'const sl = v(ALVO.x, ALVO.y + .9, ALVO.z - .5);'],
  [SF, 'const w = v(ALVO.x, 1.25, ALVO.z - .4);', 'const w = v(ALVO.x, ALVO.y + 1.25, ALVO.z - .4);'],
  [SF, 'p: [ALVO.x + cos(a) * k, .2 + 1.5 * r(), ALVO.z + sin(a) * k]', 'p: [ALVO.x + cos(a) * k, ALVO.y + .2 + 1.5 * r(), ALVO.z + sin(a) * k]'],
  [SF, 'p: [sl.x + .25 + rr(-.1, .1), 1.05 + rr(-.1, .1), sl.z - .2]', 'p: [sl.x + .25 + rr(-.1, .1), ALVO.y + 1.05 + rr(-.1, .1), sl.z - .2]'],
  [SF, 'fer = Pretos.solta(P, S, [{ t: T1, c: v(ALVO.x, .6, ALVO.z)', 'const vale = t => VOLTA < .5 || (VOLTA > 1.5 ? t > TF - .1 && t < TB - .2 : t > TB - .2); fer = Pretos.solta(P, S.filter(q => vale(q.t)), [{ t: T1, c: v(ALVO.x, ALVO.y + .6, ALVO.z)'],
  [SF, 'fum = Pretos.fumo(P, N); },', 'fum = Pretos.fumo(P, N.filter(q => vale(q[0][3]))); },'],
  [SF, 'ALVO.x, sobe, ALVO.z, PI);', 'ALVO.x, sobe + ALVO.y, ALVO.z, PI);'],
  [SF, 'pe = v(ALVO.x, sobe, ALVO.z), A =', 'pe = v(ALVO.x, sobe + ALVO.y, ALVO.z), A ='],
  [SF, 'c: v(ALVO.x, .05, ALVO.z), d: v(0, 1, 0), r: 2.1', 'c: v(ALVO.x, ALVO.y + .05, ALVO.z), d: v(0, 1, 0), r: 2.1'],
  [SF, 'const li = lento((t - TB - .1) / .8),', 'const li = SO ? lento((t - TF - 1.15) / .6) : VOLTA > 1.5 ? 1 : lento((t - TB - .1) / .8),'],
  [SF, 'ace = lento((t - TB - .9) / .6),', 'ace = VOLTA > 1.5 ? 1 : lento((t - TB - .9) / .6),'],
  [SF, 'sel.em(t < TL ? null', 'sel.em(t < TL || VOLTA > 1.5 ? null'],
  [SF, '(1 - .8 * lento((t - TB) / 1.6)), ca =', '(VOLTA > .5 ? 0 : SO ? 1 - lento((t - TF - .9) / 1.6) : 1 - .8 * lento((t - TB) / 1.6)), ca ='],
  ['golpes/mistica.js', 'let le_ = r();', 'let le_ = r(), kN = -1; const dePo = [], deLe = [];'],
  ['golpes/mistica.js', 'of N) { const dentro = () =>', 'of N) { kN++; const dentro = () =>'],
  ['golpes/mistica.js', '(.75 + .5 * gr), r(), br ? 1 : 0, 0]]); }\n    le_ +=', '(.75 + .5 * gr), r(), br ? 1 : 0, 0]]); dePo.push(kN); }\n    le_ +='],
  ['golpes/mistica.js', 'gi: LE.length % 2 ? .6 : -.6 }); } }\n  const q = grupo();', 'gi: LE.length % 2 ? .6 : -.6 }); deLe.push(kN); } }\n  const q = grupo();'],
  ['golpes/mistica.js', 'return { q, em(t, letra = true) {', 'return { q, m, l, dePo, deLe, em(t, letra = true) {'],
  ['golpes/pretos.js', 'const k = Mistica.camadas(P, N, pe); return { em(t) { f.em(t, true); k.em(t); } }; };', 'const k = Mistica.camadas(P, N, pe); return { f, k, em(t) { f.em(t, true); k.em(t); } }; };'],
  ['golpes/pretos.js', 'l.q.uPe.value = pe; return { em(t) { l.em(t, true); } }; }', 'l.q.uPe.value = pe; return { l, em(t) { l.em(t, true); } }; }'],
  ['golpes/pretos.js', 'vec3 P=mix(A.xyz,B.xyz,m); float gs', 'vec3 P=mix(A.xyz,B.xyz,m)+iA.xyz; float gs'],

  // Shift+V: n jogadores parados junto com o tick; gx/gy/gz i = onde cada um estava. Os corpos de verdade voltam na onda
  [VS, 'const TF = 1.72,', `const ${REAL}; const TF = 1.72,`],
  [VS, '].map((g, i) => ({ ...g, i })), rel', "].map((g, i) => ({ ...g, i })).slice(0, REAL ? 0 : 5), GR = [0, 1, 2, 3, 4, 5, 6, 7].slice(0, THREE.par('n', 0)).map(i => v(THREE.par('gx' + i, 0), THREE.par('gy' + i, 0), THREE.par('gz' + i, 0))), rel"],
  [VS, 'hol = gs.map(F.Gelo.holo);', 'if (REAL) gs = GR.map(() => P.gente(P.inim.m.uniforms.uMap.value, 4)); hol = gs.map(F.Gelo.holo);'],
  [VS, 'GE.forEach((g, i) => { const b = gs[i]', "if (REAL) GR.forEach((p, i) => { const b = gs[i], d = v(-p.x, 0, -p.z).normalize(); hol[i].uHolo.value = .9 * pa; hol[i].uHc.value.copy(p).add(v(0, 1, 0)); hol[i].uHd.value.copy(d); const on = t < TO + .02 && F.Gelo.copia(b, 'f' + i + '_', p); pel[i].em(on ? pa * (.9 + .08 * sin(t * 9 + i)) : 0); b.g.visible = on; });\n    GE.forEach((g, i) => { const b = gs[i]"],

  // B: n corpos; c{i}x/z = onde a pessoa estava quando morreu (o corpo cai dali igual ao que já está no mundo), c{i}w = rumo, v e g = empurrão e giro,
  // s = semente, o = quanto o mundo está girado em relação à cena, y = altura do chão dele, p = altura do chão da vaga. lutam 1 = os de verdade assumem
  [RG, '.multiplyScalar(1.6))), an', '.multiplyScalar(1.6).applyAxisAngle(v(0, 1, 0), o.vira || 0))), an'],
  [B, 'for (const V2 of [2]) { const V3 = V2 === 2;', `for (const V2 of [2]) { const V3 = V2 === 2, ${REAL};`],
  [B, 'const MORTOS = V2 ? [', 'const TODOS = V2 ? ['],
  [B, 'const ALVO = V2 ?', `// no jogo: as vagas são ocupadas da mais perto da câmera pra mais longe
const ORDEM = [3, 2, 6, 0, 1, 4, 5], MORTOS = (REAL ? ORDEM.slice(0, max(1, THREE.par('n', 7))) : [0, 1, 2, 3, 4, 5, 6]).map((k, i) => { const m = TODOS[k], c = 'c' + i; return { ...m, x: THREE.par(c + 'x', m.x), z: THREE.par(c + 'z', m.z), x1: m.x, z1: m.z, cor: REAL ? 0xffffff : m.cor, w: THREE.par(c + 'w', 0), ve: [THREE.par(c + 'vx', m.ve[0]), THREE.par(c + 'vy', m.ve[1]), THREE.par(c + 'vz', m.ve[2])], giro: [THREE.par(c + 'gx', m.giro[0]), THREE.par(c + 'gy', m.giro[1]), THREE.par(c + 'gz', m.giro[2])], sem0: THREE.par(c + 's', 31 + i * 17), vira: THREE.par(c + 'o', 0), y0: THREE.par(c + 'y', 0), y1: THREE.par(c + 'p', 0), quem0: LONGE[k][4] }; });
// o caminho de quem está do outro lado do Fim desvia dele
const desvia = (x, z, a, b) => { const dx = a - x, dz = b - z, u = cl(-(x * dx + z * dz) / max(.01, dx * dx + dz * dz)), px = x + dx * u, pz = z + dz * u, d = hypot(px, pz), f = max(0, 2.6 - d) * 2.4 * min(1, 4 * u * (1 - u) + .3), ux = d > .05 ? px / d : 1, uz = d > .05 ? pz / d : 0; return [(x + a) / 2 + ux * f, (z + b) / 2 + uz * f]; };
const ALVO = V2 ?`],
  [B, 'if (V3) { const [x, z, a, b, quem] = LONGE[i], dx', 'if (V3) { const D = REAL ? desvia(m.x, m.z, m.x1, m.z1) : [LONGE[i][2], LONGE[i][3]], x = REAL ? m.x : LONGE[i][0], z = REAL ? m.z : LONGE[i][1], a = D[0], b = D[1], quem = m.quem0; m.x = m.x1; m.z = m.z1; const dx'],
  [B, 'm.sem = 31 + i * 17;', 'm.sem = m.sem0;'],
  [B, 'm.yaw = atan2(-x, -z) + [.6, -1, 2, .4, -2, 1.3, -.5][i];', 'm.yaw = REAL ? m.w : atan2(-x, -z) + [.6, -1, 2, .4, -2, 1.3, -.5][i];'],
  [B, 'const corpo = (m, t) => {', `const corpo = (m, t) => { const o = deitado(m, t), h = mx(m.y0, m.y1, PUXA((t - m.arrasta.t0) / (m.arrasta.t1 - m.arrasta.t0))); if (abs(h) < .01) return o; const s = v(0, h, 0), so = q => ({ p: q.p.clone().add(s), q: q.q }); return { body: so(o.body), head: so(o.head), armR: so(o.armR), armL: so(o.armL), legR: so(o.legR), legL: so(o.legL) }; };
const deitado = (m, t) => {`],
  [B, 'MORTOS[i].at = t; MORTOS[i].pe', 'if (i >= MORTOS.length) return; MORTOS[i].at = t; MORTOS[i].pe'],
  [B, "id: 'decreto', runaChao", "id: 'decreto', mortos: MORTOS, runaChao"],
  [B, 'uCo: { value: MORTOS.map(', 'uCo: { value: TODOS.map('],
  [B, 'const PERTO = MORTOS[3];', 'const PERTO = MORTOS[REAL ? 0 : 3];'],
  [B, "[[MORTOS[3].arrasta.t0, 'Arrasta", "[[PERTO.arrasta.t0, 'Arrasta"],
  [B, 'U.uRaiA.value[i] = 2.6; });', 'U.uRaiA.value[i] = 2.6; }); for (let i = MORTOS.length; i < 7; i++) U.uRai.value[i].set(0, -9, 0, 0);'],
  // quem levantou já é gente de verdade lutando: some da cena
  [B, 'cha.manda(); chaM.visible = t > T1;', "if (REAL && THREE.par('lutam', 0) > .5) bs.forEach((b, i) => { b.g.visible = false; for (let j = 0; j < 10; j++) cha.poe('iB', i * 10 + j, [0, 0, 0, 0]); }); cha.manda(); chaM.visible = t > T1;"],
  // ao montar, a prévia passa o golpe inteiro só pra saber onde ficam as mãos e as runas: os raios, que são o mais demorado de contar, esperam a hora deles (as pontas
  // já sobem pro chão aqui, como subiriam se fossem contados)
  ['golpes/fim.js', 'const vivas = [];', 'const calados = [], vivas = [];'],
  ['golpes/fim.js', 'root.Fim = { vivas,', 'root.Fim = { calados, vivas,'],
  ['golpes/fim.js', 'em(t) { this.j = 0; for (const l of this.L)', 'em(t) { this.j = 0; if (calados.length) { for (const l of this.L) { const q = (t - l.t) / l.dura, ch = l.min ?? .03; if (q < 0 || q >= 1 || (l.min == null && l.fundo)) continue; if (l.a.y < ch) l.a.y = ch; if (l.b.y < ch) l.b.y = ch; } return; } for (const l of this.L)'],
  ['golpes/mistica.js', "st.ver = 'dono';\n  for (let i = 0; i <= n; i++)", "st.ver = 'dono'; Fim.calados.push(1);\n  for (let i = 0; i <= n; i++)"],
  ['golpes/mistica.js', 'st.ver = ver; st.t = t0; Fim.vivas.length = 0;', 'st.ver = ver; st.t = t0; Fim.vivas.length = 0; Fim.calados.length = 0;'],

  // Shift+V: n = quantos estavam perto (ax/ay/az = onde cada um está), só pras valas e pros raios. Os corpos são os jogadores de verdade
  // o recorte da casca é sempre o mesmo e pesa 70% da montagem: um golpe de fuga não pode entrar atrasado
  [RO, 'const B = new T.IcosahedronGeometry(1, 17).attributes.position, A = {', "const A = THREE.guarda('rompe_casca' + n, () => { const B = new T.IcosahedronGeometry(1, 17).attributes.position, A = {"],
  [RO, 'A.aE.push(max(0, e)); } }', 'A.aE.push(max(0, e)); } } return A; });'],
  [RO, 'const TS = 1.5,', `const ${REAL}; const TS = 1.5,`],
  [RO, 'd, p: v(sin(a / 57.2958) * d, 0, cos(a / 57.2958) * d) }));', `d, p: v(sin(a / 57.2958) * d, 0, cos(a / 57.2958) * d) })).slice(0, THREE.par('n', 5));
if (REAL) for (const g of GE) { g.p.set(THREE.par('ax' + g.i, g.p.x), THREE.par('ay' + g.i, 0), THREE.par('az' + g.i, g.p.z)); g.an = atan2(g.p.x, g.p.z); }`],
  [RO, 'path: () => GE[0].p }', 'path: () => GE.length ? GE[0].p : v(0, 0, 1.5) }'],
  [RO, "marcas: [[GE[0].f, 'Apanhando']", "marcas: [[.3, 'Apanhando']"],
  [RO, "...GE.map((g, i) => ['sr_apanha_'", "...(REAL ? [] : GE).map((g, i) => ['sr_apanha_'"],
  [RO, 'gs = GE.map((g, i) => {', 'gs = (REAL ? [] : GE).map((g, i) => {'],
  [RO, 'b: g.p.clone().multiplyScalar(1.35).setY(1.1)', 'b: g.p.clone().multiplyScalar(1.35).setY(g.p.y + 1.1)'],
  [RO, 'GE.forEach((g, i) => { const m = gs[i], t0 = TE + .03;', 'GE.forEach((g, i) => { if (REAL) return; const m = gs[i], t0 = TE + .03;'],
];
