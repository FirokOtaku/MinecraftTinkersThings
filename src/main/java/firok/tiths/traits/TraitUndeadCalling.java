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

import static firok.tiths.common.Keys.colorTraitUndeadCalling;
import static firok.tiths.common.Keys.nameTraitUndeadCalling;
import static firok.tiths.util.Predicates.canTrigger;

// 亡灵呼唤
public class TraitUndeadCalling extends AbstractTraitLeveled
{
	public static final int MAX_LEVEL = 3;

	public TraitUndeadCalling(int level)
	{
		super(nameTraitUndeadCalling, level <= 1 ? "" : String.valueOf(level), colorTraitUndeadCalling, MAX_LEVEL, level);
	}

	@Override
	public void afterBlockBreak(ItemStack tool, World world, IBlockState state, BlockPos pos, EntityLivingBase player, boolean wasEffective)
	{
		if (wasEffective && !world.isRemote && TraitLevels.once(world, player, nameTraitUndeadCalling + ".break"))
		{
			int level = TraitLevels.tool(tool, name, MAX_LEVEL);
			double oldRate = TraitConfigs.rate_undead_calling_break + (level - 1) * 0.03;
			double rate = TraitLevels.chance(TraitLevels.remap(level, oldRate, TraitConfigs.rate_undead_calling_break));
			if (canTrigger(world, rate))
			{
				Actions.CauseSpawningUndead(player);
			}
		}
	}

	@Override
	public void afterHit(ItemStack tool, EntityLivingBase player, EntityLivingBase target, float damageDealt, boolean wasCritical, boolean wasHit)
	{
		if (!target.isEntityAlive() && !target.getEntityWorld().isRemote && TraitLevels.once(player.world, target, nameTraitUndeadCalling + ".hit"))
		{
			int level = TraitLevels.tool(tool, name, MAX_LEVEL);
			double oldRate = TraitConfigs.rate_undead_calling_hit + (level - 1) * 0.03;
			double rate = TraitLevels.chance(TraitLevels.remap(level, oldRate, TraitConfigs.rate_undead_calling_hit));
			if (canTrigger(player.world, rate))
			{
				Actions.CauseSpawningUndead(player);
			}
		}
	}
}
