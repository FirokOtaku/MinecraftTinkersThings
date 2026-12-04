package firok.tiths.entity.projectile;

import firok.tiths.common.tool.GrenadeData;
import firok.tiths.common.tool.GrenadeExplosion;
import firok.tiths.item.GrenadeItem;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.event.ForgeEventFactory;

import javax.annotation.Nullable;
import java.util.UUID;

public final class GrenadeProjectile extends Entity
{
    private static final DataParameter<ItemStack> VISUAL_STACK = EntityDataManager.createKey(
            GrenadeProjectile.class, DataSerializers.ITEM_STACK);
    private static final int OWNER_GRACE_TICKS = 5;
    private static final double GRAVITY = 0.04;
    private static final double SURFACE_EPSILON = 0.001;
    private static final double RESTITUTION = 0.45;
    private static final double BOUNCE_SPEED = 0.14;

    private UUID ownerId;
    private boolean playerOwner;
    private int ownerGrace;
    private int fuse;
    private double damage;
    private boolean soft;
    private ItemStack traitStack = ItemStack.EMPTY;
    private Vec3d clientTarget;
    private int clientLerpTicks;

    public GrenadeProjectile(World world)
    {
        super(world);
        setSize(0.25F, 0.25F);
        preventEntitySpawning = false;
    }

    public GrenadeProjectile(World world, @Nullable EntityLivingBase player, ItemStack stack, int afterShotRemaining,
                      Vec3d start, Vec3d direction)
    {
        this(world);
        ownerId = player == null ? null : player.getUniqueID();
        playerOwner = player instanceof EntityPlayer;
        ownerGrace = player == null ? 0 : OWNER_GRACE_TICKS;
        fuse = GrenadeData.fuse(stack);
        damage = GrenadeData.damage(stack);
        soft = GrenadeData.soft(stack);
        traitStack = GrenadeData.traitSnapshot(stack, afterShotRemaining);
        GrenadeItem.addTraitDurabilityView(traitStack);
        // Render from a separate stack so a trait cannot change what other clients see.
        ItemStack visual = stack.copy();
        GrenadeData.setRemaining(visual, afterShotRemaining);
        dataManager.set(VISUAL_STACK, visual);

        setPosition(start.x, start.y, start.z);
        double spread = 0.12 / Math.max(0.1, GrenadeData.accuracy(stack));
        direction = direction.normalize().add(rand.nextGaussian() * spread,
                rand.nextGaussian() * spread, rand.nextGaussian() * spread).normalize();
        Vec3d motion = direction.scale(GrenadeData.speed(stack) / 20.0);
        if (player instanceof EntityPlayer)
        {
            motion = motion.add(player.motionX, player.motionY, player.motionZ);
        }
        setMotion(motion);
    }

    @Override
    public boolean isInRangeToRenderDist(double distanceSq)
    {
        // The item's small collision box otherwise reduces the default render radius to 16 blocks.
        return distanceSq < 96.0 * 96.0 || super.isInRangeToRenderDist(distanceSq);
    }

    @Override
    protected void entityInit()
    {
        dataManager.register(VISUAL_STACK, ItemStack.EMPTY);
    }

    public ItemStack getVisualStack()
    {
        return dataManager.get(VISUAL_STACK);
    }

    @Override
    public void onUpdate()
    {
        super.onUpdate();
        if (world.isRemote)
        {
            if (clientLerpTicks > 0)
            {
                Vec3d position = getPositionVector();
                Vec3d next = position.add(clientTarget.subtract(position).scale(1.0 / clientLerpTicks--));
                setPosition(next.x, next.y, next.z);
            }
            return;
        }

        tickMotion();
        if (ownerGrace > 0) ownerGrace--;
        if (--fuse <= 0)
        {
            // Mark spent before mod callbacks so a failure cannot leave a ticking explosive behind.
            setDead();
            GrenadeExplosion.detonate(this, resolveOwner(), traitStack, damage, soft);
        }
    }

    private void tickMotion()
    {
        Vec3d velocity = new Vec3d(motionX, motionY - (hasNoGravity() ? 0 : GRAVITY), motionZ);
        Vec3d start = getPositionVector();
        Vec3d end = start.add(velocity);
        RayTraceResult blockHit = world.rayTraceBlocks(start, end, false, true, false);
        RayTraceResult entityHit = sweepLiving(start, blockHit == null ? end : blockHit.hitVec);
        RayTraceResult impact = entityHit != null ? entityHit : blockHit;
        if (impact != null && ForgeEventFactory.onProjectileImpact(this, impact))
        {
            // Ignoring an entity hit must not also ignore the block behind it.
            impact = entityHit != null && blockHit != null
                    && !ForgeEventFactory.onProjectileImpact(this, blockHit) ? blockHit : null;
        }

        if (impact != null)
        {
            Vec3d normal = surfaceNormal(impact, velocity);
            double approach = velocity.dotProduct(normal);
            end = impact.hitVec.add(normal.scale(SURFACE_EPSILON));
            if (approach < 0)
            {
                double bounce = -approach >= BOUNCE_SPEED ? RESTITUTION : 0;
                velocity = velocity.subtract(normal.scale((1 + bounce) * approach)).scale(0.82);
            }
        }
        setPosition(end.x, end.y, end.z);
        setMotion(velocity.scale(isInWater() ? 0.8 : 0.99));
    }

