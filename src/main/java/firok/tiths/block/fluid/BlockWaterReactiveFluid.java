package firok.tiths.block.fluid;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fluids.Fluid;
import slimeknights.tconstruct.smeltery.block.BlockTinkerFluid;

import java.util.Random;

import static firok.tiths.util.Predicates.isWater;

abstract class BlockWaterReactiveFluid extends BlockTinkerFluid
{
    protected BlockWaterReactiveFluid(Fluid fluid, Material material)
    {
        super(fluid, material);
    }

    @Override
    public void onBlockAdded(World world, BlockPos pos, IBlockState state)
    {
        super.onBlockAdded(world, pos, state);
        reactWithAdjacentWater(world, pos, state);
    }

    @Override
    public void neighborChanged(IBlockState state, World world, BlockPos pos, Block neighborBlock, BlockPos neighborPos)
    {
        super.neighborChanged(state, world, pos, neighborBlock, neighborPos);
        if (!world.isRemote && pos.distanceSq(neighborPos) == 1)
        {
            checkWater(world, neighborPos, state.getValue(LEVEL) == 0);
        }
    }

    @Override
    public void updateTick(World world, BlockPos pos, IBlockState state, Random rand)
    {
        // 先处理已有的接触, 避免 Forge 在流动更新时直接置换水。
        reactWithAdjacentWater(world, pos, state);
        super.updateTick(world, pos, state, rand);
    }

    private void reactWithAdjacentWater(World world, BlockPos pos, IBlockState state)
    {
        if (world.isRemote) return;
        boolean source = state.getValue(LEVEL) == 0;
        for (EnumFacing facing : EnumFacing.VALUES)
        {
            checkWater(world, pos.offset(facing), source);
        }
    }

    private void checkWater(World world, BlockPos waterPos, boolean source)
    {
        if (world.isBlockLoaded(waterPos) && isWater(world.getBlockState(waterPos)))
        {
            reactWithWater(world, waterPos, source);
        }
    }

    protected abstract void reactWithWater(World world, BlockPos waterPos, boolean source);
}
