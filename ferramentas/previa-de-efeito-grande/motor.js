// O mesmo motor do jogo (client/fx/palco), em WebGL. Lê os mesmos arquivos de shader e faz os passes na mesma ordem:
// mundo aceso pelas luzes, sólidos, volume, energia, brilho. Não muda de um golpe pro outro.
const MOTOR = '../../src/main/resources/assets/poderes/fx/motor/';
const prende = x => Math.min(1, Math.max(0, x)), suave = x => { x = prende(x); return x * x * (3 - 2 * x); };
const freia = (x, q) => 1 - Math.pow(1 - prende(x), q), mistura = (a, b, k) => a + (b - a) * k;

// Dados com semente: Sorte.java
function sorte(s) {
  const d = () => { s = (s + 0x6D2B79F5) | 0; let t = Math.imul(s ^ s >>> 15, 1 | s); t = t + Math.imul(t ^ t >>> 7, 61 | t) ^ t; return ((t ^ t >>> 14) >>> 0) / 4294967296; };
  return { d, f: () => Math.fround(d()), entre: (a, b) => a + (b - a) * d() };
}

// Matrizes em coluna, como no jogo
const M = {
  vezes(a, b) { const o = new Float32Array(16); for (let c = 0; c < 4; c++) for (let l = 0; l < 4; l++) for (let k = 0; k < 4; k++) o[c * 4 + l] += a[k * 4 + l] * b[c * 4 + k]; return o; },
  lugar: (x, y, z, sx, sy, sz) => new Float32Array([sx, 0, 0, 0, 0, sy, 0, 0, 0, 0, sz, 0, x, y, z, 1]),
  lente(graus, asp, n, f) { const q = 1 / Math.tan(graus * Math.PI / 360); return new Float32Array([q / asp, 0, 0, 0, 0, q, 0, 0, 0, 0, (f + n) / (n - f), -1, 0, 0, 2 * f * n / (n - f), 0]); },
  olha(de, para) {
    const u = v => { const l = Math.hypot(...v); return v.map(x => x / l); }, cruz = (a, b) => [a[1] * b[2] - a[2] * b[1], a[2] * b[0] - a[0] * b[2], a[0] * b[1] - a[1] * b[0]], dot = (a, b) => a[0] * b[0] + a[1] * b[1] + a[2] * b[2];
    const z = u(de.map((v, i) => v - para[i])), x = u(cruz([0, 1, 0], z)), y = cruz(z, x);
    return new Float32Array([x[0], y[0], z[0], 0, x[1], y[1], z[1], 0, x[2], y[2], z[2], 0, -dot(x, de), -dot(y, de), -dot(z, de), 1]);
  },
  inversa(m) {
    const a = []; for (let l = 0; l < 4; l++) { a.push([]); for (let c = 0; c < 4; c++) a[l].push(m[c * 4 + l]); for (let c = 0; c < 4; c++) a[l].push(+(c === l)); }
    for (let i = 0; i < 4; i++) { let p = i; for (let l = i; l < 4; l++) if (Math.abs(a[l][i]) > Math.abs(a[p][i])) p = l; [a[i], a[p]] = [a[p], a[i]]; const d = a[i][i]; a[i] = a[i].map(v => v / d); for (let l = 0; l < 4; l++) if (l !== i) { const k = a[l][i]; a[l] = a[l].map((v, c) => v - k * a[i][c]); } }
    const o = new Float32Array(16); for (let l = 0; l < 4; l++) for (let c = 0; c < 4; c++) o[c * 4 + l] = a[l][4 + c]; return o;
  },
};

