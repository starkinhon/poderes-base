// o que a prévia do Fim faz em volta de todo golpe dele: as runas, brasas e calor do corpo, e a luz que cada runa aberta joga
Ganchos.monta = n => Mistica.monta(P, n);
Ganchos.antes = () => { Fim.todas.length = 0; };
Ganchos.depois = (t, e, n) => { Mistica.quadro(t, e, P, n); Fim.luz(P.U); };
