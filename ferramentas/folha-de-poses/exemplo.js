// Exemplo: dois cortes de espada (t em ticks do jogo, 20 = 1 s). "nome" = entra na folha de poses.
// hip: quadril. fr, fl: pés direito e esquerdo no chão. cy: giro do peito. lean: inclina pra frente. ra, la: braços.
// bl, ed: pra onde a espada aponta e o lado do fio. ease: in = acelera, out = freia, inout, linear. O que falta repete.
(function (root) {
const POSES = [
  { t: 0, nome: 'Guarda', hip: [0, 12, 0], fr: [-2.6, 0, -1], fl: [2.6, 0, 1.4], cy: -8, ra: [6, -74], re: .3, bl: [4, -52], la: [38, 6], le: .9, hp: 4 },
  { t: 6, cy: -10, la: [40, 8], hp: 5, ease: 'inout' },
  { t: 13, nome: 'Arma o 1º corte', hip: [0, 11, -3], cy: -52, lean: -5, tilt: 0, fr: [-4.5, 0, -8], fl: [3, 0, 1.4], ra: [62, 48], re: .6, bl: [140, 62], ed: [.6, .3, .6], la: [-50, 2], le: 0, hp: 2, ease: 'out' },
  { t: 17, cy: -58, hip: [0, 10.7, -3.8], ra: [66, 52], bl: [146, 58], ease: 'linear' },
  { t: 20, nome: 'Corte 1', hip: [0, 10.6, 5], cy: 22, lean: 14, fr: [-3.8, 0, 11], ra: [2, 6], re: 0, bl: [-4, -2], ed: [.7, -.7, 0], la: [-80, -48], ease: 'in' },
  { t: 22, cy: 54, lean: 19, hip: [0, 10, 6.5], ra: [-46, -40], bl: [-84, -30], ed: [.8, -.5, -.6], la: [-95, -60], ease: 'out' },
  { t: 25, cy: 57, ra: [-48, -42], bl: [-88, -32], ease: 'linear' },
  { t: 26.8, cy: 60, bl: [-104, -20], ed: [0, -1, .2], ease: 'inout' },
  { t: 28.5, nome: 'Arma o revés', hip: [.6, 10, 6], cy: 66, lean: 8, ra: [-58, -8], re: .4, bl: [-140, 6], ed: [.77, 0, .64], la: [36, -22], le: .6, ease: 'inout' },
  { t: 30.5, cy: 70, bl: [-146, 8], hip: [.8, 9.8, 5.6], ease: 'linear' },
  { t: 33, nome: 'Corte 2', hip: [0, 10.8, 14], cy: 0, lean: 7, fl: [3.6, 0, 20], ra: [4, 4], re: 0, bl: [2, 3], ed: [-1, 0, 0], la: [-62, -30], le: 0, ease: 'in' },
  { t: 35, cy: -50, lean: 4, hip: [0, 10.8, 15], ra: [64, 8], bl: [104, 6], ed: [-.6, 0, -1], la: [-70, -34], ease: 'out' },
  { t: 37, cy: -56, ra: [68, 8], bl: [110, 6], ease: 'linear' },
  { t: 48, nome: 'Volta à guarda', hip: [0, 12, 15], cy: -8, lean: 0, fr: [-2.6, 0, 11], fl: [2.6, 0, 20], ra: [6, -74], re: .3, bl: [4, -52], ed: [0, -1, 0], la: [38, 6], le: .9, hp: 4, ease: 'inout' },
  { t: 54, ease: 'linear' },
];
// Quem apanha
const f = (z, a) => ({ hip: [0, 12, z], fr: [2.4, 0, z], fl: [-2.4, 0, z], ...a });
const ALVO = [
  { t: 0, face: 180, yaw: 180, ...f(27), ra: [-10, -50], la: [10, -50], re: .3, le: .3 }, { t: 20, ease: 'linear' },
  { t: 21.5, ...f(30), cy: -26, lean: -12, ra: [30, -30], la: [-30, -20], hp: -16, ease: 'out' }, { t: 29, cy: -4, lean: 6, hip: [0, 11.4, 30], ra: [-4, -50], la: [10, -50], hp: 6, ease: 'inout' }, { t: 33, ease: 'linear' },
  { t: 34.5, ...f(33.5), cy: 34, lean: -10, ra: [40, -20], la: [-40, -30], hp: -18, ease: 'out' }, { t: 46, cy: 6, lean: 4, ra: [0, -60], la: [6, -60], hp: 0, ease: 'inout' }, { t: 54, ease: 'linear' },
];
const HITS = [{ t: 20, hs: 2, k: .6 }, { t: 33, hs: 2, k: .7 }]; // hs: ticks parado no impacto; k: força do tremor
const api = { POSES, ALVO, HITS, FIM: 54 }; if (typeof module !== 'undefined') module.exports = api; else root.Combo = api;
})(typeof window !== 'undefined' ? window : globalThis);
