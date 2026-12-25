package firok.tiths.intergration.conarm.traits;

import c4.conarm.common.armor.utils.ArmorHelper;
import c4.conarm.lib.traits.AbstractArmorTraitLeveled;
import firok.tiths.common.config.TraitConfigs;
import firok.tiths.traits.TraitMoonPower;
import firok.tiths.util.TraitLevels;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

import static firok.tiths.common.Keys.colorTraitMoonPower;
import static firok.tiths.common.Keys.nameTraitMoonPower;
import static firok.tiths.traits.TraitMoonPower.checkHealMoon;

/**
 * 月之力量
 */
public class TraitArmorMoonPower extends AbstractArmorTraitLeveled
{
	public TraitArmorMoonPower(int level)
	{
		super(nameTraitMoonPower, level <= 1 ? "" : String.valueOf(level), colorTraitMoonPower, TraitMoonPower.MAX_LEVEL, level);
	}

	@Override
	public void onArmorTick(ItemStack tool, World world, EntityPlayer player)
	{
		if (checkHealMoon(world))
		{
			if (!TraitLevels.onceStack(world, player, tool, nameTraitMoonPower + ".armor")) return;
			int level = TraitLevels.armor(tool, nameTraitMoonPower, TraitMoonPower.MAX_LEVEL);
			ArmorHelper.healArmor(tool, TraitConfigs.factor_moon_power * level, player, 0);
		}
	}
}
