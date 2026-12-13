package firok.tiths.recipe;

import firok.tiths.TinkersThings;
import firok.tiths.common.Items;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.oredict.ShapelessOreRecipe;

/** 四份任意树苗 + 剪刀, 剪刀每次合成固定消耗五点耐久。 */
@Mod.EventBusSubscriber(modid = TinkersThings.MOD_ID)
public final class TreeRootRecipe extends ShapelessOreRecipe
{
    private static final int SHEARS_DAMAGE = 5;

    @SubscribeEvent
    public static void register(RegistryEvent.Register<IRecipe> event)
    {
        event.getRegistry().register(new TreeRootRecipe());
    }

    public TreeRootRecipe()
    {
        super((ResourceLocation) null, new ItemStack(Items.treeRoot),
                "treeSapling", "treeSapling", "treeSapling", "treeSapling",
                new ItemStack(net.minecraft.init.Items.SHEARS, 1, OreDictionary.WILDCARD_VALUE));
        setRegistryName(TinkersThings.MOD_ID, "tree_root");
    }

    @Override
    public NonNullList<ItemStack> getRemainingItems(InventoryCrafting inventory)
    {
        NonNullList<ItemStack> remaining = super.getRemainingItems(inventory);
        for (int i = 0; i < inventory.getSizeInventory(); i++)
        {
            ItemStack stack = inventory.getStackInSlot(i);
            if (stack.isEmpty() || stack.getItem() != net.minecraft.init.Items.SHEARS) continue;

            // 只修改返还副本, 保留附魔和自定义 NBT, 不在配方预览时修改输入。
            ItemStack shears = stack.copy();
            shears.setCount(1);
            shears.setItemDamage(shears.getItemDamage() + SHEARS_DAMAGE);
            remaining.set(i, shears.getItemDamage() > shears.getMaxDamage() ? ItemStack.EMPTY : shears);
        }
        return remaining;
    }
}
