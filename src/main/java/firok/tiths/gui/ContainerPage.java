package firok.tiths.gui;

import firok.tiths.item.ItemLangPage;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;

public class ContainerPage extends Container
{
    public final EntityPlayer player;
    public final EnumHand hand;
    public final ItemStack stack;

    public ContainerPage(EntityPlayer player)
    {
        this(player, EnumHand.MAIN_HAND.ordinal());
    }

    public ContainerPage(EntityPlayer player, int handOrdinal)
    {
        super();
        this.player = player;
        this.hand = handOrdinal == EnumHand.OFF_HAND.ordinal() ? EnumHand.OFF_HAND : EnumHand.MAIN_HAND;
        this.stack = player.getHeldItem(hand);
    }

    @Override
    public boolean canInteractWith(EntityPlayer player)
    {
        return player == this.player && player.isEntityAlive()
                && !stack.isEmpty() && stack.getItem() instanceof ItemLangPage
                && player.getHeldItem(hand) == stack;
    }
}
