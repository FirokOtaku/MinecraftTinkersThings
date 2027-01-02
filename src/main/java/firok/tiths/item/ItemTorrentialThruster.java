package firok.tiths.item;

import firok.tiths.util.InnerActions;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.util.List;
import java.util.Random;

/**
 * 激流推进器
 */
public class ItemTorrentialThruster extends ItemCustom
{
    public static final int MAX_DURABILITY = 6000;

    public ItemTorrentialThruster()
    {
        super();
        this.setMaxStackSize(1);
        this.setMaxDamage(MAX_DURABILITY);
        this.setNoRepair();
    }

    private static boolean hasDurability(ItemStack stack)
    {
        return stack.getItemDamage() < stack.getMaxDamage();
    }

    private ActionResult<ItemStack> beginUsing(EntityPlayer player, EnumHand hand)
    {
        ItemStack heldItem = player.getHeldItem(hand);
        player.setActiveHand(hand);
        return new ActionResult<>(EnumActionResult.SUCCESS, heldItem);
    }

    @Override
    public ActionResult<ItemStack> onItemRightClick(World world, EntityPlayer player, EnumHand hand)
    {
        return beginUsing(player, hand);
    }

    @Override
    public EnumActionResult onItemUse(EntityPlayer player, World worldIn, BlockPos pos, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ)
    {
        player.setActiveHand(hand);
        return EnumActionResult.SUCCESS;
    }

    @Override
    public void onUsingTick(ItemStack stack, EntityLivingBase entity, int count)
    {
        if (!entity.isInWater() || !hasDurability(stack))
        {
            return;
        }

        Vec3d forward = InnerActions.getEntityForward(entity);
        double factor = 0.65;

        entity.motionX += forward.x * factor;
        entity.motionY += forward.y * factor + 0.1;
        entity.motionZ += forward.z * factor;
        if (!entity.world.isRemote)
        {
            entity.velocityChanged = true;
        }

        if (entity.world.isRemote)
        {
            spawnBubbles(entity);
        }

        if (!entity.world.isRemote && !(entity instanceof EntityPlayer && ((EntityPlayer) entity).capabilities.isCreativeMode))
        {
            int damage = stack.getItemDamage();
            if (damage < stack.getMaxDamage())
            {
                stack.setItemDamage(Math.min(stack.getMaxDamage(), damage + 1));
            }
        }
    }

    @SideOnly(Side.CLIENT)
    private static void spawnBubbles(EntityLivingBase entity)
    {
        Random rand = entity.world.rand;
        for (int i = 0; i < 4; i++)
        {
            entity.world.spawnParticle(
                    EnumParticleTypes.WATER_BUBBLE,
                    entity.posX + (rand.nextDouble() - 0.5D) * entity.width * 1.6D,
                    entity.posY + rand.nextDouble() * entity.height,
                    entity.posZ + (rand.nextDouble() - 0.5D) * entity.width * 1.6D,
                    0.0D,
                    0.04D,
                    0.0D
            );
        }
    }

    @Override
    public EnumAction getItemUseAction(ItemStack stack)
    {
        return EnumAction.BOW;
    }

    @Override
    public int getMaxItemUseDuration(ItemStack stack)
    {
        return Integer.MAX_VALUE;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void addInformation(ItemStack stack, World worldIn, List<String> list, ITooltipFlag flagIn)
    {
        InnerActions.addInformation(this, list, flagIn);
    }
}
