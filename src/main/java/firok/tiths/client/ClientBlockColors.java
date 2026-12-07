package firok.tiths.client;

import firok.tiths.TinkersThings;
import firok.tiths.common.Blocks;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.client.renderer.color.IItemColor;
import net.minecraft.item.Item;
import net.minecraft.world.ColorizerGrass;
import net.minecraft.world.biome.BiomeColorHelper;
import net.minecraftforge.client.event.ColorHandlerEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

/**
 * 客户端方块染色: 虫蚀草方块沿用原版草方块生物群系草色;
 * 蓝银草成熟阶段使用固定浅蓝色.
 */
@SideOnly(Side.CLIENT)
@Mod.EventBusSubscriber(value = Side.CLIENT, modid = TinkersThings.MOD_ID)
public final class ClientBlockColors
{
    /** 蓝银草固定浅蓝色染色 (与 Colors.SkyBlue 一致). */
    public static final int BLUE_SILVER_TINT = 0x87CEEB;

    private ClientBlockColors() {}

    @SubscribeEvent
    public static void onBlockColors(ColorHandlerEvent.Block event)
    {
        IBlockColor grass = (state, worldIn, pos, tintIndex) ->
                worldIn != null && pos != null
                        ? BiomeColorHelper.getGrassColorAtPos(worldIn, pos)
                        : ColorizerGrass.getGrassColor(0.5D, 1.0D);
        event.getBlockColors().registerBlockColorHandler(grass, Blocks.blockInfestedGrass);

        IBlockColor blueSilver = (state, worldIn, pos, tintIndex) ->
                tintIndex == 0 ? BLUE_SILVER_TINT : -1;
        event.getBlockColors().registerBlockColorHandler(blueSilver, Blocks.blockBlueSilverGrass);
    }

    @SubscribeEvent
    public static void onItemColors(ColorHandlerEvent.Item event)
    {
        IItemColor grass = (stack, tintIndex) -> ColorizerGrass.getGrassColor(0.5D, 1.0D);
        event.getItemColors().registerItemColorHandler(grass, Item.getItemFromBlock(Blocks.blockInfestedGrass));

        IItemColor blueSilver = (stack, tintIndex) ->
                tintIndex == 0 ? BLUE_SILVER_TINT : -1;
        event.getItemColors().registerItemColorHandler(blueSilver, Item.getItemFromBlock(Blocks.blockBlueSilverGrass));
    }
}
