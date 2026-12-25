package firok.tiths.traits;

import firok.tiths.common.DamageSources;
import firok.tiths.common.config.TraitConfigs;
import firok.tiths.util.TraitLevels;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.traits.AbstractTraitLeveled;
import slimeknights.tconstruct.library.utils.ToolHelper;

import static firok.tiths.common.Keys.colorTraitSharpBlade;
import static firok.tiths.common.Keys.nameTraitSharpBlade;

// 利刃
public class TraitSharpBlade extends AbstractTraitLeveled
{
	public static final int MAX_LEVEL = 5;

	public TraitSharpBlade(int level)
	{
		super(nameTraitSharpBlade, level <= 1 ? "" : String.valueOf(level), colorTraitSharpBlade, MAX_LEVEL, level);
	}

	@Override
	public void afterHit(ItemStack tool, EntityLivingBase player, EntityLivingBase target, float damageDealt, boolean wasCritical, boolean wasHit)
	{
		super.afterHit(tool, player, target, damageDealt, wasCritical, wasHit);
		if (wasHit && damageDealt > 0 && player.isServerWorld() && target.isEntityAlive())
		{
			if (!TraitLevels.once(target.world, target, nameTraitSharpBlade)) return;
			int level = TraitLevels.tool(tool, name, MAX_LEVEL);
			double oldFactor = TraitConfigs.factor_sharp_blade + (level - 1) * TraitConfigs.factor_sharp_blade_per_level;
			double factor = TraitLevels.remap(level, oldFactor, TraitConfigs.factor_sharp_blade);
			float damage = (float) (ToolHelper.getActualAttack(tool) * factor);
			if (damage > 0)
			{
				target.hurtResistantTime = 0;
				target.attackEntityFrom(DamageSources.SharpBlade(player), damage);
			}
		}
	}
}
