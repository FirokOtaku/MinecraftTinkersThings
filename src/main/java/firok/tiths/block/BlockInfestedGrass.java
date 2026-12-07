package firok.tiths.block;

import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.monster.EntitySilverfish;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

/**
 * 虫蚀草方块: 外观同草方块; 破坏后掉落草方块并生成一只蠹虫.
 */
public class BlockInfestedGrass extends Block
{
    public BlockInfestedGrass()
    {
        super(Material.GRASS);
        // 原版草方块硬度 0.6, 这里略高一点
        this.setHardness(0.75F);
        this.setResistance(3.0F);
        this.setSoundType(SoundType.PLANT);
        this.setHarvestLevel("shovel", -1);
    }

    @Override
    public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune)
    {
        drops.add(new ItemStack(net.minecraft.init.Blocks.GRASS));
    }

    @Override
    public void dropBlockAsItemWithChance(World worldIn, BlockPos pos, IBlockState state, float chance, int fortune)
    {
        if (!worldIn.isRemote && worldIn.getGameRules().getBoolean("doTileDrops"))
        {
            super.dropBlockAsItemWithChance(worldIn, pos, state, chance, fortune);

            EntitySilverfish silverfish = new EntitySilverfish(worldIn);
            silverfish.setLocationAndAngles(pos.getX() + 0.5D, pos.getY(), pos.getZ() + 0.5D, 0.0F, 0.0F);
            worldIn.spawnEntity(silverfish);
            silverfish.spawnExplosionParticle();
        }
    }

    @Override
    protected ItemStack getSilkTouchDrop(IBlockState state)
    {
        return new ItemStack(this);
    }

    @Override
    protected boolean canSilkHarvest()
    {
        return true;
    }

    @SideOnly(Side.CLIENT)
    @Override
    public BlockRenderLayer getRenderLayer()
    {
        return BlockRenderLayer.CUTOUT_MIPPED;
    }
}
