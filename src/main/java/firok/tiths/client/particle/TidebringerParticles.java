package firok.tiths.client.particle;

import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.ParticleSplash;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumHandSide;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.util.Random;

@SideOnly(Side.CLIENT)
public final class TidebringerParticles
{
    private TidebringerParticles() {}

    public static void drip(Minecraft client, EntityLivingBase holder, boolean offhand)
    {
        if (client.world != holder.world || client.getRenderViewEntity() == null
                || client.getRenderViewEntity().getDistanceSq(holder) > 32 * 32) return;
        int setting = client.gameSettings.particleSetting;
        // Minimal still keeps a single drop per second per charged held tool.
        if (setting >= 2 && holder.world.getTotalWorldTime() % 20 != 0) return;
        int count = setting == 0 ? 2 : 1;
        Random random = holder.world.rand;
        double yaw = Math.toRadians(holder.renderYawOffset);
        int side = holder.getPrimaryHand() == EnumHandSide.RIGHT ? 1 : -1;
        if (offhand) side = -side;
        double x = holder.posX - Math.sin(yaw) * 0.45 - Math.cos(yaw) * side * 0.35;
        double z = holder.posZ + Math.cos(yaw) * 0.45 - Math.sin(yaw) * side * 0.35;
        for (int i = 0; i < count; i++)
        {
            // Direct insertion intentionally preserves sparse drips even on Minimal.
            client.effectRenderer.spawnEffectParticle(EnumParticleTypes.DRIP_WATER.getParticleID(),
                    x + (random.nextDouble() - 0.5) * 0.18, holder.posY + holder.getEyeHeight() * 0.65,
                    z + (random.nextDouble() - 0.5) * 0.18, 0, 0, 0);
        }
    }

    public static void splash(Minecraft client, Vec3d center, Vec3d direction, float width, float height)
    {
        if (client.world == null || client.getRenderViewEntity() == null
                || client.getRenderViewEntity().getDistanceSq(center.x, center.y, center.z) > 48 * 48) return;
        int setting = client.gameSettings.particleSetting;
        if (setting >= 2) return;
        int count = setting == 0 ? 24 : 8;
        Random random = client.world.rand;
        double baseAngle = Math.atan2(direction.z, direction.x);
        for (int i = 0; i < count; i++)
        {
            double angle = baseAngle + (random.nextDouble() - 0.5) * Math.toRadians(55);
            double speed = 0.18 + random.nextDouble() * 0.28;
            double vx = Math.cos(angle) * speed;
            double vy = 0.08 + random.nextDouble() * 0.2;
            double vz = Math.sin(angle) * speed;
            client.effectRenderer.addEffect(new DirectionalSplash(client.world,
                    center.x + (random.nextDouble() - 0.5) * width,
                    center.y + height * (0.25 + random.nextDouble() * 0.65),
                    center.z + (random.nextDouble() - 0.5) * width, vx, vy, vz));
        }
    }

    private static final class DirectionalSplash extends ParticleSplash
    {
        private DirectionalSplash(World world, double x, double y, double z, double vx, double vy, double vz)
        {
            super(world, x, y, z, vx, vy, vz);
            // Vanilla splash construction randomizes velocity; override it for directional spray.
            motionX = vx;
            motionY = vy;
            motionZ = vz;
        }
    }
}
