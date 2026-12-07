package firok.tiths.item;

import firok.tiths.block.BlockBlueSilverGrass;
import firok.tiths.common.Blocks;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityRabbit;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;

/**
 * 蓝银草种子: 可种植在草方块 / 泥土 / 耕地等土壤上, 长出第一生长阶段的蓝银草;
 * 右键兔子可喂食, 每次恢复 1 点血量; 成年且未处于繁殖冷却时有概率进入发情.
 */
public class ItemBlueSilverGrassSeed extends ItemCustom
{
    /** 成年且未冷却的兔子喂食后进入发情的概率 */
    private static final float LOVE_CHANCE = 0.2F;

    @Override
    public EnumActionResult onItemUse(EntityPlayer player, World worldIn, BlockPos pos, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ)
    {
        ItemStack stack = player.getHeldItem(hand);
        if (facing != EnumFacing.UP || !player.canPlayerEdit(pos.offset(facing), facing, stack))
        {
            return EnumActionResult.FAIL;
        }

        BlockPos plantPos = pos.up();
        BlockBlueSilverGrass plant = (BlockBlueSilverGrass) Blocks.blockBlueSilverGrass;
        if (!plant.canPlaceBlockAt(worldIn, plantPos))
        {
            return EnumActionResult.FAIL;
        }

        if (!worldIn.isRemote)
        {
            worldIn.setBlockState(plantPos, plant.withAge(0), 3);
        }
        stack.shrink(1);
        return EnumActionResult.SUCCESS;
    }

    @Override
    public boolean itemInteractionForEntity(ItemStack stack, EntityPlayer player, EntityLivingBase target, EnumHand hand)
    {
        if (!(target instanceof EntityRabbit))
        {
            return false;
        }

        if (!player.world.isRemote)
        {
            EntityRabbit rabbit = (EntityRabbit) target;
            feedRabbit(stack, player, rabbit);
        }
        return true;
    }

    /**
     * 服务端喂食逻辑: 消耗一颗种子(创造模式除外), 播放进食音效与碎屑粒子,
     * 并为兔子恢复 1 点血量; 仅当兔子已成年且不在繁殖冷却、当前未发情时, 按概率调用 setInLove.
     */
    private void feedRabbit(ItemStack stack, EntityPlayer player, EntityRabbit rabbit)
    {
        if (!player.capabilities.isCreativeMode)
        {
            stack.shrink(1);
        }

        World world = rabbit.world;
        world.playSound(
                null,
                rabbit.posX, rabbit.posY, rabbit.posZ,
                SoundEvents.ENTITY_GENERIC_EAT,
                SoundCategory.NEUTRAL,
                0.5F + 0.5F * world.rand.nextInt(2),
                (world.rand.nextFloat() - world.rand.nextFloat()) * 0.2F + 1.0F
        );

        if (world instanceof WorldServer)
        {
            ((WorldServer) world).spawnParticle(
                    EnumParticleTypes.ITEM_CRACK,
                    rabbit.posX,
                    rabbit.posY + (double) rabbit.height * 0.5D,
                    rabbit.posZ,
                    8,
                    (double) rabbit.width * 0.5D,
                    (double) rabbit.height * 0.25D,
                    (double) rabbit.width * 0.5D,
                    0.05D,
                    Item.getIdFromItem(this), stack.getMetadata()
            );
        }

        rabbit.heal(1.0F);

        // 幼年(age < 0)与繁殖冷却(age > 0)只喂食; 已发情则不再叠加
        if (rabbit.getGrowingAge() == 0 && !rabbit.isInLove() && world.rand.nextFloat() < LOVE_CHANCE)
        {
            rabbit.setInLove(player);
        }
    }
}
