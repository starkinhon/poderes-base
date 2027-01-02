package com.starkinhon.poderes.teatro;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** As contas e conversões do JavaScript que as prévias usam. undefined e null são os dois null aqui. */
public final class Js {
    private Js() {}
    public static final Object SEGUE = new Object();

    // ---- conversões ----
    public static double n(Object x) {
        if (x instanceof Double d) return d;
        if (x == null) return Double.NaN;
        if (x instanceof Boolean b) return b ? 1 : 0;
        if (x instanceof String s) { try { return s.isBlank() ? 0 : Double.parseDouble(s.trim()); } catch (NumberFormatException e) { return Double.NaN; } }
        if (x instanceof Number q) return q.doubleValue();
        return Double.NaN;
    }
    public static double n(double x) { return x; }
    public static double n(boolean x) { return x ? 1 : 0; }
    /** null aqui vale zero: é o que acontece com null (não undefined) numa conta. */
    public static double z(Object x) { return x == null ? 0 : n(x); }
    public static boolean b(Object x) { return x != null && (x instanceof Boolean b ? b : x instanceof Double d ? d != 0 && !d.isNaN() : !(x instanceof String s) || !s.isEmpty()); }
    public static boolean b(double x) { return x != 0 && x == x; }
    public static boolean b(boolean x) { return x; }
    public static String s(double d) {
        if (d == Math.rint(d) && Math.abs(d) < 1e15) return Long.toString((long) d);
        if (d != d) return "NaN";
        if (Double.isInfinite(d)) return d > 0 ? "Infinity" : "-Infinity";
        double m = Math.abs(d);
        if (m >= 1e-6 && m < 1e21) return new BigDecimal(Double.toString(d)).stripTrailingZeros().toPlainString();
        String t = new BigDecimal(Double.toString(d)).stripTrailingZeros().unscaledValue().toString();
        int e = (int) Math.floor(Math.log10(m));
        String g = t.startsWith("-") ? "-" : "";
        t = t.substring(g.length());
        return g + t.charAt(0) + (t.length() > 1 ? "." + t.substring(1) : "") + "e" + (e < 0 ? "-" : "+") + Math.abs(e);
    }
    public static String s(Object x) { return x instanceof String s ? s : x instanceof Double d ? s((double) d) : x == null ? "undefined" : x instanceof Jo ? "[object Object]" : x.toString(); }
    public static String s(boolean x) { return x ? "true" : "false"; }
    public static int i32(double x) { int i = (int) x; return i != Integer.MAX_VALUE && i != Integer.MIN_VALUE ? i : Double.isNaN(x) || Double.isInfinite(x) ? 0 : (int) (long) (x % 4294967296.0); }
    public static double u32(double x) { return i32(x) & 0xffffffffL; }

    public static boolean eq(Object a, Object b) {
        if (a == b) return !(a instanceof Double d) || !d.isNaN();
        if (a == null || b == null) return false;
        if (a instanceof Double x) return b instanceof Double y && (double) x == (double) y;
        return (a instanceof String || a instanceof Boolean) && a.equals(b);
    }
    public static boolean eq(Object a, double b) { return a instanceof Double x && x == b; }
    public static boolean eq(double b, Object a) { return a instanceof Double x && x == b; }
    public static boolean eq(Object a, boolean b) { return a instanceof Boolean x && x == b; }
    public static boolean eq(boolean b, Object a) { return a instanceof Boolean x && x == b; }
    public static boolean eq(double a, double b) { return a == b; }
    public static boolean eq(boolean a, boolean b) { return a == b; }
    public static Object soma(Object a, Object b) {
        if (a instanceof Double x && b instanceof Double y) return x + y;
        if (a instanceof String || b instanceof String || a instanceof Arr || b instanceof Arr) return s(a) + s(b);
        return n(a) + n(b);
    }
    public static boolean menor(Object a, Object b) { return a instanceof String x && b instanceof String y ? x.compareTo(y) < 0 : n(a) < n(b); }
    public static String tipo(Object x) { return x == null ? "undefined" : x instanceof Double ? "number" : x instanceof String ? "string" : x instanceof Boolean ? "boolean" : x instanceof Fn || x instanceof Classe ? "function" : "object"; }

