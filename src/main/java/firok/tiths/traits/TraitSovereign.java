package firok.tiths.traits;

import firok.tiths.util.Actions;
import firok.tiths.util.TraitLevels;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.traits.AbstractTraitLeveled;

import static firok.tiths.common.Keys.colorTraitSovereign;
import static firok.tiths.common.Keys.nameTraitSovereign;
import static firok.tiths.util.Predicates.canTrigger;

// 君临
public class TraitSovereign extends AbstractTraitLeveled
{
	public static final int MAX_LEVEL = 3;
	public static final double BASE_RATE = 0.2;

	public TraitSovereign(int level)
	{
		super(nameTraitSovereign, level <= 1 ? "" : String.valueOf(level), colorTraitSovereign, MAX_LEVEL, level);
	}

	@Override
	public void onHit(ItemStack tool, EntityLivingBase player, EntityLivingBase target, float damage, boolean isCritical)
	{
		if (!target.world.isRemote)
		{
			if (!TraitLevels.once(target.world, target, nameTraitSovereign)) return;
			int level = TraitLevels.tool(tool, name, MAX_LEVEL);
			double rate = TraitLevels.chance(BASE_RATE + (level - 1) * 0.40);
			if (canTrigger(target.world, rate))
			{
				Actions.CauseTargetFear(target, EntityPlayer.class, 100);
			}
		}
	}
}
