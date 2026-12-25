package firok.tiths.traits;

import firok.tiths.common.config.TraitConfigs;
import firok.tiths.util.TraitLevels;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.traits.AbstractTraitLeveled;

import static firok.tiths.common.Keys.colorTraitChamping;
import static firok.tiths.common.Keys.nameTraitChamping;
import static firok.tiths.util.Predicates.canTrigger;

// 强袭
public class TraitChamping extends AbstractTraitLeveled
{
	public static final int MAX_LEVEL = 5;

	public TraitChamping(int level)
	{
		super(nameTraitChamping, colorTraitChamping, MAX_LEVEL, level);
	}

	@Override
	public boolean isCriticalHit(ItemStack tool, EntityLivingBase player, EntityLivingBase target)
	{
		if (!TraitLevels.once(player.world, player, nameTraitChamping + ".crit"))
		{
			return false;
		}
		int level = TraitLevels.tool(tool, name, MAX_LEVEL);
		double oldChance = TraitConfigs.factor_champing_crit_chance * level;
		double chance = TraitLevels.chance(TraitLevels.remap(level, oldChance, TraitConfigs.factor_champing_crit_chance));
		return canTrigger(player.world, chance);
	}

	@Override
	public float damage(ItemStack tool, EntityLivingBase player, EntityLivingBase target, float damage, float newDamage, boolean isCritical)
	{
		if (!isCritical) return newDamage;
		if (!TraitLevels.once(player.world, player, nameTraitChamping + ".damage"))
		{
			return newDamage;
		}
		int level = TraitLevels.tool(tool, name, MAX_LEVEL);
		double oldBonus = TraitConfigs.factor_champing_crit_bonus * level;
		double bonus = TraitLevels.remap(level, oldBonus, TraitConfigs.factor_champing_crit_bonus);
		return (float) (newDamage + damage * bonus);
	}
}
