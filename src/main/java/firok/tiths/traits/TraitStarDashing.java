package firok.tiths.traits;

import firok.tiths.common.config.TraitConfigs;
import firok.tiths.util.Actions;
import firok.tiths.util.TraitLevels;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.traits.AbstractTraitLeveled;

import static firok.tiths.common.Keys.colorTraitStarDashing;
import static firok.tiths.common.Keys.nameTraitStarDashing;

// 星绽
public class TraitStarDashing extends AbstractTraitLeveled
{
	public static final int MAX_LEVEL = 3;

	public TraitStarDashing(int level)
	{
		super(nameTraitStarDashing, level <= 1 ? "" : String.valueOf(level), colorTraitStarDashing, MAX_LEVEL, level);
	}

	public static int amount(int level)
	{
		return TraitConfigs.factor_star_dashing_amount + (level - 1) * 4;
	}

	public static float speed(int level)
	{
		return (float) (TraitConfigs.factor_star_dashing_speed * (1.0 + 0.5 * (level - 1)));
	}

	@Override
	public void onHit(ItemStack tool, EntityLivingBase player, EntityLivingBase target, float damage, boolean isCritical)
	{
		super.onHit(tool, player, target, damage, isCritical);

		if (player.isServerWorld())
		{
			if (!TraitLevels.once(player.world, player, nameTraitStarDashing + ".hit")) return;
			int level = TraitLevels.tool(tool, name, MAX_LEVEL);
			Actions.CauseStarDashing(player.world, player.posX, player.posY, player.posZ,
					amount(level),
					speed(level),
					(float) TraitConfigs.factor_star_dashing_damage,
					player);
		}
	}
}
