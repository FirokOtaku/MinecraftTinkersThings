package firok.tiths.entity;

import firok.tiths.common.Items;
import firok.tiths.common.config.GameplayConfigs;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAITasks;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;

import java.util.Iterator;

/**
 * Shared behavior for friendly slime variants: no hostility, growth, and fluid-collector harvest.
 */
public final class FriendlySlimeLogic
{
    public static final String NBT_GROWTH_TICKS = "FriendlyGrowthTicks";

    private FriendlySlimeLogic() {}

    public static void stripHostileAI(EntityLiving living)
    {
        removeMatching(living.tasks, "AISlimeAttack");
        removeMatching(living.targetTasks, "FindEntityNearest");
    }

    private static void removeMatching(EntityAITasks tasks, String namePart)
    {
        Iterator<EntityAITasks.EntityAITaskEntry> it = tasks.taskEntries.iterator();
        while (it.hasNext())
        {
            EntityAITasks.EntityAITaskEntry entry = it.next();
            if (entry.action.getClass().getName().contains(namePart))
            {
                it.remove();
            }
        }
    }

    public static int tickGrowth(EntitySlime slime, int growthTicks)
    {
        if (slime.world.isRemote || slime.isDead) return growthTicks;

        int size = slime.getSlimeSize();
        if (size == 1)
        {
            growthTicks++;
            if (growthTicks >= GameplayConfigs.friendly_slime_grow_small_to_medium_ticks)
            {
                slime.setSlimeSize(2, true);
                return 0;
            }
        }
        else if (size == 2)
        {
            growthTicks++;
            if (growthTicks >= GameplayConfigs.friendly_slime_grow_medium_to_large_ticks)
            {
                slime.setSlimeSize(4, true);
                return 0;
            }
        }
        return growthTicks;
    }

    /**
     * @return true if the interaction was handled (including client-side predict)
     */
    public static boolean tryCollect(EntitySlime slime, EntityPlayer player, EnumHand hand, ItemStack slimeBallTemplate)
    {
        ItemStack held = player.getHeldItem(hand);
        if (held.isEmpty() || held.getItem() != Items.fluidCollector) return false;

        int size = slime.getSlimeSize();
        if (size != 2 && size != 4) return false;
        if (slime.world.isRemote) return true;

        int count = 1 + slime.world.rand.nextInt(2);
        ItemStack drop = slimeBallTemplate.copy();
        drop.setCount(count);
        if (!player.addItemStackToInventory(drop))
        {
            slime.entityDropItem(drop, 0.0F);
        }

        double chance = size == 2
                ? GameplayConfigs.friendly_slime_collect_shrink_chance_medium
                : GameplayConfigs.friendly_slime_collect_shrink_chance_large;
        if (slime.world.rand.nextDouble() < chance)
        {
            slime.setSlimeSize(size / 2, true);
        }

        slime.world.playSound(null, slime.posX, slime.posY, slime.posZ,
                SoundEvents.ENTITY_SLIME_SQUISH, SoundCategory.NEUTRAL,
                0.4F * size, ((slime.world.rand.nextFloat() - slime.world.rand.nextFloat()) * 0.2F + 1.0F) / 0.8F);
        return true;
    }
}
