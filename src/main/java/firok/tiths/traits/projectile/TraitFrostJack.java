package firok.tiths.traits.projectile;

import firok.tiths.common.config.TraitConfigs;
import firok.tiths.common.tool.FrostJackParticlesMessage;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import slimeknights.tconstruct.library.entity.EntityProjectileBase;
import slimeknights.tconstruct.library.events.ProjectileEvent;
import slimeknights.tconstruct.library.traits.AbstractProjectileTrait;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;

import static firok.tiths.common.Keys.colorTraitFrostJack;
import static firok.tiths.common.Keys.nameTraitFrostJack;

/**
 * 冰霜杰克
 */
public class TraitFrostJack extends AbstractProjectileTrait implements IHitBlockProjectile
{
    public TraitFrostJack()
    {
        super(nameTraitFrostJack, colorTraitFrostJack);
    }

    @Override
    public void afterHit(EntityProjectileBase projectile, World world, ItemStack ammoStack, EntityLivingBase attacker, Entity target, double impactSpeed)
    {
        freezeArea(world, target.getPosition(), attacker, ammoStack);
        showImpactParticles(world, new net.minecraft.util.math.Vec3d(target.posX, target.posY, target.posZ));
    }

    @Override
    public void hitBlock(ProjectileEvent.OnHitBlock event, BlockPos pos, World world, IBlockState state, Random rand, ItemStack stackAmmo, Entity shootingEntity)
    {
        freezeArea(world, pos, shootingEntity, stackAmmo);
        showImpactParticles(world, new net.minecraft.util.math.Vec3d(pos).add(0.5, 0.5, 0.5));
    }

    private static void showImpactParticles(World world, net.minecraft.util.math.Vec3d center)
    {
        if (!world.isRemote)
            FrostJackParticlesMessage.send(center, colorTraitFrostJack, world.provider.getDimension());
    }

    private static void freezeArea(World world, BlockPos center, Entity shooter, ItemStack ammo)
    {
        if (world.isRemote) return;

        int radius = TraitConfigs.range_frost_jack;
        int radiusSq = radius * radius;
        EntityPlayer player = shooter instanceof EntityPlayer ? (EntityPlayer) shooter : null;
        Map<BlockPos, IBlockState> replacements = new LinkedHashMap<>();
        for (BlockPos pos : BlockPos.getAllInBox(center.add(-radius, -radius, -radius), center.add(radius, radius, radius)))
        {
            if (center.distanceSq(pos) > radiusSq || pos.getY() < 0 || pos.getY() >= world.getHeight()
                    || !world.isBlockLoaded(pos)) continue;

            IBlockState state = world.getBlockState(pos);
            Block block = state.getBlock();
            IBlockState replacement;
            if (block == Blocks.FIRE)
            {
                replacement = Blocks.AIR.getDefaultState();
            }
            else if (block == Blocks.WATER || block == Blocks.FLOWING_WATER)
            {
                replacement = (state.getValue(BlockLiquid.LEVEL) == 0 ? Blocks.ICE : Blocks.AIR).getDefaultState();
            }
            else if (block == Blocks.LAVA || block == Blocks.FLOWING_LAVA)
            {
                replacement = (state.getValue(BlockLiquid.LEVEL) == 0 ? Blocks.OBSIDIAN : Blocks.COBBLESTONE).getDefaultState();
            }
            else continue;

            if (player != null && (!world.isBlockModifiable(player, pos)
                    || !player.canPlayerEdit(pos, EnumFacing.UP, ammo))) continue;
            replacements.put(pos, replacement);
        }

        // Apply the whole snapshot before notifying neighbors, so water/lava interactions
        // cannot change source levels or solidify lava before its intended conversion.
        Map<BlockPos, IBlockState> changed = new LinkedHashMap<>();
        for (Map.Entry<BlockPos, IBlockState> entry : replacements.entrySet())
        {
            if (world.setBlockState(entry.getKey(), entry.getValue(), 2))
                changed.put(entry.getKey(), entry.getValue());
        }
        for (Map.Entry<BlockPos, IBlockState> entry : changed.entrySet())
        {
            world.notifyNeighborsOfStateChange(entry.getKey(), entry.getValue().getBlock(), false);
        }
    }
}
