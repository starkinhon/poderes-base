// Gerado por roubo.py: o que a página do roubo faz em volta de cada golpe de Trapaceiro na mão do Fim.
const { su } = P, FLA = 0, DELE = {"z": {"ceu": 0.35, "efeitos": [], "semCorpo": [-9, 99]}, "x": {"efeitos": [["runa", "mR", 0.3, 0.75, 0.75], ["runa", "mR", 2.6, 0.8, 0.75], ["fer", "alvo", 3.89, 2]]}, "c": {"efeitos": [["runa", "pe", 3.35, 1.3, 2.1], ["fer", "pe", 3.42, 1.4], ["fer", "pe", 4.36, 2]]}, "v": {"efeitos": [["fer", "pe", 2, 2], ["fer", "alvo", 2.64, 1.2], ["fer", "alvo", 6.62, 1.4]]}, "b": {"ceu": 0.35, "efeitos": [], "semCorpo": [-9, 99]}};
Ganchos.monta = g => { const t = DELE[g.id] || {}; g.skin = 'fim'; if (t.junta) g.junta = t.junta; if (t.larga != null) g.larga = t.larga; if (t.semCorpo) g.semCorpo = x => x >= t.semCorpo[0] && x < t.semCorpo[1]; if (t.acende) g.acende = t.acende;
  const q0 = g._q || g.quadro; g._q = q0; g.quadro = q0; const Te = t.efeitos ? new Tempero(P, g, t.efeitos) : null, no = t.ceu ?? .78;
  g.quadro = (tt, e, P_) => { const r = q0.call(g, tt, e, P_), U = P_.U, d = U.uDes.value; Fim.lugar(U); U.uDes.value = d; const am = su(tt / .7) * (1 - su((tt - g.FIM + .9) / .9)) * (e.corta ?? 1); U.uDark.value = Math.max(U.uDark.value, no * am); if (FLA && g.ceuU && g.ceuU.uFla) { const x = g.ceuU.uFla.value; x.x = Math.max(x.x, no * 1.15 * am); } if (Te) Te.em(tt, e, P_); return r; };
  Mistica.monta(P, g); };
Ganchos.antes = () => { Fim.todas.length = 0; };
const larga = (t, n) => { const s = THREE.par('solta', 1e9); if (s > 1e8) return; if (!n._corpo) n._corpo = n.semCorpo || (() => false); n.semCorpo = x => x >= s + .1 || n._corpo(x); };
Ganchos.depois = (t, e, n) => { larga(t, n); Mistica.quadro(t, e, P, n); Fim.luz(P.U); };
