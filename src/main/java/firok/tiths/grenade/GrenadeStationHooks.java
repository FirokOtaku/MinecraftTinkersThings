package firok.tiths.grenade;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraftforge.items.ItemHandlerHelper;
import slimeknights.tconstruct.library.materials.Material;
import slimeknights.tconstruct.library.modifiers.TinkerGuiException;
import slimeknights.tconstruct.library.tools.ToolCore;
import slimeknights.tconstruct.library.utils.ToolBuilder;
import slimeknights.tconstruct.tools.TinkerTools;
import slimeknights.tconstruct.tools.common.inventory.ContainerToolStation;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Called from the Tinkers station container, which runs on both logical sides. */
public final class GrenadeStationHooks
{
    private GrenadeStationHooks() {}

    public static ItemStack build(NonNullList<ItemStack> inputs, String name, Collection<ToolCore> tools, ToolCore selected)
            throws TinkerGuiException
    {
        if (!(selected instanceof FragmentationPackItem) || !tools.contains(selected))
            return ToolBuilder.tryBuildTool(inputs, name, tools);

        if (inputs.size() < 5) return ItemStack.EMPTY;
        ItemStack shell = inputs.get(0);
        if (!shell.isEmpty() && !GrenadeData.isShell(shell)) throw error("invalid_shell");
        for (int i = 1; i < 5; i++)
        {
            ItemStack shard = inputs.get(i);
            if (!shard.isEmpty() && !GrenadeData.isShard(shard)) throw error("invalid_shard");
        }
        ItemStack pack = selected.buildItemFromStacks(inputs);
        if (!pack.isEmpty() && name != null && !name.isEmpty()) pack.setStackDisplayName(name);
        return pack;
    }

    private static TinkerGuiException error(String key)
    {
        return new TinkerGuiException(new TextComponentTranslation("gui.tiths.fragmentation_pack." + key).getUnformattedText());
    }

    public static boolean isGrenadeInput(IInventory station)
    {
        ItemStack input = station.getStackInSlot(0);
        return !input.isEmpty() && input.getItem() == GrenadeContent.GRENADE;
    }

    public static ItemStack checkToolAction(IInventory station)
    {
        return isGrenadeInput(station) || station.getStackInSlot(0).getItem() instanceof FragmentationPackItem
                ? ItemStack.EMPTY : null;
    }

    public static void selectionChanged(ContainerToolStation station, ToolCore selected)
    {
        if (selected instanceof FragmentationPackItem || station.getResult().getItem() instanceof FragmentationPackItem)
            station.onCraftMatrixChanged((IInventory) station.getTile());
    }

    /** Null delegates to Tinkers. An empty stack rejects a grenade repair. */
    public static ItemStack repair(IInventory station, EntityPlayer player, boolean consume)
    {
        if (!isGrenadeInput(station)) return null;
        ItemStack grenade = station.getStackInSlot(0);
        if (!GrenadeData.isGrenade(grenade) || grenade.getCount() != 1) return ItemStack.EMPTY;
        int capacity = GrenadeData.capacity(grenade);
        if (GrenadeData.remaining(grenade) >= capacity) return ItemStack.EMPTY;

        Map<String, Integer> required = new HashMap<>();
        for (Material shard : GrenadeData.shards(grenade)) required.merge(shard.identifier, 1, Integer::sum);
        List<Integer> consumedSlots = new ArrayList<>(4);
        List<ItemStack> change = new ArrayList<>(4);
        for (int slot = 1; slot < station.getSizeInventory(); slot++)
        {
            ItemStack input = station.getStackInSlot(slot);
            if (input.isEmpty()) continue;
            boolean kit = input.getItem() == TinkerTools.sharpeningKit;
            Material material;
            if (kit) material = TinkerTools.sharpeningKit.getMaterial(input);
            else if (GrenadeData.isShard(input)) material = TinkerTools.shard.getMaterial(input);
            else return ItemStack.EMPTY;

            Integer needed = required.get(material.identifier);
            if (needed == null) return ItemStack.EMPTY;
            if (needed == 1) required.remove(material.identifier);
            else required.put(material.identifier, needed - 1);
            consumedSlots.add(slot);
            if (kit && consume && !player.world.isRemote)
            {
                // A sharpening kit is worth 2 units, a shard costs 0.5 units.
                ItemStack refund = TinkerTools.shard.getItemstackWithMaterial(material);
                refund.setCount(3);
                change.add(refund);
            }
        }
        if (!required.isEmpty() || consumedSlots.isEmpty()) return ItemStack.EMPTY;

        ItemStack result = grenade.copy();
        GrenadeData.setRemaining(result, capacity);
        if (consume)
        {
            // Tinkers calls this once from its result slot, including shift-click, then clears slot 0.
            for (int slot : consumedSlots) station.decrStackSize(slot, 1);
            for (ItemStack refund : change) ItemHandlerHelper.giveItemToPlayer(player, refund);
        }
        return result;
    }
}
