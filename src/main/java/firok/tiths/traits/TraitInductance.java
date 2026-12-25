package firok.tiths.traits;

import firok.tiths.common.config.TraitConfigs;
import firok.tiths.util.TraitLevels;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.traits.AbstractTraitLeveled;

import static firok.tiths.common.Keys.colorTraitInductance;
import static firok.tiths.common.Keys.nameTraitInductance;

/**
 * 电感
 */
public class TraitInductance extends AbstractTraitLeveled
{
	public static final int MAX_LEVEL = 3;

	public TraitInductance(int level)
	{
		super(nameTraitInductance, level <= 1 ? "" : String.valueOf(level), colorTraitInductance, MAX_LEVEL, level);
	}

	@Override
	public float damage(ItemStack tool, EntityLivingBase player, EntityLivingBase target, float damage, float newDamage, boolean isCritical)
	{
		if (!player.world.isThundering()) return newDamage;
		if (!TraitLevels.once(player.world, player, nameTraitInductance)) return newDamage;
		int level = TraitLevels.tool(tool, name, MAX_LEVEL);
		double oldBonus = TraitConfigs.damage_inductance + (level - 1) * TraitConfigs.damage_inductance_per_level;
		double bonus = TraitLevels.remap(level, oldBonus, TraitConfigs.damage_inductance);
		return (float) (newDamage + bonus);
	}
}
