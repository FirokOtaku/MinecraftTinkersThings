package firok.tiths.intergration.conarm.traits;

import c4.conarm.lib.traits.AbstractArmorTrait;
import firok.tiths.common.Potions;
import firok.tiths.common.config.ArmorTraitConfigs;
import firok.tiths.util.Colors;
import firok.tiths.util.EntityFinders;
import firok.tiths.util.TraitLevels;
import net.minecraft.entity.Entity;
import net.minecraft.entity.IProjectile;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;

import java.util.List;

import static firok.tiths.common.Keys.colorTraitSurging;
import static firok.tiths.common.Keys.nameTraitSurging;

/**
 * 浪涌 - 护甲
 */
public class TraitArmorSurging extends AbstractArmorTrait
{
    public TraitArmorSurging()
    {
        super(nameTraitSurging, colorTraitSurging);
    }

    @Override
    public void onArmorTick(ItemStack tool, World world, EntityPlayer player)
    {
        if (!world.isRemote)
        {
            if (!player.isSprinting()) return;
            if (!TraitLevels.beginAuraTick(player, Potions.hidden_tick_surging, nameTraitSurging + ".armor")) return;

            List<Entity> list = EntityFinders.Nearby(player, ArmorTraitConfigs.range_surging, EntitySelectors.IS_ALIVE);
            for (Entity en : list)
            {
                if (en == null || en instanceof IProjectile) continue;

                boolean close = en.getDistanceSq(player) < 9;
                if (close)
                {
                    en.motionX = player.motionX * 1.64;
                    en.motionY = player.motionY + 0.12;
                    en.motionZ = player.motionZ * 1.64;
                }
                else
                {
                    en.motionX = player.motionX * 1.3;
                    en.motionY = player.motionY * 0.6 + 0.12;
                    en.motionZ = player.motionZ * 1.3;
                }
            }
        }
        else // 客户端
        {
            if (!player.isSprinting()) return;
            if (!TraitLevels.once(world, player, nameTraitSurging + ".armor.particle")) return;

            try
            {
                world.spawnParticle(EnumParticleTypes.SPIT, player.posX, player.posY, player.posZ, 0, 0, 0, Colors.Green);
            }
            catch (Exception e) {e.printStackTrace();}
        }
    }
}
