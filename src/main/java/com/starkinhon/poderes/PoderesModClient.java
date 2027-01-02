package com.starkinhon.poderes;

import java.util.List;
import java.util.function.Supplier;

import com.starkinhon.poderes.client.BaseAttacks;
import com.starkinhon.poderes.client.CombatInput;
import com.starkinhon.poderes.client.CutsceneCamera;
import com.starkinhon.poderes.client.DummyRenderer;
import com.starkinhon.poderes.client.Keybinds;
import com.starkinhon.poderes.client.MovementInput;
import com.starkinhon.poderes.client.PunchInput;
import com.starkinhon.poderes.client.ScreenShake;
import com.starkinhon.poderes.client.ShoulderCam;
import com.starkinhon.poderes.client.SkillAnimations;
import com.starkinhon.poderes.client.StaminaBar;
import com.starkinhon.poderes.client.StatusBars;
import com.starkinhon.poderes.client.SuperJumpClient;
import com.starkinhon.poderes.client.compat.IrisCompat;
import com.starkinhon.poderes.client.fx.FxConfig;
import com.starkinhon.poderes.client.fx.FxShaders;
import com.starkinhon.poderes.client.fx.FxWorld;
import com.starkinhon.poderes.client.fx.PunchFxRenderer;
import com.starkinhon.poderes.client.fx.ScreenFx;
import com.starkinhon.poderes.client.fx.SkillAudio;
import com.starkinhon.poderes.client.fx.SkillEffects;
import com.starkinhon.poderes.client.fx.palco.Palco;
import com.starkinhon.poderes.client.teatro.Teatro;
import com.starkinhon.poderes.client.fx.SmokeParticle;
import com.starkinhon.poderes.client.fx.SoulParticle;
import com.starkinhon.poderes.fx.ModParticles;
import com.starkinhon.poderes.fx.SoulParticleOptions;

import net.minecraft.client.Minecraft;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.client.event.MovementInputUpdateEvent;
import net.neoforged.neoforge.client.event.RegisterClientReloadListenersEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.client.event.RenderGuiLayerEvent;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import net.neoforged.neoforge.client.event.RenderLivingEvent;
import net.neoforged.neoforge.client.event.ViewportEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import net.neoforged.neoforge.common.NeoForge;

// Everything that only exists on the player's side: keys, camera, bars, animations and effects.
@Mod(value = PoderesMod.MODID, dist = Dist.CLIENT)
public class PoderesModClient {
    public PoderesModClient(IEventBus modBus, ModContainer container) {
        container.registerConfig(ModConfig.Type.CLIENT, FxConfig.SPEC);
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
        modBus.addListener(FxShaders::onRegisterShaders);
        modBus.addListener(PoderesModClient::reload);
        modBus.addListener(PoderesModClient::keys);
        modBus.addListener(PoderesModClient::layers);
        modBus.addListener(PoderesModClient::particles);
        modBus.addListener(PoderesModClient::renderers);

        IEventBus bus = NeoForge.EVENT_BUS;
        bus.addListener(PoderesModClient::tickPre);
        bus.addListener(PoderesModClient::tickPost);
        bus.addListener(ClientTickEvent.Post.class, ShoulderCam::tick);
        bus.addListener(ClientTickEvent.Post.class, PunchInput::tick);
        bus.addListener(InputEvent.InteractionKeyMappingTriggered.class, PunchInput::onInteraction);
        bus.addListener(MovementInputUpdateEvent.class, SuperJumpClient::onMovementInput);

        // First of every stage event: is it a shader pack's shadow pass?
        bus.addListener(EventPriority.HIGHEST, false, RenderLevelStageEvent.class, IrisCompat::onStage);
        bus.addListener(RenderLevelStageEvent.class, event -> {
            if (!IrisCompat.shadowPassNow()) {
                StaminaBar.onRenderLevel(event);
                FxWorld.onRenderLevel(event);
            }
        });
        bus.addListener(ScreenFx::onComputeFov);
        bus.addListener(EventPriority.LOWEST, ViewportEvent.ComputeFov.class, ShoulderCam::onFov);
        bus.addListener(RenderLivingEvent.Pre.class, ShoulderCam::onRenderLiving);
        bus.addListener(RenderLivingEvent.Pre.class, event -> {
            if (Teatro.emCena(event.getEntity(), event.getPartialTick())) {
                event.setCanceled(true);
            }
        });
        bus.addListener(net.neoforged.neoforge.client.event.RenderHandEvent.class, event -> {
            if (Teatro.deFora()) {
                event.setCanceled(true);
            }
        });
        bus.addListener(ViewportEvent.ComputeFov.class, event -> {
            if (event.usedConfiguredFov()) {
                event.setFOV(Teatro.fov(event.getFOV()));
            }
        });
        bus.addListener(RenderGuiLayerEvent.Pre.class, StatusBars::onRenderLayer);
        bus.addListener(RenderGuiLayerEvent.Post.class, StatusBars::onRenderLayerPost);

        bus.addListener(ShoulderCam::onLogin);
        bus.addListener(PoderesModClient::newBody);
        bus.addListener(PoderesModClient::leftWorld);
    }

