package firok.tiths.block.fluid;

import net.minecraft.block.material.Material;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fluids.Fluid;

/**
 * 熔融恒星金属
 */
public class BlockMoltenStellarium extends BlockWaterReactiveFluid
{
    public BlockMoltenStellarium(Fluid fluid)
    {
        super(fluid, Material.LAVA);
    }

    @Override
    protected void reactWithWater(World world, BlockPos waterPos, boolean source)
    {
        if (world.setBlockToAir(waterPos))
        {
            float pitch = 2.6f + (world.rand.nextFloat() - world.rand.nextFloat()) * 0.8f;
            world.playSound(null, waterPos, SoundEvents.BLOCK_FIRE_EXTINGUISH, SoundCategory.BLOCKS, 0.5f, pitch);
        }
    }
}
