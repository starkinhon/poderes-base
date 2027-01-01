# Como fazer um addon

Um addon é um mod separado que usa este como base. Quem joga coloca os dois jars na pasta `mods`.
A pasta [`exemplo-addon`](../exemplo-addon) é um addon completo, com um poder de um golpe só. O jeito mais fácil é copiar e trocar.

## 1. Preparar

1. Compilar a base: `./gradlew build`.
2. Copiar `build/libs/poderes-<versão>.jar` pra `exemplo-addon/libs/` (só um jar da base lá dentro).
3. Entrar na pasta `exemplo-addon` e compilar: `./gradlew build`. O jar sai em `exemplo-addon/build/libs`.
4. Abrir o jogo com os dois: `./gradlew runClient`. No mundo, com comandos ligados:

```
/poderes escolher exemplo
/summon poderes:dummy
```

Depois K pra entrar no combate e Z na frente do boneco.

## 2. Fazer o seu

Copiar a pasta `exemplo-addon` pra outro lugar e trocar:

| Onde | O quê |
|---|---|
| `settings.gradle`, `build.gradle` | nome, grupo e o `exemploaddon` de dentro de `mods { }` |
| `META-INF/neoforge.mods.toml` | id do mod, nome, autor |
| `@Mod("exemploaddon")` nas duas classes | o mesmo id do mod |
| pasta `com/exemplo/addon` | o seu pacote |
| `assets/exemploaddon/lang` | o seu id e os seus textos |

**Nome único.** Os arquivos de golpe e de animação de todos os addons caem no mesmo lugar. Comece todos com o nome do seu poder (`gelo.lanca`, `gelo.muralha`), senão um addon pode apagar o do outro. O mesmo vale pro id do poder e pro `tipo` de efeito.

## 3. As peças de um golpe

Um golpe chamado `gelo.lanca` tem até quatro partes:

| Parte | Arquivo |
|---|---|
| Regra (dano, alcance, recarga) | o seu código Java |
| Efeitos e sons | `data/poderes/souls_skills/gelo.lanca.json` |
| Animação | `assets/poderes/animations/gelo.lanca.json` |
| Nome na tela | `assets/<seu id>/lang/pt_br.json` e `en_us.json` |

As duas primeiras pastas têm `poderes` no caminho mesmo dentro do seu addon. É assim que a base encontra os arquivos.

### Registrar

```java
Powers.register(new Power("gelo", 0x88DDFF, 1.0f, List.of(
        new Ability(60, 0, Gelo::lanca),      // Z, 60 ticks (3 s) de recarga
        new Ability(160, 0, Gelo::muralha),   // X
        new Ability(240, 0, Gelo::prisao),    // C
        new Ability(0, 0, Gelo::ult),         // V: a ultimate, só sai com a barra cheia
        new Ability(200, 0, Gelo::passo))));   // B
```

O segundo número do `Ability` ainda não é usado: deixar 0. O terceiro valor do `Power` multiplica o soco. Uma segunda lista, opcional, dá os golpes com Shift na mesma ordem.
Textos: `power.poderes.gelo`, e `ability.poderes.gelo.0` a `.4` (5 a 9 são os do Shift).

### Regra

Roda só no servidor e recebe quem usou o golpe. Devolver `false` quer dizer que não aconteceu: nada é gasto.

| Preciso de | Usar |
|---|---|
| Quem está na frente | `Combat.inCone(quem, alcance, 0.6)` (quanto mais perto de 1, mais estreito) |
| Quem está em volta | `Combat.inRadius(level, centro, raio, dono)` |
| Quem está numa linha | `Combat.alongLine(level, inicio, fim, raio, dono)` |
| Quem está na mira | `Combat.raycastTarget(quem, alcance)` |
| Dar dano | `Combat.hurt(quem, alvo, dano)` (o tier já conta sozinho) |
| Empurrar | `Combat.push(alvo, direcao, forca, pra_cima)` |
| Atordoar | `Stun.apply(alvo, ticks)` (25 ticks ou mais interrompe o golpe do alvo) |
| Prender no lugar | `Freeze.hold(alvo, ticks)` |
| Fazer algo depois | `Tasks.later(ticks, () -> ...)` |
| Um golpe com etapas | `Tasks.move(quem, ocupado, idade -> { ...; return idade >= 40; })` |
| Saber se pode quebrar bloco | `BlockRules.canBreak(level)` e `BlockRules.keeps(bloco)` |
| Abrir cratera | `Ruin.bowl(...)` |
| Tocar a animação | `Fx.animation(quem, "gelo.lanca")` |
| Mostrar os efeitos | `Fx.effects(level, "gelo.lanca", false, "acerto", posicao, direcao)` |

`Tasks.move` roda uma vez por tick até devolver `true`. `ocupado` é por quantos ticks quem usou não pode começar outro golpe. Se ele for atordoado de verdade ou morrer, o golpe para sozinho. `Tasks.later` e `Tasks.add` **não** param: use pro que já foi lançado, como um projétil no ar.

### Efeitos e sons

```json
{
  "skill": "gelo.lanca",
  "nome": "Lança de Gelo",
  "vfx": [
    { "momento": "acerto", "tipo": "clarao", "tamanho": 1.4, "cor": "#88ddff", "vidaTicks": 7, "alcance": 48 },
    { "momento": "acerto", "tipo": "tremor", "forca": 0.35, "vidaTicks": 6, "alcance": 24 }
  ]
}
```

`momento` é um nome que você inventa e chama no `Fx.effects`. `inicio` atrasa em ticks.
Os tipos prontos, como criar um novo e como fazer um efeito grande de ult estão em [EFEITOS.md](EFEITOS.md). No addon de exemplo, o Z é um efeito simples e o X é um grande.

Som próprio: registrar o `SoundEvent` no addon, como em qualquer mod NeoForge, e tocar com `Fx.sound(level, posicao, som, volume, tom)`. Volume acima de 1 não fica mais alto, só chega mais longe.

### Coisas que só existem no cliente

Efeito novo, tela e tecla ficam numa classe separada com `@Mod(value = "...", dist = Dist.CLIENT)`, como `ExemploCliente`. Se o código do servidor tocar nelas, o servidor dedicado não abre.

## 4. Antes de dizer que está pronto

Passar pelas listas de [EFEITOS.md](EFEITOS.md) e [PADROES-E-TESTES.md](PADROES-E-TESTES.md).
