package firok.tiths.traits;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.traits.AbstractTrait;

import static firok.tiths.common.Keys.colorTraitSweet;
import static firok.tiths.common.Keys.nameTraitSweet;

/**
 * 甜美: 攻击玩家时不造成伤害, 而是恢复 1 点饥饿值。
 */
public class TraitSweet extends AbstractTrait
{
    public TraitSweet()
    {
        super(nameTraitSweet, colorTraitSweet);
    }

    @Override
    public float damage(ItemStack tool, EntityLivingBase player, EntityLivingBase target, float damage, float newDamage, boolean isCritical)
    {
        if (target instanceof EntityPlayer)
        {
            return 0;
        }
        return newDamage;
    }

    @Override
    public void onHit(ItemStack tool, EntityLivingBase player, EntityLivingBase target, float damage, boolean isCritical)
    {
        if (!target.world.isRemote && target instanceof EntityPlayer)
        {
            ((EntityPlayer) target).getFoodStats().addStats(1, 0.0F);
        }
    }
}
