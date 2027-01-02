package com.starkinhon.soulsend.cliente;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.platform.NativeImage;
import com.starkinhon.poderes.PoderesMod;
import com.starkinhon.soulsend.SoulsEnd;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.ResourceLocation;

/** O título grande: a letra do próprio jogo em negrito, clara em cima, com contorno grosso e base escura. Cada um é pintado uma vez. */
final class Titulo {
    static final int H = 22;
    private record Letra(boolean[][] p, int cima, int anda) {}
    private static final Map<Integer, Letra> LETRAS = new HashMap<>();
    private static final Map<String, Titulo> PRONTOS = new LinkedHashMap<>();
    private static int numero;

    final ResourceLocation onde;
    final int w;
    private Titulo(ResourceLocation onde, int w) {
        this.onde = onde;
        this.w = w;
    }

    static void esquece() {
        PRONTOS.values().forEach(q -> Minecraft.getInstance().getTextureManager().release(q.onde));
        PRONTOS.clear();
        LETRAS.clear();
    }

    static Titulo de(String s, int[] c) {
        String id = s + c[0] + "," + c[1] + "," + c[2];
        Titulo q = PRONTOS.get(id);
        if (q != null) return q;
        if (LETRAS.isEmpty()) le();
        if (PRONTOS.size() > 40) {
            String velho = PRONTOS.keySet().iterator().next();
            Minecraft.getInstance().getTextureManager().release(PRONTOS.remove(velho).onde);
        }
        PRONTOS.put(id, q = pinta(s, c));
        return q;
    }

    // no negrito as pernas do m e do w se juntam: as colunas dele são estas
    private static final int[][] PERNA = {{0, 2}, {2, 1}, {3, 2}, {5, 1}, {6, 2}};
    private static boolean gorda(int c) { return "mMwW".indexOf(c) >= 0; }

    private static Titulo pinta(String s, int[] c) {
        int w = 10;
        int[] l = s.codePoints().toArray();
        for (int x : l) w += letra(x).anda + 1 + (gorda(x) ? 2 : 0);
        boolean[][] a = new boolean[w][H];
        int x = 4;
        for (int q : l) {
            Letra e = letra(q);
            for (int i = 0; i < e.p.length; i++) for (int j = 0; j < e.p[i].length; j++) if (e.p[i][j]) {
                int de = gorda(q) && i < 5 ? PERNA[i][0] : i, n = gorda(q) && i < 5 ? PERNA[i][1] : 2;
                for (int k = 0; k < n; k++) liga(a, x + de + k, 6 + e.cima + j);
            }
            x += e.anda + 1 + (gorda(q) ? 2 : 0);
        }
        NativeImage im = new NativeImage(w, H, true);
        int tinta = cor(Papel.TINTA), meio = cor(c);
        for (int i = 0; i < w; i++) for (int j = 0; j < H; j++) {
            if (!a[i][j]) continue;
            for (int dx = -1; dx <= 1; dx++) for (int dy = -1; dy <= 2; dy++) if (i + dx >= 0 && i + dx < w && j + dy >= 0 && j + dy < H) im.setPixelRGBA(i + dx, j + dy, tinta);
        }
        for (int i = 0; i < w; i++) for (int j = 0; j < H; j++) if (a[i][j]) im.setPixelRGBA(i, j, j < 10 ? 0xFFFFFFFF : meio);
        ResourceLocation r = ResourceLocation.fromNamespaceAndPath(SoulsEnd.ID, "titulo/" + numero++);
        Minecraft.getInstance().getTextureManager().register(r, new DynamicTexture(im));
        return new Titulo(r, w);
    }
    private static void liga(boolean[][] a, int x, int y) { if (x >= 0 && x < a.length && y >= 0 && y < H) a[x][y] = true; }
    private static int cor(int[] c) { return 0xFF000000 | c[2] << 16 | c[1] << 8 | c[0]; }

    private static Letra letra(int c) {
        Letra l = LETRAS.get(c);
        if (l == null) l = LETRAS.get((int) '?');
        return l == null ? new Letra(new boolean[0][0], 0, 4) : l;
    }
    /** As letras de imagem do jogo (ou do pacote de texturas dele). */
    private static void le() {
        LETRAS.put((int) ' ', new Letra(new boolean[0][0], 0, 4));
        var rm = Minecraft.getInstance().getResourceManager();
        try (InputStream f = rm.open(ResourceLocation.withDefaultNamespace("font/include/default.json"))) {
            for (JsonElement e : JsonParser.parseReader(new InputStreamReader(f, StandardCharsets.UTF_8)).getAsJsonObject().getAsJsonArray("providers")) {
                JsonObject o = e.getAsJsonObject();
                if (!"bitmap".equals(o.get("type").getAsString())) continue;
                ResourceLocation onde = ResourceLocation.parse(o.get("file").getAsString()).withPrefix("textures/");
                int sobe = o.get("ascent").getAsInt(), alto = o.has("height") ? o.get("height").getAsInt() : 8;
                JsonArray linhas = o.getAsJsonArray("chars");
                try (InputStream i = rm.open(onde); NativeImage im = NativeImage.read(i)) {
                    int h = im.getHeight() / linhas.size();
                    for (int y = 0; y < linhas.size(); y++) {
                        int[] l = linhas.get(y).getAsString().codePoints().toArray();
                        int w = im.getWidth() / l.length;
                        // pacote com letra de alta resolução: pega um ponto por pixel da letra
                        double k = h / (double) alto;
                        for (int x = 0; x < l.length; x++) {
                            if (l[x] == 0 || l[x] == ' ' || LETRAS.containsKey(l[x])) continue;
                            int n = (int) Math.round(w / k), fim = -1;
                            boolean[][] p = new boolean[n][alto];
                            for (int a = 0; a < n; a++) for (int b = 0; b < alto; b++) {
                                int q = im.getPixelRGBA(Math.min(im.getWidth() - 1, x * w + (int) ((a + .5) * k)), Math.min(im.getHeight() - 1, y * h + (int) ((b + .5) * k)));
                                if ((q >>> 24) > 127) {
                                    p[a][b] = true;
                                    fim = a;
                                }
                            }
                            LETRAS.put(l[x], new Letra(java.util.Arrays.copyOf(p, fim + 1), 7 - sobe, fim + 2));
                        }
                    }
                }
            }
        } catch (Exception erro) {
            PoderesMod.LOGGER.error("As letras dos títulos não carregaram", erro);
        }
    }
}
