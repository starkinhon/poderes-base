// Passo 1: os scripts de uma prévia (site/index.html) viram módulos, um por arquivo, com o que cada um usa dos outros importado.
// O palco da página perde a parte de navegador (renderizador, botões, som) e ganha a porta de entrada do jogo (palco-jogo.js).
const fs = require('fs'), path = require('path');
const FORA = new Set(['mundo.js', 'folha.js', 'roda.js', 'clipes.js', 'runas.js', 'estoque.js', 'fala.js']);
const ts = require(process.env.TS || 'typescript');
const le = f => fs.readFileSync(f, 'utf8').replace(/\r/g, '');

function casca(s) { // tira o (function (root) { ... })(window) ou as chaves em volta do arquivo
  const c = s.match(/^(?:\s*\/\/[^\n]*\n|\s+)*/)[0]; let r = s.slice(c.length).trimEnd();
  const a = r.match(/^\(function \((\w*)\) \{/); if (a) { const f = r.lastIndexOf('})('); return [r.slice(a[0].length, f), a[1] || 'window', true]; }
  if (r[0] === '{') return [r.slice(1, r.lastIndexOf('}')), 'window', true];
  const b = r.match(/^(?:window\.(\w+) = )?\(\(\) => \{/); if (b) { let q = r.slice(b[0].length, r.lastIndexOf('})()')); if (b[1]) { const i = q.lastIndexOf('\nreturn '); q = q.slice(0, i) + `\nwindow.${b[1]} = ` + q.slice(i + 8); } return [q, 'window', true]; }
  return [r, 'window', /^for /.test(r)];
}
// nada é esperado no jogo: x.then(f) vira f(x) na hora
function semEspera(s) { const sf = ts.createSourceFile('a.js', s, ts.ScriptTarget.ES2022, true), ed = []; (function anda(n) {
  if (ts.isCallExpression(n) && ts.isPropertyAccessExpression(n.expression)) { const e = n.expression; if (e.name.text === 'then') { ed.push([n.getStart(), e.expression.getStart(), 'THREE.ja(']); ed.push([e.expression.getEnd(), n.arguments[0].getStart(), ', ']); ed.push([n.arguments[0].getEnd(), n.getEnd(), ')']); } else if (e.getText() === 'Promise.all') ed.push([e.getStart(), e.getEnd(), '']); }
  ts.forEachChild(n, anda); })(sf); ed.sort((a, b) => b[0] - a[0] || b[1] - a[1]); for (const [i, j, t] of ed) s = s.slice(0, i) + t + s.slice(j); return s; }
function palco(s, prontas) {
  const i = s.indexOf('// ---- mundo em pedaços'); if (i < 0) throw new Error('palco sem a marca do mundo');
  s = s.slice(0, i).replace(/, \$ = i => document\.getElementById\(i\), palco = \$\('palco'\)/, '').replaceAll('pSa.uniforms.', 'PSA.')
    .replace(/window\.(FORMA|CHAO|NOITE|SEM_LACO|PAL|FO|PASSOS)\b/g, 'undefined').replace(/P\.vida = [\s\S]*?\n(?=\w|\/\/|const|let)/, 'P.vida = () => {};\n');
  return s.replace(/Clipes\[nome\]/, '({})[nome]') + le(path.join(__dirname, 'palco-jogo.js'));
}
// do mundo da prévia ficam as contas e os cortes do chão; quem diz quais blocos existem é o jogo (Mundo.usa)
function mundo(s) {
  const linhas = s.split('\n'), pega = n => linhas.find(l => l.startsWith(n)) || (() => { throw new Error('mundo sem ' + n); })(), i = s.indexOf('const copia = '), j = s.indexOf('// Decadência: some tudo'), TEX = {}; [...s.matchAll(/^tile\('(\w+)'/gm)].forEach((m, k) => TEX[m[1]] = k);
  return [pega('const T = '), pega('const B = '), ...['semente', 'hash', 'su', 'ruido', 'fbm'].map(n => pega(`const ${n} = `)), 'const TEX = ' + JSON.stringify(TEX) + ';', pega('const FACE = '), pega('const camada = ').replace('const camada = ', 'const camadaP = '), 'const camada = (b, f) => { const q = THREE.camada(b, f); return q >= 0 ? q : camadaP(b, f); };', 'let V = null, hT = null, hT0 = null;',
    ...['idx', 'dentro', 'col', 'chao'].map(n => pega(`const ${n} = `)), 'const alturas = vox => THREE.alturas(vox, W, D, H, OY);', s.slice(i, j),
    'const usa = (v, t, w, d, ox, oy, oz) => { V = v; hT = t; W = w; D = d; OX = ox; OY = oy; OZ = oz; hT0 = new Float32Array(w * d); };',
    'export const Mundo = { usa, get W() { return W; }, get D() { return D; }, H, get OX() { return OX; }, get OY() { return OY; }, get OZ() { return OZ; }, B, get V() { return V; }, get hT() { return hT; }, get hT0() { return hT0; }, copia, semente, hash, su, fbm, chao, col, idx, dentro, alturas, cratera, talho, tunel, camada, TEX };'].join('\n'); }
function modulos(site, extra = {}) {
  // o que o jogo precisa mandar de fora (distância do alvo, por exemplo) vira THREE.par('nome', valor da prévia): ajustes/<personagem>.js
  const aj = path.join(__dirname, 'ajustes', path.basename(path.dirname(path.resolve(site))) + '.js'), AJ = fs.existsSync(aj) ? require(aj) : [];
  const ajusta = (f, s) => { for (const [q, a, b] of AJ) if (q === f) { const r = s.replace(a, b); if (r === s) throw new Error(`ajuste sem lugar em ${f}: ${a}`); s = r; } return s; };
  const html = le(path.join(site, 'index.html')), arqs = [...html.matchAll(/<script src="([^"]+)"/g)].map(m => m[1]).filter(f => !/^http/.test(f) && !FORA.has(path.basename(f)));
  const M = arqs.flatMap(f => { let s = (extra.antes || ((f, s) => s))(f, ajusta(f, le(path.join(site, f)))), [c, root, fechado] = casca(s); if (f === 'palco.js') c = palco(c);
    c = c.replace(/if \(typeof module !== 'undefined'\)[^;]*; else root\.(\w+) = (\w+);?/, 'root.$1 = $2;').replace(/ \|\| require\([^)]*\)/g, '').replace(/\basync /g, '').replace(/\bawait /g, '').replace(/^.*module\.exports.*$/gm, '');
    c = c.replaceAll("new Image()", "{}").replace(/const pele = nome => new Promise\([\s\S]*?\}\);\n/, 'const pele = nome => THREE.pele(nome);\n').replace(/function pele\(nome\) \{.*\n/, 'const pele = nome => THREE.pele(nome);\n');
    if (/desenho\.js$/.test(f)) c = "const RUNAS = { 4: 1, 5: 1, 6: 1, 7: 1, 8: 1, 9: 1, 10: 1, 11: 1, 12: 1, 3: 1 };\n" + root + ".Desenho = { RUNAS, NOMES: {}, pinta: (n, N, M) => THREE.arte('r' + n + '_' + N, N), pintaAnel: (n, N, M) => THREE.arte('a' + n + '_' + N, N), letras: M => ({ d: THREE.arte('l', 0), W: 256, H: 160 }) };\n";
    if (f === 'golpes/duelo.js') c = c.replace(/\n\s*\(?A\.tela = /, '\nA.tela = ');
    // um arquivo que se repete pra cada valor (for (const GAN of [false, true]) { ... }) vira um módulo por valor
    const nome = f.replace(/\.js$/, '').replace(/\W/g, '_'), rep = c.match(/^((?:\s*\/\/[^\n]*\n|\s+)*)for \(const (\w+) of \[([^\]]*)\]\) \{/), faz = (c, n) => ({ f, nome: n, c, root, fechado, dá: new Set() });
    if (!rep) return [faz(c, nome)]; const miolo = c.slice(rep[0].length, c.lastIndexOf('}')); return rep[3].split(',').map((v, i) => faz(`const ${rep[2]} = ${v.trim()};\n${miolo}`, nome + (i ? '_' + (i + 1) : ''))); });
  const g = path.join(__dirname, 'ganchos', path.basename(path.dirname(path.resolve(site))) + '.js'); if (fs.existsSync(g)) M.push({ f: 'gancho.js', nome: 'gancho', c: le(g), root: 'window', fechado: true, dá: new Set() });
  const dono = {}; M.unshift({ f: 'mundo.js', nome: 'mundo', c: mundo(le(path.join(site, 'mundo.js'))), root: 'window', fechado: true, dá: new Set(['Mundo']) }); dono.Mundo = M[0]; { const p = M.find(m => m.f === 'palco.js'); dono.Ganchos = p; p.dá.add('Ganchos'); }
  for (const m of M) { if (m.f === 'mundo.js') continue;
    const cria = new RegExp(`(^|[;\\n{}]\\s*)(?:${m.root}|window)\\.([A-Za-z_]\\w*) = `, 'g');
    m.c = m.c.replace(cria, (x, a, n, i, t) => { if (dono[n]) return x; dono[n] = m; m.dá.add(n); const d = t.slice(i + x.length).match(/^(\w+);/); if (d) return `${a}export { ${d[1]} as ${n} }; /*fim*/`; if (new RegExp(`^(const|let|class|function) ${n}\\b`, 'm').test(t)) { m.fim = (m.fim || '') + `\nexport { ${n}__ as ${n} };`; return `${a}const ${n}__ = `; } return `${a}export const ${n} = `; }); m.c += m.fim || '';
    m.c = m.c.replace(new RegExp(`const st = (?:window|root)\\.estado = `), () => { dono.estado = m; m.dá.add('estado'); return 'export const estado = '; }).replace(/const LISTA = root\.Golpes = \[\];/, () => { dono.Golpes = m; m.dá.add('Golpes'); return 'export const Golpes = []; const LISTA = Golpes;'; });
    if (!m.fechado) for (const x of m.c.matchAll(/^(const|let|var|function|class) ([A-Z]\w{3,})\b/gm)) if (!dono[x[2]]) { dono[x[2]] = m; m.dá.add(x[2]); m.c = m.c.replace(x[0], 'export ' + x[0]); }
    if (m.f === 'palco.js') m.c = m.c.replace('export const estado = ', 'export const estado = ').replace(/(export const estado = [^\n]*\n)/, '$1const st = estado;\n');
  }
  for (const m of M) {
    m.c = m.c.replace(/\/\*fim\*\/\w+;/g, '');
    m.c = m.c.replace(new RegExp(`\\b(?:${m.root}|window|globalThis)\\.([A-Za-z_]\\w*)`, 'g'), (x, n) => dono[n] || n === 'THREE' ? n : `(/** @type {any} */ (undefined))`);
    const sem = m.c.replace(/\/\/[^\n]*/g, ''), imp = {}; for (const n in dono) if (m.f !== 'mundo.js' && dono[n] !== m && new RegExp(`(?<!(?<!\\.\\.)\\.|[\\w$])${n}\\b(?!\\s*:)`).test(sem) && !new RegExp(`\\b(const|let|var|class|function) ${n}\\b`).test(sem)) (imp[dono[n].nome] ??= []).push(n);
    m.imp = imp; m.ts = Object.entries(imp).map(([k, v]) => `import { ${v.join(', ')} } from './${k}.js';`).join(' ') + '\n' + semEspera(m.c);
  }
  return M;
}
module.exports = { modulos };
if (require.main === module) { const [, , site, out] = process.argv; fs.rmSync(out, { recursive: true, force: true }); fs.mkdirSync(out, { recursive: true }); const M = modulos(site); for (const m of M) fs.writeFileSync(path.join(out, m.nome + '.js'), m.ts); fs.writeFileSync(path.join(out, 'ordem.json'), JSON.stringify(M.map(m => m.nome))); for (const m of M) console.log(m.nome, [...m.dá].join(','), '<-', JSON.stringify(m.imp)); }
