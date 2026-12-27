package firok.tiths.traits;

import firok.tiths.common.config.TraitConfigs;
import firok.tiths.util.EntityFinders;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IProjectile;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import slimeknights.tconstruct.library.traits.AbstractTrait;

import java.util.List;

import static firok.tiths.common.Keys.colorTraitGush;
import static firok.tiths.common.Keys.nameTraitGush;

// 浪涌：挥动工具时向外推开周围实体。
public class TraitGush extends AbstractTrait
{
    public TraitGush()
    {
        super(nameTraitGush, colorTraitGush);
    }

    @Override
    public void onUpdate(ItemStack tool, World world, Entity entity, int itemSlot, boolean isSelected)
    {
        if (world.isRemote || !(entity instanceof EntityLivingBase)) return;

        EntityLivingBase holder = (EntityLivingBase) entity;
        if (!holder.isSwingInProgress || (holder.getHeldItemMainhand() != tool && holder.getHeldItemOffhand() != tool)) return;

        double radius = TraitConfigs.radius_gush;
        List<Entity> nearby = EntityFinders.Nearby(holder, radius, EntitySelectors.IS_ALIVE);
        for (Entity target : nearby)
        {
            if (target == null || target == holder || target instanceof IProjectile) continue;

            double dx = target.posX - holder.posX;
            double dz = target.posZ - holder.posZ;
            double distanceSquared = dx * dx + dz * dz;
            if (distanceSquared < 1.0E-6 || distanceSquared > radius * radius) continue;

            double distance = Math.sqrt(distanceSquared);
            target.addVelocity(dx / distance * TraitConfigs.factor_gush_velocity,
                    0.0, dz / distance * TraitConfigs.factor_gush_velocity);

            for (int i = 0; i < 3; i++)
            {
                double angle = world.rand.nextDouble() * Math.PI * 2;
                double particleRadius = Math.sqrt(world.rand.nextDouble()) * 0.25;
                ((WorldServer) world).spawnParticle(EnumParticleTypes.WATER_WAKE,
                        target.posX + Math.cos(angle) * particleRadius,
                        target.getEntityBoundingBox().minY + 0.02,
                        target.posZ + Math.sin(angle) * particleRadius,
                        0, 0.0, 0.15, 0.0, 1.0);
            }
        }
    }
}
