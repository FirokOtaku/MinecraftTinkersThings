package firok.tiths.block;

import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

// 血肉块：材质和音效接近黏液块，落地不弹起，只减免一半摔落伤害
public class BlockFlesh extends Block
{
    public BlockFlesh()
    {
        super(Material.CLAY);
        this.setSoundType(SoundType.SLIME);
        this.slipperiness = 0.8F;
    }

    @Override
    public void onFallenUpon(World worldIn, BlockPos pos, Entity entityIn, float fallDistance)
    {
        entityIn.fall(fallDistance, 0.5F);
    }
}
