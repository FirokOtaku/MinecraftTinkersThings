package firok.tiths.recipe;

import firok.tiths.common.tool.GrenadeData;
import net.minecraft.init.Items;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.world.World;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

/** One item from each occupied grid slot, with no fixed pattern. */
@Mod.EventBusSubscriber(modid = "tiths")
public final class GrenadeAssemblyRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    @SubscribeEvent
    public static void register(RegistryEvent.Register<IRecipe> event)
    {
        event.getRegistry().register(new GrenadeAssemblyRecipe());
    }

    public GrenadeAssemblyRecipe()
    {
        setRegistryName("tiths", "grenade");
    }

    @Override
    public boolean matches(InventoryCrafting inventory, World world)
    {
        return !getCraftingResult(inventory).isEmpty();
    }

    @Override
    public ItemStack getCraftingResult(InventoryCrafting inventory)
    {
        ItemStack pack = ItemStack.EMPTY;
        int powder = 0;
        int string = 0;
        for (int i = 0; i < inventory.getSizeInventory(); i++)
        {
            ItemStack stack = inventory.getStackInSlot(i);
            if (stack.isEmpty()) continue;
            if (GrenadeData.isPack(stack) && pack.isEmpty()) pack = stack;
            else if (stack.getItem() == Items.GUNPOWDER && powder < 5) powder++;
            else if (stack.getItem() == Items.STRING && string < 3) string++;
            else return ItemStack.EMPTY;
        }
        if (pack.isEmpty() || powder == 0 || string == 0) return ItemStack.EMPTY;
        return GrenadeData.createGrenade(pack, powder, string);
    }

    @Override
    public boolean canFit(int width, int height)
    {
        return width * height >= 3;
    }

    @Override
    public ItemStack getRecipeOutput()
    {
        // Material NBT and charge vary with every arrangement.
        return ItemStack.EMPTY;
    }

    @Override
    public boolean isDynamic()
    {
        return true;
    }
}
