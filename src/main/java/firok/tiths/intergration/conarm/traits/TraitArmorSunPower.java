package firok.tiths.intergration.conarm.traits;

import c4.conarm.common.armor.utils.ArmorHelper;
import c4.conarm.lib.traits.AbstractArmorTraitLeveled;
import firok.tiths.common.config.TraitConfigs;
import firok.tiths.traits.TraitSunPower;
import firok.tiths.util.TraitLevels;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

import static firok.tiths.common.Keys.colorTraitSunPower;
import static firok.tiths.common.Keys.nameTraitSunPower;
import static firok.tiths.traits.TraitSunPower.checkHealSun;

/**
 * 日之力量 - 护甲
 */
public class TraitArmorSunPower extends AbstractArmorTraitLeveled
{
	public TraitArmorSunPower(int level)
	{
		super(nameTraitSunPower, level <= 1 ? "" : String.valueOf(level), colorTraitSunPower, TraitSunPower.MAX_LEVEL, level);
	}

	@Override
	public void onArmorTick(ItemStack tool, World world, EntityPlayer player)
	{
		if (checkHealSun(world))
		{
			if (!TraitLevels.onceStack(world, player, tool, nameTraitSunPower + ".armor")) return;
			int level = TraitLevels.armor(tool, nameTraitSunPower, TraitSunPower.MAX_LEVEL);
			ArmorHelper.healArmor(tool, TraitConfigs.factor_sun_power * level, player, 0);
		}
	}
}
