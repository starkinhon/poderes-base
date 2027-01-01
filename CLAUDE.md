# Poderes: como trabalhar aqui

Mod NeoForge 1.21.1, Java 21. Base de combate e movimentação pra poderes originais, aqui dentro ou em addons.

## Antes de começar

- Addon ou poder novo: ler `docs/ADDON.md`. O modelo é `exemplo-addon/`.
- Qualquer efeito: ler `docs/EFEITOS.md` inteiro.
- Qualquer animação: ler `docs/ANIMACAO.md`.
- Código e testes: `docs/PADROES-E-TESTES.md`.

## Regras

1. **Prévia antes do mod.** Efeito novo começa em `ferramentas/previa-de-efeito` (golpe comum) ou `ferramentas/previa-de-efeito-grande` (ult): copiar a pasta, mudar só o `efeito.js`. Animação nova começa em `ferramentas/folha-de-poses`. Mostrar e esperar a aprovação antes de portar.
2. **O jogo sai igual à prévia.** No port, repetir as contas do `efeito.js` e conferir cada evento da linha do tempo. Comparar print do jogo e da prévia no mesmo tick.
3. **Nada repetido.** Nenhum efeito com pedaços copiados, nem o efeito de outro poder com outra cor.
4. **Poderes originais.** Nada de personagem, arte, som ou código de outra obra ou de outro mod.
5. **Visual e equilíbrio em mudanças separadas.**
6. **Não mudar os valores dos tiers** (`padrao.tiers.json`) sem o dono pedir.
7. **Testar no jogo** antes de dizer que está pronto, e dizer o que não foi testado.
8. Explicar em português simples. Quem pede pode não programar.

## Comandos

```
./gradlew build                      # base
./gradlew runClient                  # jogo
./gradlew runClient -Pteste=tudo     # roteiro automático (com runServer aberto)
./gradlew -p exemplo-addon build     # addon de exemplo (jar da base em exemplo-addon/libs)
```

## Onde mexer

- Poder novo: `Powers.register`. Golpe: `Ability`. Dano e alcance: `combat/Combat`. Etapas do golpe: `Tasks.move`.
- Efeito novo: `FxPieces.register(tipo, desenho)` ou `FxWorld.add(WorldFx)`. Ult e efeito grande: `Palco.registra` com uma classe que estende `Ato`.
- Números, efeitos e sons do golpe: `data/poderes/souls_skills/<golpe>.json`.
- Animação: `assets/poderes/animations/<golpe>.json`.
