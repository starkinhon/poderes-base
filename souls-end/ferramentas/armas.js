// As armas como item do Minecraft, tiradas do mesmo desenho das prévias (pecas.js do Vanguarda e do Clarão). node souls-end/ferramentas/armas.js
// Cada arma vira caixas: colunas com a mesma espessura se juntam num retângulo, e a cor de cada pixel vai na textura (frente em cima, costas embaixo).
const fs = require('fs'), path = require('path'), zlib = require('zlib'), { sin, cos, floor, hypot, atan2, max, abs, PI } = Math, TAU = PI * 2, mx = (a, b, u) => a + (b - a) * u;
const RE = 11.6;
function voxEscudo() { const V = new Map(), k = (x, y, z) => x + ',' + y + ',' + z, H = (x, y) => { const s = sin(x * 127.1 + y * 311.7) * 43758.5; return s - floor(s); }, bota = (x, y, z, c, e, K) => V.set(k(x, y, z), { x, y, z, c, e, K }), tom = (a, b, u) => a.map((q, i) => mx(q, b[i], u));
  const ESC = [70, 78, 92], CLA = [190, 200, 212], ARO = [214, 222, 231], ARO2 = [150, 160, 174], GRA = [46, 50, 60], GR2 = [62, 68, 80], FRE = [28, 40, 56], COU = [70, 56, 44];
  for (let x = -12; x <= 11; x++) for (let y = -12; y <= 11; y++) { const X = x + .5, Y = y + .5, r = hypot(X, Y); if (r > RE) continue; const a = atan2(Y, X), es = ((a + r * .085) / TAU * 8 + 16) % 8, K = floor(es), f = es - K, arco = f * r * TAU / 8, z = Math.round(2.9 * (1 - (r / RE) ** 2)), aro = r > RE - 1.5, nu = r < 3.5, kk = K * PI / 4 + PI / 8 - r * 0;
    if (nu) { const e = r < 1.5; bota(x, y, z + 1, e ? CLA : r > 2.6 ? GR2 : GRA, e ? 1 : 0, 99); bota(x, y, z, GRA, 0, 99); bota(x, y, z - 1, GRA, 0, 99); continue; }
    const fre = arco < 1.02 && !aro; const c = aro ? (arco < 1.02 ? ESC : tom(ARO2, ARO, f)) : fre ? FRE : tom(ESC, CLA, .18 + .74 * f ** .8).map(q => q * (.94 + .1 * H(x, y))); bota(x, y, z + (fre ? -1 : 0), c, fre ? 1 : 0, kk); if (!fre) bota(x, y, z - 1, tom(ESC, GRA, .5), 0, kk); if (aro) { bota(x, y, z + 1, c, 0, kk); bota(x, y, z - 1, ARO2, 0, kk); } if (!aro && abs(Y) < 1.6 && r < 8) bota(x, y, z - 2, COU, 0, 99); }
  return [...V.values()]; }

