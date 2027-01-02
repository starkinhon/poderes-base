package com.starkinhon.poderes.teatro;

/** Object3D, Group e Scene. */
public class O3 extends Base {
    public V3 position = new V3(), scale = new V3(1, 1, 1);
    public Q quaternion = new Q();
    public final M4 matrix = new M4(), matrixWorld = new M4();
    public O3 parent;
    public final Arr children = new Arr();
    public boolean visible = true, frustumCulled = true, castShadow, receiveShadow, matrixAutoUpdate = true, isObject3D = true;
    public double renderOrder;
    public Jo userData = new Jo();
    public String name = "";
    /** Em que passada esta peça é desenhada: mask em bits. */
    public final Jo layers = new Jo().com("mask", 1.).com("set", POE).com("enable", LIGA);
    private static final Fn POE = (e, a) -> { ((Jo) e).p("mask", (double) (1 << (int) Js.n(a[0]))); return null; };
    private static final Fn LIGA = (e, a) -> { ((Jo) e).p("mask", (double) ((int) Js.n(((Jo) e).g("mask")) | 1 << (int) Js.n(a[0]))); return null; };


    public O3 add(Object... o) { for (Object x : o) { O3 c = (O3) x; if (c.parent != null) c.parent.remove(c); c.parent = this; children.push((Object) c); } return this; }
    public O3 remove(Object... o) { for (Object x : o) { int i = (int) children.indexOf(x); if (i >= 0) { children.splice(i, 1); ((O3) x).parent = null; } } return this; }
    public O3 clear() { for (Object x : children.slice().lista()) remove(x); return this; }
    public O3 removeFromParent() { if (parent != null) parent.remove(this); return this; }
    public Object traverse(Object f) { ((Fn) f).c(null, this); for (int i = 0; i < children.n; i++) ((O3) children.a[i]).traverse(f); return null; }
    public Object traverseVisible(Object f) { if (!visible) return null; ((Fn) f).c(null, this); for (int i = 0; i < children.n; i++) ((O3) children.a[i]).traverseVisible(f); return null; }

    public Object updateMatrix() { matrix.compose(position, quaternion, scale); return null; }
    public Object updateMatrixWorld() { return updateMatrixWorld(false); }
    public Object updateMatrixWorld(boolean forca) {
        if (matrixAutoUpdate) matrix.compose(position, quaternion, scale);
        mundo();
        for (int i = 0; i < children.n; i++) ((O3) children.a[i]).updateMatrixWorld(true);
        return null;
    }
    public Object updateWorldMatrix(boolean pais, boolean filhos) {
        if (pais && parent != null) parent.updateWorldMatrix(true, false);
        if (matrixAutoUpdate) matrix.compose(position, quaternion, scale);
        mundo();
        if (filhos) for (int i = 0; i < children.n; i++) ((O3) children.a[i]).updateWorldMatrix(false, true);
        return null;
    }
    protected void mundo() { if (parent == null) matrixWorld.copy(matrix); else matrixWorld.multiplyMatrices(parent.matrixWorld, matrix); }

    public V3 localToWorld(V3 v) { updateWorldMatrix(true, false); return v.applyMatrix4(matrixWorld); }
    public V3 worldToLocal(V3 v) { updateWorldMatrix(true, false); return v.applyMatrix4(matrixWorld.clone().invert()); }
    public V3 getWorldPosition(V3 v) { updateWorldMatrix(true, false); return v.setFromMatrixPosition(matrixWorld); }
    public V3 getWorldDirection(V3 v) { updateWorldMatrix(true, false); return v.set(matrixWorld.e[8], matrixWorld.e[9], matrixWorld.e[10]).normalize(); }
    public Q getWorldQuaternion(Q q) { updateWorldMatrix(true, false); matrixWorld.decompose(new V3(), q, new V3()); return q; }
    public V3 getWorldScale(V3 s) { updateWorldMatrix(true, false); matrixWorld.decompose(new V3(), new Q(), s); return s; }
    public Object lookAt(V3 a) { updateWorldMatrix(true, false); V3 p = new V3().setFromMatrixPosition(matrixWorld); quaternion.setFromRotationMatrix(this instanceof Cam ? new M4().lookAt(p, a, new V3(0, 1, 0)) : new M4().lookAt(a, p, new V3(0, 1, 0))); return null; }
    public Object lookAt(double x, double y, double z) { return lookAt(new V3(x, y, z)); }
    public O3 rotateX(double a) { quaternion.multiply(new Q().setFromAxisAngle(new V3(1, 0, 0), a)); return this; }
    public O3 rotateY(double a) { quaternion.multiply(new Q().setFromAxisAngle(new V3(0, 1, 0), a)); return this; }
    public O3 rotateZ(double a) { quaternion.multiply(new Q().setFromAxisAngle(new V3(0, 0, 1), a)); return this; }
}
