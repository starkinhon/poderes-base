// O que o jogo manda pros golpes do Trapaceiro.
const Z = 'golpes/z.js', X = 'golpes/x.js', C = 'golpes/c.js', V = 'golpes/v.js';
module.exports = [
  // Z: no jogo o clone é um player de verdade andando solto; daqui saem a racha, a explosão e a volta (dx dz = onde está o de verdade)
  [Z, 'DEST = v(-2.6, 0, 14.2)', "DEST = v(THREE.par('dx', -2.6), THREE.par('dy', 0), THREE.par('dz', 14.2)), PALCO = THREE.par('palco', 1)"],
  [Z, 'if (some && fant.s) fant.em', 'if (PALCO && some && fant.s) fant.em'],
  [Z, "am = f > 0 && f < 1 && !ini0 ? (1 - f) ** 1.5 : 0;", "am = PALCO && f > 0 && f < 1 && !ini0 ? (1 - f) ** 1.5 : 0;"],
  [Z, 'placa.em(u, e.cp, VIDA, (t < TX', 'placa.em(u, e.cp, VIDA, !!PALCO && (t < TX'],
  // X: o do meio do leque e o ponto só ficam na distância do alvo
  [X, 'PA = v(0, 0, 12), AL = [v(-7.4, 0, 9.2), v(-3.9, 0, 11.6), v(0, 0, 12), v(3.9, 0, 11.6), v(7.4, 0, 9.2)], COSTA = v(0, 1.28, 13.18), PF = v(0, 0, 13.5)',
    "ALV = THREE.par('alvo', 12), LEQ = THREE.par('leque', 1), PA = v(0, 0, ALV), AL = [v(-7.4 * LEQ, 0, 9.2 * LEQ), v(-3.9 * LEQ, 0, 11.6 * LEQ), v(0, 0, ALV), v(3.9 * LEQ, 0, 11.6 * LEQ), v(7.4 * LEQ, 0, 9.2 * LEQ)], COSTA = v(0, 1.28, ALV + 1.18), PF = v(0, 0, ALV + 1.5)"],
  // C: o caminho de verdade dos últimos 3 segundos (x0 y0 z0 ... x14), e sem o inimigo da cena
  [C, 'SOCA = 4.0', "SOCA = THREE.par('soca', 4.0), REAL = THREE.par('real', 0)"],
  [C, 'PU = [[H1, v(-.1, 0, -.9), 0], [H2, v(.8, 0, -.5), 0], [H3, v(4.0, 0, -1.7), 3.0]];', "PU = REAL ? [] : [[H1, v(-.1, 0, -.9), 0], [H2, v(.8, 0, -.5), 0], [H3, v(4.0, 0, -1.7), 3.0]], VIVI = REAL ? Array.from({ length: 15 }, (_, i) => v(THREE.par('x' + i, 0), THREE.par('y' + i, 0), THREE.par('z' + i, 0))) : [];"],
  [C, 'const pos = t => { const q = min(1', 'const pos = t => { if (REAL) { const k = min(1, max(0, (t - INI) / (TA - INI))) * 14, i = min(13, k | 0); return VIVI[i].clone().lerp(VIVI[i + 1], k - i); } const q = min(1'],
  [C, 'P.poe(D, p.x, max(p.y, 0), p.z, y); }', 'P.poe(D, p.x, REAL ? p.y : max(p.y, 0), p.z, y); }'],
  // V: os inimigos (n) e os aliados (na) de verdade; a placa com nome e vida é a do jogo
  [V, 'v(1.6, 0, -8.8)];', "v(1.6, 0, -8.8)].slice(0, THREE.par('n', 6)).map((a, i) => v(THREE.par('x' + i, a.x), 0, THREE.par('z' + i, a.z))), PLACA = THREE.par('placa', 1);"],
  [V, ".map(([s, n, x, z, vida], i) => ({ s, n, p: v(x, 0, z), vida,", ".slice(0, THREE.par('na', 4)).map(([s, n, x, z, vida], i) => { x = THREE.par('a' + i, x); z = THREE.par('c' + i, z); return [s, n, x, z, vida]; }).map(([s, n, x, z, vida], i) => ({ s, n, p: v(x, 0, z), vida,"],
  [V, 'pl[i].em(a.p.clone().setY(.25), e.cp, cura(a, t));', 'if (PLACA) pl[i].em(a.p.clone().setY(.25), e.cp, cura(a, t)); else pl[i].m.visible = false;'],
  // uma lista sem nada (ninguém na roda, chão sem bloco pra arrancar) não desenha nada, em vez de derrubar o golpe inteiro
  ['golpes/pecas.js', 'class Lista { constructor(P, L, geo, at, capas, vS, fS) { ', 'class Lista { constructor(P, L, geo, at, capas, vS, fS) { if (!L.length) { this.ini = 1e9; this.fim = -1e9; this.q = { uK: { value: -9 } }; this.m = []; return; } '],
];
