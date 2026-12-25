package firok.tiths.util;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;
import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import slimeknights.tconstruct.library.utils.TinkerUtil;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/**
 * 读取匠魂 / ConArm 已经写好的 modifier level，并保证同一 tick、同一实体只结算一次。
 * 不改 {@code AbstractTraitLeveled} 的累加方式。
 */
public final class TraitLevels
{
	private static final Map<String, Long> ONCE = new HashMap<>();

	private TraitLevels() {}

	public static int clamp(int level, int maxLevel)
	{
		if (level <= 0) return 1;
		if (maxLevel < 1) maxLevel = 1;
		return level > maxLevel ? maxLevel : level;
	}

	public static boolean present(ItemStack stack, String modifierId)
	{
		if (stack == null || stack.isEmpty() || modifierId == null) return false;
		NBTTagCompound tag = TinkerUtil.getModifierTag(stack, modifierId);
		return tag != null && !tag.getKeySet().isEmpty();
	}

	/**
	 * 工具或护甲上的逻辑 modifier 键。没有标签时返回 0；有标签但 level 缺失 / 为 0 时按 1。
	 */
	public static int of(ItemStack stack, String modifierId, int maxLevel)
	{
		if (!present(stack, modifierId)) return 0;
		int level = new ModifierNBT(TinkerUtil.getModifierTag(stack, modifierId)).level;
		return clamp(level, maxLevel);
	}

	/** 特性钩子已经进入时使用：至少为 1，并夹到 maxLevel。 */
	public static int tool(ItemStack stack, String modifierId, int maxLevel)
	{
		int level = of(stack, modifierId, maxLevel);
		return level <= 0 ? 1 : level;
	}

	public static int armor(ItemStack stack, String logicalName, int maxLevel)
	{
		return tool(stack, logicalName + "_armor", maxLevel);
	}

	public static double chance(double value)
	{
		if (value < 0) return 0;
		if (value > 1) return 1;
		return value;
	}

	/**
	 * 1 级相对 2 级的效果比例。2 级等于旧公式的 1 级；3 级及以上沿用旧公式。
	 */
	public static final double LEVEL1_RATIO = 0.7;

	/**
	 * 把旧的按等级公式改写成：L=2 取旧 L=1，L=1 取旧 L=1 的 {@link #LEVEL1_RATIO}，L>=3 原样返回 oldAtThisLevel。
	 */
	public static double remap(int level, double oldAtThisLevel, double oldAtLevel1)
	{
		if (level >= 3) return oldAtThisLevel;
		if (level == 2) return oldAtLevel1;
		return oldAtLevel1 * LEVEL1_RATIO;
	}

	/**
	 * 整数效果的同一映射。1 级四舍五入；若旧 1 级为正而四舍五入得到 0，则保留 1，避免默认值为 1 时特性失效。
	 */
	public static int remapInt(int level, int oldAtThisLevel, int oldAtLevel1)
	{
		if (level >= 3) return oldAtThisLevel;
		if (level == 2) return oldAtLevel1;
		if (oldAtLevel1 <= 0) return 0;
		int value = (int) Math.round(oldAtLevel1 * LEVEL1_RATIO);
		return value < 1 ? 1 : value;
	}

	/**
	 * 同一世界 tick、同一实体、同一键只返回 true 一次。
	 */
	public static boolean once(World world, Entity entity, String key)
	{
		if (world == null || entity == null || key == null) return true;
		long time = world.getTotalWorldTime();
		String stamp = System.identityHashCode(world) + ":" + entity.getEntityId() + ":" + key;
		Long previous = ONCE.get(stamp);
		if (previous != null && previous == time) return false;
		ONCE.put(stamp, time);
		if (ONCE.size() > 4096) prune(time);
		return true;
	}

	public static boolean onceSlot(World world, Entity entity, int slot, String key)
	{
		return once(world, entity, slot + ":" + key);
	}

	public static boolean onceStack(World world, Entity entity, ItemStack stack, String key)
	{
		int id = stack == null ? 0 : System.identityHashCode(stack);
		return once(world, entity, id + ":" + key);
	}

	/**
	 * 玩家本 tick 是否尚未结算该光环。服务端会挂上 1 tick 隐藏药水作为标记。
	 * 工具与护甲应使用不同的 key / 药水，避免互相吞掉。
	 */
	public static boolean beginAuraTick(Entity entity, Potion marker, String key)
	{
		if (entity == null) return false;
		World world = entity.world;
		if (!world.isRemote && marker != null && entity instanceof EntityLivingBase
				&& ((EntityLivingBase) entity).isPotionActive(marker))
		{
			return false;
		}
		if (!once(world, entity, key)) return false;
		if (!world.isRemote && marker != null && entity instanceof EntityLivingBase)
		{
			((EntityLivingBase) entity).addPotionEffect(new PotionEffect(marker, 1, 0, false, false));
		}
		return true;
	}

	private static void prune(long time)
	{
		Iterator<Map.Entry<String, Long>> iter = ONCE.entrySet().iterator();
		while (iter.hasNext())
		{
			Map.Entry<String, Long> entry = iter.next();
			if (entry.getValue() == null || entry.getValue() < time - 2) iter.remove();
		}
	}
}
