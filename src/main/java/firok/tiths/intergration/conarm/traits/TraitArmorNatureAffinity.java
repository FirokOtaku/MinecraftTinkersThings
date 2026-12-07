package firok.tiths.intergration.conarm.traits;

import c4.conarm.lib.traits.AbstractArmorTrait;
import firok.tiths.common.Potions;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import static firok.tiths.common.Keys.colorTraitNatureAffinity;
import static firok.tiths.common.Keys.nameTraitNatureAffinity;
import static firok.tiths.util.Predicates.canTick;
import static firok.tiths.util.Predicates.isGrass;

/**
 * 自然亲和 - 护甲
 */
public class TraitArmorNatureAffinity extends AbstractArmorTrait
{
    public TraitArmorNatureAffinity()
    {
        super(nameTraitNatureAffinity, colorTraitNatureAffinity);
    }

    @Override
    public void onArmorTick(ItemStack tool, World world, EntityPlayer player)
    {
        if (!world.isRemote && canTick(world, 80, 0))
        {
            PotionEffect existing = player.getActivePotionEffect(Potions.natural_energy);
            if (existing != null && existing.getDuration() >= 100)
            {
                return;
            }
            // 原版脚步声同款“脚下所立方块”检测: posY - 0.2, 半砖等非完整方块也能判到
            BlockPos under = new BlockPos(player.posX, player.posY - 0.2D, player.posZ);
            if (isGrass(world.getBlockState(under)))
            {
                player.addPotionEffect(new PotionEffect(Potions.natural_energy, 100, 0, false, false));
            }
        }
    }
}
