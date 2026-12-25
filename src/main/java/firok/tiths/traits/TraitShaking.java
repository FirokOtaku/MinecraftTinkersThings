package firok.tiths.traits;

import firok.tiths.common.SoundEvents;
import firok.tiths.util.TraitLevels;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.MobEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.SoundCategory;
import slimeknights.tconstruct.library.traits.AbstractTraitLeveled;
import slimeknights.tconstruct.library.utils.TagUtil;
import slimeknights.tconstruct.library.utils.Tags;

import static firok.tiths.common.Keys.colorTraitShaking;
import static firok.tiths.common.Keys.nameTraitShaking;

// 撼击
public class TraitShaking extends AbstractTraitLeveled
{
	public static final int MAX_LEVEL = 3;
	private static final String NBT_STATS = "tiths_shaking_stats";

	public TraitShaking(int level)
	{
		super(nameTraitShaking, level <= 1 ? "" : String.valueOf(level), colorTraitShaking, MAX_LEVEL, level);
	}

	@Override
	public void afterHit(ItemStack tool, EntityLivingBase player, EntityLivingBase target, float damageDealt, boolean wasCritical, boolean wasHit)
	{
		super.afterHit(tool, player, target, damageDealt, wasCritical, wasHit);

		if (wasHit && player.isServerWorld())
		{
			if (!TraitLevels.once(player.world, target, nameTraitShaking)) return;
			int level = TraitLevels.tool(tool, name, MAX_LEVEL);
			double knock = TraitLevels.remap(level, 0.4 * level, 0.4);
			target.motionX = target.motionZ = 0;
			target.motionY = ((target.motionY <= 0) ? knock : (target.motionY + knock));
			target.isAirBorne = true;
			target.addPotionEffect(new PotionEffect(MobEffects.SLOWNESS, 30, 2));
			target.addPotionEffect(new PotionEffect(MobEffects.WEAKNESS, 30, 2));

			target.world.playSound(null, target.getPosition(), SoundEvents.effectShake, SoundCategory.MASTER, 0.7f, 1);
		}
	}

	@Override
	public void applyEffect(NBTTagCompound rootCompound, NBTTagCompound modifierTag)
	{
		super.applyEffect(rootCompound, modifierTag);
		if (modifierTag.getBoolean(NBT_STATS)) return;

		NBTTagCompound tag = TagUtil.getToolTag(rootCompound);
		float speed = tag.getFloat(Tags.ATTACKSPEEDMULTIPLIER);
		float mineSpeed = tag.getFloat(Tags.MININGSPEED);

		speed *= 0.85f;
		mineSpeed *= 0.85f;

		tag.setFloat(Tags.ATTACKSPEEDMULTIPLIER, speed);
		tag.setFloat(Tags.MININGSPEED, mineSpeed);
		modifierTag.setBoolean(NBT_STATS, true);
	}
}
