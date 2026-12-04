package firok.tiths.common.config;

import firok.tiths.TinkersThings;
import firok.tiths.util.VersionPhase;
import net.minecraftforge.common.config.Config;

@Config(name = TinkersThings.MOD_ID + "_general", modid = TinkersThings.MOD_ID, category = "general")
@Config.LangKey(Configs.c + "general")
public class GeneralConfigs
{
    /**
     * 启用匠魂护甲联动
     */
    @Config.LangKey(Configs.pg + "enable_conarm")
    @Config.RequiresMcRestart
    public static boolean enable_conarm = true;

    /**
     * 启用严格模式
     * 对于玩家, 禁用严格模式可以减少游戏启动时由于各类id冲突等问题造成的崩溃;
     * 对于开发者, 启用严格模式以寻找需要修正的问题
     */
    @Config.LangKey(Configs.pg + "enable_strict_mode")
    @Config.RequiresMcRestart
    public static boolean enable_strict_mode = true;

    /**
     * 启用材料属性自定义
     */
    @Config.LangKey(Configs.pg + "enable_material_customization")
    @Config.RequiresMcRestart
    public static boolean enable_material_customization = true;

    /**
     * 启用矿物属性自定义
     */
    @Config.LangKey(Configs.pg + "enable_ore_gen_customization")
    @Config.RequiresMcRestart
    public static boolean enable_ore_gen_customization = true;

    /**
     * 启用工具合成方法
     */
    @Config.LangKey(Configs.pg + "enable_tool_craft_functions")
    @Config.RequiresMcRestart
    public static boolean enable_tool_craft_functions = true;

    /**
     * 启用单线程优化
     * 对于在单一线程执行tick逻辑的情况启用优化以提升性能
     * 如果出现某些bug, 或确定目标环境为多线程tick逻辑模式, 请关闭此选项
     */
    @Config.LangKey(Configs.pg + "enable_single_thread_optimization")
    public static boolean enable_single_thread_optimization = true;

    /**
     * 是否禁用警告信息
     */
    @Config.LangKey(Configs.pg + "disable_login_warning")
    public static boolean disable_login_warning = false;
    /**
     * 是否为所有指令启用生存模式可用性
     */
    @Config.LangKey(Configs.pg + "enable_command_survival")
    public static boolean enable_command_survival = false;
    /**
     * 单独为指定玩家开启指令生存模式可用性
     */
    @Config.LangKey(Configs.pg + "whitelist_command_survival")
    public static String[] whitelist_command_survival = {};
    /**
     * 强制禁用跨区块的世界生成
     * 默认的生成配置下, 跨区块生成的情况并不频繁, 所以不需要启用此选项
     * 当由于更改了生成配置或其它一些情况导致频繁出现跨区块生成行为, 而降低世界生成性能时, 可以开启此选项
     * 开启后将会强制禁用对跨区块坐标的读写, 避免跨区块生成, 但是这可能会导致世界生成时在区块交界处出现切面
     */
    @Config.LangKey(Configs.pg + "block_cross_chunk_generation")
    public static boolean block_cross_chunk_generation = false;
    /**
     * 启用世界生成日志
     * 启用后将会在/.minecraft/tiths/文件夹下生成日志
     * 这可能会严重降低世界生成效率, 仅供测试用途
     */
    @Config.LangKey(Configs.pg + "log_chunk_generation")
    @Config.RequiresWorldRestart
    public static boolean log_chunk_generation = false;
    /**
     * 世界生成日志区块间隔
     * 设定每隔多少区块生成一次日志
     */
    @Config.RangeInt(min = 1, max = 32)
    @Config.LangKey(Configs.pg + "log_chunk_generation_cache")
    public static int log_chunk_generation_cache = 1;
    /**
     * 世界生成全局维度黑名单
     */
    @Config.LangKey(Configs.pg + "blacklist_dim_generation")
    public static Integer[] blacklist_dim_generation = {};
    /**
     * 世界生成全局生物群系黑名单
     */
    @Config.LangKey(Configs.pg + "blacklist_biome_generation")
    public static String[] blacklist_biome_generation = {};

    public static boolean isShowLoginWarning()
    {
        final VersionPhase version = TinkersThings.version;
        if (version.canDisableLoginWarning)
        {
            return !disable_login_warning; // master
        }
        else return true;
    }
}
