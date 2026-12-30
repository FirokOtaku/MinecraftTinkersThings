package firok.tiths.recipe;

import firok.tiths.TinkersThings;
import firok.tiths.common.Items;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.oredict.ShapelessOreRecipe;
import slimeknights.tconstruct.smeltery.TinkerSmeltery;

/**
 * 锭铸模 + 原版木棍 + 碎冰 -> 棒冰坯。
 * 锭铸模在合成过程中完全不消耗。
 */
public final class PopsicleBlankRecipe extends ShapelessOreRecipe
{
    public static void register()
    {
        ForgeRegistries.RECIPES.register(new PopsicleBlankRecipe());
    }

    private PopsicleBlankRecipe()
    {
        super(
                (ResourceLocation) null,
                new ItemStack(Items.popsicleBlank),
                Ingredient.fromStacks(TinkerSmeltery.castIngot.copy()),
                Ingredient.fromStacks(new ItemStack(net.minecraft.init.Items.STICK)),
                Ingredient.fromStacks(new ItemStack(Items.brokenIce))
        );
        setRegistryName(TinkersThings.MOD_ID, "popsicle_blank");
    }

    @Override
    public NonNullList<ItemStack> getRemainingItems(InventoryCrafting inventory)
    {
        NonNullList<ItemStack> remaining = NonNullList.withSize(inventory.getSizeInventory(), ItemStack.EMPTY);
        for (int i = 0; i < inventory.getSizeInventory(); i++)
        {
            ItemStack stack = inventory.getStackInSlot(i);
            if (stack.isEmpty()) continue;
            // 返还锭铸模本体, 保留其元数据和 NBT。
            if (stack.getItem() == TinkerSmeltery.castIngot.getItem()
                    && stack.getMetadata() == TinkerSmeltery.castIngot.getMetadata())
            {
                ItemStack copy = stack.copy();
                copy.setCount(1);
                remaining.set(i, copy);
            }
            else if (stack.getItem().hasContainerItem(stack))
            {
                remaining.set(i, stack.getItem().getContainerItem(stack));
            }
        }
        return remaining;
    }
}
