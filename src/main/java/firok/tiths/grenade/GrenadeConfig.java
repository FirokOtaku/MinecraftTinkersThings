package firok.tiths.grenade;

import net.minecraftforge.common.config.Config;

@Config(modid = "tiths", name = "tiths_grenade")
public final class GrenadeConfig
{
    private GrenadeConfig() {}

    @Config.Comment("Weight per point of shard durability. Higher makes durable shards heavier and slower to throw.")
    public static double shardWeight = 0.1165;
    @Config.Comment("Weight per point of shell durability. Higher makes durable shells heavier and slower to throw.")
    public static double shellWeight = 0.4665;
    @Config.Comment("Weight per gunpowder. Higher makes high-powder grenades heavier and slower to throw.")
    public static double powderWeight = 30;
    @Config.Comment("Weight per string. Higher makes longer-fuse grenades heavier and slower to throw.")
    public static double stringWeight = 1;
    @Config.Comment("Reference weight for the speed curve. Higher shifts the curve toward heavier grenades.")
    @Config.RangeDouble(min = 1, max = 1000000)
    public static double referenceWeight = 450;
    @Config.Comment("Throw speed (blocks/second) at the reference weight before the fletching multiplier. Higher increases throw speed.")
    @Config.RangeDouble(min = 1, max = 64)
    public static double referenceSpeed = 20;
    @Config.Comment("Speed curve width in weight units. Higher makes speed less sensitive to weight.")
    @Config.RangeDouble(min = 1, max = 1000000)
    public static double speedCurveWidth = 450;
    @Config.Comment("Maximum speed offset (blocks/second) from the reference speed. Higher increases the difference between light and heavy grenades.")
    @Config.RangeDouble(min = 0, max = 64)
    public static double speedCurveAmplitude = 20;
    @Config.Comment("Default accuracy without shell fletching. Higher reduces launch spread.")
    @Config.RangeDouble(min = 0, max = 1)
    public static double fallbackAccuracy = 0.8;
    @Config.Comment("Default flight range multiplier without shell fletching. Higher increases launch speed.")
    @Config.RangeDouble(min = 0.05, max = 8)
    public static double fallbackRange = 0.8;
    @Config.Comment("Fuse ticks per string. Higher delays detonation and gives the projectile more travel time.")
    @Config.RangeInt(min = 1, max = 1200)
    public static int fuseTicksPerString = 20;
    @Config.Comment("Base damage (health points) per gunpowder. Higher increases blast damage and strength.")
    @Config.RangeDouble(min = 0, max = 1000)
    public static double powderDamage = 2;
    @Config.Comment("Damage per point of shard attack. Higher increases the contribution from shard materials.")
    @Config.RangeDouble(min = 0, max = 1000)
    public static double shardDamage = 0.4;
    @Config.Comment("Hidden durability per round. Higher gives newly crafted grenades fewer rounds.")
    @Config.RangeInt(min = 1)
    public static int durabilityPerRound = 200;
    @Config.Comment("Use cooldown in ticks at average HEAD mining speed 4. Higher increases time between launches.")
    @Config.RangeInt(min = 1, max = 1200)
    public static int referenceCooldownTicks = 20;
    @Config.Comment("Enable shard trait effects when damaging creatures. Disabling leaves the material damage calculation active.")
    public static boolean traitsEnabled = true;
    @Config.Comment("Trait IDs to skip on detonation. Adding an ID suppresses that trait; removing it restores the effect when traits are enabled.")
    public static String[] traitBlacklist = {};
    @Config.Comment("Damage corresponding to TNT strength 4. Higher requires more damage to reach the same blast strength.")
    @Config.RangeDouble(min = 0.01, max = 10000)
    public static double tntReferenceDamage = 6;
    @Config.Comment("Maximum vanilla blast strength. Higher permits stronger blasts from high-damage grenades.")
    @Config.RangeDouble(min = 0.1, max = 16)
    public static double maximumBlastStrength = 8;
    @Config.Comment("Ticks to process one fragmentation pack. Higher slows the processor.")
    @Config.RangeInt(min = 1)
    public static int processingTicks = 100;
}
