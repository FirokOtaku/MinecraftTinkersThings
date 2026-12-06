package firok.tiths.intergration.conarm.traits;

import c4.conarm.lib.traits.AbstractArmorTrait;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraftforge.event.entity.living.LivingHurtEvent;

import static firok.tiths.common.Keys.colorTraitSolidArmor;
import static firok.tiths.common.Keys.nameTraitSolidArmor;
import static firok.tiths.util.Predicates.canDealWith;

/**
 * 坚甲 - 护甲
 * 每件护甲降低 50% 所受物理伤害, 多件按乘法叠加。
 * 物理伤害指可被护甲抵挡的非魔法、非火焰伤害, 包括弹射物和爆炸。
 */
public class TraitArmorSolidArmor extends AbstractArmorTrait
{
    public TraitArmorSolidArmor()
    {
        super(nameTraitSolidArmor, colorTraitSolidArmor);
    }

    @Override
    public float onHurt(ItemStack armor, EntityPlayer player, DamageSource source, float damage, float newDamage, LivingHurtEvent evt)
    {
        return newDamage > 0 && canDealWith(source, true, false, false, null, null) ? newDamage * 0.5f : newDamage;
    }
}
