package com.starkinhon.soulsend.cliente;

import com.starkinhon.soulsend.Corpo;
import com.starkinhon.soulsend.Kit;
import com.starkinhon.soulsend.Lutador;
import com.starkinhon.soulsend.Mini;
import com.starkinhon.soulsend.Ocultos;
import com.starkinhon.soulsend.SoulsEnd;

import java.io.IOException;
import java.io.UncheckedIOException;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.starkinhon.poderes.client.teatro.Teatro;
import com.starkinhon.soulsend.Personagens;
import com.starkinhon.soulsend.Dupla;
import com.starkinhon.poderes.power.Anfitriao;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterClientReloadListenersEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.RegisterShadersEvent;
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
    // antes de qualquer tecla existir: junto do Souls são as dele
    static { if (Dupla.junto()) LivroDoSouls.entra(); }
    /** P de personagem: o H é do mini machado. É a única letra que nem o mod nem o Souls usam; no jogo puro abre a tela social, que aqui fica quieta. */
    static final KeyMapping TELA = new KeyMapping("key.soulsend.tela", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_P, "key.categories.soulsend");

    /** O nome que os golpes de cada poder têm no Elenco; os roubados são os mesmos, com um r na frente. */
    private static String palco(String poder) {
        if (Mini.noKit(poder)) return "cla";
        if (poder.startsWith("fim_")) return "r" + palco(poder.substring(4));
        return switch (poder) { case "clarao" -> "cla"; case "vanguarda" -> "van"; case "mestre" -> "mes"; case "trapaceiro" -> "tra"; default -> poder; };
    }
    private static ResourceLocation id(String n) { return ResourceLocation.fromNamespaceAndPath(SoulsEnd.ID, n); }

    public NoCliente(IEventBus bus) {
        bus.addListener((RegisterKeyMappingsEvent e) -> { e.register(TELA); e.register(Roda.TAB); e.register(TeclaMini.H); });
        TeclaMini.registra();
        // enquanto o escudo voa na cena, o da mão some
        bus.addListener((net.neoforged.fml.event.lifecycle.FMLClientSetupEvent e) -> e.enqueueWork(() -> net.minecraft.client.renderer.item.ItemProperties.register(com.starkinhon.soulsend.Arma.ESCUDO.get(), id("voando"),
                (s, m, q, n) -> q != null && com.starkinhon.poderes.client.teatro.Teatro.armaFora(q) ? 1 : 0)));
        // quem está defendendo segura o escudo de outro jeito (models/item/escudo.json)
        bus.addListener((net.neoforged.fml.event.lifecycle.FMLClientSetupEvent e) -> e.enqueueWork(() -> net.minecraft.client.renderer.item.ItemProperties.register(com.starkinhon.soulsend.Arma.ESCUDO.get(), id("defendendo"),
                (s, m, q, n) -> q != null && com.starkinhon.poderes.client.GuardAnim.active(q, q.tickCount) ? 1 : 0)));
        bus.addListener((RegisterGuiLayersEvent e) -> {
            e.registerAboveAll(id("fala"), Fala::desenha);
            e.registerAboveAll(id("balao"), Balao::desenha);
            e.registerAboveAll(id("luta"), HudLuta::desenha);
            e.registerAboveAll(id("duelo"), HudDuelo::desenha);
            e.registerAboveAll(id("roda"), Roda::desenha);
        });
        bus.addListener((RegisterShadersEvent e) -> {
            try {
                e.registerShader(new ShaderInstance(e.getResourceProvider(), id("boneco"), DefaultVertexFormat.POSITION_TEX_COLOR), q -> Papel.boneco = q);
            } catch (IOException erro) {
                throw new UncheckedIOException(erro);
            }
        });
        bus.addListener((RegisterClientReloadListenersEvent e) -> e.registerReloadListener((ResourceManagerReloadListener) m -> Titulo.esquece()));
        bus.addListener((EntityRenderersEvent.RegisterRenderers e) -> e.registerEntityRenderer(SoulsEnd.tipoClone(), CloneRenderer::new));
        bus.addListener((EntityRenderersEvent.RegisterRenderers e) -> e.registerEntityRenderer(SoulsEnd.tipoCorpo(), CorpoRenderer::new));
        bus.addListener((EntityRenderersEvent.RegisterRenderers e) -> { for (var t : SoulsEnd.tiposLutador()) e.registerEntityRenderer(t.get(), LutadorRenderer::new); });
        bus.addListener((EntityRenderersEvent.AddLayers e) -> { for (var s : e.getSkins()) if (e.getSkin(s) instanceof PlayerRenderer r) { r.addLayer(new CloneRenderer.Racha(r)); r.addLayer(new Selo(r)); } });
        Teatro.palco = NoCliente::palco;
        // um corpo no chão também empresta a pele pras cenas
        Teatro.molde = e -> e instanceof Corpo c ? CorpoRenderer.pele(c) : e instanceof Lutador l ? Vestidos.pele(l.personagem()) : null;
        Teatro.gente = e -> e instanceof AbstractClientPlayer p ? p : e instanceof Lutador l ? LutadorRenderer.corpo(l) : null;
        var jogo = NeoForge.EVENT_BUS;
        jogo.addListener(EventPriority.HIGHEST, HudLuta::camada);
        jogo.addListener(Fala::camera);
        jogo.addListener(EventPriority.HIGHEST, TeclaMini::clique);
        // antes de o jogo olhar as teclas dele
        jogo.addListener((ClientTickEvent.Pre e) -> {
            Minecraft mc = Minecraft.getInstance();
            if (mc.player != null && !Anfitriao.atual.nosso(mc.player)) return;
            while (TELA.consumeClick()) {
                if (TELA.same(mc.options.keySocialInteractions)) while (mc.options.keySocialInteractions.consumeClick());
                if (mc.player != null && mc.screen == null) mc.setScreen(new TelaPersonagens());
            }
        });
        jogo.addListener((ClientTickEvent.Post e) -> {
            Minecraft mc = Minecraft.getInstance();
            // os golpes de quem está no mesmo mundo também ficam ensaiados, pra não aparecerem atrasados
            if (mc.level != null && mc.level.getGameTime() % 20 == 0) for (var q : mc.level.players()) if (!Personagens.de(q.getUUID()).isEmpty()) Teatro.aquece(palco(Personagens.de(q.getUUID())));
            if (mc.level != null && mc.level.getGameTime() % 20 == 15) for (var q : mc.level.entitiesForRendering()) if (q instanceof Lutador l) Teatro.aquece(palco(l.personagem()));
            // os outros dos seis vêm depois, sem pressa: numa luta com amigos alguém troca de personagem ou chega já lutando
            if (mc.level != null && mc.level.getGameTime() % 20 == 5 && (!Dupla.junto() || mc.level.players().stream().anyMatch(q -> !Personagens.de(q.getUUID()).isEmpty())))
                for (String k : Personagens.SEIS) Teatro.aquece(palco(k), false);
            // e os kits que o Fim já tem, pra trocar no TAB sem esperar
            if (mc.level != null && mc.level.getGameTime() % 20 == 10 && Roda.minha()) for (String k : Kit.meus) Teatro.aquece(palco("fim_" + k));
            // quem está com o mini usa as cenas do Clarão, e as do Vanguarda com ele também são de lá
            if (mc.level != null && mc.level.getGameTime() % 20 == 10 && Mini.comigo(mc.player)) Teatro.aquece("cla");
            Roda.tick(mc);
            TeclaMini.tick(mc);
        });
        // quem o Fim matou já está no chão: o boneco que o jogo deita não aparece
        jogo.addListener((RenderPlayerEvent.Pre e) -> { if (e.getEntity().isDeadOrDying() && CorpoRenderer.caido(e.getEntity())) e.setCanceled(true); });
        // armadura e item na mão também somem: pro inimigo não sobra nada
        jogo.addListener((RenderPlayerEvent.Pre e) -> { if (Ocultos.visto(e.getEntity()) && !Ocultos.amigo(e.getEntity(), Minecraft.getInstance().player)) e.setCanceled(true); });
        // no duelo da Dama (e no fim dele, com o dedo ainda apertando) o E não abre o inventário
        jogo.addListener((InputEvent.Key e) -> { if (e.getKey() == GLFW.GLFW_KEY_E && e.getAction() == GLFW.GLFW_PRESS && Minecraft.getInstance().screen == null) Apertos.manda(); });
        jogo.addListener((ScreenEvent.Opening e) -> { if (e.getNewScreen() instanceof EffectRenderingInventoryScreen<?> && (Apertos.noDuelo() || HudDuelo.naTela())) e.setCanceled(true); });
        jogo.addListener((ClientPlayerNetworkEvent.LoggingOut e) -> {
            Ocultos.esquece();
            com.starkinhon.soulsend.Recados.DITAS.clear();
            Personagens.esquece();
            Apertos.esqueceDuelo();
            HudDuelo.esquece();
            Kit.esquece();
        });
    }
}
