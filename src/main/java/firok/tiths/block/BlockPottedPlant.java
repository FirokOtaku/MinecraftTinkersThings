package firok.tiths.block;

import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.util.function.Supplier;

/**
 * 自定义盆栽: 外观为原版花盆 + 植株贴图;
 * 由空手/任意物品右键取出植株并还原为空花盆; 破坏时掉落花盆与植株.
 * 不进入创造物品栏 (通过空的 getSubBlocks).
 */
public class BlockPottedPlant extends Block
{
    private static final AxisAlignedBB FLOWER_POT_AABB =
            new AxisAlignedBB(0.3125D, 0.0D, 0.3125D, 0.6875D, 0.375D, 0.6875D);

    private final Supplier<ItemStack> plantStack;

    public BlockPottedPlant(Supplier<ItemStack> plantStack)
    {
        super(Material.CIRCUITS);
        this.plantStack = plantStack;
        this.setHardness(0.0F);
        this.setSoundType(SoundType.STONE);
    }

    public ItemStack createPlantStack()
    {
        return plantStack.get();
    }

    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess source, BlockPos pos)
    {
        return FLOWER_POT_AABB;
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
    public BlockFaceShape getBlockFaceShape(IBlockAccess worldIn, IBlockState state, BlockPos pos, EnumFacing face)
    {
        return BlockFaceShape.UNDEFINED;
    }

    @Override
    public boolean canPlaceBlockAt(World worldIn, BlockPos pos)
    {
        IBlockState down = worldIn.getBlockState(pos.down());
        return super.canPlaceBlockAt(worldIn, pos)
                && down.isSideSolid(worldIn, pos.down(), EnumFacing.UP);
    }

    @Override
    public void neighborChanged(IBlockState state, World worldIn, BlockPos pos, Block blockIn, BlockPos fromPos)
    {
        if (!worldIn.getBlockState(pos.down()).isSideSolid(worldIn, pos.down(), EnumFacing.UP))
        {
            this.dropBlockAsItem(worldIn, pos, state, 0);
            worldIn.setBlockToAir(pos);
        }
    }

    @Override
    public boolean onBlockActivated(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn,
                                    EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ)
    {
        if (worldIn.isRemote)
        {
            return true;
        }

        ItemStack plant = createPlantStack();
        ItemStack held = playerIn.getHeldItem(hand);
        if (held.isEmpty())
        {
            playerIn.setHeldItem(hand, plant);
        }
        else if (!playerIn.addItemStackToInventory(plant))
        {
            playerIn.dropItem(plant, false);
        }

        worldIn.setBlockState(pos, Blocks.FLOWER_POT.getDefaultState(), 3);
        return true;
    }

    @Override
    public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune)
    {
        drops.add(new ItemStack(Blocks.FLOWER_POT));
        drops.add(createPlantStack());
    }

    @Override
    public Item getItemDropped(IBlockState state, java.util.Random rand, int fortune)
    {
        return Item.getItemFromBlock(Blocks.FLOWER_POT);
    }

    @Override
    public int quantityDropped(java.util.Random random)
    {
        return 0;
    }

    @Override
    public ItemStack getPickBlock(IBlockState state, RayTraceResult target, World world, BlockPos pos, EntityPlayer player)
    {
        return createPlantStack();
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void getSubBlocks(CreativeTabs itemIn, NonNullList<ItemStack> items)
    {
        // 盆栽不单独出现在创造栏, 通过向空花盆右键植株获得
    }

    @SideOnly(Side.CLIENT)
    @Override
    public BlockRenderLayer getRenderLayer()
    {
        return BlockRenderLayer.CUTOUT;
    }
}
