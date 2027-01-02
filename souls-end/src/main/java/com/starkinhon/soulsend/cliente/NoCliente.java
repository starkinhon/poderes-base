package com.starkinhon.soulsend.cliente;

import com.starkinhon.soulsend.Ocultos;
import com.starkinhon.soulsend.SoulsEnd;

import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

import com.starkinhon.soulsend.Apertos;

import net.minecraft.client.gui.screens.inventory.EffectRenderingInventoryScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.client.event.RenderPlayerEvent;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.neoforge.common.NeoForge;

/** A parte do mod que só existe na tela. */
@Mod(value = SoulsEnd.ID, dist = Dist.CLIENT)
public final class NoCliente {
    public NoCliente(IEventBus bus) {
        bus.addListener((EntityRenderersEvent.RegisterRenderers e) -> e.registerEntityRenderer(SoulsEnd.tipoClone(), CloneRenderer::new));
        var jogo = NeoForge.EVENT_BUS;
        // armadura e item na mão também somem: pro inimigo não sobra nada
        jogo.addListener((RenderPlayerEvent.Pre e) -> { if (Ocultos.visto(e.getEntity()) && !Ocultos.amigo(e.getEntity(), Minecraft.getInstance().player)) e.setCanceled(true); });
        // no duelo da Dama o E é do duelo, não do inventário
        jogo.addListener((InputEvent.Key e) -> { if (e.getKey() == GLFW.GLFW_KEY_E && e.getAction() == GLFW.GLFW_PRESS && Minecraft.getInstance().screen == null) Apertos.manda(); });
        jogo.addListener((ScreenEvent.Opening e) -> { if (e.getNewScreen() instanceof EffectRenderingInventoryScreen<?> && Apertos.noDuelo()) e.setCanceled(true); });
        jogo.addListener((ClientPlayerNetworkEvent.LoggingOut e) -> Ocultos.esquece());
    }
}
