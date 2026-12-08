package firok.tiths.traits;

import firok.tiths.common.config.TraitConfigs;
import firok.tiths.util.InnerActions;
import net.minecraft.nbt.NBTTagCompound;
import slimeknights.tconstruct.library.tools.ToolNBT;
import slimeknights.tconstruct.library.traits.AbstractTrait;
import slimeknights.tconstruct.library.utils.TagUtil;

import static firok.tiths.common.Keys.colorTraitResilient;
import static firok.tiths.common.Keys.nameTraitResilient;

/**
 * 坚韧
 */
public class TraitResilient extends AbstractTrait
{
    public TraitResilient()
    {
        super(nameTraitResilient, colorTraitResilient);
    }

    @Override
    public int getPriority()
    {
        // Sorted trait lists run higher priorities first. This does not reorder
        // material applyEffect calls in TConstruct 2.13's assembly pipeline.
        return Integer.MIN_VALUE;
    }

    @Override
    public void applyEffect(NBTTagCompound rootCompound, NBTTagCompound modifierTag)
    {
        if (InnerActions.addTrait(this, rootCompound, modifierTag)) return;

        ToolNBT data = TagUtil.getToolStats(rootCompound);
        data.durability = adjustDurability(data.durability);
        TagUtil.setToolTag(rootCompound, data.get());
    }

    /**
     * Shared by tools and armor; saturates the bonus to prevent integer overflow.
     */
    public static int adjustDurability(int durability)
    {
        return durability < TraitConfigs.min_resilient_durability
                ? TraitConfigs.min_resilient_durability
                : (int) Math.min(Integer.MAX_VALUE, (long) durability + TraitConfigs.bonus_resilient_durability);
    }
}
