package firok.tiths.gui;

import firok.tiths.gui.client.GuiContainerFragmentationPackProcessor;
import firok.tiths.gui.client.GuiContainerGemBrewingStand;
import firok.tiths.gui.client.GuiContainerPage;
import firok.tiths.tile.TEFragmentationPackProcessor;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.IGuiHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class Guis implements IGuiHandler
{
    public static final int GUI_PAGE = 1;
    public static final int GUI_GEM_BREWING_STAND = 2;
    public static final int GUI_FRAGMENTATION_PACK_PROCESSOR = 3;

    private static Guis instance;

    public Guis() {}

    public static Guis getInstance()
    {
        if (instance == null)
        {
            instance = new Guis();
        }
        return instance;
    }

    @Override
    public Object getServerGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z)
    {
        switch (ID)
        {
            case GUI_PAGE:
                return new ContainerPage(player, x);
            case GUI_GEM_BREWING_STAND:
                return new ContainerGemBrewingStand(player.inventory, (IInventory) world.getTileEntity(new BlockPos(x, y, z)));
            case GUI_FRAGMENTATION_PACK_PROCESSOR:
                TileEntity processor = world.getTileEntity(new BlockPos(x, y, z));
                return processor instanceof TEFragmentationPackProcessor
                        ? new ContainerFragmentationPackProcessor(player.inventory, (TEFragmentationPackProcessor) processor) : null;
            default:
                return null;
        }
    }

    @Override
    @SideOnly(Side.CLIENT)
    public Object getClientGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z)
    {
        switch (ID)
        {
            case GUI_PAGE:
                return new GuiContainerPage(new ContainerPage(player, x));
            case GUI_GEM_BREWING_STAND:
                return new GuiContainerGemBrewingStand(player.inventory, (IInventory) world.getTileEntity(new BlockPos(x, y, z)));
            case GUI_FRAGMENTATION_PACK_PROCESSOR:
                TileEntity processor = world.getTileEntity(new BlockPos(x, y, z));
                return processor instanceof TEFragmentationPackProcessor
                        ? new GuiContainerFragmentationPackProcessor(player.inventory, (TEFragmentationPackProcessor) processor) : null;
            default:
                return null;
        }
    }
}
