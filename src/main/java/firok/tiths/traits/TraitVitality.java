package firok.tiths.traits;

import firok.tiths.util.TraitLevels;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import slimeknights.tconstruct.library.traits.AbstractTraitLeveled;
import slimeknights.tconstruct.library.utils.ToolHelper;

import static firok.tiths.common.Keys.colorTraitVitality;
import static firok.tiths.common.Keys.nameTraitVitality;
import static firok.tiths.util.Predicates.canTick;

/**
 * 生命力
 */
public class TraitVitality extends AbstractTraitLeveled
{
	public static final int MAX_LEVEL = 3;
	public static final int FACTOR = 1;

	public static int repair(int level)
	{
		return TraitLevels.remapInt(level, FACTOR * level, FACTOR);
	}

	public TraitVitality(int level)
	{
		super(nameTraitVitality, level <= 1 ? "" : String.valueOf(level), colorTraitVitality, MAX_LEVEL, level);
	}

	@Override
	public void onUpdate(ItemStack tool, World world, Entity entity, int itemSlot, boolean isSelected)
	{
		if (!world.isRemote && entity instanceof EntityLivingBase && canTick(world, 20, 0) && !ToolHelper.isBroken(tool))
		{
			if (!TraitLevels.onceSlot(world, entity, itemSlot, nameTraitVitality)) return;
			if (ToolHelper.getCurrentDurability(tool) < ToolHelper.getMaxDurability(tool))
			{
				int level = TraitLevels.tool(tool, name, MAX_LEVEL);
				ToolHelper.healTool(tool, repair(level), (EntityLivingBase) entity);
			}
		}
	}
}
