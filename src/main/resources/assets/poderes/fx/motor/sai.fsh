// A imagem pronta: o brilho entra e o que passou de branco volta sem chapar. O mundo fica como estava.
uniform sampler2D uA, uB, uCena;
uniform float uBrilho;
in vec2 vT;
out vec4 o;
void main() {
  vec3 c = texture(uA, vT).rgb + texture(uB, vT).rgb * uBrilho, m = texture(uCena, vT).rgb;
  if (isnan(c.r + c.g + c.b) || isinf(c.r + c.g + c.b)) c = m;
  float j = clamp(max(m.r, max(m.g, m.b)), .82, .999), x = max(c.r, max(c.g, c.b));
  if (x > j) {
    float n = j + (1. - j) * (1. - exp(-(x - j) / .42));
    c = mix(c * n / x, vec3(n), smoothstep(1., 2.6, x) * .75);
  }
  o = vec4(c, 1.);
}
