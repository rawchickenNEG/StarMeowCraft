package com.starmeow.smc.init;

import com.starmeow.smc.StarMeowCraft;
import com.starmeow.smc.blocks.*;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.flag.FeatureFlag;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class BlockRegistry {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, StarMeowCraft.MODID);

    public static final RegistryObject<Block> FROSTIUM_BLOCK = BLOCKS.register("frostium_block", () -> new CommonBlocks(Block.Properties.copy(Blocks.DIAMOND_BLOCK)));
    public static final RegistryObject<Block> FROSTIUM_ORE = BLOCKS.register("frostium_ore", () -> new DropExperienceBlock(Block.Properties.copy(Blocks.DIAMOND_ORE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> BLUE_ICE_FROSTIUM_ORE = BLOCKS.register("blue_ice_frostium_ore", () -> new DropExperienceBlock(Block.Properties.copy(Blocks.DIAMOND_ORE).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> PERKIN_BLOCK = BLOCKS.register("perkin_block", () -> new CommonBlocks(Block.Properties.copy(Blocks.GOLD_BLOCK)));
    public static final RegistryObject<Block> PERKIN_ORE = BLOCKS.register("perkin_ore", () -> new DropExperienceBlock(Block.Properties.copy(Blocks.GOLD_ORE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> DEEPSLATE_PERKIN_ORE = BLOCKS.register("deepslate_perkin_ore", () -> new DropExperienceBlock(Block.Properties.copy(Blocks.DEEPSLATE_GOLD_ORE).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> ZINC_BLOCK = BLOCKS.register("zinc_block", () -> new CommonBlocks(Block.Properties.copy(Blocks.GOLD_BLOCK)));
    public static final RegistryObject<Block> ZINC_ORE = BLOCKS.register("zinc_ore", () -> new DropExperienceBlock(Block.Properties.copy(Blocks.GOLD_ORE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> TUFF_ZINC_ORE = BLOCKS.register("tuff_zinc_ore", () -> new DropExperienceBlock(Block.Properties.copy(Blocks.GOLD_ORE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> END_ZINC_ORE = BLOCKS.register("end_zinc_ore", () -> new DropExperienceBlock(Block.Properties.copy(Blocks.GOLD_ORE).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> RAW_FROSTIUM_BLOCK = BLOCKS.register("raw_frostium_block", () -> new CommonBlocks(Block.Properties.copy(Blocks.DIAMOND_BLOCK)));
    public static final RegistryObject<Block> RAW_ZINC_BLOCK = BLOCKS.register("raw_zinc_block", () -> new CommonBlocks(Block.Properties.copy(Blocks.RAW_GOLD_BLOCK)));
    public static final RegistryObject<Block> RAW_PERKIN_BLOCK = BLOCKS.register("raw_perkin_block", () -> new CommonBlocks(Block.Properties.copy(Blocks.RAW_GOLD_BLOCK)));

    public static final RegistryObject<Block> BROCCOLI_PLANT_BLOCK = BLOCKS.register("broccoli_plant_block", () -> new BroccoliPlantBlock(Block.Properties.copy(Blocks.CARROTS)));
    public static final RegistryObject<Block> PEA_PLANT_BLOCK = BLOCKS.register("pea_plant_block", () -> new PeaPlantBlock(Block.Properties.copy(Blocks.WHEAT)));
    public static final RegistryObject<Block> SUNFLOWER_LIGHT_BLOCK = BLOCKS.register("sunflower_light_block", () -> new SunlightBlock(BlockBehaviour.Properties.of().replaceable().instabreak().noLootTable().noOcclusion().lightLevel((p_50856_) -> {
        return 15;
    })));
    public static final RegistryObject<Block> FROST_BERRY_BUSH = BLOCKS.register("frost_berry_bush", () -> new FrostBerryBushBlock(Block.Properties.copy(Blocks.CARROTS)));

    public static final RegistryObject<Block> PEA_SHOOTER_POT_BLOCK = BLOCKS.register("pea_shooter_pot_block", () -> new PlantPotBlock(Block.Properties.copy(Blocks.FLOWER_POT)));
    public static final RegistryObject<Block> SUNFLOWER_POT_BLOCK = BLOCKS.register("sunflower_pot_block", () -> new PlantPotBlock(Block.Properties.copy(Blocks.FLOWER_POT)));
    public static final RegistryObject<Block> WALLNUT_POT_BLOCK = BLOCKS.register("wallnut_pot_block", () -> new PlantPotBlock(Block.Properties.copy(Blocks.FLOWER_POT)));
    public static final RegistryObject<Block> DELUXE_CAKE_BLOCK = BLOCKS.register("deluxe_cake_block", () -> new CommonCakeBlock(Block.Properties.copy(Blocks.CAKE), ItemRegistry.DELUXE_CAKE_SLICE));
    public static final RegistryObject<Block> ASTERA_CAKE_BLOCK = BLOCKS.register("astera_cake_block", () -> new CommonCakeBlock(Block.Properties.copy(Blocks.CAKE), ItemRegistry.ASTERA_CAKE_SLICE));
    public static final RegistryObject<Block> BROCCOLI_CAKE_BLOCK = BLOCKS.register("broccoli_cake_block", () -> new BroccoliCakeBlock(Block.Properties.copy(Blocks.CAKE), ItemRegistry.BROCCOLI_CAKE_SLICE));
    public static final RegistryObject<Block> FROST_CAKE_BLOCK = BLOCKS.register("frost_cake_block", () -> new CommonCakeBlock(Block.Properties.copy(Blocks.CAKE), ItemRegistry.FROST_CAKE_SLICE));
    public static final RegistryObject<Block> RAINBOW_CAKE_BLOCK = BLOCKS.register("rainbow_cake_block", () -> new CommonCakeBlock(Block.Properties.copy(Blocks.CAKE), ItemRegistry.RAINBOW_CAKE_SLICE));

    public static final RegistryObject<Block> BROCCOLI_CRATE_BLOCK = BLOCKS.register("broccoli_crate", () -> new CommonBlocks(Block.Properties.copy(Blocks.OAK_WOOD)));
    public static final RegistryObject<Block> PEA_CRATE_BLOCK = BLOCKS.register("pea_crate", () -> new SlabBlock(Block.Properties.copy(Blocks.OAK_WOOD)));

    public static final RegistryObject<Block> SALT_FISH_BLOCK = BLOCKS.register("salt_fish_block", () -> new SaltFishBlock(Block.Properties.copy(Blocks.NETHER_WART_BLOCK).noOcclusion()));

    public static final RegistryObject<Block> DOLL_1 = BLOCKS.register("doll_bf_meow", () -> new DollBlocks(Block.Properties.copy(Blocks.WHITE_WOOL), SoundEvents.CAT_AMBIENT));
    public static final RegistryObject<Block> DOLL_2 = BLOCKS.register("doll_huacai", () -> new DollBlocks(Block.Properties.copy(Blocks.WHITE_WOOL), SoundEvents.FROG_AMBIENT));
    public static final RegistryObject<Block> DOLL_3 = BLOCKS.register("doll_raw_chicken", () -> new DollBlocks(Block.Properties.copy(Blocks.WHITE_WOOL), SoundEvents.PARROT_AMBIENT));
    public static final RegistryObject<Block> DOLL_4 = BLOCKS.register("doll_starjump", () -> new DollBlocks(Block.Properties.copy(Blocks.WHITE_WOOL), SoundEvents.FOX_AMBIENT));
    public static final RegistryObject<Block> DOLL_5 = BLOCKS.register("doll_zinc", () -> new DollBlocks(Block.Properties.copy(Blocks.WHITE_WOOL), SoundEvents.WOLF_AMBIENT));

    public static final RegistryObject<Block> WATER_DISPENSER = BLOCKS.register("water_dispenser", () -> new WaterDispenserBlock(Block.Properties.copy(Blocks.IRON_BLOCK).pushReaction(PushReaction.BLOCK)));
    public static final RegistryObject<Block> FRIDGE = BLOCKS.register("fridge", () -> new Fridge(Block.Properties.copy(Blocks.IRON_BLOCK).noOcclusion().pushReaction(PushReaction.BLOCK)));
    public static final RegistryObject<Block> KNIFE = BLOCKS.register("knife", () -> new KnifeBlock(Block.Properties.copy(Blocks.IRON_BLOCK)));
    public static final RegistryObject<Block> CLEAVER = BLOCKS.register("cleaver", () -> new CleaverBlock(Block.Properties.copy(Blocks.IRON_BLOCK)));
    public static final RegistryObject<Block> POTATO_SERVER = BLOCKS.register("potato_server", () -> new PotatoServerBlock(Block.Properties.copy(Blocks.IRON_BLOCK).randomTicks()));
    public static final RegistryObject<Block> ROAD_SIGN = BLOCKS.register("road_sign", () -> new RoadSignBlock(Block.Properties.copy(Blocks.IRON_BLOCK).requiresCorrectToolForDrops().pushReaction(PushReaction.BLOCK)));

    public static final RegistryObject<Block> GRANITE_ANVIL = BLOCKS.register("granite_anvil", () -> new GraniteAnvilBlock(Block.Properties.copy(Blocks.ANVIL).sound(SoundType.STONE)));
    public static final RegistryObject<Block> ANCIENT_SMITHING_TABLE = BLOCKS.register("ancient_smithing_table", () -> new AncientSmithingTable(Block.Properties.copy(Blocks.SMITHING_TABLE).sound(SoundType.NETHERITE_BLOCK)));
    public static final RegistryObject<Block> CALIBUR_BLOCK = BLOCKS.register("calibur_block", () -> new CaliburBlock(Block.Properties.copy(Blocks.BEDROCK).sound(SoundType.METAL)));
    public static final RegistryObject<Block> BROCCOLI_NUKE = BLOCKS.register("broccoli_nuke", () -> new BroccoliNukeBlock(Block.Properties.copy(Blocks.TNT)));
    public static final RegistryObject<Block> EASTER_BUNNY_EGG = BLOCKS.register("easter_bunny_egg", () -> new EasterBunnyEggBlock(Block.Properties.copy(Blocks.SNIFFER_EGG).mapColor(MapColor.SNOW)));

    public static final RegistryObject<Block> CLOUD = BLOCKS.register("cloud", () -> new CloudBlocks(Block.Properties.copy(Blocks.SNOW_BLOCK)));
    public static final RegistryObject<Block> CIRRUS_CLOUD = BLOCKS.register("cirrus_cloud", () -> new CloudBlocks(Block.Properties.copy(Blocks.SNOW_BLOCK)));
    public static final RegistryObject<Block> CLOUD_PILLAR = BLOCKS.register("cloud_pillar", () -> new CloudPillarBlock(Block.Properties.copy(Blocks.SNOW_BLOCK)));
    public static final RegistryObject<Block> CLOUD_BRICKS = BLOCKS.register("cloud_bricks", () -> new CloudBlocks(Block.Properties.copy(Blocks.SNOW_BLOCK)));
    public static final RegistryObject<Block> CLOUD_FLOOR = BLOCKS.register("cloud_floor", () -> new CloudBlocks(Block.Properties.copy(Blocks.SNOW_BLOCK)));
    public static final RegistryObject<Block> THIN_CLOUD = BLOCKS.register("thin_cloud", () -> new ThinCloudBlocks(Block.Properties.copy(Blocks.WHITE_STAINED_GLASS).sound(SoundType.SNOW)));
    public static final RegistryObject<Block> THIN_CIRRUS_CLOUD = BLOCKS.register("thin_cirrus_cloud", () -> new ThinCloudBlocks(Block.Properties.copy(Blocks.WHITE_STAINED_GLASS).sound(SoundType.SNOW)));
    public static final RegistryObject<Block> CLOUD_WALL = BLOCKS.register("cloud_wall", () -> new CloudWallBlock(Block.Properties.copy(Blocks.SNOW_BLOCK)));
    public static final RegistryObject<Block> CLOUD_STAIRS = BLOCKS.register("cloud_stairs", () -> new CloudStairBlock(BlockRegistry.CLOUD.get().defaultBlockState(), Block.Properties.copy(Blocks.SNOW_BLOCK)));
    public static final RegistryObject<Block> CLOUD_SLAB = BLOCKS.register("cloud_slab", () -> new CloudSlabBlock(Block.Properties.copy(Blocks.SNOW_BLOCK)));
    public static final RegistryObject<Block> CLOUD_FLOOR_WALL = BLOCKS.register("cloud_floor_wall", () -> new CloudWallBlock(Block.Properties.copy(Blocks.SNOW_BLOCK)));
    public static final RegistryObject<Block> CLOUD_FLOOR_STAIRS = BLOCKS.register("cloud_floor_stairs", () -> new CloudStairBlock(BlockRegistry.CLOUD_FLOOR.get().defaultBlockState(), Block.Properties.copy(Blocks.SNOW_BLOCK)));
    public static final RegistryObject<Block> CLOUD_FLOOR_SLAB = BLOCKS.register("cloud_floor_slab", () -> new CloudSlabBlock(Block.Properties.copy(Blocks.SNOW_BLOCK)));
    public static final RegistryObject<Block> CLOUD_BRICKS_WALL = BLOCKS.register("cloud_bricks_wall", () -> new CloudWallBlock(Block.Properties.copy(Blocks.SNOW_BLOCK)));
    public static final RegistryObject<Block> CLOUD_BRICKS_STAIRS = BLOCKS.register("cloud_bricks_stairs", () -> new CloudStairBlock(BlockRegistry.CLOUD_FLOOR.get().defaultBlockState(), Block.Properties.copy(Blocks.SNOW_BLOCK)));
    public static final RegistryObject<Block> CLOUD_BRICKS_SLAB = BLOCKS.register("cloud_bricks_slab", () -> new CloudSlabBlock(Block.Properties.copy(Blocks.SNOW_BLOCK)));

    public static final RegistryObject<Block> BROCCOLI_PLANKS = BLOCKS.register("broccoli_planks", () -> new Block(woodProperties()));
    public static final RegistryObject<Block> BROCCOLI_STEM = BLOCKS.register("broccoli_stem", () -> new RotatedPillarBlock(woodProperties().strength(2.0F)));
    public static final RegistryObject<Block> BROCCOLI_BURL = BLOCKS.register("broccoli_burl", () -> new RotatedPillarBlock(woodProperties().strength(2.0F)));
    public static final RegistryObject<Block> BROCCOLI_STAIRS = BLOCKS.register("broccoli_stairs", () -> new StairBlock(() -> BROCCOLI_PLANKS.get().defaultBlockState(), woodProperties()));
    public static final RegistryObject<Block> BROCCOLI_SLAB = BLOCKS.register("broccoli_slab", () -> new SlabBlock(woodProperties()));
    public static final RegistryObject<Block> BROCCOLI_SIGN = BLOCKS.register("broccoli_sign", () -> new StandingSignBlock(signProperties(), SMCWoodTypes.BROCCOLI));
    public static final RegistryObject<Block> BROCCOLI_WALL_SIGN = BLOCKS.register("broccoli_wall_sign", () -> new WallSignBlock(signProperties().dropsLike(BROCCOLI_SIGN.get()), SMCWoodTypes.BROCCOLI));
    public static final RegistryObject<Block> BROCCOLI_HANGING_SIGN = BLOCKS.register("broccoli_hanging_sign", () -> new CeilingHangingSignBlock(signProperties(), SMCWoodTypes.BROCCOLI));
    public static final RegistryObject<Block> BROCCOLI_WALL_HANGING_SIGN = BLOCKS.register("broccoli_wall_hanging_sign", () -> new WallHangingSignBlock(signProperties().dropsLike(BROCCOLI_HANGING_SIGN.get()), SMCWoodTypes.BROCCOLI));
    public static final RegistryObject<Block> BROCCOLI_DOOR = BLOCKS.register("broccoli_door", () -> new DoorBlock(woodProperties().strength(3.0F).noOcclusion().pushReaction(PushReaction.DESTROY), SMCWoodTypes.BROCCOLI_SET));
    public static final RegistryObject<Block> BROCCOLI_TRAPDOOR = BLOCKS.register("broccoli_trapdoor", () -> new TrapDoorBlock(woodProperties().strength(3.0F).noOcclusion().isValidSpawn((state, level, pos, entityType) -> false), SMCWoodTypes.BROCCOLI_SET));
    public static final RegistryObject<Block> BROCCOLI_PRESSURE_PLATE = BLOCKS.register("broccoli_pressure_plate", () -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.EVERYTHING, woodProperties().forceSolidOn().noCollission().strength(0.5F).pushReaction(PushReaction.DESTROY), SMCWoodTypes.BROCCOLI_SET));
    public static final RegistryObject<Block> BROCCOLI_FENCE = BLOCKS.register("broccoli_fence", () -> new FenceBlock(woodProperties().forceSolidOn()));
    public static final RegistryObject<Block> BROCCOLI_FENCE_GATE = BLOCKS.register("broccoli_fence_gate", () -> new FenceGateBlock(woodProperties().forceSolidOn(), SMCWoodTypes.BROCCOLI));
    public static final RegistryObject<Block> BROCCOLI_BUTTON = BLOCKS.register("broccoli_button", () -> new ButtonBlock(BlockBehaviour.Properties.of().noCollission().strength(0.5F).pushReaction(PushReaction.DESTROY), SMCWoodTypes.BROCCOLI_SET, 30, true));

    public static final RegistryObject<Block> CLOUD_TRAPDOOR = BLOCKS.register("cloud_trapdoor", () -> new TrapDoorBlock(Block.Properties.copy(Blocks.SNOW_BLOCK).noOcclusion().isValidSpawn((state, level, pos, entityType) -> false), SMCWoodTypes.BROCCOLI_SET));

    public static final RegistryObject<Block> PERKIN_LANTERN = BLOCKS.register("perkin_lantern", () -> new LanternBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).forceSolidOn().requiresCorrectToolForDrops().strength(3.5F).sound(SoundType.LANTERN).lightLevel((p_152677_) -> 15).noOcclusion().pushReaction(PushReaction.DESTROY)));
    public static final RegistryObject<Block> FROSTIUM_LANTERN = BLOCKS.register("frostium_lantern", () -> new LanternBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).forceSolidOn().requiresCorrectToolForDrops().strength(3.5F).sound(SoundType.LANTERN).lightLevel((p_152677_) -> 15).noOcclusion().pushReaction(PushReaction.DESTROY)));
    public static final RegistryObject<Block> ZINC_LANTERN = BLOCKS.register("zinc_lantern", () -> new LanternBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).forceSolidOn().requiresCorrectToolForDrops().strength(3.5F).sound(SoundType.LANTERN).lightLevel((p_152677_) -> 15).noOcclusion().pushReaction(PushReaction.DESTROY)));

    public static final RegistryObject<Block> BROCCOLI_FLORETS = BLOCKS.register("broccoli_florets", () -> new CommonBlocks(Block.Properties.copy(Blocks.NETHER_WART_BLOCK)));

    public static final RegistryObject<Block> FROSTIUM_BRICKS = BLOCKS.register("frostium_bricks", () -> new CommonBlocks(Block.Properties.copy(Blocks.DIAMOND_BLOCK)));
    public static final RegistryObject<Block> FROSTIUM_BRICKS_STAIRS = BLOCKS.register("frostium_bricks_stairs", () -> new StairBlock(BlockRegistry.FROSTIUM_BRICKS.get().defaultBlockState(), Block.Properties.copy(Blocks.DIAMOND_BLOCK)));
    public static final RegistryObject<Block> FROSTIUM_BRICKS_SLAB = BLOCKS.register("frostium_bricks_slab", () -> new SlabBlock(Block.Properties.copy(Blocks.DIAMOND_BLOCK)));
    public static final RegistryObject<Block> ZINC_BRICKS = BLOCKS.register("zinc_bricks", () -> new CommonBlocks(Block.Properties.copy(Blocks.GOLD_BLOCK)));
    public static final RegistryObject<Block> ZINC_BRICKS_STAIRS = BLOCKS.register("zinc_bricks_stairs", () -> new StairBlock(BlockRegistry.FROSTIUM_BRICKS.get().defaultBlockState(), Block.Properties.copy(Blocks.GOLD_BLOCK)));
    public static final RegistryObject<Block> ZINC_BRICKS_SLAB = BLOCKS.register("zinc_bricks_slab", () -> new SlabBlock(Block.Properties.copy(Blocks.GOLD_BLOCK)));
    public static final RegistryObject<Block> PERKIN_BRICKS = BLOCKS.register("perkin_bricks", () -> new CommonBlocks(Block.Properties.copy(Blocks.GOLD_BLOCK)));
    public static final RegistryObject<Block> PERKIN_BRICKS_STAIRS = BLOCKS.register("perkin_bricks_stairs", () -> new StairBlock(BlockRegistry.FROSTIUM_BRICKS.get().defaultBlockState(), Block.Properties.copy(Blocks.GOLD_BLOCK)));
    public static final RegistryObject<Block> PERKIN_BRICKS_SLAB = BLOCKS.register("perkin_bricks_slab", () -> new SlabBlock(Block.Properties.copy(Blocks.GOLD_BLOCK)));
    public static final RegistryObject<Block> FROSTIUM_CHAIN = BLOCKS.register("frostium_chain", () -> new ChainBlock(BlockBehaviour.Properties.copy(Blocks.CHAIN)));
    public static final RegistryObject<Block> FROSTIUM_BARS =BLOCKS.register("frostium_bars", () -> new IronBarsBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BARS)));
    public static final RegistryObject<Block> PERKIN_CHAIN = BLOCKS.register("perkin_chain", () -> new ChainBlock(BlockBehaviour.Properties.copy(Blocks.CHAIN)));
    public static final RegistryObject<Block> PERKIN_BARS =BLOCKS.register("perkin_bars", () -> new IronBarsBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BARS)));
    public static final RegistryObject<Block> ZINC_CHAIN = BLOCKS.register("zinc_chain", () -> new ChainBlock(BlockBehaviour.Properties.copy(Blocks.CHAIN)));
    public static final RegistryObject<Block> ZINC_BARS =BLOCKS.register("zinc_bars", () -> new IronBarsBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BARS)));

    public static final RegistryObject<Block> POTTED_BROCCOLI = BLOCKS.register("potted_broccoli", () -> new FlowerPotBlock(() -> (FlowerPotBlock) Blocks.FLOWER_POT, BlockRegistry.BROCCOLI_PLANT_BLOCK, BlockBehaviour.Properties.copy(Blocks.POTTED_DANDELION)));

    public static final RegistryObject<Block> FROST_PIE_BLOCK = BLOCKS.register("frost_pie_block", () -> new BasePieBlock(BlockBehaviour.Properties.copy(Blocks.CAKE), ItemRegistry.FROST_PIE_SLICE));
    public static final RegistryObject<Block> SALT_FISH_PIE_BLOCK = BLOCKS.register("salt_fish_pie_block", () -> new BasePieBlock(BlockBehaviour.Properties.copy(Blocks.CAKE), ItemRegistry.SALT_FISH_PIE_SLICE));

    public static final RegistryObject<Block> GQKJ_CHAR_SIU_PORK_KNUCKLE_RICE = BLOCKS.register("gqkj_char_siu_pork_knuckle_rice", () -> new PorkRiceBlock(BlockBehaviour.Properties.copy(Blocks.DECORATED_POT), ItemRegistry.BOWL_OF_GQKJ_CHAR_SIU_PORK_KNUCKLE_RICE, true));

    private static BlockBehaviour.Properties woodProperties() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava();
    }

    private static BlockBehaviour.Properties signProperties() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollission().strength(1.0F).ignitedByLava();
    }
}
