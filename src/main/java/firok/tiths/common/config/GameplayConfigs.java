package firok.tiths.common.config;

import firok.tiths.TinkersThings;
import net.minecraftforge.common.config.Config;

@Config(name = TinkersThings.MOD_ID + "_gameplay", modid = TinkersThings.MOD_ID, category = "gameplay")
@Config.LangKey(Configs.c + "gameplay")
public class GameplayConfigs
{
    /**
     * 启用奢华合金简易合成
     */
    @Config.LangKey(Configs.pgg + "enable_royal")
    @Config.RequiresMcRestart
    public static boolean enable_royal_alloy_easy_crafting = false;
    /**
     * 启用末影人的生物冶炼配方
     */
    @Config.LangKey(Configs.pgg + "enable_enterman_melting_recipe")
    @Config.RequiresMcRestart
    public static boolean enable_enterman_melting_recipe = true;
    /**
     * 末影人单次冶炼产出量
     * */
    @Config.LangKey(Configs.pgg + "amount_enterman_melting_output")
    @Config.RequiresMcRestart
    public static int amount_enterman_melting_output = 200;
    /**
     * 启用闪电熔岩生成
     */
    @Config.LangKey(Configs.pgg + "enable_fulgurite_generation")
    public static boolean enable_fulgurite_generation = true;
    @Config.LangKey(Configs.pgg + "toughvine_max_height")
    @Config.RangeInt(min = 1, max = 64)
    public static int toughvine_max_height = 5;
    @Config.LangKey(Configs.pgg + "hanging_toughvine_max_length")
    @Config.RangeInt(min = 1, max = 64)
    public static int hanging_toughvine_max_length = 10;
    /**
     * 结晶器单种流体存储上限 (mB), 默认 8 块熔融量
     */
    @Config.LangKey(Configs.pgg + "crystallizer_fluid_capacity")
    @Config.RangeInt(min = 1)
    public static int crystallizer_fluid_capacity = slimeknights.tconstruct.library.materials.Material.VALUE_Block * 8;
    /**
     * 结晶器破坏时, 每锭剩余流体掉落对应碎片的概率
     */
    @Config.LangKey(Configs.pgg + "crystallizer_shard_drop_chance")
    @Config.RangeDouble(min = 0, max = 1)
    public static double crystallizer_shard_drop_chance = 0.3D;
    /**
     * 霍斯块冻结周围水的半径 (格)
     */
    @Config.LangKey(Configs.pgg + "hothium_freeze_radius")
    @Config.RangeInt(min = 0, max = 16)
    public static int hothium_freeze_radius = 3;
    /**
     * 霍斯块收到随机刻后冻结周围水的概率
     */
    @Config.LangKey(Configs.pgg + "hothium_freeze_chance")
    @Config.RangeDouble(min = 0, max = 1)
    public static double hothium_freeze_chance = 0.1D;
    /**
     * 恒星金属块点燃周围方块表面的半径 (格)
     */
    @Config.LangKey(Configs.pgg + "stellarium_ignite_radius")
    @Config.RangeInt(min = 0, max = 16)
    public static int stellarium_ignite_radius = 3;
    /**
     * 恒星金属块收到随机刻后点燃周围方块表面的概率
     */
    @Config.LangKey(Configs.pgg + "stellarium_ignite_chance")
    @Config.RangeDouble(min = 0, max = 1)
    public static double stellarium_ignite_chance = 0.1D;
    /**
     * 真知晶球观测横向半径 (以标记坐标为中心, 格)
     */
    @Config.LangKey(Configs.pgg + "palantir_range_horizontal")
    @Config.RangeInt(min = 0, max = 16)
    public static int palantir_range_horizontal = 4;
    /**
     * 真知晶球观测纵向半径 (以标记坐标为中心, 格)
     */
    @Config.LangKey(Configs.pgg + "palantir_range_vertical")
    @Config.RangeInt(min = 0, max = 16)
    public static int palantir_range_vertical = 3;
    /**
     * 真知晶球每次触摸后持续显示的时间 (tick)
     */
    @Config.LangKey(Configs.pgg + "palantir_display_duration")
    @Config.RangeInt(min = 1, max = 1200)
    public static int palantir_display_duration = 120;
    @Config.LangKey(Configs.pgg + "enable_tool_tinker_villager")
    @Config.RequiresMcRestart
    public static boolean enable_tool_tinker_villager = true;

