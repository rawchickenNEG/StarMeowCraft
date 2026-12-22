package com.starmeow.smc.events;

import com.mojang.blaze3d.platform.Lighting;
import com.mojang.logging.LogUtils;
import com.starmeow.smc.StarMeowCraft;
import com.starmeow.smc.client.gui.ClientDoppelgangerArmorTooltip;
import com.starmeow.smc.client.renderer.item.DivineHaloCuriosRenderer;
import com.starmeow.smc.client.renderer.item.DivineWingCuriosRenderer;
import com.starmeow.smc.client.renderer.item.FoxTailCuriosRenderer;
import com.starmeow.smc.client.renderer.item.RedFrameGlassesCuriosRenderer;
import com.starmeow.smc.config.Config;
import com.starmeow.smc.core.DoppelgangerArmorTooltip;
import com.starmeow.smc.init.BlockRegistry;
import com.starmeow.smc.init.ItemRegistry;
import com.starmeow.smc.init.SMCWoodTypes;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterClientTooltipComponentFactoriesEvent;
import net.minecraftforge.client.event.RegisterItemDecorationsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import top.theillusivec4.curios.api.client.CuriosRendererRegistry;

@Mod.EventBusSubscriber(modid = StarMeowCraft.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientEvents {
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event)
    {
        LogUtils.getLogger().info("Meow~");

        ItemBlockRenderTypes.setRenderLayer(BlockRegistry.POTTED_BROCCOLI.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(BlockRegistry.CALIBUR_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(BlockRegistry.FROST_BERRY_BUSH.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(BlockRegistry.THIN_CLOUD.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(BlockRegistry.THIN_CIRRUS_CLOUD.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(BlockRegistry.SALT_FISH_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(BlockRegistry.SALT_FISH_PIE_BLOCK.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(BlockRegistry.KNIFE.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(BlockRegistry.CLEAVER.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(BlockRegistry.ROAD_SIGN.get(), RenderType.cutout());

        CuriosRendererRegistry.register(ItemRegistry.DIVINE_WING.get(), DivineWingCuriosRenderer::new);
        CuriosRendererRegistry.register(ItemRegistry.DIVINE_HALO.get(), DivineHaloCuriosRenderer::new);
        CuriosRendererRegistry.register(ItemRegistry.FOX_TAIL.get(), FoxTailCuriosRenderer::new);
        CuriosRendererRegistry.register(ItemRegistry.RED_FRAME_GLASSES.get(), RedFrameGlassesCuriosRenderer::new);
        CuriosRendererRegistry.register(ItemRegistry.CREATIVE_HALO.get(), DivineHaloCuriosRenderer::new);

        Sheets.addWoodType(SMCWoodTypes.BROCCOLI);

        if(Config.LAVA_TRANSPARENT.get()){
            ItemBlockRenderTypes.setRenderLayer(Fluids.LAVA, RenderType.translucent());
        }
    }

    @SubscribeEvent
    public static void registerTooltip(RegisterClientTooltipComponentFactoriesEvent event) {
        event.register(DoppelgangerArmorTooltip.class, ClientDoppelgangerArmorTooltip::new);
    }
    @SubscribeEvent
    public static void registerItemDecorations(
            RegisterItemDecorationsEvent event) {

        event.register(
                ItemRegistry.ICON_BLOCK.get(),
                (graphics, font, stack, x, y) -> {
                    renderSmallItem(graphics, new ItemStack(ItemRegistry.SMC_ICON.get()), x, y);
                    return true;
                }
        );
        event.register(
                ItemRegistry.ICON_COMPAT.get(),
                (graphics, font, stack, x, y) -> {
                    renderSmallItem(graphics, new ItemStack(ItemRegistry.SMC_ICON.get()), x, y);
                    return true;
                }
        );
        event.register(
                ItemRegistry.ICON_FOOD.get(),
                (graphics, font, stack, x, y) -> {
                    renderSmallItem(graphics, new ItemStack(ItemRegistry.SMC_ICON.get()), x, y);
                    return true;
                }
        );
        event.register(
                ItemRegistry.ICON_GEAR.get(),
                (graphics, font, stack, x, y) -> {
                    renderSmallItem(graphics, new ItemStack(ItemRegistry.SMC_ICON.get()), x, y);
                    return true;
                }
        );
    }

    public static void renderSmallItem(GuiGraphics graphics, ItemStack stack, int x, int y) {

        if (stack.isEmpty()) return;

        float scale = 0.5F;
        float offset = 16.0F * (1.0F - scale);

        graphics.flush();
        graphics.pose().pushPose();

        try {
            graphics.pose().translate(x + offset, y + offset, 155);
            graphics.pose().scale(scale, scale, scale);
            Lighting.setupForFlatItems();
            graphics.renderItem(stack, 0, 0);
            graphics.flush();
        } finally {
            graphics.pose().popPose();
            Lighting.setupFor3DItems();
        }
    }
}
