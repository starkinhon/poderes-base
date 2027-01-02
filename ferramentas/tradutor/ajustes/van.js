// O que o jogo manda pros golpes do Vanguarda.
const Z = 'golpes/z.js', X = 'golpes/x.js', C = 'golpes/c.js', V = 'golpes/v.js', B = 'golpes/b.js';
module.exports = [
  // Z: de um a quatro alvos (n), cada um no lugar dele (x0 y0 z0, x1...)
  [Z, 'ALV = [v(.4, 0, 10), v(-5, 0, 14), v(1, 0, 18.5), v(6, 0, 14)]', "NA = THREE.par('n', 4), ALV = [v(.4, 0, 10), v(-5, 0, 14), v(1, 0, 18.5), v(6, 0, 14)].map((a, i) => v(THREE.par('x' + i, a.x), THREE.par('y' + i, 0), THREE.par('z' + i, a.z))).slice(0, NA)"],
  [Z, '.setY([1.28, 1.42, 1.2, 1.36][i]); });', '.setY([1.28, 1.42, 1.2, 1.36][i] + a.y); });'],
  [Z, '[-.9, .25], [2.7, .75]];', '[-.9, .25], [2.7, .75]]; BOJO[NA] = BOJO[4]; VELS[NA] = NA > 2 ? 50 : 42;'],
  [Z, 'for (let s = 0; s < 5; s++) { const a = NO[s]', 'for (let s = 0; s <= NA; s++) { const a = NO[s]'],
  [Z, '(s === 4 ? 1 + .35', '(s === NA ? 1 + .35'],
  [Z, 'LT = QM[4]', 'LT = QM[NA]'],
  [Z, 'for (let s = 0; s < 5; s++) { t += (QM[s]', 'for (let s = 0; s <= NA; s++) { t += (QM[s]'],
  [Z, 'if (s < 4) t += PARA; } } const CHEGA = TB[4];', 'if (s < NA) t += PARA; } } const CHEGA = TB[NA];'],
  [Z, 'for (let s = 0; s < 5; s++) { if (t <= TB[s])', 'for (let s = 0; s <= NA; s++) { if (t <= TB[s])'],
  [Z, 'if (s < 4 && t < TB[s] + PARA)', 'if (s < NA && t < TB[s] + PARA)'],
  [Z, 'm - QM[2] - 1.5', 'm - QM[NA > 2 ? 2 : NA - 1] - 1.5'],
  [Z, "[TB[0], '1º'], [TB[1], '2º'], [TB[2], '3º'], [TB[3], '4º'], [CHEGA", "...ALV.map((a, i) => [TB[i], (i + 1) + 'º']), [CHEGA"],
  [Z, 'aquece: [.6, T0 + .1, TB[1] + .02, TB[3] + .1]', 'aquece: [.6, T0 + .1, TB[0] + .02, TB[NA - 1] + .1]'],
  [Z, "...[0, 1, 2, 3].map(i => ['z_bate_'", "...[0, 1, 2, 3].slice(0, NA).map(i => ['z_bate_'"],
  [Z, 'gs = [0, 1, 2].map(', 'gs = [0, 1, 2].slice(0, NA - 1).map('],
  [Z, 'new C.Cordas(P, [0, 1, 2].map(i => ({ a: BT[i], b: BT[i + 1]', 'NA < 2 ? { em() {} } : new C.Cordas(P, [0, 1, 2].slice(0, NA - 1).map(i => ({ a: BT[i], b: BT[i + 1]'],
  [Z, '(BT[i + 1] || NO[5])', '(BT[i + 1] || NO[NA + 1])'],
  [Z, 'p: NO[5].clone(), v: C.cone', 'p: NO[NA + 1].clone(), v: C.cone'],
  [Z, 'Q.push({ p: NO[5], r: 1.5', 'Q.push({ p: NO[NA + 1], r: 1.5'],
  [Z, 'TB.slice(0, 4).reduce', 'TB.slice(0, NA).reduce'],
  [Z, 'for (let i = 0; i < 4; i++) if (t >= TB[i]) ul = i;', 'for (let i = 0; i < NA; i++) if (t >= TB[i]) ul = i;'],
  [Z, 'for (let i = 0; i < 4; i++) { const k = t - TB[i];', 'for (let i = 0; i < NA; i++) { const k = t - TB[i];'],
  // X: as pancadas que ele segurou de verdade (h0..h5) e a hora em que ele solta (ts); os tiros de treino somem
  [X, 'H = [.78, 1.08, 1.32, 1.66, 1.9, 2.18]', "H = [.78, 1.08, 1.32, 1.66, 1.9, 2.18].map((h, i) => THREE.par('h' + i, h))"],
  [X, 'let CH = 1, TS = TG + DUR, ap = null;', "const FIMG = THREE.par('ts', TG + DUR), TREINO = THREE.par('treino', 1); let CH = 1, TS = FIMG, ap = null;"],
  [X, 'ap = null; TS = TG + DUR; this.ajusta(); window.remarca', 'ap = null; TS = FIMG; this.ajusta(); window.remarca'],
  [X, 'CH = k; ap = null; TS = TG + DUR;', 'CH = k; ap = null; TS = FIMG;'],
  [X, 'if (k < 0 || k > 1 || h > TS) return;', 'if (k < 0 || k > 1 || h > TS || !TREINO) return;'],
  [X, "['x_tiro', h - VOO, 1.3]", "['x_tiro', h - VOO, 1.3 * TREINO]"],
  // C: quem está no caminho (x0 z0 y vai em c0..c2); sem ninguém, a pancada não aparece nem toca
  [C, 'AL = [v(.45, 0, 4), v(-.5, 0, 6.6), v(.1, 0, 9.2)]', "AL = [v(.45, 0, 4), v(-.5, 0, 6.6), v(.1, 0, 9.2)].map((a, i) => v(THREE.par('x' + i, a.x), 0, THREE.par('z' + i, a.z))), TEM = AL.map(a => a.z < 100 ? 1 : 0)"],
  [C, 'BT[i] - .005, [.66, .7, .88][i]]', 'BT[i] - .005, [.66, .7, .88][i] * TEM[i]]'],
  [C, 'C.baque(t, BT[0], .08, 9) + C.baque(t, BT[1], .08, 9) + C.baque(t, BT[2], .15, 7)', 'C.baque(t, BT[0], .08 * TEM[0], 9) + C.baque(t, BT[1], .08 * TEM[1], 9) + C.baque(t, BT[2], .15 * TEM[2], 7)'],
  // C sem o escudo (emprestado): a mesma corrida de ombro, sem ele no braço e sem o som do aço
  [C, 'livre: .85 - .85 * er });', "livre: .85 - .85 * er }); if (THREE.par('sem', 0) > .5) es.g.visible = false;"],
  [C, "['c_ergue', INI, 1, T0, .3]", "['c_ergue', INI, 1 - THREE.par('sem', 0), T0, .3]"],
  // V: de onde ele começa a correr (corre = 1 é a corrida inteira) e o muro e a torre, que só existem na prévia
  ['luta_corre.js', 'VEL = .6 * BL', "VEL = .6 * BL * THREE.par('corre', 1)"],
  [V, "['v_muro', (FI + 9.7) * k, .7]", "['v_muro', (FI + 9.7) * k, .7 * THREE.par('muro', 1)]"],
  [V, 'for (let i = 0; i < 80; i++) { const a = r() * TAU, R = 4.4', "for (let i = 0; i < 80 * THREE.par('muro', 1); i++) { const a = r() * TAU, R = 4.4"],
  [V, 'for (let i = 0; i < 84; i++) { const a = r() * TAU, y = rr(5, 24);', "for (let i = 0; i < 84 * THREE.par('muro', 1); i++) { const a = r() * TAU, y = rr(5, 24);"],
  [V, 'C.baque(t, tMuro, .12, 6)', "C.baque(t, tMuro, .12 * THREE.par('muro', 1), 6)"],
  [V, '  estado(t, e) { const T = t / k;', '  lugares(t) { const s = cenaDe().em(t / k), y = b => max(0, b.H.y - 12.5) * S; return [s.A.H.x * S, y(s.A), s.A.H.z * S, s.B.H.x * S, y(s.B), s.B.H.z * S]; },\n  estado(t, e) { const T = t / k;'],
  [B, '  estado(t, e) { const q = t / k - SO;', '  lugares(t) { const s = L.em(t / k), y = b => max(0, b.H.y - 12.5) * S; return [s.A.H.x * S, y(s.A), s.A.H.z * S, s.B.H.x * S, y(s.B), s.B.H.z * S]; },\n  estado(t, e) { const q = t / k - SO;'],
  // o escudo na mão da cena só aparece enquanto o corpo é dela; depois quem aparece é o item. armaFora: voando, e aí o item é que some (Teatro.armaFora)
  ['golpes/pecas.js', 'this.g.visible = true; this.g.quaternion', 'this.P.st.armaFora = 1; this.g.visible = true; this.g.quaternion'],
  ['golpes/pecas.js', 'br.applyQuaternion(Q), { corpo: b, ...o }); }', "br.applyQuaternion(Q), { corpo: b, ...o }); this.P.st.armaFora = 0; const so = THREE.par('solta', 1e9), t = this.P.st.t, hit = this.P.st.hit; if (so < 1e8 && (t >= so || hit != null && t >= hit + .05)) this.g.visible = false; }"],
  // uma lista sem nada (ninguém na roda, chão sem bloco pra arrancar) não desenha nada, em vez de derrubar o golpe inteiro
  ['golpes/pecas.js', 'class Lista { constructor(P, L, geo, at, capas, vS, fS) { ', 'class Lista { constructor(P, L, geo, at, capas, vS, fS) { if (!L.length) { this.ini = 1e9; this.fim = -1e9; this.q = { uK: { value: -9 } }; this.m = []; return; } '],
];
