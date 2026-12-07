package firok.tiths.traits;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import slimeknights.tconstruct.library.traits.AbstractTrait;
import slimeknights.tconstruct.library.utils.ToolHelper;

import static firok.tiths.common.Keys.colorTraitVitality;
import static firok.tiths.common.Keys.nameTraitVitality;
import static firok.tiths.util.Predicates.canTick;

/**
 * 生命力
 */
public class TraitVitality extends AbstractTrait
{
    public TraitVitality()
    {
        super(nameTraitVitality, colorTraitVitality);
    }

    @Override
    public void onUpdate(ItemStack tool, World world, Entity entity, int itemSlot, boolean isSelected)
    {
        if (!world.isRemote && entity instanceof EntityLivingBase && canTick(world, 20, 0) && !ToolHelper.isBroken(tool))
        {
            if (ToolHelper.getCurrentDurability(tool) < ToolHelper.getMaxDurability(tool))
            {
                ToolHelper.healTool(tool, 1, (EntityLivingBase) entity);
            }
        }
    }
}
