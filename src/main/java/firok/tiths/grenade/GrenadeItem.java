package firok.tiths.grenade;

import firok.tiths.TinkersThings;
import net.minecraft.block.BlockDispenser;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.dispenser.IPosition;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntityDispenser;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import javax.annotation.Nullable;
import java.util.List;

public final class GrenadeItem extends Item
{
    private static final String DISPENSER_NEXT_SHOT = "tiths.GrenadeNextShot";
    private static final String TRAIT_MAX_DURABILITY = "tiths.GrenadeTraitMaxDurability";
    private static final String TRAIT_DAMAGE = "tiths.GrenadeTraitDamage";

    public GrenadeItem()
    {
        setMaxStackSize(1);
    }

    @Override
    public boolean showDurabilityBar(ItemStack stack)
    {
        return GrenadeData.isGrenade(stack) && GrenadeData.remaining(stack) < GrenadeData.capacity(stack);
    }

    @Override
    public double getDurabilityForDisplay(ItemStack stack)
    {
        int capacity = GrenadeData.capacity(stack);
        return capacity == 0 ? 0 : 1 - GrenadeData.remaining(stack) / (double) capacity;
    }

    @Override
    public ActionResult<ItemStack> onItemRightClick(World world, EntityPlayer player, EnumHand hand)
    {
        ItemStack stack = player.getHeldItem(hand);
        if (!GrenadeData.isGrenade(stack) || GrenadeData.remaining(stack) <= 0
                || player.getCooldownTracker().hasCooldown(this))
            return new ActionResult<>(EnumActionResult.FAIL, stack);

        if (!world.isRemote)
        {
            Vec3d direction = player.getLookVec();
            Vec3d start = player.getPositionEyes(1.0F);
            int cooldown = GrenadeData.cooldown(stack);
            if (!launch(world, stack, player, start, direction))
                return new ActionResult<>(EnumActionResult.FAIL, stack);

            player.getCooldownTracker().setCooldown(this, cooldown);
            world.playSound(null, player.posX, player.posY, player.posZ,
                    SoundEvents.ENTITY_EGG_THROW, SoundCategory.PLAYERS, 0.5F, 1.0F);
        }
        return new ActionResult<>(EnumActionResult.SUCCESS, stack);
    }

    public static void registerDispenser()
    {
        Item item = Item.REGISTRY.getObject(TinkersThings.resource("grenade"));
        if (!(item instanceof GrenadeItem))
            throw new IllegalStateException("Register the grenade item before its dispenser behavior");

        BlockDispenser.DISPENSE_BEHAVIOR_REGISTRY.putObject(item, (source, stack) -> {
            World world = source.getWorld();
            if (world.isRemote) return stack;

            TileEntityDispenser dispenser = source.getBlockTileEntity();
            int cooldown = GrenadeData.isGrenade(stack) ? GrenadeData.cooldown(stack) : 0;
            long now = world.getTotalWorldTime();
            if (now >= dispenser.getTileData().getLong(DISPENSER_NEXT_SHOT))
            {
                EnumFacing facing = source.getBlockState().getValue(BlockDispenser.FACING);
                IPosition position = BlockDispenser.getDispensePosition(source);
                Vec3d direction = new Vec3d(facing.getDirectionVec());
                if (launch(world, stack, null, new Vec3d(position.getX(), position.getY(), position.getZ()), direction))
                {
                    dispenser.getTileData().setLong(DISPENSER_NEXT_SHOT, now + cooldown);
                    dispenser.markDirty();
                    world.playEvent(1002, source.getBlockPos(), 0);
                    world.playEvent(2000, source.getBlockPos(), facing.getIndex());
                    return stack;
                }
            }
            world.playEvent(1001, source.getBlockPos(), 0);
            return stack;
        });
    }

    public static boolean launch(World world, ItemStack stack, @Nullable net.minecraft.entity.EntityLivingBase player,
                                  Vec3d start, Vec3d direction)
    {
        if (world.isRemote || !GrenadeData.isGrenade(stack)) return false;
        int remaining = GrenadeData.remaining(stack);
        if (remaining <= 0) return false;

        GrenadeProjectile grenade = new GrenadeProjectile(world, player, stack, remaining - 1, start, direction);
        if (!world.spawnEntity(grenade)) return false;
        GrenadeData.setRemaining(stack, remaining - 1);
        return true;
    }

    static void addTraitDurabilityView(ItemStack snapshot)
    {
        if (snapshot.isEmpty()) return;
        int maximum = GrenadeData.hiddenDurability(snapshot);
        NBTTagCompound tag = snapshot.getOrCreateSubCompound("tiths.GrenadeTraitView");
        tag.setInteger(TRAIT_MAX_DURABILITY, maximum);
        tag.setInteger(TRAIT_DAMAGE, maximum - GrenadeData.effectiveDurability(snapshot));
    }

    @Override
    public int getMaxDamage(ItemStack stack)
    {
        NBTTagCompound tag = stack.getSubCompound("tiths.GrenadeTraitView");
        return tag == null ? super.getMaxDamage(stack) : tag.getInteger(TRAIT_MAX_DURABILITY);
    }

    @Override
    public int getDamage(ItemStack stack)
    {
        NBTTagCompound tag = stack.getSubCompound("tiths.GrenadeTraitView");
        return tag == null ? super.getDamage(stack) : tag.getInteger(TRAIT_DAMAGE);
    }

    @Override
    public void setDamage(ItemStack stack, int damage)
    {
        NBTTagCompound tag = stack.getSubCompound("tiths.GrenadeTraitView");
        if (tag == null) super.setDamage(stack, damage);
        else tag.setInteger(TRAIT_DAMAGE, Math.max(0, damage));
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void addInformation(ItemStack stack, @Nullable World world, List<String> tooltip, ITooltipFlag flag)
    {
        GrenadeData.addTooltip(stack, tooltip);
    }
}