// As formas: Malha.java
const Forma = {
  quadro: () => ({ p: [-1, -1, 0, 1, -1, 0, 1, 1, 0, -1, 1, 0], n: [0, 0, 1, 0, 0, 1, 0, 0, 1, 0, 0, 1], t: [0, 0, 1, 0, 1, 1, 0, 1], f: [0, 1, 2, 0, 2, 3] }),
  chao: () => ({ p: [-1, 0, 1, 1, 0, 1, 1, 0, -1, -1, 0, -1], n: [0, 1, 0, 0, 1, 0, 0, 1, 0, 0, 1, 0], t: [0, 0, 1, 0, 1, 1, 0, 1], f: [0, 1, 2, 0, 2, 3] }),
  grade(nu, nv, em) { const o = { p: [], n: [], t: [], f: [] }; for (let j = 0; j <= nv; j++) for (let i = 0; i <= nu; i++) { const q = em(i / nu, j / nv), k = j * (nu + 1) + i; o.p.push(...q.slice(0, 3)); o.n.push(...q.slice(3)); o.t.push(i / nu, j / nv); if (i < nu && j < nv) o.f.push(k, k + 1, k + nu + 1, k + 1, k + nu + 2, k + nu + 1); } return o; },
  esfera: (l, a) => Forma.grade(l, a, (u, v) => { const g = u * Math.PI * 2, b = (v - .5) * Math.PI, q = [Math.sin(g) * Math.cos(b), Math.sin(b), Math.cos(g) * Math.cos(b)]; return [...q, ...q]; }),
  tubo: (l, n) => Forma.grade(l, n, (u, v) => { const g = u * Math.PI * 2; return [Math.cos(g), Math.sin(g), v, Math.cos(g), Math.sin(g), 0]; }),
  lasca() { const o = { p: [], n: [], t: [], f: [] }, v = [[1, 0, 0], [0, 0, 1], [-1, 0, 0], [0, 0, -1]]; for (let i = 0; i < 8; i++) { const a = v[i % 4], b = v[(i + 1) % 4], c = [0, i < 4 ? 1 : -1, 0]; (i < 4 ? [a, b, c] : [b, a, c]).forEach((q, k) => { o.p.push(...q); o.n.push(...[0, 1, 2].map(j => (a[j] + b[j] + c[j]) * .57735)); o.t.push(+(k === 1), +(k === 2)); o.f.push(i * 3 + k); }); } return o; },
};

