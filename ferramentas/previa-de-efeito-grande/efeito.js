// O EFEITO. É só este arquivo, e a pasta de shaders dele, que muda de um golpe pro outro. Tempo em segundos desde o
// começo, medida em blocos a partir do ponto onde o golpe nasceu. No jogo: exemplo-addon, Estrela.java, na mesma ordem.
const EFEITO = {
  pasta: '../../exemplo-addon/src/main/resources/assets/exemploaddon/fx/estrela/',
  shaders: ['vol', 'caco', 'onda', 'miolo'],
  fim: 3,
  alvo: 9, // a quantos blocos de quem usa o golpe nasce
  eventos: [{ t: 0, tipo: 'nasce' }, { t: 1.1, tipo: 'estoura' }, { t: 1.1, tipo: 'tremor', forca: .9, vida: .6 }],

  nasce(palco) {
    const s = sorte(77), a = [], b = [];
    for (let i = 0; i < 46; i++) {
      const y = s.entre(-.35, 1), g = s.entre(0, 6.2832), r = Math.sqrt(Math.max(0, 1 - y * y)), grande = s.f() * s.f();
      a.push(Math.cos(g) * r, y, Math.sin(g) * r, s.f());
      b.push(s.entre(.05, .14) + grande * .12, s.entre(.12, .3) + grande * .5, s.entre(.04, .12) + grande * .1, s.entre(4, 11));
    }
    this.cacos = palco.malha(Forma.lasca(), a, b);
    this.chao = palco.malha(Forma.chao());
    this.miolo = palco.malha(Forma.quadro());
    this.centro = [0, 3, 0];
  },

  quadro(t) {
    const ESTOURA = 1.1, carga = suave(t / ESTOURA), depois = Math.max(0, t - ESTOURA);
    this.est = prende(depois / (this.fim - ESTOURA));
    this.some = 1 - suave(depois / 1.1);
    const clarao = depois > 0 ? Math.exp(-depois * 7) : 0;
    this.luzMiolo = depois > 0 ? clarao * 2.2 : carga * (1 + .12 * Math.sin(t * 31));
    Object.assign(this.v, { uCentro: this.centro, uCarga: carga, uEst: this.est, uDepois: depois, uVivo: 1 });
    this.volume = true; this.passos = this.est > 0 ? 44 : 36;
    this.bola = this.centro; this.raio = this.est > 0 ? 8 : 4;
    this.brilho = .35;
    this.escuro = depois > 0 ? .45 * (1 - suave(depois / .9)) : .45 * carga; this.escuroAte = 60;
    this.luz(this.centro, .25, .65, 1.15, depois > 0 ? .9 * (1 - suave(depois / 1.6)) + clarao * 1.4 : .8 * carga, depois > 0 ? 22 : 13);
  },

  solidos() { this.desenha('caco', this.cacos, 'SOLIDA'); },

  energia() {
    const ATE = 11;
    if (this.est > 0 && this.some > 0) this.desenha('onda', this.chao, 'SOMA', { uLugar: M.lugar(0, .06, 0, ATE, 1, ATE), uOnda: ATE * .9 * freia(this.est * 1.7, 3), uSome: this.some });
    if (this.luzMiolo > .01) this.desenha('miolo', this.miolo, 'SOMA', { uTam: this.est > 0 ? 7 : 1.2 + 1.6 * this.luzMiolo, uLuzM: this.luzMiolo });
  },
};
