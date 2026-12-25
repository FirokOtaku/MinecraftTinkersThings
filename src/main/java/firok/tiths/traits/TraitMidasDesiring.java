package firok.tiths.traits;

import firok.tiths.TinkersThings;
import firok.tiths.util.TraitLevels;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraftforge.event.world.BlockEvent;
import slimeknights.tconstruct.library.traits.AbstractTraitLeveled;

import java.util.ListIterator;

import static firok.tiths.common.Keys.colorTraitMidasDesiring;
import static firok.tiths.common.Keys.nameTraitMidasDesiring;
import static firok.tiths.util.Predicates.canTick;
import static firok.tiths.util.Predicates.canTrigger;

// 迈达斯之欲
public class TraitMidasDesiring extends AbstractTraitLeveled
{
	public static final String NBTKey = TinkersThings.MOD_ID + '_' + nameTraitMidasDesiring;
	public static final int MAX_LEVEL = 3;
	public static final double BASE_RATE = 0.04;

	public TraitMidasDesiring(int level)
	{
		super(nameTraitMidasDesiring, level <= 1 ? "" : String.valueOf(level), colorTraitMidasDesiring, MAX_LEVEL, level);
	}

	public static double rate(int level)
	{
		double oldRate = BASE_RATE + (level - 1) * 0.02;
		return TraitLevels.chance(TraitLevels.remap(level, oldRate, BASE_RATE));
	}

	@Override
	public void blockHarvestDrops(ItemStack tool, BlockEvent.HarvestDropsEvent event)
	{
		if (!event.getHarvester().world.isRemote)
		{
			if (!TraitLevels.once(event.getWorld(), event.getHarvester(), nameTraitMidasDesiring + ".harvest")) return;
			int level = TraitLevels.tool(tool, name, MAX_LEVEL);
			double convertRate = rate(level);
			ListIterator<ItemStack> iter = event.getDrops().listIterator();

			while (iter.hasNext())
			{
				ItemStack stackOriginal = iter.next();
				if (stackOriginal.getItem() == Item.getItemFromBlock(Blocks.GOLD_ORE))
				{
					iter.set(new ItemStack(Items.GOLD_INGOT, stackOriginal.getCount() * 2));
				}
				else if (canTrigger(event.getWorld(), convertRate))
				{
					iter.set(new ItemStack(Items.GOLD_INGOT, stackOriginal.getCount()));
				}
			}
		}
	}

	@Override
	public void onUpdate(ItemStack tool, World world, Entity entity, int itemSlot, boolean isSelected)
	{
		if (!world.isRemote && isSelected && entity instanceof EntityPlayer && canTick(world, 160, 5))
		{
			if (!TraitLevels.onceSlot(world, entity, itemSlot, nameTraitMidasDesiring + ".eat")) return;
			NBTTagCompound nbt = tool.getTagCompound();
			if (nbt == null) nbt = new NBTTagCompound();

			int lastPoint = nbt.hasKey(NBTKey) ? nbt.getInteger(NBTKey) : 0;
			if (lastPoint <= 0)
			{
				EntityPlayer player = (EntityPlayer) entity;
				InventoryPlayer inv = player.inventory;
				// 在背包里找金锭 // todo 以后可能改成吃各种金制物品
				FIND_GOLD_INGOT_TO_REMOVE:
				for (int slot = 0; slot < inv.getSizeInventory(); slot++)
				{
					ItemStack stack = inv.getStackInSlot(slot);
					Item item = stack.getItem();
					if (item == Items.GOLD_INGOT)
					{
						int count = stack.getCount();

						if (count > 1) stack.setCount(count - 1);
						else inv.removeStackFromSlot(slot);

						lastPoint = 7; // 如果找不到的话就一直找

						break FIND_GOLD_INGOT_TO_REMOVE;
					}
				}
			}
			else // lastPoint > 0
			{
				lastPoint--;
			}
			nbt.setInteger(NBTKey, lastPoint);

			tool.setTagCompound(nbt);
		}
	}
}
