package firok.tiths.recipe;

import firok.tiths.TinkersThings;
import firok.tiths.common.Items;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.oredict.ShapelessOreRecipe;

/**
 * 不满耐久的激流手杖 + 激流水晶 -> 满耐久的激流手杖。
 * 满耐久的手杖不参与这个合成。
 */
public final class TorrentialStaffRepairRecipe extends ShapelessOreRecipe
{
    public static void register()
    {
        ForgeRegistries.RECIPES.register(new TorrentialStaffRepairRecipe());
    }

    private TorrentialStaffRepairRecipe()
    {
        super(
                (ResourceLocation) null,
                new ItemStack(Items.torrentialThruster),
                Ingredient.fromItem(Items.torrentialThruster),
                Ingredient.fromItem(Items.torrentialCrystal)
        );
        setRegistryName(TinkersThings.MOD_ID, "torrential_staff_repair");
    }

    @Override
    public boolean matches(InventoryCrafting inventory, net.minecraft.world.World world)
    {
        ItemStack staff = ItemStack.EMPTY;
        boolean crystal = false;
        int filled = 0;
        for (int i = 0; i < inventory.getSizeInventory(); i++)
        {
            ItemStack stack = inventory.getStackInSlot(i);
            if (stack.isEmpty()) continue;
            filled++;
            if (stack.getItem() == Items.torrentialThruster)
            {
                if (!staff.isEmpty()) return false;
                staff = stack;
            }
            else if (stack.getItem() == Items.torrentialCrystal)
            {
                if (crystal) return false;
                crystal = true;
            }
            else
            {
                return false;
            }
        }
        return filled == 2 && crystal && !staff.isEmpty() && staff.getItemDamage() > 0;
    }

    @Override
    public ItemStack getCraftingResult(InventoryCrafting inventory)
    {
        for (int i = 0; i < inventory.getSizeInventory(); i++)
        {
            ItemStack stack = inventory.getStackInSlot(i);
            if (!stack.isEmpty() && stack.getItem() == Items.torrentialThruster)
            {
                ItemStack result = stack.copy();
                result.setCount(1);
                result.setItemDamage(0);
                return result;
            }
        }
        return ItemStack.EMPTY;
    }
}
