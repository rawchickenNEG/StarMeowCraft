package com.starmeow.smc.data;

import com.starmeow.smc.StarMeowCraft;
import com.starmeow.smc.init.BlockRegistry;
import com.starmeow.smc.init.ItemRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.armortrim.TrimMaterial;
import net.minecraft.world.item.armortrim.TrimMaterials;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class DataGen {

    @SubscribeEvent
    public static void onGatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        ExistingFileHelper helper = event.getExistingFileHelper();
        PackOutput output = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();
        generator.addProvider(event.includeServer(), new RecipeGenerator(output));
        generator.addProvider(event.includeClient(), new ModelProvider(generator, helper));
        generator.addProvider(event.includeClient(), new StateProvider(generator, helper));
        BlocktagProvider blockTagGenerator =generator.addProvider(event.includeClient(), new BlocktagProvider(output, lookupProvider, helper));
        generator.addProvider(event.includeClient(), new ItemtagProvider(output, lookupProvider, blockTagGenerator.contentsGetter(), helper));
        generator.addProvider(event.includeServer(), new WorldgenProvider(output, lookupProvider));
        generator.addProvider(event.includeServer(), new LootTableProvider(output, Set.of(), List.of(new LootTableProvider.SubProviderEntry(BlockLootProvider::new, LootContextParamSets.BLOCK))));
    }

    private static LinkedHashMap<ResourceKey<TrimMaterial>, Float> trimMaterials = new LinkedHashMap<>();
    static {
        trimMaterials.put(TrimMaterials.QUARTZ, 0.1F);
        trimMaterials.put(TrimMaterials.IRON, 0.2F);
        trimMaterials.put(TrimMaterials.NETHERITE, 0.3F);
        trimMaterials.put(TrimMaterials.REDSTONE, 0.4F);
        trimMaterials.put(TrimMaterials.COPPER, 0.5F);
        trimMaterials.put(TrimMaterials.GOLD, 0.6F);
        trimMaterials.put(TrimMaterials.EMERALD, 0.7F);
        trimMaterials.put(TrimMaterials.DIAMOND, 0.8F);
        trimMaterials.put(TrimMaterials.LAPIS, 0.9F);
        trimMaterials.put(TrimMaterials.AMETHYST, 1.0F);
    }

    public static class ModelProvider extends ItemModelProvider {
        public ModelProvider(DataGenerator gen, ExistingFileHelper helper) {
            super(gen.getPackOutput(), StarMeowCraft.MODID, helper);
        }
        @Override
        protected void registerModels() {
            List<Item> list = List.of(
                    ItemRegistry.BROCCOLI.get(),
                    ItemRegistry.CHOCOLATE.get(),
                    ItemRegistry.GOLDEN_BROCCOLI.get(),
                    ItemRegistry.FROSTIUM_INGOT.get(),
                    ItemRegistry.FROSTIUM_BOOTS.get(),
                    ItemRegistry.FROSTIUM_HELMET.get(),
                    ItemRegistry.STAR_DUST.get(),
                    ItemRegistry.BROCCOLI_BOOTS.get(),
                    ItemRegistry.ICE_TEA.get(),
                    ItemRegistry.MUSIC_DISC_LAODA.get(),
                    ItemRegistry.FROSTIUM_NUGGET.get(),
                    ItemRegistry.PERKIN_INGOT.get(),
                    ItemRegistry.PERKIN_NUGGET.get(),
                    ItemRegistry.PEA.get(),
                    ItemRegistry.PEA_POD.get(),
                    ItemRegistry.RAW_PERKIN.get(),
                    ItemRegistry.RAW_FROSTIUM.get(),
                    ItemRegistry.PEA_SOUP.get(),
                    ItemRegistry.BRAISED_BEEF_WITH_PEAS.get(),
                    ItemRegistry.STEAMED_PEA_FLOUR_CAKE.get(),
                    ItemRegistry.BOILED_BROCCOLI.get(),
                    ItemRegistry.LIGHT_MEAL.get(),
                    ItemRegistry.CREAM_BROCCOLI.get(),
                    ItemRegistry.CHICKEN_CHOP.get(),
                    ItemRegistry.BROCCOLI_SEED.get(),
                    ItemRegistry.SNIFFER_BEAK.get(),
                    ItemRegistry.SALT_FISH.get(),
                    ItemRegistry.SALT_FISH_NUGGET.get(),
                    ItemRegistry.FIRE_EXTINGUISHER.get(),
                    ItemRegistry.VACUUM_SNIFFER.get(),
                    ItemRegistry.GRASS_BLOCK_PIE.get(),
                    ItemRegistry.COOKED_DIRT.get(),
                    ItemRegistry.ASTERA_APPLE.get(),
                    ItemRegistry.ASTERA_JERKY.get(),
                    ItemRegistry.ASTERA_PUDDING.get(),
                    ItemRegistry.FROST_BERRIES.get(),
                    ItemRegistry.LUCKY_CLOVER.get(),
                    ItemRegistry.CREATIVE_CLOVER.get(),
                    ItemRegistry.ORE_DETECTOR.get(),
                    ItemRegistry.JERKY.get(),
                    ItemRegistry.SPICY_STRIPS.get(),
                    ItemRegistry.SPICY_BAR.get(),
                    ItemRegistry.PERFROSTITE_INGOT.get(),
                    ItemRegistry.PERFROSTITE_UPGRADE_SCROLL.get(),
                    ItemRegistry.SPORE_BUD.get(),
                    ItemRegistry.LUCKY_NUGGET.get(),
                    ItemRegistry.FROST_ARROW.get(),
                    ItemRegistry.FROST_EYE.get(),
                    ItemRegistry.PERKIN_STAR.get(),
                    ItemRegistry.MINI_BEDROCK.get(),
                    ItemRegistry.BOT.get(),
                    ItemRegistry.REDSTONE_ICE_CREAM.get(),
                    ItemRegistry.DELUXE_CAKE.get(),
                    ItemRegistry.RAINBOW_CHIP.get(),
                    ItemRegistry.RAINBOW_COOKIE.get(),
                    ItemRegistry.HIGH_CALCIUM_MILK.get(),
                    ItemRegistry.GOOGOO_STEW.get(),
                    ItemRegistry.GUAGUA_JELLY.get(),
                    ItemRegistry.MUSIC_DISC_NYAN_CAT.get(),
                    ItemRegistry.CHOCOLATE_HELMET.get(),
                    ItemRegistry.CHOCOLATE_CHESTPLATE.get(),
                    ItemRegistry.CHOCOLATE_LEGGINGS.get(),
                    ItemRegistry.CHOCOLATE_BOOTS.get(),
                    ItemRegistry.DELUXE_CAKE_SLICE.get(),
                    ItemRegistry.FROST_PIE_SLICE.get(),
                    ItemRegistry.STAR_CANDY.get(),
                    ItemRegistry.FROST_CANDY.get(),
                    ItemRegistry.BROCCOLI_CANDY.get(),
                    ItemRegistry.ZONGZI.get(),
                    ItemRegistry.BOWL_OF_HOT_WATER.get(),
                    ItemRegistry.BOWL_OF_WATER.get(),
                    ItemRegistry.GOLDEN_BOAT.get(),
                    ItemRegistry.GOLDEN_TRANSPARENT_BOAT.get(),
                    ItemRegistry.GOLDEN_CHEST_BOAT.get(),
                    ItemRegistry.END_BOAT.get(),
                    ItemRegistry.END_CHEST_BOAT.get(),
                    ItemRegistry.COFFEE.get(),
                    ItemRegistry.TEMPLATE_SHROUD.get(),
                    ItemRegistry.IRON_ARMOR_TRIM_SMITHING_TEMPLATE.get(),
                    ItemRegistry.NETHERITE_ARMOR_TRIM_SMITHING_TEMPLATE.get(),
                    ItemRegistry.CHAINMAIL_ARMOR_TRIM_SMITHING_TEMPLATE.get(),
                    ItemRegistry.DIVINE_WING.get(),
                    ItemRegistry.BAD_APPLE.get(),
                    ItemRegistry.MUSIC_DISC_BAD_APPLE.get(),
                    ItemRegistry.SPICY_FIRED_RICE.get(),
                    ItemRegistry.SWEET_FRESH_SALAD.get(),
                    ItemRegistry.TREASURE_DETECTOR.get(),
                    ItemRegistry.MUSIC_DISC_GOD_PICKAXE.get(),
                    ItemRegistry.ASTERA_CAKE.get(),
                    ItemRegistry.ASTERA_CAKE_SLICE.get(),
                    ItemRegistry.BROCCOLI_CAKE.get(),
                    ItemRegistry.BROCCOLI_CAKE_SLICE.get(),
                    ItemRegistry.FROST_CAKE.get(),
                    ItemRegistry.FROST_CAKE_SLICE.get(),
                    ItemRegistry.RAINBOW_CAKE.get(),
                    ItemRegistry.RAINBOW_CAKE_SLICE.get(),
                    ItemRegistry.ASTERA_ICE_CREAM.get(),
                    ItemRegistry.BROCCOLI_ICE_CREAM.get(),
                    ItemRegistry.FROST_ICE_CREAM.get(),
                    ItemRegistry.RAINBOW_ICE_CREAM.get(),
                    ItemRegistry.SMC_ICE_CREAM.get(),
                    ItemRegistry.ASTERA_MILKSHAKE.get(),
                    ItemRegistry.BROCCOLI_MILKSHAKE.get(),
                    ItemRegistry.FROST_MILKSHAKE.get(),
                    ItemRegistry.RAINBOW_MILKSHAKE.get(),
                    ItemRegistry.ONEO.get(),
                    ItemRegistry.TNET.get(),
                    ItemRegistry.OREEPER.get(),
                    ItemRegistry.BROCCOLI_BOMB.get(),
                    ItemRegistry.ICON_FOOD.get(),
                    ItemRegistry.ICON_BLOCK.get(),
                    ItemRegistry.ICON_COMPAT.get(),
                    ItemRegistry.ICON_GEAR.get(),
                    ItemRegistry.SALT_FISH_ROLL.get(),
                    ItemRegistry.SALT_FISH_PIE_SLICE.get(),
                    ItemRegistry.COOKED_SALT_FISH.get(),
                    ItemRegistry.RAW_SALT_FISH_SLICE.get(),
                    ItemRegistry.COOKED_SALT_FISH_SLICE.get(),
                    ItemRegistry.SALT_FISH_STEW.get(),
                    ItemRegistry.FISH_COOKIE.get(),
                    ItemRegistry.EASTER_BUNNY_EGG.get(),
                    ItemRegistry.CHICKEN_HARVESTER_EGG.get(),
                    ItemRegistry.FRIED_EASTER_BUNNY_EGG.get(),
                    ItemRegistry.FRIED_CHICKEN_HARVESTER_EGG.get(),
                    ItemRegistry.EASTER_BUNNY_EGG_SANDWICH.get(),
                    ItemRegistry.CHICKEN_HARVESTER_EGG_SANDWICH.get(),
                    ItemRegistry.SALT_FISH_BUCKET.get(),
                    ItemRegistry.CHICKEN_HARVESTER_SPAWN_EGG.get(),
                    ItemRegistry.CLOUDIAN_SPAWN_EGG.get(),
                    ItemRegistry.EASTER_BUNNY_SPAWN_EGG.get(),
                    ItemRegistry.SALT_FISH_SPAWN_EGG.get(),
                    ItemRegistry.GIANT_CARROT.get(),
                    ItemRegistry.DIVINE_HALO.get(),
                    ItemRegistry.DIVINE_SHARD.get(),
                    ItemRegistry.CHICKEN_TAIL_FEATHER.get(),
                    ItemRegistry.DANDELION_SALAD.get(),
                    ItemRegistry.SNOW_GOLEM_ICE_CREAM.get(),
                    ItemRegistry.RAW_ZINC.get(),
                    ItemRegistry.ZINC_INGOT.get(),
                    ItemRegistry.ZINC_NUGGET.get(),
                    ItemRegistry.FOX_BOOTS.get(),
                    ItemRegistry.FOX_HELMET.get(),
                    ItemRegistry.FOX_LEGGINGS.get(),
                    ItemRegistry.FOX_CHESTPLATE.get(),
                    ItemRegistry.SNOW_FOX_BOOTS.get(),
                    ItemRegistry.SNOW_FOX_HELMET.get(),
                    ItemRegistry.SNOW_FOX_LEGGINGS.get(),
                    ItemRegistry.SNOW_FOX_CHESTPLATE.get(),
                    ItemRegistry.CHOP_ARMOR_TRIM_SMITHING_TEMPLATE.get(),
                    ItemRegistry.BATTERY.get(),
                    ItemRegistry.SUPER_BONEMEAL.get(),
                    ItemRegistry.FROSTIUM_SHACKLES.get(),
                    ItemRegistry.FOX_TAIL.get(),
                    ItemRegistry.BLOOM_CAKE.get(),
                    ItemRegistry.FOX_FUR.get(),
                    ItemRegistry.SNOW_FOX_FUR.get(),
                    ItemRegistry.PURE_FOX_FUR.get(),
                    ItemRegistry.INFINITE_FUEL.get(),
                    ItemRegistry.RED_FRAME_GLASSES.get(),
                    ItemRegistry.PUMPKIN_PILE.get(),
                    ItemRegistry.MELON_HALF.get(),
                    ItemRegistry.BOWL_OF_GQKJ_CHAR_SIU_PORK_KNUCKLE_RICE.get(),
                    ItemRegistry.GQKJ_CHAR_SIU_PORK_KNUCKLE_RICE.get(),
                    ItemRegistry.CREATIVE_HALO.get(),
                    ItemRegistry.LOTUS_POND.get(),
                    ItemRegistry.WILD_DOG_MILK.get(),
                    ItemRegistry.WANGQING_BEEF_NOODLES.get(),
                    ItemRegistry.TODAYS_MENU.get(),
                    ItemRegistry.REWARD_BAG.get(),
                    ItemRegistry.WANTED_LIST.get(),
                    ItemRegistry.BOILED_TRAFFIC_LIGHT.get(),
                    ItemRegistry.BLOCKBENCH.get(),
                    ItemRegistry.FRIENDS_DRINK.get(),
                    ItemRegistry.BURGER.get(),
                    ItemRegistry.CATBURGER.get(),
                    ItemRegistry.MOONCAKE.get(),
                    ItemRegistry.NOEL_COOKIE.get(),
                    ItemRegistry.MUSIC_DISC_FRIENDS_DRINK.get(),
                    ItemRegistry.AUTOMATIC_DEVICE.get(),
                    ItemRegistry.CAULIFLOWER.get(),
                    ItemRegistry.BROCCOLI_DOOR.get(),
                    ItemRegistry.BROCCOLI_SIGN.get(),
                    ItemRegistry.BROCCOLI_HANGING_SIGN.get(),
                    ItemRegistry.FROSTIUM_BARS.get(),
                    ItemRegistry.FROSTIUM_CHAIN.get(),
                    ItemRegistry.ZINC_CHAIN.get(),
                    ItemRegistry.ZINC_BARS.get(),
                    ItemRegistry.PERKIN_CHAIN.get(),
                    ItemRegistry.PERKIN_BARS.get(),
                    ItemRegistry.PERKIN_LANTERN.get(),
                    ItemRegistry.FROSTIUM_LANTERN.get(),
                    ItemRegistry.ZINC_LANTERN.get(),
                    ItemRegistry.POKE_BALL.get()
            );

            for (Item o : list) {
                this.singleTexture(o.toString(), new ResourceLocation("item/generated"), "layer0", new ResourceLocation(StarMeowCraft.MODID, "item/" + o));
            }

            List<Item> listtools = List.of(
                    ItemRegistry.FROSTIUM_AXE.get(),
                    ItemRegistry.FROSTIUM_SWORD.get(),
                    ItemRegistry.FROSTIUM_PICKAXE.get(),
                    ItemRegistry.GRIMOIRE.get(),
                    ItemRegistry.BROCCOLI_HOE.get(),
                    ItemRegistry.ARCHAEOLOGICAL_SHOVEL.get(),
                    ItemRegistry.PERFROSTITE_AXE.get(),
                    ItemRegistry.PERFROSTITE_SWORD.get(),
                    ItemRegistry.PERFROSTITE_PICKAXE.get(),
                    ItemRegistry.PERFROSTITE_SHOVEL.get(),
                    ItemRegistry.PERFROSTITE_HOE.get(),
                    ItemRegistry.PERKIN_AXE.get(),
                    ItemRegistry.PERKIN_PICKAXE.get(),
                    ItemRegistry.PERKIN_SHOVEL.get(),
                    ItemRegistry.PERKIN_HOE.get(),
                    ItemRegistry.MCR_SWORD.get(),
                    ItemRegistry.CARROT_PICKAXE.get(),
                    ItemRegistry.GOLDEN_CARROT_PICKAXE.get(),
                    ItemRegistry.CHOCOLATE_SWORD.get(),
                    ItemRegistry.END_ROD_CANDY.get(),
                    ItemRegistry.COMMAND_BLOCK_WAND.get(),
                    ItemRegistry.GOD_PICKAXE.get(),
                    ItemRegistry.ZINC_AXE.get(),
                    ItemRegistry.ZINC_SWORD.get(),
                    ItemRegistry.ZINC_PICKAXE.get(),
                    ItemRegistry.ZINC_SHOVEL.get(),
                    ItemRegistry.ZINC_HOE.get(),
                    ItemRegistry.CHOCLIZ.get(),
                    ItemRegistry.CHOCLIZ_BERRY.get(),
                    ItemRegistry.RAW_TOMAHAWK_STEAK.get(),
                    ItemRegistry.RAW_MINT_TOMAHAWK_STEAK.get(),
                    ItemRegistry.TOMAHAWK_STEAK.get(),
                    ItemRegistry.MINT_TOMAHAWK_STEAK.get(),
                    ItemRegistry.EMPERORS_NEW_SWORD.get(),
                    ItemRegistry.GRAND_SWORD.get(),
                    ItemRegistry.SAVAGE_SWORD.get(),
                    ItemRegistry.BARRIER_PICKAXE.get()
            );

            for (Item o : listtools) {
                this.singleTexture(o.toString(), new ResourceLocation("item/handheld"), "layer0", new ResourceLocation(StarMeowCraft.MODID, "item/" + o));
            }

            trimmedArmorItem(ItemRegistry.BROCCOLI_BOOTS);
            trimmedArmorItem(ItemRegistry.FROSTIUM_HELMET);
            trimmedArmorItem(ItemRegistry.FROSTIUM_BOOTS);
            trimmedArmorItem(ItemRegistry.CHOCOLATE_BOOTS);
            trimmedArmorItem(ItemRegistry.CHOCOLATE_CHESTPLATE);
            trimmedArmorItem(ItemRegistry.CHOCOLATE_LEGGINGS);
            trimmedArmorItem(ItemRegistry.CHOCOLATE_HELMET);
            //this.withExistingParent(ItemRegistry.EASTER_BUNNY_SPAWN_EGG.get().toString(), mcLoc("item/template_spawn_egg"));
            //this.withExistingParent(ItemRegistry.CLOUDIAN_SPAWN_EGG.get().toString(), mcLoc("item/template_spawn_egg"));
            //this.withExistingParent(ItemRegistry.CHICKEN_HARVESTER_SPAWN_EGG.get().toString(), mcLoc("item/template_spawn_egg"));
        }

        // Shoutout to El_Redstoniano for making this
        private void trimmedArmorItem(RegistryObject<Item> itemRegistryObject) {
            final String MOD_ID = StarMeowCraft.MODID; // Change this to your mod id

            if(itemRegistryObject.get() instanceof ArmorItem armorItem) {
                trimMaterials.entrySet().forEach(entry -> {

                    ResourceKey<TrimMaterial> trimMaterial = entry.getKey();
                    float trimValue = entry.getValue();

                    String armorType = switch (armorItem.getEquipmentSlot()) {
                        case HEAD -> "helmet";
                        case CHEST -> "chestplate";
                        case LEGS -> "leggings";
                        case FEET -> "boots";
                        default -> "";
                    };

                    String armorItemPath = "item/" + armorItem;
                    String trimPath = "trims/items/" + armorType + "_trim_" + trimMaterial.location().getPath();
                    String currentTrimName = armorItemPath + "_" + trimMaterial.location().getPath() + "_trim";
                    ResourceLocation armorItemResLoc = new ResourceLocation(MOD_ID, armorItemPath);
                    ResourceLocation trimResLoc = new ResourceLocation(trimPath); // minecraft namespace
                    ResourceLocation trimNameResLoc = new ResourceLocation(MOD_ID, currentTrimName);

                    // This is used for making the ExistingFileHelper acknowledge that this texture exist, so this will
                    // avoid an IllegalArgumentException
                    existingFileHelper.trackGenerated(trimResLoc, PackType.CLIENT_RESOURCES, ".png", "textures");

                    // Trimmed armorItem files
                    getBuilder(currentTrimName)
                            .parent(new ModelFile.UncheckedModelFile("item/generated"))
                            .texture("layer0", armorItemResLoc)
                            .texture("layer1", trimResLoc);

                    // Non-trimmed armorItem file (normal variant)
                    this.withExistingParent(itemRegistryObject.getId().getPath(),
                                    mcLoc("item/generated"))
                            .override()
                            .model(new ModelFile.UncheckedModelFile(trimNameResLoc))
                            .predicate(mcLoc("trim_type"), trimValue).end()
                            .texture("layer0",
                                    new ResourceLocation(MOD_ID,
                                            "item/" + itemRegistryObject.getId().getPath()));
                });
            }
        }
    }



    public static class StateProvider extends BlockStateProvider {
        public StateProvider(DataGenerator gen, ExistingFileHelper helper) {
            super(gen.getPackOutput(), StarMeowCraft.MODID, helper);
        }
        @Override
        protected void registerStatesAndModels() {
            List<Block> listblock = List.of(
                    BlockRegistry.FROSTIUM_BLOCK.get(),
                    BlockRegistry.PERKIN_BLOCK.get(),
                    BlockRegistry.CLOUD.get(),
                    BlockRegistry.CIRRUS_CLOUD.get(),
                    BlockRegistry.THIN_CLOUD.get(),
                    BlockRegistry.THIN_CIRRUS_CLOUD.get(),
                    BlockRegistry.CLOUD_FLOOR.get(),
                    BlockRegistry.CLOUD_BRICKS.get(),
                    BlockRegistry.ZINC_BLOCK.get(),
                    BlockRegistry.ZINC_ORE.get(),
                    BlockRegistry.TUFF_ZINC_ORE.get(),
                    BlockRegistry.END_ZINC_ORE.get(),
                    BlockRegistry.RAW_PERKIN_BLOCK.get(),
                    BlockRegistry.RAW_ZINC_BLOCK.get(),
                    BlockRegistry.RAW_FROSTIUM_BLOCK.get(),
                    BlockRegistry.BROCCOLI_FLORETS.get(),
                    BlockRegistry.FROSTIUM_BRICKS.get(),
                    BlockRegistry.ZINC_BRICKS.get(),
                    BlockRegistry.PERKIN_BRICKS.get()
            );
            for (Block o : listblock) {
                this.simpleBlockWithItem(o, this.cubeAll(o));
            }
            this.crateBlock(BlockRegistry.BROCCOLI_CRATE_BLOCK.get(), this.itemName(ItemRegistry.BROCCOLI.get()));
            this.rotatePillarBlock((RotatedPillarBlock) BlockRegistry.CLOUD_PILLAR.get());
            this.stairBlock((StairBlock) BlockRegistry.CLOUD_STAIRS.get(), BlockRegistry.CLOUD.get());
            this.slabBlock((SlabBlock) BlockRegistry.CLOUD_SLAB.get(), BlockRegistry.CLOUD.get());
            this.wallBlock((WallBlock) BlockRegistry.CLOUD_WALL.get(), BlockRegistry.CLOUD.get());
            this.stairBlock((StairBlock) BlockRegistry.CLOUD_FLOOR_STAIRS.get(), BlockRegistry.CLOUD_FLOOR.get());
            this.slabBlock((SlabBlock) BlockRegistry.CLOUD_FLOOR_SLAB.get(), BlockRegistry.CLOUD_FLOOR.get());
            this.wallBlock((WallBlock) BlockRegistry.CLOUD_FLOOR_WALL.get(), BlockRegistry.CLOUD_FLOOR.get());
            this.stairBlock((StairBlock) BlockRegistry.CLOUD_BRICKS_STAIRS.get(), BlockRegistry.CLOUD_BRICKS.get());
            this.slabBlock((SlabBlock) BlockRegistry.CLOUD_BRICKS_SLAB.get(), BlockRegistry.CLOUD_BRICKS.get());
            this.wallBlock((WallBlock) BlockRegistry.CLOUD_BRICKS_WALL.get(), BlockRegistry.CLOUD_BRICKS.get());
            this.topSideBottomBlock(BlockRegistry.BROCCOLI_NUKE.get());
            this.stairBlock((StairBlock) BlockRegistry.ZINC_BRICKS_STAIRS.get(), BlockRegistry.ZINC_BRICKS.get());
            this.slabBlock((SlabBlock) BlockRegistry.ZINC_BRICKS_SLAB.get(), BlockRegistry.ZINC_BRICKS.get());
            this.stairBlock((StairBlock) BlockRegistry.FROSTIUM_BRICKS_STAIRS.get(), BlockRegistry.FROSTIUM_BRICKS.get());
            this.slabBlock((SlabBlock) BlockRegistry.FROSTIUM_BRICKS_SLAB.get(), BlockRegistry.FROSTIUM_BRICKS.get());
            this.stairBlock((StairBlock) BlockRegistry.PERKIN_BRICKS_STAIRS.get(), BlockRegistry.PERKIN_BRICKS.get());
            this.slabBlock((SlabBlock) BlockRegistry.PERKIN_BRICKS_SLAB.get(), BlockRegistry.PERKIN_BRICKS.get());
            this.chainBlock((ChainBlock) BlockRegistry.PERKIN_CHAIN.get());
            this.chainBlock((ChainBlock) BlockRegistry.FROSTIUM_CHAIN.get());
            this.chainBlock((ChainBlock) BlockRegistry.ZINC_CHAIN.get());
            this.ironBarsBlock((IronBarsBlock) BlockRegistry.PERKIN_BARS.get(), false);
            this.ironBarsBlock((IronBarsBlock) BlockRegistry.FROSTIUM_BARS.get(), false);
            this.ironBarsBlock((IronBarsBlock) BlockRegistry.ZINC_BARS.get(), true);
           //西兰花木系列
            this.logBlock((RotatedPillarBlock) BlockRegistry.BROCCOLI_STEM.get());
            this.axisBlock((RotatedPillarBlock) BlockRegistry.BROCCOLI_BURL.get(), blockTexture(BlockRegistry.BROCCOLI_STEM.get()), blockTexture(BlockRegistry.BROCCOLI_STEM.get()));
            this.simpleBlock(BlockRegistry.BROCCOLI_PLANKS.get());
            ResourceLocation planks = blockTexture(BlockRegistry.BROCCOLI_PLANKS.get());
            this.fenceBlock((FenceBlock) BlockRegistry.BROCCOLI_FENCE.get(), planks);
            this.stairsBlock((StairBlock) BlockRegistry.BROCCOLI_STAIRS.get(), planks);
            this.slabBlock((SlabBlock) BlockRegistry.BROCCOLI_SLAB.get(), planks, planks);
            this.fenceGateBlock((FenceGateBlock) BlockRegistry.BROCCOLI_FENCE_GATE.get(), planks);
            this.signBlock(BlockRegistry.BROCCOLI_SIGN.get(), BlockRegistry.BROCCOLI_WALL_SIGN.get(), BlockRegistry.BROCCOLI_PLANKS.get());
            this.signBlock(BlockRegistry.BROCCOLI_HANGING_SIGN.get(), BlockRegistry.BROCCOLI_WALL_HANGING_SIGN.get(), BlockRegistry.BROCCOLI_PLANKS.get());

            this.buttonBlock((ButtonBlock) BlockRegistry.BROCCOLI_BUTTON.get(), planks);
            this.pressurePlateBlock((PressurePlateBlock) BlockRegistry.BROCCOLI_PRESSURE_PLATE.get(), planks);
            this.doorBlockWithRenderType((DoorBlock) BlockRegistry.BROCCOLI_DOOR.get(), modLoc("block/broccoli_door_bottom"), modLoc("block/broccoli_door_top"), "cutout");
            this.trapdoorBlockWithRenderType((TrapDoorBlock) BlockRegistry.BROCCOLI_TRAPDOOR.get(), modLoc("block/broccoli_trapdoor"), true, "cutout");

            this.trapdoorBlockWithRenderType((TrapDoorBlock) BlockRegistry.CLOUD_TRAPDOOR.get(), modLoc("block/cloud_trapdoor"), true, "cutout");
            itemModels().withExistingParent(this.blockName(BlockRegistry.CLOUD_TRAPDOOR.get()), modLoc("block/" + this.blockName(BlockRegistry.CLOUD_TRAPDOOR.get()) + "_bottom"));

            List<Block> listBlockItems = List.of(
                    BlockRegistry.BROCCOLI_STEM.get(),
                    BlockRegistry.BROCCOLI_BURL.get(),
                    BlockRegistry.BROCCOLI_PLANKS.get(),
                    BlockRegistry.BROCCOLI_STAIRS.get(),
                    BlockRegistry.BROCCOLI_SLAB.get(),
                    BlockRegistry.BROCCOLI_FENCE.get(),
                    BlockRegistry.BROCCOLI_FENCE_GATE.get(),
                    BlockRegistry.BROCCOLI_BUTTON.get(),
                    BlockRegistry.BROCCOLI_PRESSURE_PLATE.get(),
                    BlockRegistry.BROCCOLI_TRAPDOOR.get()
            );
            for (Block block : listBlockItems) {
                String blockName = this.blockName(block);
                if (block instanceof FenceBlock) {
                    itemModels().fenceInventory(blockName, planks);
                } else if (block instanceof ButtonBlock) {
                    itemModels().buttonInventory(blockName, planks);
                } else if (block instanceof TrapDoorBlock) {
                    itemModels().withExistingParent(blockName, modLoc("block/" + blockName + "_bottom"));
                } else {
                    itemModels().withExistingParent(blockName, modLoc("block/" + blockName));
                }
            }
        }

        public void crateBlock(Block block, String cropName) {
            this.simpleBlockWithItem(block, this.models().cubeBottomTop(this.blockName(block), this.resourceBlock(cropName + "_crate_side"), this.resourceBlock(cropName + "_crate_bottom"), this.resourceBlock(cropName + "_crate_top")));
        }

        public void topSideBottomBlock(Block block) {
            this.simpleBlockWithItem(block, this.models().cubeBottomTop(this.blockName(block), this.resourceBlock(this.blockName(block) + "_side"), this.resourceBlock(this.blockName(block) + "_bottom"), this.resourceBlock(this.blockName(block) + "_top")));
        }

        public void rotatePillarBlock(RotatedPillarBlock pillar) {
            String pillarName = this.blockName(pillar);
            this.logBlock(pillar);
            this.simpleBlockItem(pillar, this.models().cubeColumn(pillarName, this.resourceBlock(pillarName), this.resourceBlock(pillarName + "_top")));
        }

        public void stairBlock(StairBlock stair, Block originBlock) {
            String blockName = this.blockName(originBlock);
            this.stairsBlock(stair, this.resourceBlock(blockName));
            this.simpleBlockItem(stair, this.models().stairs(this.blockName(stair), this.resourceBlock(blockName), this.resourceBlock(blockName), this.resourceBlock(blockName)));
        }

        public void slabBlock(SlabBlock slab, Block originBlock) {
            String blockName = this.blockName(originBlock);
            this.slabBlock(slab, this.resourceBlock(blockName), this.resourceBlock(blockName));
            this.simpleBlockItem(slab, this.models().slab(this.blockName(slab), this.resourceBlock(blockName), this.resourceBlock(blockName), this.resourceBlock(blockName)));
        }

        public void wallBlock(WallBlock wall, Block originBlock) {
            String blockName = this.blockName(originBlock);
            this.wallBlock(wall, blockName, this.resourceBlock(blockName));
            this.simpleBlockItem(wall, this.models().wallInventory(this.blockName(wall), this.resourceBlock(blockName)));
        }

        public void chainBlock(ChainBlock chain) {
            String blockName = this.blockName(chain);
            ModelFile model = this.models().withExistingParent(blockName, mcLoc("block/chain")).texture("all", this.resourceBlock(blockName)).texture("particle", this.resourceBlock(blockName)).renderType("cutout");
            this.axisBlock(chain, model, model);
        }

        public void ironBarsBlock(IronBarsBlock bars, boolean hasSideTexture) {
            String blockName = this.blockName(bars);
            String sideName = hasSideTexture ? blockName + "_side" : blockName;
            this.paneBlockWithRenderType(bars, this.resourceBlock(blockName), this.resourceBlock(sideName), "cutout");
        }

        public void signBlock(Block sign, Block wallSign, Block originBlock) {
            String blockName = this.blockName(sign);
            String originName = this.blockName(originBlock);
            ModelFile model = this.models().getBuilder(blockName).texture("particle", this.resourceBlock(originName));
            this.simpleBlock(sign, model);
            this.simpleBlock(wallSign, model);
        }

        private String blockName(Block block) {
            return ForgeRegistries.BLOCKS.getKey(block).getPath();
        }

        private String itemName(Item item) {
            return ForgeRegistries.ITEMS.getKey(item).getPath();
        }

        public ResourceLocation resourceBlock(String path) {
            return new ResourceLocation(StarMeowCraft.MODID, "block/" + path);
        }
    }

}
