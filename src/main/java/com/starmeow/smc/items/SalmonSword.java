package com.starmeow.smc.items;

import com.starmeow.smc.config.Config;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import javax.annotation.Nullable;
import java.util.List;

public class SalmonSword extends SwordItem {
    public SalmonSword(Tier p_43269_, int p_43270_, float p_43271_, Properties p_43272_) {
        super(p_43269_, p_43270_, p_43271_, p_43272_);
    }

    @OnlyIn(Dist.CLIENT)
    public void appendHoverText(ItemStack stack, @Nullable Level worldIn, List<Component> tooltip, TooltipFlag flagIn)
    {
        tooltip.add(Component.translatable("tooltip.smc.salmon_sword").withStyle(ChatFormatting.BLUE));
        if(Config.SALMON_SWORD_ABILITY.get()){
            tooltip.add(Component.translatable("tooltip.smc.salmon_sword_1", Config.SALMON_SWORD_PERCENTAGE.get() * 100, "%").withStyle(ChatFormatting.DARK_PURPLE));
        }else{
            tooltip.add(Component.translatable("tooltip.smc.frostium_axe").withStyle(ChatFormatting.BLUE));
        }
    }
}
