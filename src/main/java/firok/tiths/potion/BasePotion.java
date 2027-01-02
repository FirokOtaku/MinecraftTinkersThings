package firok.tiths.potion;

import firok.tiths.TinkersThings;
import firok.tiths.util.IResourceLocationContainer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ResourceLocation;

import java.util.ArrayList;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class BasePotion extends Potion implements IResourceLocationContainer
{
    ResourceLocation rl;
    boolean show;
    public BasePotion(ResourceLocation rl, boolean isBadEffect, int color)
    {
        this(rl, isBadEffect, color, true);
    }

    public BasePotion(ResourceLocation rl, boolean isBadEffect, int color, boolean show)
    {
        super(isBadEffect, color);
        this.rl = rl;
        this.show = show;
    }

    public static ResourceLocation icon(String name)
    {
        return new ResourceLocation(TinkersThings.MOD_ID, String.format("textures/potions/%s.png", name));
    }

    @Override
    public ResourceLocation getResourceLocation()
    {
        return rl;
    }

    /**
     * 不显示的状态效果用作隐藏逻辑标记。
     * 牛奶通过治疗物品列表清除效果，隐藏标记返回空列表，避免被牛奶清掉。
     */
    @Override
    public List<ItemStack> getCurativeItems()
    {
        if (!this.show)
        {
            return new ArrayList<>();
        }
        return super.getCurativeItems();
    }

    @Override
    public boolean shouldRenderInvText(PotionEffect effect)
    {
        return show;
    }

    @Override
    public boolean shouldRender(PotionEffect effect)
    {
        return show;
    }

    @Override
    public boolean isReady(int tick, int level)
    {
        return false;
    }

    @Override
    public void performEffect(EntityLivingBase entity, int level)
    {
        ;
    }

    @Override
    public boolean hasStatusIcon()
    {
        return false;
    }

    @Override
    public boolean shouldRenderHUD(PotionEffect effect)
    {
        return show;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void renderInventoryEffect(int x, int y, PotionEffect effect, Minecraft mc)
    {
        this.render(x + 8, y + 8, effect, mc, 1);
    }

    // 原版药水效果的图标是集中在一张纹理上的。
    // 原版默认的逻辑是根据 Potion 类下的 setIconIndex（func_76399_b）和 getStatusIconIndex（func_76392_e）来确定该用哪一个图标。
    // 其中, getStatusIconIndex 使用的 int 是 x + (y * 8) 的结果, 
    // 其中 x 和 y 是纹理上的坐标（u、v）, 
    // 需要通过 index % 8 和 index / 8 转换回来。
    @Override
    @SideOnly(Side.CLIENT)
    public void renderHUDEffect(int x, int y, PotionEffect effect, Minecraft mc, float alpha)
    {

        this.render(x + 4, y + 4, effect, mc, 1);
    }

    @SideOnly(Side.CLIENT)
    public void render(int x, int y, PotionEffect effect, Minecraft mc, float alpha)
    {
        // 绘制逻辑
        if (rl == null) return;

        mc.getTextureManager().bindTexture(rl);
        // x, y 为绘制的起点, u, v 为纹理的起点, w, h 为选取的纹理的宽和高, texW 和 texH 代表整张纹理的宽和高
        Gui.drawModalRectWithCustomSizedTexture(
                x, y,
                0, 0,
                16, 16,
                16, 16);
    }

    public void postInit() {}
}
