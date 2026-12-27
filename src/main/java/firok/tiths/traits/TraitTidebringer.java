package firok.tiths.traits;

import firok.tiths.TinkersThings;
import firok.tiths.common.SoundEvents;
import firok.tiths.common.config.TraitConfigs;
import firok.tiths.network.TidebringerParticlesMessage;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import slimeknights.tconstruct.library.traits.AbstractTrait;
import slimeknights.tconstruct.library.utils.TagUtil;
import slimeknights.tconstruct.library.utils.ToolHelper;

import java.util.Map;
import java.util.WeakHashMap;

import static firok.tiths.common.Keys.colorTraitTidebringer;
import static firok.tiths.common.Keys.nameTraitTidebringer;

// 潮汐使者：仅通过匠魂 trait 回调运行，不注册事件监听器。
public class TraitTidebringer extends AbstractTrait
{
    public static final String TAG_COOLDOWN = "tidebringer_cooldown";

    // Only the sub-write-interval timing is transient. Remaining ticks live on each tool.
    // Weak keys avoid retaining discarded tools; values must not reference their tool.
    private final Map<ItemStack, CooldownClock> clocks = new WeakHashMap<>();

    public TraitTidebringer()
    {
        super(nameTraitTidebringer, colorTraitTidebringer);
    }

    @Override
    public void onUpdate(ItemStack tool, World world, Entity entity, int itemSlot, boolean isSelected)
    {
        long now = world.getTotalWorldTime();
        if (now % 5 != 0) return;

        if (!world.isRemote)
        {
            int remaining = getCooldown(tool);
            if (remaining > 0)
            {
                CooldownClock clock = clocks.get(tool);
                if (clock == null || clock.dimension != world.provider.getDimension() || now < clock.tick)
                {
                    clock = new CooldownClock(world, now - 5);
                    clocks.put(tool, clock);
                }
                long elapsed = now - clock.tick;
                if (elapsed >= (remaining > 10 ? 10 : 5))
                {
                    setCooldown(tool, (int) Math.max(0L, remaining - elapsed));
                    clock.tick = now;
                    if (getCooldown(tool) == 0) clocks.remove(tool);
                }
            }
            else
            {
                clocks.remove(tool);
            }
        }
        else if (getCooldown(tool) == 0 && !ToolHelper.isBroken(tool) && entity instanceof EntityLivingBase)
        {
            EntityLivingBase holder = (EntityLivingBase) entity;
            if (holder.getHeldItemMainhand() == tool || holder.getHeldItemOffhand() == tool)
            {
                TinkersThings.proxy.showTidebringerDrip(holder, holder.getHeldItemOffhand() == tool);
            }
        }
    }

    @Override
    public void afterHit(ItemStack tool, EntityLivingBase player, EntityLivingBase target, float damageDealt, boolean wasCritical, boolean wasHit)
    {
        World world = player.world;
        if (world.isRemote || !wasHit || damageDealt <= 0 || target == null || target == player
                || ToolHelper.isBroken(tool) || getCooldown(tool) > 0) return;

        // Spend the charge before dealing splash damage, including when recharge is configured to zero.
        setCooldown(tool, TraitConfigs.duration_tidebringer_cooldown);
        clocks.put(tool, new CooldownClock(world, world.getTotalWorldTime()));

        // Point the horizontal sector at the actual primary target, not the camera pitch.
        Vec3d forward = new Vec3d(target.posX - player.posX, 0, target.posZ - player.posZ);
        if (forward.lengthSquared() < 1.0E-8)
        {
            Vec3d look = player.getLookVec();
            forward = new Vec3d(look.x, 0, look.z);
        }
        forward = forward.normalize();
        double radius = TraitConfigs.radius_tidebringer;
        double minDot = Math.cos(Math.toRadians(TraitConfigs.angle_tidebringer / 2));
        float damage = (float) (ToolHelper.getActualAttack(tool) * TraitConfigs.factor_tidebringer_damage);

        world.playSound(null, player.posX, player.posY, player.posZ,
                SoundEvents.effectTidebringer, SoundCategory.PLAYERS, 1.0f, 1.0f);
        if (damage <= 0 || radius <= 0) return;

        for (EntityLivingBase victim : world.getEntitiesWithinAABB(EntityLivingBase.class,
                player.getEntityBoundingBox().grow(radius, 2, radius)))
        {
            if (victim == player || victim == target || !victim.isEntityAlive()
                    || player.isOnSameTeam(victim) || !player.canEntityBeSeen(victim)) continue;
            Vec3d offset = new Vec3d(victim.posX - player.posX, 0, victim.posZ - player.posZ);
            double distanceSquared = offset.lengthSquared();
            if (distanceSquared > radius * radius) continue;
            Vec3d direction = distanceSquared < 1.0E-8 ? forward : offset.normalize();
            if (forward.dotProduct(direction) + 1.0E-8 < minDot) continue;

            // Independent physical splash, with attacker attribution and normal armor/PvP checks.
            // Restore invulnerability if the damage was rejected (e.g. friendly-fire protection).
            int oldResistance = victim.hurtResistantTime;
            victim.hurtResistantTime = 0;
            if (victim.attackEntityFrom(new EntityDamageSource(nameTraitTidebringer, player), damage))
            {
                TidebringerParticlesMessage.send(victim, direction);
            }
            else
            {
                victim.hurtResistantTime = oldResistance;
            }
        }
    }

    public static int getCooldown(ItemStack tool)
    {
        return Math.max(0, TagUtil.getExtraTag(tool).getInteger(TAG_COOLDOWN));
    }

    private static void setCooldown(ItemStack tool, int ticks)
    {
        NBTTagCompound extra = TagUtil.getExtraTag(tool);
        extra.setInteger(TAG_COOLDOWN, Math.max(0, ticks));
        TagUtil.setExtraTag(tool, extra);
    }

    private static final class CooldownClock
    {
        private long tick;
        private final int dimension;

        private CooldownClock(World world, long tick)
        {
            this.tick = tick;
            dimension = world.provider.getDimension();
        }
    }
}
