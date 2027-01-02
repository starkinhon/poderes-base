
// ---- a porta do jogo ---- (ferramentas/tradutor/palco-jogo.js)
export const PSA = { uW: { value: [0, 1, 2, 3].map(() => new T.Vector4()) }, uWm: { value: [0, 1, 2, 3].map(() => new T.Vector4()) }, uFlash: { value: new T.Vector4() }, uImpC: { value: new T.Vector4() }, uBlur: { value: 0 }, uVin: { value: new T.Vector4() } };
const VU = () => ({ uVS: { value: new T.Vector4(0, 0, 0, 10) }, uPiso: { value: -24 } });
PADRAO = {}; for (const k in U) { const x = U[k].value; PADRAO[k] = x && x.clone && !x.isTexture ? x.clone() : x; }
const volta = () => { for (const k in PADRAO) { const x = PADRAO[k]; if (x && x.clone && !x.isTexture) U[k].value.copy(x); else U[k].value = x; } };
export const Palco = {
  // o começo de um golpe: pot = força (2 na forma), sem malha nem textura de gente (o jogo desenha os jogadores dele)
  monta(n, pot, fundo) {
    cena = new T.Scene(); cam = cam || new T.PerspectiveCamera(70, 16 / 9, .08, 1200); volta(); tAlt = { image: { data: M.hT0 } };
    if (n.modo) n.modo(st.modo || 0); if (n.pot) n.pot(pot); G = n; st.golpe = n.id; st.t = 0; cenaG = new T.Group(); cena.add(cenaG);
    fases = [{ v: M.V, t: M.hT }, ...(fundo ? n.depois(M) : [])]; alts = fases.map(w => M.alturas(w.v));
    dono = gente(null, n.braco || 4, true); inim = gente(null, n.rival.braco || 4); vol = { u: { ...VU(), ...(n.volU || {}) }, liga: false };
    U.uFog.value.set(...(n.fog || [100, 158])); n.monta(P); return n.FIM; },
  // um instante: devolve o que o golpe disse dele (fase e frente do chão, altura, giro)
  quadro(t, hit, noite, dx, dy, dz) {
    const th = hit < 0 ? -1 : t - hit, e = { t, hit: hit < 0 ? null : hit, th, tc: hit < 0 ? t : Math.min(t, hit), corta: th < 0 ? 1 : 1 - su(th / .45), cc: th < 0 ? 1 : 1 - su(th / 1.3) };
    st.t = t; st.hit = e.hit; vol.liga = false; limpaTela(); U.uNoite.value = PADRAO.uNoite = noite; U.uT.value = t; U.uCam.value.copy(cam.position); e.cp = cam.position; dono.g.visible = inim.g.visible = true;
    G.estado(t, e, P); tAlt.image.data = alts[(e.frente || 0) > (G.sombraEm || 40) ? Math.min((e.fase || 0) + 1, alts.length - 1) : Math.min(e.fase || 0, alts.length - 1)];
    G.quadro(t, e, P); return e; },
  camera(t, e, k) { return G.camera(t, e, k, P); }, contra(t, e) { return G.contra(t, e, P); }, tremor(t, e) { return G.tremor(t, e, cam.position); },
  get cena() { return cena; }, get vol() { return vol; }, get cam() { return cam; }, get fases() { return fases; }, get dono() { return dono; }, get inim() { return inim; }, U, PSA, golpes: Golpes, st
};
