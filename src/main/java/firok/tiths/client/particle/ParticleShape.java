package firok.tiths.client.particle;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
final class ParticleShape extends ParticleBase
{
    private final ParticleType type;
    private double width, endWidth;
    private double height, endHeight;

    private ParticleShape(World world, double x, double y, double z, ParticleType type)
    {
        super(world, x, y, z, type.rlTexture);
        this.type = type;
        this.particleMaxAge = 20;
    }

    static ParticleShape wave(World world, double x, double y, double z)
    {
        return new ParticleShape(world, x, y, z, ParticleType.WAVE);
    }

    static ParticleShape ring(World world, double x, double y, double z)
    {
        return new ParticleShape(world, x, y, z, ParticleType.RING);
    }

    static ParticleShape rectangle(World world, double x, double y, double z)
    {
        return new ParticleShape(world, x, y, z, ParticleType.RECTANGLE);
    }

    void setDimensions(double width, double height, double endWidth, double endHeight, float scale, float endScale)
    {
        if (type == ParticleType.RING)
        {
            // At scale 1, the ring's quad is one block across.
            this.width = this.height = requireDimension(scale, "scale");
            this.endWidth = this.endHeight = Float.isNaN(endScale) ? scale : endScale;
        }
        else
        {
            this.width = requireDimension(width, type == ParticleType.WAVE ? "radius" : "width");
            this.height = requireDimension(height, "height");
            this.endWidth = Double.isNaN(endWidth) ? width : endWidth;
            this.endHeight = Double.isNaN(endHeight) ? height : endHeight;
        }
    }

    static double requireDimension(double value, String name)
    {
        if (!Double.isFinite(value) || value < 0)
        {
            throw new IllegalArgumentException(name + " must be finite and non-negative");
        }
        return value;
    }

    @Override
    public void onUpdate()
    {
        super.onUpdate();
        if (particleAge >= particleMaxAge) setExpired();
    }

    @Override
    protected void drawParticle(BufferBuilder buffer, Entity viewer, float partialTicks,
                                float rotationX, float rotationY, float rotationZ, float rotationYZ, float rotationXY)
    {
        float progress = MathHelper.clamp((particleAge + partialTicks) / particleMaxAge, 0f, 1f);
        boolean wave = type == ParticleType.WAVE;
        double halfWidth = interpolate(width, endWidth, progress) * (wave ? 1 : 0.5);
        double halfHeight = interpolate(height, endHeight, progress) * 0.5;
        if (halfWidth == 0 || halfHeight == 0) return;

        particleRed = (float) interpolate(initialRed, fadeRed, progress);
        particleGreen = (float) interpolate(initialGreen, fadeGreen, progress);
        particleBlue = (float) interpolate(initialBlue, fadeBlue, progress);
        int light = getBrightnessForRender(partialTicks);
        double x = interpolate(prevPosX, posX, partialTicks) - interpPosX;
        double y = interpolate(prevPosY, posY, partialTicks) - interpPosY;
        double z = interpolate(prevPosZ, posZ, partialTicks) - interpPosZ;

        if (type == ParticleType.WAVE)
        {
            // The origin is the centre of the base. Emit both windings for each open side wall.
            double centreY = y + halfHeight;
            for (int side = -1; side <= 1; side += 2)
            {
                quad(buffer, light, x, centreY, z - halfWidth, side * halfWidth, 0, 0, 0, halfHeight, 0);
                quad(buffer, light, x, centreY, z + halfWidth, side * halfWidth, 0, 0, 0, halfHeight, 0);
                quad(buffer, light, x - halfWidth, centreY, z, 0, 0, side * halfWidth, 0, halfHeight, 0);
                quad(buffer, light, x + halfWidth, centreY, z, 0, 0, side * halfWidth, 0, halfHeight, 0);
            }
        }
        else
        {
            // The same horizontal and vertical basis as vanilla's billboard, with independent dimensions.
            quad(buffer, light, x, y, z, rotationX * halfWidth, 0, rotationZ * halfWidth,
                    rotationYZ * halfHeight, rotationY * halfHeight, rotationXY * halfHeight);
        }
    }

    private static double interpolate(double from, double to, float progress)
    {
        return from + (to - from) * progress;
    }

    private void quad(BufferBuilder buffer, int light, double x, double y, double z,
                      double rightX, double rightY, double rightZ, double upX, double upY, double upZ)
    {
        float minU = particleTexture.getMinU(), maxU = particleTexture.getMaxU();
        float minV = particleTexture.getMinV(), maxV = particleTexture.getMaxV();
        vertex(buffer, light, x - rightX - upX, y - rightY - upY, z - rightZ - upZ, maxU, maxV);
        vertex(buffer, light, x - rightX + upX, y - rightY + upY, z - rightZ + upZ, maxU, minV);
        vertex(buffer, light, x + rightX + upX, y + rightY + upY, z + rightZ + upZ, minU, minV);
        vertex(buffer, light, x + rightX - upX, y + rightY - upY, z + rightZ - upZ, minU, maxV);
    }

    private void vertex(BufferBuilder buffer, int light, double x, double y, double z, float u, float v)
    {
        buffer.pos(x, y, z).tex(u, v).color(particleRed, particleGreen, particleBlue, particleAlpha)
                .lightmap(light >> 16 & 0xFFFF, light & 0xFFFF).endVertex();
    }
}
