package firok.tiths.entity;

import net.minecraft.entity.monster.EntityMagmaCube;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import slimeknights.tconstruct.shared.TinkerCommons;

public class EntityFriendlyLavaSlime extends EntityMagmaCube
{
    private int growthTicks;

    public EntityFriendlyLavaSlime(World world)
    {
        super(world);
    }

    @Override
    protected void initEntityAI()
    {
        super.initEntityAI();
        FriendlySlimeLogic.stripHostileAI(this);
    }

    @Override
    protected boolean canDamagePlayer()
    {
        return false;
    }

    @Override
    protected EntitySlime createInstance()
    {
        return new EntityFriendlyLavaSlime(this.world);
    }

    @Override
    public void onLivingUpdate()
    {
        super.onLivingUpdate();
        this.growthTicks = FriendlySlimeLogic.tickGrowth(this, this.growthTicks);
    }

    @Override
    public void setSlimeSize(int size, boolean resetHealth)
    {
        super.setSlimeSize(size, resetHealth);
        this.growthTicks = 0;
    }

    @Override
    protected boolean processInteract(EntityPlayer player, EnumHand hand)
    {
        if (FriendlySlimeLogic.tryCollect(this, player, hand, TinkerCommons.matSlimeBallMagma.copy()))
        {
            return true;
        }
        return super.processInteract(player, hand);
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound compound)
    {
        super.writeEntityToNBT(compound);
        compound.setInteger(FriendlySlimeLogic.NBT_GROWTH_TICKS, this.growthTicks);
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound compound)
    {
        super.readEntityFromNBT(compound);
        this.growthTicks = compound.getInteger(FriendlySlimeLogic.NBT_GROWTH_TICKS);
    }
}
