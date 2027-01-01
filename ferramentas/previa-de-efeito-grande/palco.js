// O CENÁRIO: chão de blocos, dois bonecos, parede, dia e noite, câmeras e linha do tempo. Não muda de um golpe pro outro.
(async () => {
  const $ = s => document.querySelector(s), canvas = $('#c'), erro = e => { $('#erro').textContent = e.message || e; console.error(e); };
  try {
    const palco = new Palco(canvas), gl = palco.gl; await palco.carrega(EFEITO.pasta, EFEITO.shaders); EFEITO.nasce(palco);
    palco.programas.bloco = palco.programa(`#version 300 es
      in vec3 position, normal; in vec4 iA, iB, iC; uniform mat4 viewMatrix, projectionMatrix; out vec3 vN, vC, vL; void main(){ vec3 p=iA.xyz+position*iB.xyz; vN=normal; vC=iC.rgb; vL=position; gl_Position=projectionMatrix*viewMatrix*vec4(p,1.); }`, `#version 300 es
      precision highp float; in vec3 vN, vC, vL; uniform float uDia; out vec4 o; void main(){ vec3 q=floor(vL*16.+.01); float g=fract(sin(dot(q,vec3(12.9,78.2,37.7)))*43758.5); float l=vN.y>.5?1.:abs(vN.z)>.5?.8:vN.y<-.5?.5:.62; o=vec4(vC*l*(.88+.2*g)*mix(.22,1.,uDia),1.); }`, 'bloco');
    const s = sorte(7), a = [], b = [], c = [], bl = (x, y, z, w, h, d, cor, v = 0) => { a.push(x, y, z, 0); b.push(w, h, d, 0); const k = 1 - v + s.d() * 2 * v; c.push(...cor.map(q => q * k), 1); };
    const N = 64; for (let i = 0; i < N * N; i++) bl(i % N - N / 2 + .5, -.5, (i / N | 0) - N / 2 + .5, 1, 1, 1, [.42, .62, .28], .07);
    for (let x = 0; x < 5; x++) for (let y = 0; y < 4; y++) bl(6.5 + x, y + .5, 2.5, 1, 1, 1, [.52, .52, .52], .06); // parede, pra ver o efeito atrás dela
    const Z = -EFEITO.alvo, boneco = (z, cor) => { const n = a.length / 4, p = 1.8 / 32; for (const [x, y, w, h, d, t] of [[0, 28, 8, 8, 8, 1.15], [0, 18, 8, 12, 4, 1], [-6, 18, 4, 12, 4, 1.08], [6, 18, 4, 12, 4, 1.08], [-2, 6, 4, 12, 4, .8], [2, 6, 4, 12, 4, .8]]) bl(x * p, y * p, z, w * p, h * p, d * p, cor.map(q => q * t)); return n; };
    const cubo = { p: [], n: [], t: [], f: [] }; for (let e = 0; e < 3; e++) for (const l of [-1, 1]) { const u = (e + 1) % 3, v = (e + 2) % 3, k = cubo.p.length / 3; for (const [i, j] of [[-1, -1], [1, -1], [1, 1], [-1, 1]]) { const q = [0, 0, 0], m = [0, 0, 0]; q[e] = l / 2; q[u] = i / 2; q[v] = j / 2; m[e] = l; cubo.p.push(...q); cubo.n.push(...m); cubo.t.push(0, 0); } cubo.f.push(k, k + 1, k + 2, k, k + 2, k + 3); }
    const chao = palco.malha(cubo, a.slice(), b.slice(), c.slice()); a.length = b.length = c.length = 0; boneco(Z, [.55, .6, .66]); const eu = palco.malha(cubo, a.slice(), b.slice(), c.slice()); a.length = b.length = c.length = 0; boneco(1.5, [.7, .48, .3]); const alvo = palco.malha(cubo, a, b, c);

    let t = 0, toca = true, lento = false, noite = false, olho = 'livre', giro = 2.5, alto = .3, longe = 17, antes = performance.now();
    const aperta = (q, v) => q.setAttribute('aria-pressed', v), liga = (id, f) => { $(id).onclick = e => aperta(e.target, f()); };
    liga('#toca', () => toca = !toca); liga('#lento', () => lento = !lento); liga('#noite', () => noite = !noite);
    document.querySelectorAll('[data-cam]').forEach(q => q.onclick = () => { olho = q.dataset.cam; document.querySelectorAll('[data-cam]').forEach(o => aperta(o, o === q)); });
    $('#linha').max = EFEITO.fim; $('#linha').oninput = e => { t = +e.target.value; aperta($('#toca'), toca = false); };
    canvas.onpointermove = e => { if (e.buttons) { giro -= e.movementX * .01; alto = Math.min(1.4, Math.max(.03, alto + e.movementY * .01)); } };
    canvas.onwheel = e => { e.preventDefault(); longe = Math.min(50, Math.max(3, longe + e.deltaY * .02)); };
    // ?t=1.3&cam=tras&noite: parado num instante, pra comparar com o print do jogo
    const q = new URLSearchParams(location.search); if (q.has('t')) { t = +q.get('t'); aperta($('#toca'), toca = false); } if (q.has('cam')) $(`[data-cam="${q.get('cam')}"]`).click(); if (q.has('noite')) $('#noite').click();

    const quadro = agora => {
      try {
        const dt = Math.min(.1, (agora - antes) / 1000); antes = agora; if (toca) t = (t + dt * (lento ? .25 : 1)) % (EFEITO.fim + .4);
        const r = Math.min(1.5, devicePixelRatio), w = canvas.clientWidth * r | 0, h = canvas.clientHeight * r | 0; if (canvas.width !== w || canvas.height !== h) { canvas.width = w; canvas.height = h; }
        let de = [Math.sin(giro) * Math.cos(alto) * longe, 1 + Math.sin(alto) * longe, Math.cos(giro) * Math.cos(alto) * longe], para = [0, 2, 0];
        if (olho === 'tras') { de = [-.8, 2.1, Z - 4]; para = [-.3, 2.2, 0]; } if (olho === 'rosto') { de = [0, 1.62, Z + .2]; para = [0, 2, 0]; } if (olho === 'alvo') { de = [0, 1.62, 1.3]; para = [0, 1.8, Z]; }
        for (const e of EFEITO.eventos) if (e.tipo === 'tremor' && t >= e.t && t < e.t + e.vida) { const f = e.forca * .35 * (1 - (t - e.t) / e.vida); para = [para[0] + Math.sin(t * 140) * f, para[1] + Math.sin(t * 187) * f, para[2]]; }
        const cam = { de, vista: M.olha(de, para), lente: M.lente(70, w / h, .05, 400) }, dia = noite ? 0 : 1, v = { viewMatrix: cam.vista, projectionMatrix: cam.lente, uDia: dia };
        palco.quadro(EFEITO, t, cam, dia, () => { noite ? gl.clearColor(.03, .04, .09, 1) : gl.clearColor(.55, .72, 1, 1); gl.clear(gl.COLOR_BUFFER_BIT | gl.DEPTH_BUFFER_BIT); palco.desenha('bloco', chao, 'SOLIDA', v); if (olho !== 'rosto') palco.desenha('bloco', eu, 'SOLIDA', v); if (olho !== 'alvo') palco.desenha('bloco', alvo, 'SOLIDA', v); });
        $('#linha').value = t; const ja = EFEITO.eventos.filter(e => t >= e.t).map(e => e.tipo);
        $('#tempo').textContent = `${t.toFixed(2).replace('.', ',')} s (tick ${Math.floor(t * 20 + 1e-6)})` + (ja.length ? ' · já aconteceu: ' + ja.join(', ') : '');
        requestAnimationFrame(quadro);
      } catch (e) { erro(e); }
    };
    requestAnimationFrame(quadro);
  } catch (e) { erro(e); }
})();
