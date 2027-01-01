// O volume da Estrela: enquanto carrega, um disco de gás que gira e cai pro miolo; no estouro, uma casca que se rasga.
uniform sampler2D uProf;
uniform highp sampler3D uN3;
uniform vec4 uBola;
uniform vec3 uCentro;
uniform float uPassos, uCarga, uEst, uVivo;
in vec2 vT;
out vec4 o;

// quanto de energia há neste ponto
float campo(vec3 p) {
  vec3 q = p - uCentro;
  float r = length(q);
  if (uEst <= 0.) {
    // disco inclinado, em braços de espiral: perto do miolo gira mais rápido
    vec3 n = normalize(vec3(.35, 1., .2));
    float alto = dot(q, n), a = atan(q.z, q.x), gira = a * 2. + log(max(r, .2)) * 5. + uT * (3. + 5. * uCarga);
    vec3 f = texture(uN3, vec3(cos(gira), sin(gira), r * .8 + uT * .9) * .16 + q * .05).rgb;
    float braco = smoothstep(.1, 1., sin(gira) * .5 + .5 + (f.r - .5) * 1.6);
    float ate = mix(1.2, 3.6, uCarga);
    return uCarga * braco * exp(-alto * alto / (.02 + .03 * r)) * smoothstep(ate, ate * .35, r) * (.35 + .9 / (1. + r * 1.6));
  }
  // casca do estouro: cresce freando, e o limiar do ruído sobe até ela se abrir toda
  float R = uBola.w * .86 * (1. - pow(1. - uEst, 3.)), grossa = mix(1.4, 2.4, uEst);
  vec3 g = q / max(R, .5);
  float f = texture(uN3, g * .34 + vec3(0., -uT * .08, uT * .05)).r * .62 + texture(uN3, g * .9 - uT * .06).g * .28 + texture(uN3, q * .16).b * .2;
  float casca = smoothstep(grossa, 0., abs(r - R + (f - .5) * 1.8)), dentro = smoothstep(R * .7, 0., r) * pot(1. - uEst, 6.) * 1.6;
  float corta = mix(.40, .80, smoothstep(.05, .9, uEst));
  return (casca * smoothstep(corta, corta + .26, f) + dentro) * (1. - smoothstep(.8, 1., uEst));
}

void main() {
  vec3 d = normalize(ponto(vT, 1.) - uCam);
  vec2 s = bola(uCam, d, uBola.xyz, uBola.w);
  float fundo = texture(uProf, vT).r;
  if (fundo < .99999) s.y = min(s.y, length(ponto(vT, fundo) - uCam));
  o = vec4(0.);
  if (s.y <= s.x) return;
  float dt = (s.y - s.x) / uPassos, t = s.x + dt * fract(52.9829189 * fract(dot(gl_FragCoord.xy, vec2(.06711056, .00583715)))), T = 1.;
  vec3 ac = vec3(0.);
  for (int i = 0; i < 96; i++) {
    if (float(i) >= uPassos || T < .03) break;
    float h = campo(uCam + d * t) * uVivo;
    if (h > .01) {
      float al = 1. - exp(-h * dt * mix(2.2, .62, step(.001, uEst)));
      ac += T * al * rampa(min(h, 1.) * (uEst > 0. ? mix(1., .62, smoothstep(0., .35, uEst)) : 1.), vec3(.03, .10, .42), vec3(.10, .55, 1.25), vec3(2.1, 2.5, 2.9));
      T *= 1. - al;
    }
    t += dt;
  }
  o = vec4(ac, 1. - T);
}
