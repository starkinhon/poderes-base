// A onda rente ao chão. uOnda: raio agora; o quadrado tem 2 x uAte de lado.
uniform highp sampler3D uN3;
uniform vec3 uCentro;
uniform float uOnda, uSome;
in vec3 vP, vN;
in vec2 vT;
out vec4 o;
void main() {
  vec2 q = vP.xz - uCentro.xz;
  float r = length(q), a = atan(q.y, q.x);
  float f = texture(uN3, vec3(cos(a), sin(a), uT * .25) * .45).r, g = texture(uN3, vec3(q * .13, uT * .2)).g;
  float d = r - uOnda - (f - .5) * 1.1, frente = exp(-d * d * 9.), rabo = smoothstep(-3.2, 0., d) * step(d, 0.) * smoothstep(.45, .8, g);
  float h = (frente * (.5 + f) + rabo * .5) * uSome;
  o = vec4(rampa(h, vec3(0.), vec3(.10, .55, 1.2), vec3(1.7, 2.2, 2.6)) * h, 0.);
}
