package firok.tiths.traits;

import firok.tiths.common.DamageSources;
import firok.tiths.common.config.TraitConfigs;
import firok.tiths.util.TraitLevels;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.traits.AbstractTraitLeveled;

import static firok.tiths.common.Keys.colorTraitDragonKiller;
import static firok.tiths.common.Keys.nameTraitDragonKiller;

// 屠龙者
public class TraitDragonKiller extends AbstractTraitLeveled
{
	public static final int MAX_LEVEL = 5;

	public TraitDragonKiller()
	{
		this(1);
	}

	public TraitDragonKiller(int level)
	{
		super(nameTraitDragonKiller, level <= 1 ? "" : String.valueOf(level), colorTraitDragonKiller, MAX_LEVEL, level);
	}

	@Override
	public void afterHit(ItemStack tool, EntityLivingBase player, EntityLivingBase target, float damageDealt, boolean wasCritical, boolean wasHit)
	{
		if (wasHit && !target.world.isRemote && damageDealt > 0)
		{
			if (!TraitLevels.once(target.world, target, nameTraitDragonKiller)) return;
			String nameEntity = target.getName().toLowerCase();
			if (nameEntity.contains("dragon"))
			{
				int level = TraitLevels.tool(tool, name, MAX_LEVEL);
				target.hurtResistantTime = 0;
				target.attackEntityFrom(DamageSources.DragonKiller(player), (float) (TraitConfigs.factor_dragon_killer_damage_base * level + damageDealt * TraitConfigs.factor_dragon_killer_damage_percent));
			}
		}
	}
}
