package firok.tiths.block;

import net.minecraft.block.BlockLiquid;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockFarmStoneWater extends BlockCompressed
{
    public BlockFarmStoneWater()
    {
        super(Material.WATER, MapColor.STONE);
        // 相邻的原版水会读取同材质方块的 LEVEL, 使用非源头等级以免参与无限水生成。
        setDefaultState(blockState.getBaseState().withProperty(BlockLiquid.LEVEL, 7));
        setSoundType(SoundType.STONE);
        setHardness(1.5F);
        setResistance(10.0F);
        setHarvestLevel("pickaxe", 0);
    }

    @Override
    protected BlockStateContainer createBlockState()
    {
        return new BlockStateContainer(this, BlockLiquid.LEVEL);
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

    @Override
    public boolean isPassable(IBlockAccess world, BlockPos pos)
    {
        return false;
    }

    @Override
    public boolean isReplaceable(IBlockAccess world, BlockPos pos)
    {
        return false;
    }

    @Override
    public boolean isTopSolid(IBlockState state)
    {
        return true;
    }

    @Override
    public boolean isNormalCube(IBlockState state)
    {
        return true;
    }

    @Override
    public boolean causesSuffocation(IBlockState state)
    {
        return true;
    }

    @Override
    public EnumPushReaction getPushReaction(IBlockState state)
    {
        return EnumPushReaction.NORMAL;
    }

    @Override
    public boolean canHarvestBlock(IBlockAccess world, BlockPos pos, EntityPlayer player)
    {
        IBlockState state = world.getBlockState(pos);
        ItemStack tool = player.getHeldItemMainhand();
        return !tool.isEmpty() && tool.getItem().getHarvestLevel(tool, "pickaxe", player, state) >= getHarvestLevel(state);
    }

    @Override
    public float getPlayerRelativeBlockHardness(IBlockState state, EntityPlayer player, World world, BlockPos pos)
    {
        // Forge 的默认挖掘速度会按水材质跳过采集工具检查。
        return player.getDigSpeed(state, pos) / getBlockHardness(state, world, pos)
                / (canHarvestBlock(world, pos, player) ? 30F : 100F);
    }

    @Override
    public Boolean isEntityInsideMaterial(IBlockAccess world, BlockPos pos, IBlockState state, Entity entity,
                                          double yToTest, Material material, boolean testingHead)
    {
        return false;
    }

    @Override
    public Boolean isAABBInsideMaterial(World world, BlockPos pos, AxisAlignedBB bounds, Material material)
    {
        return false;
    }

    @Override
    public Boolean isAABBInsideLiquid(World world, BlockPos pos, AxisAlignedBB bounds)
    {
        return false;
    }
}
