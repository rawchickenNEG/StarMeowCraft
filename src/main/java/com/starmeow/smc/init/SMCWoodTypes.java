package com.starmeow.smc.init;

import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;

public class SMCWoodTypes {
    public static final BlockSetType BROCCOLI_SET = BlockSetType.register(new BlockSetType("smc:broccoli"));
    public static final WoodType BROCCOLI = WoodType.register(new WoodType("smc:broccoli", BROCCOLI_SET));
}
