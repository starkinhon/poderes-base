// Passo 3: cada módulo da prévia vira uma classe Java com as mesmas contas.
// uso: node compila.js <site> <tipos.json> <assina.json> <pacote> <pasta de saída>
const ts = require(process.env.TS || 'typescript'), fs = require('fs'), path = require('path'), { modulos } = require('./modulariza.js'), SK = ts.SyntaxKind;
const [, , site, tiposJson, assinaJson, pacote, saida] = process.argv, VISTO = JSON.parse(fs.readFileSync(tiposJson)), AS = JSON.parse(fs.readFileSync(assinaJson)), M = modulos(site);
const GRANDE = 1100; // letras de código a partir das quais uma função é repartida: a JVM não acelera método de mais de 8000 bytecodes

// ---- o programa e de quem é cada nome ----
const arq = {}; for (const m of M) arq['/' + m.nome + '.js'] = m;
const host = { fileExists: f => f in arq, readFile: f => arq[f]?.ts, getSourceFile: (f, v) => arq[f] && ts.createSourceFile(f, arq[f].ts, v, true, ts.ScriptKind.JS), getDefaultLibFileName: () => '/lib.d.ts', writeFile() {}, getCurrentDirectory: () => '/', getCanonicalFileName: f => f, useCaseSensitiveFileNames: () => true, getNewLine: () => '\n', directoryExists: () => true, getDirectories: () => [] };
const prog = ts.createProgram(Object.keys(arq), { allowJs: true, noLib: true, target: ts.ScriptTarget.ES2022, module: ts.ModuleKind.ESNext, moduleResolution: ts.ModuleResolutionKind.Node10 ?? 2, types: [] }, host), ck = prog.getTypeChecker();
for (const m of M) { m.sf = prog.getSourceFile('/' + m.nome + '.js'); m.sf.mod = m; m.classe = m.nome[0].toUpperCase() + m.nome.slice(1); }
const modDe = n => n.getSourceFile().mod, chave = n => modDe(n).nome + ':' + n.getStart(), chaveE = n => modDe(n).nome + ':' + n.getStart() + '-' + n.getEnd();
const ehFn = n => ts.isArrowFunction(n) || ts.isFunctionExpression(n) || ts.isFunctionDeclaration(n) || ts.isMethodDeclaration(n) || ts.isConstructorDeclaration(n) || ts.isGetAccessor(n) || ts.isSetAccessor(n);
const fnDe = n => { let p = n.parent; while (p && !ehFn(p)) p = p.parent; return p || null; };
const sem = n => { while (ts.isParenthesizedExpression(n)) n = n.expression; return n; };
const paren = n => { while (ts.isParenthesizedExpression(n.parent)) n = n.parent; return n; };
const simb = n => { let s = ts.isShorthandPropertyAssignment(n.parent) && n.parent.name === n ? ck.getShorthandAssignmentValueSymbol(n.parent) : ck.getSymbolAtLocation(n); if (s && s.flags & ts.SymbolFlags.Alias) s = ck.getAliasedSymbol(s); return s; };
let NID = 0; const VAR = new Map();
function variavel(s) { let v = VAR.get(s); if (!v) { const d = s.valueDeclaration || s.declarations?.[0]; if (!d || !d.name || !ts.isIdentifier(d.name)) return null; v = { s, d, nome: d.name.text + '_' + ++NID, mod: modDe(d), fn: fnDe(d), escritas: 0, usos: [], t: '0', nivel: 0 }; VAR.set(s, v); } return v; }
const ehEscrita = n => { const p = n.parent; return ts.isBinaryExpression(p) && p.left === n && p.operatorToken.kind >= SK.FirstAssignment && p.operatorToken.kind <= SK.LastAssignment || (ts.isPrefixUnaryExpression(p) || ts.isPostfixUnaryExpression(p)) && (p.operator === SK.PlusPlusToken || p.operator === SK.MinusMinusToken); };
const padraoEsc = n => { let f = n, p = n.parent; while (p && (ts.isArrayLiteralExpression(p) || ts.isPropertyAssignment(p) && p.initializer === f || ts.isShorthandPropertyAssignment(p) || ts.isObjectLiteralExpression(p))) { f = p; p = p.parent; } return f !== n && ts.isBinaryExpression(p) && p.left === f && p.operatorToken.kind === SK.EqualsToken; };
const GLOB = new Set(['THREE', 'Math', 'Object', 'Array', 'Number', 'String', 'JSON', 'undefined', 'document', 'window', 'NaN', 'Infinity', 'Map', 'Set', 'performance', 'console', 'Float32Array', 'Uint8Array', 'Uint16Array', 'Uint32Array', 'Int8Array', 'Int16Array', 'atob', 'parseFloat', 'isNaN', 'Boolean', 'Fala', 'setTimeout', 'clearTimeout', 'matchMedia', 'globalThis', 'parseInt', 'Uint8ClampedArray', 'requestAnimationFrame', 'localStorage', 'innerWidth', 'innerHeight', 'Date', 'isFinite', 'Symbol', 'location', 'navigator', 'addEventListener', 'fetch', 'Image', 'KeyboardEvent', 'Palco', 'devicePixelRatio']);
for (const m of M) (function anda(n) {
  if (ts.isIdentifier(n) && !(ts.isPropertyAccessExpression(n.parent) && n.parent.name === n) && !(ts.isPropertyAssignment(n.parent) && n.parent.name === n) && !(ts.isBindingElement(n.parent) && n.parent.propertyName === n) && !ts.isImportSpecifier(n.parent) && !ts.isExportSpecifier(n.parent)) {
    const s = simb(n), v = s && s.flags & ts.SymbolFlags.Variable | 0 || s && s.flags & (ts.SymbolFlags.Function | ts.SymbolFlags.Class) ? variavel(s) : null;
    if (v && v.d.name !== n) { n.v = v; v.usos.push(n); if (ehEscrita(n) || padraoEsc(n)) v.escritas++; } else if (v) n.v = v; }
  ts.forEachChild(n, anda);
})(m.sf);
// um nome solto no topo do módulo vira campo; o resto é variável de método
for (const v of VAR.values()) { let d = v.d; while (d && (ts.isBindingElement(d) || ts.isObjectBindingPattern(d) || ts.isArrayBindingPattern(d))) d = d.parent; v.decl = d;
  const lista = ts.isVariableDeclaration(d) ? d.parent : null; v.bloco = lista && ts.isVariableStatement(lista.parent) ? lista.parent.parent : lista ? lista.parent : ts.isParameter(d) ? d.parent : d.parent;
  v.campo = !v.fn && (v.bloco === v.mod.sf); v.naVolta = lista && !ts.isVariableStatement(lista.parent); v.preso = v.usos.some(u => fnDe(u) !== v.fn) || (ehFn(v.d) && false);
  v.antes = !v.campo && !ts.isParameter(d) && v.usos.some(u => fnDe(u) !== v.fn && u.getStart() < d.getEnd() && !dentroDe(u, v)); }
function dentroDe(u, v) { return false; }

// ---- quem é quem sem rodar: T.Vector3, P.su, C.chaves... ----
const ENT = new Map(), FORA = new Map(); // FORA: escritas em P.x por fora do { } original
const semIsto = n => { let a = false; (function f(k) { if (k.kind === SK.ThisKeyword || k.kind === SK.SuperKeyword) a = true; else if (k !== n && ehFn(k) && !ts.isArrowFunction(k)) return; else ts.forEachChild(k, f); })(n); return !a; };
function ent(n) { n = sem(n); if (ENT.has(n)) return ENT.get(n); ENT.set(n, null); const r = ent0(n); ENT.set(n, r); return r; }
function ent0(n) {
  if (ts.isIdentifier(n)) { const v = n.v; if (!v) return GLOB.has(n.text) && (n.text === 'THREE' || n.text === 'Math') ? { k: n.text } : null; return entV(v); }
  if (ts.isPropertyAccessExpression(n)) { const e = ent(n.expression); return e && propE(e, n.name.text); }
  return null; }
function entV(v) { if (v.e !== undefined) return v.e; v.e = null; return v.e = (() => {
  if (v.escritas) return null; const d = v.d;
  if (ts.isFunctionDeclaration(d)) return v.campo ? { k: 'fn', n: d } : null;
  if (ts.isParameter(d)) { const q = VISTO[chave(d.name)]; return q === 'P' ? entP() : q === 'Mundo' ? entM() : null; }
  if (ts.isVariableDeclaration(d)) { const i = d.initializer && sem(d.initializer); if (!i) return null; if (ts.isObjectLiteralExpression(i)) return v.campo ? { k: 'obj', lit: i, v } : null; if (ts.isArrowFunction(i) || ts.isFunctionExpression(i)) return v.campo ? semIsto(i) ? { k: 'fn', n: i } : null : null; if (ts.isIdentifier(i) || ts.isPropertyAccessExpression(i)) return ent(i); return null; }
  if (ts.isBindingElement(d) && !d.dotDotDotToken && !d.initializer && ts.isObjectBindingPattern(d.parent)) { const a = d.parent.parent, k = (d.propertyName || d.name).text; let e = null; if (ts.isVariableDeclaration(a) && a.initializer) e = ent(a.initializer); return e && propE(e, k, true); }
  return null; })(); }
const entP = () => entV(variavel(simb0('palco', 'P'))), entM = () => entV(variavel(simb0('mundo', 'Mundo')));
function simb0(mod, nome) { let s = ck.getSymbolAtLocation(M.find(m => m.nome === mod).sf).exports.get(nome); if (s.flags & ts.SymbolFlags.Alias) s = ck.getAliasedSymbol(s); return s; }
function propE(e, k, copia) {
  if (e.k === 'THREE') return { k: 'T', nome: k }; if (e.k === 'Math') return { k: 'M', nome: k }; if (e.k !== 'obj') return null;
  const ps = e.lit.properties, fora = FORA.get(e.lit)?.[k] || []; let p = null, duvida = false; for (const q of ps) { if (ts.isSpreadAssignment(q)) { const s = ent(q.expression); const r = s && s.k === 'obj' ? propE(s, k) : null; if (r) { p = null; duvida = r; } else if (!(s && s.k === 'obj')) { p = null; duvida = true; } else if (temProp(s, k)) { p = null; duvida = true; } } else if (q.name && q.name.text === k) { if (ts.isGetAccessor(q) || ts.isSetAccessor(q)) { if (ts.isGetAccessor(q)) { p = q; duvida = false; } } else { p = q; duvida = false; } } }
  if (fora.length > 1 || fora.length && p) return null; if (fora.length) { const f = fora[0]; if (!f.topo) return null; const i = sem(f.n); return (ts.isArrowFunction(i) || ts.isFunctionExpression(i) || ts.isMethodDeclaration(i)) && semIsto(i) ? { k: 'fn', n: i } : null; }
  if (!p) return duvida && duvida !== true ? duvida : null;
  if (ts.isMethodDeclaration(p)) return semIsto(p) ? { k: 'fn', n: p } : null;
  if (ts.isGetAccessor(p)) { const r = p.body.statements; if (!copia && r.length === 1 && ts.isReturnStatement(r[0]) && r[0].expression && ts.isIdentifier(r[0].expression) && r[0].expression.v?.campo) return { k: 'vivo', v: r[0].expression.v }; return null; }
  if (ts.isShorthandPropertyAssignment(p)) { const v = p.name.v; return v && !v.escritas ? entV(v) || (v.campo ? { k: 'vivo', v } : null) : null; }
  const i = sem(p.initializer); if (ts.isArrowFunction(i) || ts.isFunctionExpression(i)) return semIsto(i) ? { k: 'fn', n: i } : null; if (ts.isIdentifier(i)) { const v = i.v; return v && !v.escritas ? entV(v) || (v.campo ? { k: 'vivo', v } : null) : i.text === 'THREE' ? { k: 'THREE' } : null; } if (ts.isPropertyAccessExpression(i)) { const q = ent(i); return q && q.k !== 'vivo' ? q : null; } return null; }
