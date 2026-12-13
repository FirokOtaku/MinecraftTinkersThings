package firok.tiths.item;

import firok.tiths.TinkersThings;
import firok.tiths.gui.Guis;
import net.minecraft.client.resources.I18n;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.NonNullList;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.util.ArrayList;
import java.util.List;

/**
 * 纸页 - 语言文件相关
 */
public class ItemLangPage extends ItemCustom implements IPage
{
    private List<ItemStack> subs = new ArrayList<>();

    public ItemLangPage()
    {
        this.setHasSubtypes(true);
    }

    public void addSubItem(ItemStack stack)
    {
        subs.add(stack.copy());
    }

    @Override
    public void getSubItems(CreativeTabs tab, NonNullList<ItemStack> items)
    {
        if (this.isInCreativeTab(tab))
        {
            for (ItemStack stack : subs)
            {
                items.add(stack.copy());
            }
        }
    }

    @Override
    public ActionResult<ItemStack> onItemRightClick(World worldIn, EntityPlayer playerIn, EnumHand handIn)
    {
        if (!worldIn.isRemote)
        {
            playerIn.openGui(TinkersThings.INSTANCE, Guis.GUI_PAGE, worldIn, handIn.ordinal(), 0, 0);
        }
        return new ActionResult<>(EnumActionResult.SUCCESS, playerIn.getHeldItem(handIn));
    }

    @Override
    public void setText(ItemStack stack, String langkey)
    {
        if (stack == null) return;
        NBTTagCompound nbt = stack.hasTagCompound() ? stack.getTagCompound() : new NBTTagCompound();
        stack.setTagCompound(nbt);

        assert nbt != null;
        nbt.setString("langkey", langkey);
    }

    @Override
    @SideOnly(Side.CLIENT)
    public String getText(ItemStack stack)
    {
        if (stack == null || stack.isEmpty() || !stack.hasTagCompound()) return null;
        NBTTagCompound nbt = stack.getTagCompound();
        if (nbt.hasKey("langkey", 8))
        {
            String key = nbt.getString("langkey");
            if (key.isEmpty() || !I18n.hasKey(key)) return null;
            return I18n.format(key).replace("<br>", "\n");
        }
        return IPage.super.getText(stack);
    }
}
