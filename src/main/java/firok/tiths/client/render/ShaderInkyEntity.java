package firok.tiths.client.render;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

/**
 * 墨染着色器兼容入口. 实际 GL program 和生命周期统一由
 * {@link ShaderExtremeFreezingEntity} 管理, 不再创建独立 program.
 */
@SideOnly(Side.CLIENT)
public final class ShaderInkyEntity
{
    public static final float INK_R = 0.10f, INK_G = 0.09f, INK_B = 0.16f;

    private ShaderInkyEntity() {}

    public static boolean isAvailable()
    {
        return ShaderExtremeFreezingEntity.isAvailable();
    }

    public static void begin(float amount, float hurt)
    {
        ShaderExtremeFreezingEntity.begin(amount, 0, 0, hurt);
    }

    public static void end()
    {
        ShaderExtremeFreezingEntity.end();
    }

    public static void suspend()
    {
        ShaderExtremeFreezingEntity.suspend();
    }

    public static void resume()
    {
        ShaderExtremeFreezingEntity.resume();
    }

    public static void forceReset()
    {
        ShaderExtremeFreezingEntity.forceReset();
    }
}
