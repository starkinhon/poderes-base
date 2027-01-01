uniform sampler2D uA, uB;
uniform vec2 uPx;
in vec2 vT;
out vec4 o;
void main() {
  vec3 c = vec3(0.);
  for (int i = 0; i < 4; i++) c += texture(uA, vT + vec2(i < 2 ? -.7 : .7, i % 2 == 0 ? -.7 : .7) * uPx).rgb * .25;
  o = vec4(texture(uB, vT).rgb + c * .82, 1.);
}
