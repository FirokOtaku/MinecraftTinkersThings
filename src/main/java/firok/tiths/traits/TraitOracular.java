package firok.tiths.traits;

import firok.tiths.common.SoundEvents;
import firok.tiths.common.config.TraitConfigs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.SoundCategory;
import slimeknights.tconstruct.library.traits.AbstractTrait;

import java.util.ArrayList;
import java.util.List;

import static firok.tiths.common.Keys.colorTraitOracular;
import static firok.tiths.common.Keys.nameTraitOracular;
import static firok.tiths.util.Predicates.canTrigger;

// 神谕
public class TraitOracular extends AbstractTrait
{
    public TraitOracular()
    {
        super(nameTraitOracular, colorTraitOracular);
    }

    private static boolean canBeCuredByMilk(PotionEffect effect)
    {
        return effect.isCurativeItem(new ItemStack(Items.MILK_BUCKET));
    }

    @Override
    public void afterHit(ItemStack tool, EntityLivingBase player, EntityLivingBase target, float damageDealt, boolean wasCritical, boolean wasHit)
    {
        if (!player.world.isRemote)
        {
            boolean playSound = false;

            // 移除目标的增益效果
            if (TraitConfigs.enable_oracular_remove_target && target.isEntityAlive())
            {
                List<Potion> potion2removing = new ArrayList<>();
                for (PotionEffect effect : target.getActivePotionEffects())
                {
                    Potion potion = effect.getPotion();
                    if (!potion.isBadEffect() && canBeCuredByMilk(effect))
                    {
                        potion2removing.add(potion);
                    }
                }
                for (Potion potion : potion2removing)
                {
                    target.removePotionEffect(potion);
                }
                playSound = potion2removing.size() > 0;
            }

            // 移除玩家的减益效果
            if (TraitConfigs.enable_oracular_remove_player)
            {
                List<Potion> potion2removing = new ArrayList<>();
                for (PotionEffect effect : player.getActivePotionEffects())
                {
                    Potion potion = effect.getPotion();
                    if (potion.isBadEffect() && canBeCuredByMilk(effect))
                    {
                        potion2removing.add(potion);
                    }
                }
                for (Potion potion : potion2removing)
                {
                    player.removePotionEffect(potion);
                }
                playSound |= potion2removing.size() > 0;
            }


            // 几率回血
            if (canTrigger(player.world, TraitConfigs.rate_oracular_heal))
            {
                player.heal((float) TraitConfigs.factor_oracular_heal);
                playSound = true;
            }

            if (playSound && player instanceof EntityPlayer)
            {
//				TinkersThings.log("play sound!");
//				player.world.playSound((EntityPlayer)player,player.posX,player.posY,player.posZ, SoundEvents.effectHeal, SoundCategory.MASTER, 1, 1);
                player.world.playSound(null, player.getPosition(), SoundEvents.effectHeal, SoundCategory.PLAYERS, 1, 1);
//				player.playSound(SoundEvents.effectHeal,1,1);
            }
        }
    }
}
