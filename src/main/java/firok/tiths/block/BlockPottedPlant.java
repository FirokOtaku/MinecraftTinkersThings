package firok.tiths.block;

import net.minecraft.block.BlockFlowerPot;
import net.minecraft.block.SoundType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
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
public class BlockPottedPlant extends BlockFlowerPot
{
    private final Supplier<ItemStack> plantStack;

    public BlockPottedPlant(Supplier<ItemStack> plantStack)
    {
        this.plantStack = plantStack;
        this.setHardness(0.0F);
        this.setSoundType(SoundType.STONE);
    }

    public ItemStack createPlantStack()
    {
        return plantStack.get();
    }

    @Override
    public boolean hasTileEntity(IBlockState state)
    {
        // 植株由盆栽方块的类型决定，旧存档和新放置的盆栽都无需花盆方块实体。
        return false;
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
        super.getDrops(drops, world, pos, state, fortune);
        drops.add(createPlantStack());
    }

    @Override
    public ItemStack getItem(World world, BlockPos pos, IBlockState state)
    {
        return createPlantStack();
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void getSubBlocks(CreativeTabs itemIn, NonNullList<ItemStack> items)
    {
        // 盆栽不单独出现在创造栏, 通过向空花盆右键植株获得
    }
}