const CABO = 30, CX = 22, RO = 10.4, RI = 5.6; // comprimento do cabo, centro do anel, raios
function voxArma() { const V = new Map(), k = (x, y, z) => x + ',' + y + ',' + z, H = (x, y) => { const s = sin(x * 127.1 + y * 311.7) * 43758.5; return s - floor(s); }, bota = (x, y, z, c, e = 0, o = 0) => V.set(k(x, y, z), { x, y, z, c, e, o });
  const FE = [[38, 42, 56], [46, 51, 67], [31, 35, 48]], CL = [[84, 92, 114], [98, 108, 132]], PA = [[30, 27, 38], [38, 34, 47]], OU = [92, 158, 224];
  for (let x = -12; x <= CX - 6; x++) for (let y = -1; y <= 0; y++) for (let z = -1; z <= 0; z++) { const faixa = x > -8 && x < 6, an = x === -12 || x === -11 || x === 7 || x === 13; bota(x, y, z, an ? OU : faixa ? PA[((x + y + z + 40) % 3) ? 0 : 1] : FE[floor(H(x, y + z) * 3)], 0, an ? .5 : 0); }
  for (let y = -2; y <= 1; y++) for (let z = -2; z <= 1; z++) { bota(-13, y, z, CL[0]); if (abs(y + .5) + abs(z + .5) < 2.6) bota(-14, y, z, FE[1]); }
  // o anel: fechado do lado da lâmina (-y), aberto em cima do outro lado, com dois chifres de tamanhos diferentes
  for (let x = CX - 13; x <= CX + 13; x++) for (let y = -13; y <= 13; y++) { const dx = x + .5 - CX, dy = y + .5, r = hypot(dx, dy), a = atan2(dx, -dy); // a = 0 na frente da lâmina, cresce pra ponta
    const lam = max(0, cos(a)), fora = RO + 2.3 * lam * lam * (1 - .25 * sin(a * 7)) - 1.6 * max(0, -cos(a)), den = RI + .6 * max(0, -cos(a)); if (r < den || r > fora) continue; const vao = a > 1.75 && a < 2.75; if (vao) continue;
    const u = (r - den) / (fora - den), gr = u > .80 && lam > .15 ? 1 : u > .5 ? 2 : 3, fio = u > .80 && lam > .22, ou = u > .34 && u < .52 && lam < .97; for (let z = -Math.ceil(gr / 2); z < floor(gr / 2) + (gr === 1 ? 0 : gr === 3 ? 1 : 0); z++) { const cas = gr < 3 || z === -2 || z === 1; bota(x, y, z, fio ? [170, 214, 240] : ou && cas ? OU : (u > .6 ? CL : FE)[floor(H(x, y) * (u > .6 ? 2 : 3))], fio ? 1 : 0, ou && cas ? 1 : 0); } }
  for (let y = -3; y <= 2; y++) for (let z = -2; z <= 1; z++) for (let x = CX - 11; x <= CX - 9; x++) if (abs(y + .5) < 3 - (CX - 9 - x) * .8 && !V.has(k(x, y, z))) bota(x, y, z, FE[floor(H(x * 3, y + z) * 3)]);
  return [...V.values()]; }

// o mini machado
const CM = 13, RM = 7.4; // centro do miolo, raio do crescente
function voxMini() { const V = new Map(), k = (x, y, z) => x + ',' + y + ',' + z, H = (x, y) => { const s = sin(x * 91.7 + y * 213.1) * 43758.5; return s - floor(s); }, bota = (x, y, z, c, e = 0, o = 0) => V.set(k(x, y, z), { x, y, z, c, e, o });
  const FE = [[38, 42, 56], [46, 51, 67], [31, 35, 48]], CL = [[84, 92, 114], [98, 108, 132]], PA = [[30, 27, 38], [38, 34, 47]], OU = [92, 158, 224], FIO = [170, 214, 240];
  for (let x = -5; x <= CM - 5; x++) for (let y = -1; y <= 0; y++) for (let z = -1; z <= 0; z++) { const an = x === -4 || x === 4; bota(x, y, z, an ? OU : x < 4 ? PA[((x - y + z + 40) % 3) ? 0 : 1] : FE[floor(H(x, y + z) * 3)], 0, an ? .6 : 0); }
  for (let y = -2; y <= 1; y++) for (let z = -2; z <= 1; z++) if (abs(y + .5) + abs(z + .5) < 2.6) bota(-6, y, z, CL[0]); bota(-7, -1, -1, OU, 0, 1); bota(-7, 0, 0, OU, 0, 1);
  for (let x = CM - 9; x <= CM + 10; x++) for (let y = -11; y <= 9; y++) { const dx = x + .5 - CM, dy = y + .5, r = hypot(dx, dy), a = atan2(dx, -dy); if (a < -1.95 || a > 1.62) continue; const lam = max(0, cos(a * .86 + .1)), fora = RM + 2.4 * lam * lam - 1.5 * (1 - lam), den = 3.7 + .9 * (1 - lam); if (r < den || r > fora) continue; const u = (r - den) / (fora - den), fio = u > .74 && lam > .2, ou = u > .28 && u < .50 && lam > .25, gr = fio ? 1 : 2; for (let z = -1; z < gr - 1; z++) bota(x, y, z, fio ? FIO : ou ? OU : (u > .55 ? CL : FE)[floor(H(x, y) * (u > .55 ? 2 : 3))], fio ? 1 : 0, ou ? 1 : 0); }
  [[-5, 1], [-5, 2], [-4, 3], [-3, 4], [-2, 5], [-1, 5], [-2, 6], [-3, 7], [-3, 8], [-2, 9], [-1, 10], [-1, 11]].forEach(([dx, y], i) => { const g = i < 6 ? 2 : i < 10 ? 1 : 0; for (let q = 0; q <= g; q++) for (let z = -1; z <= (i < 9 ? 0 : -1); z++) bota(CM + dx + q, y, z, i > 8 ? FIO : q ? FE[i % 3] : CL[i % 2], i > 8 ? 1 : 0, 0); });
  for (let y = -3; y <= 2; y++) for (let z = -2; z <= 1; z++) for (let x = CM - 7; x <= CM - 5; x++) if (abs(y + .5) < 2.8 && !V.has(k(x, y, z))) bota(x, y, z, FE[floor(H(x * 3, y + z) * 3)]);
  return [...V.values()]; }

