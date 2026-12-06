package firok.tiths.intergration.conarm.traits;

import c4.conarm.lib.traits.AbstractArmorTrait;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;

import static firok.tiths.common.Keys.colorTraitSuperSolid;
import static firok.tiths.common.Keys.nameTraitSuperSolid;

// 超级坚固 - 护甲
public class TraitArmorSuperSolid extends AbstractArmorTrait
{
    public TraitArmorSuperSolid()
    {
        super(nameTraitSuperSolid, colorTraitSuperSolid);
    }

    @Override
    public int onArmorDamage(ItemStack armor, DamageSource source, int damage, int newDamage, EntityPlayer player, int slot)
    {
        return newDamage > 0 && random.nextFloat() < 0.5f ? 0 : newDamage;
    }
}
