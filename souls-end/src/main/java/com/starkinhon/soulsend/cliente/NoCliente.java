package com.starkinhon.soulsend.cliente;

import com.starkinhon.soulsend.Ocultos;
import com.starkinhon.soulsend.SoulsEnd;

import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RenderPlayerEvent;
import net.neoforged.neoforge.common.NeoForge;

/** A parte do mod que só existe na tela. */
@Mod(value = SoulsEnd.ID, dist = Dist.CLIENT)
public final class NoCliente {
    public NoCliente(IEventBus bus) {
        bus.addListener((EntityRenderersEvent.RegisterRenderers e) -> e.registerEntityRenderer(SoulsEnd.tipoClone(), CloneRenderer::new));
        var jogo = NeoForge.EVENT_BUS;
        // armadura e item na mão também somem: pro inimigo não sobra nada
        jogo.addListener((RenderPlayerEvent.Pre e) -> { if (Ocultos.visto(e.getEntity()) && !Ocultos.amigo(e.getEntity(), Minecraft.getInstance().player)) e.setCanceled(true); });
        jogo.addListener((ClientPlayerNetworkEvent.LoggingOut e) -> Ocultos.esquece());
    }
}
