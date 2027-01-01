package com.exemplo.addon;

import org.joml.Vector3f;

import com.starkinhon.poderes.client.fx.FxDraw;
import com.starkinhon.poderes.client.fx.FxPieces;
import com.starkinhon.poderes.client.fx.FxWorld;
import com.starkinhon.poderes.client.fx.palco.Palco;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;

// Só no cliente: cria o efeito "onda", que o exemplo.empurrao.json usa na lista "vfx".
@Mod(value = "exemploaddon", dist = Dist.CLIENT)
public class ExemploCliente {
    public ExemploCliente() {
        // O efeito grande do golpe exemplo.estrela: começa no momento "nasce"
        Palco.registra("exemplo.estrela", "nasce", ResourceLocation.fromNamespaceAndPath("exemploaddon", "estrela"), Estrela::new);

        // t vai de 0 a 1 durante a vida do efeito. Tudo sai da idade: nada fica guardado entre um quadro e outro.
        FxPieces.register("onda", (e, at, dir, age, t, seed) -> {
            float abre = 1 - (1 - t) * (1 - t) * (1 - t); // sai rápido e freia
            float raio = (float) FxWorld.d(e.raio(), 4) * abre;
            float grossura = Math.clamp((float) FxWorld.d(e.tamanho(), 0.5) / Math.max(0.5f, raio * 2), 0.03f, 1);
            float[] cor = FxDraw.rgb(FxDraw.parse(e.cor(), 0xFFFFFF));
            at.add(0, -0.8f, 0); // do peito de quem apanhou até um palmo do chão
            FxDraw.disk(at, new Vector3f(0, 1, 0), raio * 2, FxDraw.RING, grossura, cor, 1 - t, true);
        });
    }
}