class Palco {
  constructor(canvas) {
    const gl = this.gl = canvas.getContext('webgl2', { antialias: false, alpha: false });
    if (!gl || !gl.getExtension('EXT_color_buffer_float')) throw new Error('Esta página precisa de WebGL2.');
    gl.getExtension('OES_texture_float_linear');
    this.programas = {}; this.imagens = {}; this.telas = {}; this.ruido(); this.cheia = this.malha(Forma.quadro());
  }
  async le(u) { const r = await fetch(u, { cache: 'no-store' }); return r.ok ? r.text() : null; }
  // Carrega os shaders do motor e os da pasta do golpe (nomes sem .fsh)
  async carrega(pasta, nomes) {
    const cab = '#version 300 es\nprecision highp float; precision highp int; precision highp sampler2D; precision highp sampler3D;\n' + await this.le(MOTOR + 'comum.glsl') + '\n#line 1\n';
    const tela = await this.le(MOTOR + 'tela.vsh'), malha = await this.le(MOTOR + 'malha.vsh');
    const um = async (base, n, motor) => { const f = await this.le(base + n + '.fsh'), v = await this.le(base + n + '.vsh'); if (!f) throw new Error('Não achei ' + base + n + '.fsh. Abra por um servidor, como diz o docs/EFEITOS.md.'); this.programas[(motor ? 'motor/' : '') + n] = this.programa(cab + (v || (motor || n.startsWith('vol') ? tela : malha)), cab + f, n); };
    await Promise.all([...['cena', 'junta', 'desce', 'sobe', 'sai'].map(n => um(MOTOR, n, true)), ...nomes.map(n => um(pasta, n, false))]);
  }
  programa(v, f, nome) {
    const gl = this.gl, id = gl.createProgram(), partes = [[gl.VERTEX_SHADER, v], [gl.FRAGMENT_SHADER, f]].map(([t, s]) => { const h = gl.createShader(t); gl.shaderSource(h, s); gl.compileShader(h); gl.attachShader(id, h); return h; });
    ['position', 'normal', 'uv', 'iA', 'iB', 'iC'].forEach((n, i) => gl.bindAttribLocation(id, i, n)); gl.linkProgram(id);
    if (!gl.getProgramParameter(id, gl.LINK_STATUS)) throw new Error(nome + ': ' + partes.map(p => gl.getShaderInfoLog(p)).join('') + gl.getProgramInfoLog(id));
    const u = []; for (let i = 0; i < gl.getProgramParameter(id, gl.ACTIVE_UNIFORMS); i++) { const a = gl.getActiveUniform(id, i); u.push({ nome: a.name.replace('[0]', ''), onde: gl.getUniformLocation(id, a.name), tipo: a.type, n: a.size }); }
    return { id, u };
  }
  malha(g, a, b, c) {
    const gl = this.gl, vao = gl.createVertexArray(); gl.bindVertexArray(vao);
    [[g.p, 3], [g.n, 3], [g.t, 2], [a, 4], [b, 4], [c, 4]].forEach(([d, n], i) => { if (!d) return; gl.bindBuffer(gl.ARRAY_BUFFER, gl.createBuffer()); gl.bufferData(gl.ARRAY_BUFFER, new Float32Array(d), gl.STATIC_DRAW); gl.enableVertexAttribArray(i); gl.vertexAttribPointer(i, n, gl.FLOAT, false, 0, 0); if (i > 2) gl.vertexAttribDivisor(i, 1); });
    gl.bindBuffer(gl.ELEMENT_ARRAY_BUFFER, gl.createBuffer()); gl.bufferData(gl.ELEMENT_ARRAY_BUFFER, new Uint32Array(g.f), gl.STATIC_DRAW); gl.bindVertexArray(null);
    return { vao, n: g.f.length, copias: a ? a.length / 4 : 0 };
  }
  usa(nome, comuns, proprios = {}) {
    const gl = this.gl, p = this.programas[nome]; gl.useProgram(p.id); let un = 0;
    for (const u of p.u) {
      if (u.tipo === gl.SAMPLER_2D || u.tipo === gl.SAMPLER_3D) { gl.activeTexture(gl.TEXTURE0 + un); gl.bindTexture(u.tipo === gl.SAMPLER_3D ? gl.TEXTURE_3D : gl.TEXTURE_2D, u.tipo === gl.SAMPLER_3D ? this.n3 : this.imagens[u.nome]); gl.uniform1i(u.onde, un++); continue; }
      const k = { [gl.FLOAT_VEC2]: 2, [gl.FLOAT_VEC3]: 3, [gl.FLOAT_VEC4]: 4, [gl.FLOAT_MAT4]: 16 }[u.tipo] || 1, v = new Float32Array(k * u.n), q = proprios[u.nome] ?? comuns[u.nome]; if (q != null) v.set([].concat(...(q.length == null ? [q] : [Array.from(q)])).slice(0, v.length));
      k === 16 ? gl.uniformMatrix4fv(u.onde, false, v) : gl['uniform' + k + 'fv'](u.onde, v);
    }
  }
  poe(m) { const gl = this.gl; gl.bindVertexArray(m.vao); m.copias ? gl.drawElementsInstanced(gl.TRIANGLES, m.n, gl.UNSIGNED_INT, 0, m.copias) : gl.drawElements(gl.TRIANGLES, m.n, gl.UNSIGNED_INT, 0); }
  modo(m) { const gl = this.gl; if (m === 'SOLIDA') return gl.disable(gl.BLEND); gl.enable(gl.BLEND); gl.blendFunc(gl.ONE, m === 'SOMA' ? gl.ONE : gl.ONE_MINUS_SRC_ALPHA); }
  passe(nome, comuns, proprios, mistura) { const gl = this.gl; gl.disable(gl.DEPTH_TEST); gl.depthMask(false); this.modo(mistura ? 'COBRE' : 'SOLIDA'); this.usa('motor/' + nome in this.programas ? 'motor/' + nome : nome, comuns, proprios); this.poe(this.cheia); }
  desenha(nome, malha, modo, comuns, proprios) { const gl = this.gl; gl.enable(gl.DEPTH_TEST); gl.depthFunc(gl.LEQUAL); gl.depthMask(modo === 'SOLIDA'); this.modo(modo); const lado = modo === 'FUNDO' || modo === 'FRENTE'; if (lado) { gl.enable(gl.CULL_FACE); gl.cullFace(modo === 'FUNDO' ? gl.FRONT : gl.BACK); } this.usa(nome, comuns, proprios); this.poe(malha); gl.disable(gl.CULL_FACE); }
  tela(nome, w, h, fundo, hdr = true) {
    const gl = this.gl; w = Math.max(2, w | 0); h = Math.max(2, h | 0); let t = this.telas[nome]; if (t && t.w === w && t.h === h) return t;
    if (t) { gl.deleteFramebuffer(t.fb); gl.deleteTexture(t.cor); if (t.prof) gl.deleteTexture(t.prof); }
    const tx = (i, f, ty, fil) => { const x = gl.createTexture(); gl.bindTexture(gl.TEXTURE_2D, x); gl.texImage2D(gl.TEXTURE_2D, 0, i, w, h, 0, f, ty, null); for (const [k, v] of [[gl.TEXTURE_MIN_FILTER, fil], [gl.TEXTURE_MAG_FILTER, fil], [gl.TEXTURE_WRAP_S, gl.CLAMP_TO_EDGE], [gl.TEXTURE_WRAP_T, gl.CLAMP_TO_EDGE]]) gl.texParameteri(gl.TEXTURE_2D, k, v); return x; };
    t = { w, h, fb: gl.createFramebuffer(), cor: hdr ? tx(gl.RGBA16F, gl.RGBA, gl.HALF_FLOAT, gl.LINEAR) : tx(gl.RGBA8, gl.RGBA, gl.UNSIGNED_BYTE, gl.LINEAR), prof: fundo ? tx(gl.DEPTH_COMPONENT24, gl.DEPTH_COMPONENT, gl.UNSIGNED_INT, gl.NEAREST) : null };
    gl.bindFramebuffer(gl.FRAMEBUFFER, t.fb); gl.framebufferTexture2D(gl.FRAMEBUFFER, gl.COLOR_ATTACHMENT0, gl.TEXTURE_2D, t.cor, 0); if (fundo) gl.framebufferTexture2D(gl.FRAMEBUFFER, gl.DEPTH_ATTACHMENT, gl.TEXTURE_2D, t.prof, 0);
    return this.telas[nome] = t;
  }
  vai(t) { const gl = this.gl; gl.bindFramebuffer(gl.FRAMEBUFFER, t ? t.fb : null); gl.viewport(0, 0, t ? t.w : gl.canvas.width, t ? t.h : gl.canvas.height); }