const mioloMini = []; for (let x = -2; x < 2; x++) for (let y = -2; y < 2; y++) for (let z = -2; z < 2; z++) { const r = hypot(x + .5, y + .5, z + .5); if (r < 2.2) mioloMini.push({ x: x + CM, y, z, c: r < 1.4 || (x + y + z) % 3 ? [214, 240, 255] : [120, 196, 255], e: 1 }); }

// o miolo de plasma do machado: uma bola que não encosta em nada
const miolo = []; for (let x = -3; x < 3; x++) for (let y = -3; y < 3; y++) for (let z = -3; z < 3; z++) { const r = hypot(x + .5, y + .5, z + .5); if (r < 3) miolo.push({ x: x + CX, y, z, c: r < 1.8 || (x + y + z) % 3 ? [214, 240, 255] : [120, 196, 255], e: 1 }); }

const crc = b => { let c, r = ~0; for (const x of b) { c = (r ^ x) & 255; for (let k = 0; k < 8; k++) c = c & 1 ? 0xEDB88320 ^ (c >>> 1) : c >>> 1; r = (r >>> 8) ^ c; } return ~r >>> 0; };
const png = (w, h, d) => { const P = (t, b) => { const q = Buffer.concat([Buffer.from(t), b]), o = Buffer.alloc(q.length + 8); o.writeUInt32BE(b.length); q.copy(o, 4); o.writeUInt32BE(crc(q), q.length + 4); return o; }, I = Buffer.alloc(13); I.writeUInt32BE(w); I.writeUInt32BE(h, 4); I[8] = 8; I[9] = 6; const L = Buffer.alloc(h * (w * 4 + 1)); for (let y = 0; y < h; y++) d.copy(L, y * (w * 4 + 1) + 1, y * w * 4, (y + 1) * w * 4); return Buffer.concat([Buffer.from([137, 80, 78, 71, 13, 10, 26, 10]), P('IHDR', I), P('IDAT', zlib.deflateSync(L)), P('IEND', Buffer.alloc(0))]); };
const R = path.join(__dirname, '../src/main/resources/assets/soulsend');

