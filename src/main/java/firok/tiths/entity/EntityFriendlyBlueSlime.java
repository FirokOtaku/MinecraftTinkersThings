package firok.tiths.entity;

import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import slimeknights.tconstruct.shared.TinkerCommons;
import slimeknights.tconstruct.world.entity.EntityBlueSlime;

public class EntityFriendlyBlueSlime extends EntityBlueSlime
{
    private int growthTicks;

    public EntityFriendlyBlueSlime(World world)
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
        return new EntityFriendlyBlueSlime(this.world);
    }

    @Override
    protected int getJumpDelay()
    {
        return super.getJumpDelay() * 4;
    }

    @Override
    protected boolean makesSoundOnJump()
    {
        return this.getSlimeSize() > 0;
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
        if (FriendlySlimeLogic.tryCollect(this, player, hand, TinkerCommons.matSlimeBallBlue.copy()))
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
