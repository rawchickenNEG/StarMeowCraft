package com.starmeow.smc.core;

import net.minecraft.core.NonNullList;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;

public record DoppelgangerArmorTooltip(NonNullList<ItemStack> items) implements TooltipComponent {
}