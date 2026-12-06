package firok.tiths.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAITasks;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class EntityBloodyClayGolem extends EntityActivatedClayGolem
{
    public EntityBloodyClayGolem(World world)
    {
        super(world);
    }

    @Override
    protected void initEntityAI()
    {
        super.initEntityAI();
        // Keep movement/combat tasks, but replace village defense and all vanilla allegiance filters.
        for (EntityAITasks.EntityAITaskEntry entry : targetTasks.taskEntries.toArray(new EntityAITasks.EntityAITaskEntry[0]))
        {
            targetTasks.removeTask(entry.action);
        }
        targetTasks.addTask(1, new AttackAllLiving());
    }

    @Override
    public boolean canAttackClass(Class<? extends EntityLivingBase> type)
    {
        // Iron golems normally exclude players when player-created, and always exclude creepers.
        return true;
    }

    @Override
    public boolean isOnSameTeam(Entity entity)
    {
        return false;
    }

    @Override
    protected boolean canAttackTarget(Entity target)
    {
        if (!(target instanceof EntityLivingBase) || target == this || !target.isEntityAlive()) return false;
        if (target instanceof EntityPlayer)
        {
            EntityPlayer player = (EntityPlayer) target;
            return !player.isSpectator() && !player.isCreative() && !player.capabilities.disableDamage;
        }
        return true;
    }

    @Override
    public void setAttackTarget(EntityLivingBase target)
    {
        // The inherited collision handler can also assign targets, independently of target AI.
        super.setAttackTarget(target == null || canAttackTarget(target) ? target : null);
    }

    private class AttackAllLiving extends EntityAIBase
    {
        private EntityLivingBase target;
        private int unseenTicks;

        private AttackAllLiving()
        {
            setMutexBits(1);
        }

        private double getRange()
        {
            return getEntityAttribute(SharedMonsterAttributes.FOLLOW_RANGE).getAttributeValue();
        }

        @Override
        public boolean shouldExecute()
        {
            if (getRNG().nextInt(10) != 0) return false;
            double range = getRange();
            double closest = range * range;
            target = null;
            for (EntityLivingBase candidate : world.getEntitiesWithinAABB(EntityLivingBase.class,
                    getEntityBoundingBox().grow(range, 4, range)))
            {
                double distance = getDistanceSq(candidate);
                if (distance <= closest && canAttackTarget(candidate) && getEntitySenses().canSee(candidate))
                {
                    closest = distance;
                    target = candidate;
                }
            }
            return target != null;
        }

        @Override
        public void startExecuting()
        {
            unseenTicks = 0;
            setAttackTarget(target);
        }

        @Override
        public boolean shouldContinueExecuting()
        {
            target = getAttackTarget();
            double range = getRange();
            if (!canAttackTarget(target) || getDistanceSq(target) > range * range) return false;
            if (getEntitySenses().canSee(target)) unseenTicks = 0;
            else if (++unseenTicks > 60) return false;
            // Do not use EntityAITarget: its continuation check rejects equal scoreboard teams
            // even if isOnSameTeam is overridden. Neither owners nor teams grant immunity here.
            return true;
        }

        @Override
        public void resetTask()
        {
            target = null;
            setAttackTarget(null);
        }
    }
}
