package firok.tiths.common.config;

import firok.tiths.TinkersThings;
import net.minecraftforge.common.config.Config;

/**
 * 客户端视觉效果开关.
 * <p>
 * 这些选项只影响本机渲染 (实体改色 shader / 屏幕 overlay),
 * 不会改变服务端逻辑或状态效果本身是否生效.
 */
@Config(name = TinkersThings.MOD_ID + "_client", modid = TinkersThings.MOD_ID, category = "client")
@Config.LangKey(Configs.c + "client")
public class ClientConfigs
{
    /**
     * 启用墨染实体着色器 (生物整体染黑)
     */
    @Config.LangKey(Configs.pgc + "enable_inky_entity_shader")
    public static boolean enable_inky_entity_shader = true;
    /**
     * 启用墨染屏幕叠加层
     */
    @Config.LangKey(Configs.pgc + "enable_inky_overlay")
    public static boolean enable_inky_overlay = true;
    /**
     * 启用极寒实体着色器 (生物整体发蓝)
     */
    @Config.LangKey(Configs.pgc + "enable_extreme_freezing_entity_shader")
    public static boolean enable_extreme_freezing_entity_shader = true;
    /**
     * 启用极寒屏幕叠加层
     */
    @Config.LangKey(Configs.pgc + "enable_extreme_freezing_overlay")
    public static boolean enable_extreme_freezing_overlay = true;

    /**
     * 启用油浸实体着色器 (生物整体染成棕褐色)
     */
    @Config.LangKey(Configs.pgc + "enable_oil_immersed_entity_shader")
    public static boolean enable_oil_immersed_entity_shader = true;

    private ClientConfigs() {}
}
