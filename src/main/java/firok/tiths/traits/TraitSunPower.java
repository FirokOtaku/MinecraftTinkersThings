package firok.tiths.traits;

import firok.tiths.common.config.TraitConfigs;
import firok.tiths.util.TraitLevels;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import slimeknights.tconstruct.library.traits.AbstractTraitLeveled;
import slimeknights.tconstruct.library.utils.ToolHelper;

import static firok.tiths.common.Keys.colorTraitSunPower;
import static firok.tiths.common.Keys.nameTraitSunPower;
import static firok.tiths.util.Predicates.canTick;

// 日之力量
public class TraitSunPower extends AbstractTraitLeveled
{
	public static final int MAX_LEVEL = 3;

	public TraitSunPower(int level)
	{
		super(nameTraitSunPower, level <= 1 ? "" : String.valueOf(level), colorTraitSunPower, MAX_LEVEL, level);
	}

	public static boolean checkHealSun(World world)
	{
		return canTick(world, 100, 2) && world.isDaytime();
	}

	public static int healAmount(int level)
	{
		int factor = TraitConfigs.factor_sun_power;
		return TraitLevels.remapInt(level, factor * level, factor);
	}

	@Override
	public void onUpdate(ItemStack tool, World world, Entity entity, int itemSlot, boolean isSelected)
	{
		if (!world.isRemote && entity instanceof EntityLivingBase && checkHealSun(world))
		{
			if (!TraitLevels.onceSlot(world, entity, itemSlot, nameTraitSunPower)) return;
			int level = TraitLevels.tool(tool, name, MAX_LEVEL);
			ToolHelper.healTool(tool, healAmount(level), (EntityLivingBase) entity);
		}
	}
}
