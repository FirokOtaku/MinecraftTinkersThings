package firok.tiths.intergration.conarm.traits;

import c4.conarm.common.armor.utils.ArmorHelper;
import c4.conarm.lib.traits.AbstractArmorTrait;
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
public class TraitArmorVitality extends AbstractArmorTrait
{
    public TraitArmorVitality()
    {
        super(nameTraitVitality, colorTraitVitality);
    }

    @Override
    public void onUpdate(ItemStack tool, World world, Entity entity, int itemSlot, boolean isSelected)
    {
        if (!world.isRemote && entity instanceof EntityPlayer && canTick(world, 20, 0) && !ToolHelper.isBroken(tool))
        {
            if (ToolHelper.getCurrentDurability(tool) < ToolHelper.getMaxDurability(tool))
            {
                ArmorHelper.healArmor(tool, 1, (EntityPlayer) entity, 0);
            }
        }
    }
}
