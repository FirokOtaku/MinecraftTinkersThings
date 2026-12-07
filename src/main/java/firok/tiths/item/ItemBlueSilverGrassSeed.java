package firok.tiths.item;

import firok.tiths.block.BlockBlueSilverGrass;
import firok.tiths.common.Blocks;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

/**
 * 蓝银草种子: 可种植在草方块 / 泥土 / 耕地等土壤上, 长出第一生长阶段的蓝银草.
 */
public class ItemBlueSilverGrassSeed extends ItemCustom
{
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
}
