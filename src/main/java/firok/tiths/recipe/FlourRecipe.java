package firok.tiths.recipe;

import firok.tiths.TinkersThings;
import firok.tiths.common.Items;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.oredict.ShapelessOreRecipe;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import slimeknights.tconstruct.tools.TinkerTools;

/**
 * 任意磨制工具 (打磨套件) + 小麦 -> 面粉。
 * 磨制工具在合成过程中完全不消耗。
 */
public final class FlourRecipe extends ShapelessOreRecipe
{
    public static void register(ItemStack[] sharpeningKits)
    {
        ForgeRegistries.RECIPES.register(new FlourRecipe(sharpeningKits));
    }

    private FlourRecipe(ItemStack[] sharpeningKits)
    {
        super(
                (ResourceLocation) null,
                new ItemStack(Items.flour),
                Ingredient.fromItem(net.minecraft.init.Items.WHEAT),
                Ingredient.fromStacks(sharpeningKits)
        );
        setRegistryName(TinkersThings.MOD_ID, "flour");
    }

    @Override
    public NonNullList<ItemStack> getRemainingItems(InventoryCrafting inventory)
    {
        NonNullList<ItemStack> remaining = NonNullList.withSize(inventory.getSizeInventory(), ItemStack.EMPTY);
        for (int i = 0; i < inventory.getSizeInventory(); i++)
        {
            ItemStack stack = inventory.getStackInSlot(i);
            if (stack.isEmpty()) continue;
            // 返还磨制工具本体, 不消耗耐久。
            if (stack.getItem() == TinkerTools.sharpeningKit)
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
