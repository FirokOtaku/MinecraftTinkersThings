package firok.tiths.grenade;

import firok.tiths.TinkersThings;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.enchantment.EnchantmentProtection;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.server.SPacketExplosion;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Explosion;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.common.MinecraftForge;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import slimeknights.tconstruct.library.traits.ITrait;
import slimeknights.tconstruct.library.utils.TinkerUtil;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

final class GrenadeExplosion extends Explosion
{
    private static final Logger LOGGER = LogManager.getLogger(TinkersThings.MOD_ID);
    private static final int RAY_GRID = 16;
    private static final float RAY_STEP = 0.3F;
    private static final float RAY_DECAY = 0.22500001F;

    private final WorldServer world;
    private final GrenadeProjectile projectile;
    private final EntityLivingBase owner;
    private final ItemStack snapshot;
    private final double damage;
    private final float strength;
    private final boolean breaksBlocks;

    private GrenadeExplosion(WorldServer world, GrenadeProjectile projectile, @Nullable EntityLivingBase owner,
                             ItemStack snapshot, double damage, boolean breaksBlocks, float strength)
    {
        super(world, projectile, projectile.posX, projectile.posY, projectile.posZ, strength, false, breaksBlocks);
        this.world = world;
        this.projectile = projectile;
        this.owner = owner;
        this.snapshot = snapshot;
        this.damage = damage;
        this.strength = strength;
        this.breaksBlocks = breaksBlocks;
    }

    static void detonate(GrenadeProjectile projectile, @Nullable EntityLivingBase owner, ItemStack snapshot,
                         double damage, boolean soft)
    {
        if (!(projectile.world instanceof WorldServer) || !Double.isFinite(damage) || damage < 0) return;
        try
        {
            WorldServer world = (WorldServer) projectile.world;
            boolean breaksBlocks = !soft && owner instanceof EntityPlayerMP && owner.world == world && !((EntityPlayerMP) owner).isSpectator();
            float strength = (float) Math.min(GrenadeConfig.maximumBlastStrength,
                    4.0 * damage / GrenadeConfig.tntReferenceDamage);
            if (!Float.isFinite(strength) || strength < 0) return;
            GrenadeExplosion explosion = new GrenadeExplosion(world, projectile, owner, snapshot, damage, breaksBlocks, strength);
            if (ForgeEventFactory.onExplosionStart(world, explosion)) return;

            explosion.doExplosionA();
            explosion.doExplosionB(false);
            explosion.sendPlayerPackets();
        }
        catch (RuntimeException e)
        {
            LOGGER.warn("Grenade explosion failed at {}", projectile.getPosition(), e);
        }
    }

    @Nullable
    @Override
    public EntityLivingBase getExplosivePlacedBy()
    {
        return owner;
    }

    @Override
    public void doExplosionA()
    {
        float diameter = strength * 2.0F;
        Vec3d center = getPosition();
        if (breaksBlocks) affectedBlockPositions.addAll(traceBlockCandidates(center));

        List<Entity> targets = world.getEntitiesWithinAABBExcludingEntity(projectile, new AxisAlignedBB(
                MathHelper.floor(center.x - diameter - 1), MathHelper.floor(center.y - diameter - 1),
                MathHelper.floor(center.z - diameter - 1), MathHelper.floor(center.x + diameter + 1),
                MathHelper.floor(center.y + diameter + 1), MathHelper.floor(center.z + diameter + 1)));
        ForgeEventFactory.onExplosionDetonate(world, this, targets, diameter);
        Set<Entity> processed = new HashSet<>();
        for (Entity target : new ArrayList<>(targets))
        {
            if (target != null && processed.add(target) && diameter > 0)
                affectEntity(target, center, diameter);
        }
    }

    @Override
    public void doExplosionB(boolean spawnParticles)
    {
        List<BlockPos> candidates = new ArrayList<>(affectedBlockPositions);
        affectedBlockPositions.clear();
        super.doExplosionB(spawnParticles);
        if (!breaksBlocks || strength <= 0) return;

        // Apply the Vanilla block callbacks one candidate at a time. Neighbor changes from
        // earlier destructions must be visible to the protection checks for later candidates.
        Set<BlockPos> seen = new HashSet<>();
        for (BlockPos candidate : candidates)
        {
            if (candidate == null) continue;
            BlockPos pos = candidate.toImmutable();
            if (!seen.add(pos)) continue;
            IBlockState state = getBreakableState(pos, (EntityPlayerMP) owner);
            if (state == null) continue;
            Block block = state.getBlock();
            if (block.canDropFromExplosion(this))
                block.dropBlockAsItemWithChance(world, pos, state, 1.0F / strength, 0);
            if (world.getBlockState(pos) == state)
            {
                block.onBlockExploded(world, pos, this);
                if (world.getBlockState(pos) != state) affectedBlockPositions.add(pos);
            }
        }
    }

