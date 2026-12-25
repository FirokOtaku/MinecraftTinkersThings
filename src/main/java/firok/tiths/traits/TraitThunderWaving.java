package firok.tiths.traits;

import firok.tiths.common.DamageSources;
import firok.tiths.common.config.TraitConfigs;
import firok.tiths.util.EntityFinders;
import firok.tiths.util.TraitLevels;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.util.SoundCategory;
import net.minecraft.world.World;
import slimeknights.tconstruct.library.traits.AbstractTraitLeveled;

import java.util.List;

import static firok.tiths.common.Keys.colorTraitThunderWaving;
import static firok.tiths.common.Keys.nameTraitThunderWaving;
import static firok.tiths.util.Predicates.canTrigger;
import static firok.tiths.util.Selectors.mobAlive;

// 雷鸣波动
public class TraitThunderWaving extends AbstractTraitLeveled
{
	public static final int MAX_LEVEL = 3;

	public TraitThunderWaving(int level)
	{
		super(nameTraitThunderWaving, level <= 1 ? "" : String.valueOf(level), colorTraitThunderWaving, MAX_LEVEL, level);
	}

	@Override
	public void afterHit(ItemStack tool, EntityLivingBase player, EntityLivingBase target, float damageDealt, boolean wasCritical, boolean wasHit)
	{
		World world = target.world;
		if (!wasHit) return;
		if (!TraitLevels.once(world, target, nameTraitThunderWaving)) return;

		int level = TraitLevels.tool(tool, name, MAX_LEVEL);

		if (target.isEntityAlive())
		{
			target.hurtResistantTime = 0;
			target.attackEntityFrom(DamageSources.Thundering(player), (float) TraitLevels.remap(level, 3.0 * level, 3.0));
		}

		if (canTrigger(world, TraitConfigs.rate_thunder_waving))
		{
			if (!world.isRemote)
			{
				world.playSound(null, player.posX, player.posY, player.posZ, SoundEvents.ENTITY_LIGHTNING_THUNDER, SoundCategory.PLAYERS, 0.8f, 1.1f);
			}
			List<Entity> entities = EntityFinders.Nearby(player, 5, mobAlive);
			final double px = player.posX, pz = player.posZ;
			final double knockScale = TraitLevels.remap(level, level, 1.0);
			final double clamp = TraitLevels.remap(level, 0.5 * level, 0.5);
			for (Entity en : entities)
			{
				final double mx = en.posX, mz = en.posZ;
				final double ox = (mx - px) / 4.0 * knockScale, oz = (mz - pz) / 4.0 * knockScale;

				final double vx = ox > clamp ? clamp : ox < -clamp ? -clamp : ox;
				final double vz = oz > clamp ? clamp : oz < -clamp ? -clamp : oz;

				en.addVelocity(vx, 0.1 * knockScale, vz);

				en.hurtResistantTime = 0;
				double oldSplash = TraitConfigs.factor_thunder_waving_damage * level;
				en.attackEntityFrom(DamageSources.Thundering(player), (float) TraitLevels.remap(level, oldSplash, TraitConfigs.factor_thunder_waving_damage));
			}
		}
	}
}
