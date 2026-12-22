package com.starmeow.smc.client.gui;

import com.starmeow.smc.core.DoppelgangerArmorTooltip;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.core.NonNullList;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

public class ClientDoppelgangerArmorTooltip implements ClientTooltipComponent {

    public static final ResourceLocation TEXTURE_LOCATION = new ResourceLocation("textures/gui/container/bundle.png");
    private final NonNullList<ItemStack> items;

    public ClientDoppelgangerArmorTooltip(DoppelgangerArmorTooltip tooltip) {
        this.items = tooltip.items();
    }

    @Override
    public int getHeight() {
        return 20;
    }

    @Override
    public int getWidth(Font font) {
        return 74;
    }

    @Override
    public void renderImage(Font font, int x, int y, GuiGraphics graphics) {
        for (int i = 0; i < 4; i++) {
            int slotX = x + i * 18;
            graphics.blit(TEXTURE_LOCATION, slotX, y, 0, 0, 18, 20, 128, 128);
            if (i < this.items.size()) {
                ItemStack stack = this.items.get(i);
                if (!stack.isEmpty()) {
                    graphics.renderItem(stack, slotX + 1, y + 1);
                    graphics.renderItemDecorations(
                            font, stack,
                            slotX + 1, y + 1
                    );
                }
            }
        }
    }
}