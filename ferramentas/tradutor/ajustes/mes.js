// O que o jogo manda pros golpes do Mestre Estirado. alvo = distância de quem ele mira, em blocos.
const Z = 'golpes/z.js', X = 'golpes/x.js', C = 'golpes/c.js', V = 'golpes/v.js', B = 'golpes/b.js';
module.exports = [
  // no ar, longe do chão, a cratera não tira bloco nenhum: nada pra sugar
  [V, 'LD = Array.from({ length: 260 }', 'LD = Array.from({ length: ti.length && 260 }'],
  [Z, 'ZA = 17.2', "ZA = THREE.par('alvo', 17.2)"],
  [X, 'ZA = 14.6', "ZA = THREE.par('alvo', 14.6)"],
  // C: as pancadas de verdade (x0 y0 t0, e pra onde cada uma volta em a0 b0 c0); a quinta é a pesada. Os tiros de treino somem
  [C, 'ZA = 13.5', "ZA = THREE.par('alvo', 13.5), TREINO = THREE.par('treino', 1)"],
  [C, '.map((o, i) => ({ ...o, mao:', ".map((o, i) => TREINO ? o : { ...o, x: THREE.par('x' + i, o.x), y: THREE.par('y' + i, o.y), t: THREE.par('t' + i, 1e6), vai: v(THREE.par('a' + i, 0), THREE.par('b' + i, .9), THREE.par('c' + i, 9)) }).map((o, i) => ({ ...o, mao:"],
  [C, 'estado(t, e) { const q = t - FORA; if (q < 0) {', 'estado(t, e) { const q = t - FORA; if (q < 0 && !TREINO) { e.fase = 0; e.frente = 0; } else if (q < 0) {'],
  [C, "['c_cai', FORA + 1.297, .9]", "['c_cai', FORA + 1.297, .9 * TREINO]"],
  // V: onde a fenda abre
  [V, 'ZC = 14,', "ZC = THREE.par('alvo', 14),"],
  // B: de nenhum a quatro na roda (n), cada um de onde estava (x0 z0...)
  [B, '.map(([x, z, r, h], i) => { const tc', ".slice(0, THREE.par('n', 4)).map(([x, z, r, h], i) => { x = THREE.par('x' + i, x); z = THREE.par('z' + i, z); const tc"],
  [B, "path: () => v(GENTE[0].x, 0, GENTE[0].z)", "path: () => GENTE.length ? v(GENTE[0].x, 0, GENTE[0].z) : v(0, 0, 10)"],
  // uma lista sem nada (ninguém na roda, chão sem bloco pra arrancar) não desenha nada, em vez de derrubar o golpe inteiro
  ['golpes/pecas.js', 'class Lista { constructor(P, L, geo, at, capas, vS, fS) { ', 'class Lista { constructor(P, L, geo, at, capas, vS, fS) { if (!L.length) { this.ini = 1e9; this.fim = -1e9; this.q = { uK: { value: -9 } }; this.m = []; return; } '],
];