    // ---- vírgula: faz tudo e fica com o último ----
    public static Object v(Object... a) { return a[a.length - 1]; }
    public static double vd(Object a, double x) { return x; }
    public static double vd(Object a, Object b, double x) { return x; }
    public static void nada(Object a) {}
    public static void nada(double a) {}
    public static void nada(boolean a) {}

    // ---- Math ----
    public static double round(double x) { double f = Math.floor(x); return x - f >= .5 ? f + 1 : f; }
    public static double sign(double x) { return x > 0 ? 1 : x < 0 ? -1 : x; }
    /** Liga a conta exata do navegador (fdlibm), só pra conferir: a da máquina muda na última casa. */
    private static final boolean EXATO = Boolean.getBoolean("teatro.exato");
    public static double sin(double a) { return EXATO ? StrictMath.sin(a) : Math.sin(a); }
    public static double cos(double a) { return EXATO ? StrictMath.cos(a) : Math.cos(a); }
    public static double tan(double a) { return EXATO ? StrictMath.tan(a) : Math.tan(a); }
    public static double exp(double a) { return EXATO ? StrictMath.exp(a) : Math.exp(a); }
    public static double log(double a) { return EXATO ? StrictMath.log(a) : Math.log(a); }
    public static double asin(double a) { return EXATO ? StrictMath.asin(a) : Math.asin(a); }
    public static double acos(double a) { return EXATO ? StrictMath.acos(a) : Math.acos(a); }
    public static double atan(double a) { return EXATO ? StrictMath.atan(a) : Math.atan(a); }
    public static double pow(double a, double b) { return EXATO ? StrictMath.pow(a, b) : Math.pow(a, b); }
    public static double atan2(double a, double b) { return EXATO ? StrictMath.atan2(a, b) : Math.atan2(a, b); }
    public static double hypot(double a, double b) { return Math.sqrt(a * a + b * b); }
    public static double hypot(double a, double b, double c) { return Math.sqrt(a * a + b * b + c * c); }
    public static double max(double a, double b) { return Math.max(a, b); }
    public static double max(double a, double b, double c) { return Math.max(Math.max(a, b), c); }
    public static double min(double a, double b) { return Math.min(a, b); }
    public static double min(double a, double b, double c) { return Math.min(Math.min(a, b), c); }
    public static double maxDe(Object... a) { double m = Double.NEGATIVE_INFINITY; for (Object x : a) m = Math.max(m, n(x)); return m; }
    public static double minDe(Object... a) { double m = Double.POSITIVE_INFINITY; for (Object x : a) m = Math.min(m, n(x)); return m; }
    public static double hypotDe(Object... a) { double m = 0; for (Object x : a) m += n(x) * n(x); return Math.sqrt(m); }
    public static double imul(double a, double b) { return i32(a) * i32(b); }
    private static final Random R = new Random();
    public static double random() { return R.nextDouble(); }

