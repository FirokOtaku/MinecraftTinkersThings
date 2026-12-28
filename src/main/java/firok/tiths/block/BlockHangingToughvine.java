package firok.tiths.block;

import firok.tiths.common.config.GameplayConfigs;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemShears;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import javax.annotation.Nonnull;
import java.util.Random;

import static firok.tiths.util.Predicates.canTrigger;

/** A hanging vine that spreads downward from any randomly ticked segment. */
public class BlockHangingToughvine extends Block
{
    public static final PropertyBool BOTTOM = PropertyBool.create("bottom");

    private static final AxisAlignedBB BOUNDS = new AxisAlignedBB(0.125, 0, 0.125, 0.875, 1, 0.875);
    // A narrow core provides the horizontal collision needed to climb while the player's feet are in this block.
    private static final AxisAlignedBB COLLISION_BOUNDS = new AxisAlignedBB(0.375, 0, 0.375, 0.625, 1, 0.625);

    public BlockHangingToughvine()
    {
        super(Material.PLANTS);
        setSoundType(SoundType.PLANT);
        setHardness(1.6f);
        setTickRandomly(true);
        setDefaultState(blockState.getBaseState().withProperty(BOTTOM, true));
    }

    private boolean hasSupport(World world, BlockPos pos)
    {
        if (pos.getY() + 1 >= world.getHeight()) return false;
        BlockPos above = pos.up();
        IBlockState support = world.getBlockState(above);
        return support.getBlock() == this || support.isSideSolid(world, above, EnumFacing.DOWN);
    }

    @Override
    public boolean canPlaceBlockAt(World world, BlockPos pos)
    {
        // Manual stacking is deliberately independent of the natural growth cap.
        return super.canPlaceBlockAt(world, pos) && hasSupport(world, pos);
    }

    @Override
    public void neighborChanged(IBlockState state, World world, BlockPos pos, Block block, BlockPos fromPos)
    {
        if (!world.isRemote && !hasSupport(world, pos))
        {
            world.destroyBlock(pos, true);
        }
    }

    @Override
    public void randomTick(World world, BlockPos pos, IBlockState state, Random random)
    {
        if (world.isRemote || canTrigger(world.rand, 0.35f)) return;

        int maxLength = GameplayConfigs.hanging_toughvine_max_length;
        int length = 1;
        BlockPos top = pos;
        BlockPos bottom = pos;
        while (top.getY() + 1 < world.getHeight() && world.getBlockState(top.up()).getBlock() == this)
        {
            top = top.up();
            length++;
        }
        while (bottom.getY() > 0 && world.getBlockState(bottom.down()).getBlock() == this)
        {
            bottom = bottom.down();
            length++;
        }

        BlockPos target = bottom.down();
        if (length < maxLength && target.getY() >= 0 && world.isAirBlock(target))
            world.setBlockState(target, getDefaultState());
    }

    @Override
    public float getPlayerRelativeBlockHardness(IBlockState state, EntityPlayer player, World world, BlockPos pos)
    {
        float progress = super.getPlayerRelativeBlockHardness(state, player, world, pos);
        return player.getHeldItemMainhand().getItem() instanceof ItemShears ? progress * 12.0f : progress;
    }

    @Override
    public boolean isOpaqueCube(IBlockState state)
    {
        return false;
    }

    @Override
    public boolean isFullCube(IBlockState state)
    {
        return false;
    }

    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess world, BlockPos pos)
    {
        return BOUNDS;
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(IBlockState state, IBlockAccess world, BlockPos pos)
    {
        return COLLISION_BOUNDS;
    }

    @Override
    public boolean isLadder(IBlockState state, IBlockAccess world, BlockPos pos, EntityLivingBase entity)
    {
        return true;
    }

    @Override
    @Nonnull
    protected BlockStateContainer createBlockState()
    {
        return new BlockStateContainer(this, BOTTOM);
    }

    @Override
    public int getMetaFromState(IBlockState state)
    {
        return 0;
    }

    @Override
    @Nonnull
    public IBlockState getStateFromMeta(int meta)
    {
        return getDefaultState();
    }

    @Override
    @Nonnull
    public IBlockState getActualState(@Nonnull IBlockState state, IBlockAccess world, BlockPos pos)
    {
        boolean bottom = world.getBlockState(pos.down()).getBlock() != this;
        return state.withProperty(BOTTOM, bottom);
    }

    @Override
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer getRenderLayer()
    {
        return BlockRenderLayer.CUTOUT;
    }
}
