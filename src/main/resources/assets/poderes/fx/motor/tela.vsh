in vec3 position;
out vec2 vT;
void main() { vT = position.xy * .5 + .5; gl_Position = vec4(position.xy, 0., 1.); }
