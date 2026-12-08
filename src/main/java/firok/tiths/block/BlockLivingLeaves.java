package firok.tiths.block;

import firok.tiths.common.Blocks;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;
import java.util.Random;

/** Vanilla decay/shearing/silk touch, without oak's apples or species metadata. */
public class BlockLivingLeaves extends BlockLeaf
{
    public BlockLivingLeaves()
    {
        setDefaultState(blockState.getBaseState().withProperty(DECAYABLE, true).withProperty(CHECK_DECAY, true));
    }

    @Override
    protected BlockStateContainer createBlockState()
    {
        return new BlockStateContainer(this, DECAYABLE, CHECK_DECAY);
    }

    @Override
    public IBlockState getStateFromMeta(int meta)
    {
        return getDefaultState().withProperty(DECAYABLE, (meta & 4) == 0).withProperty(CHECK_DECAY, (meta & 8) != 0);
    }

    @Override
    public int getMetaFromState(IBlockState state)
    {
        return (state.getValue(DECAYABLE) ? 0 : 4) | (state.getValue(CHECK_DECAY) ? 8 : 0);
    }

    @Override
    public IBlockState getStateForPlacement(net.minecraft.world.World world, net.minecraft.util.math.BlockPos pos,
            net.minecraft.util.EnumFacing facing, float hitX, float hitY, float hitZ, int meta,
            net.minecraft.entity.EntityLivingBase placer, net.minecraft.util.EnumHand hand)
    {
        return getDefaultState().withProperty(DECAYABLE, false).withProperty(CHECK_DECAY, false);
    }

    @Override
    public BlockPlanks.EnumType getWoodType(int meta) { return BlockPlanks.EnumType.OAK; }

    @Override
    protected int getSaplingDropChance(IBlockState state) { return 20; }

    @Override
    public Item getItemDropped(IBlockState state, Random random, int fortune)
    {
        return Item.getItemFromBlock(Blocks.livingSapling);
    }
}
