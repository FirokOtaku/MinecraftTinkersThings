package firok.tiths.traits;

import firok.tiths.common.DamageSources;
import firok.tiths.common.config.TraitConfigs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.util.Constants;
import slimeknights.tconstruct.library.traits.AbstractTrait;
import slimeknights.tconstruct.library.utils.TagUtil;
import slimeknights.tconstruct.library.utils.ToolHelper;

import java.util.UUID;

import static firok.tiths.common.Keys.colorTraitParasiticSeed;
import static firok.tiths.common.Keys.nameTraitParasiticSeed;

/**
 * 寄生种子
 * <p>
 * Pending parasitic marks are stored on the tool ExtraTag as list {@code parasitic_seed}:
 * each compound has target UUID ({@code target}) and due world tick ({@code tick}).
 * Settlement only runs while the tool is held in a hand.
 */
public class TraitParasiticSeed extends AbstractTrait
{
    private static final String TAG_MARKS = "parasitic_seed";
    private static final String TAG_TARGET = "target";
    private static final String TAG_TICK = "tick";

    public TraitParasiticSeed()
    {
        super(nameTraitParasiticSeed, colorTraitParasiticSeed);
    }

    @Override
    public void afterHit(ItemStack tool, EntityLivingBase player, EntityLivingBase target, float damageDealt, boolean wasCritical, boolean wasHit)
    {
        if (player.world.isRemote || !wasHit || target == null || target == player || !target.isEntityAlive())
        {
            return;
        }
        if (ToolHelper.isBroken(tool))
        {
            return;
        }

        NBTTagList marks = getMarks(tool);
        UUID targetId = target.getUniqueID();
        int stacks = 0;
        for (int i = 0; i < marks.tagCount(); i++)
        {
            NBTTagCompound mark = marks.getCompoundTagAt(i);
            if (mark.hasUniqueId(TAG_TARGET) && targetId.equals(mark.getUniqueId(TAG_TARGET)))
            {
                stacks++;
            }
        }
        if (stacks >= TraitConfigs.max_stack_parasitic_seed)
        {
            return;
        }

        NBTTagCompound mark = new NBTTagCompound();
        mark.setUniqueId(TAG_TARGET, targetId);
        mark.setLong(TAG_TICK, player.world.getTotalWorldTime() + TraitConfigs.delay_parasitic_seed);
        marks.appendTag(mark);
        setMarks(tool, marks);
    }

    @Override
    public void onUpdate(ItemStack tool, World world, Entity entity, int itemSlot, boolean isSelected)
    {
        if (world.isRemote || !(world instanceof WorldServer) || !(entity instanceof EntityLivingBase))
        {
            return;
        }
        if (!isHeld(tool, (EntityLivingBase) entity, isSelected))
        {
            return;
        }

        NBTTagList marks = getMarks(tool);
        if (marks.tagCount() == 0)
        {
            return;
        }

        EntityLivingBase wielder = (EntityLivingBase) entity;
        WorldServer server = (WorldServer) world;
        long now = world.getTotalWorldTime();
        float amount = (float) TraitConfigs.amount_parasitic_seed;
        boolean dirty = false;

        for (int i = marks.tagCount() - 1; i >= 0; i--)
        {
            NBTTagCompound mark = marks.getCompoundTagAt(i);
            if (!mark.hasUniqueId(TAG_TARGET) || !mark.hasKey(TAG_TICK, Constants.NBT.TAG_LONG))
            {
                marks.removeTag(i);
                dirty = true;
                continue;
            }
            if (now < mark.getLong(TAG_TICK))
            {
                continue;
            }

            UUID targetId = mark.getUniqueId(TAG_TARGET);
            marks.removeTag(i);
            dirty = true;

            Entity found = server.getEntityFromUuid(targetId);
            if (!(found instanceof EntityLivingBase) || !found.isEntityAlive())
            {
                continue;
            }

            EntityLivingBase living = (EntityLivingBase) found;
            living.hurtResistantTime = 0;
            if (living.attackEntityFrom(DamageSources.ParasiticSeed(wielder), amount))
            {
                wielder.heal(amount);
            }
        }

        if (dirty)
        {
            setMarks(tool, marks);
        }
    }

    private static boolean isHeld(ItemStack tool, EntityLivingBase entity, boolean isSelected)
    {
        if (isSelected)
        {
            return true;
        }
        return entity.getHeldItemOffhand() == tool;
    }

    private static NBTTagList getMarks(ItemStack tool)
    {
        NBTTagCompound extra = TagUtil.getExtraTag(tool);
        return extra.getTagList(TAG_MARKS, Constants.NBT.TAG_COMPOUND);
    }

    private static void setMarks(ItemStack tool, NBTTagList marks)
    {
        NBTTagCompound extra = TagUtil.getExtraTag(tool);
        if (marks.tagCount() == 0)
        {
            extra.removeTag(TAG_MARKS);
        }
        else
        {
            extra.setTag(TAG_MARKS, marks);
        }
        TagUtil.setExtraTag(tool, extra);
    }
}