    // ---- acesso sem saber o tipo ----
    public static Object arg(Object[] a, int i) { return i < a.length ? a[i] : null; }
    public static Arr resto(Object[] a, int de) { return a.length <= de ? new Arr() : new Arr(java.util.Arrays.copyOfRange(a, de, a.length)); }
    public static Object ch(Object f, Object... a) { return ((Fn) f).c(null, a); }
    public static Jo novo(Classe c, Object... a) { return c.nova(a); }
    public static Object novo(Object c, Object... a) { return c instanceof Classe k ? k.nova(a) : ((Fn) c).c(null, a); }
    public static Object get(Object o, Object k) {
        if (o instanceof Arr a) return k instanceof Double d ? a.get(d) : k instanceof String s && Jo.inteiro(s) ? a.get(Integer.parseInt(s)) : Fora.g(a, s(k));
        if (o instanceof Jo j) return j.g(s(k));
        if (o instanceof Num m) return k instanceof Double d ? (d < 0 || d >= m.length || d != Math.rint(d) ? null : (Object) m.get(d)) : Fora.g(o, s(k));
        if (o instanceof Vox m) return m.get(n(k));
        if (o instanceof String t && k instanceof Double d) { int i = (int) (double) d; return i >= 0 && i < t.length() && i == d ? String.valueOf(t.charAt(i)) : null; }
        return Fora.g(o, s(k));
    }
    public static Object get(Object o, double k) { return o instanceof Arr a ? a.get(k) : get(o, (Object) k); }
    public static double getD(Object o, double k) { return n(get(o, k)); }
    public static Object put(Object o, Object k, Object x) {
        if (o instanceof Arr a && (k instanceof Double || k instanceof String s && Jo.inteiro(s))) return a.put(n(k), x);
        if (o instanceof Jo j) return j.p(s(k), x);
        if (o instanceof Num m) { m.put(n(k), n(x)); return x; }
        if (o instanceof Vox m) { m.put(n(k), n(x)); return x; }
        Fora.p(o, s(k), x);
        return x;
    }
    public static Object put(Object o, double k, Object x) { return o instanceof Arr a ? a.put(k, x) : put(o, (Object) k, x); }
    public static double tam(Object o) { return o instanceof Arr a ? a.n : o instanceof String s ? s.length() : o instanceof Num m ? m.length : o instanceof Jo j ? n(j.g("length")) : n(Fora.g(o, "length")); }
    public static Object chama(Object o, Object k, Object... a) { Object f = o instanceof Jo j ? j.g(s(k)) : o instanceof Arr b && k instanceof Double d ? b.get(d) : null; return f != null ? ((Fn) f).c(o, a) : Fora.c(o, s(k), a); }

    /** Qualquer coisa que dê pra percorrer, como lista. */
    public static Arr lista(Object o) {
        if (o instanceof Arr a) return a;
        if (o instanceof Num m) return m.lista();
        if (o instanceof Mapa m) return m.entries();
        if (o instanceof Conj c) return c.values();
        if (o instanceof String s) { Object[] r = s.codePoints().mapToObj(Character::toString).toArray(); return new Arr(r); }
        if (o instanceof Jo j && j.tem("length")) return Arr.vazia(n(j.g("length")));
        if (o == null) return new Arr();
        throw new IllegalStateException("não dá pra percorrer " + o.getClass());
    }
    /** Junta argumentos soltos e espalhados: cada Espalha vira os itens dela. */
    public static Object[] junta(Object... a) {
        int k = 0;
        for (Object x : a) k += x instanceof Espalha e ? e.a.n : 1;
        Object[] r = new Object[k];
        k = 0;
        for (Object x : a) if (x instanceof Espalha e) { System.arraycopy(e.a.a, 0, r, k, e.a.n); k += e.a.n; } else r[k++] = x;
        return r;
    }
    public record Espalha(Arr a) {}
    public static Object esp(Object o) { return new Espalha(lista(o)); }

