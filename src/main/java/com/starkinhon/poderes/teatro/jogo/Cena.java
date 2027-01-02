package com.starkinhon.poderes.teatro.jogo;

import java.util.HashMap;
import java.util.Map;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.phys.Vec3;

/**
 * Um golpe acontecendo no mundo. O mesmo registro vale no servidor (quebra o chão e leva os corpos) e em cada jogador que assiste
 * (desenha), então os dois montam exatamente o mesmo golpe.
 *
 * @param id     número desta cena
 * @param quem   o personagem (chave do Elenco)
 * @param golpe  o id do golpe na prévia
 * @param pot    força: 1, ou 2 com a forma ligada
 * @param modo   variação do golpe, nos que têm
 * @param dono   entidade que usou
 * @param alvo   entidade que a câmera e o agarrão seguem, ou -1
 * @param origem os pés de quem usou, com a altura no bloco inteiro
 * @param giro   pra onde mirou, em graus (como o yaw do jogo)
 * @param pares  os números que o golpe recebe de fora (a distância do alvo)
 */
public record Cena(int id, String quem, String golpe, int pot, int modo, int dono, int alvo, Vec3 origem, float giro, Map<String, Double> pares) {
    public double seno() { return -Math.sin(Math.toRadians(giro)); }
    public double cosseno() { return Math.cos(Math.toRadians(giro)); }

    /** Do espaço do golpe (quem usa no zero, olhando pra +z) pro mundo. */
    public Vec3 praMundo(double x, double y, double z) {
        double s = seno(), c = cosseno();
        return new Vec3(origem.x + x * c + z * s, origem.y + y, origem.z - x * s + z * c);
    }
    /** Do mundo pro espaço do golpe. */
    public Vec3 praGolpe(Vec3 p) {
        double s = seno(), c = cosseno(), x = p.x - origem.x, z = p.z - origem.z;
        return new Vec3(x * c - z * s, p.y - origem.y, x * s + z * c);
    }
    /** Um giro do golpe (radianos, 0 = +z) em yaw do jogo. */
    public float praYaw(double rad) { return (float) net.minecraft.util.Mth.wrapDegrees(giro - Math.toDegrees(rad)); }

    public void escreve(FriendlyByteBuf b) {
        b.writeVarInt(id);
        b.writeUtf(quem);
        b.writeUtf(golpe);
        b.writeByte(pot);
        b.writeByte(modo);
        b.writeVarInt(dono);
        b.writeVarInt(alvo + 1);
        b.writeVec3(origem);
        b.writeFloat(giro);
        b.writeMap(pares, FriendlyByteBuf::writeUtf, FriendlyByteBuf::writeDouble);
    }
    public static Cena le(FriendlyByteBuf b) {
        return new Cena(b.readVarInt(), b.readUtf(), b.readUtf(), b.readByte(), b.readByte(), b.readVarInt(), b.readVarInt() - 1, b.readVec3(), b.readFloat(),
                b.readMap(HashMap::new, FriendlyByteBuf::readUtf, FriendlyByteBuf::readDouble));
    }
}
