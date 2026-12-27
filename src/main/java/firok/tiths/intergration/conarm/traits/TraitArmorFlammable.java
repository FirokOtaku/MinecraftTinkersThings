package firok.tiths.intergration.conarm.traits;

import c4.conarm.common.armor.utils.ArmorHelper;
import c4.conarm.lib.traits.AbstractArmorTrait;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;

import static firok.tiths.common.Keys.colorTraitFlammable;
import static firok.tiths.common.Keys.nameTraitFlammable;
import static firok.tiths.util.Predicates.canTick;

/**
 * 可燃 - 护甲
 */
public class TraitArmorFlammable extends AbstractArmorTrait
{
    public TraitArmorFlammable()
    {
        super(nameTraitFlammable, colorTraitFlammable);
    }

    @Override
    public void onArmorTick(ItemStack tool, World world, EntityPlayer player)
    {
        if (!world.isRemote && canTick(world, 5, 0) && player.isBurning())
        {
            player.setFire(4);
            ArmorHelper.damageArmor(tool, DamageSource.ON_FIRE, 1, player);
        }
    }
}
