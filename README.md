# Poderes (nome provisório)

Mod de Minecraft **1.21.1** (NeoForge 21.1.264, Java 21) com o combate e a movimentação prontos pra receber poderes originais. Ainda não traz nenhum poder: eles entram aqui dentro ou em **addons**, que são mods separados feitos em cima deste.

Créditos: Stark e Claude. Todos os direitos reservados.

## Por onde começar

| Quero | Ler |
|---|---|
| Fazer um addon com um poder | [docs/ADDON.md](docs/ADDON.md) |
| Criar um efeito, da prévia ao jogo (o port) | [docs/EFEITOS.md](docs/EFEITOS.md) |
| Animar um golpe | [docs/ANIMACAO.md](docs/ANIMACAO.md) |
| Padrões de código e como testar | [docs/PADROES-E-TESTES.md](docs/PADROES-E-TESTES.md) |
| Trabalhar com o Claude neste projeto | [CLAUDE.md](CLAUDE.md) (ele lê sozinho) |

O caminho de todo golpe é o mesmo: **ideia → prévia do efeito e folha de poses → aprovação → código → teste no jogo**.

## O que já existe

- Combo de socos, Forte (segura e solta), Barragem, Dash Attack, defesa, parry, quebra de guarda, agarrão e arremesso.
- Dash, esquiva, pulo duplo, super pulo, teleporte até o alvo.
- Estamina, atordoamento, câmera de combate, bonecos de treino.
- Tiers de 0 a 10: vida, força, armadura e resistência de cada um em `data/poderes/souls_skills/padrao.tiers.json`.

## O que ainda não existe

- Poderes, e a tela com os ícones e as recargas deles.
- Voo, espadas, disputa entre dois golpes, correr na parede.
- Um motor de efeitos grandes (volumes, luz nos blocos, cenas com várias camadas). Dá pra fazer efeitos com as peças de [docs/EFEITOS.md](docs/EFEITOS.md) e com shader próprio, mas as ults maiores pedem esse motor.

## Compilar e abrir

Precisa do Java 21. No Windows, trocar `./gradlew` por `gradlew`.

```
./gradlew build        # o jar sai em build/libs
./gradlew runClient    # abre o jogo com o mod
```

## Teclas

| Tecla | Faz |
|---|---|
| K | Liga e desliga o modo de combate |
| Clique | Combo |
| R / G | Troca / usa o ataque base (Investida, Forte, Barragem) |
| F | Defende; no tempo certo é parry |
| Alt esquerdo | Dash |
| Ctrl duas vezes | Teleporte até o alvo |
| Z X C V B | Golpes do poder (V é a ultimate) |

## Comandos (precisa de permissão de operador)

| Comando | Faz |
|---|---|
| `/poderes escolher <poder\|nenhum> [jogador]` | Dá um poder |
| `/poderes tier <0 a 10>` | Muda o tier (0 é o mais forte) |
| `/poderes semrecarga <true\|false>` | Liga o teste sem recarga |

## Pastas

```
src/main/java/.../combat     regras de luta: dano, alcance, atordoar, empurrar, blocos
src/main/java/.../power      poderes, golpes, recargas e tiers
src/main/java/.../movement   dash, esquiva, pulos, teleporte
src/main/java/.../client     teclas, câmera, barras, animação
src/main/java/.../client/fx  desenho dos efeitos
src/main/resources/data/poderes/souls_skills     números, efeitos e sons de cada golpe
src/main/resources/assets/poderes/animations     animações
src/dev                      roteiro que joga sozinho (não entra no jar)
exemplo-addon                um addon pronto pra copiar
ferramentas                  prévia de efeito e folha de poses
```
