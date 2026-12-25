package firok.tiths.traits;

import firok.tiths.common.config.TraitConfigs;
import firok.tiths.util.Actions;
import firok.tiths.util.TraitLevels;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import slimeknights.tconstruct.library.traits.AbstractTraitLeveled;

import static firok.tiths.common.Keys.colorTraitCreaky;
import static firok.tiths.common.Keys.nameTraitCreaky;
import static firok.tiths.util.Predicates.canTrigger;

// 喀嚓
public class TraitCreaky extends AbstractTraitLeveled
{
	public static final int MAX_LEVEL = 3;

	public TraitCreaky(int level)
	{
		super(nameTraitCreaky, level <= 1 ? "" : String.valueOf(level), colorTraitCreaky, MAX_LEVEL, level);
	}

	private double rate(ItemStack tool)
	{
		int level = TraitLevels.tool(tool, name, MAX_LEVEL);
		double oldRate = TraitConfigs.rate_creaky_use + (level - 1) * 0.03;
		return TraitLevels.chance(TraitLevels.remap(level, oldRate, TraitConfigs.rate_creaky_use));
	}

	@Override
	public void afterBlockBreak(ItemStack tool, World world, IBlockState state, BlockPos pos, EntityLivingBase player, boolean wasEffective)
	{
		if (wasEffective && !world.isRemote && TraitLevels.once(world, player, nameTraitCreaky + ".break") && canTrigger(world, rate(tool)))
		{
			Actions.CauseSpawningSilverfish(player, pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, world);
		}
	}

	@Override
	public void afterHit(ItemStack tool, EntityLivingBase player, EntityLivingBase target, float damageDealt, boolean wasCritical, boolean wasHit)
	{
		if (!target.isEntityAlive() && !target.getEntityWorld().isRemote && TraitLevels.once(player.world, target, nameTraitCreaky + ".hit") && canTrigger(player.world, rate(tool)))
		{
			Actions.CauseSpawningSilverfish(player, target.posX, target.posY, target.posZ, target.world);
		}
	}

}