    private Set<BlockPos> traceBlockCandidates(Vec3d center)
    {
        Set<BlockPos> result = new HashSet<>();
        int edge = RAY_GRID - 1;
        for (int ix = 0; ix < RAY_GRID; ix++)
            for (int iy = 0; iy < RAY_GRID; iy++)
                for (int iz = 0; iz < RAY_GRID; iz++)
                {
                    if (ix != 0 && ix != edge && iy != 0 && iy != edge && iz != 0 && iz != edge) continue;
                    Vec3d direction = new Vec3d(ix / (float) edge * 2.0F - 1.0F,
                            iy / (float) edge * 2.0F - 1.0F, iz / (float) edge * 2.0F - 1.0F).normalize();
                    Vec3d step = direction.scale(RAY_STEP);
                    float energy = strength * (0.7F + world.rand.nextFloat() * 0.6F);
                    for (Vec3d point = center; energy > 0; point = point.add(step), energy -= RAY_DECAY)
                    {
                        BlockPos pos = new BlockPos(point);
                        if (!world.isBlockLoaded(pos)) break;
                        IBlockState state = world.getBlockState(pos);
                        if (state.getMaterial() != Material.AIR)
                            energy -= (projectile.getExplosionResistance(this, world, pos, state) + 0.3F) * 0.3F;
                        if (energy > 0 && projectile.canExplosionDestroyBlock(this, world, pos, state, energy))
                            result.add(pos);
                    }
                }
        return result;
    }

    @Nullable
    private IBlockState getBreakableState(BlockPos pos, EntityPlayerMP player)
    {
        // SPacketExplosion stores block positions as signed bytes relative to the integer center.
        Vec3d center = getPosition();
        if (!packetOffsetFits(pos.getX(), center.x) || !packetOffsetFits(pos.getY(), center.y)
                || !packetOffsetFits(pos.getZ(), center.z) || !world.isValid(pos) || !world.isBlockLoaded(pos)
                || player.world != world || player.isSpectator() || !world.getWorldBorder().contains(pos)
                || !world.isBlockModifiable(player, pos)
                || !player.canPlayerEdit(pos, EnumFacing.UP, projectile.getVisualStack())) return null;
        IBlockState state = world.getBlockState(pos);
        if (state.getMaterial() == Material.AIR || state.getBlockHardness(world, pos) < 0
                || !state.getBlock().canHarvestBlock(world, pos, player)) return null;
        if (MinecraftForge.EVENT_BUS.post(new BlockEvent.BreakEvent(world, pos, state, player))
                || world.getBlockState(pos) != state) return null;
        return state;
    }

    private static boolean packetOffsetFits(int coordinate, double center)
    {
        int offset = coordinate - (int) (float) center;
        return offset >= Byte.MIN_VALUE && offset <= Byte.MAX_VALUE;
    }

    private void affectEntity(Entity target, Vec3d center, float diameter)
    {
        if (target == projectile || target.world != world || !target.isEntityAlive() || target.isImmuneToExplosions()) return;
        if (target instanceof EntityPlayer && projectile.hasPlayerOwner()
                && (!(owner instanceof EntityPlayer) || !((EntityPlayer) target).canAttackPlayer((EntityPlayer) owner))) return;
        double distance = target.getDistance(center.x, center.y, center.z) / diameter;
        if (distance > 1) return;
        Vec3d offset = new Vec3d(target.posX - center.x, target.posY + target.getEyeHeight() - center.y,
                target.posZ - center.z);
        double exposure = (1.0 - distance) * world.getBlockDensity(center, target.getEntityBoundingBox());
        if (exposure <= 0) return;

        // Normalize the Vanilla explosion falloff so full exposure at the center deals the recipe's damage.
        float baseDamage = (float) (damage * (exposure * exposure + exposure) / 2.0);
        double packetKnockback = applyDamage(target, baseDamage, exposure);
        double knockback = packetKnockback;
        if (target instanceof EntityLivingBase)
            knockback = EnchantmentProtection.getBlastDamageReduction((EntityLivingBase) target, knockback);
        Vec3d direction = offset.normalize();
        Vec3d impulse = direction.scale(knockback);
        target.motionX += impulse.x;
        target.motionY += impulse.y;
        target.motionZ += impulse.z;
        if (target instanceof EntityPlayer)
        {
            EntityPlayer player = (EntityPlayer) target;
            if (!player.isSpectator() && (!player.isCreative() || !player.capabilities.isFlying))
                getPlayerKnockbackMap().put(player, direction.scale(packetKnockback));
        }
    }

