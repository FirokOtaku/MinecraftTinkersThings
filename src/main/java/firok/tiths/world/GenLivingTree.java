package firok.tiths.world;

import firok.tiths.common.Blocks;
import net.minecraft.block.BlockLog;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenAbstractTree;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;

/** Sapling-only growth: validates the complete footprint before changing anything. */
public class GenLivingTree extends WorldGenAbstractTree
{
    public GenLivingTree() { super(true); }

    @Override
    public boolean generate(World world, Random random, BlockPos base)
    {
        int height = 6 + random.nextInt(3);
        int radius = 4 + random.nextInt(3);
        if (base.getY() < 1 || base.getY() + height + 1 >= world.getHeight()) return false;
        // Never load/generate neighboring chunks as a side effect of tree growth.
        if (!world.isAreaLoaded(base.add(-radius, -1, -radius), base.add(radius, height + 1, radius))) return false;
        IBlockState soil = world.getBlockState(base.down());
        if (!soil.getBlock().canSustainPlant(soil, world, base.down(), EnumFacing.UP, Blocks.livingSapling)) return false;

        Map<BlockPos, IBlockState> plan = new LinkedHashMap<>();
        // Lowest three trunk blocks remain bare. A broad skirt tapers to a small cap.
        for (int y = 3; y <= height + 1; y++)
        {
            int r = Math.max(1, Math.round(radius * (height + 1 - y) / (float) (height - 2)));
            for (int x = -r; x <= r; x++) for (int z = -r; z <= r; z++)
            {
                if (x * x + z * z <= r * r)
                    plan.put(base.add(x, y, z), Blocks.livingLeaves.getDefaultState());
            }
        }
        for (int y = 0; y < height; y++) plan.put(base.up(y), Blocks.livingLog.getDefaultState());
        // Hidden horizontal boughs keep even the radius-six crown within vanilla's
        // four-block leaf-support distance; no perpetual-decay outer fringe.
        for (EnumFacing direction : EnumFacing.HORIZONTALS)
            for (int step = 1; step <= radius - 2; step++)
                plan.put(base.up(3).offset(direction, step), Blocks.livingLog.getDefaultState()
                        .withProperty(BlockLog.LOG_AXIS, direction.getAxis() == EnumFacing.Axis.X ? BlockLog.EnumAxis.X : BlockLog.EnumAxis.Z));

        for (BlockPos pos : plan.keySet())
        {
            IBlockState existing = world.getBlockState(pos);
            // Strictly air or the growing sapling: do not replace buildings, other
            // trees, plants, water, tile entities or blocks merely called replaceable.
            if (!(pos.equals(base) && existing.getBlock() == Blocks.livingSapling)
                    && !existing.getBlock().isAir(existing, world, pos)) return false;
            if (!world.checkNoEntityCollision(new AxisAlignedBB(pos))) return false;
        }
        soil.getBlock().onPlantGrow(soil, world, base.down(), base);
        for (Map.Entry<BlockPos, IBlockState> entry : plan.entrySet())
            world.setBlockState(entry.getKey(), entry.getValue(), 2);
        // Notify only after the entire tree exists, so decay never sees a partial tree.
        for (BlockPos pos : plan.keySet())
            world.notifyNeighborsOfStateChange(pos, world.getBlockState(pos).getBlock(), false);
        return true;
    }
}