    public static String[] nomes(Object o) {
        if (o instanceof Jo j) return j.nomes();
        if (o instanceof Arr a) { String[] r = new String[a.n]; for (int i = 0; i < r.length; i++) r[i] = Integer.toString(i); return r; }
        return new String[0];
    }
    public static Arr keys(Object o) { return new Arr((Object[]) nomes(o)); }
    public static Arr valores(Object o) { String[] k = nomes(o); Object[] r = new Object[k.length]; for (int i = 0; i < r.length; i++) r[i] = get(o, k[i]); return new Arr(r); }
    public static Arr entradas(Object o) { String[] k = nomes(o); Object[] r = new Object[k.length]; for (int i = 0; i < r.length; i++) r[i] = new Arr(k[i], get(o, k[i])); return new Arr(r); }
    public static Object assign(Object o, Object... de) {
        for (Object x : de) if (x != null) for (String k : nomes(x)) put(o, k, get(x, k));
        return o;
    }
    public static Arr from(Object o) { return o instanceof Arr a ? a.slice() : lista(o); }
    public static Arr from(Object o, Object f) { return lista(o).map(f); }
    public static Jo semNomes(Object o, String... fora) { Jo r = new Jo().copiaDe(o); for (String k : fora) r.tira(k); return r; }
    /** new V3(...lista) */
    public static Object espalha(Object o, Object... a) { return Fora.c(o, "set", a); }
    /** Geo.esfera(...lista) */
    public static Object pronta(Class<?> c, String k, Object... a) { return Fora.fixo(c, k, a); }
    /** O endereço da página: no jogo não tem. */
    public static Jo lugar() { return new Jo().com("hash", ""); }
    public static Object ja(Object x, Object f) { return ((Fn) f).c(null, x); }

