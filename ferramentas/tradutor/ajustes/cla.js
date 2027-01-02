// O que o jogo manda pros golpes do Clarão. alvo = distância de quem ele mira, em blocos.
const M = 'golpes/m.js', H = 'golpes/h.js', L = 'golpes/l.js', G = 'golpes/g.js', D = 'golpes/d.js', PE = 'golpes/pecas.js';
// o mini no jogo: real = o aliado é quem recebe de verdade (o corpo do alvo), parte = qual pedaço da prévia, e a cena acende e apaga sozinha nas pontas do pedaço
const REAL = "REAL = THREE.par('real', 0) > .5, PARTE = THREE.par('parte', 0), DE = THREE.par('de', 0), ATE = THREE.par('ate', 99), lev = t => REAL ? (DE > .1 ? su((t - DE) / .35) : 1) * (1 - su((t - ATE + .9) / .8)) : 1, vivo = (q, t) => !REAL || t >= DE - .1, ";
const SEM_BLOCO = ['P.fases[1].tirados', '(P.fases.length > 1 ? P.fases[1].tirados : [])'];
const de = (f, l) => l.map(([a, b]) => [f, a, b]);
module.exports = [
  ['golpes/z.js', 'ZA = 11.5', "ZA = THREE.par('alvo', 11.5)"],
  ['golpes/x.js', 'ZA = 10.5', "ZA = THREE.par('alvo', 10.5)"],
  ['golpes/v.js', 'IMP = v(.3, 0, 15)', "IMP = v(.3, 0, THREE.par('alvo', 15))"],
  ['golpes/v.js', 'IMP.z = pw(15, 27)', "IMP.z = pw(THREE.par('alvo', 15), THREE.par('alvo', 27))"],
  // o segundo C: de onde ele estava no ar (px, py, pz), com o ponto do mergulho no lugar de sempre
  ['golpes/c.js', 'let ap = null;', "let ap = THREE.par('py', 0) > 0 ? { p: v(THREE.par('px', 0), THREE.par('py', 0), THREE.par('pz', 0)), m: CQ.clone() } : null;"],
  // onde ficam os raios parados no chão, pro dano ser nos mesmos lugares
  ['golpes/v.js', 'for (let i = 0, n = 0; n < NFO && i < 400; i++)', 'this.focos = []; for (let i = 0, n = 0; n < NFO && i < 400; i++)'],
  ['golpes/v.js', 'if (i % 6 === 5) n++; continue; } n++;', 'if (i % 6 === 5) n++; continue; } n++; this.focos.push([x, z]);'],
  // uma lista sem nada (ninguém na roda, chão sem bloco pra arrancar) não desenha nada, em vez de derrubar o golpe inteiro
  ['golpes/pecas.js', 'class Lista { constructor(P, L, geo, at, capas, vS, fS) { ', 'class Lista { constructor(P, L, geo, at, capas, vS, fS) { if (!L.length) { this.ini = 1e9; this.fim = -1e9; this.q = { uK: { value: -9 } }; this.m = []; return; } '],
  // depois que o corpo volta pra pessoa (ou pro aliado), a arma na mão é a do jogo: a da cena some junto com o corpo
  [PE, 'class Arma { constructor', "const COM_MINI = THREE.par('mini', 0) > .5;\nconst naMao = (P, b) => { const so = THREE.par('solta', 1e9), t = P.st.t, hit = P.st.hit; if (so > 1e8) return true; if (b === P.dono) return t < so && (hit == null || t < hit + .05); return b !== P.inim || THREE.par('real', 0) < .5 || t >= THREE.par('preso0', 1e9) && t < THREE.par('preso1', -1); };\nclass Arma { constructor"],
  [PE, 'mao(b, s, carga = .2, L = s.blade) { this.g.visible = true;', 'mao(b, s, carga = .2, L = s.blade) { this.g.visible = naMao(this.P, b);'],
  [PE, 'br.applyQuaternion(Q), { corpo: b, ...o }); }', "br.applyQuaternion(Q), { corpo: b, ...o }); this.g.visible = naMao(this.P, b) && THREE.par('sem', 0) < .5; }"],

  // com os dois machados (mini = 1), a esquerda não segura mais o cabo do grande: ela leva o mini em todos os golpes dele. A lâmina fica
  // de pé na mão livre e acompanha o braço nas pancadas de duas mãos. Sem o mini, tudo igual à prévia
  ['rig.js', 'function solve(ks, t) {', "const COM_MINI = THREE.par('mini', 0) > .5;\nfunction solve(ks, t) {"],
  ['rig.js', 'if (s > 0 && p.g2 > 0) {', "if (s > 0 && p.g2 > 0 && !COM_MINI) {"],
  ['rig.js', '  // escudo no braço esquerdo: pra onde', "  if (!ks[0].b2 && COM_MINI) { const m = 78 - 88 * p.g2, x2 = dir(p.la[0], p.la[1] + m).applyQuaternion(Y), y2 = dir(p.la[0], p.la[1] + m + 90).applyQuaternion(Y), dE = out.armL.hand.clone().sub(out.armL.pos).normalize(); out.blade2 = M(out.armL.pos.clone().addScaledVector(dE, 10 * out.armL.x - .6), new T.Quaternion().setFromRotationMatrix(new T.Matrix4().makeBasis(x2, y2, V().crossVectors(x2, y2)))); }\n  // escudo no braço esquerdo: pra onde"],
  [PE, 'this.pt = v(cx, 0, 0); }', "this.pt = v(cx, 0, 0); if (!mini && COM_MINI) { const par = new Arma(P, 1), poe = P.pose; P.dono.g.add(par.g); par.g.scale.setScalar(1); P.pose = (b, s) => { poe(b, s); if (b !== P.dono) return; par.g.visible = naMao(P, b); par.q.uCarga.value = .4; par.g.position.copy(s.blade2.pos); par.g.quaternion.copy(s.blade2.q); }; } }"],

  // H: parte 1 = chama do céu até ficar com os dois; parte 2 = larga pro aliado, que está em ax ay az (o giro já deixa ele do lado em que fica na prévia)
  ...de(M, [
    ['const INI = .25, CHAMA = .8, T0 = 1.35, T1 = 1.8, GIRA = 2.35, DOIS = 3.05, LARGA = 4.42, FINCA = 4.72, PEGA = 5.4, ARR = 5.7, FIM = 7.5, ZA = 13, CEU = v(-58, 112, 84);\nconst AP = v(3.55, 0, 4.5), AY = atan2(-.95, -1.25), AF = atan2(-AP.x, ZA - AP.z);',
      "const " + REAL + "AP = v(THREE.par('ax', 3.55), THREE.par('ay', 0), THREE.par('az', 4.5)), VOO = PARTE === 2 ? max(.3, hypot(AP.x, AP.z) / 22) : .3, AT = VOO - .3, CHAO = PARTE === 2 ? AP.y : 0;\nconst INI = .25, CHAMA = .8, T0 = 1.35, T1 = 1.8, GIRA = 2.35, DOIS = 3.05, LARGA = PARTE === 1 ? 1e4 : 4.42, FINCA = LARGA + VOO, PEGA = LARGA + .98 + AT, ARR = LARGA + 1.28 + AT, FIM = 7.5 + AT, ZA = 13, CEU = v(-58, 112, 84);\nconst AY = atan2(-.95, -1.25), AF = atan2(-3.55, 8.5);"],
    ['AL = C.chaves(PosesCla.aliado);', 'AL0 = C.chaves(PosesCla.aliado), AL = t => AL0(t - AT);'],
    ['depois(M) { const c = v(0, 0, .3)', 'depois(M) { if (PARTE === 2) return []; const c = v(0, 0, .3)'],
    ["al = P.gente(await C.pele('vanguarda'), 4);", "al = REAL ? P.inim : P.gente(await C.pele('vanguarda'), 4);"],
    ['P.poe(al, AP.x, 0, AP.z, AY);', 'P.poe(al, AP.x, AP.y, AP.z, AY);'],
    ['(MP.y - .12) / (C.CM * P.S)', '(MP.y - AP.y - .12) / (C.CM * P.S)'],
    ['.setY(.06), D = P.dono', '.setY(CHAO + .06), D = P.dono'],
    ['chao = (c, a, d) => v(c.x + cos(a) * d, .03, c.z + sin(a) * d)', 'chao = (c, a, d) => v(c.x + cos(a) * d, CHAO + .03, c.z + sin(a) * d)'],
    ['if (t > LARGA - .3) break;', "if (t > min(LARGA - .3, THREE.par('solta', 1e9) + .05)) break;"],
    ['a: cab.clone().setY(.25)', 'a: cab.clone().setY(CHAO + .25)'],
    ['p: cab.clone().setY(.3)', 'p: cab.clone().setY(CHAO + .3)'],
    SEM_BLOCO,
    ['vira = su((t - 4.55) / .3)', 'vira = su((t - 4.55 - AT) / .3)'],
    ['P.poe(al, AP.x, 0, AP.z, ya);', 'P.poe(al, AP.x, AP.y, AP.z, ya);'],
    ['G.position.y += 1.1 * 4', 'G.position.y += 1.1 * (VOO / .3) * 4'],
    ['v(0, 0, 1), TAU * (1 - u))); mini.q.uCarga.value = .8; }', 'v(0, 0, 1), TAU * Math.round(VOO / .3) * (1 - u))); mini.q.uCarga.value = .8; }'],
    ['const ve = q > .2 ?', 'if (!REAL) { const ve = q > .2 ?'],
    ["rosto: v(0, 0, 0) });\n    P.inim.g.updateWorldMatrix", "rosto: v(0, 0, 0) }); }\n    P.inim.g.updateWorldMatrix"],
    ['(1 - su((t - 6.3) / 1.0));', '(1 - su((t - 6.3 - AT) / 1.0)) * lev(t);'],
    ['.30 * (1 - .6 * su((t - LARGA) / .5));', '.30 * (1 - .6 * su((t - LARGA) / .5)); U.uLuz.value *= lev(t);'],
    ['(t > ARR ? exp(-(t - ARR) * 4) : 0); } else', '(t > ARR ? exp(-(t - ARR) * 4) : 0); U.uLuz2.value *= lev(t); } else'],
    ['(1 - su((t - T1) / .8)), 0);\n', '(1 - su((t - T1) / .8)), 0); if (PARTE === 2) { w.uCe.value.set(0, 24, 0, .05); w.uFla.value.set(0, 0, 0, 0); }\n'],
  ]),

  // H de novo (parte 1: puxa da mão do aliado) e Shift+H (parte 2: devolve pro céu). O voo estica com a distância, e o que vem depois dele espera
  ...de(H, [
    ['const INI = .3, SAI = .95, PEGA = 1.3, ARMA = 2.75, SOBE = 3.4, CEUT = 3.88, FIM = 6, ZA = 15, CEU = v(50, 112, 88), AP = v(3.7, 0, 5.6), AF = atan2(-AP.x, ZA - AP.z);',
      "const " + REAL + "AP = v(THREE.par('ax', 3.7), THREE.par('ay', 0), THREE.par('az', 5.6)), VOO = PARTE === 1 ? max(.35, hypot(AP.x, AP.z) / 30) : .35, AT = VOO - .35;\nconst INI = .3, SAI = .95, PEGA = SAI + VOO, ARMA = PARTE === 1 ? 1e4 : 2.75, SOBE = ARMA + .65, CEUT = ARMA + 1.13, FIM = 6 + AT, ZA = 15, CEU = v(50, 112, 88), AF = atan2(-3.7, 9.4);"],
    ['PO = C.chaves(PosesCla.h)', 'PO0 = C.chaves(PosesCla.h), PO = t => PO0(t <= SAI ? t : t < PEGA ? SAI + (t - SAI) * .35 / VOO : t - AT)'],
    ["al = P.gente(await C.pele('vanguarda'), 4);", "al = REAL ? P.inim : P.gente(await C.pele('vanguarda'), 4);"],
    ['const pega = (b, s, L, x, z, ya) => { P.pose(b, s); P.poe(b, x, 0, z, ya);', 'const pega = (b, s, L, x, z, ya) => { P.pose(b, s); P.poe(b, x, b === al ? AP.y : 0, z, ya);'],
    ['for (let i = 0; i < 26; i++) { const t = INI + .28', 'for (let i = 0; i < 26 + 40 * AT; i++) { const t = INI + .28'],
    ['for (let i = 0; i < 9; i++) { const t = SAI + .03', 'for (let i = 0; i < 9 + 29 * AT; i++) { const t = SAI + .03'],
    ['P.poe(al, AP.x, 0, AP.z, AF);', 'P.poe(al, AP.x, AP.y, AP.z, AF);'],
    ["P.rival(t, { path: () => v(-.6, 0, ZA), bate: 1e9, olha: v(0, 1.5, 0), rosto: v(0, 0, 0) });", "if (!REAL) P.rival(t, { path: () => v(-.6, 0, ZA), bate: 1e9, olha: v(0, 1.5, 0), rosto: v(0, 0, 0) });"],
    ['U.uDark.value = max(.45 * su((t - INI) / .5) * (1 - su((t - 2.2) / .6)), .8 * su((t - ARMA + .2) / .6) * (1 - su((t - 4.6) / 1)));', 'U.uDark.value = max((PARTE === 2 ? 0 : .45) * su((t - INI) / .5) * (1 - su((t - 2.2 - AT) / .6)), .8 * su((t - ARMA + .2) / .6) * (1 - su((t - 4.6) / 1))) * lev(t);'],
    ['.16 * (z > 0 ? exp(-z * 4) : 0);', '.16 * (z > 0 ? exp(-z * 4) : 0); U.uLuz.value *= lev(t);'],
  ]),

  // os três golpes de quem está com o mini: parte 1, 2 e 3. ta/tb = tem inimigo ali; xa ya za, xb yb zb = onde; pz py = onde ele cai
  ...de(L, [
    ['const H = [.6, 1.0, 1.5], NR = [7, 8, 11], PULA = 3.1, CAI = 3.9, LANCA = 5.6, PEGA = 5.84, SOLTA = 6.3, VOLTA = 7.05, FIM = 8.6, PZ = 5.2, BZ = 6.95, EA = v(.1, 0, 10.6), EB = v(-3.1, 0, 11.6);',
      "const " + REAL + "TA = THREE.par('ta', 1) > .5, TB = THREE.par('tb', 1) > .5, EA = v(THREE.par('xa', .1), THREE.par('ya', 0), THREE.par('za', 10.6)), EB = v(THREE.par('xb', -3.1), THREE.par('yb', 0), THREE.par('zb', 11.6)), PZ = THREE.par('pz', 5.2), PY = THREE.par('py', 0), BZ = PZ + 1.75, VOO = REAL ? max(.24, hypot(EA.x, EA.z) / 45) : .24, AT = VOO - .24;\nconst H = [.6, 1.0, 1.5], NR = [7, 8, 11], PULA = 3.1, CAI = 3.9, LANCA = 5.6, PEGA = LANCA + VOO, SOLTA = PEGA + .46, VOLTA = PEGA + 1.21, FIM = 8.6 + AT;"],
    ['const PO = C.chaves(PosesCla.l), pos =', 'const PO0 = C.chaves(PosesCla.l), PO = t => PO0(t <= LANCA ? t : t < VOLTA ? LANCA + (t - LANCA) * 1.45 / (VOLTA - LANCA) : t - AT), pos ='],
    ['4.5 * 4 * w * (1 - w), PZ * u); };', '4.5 * 4 * w * (1 - w), PZ * u).add(v(0, PARTE === 2 ? PY * u : 0, 0)); };'],
    ['[SOLTA, 2.8, 4.2]], GB = ', '[SOLTA, 2.8, 4.2]].filter(g => vivo(g, g[0])), GB = '],
    ['[CAI + .12, 2, 4.6]];', '[CAI + .12, 2, 4.6]].filter(g => vivo(g, g[0]));'],
    ['return v(p0.x, y, z); };', 'return v(p0.x, p0.y + y, z); };'],
    ['depois(M) { const c = v(0, 0, BZ)', 'depois(M) { if (PARTE === 1 || PARTE === 3) return []; const c = v(0, 0, BZ)'],
    ['M.cratera([0, 0, BZ + .9]', 'M.cratera([0, PARTE === 2 ? PY : 0, BZ + .9]'],
    ['M.talho([-9, 9, 5, 18]', 'M.talho([-9, 9, floor(PZ), floor(PZ) + 13]'],
    ['chao = (x, z) => v(x, .04, z);', 'chao = (x, z) => v(x, (PARTE === 2 ? PY : REAL ? M.chao(floor(x), floor(z)) : 0) + .04, z), YC = PARTE === 2 ? PY : 0;'],
    ['const preso = (b, t, n, d) => { for', 'const preso = (b, t, n, d) => { if (b === P.inim ? !TA : !TB) return; for'],
    ['b = i % 3 === 0 || j === 0 ? P.inim : i % 3 === 1 ? gB : null, q', 'b0 = i % 3 === 0 || j === 0 ? P.inim : i % 3 === 1 ? gB : null, b = b0 && (b0 === P.inim ? TA : TB) ? b0 : null, q'],
    ['const c0 = v(0, .05, BZ);', 'const c0 = v(0, YC + .05, BZ);'],
    ['b.y = max(.04, b.y);', 'b.y = max(EA.y + .04, b.y);'],
    ['for (let i = 0; i < 9; i++) L.push({ a: ex, b: () => { const p = gB', 'if (TB) for (let i = 0; i < 9; i++) L.push({ a: ex, b: () => { const p = gB'],
    ['r: .9 + .25 * j, t: h + .05', 'r: TA ? .9 + .25 * j : .001, t: h + .05'],
    ['c0.clone().setY(.4)', 'c0.clone().setY(YC + .4)'],
    ['v(sin(a) * .6, .05, BZ + cos(a) * .6)', 'v(sin(a) * .6, YC + .05, BZ + cos(a) * .6)'],
    ['p: v(rr(-.5, .5), .1, BZ', 'p: v(rr(-.5, .5), YC + .1, BZ'],
    SEM_BLOCO,
    ['al = P.altAgora(o.x, o.z); P.pose(b', 'al = REAL ? 0 : P.altAgora(o.x, o.z); P.pose(b'],
    ['(1 - su((t - 7.3) / .9));', '(1 - su((t - 7.3 - AT) / .9)) * lev(t);'],
    ['(t > PEGA ? .3 * su((t - PEGA) / .4) : 0);', '(t > PEGA ? .3 * su((t - PEGA) / .4) : 0); U.uLuz.value *= lev(t);'],
  ]),

  // Shift+X do Vanguarda: n = quantos tem em volta (até 3), x y z de cada um
  ...de(G, [
    ['const INI = .25, BATE = 1.2,', 'const ' + REAL + 'INI = .25, BATE = 1.2,'],
    ['E0 = [v(.6, 0, 6.4), v(4.6, 0, 3.4), v(-5.2, 0, 2.2)]', "E0 = [v(.6, 0, 6.4), v(4.6, 0, 3.4), v(-5.2, 0, 2.2)].map((a, i) => v(THREE.par('x' + i, a.x), THREE.par('y' + i, 0), THREE.par('z' + i, a.z))).slice(0, THREE.par('n', 3))"],
    ['v(sin(q.a) * d, max(0, 7.2 * u - 9 * u * u), cos(q.a) * d)', 'v(sin(q.a) * d, q.p.y + max(0, 7.2 * u - 9 * u * u), cos(q.a) * d)'],
    ['[[() => P.inim, 0], [() => g2, 1], [() => g3, 2]].forEach', '[[() => P.inim, 0], [() => g2, 1], [() => g3, 2]].slice(0, quem.length).forEach'],
    ['[P.inim, g2, g3].forEach', '[P.inim, g2, g3].slice(0, quem.length).forEach'],
    ['al = P.altAgora(o.x, o.z); P.pose(b', 'al = REAL ? 0 : P.altAgora(o.x, o.z); P.pose(b'],
    ['(1 - su((t - 2.9) / 1));', '(1 - su((t - 2.9) / 1)) * lev(t);'],
    ['(q > 0 ? .2 * vib : 0); U.uLuz2', '(q > 0 ? .2 * vib : 0); U.uLuz.value *= lev(t); U.uLuz2'],
  ]),

  // Shift+Z do Vanguarda: de um a quatro alvos, igual ao Z dele. vazio = não tem ninguém: os dois vão reto e voltam.
  // A ida tem a velocidade da prévia; a volta é que estica ou encurta pra chegar na hora da pose
  ...de(D, [
    ['const INI = .25, T0 = .75, T1 = 1.2, CHEGA = 38.4 / 20, CHEGM = 47.6 / 20, FIM = 4.1,', 'const ' + REAL + "VAZIO = THREE.par('vazio', 0) > .5, NA = THREE.par('n', 4);\nconst INI = .25, T0 = .75, T1 = 1.2, CH0 = 38.4 / 20, CM0 = 47.6 / 20,"],
    ['const ALV = [v(.4, 0, 10), v(-5, 0, 14), v(1, 0, 18.5), v(6, 0, 14)], PO = C.chaves(PosesCla.d), VELS = [36, 40, 47, 56, 50];', "const ALV = [v(.4, 0, 10), v(-5, 0, 14), v(1, 0, 18.5), v(6, 0, 14)].map((a, i) => v(THREE.par('x' + i, a.x), THREE.par('y' + i, 0), THREE.par('z' + i, a.z))).slice(0, NA), PO0 = C.chaves(PosesCla.d), VELS = [36, 40, 47, 56, 50]; VELS[NA] = 50;"],
    ['.setY([1.28, 1.42, 1.2, 1.36][i]); });', '.setY([1.28, 1.42, 1.2, 1.36][i] + a.y); });'],
    ['N = 90; for (let s = 0; s < 5; s++) {', 'N = 90; for (let s = 0; s <= NA; s++) {'],
    ['(s === 4 ? 1 + .35', '(s === NA ? 1 + .35'],
    ['f = bruto / (fim - t0 - 4 * PARA), V = VELS.map(x => x * f), TB = []; let t = t0; for (let s = 0; s < 5; s++) {', 'chega = REAL ? max(fim, t0 + NA * PARA + bruto / 1.06) : fim, f = REAL ? 1.06 : bruto / (fim - t0 - NA * PARA), V = VELS.map(x => x * f), TB = []; if (REAL) V[NA] = (QM[NA] - QM[NA - 1]) / (chega - t0 - NA * PARA - QM.slice(0, NA).reduce((a, m, s) => a + (m - (s ? QM[s - 1] : 0)) / V[s], 0)); let t = t0; for (let s = 0; s <= NA; s++) {'],
    ['if (s < 4) t += PARA; }', 'if (s < NA) t += PARA; }'],
    ['LT = QM[4]', 'LT = QM[NA]'],
    ['for (let s = 0; s < 5; s++) { if (t <= TB[s])', 'for (let s = 0; s <= NA; s++) { if (t <= TB[s])'],
    ['if (s < 4 && t < TB[s] + PARA)', 'if (s < NA && t < TB[s] + PARA)'],
    ['for (let s = 0; s < 5; s++) if (m <= QM[s]', 'for (let s = 0; s <= NA; s++) if (m <= QM[s]'],
    ['/ V[s]; return TB[4]; }; return { NO,', '/ V[s]; return TB[NA]; }; return { chega, NO,'],
    ['[-1.6, 1.5]];\nlet ES = voo(v(.25, 1.35, 1.15), v(.45, 1.35, .95), BJ, T0, CHEGA, 0), MA = voo(v(-.4, 1.6, 1.1), v(-.5, 1.6, .9), BJM, T1, CHEGM, .05);',
      '[-1.6, 1.5]]; BJ[NA] = BJ[4]; BJM[NA] = BJM[4];\nlet ES = voo(v(.25, 1.35, 1.15), v(.45, 1.35, .95), BJ, T0, CH0, 0), MA = voo(v(-.4, 1.6, 1.1), v(-.5, 1.6, .9), BJM, T1, CM0, .05);\nconst CHEGA = REAL ? max(CH0, ES.chega + .03) : CH0, CHEGM = REAL ? max(CM0, MA.chega + .03, CHEGA + .46) : CM0, FIM = REAL ? CHEGM + 1.72 : 4.1;\n// a pose espera cada um voltar\nconst PO = t => PO0(!REAL || t <= 1.55 ? t : t < CHEGA - .12 ? 1.55 + (t - 1.55) * .25 / (CHEGA - 1.67) : t < CHEGA + .275 ? t - CHEGA + CH0 : t < CHEGM ? 2.195 + (t - CHEGA - .275) * .185 / (CHEGM - CHEGA - .275) : t - CHEGM + CM0);'],
    ['su((m - ES.QM[2] - 1.5) / 7)', 'su((m - ES.QM[NA > 2 ? 2 : NA - 1] - 1.5) / 7)'],
    ['aquece: [T0 + .1, TB[1] + .02, TC[0] + .03, TC[3] + .05]', 'aquece: [T0 + .1, TB[0] + .02, TC[0] + .03, TC[NA - 1] + .05]'],
    ['marcas: [[INI', 'chega: [CHEGA, CHEGM], marcas: [...ALV.map((a, i) => [TB[i], (i + 1) + \'º\']), ...ALV.map((a, i) => [TC[i], (i + 1) + \'º raio\']), [INI'],
    ['...TB.slice(0, 4).map(', '...TB.slice(0, NA).map('],
    ['...TC.slice(0, 4).map(', '...TC.slice(0, NA).map('],
    ['gs = [0, 1, 2].map(', 'gs = [0, 1, 2].slice(0, NA - 1).map('],
    ['co = new C.Cordas(P, [0, 1, 2].map(', 'co = NA < 2 ? { em() {} } : new C.Cordas(P, [0, 1, 2].slice(0, NA - 1).map('],
    ['(BT[i + 1] || ES.NO[5])', '(BT[i + 1] || ES.NO[NA + 1])'],
    ['v(ALV[i].x + cos(a) * .3, .05,', 'v(ALV[i].x + cos(a) * .3, ALV[i].y + .05,'],
    ['b.y = max(.04, b.y);', 'b.y = max(ALV[i].y + .04, b.y);'],
    ['for (let k = 0; k < 11; k++) { const A', 'if (!VAZIO) for (let k = 0; k < 11; k++) { const A'],
    ['v(ALV[i].x + cos(a) * .4, .08,', 'v(ALV[i].x + cos(a) * .4, ALV[i].y + .08,'],
    ['b: v(p.x + rr(-.9, .9), .03, p.z', 'b: v(p.x + rr(-.9, .9), REAL ? M.chao(floor(p.x), floor(p.z)) + .03 : .03, p.z'],
    ['jato(ES.NO[5], 40', 'jato(ES.NO[NA + 1], 40'], ['jato(MA.NO[5], 60', 'jato(MA.NO[NA + 1], 60'],
    ['{ p: ES.NO[5], r: .9', '{ p: ES.NO[NA + 1], r: .9'], ['{ p: MA.NO[5], r: 1,', '{ p: MA.NO[NA + 1], r: 1,'],
    ['for (let i = 0; i < 4; i++) s += d(TB[i]', 'for (let i = 0; i < NA; i++) s += d(TB[i]'],
    ['P.poe(b, a.x + re.x * d + .025 * tr, y, a.z', 'P.poe(b, a.x + re.x * d + .025 * tr, a.y + y, a.z'],
    ['let ue = -1, um = -1; for (let i = 0; i < 4; i++)', 'let ue = -1, um = -1; for (let i = 0; i < NA; i++)'],
    ['U.uLuz2.value = .4 * he; U.uDark.value = .48 * su((t - INI) / .5) * (1 - su((t - CHEGM - .5) / .8));', 'U.uLuz.value *= lev(t); U.uLuz2.value = .4 * he * lev(t); U.uDark.value = .48 * su((t - INI) / .5) * (1 - su((t - CHEGM - .5) / .8)) * lev(t);'],
    ['for (let i = 0; i < 4; i++) { P.clarao(', 'for (let i = 0; i < NA; i++) { P.clarao('],
  ]),
];
