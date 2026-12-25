package firok.tiths.traits;

import firok.tiths.common.config.TraitConfigs;
import firok.tiths.util.TraitLevels;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import slimeknights.tconstruct.library.traits.AbstractTraitLeveled;
import slimeknights.tconstruct.library.utils.ToolHelper;

import static firok.tiths.common.Keys.colorTraitMoonPower;
import static firok.tiths.common.Keys.nameTraitMoonPower;
import static firok.tiths.util.Predicates.canTick;

// 月之力量
public class TraitMoonPower extends AbstractTraitLeveled
{
	public static final int MAX_LEVEL = 3;

	public TraitMoonPower(int level)
	{
		super(nameTraitMoonPower, level <= 1 ? "" : String.valueOf(level), colorTraitMoonPower, MAX_LEVEL, level);
	}

	public static boolean checkHealMoon(World world)
	{
		return canTick(world, 100, 2) && !world.isDaytime();
	}

	public static int healAmount(int level)
	{
		int factor = TraitConfigs.factor_moon_power;
		return TraitLevels.remapInt(level, factor * level, factor);
	}

	@Override
	public void onUpdate(ItemStack tool, World world, Entity entity, int itemSlot, boolean isSelected)
	{
		if (!world.isRemote && entity instanceof EntityLivingBase && checkHealMoon(world))
		{
			if (!TraitLevels.onceSlot(world, entity, itemSlot, nameTraitMoonPower)) return;
			int level = TraitLevels.tool(tool, name, MAX_LEVEL);
			ToolHelper.healTool(tool, healAmount(level), (EntityLivingBase) entity);
		}
	}
}
