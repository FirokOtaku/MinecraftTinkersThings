package firok.tiths.traits;

import firok.tiths.util.EntityFinders;
import firok.tiths.util.Selectors;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityOwnable;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import slimeknights.tconstruct.library.entity.EntityProjectileBase;
import slimeknights.tconstruct.library.traits.AbstractProjectileTrait;

import java.util.List;
import java.util.Random;

import static firok.tiths.common.Keys.colorTraitCracking;
import static firok.tiths.common.Keys.nameTraitCracking;
import static firok.tiths.util.Predicates.canTrigger;

/**
 * 崩裂
 */
public class TraitCracking extends AbstractProjectileTrait
{
    public TraitCracking()
    {
        super(nameTraitCracking, colorTraitCracking);
    }

    /**
     * 同记分板队伍, 或归属攻击者 / 同队玩家的宠物, 视为友方.
     * 无队伍时 {@link Entity#isOnSameTeam} 为 false, 仍可伤到其它玩家.
     */
    static boolean isFriendly(EntityLivingBase attacker, EntityLivingBase other)
    {
        if (attacker == null || other == null) return false;
        if (attacker == other) return true;
        if (attacker.isOnSameTeam(other)) return true;
        if (other instanceof IEntityOwnable)
        {
            Entity owner = ((IEntityOwnable) other).getOwner();
            if (owner == attacker) return true;
            if (owner instanceof EntityLivingBase && attacker.isOnSameTeam(owner)) return true;
        }
        return false;
    }

    @Override
    public void afterHit(EntityProjectileBase projectile, World world, ItemStack ammoStack, EntityLivingBase attacker, Entity target, double impactSpeed)
    {
        if (projectile == null || world == null || target == null) return;
        Random rand = world.rand;
        if (world.isRemote)
        {
            int times = 16;
            int id = Block.getStateId(Blocks.STONE.getDefaultState());
            Vec3d motion = new Vec3d(projectile.motionX, projectile.motionY, projectile.motionZ);
            Vec3d backward = motion.lengthSquared() > 1.0E-4D
                    ? motion.normalize().scale(-0.18D)
                    : new Vec3d(0, 0.08D, 0);

            while (times-- > 0)
            {
                double spread = 0.16D;
                world.spawnParticle(
                        EnumParticleTypes.BLOCK_CRACK,
                        target.posX + (rand.nextDouble() - 0.5D) * target.width,
                        target.posY + target.height * (0.35D + rand.nextDouble() * 0.45D),
                        target.posZ + (rand.nextDouble() - 0.5D) * target.width,
                        backward.x + (rand.nextDouble() - 0.5D) * spread,
                        backward.y + (rand.nextDouble() - 0.5D) * spread + 0.04D,
                        backward.z + (rand.nextDouble() - 0.5D) * spread,
                        id
                );
            }
        }
        else if (canTrigger(rand, 1))
        {
            List<Entity> list = EntityFinders.Facing(
                    world, projectile,
                    projectile.getPositionVector(),
                    new Vec3d(projectile.motionX, projectile.motionY, projectile.motionZ),
                    5, 1, Selectors.livingBaseAlive);
            for (Entity en : list)
            {
                EntityLivingBase enlb = (EntityLivingBase) en;
                if (isFriendly(attacker, enlb)) continue;
                enlb.hurtResistantTime = 0;
                enlb.attackEntityFrom(DamageSource.GENERIC, (float) impactSpeed);
            }
        }
    }
}
