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

    private PotionConfigs() {}
}
