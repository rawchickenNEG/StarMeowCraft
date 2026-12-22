package com.starmeow.smc.data;

import com.starmeow.smc.StarMeowCraft;
import com.starmeow.smc.init.ItemRegistry;
import com.starmeow.smc.tags.FDTags;
import com.starmeow.smc.tags.ForgeTags;
import com.starmeow.smc.tags.MCTags;
import com.starmeow.smc.tags.SMCTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;

import javax.annotation.Nullable;
import java.util.concurrent.CompletableFuture;

public class ItemtagProvider extends ItemTagsProvider {
    public ItemtagProvider(PackOutput p_275343_, CompletableFuture<HolderLookup.Provider> p_275729_,
                           CompletableFuture<TagLookup<Block>> p_275322_, @Nullable ExistingFileHelper existingFileHelper) {
        super(p_275343_, p_275729_, p_275322_, StarMeowCraft.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {
        this.tag(ItemTags.MUSIC_DISCS)
                .add(ItemRegistry.MUSIC_DISC_LAODA.get())
                .add(ItemRegistry.MUSIC_DISC_NYAN_CAT.get())
                .add(ItemRegistry.MUSIC_DISC_BAD_APPLE.get())
                .add(ItemRegistry.MUSIC_DISC_GOD_PICKAXE.get())
                .add(ItemRegistry.MUSIC_DISC_FRIENDS_DRINK.get());
        this.tag(ForgeTags.CHICKEN).add(Items.COOKED_CHICKEN);
        this.tag(ForgeTags.BEEF).add(Items.COOKED_BEEF);
        this.tag(ForgeTags.MUTTON).add(Items.COOKED_MUTTON);
        this.tag(ForgeTags.PORK).add(Items.COOKED_PORKCHOP);
        this.tag(ForgeTags.MILK).add(Items.MILK_BUCKET);
        this.tag(SMCTags.CHICKEN_COMPAT)
                .add(Items.COOKED_CHICKEN)
                .addTag(ForgeTags.CHICKEN);
        this.tag(SMCTags.BEEF_COMPAT)
                .add(Items.COOKED_BEEF)
                .addTag(ForgeTags.BEEF);
        this.tag(SMCTags.MILK_COMPAT)
                .add(Items.MILK_BUCKET)
                .addTag(ForgeTags.MILK);
        this.tag(SMCTags.MUTTON_COMPAT)
                .add(Items.COOKED_MUTTON)
                .addTag(ForgeTags.MUTTON);
        this.tag(SMCTags.PORK_COMPAT)
                .add(Items.COOKED_PORKCHOP)
                .addTag(ForgeTags.PORK);
        this.tag(SMCTags.MEAT_COMPAT)
                .addTag(SMCTags.BEEF_COMPAT)
                .addTag(SMCTags.CHICKEN_COMPAT)
                .addTag(SMCTags.PORK_COMPAT)
                .addTag(SMCTags.MUTTON_COMPAT);
        this.tag(SMCTags.VACUUM_SNIFFER_DROP)
                .add(Items.TORCHFLOWER_SEEDS)
                .add(Items.PITCHER_POD);
        this.tag(ForgeTags.SEEDS)
                .add(ItemRegistry.BROCCOLI_SEED.get())
                .add(ItemRegistry.PEA.get());
        this.tag(ForgeTags.CROPS)
                .add(
                        ItemRegistry.BROCCOLI.get(),
                        ItemRegistry.CAULIFLOWER.get(),
                        ItemRegistry.PEA.get(),
                        ItemRegistry.PEA_POD.get()
                );
        this.tag(ForgeTags.VEGETABLES)
                .add(
                        ItemRegistry.BROCCOLI.get(),
                        ItemRegistry.CAULIFLOWER.get(),
                        ItemRegistry.PUMPKIN_PILE.get(),
                        ItemRegistry.PEA.get()
                );
        this.tag(ForgeTags.FRUITS)
                .add(
                        ItemRegistry.FROST_BERRIES.get(),
                        ItemRegistry.MELON_HALF.get()
                );
        this.tag(ForgeTags.INGOTS)
                .add(ItemRegistry.PERKIN_INGOT.get(),
                        ItemRegistry.FROSTIUM_INGOT.get(),
                        ItemRegistry.ZINC_INGOT.get()
                );
        this.tag(ForgeTags.NUGGETS)
                .add(ItemRegistry.PERKIN_NUGGET.get(),
                        ItemRegistry.FROSTIUM_NUGGET.get(),
                        ItemRegistry.ZINC_NUGGET.get()
                );
        this.tag(ForgeTags.STORAGE_BLOCKS)
                .add(
                        ItemRegistry.FROSTIUM_BLOCK.get(),
                        ItemRegistry.FROSTIUM_BLOCK.get(),
                        ItemRegistry.ZINC_BLOCK.get()
                );
        this.tag(ForgeTags.RAW_MATERIALS)
                .add(
                        ItemRegistry.RAW_PERKIN.get(),
                        ItemRegistry.RAW_FROSTIUM.get(),
                        ItemRegistry.RAW_ZINC.get()
                );
        this.tag(ForgeTags.ORES)
                .add(
                        ItemRegistry.PERKIN_ORE.get(),
                        ItemRegistry.FROSTIUM_ORE.get(),
                        ItemRegistry.DEEPSLATE_PERKIN_ORE.get(),
                        ItemRegistry.BLUE_ICE_FROSTIUM_ORE.get(),
                        ItemRegistry.ZINC_ORE.get(),
                        ItemRegistry.END_ZINC_ORE.get(),
                        ItemRegistry.TUFF_ZINC_ORE.get()
                );
        this.tag(MCTags.TRIMMABLE_ARMOR)
                .add(ItemRegistry.FROSTIUM_HELMET.get())
                .add(ItemRegistry.BROCCOLI_BOOTS.get())
                .add(ItemRegistry.FROSTIUM_BOOTS.get())
                .add(ItemRegistry.CHOCOLATE_BOOTS.get())
                .add(ItemRegistry.CHOCOLATE_LEGGINGS.get())
                .add(ItemRegistry.CHOCOLATE_CHESTPLATE.get())
                .add(ItemRegistry.CHOCOLATE_HELMET.get());
        this.tag(MCTags.ARROWS)
                .add(ItemRegistry.FROST_ARROW.get());
        this.tag(FDTags.FD_KNIFES)
                .add(
                        ItemRegistry.CLEAVER.get(),
                        ItemRegistry.DEVOUR_KNIFE.get(),
                        ItemRegistry.SWISS_ARMY_KNIFE.get(),
                        ItemRegistry.DIAMOND_SWISS_ARMY_KNIFE.get(),
                        ItemRegistry.NETHERITE_SWISS_ARMY_KNIFE.get()
                );
        this.tag(ForgeTags.FG_KNIFES)
                .add(ItemRegistry.CLEAVER.get())
                .add(ItemRegistry.DEVOUR_KNIFE.get())
                .add(ItemRegistry.SWISS_ARMY_KNIFE.get())
                .add(ItemRegistry.DIAMOND_SWISS_ARMY_KNIFE.get())
                .add(ItemRegistry.NETHERITE_SWISS_ARMY_KNIFE.get());
        this.tag(ForgeTags.RAW_FISHES)
                .add(
                        ItemRegistry.SALT_FISH.get(),
                        ItemRegistry.RAW_SALT_FISH_SLICE.get()
                );
        this.tag(ForgeTags.COOKED_FISHES)
                .add(
                        ItemRegistry.COOKED_SALT_FISH.get(),
                        ItemRegistry.COOKED_SALT_FISH_SLICE.get()
                );
        this.tag(MCTags.TRIM_MATERIALS)
                .add(
                        ItemRegistry.PERKIN_INGOT.get(),
                        ItemRegistry.FROSTIUM_INGOT.get(),
                        ItemRegistry.PERFROSTITE_INGOT.get(),
                        ItemRegistry.BROCCOLI.get(),
                        ItemRegistry.CHICKEN_CHOP.get(),
                        ItemRegistry.RAINBOW_CHIP.get()
                );
        this.tag(MCTags.TRIM_TEMPLATES)
                .add(
                        ItemRegistry.IRON_ARMOR_TRIM_SMITHING_TEMPLATE.get(),
                        ItemRegistry.NETHERITE_ARMOR_TRIM_SMITHING_TEMPLATE.get(),
                        ItemRegistry.CHOP_ARMOR_TRIM_SMITHING_TEMPLATE.get()
                    );
        this.tag(SMCTags.CLOUD)
                .add(
                        ItemRegistry.CLOUD.get(),
                        ItemRegistry.CIRRUS_CLOUD.get(),
                        ItemRegistry.THIN_CLOUD.get(),
                        ItemRegistry.THIN_CIRRUS_CLOUD.get(),
                        ItemRegistry.CLOUD_FLOOR.get(),
                        ItemRegistry.CLOUD_PILLAR.get(),
                        ItemRegistry.CLOUD_BRICKS.get(),
                        ItemRegistry.CLOUD_WALL.get(),
                        ItemRegistry.CLOUD_FLOOR_WALL.get(),
                        ItemRegistry.CLOUD_BRICKS_WALL.get(),
                        ItemRegistry.CLOUD_STAIRS.get(),
                        ItemRegistry.CLOUD_FLOOR_STAIRS.get(),
                        ItemRegistry.CLOUD_BRICKS_STAIRS.get(),
                        ItemRegistry.CLOUD_SLAB.get(),
                        ItemRegistry.CLOUD_FLOOR_SLAB.get(),
                        ItemRegistry.CLOUD_BRICKS_SLAB.get()
                );

        this.tag(SMCTags.EASTER_BUNNY_EGG_COMPONENTS)
                .add(
                        ItemRegistry.CLOUD.get(),
                        ItemRegistry.CIRRUS_CLOUD.get(),
                        ItemRegistry.CLOUD_FLOOR.get(),
                        ItemRegistry.CLOUD_PILLAR.get(),
                        ItemRegistry.CLOUD_BRICKS.get()
                );

        //木制品
        this.tag(ItemTags.LOGS_THAT_BURN).add(
                ItemRegistry.BROCCOLI_STEM.get(),
                ItemRegistry.BROCCOLI_BURL.get()
        );
        this.tag(ItemTags.PLANKS).add(
                ItemRegistry.BROCCOLI_PLANKS.get()
        );
        this.tag(ItemTags.WOODEN_STAIRS).add(
                ItemRegistry.BROCCOLI_STAIRS.get()
        );
        this.tag(ItemTags.WOODEN_SLABS).add(
                ItemRegistry.BROCCOLI_SLAB.get()
        );
        this.tag(ItemTags.WOODEN_FENCES).add(
                ItemRegistry.BROCCOLI_FENCE.get()
        );
        this.tag(ItemTags.FENCE_GATES).add(
                ItemRegistry.BROCCOLI_FENCE_GATE.get()
        );
        this.tag(ItemTags.WOODEN_DOORS).add(
                ItemRegistry.BROCCOLI_DOOR.get()
        );
        this.tag(ItemTags.WOODEN_TRAPDOORS).add(
                ItemRegistry.BROCCOLI_TRAPDOOR.get()
        );
        this.tag(ItemTags.WOODEN_PRESSURE_PLATES).add(
                ItemRegistry.BROCCOLI_PRESSURE_PLATE.get()
        );
        this.tag(ItemTags.WOODEN_BUTTONS).add(
                ItemRegistry.BROCCOLI_BUTTON.get()
        );
        this.tag(ItemTags.SIGNS).add(
                ItemRegistry.BROCCOLI_SIGN.get()
        );
        this.tag(ItemTags.HANGING_SIGNS).add(
                ItemRegistry.BROCCOLI_HANGING_SIGN.get()
        );
    }
}