package firok.tiths.common.config;

import firok.tiths.TinkersThings;
import net.minecraftforge.common.config.Config;

// 属性相关的设置
@Config(name = TinkersThings.MOD_ID + "_trait", modid = TinkersThings.MOD_ID, category = "trait")
@Config.LangKey(Configs.c + "trait")
public class TraitConfigs
{
    @Config.Comment("Respecting: minimum dot product of the wielder's look direction and the direction to the target. Strictly greater than this; range -1 to 1.")
    @Config.LangKey(Configs.pgt + "respecting_target_dot_min")
    @Config.RangeDouble(min = -1, max = 1)
    public static double respecting_target_dot_min = 0.85;
    @Config.Comment("Respecting: maximum dot product of the wielder's and target's look directions. Strictly less than this; range -1 to 1.")
    @Config.LangKey(Configs.pgt + "respecting_look_dot_max")
    @Config.RangeDouble(min = -1, max = 1)
    public static double respecting_look_dot_max = -0.9;
    @Config.Comment("Respecting: extra critical damage as a fraction of original damage. Default 0.5 = 50%.")
    @Config.LangKey(Configs.pgt + "factor_respecting_crit_bonus")
    @Config.RangeDouble(min = 0, max = 10)
    public static double factor_respecting_crit_bonus = 0.5;

