package firok.tiths.intergration.conarm.traits;

import c4.conarm.common.armor.utils.ArmorTagUtil;
import c4.conarm.lib.armor.ArmorNBT;
import c4.conarm.lib.traits.AbstractArmorTrait;
import firok.tiths.traits.TraitResilient;
import firok.tiths.util.InnerActions;
import net.minecraft.nbt.NBTTagCompound;
import slimeknights.tconstruct.library.utils.TagUtil;

import static firok.tiths.common.Keys.colorTraitResilient;
import static firok.tiths.common.Keys.nameTraitResilient;

/**
 * 坚韧 - 护甲
 */
public class TraitArmorResilient extends AbstractArmorTrait
{
    public TraitArmorResilient()
    {
        super(nameTraitResilient, colorTraitResilient);
    }

    @Override
    public int getPriority()
    {
        // Keep the same lowest sorted-trait priority as the tool trait.
        return Integer.MIN_VALUE;
    }

    @Override
    public void applyEffect(NBTTagCompound rootCompound, NBTTagCompound modifierTag)
    {
        if (InnerActions.addTrait(this, rootCompound, modifierTag)) return;

        ArmorNBT data = ArmorTagUtil.getArmorStats(rootCompound);
        data.durability = TraitResilient.adjustDurability(data.durability);
        TagUtil.setToolTag(rootCompound, data.get());
    }
}