    /* ---- 随机生成器 / 袋子 / 村民 / 宝箱 ---- */
    /**
     * 启用盔甲匠人村民 (仍需已加载 ConArm 且启用护甲联动)
     */
    @Config.LangKey(Configs.pgg + "enable_armor_tinker_villager")
    @Config.RequiresMcRestart
    public static boolean enable_armor_tinker_villager = true;
    @Config.LangKey(Configs.pgg + "enable_chest_random_loot")
    public static boolean enable_chest_random_loot = true;
    @Config.LangKey(Configs.pgg + "enable_tier_low")
    public static boolean enable_tier_low = true;
    @Config.LangKey(Configs.pgg + "enable_tier_mid")
    public static boolean enable_tier_mid = true;
    @Config.LangKey(Configs.pgg + "enable_tier_high")
    public static boolean enable_tier_high = true;
    @Config.LangKey(Configs.pgg + "enable_tier_top")
    public static boolean enable_tier_top = true;
    /**
     * 品级生成模式: default | custom
     */
    @Config.LangKey(Configs.pgg + "gen_mode_low")
    public static String gen_mode_low = "default";
    @Config.LangKey(Configs.pgg + "gen_mode_mid")
    public static String gen_mode_mid = "default";
    @Config.LangKey(Configs.pgg + "gen_mode_high")
    public static String gen_mode_high = "default";
    @Config.LangKey(Configs.pgg + "gen_mode_top")
    public static String gen_mode_top = "default";
    @Config.LangKey(Configs.pgg + "custom_materials_low")
    public static String[] custom_materials_low = {};
    @Config.LangKey(Configs.pgg + "custom_materials_mid")
    public static String[] custom_materials_mid = {};
    @Config.LangKey(Configs.pgg + "custom_materials_high")
    public static String[] custom_materials_high = {};
    @Config.LangKey(Configs.pgg + "custom_materials_top")
    public static String[] custom_materials_top = {};
    /**
     * 村民交易中本模组隐藏材料进入候选池的概率 (默认极低)
     */
    @Config.LangKey(Configs.pgg + "hidden_material_chance_villager")
    @Config.RangeDouble(min = 0, max = 1)
    public static double hidden_material_chance_villager = 0.02D;
    /**
     * 宝箱/袋子等掉落中本模组隐藏材料进入候选池的概率
     */
    @Config.LangKey(Configs.pgg + "hidden_material_chance_loot")
    @Config.RangeDouble(min = 0, max = 1)
    public static double hidden_material_chance_loot = 0.08D;
    /**
     * 允许外来模组 isHidden 材料进入生成池 (不建议启用)
     */
    @Config.LangKey(Configs.pgg + "allow_foreign_hidden_materials")
    public static boolean allow_foreign_hidden_materials = false;
    @Config.LangKey(Configs.pgg + "bonus_modifier_chance")
    @Config.RangeDouble(min = 0, max = 1)
    public static double bonus_modifier_chance = 0.12D;
    @Config.LangKey(Configs.pgg + "bonus_modifier_ids_tool")
    public static String[] bonus_modifier_ids_tool = {};
    @Config.LangKey(Configs.pgg + "bonus_modifier_ids_weapon")
    public static String[] bonus_modifier_ids_weapon = {};
    @Config.LangKey(Configs.pgg + "bonus_modifier_ids_armor")
    public static String[] bonus_modifier_ids_armor = {};
    @Config.LangKey(Configs.pgg + "tier_hl_low_max")
    @Config.RangeInt(min = 0, max = 16)
    public static int tier_hl_low_max = 1;
    @Config.LangKey(Configs.pgg + "tier_hl_mid_max")
    @Config.RangeInt(min = 0, max = 16)
    public static int tier_hl_mid_max = 2;
    @Config.LangKey(Configs.pgg + "tier_hl_high_max")
    @Config.RangeInt(min = 0, max = 16)
    public static int tier_hl_high_max = 3;
    @Config.LangKey(Configs.pgg + "tier_hl_top_min")
    @Config.RangeInt(min = 0, max = 16)
    public static int tier_hl_top_min = 4;
    /**
     * 需要尝试填充随机匠魂装备的生物 registry id 列表.
     * 仅处理 EntityLiving, 且只填充当时仍为空的主手 / 护甲槽.
     */
    @Config.LangKey(Configs.pgg + "mob_random_equip_entities")
    public static String[] mob_random_equip_entities = {
            "minecraft:zombie",
            "minecraft:skeleton",
            "minecraft:zombie_pigman",
            "minecraft:husk",
            "minecraft:stray",
            "minecraft:wither_skeleton",
            "minecraft:zombie_villager",
    };

