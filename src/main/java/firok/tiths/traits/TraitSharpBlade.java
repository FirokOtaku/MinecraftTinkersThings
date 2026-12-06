package firok.tiths.traits;

import firok.tiths.common.DamageSources;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.traits.AbstractTrait;
import slimeknights.tconstruct.library.utils.ToolHelper;

import static firok.tiths.common.Keys.colorTraitSharpBlade;
import static firok.tiths.common.Keys.nameTraitSharpBlade;

// 利刃
public class TraitSharpBlade extends AbstractTrait
{
    public TraitSharpBlade()
    {
        super(nameTraitSharpBlade, colorTraitSharpBlade);
    }

    @Override
    public void afterHit(ItemStack tool, EntityLivingBase player, EntityLivingBase target, float damageDealt, boolean wasCritical, boolean wasHit)
    {
        super.afterHit(tool, player, target, damageDealt, wasCritical, wasHit);
        if (wasHit && damageDealt > 0 && player.isServerWorld() && target.isEntityAlive())
        {
            float damage = ToolHelper.getActualAttack(tool) * 0.5f;
            if (damage > 0)
            {
                target.hurtResistantTime = 0;
                target.attackEntityFrom(DamageSources.SharpBlade(player), damage);
            }
        }
    }
}
