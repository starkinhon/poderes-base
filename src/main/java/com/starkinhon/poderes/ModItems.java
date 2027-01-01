package com.starkinhon.poderes;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(PoderesMod.MODID);
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, PoderesMod.MODID);

    public static final DeferredItem<Item> DUMMY_EGG = ITEMS.register("dummy_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.DUMMY, 0xC8A165, 0x6B4A2B, new Item.Properties()));
    public static final DeferredItem<Item> DUMMY_ATTACKER_EGG = ITEMS.register("dummy_attacker_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.DUMMY_ATTACKER, 0xC8A165, 0xC0392B, new Item.Properties()));

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TAB = TABS.register("principal",
            () -> CreativeModeTab.builder().title(Component.translatable("itemGroup.poderes"))
                    .icon(() -> DUMMY_EGG.get().getDefaultInstance())
                    .displayItems((params, out) -> {
                        out.accept(DUMMY_EGG.get());
                        out.accept(DUMMY_ATTACKER_EGG.get());
                    }).build());

    private ModItems() {
    }
}
