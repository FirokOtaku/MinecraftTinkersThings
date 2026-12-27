package firok.tiths.traits;

import firok.tiths.util.Actions;
import firok.tiths.util.Predicates;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import firok.tiths.common.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import slimeknights.tconstruct.library.traits.AbstractTrait;

import java.util.Random;

import static firok.tiths.common.Keys.colorTraitTreasureDetecting;
import static firok.tiths.common.Keys.nameTraitTreasureDetecting;
import static firok.tiths.util.Predicates.canTrigger;

// 宝藏感知
public class TraitTreasureDetecting extends AbstractTrait
{
    public TraitTreasureDetecting()
    {
        super(nameTraitTreasureDetecting, colorTraitTreasureDetecting);
    }

    @Override
    public void afterBlockBreak(ItemStack tool, World world, IBlockState state, BlockPos pos, EntityLivingBase player, boolean wasEffective)
    {
        // super.afterBlockBreak(tool, world, state, pos, player, wasEffective);
        if (!world.isRemote && pos.getY() < world.getHeight() / 2 && Predicates.isAnyStone(state) && canTrigger(world, 0.01f))
        {
            Random rand = world.rand;
            final int ox = 15 - rand.nextInt(30), oy = 10 - rand.nextInt(20), oz = 15 - rand.nextInt(30);
            final int cx = pos.getX() + ox - 4, cy = pos.getY() + oy - 4, cz = pos.getZ() + oz - 4;
            boolean check = true;
            FOR_FIND_NO_STONE:
            for (int tx = cx; tx < cx + 7; tx++)
            {
                for (int ty = cy; ty < cy + 7; ty++)
                {
                    for (int tz = cz; tz < cz + 7; tz++)
                    {
                        if (!Predicates.isStone(world.getBlockState(new BlockPos(tx, ty, tz))))
                        {
                            check = false;
                            break FOR_FIND_NO_STONE;
                        }
                    }
                }
            }
            if (check)
            {
                BlockPos treasureRoomPos = new BlockPos(cx + 1, cy + 1, cz + 1);
                final double centerX = treasureRoomPos.getX() + 2.5D;
                final double centerY = treasureRoomPos.getY() + 2.5D;
                final double centerZ = treasureRoomPos.getZ() + 2.5D;
                world.playSound(null, centerX, centerY, centerZ, SoundEvents.effectLuckyCoin, SoundCategory.MASTER, 8.0f, 1.0f);
                Actions.CauseGeneratingTreasureRoom(world, treasureRoomPos);
            }
        }
    }
}
