package firok.tiths.intergration.conarm.traits;

import c4.conarm.lib.traits.AbstractArmorTrait;
import firok.tiths.common.Potions;
import firok.tiths.util.TraitLevels;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

import static firok.tiths.common.Keys.colorTraitRadiant;
import static firok.tiths.common.Keys.nameTraitRadiant;
import static firok.tiths.traits.TraitRadiant.*;

/**
 * 辉耀 - 护甲
 */
public class TraitArmorRadiant extends AbstractArmorTrait
{
    public TraitArmorRadiant()
    {
        super(nameTraitRadiant, colorTraitRadiant);
    }

    @Override
    public void onArmorTick(ItemStack tool, World world, EntityPlayer player)
    {
        if (checkBurn(world) && TraitLevels.beginAuraTick(player, Potions.hidden_tick_radiant_armor, nameTraitRadiant + ".armor.burn"))
        {
            burn(world, player);
        }

        if (checkParticle(world) && TraitLevels.once(world, player, nameTraitRadiant + ".armor.particle"))
        {
            particle(world, player, world.rand);
        }
    }
}
