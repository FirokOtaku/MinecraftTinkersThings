package firok.tiths.block;

import firok.tiths.world.GenLivingTree;
import net.minecraft.block.BlockSapling;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.SoundType;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.event.terraingen.TerrainGen;
import java.util.Random;

/** Vanilla light, random tick, soil and bonemeal handling; one species only. */
public class BlockLivingSapling extends BlockSapling
{
    public BlockLivingSapling()
    {
        setDefaultState(blockState.getBaseState().withProperty(TYPE, BlockPlanks.EnumType.OAK).withProperty(STAGE, 0));
        // Block 默认音效是石头; 原版树苗的 SoundType.PLANT 是在 Blocks.registerBlocks 里另外设置的
        setSoundType(SoundType.PLANT);
    }

    @Override
    protected BlockStateContainer createBlockState()
    {
        // BlockSapling's constructor sets TYPE after Block invokes this override.
        // Keep its property for construction; our metadata/items still represent one species.
        return new BlockStateContainer(this, TYPE, STAGE);
    }

    @Override
    public IBlockState getStateFromMeta(int meta) { return getDefaultState().withProperty(STAGE, meta & 1); }

    @Override
    public int getMetaFromState(IBlockState state) { return state.getValue(STAGE); }

    @Override
    public int damageDropped(IBlockState state) { return 0; }

    @Override
    public void getSubBlocks(CreativeTabs tab, NonNullList<ItemStack> items) { items.add(new ItemStack(this)); }

    @Override
    public String getLocalizedName()
    {
        return net.minecraft.util.text.translation.I18n.translateToLocal(getTranslationKey() + ".name");
    }

    @Override
    public void generateTree(World world, BlockPos pos, IBlockState state, Random random)
    {
        if (!world.isRemote && TerrainGen.saplingGrowTree(world, random, pos))
            new GenLivingTree().generate(world, random, pos);
    }
}
