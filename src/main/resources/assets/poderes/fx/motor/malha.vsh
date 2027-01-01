// A forma simples: uLugar diz onde, que tamanho e que giro ela tem.
in vec3 position, normal;
in vec2 uv;
uniform mat4 uLugar;
out vec3 vP, vN;
out vec2 vT;
void main() { vec4 p = uLugar * vec4(position, 1.); vP = p.xyz; vN = mat3(uLugar) * normal; vT = uv; gl_Position = projectionMatrix * viewMatrix * p; }