// centro: que ponto do desenho vira o meio do item (8, 8, 8) | esc: tamanho de um pixel do desenho, em 1/16 de bloco
function item(nome, grupos, centro, esc, display, mais) {
  const T = 64, d = Buffer.alloc(T * T * 4), el = [], f = x => Math.round(x * 1000) / 1000, [cx, cy, cz] = centro; let base = 0;
  for (const V of grupos) {
    const x0 = Math.min(...V.map(b => b.x)), y0 = Math.min(...V.map(b => b.y)), w = Math.max(...V.map(b => b.x)) - x0 + 1, h = Math.max(...V.map(b => b.y)) - y0 + 1, col = new Map();
    for (const b of V) { const k = (b.x - x0) + ',' + (b.y - y0), c = col.get(k) || col.set(k, { a: b, z: b }).get(k); if (b.z > c.a.z) c.a = b; if (b.z < c.z.z) c.z = b; } // a = o pixel da frente, z = o das costas
    if (w > T || base + h > T) throw nome;
    const por = (x, y, c) => { const i = ((base + y) * T + x) * 4; d.set([...c.map(q => max(0, Math.min(255, Math.round(q)))), 255], i); };
    for (const [k, c] of col) { const [x, y] = k.split(',').map(Number); por(x, h - 1 - y, c.a.c); if (base + 2 * h <= T) por(x, h + h - 1 - y, c.z.c); }
    const tras = base + 2 * h <= T ? h : 0, usado = new Set(), tipo = (x, y) => { const c = col.get(x + ',' + y); return c && !usado.has(x + ',' + y) ? c.z.z + ',' + c.a.z + ',' + (c.a.e ? 1 : 0) : null; };
    for (let y = 0; y < h; y++) for (let x = 0; x < w; x++) { const t = tipo(x, y); if (!t) continue; let W = 1, H = 1; while (tipo(x + W, y) === t) W++; for (;; H++) { let ok = true; for (let i = 0; i < W && ok; i++) ok = tipo(x + i, y + H) === t; if (!ok) break; }
      for (let j = 0; j < H; j++) for (let i = 0; i < W; i++) usado.add((x + i) + ',' + (y + j));
      const [zi, zf, luz] = t.split(',').map(Number), p = (q, c) => f((q - c) * esc + 8), U = 16 / T, v1 = base + h - y - H, v2 = base + h - y, uv = (a, b, c, e) => ({ uv: [a * U, b * U, c * U, e * U].map(f), texture: '#t' });
      const fc = { south: uv(x, v1, x + W, v2), north: uv(x + W, v1 + tras, x, v2 + tras), east: uv(x + W - 1, v1, x + W, v2), west: uv(x, v1, x + 1, v2), up: uv(x, v1, x + W, v1 + 1), down: uv(x, v2 - 1, x + W, v2) };
      el.push({ from: [p(x + x0, cx), p(y + y0, cy), p(zi, cz)], to: [p(x + x0 + W, cx), p(y + y0 + H, cy), p(zf + 1, cz)], ...(luz ? { neoforge_data: { block_light: 15, sky_light: 15 } } : {}), faces: fc }); }
    base += tras ? 2 * h : h;
  }
  for (const e of el) for (const q of [...e.from, ...e.to]) if (q < -16 || q > 32) throw nome + ' passou do limite: ' + q;
  fs.mkdirSync(R + '/models/item', { recursive: true }); fs.mkdirSync(R + '/textures/item', { recursive: true });
  fs.writeFileSync(R + `/models/item/${nome}.json`, JSON.stringify({ credit: 'Stark e Claude', textures: { t: 'soulsend:item/' + nome, particle: 'soulsend:item/' + nome }, gui_light: 'front', elements: el, display, ...mais }));
  fs.writeFileSync(R + `/textures/item/${nome}.png`, png(T, T, d)); console.log(nome, el.length, 'caixas');
}
// a mão esquerda é o espelho da direita, e no escudo o Minecraft faz sozinho. Num machado esse espelho põe o cabo no lugar da lâmina:
// aqui a conta espelha o desenho também no lado fino dele (z), e a lâmina continua pra cima. Já sai com y e z trocados de sinal,
// porque o jogo troca os dois de novo na mão esquerda
const esquerda = ({ rotation: [a, b, c], ...o }) => { const [x, y, z] = [a, b, c].map(q => q * Math.PI / 180), s = Math.sin, k = Math.cos;
  const R = [[k(y) * k(z), -k(y) * s(z), s(y)], [k(x) * s(z) + s(x) * s(y) * k(z), k(x) * k(z) - s(x) * s(y) * s(z), -s(x) * k(y)], [s(x) * s(z) - k(x) * s(y) * k(z), s(x) * k(z) + k(x) * s(y) * s(z), k(x) * k(y)]].map((l, i) => l.map((q, j) => q * (i === 0 ? -1 : 1) * (j === 2 ? -1 : 1)));
  const reto = Math.abs(R[0][2]) > .99999, Y = Math.asin(max(-1, Math.min(1, R[0][2]))), X = reto ? 0 : Math.atan2(-R[1][2], R[2][2]), Z = reto ? Math.atan2(R[1][0], R[1][1]) : Math.atan2(-R[0][1], R[0][0]);
  return { rotation: [X, -Y, -Z].map(q => Math.round(q * 18000 / Math.PI) / 100 + 0), ...o }; };
