package firok.tiths.traits;

import firok.tiths.util.TraitLevels;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.event.world.BlockEvent;
import slimeknights.tconstruct.library.traits.AbstractTraitLeveled;

import java.util.List;

import static firok.tiths.common.Keys.colorTraitFarmer;
import static firok.tiths.common.Keys.nameTraitFarmer;
import static firok.tiths.util.Predicates.canTrigger;
import static firok.tiths.util.Predicates.isCrops;

/**
 * 农场主
 */
public class TraitFarmer extends AbstractTraitLeveled
{
	public static final int MAX_LEVEL = 3;
	public static final double BASE_RATE = 0.4;

	public TraitFarmer(int level)
	{
		super(nameTraitFarmer, level <= 1 ? "" : String.valueOf(level), colorTraitFarmer, MAX_LEVEL, level);
	}

	public static double rate(int level)
	{
		double oldRate = BASE_RATE + (level - 1) * 0.1;
		return TraitLevels.chance(TraitLevels.remap(level, oldRate, BASE_RATE));
	}

	@Override
	public void blockHarvestDrops(ItemStack tool, BlockEvent.HarvestDropsEvent event)
	{
		World world = event.getWorld();
		EntityPlayer harvester = event.getHarvester();
		if (world.isRemote) return;
		if (harvester != null && !TraitLevels.once(world, harvester, nameTraitFarmer)) return;
		int level = TraitLevels.tool(tool, name, MAX_LEVEL);
		if (!canTrigger(world, rate(level))) return;
		List<ItemStack> drops = event.getDrops();
		IBlockState state = event.getState();
		if (isCrops(state))
		{
			for (ItemStack drop : drops)
			{
				drop.setCount(drop.getCount() * 2);
			}
		}
	}
}
