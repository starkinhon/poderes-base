# Folha de poses

Primeiro a folha com as poses principais, depois o movimento entre elas. As regras estão em [docs/ANIMACAO.md](../../docs/ANIMACAO.md).

Precisa de Python 3, Node e `npm install three@0.160.0` na pasta do golpe.

1. `python3 ferramentas/folha-de-poses/preparar.py <pasta> [skin.png]` cria a pasta do golpe, com dois cortes de espada de exemplo. Sem skin, o boneco sai cinza.
2. Editar `<pasta>/site/combo.js`. Cada linha é um momento, com `t` em ticks do jogo. As que têm `nome` entram na folha.
3. Dentro da pasta, `node conferir.js` aponta pé escorregando, perna solta, espada dentro do corpo e giro brusco. Giro alto no tick do golpe é de propósito.
4. `site/index.html` é a prévia 3D: abrir no navegador.
5. Miniaturas da folha (opcional): `pip install bpy pillow` e depois `node exporta.js && python folha_blender.py && python3 monta.py`. Sem isso a prévia funciona, só sem as imagens das poses. Ainda não testado neste projeto com o boneco cinza.
6. Aprovado: `node ferramentas/folha-de-poses/para_json.js <pasta>/site/combo.js <golpe> [saida.json] --parado` gera a animação do mod. Rodar com `NODE_PATH=<pasta>/node_modules`.

O `para_json.js` não grava o giro da arma na mão (osso `Item`): esse canal é feito à mão.
