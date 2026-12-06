package firok.tiths.client.book;

import firok.tiths.common.tool.GrenadeData;
import firok.tiths.util.InnerActions;
import net.minecraft.init.Items;
import net.minecraft.util.NonNullList;
import slimeknights.tconstruct.tools.TinkerMaterials;
import slimeknights.tconstruct.tools.TinkerTools;

import java.util.Arrays;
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
    // Leave room for the book's page number below the recipe diagram.
    private static final int RECIPE_BOTTOM_MARGIN = 24;
    private String recipe;
    private String grenadeExample;
    private String description;

    @Override
    public void build(BookData book, ArrayList<BookElement> list, boolean rightSide)
    {
        addTitle(list, title);
        if (grenadeExample != null)
        {
            buildGrenadeExample(book, list);
            return;
        }
        IRecipe crafting = ForgeRegistries.RECIPES.getValue(new ResourceLocation(recipe));
        if (!(crafting instanceof IShapedRecipe)) return;

        IShapedRecipe shaped = (IShapedRecipe) crafting;
        int width = shaped.getRecipeWidth();
        int height = shaped.getRecipeHeight();
        int left = (GuiBook.PAGE_WIDTH - (width + 2) * SLOT_STEP) / 2;
        int top = GuiBook.PAGE_HEIGHT - height * SLOT_STEP - RECIPE_BOTTOM_MARGIN;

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

    private void buildGrenadeExample(BookData book, ArrayList<BookElement> list)
    {
        ItemStack plate = TinkerTools.largePlate.getItemstackWithMaterial(TinkerMaterials.wood);
        ItemStack arrowhead = TinkerTools.arrowHead.getItemstackWithMaterial(TinkerMaterials.flint);
        ItemStack pack = GrenadeData.buildPack(plate, Arrays.asList(arrowhead, arrowhead, arrowhead, arrowhead));
        boolean packPage = "pack".equals(grenadeExample);
        NonNullList<ItemStack> grid = NonNullList.withSize(9, ItemStack.EMPTY);
        ItemStack result;
        if (packPage)
        {
            grid.set(4, plate);
            for (int corner : new int[] {0, 2, 6, 8}) grid.set(corner, arrowhead);
            result = pack;
        }
        else
        {
            grid.set(0, pack);
            grid.set(1, new ItemStack(Items.GUNPOWDER));
            grid.set(2, new ItemStack(Items.GUNPOWDER));
            grid.set(3, new ItemStack(Items.STRING));
            result = GrenadeData.createGrenade(pack, 2, 1);
        }

        int left = (GuiBook.PAGE_WIDTH - 5 * SLOT_STEP) / 2;
        int top = GuiBook.PAGE_HEIGHT - 3 * SLOT_STEP - RECIPE_BOTTOM_MARGIN;
        if (description != null)
            list.add(new ElementText(0, 20, GuiBook.PAGE_WIDTH, top - 20, new TextData(description)));
        for (int slot = 0; slot < grid.size(); slot++)
        {
            int x = left + slot % 3 * SLOT_STEP;
            int y = top + slot / 3 * SLOT_STEP;
            addSlot(book, list, x, y);
            if (!grid.get(slot).isEmpty()) list.add(new ElementItem(x + 3, y + 3, 1F, grid.get(slot)));
        }
        int resultY = top + SLOT_STEP;
        list.add(new ElementText(left + 3 * SLOT_STEP + 6, resultY + 7, SLOT_STEP, 9, new TextData("→")));
        int resultX = left + 4 * SLOT_STEP;
        addSlot(book, list, resultX, resultY);
        list.add(new ElementItem(resultX + 3, resultY + 3, 1F, result));
    }

    private static void addSlot(BookData book, ArrayList<BookElement> list, int x, int y)
    {
        list.add(new ElementImage(x, y, -1, -1, ContentModifier.IMG_SLOT_1));
        list.add(new ElementImage(x, y, -1, -1, ContentModifier.IMG_SLOT_1, book.appearance.slotColor));
    }
}
