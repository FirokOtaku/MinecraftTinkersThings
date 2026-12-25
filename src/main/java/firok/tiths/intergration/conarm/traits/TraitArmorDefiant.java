package firok.tiths.intergration.conarm.traits;

import c4.conarm.lib.armor.ArmorModifications;
import c4.conarm.lib.traits.AbstractArmorTraitLeveled;
import firok.tiths.util.TraitLevels;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;

import static firok.tiths.common.Keys.colorTraitDefiant;
import static firok.tiths.common.Keys.nameTraitDefiant;

/**
 * 反抗 - 护甲
 * 穿戴者身上每具有一种 debuff, 护甲提供的护甲值和护甲韧性值提高 10%
 */
public class TraitArmorDefiant extends AbstractArmorTraitLeveled
{
	public static final int MAX_LEVEL = 5;

	public TraitArmorDefiant(int level)
	{
		super(nameTraitDefiant, level <= 1 ? "" : String.valueOf(level), colorTraitDefiant, MAX_LEVEL, level);
	}

	@Override
	public ArmorModifications getModifications(EntityPlayer player, ArmorModifications mods, ItemStack armor, DamageSource source, double damage, int slot)
	{
		if (!TraitLevels.onceStack(player.world, player, armor, nameTraitDefiant + ".mods"))
		{
			return mods;
		}
		int debuffCount = 0;
		for (PotionEffect effect : player.getActivePotionEffects())
		{
			if (effect.getPotion().isBadEffect())
			{
				debuffCount++;
			}
		}
		if (debuffCount > 0)
		{
			int level = TraitLevels.armor(armor, nameTraitDefiant, MAX_LEVEL);
			double oldPerDebuff = 0.1 + (level - 1) * 0.02;
			float bonus = (float) (debuffCount * TraitLevels.remap(level, oldPerDebuff, 0.1));
			mods.addArmorMod(bonus);
			mods.addToughnessMod(bonus);
		}
		return mods;
	}
}
