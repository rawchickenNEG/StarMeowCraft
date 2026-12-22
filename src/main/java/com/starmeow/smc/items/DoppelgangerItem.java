package com.starmeow.smc.items;

import com.starmeow.smc.core.DoppelgangerArmorTooltip;
import com.starmeow.smc.mixin.LivingEntityInvoker;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.Optional;
import java.util.stream.Stream;

public class DoppelgangerItem extends TippedItems{
    public DoppelgangerItem(Properties p_41383_) {
        super(p_41383_);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide()) {
            NonNullList<ItemStack> storedArmor = getStoredArmor(stack);
            NonNullList<ItemStack> playerArmor = NonNullList.withSize(4, ItemStack.EMPTY);
            for (int i = 0; i < 4; i++) {
                playerArmor.set(i, player.getInventory().getArmor(i));
                player.setItemSlot(EquipmentSlot.byTypeAndIndex(EquipmentSlot.Type.ARMOR, i), storedArmor.get(i));
            }
            setStoredArmor(stack, playerArmor);
            ((LivingEntityInvoker) player).invokeDetectEquipmentUpdates();
            player.getInventory().setChanged();
        }

        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    public static NonNullList<ItemStack> getStoredArmor(ItemStack stack) {
        NonNullList<ItemStack> armor = NonNullList.withSize(4, ItemStack.EMPTY);
        CompoundTag tag = stack.getTag();
        if (tag != null) {
            ListTag listTag = tag.getList("Items", 10);
            for (int i = 0; i < Math.min(4, listTag.size()); i++) {
                armor.set(i, ItemStack.of(listTag.getCompound(i)));
            }
        }
        return armor;
    }

    public static int getArmorValueForDisplay(ItemStack stack){
        NonNullList<ItemStack> armors = getStoredArmor(stack);
        int i = 0;
        for(ItemStack armorStack : armors){
            if (armorStack.getItem() instanceof ArmorItem armor) {
                i += armor.getDefense();
                i += Math.round(armor.getToughness());
            }
        }
        return i;
    }

    public static void setStoredArmor(ItemStack stack, NonNullList<ItemStack> armor) {
        ListTag listTag = new ListTag();
        for (int i = 0; i < 4; i++) {
            listTag.add(armor.get(i).save(new CompoundTag()));
        }
        stack.getOrCreateTag().put("Items", listTag);
    }

    public static boolean hasStoredArmor(ItemStack stack) {
        for (ItemStack armor : getStoredArmor(stack)) {
            if (!armor.isEmpty()) {
                return true;
            }
        }
        return false;
    }



    private static Stream<ItemStack> getContents(ItemStack p_150783_) {
        CompoundTag compoundtag = p_150783_.getTag();
        if (compoundtag == null) {
            return Stream.empty();
        } else {
            ListTag listtag = compoundtag.getList("Items", 10);
            return listtag.stream().map(CompoundTag.class::cast).map(ItemStack::of);
        }
    }

    public Optional<TooltipComponent> getTooltipImage(ItemStack p_150775_) {
        NonNullList<ItemStack> nonnulllist = NonNullList.create();
        getContents(p_150775_).forEach(nonnulllist::add);
        return Optional.of(new DoppelgangerArmorTooltip(nonnulllist));
    }
}
