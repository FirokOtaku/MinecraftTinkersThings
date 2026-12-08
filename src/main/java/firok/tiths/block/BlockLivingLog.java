package firok.tiths.block;

import net.minecraft.block.BlockLog;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;

/** A single-species log retaining vanilla rotation, fire and leaf support. */
public class BlockLivingLog extends BlockLog
{
    public BlockLivingLog()
    {
        setDefaultState(blockState.getBaseState().withProperty(LOG_AXIS, EnumAxis.Y));
    }

    @Override
    protected BlockStateContainer createBlockState()
    {
        return new BlockStateContainer(this, LOG_AXIS);
    }

    @Override
    public IBlockState getStateFromMeta(int meta)
    {
        EnumAxis axis;
        switch (meta & 12)
        {
            case 4: axis = EnumAxis.X; break;
            case 8: axis = EnumAxis.Z; break;
            case 12: axis = EnumAxis.NONE; break;
            default: axis = EnumAxis.Y;
        }
        return getDefaultState().withProperty(LOG_AXIS, axis);
    }

    @Override
    public int getMetaFromState(IBlockState state)
    {
        switch (state.getValue(LOG_AXIS))
        {
            case X: return 4;
            case Z: return 8;
            case NONE: return 12;
            default: return 0;
        }
    }

    @Override
    public int damageDropped(IBlockState state) { return 0; }

    @Override
    public net.minecraft.block.state.IBlockState getStateForPlacement(net.minecraft.world.World world,
            net.minecraft.util.math.BlockPos pos, net.minecraft.util.EnumFacing facing, float hitX,
            float hitY, float hitZ, int meta, net.minecraft.entity.EntityLivingBase placer,
            net.minecraft.util.EnumHand hand)
    {
        if (facing.getAxis() == net.minecraft.util.EnumFacing.Axis.Y)
            return getDefaultState().withProperty(LOG_AXIS, EnumAxis.Y);
        return getDefaultState().withProperty(LOG_AXIS, facing.getAxis() == net.minecraft.util.EnumFacing.Axis.X ? EnumAxis.X : EnumAxis.Z);
    }
}
