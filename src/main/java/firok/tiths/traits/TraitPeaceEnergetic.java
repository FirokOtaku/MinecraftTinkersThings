package firok.tiths.traits;

import firok.tiths.common.config.TraitConfigs;
import firok.tiths.util.TraitLevels;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import slimeknights.tconstruct.library.traits.AbstractTraitLeveled;

import static firok.tiths.common.Keys.colorTraitPeaceEnergetic;
import static firok.tiths.common.Keys.nameTraitPeaceEnergetic;
import static firok.tiths.util.Predicates.canTick;

// 平和能量
public class TraitPeaceEnergetic extends AbstractTraitLeveled
{
	public static final int MAX_LEVEL = 3;

	public TraitPeaceEnergetic(int level)
	{
		super(nameTraitPeaceEnergetic, level <= 1 ? "" : String.valueOf(level), colorTraitPeaceEnergetic, MAX_LEVEL, level);
	}

	@Override
	public void onUpdate(ItemStack tool, World world, Entity entity, int itemSlot, boolean isSelected)
	{
		if (isSelected && !world.isRemote &&
				Math.abs(entity.motionX) < 0.15 &&
				Math.abs(entity.motionY) < 0.15 &&
				Math.abs(entity.motionZ) < 0.15 &&
				canTick(world, 20, 1) && entity instanceof EntityLivingBase)
		{
			if (!TraitLevels.onceSlot(world, entity, itemSlot, nameTraitPeaceEnergetic)) return;
			int level = TraitLevels.tool(tool, name, MAX_LEVEL);
			EntityLivingBase enlb = (EntityLivingBase) entity;
			int factor = TraitConfigs.factor_peace_energetic_heal;
			enlb.heal(TraitLevels.remapInt(level, factor * level, factor));
		}
	}
}
