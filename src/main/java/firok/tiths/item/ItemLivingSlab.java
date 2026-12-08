package firok.tiths.item;

import firok.tiths.common.Blocks;
import net.minecraft.block.Block;
import net.minecraft.item.ItemSlab;

/** Uses vanilla slab merging and placement rather than a generic ItemBlock. */
public class ItemLivingSlab extends ItemSlab
{
    public ItemLivingSlab(Block block)
    {
        super(block, Blocks.livingSlab, Blocks.livingDoubleSlab);
    }
}
