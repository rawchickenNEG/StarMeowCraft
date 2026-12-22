package com.starmeow.smc.items;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import javax.annotation.Nullable;
import java.util.List;

public class PokeBallItem extends Item {
    public PokeBallItem(Properties p_41383_) {
        super(p_41383_);
    }

    public static boolean hasStoredEntity(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        return tag != null && tag.contains("StoredEntity", Tag.TAG_COMPOUND);
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity target, InteractionHand hand) {
        Level level = player.level();

        if (hasStoredEntity(stack)){
            return InteractionResult.PASS;
        }
        if (target instanceof Player || !target.isAlive()) {
            return InteractionResult.PASS;
        }
        if (target.isPassenger() || target.isVehicle()) {
            return InteractionResult.PASS;
        }

        if (!level.isClientSide()) {
            CompoundTag entityTag = new CompoundTag();

            if (!target.save(entityTag)) {
                return InteractionResult.FAIL;
            }
            ItemStack result = player.getItemInHand(hand).copy();

            CompoundTag tag = result.getOrCreateTag();
            tag.put("StoredEntity", entityTag);
            tag.putString("StoredEntityName", Component.Serializer.toJson(target.getDisplayName()));

            player.setItemInHand(hand, result);

            target.discard();
            level.playSound(null, player.getOnPos(), SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS, 1.0F, 1.5F);
            player.getInventory().setChanged();
        }

        return InteractionResult.sidedSuccess(level.isClientSide());
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {

        ItemStack stack = context.getItemInHand();
        Level level = context.getLevel();

        if (!hasStoredEntity(stack)) {
            return InteractionResult.PASS;
        }

        if (level instanceof ServerLevel serverLevel) {
            CompoundTag tag = stack.getOrCreateTag();

            CompoundTag entityTag = tag.getCompound("StoredEntity").copy();
            entityTag.remove("Pos");
            entityTag.remove("Motion");
            entityTag.remove("FallDistance");
            entityTag.remove("Passengers");

            BlockPos pos = context.getClickedPos().relative(context.getClickedFace());
            Entity entity = EntityType.create(entityTag, serverLevel).orElse(null);

            if (!(entity instanceof LivingEntity living)) {
                return InteractionResult.FAIL;
            }
            living.moveTo(pos.getX() + 0.5D, pos.getY(), pos.getZ() + 0.5D, context.getRotation(), 0.0F);

            living.setDeltaMovement(0, 0, 0);
            living.fallDistance = 0.0F;

            if (!serverLevel.noCollision(living)) {
                return InteractionResult.FAIL;
            }
            if (!serverLevel.addFreshEntity(living)) {
                return InteractionResult.FAIL;
            }
            tag.remove("StoredEntity");
            tag.remove("StoredEntityName");
            level.playSound(null, pos, SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS, 1.0F, 0.8F);

            if (context.getPlayer() != null) {
                context.getPlayer().getInventory().setChanged();
            }
        }

        return InteractionResult.sidedSuccess(level.isClientSide());
    }

    public boolean isFoil(ItemStack p_41453_) {
        CompoundTag tag = p_41453_.getOrCreateTag();
        return tag.contains("StoredEntity");
    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public void appendHoverText(ItemStack stack, @Nullable Level worldIn, List<Component> tooltip, TooltipFlag flagIn)
    {
        CompoundTag tag = stack.getOrCreateTag();
        MutableComponent name = Component.Serializer.fromJson(tag.getString("StoredEntityName"));
        MutableComponent shownName = name != null ? name : Component.translatable("tooltip.smc.poke_ball_empty");
        tooltip.add(Component.translatable("tooltip.smc.poke_ball").withStyle(ChatFormatting.BLUE));
        tooltip.add(Component.translatable("tooltip.smc.poke_ball_1").withStyle(ChatFormatting.DARK_AQUA).append(shownName.withStyle(ChatFormatting.YELLOW)));
    }
}