package firok.tiths.block;

import firok.tiths.common.config.GameplayConfigs;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static firok.tiths.util.Predicates.canTrigger;

/**
 * 恒星金属块: 随机点燃周围的方块表面
 */
public class BlockStellarium extends BlockCompressed
{
    public BlockStellarium()
    {
        super(Material.IRON);
        this.setTickRandomly(true);
        this.setLightLevel(1);
    }

    @Override
    public void updateTick(World world, BlockPos pos, IBlockState state, Random rand)
    {
        if (world.isRemote) return;

        final int radius = GameplayConfigs.stellarium_ignite_radius;
        if (radius <= 0 || !canTrigger(rand, GameplayConfigs.stellarium_ignite_chance)) return;

        final int radiusSq = radius * radius;
        final List<BlockPos> candidates = new ArrayList<>();

        for (int ox = -radius; ox <= radius; ox++)
        {
            for (int oy = -radius; oy <= radius; oy++)
            {
                for (int oz = -radius; oz <= radius; oz++)
                {
                    BlockPos target = pos.add(ox, oy, oz);
                    if (target.equals(pos) || pos.distanceSq(target) > radiusSq) continue;

                    // 目标位置必须为空, 不能替换水或植物等方块
                    if (!world.isAirBlock(target)) continue;

                    BlockPos below = target.down();
                    IBlockState stateBelow = world.getBlockState(below);
                    // 下方需要有可支撑的实体顶面, 且不能是火焰或液体
                    if (!stateBelow.isSideSolid(world, below, EnumFacing.UP)) continue;
                    if (stateBelow.getBlock() == Blocks.FIRE) continue;
                    if (stateBelow.getMaterial().isLiquid()) continue;

                    candidates.add(target);
                }
            }
        }

        // 每次随机刻最多点燃一处, 避免火焰扩散过快
        if (candidates.isEmpty()) return;
        world.setBlockState(candidates.get(rand.nextInt(candidates.size())), Blocks.FIRE.getDefaultState(), 3);
    }
}
