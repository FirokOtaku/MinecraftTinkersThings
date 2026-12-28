package firok.tiths.intergration.conarm.traits;

import c4.conarm.lib.traits.AbstractArmorTrait;
import firok.tiths.common.config.ArmorTraitConfigs;
import firok.tiths.util.Actions;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.event.entity.living.LivingDamageEvent;

import static firok.tiths.common.Keys.colorTraitRespecting;
import static firok.tiths.common.Keys.nameTraitRespecting;

/**
 * 尊重 - 护甲
 */
public class TraitArmorRespecting extends AbstractArmorTrait
{
    public TraitArmorRespecting()
    {
        super(nameTraitRespecting, colorTraitRespecting);
    }

    @Override
    public float onDamaged(ItemStack armor, EntityPlayer player, DamageSource source, float damage, float newDamage, LivingDamageEvent evt)
    {
        if (player.world.isRemote) return newDamage;

        // 间接伤害检查射手而非弹射物；无生物来源的伤害始终享受减伤。
        Entity attacker = source instanceof EntityDamageSource ? source.getTrueSource() : null;
        if (attacker instanceof EntityLivingBase)
        {
            Vec3d directionToPlayer = Actions.CalcUnitVector(new Vec3d(
                    player.posX - attacker.posX,
                    player.posY + player.getEyeHeight() - attacker.posY - attacker.getEyeHeight(),
                    player.posZ - attacker.posZ));
            // 眼睛重合时无法定义相对方向，视为没有直视。
            if (directionToPlayer != null
                    && attacker.getLookVec().dotProduct(directionToPlayer) > ArmorTraitConfigs.respecting_target_dot_min)
            {
                return newDamage;
            }
        }

        // ConArm 逐件传入前一件处理后的伤害，乘当前值以实现乘法叠加。
        return (float) (newDamage * (1 - ArmorTraitConfigs.factor_respecting_damage_reduction));
    }
}
