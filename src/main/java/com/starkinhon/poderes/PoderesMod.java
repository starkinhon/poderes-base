package com.starkinhon.poderes;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;
import com.starkinhon.poderes.combat.BlockRules;
import com.starkinhon.poderes.combat.BlocosVoando;
import com.starkinhon.poderes.combat.Hurl;
import com.starkinhon.poderes.fx.ModParticles;
import com.starkinhon.poderes.mixin.RangedAttributeAccessor;
import com.starkinhon.poderes.network.ModPayloads;
import com.starkinhon.poderes.power.PowerEvents;
import com.starkinhon.poderes.skill.SkillSpecs;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;

// The combat and movement of Souls: Battlegrounds on their own, as the ground for original powers.
@Mod(PoderesMod.MODID)
public class PoderesMod {
    public static final String MODID = "poderes";
    public static final Logger LOGGER = LogUtils.getLogger();
    private static final double MAX_HEALTH_CAP = 100000;

    public PoderesMod(IEventBus bus) {
        ModAttachments.ATTACHMENT_TYPES.register(bus);
        ModEffects.MOB_EFFECTS.register(bus);
        ModSounds.SOUND_EVENTS.register(bus);
        ModParticles.PARTICLE_TYPES.register(bus);
        ModEntities.ENTITY_TYPES.register(bus);
        ModItems.ITEMS.register(bus);
        ModItems.TABS.register(bus);
        bus.addListener(ModEntities::attributes);
        bus.addListener(ModPayloads::register);
        NeoForge.EVENT_BUS.addListener(PoderesCommand::register);
        BlockRules.init();
        Hurl.init();
        BlocosVoando.init();
        PowerEvents.register();
        raiseHealthCap();
        com.starkinhon.poderes.teatro.Tc.blocosDoJogo = true;
    }

    // Vanilla stops max health at 1024 and the strongest tier has 1800.
    private static void raiseHealthCap() {
        if (Attributes.MAX_HEALTH.value() instanceof RangedAttribute ranged) {
            ((RangedAttributeAccessor) ranged).poderes$setMaxValue(MAX_HEALTH_CAP);
        }
    }
}
