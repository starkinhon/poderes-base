package com.starkinhon.soulsend;

import static com.starkinhon.soulsend.Regras.*;

import java.util.ArrayList;
import java.util.List;

import com.starkinhon.poderes.teatro.Arr;
import com.starkinhon.poderes.teatro.Jo;
import com.starkinhon.poderes.teatro.V3;
import com.starkinhon.poderes.teatro.jogo.Atos;
import com.starkinhon.poderes.teatro.jogo.Atos.Ato;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

/** O Decreto do Soberano, do Fim: de costas pro inimigo, ele arrasta os corpos da área até a frente dele, levanta todos e vira com o exército atrás. */
final class Decreto {
    private Decreto() {}

    // as mesmas horas e vagas da prévia (golpes/decreto.js); as vagas já na ordem em que são ocupadas
    private static final double COMECA = 1.6, TOCA = 3.85, T2 = 10.8, FICA = 11, LARGO = 15.5;
    private static final double[][] VAGA = {{2.9, 3.4}, {-2.2, 2.9}, {-.6, 5}, {1.3, 7.2}, {-3, 8.4}, {-5.2, 5.2}, {5, 6.6}};
    private static final int LUTAM = 1200;
    private static final double VIDA = .25;

    static boolean b(LivingEntity c, ServerLevel m) {
        Vec3 o = Atos.pes(c);
        List<Corpo> l = Corpo.perto(m, o, LARGO - .5).stream().limit(VAGA.length).toList();
        if (l.isEmpty()) {
            if (c instanceof ServerPlayer p) p.displayClientMessage(Component.translatable("soulsend.fim.corpo"), true);
            return false;
        }
        // ele dá as costas pra quem está encarando; quando vira, no fim, está de frente de novo
        LivingEntity v = mira(c, 48);
        float giro = (v != null ? giro(c.position(), v.position()) : c.getYRot()) + 180;
        Atos.Pedido p = Fim.pede(c, "decreto").origem(o).giro(giro).par("n", l.size()).par("figura", 1).trecho(COMECA, T2 + FICA + 5.5).certo(TOCA).solta(T2 + FICA + .8).preso(0, 1e5);
        double vira = Math.toRadians(giro);
        for (int i = 0; i < l.size(); i++) {
            Corpo q = l.get(i);
            Vec3 x = local(o, giro, q.position()), e = local(Vec3.ZERO, giro, new Vec3(q.empurrao())), g = local(Vec3.ZERO, giro, new Vec3(q.giro()));
            String k = "c" + i;
            p.par("gente" + i, q.getId()).par(k + "x", x.x).par(k + "z", x.z).par(k + "y", x.y).par(k + "w", q.rumo() + vira).par(k + "o", vira).par(k + "s", q.semente());
            p.par(k + "vx", e.x).par(k + "vy", e.y).par(k + "vz", e.z).par(k + "gx", g.x).par(k + "gy", g.y).par(k + "gz", g.z);
            q.chamado = true;
        }
        Ato a = p.comeca();
        for (int i = 0; i < l.size(); i++) a.muda(java.util.Map.of("c" + i + "p", Fim.chao(m, a.ponto(VAGA[i][0], 0, VAGA[i][1])) - o.y));
        a.seCortar(() -> l.forEach(q -> q.chamado = false));
        // levantados e de frente pro inimigo: agora são eles de verdade
        a.em(T2 + FICA + .8, () -> {
            Arr mortos = (Arr) a.dado("mortos");
            List<Clone> exercito = new ArrayList<>();
            for (int i = 0; i < l.size(); i++) {
                Jo q = (Jo) mortos.a[i];
                V3 om = (V3) q.g("om");
                double rumo = ((Number) q.g("rumo")).doubleValue();
                Vec3 onde = a.ponto(om.x, 0, om.z);
                exercito.add(Clone.levanta(c, l.get(i), new Vec3(onde.x, Fim.chao(m, onde), onde.z), (float) Math.toDegrees(vira - rumo), LUTAM, c.getMaxHealth() * VIDA));
                l.get(i).discard();
            }
            a.muda(java.util.Map.of("lutam", 1.));
        });
        return true;
    }
}
