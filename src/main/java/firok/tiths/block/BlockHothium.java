package firok.tiths.block;

import firok.tiths.common.config.GameplayConfigs;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.Random;

import static firok.tiths.util.Predicates.canTrigger;

/**
 * 霍斯块: 随机冻结周围的水
 */
public class BlockHothium extends BlockCompressed
{
    public BlockHothium()
    {
        super(Material.IRON);
        this.setTickRandomly(true);
    }

    @Override
    public void updateTick(World world, BlockPos pos, IBlockState state, Random rand)
    {
        if (world.isRemote) return;

        final int radius = GameplayConfigs.hothium_freeze_radius;
        if (radius <= 0 || !canTrigger(rand, GameplayConfigs.hothium_freeze_chance)) return;

        final int radiusSq = radius * radius;
        final IBlockState stateIce = Blocks.ICE.getDefaultState();

        for (int ox = -radius; ox <= radius; ox++)
        {
            for (int oy = -radius; oy <= radius; oy++)
            {
                for (int oz = -radius; oz <= radius; oz++)
                {
                    BlockPos target = pos.add(ox, oy, oz);
                    if (target.equals(pos) || pos.distanceSq(target) > radiusSq) continue;

                    // 只处理静态水源方块, 流动水与岩浆保持原样
                    if (world.getBlockState(target).getBlock() != Blocks.WATER) continue;

                    world.setBlockState(target, stateIce, 2);
                }
            }
        }
    }
}
