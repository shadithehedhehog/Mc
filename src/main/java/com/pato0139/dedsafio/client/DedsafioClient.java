package com.pato0139.dedsafio.client;

import com.pato0139.dedsafio.item.ModItems;
import com.pato0139.dedsafio.network.DragonTotemPayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.world.item.ItemStack;

public class DedsafioClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // 26.2: gameRenderer.displayItemActivation (en 26.3 pasa a LocalPlayer)
        ClientPlayNetworking.registerGlobalReceiver(DragonTotemPayload.TYPE, (payload, context) ->
                context.client().gameRenderer.displayItemActivation(new ItemStack(ModItems.DRAGON_TOTEM)));
    }
}
