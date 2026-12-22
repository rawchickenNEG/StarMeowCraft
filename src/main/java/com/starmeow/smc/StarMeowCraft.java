package com.starmeow.smc;

import com.mojang.logging.LogUtils;
import com.starmeow.smc.config.Config;
import com.starmeow.smc.init.*;
import com.starmeow.smc.mixin.BlockEntityTypeAccessor;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.AddPackFindersEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.forgespi.language.IModFileInfo;
import net.minecraftforge.forgespi.locating.IModFile;
import org.slf4j.Logger;
import org.spongepowered.asm.launch.MixinBootstrap;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@Mod(StarMeowCraft.MODID)
public class StarMeowCraft
{
    public static final String MODID = "smc";
    public static final Logger LOGGER = LogUtils.getLogger();
    public StarMeowCraft()
    {
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.COMMON_CONFIG);
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, Config.CLIENT_CONFIG);
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        modEventBus.addListener(this::commonSetup);
        ItemRegistry.ITEMS.register(modEventBus);
        BlockRegistry.BLOCKS.register(modEventBus);
        BlockEntityRegistry.BLOCK_ENTITIES.register(modEventBus);
        EntityTypeRegistry.ENTITY_TYPES.register(modEventBus);
        EnchantmentRegistry.ENCHANTMENT.register(modEventBus);
        PotionEffectRegistry.MOB_EFFECTS.register(modEventBus);
        RecipeSerializerRegistry.SERIALIZERS.register(modEventBus);
        TabRegistry.CREATIVE_MODE_TABS.register(modEventBus);
        LootModifierRegistry.LOOT_MODIFIER.register(modEventBus);
        ParticleRegistry.PARTICLES.register(modEventBus);
        SoundRegistry.register(modEventBus);
        NetworkRegistry.register();
        MinecraftForge.EVENT_BUS.register(this);
        MixinBootstrap.init();

    }

    private void commonSetup(final FMLCommonSetupEvent event)
    {
        event.enqueueWork(() -> {
            ((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(BlockRegistry.BROCCOLI_PLANT_BLOCK.getId(), BlockRegistry.POTTED_BROCCOLI);

            addValidBlocks(
                    BlockEntityType.SIGN,
                    BlockRegistry.BROCCOLI_SIGN.get(),
                    BlockRegistry.BROCCOLI_WALL_SIGN.get()
            );
            addValidBlocks(
                    BlockEntityType.HANGING_SIGN,
                    BlockRegistry.BROCCOLI_HANGING_SIGN.get(),
                    BlockRegistry.BROCCOLI_WALL_HANGING_SIGN.get()
            );
        });
    }

    private static void addValidBlocks(BlockEntityType<?> type, Block... blocks) {
        BlockEntityTypeAccessor accessor = (BlockEntityTypeAccessor) type;
        Set<Block> validBlocks = new HashSet<>(accessor.smc$getValidBlocks());
        Collections.addAll(validBlocks, blocks);
        accessor.smc$setValidBlocks(validBlocks);
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event)
    {
    }

    @Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class ModBusEvents {
        @SubscribeEvent
        public static void addPackFinders(AddPackFindersEvent event) {
            if (event.getPackType() == PackType.CLIENT_RESOURCES) {
                IModFileInfo modFileInfo = ModList.get().getModFileById(MODID);
                if (modFileInfo == null)
                    return;
                IModFile modFile = modFileInfo.getFile();
                event.addRepositorySource(consumer -> {
                    Pack pack = Pack.readMetaAndCreate(MODID + ":smc_legacy",
                            Component.literal("SMC Legacy"), false,
                            id -> new ModFilePackResources(id, modFile, "resourcepacks/smc_legacy"),
                            PackType.CLIENT_RESOURCES, Pack.Position.TOP, PackSource.BUILT_IN);
                    if (pack != null) {
                        consumer.accept(pack);
                    }
                });
            }
        }
    }
}