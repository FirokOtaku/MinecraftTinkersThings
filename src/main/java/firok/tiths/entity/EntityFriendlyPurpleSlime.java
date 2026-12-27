package firok.tiths.entity;

import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import slimeknights.tconstruct.shared.TinkerCommons;

public class EntityFriendlyPurpleSlime extends EntitySlime
{
    private int growthTicks;

    public EntityFriendlyPurpleSlime(World world)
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
        return new EntityFriendlyPurpleSlime(this.world);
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

    /** Use the purple slime-ball item texture instead of vanilla's green slime particle. */
    @Override
    protected boolean spawnCustomParticles()
    {
        if (this.world.isRemote)
        {
            int size = this.getSlimeSize();
            int itemId = Item.getIdFromItem(TinkerCommons.matSlimeBallPurple.getItem());
            int itemMeta = TinkerCommons.matSlimeBallPurple.getItemDamage();
            for (int i = 0; i < size * 8; i++)
            {
                float angle = this.rand.nextFloat() * (float) (Math.PI * 2.0D);
                float radius = this.rand.nextFloat() * 0.5F + 0.5F;
                double x = this.posX + Math.sin(angle) * size * 0.5F * radius;
                double z = this.posZ + Math.cos(angle) * size * 0.5F * radius;
                double y = this.getEntityBoundingBox().minY;
                this.world.spawnParticle(EnumParticleTypes.ITEM_CRACK, x, y, z,
                        0.0D, 0.0D, 0.0D, itemId, itemMeta);
            }
        }
        return true;
    }

    @Override
    public EntityItem dropItemWithOffset(Item itemIn, int size, float offsetY)
    {
        ItemStack stack = TinkerCommons.matSlimeBallPurple.copy();
        stack.setCount(size);
        return this.entityDropItem(stack, offsetY);
    }

    @Override
    protected ResourceLocation getLootTable()
    {
        // null forces dropFewItems / dropItemWithOffset instead of an empty loot table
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
        if (this.getSlimeSize() != 1) return;
        int count = 1 + this.rand.nextInt(3);
        if (lootingModifier > 0) count += this.rand.nextInt(lootingModifier + 1);
        ItemStack stack = TinkerCommons.matSlimeBallPurple.copy();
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
        if (FriendlySlimeLogic.tryCollect(this, player, hand, TinkerCommons.matSlimeBallPurple.copy()))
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
