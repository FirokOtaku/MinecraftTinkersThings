package firok.tiths.item;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;

/**
 * 纸页interface
 */
public interface IPage
{
    default String getText(ItemStack stack)
    {
        return stack != null && stack.hasTagCompound() && stack.getTagCompound().hasKey("text") ?
                stack.getTagCompound().getString("text") :
                null;
    }

    default void setText(ItemStack stack, String text)
    {
        if (stack == null) return;
        NBTTagCompound nbt = stack.hasTagCompound() ? stack.getTagCompound() : new NBTTagCompound();
        stack.setTagCompound(nbt);

        assert nbt != null;
        nbt.setString("text", text);
    }

    default ResourceLocation getBackground(ItemStack stack)
    {
        if (stack == null || stack.isEmpty() || !stack.hasTagCompound()) return null;
        NBTTagCompound nbt = stack.getTagCompound();
        if (!nbt.hasKey("domain", 8) || !nbt.hasKey("path", 8)) return null;

        String domain = nbt.getString("domain");
        String path = nbt.getString("path");
        // Compatibility with pages already saved using the original extensionless path.
        if ("tiths".equals(domain) && "textures/gui/page1".equals(path)) path += ".png";
        if (domain.isEmpty() || path.isEmpty()) return null;
        try
        {
            return new ResourceLocation(domain, path);
        }
        catch (IllegalArgumentException ignored)
        {
            return null;
        }
    }

    default void setBackground(ItemStack stack, ResourceLocation background)
    {
        if (stack == null) return;
        NBTTagCompound nbt = stack.hasTagCompound() ? stack.getTagCompound() : new NBTTagCompound();
        stack.setTagCompound(nbt);

        assert nbt != null;
        nbt.setString("domain", background.getNamespace());
        nbt.setString("path", background.getPath());
    }
}
