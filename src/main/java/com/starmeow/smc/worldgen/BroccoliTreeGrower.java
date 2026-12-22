package com.starmeow.smc.worldgen;

import com.starmeow.smc.StarMeowCraft;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.grower.AbstractTreeGrower;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;

public class BroccoliTreeGrower extends AbstractTreeGrower {
    public static final ResourceKey<ConfiguredFeature<?, ?>> BROCCOLI_TREE = ResourceKey.create(Registries.CONFIGURED_FEATURE, new ResourceLocation(StarMeowCraft.MODID, "broccoli_tree"));
    protected ResourceKey<ConfiguredFeature<?, ?>> getConfiguredFeature(RandomSource p_256119_, boolean p_256536_) {
        return BROCCOLI_TREE;
    }
}