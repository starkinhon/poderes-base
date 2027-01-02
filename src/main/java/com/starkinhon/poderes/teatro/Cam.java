package com.starkinhon.poderes.teatro;

/** PerspectiveCamera. No jogo, quem enche é a câmera do Minecraft. */
public final class Cam extends O3 {
    public double fov, aspect, near, far;
    public final M4 matrixWorldInverse = new M4(), projectionMatrix = new M4(), projectionMatrixInverse = new M4();
    public Cam(double fov, double aspect, double near, double far) { this.fov = fov; this.aspect = aspect; this.near = near; this.far = far; updateProjectionMatrix(); }
    public Object updateProjectionMatrix() {
        double t = near * Js.tan(Math.PI / 360 * fov), h = 2 * t, w = aspect * h, l = -.5 * w;
        projectionMatrix.makePerspective(l, l + w, t, t - h, near, far);
        projectionMatrixInverse.copy(projectionMatrix).invert();
        return null;
    }
    @Override protected void mundo() { super.mundo(); matrixWorldInverse.copy(matrixWorld).invert(); }
    @Override public V3 getWorldDirection(V3 v) { return super.getWorldDirection(v).negate(); }
}
