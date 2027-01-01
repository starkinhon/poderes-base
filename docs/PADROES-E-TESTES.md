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

### Lista

- [ ] Acertou, errou, acertou dois alvos.
- [ ] Alvo defendendo e dando parry.
- [ ] Interrompido no meio, e dono morto no meio.
- [ ] Encostado na parede, no ar e dentro d'água.
- [ ] Tier baixo contra tier alto.
- [ ] Quebra de blocos desligada.
- [ ] Servidor dedicado.
- [ ] Dois jogadores: o outro vê o efeito e a animação?
