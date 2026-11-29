package firok.tiths.client.book;

import firok.tiths.util.InnerActions;
import net.minecraft.block.Block;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.crafting.IShapedRecipe;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import slimeknights.mantle.client.book.data.BookData;
import slimeknights.mantle.client.book.data.element.TextData;
import slimeknights.mantle.client.gui.book.GuiBook;
import slimeknights.mantle.client.gui.book.element.BookElement;
import slimeknights.mantle.client.gui.book.element.ElementImage;
import slimeknights.mantle.client.gui.book.element.ElementItem;
import slimeknights.mantle.client.gui.book.element.ElementText;
import slimeknights.tconstruct.library.book.content.ContentModifier;

import java.util.ArrayList;

@SideOnly(Side.CLIENT)
public class ContentRecipe extends ContentBase
{
    public static final String ID = "tiths_recipe";
    private static final int SLOT_STEP = 24;
    private String recipe;

    @Override
    public void build(BookData book, ArrayList<BookElement> list, boolean rightSide)
    {
        addTitle(list, title);
        IRecipe crafting = ForgeRegistries.RECIPES.getValue(new ResourceLocation(recipe));
        if (!(crafting instanceof IShapedRecipe)) return;

        IShapedRecipe shaped = (IShapedRecipe) crafting;
        int width = shaped.getRecipeWidth();
        int height = shaped.getRecipeHeight();
        int left = (GuiBook.PAGE_WIDTH - (width + 2) * SLOT_STEP) / 2;
        int top = GuiBook.PAGE_HEIGHT - height * SLOT_STEP - 4;

        ItemStack output = crafting.getRecipeOutput();
        ArrayList<String> tooltip = new ArrayList<>();
        InnerActions.addInformation(Block.getBlockFromItem(output.getItem()), tooltip, ITooltipFlag.TooltipFlags.NORMAL);
        if (!tooltip.isEmpty())
        {
            TextData text = new TextData(String.join("\n", tooltip));
            list.add(new ElementText(0, 20, GuiBook.PAGE_WIDTH, top - 20, text));
        }

        for (int row = 0; row < height; row++)
        {
            for (int column = 0; column < width; column++)
            {
                int x = left + column * SLOT_STEP;
                int y = top + row * SLOT_STEP;
                addSlot(book, list, x, y);
                ItemStack[] matches = crafting.getIngredients().get(row * width + column).getMatchingStacks();
                if (matches.length > 0)
                {
                    list.add(new ElementItem(x + 3, y + 3, 1F, matches));
                }
            }
        }

        int arrowX = left + width * SLOT_STEP;
        int resultY = top + (height - 1) * SLOT_STEP / 2;
        list.add(new ElementText(arrowX + 6, resultY + 7, SLOT_STEP, 9, new TextData("→")));
        addSlot(book, list, arrowX + SLOT_STEP, resultY);
        list.add(new ElementItem(arrowX + SLOT_STEP + 3, resultY + 3, 1F, output));
    }

    private static void addSlot(BookData book, ArrayList<BookElement> list, int x, int y)
    {
        list.add(new ElementImage(x, y, -1, -1, ContentModifier.IMG_SLOT_1));
        list.add(new ElementImage(x, y, -1, -1, ContentModifier.IMG_SLOT_1, book.appearance.slotColor));
    }
}
