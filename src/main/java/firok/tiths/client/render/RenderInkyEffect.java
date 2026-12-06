package firok.tiths.client.render;

import firok.tiths.common.Potions;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

/**
 * 墨染效果查询. 实体染色事件统一由 {@link RenderExtremeFreezingEffect} 处理,
 * 避免同一实体反复绑定不同的 GL program.
 */
@SideOnly(Side.CLIENT)
public final class RenderInkyEffect
{
    private RenderInkyEffect() {}

    public static boolean hasInky(EntityLivingBase entity)
    {
        return entity != null && entity.getActivePotionEffect(Potions.inky) != null;
    }
}
