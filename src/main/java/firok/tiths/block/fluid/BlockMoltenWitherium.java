package firok.tiths.block.fluid;

import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fluids.Fluid;
import slimeknights.tconstruct.smeltery.block.BlockMolten;

import static firok.tiths.util.Predicates.canTick;

/**
 * 熔融凋零和熔融惰性凋零
 */
public class BlockMoltenWitherium extends BlockMolten
{
    public BlockMoltenWitherium(Fluid fluid)
    {
        super(fluid);
    }

    @Override
    public void onEntityCollision(World worldIn, BlockPos pos, IBlockState state, Entity entityIn)
    {
        super.onEntityCollision(worldIn, pos, state, entityIn);
        if (!worldIn.isRemote && canTick(worldIn, 4, 0) && entityIn instanceof EntityLivingBase)
        {
            EntityLivingBase enlb = (EntityLivingBase) entityIn;
            enlb.addPotionEffect(new PotionEffect(MobEffects.WITHER, 400, 1));
        }
    }
}
