package com.pato0139.dedsafio.item;

import com.pato0139.dedsafio.DedsafioMod;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public final class ModItems {
    private static final ResourceKey<Item> DRAGON_TOTEM_KEY = ResourceKey.create(
            Registries.ITEM, Identifier.fromNamespaceAndPath(DedsafioMod.MOD_ID, "dragon_totem"));

    public static final Item DRAGON_TOTEM = Registry.register(
            BuiltInRegistries.ITEM, DRAGON_TOTEM_KEY,
            new Item(new Item.Properties().setId(DRAGON_TOTEM_KEY).stacksTo(1).rarity(Rarity.EPIC)));

    public static void init() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT)
                .register(output -> output.accept(DRAGON_TOTEM));
    }

    private ModItems() {}
}
