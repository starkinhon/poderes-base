// Passa todos os gestos (gestos.js) pras animações do mod. O three é o do README.
const fs = require('fs'), path = require('path'), { GESTOS } = require('./gestos.js'), { converte } = require('./para_json.js');
const saida = path.join(__dirname, '../../souls-end/src/main/resources/assets/poderes/animations');
for (const g of GESTOS) {
  // o passo do Fim é o corpo dele que anda (Voz.para); a cabeça é a do gesto, e não a da mira
  const j = converte(g.POSES, g.FIM, g.id === 'encara', 1, g.junto); delete j.segueMira; j.corpoReto = true;
  fs.writeFileSync(path.join(saida, 'gesto.' + g.id + '.json'), JSON.stringify(j) + '\n'); console.log(g.id);
}
