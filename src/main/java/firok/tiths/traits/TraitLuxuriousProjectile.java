package firok.tiths.traits;

import firok.tiths.common.config.TraitConfigs;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import slimeknights.tconstruct.library.entity.EntityProjectileBase;
import slimeknights.tconstruct.library.traits.AbstractProjectileTrait;
import slimeknights.tconstruct.library.traits.ITrait;
import slimeknights.tconstruct.library.utils.ToolHelper;

import static firok.tiths.common.Keys.colorTraitLuxurious;
import static firok.tiths.common.Keys.nameTraitLuxurious;
import static firok.tiths.common.Keys.nameTraitLuxuriousProjectile;
import static firok.tiths.traits.TraitLuxurious.spawnParticle;
import static firok.tiths.util.Predicates.canTick;

/**
 * 奢华 - 投射物
 * <p>
 * 飞行时撒金色星屑, 补充弹药 (维修匠魂箭矢 / 弩箭) 时恢复的弹药量更少.
 */
public class TraitLuxuriousProjectile extends AbstractProjectileTrait
{
    public TraitLuxuriousProjectile()
    {
        super(nameTraitLuxuriousProjectile, colorTraitLuxurious);
    }

    /**
     * 投射物飞得快, 所以间隔比手持工具 (9 tick) 短得多, 并且跟随客户端粒子设置:
     * 全开每 2 tick, 减少每 4 tick, 最少 (等同关闭) 不生成.
     */
    public static boolean checkParticle(World world)
    {
        if (!world.isRemote) return false;

        int setting = Minecraft.getMinecraft().gameSettings.particleSetting;
        if (setting >= 2) return false;

        return canTick(world, setting == 0 ? 2 : 4, 0);
    }

    @Override
    public void onProjectileUpdate(EntityProjectileBase projectile, World world, ItemStack toolStack)
    {
        if (checkParticle(world))
        {
            spawnParticle(projectile);
        }
    }

    /**
     * 投射物补弹走 {@code ToolHelper.healTool} -> {@code onToolHeal},
     * 与工具 / 护甲的修理回调是同一条链路, 所以这里复用同一个削减系数.
     * <p>
     * 同一件箭矢可能同时带着工具版奢华 (箭杆材料也用于工具部件), 那种情况下
     * 工具版已经在本次修复里削过一次, 这里不再重复削减.
     */
    @Override
    public int onToolHeal(ItemStack tool, int amount, int newAmount, EntityLivingBase entity)
    {
        if (hasToolLuxurious(tool)) return newAmount;

        return (int) (newAmount - amount * TraitConfigs.factor_luxurious_durability);
    }

    private static boolean hasToolLuxurious(ItemStack tool)
    {
        for (ITrait trait : ToolHelper.getTraits(tool))
        {
            if (trait != null && nameTraitLuxurious.equals(trait.getIdentifier())) return true;
        }
        return false;
    }
}
