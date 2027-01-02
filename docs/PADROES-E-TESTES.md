# Padrões e testes

## Código

- **O servidor decide, o cliente desenha.** Dano, alvo, recarga e bloco quebrado ficam no servidor. Efeito, câmera e animação ficam no cliente. Nunca usar classe de `client` no código comum.
- **Número que se ajusta vai pro JSON** do golpe, não pro Java.
- **O dano sai do `Combat`.** Ele já conta tier, defesa e parry. Chamar o `hurt` do Minecraft direto pula tudo isso.
- **Golpe com etapas usa `Tasks.move`.** Assim ele para sozinho quando o dono é atordoado ou morre.
- **Quebrar bloco só depois de `BlockRules.canBreak`.** O dono do mundo pode desligar.
- **Quem usa o golpe é um `LivingEntity`**, não um jogador. O mesmo golpe serve pra um chefe.
- **Golpe que pode não sair devolve `false`**, e nada é gasto.
- Comentário curto, só quando o motivo não é óbvio. Não deixar código comentado.
- Texto que aparece na tela vai no `pt_br.json` e no `en_us.json`.
- Nada de arquivo, som, modelo ou código de outro mod.

## Git

- Um assunto por branch e por pull request.
- A mensagem diz o que muda pra quem joga.
- No pull request: o que mudou, como foi testado e **o que não foi testado**.

## Testar

Compilar não é testar. Todo golpe precisa ser usado no jogo.

**Na mão.** `./gradlew runClient`, mundo plano, `/summon poderes:dummy` (mostra o dano na cabeça), `/summon poderes:dummy_attacker` (bate de volta, serve pra defesa e parry) e `/poderes semrecarga true`.

**Sozinho.** `src/dev/.../Roteiro.java` aperta teclas por tick, escreve no log e tira prints. Ele não entra no jar.

1. Abrir o servidor uma vez com `./gradlew runServer`. Em `run/server`, aceitar o `eula.txt` e pôr no `server.properties`: `online-mode=false` e `level-type=minecraft\:flat`.
2. Dar permissão de operador ao jogador `Dev` (`op Dev` no servidor).
3. Com o servidor aberto: `./gradlew runClient -Pteste=tudo`, ou `-Pteste=595` pra começar naquele tick.
4. Os prints saem em `run/client/screenshots`, e as linhas do log começam com `ROTEIRO]`.

Testar contra um servidor separado acha erro que o mundo de um jogador esconde.

### LAN com internet ruim

`ferramentas/lan/rede_ruim.py` fica entre o convidado e o mundo e atrasa, oscila e perde pacotes. No `souls-end`, `-Pmundo=<mundo> -Plan` abre um mundo na LAN sozinho, `-Pporta=25566` manda o convidado pela rede ruim e `-Pmede=<pasta>` anota o tempo de cada tick e em que instante cada golpe está na tela: o ideal é andar um tick por vez, sem pulo. `runServer -Poficina=<personagem>` conta quanto cada golpe demora pra ficar montado.

Um golpe não lê a hora do mundo pra se desenhar: o servidor acerta essa hora a cada segundo e, com a ligação ruim, ela pula. Cada golpe tem o relógio dele (`Teatro.Ato.anda`).

### Muitos jogadores, sem amigo nenhum

`runServer -Pbots=<arquivo>` põe jogadores de mentira no servidor (`/bot entra`, `luta`, `usa`, `junto`, `conta`; src/dev/Bots): dá pra testar 5v1, grupo e golpe de equipe sozinho. `ferramentas/lan/alvos.py` usa cada golpe em cinco alvos e diz quantos levaram dano. `runServer -Poficina=varia` monta todo golpe com de nenhum a oito envolvidos, e só fala dos que não montaram.

### As armas como item

`Arma.java`. O Vanguarda ganha o escudo e o Clarão o machado, no primeiro lugar da barra; o que estava lá vai pra um lugar vazio.