    /* ---- 怪物随机匠魂装备 ---- */
    /**
     * 怪物装备品级概率: 从顶级依次尝试, 未命中或生成失败再试下一级.
     */
    @Config.LangKey(Configs.pgg + "mob_random_equip_tier_chance_low")
    @Config.RangeDouble(min = 0, max = 1)
    public static double mob_random_equip_tier_chance_low = 0.04D;
    @Config.LangKey(Configs.pgg + "mob_random_equip_tier_chance_mid")
    @Config.RangeDouble(min = 0, max = 1)
    public static double mob_random_equip_tier_chance_mid = 0.005D;
    @Config.LangKey(Configs.pgg + "mob_random_equip_tier_chance_high")
    @Config.RangeDouble(min = 0, max = 1)
    public static double mob_random_equip_tier_chance_high = 0.001D;
    @Config.LangKey(Configs.pgg + "mob_random_equip_tier_chance_top")
    @Config.RangeDouble(min = 0, max = 1)
    public static double mob_random_equip_tier_chance_top = 0.0001D;
    /**
     * 四个护甲槽各自独立的生成概率 (先掷槽位, 再掷品级).
     */
    @Config.LangKey(Configs.pgg + "mob_random_equip_armor_chance_helmet")
    @Config.RangeDouble(min = 0, max = 1)
    public static double mob_random_equip_armor_chance_helmet = 0.8D;
    @Config.LangKey(Configs.pgg + "mob_random_equip_armor_chance_chest")
    @Config.RangeDouble(min = 0, max = 1)
    public static double mob_random_equip_armor_chance_chest = 0.6D;
    @Config.LangKey(Configs.pgg + "mob_random_equip_armor_chance_legs")
    @Config.RangeDouble(min = 0, max = 1)
    public static double mob_random_equip_armor_chance_legs = 0.6D;
    @Config.LangKey(Configs.pgg + "mob_random_equip_armor_chance_boots")
    @Config.RangeDouble(min = 0, max = 1)
    public static double mob_random_equip_armor_chance_boots = 0.9D;
    /**
     * 为本模组填入的主手匠魂工具/武器设置的掉落概率 (覆盖该槽原版掉落率).
     */
    @Config.LangKey(Configs.pgg + "mob_random_equip_drop_chance_hand")
    @Config.RangeDouble(min = 0, max = 1)
    public static double mob_random_equip_drop_chance_hand = 0.25D;
    /**
     * 为本模组填入的护甲设置的掉落概率 (覆盖该槽原版掉落率).
     */
    @Config.LangKey(Configs.pgg + "mob_random_equip_drop_chance_armor")
    @Config.RangeDouble(min = 0, max = 1)
    public static double mob_random_equip_drop_chance_armor = 0.15D;
    /* ---- 友好史莱姆 ---- */
    /**
     * 友好史莱姆从小号长到中号所需 tick 数
     */
    @Config.LangKey(Configs.pgg + "friendly_slime_grow_small_to_medium_ticks")
    @Config.RangeInt(min = 1)
    public static int friendly_slime_grow_small_to_medium_ticks = 24000;
    /**
     * 友好史莱姆从中号长到大号所需 tick 数
     */
    @Config.LangKey(Configs.pgg + "friendly_slime_grow_medium_to_large_ticks")
    @Config.RangeInt(min = 1)
    public static int friendly_slime_grow_medium_to_large_ticks = 48000;
    /**
     * 用液体收集器从中号友好史莱姆收集后, 体型下降一级的概率
     */
    @Config.LangKey(Configs.pgg + "friendly_slime_collect_shrink_chance_medium")
    @Config.RangeDouble(min = 0, max = 1)
    public static double friendly_slime_collect_shrink_chance_medium = 0.6D;
    /**
     * 用液体收集器从大号友好史莱姆收集后, 体型下降一级的概率
     */
    @Config.LangKey(Configs.pgg + "friendly_slime_collect_shrink_chance_large")
    @Config.RangeDouble(min = 0, max = 1)
    public static double friendly_slime_collect_shrink_chance_large = 0.4D;

    private GameplayConfigs() {}
}
