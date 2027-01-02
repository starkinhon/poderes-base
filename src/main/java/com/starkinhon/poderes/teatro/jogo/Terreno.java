package com.starkinhon.poderes.teatro.jogo;

import java.util.Arrays;

import com.starkinhon.poderes.teatro.Num;
import com.starkinhon.poderes.teatro.Vox;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.status.ChunkStatus;

/**
 * O mundo de verdade em volta de quem usa o golpe, virado pra onde a pessoa mirou e contado como a prévia conta. Os pedaços do mundo
 * são apanhados na linha principal (o construtor); o resto pode rodar em qualquer uma. Cada bloco do golpe é o bloco do jogo que está
 * no centro dele, então a mira pode apontar pra qualquer lado.
 */
public final class Terreno {
    public static final int W = 320, D = 320, OX = -160, OZ = -120;
    private final ChunkAccess[] pedacos;
    private final int cx0, cz0, lado, fundo, topo;
    private final double x0, z0, s, c;
    public final int y0;

    public Terreno(Level mundo, Cena cena) {
        x0 = cena.origem().x;
        z0 = cena.origem().z;
        y0 = Mth.floor(cena.origem().y);
        s = cena.seno();
        c = cena.cosseno();
        fundo = mundo.getMinBuildHeight();
        topo = mundo.getMaxBuildHeight();
        int a = Integer.MAX_VALUE, b = Integer.MAX_VALUE, e = Integer.MIN_VALUE, f = Integer.MIN_VALUE;
        for (int i = 0; i < 4; i++) {
            double lx = OX + (i & 1) * W, lz = OZ + (i >> 1) * D, x = x0 + lx * c + lz * s, z = z0 - lx * s + lz * c;
            a = Math.min(a, Mth.floor(x) >> 4);
            e = Math.max(e, Mth.floor(x) >> 4);
            b = Math.min(b, Mth.floor(z) >> 4);
            f = Math.max(f, Mth.floor(z) >> 4);
        }
        cx0 = a;
        cz0 = b;
        lado = e - a + 1;
        pedacos = new ChunkAccess[lado * (f - b + 1)];
        for (int i = 0; i < pedacos.length; i++) pedacos[i] = mundo.getChunkSource().getChunk(cx0 + i % lado, cz0 + i / lado, ChunkStatus.FULL, false);
    }

    private BlockState bloco(int x, int y, int z) {
        if (y < fundo || y >= topo) return null;
        int i = (x >> 4) - cx0, k = (z >> 4) - cz0;
        if (i < 0 || k < 0 || i >= lado || i + k * lado >= pedacos.length) return null;
        ChunkAccess p = pedacos[i + k * lado];
        if (p == null) return null;
        LevelChunkSection q = p.getSections()[y - fundo >> 4];
        if (q.hasOnlyAir()) return null;
        try {
            return q.getBlockState(x & 15, y & 15, z & 15);
        } catch (RuntimeException e) {
            // o jogo trocou esse pedaço na mesma hora
            return null;
        }
    }
    /** O bloco que mais aparece no chão na frente de quem usa o golpe. */
    public BlockState piso() {
        java.util.Map<BlockState, Integer> n = new java.util.HashMap<>();
        for (int k = 0; k <= 18; k += 3) for (int i = -3; i <= 3; i += 3) for (int y = 4; y > -12; y--) {
            int x = mundoX(i, k), z = mundoZ(i, k);
            if (!chaoEm(x, y0 + y, z)) continue;
            n.merge(bloco(x, y0 + y, z), 1, Integer::sum);
            break;
        }
        return n.entrySet().stream().max(java.util.Map.Entry.comparingByValue()).map(java.util.Map.Entry::getKey).orElse(Blocks.DIRT.defaultBlockState());
    }
    /** O que já se sabe de um bloco. Vizinhos quase sempre são iguais: guardar o último poupa a maior parte das perguntas ao jogo. */
    private record Sabido(BlockState bloco, int numero, boolean chao) {}
    private Sabido ultimo = new Sabido(null, 0, false);
    private Sabido sabe(BlockState b) {
        Sabido u = ultimo;
        if (u.bloco == b) return u;
        int n = Paleta.numero(b);
        return ultimo = new Sabido(b, n, Paleta.firme(n) && !b.is(BlockTags.LOGS) && !b.is(Blocks.BARRIER));
    }
    private int numero(int x, int y, int z) {
        BlockState b = bloco(x, y, z);
        return b == null || b.isAir() ? 0 : sabe(b).numero;
    }
    /** O bloco do jogo que está no centro do bloco (i, j) do golpe. */
    public int mundoX(int i, int j) { double lx = i + .5, lz = j + .5; return Mth.floor(x0 + lx * c + lz * s); }
    public int mundoZ(int i, int j) { double lx = i + .5, lz = j + .5; return Mth.floor(z0 - lx * s + lz * c); }