- Golpe que usa a arma: se ela não está na mão, a barra pula pra ela sozinha.
- F leva o escudo pra mão esquerda e ele fica lá; agachado + F traz de volta. Os golpes dele funcionam nas duas mãos.
- Escudo emprestado: agachado + botão direito em alguém do grupo, ou jogar no chão (só o grupo pega; em 12 s volta). Agachado + qualquer golpe chama de volta. Quem pegou morreu, saiu do jogo ou do grupo: volta sozinho.
- Sem o escudo, o Vanguarda só usa o C, que vira corrida de ombro. Os outros quatro dependem dele do começo ao fim.
- Defender com o escudo na mão (tecla de defender ou botão direito): a barra gasta 35% e passa 40% do dano que passaria. Vale pra quem estiver com ele.
- O machado grande nunca é emprestado; quem troca de mão é o mini machado.
- Cada arma tem um número; só vale o último entregue. Cópia ou arma velha some quando alguém pega nela, então não tem como ficar com duas nem perder de vez.
- Nunca duas ao mesmo tempo: a arma da cena some da mão quando o corpo volta pra pessoa (par `solta`), e o item some enquanto a da cena ainda voa (`estado.armaFora`, `Teatro.armaFora`, modelo `escudo_voando`).
- Os modelos saem de `node souls-end/ferramentas/armas.js`, do mesmo desenho das prévias.
- Teste com bots: `/bot empresta`, `joga`, `dobra`, `bau`, `guarda`, `armas`.

### O mini machado

`Mini.java` (regras), `GolpesMini.java` (golpes) e `cliente/TeclaMini.java` (teclas).

- H (Clarão): chama o mini do céu, na mão esquerda. Com ele na mão de um aliado, puxa de volta. Shift+H devolve pro céu.
- Dar: segurar o botão esquerdo olhando pra alguém do grupo, a até 24 blocos. Conta onde o botão desceu: em cima do aliado é entrega e não sai soco; em qualquer outro lugar é o combo de sempre.
- Fica com quem recebeu até o Clarão puxar. Volta sozinho se um dos dois morrer, sair do jogo ou do grupo, ou se o dono trocar de personagem. Jogado no chão ou guardado no baú, volta pra mão.
- TAB troca entre as técnicas da pessoa e as do mini (Z rajada, X salto, C lançamento). No Fim, toque troca e segurar abre a roda dos kits roubados. As recargas de cada lado são guardadas.
- O Vanguarda fica com o escudo na esquerda e o mini na direita, e só assim tem Shift+Z (joga os dois) e Shift+X (machadada no escudo).
- Cada um com o mini vira o poder `mini_<personagem>`. Quem pergunta "é o Fim?" usa `Estoque.ehFim`, que conta esse também.
- Ícones e fotos dos golpes dele saíram do jogo: no roteiro, `limpo` esconde a tela e `foto` tira.
- Teste com bots: `/bot mini <nome> <0 chama, 1 devolve, 2 entrega, 3 troca> [pra quem]`.

### Shift+V do Fim

`Casca.java` e `Recusa.java`. Normal é a Casca Partida, a explosão evasiva: sai atordoado, congelado ou agarrado. Com 5% de vida ou menos a mesma tecla é a Recusar a Morte; depois de usada, volta a ser a Casca. A Recusa continua saindo sozinha no golpe que mataria.

- Quem segurava o Fim tem o golpe cortado inteiro (`Ato.segura`), senão os socos que faltavam ainda doíam.
- Quem acabou de escapar não é agarrado (`Regras.perto`).
- Golpe de fuga não pode aparecer atrasado: a conta pesada que dá sempre o mesmo resultado passa por `THREE.guarda` nos ajustes e é feita uma vez só.

### Modo chefe

`/soulsend chefe <jogador> [vidas]` (operador) liga o modo chefe em quem vai lutar sozinho: a vida é multiplicada (3 vezes se não disser quantas), golpe fraco não trava, depois de um atordoamento forte vêm 6 segundos sem outro, o empurrão é pela metade e alguns golpes saem mesmo atordoado (no Fim, Shift+Z e Shift+C). `/soulsend chefe <jogador> desliga` volta ao normal. O dano e o tier não mudam. Pelo código é `Chefe.liga(jogador, vidas)`. Pra testar: `/bot trava <nome> <ticks>` e depois `/bot usa`, que diz se o golpe saiu.

