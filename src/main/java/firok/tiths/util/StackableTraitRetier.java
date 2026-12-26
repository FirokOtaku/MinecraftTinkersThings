package firok.tiths.util;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import static firok.tiths.common.Keys.*;

/**
 * 可叠加特性在基底部件上改为 2 级变体。
 * 1 级 id 保持不变；仅工具头部、弓臂、护甲核心在注册时替换为 {@code xxx2}。
 * 不处理 {@code champing1} / {@code warm_soft1} 这类 1 级本身带数字后缀的 id。
 */
public final class StackableTraitRetier
{
	private static final Set<String> LEVEL1_IDS;

	static
	{
		Set<String> ids = new HashSet<>();
		ids.add(nameTraitSharpBlade);
		ids.add(nameTraitInductance);
		ids.add(nameTraitDragonKiller);
		ids.add(nameTraitThunderWaving);
		ids.add(nameTraitStarDashing);
		ids.add(nameTraitSunPower);
		ids.add(nameTraitMoonPower);
		ids.add(nameTraitVitality);
		ids.add(nameTraitShaking);
		ids.add(nameTraitPeaceEnergetic);
		ids.add(nameTraitDecoying);
		ids.add(nameTraitFarmer);
		ids.add(nameTraitRancher);
		ids.add(nameTraitLifting);
		LEVEL1_IDS = Collections.unmodifiableSet(ids);
	}

	private StackableTraitRetier() {}

	public static boolean isLevel1(String traitName)
	{
		return traitName != null && LEVEL1_IDS.contains(traitName);
	}

	public static String toLevel2(String traitName)
	{
		return isLevel1(traitName) ? traitName + "2" : traitName;
	}

	/**
	 * 返回新数组，不改写入参。用于头部 / 弓臂 / 核心。
	 */
	public static String[] forBasePart(String[] traitNames)
	{
		if (traitNames == null || traitNames.length == 0) return traitNames;

		String[] retiered = new String[traitNames.length];
		for (int i = 0; i < traitNames.length; i++)
		{
			retiered[i] = toLevel2(traitNames[i]);
		}
		return retiered;
	}
}
