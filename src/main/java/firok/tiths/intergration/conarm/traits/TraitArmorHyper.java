package firok.tiths.intergration.conarm.traits;

import c4.conarm.lib.traits.AbstractArmorTrait;
import firok.tiths.common.config.ArmorTraitConfigs;
import firok.tiths.common.Potions;
import firok.tiths.util.EntityFinders;
import firok.tiths.util.Selectors;
import firok.tiths.util.TraitLevels;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;

import static firok.tiths.common.Keys.colorTraitHyper;
import static firok.tiths.common.Keys.nameTraitHyper;
import static firok.tiths.util.Predicates.canTick;

/**
 * 振奋 - 护甲
 */
public class TraitArmorHyper extends AbstractArmorTrait
{
    public TraitArmorHyper()
    {
        super(nameTraitHyper, colorTraitHyper);
    }

    @Override
    public void onArmorTick(ItemStack tool, World world, EntityPlayer player)
    {
        if (!world.isRemote && canTick(world, 60, 4))
        {
            // 四件护甲同一结算 tick 只刷新一次。效果时长 65、检查间隔 60，不能因为身上已有 hidden_hyper 就整段跳过，否则会在两次检查之间断档。
            if (!TraitLevels.once(world, player, nameTraitHyper + ".armor"))
            {
                return;
            }
            int size = EntityFinders.Nearby(player, ArmorTraitConfigs.range_hyper, Selectors.mobAlive).size();
            int level = MathHelper.log2DeBruijn(size) - 1;
            if (level >= 0)
            {
                PotionEffect current = player.getActivePotionEffect(Potions.hidden_hyper);
                if (current != null && current.getAmplifier() == level && current.getDuration() > 60)
                {
                    return;
                }
                player.addPotionEffect(new PotionEffect(Potions.hidden_hyper, 65, level, false, false));
            }
        }
    }
}