    @Config.Comment("Resilient minimum durability M, shared by tools and armor. Below M, maximum durability becomes M.")
    @Config.LangKey(Configs.pgt + "min_resilient_durability")
    @Config.RangeInt(min = 1, max = Integer.MAX_VALUE)
    public static int min_resilient_durability = 50;
    @Config.Comment("Resilient bonus durability N, shared by tools and armor. At or above M, adds N maximum durability.")
    @Config.LangKey(Configs.pgt + "bonus_resilient_durability")
    @Config.RangeInt(min = 0, max = Integer.MAX_VALUE)
    public static int bonus_resilient_durability = 100;
    @Config.LangKey(Configs.pgt + "rate_birefringent_damage")
    @Config.RangeDouble(min = 0, max = 1)
    public static double rate_birefringent_damage = 0.3;
    @Config.LangKey(Configs.pgt + "rate_blowing")
    @Config.RangeDouble(min = 0, max = 1)
    public static double rate_blowing = 0.25;
    @Config.LangKey(Configs.pgt + "blacklist_blowing_entity")
    public static String[] blacklist_blowing_entity = new String[0];
    @Config.LangKey(Configs.pgt + "enable_blow_player")
    public static boolean enable_blow_player = true;
    @Config.LangKey(Configs.pgt + "rate_carbonizing_transform")
    @Config.RangeDouble(min = 0, max = 1)
    public static double rate_carbonizing_transform = 0.05;
    @Config.LangKey(Configs.pgt + "rate_chemical_instable_attack")
    @Config.RangeDouble(min = 0, max = 1)
    public static double rate_chemical_instable_attack = 0.15;
    @Config.LangKey(Configs.pgt + "rate_chemical_instable_break")
    @Config.RangeDouble(min = 0, max = 1)
    public static double rate_chemical_instable_break = 0.06;
    @Config.LangKey(Configs.pgt + "factor_chemical_instable")
    @Config.RangeDouble(min = 0.01, max = 5)
    public static double factor_chemical_instable = 1;
    /**
     * 化学不稳定爆炸是否破坏地形 (默认关闭, 避免多人服拆家)
     */
    @Config.LangKey(Configs.pgt + "enable_chemical_instable_grief")
    public static boolean enable_chemical_instable_grief = false;
    @Config.Comment("Champing M: level-2 extra critical chance (same as the previous level-1 value). Level 1 uses 70% of M. Level 3+ still uses M * L, then clamped to 1. Probability 0-1. Default 0.2.")
    @Config.LangKey(Configs.pgt + "factor_champing_crit_chance")
    @Config.RangeDouble(min = 0, max = 1)
    public static double factor_champing_crit_chance = 0.2;
    @Config.Comment("Champing N: level-2 extra critical damage bonus (same as the previous level-1 value). Level 1 uses 70% of N. Level 3+ still uses N * L. Default 0.5.")
    @Config.LangKey(Configs.pgt + "factor_champing_crit_bonus")
    @Config.RangeDouble(min = 0, max = 10)
    public static double factor_champing_crit_bonus = 0.5;
    @Config.Comment("Sharp Blade M: level-2 extra hit damage as a fraction of attack (same as the previous level-1 value). Level 1 uses 70% of M. Default 0.5.")
    @Config.LangKey(Configs.pgt + "factor_sharp_blade")
    @Config.RangeDouble(min = 0, max = 10)
    public static double factor_sharp_blade = 0.5;
    @Config.Comment("Sharp Blade N: extra attack-damage fraction used by the old formula at level 3+. Level 3+ still uses attack * (M + (L-1)*N). Default 0.25.")
    @Config.LangKey(Configs.pgt + "factor_sharp_blade_per_level")
    @Config.RangeDouble(min = 0, max = 10)
    public static double factor_sharp_blade_per_level = 0.25;
    @Config.Comment("Inductance M: level-2 thunderstorm extra damage (same as the previous level-1 value). Level 1 uses 70% of M. Default 6.")
    @Config.LangKey(Configs.pgt + "damage_inductance")
    @Config.RangeDouble(min = 0, max = 100)
    public static double damage_inductance = 6;
    @Config.Comment("Inductance N: extra thunderstorm damage used by the old formula at level 3+. Level 3+ still uses M + (L-1)*N. Default 3.")
    @Config.LangKey(Configs.pgt + "damage_inductance_per_level")
    @Config.RangeDouble(min = 0, max = 100)
    public static double damage_inductance_per_level = 3;
    @Config.Comment("Creaky: level-2 spawn chance (same as the previous level-1 value). Level 1 uses 70% of this. Level 3 still uses this + 0.06.")
    @Config.LangKey(Configs.pgt + "rate_creaky_use")
    @Config.RangeDouble(min = 0, max = 1)
    public static double rate_creaky_use = 0.05;

//		@LangKey(pgp+"factor_clustering_durability")
//		@RangeInt(min=2,max=10000)
//		public static int factor_clustering_durability = 550;
//
//		@LangKey(pgp+"factor_clustering_atk")
//		@RangeDouble(min=0,max=4)
//		public static double factor_clustering_atk = 2;
//
//		@LangKey(pgp+"factor_clustering_speed")
//		@RangeDouble(min=0,max=4)
//		public static double factor_clustering_speed = 1;
//
//		@LangKey(pgp+"factor_clustering_speed_mining")
//		@RangeDouble(min=0,max=4)
//		public static double factor_clustering_speed_mining = 1;
//
//		@LangKey(pgp+"factor_clustering_speed_draw")
//		@RangeDouble(min=1,max=4)
//		public static double factor_clustering_speed_draw = 0.08;
    @Config.Comment("Decoying: level-2 spawn chance (same as the previous level-1 value). Level 1 uses 70% of this. Level 3 still uses this + 0.06.")
    @Config.LangKey(Configs.pgt + "rate_decoying_use")
    @Config.RangeDouble(min = 0, max = 1)
    public static double rate_decoying_use = 0.08;
    @Config.LangKey(Configs.pgt + "factor_dragon_killer_damage_base")
    @Config.RangeDouble(min = 0, max = 100)
    public static double factor_dragon_killer_damage_base = 4;

//		public static double factor_dichroic_light_mid = 7;
//
//		public static double factor_dichroic_light = 35;
    @Config.LangKey(Configs.pgt + "factor_dragon_killer_damage_percent")
    @Config.RangeDouble(min = 0, max = 5)
    public static double factor_dragon_killer_damage_percent = 1.25;
    @Config.Comment("Frost Jack: spherical radius in blocks for extinguishing fire and freezing water/lava on projectile impact.")
    @Config.LangKey(Configs.pgt + "range_frost_jack")
    @Config.RangeInt(min = 1, max = 16)
    public static int range_frost_jack = 4;
    @Config.LangKey(Configs.pgt + "range_extreme_freezing")
    @Config.RangeDouble(min = 1, max = 10)
    public static double range_extreme_freezing = 5;
    @Config.LangKey(Configs.pgt + "enable_gluttonic_clear")
    public static boolean enable_gluttonic_clear = true;
    @Config.LangKey(Configs.pgt + "factor_gluttonic_food")
    @Config.RangeInt(min = 0, max = 100)
    public static int factor_gluttonic_food = 4;
    @Config.LangKey(Configs.pgt + "factor_gorgeous_min")
    @Config.RangeDouble(min = 1, max = 10)
    public static double factor_gorgeous_min = 1.1;
    @Config.LangKey(Configs.pgt + "factor_gorgeous_max")
    @Config.RangeDouble(min = 1, max = 10)
    public static double factor_gorgeous_max = 1.2;
    @Config.LangKey(Configs.pgt + "max_level_gravitomagnetism")
    @Config.RangeInt(min = 1, max = 20)
    public static int max_level_gravitomagnetism = 3;
    @Config.LangKey(Configs.pgt + "duration_gravitomagnetism")
    @Config.RangeInt(min = 1, max = 600)
    public static int duration_gravitomagnetism = 60;
    @Config.LangKey(Configs.pgt + "duration_hot_melt_material")
    @Config.RangeInt(min = 1, max = 600)
    public static int duration_hot_melt_material = 3;
    @Config.LangKey(Configs.pgt + "factor_hemolytic_damage")
    @Config.RangeDouble(min = 1, max = 10)
    public static double factor_hemolytic_damage = 1.15;
    @Config.LangKey(Configs.pgt + "factor_hemolytic_limit")
    @Config.RangeDouble(min = 0, max = 100)
    public static double factor_hemolytic_limit = 5;
    @Config.LangKey(Configs.pgt + "rate_hemolytic")
    @Config.RangeDouble(min = 0, max = 1)
    public static double rate_hemolytic = 0.5;
    @Config.LangKey(Configs.pgt + "factor_hemolytic_repair")
    @Config.RangeDouble(min = 1, max = 10)
    public static double factor_hemolytic_repair = 5;
    @Config.LangKey(Configs.pgt + "factor_inky")
    @Config.RangeInt(min = 1, max = 6000)
    public static int factor_inky = 100;
    @Config.LangKey(Configs.pgt + "factor_life_inspiring_low")
    @Config.RangeDouble(min = 0.01, max = 1)
    public static double factor_life_inspiring_low = 0.35;
    @Config.LangKey(Configs.pgt + "factor_life_inspiring_danger")
    @Config.RangeDouble(min = 0.01, max = 1)
    public static double factor_life_inspiring_danger = 0.15;
    @Config.LangKey(Configs.pgt + "factor_luxurious_durability")
    @Config.RangeDouble(min = 0, max = 1)
    public static double factor_luxurious_durability = 0.2;
    @Config.Comment("Moon Power: level-2 repair amount (same as the previous level-1 value). Level 1 rounds 70% of this, at least 1 if this is positive. Level 3 still uses this * 3.")
    @Config.LangKey(Configs.pgt + "factor_moon_power")
    @Config.RangeInt(min = 0, max = 10)
    public static int factor_moon_power = 1;
    @Config.LangKey(Configs.pgt + "range_nature_blessing_xz")
    @Config.RangeInt(min = 1, max = 6)
    public static int range_nature_blessing_xz = 4;
    @Config.LangKey(Configs.pgt + "range_nature_blessing_y")
    @Config.RangeInt(min = 1, max = 4)
    public static int range_nature_blessing_y = 2;
    @Config.LangKey(Configs.pgt + "count_nature_blessing")
    @Config.RangeInt(min = 1, max = 20)
    public static int count_nature_blessing = 8;
    @Config.LangKey(Configs.pgt + "factor_nature_blessing_repair")
    @Config.RangeInt(min = 1, max = 40)
    public static int factor_nature_blessing_repair = 12;
    @Config.Comment("Nice Treat additional animal classes (fully qualified names, including subclasses). Invalid names do not match.")
    @Config.LangKey(Configs.pgt + "whitelist_nice_treat_entity")
    public static String[] whitelist_nice_treat_entity = new String[0];
    @Config.Comment("Nice Treat excluded animal classes (fully qualified names, including subclasses). Takes priority over EntityAnimal and the whitelist.")
    @Config.LangKey(Configs.pgt + "blacklist_nice_treat_entity")
    public static String[] blacklist_nice_treat_entity = new String[0];
    @Config.LangKey(Configs.pgt + "enable_oracular_remove_target")
    public static boolean enable_oracular_remove_target = true;
    @Config.LangKey(Configs.pgt + "enable_oracular_remove_player")
    public static boolean enable_oracular_remove_player = true;
    @Config.LangKey(Configs.pgt + "rate_oracular_heal")
    @Config.RangeDouble(min = 0, max = 1)
    public static double rate_oracular_heal = 0.4;
    @Config.LangKey(Configs.pgt + "factor_oracular_heal")
    @Config.RangeDouble(min = 0, max = 1)
    public static double factor_oracular_heal = 2;
    @Config.Comment("Peace Energetic: level-2 heal amount (same as the previous level-1 value). Level 1 rounds 70% of this, at least 1 if this is positive. Level 3 still uses this * 3.")
    @Config.RangeInt(min = 1, max = 50)
    @Config.LangKey(Configs.pgt + "factor_peace_energetic_heal")
    public static int factor_peace_energetic_heal = 1;
    @Config.LangKey(Configs.pgt + "factor_pyroelectric_damage")
    @Config.RangeDouble(min = 0.1, max = 5)
    public static double factor_pyroelectric_damage = 1.8;
    @Config.LangKey(Configs.pgt + "range_radiant")
    @Config.RangeDouble(min = 2, max = 10)
    public static double range_radiant = 5;
    @Config.LangKey(Configs.pgt + "factor_soluble")
    @Config.RangeInt(min = 1, max = 100)
    public static int factor_soluble = 20;
    @Config.LangKey(Configs.pgt + "factor_star_dashing_damage")
    @Config.RangeDouble(min = 0.5, max = 10)
    public static double factor_star_dashing_damage = 3;
    @Config.LangKey(Configs.pgt + "factor_star_dashing_speed")
    @Config.RangeDouble(min = 0.01, max = 0.5)
    public static double factor_star_dashing_speed = 0.2f;
    @Config.LangKey(Configs.pgt + "factor_star_dashing_amount")
    @Config.RangeInt(min = 1, max = 8)
    public static int factor_star_dashing_amount = 6;
    @Config.Comment("Sun Power: level-2 repair amount (same as the previous level-1 value). Level 1 rounds 70% of this, at least 1 if this is positive. Level 3 still uses this * 3.")
    @Config.LangKey(Configs.pgt + "factor_sun_power")
    @Config.RangeInt(min = 0, max = 10)
    public static int factor_sun_power = 1;
    @Config.LangKey(Configs.pgt + "rate_thunder_waving")
    @Config.RangeDouble(min = 0, max = 1)
    public static double rate_thunder_waving = 0.2;
    @Config.Comment("Thunder Waving: level-2 splash damage (same as the previous level-1 value). Level 1 uses 70% of this. Level 3 still uses this * 3. Trigger chance is unchanged.")
    @Config.LangKey(Configs.pgt + "factor_thunder_waving_damage")
    @Config.RangeDouble(min = 0.5, max = 10)
    public static double factor_thunder_waving_damage = 3;
    @Config.Comment("Undead Calling: level-2 break chance (same as the previous level-1 value). Level 1 uses 70% of this. Level 3 still uses this + 0.06.")
    @Config.LangKey(Configs.pgt + "rate_undead_calling_break")
    @Config.RangeDouble(min = 0, max = 1)
    public static double rate_undead_calling_break = 0.08;
    @Config.Comment("Undead Calling: level-2 hit chance (same as the previous level-1 value). Level 1 uses 70% of this. Level 3 still uses this + 0.06.")
    @Config.LangKey(Configs.pgt + "rate_undead_calling_hit")
    @Config.RangeDouble(min = 0, max = 1)
    public static double rate_undead_calling_hit = 0.08;
    @Config.LangKey(Configs.pgt + "factor_watery_in")
    @Config.RangeDouble(min = 1, max = 2)
    public static double factor_watery_in = 1.4;
    @Config.LangKey(Configs.pgt + "factor_watery_out")
    @Config.RangeDouble(min = 0.5, max = 1)
    public static double factor_watery_out = 0.6;
    @Config.LangKey(Configs.pgt + "delay_parasitic_seed")
    @Config.RangeInt(min = 1, max = 6000)
    public static int delay_parasitic_seed = 20;
    @Config.LangKey(Configs.pgt + "amount_parasitic_seed")
    @Config.RangeDouble(min = 0, max = 100)
    public static double amount_parasitic_seed = 2;
    @Config.LangKey(Configs.pgt + "max_stack_parasitic_seed")
    @Config.RangeInt(min = 1, max = 20)
    public static int max_stack_parasitic_seed = 2;

