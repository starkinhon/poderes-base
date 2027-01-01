uniform float uLuzM;
in vec2 vT;
out vec4 o;
void main() {
  float r = length(vT), a = atan(vT.y, vT.x);
  float raios = pot(max(0., 1. - r), 2.) * (.35 + .65 * pot(abs(sin(a * 3. + sin(a * 5. + uT * 2.) * .7 + uT)), 6.));
  float h = exp(-r * r * 60.) * 1.6 + exp(-r * r * 9.) * .45 * smoothstep(1., .6, r) + raios * .35;
  o = vec4(rampa(h, vec3(0., .05, .3), vec3(.2, .7, 1.4), vec3(3.)) * h * uLuzM, 0.);
}
