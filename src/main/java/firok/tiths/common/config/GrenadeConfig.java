package firok.tiths.common.config;

import firok.tiths.TinkersThings;
import net.minecraftforge.common.config.Config;

@Config(modid = TinkersThings.MOD_ID, name = "tiths_grenade")
@Config.LangKey(Configs.c + "grenade")
public final class GrenadeConfig
{
    @Config.LangKey(Configs.pgr + "shard_weight")
    @Config.Comment("Weight per point of shard durability. Higher makes durable shards heavier and slower to throw.")
    public static double shardWeight = 0.1165;
    @Config.LangKey(Configs.pgr + "shell_weight")
    @Config.Comment("Weight per point of shell durability. Higher makes durable shells heavier and slower to throw.")
    public static double shellWeight = 0.4665;
    @Config.LangKey(Configs.pgr + "powder_weight")
    @Config.Comment("Weight per gunpowder. Higher makes high-powder grenades heavier and slower to throw.")
    public static double powderWeight = 30;
    @Config.LangKey(Configs.pgr + "string_weight")
    @Config.Comment("Weight per string. Higher makes longer-fuse grenades heavier and slower to throw.")
    public static double stringWeight = 1;
    @Config.LangKey(Configs.pgr + "reference_weight")
    @Config.Comment("Reference weight for the speed curve. Higher shifts the curve toward heavier grenades.")
    @Config.RangeDouble(min = 1, max = 1000000)
    public static double referenceWeight = 450;
    @Config.LangKey(Configs.pgr + "reference_speed")
    @Config.Comment("Throw speed (blocks/second) at the reference weight before the fletching multiplier. Higher increases throw speed.")
    @Config.RangeDouble(min = 1, max = 64)
    public static double referenceSpeed = 20;
    @Config.LangKey(Configs.pgr + "speed_curve_width")
    @Config.Comment("Speed curve width in weight units. Higher makes speed less sensitive to weight.")
    @Config.RangeDouble(min = 1, max = 1000000)
    public static double speedCurveWidth = 450;
    @Config.LangKey(Configs.pgr + "speed_curve_amplitude")
    @Config.Comment("Maximum speed offset (blocks/second) from the reference speed. Higher increases the difference between light and heavy grenades.")
    @Config.RangeDouble(min = 0, max = 64)
    public static double speedCurveAmplitude = 20;
    @Config.LangKey(Configs.pgr + "fallback_accuracy")
    @Config.Comment("Default accuracy without shell fletching. Higher reduces launch spread.")
    @Config.RangeDouble(min = 0, max = 1)
    public static double fallbackAccuracy = 0.8;
    @Config.LangKey(Configs.pgr + "fallback_range")
    @Config.Comment("Default flight range multiplier without shell fletching. Higher increases launch speed.")
    @Config.RangeDouble(min = 0.05, max = 8)
    public static double fallbackRange = 0.8;
    @Config.LangKey(Configs.pgr + "fuse_ticks_per_string")
    @Config.Comment("Fuse ticks per string. Higher delays detonation and gives the projectile more travel time.")
    @Config.RangeInt(min = 1, max = 1200)
    public static int fuseTicksPerString = 20;
    @Config.LangKey(Configs.pgr + "powder_damage")
    @Config.Comment("Base damage (health points) per gunpowder. Higher increases blast damage and strength.")
    @Config.RangeDouble(min = 0, max = 1000)
    public static double powderDamage = 2;
    @Config.LangKey(Configs.pgr + "shard_damage")
    @Config.Comment("Damage per point of shard attack. Higher increases the contribution from shard materials.")
    @Config.RangeDouble(min = 0, max = 1000)
    public static double shardDamage = 0.4;
    @Config.LangKey(Configs.pgr + "durability_per_round")
    @Config.Comment("Hidden durability per round. Higher gives newly crafted grenades fewer rounds.")
    @Config.RangeInt(min = 1)
    public static int durabilityPerRound = 200;
    @Config.LangKey(Configs.pgr + "reference_cooldown_ticks")
    @Config.Comment("Use cooldown in ticks at average HEAD mining speed 4. Higher increases time between launches.")
    @Config.RangeInt(min = 1, max = 1200)
    public static int referenceCooldownTicks = 20;
    @Config.LangKey(Configs.pgr + "traits_enabled")
    @Config.Comment("Enable shard trait effects when damaging creatures. Disabling leaves the material damage calculation active.")
    public static boolean traitsEnabled = true;
    @Config.LangKey(Configs.pgr + "trait_blacklist")
    @Config.Comment("Trait IDs to skip on detonation. Adding an ID suppresses that trait; removing it restores the effect when traits are enabled.")
    public static String[] traitBlacklist = {};
    @Config.LangKey(Configs.pgr + "block_reach")
    @Config.Comment("Block destruction radius in blocks at the reference damage. Zero disables block destruction.")
    @Config.RangeDouble(min = 0, max = 12)
    public static double blockReach = 2.0;
    @Config.LangKey(Configs.pgr + "block_penetration")
    @Config.Comment("Block resistance budget per ray at the reference damage. Each distinct block costs its explosion resistance plus 0.3.")
    @Config.RangeDouble(min = 0, max = 100)
    public static double blockPenetration = 10.0;
    @Config.LangKey(Configs.pgr + "entity_reach")
    @Config.Comment("Entity damage and knockback radius in blocks at the reference damage. Zero disables both.")
    @Config.RangeDouble(min = 0, max = 32)
    public static double entityReach = 10.0;
    @Config.LangKey(Configs.pgr + "tnt_reference_damage")
    @Config.Comment("Reference damage for blast reach, penetration and vanilla explosion strength.")
    @Config.RangeDouble(min = 0.01, max = 10000)
    public static double tntReferenceDamage = 6;
    @Config.LangKey(Configs.pgr + "maximum_blast_strength")
    @Config.Comment("Maximum vanilla blast strength. Higher permits stronger blasts from high-damage grenades.")
    @Config.RangeDouble(min = 0.1, max = 16)
    public static double maximumBlastStrength = 8;
    @Config.LangKey(Configs.pgr + "processing_ticks")
    @Config.Comment("Ticks to process one fragmentation pack. Higher slows the processor.")
    @Config.RangeInt(min = 1)
    public static int processingTicks = 100;
    private GrenadeConfig() {}
}
