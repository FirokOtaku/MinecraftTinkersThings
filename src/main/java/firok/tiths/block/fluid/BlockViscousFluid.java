package firok.tiths.block.fluid;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fluids.Fluid;
import slimeknights.tconstruct.smeltery.block.BlockTinkerFluid;

/**
 * 浓稠水材质流体: 不点燃、不冒熔岩雨烟, 但对实体移动有强阻滞。
 * 同类浓稠流体与泥水互不按密度置换, 避免源头方块被挤掉。
 */
public class BlockViscousFluid extends BlockTinkerFluid
{
    public BlockViscousFluid(Fluid fluid)
    {
        super(fluid, Material.WATER);
    }

    @Override
    public boolean canDisplace(IBlockAccess world, BlockPos pos)
    {
        Block block = world.getBlockState(pos).getBlock();
        if (block instanceof BlockViscousFluid || block instanceof BlockDirtyWater)
        {
            return false;
        }
        return super.canDisplace(world, pos);
    }

    @Override
    public void onEntityCollision(World worldIn, BlockPos pos, IBlockState state, Entity entityIn)
    {
        super.onEntityCollision(worldIn, pos, state, entityIn);
        // 比水更浓稠: 在水材质原有减速之上再大幅削弱水平速度。
        entityIn.motionX *= 0.45;
        entityIn.motionZ *= 0.45;
        if (entityIn.motionY < 0)
        {
            entityIn.motionY *= 0.7;
        }
        entityIn.fallDistance = 0;
        if (entityIn.isBurning())
        {
            entityIn.extinguish();
        }
    }

    @Override
    public float getFluidHeightForRender(IBlockAccess world, BlockPos pos, IBlockState up)
    {
        Float linked = LinkedFluidHeight.heightOfNeighbor(this, world, pos, up, this.quantaPerBlockFloat, this.quantaFraction);
        if (linked != null)
        {
            return linked;
        }
        return super.getFluidHeightForRender(world, pos, up);
    }
}
