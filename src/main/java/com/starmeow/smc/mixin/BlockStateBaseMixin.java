package com.starmeow.smc.mixin;

import com.starmeow.smc.config.Config;
import com.starmeow.smc.items.BarrierPickaxeItem;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.EntityCollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockBehaviour.BlockStateBase.class)
public abstract class BlockStateBaseMixin {

    @Inject(
        method = "getDestroyProgress",
        at = @At("HEAD"),
        cancellable = true
    )
    private void smc$instantBreak(Player player, BlockGetter level, BlockPos pos, CallbackInfoReturnable<Float> cir) {

        BlockState state = (BlockState) (Object) this;
        // 禁止破坏具有方块实体且硬度小于0的方块
        if (!Config.BARRIER_PICKAXE_BLOCKENTITY.get() && (state.hasBlockEntity() && state.getDestroySpeed(level, pos) < 0.0F)) return;

        if (player.getMainHandItem().getItem() instanceof BarrierPickaxeItem) {
            cir.setReturnValue(1.0F);
        }
    }

}
