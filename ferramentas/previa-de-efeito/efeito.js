// O EFEITO. É só este arquivo que muda de um golpe pro outro. O exemplo é a "onda" do addon de exemplo.
// Tempo em ticks do jogo (20 = 1 s), medidas em blocos. Tudo sai do tempo: nada fica guardado de um quadro pro outro,
// e sorteio usa sempre a mesma semente. Assim o Java repete a página quadro a quadro.
const EFEITO = {
  fim: 40,          // quando a prévia recomeça
  eventos: [        // a linha do tempo: no port, conferir um por um
    { t: 10, tipo: 'acerto' },
    { t: 10, tipo: 'tremor', forca: 0.35, vida: 6 },
  ],

  // Cria as peças uma vez. alvo = meio do corpo de quem apanha.
  monta(cena, alvo) {
    const onda = new THREE.Mesh(new THREE.PlaneGeometry(2, 2), new THREE.ShaderMaterial({
      transparent: true, depthWrite: false, side: THREE.DoubleSide, blending: THREE.AdditiveBlending,
      uniforms: { uCor: { value: new THREE.Color(0x66ccff) }, uGrossura: { value: 0.1 }, uForca: { value: 1 } },
      vertexShader: `varying vec2 vP; void main() { vP = uv * 2.0 - 1.0; gl_Position = projectionMatrix * modelViewMatrix * vec4(position, 1.0); }`,
      // A mesma conta da forma RING do souls_vfx.fsh do jogo
      fragmentShader: `varying vec2 vP; uniform vec3 uCor; uniform float uGrossura, uForca;
        void main() {
          float r = length(vP), w = max(0.02, uGrossura * 0.5);
          float a = smoothstep(w, 0.0, abs(r - (1.0 - w)));
          gl_FragColor = vec4(uCor, a * uForca);
        }`,
    }));
    onda.rotation.x = -Math.PI / 2;
    onda.position.copy(alvo).y -= 0.8;
    cena.add(onda);
    this.onda = onda;
  },

  // Desenha o instante t. As contas são as de ExemploCliente.java.
  desenha(t) {
    const idade = t - 10, v = idade / 12; // nasce no tick 10 e vive 12
    this.onda.visible = v >= 0 && v < 1;
    if (!this.onda.visible) return;
    const abre = 1 - Math.pow(1 - v, 3), raio = 4 * abre, u = this.onda.material.uniforms;
    this.onda.scale.setScalar(Math.max(raio, 0.001));
    u.uGrossura.value = Math.min(1, Math.max(0.03, 0.5 / Math.max(0.5, raio * 2)));
    u.uForca.value = 1 - v;
  },
};
