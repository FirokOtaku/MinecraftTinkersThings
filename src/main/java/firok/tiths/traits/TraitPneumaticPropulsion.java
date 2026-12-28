package firok.tiths.traits;

import firok.tiths.common.config.TraitConfigs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import slimeknights.tconstruct.library.entity.EntityProjectileBase;
import slimeknights.tconstruct.library.traits.AbstractProjectileTrait;

import static firok.tiths.common.Keys.colorTraitPneumaticPropulsion;
import static firok.tiths.common.Keys.nameTraitPneumaticPropulsion;

/**
 * 气动推进 - 投射物
 */
public class TraitPneumaticPropulsion extends AbstractProjectileTrait
{
    public TraitPneumaticPropulsion()
    {
        super(nameTraitPneumaticPropulsion, colorTraitPneumaticPropulsion);
    }

    @Override
    public void onProjectileUpdate(EntityProjectileBase projectile, World world, ItemStack toolStack)
    {
        if (world.isRemote) return;

        double speed = Math.sqrt(
                projectile.motionX * projectile.motionX +
                projectile.motionY * projectile.motionY +
                projectile.motionZ * projectile.motionZ
        );
        if (speed <= 0) return;

        double acceleration = TraitConfigs.factor_pneumatic_propulsion_velocity / speed;
        projectile.motionX += projectile.motionX * acceleration;
        projectile.motionY += projectile.motionY * acceleration;
        projectile.motionZ += projectile.motionZ * acceleration;
    }

    @Override
    public void afterHit(EntityProjectileBase projectile, World world, ItemStack ammoStack, EntityLivingBase attacker, net.minecraft.entity.Entity target, double impactSpeed)
    {
        // No additional impact effect.
    }
}
