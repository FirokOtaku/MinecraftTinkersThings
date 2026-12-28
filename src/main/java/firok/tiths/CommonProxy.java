package firok.tiths;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.Vec3d;

public class CommonProxy
{
    public CommonProxy() {}

    public void preInit() {}

    /** 客户端可覆盖以注册 TESR 等 */
    public void init() {}

    public void showTidebringerDrip(EntityLivingBase holder, boolean offhand) {}

    public void showTidebringerSplash(Vec3d center, Vec3d direction, float width, float height) {}

    public void showGrenadeParticles(net.minecraft.util.math.Vec3d center, int shellColor, int[] fragmentColors) {}

    public void showFrostJackParticles(Vec3d center, int color) {}
}
