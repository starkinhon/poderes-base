package com.starkinhon.poderes.teatro;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** Lê, escreve e chama as coisas do motor (V3, Malha...) quando o tradutor não sabe de antemão o que é. */
final class Fora {
    private record Chave(Class<?> c, String k) {}
    private record Campo(MethodHandle le, MethodHandle poe, Class<?> tipo) {}
    private record Jeito(MethodHandle h, Class<?>[] p, boolean solto) {}
    private static final Map<Chave, Object> CAMPOS = new ConcurrentHashMap<>();
    private static final Map<Chave, List<Jeito>> JEITOS = new ConcurrentHashMap<>();
    private static final Object NAO = new Object();
    private static final MethodHandles.Lookup L = MethodHandles.lookup();

    private static Object campo(Object o, String k) {
        Chave onde = new Chave(o.getClass(), k);
        Object sei = CAMPOS.get(onde);
        return sei != null ? sei : CAMPOS.computeIfAbsent(onde, q -> {
            try {
                Field f = q.c.getField(k);
                if (Modifier.isStatic(f.getModifiers())) return NAO;
                MethodHandle le = L.unreflectGetter(f).asType(MethodType.methodType(Object.class, Object.class));
                MethodHandle poe = Modifier.isFinal(f.getModifiers()) ? null : L.unreflectSetter(f).asType(MethodType.methodType(void.class, Object.class, Object.class));
                return new Campo(le, poe, f.getType());
            } catch (NoSuchFieldException e) { return NAO; } catch (IllegalAccessException e) { throw new IllegalStateException(e); }
        });
    }

    static Object g(Object o, String k) {
        if (o == null) throw new NullPointerException("lendo ." + k + " de nada");
        if (o == Js.NADA) return o;
        if (o instanceof Arr a) { if (k.equals("length")) return (double) a.n; if (Jo.inteiro(k)) return a.get(Integer.parseInt(k)); Jo m = a.maisOuNada(); return m == null ? metodo(o, k) : m.tem(k) ? m.g(k) : metodo(o, k); }
        if (o instanceof String s) return k.equals("length") ? (Object) (double) s.length() : (Fn) (e, a) -> Js.texto(s, k, a);
        if (o instanceof Double || o instanceof Boolean) return null;
        if (o instanceof Fn f) return switch (k) { case "call", "bind" -> (Fn) (e, a) -> c(o, k, a); default -> null; };
        if (o instanceof Classe q) return q.fixo.g(k);
        Object c = campo(o, k);
        try {
            if (c instanceof Campo f) { Object x = f.le.invokeExact(o); return x instanceof Integer i ? (Object) (double) i : x; }
        } catch (Throwable e) { throw lanca(e); }
        if (k.equals("size") && o instanceof Mapa m) return m.tamanho();
        if (k.equals("size") && o instanceof Conj m) return m.tamanho();
        if (o instanceof Base b && b.tem(k)) return b.extra().g(k);
        return metodo(o, k);
    }
    private static Object metodo(Object o, String k) { return jeitos(o.getClass(), k).isEmpty() ? null : (Fn) (e, a) -> nativo(o, k, a); }

    static void p(Object o, String k, Object x) {
        if (o == null) throw new NullPointerException("escrevendo ." + k + " em nada");
        if (o == Js.NADA) return;
        if (o instanceof Classe q) { q.fixo.p(k, x); return; }
        if (o instanceof Arr a) { if (k.equals("length")) a.tamanho(Js.n(x)); else if (Jo.inteiro(k)) a.put(Integer.parseInt(k), x); else a.mais().p(k, x); return; }
        Object c = campo(o, k);
        try {
            if (c instanceof Campo f) { if (f.poe == null) throw new IllegalStateException("." + k + " não muda em " + o.getClass()); f.poe.invokeExact(o, conv(x, f.tipo)); return; }
        } catch (Throwable e) { throw lanca(e); }
        if (o instanceof Base b) { b.extra().p(k, x); return; }
        throw new IllegalStateException("escrever ." + k + " em " + o.getClass());
    }

