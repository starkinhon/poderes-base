// O PALCO: chão de blocos, dois bonecos, dia e noite, câmeras e linha do tempo. Não muda de um golpe pro outro.
(() => {
  const $ = s => document.querySelector(s), canvas = $('#c');
  const gl = new THREE.WebGLRenderer({ canvas, antialias: true }), cena = new THREE.Scene(), cam = new THREE.PerspectiveCamera(70, 1, 0.05, 300);
  gl.outputColorSpace = THREE.LinearSRGBColorSpace; // sem correção de cor, como o jogo
  THREE.ColorManagement.enabled = false;
  const sol = new THREE.DirectionalLight(0xffffff, 1.6), ceu = new THREE.AmbientLight(0xffffff, 1.4);
  sol.position.set(4, 9, 6); cena.add(sol, ceu);

  // Chão: blocos de grama, cada um com um tom
  const N = 48, geo = new THREE.BoxGeometry(1, 1, 1), chao = new THREE.InstancedMesh(geo, new THREE.MeshLambertMaterial(), N * N);
  const m = new THREE.Matrix4(), cor = new THREE.Color();
  let s = 7; const sorteia = () => (s = (s * 16807) % 2147483647) / 2147483647;
  for (let i = 0; i < N * N; i++) {
    chao.setMatrixAt(i, m.makeTranslation(i % N - N / 2 + 0.5, -0.5, Math.floor(i / N) - N / 2 + 0.5));
    chao.setColorAt(i, cor.setRGB(0.30, 0.46, 0.20).multiplyScalar(0.9 + sorteia() * 0.2));
  }
  cena.add(chao);

  // Boneco do tamanho do jogador (1,8 bloco), olhando pra +z
  function boneco(c, z, olha) {
    const g = new THREE.Group(), p = 1.8 / 32;
    for (const [x, y, w, h, d, tom] of [[0, 28, 8, 8, 8, 1.15], [0, 18, 8, 12, 4, 1], [-6, 18, 4, 12, 4, 1.08], [6, 18, 4, 12, 4, 1.08], [-2, 6, 4, 12, 4, 0.8], [2, 6, 4, 12, 4, 0.8]]) {
      const b = new THREE.Mesh(new THREE.BoxGeometry(w * p, h * p, d * p), new THREE.MeshLambertMaterial({ color: new THREE.Color(c).multiplyScalar(tom) }));
      b.position.set(x * p, y * p, 0); g.add(b);
    }
    g.position.z = z; g.rotation.y = olha; cena.add(g); return g;
  }
  const eu = boneco(0x8d99a6, 0, 0), alvo = boneco(0xb07a4a, 4, Math.PI);
  EFEITO.monta(cena, new THREE.Vector3(0, 0.9, 4));

  let t = 0, toca = true, lento = false, noite = false, olho = 'livre', giro = 2.3, alto = 0.45, longe = 8, antes = performance.now();
  const aperta = (b, v) => b.setAttribute('aria-pressed', v);
  $('#toca').onclick = e => aperta(e.target, toca = !toca);
  $('#lento').onclick = e => aperta(e.target, lento = !lento);
  $('#noite').onclick = e => aperta(e.target, noite = !noite);
  document.querySelectorAll('[data-cam]').forEach(b => b.onclick = () => { olho = b.dataset.cam; document.querySelectorAll('[data-cam]').forEach(o => aperta(o, o === b)); });
  $('#linha').max = EFEITO.fim;
  $('#linha').oninput = e => { t = +e.target.value; aperta($('#toca'), toca = false); };
  canvas.onpointermove = e => { if (e.buttons) { giro -= e.movementX * 0.01; alto = Math.min(1.4, Math.max(0.05, alto + e.movementY * 0.01)); } };
  canvas.onwheel = e => { e.preventDefault(); longe = Math.min(40, Math.max(2, longe + e.deltaY * 0.01)); };
  // previa.html?t=14&cam=tras&noite: para num instante (pra tirar print e comparar com o jogo)
  const q = new URLSearchParams(location.search);
  if (q.has('t')) { t = +q.get('t'); aperta($('#toca'), toca = false); }
  if (q.has('cam')) document.querySelector(`[data-cam="${q.get('cam')}"]`).click();
  if (q.has('noite')) $('#noite').click();

  function quadro(agora) {
    const dt = Math.min(0.1, (agora - antes) / 1000); antes = agora;
    if (toca) t = (t + dt * 20 * (lento ? 0.25 : 1)) % EFEITO.fim;
    const w = canvas.clientWidth, h = canvas.clientHeight;
    gl.setPixelRatio(Math.min(2, devicePixelRatio)); gl.setSize(w, h, false); cam.aspect = w / h; cam.updateProjectionMatrix();
    cena.background = new THREE.Color(noite ? 0x0a0e1a : 0x79a6ff);
    sol.intensity = noite ? 0.15 : 1.6; ceu.intensity = noite ? 0.45 : 1.4;
    if (olho === 'livre') { cam.position.set(Math.sin(giro) * Math.cos(alto) * longe, 1 + Math.sin(alto) * longe, 2 + Math.cos(giro) * Math.cos(alto) * longe); cam.lookAt(0, 1, 2); }
    if (olho === 'tras') { cam.position.set(-0.6, 2, -4); cam.lookAt(-0.3, 1.5, 6); }
    if (olho === 'rosto') { cam.position.set(0, 1.62, 0.3); cam.lookAt(0, 1.3, 6); }
    if (olho === 'alvo') { cam.position.set(0, 1.62, 3.7); cam.lookAt(0, 1.4, 0); }
    eu.visible = olho !== 'rosto'; alvo.visible = olho !== 'alvo';
    for (const e of EFEITO.eventos) if (e.tipo === 'tremor' && t >= e.t && t < e.t + e.vida) {
      const f = e.forca * 0.06 * (1 - (t - e.t) / e.vida); cam.rotation.x += Math.sin(t * 7) * f; cam.rotation.z += Math.sin(t * 9.3) * f;
    }
    EFEITO.desenha(t);
    gl.render(cena, cam);
    $('#linha').value = t;
    const ja = EFEITO.eventos.filter(e => t >= e.t).map(e => e.tipo);
    $('#tempo').textContent = `tick ${t.toFixed(1)} (${(t / 20).toFixed(2).replace('.', ',')} s)` + (ja.length ? ' · já aconteceu: ' + ja.join(', ') : '');
    requestAnimationFrame(quadro);
  }
  requestAnimationFrame(quadro);
})();
