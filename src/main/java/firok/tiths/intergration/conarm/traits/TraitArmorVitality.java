package firok.tiths.intergration.conarm.traits;

import c4.conarm.common.armor.utils.ArmorHelper;
import c4.conarm.lib.traits.AbstractArmorTraitLeveled;
import firok.tiths.traits.TraitVitality;
import firok.tiths.util.TraitLevels;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import slimeknights.tconstruct.library.utils.ToolHelper;

import static firok.tiths.common.Keys.colorTraitVitality;
import static firok.tiths.common.Keys.nameTraitVitality;
import static firok.tiths.util.Predicates.canTick;

/**
 * 生命力 - 护甲
 */
public class TraitArmorVitality extends AbstractArmorTraitLeveled
{
	public TraitArmorVitality(int level)
	{
		super(nameTraitVitality, level <= 1 ? "" : String.valueOf(level), colorTraitVitality, TraitVitality.MAX_LEVEL, level);
	}

	@Override
	public void onUpdate(ItemStack tool, World world, Entity entity, int itemSlot, boolean isSelected)
	{
		if (!world.isRemote && entity instanceof EntityPlayer && canTick(world, 20, 0) && !ToolHelper.isBroken(tool))
		{
			if (!TraitLevels.onceSlot(world, entity, itemSlot, nameTraitVitality + ".armor")) return;
			if (ToolHelper.getCurrentDurability(tool) < ToolHelper.getMaxDurability(tool))
			{
				int level = TraitLevels.armor(tool, nameTraitVitality, TraitVitality.MAX_LEVEL);
				ArmorHelper.healArmor(tool, TraitVitality.FACTOR * level, (EntityPlayer) entity, 0);
			}
		}
	}
}
