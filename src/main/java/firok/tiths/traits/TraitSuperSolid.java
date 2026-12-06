package firok.tiths.traits;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.traits.AbstractTrait;

import static firok.tiths.common.Keys.colorTraitSuperSolid;
import static firok.tiths.common.Keys.nameTraitSuperSolid;

// 超级坚固
public class TraitSuperSolid extends AbstractTrait
{
    public TraitSuperSolid()
    {
        super(nameTraitSuperSolid, colorTraitSuperSolid);
    }

    @Override
    public int onToolDamage(ItemStack tool, int damage, int newDamage, EntityLivingBase entity)
    {
        return newDamage > 0 && random.nextFloat() < 0.5f ? 0 : newDamage;
    }
}
