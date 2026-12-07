package firok.tiths.potion;

import firok.tiths.TinkersThings;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.PotionUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.entity.living.PotionColorCalculationEvent;
import net.minecraftforge.event.entity.living.PotionEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.util.ArrayList;
import java.util.List;

import static firok.tiths.common.Keys.colorPotionNaturalEnergy;
import static firok.tiths.common.Keys.uuidPotionNaturalEnergySpeed;

/**
 * 自然能量
 * <p>
 * 提升 10% 移动速度.
 * 图标复用成熟蓝银草所用的原版 tallgrass 贴图, 并套用相同浅蓝色染色.
 * 自身会强制关闭原版药水粒子, 即使调用方用默认 {@code new PotionEffect(potion, duration)} 挂上.
 * </p>
 */
@Mod.EventBusSubscriber(modid = TinkersThings.MOD_ID)
public class PotionNaturalEnergy extends BasePotion
{
    /** 成熟蓝银草使用的原版材质 (models 里为 {@code minecraft:blocks/tallgrass}). */
    public static final ResourceLocation MATURE_TALLGRASS =
            new ResourceLocation("minecraft", "textures/blocks/tallgrass.png");

    public PotionNaturalEnergy()
    {
        super(MATURE_TALLGRASS, false, colorPotionNaturalEnergy);
    }

    @Override
    public void postInit()
    {
        registerPotionAttributeModifier(
                SharedMonsterAttributes.MOVEMENT_SPEED,
                uuidPotionNaturalEnergySpeed,
                0.1,
                2
        );
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void renderHUDEffect(int x, int y, PotionEffect effect, Minecraft mc, float alpha)
    {
        this.render(x + 4, y + 4, effect, mc, alpha);
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void render(int x, int y, PotionEffect effect, Minecraft mc, float alpha)
    {
        mc.getTextureManager().bindTexture(MATURE_TALLGRASS);
        int color = colorPotionNaturalEnergy;
        float r = ((color >> 16) & 255) / 255.0F;
        float g = ((color >> 8) & 255) / 255.0F;
        float b = (color & 255) / 255.0F;
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(
                GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA,
                GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.color(r, g, b, alpha);
        Gui.drawModalRectWithCustomSizedTexture(x, y, 0, 0, 16, 16, 16, 16);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
    }

    private static boolean isNaturalEnergy(PotionEffect effect)
    {
        return effect != null && effect.getPotion() instanceof PotionNaturalEnergy;
    }

    /**
     * 1.12.2 的 {@link PotionEffect} 没有公开 setter, 在加入实体前把 {@code showParticles}
     * 写成 false. 这发生在 {@code addPotionEffect} 把效果放进 map / {@code combine}
     * 以及随后发包、{@code updatePotionMetadata} 之前, 所以默认构造的效果也不会出粒子.
     */
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onPotionAdded(PotionEvent.PotionAddedEvent event)
    {
        PotionEffect incoming = event.getPotionEffect();
        if (isNaturalEnergy(incoming))
        {
            hideParticles(incoming);
        }
        PotionEffect existing = event.getOldPotionEffect();
        if (isNaturalEnergy(existing))
        {
            hideParticles(existing);
        }
    }

    /**
     * 实体周围的彩色 SPELL_MOB 粒子来自 {@code POTION_EFFECTS} 颜色元数据.
     * 再算一次颜色并把本效果排除掉, 覆盖 NBT 读取等不走 {@code addPotionEffect} 的路径.
     */
    @SubscribeEvent
    public static void onPotionColor(PotionColorCalculationEvent event)
    {
        boolean present = false;
        List<PotionEffect> others = new ArrayList<PotionEffect>();
        for (PotionEffect effect : event.getEffects())
        {
            if (isNaturalEnergy(effect))
            {
                present = true;
                hideParticles(effect);
                continue;
            }
            others.add(effect);
        }
        if (!present) return;
        // PotionUtils 在列表为空时会返回水色 3694022, 仍会出粒子; 没有其它效果时必须写成 0.
        event.setColor(others.isEmpty() ? 0 : PotionUtils.getPotionColorFromEffectList(others));
    }

    private static void hideParticles(PotionEffect effect)
    {
        if (effect == null || !effect.doesShowParticles()) return;
        try
        {
            // 开发环境 MCP 名 / 发行环境 SRG 名
            ObfuscationReflectionHelper.setPrivateValue(
                    PotionEffect.class, effect, Boolean.FALSE,
                    "showParticles", "field_188421_h");
        }
        catch (Exception ignored)
        {
            // 颜色计算事件仍会把该效果排除出粒子颜色
        }
    }
}