    private static List<Jeito> jeitos(Class<?> c, String k) {
        Chave onde = new Chave(c, k);
        List<Jeito> sei = JEITOS.get(onde);
        return sei != null ? sei : JEITOS.computeIfAbsent(onde, q -> {
            List<Jeito> r = new ArrayList<>();
            for (Method m : c.getMethods()) if (m.getName().equals(k) && !Modifier.isStatic(m.getModifiers()) && !m.isBridge() && m.getDeclaringClass() != Object.class) try {
                int n = m.getParameterCount();
                MethodHandle h = L.unreflect(m).asFixedArity();
                h = h.asType(h.type().generic()).asSpreader(Object[].class, n).asType(MethodType.methodType(Object.class, Object.class, Object[].class));
                r.add(new Jeito(h, m.getParameterTypes(), m.isVarArgs()));
            } catch (IllegalAccessException e) { throw new IllegalStateException(e); }
            r.sort(Comparator.comparingInt((Jeito j) -> j.p.length).thenComparing(j -> j.solto));
            return r;
        });
    }

    private static final boolean AVISA = Boolean.getBoolean("teatro.avisa");
    static Object c(Object o, String k, Object[] a) {
        if (o == null) throw new NullPointerException("chamando ." + k + "() de nada");
        if (o == Js.NADA) return o;
        if (o instanceof String s) return Js.texto(s, k, a);
        if (o instanceof Double d) return k.equals("toFixed") ? Js.fixo(d, a.length > 0 ? Js.n(a[0]) : 0) : Js.s(d);
        if (o instanceof Classe q) return ((Fn) q.fixo.g(k)).c(o, a);
        Jo extra = o instanceof Base b && b.tem(k) ? b.extra() : o instanceof Arr r && r.maisOuNada() != null && r.maisOuNada().tem(k) ? r.maisOuNada() : null;
        if (extra != null) return ((Fn) extra.g(k)).c(o, a);
        if (k.equals("bind") && o instanceof Fn f) { Object eu = a[0]; return (Fn) (e, b) -> f.c(eu, b); }
        if (k.equals("toString") && o instanceof Fn) return o.getClass().getName(); // o mesmo trecho de código dá o mesmo texto
        if (k.equals("call") && o instanceof Fn f) return f.c(a.length > 0 ? a[0] : null, a.length > 1 ? java.util.Arrays.copyOfRange(a, 1, a.length) : Jo.NADA);
        return nativo(o, k, a);
    }

    private static Object nativo(Object o, String k, Object[] a) {
        List<Jeito> l = jeitos(o.getClass(), k);
        Jeito j = null;
        for (Jeito q : l) if (q.p.length == a.length && !q.solto) { j = q; break; }
        if (j == null) for (Jeito q : l) if (q.solto && a.length >= q.p.length - 1) { j = q; break; }
        if (j == null) for (Jeito q : l) if (!q.solto && q.p.length < a.length) j = q;
        if (j == null) for (Jeito q : l) if (q.p.length > a.length) { j = q; break; }
        if (AVISA && j != null && !j.solto && j.p.length != a.length) System.out.println("AVISO " + o.getClass().getSimpleName() + "." + k + " com " + a.length + " de " + j.p.length);
        if (j == null) throw new IllegalStateException("não existe " + o.getClass().getSimpleName() + "." + k + "/" + a.length);
        Object[] x = new Object[j.p.length];
        for (int i = 0; i < x.length; i++) {
            if (j.solto && i == x.length - 1) x[i] = a.length > i ? java.util.Arrays.copyOfRange(a, i, a.length) : new Object[0];
            else x[i] = conv(i < a.length ? a[i] : null, j.p[i]);
        }
        try { return (Object) j.h.invokeExact(o, x); } catch (Throwable e) { throw lanca(e); }
    }

    /** Um método fixo da classe, escolhido pelo número de argumentos. */
    static Object fixo(Class<?> c, String k, Object[] a) {
        for (Method m : c.getMethods()) if (m.getName().equals(k) && Modifier.isStatic(m.getModifiers()) && m.getParameterCount() == a.length) {
            Object[] x = new Object[a.length];
            for (int i = 0; i < x.length; i++) x[i] = conv(a[i], m.getParameterTypes()[i]);
            try { return m.invoke(null, x); } catch (ReflectiveOperationException e) { throw new IllegalStateException(e); }
        }
        throw new IllegalStateException("não existe " + c.getSimpleName() + "." + k + "/" + a.length);
    }

    private static Object conv(Object x, Class<?> t) { return t == double.class ? (Object) Js.n(x) : t == int.class ? (Object) (int) Js.n(x) : t == boolean.class ? (Object) Js.b(x) : x; }
    private static RuntimeException lanca(Throwable e) { if (e instanceof Error x) throw x; return e instanceof RuntimeException r ? r : new IllegalStateException(e); }
}
