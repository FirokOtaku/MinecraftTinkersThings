package firok.tiths.entity;

import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityMagmaCube;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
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
    protected boolean makesSoundOnJump()
    {
        return this.getSlimeSize() > 0;
    }

    @Override
    public EntityItem dropItemWithOffset(Item itemIn, int size, float offsetY)
    {
        ItemStack stack = TinkerCommons.matSlimeBallMagma.copy();
        stack.setCount(size);
        return this.entityDropItem(stack, offsetY);
    }

    @Override
    protected ResourceLocation getLootTable()
    {
        // Use the custom lava slime ball instead of the vanilla magma cream loot table.
        return null;
    }

    @Override
    protected Item getDropItem()
    {
        return null;
    }

    @Override
    protected void dropFewItems(boolean wasRecentlyHit, int lootingModifier)
    {
        if (this.getSlimeSize() == 1) return;
        int count = 1 + this.rand.nextInt(3);
        if (lootingModifier > 0) count += this.rand.nextInt(lootingModifier + 1);
        ItemStack stack = TinkerCommons.matSlimeBallMagma.copy();
        stack.setCount(count);
        this.entityDropItem(stack, 0.0F);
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