    @Nullable
    private RayTraceResult sweepLiving(Vec3d start, Vec3d end)
    {
        Vec3d sweep = end.subtract(start);
        RayTraceResult nearest = null;
        double nearestDistance = start.squareDistanceTo(end);
        for (EntityLivingBase target : world.getEntitiesWithinAABB(EntityLivingBase.class,
                getEntityBoundingBox().expand(sweep.x, sweep.y, sweep.z).grow(0.3)))
        {
            if (!target.isEntityAlive() || !target.canBeCollidedWith()
                    || ownerGrace > 0 && target.getUniqueID().equals(ownerId)) continue;
            RayTraceResult intersection = target.getEntityBoundingBox().grow(0.15).calculateIntercept(start, end);
            if (intersection == null) continue;
            double distance = start.squareDistanceTo(intersection.hitVec);
            if (distance < nearestDistance)
            {
                nearestDistance = distance;
                nearest = new RayTraceResult(target, intersection.hitVec);
                nearest.sideHit = intersection.sideHit;
            }
        }
        return nearest;
    }

    private static Vec3d surfaceNormal(RayTraceResult impact, Vec3d velocity)
    {
        EnumFacing face = impact.sideHit;
        Vec3d normal = face == null ? velocity.normalize().scale(-1) : new Vec3d(face.getDirectionVec());
        // An entity overlapping the start can yield the exit face of its bounding box.
        return normal.dotProduct(velocity) > 0 ? normal.scale(-1) : normal;
    }

    private void setMotion(Vec3d velocity)
    {
        motionX = velocity.x;
        motionY = velocity.y;
        motionZ = velocity.z;
    }

    public boolean hasPlayerOwner()
    {
        return playerOwner;
    }

    @Nullable
    private EntityLivingBase resolveOwner()
    {
        if (ownerId == null) return null;
        if (world instanceof net.minecraft.world.WorldServer)
        {
            Entity entity = ((net.minecraft.world.WorldServer) world).getEntityFromUuid(ownerId);
            if (entity instanceof EntityLivingBase) return (EntityLivingBase) entity;
        }
        EntityPlayer player = world.getPlayerEntityByUUID(ownerId);
        if (player == null && world.getMinecraftServer() != null)
            player = world.getMinecraftServer().getPlayerList().getPlayerByUUID(ownerId);
        return player;
    }

    @Override
    public void setPositionAndRotationDirect(double x, double y, double z, float yaw, float pitch,
                                             int increments, boolean teleport)
    {
        if (teleport)
        {
            setPosition(x, y, z);
            clientLerpTicks = 0;
        }
        else
        {
            clientTarget = new Vec3d(x, y, z);
            clientLerpTicks = 2;
        }
    }

    @Override
    protected void readEntityFromNBT(NBTTagCompound tag)
    {
        ownerId = tag.hasUniqueId("Owner") ? tag.getUniqueId("Owner") : null;
        playerOwner = tag.getBoolean("PlayerOwner");
        ownerGrace = tag.getInteger("OwnerGrace");
        fuse = tag.getInteger("Fuse");
        damage = tag.getDouble("Damage");
        soft = tag.getBoolean("Soft");
        traitStack = new ItemStack(tag.getCompoundTag("TraitStack"));
        dataManager.set(VISUAL_STACK, new ItemStack(tag.getCompoundTag("VisualStack")));
    }

    @Override
    protected void writeEntityToNBT(NBTTagCompound tag)
    {
        if (ownerId != null) tag.setUniqueId("Owner", ownerId);
        tag.setBoolean("PlayerOwner", playerOwner);
        tag.setInteger("OwnerGrace", ownerGrace);
        tag.setInteger("Fuse", fuse);
        tag.setDouble("Damage", damage);
        tag.setBoolean("Soft", soft);
        tag.setTag("TraitStack", traitStack.writeToNBT(new NBTTagCompound()));
        tag.setTag("VisualStack", getVisualStack().writeToNBT(new NBTTagCompound()));
    }
}
