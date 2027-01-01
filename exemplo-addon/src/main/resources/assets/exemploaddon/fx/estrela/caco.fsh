uniform vec3 uCentro;
uniform float uEst, uCarga;
in vec3 vN, vP;
in vec2 vT;
out vec4 o;
void main() {
  vec3 n = normalize(vN), l = normalize(uCentro - vP), v = normalize(uCam - vP);
  float quente = uEst > 0. ? 1. - smoothstep(.1, .8, uEst) : uCarga;
  float borda = 1. - smoothstep(0., .1, min(min(vT.x, vT.y), 1. - vT.x - vT.y));
  vec3 c = mix(vec3(.05, .09, .20), vec3(.16, .34, .70), .25 + .75 * max(dot(n, l), 0.));
  c += vec3(.5, .8, 1.) * pow(max(dot(reflect(-l, n), v), 0.), 24.);
  o = vec4(c + vec3(.35, 1.1, 1.7) * borda * (.25 + quente), 1.);
}
