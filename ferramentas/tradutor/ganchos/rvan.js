// Gerado por roubo.py: o que a página do roubo faz em volta de cada golpe de Vanguarda na mão do Fim.
const { su } = P, FLA = 0, DELE = {"z": {"efeitos": [["runa", "mR", 0.15, 0.65, 0.8], ["fer", "alvo", 1.0, 1.3], ["fer", "mR", 1.92, 0.6]]}, "x": {"efeitos": [["runa", "peito", 0.25, 2.2, 1.9, {"n": 8}], ["fer", "peito", 2.6, 3]]}, "c": {"efeitos": [["runa", "pe", 0.1, 0.8, 1.7], ["fer", "pe", 0.5, 1.8], ["fer", "pe", 1.02, 1.8]]}, "v": {"efeitos": [["runa", "pe", 0.05, 0.8, 1.7], ["fer", "alvo", 1.92, 0.8], ["fer", "alvo", 4.4, 1.1], ["fer", "alvo", 5.47, 2.4]]}, "b": {"efeitos": [["runa", "peito", 0.35, 1.25, 1.2, {"n": 8}]]}};
Ganchos.monta = g => { const t = DELE[g.id] || {}; g.skin = 'fim'; if (t.junta) g.junta = t.junta; if (t.larga != null) g.larga = t.larga; if (t.semCorpo) g.semCorpo = x => x >= t.semCorpo[0] && x < t.semCorpo[1]; if (t.acende) g.acende = t.acende;
  const q0 = g._q || g.quadro; g._q = q0; g.quadro = q0; const Te = t.efeitos ? new Tempero(P, g, t.efeitos) : null, no = t.ceu ?? .78;
  g.quadro = (tt, e, P_) => { const r = q0.call(g, tt, e, P_), U = P_.U, d = U.uDes.value; Fim.lugar(U); U.uDes.value = d; const am = su(tt / .7) * (1 - su((tt - g.FIM + .9) / .9)) * (e.corta ?? 1); U.uDark.value = Math.max(U.uDark.value, no * am); if (FLA && g.ceuU && g.ceuU.uFla) { const x = g.ceuU.uFla.value; x.x = Math.max(x.x, no * 1.15 * am); } if (Te) Te.em(tt, e, P_); return r; };
  Mistica.monta(P, g); };
Ganchos.antes = () => { Fim.todas.length = 0; };
const larga = (t, n) => { const s = THREE.par('solta', 1e9); if (s > 1e8) return; if (!n._corpo) n._corpo = n.semCorpo || (() => false); n.semCorpo = x => x >= s + .1 || n._corpo(x); };
Ganchos.depois = (t, e, n) => { larga(t, n); Mistica.quadro(t, e, P, n); Fim.luz(P.U); };
