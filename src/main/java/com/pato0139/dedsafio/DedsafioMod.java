package com.pato0139.dedsafio;

import com.pato0139.dedsafio.item.ModItems;
import com.pato0139.dedsafio.network.DragonTotemPayload;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;

public class DedsafioMod implements ModInitializer {
    public static final String MOD_ID = "dedsafio";

    @Override
    public void onInitialize() {
        ModItems.init();
        ModSounds.init();
        PayloadTypeRegistry.clientboundPlay().register(DragonTotemPayload.TYPE, DragonTotemPayload.CODEC);
    }
}