  // cam: { de, vista, lente }. mundo(): desenha o cenário na tela "jogo".
  quadro(ato, t, cam, dia, mundo) {
    const gl = this.gl, w = gl.canvas.width, h = gl.canvas.height, jogo = this.tela('jogo', w, h, true, false);
    gl.depthMask(true); this.vai(jogo); mundo();
    const v = { uCam: cam.de, viewMatrix: cam.vista, projectionMatrix: cam.lente, uIP: M.inversa(cam.lente), uIV: M.inversa(cam.vista), uTela: [w, h], uDia: dia, uT: t };
    const luzes = []; ato.v = v; ato.luz = (p, r, g, b, f, a) => f > .001 && luzes.push([...p, a, r, g, b, f]);
    ato.desenha = (n, m, modo, pr) => this.desenha(n, m, modo, v, pr);
    const ligado = t >= 0 && t <= ato.fim; if (ligado) { ato.quadro(t); v.uBola = [...ato.bola, ato.raio]; }
    const hdr = this.tela('hdr', w, h, true); this.vai(hdr);
    gl.bindFramebuffer(gl.READ_FRAMEBUFFER, jogo.fb); gl.bindFramebuffer(gl.DRAW_FRAMEBUFFER, hdr.fb); gl.depthMask(true); gl.blitFramebuffer(0, 0, w, h, 0, 0, w, h, gl.DEPTH_BUFFER_BIT, gl.NEAREST); this.vai(hdr);
    this.imagens = { uCena: jogo.cor, uProf: jogo.prof };
    // na cena a âncora é a câmera
    const semCam = M.vezes(cam.vista, M.lugar(...cam.de, 1, 1, 1)), c = { ...v, uCam: [0, 0, 0], viewMatrix: semCam, uIV: M.inversa(semCam), uLuzes: luzes.length, uLuzP: luzes.flatMap(l => [l[0] - cam.de[0], l[1] - cam.de[1], l[2] - cam.de[2], l[3]]), uLuzC: luzes.flatMap(l => l.slice(4)), uEscuro: ligado ? ato.escuro : 0, uEscuroP: [...cam.de.map(x => -x), ato.escuroAte] };
    this.passe('cena', c, {}, false);
    if (ligado) {
      ato.solidos();
      if (ato.volume) { const f = this.tela('fumaca', w / 2, h / 2, false); this.vai(f); this.imagens.uProf = hdr.prof; this.passe('vol', v, { uPassos: ato.passos }, false); this.vai(hdr); this.imagens.uProf = jogo.prof; this.imagens.uA = f.cor; this.passe('junta', v, {}, true); }
      ato.energia();
    }
    let de = hdr, n = 5; const desce = [];
    for (let i = 0; i < n; i++) { const d = desce[i] = this.tela('d' + i, w >> i + 1, h >> i + 1, false); this.vai(d); this.imagens.uA = de.cor; this.passe('desce', c, { uPx: [1 / de.w, 1 / de.h], uPrimeiro: +!i }, false); de = d; }
    for (let i = n - 2; i >= 0; i--) { const s = this.tela('s' + i, desce[i].w, desce[i].h, false); this.vai(s); this.imagens.uA = de.cor; this.imagens.uB = desce[i].cor; this.passe('sobe', c, { uPx: [1 / desce[i + 1].w, 1 / desce[i + 1].h] }, false); de = s; }
    this.vai(null); this.imagens.uA = hdr.cor; this.imagens.uB = de.cor; this.passe('sai', c, { uBrilho: ato.brilho }, false);
  }

