package com.starmeow.smc.mixin;

import com.starmeow.smc.init.EnchantmentRegistry;
import com.starmeow.smc.init.ItemRegistry;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemEntity.class)
public abstract class ItemEntityMixin {
    @Shadow
    public abstract ItemStack getItem();

    @Inject(method = "fireImmune", at = @At("HEAD"), cancellable = true)
    private void smc$fireImmune(CallbackInfoReturnable<Boolean> cir){
        ItemEntity item = (ItemEntity)(Object)this;
        if(item.getItem().getEnchantmentLevel(EnchantmentRegistry.NEHTERITE_CLADDING.get()) > 0){
            cir.setReturnValue(true);
        }
    }

    @Inject(
        method = "hurt",
        at = @At("HEAD"),
        cancellable = true,
        require = 0
    )
    private void cm$hasEtheriteUnbreakable(DamageSource p_32013_, float p_32014_, CallbackInfoReturnable<Boolean> cir) {
        ItemEntity itemEntity = (ItemEntity)(Object)this;
        ItemStack itemStack = itemEntity.getItem();
        if(itemStack.is(ItemRegistry.MINI_BEDROCK.get())|| itemStack.is(ItemRegistry.BARRIER_PICKAXE.get())){
            cir.setReturnValue(false);
        }
    }
}
