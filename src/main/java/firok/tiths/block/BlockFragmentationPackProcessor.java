package firok.tiths.block;

import firok.tiths.TinkersThings;
import firok.tiths.gui.Guis;
import firok.tiths.tile.TEFragmentationPackProcessor;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class BlockFragmentationPackProcessor extends BlockContainer
{
    public BlockFragmentationPackProcessor()
    {
        super(Material.ROCK);
        setHardness(3.5F);
        setResistance(8.0F);
        setHarvestLevel("pickaxe", 0);
        setSoundType(SoundType.STONE);
    }

    @Override
    public TileEntity createNewTileEntity(World world, int meta)
    {
        return new TEFragmentationPackProcessor();
    }

    @Override
    public EnumBlockRenderType getRenderType(IBlockState state)
    {
        return EnumBlockRenderType.MODEL;
    }

    @Override
    public boolean onBlockActivated(World world, BlockPos pos, IBlockState state, EntityPlayer player,
                                    EnumHand hand, EnumFacing face, float hitX, float hitY, float hitZ)
    {
        if (!world.isRemote && world.getTileEntity(pos) instanceof TEFragmentationPackProcessor)
        {
            player.openGui(TinkersThings.INSTANCE, Guis.GUI_FRAGMENTATION_PACK_PROCESSOR,
                    world, pos.getX(), pos.getY(), pos.getZ());
        }
        return true;
    }

    @Override
    public void breakBlock(World world, BlockPos pos, IBlockState state)
    {
        TileEntity tile = world.getTileEntity(pos);
        if (!world.isRemote && tile instanceof TEFragmentationPackProcessor)
        {
            InventoryHelper.dropInventoryItems(world, pos, (TEFragmentationPackProcessor) tile);
        }
        super.breakBlock(world, pos, state);
    }
}
