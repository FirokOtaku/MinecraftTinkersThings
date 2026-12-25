package firok.tiths.intergration.conarm.traits;

import c4.conarm.lib.traits.AbstractArmorTraitLeveled;
import firok.tiths.util.TraitLevels;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.living.LivingFallEvent;

import static firok.tiths.common.Keys.colorTraitLifting;
import static firok.tiths.common.Keys.nameTraitLifting;

/**
 * 扬升 - 护甲
 */
public class TraitArmorLifting extends AbstractArmorTraitLeveled
{
	public static final int MAX_LEVEL = 3;

	public TraitArmorLifting(int level)
	{
		super(nameTraitLifting, level <= 1 ? "" : String.valueOf(level), colorTraitLifting, MAX_LEVEL, level);
	}

	@Override
	public void onArmorTick(ItemStack tool, World world, EntityPlayer player)
	{
		if (!TraitLevels.onceStack(world, player, tool, nameTraitLifting + ".tick")) return;
		if (!player.isSneaking() && player.motionY < 0)
		{
			int level = TraitLevels.armor(tool, nameTraitLifting, MAX_LEVEL);
			// 减速量按相对 1.0 的超额计算：旧 1 级保留 0.75，减速 0.25。
			double oldRetain = 0.75 * Math.pow(0.95, level - 1);
			double oldPenalty = 1.0 - oldRetain;
			double penalty = TraitLevels.remap(level, oldPenalty, 0.25);
			player.motionY *= (float) (1.0 - penalty);
		}
	}

	@Override
	public void onFalling(ItemStack armor, EntityPlayer player, LivingFallEvent evt)
	{
		if (!TraitLevels.onceStack(player.world, player, armor, nameTraitLifting + ".fall")) return;
		evt.setDamageMultiplier(evt.getDamageMultiplier() * 0.5f);
	}
}
