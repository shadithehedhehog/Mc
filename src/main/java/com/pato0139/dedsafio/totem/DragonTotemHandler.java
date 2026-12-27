package com.pato0139.dedsafio.totem;

import com.pato0139.dedsafio.network.DragonTotemPayload;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.PowerParticleOption;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

public final class DragonTotemHandler {
    private static final double RADIUS = 5.5;
    private static final double FORCE = 1.6;

    public static void trigger(Player player, ItemStack stack) {
        if (!(player instanceof ServerPlayer serverPlayer)) return;
        ServerLevel level = (ServerLevel) serverPlayer.level();

        serverPlayer.awardStat(Stats.ITEM_USED.get(stack.getItem()));
        stack.shrink(1);

        float health = Math.max(6.0f, serverPlayer.getMaxHealth() * 0.3f);
        serverPlayer.setHealth(health); // setHealth ya limita al máximo
        serverPlayer.removeAllEffects();
        serverPlayer.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 120, 0));
        serverPlayer.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 80, 0));

        pushAway(level, serverPlayer);

        level.playSound(null, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(),
                SoundEvents.ENDER_DRAGON_FLAP, SoundSource.PLAYERS, 1.0f, 1.0f);
        level.sendParticles(PowerParticleOption.create(ParticleTypes.DRAGON_BREATH, 1.0f),
                serverPlayer.getX(), serverPlayer.getY() + 0.8, serverPlayer.getZ(),
                30, 1.2, 0.4, 1.2, 0.02);

        // Sonido y partículas del tótem vanilla (las ven y oyen los jugadores cercanos)
        level.playSound(null, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(),
                SoundEvents.TOTEM_USE, SoundSource.PLAYERS, 1.0f, 1.0f);
        level.sendParticles(ParticleTypes.TOTEM_OF_UNDYING,
                serverPlayer.getX(), serverPlayer.getY() + 1.0, serverPlayer.getZ(),
                60, 0.4, 0.6, 0.4, 0.5);

        if (ServerPlayNetworking.canSend(serverPlayer, DragonTotemPayload.TYPE)) {
            ServerPlayNetworking.send(serverPlayer, DragonTotemPayload.INSTANCE);
        }
    }

    private static void pushAway(ServerLevel level, ServerPlayer source) {
        for (LivingEntity target : level.getEntitiesOfClass(LivingEntity.class,
                source.getBoundingBox().inflate(RADIUS),
                e -> e != source && e.isAlive() && !e.isSpectator())) {
            double distance = target.distanceTo(source);
            if (distance > RADIUS) continue;

            Vec3 away = new Vec3(target.getX() - source.getX(), 0, target.getZ() - source.getZ());
            away = away.lengthSqr() < 1.0e-4 ? new Vec3(1, 0, 0) : away.normalize();
            // 100 % en el centro, 40 % en el borde
            double force = FORCE * (1.0 - 0.6 * distance / RADIUS);
            target.push(away.x * force, 0.35, away.z * force);

            // Los jugadores simulan su propio movimiento: hay que avisarles
            if (target instanceof ServerPlayer other) {
                other.connection.send(new ClientboundSetEntityMotionPacket(other));
            }
        }
    }

    private DragonTotemHandler() {}
}