    // ---- texto ----
    public static String fixo(double x, double casas) { return x != x ? "NaN" : new BigDecimal(x).setScale((int) casas, RoundingMode.HALF_UP).toPlainString().replaceFirst("^-(0(\\.0*)?)$", x < 0 ? "-$1" : "$1"); }
    public record Re(Pattern p, boolean todas) { public boolean test(Object s) { return p.matcher(Js.s(s)).find(); } }
    public static Re re(String p, String m) { int f = (m.contains("i") ? Pattern.CASE_INSENSITIVE : 0) | (m.contains("m") ? Pattern.MULTILINE : 0) | (m.contains("s") ? Pattern.DOTALL : 0); return new Re(Pattern.compile(p, f), m.contains("g")); }
    private static String troca(String s, Object de, Object por, boolean todas) {
        Pattern p = de instanceof Re r ? r.p : Pattern.compile(Pattern.quote(s(de)));
        Matcher m = p.matcher(s);
        StringBuilder b = new StringBuilder();
        while (m.find()) {
            String x;
            if (por instanceof Fn f) { Object[] a = new Object[m.groupCount() + 1]; for (int i = 0; i < a.length; i++) a[i] = m.group(i); x = s(f.c(null, a)); }
            else x = volta(s(por), m);
            m.appendReplacement(b, Matcher.quoteReplacement(x));
            if (!todas) break;
        }
        return m.appendTail(b).toString();
    }
    private static String volta(String t, Matcher m) {
        if (t.indexOf('$') < 0) return t;
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i), d = i + 1 < t.length() ? t.charAt(i + 1) : 0;
            if (c == '$' && d == '&') { b.append(m.group()); i++; } else if (c == '$' && d == '$') { b.append('$'); i++; } else if (c == '$' && d >= '1' && d <= '9' && d - '0' <= m.groupCount()) { String g = m.group(d - '0'); b.append(g == null ? "" : g); i++; } else b.append(c);
        }
        return b.toString();
    }
    /** Os métodos de texto do JavaScript. */
    public static Object texto(String s, String k, Object[] a) {
        switch (k) {
            case "length": return (double) s.length();
            case "replace": return troca(s, a[0], a[1], a[0] instanceof Re r && r.todas);
            case "replaceAll": return troca(s, a[0], a[1], true);
            case "includes": return s.contains(s(a[0]));
            case "startsWith": return s.startsWith(s(a[0]));
            case "endsWith": return s.endsWith(s(a[0]));
            case "indexOf": return (double) s.indexOf(s(a[0]), a.length > 1 ? (int) n(a[1]) : 0);
            case "lastIndexOf": return (double) (a.length > 1 ? s.lastIndexOf(s(a[0]), (int) n(a[1])) : s.lastIndexOf(s(a[0])));
            case "search": { Matcher m = ((Re) a[0]).p.matcher(s); return m.find() ? (double) m.start() : -1.; }
            case "charCodeAt": { int i = a.length > 0 ? (int) n(a[0]) : 0; return i < s.length() ? (double) s.charAt(i) : Double.NaN; }
            case "slice": { int n = s.length(), i = (int) n(a[0]), j = a.length > 1 && a[1] != null ? (int) n(a[1]) : n; if (i < 0) i = Math.max(0, n + i); if (j < 0) j = n + j; j = Math.min(j, n); return i >= j ? "" : s.substring(i, j); }
            case "split": { Arr r = new Arr(); if (s(a[0]).isEmpty()) return lista(s); int i = 0, j; String q = s(a[0]); while ((j = s.indexOf(q, i)) >= 0) { r.push((Object) s.substring(i, j)); i = j + q.length(); } r.push((Object) s.substring(i)); return r; }
            case "repeat": return s.repeat((int) n(a[0]));
            case "trim": return s.trim();
            case "toUpperCase": return s.toUpperCase(java.util.Locale.ROOT);
            case "toLowerCase": return s.toLowerCase(java.util.Locale.ROOT);
            case "toString": return s;
            case "padStart": { String r = s, q = a.length > 1 ? s(a[1]) : " "; while (r.length() < n(a[0])) r = q + r; return r; }
            case "match": { Matcher m = ((Re) a[0]).p.matcher(s); if (!m.find()) return null; Arr r = new Arr(); for (int i = 0; i <= m.groupCount(); i++) r.push((Object) m.group(i)); return r; }
            default: throw new IllegalStateException("texto." + k);
        }
    }

    // ---- dados grandes ---- ficam como texto JSON dentro da classe e são lidos uma vez
    public static Object json(String... partes) { int[] i = {0}; return le(String.join("", partes), i); }
    private static Object le(String s, int[] i) {
        char c = s.charAt(i[0]);
        if (c == '[') { Arr r = new Arr(); i[0]++; while (s.charAt(i[0]) != ']') { r.push(le(s, i)); if (s.charAt(i[0]) == ',') i[0]++; } i[0]++; return r; }
        if (c == '{') { Jo r = new Jo(); i[0]++; while (s.charAt(i[0]) != '}') { String k = (String) le(s, i); i[0]++; r.p(k, le(s, i)); if (s.charAt(i[0]) == ',') i[0]++; } i[0]++; return r; }
        if (c == '"') { StringBuilder b = new StringBuilder(); while ((c = s.charAt(++i[0])) != '"') { if (c == '\\') { c = s.charAt(++i[0]); if (c == 'n') c = '\n'; else if (c == 't') c = '\t'; else if (c == 'u') { c = (char) Integer.parseInt(s.substring(i[0] + 1, i[0] + 5), 16); i[0] += 4; } } b.append(c); } i[0]++; return b.toString(); }
        if (c == 't') { i[0] += 4; return true; }
        if (c == 'f') { i[0] += 5; return false; }
        if (c == 'n') { i[0] += 4; return null; }
        int j = i[0];
        while (j < s.length() && "+-0123456789.eE".indexOf(s.charAt(j)) >= 0) j++;
        double d = Double.parseDouble(s.substring(i[0], j));
        i[0] = j;
        return d;
    }
    public static Object atob(Object s) { return new String(java.util.Base64.getDecoder().decode(s(s)), java.nio.charset.StandardCharsets.ISO_8859_1); }

    /** O que era da página (botões, textos do painel): aceita tudo e não faz nada. */
    public static final class Nada { @Override public String toString() { return ""; } }
    public static final Nada NADA = new Nada();

    /** Variáveis que uma função de dentro muda. */
    public static final class RO<T> { public T v; public RO() {} public RO(T v) { this.v = v; } }
    public static final class RD { public double v = Double.NaN; public RD() {} public RD(double v) { this.v = v; } }
    public static final class RZ { public boolean v; public RZ() {} public RZ(boolean v) { this.v = v; } }
}