const maos = (terceira, primeira) => ({ thirdperson_righthand: terceira, thirdperson_lefthand: esquerda(terceira), firstperson_righthand: primeira, firstperson_lefthand: esquerda(primeira) });
const D = (r, t, s) => ({ rotation: r, translation: t, scale: [s, s, s] });
item('escudo', [voxEscudo()], [0, 0, 0], .9, { thirdperson_righthand: D([0, 90, 0], [-1.5, 1.5, 1], 1.11), firstperson_righthand: D([0, -22, 4], [3.5, -1, 0], .42), gui: D([12, -24, 0], [0, 0, 0], .72), ground: D([90, 0, 0], [0, 2, 0], .8), fixed: D([0, 180, 0], [0, 0, 0], .8), head: D([0, 180, 0], [0, 8, 0], 1) }, { overrides: [{ predicate: { 'soulsend:defendendo': 1 }, model: 'soulsend:item/escudo_defesa' }, { predicate: { 'soulsend:voando': 1 }, model: 'soulsend:item/escudo_voando' }] });
fs.writeFileSync(R + '/models/item/escudo_voando.json', JSON.stringify({ textures: { particle: 'soulsend:item/escudo' }, elements: [] }));
// defendendo, o braço vai pra frente: os punhos sobem na guarda (GuardAnim): a face do escudo continua virada pra frente
fs.writeFileSync(R + '/models/item/escudo_defesa.json', JSON.stringify({ parent: 'soulsend:item/escudo', overrides: [], display: { thirdperson_righthand: D([102, 0, 0], [-2, -5.5, 3], 1.11), firstperson_righthand: D([0, -8, 2], [-3, -.5, 0], .5) } }));
item('machado', [voxArma(), miolo], [CX / 2 - 1, 0, 0], .95, { ...maos(D([0, 90, 90], [0, 8, 1], 1.05), D([0, 80, 74], [1, 3.5, -1], .46)), gui: D([0, 0, 45], [0, 0, 0], .46), ground: D([0, 0, 60], [0, 4, 0], .6), fixed: D([0, 180, 45], [0, 0, 0], .55), head: D([0, 180, 90], [0, 10, 0], .8) });

// um palmo menor que o machado: a mesma pegada nas duas mãos
item('mini_machado', [voxMini(), mioloMini], [CM / 2, 0, 0], .95, { ...maos(D([0, 90, 90], [0, 6, 1], 1.05), D([0, 80, 74], [1, 2.5, -1], .46)), gui: D([0, 0, 45], [0, 0, 0], .62), ground: D([0, 0, 60], [0, 4, 0], .6), fixed: D([0, 180, 45], [0, 0, 0], .7), head: D([0, 180, 90], [0, 10, 0], .8) });
