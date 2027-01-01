# Animação de golpe

## Primeiro a folha de poses

Antes de qualquer movimento, desenhar as poses principais e mostrar. Golpe simples tem 4 a 6, combo tem até 12. Só depois vem o movimento entre elas. A ferramenta está em [`ferramentas/folha-de-poses`](../ferramentas/folha-de-poses), com o passo a passo no README de lá.

1. Escrever os momentos com o tick de cada um. O golpe cai no tick em que o efeito sai no código.
2. Golpe forte: arma pro lado contrário, **segura**, bate, passa um pouco do ponto, **segura o impacto**.
3. O pé que apoia fica fixo no chão.
4. Quadril e peito saem antes, o braço bate no tick certo.
5. A mão livre sempre faz alguma coisa.
6. Quem apanha reage.

## Números

| O quê | Quanto |
|---|---|
| Poses no total | 3 a 6, paradas entre uma e outra |
| Passagem entre poses | 1 a 3 ticks |
| O golpe | 1 tick, 120 graus ou mais |
| Passar do ponto | 6 a 10 graus, assenta em 2 ticks |
| Segurar o impacto | 5 a 8 ticks |
| Volta | 6 ticks |
| Carga | chega na pose em 2 a 4 ticks e fica parada |

- O primeiro tick já é o preparo.
- A cabeça olha pra frente. O tronco gira, ela não.
- Braço que aponta vai reto: x 90, y 0, z 0.
- Personagem calmo mexe pouco. Lutador usa o corpo todo.

## O arquivo

`assets/poderes/animations/<golpe>.json`, tocado com `Fx.animation(quem, "<golpe>")`:

```json
{
  "length": 0.7,
  "animations": [
    { "bone": "Right Arm", "target": "rotation", "keyframes": [
      { "timestamp": 0.0,  "target": [-25, 0, 10], "interpolation": "linear" },
      { "timestamp": 0.05, "target": [96, 0, 0],   "interpolation": "linear" }
    ] }
  ]
}
```

- `length` e `timestamp` em segundos (um tick é 0,05). Rotação em graus, posição em pixels (16 por bloco).
- `target`: `rotation`, `position` ou `scale`. `interpolation`: `linear` ou `catmullrom`.
- Ossos: `Head`, `Body`, `Right Arm`, `Left Arm`, `Right Leg`, `Left Leg`. `Corpo` mexe o jogador inteiro a partir do quadril. `Item` gira o que está na mão direita.

Sinais, pra não errar:

| Movimento | Sinal |
|---|---|
| Braço ou perna pra frente | x + |
| Braço direito abrindo pro lado | z + (esquerdo: z -) |
| Braço pra cima | x 170 a 180 |
| `Body` e `Corpo` inclinando pra frente | x - |
| Ombro direito pra frente | y + |
| Cabeça pra cima | x + |

Campos opcionais do arquivo:

| Campo | Faz |
|---|---|
| `"soltar": s` | golpe segurado: o tempo para aqui até a tecla ser solta |
| `"segueMira": true` | cabeça e corpo seguem a mira |
| `"livre": s` | a partir daqui, andar corta o resto |
| `"pernasLivres": true` | as pernas andam por baixo do golpe |

## Lista antes de mostrar

- [ ] O golpe cai no mesmo tick do efeito?
- [ ] Nenhum pé escorrega, nenhum braço atravessa o corpo?
- [ ] Mais de 8 poses? Simplificar.
- [ ] Vi em velocidade normal e 4x mais lento?
