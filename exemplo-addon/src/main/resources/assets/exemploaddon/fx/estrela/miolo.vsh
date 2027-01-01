// Luz sem forma: o único pedaço que vira pra câmera. Chega um pouco mais perto dela, sem mudar de tamanho na tela,
// senão uma parede logo atrás corta a luz em linha reta.
in vec3 position;
uniform vec3 uCentro;
uniform float uTam;
out vec2 vT;
void main() { vT = position.xy; vec4 p = viewMatrix * vec4(uCentro, 1.); p.xy += position.xy * uTam; p.xyz *= 1. - min(.5, 2.5 / max(length(p.xyz), .1)); gl_Position = projectionMatrix * p; }