    private double applyDamage(Entity target, float baseDamage, double exposure)
    {
        if (!(baseDamage > 0) || !Float.isFinite(baseDamage)) return exposure;
        DamageSource source = DamageSource.causeExplosionDamage(this);
        if (owner == null || owner.world != world || !(target instanceof EntityLivingBase)
                || !GrenadeConfig.traitsEnabled || snapshot.isEmpty())
        {
            target.attackEntityFrom(source, baseDamage);
            return exposure;
        }

        EntityLivingBase living = (EntityLivingBase) target;
        // Use one independent post-shot view per victim, shared by all the hit callbacks for that victim.
        ItemStack tool = snapshot.copy();
        List<ITrait> traits = attackTraits(tool);
        Set<ITrait> failed = new HashSet<>();
        float damage = baseDamage;
        float knockback = (float) exposure;
        boolean critical = false;
        for (ITrait trait : traits)
        {
            try { critical |= trait.isCriticalHit(tool, owner, living); }
            catch (RuntimeException e) { markFailed(trait, failed, e); }
        }
        for (ITrait trait : traits)
        {
            if (failed.contains(trait)) continue;
            try
            {
                float modified = trait.damage(tool, owner, living, baseDamage, damage, critical);
                if (Float.isFinite(modified)) damage = Math.max(0.0F, modified);
            }
            catch (RuntimeException e) { markFailed(trait, failed, e); }
        }
        if (critical) damage = (float) Math.min(Float.MAX_VALUE, damage * 1.5);
        for (ITrait trait : traits)
        {
            if (failed.contains(trait)) continue;
            try
            {
                float modified = trait.knockBack(tool, owner, living, damage, (float) exposure, knockback, critical);
                if (Float.isFinite(modified)) knockback = Math.max(0.0F, modified);
                trait.onHit(tool, owner, living, damage, critical);
            }
            catch (RuntimeException e) { markFailed(trait, failed, e); }
        }
        float health = living.getHealth();
        boolean hit = damage > 0 && living.attackEntityFrom(source, damage);
        if (hit)
        {
            float dealt = Math.max(0.0F, health - living.getHealth());
            for (ITrait trait : traits)
            {
                if (failed.contains(trait)) continue;
                try { trait.afterHit(tool, owner, living, dealt, critical, true); }
                catch (RuntimeException e) { markFailed(trait, failed, e); }
            }
        }
        return knockback;
    }

    private static List<ITrait> attackTraits(ItemStack stack)
    {
        try
        {
            List<ITrait> traits = TinkerUtil.getTraitsOrdered(stack);
            Set<String> blacklist = new HashSet<>();
            Collections.addAll(blacklist, GrenadeConfig.traitBlacklist);
            List<ITrait> allowed = new ArrayList<>();
            for (ITrait trait : traits)
                if (!blacklist.contains(trait.getIdentifier())) allowed.add(trait);
            return allowed;
        }
        catch (RuntimeException e)
        {
            LOGGER.warn("Could not read grenade hit traits", e);
            return Collections.emptyList();
        }
    }

    private static void markFailed(ITrait trait, Set<ITrait> failed, RuntimeException error)
    {
        failed.add(trait);
        LOGGER.warn("Grenade hit trait {} failed", trait.getClass().getName(), error);
    }

    private void sendPlayerPackets()
    {
        Vec3d center = getPosition();
        for (EntityPlayer player : world.playerEntities)
        {
            if (player instanceof EntityPlayerMP && player.getDistanceSq(center.x, center.y, center.z) < 4096.0)
            {
                ((EntityPlayerMP) player).connection.sendPacket(new SPacketExplosion(center.x, center.y, center.z,
                        strength, affectedBlockPositions, getPlayerKnockbackMap().get(player)));
            }
        }
    }
}
