package firok.tiths.intergration.conarm.traits;

import firok.tiths.intergration.conarm.IAbstractArmorTrait;
import firok.tiths.traits.TraitDragonKiller;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraftforge.event.entity.living.LivingHurtEvent;

/**
 * 屠龙者 - 护甲
 */
public class TraitArmorDragonKiller extends TraitDragonKiller implements IAbstractArmorTrait
{
    public TraitArmorDragonKiller()
    {
        super(1);
    }

    @Override
    public float onHurt(ItemStack armor, EntityPlayer player, DamageSource source, float damage, float newDamage, LivingHurtEvent evt)
    {
        // todo
        return newDamage;
    }
}
