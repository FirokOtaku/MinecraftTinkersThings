package firok.tiths.block.fluid;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fluids.BlockFluidBase;
import net.minecraftforge.fluids.IFluidBlock;

/**
 * 浓稠甜味流体和泥水在渲染液面时, 把相邻的同类流体当作同一种流体来计算高度。
 * Forge 默认只统计同一种方块, 不同流体相邻时会把对方当成空位, 液面就会出现断层。
 */
final class LinkedFluidHeight
{
    private LinkedFluidHeight() {}

    static boolean isLinked(Block block)
    {
        return block instanceof BlockViscousFluid || block instanceof BlockDirtyWater;
    }

    static Float heightOfNeighbor(Block self, IBlockAccess world, BlockPos pos, IBlockState up, float quantaPerBlockFloat, float quantaFraction)
    {
        IBlockState here = world.getBlockState(pos);
        Block block = here.getBlock();
        if (block == self || !isLinked(block) || !(block instanceof BlockFluidBase))
        {
            return null;
        }
        if (up.getMaterial().isLiquid() || up.getBlock() instanceof IFluidBlock)
        {
            return 1f;
        }
        BlockFluidBase other = (BlockFluidBase) block;
        int quanta = other.getQuantaValue(world, pos);
        if (quanta < 0)
        {
            return 0f;
        }
        if (here.getValue(BlockFluidBase.LEVEL) == other.getMaxRenderHeightMeta())
        {
            return quantaFraction;
        }
        return (quanta / otherQuantaPerBlock(other, quantaPerBlockFloat)) * quantaFraction;
    }

    private static float otherQuantaPerBlock(BlockFluidBase other, float fallback)
    {
        // 这些流体都使用 Forge 默认的每格流量, 直接用当前方块的值即可。
        return fallback;
    }
}
