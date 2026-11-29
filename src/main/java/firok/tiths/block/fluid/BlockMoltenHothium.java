package firok.tiths.block.fluid;

import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fluids.Fluid;

import static firok.tiths.util.Predicates.canTick;

/**
 * 熔融霍斯
 */
public class BlockMoltenHothium extends BlockWaterReactiveFluid
{
    public BlockMoltenHothium(Fluid fluid)
    {
        super(fluid, Material.WATER);
    }

    @Override
    protected void reactWithWater(World world, BlockPos waterPos, boolean source)
    {
        world.setBlockState(waterPos, (source ? Blocks.PACKED_ICE : Blocks.ICE).getDefaultState());
    }

    @Override
    public void onEntityCollision(World worldIn, BlockPos pos, IBlockState state, Entity entityIn)
    {
        super.onEntityCollision(worldIn, pos, state, entityIn);
        if (canTick(worldIn, 4, 0) && entityIn instanceof EntityLivingBase)
        {
            EntityLivingBase enlb = (EntityLivingBase) entityIn;
            enlb.addPotionEffect(new PotionEffect(MobEffects.SLOWNESS, 400, 3));
        }
    }
}
