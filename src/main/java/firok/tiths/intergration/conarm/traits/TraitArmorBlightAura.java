package firok.tiths.intergration.conarm.traits;

import c4.conarm.lib.traits.AbstractArmorTrait;
import firok.tiths.common.Potions;
import firok.tiths.common.config.ArmorTraitConfigs;
import firok.tiths.util.TraitLevels;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.BlockCactus;
import net.minecraft.block.BlockCocoa;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockNetherWart;
import net.minecraft.block.BlockReed;
import net.minecraft.block.BlockVine;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.common.IPlantable;

import java.util.Random;

import static firok.tiths.common.Keys.colorTraitBlightAura;
import static firok.tiths.common.Keys.nameTraitBlightAura;
import static firok.tiths.util.Predicates.canTick;
import static firok.tiths.util.Predicates.isGrass;

/**
 * 枯萎光环 - 护甲
 */
public class TraitArmorBlightAura extends AbstractArmorTrait
{
    public TraitArmorBlightAura()
    {
        super(nameTraitBlightAura, colorTraitBlightAura);
    }

    @Override
    public void onArmorTick(ItemStack tool, World world, EntityPlayer player)
    {
        if (world.isRemote || !canTick(world, ArmorTraitConfigs.interval_blight_aura, 0))
        {
            return;
        }
        if (!TraitLevels.beginAuraTick(player, Potions.hidden_tick_blight_aura, nameTraitBlightAura + ".armor"))
        {
            return;
        }

        final int count = ArmorTraitConfigs.count_blight_aura;
        final int rangeX = ArmorTraitConfigs.range_blight_aura_x;
        final int rangeY = ArmorTraitConfigs.range_blight_aura_y;
        final int rangeZ = ArmorTraitConfigs.range_blight_aura_z;
        final BlockPos origin = player.getPosition();
        final Random rand = world.rand;

        for (int i = 0; i < count; i++)
        {
            BlockPos pos = origin.add(
                    randOffset(rand, rangeX),
                    randOffset(rand, rangeY),
                    randOffset(rand, rangeZ)
            );

            if (!world.isBlockLoaded(pos))
            {
                continue;
            }

            IBlockState state = world.getBlockState(pos);
            Block block = state.getBlock();
            if (block == Blocks.AIR)
            {
                continue;
            }

            boolean leaves = block instanceof BlockLeaves || block.isLeaves(state, world, pos);
            boolean grass = isGrass(block);
            boolean plant = !leaves && !grass && isWitherablePlant(state, block);

            if (!leaves && !grass && !plant)
            {
                continue;
            }

            if (!world.isBlockModifiable(player, pos) || !player.canPlayerEdit(pos, EnumFacing.UP, tool))
            {
                continue;
            }

            if (leaves)
            {
                // 与原版树叶凋亡相同: dropBlockAsItem 后立即移除
                block.dropBlockAsItem(world, pos, state, 0);
                world.setBlockToAir(pos);
            }
            else if (grass)
            {
                world.setBlockState(pos, Blocks.DIRT.getDefaultState());
            }
            else
            {
                // 枯萎破坏, 不掉落收获物
                world.destroyBlock(pos, false);
            }
        }
    }

    private static int randOffset(Random rand, int range)
    {
        return range <= 0 ? 0 : rand.nextInt(range * 2 + 1) - range;
    }

    /**
     * 作物 / 植物类方块. 不包含草方块和树叶 (二者另有处理路径).
     */
    private static boolean isWitherablePlant(IBlockState state, Block block)
    {
        Material material = state.getMaterial();
        return block instanceof BlockBush
                || block instanceof BlockVine
                || block instanceof BlockReed
                || block instanceof BlockCactus
                || block instanceof BlockNetherWart
                || block instanceof BlockCocoa
                || block instanceof IPlantable
                || material == Material.PLANTS
                || material == Material.VINE
                || material == Material.CACTUS;
    }
}
