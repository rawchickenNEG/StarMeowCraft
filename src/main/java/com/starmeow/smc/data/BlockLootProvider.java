package com.starmeow.smc.data;

import com.starmeow.smc.init.BlockRegistry;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraftforge.registries.RegistryObject;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class BlockLootProvider extends BlockLootSubProvider {
    private final Set<Block> generatedBlocks = new LinkedHashSet<>();

    public BlockLootProvider() {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags());
    }


    @Override
    protected void add(Block block, LootTable.Builder builder) {
        super.add(block, builder);
        this.generatedBlocks.add(block);
    }

    @Override
    protected void generate() {

        // 掉落自身的普通方块
        List<Block> dropSelfBlocks = List.of(
                BlockRegistry.FROSTIUM_BLOCK.get(),
                BlockRegistry.PERKIN_BLOCK.get(),
                BlockRegistry.ZINC_BLOCK.get(),

                BlockRegistry.RAW_FROSTIUM_BLOCK.get(),
                BlockRegistry.RAW_PERKIN_BLOCK.get(),
                BlockRegistry.RAW_ZINC_BLOCK.get(),

                BlockRegistry.CLOUD.get(),
                BlockRegistry.CIRRUS_CLOUD.get(),
                BlockRegistry.THIN_CLOUD.get(),
                BlockRegistry.THIN_CIRRUS_CLOUD.get(),
                BlockRegistry.CLOUD_FLOOR.get(),
                BlockRegistry.CLOUD_BRICKS.get(),
                BlockRegistry.CLOUD_PILLAR.get(),

                BlockRegistry.CLOUD_STAIRS.get(),
                BlockRegistry.CLOUD_WALL.get(),
                BlockRegistry.CLOUD_FLOOR_STAIRS.get(),
                BlockRegistry.CLOUD_FLOOR_WALL.get(),
                BlockRegistry.CLOUD_BRICKS_STAIRS.get(),
                BlockRegistry.CLOUD_BRICKS_WALL.get(),

                BlockRegistry.FROSTIUM_BRICKS.get(),
                BlockRegistry.FROSTIUM_BRICKS_STAIRS.get(),

                BlockRegistry.PERKIN_BRICKS.get(),
                BlockRegistry.PERKIN_BRICKS_STAIRS.get(),

                BlockRegistry.ZINC_BRICKS.get(),
                BlockRegistry.ZINC_BRICKS_STAIRS.get(),

                BlockRegistry.FROSTIUM_CHAIN.get(),
                BlockRegistry.FROSTIUM_BARS.get(),
                BlockRegistry.FROSTIUM_LANTERN.get(),

                BlockRegistry.PERKIN_CHAIN.get(),
                BlockRegistry.PERKIN_BARS.get(),
                BlockRegistry.PERKIN_LANTERN.get(),

                BlockRegistry.ZINC_CHAIN.get(),
                BlockRegistry.ZINC_BARS.get(),
                BlockRegistry.ZINC_LANTERN.get(),

                BlockRegistry.BROCCOLI_STEM.get(),
                BlockRegistry.BROCCOLI_BURL.get(),
                BlockRegistry.BROCCOLI_PLANKS.get(),
                BlockRegistry.BROCCOLI_STAIRS.get(),
                BlockRegistry.BROCCOLI_FENCE.get(),
                BlockRegistry.BROCCOLI_FENCE_GATE.get(),
                BlockRegistry.BROCCOLI_BUTTON.get(),
                BlockRegistry.BROCCOLI_PRESSURE_PLATE.get(),
                BlockRegistry.BROCCOLI_TRAPDOOR.get(),
                BlockRegistry.BROCCOLI_SIGN.get(),
                BlockRegistry.BROCCOLI_HANGING_SIGN.get()
        );
        dropSelfBlocks.forEach(this::dropSelf);
        // 台阶掉落
        List<Block> slabBlocks = List.of(
                BlockRegistry.CLOUD_SLAB.get(),
                BlockRegistry.CLOUD_FLOOR_SLAB.get(),
                BlockRegistry.CLOUD_BRICKS_SLAB.get(),
                BlockRegistry.FROSTIUM_BRICKS_SLAB.get(),
                BlockRegistry.PERKIN_BRICKS_SLAB.get(),
                BlockRegistry.ZINC_BRICKS_SLAB.get(),
                BlockRegistry.BROCCOLI_SLAB.get()
        );
        slabBlocks.forEach(block ->
                this.add(block, this::createSlabItemTable)
        );
        // 门的掉落
        List<Block> doorBlocks = List.of(
                BlockRegistry.BROCCOLI_DOOR.get()
        );
        doorBlocks.forEach(block ->
                this.add(block, this::createDoorTable)
        );
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return this.generatedBlocks;
    }
}