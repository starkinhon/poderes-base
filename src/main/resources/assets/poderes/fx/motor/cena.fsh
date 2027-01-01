// O mundo, aceso pelas luzes dos golpes. Aqui a âncora é a própria câmera.
uniform sampler2D uCena, uProf;
uniform vec4 uLuzP[8], uLuzC[8], uEscuroP;
uniform float uLuzes, uEscuro;
in vec2 vT;
out vec4 o;
vec3 em(vec2 q) { return ponto(q, texture(uProf, q).r); }
vec3 perto(vec3 a, vec3 v, vec3 b) { vec3 x = v - a, y = b - v; return dot(x, x) < dot(y, y) ? x : y; }
void main() {
  vec3 c = texture(uCena, vT).rgb;
  float d = texture(uProf, vT).r;
  vec3 v = em(vT), luz = vec3(0.);
  bool ceu = d >= .99999;
  if (!ceu && uLuzes > .5) {
    vec2 e = 1. / uTela;
    vec3 n = cross(perto(em(vT - vec2(e.x, 0.)), v, em(vT + vec2(e.x, 0.))), perto(em(vT - vec2(0., e.y)), v, em(vT + vec2(0., e.y))));
    float l = length(n);
    n = l < 1e-9 ? vec3(0.) : dot(n, v) > 0. ? -n / l : n / l;
    for (int i = 0; i < 8; i++) {
      if (float(i) >= uLuzes) break;
      vec3 q = uLuzP[i].xyz - v;
      float r = length(q), cai = clamp(1. - r / uLuzP[i].w, 0., 1.);
      luz += uLuzC[i].rgb * uLuzC[i].a * cai * cai * (.3 + .7 * max(dot(n, q / max(r, 1e-3)), 0.));
    }
  }
  float k = uEscuro * (ceu ? 1. : 1. - smoothstep(uEscuroP.w * .5, uEscuroP.w, length(v - uEscuroP.xyz)));
  // a cor do bloco sem a noite; o piso deixa luz vermelha aparecer em grama verde
  vec3 bloco = min(c / mix(.35, 1., uDia), vec3(1.)) * .85 + .1;
  o = vec4(c * (1. - k) + bloco * luz, 1.);
}