### Os seis lutando sozinhos

`/soulsend luta caotico [tier]` põe os seis brigando cada um por si. `/soulsend luta normal [tier] [vidas]` põe os cinco em equipe contra o Fim, que entra dois tiers acima e com a vida em dobro. `/soulsend luta para` tira todos. Um por vez: o ovo de cada um (aba de ovos) ou `/summon soulsend:<fim, clarao, vanguarda, mestre, trapaceiro, dama>`; `/soulsend modo caotico|normal` diz como eles se tratam. Um jogador com um dos seis fica do lado do personagem dele; no criativo ninguém bate nele.

- `Lutador` é o corpo, com as regras de um jogador (vida por tier, recarga, carga da ult). `Cabeca` é o laço: ver, fugir, escolher o golpe, andar. `Jogadas` é o jeito de cada um: a nota de cada golpe, de onde ele luta e como se defende. `Perigo` é a tabela dos golpes que dá pra ver chegando. `Time` é o modo, a luta pronta e o que o time combina.
- Golpe novo ou com outra hora: acertar a nota em `Jogadas` e a linha em `Perigo`.
- Personalidade: `Humor` muda o jeito de lutar (o Vanguarda se enfurece quando um aliado cai, o Fim brinca quando está ganhando), `Voz` cuida dos gestos e das falas, e `cliente/Balao` desenha a frase. `/soulsend personalidade liga|desliga` vale pros três e fica salvo no mundo; desligada, eles só lutam.
- Frase nova: o texto em `soulsend.fala.<quem>.<momento>.<número>` no lang e a quantidade em `Voz.FRASES`. Se alguém responde, a linha em `Voz.RESPONDE` e o texto com `.resposta`. Gesto: mudar em `ferramentas/folha-de-poses/gestos.js` e rodar `gestos_json.js`; a duração fica em `Voz.DURA`. Pra conferir em foto, `/gesto <gesto> <frase>` no jogo de desenvolvimento.
- `runServer "-Pringue=normal,normal,caotico"` faz lutas inteiras sem ninguém, umas 20 vezes mais rápido, e diz no log quem ganhou e o que cada um fez. Mexeu num número, rodar umas cinco de cada.

### Contador de efeito

Com `-Pmede=<pasta>`, o jogo conta em cada quadro quantas peças de cada golpe deviam estar na tela e quantas foram pra placa de vídeo (`efeitos.csv`), e fecha com um `resumo.csv`: montagem, FPS, pior quadro e atraso dos sons de cada golpe. `node ferramentas/tradutor/contagem.js compara` põe isso ao lado da contagem da prévia. Roteiros prontos pro PC em `ferramentas/lan/pc`. `-Pfrio` mede como na primeira vez que o jogo abre naquele PC: a placa não acha nada pronto.

### Lista

- [ ] Acertou, errou, acertou dois alvos.
- [ ] Alvo defendendo e dando parry.
- [ ] Interrompido no meio, e dono morto no meio.
- [ ] Encostado na parede, no ar e dentro d'água.
- [ ] Tier baixo contra tier alto.
- [ ] Quebra de blocos desligada.
- [ ] Servidor dedicado.
- [ ] Dois jogadores: o outro vê o efeito e a animação?

Com o mini na mão, os golpes do próprio Clarão mostram os dois machados: `Clarao.doMini` manda `mini = 1` e a cena põe o mini na mão esquerda. Número que o jogo manda (`THREE.par`) e que a montagem usa tem que ser lido no topo do arquivo, numa constante: dentro da montagem ele já não vale.

Vários golpes ao mesmo tempo dividem o escuro do lugar (`Teatro.divideEscuro`): o mais escuro fica com quase tudo, e a tela não vai a preto. Golpe novo não precisa fazer nada.