    @Config.Comment("Pneumatic Propulsion: velocity added in the projectile's current direction every tick.")
    @Config.LangKey(Configs.pgt + "factor_pneumatic_propulsion_velocity")
    @Config.RangeDouble(min = 0, max = 0.1)
    public static double factor_pneumatic_propulsion_velocity = 0.005;

    @Config.Comment("Gush entity push radius in blocks.")
    @Config.LangKey(Configs.pgt + "radius_gush")
    @Config.RangeInt(min = 1, max = 6)
    public static int radius_gush = 3;
    @Config.Comment("Gush radial velocity added to nearby entities each tick while swinging.")
    @Config.LangKey(Configs.pgt + "factor_gush_velocity")
    @Config.RangeDouble(min = 0.005, max = 0.1)
    public static double factor_gush_velocity = 0.03;

    @Config.Comment("Tidebringer full sector angle in degrees.")
    @Config.LangKey(Configs.pgt + "angle_tidebringer")
    @Config.RangeDouble(min = 0, max = 360)
    public static double angle_tidebringer = 120;
    @Config.Comment("Tidebringer sector radius in blocks, measured from the attacker.")
    @Config.LangKey(Configs.pgt + "radius_tidebringer")
    @Config.RangeDouble(min = 0, max = 64)
    public static double radius_tidebringer = 6;
    @Config.Comment("Tidebringer splash damage as a fraction of tool attack damage: 1.4 = 140%.")
    @Config.LangKey(Configs.pgt + "factor_tidebringer_damage")
    @Config.RangeDouble(min = 0, max = 100)
    public static double factor_tidebringer_damage = 1.4;
    @Config.Comment("Tidebringer recharge time in ticks; checked every 5 ticks.")
    @Config.LangKey(Configs.pgt + "duration_tidebringer_cooldown")
    @Config.RangeInt(min = 0, max = 72000)
    public static int duration_tidebringer_cooldown = 80;

    private TraitConfigs() {}
}
