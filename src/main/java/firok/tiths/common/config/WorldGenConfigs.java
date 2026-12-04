package firok.tiths.common.config;

import firok.tiths.TinkersThings;
import net.minecraftforge.common.config.Config;

import static firok.tiths.common.Keys.*;

// 世界生成相关设置
@Config(name = TinkersThings.MOD_ID + "_world_gens", modid = TinkersThings.MOD_ID, category = "world_gens")
@Config.LangKey(Configs.c + "world_gens")
@SuppressWarnings("unused")
public class WorldGenConfigs
{
    @Config.LangKey(Configs.pwg + "enable_world_gen")
    public static boolean enable_world_gen = true;
    @Config.LangKey(Configs.pwg + nameAltairium) // 河鼓 - 金属
    public static String altairium = "type=common; time_chunk=1; rate_single=0.8; min_y=10; max_y=70; size=3; strategy_biome=ONLY_WHITELIST; biomes=$desert";
    @Config.LangKey(Configs.pwg + nameBrumeJade) // 云玉
    public static String brume_jade = "type=cloud; rate_chunk=0.015; strategy_dim=ONLY_WHITELSIT; dims=0";
    @Config.LangKey(Configs.pwg + nameBlackrock) // 黑石
    public static String blackrock = "type=common; time_chunk=5; rate_single=0.7; size=20; min_y=40; max_y=80";
    @Config.LangKey(Configs.pwg + nameBrokenBedrock) // 破碎基岩
    public static String broken_bedrock = "type=bedrock; time_chunk=3; rate_single=0.6; size=8";
    @Config.LangKey(Configs.pwg + nameChloroplast) // 叶绿矿 - 金属
    public static String chloroplast = "type=common; time_chunk=1; rate_single=0.15; size=3; min_y=60; max_y=70";
    @Config.LangKey(Configs.pwg + nameCinnabar) // 水银 - 矿物偏金属簇
    public static String cinnabar = "type=common; time_chunk=2; rate_single=0.7; size=3; min_y=18; max_y=56";
    @Config.LangKey(Configs.pwg + nameCordierite) // 堇青石 - 宝石
    public static String cordierite = "type=common; time_chunk=2; rate_single=0.5; size=2; min_y=10; max_y=55; strategy_biome=ONLY_WHITELIST; biomes=minecraft:taiga_cold,minecraft:redwood_taiga,minecraft:taiga,minecraft:mutated_taiga_cold,minecraft:mutated_redwood_taiga,minecraft:mutated_taiga";
    @Config.LangKey(Configs.pwg + nameCorundum) // 刚玉 - 宝石
    public static String corundum = "type=common; time_chunk=1; rate_single=0.7; size=2; min_y=0; max_y=28; strategy_biome=ONLY_WHITELIST; biomes=$hill";
    @Config.LangKey(Configs.pwg + nameHalleium) // 哈雷 - 金属
    public static String halleium = "type=common; time_chunk=1; rate_single=0.5; size=3; min_y=15; max_y=18";

//		public static String furutorin; // 泠笛石
    @Config.LangKey(Configs.pwg + nameHothium) // 霍斯 - 金属
    public static String hothium = "type=common; time_chunk=1; rate_single=0.6; size=3; min_y=0; max_y=60; strategy_biome=ONLY_WHITELIST; biomes=$cold";

//		public static String heavesand=""; // 沉沙石
    @Config.LangKey(Configs.pwg + nameIcelandSpar) // 冰州石 - 宝石
    public static String iceland_spar = "type=common; time_chunk=2; rate_single=0.5; size=2; min_y=0; max_y=50; strategy_biome=ONLY_WHITELIST; biomes=$cold";
    @Config.LangKey(Configs.pwg + nameIcelit) // 冰明 - 宝石
    public static String icelit = "type=common; time_chunk=2; rate_single=0.6; size=2; min_y=5; max_y=50; strategy_biome=ONLY_WHITELIST; biomes=$sea";
    @Config.LangKey(Configs.pwg + nameImmersedSilver) // 沉银 - 金属
    public static String immersed_silver = "type=common; time_chunk=2; rate_single=0.5; size=3; min_y=0; max_y=30; strategy_biome=ONLY_WHITELIST; biomes=$sea";

//		@LangKey(nameImitatium) // 拟素
//		public static String imitatium="type=common; time_chunk=";
    @Config.LangKey(Configs.pwg + nameInertWitherium) // 惰性凋零 - 金属
    public static String inert_witherium = "type=common; time_chunk=1; min_y=5; max_y=128; rate_single=0.5; size=3; strategy_dim=ONLY_WHITELIST; dims=-1; selector=netherrack";
    @Config.LangKey(Configs.pwg + nameInkPowder) // 墨粉
    public static String ink_powder = "type=common; rate_chunk=0.5; size=10; min_y=40; max_y=80";
    @Config.LangKey(Configs.pwg + nameLavaCrystal) // 岩浆水晶 - 宝石
    public static String lava_crystal = "type=common; time_chunk=2; rate_single=0.6; size=2; min_y=32; max_y=33; strategy_dim=ONLY_WHITELIST; dims=-1; selector=lava";
    @Config.LangKey(Configs.pwg + nameLizanite) // 丽辰石 - 宝石
    public static String lizanite = "type=common; time_chunk=1; rate_single=0.5; size=2; min_y=6; max_y=50; strategy_dim=ONLY_WHITELIST; dims=-1; selector=netherrack";
    @Config.LangKey(Configs.pwg + nameMoonStone) // 月光石 - 宝石
    public static String moon_stone = "type=common; time_chunk=1; rate_single=0.7; size=2; min_y=5; max_y=50; strategy_biome=ONLY_WHITELIST; biomes=$cold";
    @Config.LangKey(Configs.pwg + nameNitre) // 硝石 - 宝石类矿物
    public static String nitre = "type=common; time_chunk=1; rate_single=0.7; size=2; min_y=30; max_y=50; strategy_biome=ONLY_WHITELIST; biomes=$desert";
    @Config.LangKey(Configs.pwg + nameOpal) // 欧珀 - 宝石
    public static String opal = "type=common; time_chunk=1; rate_single=0.8; size=2; min_y=0; max_y=24; strategy_biome=ONLY_WHITELIST; biome=$desert";
    @Config.LangKey(Configs.pwg + namePolarium) // 勾陈 - 金属
    public static String polarium = "type=common; time_chunk=2; rate_single=0.6; size=3; min_y=0; max_y=180; strategy_dim=ONLY_WHITELIST; dims=1; selector=end_stone";
    @Config.LangKey(Configs.pwg + namePrehnite) // 葡萄石 - 宝石
    public static String prehnite = "type=common; time_chunk=2; rate_single=0.3; size=2; min_y=0; max_y=11";
    @Config.LangKey(Configs.pwg + nameProustite) // 硫砷银矿 - 宝石类
    public static String proustite = "type=common; time_chunk=2; rate_single=0.6; size=2; min_y=20; max_y=100; strategy_dim=ONLY_WHITELIST; dims=-1; selector=netherrack";
    @Config.LangKey(Configs.pwg + namePyrophyllite) // 叶蜡石 - 宝石类
    public static String pyrophyllite = "type=common; time_chunk=1; rate_single=0.7; size=2; min_y=30; max_y=80; strategy_biome=ONLY_WHITELIST; biomes=$forest";
    @Config.LangKey(Configs.pwg + nameRedins) // 虹辉石 - 宝石
    public static String redins = "type=common; time_chunk=1; rate_single=0.7; size=2; min_y=0; max_y=40";
    @Config.LangKey(Configs.pwg + "solid_dirt") // 硬实泥土
    public static String solid_dirt = "type=common; time_chunk=4; rate_single=0.3; size=8; min_y=10; max_y=128; selector=dirt";
    @Config.LangKey(Configs.pwg + "solid_sand") // 硬实沙子
    public static String solid_sand = "type=common; time_chunk=4; rate_single=0.3; size=8; min_y=10; max_y=128; selector=sand";
    @Config.LangKey(Configs.pwg + "solid_stone") // 硬实石头
    public static String solid_stone = "type=common; time_chunk=4; rate_single=0.3; size=8; min_y=10; max_y=128; selector=stone";
    @Config.LangKey(Configs.pwg + nameSpinel) // 尖晶石矿 - 宝石
    public static String spinel = "type=common; time_chunk=1; rate_single=0.5; size=2; min_y=40; max_y=100; strategy_biome=ONLY_WHITELIST; biomes=$forest,$mesa,$hill";
    @Config.LangKey(Configs.pwg + nameStellarium) // 恒星 - 金属
    public static String stellarium = "type=common; time_chunk=1; rate_single=0.1; size=3; min_y=20; max_y=60; strategy_biome=ONLY_WHITELIST; biomes=$desert";
    @Config.LangKey(Configs.pwg + nameSunStone) // 日光石 - 宝石
    public static String sun_stone = "type=common; time_chunk=1; rate_single=0.7; size=2; min_y=30; max_y=100; strategy_biome=ONLY_WHITELIST; biomes=$hot";
    @Config.LangKey(Configs.pwg + nameTalcum) // 滑石 - 宝石类
    public static String talcum = "type=common; time_chunk=2; rate_single=0.6; size=2; min_y=20; max_y=64; strategy_biome=ONLY_WHITELIST; biomes=minecraft:swampland";
    @Config.LangKey(Configs.pwg + nameTanatonium) // 拉特特妮姆 - 金属
    public static String tanatonium = "type=common; time_chunk=2; rate_single=0.5; size=3; min_y=5; max_y=50; strategy_biome=ONLY_WHITELIST; biomes=$sea";
    @Config.LangKey(Configs.pwg + nameTitanium) // 金红石 钛 - 金属
    public static String titanium = "type=common; time_chunk=1; rate_single=0.7; size=3; min_y=0; max_y=60; strategy_biome=ONLY_WHITELIST; biomes=$plain";
    @Config.LangKey(Configs.pwg + nameTonium) // 钝金 - 金属
    public static String tonium = "type=common; time_chunk=1; rate_single=0.8; size=3; min_y=0; max_y=30; strategy_biome=ONLY_WHITELIST; biomes=minecraft:deep_ocean";
    @Config.LangKey(Configs.pwg + nameTopaz) // 托帕石 - 宝石
    public static String topaz = "type=common; time_chunk=1; rate_single=0.7; size=2; min_y=0; max_y=64; strategy_biome=ONLY_WHITELIST; biomes=$hill";
    @Config.LangKey(Configs.pwg + nameTourmaline) // 电气石矿 - 宝石
    public static String tourmaline = "type=common; time_chunk=1; rate_single=0.7; size=2; min_y=10; max_y=40";
    @Config.LangKey(Configs.pwg + nameTreeRoot) // 树根
    public static String tree_root = "type=tree_root";
    @Config.LangKey(Configs.pwg + nameVibratingCrystal) // 振晶 - 宝石
    public static String vibrating_crystal = "type=common; time_chunk=1; rate_single=0.5; size=2; min_y=5; max_y=160; strategy_dim=ONLY_WHITELIST; dims=1; selector=end_stone";

    private WorldGenConfigs() {}
}
