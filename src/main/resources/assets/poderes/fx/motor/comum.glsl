// Vai na frente de todo shader de fx/, no jogo e na prévia. Posição sempre em blocos, a partir da âncora do golpe.
uniform mat4 viewMatrix, projectionMatrix, uIP, uIV;
uniform vec3 uCam, uOrigem, uRumo;   // câmera, começo e direção do golpe
uniform vec2 uTela;
uniform float uT, uDia;              // segundos desde o começo; 1 = dia, 0 = noite

float pot(float a, float b) { return pow(max(abs(a), 1e-7), b); }
float sorte(float n) { return fract(sin(n * 127.1) * 43758.5453); }

// O ponto do mundo em um lugar da tela (q de 0 a 1) com esta profundidade
vec3 ponto(vec2 q, float d) { vec4 p = uIP * vec4(vec3(q, d) * 2. - 1., 1.); return (uIV * vec4(p.xyz / p.w, 1.)).xyz; }

// Onde um raio entra e sai de uma bola (y < x: não passa nela)
vec2 bola(vec3 o, vec3 d, vec3 c, float r) { vec3 q = o - c; float b = dot(q, d), k = b * b - dot(q, q) + r * r; if (k < 0.) return vec2(1., 0.); k = sqrt(k); return vec2(max(-b - k, 0.), -b + k); }

// Cor por energia: h 0 = fundo, 0,5 = cor, 1 = miolo que estoura em brilho
vec3 rampa(float h, vec3 escura, vec3 cor, vec3 miolo) { vec3 k = mix(escura, cor, smoothstep(.05, .5, h)); return mix(k, miolo, smoothstep(.5, 1., h)); }
