package firok.tiths.common.config;

import firok.tiths.TinkersThings;
import net.minecraftforge.common.config.Config;

@Config(name = TinkersThings.MOD_ID + "_potion", modid = TinkersThings.MOD_ID, category = "potion")
@Config.LangKey(Configs.c + "potion")
public class PotionConfigs
{
    /**
     * 触发迈达斯之视掉落几率
     */
    @Config.LangKey(Configs.pgp + "rate_midas_vision_drop")
    public static float rate_midas_vision_drop = 0.24f;

    /**
     * 割裂伤害公式中的速度指数 M
     */
    @Config.LangKey(Configs.pgp + "exponent_ruptured_damage")
    @Config.RangeDouble(min = 0)
    public static double exponent_ruptured_damage = 0.4;

    /**
     * 割裂伤害公式中的倍率 N
     */
    @Config.LangKey(Configs.pgp + "factor_ruptured_damage")
    @Config.RangeDouble(min = 0)
    public static double factor_ruptured_damage = 0.5;

    private PotionConfigs() {}
}
