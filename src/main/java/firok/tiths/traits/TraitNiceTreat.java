package firok.tiths.traits;

import firok.tiths.common.config.TraitConfigs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import slimeknights.tconstruct.library.traits.AbstractTrait;
import slimeknights.tconstruct.library.utils.ToolHelper;

import static firok.tiths.common.Keys.colorTraitNiceTreat;
import static firok.tiths.common.Keys.nameTraitNiceTreat;

/**
 * 美味饲料
 */
public class TraitNiceTreat extends AbstractTrait
{
    public TraitNiceTreat()
    {
        super(nameTraitNiceTreat, colorTraitNiceTreat);
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onAttackEntity(AttackEntityEvent event)
    {
        if (!(event.getTarget() instanceof EntityLivingBase)) return;

        ItemStack tool = event.getEntityPlayer().getHeldItemMainhand();
        if (!isToolWithTrait(tool) || ToolHelper.isBroken(tool)) return;

        EntityLivingBase target = (EntityLivingBase) event.getTarget();
        if (!isAnimal(target)) return;

        // 在匠魂的伤害、击退和命中特性触发前拦截，满血动物同样不会受伤。
        event.setCanceled(true);
        if (!target.world.isRemote && target.isEntityAlive())
        {
            target.heal(Math.max(0, ToolHelper.getActualAttack(tool)));
        }
    }

    private static boolean isAnimal(EntityLivingBase entity)
    {
        if (matchesClass(entity, TraitConfigs.blacklist_nice_treat_entity)) return false;
        return entity instanceof EntityAnimal || matchesClass(entity, TraitConfigs.whitelist_nice_treat_entity);
    }

    private static boolean matchesClass(EntityLivingBase entity, String[] classNames)
    {
        // 遍历继承链而不是反射加载用户输入的类；拼写错误或缺失模组的类名自然不匹配。
        for (Class<?> type = entity.getClass(); type != null; type = type.getSuperclass())
        {
            for (String className : classNames)
            {
                if (className != null && type.getName().equals(className.trim())) return true;
            }
        }
        return false;
    }
}