const temProp = (e, k) => e.lit.properties.some(q => q.name && q.name.text === k) || !!FORA.get(e.lit)?.[k];
for (const m of M) (function anda(n) { // escritas por fora
  const nota = (lit, k, x, topo) => { const o = FORA.get(lit) || FORA.set(lit, {}).get(lit); (o[k] ??= []).push({ n: x, topo }); };
  if (ts.isBinaryExpression(n) && n.operatorToken.kind >= SK.FirstAssignment && n.operatorToken.kind <= SK.LastAssignment && ts.isPropertyAccessExpression(n.left)) { const e = ent(n.left.expression); if (e && e.k === 'obj') nota(e.lit, n.left.name.text, n.right, n.operatorToken.kind === SK.EqualsToken && ts.isExpressionStatement(n.parent) && n.parent.parent === m.sf); }
  if (ts.isCallExpression(n) && n.expression.getText() === 'Object.assign') { const e = ent(n.arguments[0]); if (e && e.k === 'obj') for (const a of n.arguments.slice(1)) { const l = sem(a); if (ts.isObjectLiteralExpression(l)) for (const p of l.properties) if (p.name) nota(e.lit, p.name.text, ts.isPropertyAssignment(p) ? p.initializer : p, ts.isExpressionStatement(n.parent) && n.parent.parent === m.sf && !ts.isShorthandPropertyAssignment(p)); } }
  ts.forEachChild(n, anda);
})(m.sf); ENT.clear(); for (const v of VAR.values()) v.e = undefined;

// ---- tipos ---- d número, z sim/não, S texto, O qualquer coisa, N nada, 0 ainda não se sabe; o resto é classe
const VT = { number: 'd', boolean: 'z', string: 'S', Vector2: 'V2', Vector3: 'V3', Vector4: 'V4', Quaternion: 'Q', Euler: 'E', Color: 'Co', Matrix4: 'M4', Matrix3: 'M3', InstancedMesh: 'Mesh.Varias', Mesh: 'Mesh', Group: 'O3', Scene: 'O3', Object3D: 'O3', PerspectiveCamera: 'Cam', InstancedBufferGeometry: 'Geo', BufferGeometry: 'Geo', InstancedBufferAttribute: 'At', BufferAttribute: 'At', ShaderMaterial: 'Mat', MeshBasicMaterial: 'Mat', MeshLambertMaterial: 'Mat', DataTexture: 'Tex', Data3DTexture: 'Tex', Texture: 'Tex', CatmullRomCurve3: 'Curva', Box3: 'Geo.Caixa', Float32Array: 'Num.F32', Uint8Array: 'Num.U8', Uint16Array: 'Num.U16', Uint32Array: 'Num.U32', Int8Array: 'Num.I8', Int16Array: 'Num.I16', Array: 'Arr', Map: 'Mapa', Set: 'Conj', Vox: 'Vox', function: 'O', objeto: 'Jo', P: 'Jo', Mundo: 'Jo' };
const PRIM = new Set(['d', 'z']), HOSTE = t => !!AS[t], SUP = { 'Mesh.Varias': 'Mesh', Mesh: 'O3', Cam: 'O3' };
const junta = (a, b) => { if (a === b || b === '0') return a; if (a === '0') return b; if (a === 'N') return PRIM.has(b) ? 'O' : b; if (b === 'N') return PRIM.has(a) ? 'O' : a; for (let x = a; x; x = SUP[x]) for (let y = b; y; y = SUP[y]) if (x === y) return x; if (/^Num\./.test(a) && /^Num\./.test(b)) return 'Num'; return 'O'; };
const visto = k => { const q = VISTO[k]; if (!q) return null; const l = q.split('|'), f = l.filter(x => x !== 'nada'); if (!f.length) return { t: 'O', n: 1 }; const t = f.map(x => VT[x] || 'O').reduce(junta); return { t: l.length > f.length && PRIM.has(t) ? 'O' : t, n: l.length > f.length, base: t }; };
const JT = t => t === 'd' ? 'double' : t === 'z' ? 'boolean' : t === 'S' ? 'String' : 'O0N'.includes(t) ? 'Object' : t;
const inicial = t => t === 'd' ? 'Double.NaN' : t === 'z' ? 'false' : 'null';

