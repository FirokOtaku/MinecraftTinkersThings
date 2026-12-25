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

import static firok.tiths.common.Keys.colorTraitDecoying;
import static firok.tiths.common.Keys.nameTraitDecoying;
import static firok.tiths.util.Predicates.canTrigger;

// 诱食
public class TraitDecoying extends AbstractTraitLeveled
{
	public static final int MAX_LEVEL = 3;

	public TraitDecoying(int level)
	{
		super(nameTraitDecoying, level <= 1 ? "" : String.valueOf(level), colorTraitDecoying, MAX_LEVEL, level);
	}

	private double rate(ItemStack tool)
	{
		int level = TraitLevels.tool(tool, name, MAX_LEVEL);
		double oldRate = TraitConfigs.rate_decoying_use + (level - 1) * 0.03;
		return TraitLevels.chance(TraitLevels.remap(level, oldRate, TraitConfigs.rate_decoying_use));
	}

	@Override
	public void afterBlockBreak(ItemStack tool, World world, IBlockState state, BlockPos pos, EntityLivingBase player, boolean wasEffective)
	{
		if (!world.isRemote && TraitLevels.once(world, player, nameTraitDecoying + ".break") && canTrigger(world, rate(tool)))
		{
			Actions.CauseSpawningPassives(player);
		}
	}

	@Override
	public void afterHit(ItemStack tool, EntityLivingBase player, EntityLivingBase target, float damageDealt, boolean wasCritical, boolean wasHit)
	{
		if (!target.getEntityWorld().isRemote && TraitLevels.once(player.world, target, nameTraitDecoying + ".hit") && canTrigger(player.world, rate(tool)))
		{
			Actions.CauseSpawningPassives(player);
		}
	}

}
