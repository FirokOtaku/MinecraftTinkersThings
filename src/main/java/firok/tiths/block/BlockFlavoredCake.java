package firok.tiths.block;

import net.minecraft.block.BlockCake;
import net.minecraft.block.SoundType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import slimeknights.tconstruct.tools.melee.item.Rapier;

import java.util.function.Supplier;

/**
 * 可放置的风味蛋糕。右键食用与原版蛋糕相同；手持任意匠魂西洋剑右键时切成蛋糕片。
 * 已被吃掉的部分不再产出蛋糕片：剩余份数 = 7 - bites。西洋剑不消耗、不掉耐久。
 */
public class BlockFlavoredCake extends BlockCake
{
    private final Supplier<Item> slice;

    public BlockFlavoredCake(Supplier<Item> slice)
    {
        super();
        this.slice = slice;
        this.setHardness(0.5F);
        this.setSoundType(SoundType.CLOTH);
    }

    @Override
    public boolean onBlockActivated(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ)
    {
        ItemStack held = player.getHeldItem(hand);
        if (!held.isEmpty() && held.getItem() instanceof Rapier)
        {
            if (!world.isRemote)
            {
                int bites = state.getValue(BITES);
                int slices = 7 - bites;
                world.setBlockToAir(pos);
                if (slices > 0)
                {
                    ItemStack drop = new ItemStack(slice.get(), slices);
                    if (!player.inventory.addItemStackToInventory(drop))
                    {
                        player.dropItem(drop, false);
                    }
                }
            }
            return true;
        }
        return super.onBlockActivated(world, pos, state, player, hand, facing, hitX, hitY, hitZ);
    }
}