    /** As colunas do jogo que têm o centro dentro da coluna (i, j) do golpe: nenhuma, uma ou duas, em pares x, z. */
    public int[] colunas(int i, int j) {
        int bx = mundoX(i, j), bz = mundoZ(i, j), n = 0;
        int[] r = new int[18];
        for (int a = -1; a <= 1; a++) for (int b = -1; b <= 1; b++) {
            double x = bx + a + .5 - x0, z = bz + b + .5 - z0;
            if (Mth.floor(x * c - z * s) == i && Mth.floor(x * s + z * c) == j) {
                r[n++] = bx + a;
                r[n++] = bz + b;
            }
        }
        return Arrays.copyOf(r, n);
    }

    /** Os blocos, lidos do mundo só onde o golpe olhar. oy = altura do primeiro bloco da conta. */
    public Vox blocos(int h, int oy) {
        return new Vox(W, D, h, (x, y, z) -> {
            byte[] r = null;
            for (int j = 0; j < 16; j++) for (int i = 0; i < 16; i++) {
                int mx = mundoX(OX + x + i, OZ + z + j), mz = mundoZ(OX + x + i, OZ + z + j);
                for (int k = 0; k < 16 && y + k < h; k++) {
                    int n = numero(mx, y0 + oy + y + k, mz);
                    if (n == 0) continue;
                    if (r == null) r = new byte[4096];
                    r[k << 8 | j << 4 | i] = (byte) n;
                }
            }
            return r;
        });
    }

    private boolean chaoEm(int x, int y, int z) {
        BlockState b = bloco(x, y, z);
        return b != null && !b.isAir() && sabe(b).chao;
    }
    /**
     * Altura do chão de cada coluna: começa nos pés de quem usou e anda pros vizinhos, subindo e descendo o que for preciso. Assim a
     * copa de uma árvore ou o telhado de uma casa não viram chão.
     */
    public Num.I16 chao(int h, int oy) {
        short[] r = new short[W * D];
        int[] fila = new int[W * D];
        boolean[] foi = new boolean[W * D];
        int a = 0, n = 0, centro = -OX + W * -OZ;
        Arrays.fill(r, (short) -1);
        fila[n++] = centro;
        foi[centro] = true;
        while (a < n) {
            int k = fila[a++], i = k % W, j = k / W, mx = mundoX(OX + i, OZ + j), mz = mundoZ(OX + i, OZ + j), y = r[k];
            if (chaoEm(mx, y0 + y + 1, mz)) {
                int q = y + 1, ate = Math.min(y + 24, oy + h - 2);
                while (q < ate && chaoEm(mx, y0 + q + 1, mz)) q++;
                // parede alta: o chão passa por baixo dela
                if (q < y + 24) y = q;
            } else {
                int q = y, ate = Math.max(y - 40, oy + 1);
                while (q > ate && !chaoEm(mx, y0 + q, mz)) q--;
                if (q > ate) y = q;
            }
            r[k] = (short) y;
            for (int d = 0; d < 4; d++) {
                int x = i + (d == 0 ? 1 : d == 1 ? -1 : 0), z = j + (d == 2 ? 1 : d == 3 ? -1 : 0), v = x + z * W;
                if (x < 0 || z < 0 || x >= W || z >= D || foi[v]) continue;
                foi[v] = true;
                r[v] = (short) y;
                fila[n++] = v;
            }
        }
        return new Num.I16(r);
    }
}
