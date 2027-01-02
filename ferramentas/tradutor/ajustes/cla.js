// O que o jogo manda pros golpes do Clarão. alvo = distância de quem ele mira, em blocos.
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
];
