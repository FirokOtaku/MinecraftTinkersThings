package firok.tiths.recipe;

import firok.tiths.TinkersThings;
import net.minecraft.block.Block;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.oredict.ShapelessOreRecipe;
import slimeknights.tconstruct.tools.melee.item.Rapier;

/**
 * 蛋糕物品 + 任意匠魂西洋剑 -> 7 个蛋糕片。西洋剑完整返还，不消耗耐久。
 */
public final class CakeSliceRecipe extends ShapelessOreRecipe
{
    private final Item cakeItem;
    private final Item sliceItem;

    private CakeSliceRecipe(String name, Item cakeItem, Item sliceItem)
    {
        super((ResourceLocation) null, new ItemStack(sliceItem, 7), cakeItem, new IngredientRapier());
        this.cakeItem = cakeItem;
        this.sliceItem = sliceItem;
        setRegistryName(TinkersThings.MOD_ID, name);
    }

    public static void register(String name, Block cakeBlock, Item sliceItem)
    {
        register(name, Item.getItemFromBlock(cakeBlock), sliceItem);
    }

    public static void register(String name, Item cakeItem, Item sliceItem)
    {
        ForgeRegistries.RECIPES.register(new CakeSliceRecipe(name, cakeItem, sliceItem));
    }

    @Override
    public boolean matches(InventoryCrafting inventory, net.minecraft.world.World world)
    {
        boolean cake = false;
        boolean rapier = false;
        int filled = 0;
        for (int i = 0; i < inventory.getSizeInventory(); i++)
        {
            ItemStack stack = inventory.getStackInSlot(i);
            if (stack.isEmpty()) continue;
            filled++;
            if (stack.getItem() == cakeItem) cake = true;
            else if (stack.getItem() instanceof Rapier) rapier = true;
            else return false;
        }
        return filled == 2 && cake && rapier;
    }

    @Override
    public NonNullList<ItemStack> getRemainingItems(InventoryCrafting inventory)
    {
        NonNullList<ItemStack> remaining = NonNullList.withSize(inventory.getSizeInventory(), ItemStack.EMPTY);
        for (int i = 0; i < inventory.getSizeInventory(); i++)
        {
            ItemStack stack = inventory.getStackInSlot(i);
            if (!stack.isEmpty() && stack.getItem() instanceof Rapier)
            {
                ItemStack copy = stack.copy();
                copy.setCount(1);
                remaining.set(i, copy);
            }
        }
        return remaining;
    }

    /** 占位原料，实际匹配由 {@link #matches} 按 Rapier 类型判断。 */
    private static final class IngredientRapier extends net.minecraft.item.crafting.Ingredient
    {
        private IngredientRapier()
        {
            super(ItemStack.EMPTY);
        }

        @Override
        public boolean apply(ItemStack stack)
        {
            return stack != null && !stack.isEmpty() && stack.getItem() instanceof Rapier;
        }
    }
}
