package com.starmeow.smc.helper;

import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.StemBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.Collections;
import java.util.Comparator;
import java.util.Objects;
import java.util.Optional;

public class BlockHelper {
    public static float getBlockPosDistance(BlockPos pos1, BlockPos pos2){
        return (float) (Math.sqrt(Math.pow(Math.sqrt(Math.pow(pos1.getX() - pos2.getX(), 2) + Math.pow(pos1.getY() - pos2.getY(), 2)), 2) + Math.pow(pos1.getZ() - pos2.getZ(), 2)));
    }

    public static boolean isMaxAgedBlock(BlockState state){
        if (isAgedBlock(state)) {
            IntegerProperty intProp = getStateAgeProperty(state);
            if(intProp != null){
                int ageValue = state.getValue(intProp);
                int maxAgeValue = intProp.max;
                if(ageValue == maxAgeValue){
                    return !(state.getBlock() instanceof StemBlock);
                }
            }
        }
        return false;
    }

    public static boolean isGrowingAgedBlock(BlockState state){
        if (isAgedBlock(state)) {
            IntegerProperty intProp = getStateAgeProperty(state);
            if(intProp != null){
                int ageValue = state.getValue(intProp);
                int maxAgeValue = intProp.max;
                if(ageValue != maxAgeValue){
                    return !(state.getBlock() instanceof StemBlock);
                }
            }
        }
        return false;
    }

    public static boolean isAgedBlock(final BlockState state){
        return state.getProperties().stream().anyMatch(prop ->
            prop instanceof IntegerProperty && prop.getName().equalsIgnoreCase("age")
        );
    }

    @Nonnull
    public static BlockState setBlockAge(final BlockState state, final int age){
        if (!isAgedBlock(state)) {
            return state;
        }

        final IntegerProperty intProp = getStateAgeProperty(state);
        if (Objects.isNull(intProp)) {
            return state;
        }

        final int max = intProp.max;
        final int min = Collections.min(intProp.getPossibleValues());
        return state.setValue(intProp, Mth.clamp(age, min, max));
    }

    @Nonnull
    public static BlockState setBlockAgeToMax(BlockState state){
        if (!isAgedBlock(state)) {
            return state;
        }

        final IntegerProperty intProp = getStateAgeProperty(state);
        return Objects.nonNull(intProp) ? state.setValue(intProp, intProp.max) : state;
    }

    @Nullable
    public static IntegerProperty getStateAgeProperty(final BlockState state) {
        final Optional<Property<?>> opt = state.getProperties().stream()
            .filter(it -> it instanceof IntegerProperty)
            .filter(it -> it.getName().equalsIgnoreCase("age"))
            .findFirst();
        return (IntegerProperty) opt.orElse(null);
    }
}
