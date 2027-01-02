
// ---- a porta do jogo ---- (ferramentas/tradutor/palco-jogo.js)
export const PSA = { uW: { value: [0, 1, 2, 3].map(() => new T.Vector4()) }, uWm: { value: [0, 1, 2, 3].map(() => new T.Vector4()) }, uFlash: { value: new T.Vector4() }, uImpC: { value: new T.Vector4() }, uBlur: { value: 0 }, uVin: { value: new T.Vector4() } };
const VU = () => ({ uVS: { value: new T.Vector4(0, 0, 0, 10) }, uPiso: { value: -24 } });
PADRAO = {}; for (const k in U) { const x = U[k].value; PADRAO[k] = x && x.clone && !x.isTexture ? x.clone() : x; }
const volta = () => { for (const k in PADRAO) { const x = PADRAO[k]; if (x && x.clone && !x.isTexture) U[k].value.copy(x); else U[k].value = x; } };
// o que um personagem faz em volta de todo golpe dele (ganchos/<personagem>.js)
export const Ganchos = { monta: null, antes: null, depois: null };
// O chão e o céu do jogo. O golpe pinta por cima do que o Minecraft já desenhou: a cor do bloco vem da tela (uCena), o lugar vem da
// profundidade (uProf), e o céu limpo da prévia é o céu de verdade daquela hora. Aqui dentro o mundo está girado (o golpe sempre
// anda pra +z), então todo desenho em pixel ou bloco passa por quad(), que usa a grade do mundo de verdade.
const GRADE = `uniform vec2 uGiro,uLonge; uniform vec3 uDesl; uniform float uDia,uGanho;
vec3 praM(vec3 v){ return vec3(v.x*uGiro.y+v.z*uGiro.x,v.y,-v.x*uGiro.x+v.z*uGiro.y); } vec3 praL(vec3 v){ return vec3(v.x*uGiro.y-v.z*uGiro.x,v.y,v.x*uGiro.x+v.z*uGiro.y); }
vec3 quad(vec3 p,float k,vec3 n){ return praL((floor((praM(p)+uDesl)*k+praM(n))+.5)/k-uDesl); }
`;
const TELA_J = `in vec2 vT; uniform sampler2D uCena,uProf; uniform usampler2D uTirado; uniform mat4 uIP,uIV; uniform float uNuvem; uniform vec4 uCorpo[16]; uniform int uCorpos;
vec3 gCena; vec3 lugar(ivec2 p, float z){ vec4 a=uIP*vec4((vec2(p)+.5)/vec2(textureSize(uProf,0))*2.-1.,z*2.-1.,1.); return (uIV*vec4(a.xyz/a.w,1.)).xyz; }
// a nuvem do jogo conta como céu
bool nada(vec3 w, float z){ if(z>=1.) return true; float d=length(w-uCam), fo=.05+d*d*8e-6; if(w.y<uNuvem-fo||w.y>uNuvem+4.6+fo) return false; vec2 m=(w.xz-uMapa.xy)/uMapa.w; return m.x<0.||m.y<0.||m.x>1.||m.y>1.||texture(uAlt,m).r<w.y-1.5; }
// pra onde a face olha, pelos vizinhos da mesma superfície (o mais perto de cada lado), pras beiradas ficarem limpas
vec3 facede(ivec2 p, vec3 w, float z){ ivec2 T=textureSize(uProf,0)-1; float a=texelFetch(uProf,max(p-ivec2(1,0),ivec2(0)),0).r, b=texelFetch(uProf,min(p+ivec2(1,0),T),0).r, c=texelFetch(uProf,max(p-ivec2(0,1),ivec2(0)),0).r, d=texelFetch(uProf,min(p+ivec2(0,1),T),0).r;
 vec3 x=abs(a-z)<abs(b-z)?w-lugar(p-ivec2(1,0),a):lugar(p+ivec2(1,0),b)-w, y=abs(c-z)<abs(d-z)?w-lugar(p-ivec2(0,1),c):lugar(p+ivec2(0,1),d)-w; vec3 n=normalize(cross(x,y)); if(dot(n,w-uCam)>0.) n=-n; vec3 m=praM(n), q=abs(m); if(q.x>.96) m=vec3(sign(m.x),0.,0.); else if(q.y>.96) m=vec3(0.,sign(m.y),0.); else if(q.z>.96) m=vec3(0.,0.,sign(m.z)); return praL(m); }
`;
const troca1 = (s, a, b) => { const q = s.replace(a, b); if (q === s) throw new Error('o shader do chão mudou: ' + a); return q; };
const naGrade = s => s.replace(/\(floor\((\w+)(\.xz)?\*(\d+)\.(?:([+-])(n|vN)(?:\.xz)?\*\.5)?\)\+\.5\)\/\d+\./g, (x, v, xz, k, s, n) => `quad(${v},${k}.,${s ? (s === '-' ? '-' : '') + n + '*.5' : 'vec3(0.)'})${xz || ''}`).replace(/floor\(vW\*(\d+)\.\)\/\d+\./g, 'quad(vW,$1.,-vN*.5)').replaceAll('floor(vW-vN*.5)+.5', 'quad(vW,1.,-vN*.5)');
const chaoJ = () => { let s = GRADE + naGrade(Fx.MUNDO_F);
  s = troca1(s, /in vec3 vUv,vW,vN; in float vA,vM;/, TELA_J + 'vec3 vUv=vec3(0.),vW,vN; float vA=1.,vM=0.,gDep=0.,gCorpo=0.;'); s = s.replaceAll('uDepois>.5', 'gDep>.5');
  s = troca1(s, /uniform sampler2DArray uTx;/, ''); s = troca1(s, 'int l=int(vUv.z+.5);', 'int l=-9;'); s = troca1(s, 'vec3 t=texture(uTx,vec3(vUv.xy,float(l))).rgb; float face=vN.y>.5?1.:vN.y<-.5?.52:abs(vN.z)>.5?.8:.64;', 'vec3 t=gCena; float face=1.;');
  s = troca1(s, 'void main(){ vec3 bl=', `void main(){ ivec2 px=ivec2(gl_FragCoord.xy); float pz=texelFetch(uProf,px,0).r; vW=lugar(px,pz); if(nada(vW,pz)) discard; gCena=texelFetch(uCena,px,0).rgb; vN=facede(px,vW,pz); vW+=vN*.002; { ivec3 q=ivec3(floor(vec3(vW.x-uMapa.x,vW.y-uMapa.z,vW.z-uMapa.y)+vN*.5)); q.y+=${M.H}; if(q.x>=0&&q.z>=0&&q.x<int(uMapa.w)&&q.z<int(uMapa.w)&&q.y>=0&&q.y<${M.H}&&(texelFetch(uTirado,q.xz,0)[q.y>>5]>>uint(q.y&31)&1u)==1u){ gDep=1.; vA=3.; } } for(int i=0;i<uCorpos;i++){ vec3 q=vW-uCorpo[i].xyz; if(q.y>-.02&&q.y<uCorpo[i].w+.45&&length(q.xz)<.95&&!(q.y<.06&&vN.y>.9)) gCorpo=1.; } vec3 bl=`);
  s = troca1(s, 'vA>1.5?vA-2.:vA,1.)+vaza;', 'vA>1.5?vA-2.:vA,gCorpo>.5?.25:1.)+vaza; if(gCorpo>.5){ o=vec4(neblina(c,vW,.25),1.); return; }');
  // o que o Minecraft desenhou já está escuro de noite: a luz ambiente do golpe só escurece o dia, e a luz dele enxerga a cor do bloco
  s = troca1(s, 'vec3 amb=mix(mix(vec3(1.),LUAR,uNoite),uAmb*mix(1.,.55,uNoite),uDark);', 'vec3 amb=mix(vec3(1.),uAmb,uDark*mix(.35,1.,uDia));'); s = troca1(s, 'max(uDes*uDark,.35*uNoite)', 'uDes*uDark'); s = troca1(s, 'vec3 c=base*face*ao*amb;', 'vec3 c=base*face*ao*amb; base=min(base*uGanho,vec3(1.))*.94+.03;');
  s = troca1(s, /float d=length\(wp-uCam\); float f=ss\(uFog\.x,uFog\.y,d\);/, 'float d=length(wp-uCam); float f=ss(uLonge.x,uLonge.y,length(wp.xz-uCam.xz))*uDark;'); s = troca1(s, 'mix(mix(uFogD,vec3(.045,.06,.12),uNoite),uFogE*mix(1.,.6,uNoite),uDark)', 'uFogE*mix(1.,.6,uNoite)');
  return s.replace('float uLado,uDepois,', 'float uLado,').replace('if(vM>.5){ if(uLado', 'if(false){ if(uLado'); };
