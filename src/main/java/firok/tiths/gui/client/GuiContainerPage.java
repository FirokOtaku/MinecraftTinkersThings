package firok.tiths.gui.client;

import firok.tiths.gui.ContainerPage;
import firok.tiths.item.IPage;
import firok.tiths.item.ItemLangPage;
import firok.tiths.util.Colors;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class GuiContainerPage extends GuiContainer
{
    private static final int PAGE_WIDTH = 256;
    private static final int PAGE_HEIGHT = 160;
    private static final int TEXT_LEFT = 30;
    private static final int TEXT_TOP = 30;
    private static final int TEXT_WIDTH = 196;

    private final ItemStack stack;
    private final IPage ipage;

    public GuiContainerPage(ContainerPage inventorySlotsIn)
    {
        super(inventorySlotsIn);
        this.xSize = PAGE_WIDTH;
        this.ySize = PAGE_HEIGHT;

        ItemStack heldStack = inventorySlotsIn.stack;
        if (heldStack.getItem() instanceof ItemLangPage)
        {
            this.stack = heldStack;
            this.ipage = (ItemLangPage) heldStack.getItem();
        }
        else
        {
            this.stack = ItemStack.EMPTY;
            this.ipage = null;
        }
    }

    @Override
    public void updateScreen()
    {
        super.updateScreen();
        if (ipage == null || !inventorySlots.canInteractWith(mc.player)) mc.player.closeScreen();
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks)
    {
        drawDefaultBackground();
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY)
    {
        GlStateManager.color(1.0F, 1.0F, 1.0F);

        if (ipage == null || stack.isEmpty()) return;

        ResourceLocation background = ipage.getBackground(stack);
        if (background == null)
        {
            background = new ResourceLocation("tiths", "textures/gui/page1.png");
        }
        this.mc.getTextureManager().bindTexture(background);
        drawModalRectWithCustomSizedTexture(guiLeft, guiTop, 0, 0, xSize, ySize, PAGE_WIDTH, PAGE_HEIGHT);
    }

    @Override
    protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY)
    {
        if (ipage == null || stack.isEmpty()) return;

        String text = ipage.getText(stack);
        if (text == null || text.trim().isEmpty()) text = I18n.format("gui.tiths.page.empty");
        fontRenderer.drawSplitString(text, TEXT_LEFT, TEXT_TOP, TEXT_WIDTH, Colors.Black);
    }
}
