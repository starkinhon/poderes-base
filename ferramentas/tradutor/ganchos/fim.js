// o que a prévia do Fim faz em volta de todo golpe dele: as runas, brasas e calor do corpo, e a luz que cada runa aberta joga
Ganchos.monta = n => Mistica.monta(P, n);
Ganchos.antes = () => { Fim.todas.length = 0; };
// depois que quem usou volta a mandar no próprio corpo, as runas dos braços da cena se desfazem: ele já não está mais ali
const larga = (t, n) => { const s = THREE.par('solta', 1e9); if (s > 1e8) return; if (!n._corpo) n._corpo = n.semCorpo || (() => false); n.semCorpo = x => x >= s + .1 || n._corpo(x); };
Ganchos.depois = (t, e, n) => { larga(t, n); Mistica.quadro(t, e, P, n); Fim.luz(P.U); };
