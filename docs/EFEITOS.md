# Efeitos: da ideia ao jogo

## O fluxo

1. **Motivo.** Uma frase dizendo o que esse poder é e o que só ele tem.
2. **Linha do tempo.** Cada evento com o tick: preparo, soltura, voo, acerto, resto.
3. **Prévia.** Uma página que mostra o efeito num chão de blocos, com dois bonecos. Ver [`ferramentas/previa-de-efeito`](../ferramentas/previa-de-efeito).
4. **Aprovação.** O dono do projeto vê a prévia. Visual que não foi aprovado não entra no mod.
5. **Port.** O Java repete a prévia quadro a quadro.
6. **Comparação.** Print do jogo e da prévia no mesmo tick, lado a lado.

Mudança de dano, alcance ou recarga não entra junto com mudança de visual.

## A prévia

Abrir `ferramentas/previa-de-efeito/index.html` no navegador (precisa de internet, por causa do three.js). Pra um golpe novo, copiar a pasta e mudar só o `efeito.js`. O `palco.js` é o cenário, igual pra todos.

- Tempo em ticks e medida em blocos, como no jogo.
- Tudo sai do tempo. Nada fica guardado de um quadro pro outro, e sorteio usa semente fixa. É isso que deixa o Java repetir igual.
- Olhar de dia, de noite, de trás, em primeira pessoa e por quem apanha. A página tem um botão pra cada.
- `index.html?t=14&cam=tras` abre parado no tick 14, pra comparar com o print do jogo.

O exemplo é a mesma onda do addon de exemplo. Comparar `efeito.js` com `ExemploCliente.java` mostra o que é um port: as mesmas contas, na mesma ordem, com os mesmos números.

A prévia engana em algumas coisas: céu claro, grama escura, névoa, bioma que muda a cor e o corpo do jogador na frente da câmera. Por isso o teste no jogo não é opcional.

## O port

**Com peças prontas.** Basta o JSON do golpe:

| tipo | O que é | Campos principais |
|---|---|---|
| `clarao` | estouro de luz | `tamanho`, `quantidade` (raios), `cor`, `cor2` |
| `anel` | anel de choque atravessado no golpe | `raio`, `tamanho` (grossura), `cor` |
| `estrela` | raios finos saindo de um ponto | `comprimento`, `quantidade`, `tamanho`, `cor` |
| `faiscas` | faíscas jogadas | `quantidade`, `velocidade`, `comprimento`, `cor`, `cor2` |
| `distorcao` | onda que entorta a imagem | `raio`, `forca`, `velocidade`, `modo` |
| `tremor` | câmera treme | `forca` |
| `flash` | clarão na tela | `cor`, `forca` |
| `impactFrame` | quadros de mangá | `sequencia`, `ticksPorQuadro` |
| `blurRadial`, `fov`, `vinheta` | tela | `forca` |

Todos aceitam `momento`, `inicio`, `vidaTicks`, `alcance` (até que distância se vê), `altura` e `deslocamento`.

**Com uma peça sua.** Registrar um `tipo` novo no cliente:

```java
FxPieces.register("gelo.lasca", (e, at, dir, age, t, seed) -> {
    // at: posição, já relativa à câmera. age: ticks de vida, suave. t: de 0 a 1. seed: pro sorteio.
});
```

O que usar dentro:

| Classe | Serve pra |
|---|---|
| `FxDraw` | formas planas no mundo: `ribbon`, `strip`, `disk`, `billboard`, com a forma feita no shader (`RING`, `BEAM`, `STREAK`, `FIRE`...) |
| `KiMesh` | malhas 3D entortadas por ruído: explosão, feixe, aura |
| `FxWorld.hash`, `FxWorld.sphere` | sorteio que dá sempre o mesmo resultado |

O último argumento de `FxDraw` (`glow`) soma luz quando é `true` e cobre o fundo quando é `false`. Coisa escura precisa de `false`.

**Um efeito que vive por conta própria** (um golpe com várias peças, que anda) implementa `FxWorld.WorldFx` e entra com `FxWorld.add`. Enquanto `active()` for verdade, ele é desenhado.

