// O volume, feito em tela menor, de volta na imagem inteira
uniform sampler2D uA;
in vec2 vT;
out vec4 o;
void main() {
  vec2 e = .5 / vec2(textureSize(uA, 0));
  o = (texture(uA, vT + e) + texture(uA, vT - e) + texture(uA, vT + vec2(e.x, -e.y)) + texture(uA, vT + vec2(-e.x, e.y))) * .25;
}
