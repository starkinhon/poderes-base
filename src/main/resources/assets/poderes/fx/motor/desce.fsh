uniform sampler2D uA, uCena;
uniform vec2 uPx;
uniform float uPrimeiro;
in vec2 vT;
out vec4 o;
vec3 limpa(vec3 c) { return vec3(isnan(c.r) || isinf(c.r) ? 0. : c.r, isnan(c.g) || isinf(c.g) ? 0. : c.g, isnan(c.b) || isinf(c.b) ? 0. : c.b); }
void main() {
  vec3 c = vec3(0.), m = vec3(0.);
  for (int i = 0; i < 4; i++) {
    vec2 q = vT + vec2(i < 2 ? -1. : 1., i % 2 == 0 ? -1. : 1.) * uPx;
    c += limpa(texture(uA, q).rgb) * .25;
    m += texture(uCena, q).rgb * .25;
  }
  if (uPrimeiro > .5) {
    vec3 d = abs(c - m);
    c = min(c, vec3(4.)) * smoothstep(.02, .15, max(d.r, max(d.g, d.b)));
    c *= smoothstep(.75, 1.15, max(c.r, max(c.g, c.b)));
  }
  o = vec4(c, 1.);
}