**Com shader próprio.** O shader fica no addon (`assets/<seu id>/shaders/core`) e é registrado no `RegisterShadersEvent`, como em qualquer mod NeoForge. Validar antes com `glslangValidator`: um shader quebrado some sem avisar quem joga.

### Efeito grande (ult)

Pra explosão, domo, fumaça em volume, feixe que ilumina o chão. O motor é `client/fx/palco`, e o exemplo completo é o X do addon de exemplo ([`Estrela.java`](../exemplo-addon/src/main/java/com/exemplo/addon/Estrela.java)).

A prévia e o jogo abrem **os mesmos arquivos de shader**. Só as contas são escritas duas vezes: no `efeito.js` e no `Ato`.

1. Copiar `ferramentas/previa-de-efeito-grande` e mudar só o `efeito.js`. Os shaders já ficam na pasta do addon: `assets/<seu id>/fx/<golpe>/`.
2. Abrir a página por um servidor, porque ela lê os shaders do projeto. Na raiz: `python3 -m http.server`, e no navegador `http://localhost:8000/ferramentas/previa-de-efeito-grande/`. Aqui o tempo é em segundos: `?t=1.3&cam=tras&noite`.
3. Aprovado, escrever a classe que estende `Ato`, com as mesmas contas na mesma ordem.
4. Registrar no cliente: `Palco.registra("gelo.nevasca", "nasce", ResourceLocation.fromNamespaceAndPath("<seu id>", "<golpe>"), Nevasca::new)`. O efeito começa quando o servidor manda o momento `nasce` daquele golpe.

Não precisa registrar shader: todo `.fsh` da pasta é achado sozinho, e F3+T recarrega sem fechar o jogo.

| Arquivo | O que é |
|---|---|
| `vol.fsh` | o volume: fumaça, fogo, plasma. Recebe `uProf`, `uN3` (ruído 3D), `uBola` e `uPassos`, e entrega `vec4(cor, 1 - T)` |
| `nome.fsh` | como pintar uma malha. Entrega cor pronta |
| `nome.vsh` | opcional, quando a malha se entorta ou há várias cópias. Sem ele, vale a matriz `uLugar` |

Todo shader já começa com `motor/comum.glsl`: câmera, tempo (`uT`), dia (`uDia`), `ponto`, `bola`, `pot`, `sorte` e `rampa`. Não escrever `#version`.

| No `Ato` | Serve pra |
|---|---|
| `nasce()` | sortear as peças, uma vez (`Sorte`, com semente, dá o mesmo que `sorte()` na prévia) |
| `quadro()` | as contas do instante `t`: `v.set(...)` pros shaders, `volume`, `bola`, `raio`, `passos`, `brilho`, `escuro`, `luz(...)` |
| `solidos()` | pedra, gelo: `desenha(nome, malha, Modo.SOLIDA, null)` |
| `energia()` | luz e camadas: `Modo.SOMA`, `COBRE`, `FUNDO`, `FRENTE` |
| `momento(nome, pos, dir, ticks)` | o servidor avisou outra etapa do mesmo golpe (acerto, por exemplo) |
| `vivo(segundos)` | de 1 a 0 depois que o golpe foi interrompido; multiplicar em tudo |
| `livra()` | soltar as malhas |

As malhas estão em `Malha`: `quadro`, `chao`, `esfera`, `tubo`, `lasca` e `grade`. Várias peças diferentes saem de uma só com `copias(a, b, c)`.

**Reserva.** Com shaderpack no modo simples, com a qualidade em 0 ou com um shader quebrado, o efeito grande não aparece. Por isso o JSON do golpe leva também uma versão simples, com `"reserva": true` em cada linha. Ela só aparece quando o grande não pode. O que vale nos dois casos (tremor, distorção) fica sem `reserva`.

**Shader quebrado** só apaga os efeitos da própria pasta. O erro vai pro log com o nome do arquivo (`The effect shader ... failed`).

**Peso.** Manter `bola` justa no volume, porque só esse pedaço da tela é calculado. De 30 a 50 passos bastam.

### Conferir o port

Copiar a lista de eventos da prévia e marcar um por um: clarão, anel, pausa do acerto, tremor, curva do voo, resto no chão. O erro mais comum é esquecer um, e o golpe fica com cara de malfeito mesmo com o desenho certo.

## Estilo

