package firok.tiths.gui.client;

import firok.tiths.TinkersThings;
import firok.tiths.gui.ContainerFragmentationPackProcessor;
import firok.tiths.tile.TEFragmentationPackProcessor;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.util.Collections;

import static firok.tiths.tile.TEFragmentationPackProcessor.*;

@SideOnly(Side.CLIENT)
public class GuiContainerFragmentationPackProcessor extends GuiContainer
{
    private static final ResourceLocation TEXTURE = TinkersThings.resource("textures/gui/fragmentation_pack_processor.png");
    private static final int GAUGE_X = 110;
    private static final int GAUGE_Y = 58;
    private static final int GAUGE_WIDTH = 28;
    private static final int GAUGE_HEIGHT = 8;
    private final TEFragmentationPackProcessor processor;
    private final InventoryPlayer playerInventory;

    public GuiContainerFragmentationPackProcessor(InventoryPlayer inventory, TEFragmentationPackProcessor processor)
    {
        super(new ContainerFragmentationPackProcessor(inventory, processor));
        this.processor = processor;
        this.playerInventory = inventory;
        xSize = 194;
        ySize = 202;
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks)
    {
        drawDefaultBackground();
        super.drawScreen(mouseX, mouseY, partialTicks);
        renderHoveredToolTip(mouseX, mouseY);
        if (isPointInRegion(GAUGE_X, GAUGE_Y, GAUGE_WIDTH, GAUGE_HEIGHT, mouseX, mouseY))
        {
            int state = processor.getField(STATE_FIELD);
            if (state == BLOCKED)
            {
                drawHoveringText(Collections.singletonList(I18n.format("gui.tiths.fragmentation_pack_processor.blocked")), mouseX, mouseY);
            }
            else if (state == PROCESSING)
            {
                drawHoveringText(Collections.singletonList(I18n.format("gui.tiths.fragmentation_pack_processor.progress",
                        processor.getField(PROGRESS_FIELD) / 10)), mouseX, mouseY);
            }
        }
    }

    @Override
    protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY)
    {
        fontRenderer.drawString(processor.getDisplayName().getFormattedText(), 13, 11, 0xF5E3C0);
        fontRenderer.drawString(playerInventory.getDisplayName().getUnformattedText(), 17, 111, 0xB3CDD1);
    }

    @Override
    protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY)
    {
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        mc.getTextureManager().bindTexture(TEXTURE);
        drawTexturedModalRect(guiLeft, guiTop, 0, 0, xSize, ySize);
        int state = processor.getField(STATE_FIELD);
        int width = state == BLOCKED ? GAUGE_WIDTH : processor.getField(PROGRESS_FIELD) * GAUGE_WIDTH / PROGRESS_SCALE;
        if (width > 0)
        {
            int textureY = state == BLOCKED ? GAUGE_HEIGHT : 0;
            drawTexturedModalRect(guiLeft + GAUGE_X, guiTop + GAUGE_Y, 194, textureY, width, GAUGE_HEIGHT);
        }
    }
}
