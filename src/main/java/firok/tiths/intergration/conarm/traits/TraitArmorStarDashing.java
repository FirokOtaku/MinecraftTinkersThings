package firok.tiths.intergration.conarm.traits;

import c4.conarm.lib.traits.AbstractArmorTraitLeveled;
import firok.tiths.common.config.TraitConfigs;
import firok.tiths.traits.TraitStarDashing;
import firok.tiths.util.Actions;
import firok.tiths.util.TraitLevels;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraftforge.event.entity.living.LivingHurtEvent;

import static firok.tiths.common.Keys.colorTraitStarDashing;
import static firok.tiths.common.Keys.nameTraitStarDashing;

/**
 * 星绽 - 护甲
 */
public class TraitArmorStarDashing extends AbstractArmorTraitLeveled
{
	public TraitArmorStarDashing(int level)
	{
		super(nameTraitStarDashing, level <= 1 ? "" : String.valueOf(level), colorTraitStarDashing, TraitStarDashing.MAX_LEVEL, level);
	}

	@Override
	public float onHurt(ItemStack armor, EntityPlayer player, DamageSource source, float damage, float newDamage, LivingHurtEvent evt)
	{
		if (player.isServerWorld())
		{
			if (!TraitLevels.onceStack(player.world, player, armor, nameTraitStarDashing + ".armor_hurt"))
			{
				return newDamage;
			}
			int level = TraitLevels.armor(armor, nameTraitStarDashing, TraitStarDashing.MAX_LEVEL);
			Actions.CauseStarDashing(player.world, player.posX, player.posY, player.posZ,
					TraitStarDashing.amount(level),
					TraitStarDashing.speed(level),
					(float) (0.4 * TraitConfigs.factor_star_dashing_damage),
					player);
		}
		return newDamage;
	}
}
