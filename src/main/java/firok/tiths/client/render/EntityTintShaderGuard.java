package firok.tiths.client.render;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

/**
 * 统一实体染色 program 的恢复护栏.
 * 墨染 / 极寒 / 油浸共用单一 program, 不再由多个事件处理器互相让位.
 * 保存 outer program 时过滤自身, 世界渲染结束后兜底解绑, 避免染色泄漏到 UI.
 */
@SideOnly(Side.CLIENT)
public final class EntityTintShaderGuard
{
    private static final int GL_CURRENT_PROGRAM = 0x8B8D;
    private static int tintProgram;

    private EntityTintShaderGuard() {}

    public static void registerTintProgram(int program)
    {
        tintProgram = program;
    }

    public static boolean isTintProgram(int program)
    {
        return program != 0 && program == tintProgram;
    }

    public static int sanitizeOuterProgram(int saved, int selfProgram)
    {
        if (saved == selfProgram || isTintProgram(saved)) return 0;
        return saved;
    }

    public static void forceUnbindIfTintBound()
    {
        try
        {
            int current = GlStateManager.glGetInteger(GL_CURRENT_PROGRAM);
            if (isTintProgram(current))
            {
                OpenGlHelper.glUseProgram(0);
            }
        }
        catch (Throwable ignored) {}
    }
}