1. **Nada repetido.** Cada efeito é uma forma pensada. Se há muitas lascas ou brasas, cada uma tem forma, tamanho, vida e caminho próprios.
2. **No mundo, não na tela.** Corte, feixe, aura e explosão são objetos 3D. Só clarão e halo podem virar pra câmera.
3. **Cada poder tem o seu motivo.** Não reaproveitar o efeito de outro poder com a cor trocada.
4. **Brilha como energia.** Miolo quase branco, corpo na cor, borda mais forte e um halo em volta. Cor densa e opaca parece tinta.
5. **Nasce rápido e freia**: `1 - (1-t)³`. **Morre rasgando**, esfriando ou murchando. Nunca some só ficando transparente.
6. **Tudo no mesmo tick.** Clarão, anel, pausa, tremor e som caem juntos no acerto.
7. **Distorção leve**, e nunca em cima de quem apanha.
8. **Chão quebra com os blocos do lugar.** Sem rachadura desenhada nem pedra falsa.
9. **Nada de partícula comum do Minecraft** nos golpes, fora fogo e lava.
10. **Ninguém fica cego.** Quem luta precisa continuar vendo o adversário.
11. **Golpe comum não muda o céu.** Isso fica pra ultimate.
12. Impact frame só em golpe grande e raro, e só no acerto.

### Por matéria

| Matéria | Funciona | Não funciona |
|---|---|---|
| Fogo | rasga, esfria até vermelho escuro, deixa chama baixa e brasa | sumir de uma vez |
| Feixe | miolo branco, corpo transparente com veios, halo largo | cor chapada |
| Corte | lâmina fina, pontas em agulha | tubo, contorno preto |
| Fumaça | pouca, em bolos redondos que murcham | esconder a luta |
| Raio | grosso, com galhos, muda de forma a cada poucos quadros | linha neon reta |
| Linha de velocidade | longa, fina e branca | curta e colorida |

### Poder original sem cair no genérico

1. Escolher uma matéria ou fenômeno e estudar como nasce, se move, quebra e acaba.
2. Dar uma regra visual que vale em todos os golpes.
3. Decidir o que é só dele: um jeito de acertar, um jeito de sumir, uma marca que fica.
4. Duas cores e um branco. A terceira só na ultimate.
5. Olhar a silhueta em preto: dá pra saber de quem é o golpe?

## Erros conhecidos

| Sintoma | Causa | Conserto |
|---|---|---|
| Luz cortada em linha reta perto de parede | quadro virado pra câmera entrando na parede | chegar ele perto da câmera sem mudar o tamanho na tela (`miolo.vsh` do exemplo) |
| Efeito some sem erro | shader não compilou, ou tipo desconhecido (procurar `Unknown effect` no log) | validar o shader, conferir o nome |
| Branco estourado de dia | luz só somada em céu claro | cobrir um pouco o fundo |
| Vermelho vira marrom na grama | luz somada em verde escuro | o mesmo |
| Contorno preto pontilhado na NVIDIA | `fwidth` depois do `discard` | derivada antes, `max(fwidth(x), 1e-4)` |
| Quadrados pretos | `pow` de número negativo, divisão por zero | `max(abs(x), 1e-7)` |
| Feixe vira disco de ponta | tubo visto pelo eixo | apagar pelo ângulo |
| Ruído pula pra trás | `t * velocidade(t)` | somar a fase a cada quadro |
| Anel no chão some | altura dentro do bloco | subir um palmo |
| Golpe acerta duas vezes | olha se o alvo está no ar | guardar que já acertou |
| Empurrão não acontece | a pausa do acerto come a velocidade | empurrar depois da pausa |

## Lista antes de dizer pronto

- [ ] A prévia foi aprovada?
- [ ] Cada evento da prévia está no jogo?
- [ ] Procurei pedaço repetido no print e não achei?
- [ ] Parece objeto no mundo, de qualquer lado?
- [ ] Nasce de algum lugar e acaba bem?
- [ ] Dia, noite, grama, areia e neve?
- [ ] Primeira pessoa, de trás e por quem apanha?
- [ ] Golpe interrompido, dono morto, parede no caminho, quebra de blocos desligada?
- [ ] O que não foi testado está dito?
