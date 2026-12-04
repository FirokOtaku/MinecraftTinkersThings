package firok.tiths.common.config;

import firok.tiths.TinkersThings;
import net.minecraftforge.common.config.Config;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import static firok.tiths.common.Keys.*;

// 生物群系相关设置
@Config(name = TinkersThings.MOD_ID + "_biome_groups", modid = TinkersThings.MOD_ID, category = "biome_groups")
@Config.LangKey(Configs.c + "biome_groups")
public class BiomeGroupConfigs
{
    // 组合
    // 环境
    @Config.LangKey(Configs.pbg + "plain")
    public static String[] biomes_plain = {biome_plains, biome_savanna_rock, biome_savanna, biome_mutated_ice_flats, biome_ice_flats, biome_mutated_plains};
    @Config.LangKey(Configs.pbg + "forest")
    public static String[] biomes_forest = {biome_jungle, biome_jungle_edge, biome_forest, biome_birch_forest, biome_taiga_cold, biome_redwood_taiga, biome_taiga, biome_roofed_forest, biome_mutated_taiga_cold, biome_mutated_jungle_edge, biome_mutated_savanna_rock, biome_mutated_redwood_taiga, biome_mutated_forest, biome_mutated_taiga, biome_mutated_birch_forest, biome_mutated_roofed_forest, biome_mutated_jungle, biome_mutated_savanna};
    @Config.LangKey(Configs.pbg + "mesa")
    public static String[] biomes_mesa = {biome_mesa, biome_mesa_rock, biome_mesa_clear_rock, biome_mutated_mesa, biome_mutated_mesa_clear_rock, biome_mutated_mesa_rock};
    @Config.LangKey(Configs.pbg + "hill")
    public static String[] biomes_hill = {biome_taiga_cold_hills, biome_forest_hills, biome_ice_mountains, biome_jungle_hills, biome_taiga_hills, biome_redwood_taiga_hills, biome_extreme_hills_with_trees, biome_extreme_hills, biome_smaller_extreme_hills, biome_mutated_extreme_hills, biome_mutated_redwood_taiga_hills, biome_mutated_extreme_hills_with_trees, biome_mutated_birch_forest_hills, biome_birch_forest_hills};
    @Config.LangKey(Configs.pbg + "desert")
    public static String[] biomes_desert = {biome_desert, biome_desert_hills, biome_mutated_desert};
    @Config.LangKey(Configs.pbg + "water")
    public static String[] biomes_water = {biome_river, biome_frozen_river, biome_swampland, biome_mutated_swampland};
    @Config.LangKey(Configs.pbg + "sea")
    public static String[] biomes_sea = {biome_frozen_ocean, biome_ocean, biome_deep_ocean, biome_cold_beach, biome_stone_beach, biome_beaches};
    @Config.LangKey(Configs.pbg + "water_sea")
    public static String[] biomes_water_sea = {biome_river, biome_frozen_river, biome_swampland, biome_mutated_swampland, biome_frozen_ocean, biome_ocean, biome_deep_ocean, biome_cold_beach, biome_stone_beach, biome_beaches};
    @Config.LangKey(Configs.pbg + "special")
    public static String[] biomes_special = {biome_void, biome_hell, biome_sky, biome_mushroom_island_shore, biome_mushroom_island};
    // 温度
    @Config.LangKey(Configs.pbg + "hot")
    public static String[] biomes_hot = {biome_desert, biome_desert_hills, biome_mutated_savanna, biome_mutated_savanna_rock, biome_mesa, biome_mesa_rock, biome_mesa_clear_rock, biome_mutated_desert, biome_mutated_savanna, biome_mutated_savanna_rock, biome_mutated_mesa, biome_mutated_mesa_clear_rock, biome_mutated_mesa_rock};
    @Config.LangKey(Configs.pbg + "warm")
    public static String[] biomes_warm = {biome_plains, biome_forest, biome_swampland, biome_river, biome_beaches, biome_forest_hills, biome_jungle, biome_jungle_hills, biome_jungle_edge, biome_birch_forest, biome_birch_forest_hills, biome_roofed_forest, biome_mutated_plains, biome_mutated_forest, biome_mutated_swampland, biome_mutated_jungle, biome_mutated_jungle_edge, biome_mutated_birch_forest, biome_mutated_birch_forest_hills, biome_mutated_roofed_forest};
    @Config.LangKey(Configs.pbg + "common")
    public static String[] biomes_common = {biome_extreme_hills, biome_taiga, biome_taiga_hills, biome_smaller_extreme_hills, biome_stone_beach, biome_redwood_taiga, biome_redwood_taiga_hills, biome_extreme_hills_with_trees, biome_mutated_extreme_hills, biome_mutated_taiga, biome_mutated_redwood_taiga, biome_mutated_redwood_taiga_hills, biome_mutated_extreme_hills_with_trees};
    @Config.LangKey(Configs.pbg + "cool")
    public static String[] biomes_cool = {biome_ocean, biome_mushroom_island, biome_mushroom_island_shore, biome_deep_ocean};
    @Config.LangKey(Configs.pbg + "cold")
    public static String[] biomes_cold = {biome_frozen_ocean, biome_frozen_river, biome_ice_flats, biome_ice_mountains, biome_cold_beach, biome_taiga_cold, biome_taiga_cold_hills, biome_mutated_ice_flats, biome_mutated_taiga_cold};

    private BiomeGroupConfigs() {}

    /**
     * 获取生物群系列表, 会自动将参数中的组合key转换为对应的生物群系
     *
     * @param keys 生物群系id列表, 可以包含组合key
     * @return 组装后的生物群系列表
     */
    public static String[] getBiomes(String... keys)
    {
        if (keys == null || keys.length == 0) return new String[0];

        Set<String> set = new HashSet<>();
        FOR_KEY:
        for (String keyTemp : keys)
        {
            if (keyTemp == null) continue;
            String[] keysTemp;
            SWITCH:
            switch (keyTemp)
            {
                case "$plain":
                    keysTemp = biomes_plain;
                    break SWITCH;
                case "$forest":
                    keysTemp = biomes_forest;
                    break SWITCH;
                case "$mesa":
                    keysTemp = biomes_mesa;
                    break SWITCH;
                case "$hill":
                    keysTemp = biomes_hill;
                    break SWITCH;
                case "$desert":
                    keysTemp = biomes_desert;
                    break SWITCH;
                case "$water":
                    keysTemp = biomes_water;
                    break SWITCH;
                case "$sea":
                    keysTemp = biomes_sea;
                    break SWITCH;
                case "$water_sea":
                    keysTemp = biomes_water_sea;
                    break SWITCH;
                case "$special":
                    keysTemp = biomes_special;
                    break SWITCH;
                case "$hot":
                    keysTemp = biomes_hot;
                    break SWITCH;
                case "$warm":
                    keysTemp = biomes_warm;
                    break SWITCH;
                case "$common":
                    keysTemp = biomes_common;
                    break SWITCH;
                case "$cool":
                    keysTemp = biomes_cool;
                    break SWITCH;
                case "$cold":
                    keysTemp = biomes_cold;
                    break SWITCH;
                default:
                {
                    set.add(keyTemp);
                    continue FOR_KEY;
                }
            }
            set.addAll(Arrays.asList(keysTemp));
        }
        return set.toArray(new String[0]);
    }
}
