package firok.tiths.common.config;

import firok.tiths.TinkersThings;
import net.minecraftforge.common.config.Config;

// 匠魂护甲相关特性
@Config(name = TinkersThings.MOD_ID + "_trait_armor", modid = TinkersThings.MOD_ID, category = "trait_armor")
@Config.LangKey(Configs.c + "trait_armor")
public class ArmorTraitConfigs
{
    @Config.RangeInt(min = 1, max = 20)
    @Config.LangKey(Configs.pga + "factor_aquatic_heal")
    public static int factor_aquatic_heal = 1;
    @Config.RangeInt(min = 1, max = 20)
    @Config.LangKey(Configs.pga + "factor_aquatic_damage")
    public static int factor_aquatic_damage = 1;
    @Config.RangeInt(min = 1, max = 1200)
    @Config.LangKey(Configs.pga + "arsenic_poisonous_duration")
    public static int arsenic_poisonous_duration = 120;
    @Config.RangeInt(min = 1, max = 1200)
    @Config.LangKey(Configs.pga + "capacitor_duration")
    public static int capacitor_duration = 100;
    @Config.RangeInt(min = 1, max = 1200)
    @Config.LangKey(Configs.pga + "cavious_weakness_duration")
    public static int cavious_weakness_duration = 200;
    @Config.RangeDouble(min = 0, max = 1)
    @Config.LangKey(Configs.pga + "rate_chemical_instable_hit")
    public static double rate_chemical_instable_hit = 0.12;
    @Config.LangKey(Configs.pga + "rate_carbonizing_drop")
    @Config.RangeDouble(min = 0, max = 1)
    public static double rate_carbonizing_drop = 0.08;

//		@RangeDouble(min=0,max=1)
//		@LangKey(pga+"rate_creaky_hit")
//		public static double rate_creaky_hit = 0.1;
//
//		@RangeDouble(min=0,max=1)
//		@LangKey(pga+"rate_decoying_hit")
//		public static double rate_decoying_hit = 0.08;
    @Config.LangKey(Configs.pga + "rate_devouring")
    @Config.RangeDouble(min = 0, max = 1)
    public static double rate_devouring = 0.2;
    @Config.LangKey(Configs.pga + "factor_devouring")
    @Config.RangeDouble(min = 0, max = 2)
    public static double factor_devouring = 0.5;
    @Config.LangKey(Configs.pga + "rate_hiding_hit")
    @Config.RangeDouble(min = 0, max = 1)
    public static double rate_hiding_hit = 0.2f;
    @Config.LangKey(Configs.pga + "factor_hiding_hit")
    @Config.RangeInt(min = 1, max = 1200)
    public static int factor_hiding_hit = 120;
    @Config.LangKey(Configs.pga + "factor_hydrating_water")
    @Config.RangeInt(min = 0, max = 50)
    public static int factor_hydrating_water = 10;
    @Config.LangKey(Configs.pga + "factor_hydrating_rain")
    @Config.RangeInt(min = 0, max = 50)
    public static int factor_hydrating_rain = 7;
    @Config.LangKey(Configs.pga + "range_hyper")
    @Config.RangeDouble(min = 5, max = 10)
    public static double range_hyper = 5;
    @Config.LangKey(Configs.pga + "rate_meshing")
    @Config.RangeDouble(min = 0, max = 1)
    public static double rate_meshing = 0.15;
    @Config.LangKey(Configs.pga + "factor_meshing")
    @Config.RangeInt(min = 1, max = 20)
    public static int factor_meshing = 6;
    @Config.LangKey(Configs.pga + "rate_quick_freezing")
    @Config.RangeDouble(min = 0, max = 1)
    public static double rate_quick_freezing = 0.4;
    @Config.LangKey(Configs.pga + "rate_sliding")
    @Config.RangeDouble(min = 0, max = 1)
    public static double rate_sliding = 0.15;
    @Config.LangKey(Configs.pga + "factor_sliding")
    @Config.RangeDouble(min = 0.01, max = 10)
    public static double factor_sliding = 5;
    @Config.LangKey(Configs.pga + "rate_smooth_moving")
    @Config.RangeDouble(min = 0, max = 1)
    public static double rate_smooth_moving = 0.5;
    @Config.LangKey(Configs.pga + "rate_smooth_moving")
    @Config.RangeDouble(min = 0, max = 1)
    public static double rate_smooth_standing = 0.2;
    @Config.LangKey(Configs.pga + "range_surging")
    @Config.RangeDouble(min = 5, max = 10)
    public static double range_surging = 5;
    @Config.LangKey(Configs.pga + "range_widening")
    @Config.RangeDouble(min = 5, max = 16)
    public static double range_widening = 8;
    @Config.LangKey(Configs.pga + "factor_wither_flowing")
    @Config.RangeInt(min = 1, max = 1200)
    public static int factor_wither_flowing = 160;
    @Config.LangKey(Configs.pga + "interval_blight_aura")
    @Config.RangeInt(min = 1, max = 1200)
    public static int interval_blight_aura = 80;
    @Config.LangKey(Configs.pga + "count_blight_aura")
    @Config.RangeInt(min = 1, max = 64)
    public static int count_blight_aura = 4;
    @Config.LangKey(Configs.pga + "range_blight_aura_x")
    @Config.RangeInt(min = 0, max = 32)
    public static int range_blight_aura_x = 8;
    @Config.LangKey(Configs.pga + "range_blight_aura_y")
    @Config.RangeInt(min = 0, max = 32)
    public static int range_blight_aura_y = 3;
    @Config.LangKey(Configs.pga + "range_blight_aura_z")
    @Config.RangeInt(min = 0, max = 32)
    public static int range_blight_aura_z = 8;
    @Config.Comment("Warm Soft M: duration of wake-up potion effects, in ticks. Default 12000 = 10 minutes.")
    @Config.LangKey(Configs.pga + "duration_warm_soft")
    @Config.RangeInt(min = 1, max = 72000)
    public static int duration_warm_soft = 12000;

    private ArmorTraitConfigs() {}
}