  // O ruído 3D do jogo, ponto por ponto: Gl.java, ruido()
  ruido() {
    const gl = this.gl, n = 48, c = 8, s = sorte(4242), g = [], out = new Uint8Array(n * n * n * 4), curva = d => d * d * d * (d * (d * 6 - 15) + 10); let o = 0;
    for (let i = 0; i < 4 * c * c * c; i++) { const y = s.d() * 2 - 1, a = s.d() * 6.283, r = Math.sqrt(1 - y * y); g.push([Math.cos(a) * r, y, Math.sin(a) * r]); }
    for (let k = 0; k < n; k++) for (let j = 0; j < n; j++) for (let i = 0; i < n; i++) { const x = i * c / n, y = j * c / n, z = k * c / n, a = x | 0, b = y | 0, d = z | 0;
      for (let q = 0; q < 4; q++) { const v = []; for (let e = 0; e < 8; e++) { const ox = e & 1, oy = e >> 1 & 1, oz = e >> 2, h = g[c * c * c * q + (a + ox) % c + c * ((b + oy) % c + c * ((d + oz) % c))]; v.push(h[0] * (x - a - ox) + h[1] * (y - b - oy) + h[2] * (z - d - oz)); }
        const fx = curva(x - a), fy = curva(y - b), fz = curva(z - d); out[o++] = Math.min(255, Math.max(0, 127.5 + mistura(mistura(mistura(v[0], v[1], fx), mistura(v[2], v[3], fx), fy), mistura(mistura(v[4], v[5], fx), mistura(v[6], v[7], fx), fy), fz) * 165)); } }
    this.n3 = gl.createTexture(); gl.bindTexture(gl.TEXTURE_3D, this.n3); gl.texImage3D(gl.TEXTURE_3D, 0, gl.RGBA8, n, n, n, 0, gl.RGBA, gl.UNSIGNED_BYTE, out);
    for (const p of [gl.TEXTURE_MIN_FILTER, gl.TEXTURE_MAG_FILTER]) gl.texParameteri(gl.TEXTURE_3D, p, gl.LINEAR);
  }
}
