package com.starkinhon.poderes.teatro;

/** ShaderMaterial (e os outros, que só guardam o que pediram). */
public final class Mat extends Base {
    public String vertexShader, fragmentShader;
    public Jo uniforms = new Jo();
    public boolean transparent, depthWrite = true, depthTest = true, visible = true, wireframe;
    public double side = Tc.FrontSide, blending = Tc.NormalBlending, blendSrc = Tc.SrcAlphaFactor, blendDst = Tc.OneMinusSrcAlphaFactor;
    public Object color, map;
    public Mat() {}
    public Mat(Object o) { if (o instanceof Jo j) for (String k : j.nomes()) Fora.p(this, k, j.g(k)); }
    public Object dispose() { return null; }
}
