package com.pato0139.dedsafio.network;

import com.pato0139.dedsafio.DedsafioMod;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record DragonTotemPayload() implements CustomPacketPayload {
    public static final DragonTotemPayload INSTANCE = new DragonTotemPayload();
    public static final Type<DragonTotemPayload> TYPE = new Type<>(
            Identifier.fromNamespaceAndPath(DedsafioMod.MOD_ID, "totem_animation"));
    public static final StreamCodec<RegistryFriendlyByteBuf, DragonTotemPayload> CODEC =
            StreamCodec.unit(INSTANCE);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
