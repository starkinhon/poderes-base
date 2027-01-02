package com.starkinhon.poderes.teatro.jogo;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;

/**
 * O número de cada bloco do jogo na conta dos golpes (um byte). Os que os golpes conhecem pelo número da prévia ficam nos números
 * dela; os outros ganham um de 100 a 254 na ordem em que aparecem.
 */
public final class Paleta {
    public static final int AR = 0, TERRA = 2, PEDRA = 3, FOLHA = 7, AGUA = 13, QUEIMADO = 17, ENTULHO = 91;
    private static final int PRIMEIRO = 100;
    private static final Map<BlockState, Integer> NUMERO = new ConcurrentHashMap<>();
    private static final BlockState[] BLOCO = new BlockState[256];
    private static final AtomicInteger PROXIMO = new AtomicInteger(PRIMEIRO);

    static {
        BLOCO[1] = Blocks.GRASS_BLOCK.defaultBlockState();
        BLOCO[TERRA] = Blocks.DIRT.defaultBlockState();
        BLOCO[PEDRA] = Blocks.STONE.defaultBlockState();
        BLOCO[FOLHA] = BLOCO[18] = Blocks.OAK_LEAVES.defaultBlockState();
        BLOCO[AGUA] = Blocks.WATER.defaultBlockState();
        BLOCO[QUEIMADO] = Blocks.BLACKSTONE.defaultBlockState();
        BLOCO[ENTULHO] = Blocks.COARSE_DIRT.defaultBlockState();
    }

    private Paleta() {}

    public static int numero(BlockState s) {
        if (s.isAir()) return AR;
        Integer n = NUMERO.get(s);
        return n != null ? n : NUMERO.computeIfAbsent(s, Paleta::novo);
    }
    private static int novo(BlockState s) {
        if (s.is(BlockTags.LEAVES)) return FOLHA;
        if (!s.isCollisionShapeFullBlock(EmptyBlockGetter.INSTANCE, BlockPos.ZERO)) return s.getFluidState().is(Fluids.WATER) ? AGUA : AR;
        if (s.is(Blocks.DIRT)) return TERRA;
        if (s.is(Blocks.STONE)) return PEDRA;
        int n = PROXIMO.getAndIncrement();
        if (n > 254) return PEDRA;
        BLOCO[n] = s;
        return n;
    }
    /** O bloco de um número, pra pôr no mundo ou pra desenhar. */
    public static BlockState bloco(int n) { BlockState s = BLOCO[n & 255]; return s != null ? s : BLOCO[PEDRA]; }
    public static boolean tem(int n) { return BLOCO[n & 255] != null; }
    /** Serve de chão: nem ar, nem água, nem folha. */
    public static boolean firme(int n) { return n != AR && n != AGUA && n != FOLHA; }
}
