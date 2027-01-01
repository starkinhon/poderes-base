package com.starkinhon.poderes;

import java.util.function.Supplier;

import com.starkinhon.poderes.dummy.AttackerDummy;
import com.starkinhon.poderes.dummy.TrainingDummy;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(Registries.ENTITY_TYPE, PoderesMod.MODID);

    // Training dummy: takes everything, never dies, shows the damage.
    public static final Supplier<EntityType<TrainingDummy>> DUMMY = ENTITY_TYPES.register("dummy",
            () -> dummy(EntityType.Builder.of(TrainingDummy::new, MobCategory.MISC)).build("dummy"));
    // The same one, punching back on a steady rhythm.
    public static final Supplier<EntityType<AttackerDummy>> DUMMY_ATTACKER = ENTITY_TYPES.register("dummy_attacker",
            () -> dummy(EntityType.Builder.of(AttackerDummy::new, MobCategory.MISC)).build("dummy_attacker"));

    private ModEntities() {
    }

    private static <T extends net.minecraft.world.entity.Entity> EntityType.Builder<T> dummy(EntityType.Builder<T> builder) {
        return builder.sized(0.6f, 1.8f).eyeHeight(1.62f).fireImmune().clientTrackingRange(10);
    }

    public static void attributes(EntityAttributeCreationEvent event) {
        event.put(DUMMY.get(), TrainingDummy.createAttributes().build());
        event.put(DUMMY_ATTACKER.get(), TrainingDummy.createAttributes().build());
    }
}
