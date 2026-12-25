package firok.tiths.potion;

/**
 * 隐藏效果 - 用于标记某个状态效果已经 tick 过一次, 避免重复 tick
 */
public class PotionHiddenTick extends BasePotion
{
	public PotionHiddenTick()
	{
		super(null, false, 0, false);
	}
}