// ---- estado da tradução ----
let MOD, muda, saiu, FX; // FX = método Java que está sendo escrito: { temps, nt }
const FNS = new Map(); const info = n => { let f = FNS.get(n); if (!f) { const nm = n.name && ts.isIdentifier(n.name) ? n.name.text : ts.isVariableDeclaration(n.parent) && ts.isIdentifier(n.parent.name) ? n.parent.name.text : ts.isPropertyAssignment(n.parent) && ts.isIdentifier(n.parent.name) ? n.parent.name.text : 'f'; FNS.set(n, f = { n, id: ++NID, nome: nm.replace(/\$/g, '') + '_' + NID, ret: '0' }); } return f; };
const poeT = (o, t) => { const n = junta(o.t, t); if (n !== o.t) { o.t = n; muda = true; } };
const temp = t => { const j = PRIM.has(t) ? t : 'O', k = j + 't' + FX.nt++; FX.temps.push([j, k]); return k; };
const J = (c, t, x) => ({ c, t, ...x });
const str = s => { const q = t => '"' + t.replace(/[\\"]/g, '\\$&').replace(/\n/g, '\\n').replace(/\r/g, '\\r').replace(/\t/g, '\\t') + '"'; if (s.length < 15000) return q(s); const p = []; for (let i = 0; i < s.length; i += 15000) p.push(q(s.slice(i, i + 15000))); return 'String.join("", ' + p.join(', ') + ')'; };
const num = x => { const s = String(x); return x === Infinity ? 'Double.POSITIVE_INFINITY' : /^\d+$/.test(s) ? s + '.' : s; };
const cv = (e, t) => { // converte uma expressão pronta
  if (e.t === t) return e.c; if (e.t === 'N' && !/^(\([\w.]+\) )?null$/.test(e.c) && e.c !== 'Js.NADA') e = J(e.c, 'O'); // não devolve nada, mas faz alguma coisa
  if (t === 'O') return e.t === 'd' || e.t === 'z' ? `(Object) (${e.c})` : e.c;
  if (t === 'd') return e.t === 'N' ? 'Double.NaN' : e.t === 'z' ? `Js.n(${e.c})` : `Js.n(${e.c})`; if (t === 'z') return e.t === 'N' ? 'false' : e.t === 'd' ? `Js.b(${e.c})` : 'OS0'.includes(e.t) ? `Js.b(${e.c})` : `(${e.c}) != null`;
  if (e.t === 'N') return `(${JT(t)}) null`; if (t === 'S') return e.t === 'O' ? `(String) (${e.c})` : `Js.s(${e.c})`;
  if (PRIM.has(e.t)) return `(${JT(t)}) (Object) (${e.c})`; for (let x = e.t; x; x = SUP[x]) if (x === t) return e.c; return e.t === 'O' || e.t === '0' ? `(${JT(t)}) (${e.c})` : `(${JT(t)}) (Object) (${e.c})`; };
const P1 = c => /^[\w.$]+$|^\([^()]*\)$/.test(c) ? c : `(${c})`;
const rcv = e => e.t === 'O' ? P1(e.c) : P1(e.c); // receptor já tem o tipo certo
const ex = (n, q) => { const r = ex0(n, q); if (!r) throw erro(n, 'sem tradução'); return r; };
const par = (n, t) => cv(ex(n, t), t);
const cond = n => { n = sem(n); { const e = ent(n); if (e && ['T', 'M', 'THREE', 'fn'].includes(e.k) && !e.nome) return 'true'; } if (ts.isBinaryExpression(n)) { const o = n.operatorToken.kind; if (o === SK.AmpersandAmpersandToken) return `(${cond(n.left)} && ${cond(n.right)})`; if (o === SK.BarBarToken) return `(${cond(n.left)} || ${cond(n.right)})`; } if (ts.isPrefixUnaryExpression(n) && n.operator === SK.ExclamationToken) return `!(${cond(n.operand)})`; return P1(cv(ex(n), 'z')); };
const puro = n => { n = sem(n); return ts.isIdentifier(n) || n.kind === SK.ThisKeyword || ts.isNumericLiteral(n) || ts.isStringLiteral(n) || ts.isPropertyAccessExpression(n) && puro(n.expression) || ts.isElementAccessExpression(n) && puro(n.expression) && puro(n.argumentExpression) || ts.isBinaryExpression(n) && n.operatorToken.kind < SK.FirstAssignment && puro(n.left) && puro(n.right) || ts.isBinaryExpression(n) && [SK.PlusToken, SK.MinusToken, SK.AsteriskToken].includes(n.operatorToken.kind) && puro(n.left) && puro(n.right); };
const nulo = n => { n = sem(n); return n.kind === SK.NullKeyword || ts.isIdentifier(n) && n.text === 'undefined' && !n.v || ts.isVoidExpression?.(n); };
const ps = k => { const m = MOD.ps ??= new Map(), q = m.get(k) || []; const i = `p${m.n = (m.n || 0) + 1}`; (m.l ??= []).push(`    private static final Ps ${i} = new Ps(${str(k)});`); return i; };
const forma = ks => { const m = MOD.formas ??= new Map(), c = ks.map(str).join(', '); if (!m.has(c)) m.set(c, 'F' + m.size); return m.get(c); };
const euDe = n => { let f = fnDe(n); while (f && ts.isArrowFunction(f)) f = fnDe(f); return f ? (info(f).grande ? `q${info(f).id}.eu_` : 'eu' + info(f).id) : 'null'; };

// ---- nomes ----
const local = v => v.caixa ? v.nome + '.v' : v.quadro ? v.quadro + '.' + v.nome : v.copia && fnCopia(v) ? v.nome + 'c' : v.nome;
const fnCopia = v => FX.nivel > v.nivel;
const campoDe = v => v.mod === MOD ? 'this.' + v.nome : 'this.' + mod(v.mod) + '.' + v.nome;
const mod = m => { (MOD.usa ??= new Set()).add(m); return 'm_' + m.nome; };
function valorFn(n) { const f = info(n), k = n.parameters.length, rest = n.parameters.some(p => p.dotDotDotToken), d = `${modDe(n) === MOD ? 'this' : 'this.' + mod(modDe(n))}.${f.nome}`; f.metodo = true; return J(`((Fn) (e_, a_) -> ${cv(J(`${d}(${n.parameters.map((p, i) => p.dotDotDotToken ? `Js.resto(a_, ${i})` : cv(J(`Js.arg(a_, ${i})`, 'O'), tPar(p)))})`, f.ret), 'O')})`, 'Fn'); }
const tPar = p => { if (p.dotDotDotToken) return 'Arr'; if (!ts.isIdentifier(p.name) || p.initializer || p.questionToken) return 'O'; const v = p.name.v; if (!v) return 'O'; if (v.caixa) return 'O'; return v.t === '0' ? 'O' : v.t; };
function entVal(e, n) { // entidade usada como valor
  if (e.k === 'fn') return valorFn(e.n); if (e.k === 'vivo') return J(campoDe(e.v), e.v.t); if (e.k === 'M') return /^(PI|E)$/.test(e.nome) ? J('Math.' + e.nome, 'd') : e.nome === 'SQRT2' ? J('1.4142135623730951', 'd') : e.nome === 'random' ? J('((Fn) (e_, a_) -> (Object) Js.random())', 'Fn') : J(`((Fn) (e_, a_) -> (Object) ${MATF[e.nome] === 1 ? 'Math' : 'Js'}.${e.nome}(Js.n(a_[0])))`, 'Fn'); if (e.k === 'T') { if (AS.Tc.c[e.nome]) return J('Tc.' + e.nome, AS.Tc.c[e.nome][0]); throw erro(n, 'T.' + e.nome + ' como valor'); } if (e.k === 'obj') return J(campoDe(e.v), 'Jo'); if (e.k === 'THREE' || e.k === 'Math') return J('null', 'N'); throw erro(n, 'valor ' + e.k); }
const erro = (n, t) => new Error(`${modDe(n).nome}:${n.getSourceFile().getLineAndCharacterOfPosition(n.getStart()).line + 1}: ${t} :: ${n.getText().slice(0, 120)}`);

// ---- expressões ----
function ex0(n, quer) {
  switch (n.kind) {
    case SK.ParenthesizedExpression: { const r = ex(n.expression, quer); return { ...r, c: P1(r.c) }; }
    case SK.NumericLiteral: return J(num(+n.text), 'd');
    case SK.StringLiteral: case SK.NoSubstitutionTemplateLiteral: return J(str(n.text), 'S');
    case SK.TrueKeyword: return J('true', 'z'); case SK.FalseKeyword: return J('false', 'z'); case SK.NullKeyword: return J('null', 'N');
    case SK.ThisKeyword: return J(euDe(n), 'O');
    case SK.RegularExpressionLiteral: { const i = n.text.lastIndexOf('/'); return J(`Js.re(${str(n.text.slice(1, i).replace(/\[([^\]]*)\[/g, '[$1\\['))}, ${str(n.text.slice(i + 1))})`, 'O'); }
    case SK.TemplateExpression: return J([str(n.head.text), ...n.templateSpans.flatMap(s => { const e = ex(s.expression); return [e.t === 'S' ? P1(e.c) : `Js.s(${e.c})`, str(s.literal.text)]; })].filter((x, i) => i === 0 || x !== '""').join(' + '), 'S');
    case SK.Identifier: return nome(n);
    case SK.PropertyAccessExpression: return prop(n);
    case SK.ElementAccessExpression: return elem(n);
    case SK.CallExpression: return chama(n);
    case SK.NewExpression: return nova(n);
    case SK.ArrayLiteralExpression: return lista(n);
    case SK.ObjectLiteralExpression: return objeto(n);
    case SK.ArrowFunction: case SK.FunctionExpression: return fecho(n);
    case SK.ClassExpression: return classe(n);
    case SK.TypeOfExpression: return J(`Js.tipo(${par(n.expression, 'O')})`, 'S');
    case SK.DeleteExpression: { const e = n.expression; return J(`Js.v(((Jo) ${P1(par(e.expression, 'O'))}).tira(${ts.isPropertyAccessExpression(e) ? str(e.name.text) : 'Js.s(' + ex(e.argumentExpression).c + ')'}))`, 'O'); }
    case SK.ConditionalExpression: { const a = ex(n.whenTrue, quer), b = ex(n.whenFalse, quer), t = junta(a.t, b.t); return J(`${cond(n.condition)} ? ${P1(cv(a, t))} : ${P1(cv(b, t))}`, t); }
    case SK.PrefixUnaryExpression: {
      const o = n.operator; if (o === SK.MinusToken) return J('-' + P1(par(n.operand, 'd')), 'd'); if (o === SK.PlusToken) return J(par(n.operand, 'd'), 'd'); if (o === SK.ExclamationToken) return J(cond(n), 'z'); if (o === SK.TildeToken) return J(`(double) ~Js.i32(${par(n.operand, 'd')})`, 'd');
      return poe(n.operand, n, o === SK.PlusPlusToken ? '+' : '-', () => J('1.', 'd')); }
    case SK.PostfixUnaryExpression: { const s = n.operator === SK.PlusPlusToken ? '+' : '-', v = n.operand, naoUsa = ts.isExpressionStatement(n.parent) || ts.isForStatement(n.parent) && n.parent.incrementor === n; if (naoUsa) return poe(v, n, s, () => J('1.', 'd')); const r = poe(v, n, s, () => J('1.', 'd')); return J(`(${cv(r, 'd')}) ${s === '+' ? '-' : '+'} 1`, 'd'); }
    case SK.BinaryExpression: return binaria(n, quer);
    case SK.AsExpression: return ex(n.expression);
  } throw erro(n, 'não sei traduzir ' + SK[n.kind]); }

function nome(n) { const v = n.v; if (v) { const e = entV(v); if (e && e.k !== 'obj') return entVal(e, n); if (v.campo) return J(campoDe(v), v.t); if (v.lf) return J(`((Fn) (e_, a_) -> ${cv(J(`${v.nome}.c(${v.lf.n.parameters.map((p, i) => cv(J(`Js.arg(a_, ${i})`, 'O'), tPar(p)))})`, v.lf.ret), 'O')})`, 'Fn'); return J(local(v), v.t); }
  switch (n.text) { case 'undefined': return J('null', 'N'); case 'NaN': return J('Double.NaN', 'd'); case 'Infinity': return J('Double.POSITIVE_INFINITY', 'd'); case 'Boolean': return J('((Fn) (e_, a_) -> (Object) Js.b(a_[0]))', 'Fn'); case 'Number': return J('((Fn) (e_, a_) -> (Object) Js.n(a_[0]))', 'Fn'); }
  if (NT[n.text]) return J(`((Fn) (e_, a_) -> new ${NT[n.text]}(a_[0]))`, 'Fn'); if (n.text === 'location') return J('Js.lugar()', 'Jo'); if (GLOB.has(n.text)) return J('Js.NADA', 'O'); throw erro(n, 'nome sem dono'); }
const NT = { Float32Array: 'Num.F32', Uint8Array: 'Num.U8', Uint16Array: 'Num.U16', Uint32Array: 'Num.U32', Int8Array: 'Num.I8', Int16Array: 'Num.I16' };

const comVisto = (n, c, t) => { const q = visto(chaveE(n)); if (!q || t !== 'O') return J(c, t); if (q.t === 'O') return J(c, 'O', { base: q.base }); return J(cv(J(c, 'O'), q.t), q.t); };
function prop(n) {
  const k = n.name.text, e = ent(n); if (e && !(e.k === 'obj' && e.v.mod === undefined)) return entVal(e, n);
  const o = ex(n.expression); if (k === 'length') { if (o.t === 'Arr') return J(`(double) ${P1(o.c)}.n`, 'd'); if (o.t === 'S') return J(`(double) ${P1(o.c)}.length()`, 'd'); if (/^Num/.test(o.t)) return J(`(double) ${P1(o.c)}.length`, 'd'); return comVisto(n, `Js.tam(${o.c})`, 'd'); }
  const h = AS[o.t]; if (h) { const c = h.c[k]; if (c) return J(`${P1(o.c)}.${k}`, c[0] === 'i' ? 'd' : c[0], {}); if (k === 'size') return J(`${P1(o.c)}.tamanho()`, 'd'); if (k === 'elements') return J(`${P1(o.c)}.elements()`, 'O'); }
  const q = visto(chaveE(n)), p = ps(k); if (q && q.t === 'd') return J(`${p}.d(${o.c})`, 'd'); return comVisto(n, `${p}.g(${cv(o, 'O')})`, 'O'); }
function elem(n) {
  const o = ex(n.expression), a = sem(n.argumentExpression), opc = n.questionDotToken; if (opc) { const t = temp('O'); return J(`(${t} = ${cv(o, 'O')}) == null ? null : Js.get(${t}, ${ex(a).c})`, 'O'); }
  if ((ts.isStringLiteral(a) || ts.isNoSubstitutionTemplateLiteral(a)) && !/^\d+$/.test(a.text)) { const q = visto(chaveE(n)), p = ps(a.text); return q && q.t === 'd' ? J(`${p}.d(${o.c})`, 'd') : comVisto(n, `${p}.g(${cv(o, 'O')})`, 'O'); }
  const i = ex(a); if (o.t === 'Arr' && (i.t === 'd' || VISTO[chaveE(a)] === 'number')) return comVisto(n, `${P1(o.c)}.get(${cv(i, 'd')})`, 'O'); if (/^(Num|Vox)/.test(o.t) && i.t === 'd') return J(`${P1(o.c)}.get(${i.c})`, 'd');
  return comVisto(n, `Js.get(${cv(o, 'O')}, ${i.t === 'z' ? cv(i, 'O') : i.c})`, 'O'); }

function lista(n) { const el = n.elements; if (constante(n) && n.getText().length > 600) return J(json(n), 'Arr'); if (el.some(ts.isSpreadElement)) { if (el.length === 1) return J(`Js.from(${par(el[0].expression, 'O')})`, 'Arr'); return J(`new Arr(Js.junta(${argsO(el)}))`, 'Arr'); } return J(`new Arr(${argsO(el)})`, 'Arr'); }
const argsO = el => { const l = el.map(e => ts.isSpreadElement(e) ? `Js.esp(${par(e.expression, 'O')})` : ts.isOmittedExpression(e) ? 'null' : par(e, 'O')); return l.length === 1 && /^(null|\(\w+\) null)$/.test(l[0]) ? '(Object) null' : l.join(', '); };
const constante = n => { n = sem(n); return ts.isNumericLiteral(n) || ts.isStringLiteral(n) || n.kind === SK.TrueKeyword || n.kind === SK.FalseKeyword || n.kind === SK.NullKeyword || ts.isPrefixUnaryExpression(n) && n.operator === SK.MinusToken && ts.isNumericLiteral(n.operand) || ts.isArrayLiteralExpression(n) && n.elements.every(constante) || ts.isObjectLiteralExpression(n) && n.properties.every(p => ts.isPropertyAssignment(p) && constante(p.initializer)); };
const json = n => { const v = k => { k = sem(k); return ts.isNumericLiteral(k) ? +k.text : ts.isStringLiteral(k) ? k.text : k.kind === SK.TrueKeyword ? true : k.kind === SK.FalseKeyword ? false : k.kind === SK.NullKeyword ? null : ts.isPrefixUnaryExpression(k) ? -k.operand.text : ts.isArrayLiteralExpression(k) ? k.elements.map(v) : Object.fromEntries(k.properties.map(p => [p.name.text, v(p.initializer)])); }; return `(${ts.isArrayLiteralExpression(sem(n)) ? 'Arr' : 'Jo'}) Js.json(${str(JSON.stringify(v(n))).replace(/^String\.join\("", (.*)\)$/s, '$1')})`; };
function objeto(n) {
  const ps_ = n.properties; if (constante(n) && n.getText().length > 600) return J(json(n), 'Jo'); const nm = p => ts.isComputedPropertyName(p.name) ? null : p.name.text, simples = ps_.every(p => !ts.isSpreadAssignment(p) && !ts.isGetAccessor(p) && !ts.isSetAccessor(p) && nm(p) != null) && new Set(ps_.map(nm)).size === ps_.length;
  const val = p => ts.isShorthandPropertyAssignment(p) ? cv(nome(p.name), 'O') : ts.isMethodDeclaration(p) ? direto(p) ? valorFn(p).c : fecho(p).c : par(p.initializer, 'O');
  if (simples) return J(ps_.length ? `new Jo(${forma(ps_.map(nm))}, ${ps_.map(val).map((c, i, l) => l.length === 1 && c === 'null' ? '(Object) null' : c).join(', ')})` : 'new Jo()', 'Jo');
  let c = 'new Jo()'; for (const p of ps_) { if (ts.isSpreadAssignment(p)) c += `.copiaDe(${par(p.expression, 'O')})`; else if (ts.isGetAccessor(p)) c += `.acesso(${str(nm(p))}, ${fecho(p).c}, null)`; else if (ts.isSetAccessor(p)) c += `.acesso(${str(nm(p))}, null, ${fecho(p).c})`; else c += `.com(${nm(p) != null ? str(nm(p)) : 'Js.s(' + ex(p.name.expression).c + ')'}, ${val(p)})`; }
  return J(c, 'Jo'); }

// chamada de um método do motor: escolhe a assinatura pelo número de argumentos
// seno, exponencial e afins passam pelo Js: no jogo é a conta rápida da máquina, na conferência é a mesma conta do navegador
const exato = c => c.replace(/(?<![\w.])Math\.(sin|cos|tan|exp|pow|log|atan2|asin|acos|atan)\(/g, 'Js.$1(');
const AVISOS = new Set(); // chamadas em que sobrou ou faltou argumento: cada uma precisa ser conferida
function hoste(t, o, k, args, n) {
  const l = AS[t]?.m[k]; if (!l) return null; if (args.some(ts.isSpreadElement)) return null; const limpa = s => s[0].replace('*', '');
  let s = l.filter(s => !s[0].startsWith('*') && s.length - 1 === args.length), solto = l.find(s => s[0].startsWith('*') && args.length >= s.length - 2); let c, r;
  const tipos = args.map(a => ex(a));
  if (s.length > 1) s = [s.find(q => q.slice(1).every((x, i) => x === tipos[i].t || x === 'O' && !PRIM.has(tipos[i].t))) || s.find(q => q.slice(1).every((x, i) => x === 'd' ? tipos[i].t === 'd' : true)) || s[0]];
  if (s.length) { s = s[0]; c = args.map((a, i) => argH(tipos[i], s[i + 1])); r = limpa(s); }
  else if (solto) { const f = solto.length - 2; c = args.map((a, i) => i < f ? argH(tipos[i], solto[i + 1]) : cv(tipos[i], 'O')); if (c.length === f + 1 && /^null$/.test(c[f])) c[f] = '(Object) null'; r = limpa(solto); }
  else { s = l.filter(s => !s[0].startsWith('*')).sort((a, b) => a.length - b.length); if (!s.length) return null; const maior = s.filter(q => q.length - 1 < args.length).pop() || s[0]; AVISOS.add(`${t}.${k} com ${args.length} de ${maior.length - 1}`); c = maior.slice(1).map((x, i) => i < args.length ? argH(tipos[i], x) : x === 'd' ? '0.' : x === 'z' ? 'false' : 'null'); r = limpa(maior); }
  const q = J(`${o}.${k}(${c.join(', ')})`, r === 'i' ? 'd' : r === 'V' ? 'N' : r); return q.t === 'O' && n ? comVisto(n, q.c, 'O') : q; }
const argH = (e, t) => t === 'd' ? e.t === 'd' ? e.c : `Js.z(${e.c})` : t === 'i' ? `(int) (${cv(e, 'd')})` : t === 'V3' && e.t !== 'V3' ? cv(e, 'V3') : cv(e, t);

const MATF = { sin: 1, cos: 1, tan: 1, asin: 1, acos: 1, atan: 1, exp: 1, log: 1, sqrt: 1, abs: 1, floor: 1, ceil: 1, atan2: 2, pow: 2, cbrt: 1, tanh: 1, log2: 0, sinh: 1, cosh: 1 };
function mat(k, args, n) { const d = () => args.map(a => par(a, 'd')); if (args.some(ts.isSpreadElement)) return J(`Js.${k}De(Js.junta(${argsO(args)}))`, 'd'); if (k === 'random') return J('Js.random()', 'd'); if (MATF[k]) return J(`Math.${k}(${d().join(', ')})`, 'd'); if (k === 'round' || k === 'sign' || k === 'imul') return J(`Js.${k}(${d().join(', ')})`, 'd'); if (k === 'trunc') return J(`(double) (long) (${d()[0]})`, 'd'); if (k === 'log2') return J(`(Math.log(${d()[0]}) / Math.log(2))`, 'd');
  if (k === 'hypot') return J(args.length < 4 ? `Js.hypot(${d().join(', ')})` : `Js.hypotDe(${argsO(args)})`, 'd'); if (k === 'max' || k === 'min') { const a = d(); return J(a.length === 1 ? a[0] : a.slice(1).reduce((x, y) => `Math.${k}(${x}, ${y})`, a[0]), 'd'); } throw erro(n, 'Math.' + k); }
const TF = { ja: 1, pele: 1, arte: 1, alturas: 1, par: 1, camada: 1, guarda: 1 };
function direta(fn, args) { const f = info(fn); f.metodo = true; const d = `${modDe(fn) === MOD ? 'this' : 'this.' + mod(modDe(fn))}.${f.nome}`; return J(`${d}(${argsP(fn, args)})`, f.ret); }
function argsP(fn, args) { const o = []; fn.parameters.forEach((p, i) => { if (p.dotDotDotToken) { o.push(`new Arr(${argsO(args.slice(i))})`); return; } const t = tPar(p); if (i < args.length) { const e = ex(args[i], t); o.push(cv(e, t)); } else o.push(t === 'O' || !PRIM.has(t) ? `(${JT(t)}) null` : inicial(t)); }); return o.join(', '); }
function chama(n) {
  const f = sem(n.expression), A = [...n.arguments], esp = A.some(ts.isSpreadElement), arr = () => esp ? `Js.junta(${argsO(A)})` : argsO(A), comA = () => A.length ? ', ' + arr() : '';
  if (f.kind === SK.SuperKeyword) return J(`${superDe(n)}.inicia(${euDe(n)}${comA()})`, 'O');
  const e = ent(f); if (e) { if (e.k === 'fn') { if (!esp && A.length <= e.n.parameters.length + 9) return A.length > e.n.parameters.length && !e.n.parameters.some(p => p.dotDotDotToken) && !A.slice(e.n.parameters.length).every(puro) ? comVisto(n, `${valorFn(e.n).c}.c(null${comA()})`, 'O') : direta(e.n, A); return comVisto(n, `${valorFn(e.n).c}.c(null${comA()})`, 'O'); } if (e.k === 'M') return mat(e.nome, A, n); if (e.k === 'T') { if (TF[e.nome]) return hoste('Tc', 'Tc', e.nome, A, n); throw erro(n, 'T.' + e.nome); } if (e.k === 'vivo') return comVisto(n, `Js.ch(${campoDe(e.v)}${comA()})`, 'O'); }
  if (ts.isIdentifier(f)) { const v = f.v; if (v) { if (v.lf && !esp && A.length <= v.lf.n.parameters.length) return J(`${v.nome}.c(${argsP(v.lf.n, A)})`, v.lf.ret); return comVisto(n, `Js.ch(${nome(f).c}${comA()})`, 'O'); }
    switch (f.text) { case 'Number': case 'parseFloat': case 'parseInt': return J(par(A[0], 'd'), 'd'); case 'String': return J(`Js.s(${ex(A[0]).c})`, 'S'); case 'Array': return A.length === 1 ? J(`Arr.vazia(${par(A[0], 'd')})`, 'Arr') : J(`new Arr(${argsO(A)})`, 'Arr'); case 'isNaN': return J(`Double.isNaN(${par(A[0], 'd')})`, 'z'); case 'atob': return J(`Js.atob(${par(A[0], 'O')})`, 'O'); case 'Boolean': return J(cond(A[0]), 'z'); } if (GLOB.has(f.text)) return J('Js.NADA', 'O'); throw erro(n, 'função sem dono'); }
  if (ts.isPropertyAccessExpression(f)) { const k = f.name.text, b = sem(f.expression), g = ts.isIdentifier(b) && !b.v ? b.text : '';
    if (b.kind === SK.SuperKeyword) return comVisto(n, `((Fn) ${superDe(n)}.acha(${str(k)})).c(${euDe(n)}${comA()})`, 'O');
    if (g === 'Object') return k === 'assign' ? J(`Js.assign(${arr()})`, 'O', {}) && comTipo(ex(A[0]).t, `Js.assign(${arr()})`) : J(`Js.${{ keys: 'keys', values: 'valores', entries: 'entradas' }[k]}(${arr()})`, 'Arr'); if (g === 'Array') return k === 'isArray' ? J(`${P1(par(A[0], 'O'))} instanceof Arr`, 'z') : J(`Js.from(${arr()})`, 'Arr'); if (g === 'Uint8Array') return J(`Num.U8.from(${arr()})`, 'Num.U8'); if (g === 'Float32Array') return J(`new Num.F32(${arr()})`, 'Num.F32'); if (g === 'performance') return J('0.', 'd'); if (g === 'JSON') return J(`Js.s(${ex(A[0]).c})`, 'S'); if (GLOB.has(g)) return J('Js.NADA', 'O');
    const o = ex(f.expression); if (f.questionDotToken) { const t = temp('O'); return J(`(${t} = ${cv(o, 'O')}) == null ? null : ${ps(k)}.c(${t}${comA()})`, 'O'); } if (o.t === 'd') return k === 'toFixed' ? J(`Js.fixo(${o.c}, ${A.length ? par(A[0], 'd') : '0.'})`, 'S') : J(`Js.s(${o.c})`, 'S'); if (o.t === 'S') return comVisto(n, `Js.texto(${o.c}, ${str(k)}, new Object[]{${argsO(A)}})`, 'O');
    if (HOSTE(o.t) && !(k === 'push' && ts.isIdentifier(b) && b.text === 'Golpes')) { const h = hoste(o.t, P1(o.c), k, A, n); if (h) return h; if (esp && k === 'push' && o.t === 'Arr') return J(`${P1(o.c)}.push(Js.junta(${argsO(A)}))`, 'd'); }
    return comVisto(n, `${ps(k)}.c(${cv(o, 'O')}${comA()})`, 'O'); }
  if (ts.isElementAccessExpression(f)) return comVisto(n, `Js.chama(${par(f.expression, 'O')}, ${par(f.argumentExpression, 'O')}${comA()})`, 'O');
  return comVisto(n, `Js.ch(${par(f, 'O')}${comA()})`, 'O'); }
const comTipo = (t, c) => HOSTE(t) || t === 'Jo' ? J(`(${t}) ${c}`, t) : J(c, 'O');
const superDe = n => { let c = n; while (!ts.isClassLike(c)) c = c.parent; return `((Classe) ${P1(par(c.heritageClauses[0].types[0].expression, 'O'))})`; };

const TN = { Vector2: 'V2', Vector3: 'V3', Vector4: 'V4', Quaternion: 'Q', Euler: 'E', Color: 'Co', Matrix4: 'M4', Matrix3: 'M3', Group: 'O3', Scene: 'O3', Object3D: 'O3', PerspectiveCamera: 'Cam', Mesh: 'Mesh', InstancedMesh: 'Mesh.Varias', CatmullRomCurve3: 'Curva', BufferGeometry: 'Geo', ShaderMaterial: 'Mat', MeshBasicMaterial: 'Mat', MeshLambertMaterial: 'Mat', Texture: 'Tex' };
const TFAZ = { InstancedBufferGeometry: 'Geo.copias', BufferAttribute: 'At.de', Float32BufferAttribute: 'At.f32', InstancedBufferAttribute: 'At.copia', PlaneGeometry: 'Geo.plano', BoxGeometry: 'Geo.caixa', SphereGeometry: 'Geo.esfera', RingGeometry: 'Geo.anel', TorusGeometry: 'Geo.rosca', CylinderGeometry: 'Geo.cilindro', IcosahedronGeometry: 'Geo.icosaedro', OctahedronGeometry: 'Geo.octaedro', DataTexture: 'Tex.dados', Data3DTexture: 'Tex.dados3', CanvasTexture: 'Tex.tela' };
const SOMA0 = { V2: 2, V3: 3, V4: 4, Q: 4, E: 4, Co: 3 };
function nova(n) {
  const e = ent(n.expression), A = [...(n.arguments || [])], esp = A.some(ts.isSpreadElement); if (e && e.k === 'T') { const c = TN[e.nome]; if (c) { if (esp) return J(`(${c}) Js.espalha(new ${c}(), Js.junta(${argsO(A)}))`, c); const num_ = SOMA0[c]; if (c === 'Co' && A.length === 1) return J(`new Co(${par(A[0], 'O')})`, c); return J(`new ${c}(${A.map((a, i) => num_ && !(c === 'E' && i === 3) || c === 'Cam' || c === 'Mesh.Varias' && i === 2 ? argH(ex(a), 'd') : par(a, 'O')).join(', ')})`, c); } const f = TFAZ[e.nome]; if (f) { const i = f.lastIndexOf('.'); if (esp) return J(`(${f.slice(0, i)}) Js.pronta(${f.slice(0, i)}.class, ${str(f.slice(i + 1))}, Js.junta(${argsO(A)}))`, f.slice(0, i)); return hoste(f.slice(0, i), f.slice(0, i), f.slice(i + 1), A); } throw erro(n, 'new T.' + e.nome); }
  if (ts.isIdentifier(n.expression) && !n.expression.v) { const k = n.expression.text, t = { Float32Array: 'Num.F32', Uint8Array: 'Num.U8', Uint16Array: 'Num.U16', Uint32Array: 'Num.U32', Int8Array: 'Num.I8', Int16Array: 'Num.I16', Map: 'Mapa', Set: 'Conj' }[k]; if (t) return J(`new ${t}(${A.length ? par(A[0], 'O') : ''})`, t); if (k === 'Array') return J(`Arr.vazia(${par(A[0], 'd')})`, 'Arr'); if (GLOB.has(k)) return J('Js.NADA', 'O'); throw erro(n, 'new'); }
  return J(`Js.novo(${par(n.expression, 'O')}${A.length ? ', ' + (esp ? `Js.junta(${argsO(A)})` : argsO(A)) : ''})`, ts.isIdentifier(n.expression) && ts.isClassDeclaration(n.expression.v.d) ? 'Jo' : 'O'); }

// ---- escrever em alguma coisa ---- op: '' ou a conta; val(): o valor da direita
function poe(alvo, n, op, val) {
  alvo = sem(alvo); const conta = (a, tira) => { const b = val(a); return op ? calc(op, a, b, n) : b; };
  if (ts.isIdentifier(alvo)) { const v = alvo.v; if (!v) { const b = val(); return J(`Js.v(${cv(b, 'O')})`, 'O'); } const l = v.campo ? campoDe(v) : local(v), r = conta(J(l, v.t)); poeT(v, r.t); return J(`${l} = ${cv(r, v.t)}`, v.t); }
  if (ts.isPropertyAccessExpression(alvo)) { const k = alvo.name.text, e = ent(alvo); let o = ex(alvo.expression), pre = ''; if (op && !puro(alvo.expression)) { const t = temp('O'); pre = `${t} = ${cv(o, 'O')}`; o = J(cv(J(t, 'O'), o.t), o.t); }
    const le = () => { const h = AS[o.t]; if (h?.c[k]) return J(`${P1(o.c)}.${k}`, h.c[k][0]); const q = visto(chaveE(alvo)); return J(`${ps(k)}.g(${o.c})`, 'O', { base: q?.base }); };
    const r = conta(op ? le() : null), h = AS[o.t]; if (o.t === 'Arr' && k === 'length') return J(seg(pre, `${P1(o.c)}.tamanho(${cv(r, 'd')})`, 'd'), 'd'); if (h?.c[k]) { const t = h.c[k][0]; if (!h.c[k][1]) return J(seg(pre, `${P1(o.c)}.${k} = ${t === 'd' ? cv(r, 'd') : cv(r, t)}`, t), t); }
    return r.t === 'd' ? J(seg(pre, `${ps(k)}.pd(${cv(o, 'O')}, ${r.c})`, 'd'), 'd') : J(seg(pre, cv(J(`${ps(k)}.p(${cv(o, 'O')}, ${cv(r, 'O')})`, 'O'), r.t === 'N' ? 'O' : r.t), 'O'), r.t === 'N' ? 'O' : r.t); }
  if (ts.isElementAccessExpression(alvo)) { let o = ex(alvo.expression), i = ex(alvo.argumentExpression), pre = []; if (op && !puro(alvo.expression)) { const t = temp('O'); pre.push(`${t} = ${cv(o, 'O')}`); o = J(cv(J(t, 'O'), o.t), o.t); } if (op && !puro(alvo.argumentExpression)) { const t = temp(i.t); pre.push(`${t} = ${i.c}`); i = J(t, i.t); }
    const nu = /^(Num|Vox)/.test(o.t) && i.t === 'd', r = conta(op ? nu ? J(`${P1(o.c)}.get(${i.c})`, 'd') : J(`Js.get(${o.c}, ${i.c})`, 'O') : null); let c; if (nu) { c = `${P1(o.c)}.put(${i.c}, ${cv(r, 'd')})`; return J(seg(pre.join(', '), c, 'd'), 'd'); } c = o.t === 'Arr' && i.t === 'd' ? `${P1(o.c)}.put(${i.c}, ${cv(r, 'O')})` : `Js.put(${cv(o, 'O')}, ${i.c}, ${cv(r, 'O')})`; const t = r.t === 'N' ? 'O' : r.t; return J(seg(pre.join(', '), cv(J(c, 'O'), t), t), t); }
  throw erro(n, 'escrita'); }
const seg = (pre, c, t) => !pre ? c : t === 'd' ? `Js.vd(${pre}, ${c})` : t === 'z' ? `Js.b(Js.v(${pre}, ${c}))` : 'ON'.includes(t) ? `Js.v(${pre}, ${c})` : `(${JT(t)}) Js.v(${pre}, ${c})`;
function calc(op, a, b, n) {
  if (op === '+') { if (a.t === 'd' && b.t === 'd') return J(`${P1(a.c)} + ${P1(b.c)}`, 'd'); if (a.t === 'S' || b.t === 'S') return J(`${a.t === 'S' ? P1(a.c) : `Js.s(${a.c})`} + ${b.t === 'S' ? P1(b.c) : `Js.s(${b.c})`}`, 'S'); const nb = x => 'dz'.includes(x.t) || x.base === 'd' || x.base === 'z'; if (nb(a) && nb(b)) return J(`${P1(cv(a, 'd'))} + ${P1(cv(b, 'd'))}`, 'd'); if (a.t === '0' || b.t === '0') return J('0.', '0'); return J(`Js.soma(${cv(a, 'O')}, ${cv(b, 'O')})`, 'O'); }
  const x = P1(cv(a, 'd')), y = P1(cv(b, 'd')); if ('-*/%'.includes(op)) return J(`${x} ${op} ${y}`, 'd'); if (op === '**') return J(`Math.pow(${x}, ${y})`, 'd');
  if (op === '>>>') return J(`(double) ((Js.i32(${x}) & 0xffffffffL) >>> (Js.i32(${y}) & 31))`, 'd'); return J(`(double) (Js.i32(${x}) ${op} Js.i32(${y}))`, 'd'); }
const OPS = { [SK.PlusToken]: '+', [SK.MinusToken]: '-', [SK.AsteriskToken]: '*', [SK.SlashToken]: '/', [SK.PercentToken]: '%', [SK.AsteriskAsteriskToken]: '**', [SK.GreaterThanGreaterThanToken]: '>>', [SK.GreaterThanGreaterThanGreaterThanToken]: '>>>', [SK.LessThanLessThanToken]: '<<', [SK.BarToken]: '|', [SK.AmpersandToken]: '&', [SK.CaretToken]: '^' };
const OPE = { [SK.PlusEqualsToken]: '+', [SK.MinusEqualsToken]: '-', [SK.AsteriskEqualsToken]: '*', [SK.SlashEqualsToken]: '/', [SK.PercentEqualsToken]: '%', [SK.GreaterThanGreaterThanEqualsToken]: '>>', [SK.BarEqualsToken]: '|', [SK.AsteriskAsteriskEqualsToken]: '**' };
const cru = n => { const e = ex(n); return e; };
function binaria(n, quer) {
  const o = n.operatorToken.kind, L = n.left, R = n.right;
  if (OPS[o]) { if (OPS[o] === '+') { const a = ex(L), b = ex(R); return calc('+', a, b, n); } return calc(OPS[o], J(par(L, 'd'), 'd'), J(par(R, 'd'), 'd'), n); }
  if (o === SK.EqualsToken) { const l = sem(L); if (ts.isArrayLiteralExpression(l) || ts.isObjectLiteralExpression(l)) return desmontaE(l, R, n); return poe(L, n, '', () => ex(R)); }
  if (OPE[o]) return poe(L, n, OPE[o], () => ex(R));
  if (o === SK.BarBarEqualsToken || o === SK.QuestionQuestionEqualsToken) { const a = ex(L), t = temp('O'), b = poe(L, n, '', () => ex(R)), c = o === SK.BarBarEqualsToken ? `Js.b(${t} = ${cv(a, 'O')})` : `(${t} = ${cv(a, 'O')}) != null`; const r = junta(a.t === 'N' ? b.t : a.t, b.t); return J(`${c} ? ${P1(cv(J(t, 'O'), r))} : ${P1(cv(b, r))}`, r); }
  if (o === SK.CommaToken) { const a = ex(L), b = ex(R); return J(seg(cv(a, 'O'), b.c, b.t), b.t === 'N' ? 'O' : b.t); }
  const cmp = { [SK.LessThanToken]: '<', [SK.GreaterThanToken]: '>', [SK.LessThanEqualsToken]: '<=', [SK.GreaterThanEqualsToken]: '>=' }[o]; if (cmp) return J(`${P1(par(L, 'd'))} ${cmp} ${P1(par(R, 'd'))}`, 'z');
  const ig = o === SK.EqualsEqualsEqualsToken || o === SK.EqualsEqualsToken, di = o === SK.ExclamationEqualsEqualsToken || o === SK.ExclamationEqualsToken;
  if (ig || di) { const s = di ? '!' : ''; for (const [a, b] of [[L, R], [R, L]]) if (nulo(a)) { const e = ex(b); return J(e.t === 'd' ? `${di ? '!' : ''}Double.isNaN(${e.c})` : e.t === 'z' ? `${di}` : e.t === 'N' ? `${ig}` : `${P1(e.c)} ${di ? '!=' : '=='} null`, 'z'); }
    const a = ex(L), b = ex(R); if (a.t === 'd' && b.t === 'd') return J(`${P1(a.c)} ${di ? '!=' : '=='} ${P1(b.c)}`, 'z'); return J(`${s}Js.eq(${a.c}, ${b.c})`, 'z'); }
  if (o === SK.InstanceOfKeyword) throw erro(n, 'instanceof'); if (o === SK.InKeyword) return J(`((Jo) ${P1(par(R, 'O'))}).tem(Js.s(${ex(L).c}))`, 'z');
  const e = o === SK.AmpersandAmpersandToken, ou = o === SK.BarBarToken; if (e || ou || o === SK.QuestionQuestionToken) {
    { const q = ent(L); if (q && ['T', 'M', 'THREE'].includes(q.k) && !q.nome) return ex(e ? R : L, quer); }
    const a = ex(L), b = ex(R, quer); if (quer === 'z' && o !== SK.QuestionQuestionToken || a.t === 'z' && b.t === 'z' && o !== SK.QuestionQuestionToken) return J(`${P1(cv(a, 'z'))} ${e ? '&&' : '||'} ${P1(cv(b, 'z'))}`, 'z');
    if (o === SK.QuestionQuestionToken && a.t === 'N') return b; if (b.t === '0' && e && b.c !== 'null' && !puro(R)) return J(`(${cond(L)}) ? (Object) (${b.c}) : null`, 'O'); if (a.t === '0' || b.t === '0') return J('null', a.t === '0' ? b.t : a.t);
    const pa = a.t === 'O' && a.base && a.base !== '0' ? a.base : a.t, simples = /^[\w.$]+$/.test(a.c), t = simples ? a.c : temp(a.t), le = simples ? a.c : `(${t} = ${a.c})`, x = J(PRIM.has(a.t) || simples ? t : t, simples ? a.t : PRIM.has(a.t) ? a.t : 'O');
    if (o === SK.QuestionQuestionToken) { const r = junta(pa, b.t); return J(`${a.t === 'd' ? `!Double.isNaN(${le})` : a.t === 'z' ? 'true' : `${le} != null`} ? ${P1(cv(x, r))} : ${P1(cv(b, r))}`, r); }
    if (ou) { const r = junta(a.t === 'N' ? b.t : pa, b.t); return J(`${cv(J(le, a.t), 'z')} ? ${P1(cv(x, r))} : ${P1(cv(b, r))}`, r); }
    const r = junta(a.t, b.t); return J(`${cv(J(le, a.t), 'z')} ? ${P1(cv(b, r))} : ${P1(cv(x, r))}`, r); }
  throw erro(n, 'operador ' + SK[o]); }
function desmontaE(l, R, n) { const t = temp('O'), c = [`${t} = ${par(R, 'O')}`]; const um = (alvo, le) => { alvo = sem(alvo); if (ts.isArrayLiteralExpression(alvo)) { const q = temp('O'); c.push(`${q} = ${le}`); alvo.elements.forEach((e, i) => ts.isOmittedExpression(e) || um(e, `Js.get(${q}, ${i}.)`)); return; } const T0 = ts.isIdentifier(alvo) && alvo.v && ['d'].includes(alvo.v.t) ? alvo.v.t : null; c.push(cv(poe(alvo, n, '', () => J(le, 'O', {})), 'O')); };
  if (ts.isArrayLiteralExpression(l)) l.elements.forEach((e, i) => ts.isOmittedExpression(e) || um(e, `Js.get(${t}, ${i}.)`)); else l.properties.forEach(p => um(ts.isShorthandPropertyAssignment(p) ? p.name : p.initializer, `Js.get(${t}, ${str(p.name.text)})`)); return J(`Js.v(${c.join(', ')}, ${t})`, 'O'); }

// ---- funções ----
const direto = n => { const d = ts.isVariableDeclaration(n.parent) && n.parent.initializer === n ? n.parent.name.v : n.name?.v; if (fnDe(n)) return false; if (d && d.campo && !d.escritas) return semIsto(n); const p = n.parent; const lit = ts.isPropertyAssignment(p) ? p.parent : ts.isMethodDeclaration(n) ? p : null; if (lit && ts.isObjectLiteralExpression(lit)) return semIsto(n); return ts.isBinaryExpression(p) && ts.isExpressionStatement(p.parent) && semIsto(n); };
const metodos = f => { f.metodo = true; (modDe(f.n).metodos ??= new Set()).add(f); };
function corpoDe(n, f, prim) { // devolve as linhas do corpo; prim: linhas que preparam os argumentos
  const guarda = FX; FX = { temps: [], nt: guarda ? guarda.nt + 1000 * 0 : 0, fn: n, f, nivel: (guarda ? guarda.nivel : 0) + 1, quadroEu: null }; if (guarda) FX.nt = guarda.nt; marcaNivel(n, FX.nivel);
  const b = ts.isBlock(n.body) ? null : n.body, grande = !fnDe(n) && n.body.getText().length > GRANDE && !b; f.grande = grande; let c;
  if (grande) { f.q = 'Q' + f.id; f.campos = new Map(); FX.quadro = 'q' + f.id; }
  const pr = prim(); if (b) { const e = ex(b); retorna(f, e.t); c = [f.ret === '0' ? 'return null;' : `return ${cv(e, f.ret)};`]; } else c = bloco(n.body.statements, n.body);
  let fim = []; if (!b && !termina(n.body)) { retorna(f, 'N'); fim = [`return ${f.ret === 'd' || f.ret === 'z' ? inicial(f.ret) : 'null'};`]; }
  const cab = []; if (grande) cab.push(`final ${f.q} ${FX.quadro} = new ${f.q}();`, `${FX.quadro}.eu_ = ${f.metodo ? 'null' : 'eu' + f.id};`);
  const r = [...cab, ...FX.temps.map(([t, k]) => `${JT(t)} ${k}${PRIM.has(t) ? '' : ' = null'};`), ...pr, ...c, ...fim]; if (guarda) guarda.nt = FX.nt; FX = guarda; return r; }
const retorna = (f, t) => { const n = junta(f.ret, t); if (n !== f.ret) { f.ret = n; muda = true; } };
function marcaNivel(n, k) { for (const v of VAR.values()) if (v.fn === n) v.nivel = k; }
function termina(s) { if (!s) return false; if (ts.isBlock(s)) return s.statements.length > 0 && termina(s.statements[s.statements.length - 1]); if (ts.isReturnStatement(s) || ts.isThrowStatement(s)) return true; if (ts.isIfStatement(s)) return !!s.elseStatement && termina(s.thenStatement) && termina(s.elseStatement); return false; }
// prepara os parâmetros: nome Java do argumento -> variável da prévia
function parametros(n, fonte) { const r = []; n.parameters.forEach((p, i) => { if (ts.isIdentifier(p.name)) { const v = p.name.v, q = visto(chave(p.name)); prepara(v); if (p.dotDotDotToken) poeT(v, 'Arr'); else if (q) poeT(v, q.t); else if (!p.initializer) poeT(v, 'O');
      let e = fonte(p, i, v); if (p.initializer) { const k = e.c; const d = ex(p.initializer); poeT(v, d.t); e = J(`${k} == null ? ${P1(cv(d, v.t))} : ${P1(cv(J(k, 'O', {}), v.t))}`, v.t); } if (e.igual && !v.caixa && !v.quadro) return; r.push(declara(v, e)); }
    else { const t = 'a' + info(n).id + '_' + i, e = fonte(p, i, null, t); if (e.c !== t) r.push(`final Object ${t} = ${cv(e, 'O')};`); let b = t; if (p.initializer) { b = t + 'd'; r.push(`final Object ${b} = ${t} == null ? ${P1(par(p.initializer, 'O'))} : ${t};`); } r.push(...desmonta(p.name, J(b, 'O'))); } }); return r; }
function fecho(n) { // função como valor, escrita no lugar
  if (direto(n)) return valorFn(n); const f = info(n); const c = corpoDe(n, f, () => parametros(n, (p, i, v, t) => p.dotDotDotToken ? J(`Js.resto(a${f.id}, ${i})`, 'Arr') : J(`Js.arg(a${f.id}, ${i})`, 'O'))); f.ret = 'O'; f.usaEu = true;
  if (f.grande) { const q = f.q; }
  return J(`((Fn) (eu${f.id}, a${f.id}) -> {\n${c.join('\n')}\n})`, 'Fn'); }
function emiteMetodo(f) { const n = f.n; f.usaEu = false; const c = corpoDe(n, f, () => parametros(n, (p, i, v, t) => { const pt = tPar(p); return v && !p.initializer ? { ...J(v.caixa || v.quadro ? v.nome + 'p' : v.nome, pt), igual: !(v.caixa || v.quadro) } : J(v ? v.nome + 'p' : t, pt); }));
  const sig = n.parameters.map((p, i) => { const v = ts.isIdentifier(p.name) ? p.name.v : null; return `${JT(tPar(p))} ${v ? v.nome + (p.initializer || v.caixa || v.quadro ? 'p' : '') : 'a' + f.id + '_' + i}`; });
  return `    ${JT(f.ret)} ${f.nome}(${sig.join(', ')}) {\n${c.join('\n')}\n    }\n`; }
function localFn(v, n) { // const f = (a, b) => ... dentro de função, chamada direto: interface com os tipos certos
  const f = v.lf; f.n = n; f.lf = true; const c = corpoDe(n, f, () => parametros(n, (p, i, q, t) => { const pt = tPar(p); return q && !p.initializer && !p.dotDotDotToken ? { ...J(q.caixa || q.quadro ? q.nome + 'p' : q.nome, pt), igual: !(q.caixa || q.quadro) } : J(q ? q.nome + 'p' : t, pt); })), ps_ = n.parameters.map(tPar), nm = n.parameters.map((p, i) => { const q = ts.isIdentifier(p.name) ? p.name.v : null; return q ? q.nome + (p.initializer || q.caixa || q.quadro ? 'p' : '') : 'a' + f.id + '_' + i; });
  const I = 'L' + (f.ret === '0' ? 'O' : f.ret).replace('.', '_') + '_' + ps_.map(t => t.replace('.', '_')).join('_'); IFS.set(I, `    interface ${I} { ${JT(f.ret)} c(${ps_.map((t, i) => JT(t) + ' ' + 'abcdefghijklmnop'[i]).join(', ')}); }`);
  return `final Tudo.${I} ${v.nome} = (${nm.join(', ')}) -> {\n${c.join('\n')}\n};`; }
const IFS = new Map();
function classe(n) { let c = `new Classe(${n.heritageClauses ? par(n.heritageClauses[0].types[0].expression, 'O') : 'null'})`; for (const m of n.members) { if (ts.isConstructorDeclaration(m)) c += `\n.faz(${fecho(m).c})`; else if (ts.isMethodDeclaration(m)) c += `\n.m(${str(m.name.text)}, ${fecho(m).c})`; else if (ts.isGetAccessor(m)) c += `\n.acesso(${str(m.name.text)}, ${fecho(m).c}, null)`; else if (ts.isSetAccessor(m)) c += `\n.acesso(${str(m.name.text)}, null, ${fecho(m).c})`; else throw erro(m, 'membro de classe'); } return J(c, 'Classe'); }

// ---- comandos ----
function prepara(v) { // decide como a variável mora: campo, quadro da função grande, caixa ou variável Java
  if (v.campo || v.pronta) return; v.pronta = true; const dentroQ = FX.quadro && v.fn === FX.fn && !v.naVolta && !emVolta(v.bloco, FX.fn); if (dentroQ && !ehClasseOuFn(v)) { v.quadro = FX.quadro; } else if (v.preso && v.escritas && v.naVolta && ts.isForStatement(v.bloco)) { v.copia = true; } else if (v.preso && v.escritas || v.antes) v.caixa = true; }
const ehClasseOuFn = v => false;
const emVolta = (b, f) => { for (let p = b; p && p !== f; p = p.parent) if (ts.isForStatement(p) || ts.isForOfStatement(p) || ts.isForInStatement(p) || ts.isWhileStatement(p) || ts.isDoStatement?.(p)) return true; return false; };
const CX = t => t === 'd' ? 'Js.RD' : t === 'z' ? 'Js.RZ' : `Js.RO<${JT(t)}>`;
function declara(v, e) { prepara(v); if (e) poeT(v, e.t); const t = v.t; if (v.campo) return e ? `${campoDe(v)} = ${cv(e, t)};` : ''; if (v.quadro) { FX.f.campos.set(v.nome, t); return `${v.quadro}.${v.nome} = ${e ? cv(e, t) : inicial(t)};`; }
  if (v.caixa) { const cx = CX(t); if (v.antes) { v.icada = cx; if (!PRIM.has(t)) { } return `${v.nome}.v = ${e ? cv(e, t) : inicial(t)};`; } return `final ${cx} ${v.nome} = new ${cx}(${e ? cv(e, t) : inicial(t)});`; } return `${v.escritas ? '' : 'final '}${JT(t)} ${v.nome} = ${e ? cv(e, t) : inicial(t)};`; }
// caixa guarda Object: quem lê põe o tipo de volta
{ const l0 = local; }
function desmonta(b, e) { const r = []; if (ts.isIdentifier(b)) { const v = b.v, q = visto(chave(b)); r.push(declara(v, q && e.t === 'O' ? J(cv(e, q.t), q.t) : e)); return r; }
  let o = e; if (!/^[\w.$]+$/.test(e.c)) { const t = 'd' + ++NID; r.push(`final ${JT(e.t)} ${t} = ${e.c};`); o = J(t, e.t); }
  b.elements.forEach((x, i) => { if (ts.isOmittedExpression(x)) return; let y; if (ts.isArrayBindingPattern(b)) y = x.dotDotDotToken ? J(`Js.lista(${o.c}).slice(${i}.)`, 'Arr') : o.t === 'Arr' ? J(`${o.c}.get(${i}.)`, 'O') : J(`Js.get(${o.c}, ${i}.)`, 'O'); else { const k = (x.propertyName || x.name).text; if (x.dotDotDotToken) { y = J(`new Jo().copiaDe(${o.c})`, 'Jo'); const fora = b.elements.filter(q => q !== x).map(q => str((q.propertyName || q.name).text)); y = J(`Js.semNomes(${o.c}, ${fora.join(', ')})`, 'Jo'); } else if (AS[o.t]?.c[k]) y = J(`${o.c}.${k}`, AS[o.t].c[k][0]); else if (k === 'length') y = J(`Js.tam(${o.c})`, 'd'); else y = J(`${ps(k)}.g(${cv(o, 'O')})`, 'O'); }
    if (x.initializer) { const d = ex(x.initializer), t = temp('O'), q = ts.isIdentifier(x.name) ? visto(chave(x.name)) : null, r_ = q ? junta(q.t, d.t) : 'O'; y = J(`(${t} = ${cv(y, 'O')}) == null ? ${P1(cv(d, r_))} : ${P1(cv(J(t, 'O'), r_))}`, r_); }
    if (ts.isIdentifier(x.name) && entV(x.name.v) && x.name.v.campo && entV(x.name.v).k !== 'vivo' && ['fn', 'T', 'M', 'THREE', 'Math'].includes(entV(x.name.v).k)) return; r.push(...desmonta(x.name, y)); }); return r; }
function declaracao(l) { const r = []; for (const d of l.declarations) { if (!ts.isIdentifier(d.name)) { const e = ent(d.initializer); if (e && e.k === 'Math' || e && e.k === 'THREE') continue; r.push(...desmonta(d.name, ex(d.initializer))); continue; }
    const v = d.name.v, i = d.initializer && sem(d.initializer), e = entV(v); if (e && v.campo && ['fn', 'T', 'M', 'THREE', 'Math'].includes(e.k)) continue; if (e && ['T', 'THREE', 'Math', 'M'].includes(e.k)) continue;
    prepara(v); if (i && !v.campo && !v.escritas && !v.antes && !v.quadro && (ts.isArrowFunction(i)) && !i.parameters.some(p => p.dotDotDotToken) && v.usos.every(u => { const p = paren(u); return p.parent && true; }) && !v.usos.some(u => dentro(u, i)) && v.usos.some(u => ts.isCallExpression(paren(u).parent) && paren(u).parent.expression === paren(u))) { v.lf ??= info(i); r.push(localFn(v, i)); continue; }
    if (v.quadro && i && ts.isArrowFunction(i)) { }
    r.push(declara(v, i ? ex(i, v.t) : null)); } return r.filter(Boolean); }
const dentro = (u, n) => u.getStart() >= n.getStart() && u.getEnd() <= n.getEnd() && u.getSourceFile() === n.getSourceFile();
const solta = e => { const c = e.c; return /^(Js\.NADA|null|[\w.$]+)$/.test(c) ? '' : /^(this\.|[\w$]+\.)?[\w$.]+ = /.test(c) && !/^Js\./.test(c) || /^(?!\()[\w.$]+\(/.test(c) && fechaNoFim(c) ? c + ';' : `Js.nada(${c});`; };
const fechaNoFim = c => { let k = 0, asp = false; for (let i = 0; i < c.length; i++) { const x = c[i]; if (asp) { if (x === '\\') i++; else if (x === '"') asp = false; continue; } if (x === '"') asp = true; else if (x === '(') k++; else if (x === ')') { k--; if (!k && i < c.length - 1 && !/^[.]/.test(c.slice(i + 1))) return false; } } return c.endsWith(')'); };
function comandoE(n) { n = sem(n); if (ts.isBinaryExpression(n)) { const o = n.operatorToken.kind; if (o === SK.AmpersandAmpersandToken) return [`if (${cond(n.left)}) {`, ...comandoE(n.right), '}']; if (o === SK.BarBarToken) return [`if (!(${cond(n.left)})) {`, ...comandoE(n.right), '}']; if (o === SK.CommaToken) return [...comandoE(n.left), ...comandoE(n.right)]; } if (ts.isConditionalExpression(n)) return [`if (${cond(n.condition)}) {`, ...comandoE(n.whenTrue), '} else {', ...comandoE(n.whenFalse), '}'];
  if (ts.isBinaryExpression(n) && n.operatorToken.kind === SK.EqualsToken && ts.isPropertyAccessExpression(n.left) && !fnDe(n)) { } return [solta(ex(n))].filter(Boolean); }
function bloco(ss, dono) { // variáveis usadas antes de nascer ganham a caixa no começo do bloco
  const ant = []; for (const v of VAR.values()) if (v.bloco === dono && v.antes && !v.campo) { prepara(v); if (v.caixa) ant.push([v]); } const ini = []; for (const s of ss) if (ts.isFunctionDeclaration(s)) ini.push(s);
  const r = []; const linhas = []; for (const s of [...ini, ...ss.filter(s => !ts.isFunctionDeclaration(s))]) linhas.push([s, comando(s)]); for (const [v] of ant) { const cx = CX(v.t); r.push(`final ${cx} ${v.nome} = new ${cx}();`); }
  if (FX.quadro && (dono === FX.fn.body || podePartir(dono)) && linhas.reduce((a, [s]) => a + s.getText().length, 0) > GRANDE && !ant.length) return [...r, ...parte(linhas)]; return [...r, ...linhas.flatMap(l => l[1])]; }
const podePartir = b => b && ts.isBlock(b) && !emVolta(b, FX.fn) && fnDe(b) === FX.fn;
function parte(linhas) { const g = []; let a = [], k = 0; for (const [s, c] of linhas) { const t = pesoDe(s); if (a.length && k + t > GRANDE) { g.push(a); a = []; k = 0; } a.push([s, c]); k += t; } g.push(a); if (g.length < 2) return linhas.flatMap(l => l[1]);
  const r = []; for (const p of g) { const f = FX.f, nm = f.nome + '_' + (f.partes = (f.partes || 0) + 1), ret = p.some(([s]) => temReturn(s)), fim = termina(p[p.length - 1][0]), cs = p.flatMap(l => l[1]).join('\n'); const temps = FX.temps.filter(([, t]) => new RegExp('\\b' + t + '\\b').test(cs)).map(([t, q]) => `${JT(t)} ${q}${PRIM.has(t) ? '' : ' = null'};`).join(' '); (MOD.partes ??= []).push(`    private Object ${nm}(final ${f.q} ${FX.quadro}) {\n${temps}\n${ret ? cs.replace(new RegExp('/\\*R' + f.id + '\\*/return ([^\\n]*);', 'g'), (x, y) => `return ${y.startsWith('(Object)') || y === 'null' ? y : '(Object) (' + y + ')'};`) : cs}\n${fim ? '' : 'return Js.SEGUE;'}\n    }\n`);
    r.push(!ret ? `this.${nm}(${FX.quadro});` : fim ? `return ${cvR(`this.${nm}(${FX.quadro})`, f)};` : `{ final Object r_ = this.${nm}(${FX.quadro}); if (r_ != Js.SEGUE) return ${cvR('r_', f)}; }`); } return r; }
const cvR = (c, f) => cv(J(c, 'O'), f.ret === '0' || f.ret === 'N' ? 'O' : f.ret), pesoDe = s => s.getText().length;
const temReturn = s => { let a = false; (function f(k) { if (ehFn(k)) return; if (ts.isReturnStatement(k)) a = true; else ts.forEachChild(k, f); })(s); return a; };
const corpo = s => ts.isBlock(s) ? bloco(s.statements, s) : comando(s);
function comando(s) {
  switch (s.kind) {
    case SK.VariableStatement: return declaracao(s.declarationList); case SK.ExpressionStatement: return comandoE(s.expression); case SK.EmptyStatement: return [];
    case SK.FunctionDeclaration: { const v = s.name.v, e = entV(v); if (e && e.k === 'fn') return []; return [declara(v, fecho(s))]; }
    case SK.ClassDeclaration: return [declara(s.name.v, classe(s))];
    case SK.ThrowStatement: return [`throw new IllegalStateException(Js.s(${cv(ex(sem(s.expression).arguments[0]), 'O')}));`];
    case SK.ReturnStatement: { const f = FX.f; if (!s.expression) { retorna(f, 'N'); return [`/*R${FX.f.id}*/return ${inicialR(f.ret)};`]; } const e = ex(s.expression, f.ret); retorna(f, e.t); return [`/*R${FX.f.id}*/return ${f.ret === '0' ? 'null' : cv(e, FX.f.ret)};`]; }
    case SK.Block: return ['{', ...bloco(s.statements, s), '}'];
    case SK.IfStatement: return [`if (${cond(s.expression)}) {`, ...corpo(s.thenStatement), ...(s.elseStatement ? ['} else {', ...corpo(s.elseStatement)] : []), '}'];
    case SK.WhileStatement: return [`while (${cond(s.expression)}) {`, ...corpo(s.statement), '}'];
    case SK.DoStatement: return ['do {', ...corpo(s.statement), `} while (${cond(s.expression)});`];
    case SK.ForStatement: { const i = s.initializer, ini = !i ? [] : ts.isVariableDeclarationList(i) ? declaracao(i) : comandoE(i), cps = []; if (i && ts.isVariableDeclarationList(i)) for (const d of i.declarations) if (ts.isIdentifier(d.name) && d.name.v.copia) cps.push(d.name.v);
      FX.nivel += 0; const c = cps.map(v => `final ${JT(v.t)} ${v.nome}c = ${v.nome};`), b = corpo(s.statement), inc = s.incrementor ? comandoE(s.incrementor) : [], cnd = s.condition ? cond(s.condition) : 'true'; const simples = inc.length < 2 && inc.every(x => x.endsWith(';') && !x.includes('\n') && !x.startsWith('if')); if (!simples) { inc.forEach(x => { if (/^(if|\{|\})/.test(x)) throw erro(s, 'passo do for'); }); } return ['{', ...ini, `for (; ${cnd}; ${inc.map(x => x.replace(/;$/, '')).join(', ')}) {`, ...c, ...b, '}', '}']; }
    case SK.ForOfStatement: { const k = ++NID, e = ex(s.expression), d = s.initializer.declarations[0].name, q = ts.isIdentifier(d) ? visto(chave(d)) : null; return ['{', `final Arr l${k} = ${e.t === 'Arr' ? e.c : `Js.lista(${cv(e, 'O')})`};`, `for (int i${k} = 0; i${k} < l${k}.n; i${k}++) {`, ...desmonta(d, J(`l${k}.a[i${k}]`, 'O')), ...corpo(s.statement), '}', '}']; }
    case SK.ForInStatement: { const d = s.initializer.declarations[0].name, k = ++NID; return [`for (String s${k} : Js.nomes(${par(s.expression, 'O')})) {`, declara(d.v, J('s' + k, 'S')), ...corpo(s.statement), '}']; }
    case SK.BreakStatement: return ['break;']; case SK.ContinueStatement: return ['continue;'];
    case SK.TryStatement: return ['try {', ...bloco(s.tryBlock.statements, s.tryBlock), ...(s.catchClause ? ['} catch (RuntimeException e_) {', ...bloco(s.catchClause.block.statements, s.catchClause.block)] : []), ...(s.finallyBlock ? ['} finally {', ...bloco(s.finallyBlock.statements, s.finallyBlock)] : []), '}'];
    case SK.ImportDeclaration: case SK.ExportDeclaration: return [];
  } throw erro(s, 'comando ' + SK[s.kind]); }
const inicialR = t => t === 'd' || t === 'z' ? inicial(t) : 'null';

// ---- escreve os módulos ---- repete até os tipos pararem de mudar
function passa() { for (const m of M) { MOD = m; m.ps = null; m.formas = null; m.partes = null; m.usa = null; FX = { temps: [], nt: 0, fn: null, f: { ret: '0', campos: new Map() }, nivel: 0 }; m.linhas = m.sf.statements.map(s => { FX.temps = []; const c = comando(s); return [s, FX.temps.map(([t, k]) => `${JT(t)} ${k}${PRIM.has(t) ? '' : ' = null'};`).concat(c)]; });
    m.saiM = []; }
  let feito = new Set(), mais = true; while (mais) { mais = false; for (const f of [...FNS.values()]) if (f.metodo && !feito.has(f)) { feito.add(f); mais = true; MOD = modDe(f.n); FX = null; f.partes = 0; f.campos = new Map(); MOD.saiM.push(emiteMetodo(f)); } } }
const local0 = local; // caixa de objeto devolve Object
let voltas = 0; do { muda = false; for (const f of FNS.values()) f.partes = 0; passa(); voltas++; } while (muda && voltas < 14); for (const f of FNS.values()) f.partes = 0; passa();
fs.rmSync(saida, { recursive: true, force: true }); fs.mkdirSync(saida, { recursive: true }); const cab = `// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.\npackage ${pacote};\n\nimport com.starkinhon.poderes.teatro.*;\n\n`;
for (const m of M) { MOD = m; const campos = [...VAR.values()].filter(v => v.campo && v.mod === m && !(entV(v) && ['fn', 'T', 'M', 'THREE', 'Math'].includes(entV(v).k))).map(v => `    ${JT(v.t)} ${v.nome}${v.t === 'd' ? ' = Double.NaN' : ''};`), ini = []; let k = 0, a = [], t = 0; for (const [s, c] of m.linhas) { if (!c.length) continue; const p = s.getText().length; if (a.length && t + p > 2500) { ini.push(a); a = []; t = 0; } a.push('{', ...c, '}'); t += p; } if (a.length) ini.push(a);
  const quad = [...FNS.values()].filter(f => modDe(f.n) === m && f.grande && f.campos?.size != null && f.q).map(f => `    private static final class ${f.q} {\n        Object eu_;\n${[...f.campos].map(([n]) => { const v = [...VAR.values()].find(v => v.nome === n); return `        ${JT(v.t)} ${n};`; }).join('\n')}\n    }\n`);
  let corpo = [...m.saiM, ...(m.partes || []), ...ini.map((a, i) => `    private void inicio${i}() {\n${a.join('\n')}\n    }\n`)].join('\n').replace(/\/\*R\d+\*\//g, ''); const usa = [...(m.usa || [])].filter(x => x !== m);
  fs.writeFileSync(path.join(saida, m.classe + '.java'), exato(cab + `@SuppressWarnings({"unused", "RedundantCast", "unchecked"})\npublic final class ${m.classe} {\n${usa.map(x => `    ${x.classe} m_${x.nome};`).join('\n')}\n${(m.ps?.l || []).join('\n')}\n${[...(m.formas || [])].map(([c, n]) => `    private static final Forma ${n} = Forma.de(${c});`).join('\n')}\n${campos.join('\n')}\n\n    void liga(Tudo t) {\n${usa.map(x => `        m_${x.nome} = t.${x.nome};`).join('\n')}\n    }\n    void inicia() {\n${ini.map((a, i) => `        inicio${i}();`).join('\n')}\n    }\n\n${quad.join('\n')}\n${corpo}}\n`).replace(/\.(push|unshift|add)\(null\)/g, '.$1((Object) null)')); }
fs.writeFileSync(path.join(saida, 'Tudo.java'), cab + `/** Uma cópia inteira da prévia deste personagem: cada golpe no ar usa a sua, e duas nunca dividem variável. */\npublic final class Tudo {\n${M.map(m => `    public final ${m.classe} ${m.nome} = new ${m.classe}();`).join('\n')}\n    public Tudo() {\n${M.map(m => `        ${m.nome}.liga(this);`).join('\n')}\n${M.map(m => `        ${m.nome}.inicia();`).join('\n')}\n    }\n    public Jo palco() { return ${['palco', 'Palco'].map((x, i) => i ? variavel(simb0('palco', 'Palco')).nome : 'palco.').join('')}; }\n    public Jo mundo() { return mundo.${variavel(simb0('mundo', 'Mundo')).nome}; }\n${[...IFS.values()].join('\n')}\n}\n`);
console.log(M.length, 'módulos,', voltas, 'voltas');
if (AVISOS.size) console.log('AVISO ' + [...AVISOS].join(' | '));
