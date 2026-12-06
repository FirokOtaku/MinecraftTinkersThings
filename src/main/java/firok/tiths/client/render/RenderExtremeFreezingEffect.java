package firok.tiths.client.render;

import firok.tiths.TinkersThings;
import firok.tiths.common.config.ClientConfigs;
import firok.tiths.common.Potions;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

/**
 * 统一实体染色调度器. 保留原类名, 墨染 / 极寒 / 油浸共用一次 begin/end.
 * 染色按墨染 → 极寒 → 油浸顺序混合, 名字牌不参与染色.
 * 粒子和屏幕 overlay 仍由各自效果独立管理.
 */
@SideOnly(Side.CLIENT)
@Mod.EventBusSubscriber(value = Side.CLIENT, modid = TinkersThings.MOD_ID)
public final class RenderExtremeFreezingEffect
{
    private static final java.util.Map<EntityLivingBase, Boolean> activeRenders = new java.util.IdentityHashMap<>();

    private RenderExtremeFreezingEffect() {}

    public static boolean hasExtremeFreezing(EntityLivingBase entity)
    {
        return entity != null && entity.getActivePotionEffect(Potions.extreme_freezing) != null;
    }

    private static TintState collect(EntityLivingBase entity)
    {
        return new TintState(
                ClientConfigs.enable_inky_entity_shader && RenderInkyEffect.hasInky(entity) ? 0.85f : 0,
                ClientConfigs.enable_extreme_freezing_entity_shader && hasExtremeFreezing(entity) ? 0.70f : 0,
                ClientConfigs.enable_oil_immersed_entity_shader && entity.getActivePotionEffect(Potions.oil_immersed) != null ? 0.75f : 0
        );
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onRenderLivingPre(RenderLivingEvent.Pre<?> event)
    {
        try
        {
            if (event.isCanceled()) return;
            EntityLivingBase entity = event.getEntity();
            TintState state = collect(entity);
            if (!state.active()) return;

            boolean shader = ShaderExtremeFreezingEntity.isAvailable();
            activeRenders.put(entity, shader);
            if (shader)
            {
                ShaderExtremeFreezingEntity.begin(state.ink, state.freeze, state.oil, hurtAmount(entity));
            }
            else
            {
                GlStateManager.color(
                        (state.ink > 0 ? 0.26f : 1) * (state.freeze > 0 ? 0.55f : 1) * (state.oil > 0 ? 0.70f : 1),
                        (state.ink > 0 ? 0.23f : 1) * (state.freeze > 0 ? 0.75f : 1) * (state.oil > 0 ? 0.44f : 1),
                        (state.ink > 0 ? 0.32f : 1) * (state.freeze > 0 ? 0.95f : 1) * (state.oil > 0 ? 0.18f : 1), 1f
                );
            }
        }
        catch (Throwable e)
        {
            TinkersThings.log("[entity_tint] error in render pre");
            TinkersThings.log(e);
        }
    }

    @SubscribeEvent(priority = EventPriority.LOW)
    public static void onRenderLivingPost(RenderLivingEvent.Post<?> event)
    {
        try
        {
            // 不再重查药水: 渲染过程中效果移除或配置改变也必须配对恢复.
            Boolean shader = activeRenders.remove(event.getEntity());
            if (shader == null) return;
            if (shader) ShaderExtremeFreezingEntity.end();
            else GlStateManager.color(1, 1, 1, 1);
        }
        catch (Throwable e)
        {
            TinkersThings.log("[entity_tint] error in render post");
            TinkersThings.log(e);
        }
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onRenderSpecialsPre(RenderLivingEvent.Specials.Pre<?> event)
    {
        ShaderExtremeFreezingEntity.suspend();
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onRenderSpecialsPost(RenderLivingEvent.Specials.Post<?> event)
    {
        ShaderExtremeFreezingEntity.resume();
    }

    @SubscribeEvent
    public static void onRenderWorldLast(RenderWorldLastEvent event)
    {
        try
        {
            ShaderExtremeFreezingEntity.isAvailable();
            ShaderExtremeFreezingEntity.forceReset();
            activeRenders.clear();
            GlStateManager.color(1, 1, 1, 1);
        }
        catch (Throwable e)
        {
            TinkersThings.log("[entity_tint] error in render world last");
            TinkersThings.log(e);
        }
    }

    private static float hurtAmount(EntityLivingBase entity)
    {
        if (entity.deathTime > 0) return 0.55f;
        if (entity.hurtTime > 0 && entity.maxHurtTime > 0)
        {
            return entity.hurtTime / (float) entity.maxHurtTime * 0.55f;
        }
        return 0;
    }

    private static final class TintState
    {
        final float ink, freeze, oil;

        TintState(float ink, float freeze, float oil)
        {
            this.ink = ink;
            this.freeze = freeze;
            this.oil = oil;
        }

        boolean active()
        {
            return ink > 0 || freeze > 0 || oil > 0;
        }
    }
}
