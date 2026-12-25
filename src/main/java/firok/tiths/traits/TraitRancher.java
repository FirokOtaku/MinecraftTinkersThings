package firok.tiths.traits;

import firok.tiths.util.TraitLevels;
import slimeknights.tconstruct.library.traits.AbstractTraitLeveled;

import static firok.tiths.common.Keys.colorTraitRancher;
import static firok.tiths.common.Keys.nameTraitRancher;

/**
 * 牧场主
 */
public class TraitRancher extends AbstractTraitLeveled
{
	public static final int MAX_LEVEL = 3;
	public static final double BASE_RATE = 0.4;

	public TraitRancher(int level)
	{
		super(nameTraitRancher, level <= 1 ? "" : String.valueOf(level), colorTraitRancher, MAX_LEVEL, level);
	}

	public static double rate(int level)
	{
		double oldRate = BASE_RATE + (level - 1) * 0.1;
		return TraitLevels.chance(TraitLevels.remap(level, oldRate, BASE_RATE));
	}
}
