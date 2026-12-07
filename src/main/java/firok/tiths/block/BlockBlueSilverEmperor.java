package firok.tiths.block;

import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.Random;

/**
 * 蓝银皇: 蓝银草成熟时极低概率长成的特殊植株;
 * 徒手掉落种子, 剪刀掉落方块物品; 瞬间破坏.
 * 贴图已烘焙浅蓝与金色草叶, 不再使用方块染色.
 */
public class BlockBlueSilverEmperor extends BlockBlueSilverGrass
{
    public BlockBlueSilverEmperor()
    {
        super(false);
    }

    @Override
    public int getAge(IBlockState state)
    {
        // 始终按成熟植株处理碰撞箱和掉落, 但不保存 AGE 属性.
        return MAX_AGE;
    }

    @Override
    public IBlockState withAge(int age)
    {
        return getDefaultState();
    }

    @Override
    public void grow(World worldIn, Random rand, BlockPos pos, IBlockState state)
    {
        // 蓝银皇不会继续生长, 也不会再次触发成熟时的变异判定.
    }

    @Override
    protected BlockStateContainer createBlockState()
    {
        return new BlockStateContainer(this);
    }

    @Override
    public IBlockState getStateFromMeta(int meta)
    {
        return getDefaultState();
    }

    @Override
    public int getMetaFromState(IBlockState state)
    {
        return 0;
    }
}
