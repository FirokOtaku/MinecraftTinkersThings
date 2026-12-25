package firok.tiths.intergration.conarm.traits;

import c4.conarm.lib.traits.AbstractArmorTraitLeveled;
import firok.tiths.common.config.ArmorTraitConfigs;
import firok.tiths.util.TraitLevels;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;

import static firok.tiths.common.Keys.colorTraitWarmSoft;
import static firok.tiths.common.Keys.nameTraitWarmSoft;

/**
 * 温软 - 护甲
 */
public class TraitArmorWarmSoft extends AbstractArmorTraitLeveled
{
	public static final int MAX_LEVEL = 3;

	public TraitArmorWarmSoft(int level)
	{
		super(nameTraitWarmSoft, colorTraitWarmSoft, MAX_LEVEL, level);
	}

	/**
	 * 按该件护甲自身等级施加对应栏位的醒来增益。显示药水等级 = trait 等级，放大器 = L - 1。
	 */
	public static void applyWakeBuff(EntityPlayer player, ItemStack armor, EntityEquipmentSlot slot)
	{
		if (player == null || armor == null || armor.isEmpty() || slot == null) return;
		if (!TraitLevels.present(armor, nameTraitWarmSoft + "_armor")) return;

		int level = TraitLevels.armor(armor, nameTraitWarmSoft, MAX_LEVEL);
		int amplifier = Math.max(0, level - 1);
		int duration = ArmorTraitConfigs.duration_warm_soft;
		if (duration <= 0) return;

		switch (slot)
		{
			case HEAD:
				player.addPotionEffect(new PotionEffect(MobEffects.HASTE, duration, amplifier));
				break;
			case CHEST:
				player.addPotionEffect(new PotionEffect(MobEffects.RESISTANCE, duration, amplifier));
				player.addPotionEffect(new PotionEffect(MobEffects.STRENGTH, duration, amplifier));
				break;
			case LEGS:
				player.addPotionEffect(new PotionEffect(MobEffects.JUMP_BOOST, duration, amplifier));
				break;
			case FEET:
				player.addPotionEffect(new PotionEffect(MobEffects.SPEED, duration, amplifier));
				break;
			default:
				break;
		}
	}
}
