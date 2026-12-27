package com.pato0139.dedsafio.mixin;

import com.pato0139.dedsafio.item.ModItems;
import com.pato0139.dedsafio.totem.DragonTotemHandler;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
    @Inject(method = "checkTotemDeathProtection", at = @At("HEAD"), cancellable = true)
    private void dedsafio$dragonTotem(DamageSource source, CallbackInfoReturnable<Boolean> cir) {
        if (!((Object) this instanceof ServerPlayer player)) return;
        if (source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) return; // /kill, vacío

        for (InteractionHand hand : InteractionHand.values()) {
            ItemStack stack = player.getItemInHand(hand);
            if (stack.is(ModItems.DRAGON_TOTEM)) {
                DragonTotemHandler.trigger(player, stack);
                cir.setReturnValue(true);
                return;
            }
            // Un tótem vanilla en la mano principal tiene prioridad
            if (stack.has(DataComponents.DEATH_PROTECTION)) return;
        }
    }
}
