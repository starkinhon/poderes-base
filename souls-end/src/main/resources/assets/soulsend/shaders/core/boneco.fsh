#version 150
uniform sampler2D Sampler0;
// a cor que cobre o boneco, e quanto: 1 = só a silhueta (o contorno)
uniform vec4 ColorModulator;
in vec2 uv;
in vec4 luz;
out vec4 fragColor;
void main() {
    vec4 c = texture(Sampler0, uv);
    if (c.a < 0.1) discard;
    vec3 sombra = mix(vec3(0.055, 0.031, 0.086), c.rgb, luz.r);
    fragColor = vec4(mix(sombra, ColorModulator.rgb, ColorModulator.a), 1.0);
}
