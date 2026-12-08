package firok.tiths.block;

import firok.tiths.common.Blocks;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Random;

public class BlockLivingSlab extends BlockSlab
{
    public static final PropertyBool VARIANT = PropertyBool.create("variant");

    public BlockLivingSlab()
    {
        super(Material.WOOD);
        setHardness(2.0f);
        setResistance(5.0f);
        setSoundType(SoundType.WOOD);
        IBlockState state = blockState.getBaseState().withProperty(VARIANT, false);
        setDefaultState(isDouble() ? state : state.withProperty(HALF, EnumBlockHalf.BOTTOM));
    }

    @Override public boolean isDouble() { return false; }
    @Override public String getTranslationKey(int meta) { return getTranslationKey(); }
    @Override public IProperty<?> getVariantProperty() { return VARIANT; }
    @Override public Comparable<?> getTypeForItem(ItemStack stack) { return false; }
    @Override protected BlockStateContainer createBlockState()
    {
        return isDouble() ? new BlockStateContainer(this, VARIANT) : new BlockStateContainer(this, VARIANT, HALF);
    }
    @Override public IBlockState getStateFromMeta(int meta)
    {
        return isDouble() ? getDefaultState() : getDefaultState().withProperty(HALF, (meta & 8) == 0 ? EnumBlockHalf.BOTTOM : EnumBlockHalf.TOP);
    }
    @Override public int getMetaFromState(IBlockState state)
    {
        return !isDouble() && state.getValue(HALF) == EnumBlockHalf.TOP ? 8 : 0;
    }
    @Override public int damageDropped(IBlockState state) { return 0; }
    @Override public Item getItemDropped(IBlockState state, Random rand, int fortune) { return Item.getItemFromBlock(Blocks.livingSlab); }
    @Override public ItemStack getItem(World world, BlockPos pos, IBlockState state) { return new ItemStack(Blocks.livingSlab); }
    @Override public void getSubBlocks(CreativeTabs tab, NonNullList<ItemStack> list)
    {
        if (!isDouble()) list.add(new ItemStack(this));
    }
    public static class Double extends BlockLivingSlab
    {
        @Override public boolean isDouble() { return true; }
        @Override public String getTranslationKey(int meta) { return "tile.tiths.living_double_slab"; }
        @Override public Item getItemDropped(IBlockState state, Random rand, int fortune) { return Item.getItemFromBlock(Blocks.livingSlab); }
        @Override public ItemStack getItem(World world, BlockPos pos, IBlockState state) { return new ItemStack(Blocks.livingSlab); }
        @Override public void getSubBlocks(CreativeTabs tab, NonNullList<ItemStack> list) { }
    }
}
