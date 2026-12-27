package com.pato0139.dedsafio;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public final class ModSounds {
    private static final Identifier ID =
            Identifier.fromNamespaceAndPath(DedsafioMod.MOD_ID, "dragon_totem.use");

    public static final SoundEvent DRAGON_TOTEM_USE = Registry.register(
            BuiltInRegistries.SOUND_EVENT, ID, SoundEvent.createVariableRangeEvent(ID));

    public static void init() {}

    private ModSounds() {}
}
