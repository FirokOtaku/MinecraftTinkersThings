package firok.tiths.common;

import firok.tiths.TinkersThings;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import slimeknights.tconstruct.shared.TinkerCommons;
import slimeknights.tconstruct.tools.common.inventory.ContainerToolStation;
import slimeknights.tconstruct.tools.common.inventory.SlotToolStationOut;
import slimeknights.tconstruct.tools.common.tileentity.TileToolStation;

import static net.minecraft.init.Items.BEEF;
import static net.minecraft.init.Items.BONE;
import static net.minecraft.init.Items.CHICKEN;
import static net.minecraft.init.Items.MUTTON;
import static net.minecraft.init.Items.PORKCHOP;

/**
 * 工具装配台 / 工具锻造台没有自定义产物注册接口。
 * 修复页的 6 个输入格是中间 1 格加周围 5 格，且不限制物品。
 * 这里在玩家每 tick 把匹配的无序组合写进输出格，并在取出产物时扣掉原料。
 */
@Mod.EventBusSubscriber(modid = TinkersThings.MOD_ID)
public final class FleshToolStationCrafting
{
    private FleshToolStationCrafting() {}

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event)
    {
        if (event.phase != TickEvent.Phase.END) return;
        EntityPlayer player = event.player;
        if (!(player.openContainer instanceof ContainerToolStation)) return;

        ContainerToolStation container = (ContainerToolStation) player.openContainer;
        IInventory inputs = container.getTile();
        if (!(inputs instanceof TileToolStation)) return;

        Slot output = findOutputSlot(container);
        if (output == null) return;

        boolean matches = matchesRecipe(inputs);
        ItemStack current = output.getStack();
        if (matches)
        {
            if (current.isEmpty())
            {
                output.putStack(new ItemStack(Items.flesh));
            }
        }
        else if (!current.isEmpty() && current.getItem() == Items.flesh)
        {
            output.putStack(ItemStack.EMPTY);
        }
    }

    @SubscribeEvent
    public static void onItemCrafted(PlayerEvent.ItemCraftedEvent event)
    {
        if (event.player.world.isRemote) return;
        if (event.crafting.isEmpty() || event.crafting.getItem() != Items.flesh) return;
        if (!(event.craftMatrix instanceof TileToolStation)) return;
        if (!matchesRecipe(event.craftMatrix)) return;
        consumeRecipe(event.craftMatrix);
    }

    private static Slot findOutputSlot(ContainerToolStation container)
    {
        for (Slot slot : container.inventorySlots)
        {
            if (slot instanceof SlotToolStationOut) return slot;
        }
        return null;
    }

    private static boolean matchesRecipe(IInventory inputs)
    {
        boolean[] found = new boolean[6];
        int size = Math.min(6, inputs.getSizeInventory());
        for (int i = 0; i < size; i++)
        {
            ItemStack stack = inputs.getStackInSlot(i);
            if (stack.isEmpty()) continue;
            int index = ingredientIndex(stack);
            if (index < 0 || found[index]) return false;
            found[index] = true;
        }
        for (boolean ingredient : found)
        {
            if (!ingredient) return false;
        }
        return true;
    }

    private static void consumeRecipe(IInventory inputs)
    {
        boolean[] consumed = new boolean[6];
        int size = Math.min(6, inputs.getSizeInventory());
        for (int i = 0; i < size; i++)
        {
            ItemStack stack = inputs.getStackInSlot(i);
            if (stack.isEmpty()) continue;
            int index = ingredientIndex(stack);
            if (index < 0 || consumed[index]) continue;
            inputs.decrStackSize(i, 1);
            consumed[index] = true;
        }
        inputs.markDirty();
    }

    private static int ingredientIndex(ItemStack stack)
    {
        if (sameItem(stack, TinkerCommons.matSlimeBallBlood)) return 0;
        if (isVanilla(stack, BEEF)) return 1;
        if (isVanilla(stack, PORKCHOP)) return 2;
        if (isVanilla(stack, CHICKEN)) return 3;
        if (isVanilla(stack, MUTTON)) return 4;
        if (isVanilla(stack, BONE)) return 5;
        return -1;
    }

    private static boolean isVanilla(ItemStack stack, Item item)
    {
        return stack.getItem() == item && stack.getMetadata() == 0;
    }

    private static boolean sameItem(ItemStack stack, ItemStack other)
    {
        return !other.isEmpty()
                && stack.getItem() == other.getItem()
                && stack.getMetadata() == other.getMetadata();
    }
}
