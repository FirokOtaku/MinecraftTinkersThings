package firok.tiths.potion;

import firok.tiths.common.DamageSources;
import firok.tiths.common.config.PotionConfigs;
import net.minecraft.entity.EntityLivingBase;

import static firok.tiths.common.Keys.colorPotionRuptured;

/**
 * 割裂
 */
public class PotionRuptured extends BasePotion
{
    public PotionRuptured()
    {
        super(icon("ruptured"), true, colorPotionRuptured);
    }

    @Override
    public boolean isReady(int tick, int level)
    {
        return tick % 10 == 0;
    }

    @Override
    public void performEffect(EntityLivingBase entity, int level)
    {
        if (entity.world.isRemote || !entity.isEntityAlive()) return;

        double speed = Math.sqrt(entity.motionX * entity.motionX
                + entity.motionY * entity.motionY
                + entity.motionZ * entity.motionZ);
        float damage = (float) (Math.pow(speed, PotionConfigs.exponent_ruptured_damage)
                * PotionConfigs.factor_ruptured_damage);
        if (damage <= 0) return;

        entity.hurtResistantTime = 0;
        entity.attackEntityFrom(DamageSources.RupturedDamage, damage);
    }
}
