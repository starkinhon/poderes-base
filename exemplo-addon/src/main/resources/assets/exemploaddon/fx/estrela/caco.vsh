// Um caco por cópia. iA: direção e sorte. iB: tamanho em cada eixo e velocidade.
in vec3 position, normal;
in vec2 uv;
in vec4 iA, iB;
uniform vec3 uCentro;
uniform float uCarga, uEst, uDepois, uVivo;
out vec3 vN, vP;
out vec2 vT;
mat3 gira(vec3 e, float a) { float c = cos(a), s = sin(a); vec3 k = e * (1. - c); return mat3(k.x * e.x + c, k.x * e.y + s * e.z, k.x * e.z - s * e.y, k.y * e.x - s * e.z, k.y * e.y + c, k.y * e.z + s * e.x, k.z * e.x + s * e.y, k.z * e.y - s * e.x, k.z * e.z + c); }
void main() {
  float a = iA.w, tam = uVivo;
  vec3 em;
  if (uEst <= 0.) {
    // cai em espiral pro miolo, cada um na sua vez
    float k = clamp(uCarga * 1.5 - a * .5, 0., 1.), r = mix(4.6 + a * 2., .5, k * k), g = a * 40. + k * k * 7.;
    em = vec3(cos(g) * r, iA.y * r * .45, sin(g) * r);
    tam *= smoothstep(0., .15, k) * (1. - .5 * k);
  } else {
    em = iA.xyz * iB.w * (1. - exp(-uDepois * 1.9)) + vec3(0., -2.6 * uDepois * uDepois, 0.);
    tam *= 1. - smoothstep(.55 + a * .3, 1., uEst);
  }
  mat3 m = gira(normalize(iA.zxy + .01), a * 9. + uT * (2. + a * 6.));
  vec3 p = uCentro + em + m * (position * iB.xyz * tam);
  vP = p; vN = m * normalize(normal / max(iB.xyz, vec3(.02))); vT = uv;
  gl_Position = projectionMatrix * viewMatrix * vec4(p, 1.);
}
