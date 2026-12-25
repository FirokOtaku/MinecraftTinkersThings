package firok.tiths.traits;

import firok.tiths.common.Potions;
import firok.tiths.common.config.TraitConfigs;
import firok.tiths.util.EntityFinders;
import firok.tiths.util.Selectors;
import firok.tiths.util.TraitLevels;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Enchantments;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;
import slimeknights.tconstruct.library.modifiers.IToolMod;
import slimeknights.tconstruct.library.traits.AbstractTrait;
import slimeknights.tconstruct.tools.TinkerModifiers;
import slimeknights.tconstruct.tools.TinkerTraits;

import java.util.List;

import static firok.tiths.common.Keys.colorTraitExtremeFreezing;
import static firok.tiths.common.Keys.nameTraitExtremeFreezing;
import static firok.tiths.util.Predicates.canTick;

// 极寒
public class TraitExtremeFreezing extends AbstractTrait
{
    public TraitExtremeFreezing()
    {
        super(nameTraitExtremeFreezing, colorTraitExtremeFreezing);
    }

    public static boolean checkFreeze(World world)
    {
        return !world.isRemote && canTick(world, 80, 1);
    }

    public static void freeze(Entity center)
    {
        List<Entity> ens = EntityFinders.Nearby(center, TraitConfigs.range_extreme_freezing, Selectors.mobAlive);
        if (ens.size() > 0)
            for (Entity en : ens)
            {
                if (!(en instanceof EntityLivingBase)) continue;
                EntityLivingBase enlb = (EntityLivingBase) en;
                applyExtremeFreezing(enlb, 85, 2);
            }
    }

    /**
     * 施加极寒状态. 减速由药水自身的 Attribute Modifier 提供.
     *
     * @param amplifier 效果等级 (影响减速幅度, 与原版缓慢同级换算)
     */
    public static void applyExtremeFreezing(EntityLivingBase target, int duration, int amplifier)
    {
        target.addPotionEffect(new PotionEffect(Potions.extreme_freezing, duration, amplifier));
    }

    public static boolean checkParticle(World world)
    {
        return world.isRemote && canTick(world, 4, 1);
    }

    public static void particle(Entity entity)
    {
        entity.world.spawnParticle(EnumParticleTypes.CLOUD,
                entity.posX + random.nextDouble() - 0.5,
                entity.posY + random.nextDouble(),
                entity.posZ + random.nextDouble() - 0.5,
                0.0D, 0.25D, 0.0D);
    }

    @Override
    public void onUpdate(ItemStack tool, World world, Entity entity, int itemSlot, boolean isSelected)
    {
//		super.onUpdate(tool, world, entity, itemSlot, isSelected);
        if (isSelected)
        {
            if (checkFreeze(world) && TraitLevels.beginAuraTick(entity, Potions.hidden_tick_extreme_freezing_tool, nameTraitExtremeFreezing + ".tool.freeze"))
            {
                freeze(entity);
            }
            if (checkParticle(world) && TraitLevels.once(world, entity, nameTraitExtremeFreezing + ".tool.particle"))
            {
                particle(entity);
            }
        }
    }

    @Override
    public void afterHit(ItemStack tool, EntityLivingBase player, EntityLivingBase target, float damageDealt, boolean wasCritical, boolean wasHit)
    {
        super.afterHit(tool, player, target, damageDealt, wasCritical, wasHit);
        if (wasHit && player.isServerWorld() && target.isEntityAlive())
        {
            applyExtremeFreezing(target, 165, 3);
        }
    }

    @Override
    public boolean canApplyTogether(Enchantment enchantment)
    {
        return enchantment != Enchantments.SILK_TOUCH;
    }

    @Override
    public boolean canApplyTogether(IToolMod toolmod)
    {
        return !toolmod.getIdentifier().equals(TinkerTraits.squeaky.getIdentifier())
                && !toolmod.getIdentifier().equals(TinkerModifiers.modSilktouch.getIdentifier());
    }

}
