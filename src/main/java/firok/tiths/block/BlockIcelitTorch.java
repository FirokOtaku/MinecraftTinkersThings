package firok.tiths.block;

import net.minecraft.block.BlockTorch;
import net.minecraft.block.SoundType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.util.Random;

/** A cool, steady light with vanilla torch placement and support rules. */
public class BlockIcelitTorch extends BlockTorch
{
    public BlockIcelitTorch()
    {
        setHardness(0.0F);
        setSoundType(SoundType.WOOD);
        setLightLevel(0.9375F); // Vanilla torch brightness: 14.
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void randomDisplayTick(IBlockState state, World world, BlockPos pos, Random random)
    {
        // The gem head is static: no vanilla flame or smoke particles.
    }
}
