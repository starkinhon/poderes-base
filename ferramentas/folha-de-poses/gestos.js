// Os gestos dos seis do Souls: End. Depois de mudar: NODE_PATH=<pasta com three> node ferramentas/folha-de-poses/gestos_json.js
// t em ticks do jogo (20 = 1 s). "nome" = pose que aparece na tira.
// hip: quadril. fr, fl: pés. cy: giro do peito. lean: inclina. ra, la: braços [lado, altura]. hp, hy, hr: cabeça (baixa, vira, deita).
// sr, sl: o quanto o braço estica (só o Mestre). O que falta repete a linha de cima.
(function (root) {
const G = 180 / Math.PI;
// mão num ponto preso ao peito: x pra esquerda dele, y a partir da cintura (ombro = 10), z pra frente
const m = (s, x, y, z) => { const a = x - s * 5, b = y - 10, c = z, l = Math.hypot(a, b, c); return [Math.atan2(-a, c) * G, Math.asin(b / l) * G]; };
const D = (x, y, z) => m(-1, x, y, z), E = (x, y, z) => m(1, x, y, z);
const PE = { hip: [0, 12, 0], yaw: 0, cy: 0, lean: 0, tilt: 0, ra: [10, -84], re: 0, la: [-10, -84], le: 0, hp: 0, hy: 0, hr: 0, sr: 1, sl: 1, fr: [-2.2, 0, 0], fl: [2.2, 0, 0] };
const GESTOS = [
  { id: 'encara', de: 'fim', nome: 'Encara', quando: 'Antes da luta começar, com todo mundo olhando pra ele.', FIM: 42, POSES: [
    { t: 0, ...PE, nome: 'Parado' },
    { t: 5, fr: [-2.4, 1.6, 4], hip: [0, 11.9, 2], lean: 2, cy: 5, hp: 4, ease: 'inout' },
    { t: 9, nome: 'Um passo só', fr: [-2.6, 0, 6], hip: [0, 11.8, 4], lean: 1, cy: 8, ra: [14, -80], la: [-14, -80], ease: 'out' },
    { t: 15, nome: 'Queixo em cima', hp: -15, lean: -4, hip: [0, 11.8, 3.4], ease: 'inout' },
    { t: 21, nome: 'Podem vir', ra: [44, -24], re: .1, hp: -17, hr: 5, cy: 2, ease: 'out' },
    { t: 31, ra: [46, -21], hp: -18, ease: 'linear' },
    { t: 35, ra: [14, -80], re: 0, hp: -8, hr: 0, ease: 'in' },
    { t: 42, ...PE, nome: 'Espera', hip: [0, 12, 6], fr: [-2.2, 0, 6], fl: [2.2, 0, 6], ease: 'inout' } ] },
  { id: 'costas', de: 'fim', nome: 'Dá as costas', quando: 'Quando alguém cai. Ele já considera resolvido.', FIM: 44, POSES: [
    { t: 0, ...PE, nome: 'Olha quem caiu', hp: 16 },
    { t: 6, hp: 20, hr: -4, ease: 'out' },
    { t: 9, yaw: 50, cy: 20, fr: [-.5, 1.5, 3.4], hp: 8, ease: 'in' },
    { t: 13, nome: 'Vira', yaw: 135, cy: 20, fr: [2.4, 0, 1.6], fl: [-1, .8, -1.5], hp: 0, ra: [20, -76], la: [-22, -74], ease: 'inout' },
    { t: 17, nome: 'De costas', yaw: 190, cy: 5, fl: [-2.2, 0, -.6], hy: 0, ra: [10, -84], la: [-10, -84], hp: -6, ease: 'out' },
    { t: 24, nome: 'Olha por cima do ombro', hy: 52, hp: 2, hr: -4, cy: 30, ease: 'inout' },
    { t: 32, hy: 54, hp: 1, ease: 'linear' },
    { t: 37, yaw: 80, cy: -10, hy: 0, hr: 0, hp: 0, fr: [.4, 1.2, 3], ease: 'in' },
    { t: 41, yaw: 10, cy: 0, fr: [-2.2, 0, 0], fl: [1, .8, -1], ease: 'inout' },
    { t: 44, ...PE, nome: 'Próximo', ease: 'out' } ] },

  { id: 'aponta', de: 'clarao', nome: 'Marca o alvo', quando: 'Quando escolhe com quem vai brigar.', FIM: 40, POSES: [
    { t: 0, ...PE, nome: 'Machado baixo' },
    { t: 4, cy: 16, hip: [0, 11.2, -.6], lean: 7, ra: [20, -100], hp: 6, ease: 'inout' },
    { t: 9, nome: 'Ergue', cy: -14, lean: -7, hip: [0, 11.9, -.4], fr: [-3.4, 0, -2.6], ra: [14, 34], la: [-40, -50], hp: -10, ease: 'in' },
    { t: 15, ra: [14, 38], hp: -12, ease: 'out' },
    { t: 19, nome: 'É você', cy: 16, lean: 9, hip: [0, 10.8, 2], fl: [3, 0, 3.4], ra: [-6, -50], la: [-64, -40], hp: 4, ease: 'in' },
    { t: 21, lean: 7, ra: [-6, -46], ease: 'out' },
    { t: 31, ra: [-6, -47], hp: 5, ease: 'linear' },
    { t: 40, ...PE, nome: 'Pronto', ease: 'inout' } ] },
  { id: 'pisa', de: 'clarao', nome: 'Perde a paciência', quando: 'Quando o inimigo só foge e ele erra três seguidas.', FIM: 36, POSES: [
    { t: 0, ...PE, nome: 'Parado' },
    { t: 5, nome: 'Ombro pra um lado', hr: -16, tilt: -5, hp: 4, cy: 8, ease: 'inout' },
    { t: 10, nome: 'Ombro pro outro', hr: 16, tilt: 5, cy: -8, ease: 'inout' },
    { t: 15, hr: 0, tilt: 0, fr: [-3, 6.5, 2], hip: [.9, 12, -.6], lean: -6, cy: 10, ra: [30, -50], la: [-40, -50], hp: -4, ease: 'out' },
    { t: 17, nome: 'Pisa forte', fr: [-3.6, 0, 4.6], hip: [0, 10.4, 2], lean: 16, cy: 0, ra: [44, -58], la: [-46, -52], hp: -12, ease: 'in' },
    { t: 26, hip: [0, 10.6, 2], lean: 15, hp: -13, ease: 'linear' },
    { t: 36, ...PE, nome: 'Volta', ease: 'inout' } ] },

  { id: 'escudo', de: 'vanguarda', nome: 'Finca o escudo', quando: 'Antes da luta: daqui ninguém passa.', FIM: 38, POSES: [
    { t: 0, ...PE, nome: 'Parado' },
    { t: 4, cy: -12, hip: [0, 11.2, 0], lean: 5, ra: [18, -70], la: [-20, -70], hp: 5, ease: 'inout' },
    { t: 10, nome: 'Ergue o escudo', cy: -20, lean: -9, hip: [0, 11.9, -.8], fr: [-3, 0, -2.4], ra: [10, 58], la: [-46, -30], hp: -8, ease: 'out' },
    { t: 13, ra: [10, 62], ease: 'linear' },
    { t: 16, nome: 'Finca', cy: 24, lean: 20, hip: [0, 9.2, 2.6], fl: [3.4, 0, 6], ra: [-22, -34], la: [-60, -46], hp: -14, ease: 'in' },
    { t: 18, hip: [0, 8.9, 2.8], ra: [-22, -38], ease: 'out' },
    { t: 23, nome: 'Ninguém passa', hip: [0, 9.3, 2.6], lean: 17, ra: [-22, -35], la: [-24, -56], le: .4, hp: -10, ease: 'inout' },
    { t: 29, ease: 'linear' },
    { t: 38, ...PE, nome: 'Volta', ease: 'inout' } ] },
  { id: 'avante', de: 'vanguarda', nome: 'Chama o time', quando: 'Quando o Fim fica atordoado e dá pra todo mundo bater.', FIM: 36, POSES: [
    { t: 0, ...PE, nome: 'Parado' },
    { t: 7, nome: 'Braço no alto', la: [-14, 84], cy: -14, lean: -5, hp: -4, hy: -38, hip: [0, 11.9, -.6], ease: 'out' },
    { t: 14, la: [-10, 88], hy: -44, ease: 'linear' },
    { t: 18, nome: 'Avancem', la: [-4, 2], cy: 24, lean: 13, hy: 0, hp: -8, fl: [3, 0, 6.5], hip: [0, 10.7, 3], ra: [34, -60], ease: 'in' },
    { t: 20, la: [-2, -4], lean: 16, ease: 'out' },
    { t: 27, la: [-3, -2], lean: 14, ease: 'linear' },
    { t: 36, ...PE, nome: 'Volta', ease: 'inout' } ] },

  { id: 'elastico', de: 'mestre', nome: 'Alonga o braço', quando: 'Antes da luta, como quem aquece.', FIM: 42, POSES: [
    { t: 0, ...PE, nome: 'Parado' },
    { t: 6, nome: 'Segura o punho', ra: [-38, 0], la: [40, -4], hp: 10, cy: 0, hip: [0, 11.8, 0], ease: 'out' },
    { t: 16, nome: 'Puxa', ra: [-64, 4], sr: 2.1, la: [-62, 6], sl: 1.05, cy: 24, tilt: -6, fl: [4.6, 0, 1], hip: [1.2, 11.2, 0], hy: -24, ease: 'inout' },
    { t: 21, ra: [-65, 5], sr: 2.25, la: [-64, 7], ease: 'linear' },
    { t: 23, nome: 'Solta', ra: [30, -20], sr: .8, la: [-50, 30], sl: 1, cy: -18, tilt: 4, hy: 4, hip: [-.4, 11.6, 0], ease: 'in' },
    { t: 26, ra: [38, -44], sr: 1.25, cy: -12, ease: 'out' },
    { t: 29, ra: [30, -58], sr: .93, la: [-24, -50], cy: -6, ease: 'inout' },
    { t: 33, nome: 'Tudo no lugar', ra: [22, -62], sr: 1, la: [-16, -70], cy: 0, hp: 4, ease: 'inout' },
    { t: 42, ...PE, nome: 'Volta', ease: 'inout' } ] },
  { id: 'notas', de: 'mestre', nome: 'Conta o lucro', quando: 'Depois de derrubar alguém ou de acertar o golpe mais caro.', FIM: 42, POSES: [
    { t: 0, ...PE, nome: 'Parado' },
    { t: 6, nome: 'Abre a mão', la: E(1, 6.5, 8), le: .3, ra: D(-1, 9.5, 8), re: .3, hp: 24, hip: [.5, 11.8, 0], cy: 4, ease: 'out' },
    { t: 9, nome: 'Uma', ra: D(-6, 8, 8.5), ease: 'out' }, { t: 12, ra: D(-.5, 9, 8), ease: 'inout' },
    { t: 14, nome: 'Duas', ra: D(-6, 8, 8.5), hr: -4, ease: 'out' }, { t: 17, ra: D(-.5, 9, 8), ease: 'inout' },
    { t: 19, nome: 'Três', ra: D(-6, 8, 8.5), hr: 3, ease: 'out' }, { t: 22, ra: D(-.5, 9, 8), ease: 'inout' },
    { t: 26, nome: 'Levanta o queixo', hp: -9, hr: 7, ra: D(-4, 6, 8), ease: 'out' },
    { t: 31, ease: 'linear' },
    { t: 35, nome: 'Guarda no bolso', la: [-8, -74], le: .5, tilt: 4, cy: -6, hr: 3, ra: [12, -80], re: 0, hp: 0, ease: 'inout' },
    { t: 42, ...PE, ease: 'inout' } ] },

  { id: 'reverencia', de: 'trapaceiro', nome: 'Reverência', quando: 'Antes da luta, ou depois de enganar alguém com o clone.', FIM: 42, POSES: [
    { t: 0, ...PE, nome: 'Parado' },
    { t: 6, nome: 'Abre os braços', ra: [74, 16], la: [-74, 16], hp: -8, lean: -5, cy: 0, ease: 'out' },
    { t: 10, ra: [72, 24], la: [-76, 20], fr: [-1, .8, -3], ease: 'inout' },
    { t: 17, nome: 'Reverência', lean: 50, hip: [0, 10.9, -2.4], fr: [1.6, 0, -6], ra: [-34, -46], re: .5, la: [-82, 30], hp: 46, hr: -6, ease: 'inout' },
    { t: 23, lean: 53, hp: 48, ease: 'out' },
    { t: 27, nome: 'Espia', hp: 4, hr: 12, hy: 8, ease: 'out' },
    { t: 32, hp: 2, hr: 13, ease: 'linear' },
    { t: 42, ...PE, nome: 'Volta', ease: 'inout' } ] },
  { id: 'palmas', de: 'trapaceiro', nome: 'Palmas', quando: 'Quando o inimigo erra um golpe grande nele.', FIM: 42, junto: true, POSES: [
    { t: 0, ...PE, nome: 'Parado' },
    { t: 6, nome: 'Peso numa perna', hip: [1.3, 11.8, -.4], fr: [-3.2, 0, 2.4], tilt: -4, hr: 8, ra: [-4, -14], la: [4, -14], re: .2, le: .2, hp: -6, ease: 'out' },
    { t: 10, ra: [14, -8], la: [-14, -8], ease: 'inout' },
    { t: 12, nome: 'Uma palma', ra: [-22, -10], la: [22, -10], ease: 'in' },
    { t: 18, ra: [14, -8], la: [-14, -8], ease: 'inout' },
    { t: 20, nome: 'Outra', ra: [-22, -10], la: [22, -10], hr: 10, ease: 'in' },
    { t: 26, ra: [14, -8], la: [-14, -8], ease: 'inout' },
    { t: 28, nome: 'A última', ra: [-22, -10], la: [22, -10], hp: -2, hr: -6, ease: 'in' },
    { t: 33, ease: 'linear' },
    { t: 42, ...PE, nome: 'Volta', ease: 'inout' } ] },

  { id: 'mede', de: 'dama', nome: 'Sente o peso do ar', quando: 'Antes da luta. As mãos sobem devagar e uma desce.', FIM: 42, junto: true, POSES: [
    { t: 0, ...PE, nome: 'Parada' },
    { t: 5, ra: [24, -70], la: [-24, -70], hp: 12, ease: 'inout' },
    { t: 15, nome: 'As mãos sobem', ra: [30, 4], la: [-30, 4], hp: 0, lean: -3, hip: [0, 12, -.4], ease: 'inout' },
    { t: 20, nome: 'Para no alto', ra: [26, 14], la: [-26, 14], hp: -7, ease: 'out' },
    { t: 24, ease: 'linear' },
    { t: 28, nome: 'Uma desce', ra: [10, -40], la: [-30, 22], cy: -12, hp: 6, lean: 4, ease: 'in' },
    { t: 34, ra: [10, -44], hp: 7, ease: 'out' },
    { t: 42, ...PE, nome: 'Volta', ease: 'inout' } ] },
  { id: 'luto', de: 'dama', nome: 'Mão no peito', quando: 'Quando alguém do time cai. Depois ela volta mais séria.', FIM: 42, POSES: [
    { t: 0, ...PE, nome: 'Vê cair', hy: 0 },
    { t: 4, nome: 'O susto', hip: [0, 11.8, -1.6], fr: [-2.4, 0, -3], lean: -7, hp: -4, hy: 24, ra: [18, -48], la: [-24, -46], ease: 'out' },
    { t: 9, ease: 'linear' },
    { t: 16, nome: 'Mão no peito', ra: D(1.2, 7.5, 4.5), re: .8, la: [-12, -80], hp: 26, hy: 0, lean: 7, hip: [0, 11.7, -1.4], ease: 'inout' },
    { t: 26, hp: 29, lean: 8, ease: 'linear' },
    { t: 31, nome: 'Levanta o olhar', hp: -4, lean: 1, hip: [0, 11.9, -1], ease: 'out' },
    { t: 35, ease: 'linear' },
    { t: 42, ...PE, nome: 'Volta', ease: 'inout' } ] },
];
const api = { GESTOS }; if (typeof module !== 'undefined') module.exports = api; else root.Gestos = api;
})(typeof window !== 'undefined' ? window : globalThis);
