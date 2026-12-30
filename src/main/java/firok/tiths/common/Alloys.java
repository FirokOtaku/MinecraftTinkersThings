package firok.tiths.common;

import firok.tiths.common.config.GameplayConfigs;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.shared.TinkerFluids;

import static slimeknights.tconstruct.library.materials.Material.VALUE_Block;
import static slimeknights.tconstruct.library.materials.Material.VALUE_Ingot;

public final class Alloys
{
    private Alloys() {}

    public static void registerAlloys()
    {
//		TinkersThings.log("register alloys...");
        // 奢华合金
        if (GameplayConfigs.enable_royal_alloy_easy_crafting) // 是否启用简易合成
        {
            registerAlloy(
                    new FluidStack(Fluids.moltenRoyalAlloy, VALUE_Ingot * 3),
                    new FluidStack(TinkerFluids.iron, VALUE_Ingot * 2),
                    new FluidStack(TinkerFluids.gold, VALUE_Ingot)
            );
        }
        else
        {
            registerAlloy(
                    new FluidStack(Fluids.moltenRoyalAlloy, VALUE_Ingot * 3),
                    new FluidStack(TinkerFluids.iron, VALUE_Ingot * 2),
                    new FluidStack(TinkerFluids.gold, VALUE_Ingot),
                    new FluidStack(TinkerFluids.milk, 200)
            );
        }
        // 艾瑞西亚
//		registerAlloy(
//				new FluidStack(Fluids.moltenIrisia, VALUE_Ingot * 2),
//				new FluidStack(Fluids.moltenStellarium,VALUE_Ingot),
//				new FluidStack(Fluids.moltenHothium,VALUE_Ingot)
//		);
        // 神谕钢
        registerAlloy(
                new FluidStack(Fluids.moltenOraclium, VALUE_Ingot * 2),
                new FluidStack(Fluids.moltenAltairium, VALUE_Ingot),
                new FluidStack(Fluids.moltenPolarium, VALUE_Ingot)
        );
        // 泥水: 一块熔融泥土 + 一桶水 -> 一块量泥水
        registerAlloy(
                new FluidStack(Fluids.dirtyWater, VALUE_Block),
                new FluidStack(TinkerFluids.dirt, VALUE_Block),
                new FluidStack(FluidRegistry.WATER, 1000)
        );
        // 深流钢
        registerAlloy(
                new FluidStack(Fluids.moltenDecurrium, VALUE_Ingot),
                new FluidStack(Fluids.moltenSteamium, VALUE_Ingot),
                new FluidStack(Fluids.moltenImmersedSilver, VALUE_Ingot)
        );

        // 伽钢
        registerAlloy(
                new FluidStack(Fluids.moltenMagiga, VALUE_Ingot),
                new FluidStack(TinkerFluids.manyullyn, VALUE_Ingot),
                new FluidStack(TinkerFluids.iron, VALUE_Ingot),
                new FluidStack(TinkerFluids.gold, VALUE_Ingot)
        );
        // 坚金
        registerAlloy(
                new FluidStack(Fluids.moltenSolita, VALUE_Ingot),
                new FluidStack(TinkerFluids.cobalt, VALUE_Ingot),
                new FluidStack(TinkerFluids.iron, VALUE_Ingot),
                new FluidStack(TinkerFluids.gold, VALUE_Ingot)
        );

        // 气钢 -> 铁
        registerAlloy(
                new FluidStack(TinkerFluids.iron, VALUE_Ingot * 2),
                new FluidStack(Fluids.moltenSteamium, VALUE_Ingot),
                new FluidStack(TinkerFluids.iron, VALUE_Ingot),
                new FluidStack(FluidRegistry.WATER, 100)
        );

        // 焦糖牛奶: 1 锭焦糖 + 1 桶牛奶 -> 1 锭焦糖牛奶
        registerAlloy(
                new FluidStack(Fluids.caramelMilk, VALUE_Ingot),
                new FluidStack(Fluids.caramel, VALUE_Ingot),
                new FluidStack(TinkerFluids.milk, 1000)
        );
        // 可可牛奶: 1 锭熔融可可 + 1 桶牛奶 -> 1 锭可可牛奶
        registerAlloy(
                new FluidStack(Fluids.cocoaMilk, VALUE_Ingot),
                new FluidStack(Fluids.moltenCocoa, VALUE_Ingot),
                new FluidStack(TinkerFluids.milk, 1000)
        );
        // 巧克力焦糖: 1 锭熔融可可 + 1 锭焦糖 -> 2 锭巧克力焦糖
        registerAlloy(
                new FluidStack(Fluids.chocolateCaramel, VALUE_Ingot * 2),
                new FluidStack(Fluids.moltenCocoa, VALUE_Ingot),
                new FluidStack(Fluids.caramel, VALUE_Ingot)
        );
        // 巧克力焦糖牛奶: 1 锭巧克力焦糖 + 1 桶牛奶 -> 1 锭巧克力焦糖牛奶
        registerAlloy(
                new FluidStack(Fluids.chocolateCaramelMilk, VALUE_Ingot),
                new FluidStack(Fluids.chocolateCaramel, VALUE_Ingot),
                new FluidStack(TinkerFluids.milk, 1000)
        );
        // 巧克力焦糖牛奶: 1 锭可可牛奶 + 1 锭焦糖 -> 2 锭巧克力焦糖牛奶
        registerAlloy(
                new FluidStack(Fluids.chocolateCaramelMilk, VALUE_Ingot * 2),
                new FluidStack(Fluids.cocoaMilk, VALUE_Ingot),
                new FluidStack(Fluids.caramel, VALUE_Ingot)
        );
    }

    private static void registerAlloy(FluidStack output, FluidStack... inputs)
    {
        if (output != null && inputs != null && inputs.length >= 2)
        {
            TinkerRegistry.registerAlloy(output, inputs);
        }
    }
}
