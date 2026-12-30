package com.starmeow.smc.config;
import com.starmeow.smc.StarMeowCraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.config.ModConfigEvent;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Mod.EventBusSubscriber(modid = StarMeowCraft.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class Config
{
    public static ForgeConfigSpec COMMON_CONFIG;
    public static ForgeConfigSpec CLIENT_CONFIG;
    // COMMON
    public static final String LUCKY_CLOVER = "LuckyClover";
    public static ForgeConfigSpec.BooleanValue LUCKY_CLOVER_CREATIVE;
    public static ForgeConfigSpec.BooleanValue LUCKY_CLOVER_STACK;
    public static ForgeConfigSpec.IntValue LUCKY_CLOVER_CD;
    public static ForgeConfigSpec.BooleanValue LUCKY_CLOVER_DISABLE;
    public static final String LUCKY_NUGGET = "LuckyNugget";
    public static ForgeConfigSpec.IntValue LUCKY_NUGGET_DURATION;
    public static ForgeConfigSpec.IntValue LUCKY_NUGGET_AMP;
    public static ForgeConfigSpec.BooleanValue LUCKY_NUGGET_INFINITE;
    public static final String BAD_APPLE = "BadApple";
    public static ForgeConfigSpec.IntValue BAD_APPLE_RATE;
    public static ForgeConfigSpec.IntValue BAD_APPLE_RATE_WITH_EFFECT;
    public static final String DEVOUR_SWORD = "TheUniforged(DevourSword)";
    public static ForgeConfigSpec.BooleanValue DEVOUR_SWORD_SHOOT;
    public static ForgeConfigSpec.DoubleValue DEVOUR_SWORD_ADD;
    public static ForgeConfigSpec.DoubleValue DEVOUR_SWORD_SHOOT_DAMAGE;
    public static ForgeConfigSpec.IntValue DEVOUR_SWORD_UPGRADE;
    public static ForgeConfigSpec.IntValue DEVOUR_SWORD_MAX;
    public static final String ZENISH = "Zenish";
    public static ForgeConfigSpec.DoubleValue ZENISH_SHOOT_DAMAGE;
    public static final String DEVOUR_KNIFE = "DevourKnife";
    public static ForgeConfigSpec.DoubleValue DEVOUR_KNIFE_ADD;
    public static final String DIVINE_HALO = "DivineHalo";
    public static ForgeConfigSpec.DoubleValue DIVINE_HALO_MAX_REDUCE;
    public static ForgeConfigSpec.DoubleValue DIVINE_HALO_MIN_REDUCE;
    public static ForgeConfigSpec.DoubleValue DIVINE_HALO_DECREASE_REDUCE;
    public static ForgeConfigSpec.IntValue DIVINE_HALO_COOLDOWN;
    public static ForgeConfigSpec.IntValue DIVINE_HALO_ITEM_COOLDOWN;
    public static final String DIVINE_SHARD = "DivineShard";
    public static ForgeConfigSpec.IntValue DIVINE_SHARD_CHALLENGE_1;
    public static ForgeConfigSpec.IntValue DIVINE_SHARD_CHALLENGE_2;
    public static ForgeConfigSpec.IntValue DIVINE_SHARD_CHALLENGE_3;
    public static ForgeConfigSpec.IntValue DIVINE_SHARD_CHALLENGE_4;
    public static final String WATERING_CAN = "WateringCan";
    public static ForgeConfigSpec.BooleanValue WATERING_CAN_INFINITY;
    public static final String TEMPLATE_SHROUD = "TemplateShroud";
    public static ForgeConfigSpec.BooleanValue TEMPLATE_SHROUD_ABSORB;
    public static ForgeConfigSpec.DoubleValue TEMPLATE_SHROUD_ADD;
    public static ForgeConfigSpec.IntValue TEMPLATE_SHROUD_ABSORB_DURATION;
    public static final String HEIRLOOM_KNIFE = "HeirloomKnife";
    public static ForgeConfigSpec.DoubleValue KNIFE_MIN_ATK;
    public static ForgeConfigSpec.DoubleValue KNIFE_MAX_ATK;
    public static ForgeConfigSpec.BooleanValue KNIFE_USE_CLOVER_BLACKLIST;
    public static final String CALIBUR = "Calibur";
    public static final ForgeConfigSpec.ConfigValue<String> CALIBUR_EFFECT;
    public static ForgeConfigSpec.IntValue CALIBUR_EFFECT_LEVEL;
    public static final String EXCALIBUR = "Excalibur";
    public static ForgeConfigSpec.DoubleValue AURA_BASE_DAMAGE;
    public static ForgeConfigSpec.DoubleValue AURA_EXTRA_DAMAGE;
    public static ForgeConfigSpec.DoubleValue DIVINE_DAMAGE;
    public static final String GIANT_JINGU_BANG = "GiantJinGuBang";
    public static ForgeConfigSpec.DoubleValue BANG_BASE_DAMAGE;
    public static ForgeConfigSpec.DoubleValue BANG_EXTRA_DAMAGE;
    public static ForgeConfigSpec.DoubleValue BANG_DOT_DAMAGE;
    public static ForgeConfigSpec.IntValue BANG_CD;
    public static final String COFFEE = "CoffeeItem";
    public static ForgeConfigSpec.IntValue COFFEE_COOLDOWN;
    public static final String RAINBOW_BOW = "RainBow";
    public static ForgeConfigSpec.IntValue ARROW_NUMBER_RAIN;
    public static ForgeConfigSpec.IntValue ARROW_NUMBER_THUNDER;
    public static final String PERKIN_WAND = "PerkinWand";
    public static ForgeConfigSpec.DoubleValue BULLET_DAMAGE;
    public static ForgeConfigSpec.DoubleValue BULLET_DAMAGE_ENCHANTMENT;
    public static final String MINI_BEDROCK = "MiniBedrock";
    public static ForgeConfigSpec.IntValue BEDROCK_RATE;
    public static ForgeConfigSpec.BooleanValue ENABLE_BEDROCK;
    public static final String MCR_SWORD = "MCrSword";
    public static ForgeConfigSpec.BooleanValue MCR_DAMAGE_ABILITY;
    public static final String GRAND_SWORD = "GrandSword";
    public static ForgeConfigSpec.DoubleValue GRAND_CHANGE;
    public static final String SAVAGE_SWORD = "SavageSword";
    public static ForgeConfigSpec.DoubleValue SAVAGE_DAMAGE;
    public static final String EMPEROR_SWORD = "EmperorsNewSword";
    public static ForgeConfigSpec.DoubleValue EMPEROR_DAMAGE;
    public static final String VILLAGE_STRUCTURE = "VillageStructures";
    public static ForgeConfigSpec.BooleanValue ENABLE_LATRINE;
    public static ForgeConfigSpec.BooleanValue ENABLE_FAULT_HOUSE;
    public static final String RED_GLASSES = "RedFrameGlasses";
    public static ForgeConfigSpec.IntValue GLASSES_REPUTATION;
    public static final String TODAYS_MENU = "TodaysMenu";
    public static final String WANTED_LIST = "WantedList";
    public static final String FROSTIUM_SHACKLE = "FrostiumShackle";
    public static final String SALMON_SWORD = "SalmonSword";
    public static ForgeConfigSpec.DoubleValue SALMON_SWORD_PERCENTAGE;
    public static ForgeConfigSpec.BooleanValue SALMON_SWORD_ABILITY;
    public static final String BARRIER_PICKAXE = "BarrierPickaxe";
    public static ForgeConfigSpec.BooleanValue BARRIER_PICKAXE_BLOCKENTITY;

    public static ForgeConfigSpec.IntValue SHACKLE_MAX_ABSORB;
    public static ForgeConfigSpec.DoubleValue SHACKLE_ARMOR_ADD;
    public static ForgeConfigSpec.DoubleValue SHACKLE_TOUGHNESS_ADD;
    public static ForgeConfigSpec.DoubleValue SHACKLE_SPEED_REDUCE;

    private static final ForgeConfigSpec.ConfigValue<List<? extends String>> LUCKY_CLOVER_BLACKLIST_ITEM_STRINGS;
    private static final ForgeConfigSpec.ConfigValue<List<? extends String>> LUCKY_CLOVER_WHITELIST_ITEM_STRINGS;
    private static final ForgeConfigSpec.ConfigValue<List<? extends String>> KNIFE_BLACKLIST_ITEM_STRINGS;
    private static final ForgeConfigSpec.ConfigValue<List<? extends String>> KNIFE_WHITELIST_ITEM_STRINGS;
    private static final ForgeConfigSpec.ConfigValue<List<? extends String>> CLEAVER_BLACKLIST_ITEM_STRINGS;
    private static final ForgeConfigSpec.ConfigValue<List<? extends String>> CLEAVER_WHITELIST_ITEM_STRINGS;
    private static final ForgeConfigSpec.ConfigValue<List<? extends String>> LUCKY_NUGGET_BLACKLIST_EFFECTS_STRINGS;
    private static final ForgeConfigSpec.ConfigValue<List<? extends String>> LUCKY_NUGGET_WHITELIST_EFFECTS_STRINGS;
    private static final ForgeConfigSpec.ConfigValue<List<? extends String>> WANTED_LIST_BLACKLIST_ENTITIES_STRINGS;
    private static final ForgeConfigSpec.ConfigValue<List<? extends String>> WANTED_LIST_WHITELIST_ENTITIES_STRINGS;
    private static final ForgeConfigSpec.ConfigValue<List<? extends String>> TODAYS_MENU_BLACKLIST_ITEMS_STRINGS;
    private static final ForgeConfigSpec.ConfigValue<List<? extends String>> TODAYS_MENU_WHITELIST_ITEMS_STRINGS;
    // CLIENT
    public static final String CLIENT_CONFIGS = "ClientConfig";
    public static ForgeConfigSpec.BooleanValue LAVA_TRANSPARENT;
    public static ForgeConfigSpec.BooleanValue FLYING_SWORD_PARTICLE;
    public static ForgeConfigSpec.BooleanValue SWORD_AURA_PARTICLE;
    public static ForgeConfigSpec.BooleanValue MAGIC_ARROW_PARTICLE;
    public static ForgeConfigSpec.BooleanValue MAGIC_BULLET_PARTICLE;
    public static ForgeConfigSpec.BooleanValue FROST_ARROW_PARTICLE;

    static {
        ForgeConfigSpec.Builder COMMON_BUILDER = new ForgeConfigSpec.Builder();
        ForgeConfigSpec.Builder CLIENT_BUILDER = new ForgeConfigSpec.Builder();

        COMMON_BUILDER.push(LUCKY_CLOVER);
        LUCKY_CLOVER_CREATIVE = COMMON_BUILDER.comment("If it's true, Lucky Clover will drop banned items (like Debug and Creative items)")
                .define("LuckyCloverCreative", false);
        LUCKY_CLOVER_STACK = COMMON_BUILDER.comment("If it's true, Lucky Clover will get random stack size of item (depends on the max stack size of this item)")
                .define("LuckyCloverStack", false);
        LUCKY_CLOVER_CD = COMMON_BUILDER.comment("Define the cooldown of Lucky Clover (in MC tick)")
                .defineInRange("LuckyCloverCD", 20, 0, Integer.MAX_VALUE);
        LUCKY_CLOVER_BLACKLIST_ITEM_STRINGS = COMMON_BUILDER
                .comment("A list of items (ID or Regex) which can never be obtained from Lucky Clover.")
                .defineListAllowEmpty("LuckyCloverBlacklistItems",
                        List.of("minecraft:bedrock",
                                "minecraft:command_block",
                                "minecraft:repeating_command_block",
                                "minecraft:chain_command_block",
                                "minecraft:command_block_minecart",
                                "minecraft:jigsaw",
                                "minecraft:structure_block",
                                "minecraft:structure_void",
                                "minecraft:barrier",
                                "minecraft:light",
                                "minecraft:potion",
                                "minecraft:knowledge_book",
                                "minecraft:end_portal_frame",
                                "create:handheld_worldshaper",
                                "enigmaticlegacy:enigmatic_item",
                                "enigmaticlegacy:the_judgement",
                                "slashblade:slashblade",
                                "tacz:ammo",
                                "tacz:modern_kinetic_gun",
                                "tacz:attachment",
                                ".*creative.*",
                                ".*debug.*",
                                "^avaritia.*"
                        ), Config::validateItemRule);

        LUCKY_CLOVER_WHITELIST_ITEM_STRINGS = COMMON_BUILDER
                .comment("(Not recommended!) A list of items (ID or Regex) which Lucky Clover can only contain. Empty means no whitelist.")
                .defineListAllowEmpty("LuckyCloverWhitelistItems",
                        List.of(), Config::validateItemRule);

        LUCKY_CLOVER_DISABLE = COMMON_BUILDER.comment("If it's true, Lucky Clover will lose the ability of dropping items.")
                .define("LuckyCloverDisable", false);
        COMMON_BUILDER.pop();

        COMMON_BUILDER.push(LUCKY_NUGGET);
        LUCKY_NUGGET_DURATION = COMMON_BUILDER.comment("Define the duration of effects which gives by Lucky Nugget (in tick)")
                .defineInRange("LuckyNuggetDuration", 6000, 0, Integer.MAX_VALUE);
        LUCKY_NUGGET_AMP = COMMON_BUILDER.comment("Define the amplifier (level) of effects which gives by Lucky Nugget (0 means I, 1 means II and so on.)")
                .defineInRange("LuckyNuggetAmp", 0, 0, 100);
        LUCKY_NUGGET_INFINITE = COMMON_BUILDER.comment("If it's true, the duration of effects gives by Lucky Nugget will be infinite.")
                .define("LuckyNuggetInfinite", false);
        LUCKY_NUGGET_WHITELIST_EFFECTS_STRINGS = COMMON_BUILDER
                .comment("A list of effects (ID or Regex) which can only be applied by Lucky Nugget. Empty means no whitelist.")
                .defineListAllowEmpty("LuckyNuggetWhitelistEffects",
                        List.of(), Config::validateEffectRule);
        LUCKY_NUGGET_BLACKLIST_EFFECTS_STRINGS = COMMON_BUILDER
                .comment("A list of effects (ID or Regex) which can never be applied by Lucky Nugget, white list will override this config.")
                .defineListAllowEmpty("LuckyNuggetBlacklistEffects",
                        List.of(
                                "minecraft:saturation"
                        ), Config::validateEffectRule);
        COMMON_BUILDER.pop();

        COMMON_BUILDER.push(BAD_APPLE);
        BAD_APPLE_RATE = COMMON_BUILDER.comment("Define the possibility of obtaining bad apple item after you ate an apple.")
                .defineInRange("BadAppleRate", 3, 0, 100);
        BAD_APPLE_RATE_WITH_EFFECT = COMMON_BUILDER.comment("Define the possibility of obtaining bad apple item after you ate an apple when you have Bad Omen effect.")
                .defineInRange("BadAppleRateWithBadOmen", 35, 0, 100);
        COMMON_BUILDER.pop();

        COMMON_BUILDER.push(DEVOUR_SWORD);
        DEVOUR_SWORD_SHOOT = COMMON_BUILDER.comment("Whether to enable the capability of shooting sword.")
                .define("ShootingSwords", true);
        DEVOUR_SWORD_ADD = COMMON_BUILDER.comment("Define the amount of damage increased by each sword.")
                .defineInRange("DamageAdd", 0.5, 0, Double.MAX_VALUE);
        DEVOUR_SWORD_SHOOT_DAMAGE = COMMON_BUILDER.comment("Define the percentage of damage inherited by flying swords from Devour Sword (Devoured sword number * damage inherit * damage add).")
                .defineInRange("DamageInherit", 0.5, 0, Double.MAX_VALUE);
        DEVOUR_SWORD_UPGRADE = COMMON_BUILDER.comment("Define the sword amount requirement for increase the shooting sword amount.")
                .defineInRange("UpgradeAmount", 9, 0, Integer.MAX_VALUE);
        DEVOUR_SWORD_MAX = COMMON_BUILDER.comment("Define the max shooting sword amount.")
                .defineInRange("MaxShootingAmount", 6, 1, Integer.MAX_VALUE);
        COMMON_BUILDER.pop();

        COMMON_BUILDER.push(DEVOUR_KNIFE);
        DEVOUR_KNIFE_ADD = COMMON_BUILDER.comment("Define the amount of damage increased by each knife.")
                .defineInRange("DamageAdd", 0.25, 0, Double.MAX_VALUE);
        COMMON_BUILDER.pop();

        COMMON_BUILDER.push(DIVINE_HALO);
        DIVINE_HALO_COOLDOWN = COMMON_BUILDER.comment("Define the recover cooldown of Divine Halo (in seconds).")
                .defineInRange("RecoverCooldown", 15, 0, Integer.MAX_VALUE);
        DIVINE_HALO_ITEM_COOLDOWN = COMMON_BUILDER.comment("Define the cooldown of Divine Halo (in seconds) when this item is trying to revive the player.")
                .defineInRange("ReviveCooldown", 300, 0, Integer.MAX_VALUE);
        DIVINE_HALO_MAX_REDUCE = COMMON_BUILDER.comment("Define the percentage of damage reduction by Divine Halo when the ability is totally recovered.")
                .defineInRange("MaxReduction", 100.0, 0, 100.0);
        DIVINE_HALO_MIN_REDUCE = COMMON_BUILDER.comment("Define the percentage of damage reduction by Divine Halo when the ability is totally consumed.")
                .defineInRange("MinReduction", 30.0, 0, 100.0);
        DIVINE_HALO_DECREASE_REDUCE = COMMON_BUILDER.comment("The ability of Divine Halo will decrease when you taken damage. Define the percentage of ability consumption.")
                .defineInRange("DecreaseReduction", 10.0, 0, 100.0);
        COMMON_BUILDER.pop();

        COMMON_BUILDER.push(DIVINE_SHARD);
        DIVINE_SHARD_CHALLENGE_1 = COMMON_BUILDER.comment("Define the number of negative effect which need to be cured at one time for purify challenge.")
                .defineInRange("EffectChallenge", 10, 1, Integer.MAX_VALUE);
        DIVINE_SHARD_CHALLENGE_2 = COMMON_BUILDER.comment("Define the hit time from Warden for ward challenge.")
                .defineInRange("WardenChallenge", 100, 1, Integer.MAX_VALUE);
        DIVINE_SHARD_CHALLENGE_3 = COMMON_BUILDER.comment("Define height requirement for sky challenge.")
                .defineInRange("SkyChallenge", 1000, -64, Integer.MAX_VALUE);
        DIVINE_SHARD_CHALLENGE_4 = COMMON_BUILDER.comment("Define the totem active time requirement for tough challenge.")
                .defineInRange("TotemChallenge", 16, 1, Integer.MAX_VALUE);
        COMMON_BUILDER.pop();

        COMMON_BUILDER.push(TEMPLATE_SHROUD);
        TEMPLATE_SHROUD_ABSORB = COMMON_BUILDER.comment("Whether to enable the capability of providing absorption hearts.")
                .define("AbsorbAbility", true);
        TEMPLATE_SHROUD_ADD = COMMON_BUILDER.comment("Define the amount of armor increased by each template.")
                .defineInRange("ArmorAdd", 1, 0, Double.MAX_VALUE);
        TEMPLATE_SHROUD_ABSORB_DURATION = COMMON_BUILDER.comment("Define the cooldown of the capability of providing absorption hearts.")
                .defineInRange("AbsorbCooldown", 15, 0, Integer.MAX_VALUE);
        COMMON_BUILDER.pop();

        COMMON_BUILDER.push(WATERING_CAN);
        WATERING_CAN_INFINITY = COMMON_BUILDER.comment("Whether to enable the infinite enchantment on watering can.")
                .define("WateringCanInfinite", true);
        COMMON_BUILDER.pop();

        COMMON_BUILDER.push(HEIRLOOM_KNIFE);
        KNIFE_MIN_ATK = COMMON_BUILDER.comment("Define the min damage provided by sword from Heirloom Knife.")
                .defineInRange("MinDamageRage", 5, 0, Double.MAX_VALUE);
        KNIFE_MAX_ATK = COMMON_BUILDER.comment("Define the max damage provided by sword from Heirloom Knife.")
                .defineInRange("MaxDamageRage", 8, 0, Double.MAX_VALUE);
        KNIFE_USE_CLOVER_BLACKLIST = COMMON_BUILDER.comment("Should Heirloom Knife use Lucky Clover blacklist configs?")
                .define("KnifeUseCloverBlacklist", true);
        KNIFE_WHITELIST_ITEM_STRINGS = COMMON_BUILDER
                .comment("A list of sword items (ID or Regex) which Heirloom Knife can only contain. Empty means no whitelist.")
                .comment("If anything in this list, it will not be limited by the blacklist from Lucky Clover.")
                .defineListAllowEmpty("HeirloomKnifeWhitelistItems",
                        List.of(), Config::validateItemRule);
        KNIFE_BLACKLIST_ITEM_STRINGS = COMMON_BUILDER
                .comment("A list of sword items (ID or Regex) which can never be obtained from Heirloom Knife.")
                .comment("This list is based on the Lucky Clover blacklist, use KnifeUseCloverBlacklist to control this.")
                .defineListAllowEmpty("HeirloomKnifeBlacklistItems",
                        List.of(
                                "smc:devour_sword"
                        ), Config::validateItemRule);
        CLEAVER_WHITELIST_ITEM_STRINGS = COMMON_BUILDER
                .comment("A list of knife items (ID or Regex) which Heirloom Cleaver can only contain. Empty means no whitelist.")
                .comment("If anything in this list, it will not be limited by the blacklist from Lucky Clover.")
                .defineListAllowEmpty("HeirloomCleaverWhitelistItems",
                        List.of(), Config::validateItemRule);
        CLEAVER_BLACKLIST_ITEM_STRINGS = COMMON_BUILDER
                .comment("A list of knife items (ID or Regex) which can never be obtained from Heirloom Cleaver.")
                .comment("This list is based on the Lucky Clover blacklist, use KnifeUseCloverBlacklist to control this.")
                .defineListAllowEmpty("HeirloomCleaverBlacklistItems",
                        List.of(

                        ), Config::validateItemRule);
        COMMON_BUILDER.pop();
        COMMON_BUILDER.push(COFFEE);
        COFFEE_COOLDOWN = COMMON_BUILDER.comment("Define the cooldown of Java Coffee (in MC tick)")
                .defineInRange("CoffeeCD", 200, 0, Integer.MAX_VALUE);
        COMMON_BUILDER.pop();

        COMMON_BUILDER.push(MCR_SWORD);
        MCR_DAMAGE_ABILITY = COMMON_BUILDER.comment("Whether to enable the all damage hit ability of MCr Sword (MCr Sword will apply all type of damage on the target).")
            .define("MCrAllDamageAbility", false);
        COMMON_BUILDER.pop();

        COMMON_BUILDER.push(SALMON_SWORD);
        SALMON_SWORD_PERCENTAGE = COMMON_BUILDER.comment("Define the remaining HP percentage that triggers the execution ability.")
            .defineInRange("SalmonSwordPercentage", 0.25, 0.0, 1.0);
        SALMON_SWORD_ABILITY = COMMON_BUILDER.comment("Whether to enable the all the execution ability of Salmon Sword.")
            .define("SalmonSwordAbility", true);
        COMMON_BUILDER.pop();

        COMMON_BUILDER.push(CALIBUR);
        CALIBUR_EFFECT = COMMON_BUILDER.comment("Define the required effect ID for pull out Calibur block.")
                .define("CaliburRequiredEffectID", "minecraft:strength", Config::validateEffectRule);
        CALIBUR_EFFECT_LEVEL = COMMON_BUILDER.comment("Define the required effect level for pull out Calibur block. 0 means I, 1 means II and so on.")
                .defineInRange("CaliburRequiredEffectLevel", 4, 0, 100);
        COMMON_BUILDER.pop();

        COMMON_BUILDER.push(EXCALIBUR);
        AURA_BASE_DAMAGE = COMMON_BUILDER.comment("Define the base damage of sword aura from Excalibur.")
                .defineInRange("AuraBaseDamage", 15, 0, Double.MAX_VALUE);
        AURA_EXTRA_DAMAGE = COMMON_BUILDER.comment("Define the extra damage of sword aura from Excalibur. This number is the percentage of damage based on the percentage of target's current health.")
                .defineInRange("AuraExtraDamage", 5, 0, 100.0);
        DIVINE_DAMAGE = COMMON_BUILDER.comment("Define the Divine Judgement enchantment provided minimum percentage of damage for sword aura (the larger value between AuraBaseDamage * DivinePercentage and AuraExtraDamage)")
                .defineInRange("DivinePercentage", 0.3, 0, Double.MAX_VALUE);
        COMMON_BUILDER.pop();

        COMMON_BUILDER.push(GIANT_JINGU_BANG);
        BANG_BASE_DAMAGE = COMMON_BUILDER.comment("Define the base damage of Giant JinGu Bang from Ruyi Jingu Bang.")
                .defineInRange("BangBaseDamage", 50, 0, Double.MAX_VALUE);
        BANG_EXTRA_DAMAGE = COMMON_BUILDER.comment("Define the extra damage of Giant JinGu Bang from Ruyi Jingu Bang. This number is the percentage of damage based on the percentage of target's current health.")
                .defineInRange("BangExtraDamage", 25, 0, 100.0);
        BANG_DOT_DAMAGE = COMMON_BUILDER.comment("Define the dot damage of Giant JinGu Bang from Ruyi Jingu Bang after landed.")
                .defineInRange("BangDotDamage", 10, 0, Double.MAX_VALUE);
        BANG_CD = COMMON_BUILDER.comment("Define the cooldown of Ruyi Jingu Bang ability (in MC tick)")
                .defineInRange("BangAbilityCD", 200, 0, Integer.MAX_VALUE);
        COMMON_BUILDER.pop();

        COMMON_BUILDER.push(RAINBOW_BOW);
        ARROW_NUMBER_RAIN = COMMON_BUILDER.comment("Define the number of falling arrows when raining.")
                .defineInRange("ArrowNumberRain", 10, 0, Integer.MAX_VALUE);
        ARROW_NUMBER_THUNDER = COMMON_BUILDER.comment("Define the number of falling arrows when thundering.")
                .defineInRange("ArrowNumberThunder", 15, 0, Integer.MAX_VALUE);
        COMMON_BUILDER.pop();
        COMMON_BUILDER.push(PERKIN_WAND);
        BULLET_DAMAGE = COMMON_BUILDER.comment("Define the base damage of perkin wand bullet.")
                .defineInRange("MagicBulletDamage", 6, 0, Double.MAX_VALUE);
        BULLET_DAMAGE_ENCHANTMENT = COMMON_BUILDER.comment("Define the extra damage of perkin wand bullet from Damage Spell.")
                .defineInRange("DamageSpellDamage", 1.2, 0, Double.MAX_VALUE);
        COMMON_BUILDER.pop();
        COMMON_BUILDER.push(MINI_BEDROCK);
        BEDROCK_RATE = COMMON_BUILDER.comment("Define the probability of popping Mini Bedrock item on bedrock explosion (probability is 1 / x)")
                .defineInRange("BedrockPopRate", 128000, 0, Integer.MAX_VALUE);
        ENABLE_BEDROCK = COMMON_BUILDER.comment("Whether to enable the Mini Bedrock ability and obtaining.")
                .define("EnableMiniBedrock", true);
        COMMON_BUILDER.pop();
        COMMON_BUILDER.push(BARRIER_PICKAXE);
        BARRIER_PICKAXE_BLOCKENTITY = COMMON_BUILDER.comment("Whether to enable the Barrier Breaker breaks block which is unbreakable and has block entity (eg. Command Block, Structure Block).")
            .define("EnableBreakOPBlocks", false);
        COMMON_BUILDER.pop();
        COMMON_BUILDER.push(VILLAGE_STRUCTURE);
        ENABLE_LATRINE = COMMON_BUILDER.comment("Whether to enable Latrine structures placing in Villages.")
                .define("EnableLatrine", true);
        ENABLE_FAULT_HOUSE = COMMON_BUILDER.comment("Whether to enable Fault House structures placing in Villages.")
                .define("EnableFaultHouse", true);
        COMMON_BUILDER.pop();
        COMMON_BUILDER.push(RED_GLASSES);
        GLASSES_REPUTATION = COMMON_BUILDER.comment("Define the villager reputation provided by Red Frame Glasses")
                .defineInRange("GlassReputation", 70, 1, Integer.MAX_VALUE);
        COMMON_BUILDER.pop();
        COMMON_BUILDER.push(GRAND_SWORD);
        GRAND_CHANGE = COMMON_BUILDER.comment("Define the chance of getting extra loots for Grand Sword.")
                .defineInRange("GrandSwordChange", 25, 0, Double.MAX_VALUE);
        COMMON_BUILDER.pop();
        COMMON_BUILDER.push(SAVAGE_SWORD);
        SAVAGE_DAMAGE = COMMON_BUILDER.comment("Define the extra damage of Savage Sword by each different trim pattern and materials.")
                .defineInRange("SavageSwordDamage", 25, 0, Double.MAX_VALUE);
        COMMON_BUILDER.pop();
        COMMON_BUILDER.push(EMPEROR_SWORD);
        EMPEROR_DAMAGE = COMMON_BUILDER.comment("Define the max extra damage of Emperor's New Sword when the visibility percent is decreasing.")
                .defineInRange("EmperorsNewSwordDamage", 150, 0, Double.MAX_VALUE);
        COMMON_BUILDER.pop();
        COMMON_BUILDER.push(TODAYS_MENU);
        TODAYS_MENU_WHITELIST_ITEMS_STRINGS = COMMON_BUILDER
                .comment("A list of foods (ID or Regex) which can only be list on Today's Menu. Empty means no whitelist.")
                .defineListAllowEmpty("TodaysMenuWhitelistFoods",
                        List.of(), Config::validateItemRule);
        TODAYS_MENU_BLACKLIST_ITEMS_STRINGS = COMMON_BUILDER
                .comment("A list of foods (ID or Regex) which can never be list on Today's Menu, white list will override this config.")
                .defineListAllowEmpty("TodaysMenuBlacklistFoods",
                        List.of(
                                "smc:icon_food",
                                "^avaritia.*",
                                "^enigmatic.*"
                        ), Config::validateItemRule);
        COMMON_BUILDER.pop();
        COMMON_BUILDER.push(WANTED_LIST);
        WANTED_LIST_WHITELIST_ENTITIES_STRINGS = COMMON_BUILDER
                .comment("A list of monsters (ID or Regex) which can only be list on Wanted List. Empty means no whitelist.")
                .defineListAllowEmpty("WantedListWhitelistMonsters",
                        List.of(), Config::validateEntityTypeRule);
        WANTED_LIST_BLACKLIST_ENTITIES_STRINGS = COMMON_BUILDER
                .comment("A list of monsters (ID or Regex) which can never be list on Wanted List, white list will override this config.")
                .defineListAllowEmpty("WantedListBlacklistMonsters",
                        List.of(
                                "minecraft:giant",
                                ".*servant.*"
                        ), Config::validateEntityTypeRule);
        COMMON_BUILDER.pop();

        COMMON_BUILDER.push(FROSTIUM_SHACKLE);
        SHACKLE_MAX_ABSORB = COMMON_BUILDER.comment("Define the max absorb amount of Frostium Shackle")
                .defineInRange("ShackleMaxAbsorb", 200, 0, Integer.MAX_VALUE);
        SHACKLE_ARMOR_ADD = COMMON_BUILDER.comment("Define the armor value provided by each absorbed Anvil")
                .defineInRange("ShackleArmorAdd", 0.2, 0, Double.MAX_VALUE);
        SHACKLE_TOUGHNESS_ADD = COMMON_BUILDER.comment("Define the armor toughness value provided by each absorbed Anvil")
                .defineInRange("ShackleArmorToughnessAdd", 0.01, 0, Double.MAX_VALUE);
        SHACKLE_SPEED_REDUCE = COMMON_BUILDER.comment("Define the percentage of speed reduction by each absorbed Anvil")
                .defineInRange("ShackleSpeedReduce", 0.005, 0, Double.MAX_VALUE);
        COMMON_BUILDER.pop();

        COMMON_CONFIG = COMMON_BUILDER.build();

        CLIENT_BUILDER.push(CLIENT_CONFIGS);
        LAVA_TRANSPARENT = CLIENT_BUILDER.comment("Should Lava render in transparent? This will affect on the render of Golden Boats.")
                .define("LavaTransparent", true);
        FLYING_SWORD_PARTICLE = CLIENT_BUILDER.comment("Should enable flying sword particle? (From Devour Sword)")
                .define("FlyingSwordParticle", true);
        SWORD_AURA_PARTICLE = CLIENT_BUILDER.comment("Should enable sword aura particle?")
                .define("SwordAuraParticle", true);
        MAGIC_BULLET_PARTICLE = CLIENT_BUILDER.comment("Should enable magic bullet particle?")
                .define("MagicBulletParticle", true);
        MAGIC_ARROW_PARTICLE = CLIENT_BUILDER.comment("Should enable magic arrow particle?")
                .define("MagicArrowParticle", true);
        FROST_ARROW_PARTICLE = CLIENT_BUILDER.comment("Should enable frost arrow particle?")
                .define("FrostArrowParticle", true);
        CLIENT_CONFIG = CLIENT_BUILDER.build();
    }

    public static List<Item> blacklistItems, whitelistItems, easterBunnyEggItems, whitelistSwordItems, whitelistKnifeItems, whitelistMenuFoodItems;
    public static List<MobEffect> nuggetWhitelistEffects;
    public static List<EntityType<?>> huntListEntities;
    public static MobEffect CaliburRequiredEffect;

    private static boolean matchesItemRule(Item item, String rule) {
        ResourceLocation id = ForgeRegistries.ITEMS.getKey(item);
        if (id == null) {
            return false;
        }
        String itemId = id.toString();
        //ID
        if (itemId.equals(rule)) {
            return true;
        }
        //Regex
        try {
            return Pattern.matches(rule, itemId);
        }
        catch (PatternSyntaxException e) {
            return false;
        }
    }

    private static boolean matchesEffectRule(MobEffect effect, String rule) {
        ResourceLocation id = ForgeRegistries.MOB_EFFECTS.getKey(effect);
        if (id == null) {
            return false;
        }
        String effectId = id.toString();
        //ID
        if (effectId.equals(rule)) {
            return true;
        }
        //Regex
        try {
            return Pattern.matches(rule, effectId);
        }
        catch (PatternSyntaxException e) {
            return false;
        }
    }

    private static boolean matchesEntityTypeRule(EntityType<?> entityType, String rule) {
        ResourceLocation id = ForgeRegistries.ENTITY_TYPES.getKey(entityType);
        if (id == null) {
            return false;
        }
        String entityTypeId = id.toString();
        //ID
        if (entityTypeId.equals(rule)) {
            return true;
        }
        //Regex
        try {
            return Pattern.matches(rule, entityTypeId);
        }
        catch (PatternSyntaxException e) {
            return false;
        }
    }

    private static boolean validateItemRule(final Object obj) {
        if (!(obj instanceof String rule)) {
            return false;
        }
        //ID
        try {
            ResourceLocation id = new ResourceLocation(rule);
            if (ForgeRegistries.ITEMS.containsKey(id)) {
                return true;
            }
        } catch (Exception ignored) {
        }
        //Regex
        try {
            Pattern.compile(rule);
            return true;
        } catch (PatternSyntaxException e) {
            return false;
        }
    }
    private static boolean validateEffectRule(final Object obj) {
        if (!(obj instanceof String rule)) {
            return false;
        }
        //ID
        try {
            ResourceLocation id = new ResourceLocation(rule);
            if (ForgeRegistries.MOB_EFFECTS.containsKey(id)) {
                return true;
            }
        } catch (Exception ignored) {
        }
        //Regex
        try {
            Pattern.compile(rule);
            return true;
        } catch (PatternSyntaxException e) {
            return false;
        }
    }

    private static boolean validateEntityTypeRule(final Object obj) {
        if (!(obj instanceof String rule)) {
            return false;
        }
        //ID
        try {
            ResourceLocation id = new ResourceLocation(rule);
            if (ForgeRegistries.ENTITY_TYPES.containsKey(id)) {
                return true;
            }
        } catch (Exception ignored) {
        }
        //Regex
        try {
            Pattern.compile(rule);
            return true;
        } catch (PatternSyntaxException e) {
            return false;
        }
    }

    private static boolean validateString(final Object obj)
    {
        return obj instanceof String;
    }

    @SubscribeEvent
    public static void onConfigLoading(final ModConfigEvent.Loading event) {
        if (event.getConfig().getType() == ModConfig.Type.COMMON) {
            reloadCommonConfig();
        }
    }

    private static void reloadCommonConfig() {
        CaliburRequiredEffect = ForgeRegistries.MOB_EFFECTS.getValue(new ResourceLocation(CALIBUR_EFFECT.get()));

        Set<Item> blacklistItemsByID = BuiltInRegistries.ITEM.stream()
                .filter(item -> LUCKY_CLOVER_BLACKLIST_ITEM_STRINGS.get().stream()
                        .anyMatch(rule -> matchesItemRule(item, rule))
                ).collect(Collectors.toSet());

        Set<Item> whitelistItemsByID = BuiltInRegistries.ITEM.stream()
                .filter(item -> LUCKY_CLOVER_WHITELIST_ITEM_STRINGS.get().stream()
                        .anyMatch(rule -> matchesItemRule(item, rule))
                ).collect(Collectors.toSet());

        Set<Item> whitelistSwordItemsByID = BuiltInRegistries.ITEM.stream()
                .filter(item -> KNIFE_WHITELIST_ITEM_STRINGS.get().stream()
                        .anyMatch(rule -> matchesItemRule(item, rule))
                ).collect(Collectors.toSet());

        Set<Item> blacklistSwordItemsByID = BuiltInRegistries.ITEM.stream()
                .filter(item -> KNIFE_BLACKLIST_ITEM_STRINGS.get().stream()
                        .anyMatch(rule -> matchesItemRule(item, rule))
                ).collect(Collectors.toSet());

        Set<Item> whitelistKnifeItemsByID = BuiltInRegistries.ITEM.stream()
                .filter(item -> CLEAVER_WHITELIST_ITEM_STRINGS.get().stream()
                        .anyMatch(rule -> matchesItemRule(item, rule))
                ).collect(Collectors.toSet());

        Set<Item> blacklistKnifeItemsByID = BuiltInRegistries.ITEM.stream()
                .filter(item -> CLEAVER_BLACKLIST_ITEM_STRINGS.get().stream()
                        .anyMatch(rule -> matchesItemRule(item, rule))
                ).collect(Collectors.toSet());

        Set<Item> whitelistFoodItemsByID = BuiltInRegistries.ITEM.stream()
                .filter(item -> TODAYS_MENU_WHITELIST_ITEMS_STRINGS.get().stream()
                        .anyMatch(rule -> matchesItemRule(item, rule))
                ).collect(Collectors.toSet());

        Set<Item> blacklistFoodItemsByID = BuiltInRegistries.ITEM.stream()
                .filter(item -> TODAYS_MENU_BLACKLIST_ITEMS_STRINGS.get().stream()
                        .anyMatch(rule -> matchesItemRule(item, rule))
                ).collect(Collectors.toSet());

        Set<EntityType<?>> whitelistEntityTypesByID = BuiltInRegistries.ENTITY_TYPE.stream()
                .filter(entity -> WANTED_LIST_WHITELIST_ENTITIES_STRINGS.get().stream()
                        .anyMatch(rule -> matchesEntityTypeRule(entity, rule))
                ).collect(Collectors.toSet());

        Set<EntityType<?>> blacklistEntityTypesByID = BuiltInRegistries.ENTITY_TYPE.stream()
                .filter(entity -> WANTED_LIST_BLACKLIST_ENTITIES_STRINGS.get().stream()
                        .anyMatch(rule -> matchesEntityTypeRule(entity, rule))
                ).collect(Collectors.toSet());

        Set<MobEffect> whitelistEffectsByID = BuiltInRegistries.MOB_EFFECT.stream()
                .filter(effect -> LUCKY_NUGGET_WHITELIST_EFFECTS_STRINGS.get().stream()
                        .anyMatch(rule -> matchesEffectRule(effect, rule))
                ).collect(Collectors.toSet());

        Set<MobEffect> blacklistEffectsByID = BuiltInRegistries.MOB_EFFECT.stream()
                .filter(effect -> LUCKY_NUGGET_BLACKLIST_EFFECTS_STRINGS.get().stream()
                        .anyMatch(rule -> matchesEffectRule(effect, rule))
                ).collect(Collectors.toSet());

        Set<Item> blacklistBlocksUnbreakable = BuiltInRegistries.ITEM.stream().filter(item -> {
            if(item instanceof BlockItem blockItem){
                Block block = blockItem.getBlock();
                return block.defaultDestroyTime() < 0;
            }
            return false;
        }).collect(Collectors.toSet());

        Set<Item> blacklist = Stream.of(blacklistItemsByID, blacklistBlocksUnbreakable)
                .flatMap(Set::stream)
                .collect(Collectors.toSet());

        Set<Item> whitelist0 = Stream.of(whitelistItemsByID)
                .flatMap(Set::stream)
                .collect(Collectors.toSet());

        Set<Item> whitelist = whitelist0.isEmpty() ? BuiltInRegistries.ITEM.stream().collect(Collectors.toSet()) : BuiltInRegistries.ITEM.stream().filter(whitelist0::contains).collect(Collectors.toSet());

        whitelistItems = whitelist.stream().filter(item -> !blacklist.contains(item)).toList();

        blacklistItems = BuiltInRegistries.ITEM.stream().filter(item -> !whitelistItems.contains(item)).toList();

        easterBunnyEggItems = BuiltInRegistries.ITEM.stream().filter(item -> item instanceof SpawnEggItem).toList();

        List<Item> baseItems = KNIFE_USE_CLOVER_BLACKLIST.get()
                ? whitelistItems
                : BuiltInRegistries.ITEM.stream().toList();

        if (whitelistSwordItemsByID.isEmpty()) {
            whitelistSwordItems = baseItems.stream()
                    .filter(item -> !blacklistSwordItemsByID.contains(item))
                    .toList();
        } else {
            whitelistSwordItems = whitelistSwordItemsByID.stream().toList();
        }

        if (whitelistKnifeItemsByID.isEmpty()) {
            whitelistKnifeItems = baseItems.stream()
                    .filter(item -> !blacklistKnifeItemsByID.contains(item))
                    .toList();
        } else {
            whitelistKnifeItems = whitelistKnifeItemsByID.stream().toList();
        }

        if(!whitelistFoodItemsByID.isEmpty()){
            whitelistMenuFoodItems = whitelistFoodItemsByID.stream().toList();
        }else{
            whitelistMenuFoodItems = BuiltInRegistries.ITEM.stream()
                    .filter(item -> item.getFoodProperties() != null && item.getFoodProperties().getNutrition() >= 4)
                    .filter(item -> !blacklistFoodItemsByID.contains(item)).toList();
        }

        if(!whitelistEffectsByID.isEmpty()){
            nuggetWhitelistEffects = whitelistEffectsByID.stream().toList();
        }else{
            nuggetWhitelistEffects = BuiltInRegistries.MOB_EFFECT.stream()
                    .filter(effect -> !effect.isInstantenous())
                    .filter(effect -> !blacklistEffectsByID.contains(effect)).toList();
        }

        if(!whitelistEntityTypesByID.isEmpty()){
            huntListEntities = whitelistEntityTypesByID.stream().toList();
        }else{
            huntListEntities = BuiltInRegistries.ENTITY_TYPE.stream()
                    .filter(type -> type.getCategory() == MobCategory.MONSTER)
                    .filter(entities -> !blacklistEntityTypesByID.contains(entities)).toList();
        }
    }
}
