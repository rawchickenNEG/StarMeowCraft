package com.starmeow.smc.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.starmeow.smc.helper.CuriosHelper;
import com.starmeow.smc.helper.EntityHelper;
import com.starmeow.smc.init.ItemRegistry;
import net.minecraft.core.NonNullList;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import top.theillusivec4.curios.Curios;

@Mixin(Player.class)
public class PlayerMixin {
    @Inject(method = "tryToStartFallFlying", at = @At("HEAD"), cancellable = true)
    private void smc$changeFallFlyingState(CallbackInfoReturnable<Boolean> cir){
        Player player = (Player)(Object)this;
        if (!player.onGround() && !player.isFallFlying() && !player.isInWater() && !player.hasEffect(MobEffects.LEVITATION)) {
            if (CuriosHelper.hasCharm(player, ItemRegistry.DIVINE_WING.get())) {

                System.out.println("SMC: tryToStartFallFlying");

                player.startFallFlying();
                cir.setReturnValue(true);
            }
        }
    }

    @Unique
    private boolean smc$swappingArmor = false;

    @WrapMethod(
            method = "actuallyHurt(Lnet/minecraft/world/damagesource/DamageSource;F)V"
    )
    private void smc$hurtWithStoredArmor(DamageSource source, float amount, Operation<Void> original) {
        Player player = (Player) (Object) this;
        if (!(player instanceof ServerPlayer serverPlayer) || smc$swappingArmor || amount <= 0) {
            original.call(source, amount);
            return;
        }
        if (!CuriosHelper.hasCharm(player, ItemRegistry.DOPPELGANGER.get())) {
            original.call(source, amount);
            return;
        }
        smc$swappingArmor = true;
        ItemStack storage = CuriosHelper.getCharm(player, ItemRegistry.DOPPELGANGER.get());
        try {
            EntityHelper.runWithArmor(
                    serverPlayer,
                    storage,
                    () -> original.call(source, amount)
            );
        } finally {
            smc$swappingArmor = false;
        }
    }
}