const ceuJ = n => { let s = GRADE + Fx.ceu(n.ceu, n.ceuD || ''); s = troca1(s, 'in vec3 vD; out vec4 o;', TELA_J.replace('uniform sampler2D uCena', 'uniform vec4 uMapaQ; uniform sampler2D uCena') + 'vec3 vD; out vec4 o;').replace('uniform vec4 uMapaQ; ', '');
  s = troca1(s, /vec3 azul\(vec3 d\)\{[^\n]*\n/, 'vec3 azul(vec3 d){ return gCena; }\n'); s = troca1(s, /float bloco\(vec2 c\)\{[^\n]*\n/, 'float bloco(vec2 c){ return 0.; }\n'); s = troca1(s, /float solQ\(vec3 d\)\{[^\n]*\n/, 'float solQ(vec3 d){ return 0.; }\n');
  return troca1(s, 'void main(){ vec3 d=normalize(vD);', 'void main(){ ivec2 px=ivec2(gl_FragCoord.xy); float pz=texelFetch(uProf,px,0).r; vec3 onde=lugar(px,pz); if(!nada(onde,pz)) discard; gCena=texelFetch(uCena,px,0).rgb; vD=lugar(px,1.)-uCam; vec3 d=normalize(vD);'); };
const passe = f => new T.ShaderMaterial({ ...Fx.firme({ vertexShader: Fx.TELA_V, fragmentShader: f }), uniforms: {} });
const passes = n => ({ chao: mat({ vertexShader: Fx.TELA_V, fragmentShader: chaoJ() }), ceu: mat({ vertexShader: Fx.TELA_V, fragmentShader: ceuJ(n), uniforms: n.ceuU || {} }), vol: n.vol ? mat({ vertexShader: Fx.TELA_V, fragmentShader: Fx[n.volCru ? 'volumeCru' : 'volume'](n.vol), uniforms: vol.u }) : null,
  mist: passe(Fx.MIST), desce: passe(Fx.DESCE), sobe: passe(Fx.SOBE), sai: passe(Fx.SAI), copia: Fx.COPIA ? passe(Fx.COPIA) : null });

// até onde a frente do golpe já chegou (o resto de mostra() da prévia era trocar pedaços do cenário, que aqui é o jogo)
const mostraJ = (i, frente) => { const meio = frente > 0 && frente < 900 && i + 1 < fases.length; if (frente >= 900) i = Math.min(i + 1, fases.length - 1); U.uFrente.value = meio ? frente : frente >= 900 ? 999 : -1;
  const h = alts[meio && frente > (G.sombraEm || 40) ? i + 1 : Math.min(i, alts.length - 1)]; if (tAlt.image.data !== h) { tAlt.image.data = h; tAlt.needsUpdate = true; } };
const instante = (t, hit) => { const th = hit < 0 ? -1 : t - hit; return { t, hit: hit < 0 ? null : hit, th, tc: hit < 0 ? t : Math.min(t, hit), corta: th < 0 ? 1 : 1 - su(th / .45), cc: th < 0 ? 1 : 1 - su(th / 1.3) }; };
export const Palco = {
  // o começo de um golpe: pot = força (2 na forma), sem malha nem textura de gente (o jogo desenha os jogadores dele)
  monta(n, pot, fundo) {
    cena = new T.Scene(); cam = cam || new T.PerspectiveCamera(70, 16 / 9, .08, 1200); U.uMapa.value.set(M.OX, M.OZ, M.H + M.OY, M.W); PADRAO.uMapa.copy(U.uMapa.value); tAlt = new T.DataTexture(M.hT0, M.W, M.D, T.RedFormat, T.FloatType); tAlt.magFilter = tAlt.minFilter = T.NearestFilter; U.uAlt.value = PADRAO.uAlt = tAlt; volta();
    if (n.modo) n.modo(st.modo || 0); if (n.pot) n.pot(pot); G = n; st.golpe = n.id; st.t = 0; cenaG = new T.Group(); cena.add(cenaG);
    fases = [{ v: M.V, t: M.hT }, ...(fundo ? n.depois(M) : [])]; alts = fases.map(w => M.alturas(w.v));
    dono = gente(st.pele || null, st.braco || n.braco || 4, true); inim = gente(st.peleR || null, st.bracoR || n.rival.braco || 4); vol = { u: { ...VU(), ...(n.volU || {}) }, liga: false };
    U.uFog.value.set(...(n.fog || [100, 158])); n.monta(P); if (Ganchos.monta) Ganchos.monta(n); return n.FIM; },
  // os desenhos de tela inteira deste golpe: o chão, o céu, o volume e a saída
  passes() { return passes(G); },
  // um instante: devolve o que o golpe disse dele (fase e frente do chão, altura, giro)
  quadro(t, hit, noite, dx, dy, dz) {
    const e = instante(t, hit), th = e.th;
    st.t = t; st.hit = e.hit; vol.liga = false; limpaTela(); U.uNoite.value = PADRAO.uNoite = noite; U.uT.value = t; U.uCam.value.copy(cam.position); e.cp = cam.position; dono.g.visible = inim.g.visible = true;
    G.estado(t, e, P); mostraJ(e.fase || 0, e.frente || 0);
    dono.m.uniforms.uVida.value = dono.m.uniforms.uPedra.value = 0; if (th >= 0) { pose(dono, Boneco.solve(pDor, th * 20)); poe(dono, 0, e.gy || 0, 0, e.yaw || 0); }
    if (Ganchos.antes) Ganchos.antes(); G.quadro(t, e, P); if (Ganchos.depois) Ganchos.depois(t, e, G); return e; },
  camera(t, e, k) { return G.camera(t, e, k, P); },
  // a câmera pronta: p de onde, q pra onde, fov, e o quanto treme (k = quanto o golpe manda nela; cena = a câmera de cinema, nos que têm)
  lente(t, hit, k, cinema) { const e = instante(t, hit), th = e.th; st.t = t; st.hit = e.hit; G.estado(t, e, P); const filme = cinema && G.cine ? G.cine(t, e, P) : null, c = filme || ombro(G.camera(t, e, k * (th >= 0 ? 1 - lento(th / .6) : 1), P), st);
    return { p: c.p, q: c.q, fov: c.fov, cinema: !!filme, a: Math.max(G.tremor(t, e, c.p), th >= 0 ? .16 * Math.exp(-th * 6) : 0) }; },
  contra(t, e) { return G.contra(t, e, P); }, tremor(t, e) { return G.tremor(t, e, cam.position); },
  get golpe() { return G; }, get cena() { return cena; }, get vol() { return vol; }, get cam() { return cam; }, get fases() { return fases; }, get dono() { return dono; }, get inim() { return inim; }, U, PSA, golpes: Golpes, st
};
