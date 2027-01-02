import java.lang.reflect.*;
import java.util.*;

/** Escreve em JSON os campos e métodos das classes do teatro, pro tradutor chamar cada um do jeito certo. uso: java -cp classes Assina.java > assina.json */
public class Assina {
    static String t(Class<?> c) { return c == double.class ? "d" : c == boolean.class ? "z" : c == int.class ? "i" : c == void.class ? "V" : c == String.class ? "S" : c == Object.class ? "O" : c == Object[].class ? "A" : c == double[].class ? "D" : c.getName().replaceFirst("^.*teatro\\.", "").replace('$', '.'); }
    public static void main(String[] a) throws Exception {
        StringBuilder b = new StringBuilder("{");
        for (String n : "V2 V3 V4 Co E Q M3 M4 O3 Cam Mesh Mesh$Varias At Mat Tex Tc Geo Geo$Caixa Curva Arr Num Num$F32 Num$U8 Num$I8 Num$I16 Num$U16 Num$U32 Mapa Conj Vox Js".split(" ")) {
            Class<?> c = Class.forName("com.starkinhon.poderes.teatro." + n);
            if (b.length() > 1) b.append(",\n");
            b.append('"').append(t(c)).append("\":{\"mae\":\"").append(c.getSuperclass() == null ? "" : t(c.getSuperclass())).append("\",\"c\":{");
            StringJoiner f = new StringJoiner(",");
            for (Field q : c.getFields()) f.add("\"" + q.getName() + "\":[\"" + t(q.getType()) + "\"," + (Modifier.isFinal(q.getModifiers()) ? 1 : 0) + "]");
            b.append(f).append("},\"m\":{");
            Map<String, StringJoiner> m = new TreeMap<>();
            for (Method q : c.getMethods()) if (q.getDeclaringClass() != Object.class && !q.isBridge()) { StringJoiner p = new StringJoiner("\",\"", "[\"", "\"]"); p.add((q.isVarArgs() ? "*" : "") + t(q.getReturnType())); for (Class<?> x : q.getParameterTypes()) p.add(t(x)); m.computeIfAbsent(q.getName(), k -> new StringJoiner(",")).add(p.toString()); }
            StringJoiner g = new StringJoiner(",");
            m.forEach((k, v) -> g.add("\"" + k + "\":[" + v + "]"));
            b.append(g).append("}}");
        }
        System.out.println(b.append("}"));
    }
}