    private static void reload(RegisterClientReloadListenersEvent event) {
        event.registerReloadListener((ResourceManagerReloadListener) Palco::carrega);
        event.registerReloadListener((ResourceManagerReloadListener) m -> Teatro.recarrega());
    }

    private static void keys(RegisterKeyMappingsEvent event) {
        // the host's keys are already registered by it, and the camera over the shoulder is its own
        Keybinds.ALL.stream().filter(k -> k.getName().startsWith("key.poderes.")).forEach(event::register);
        if (!com.starkinhon.poderes.power.Anfitriao.atual.tem()) {
            event.register(ShoulderCam.SWAP_SHOULDER);
        }
    }

    private static void layers(RegisterGuiLayersEvent event) {
        event.registerAbove(VanillaGuiLayers.CROSSHAIR, id("combat_crosshair"), ShoulderCam::renderCrosshair);
        event.registerAboveAll(id("base_attacks"), BaseAttacks::render);
        event.registerAboveAll(id("stamina_bar"), StaminaBar::render);
        event.registerBelowAll(id("screen_fx"), ScreenFx::renderGui);
    }

    private static void particles(RegisterParticleProvidersEvent event) {
        for (Supplier<ParticleType<SoulParticleOptions>> type : List.of(ModParticles.FLAME, ModParticles.SOUL_FLAME, ModParticles.DUST, ModParticles.SMOKE,
                ModParticles.LAVA, ModParticles.PUFF, ModParticles.STREAK, ModParticles.FIST, ModParticles.RING)) {
            event.registerSpriteSet(type.get(), SoulParticle.Provider::new);
        }
        event.registerSpecial(ModParticles.SMOKE_FX.get(), new SmokeParticle.Provider());
    }

    private static void renderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.DUMMY.get(), context -> new DummyRenderer<>(context, "steve"));
        event.registerEntityRenderer(ModEntities.DUMMY_ATTACKER.get(), context -> new DummyRenderer<>(context, "kai"));
    }

    private static void tickPre(ClientTickEvent.Pre event) {
        MovementInput.tickPre();
        CombatInput.tickPre();
    }

    private static void tickPost(ClientTickEvent.Post event) {
        MovementInput.tickPost();
        Keybinds.tick();
        // Paused, the effects hold still too.
        if (Minecraft.getInstance().isPaused()) {
            return;
        }
        ScreenShake.tick();
        ScreenFx.tick();
        Palco.tick();
        Teatro.tick();
        SkillEffects.tick();
        SkillAudio.tick();
    }

    // Respawning keeps the entity id with a new body (clock back to 0): drop the poses of the move it died in.
    private static void newBody(ClientPlayerNetworkEvent.Clone event) {
        SkillAnimations.forget(event.getOldPlayer().getId());
        SkillAnimations.forget(event.getNewPlayer().getId());
    }

    private static void leftWorld(ClientPlayerNetworkEvent.LoggingOut event) {
        SkillAnimations.clear();
        Teatro.limpa();
        SkillEffects.clear();
        PunchFxRenderer.clear();
        ScreenFx.clear();
        ScreenShake.clear();
        CutsceneCamera.reset();
    }

    private static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(PoderesMod.MODID, path);
    }
}
