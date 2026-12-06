package firok.tiths.client.render;

import firok.tiths.TinkersThings;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.charset.StandardCharsets;

/**
 * 统一生物实体染色着色器 (保留原极寒类名).
 * <p>
 * 墨染 / 极寒 / 油浸共用一个 program, 顺序混合后统一补上受击红闪与雾.
 * 顶点复刻固定管线, 保留原版模型、贴图与光照细节.
 * GL 生命周期集中在本类, 各效果不再独立绑定 program.
 * <p>
 * 任何一步失败都只做降级处理, 绝不抛出异常.
 */
@SideOnly(Side.CLIENT)
public final class ShaderExtremeFreezingEntity
{
    private static final ResourceLocation RL_VERT =
            new ResourceLocation(TinkersThings.MOD_ID, "shaders/entity_passthrough.vert");
    private static final ResourceLocation RL_FRAG =
            new ResourceLocation(TinkersThings.MOD_ID, "shaders/extreme_freezing_entity.frag");

    /**
     * 极寒颜色 (淡蓝)
     */
    public static final float FREEZE_R = 0.45f, FREEZE_G = 0.72f, FREEZE_B = 0.95f;

    private static final int GL_CURRENT_PROGRAM = 0x8B8D;

    private static boolean triedInit;
    private static boolean available;

    private static int program;
    private static int locTexture = -1;
    private static int locLightmap = -1;
    private static int locInkAmount = -1;
    private static int locOilAmount = -1;
    private static int locFreezeAmount = -1;
    private static int locFreezeColor = -1;
    private static int locHurt = -1;
    private static int locFogEnabled = -1;
    private static int locFogMode = -1;
    private static int locFogColor = -1;
    private static int locFogStart = -1;
    private static int locFogEnd = -1;
    private static int locFogDensity = -1;

    private static int savedProgram;
    private static int depth;
    private static boolean suspended;
    private static boolean fogDirty = true;

    private static final FloatBuffer BUF1 = BufferUtils.createFloatBuffer(1);
    private static final FloatBuffer BUF3 = BufferUtils.createFloatBuffer(3);
    private static final FloatBuffer BUF_GET = BufferUtils.createFloatBuffer(16);

    private ShaderExtremeFreezingEntity() {}

    public static boolean isAvailable()
    {
        if (!triedInit) init();
        return available;
    }

    private static synchronized void init()
    {
        if (triedInit) return;
        triedInit = true;

        try
        {
            if (!OpenGlHelper.areShadersSupported())
            {
                TinkersThings.log("[entity_tint] shaders not supported, entity effect disabled");
                return;
            }

            int vert = compileShader(OpenGlHelper.GL_VERTEX_SHADER, RL_VERT);
            if (vert == 0) return;
            int frag = compileShader(OpenGlHelper.GL_FRAGMENT_SHADER, RL_FRAG);
            if (frag == 0)
            {
                OpenGlHelper.glDeleteShader(vert);
                return;
            }

            int prog = OpenGlHelper.glCreateProgram();
            OpenGlHelper.glAttachShader(prog, vert);
            OpenGlHelper.glAttachShader(prog, frag);
            OpenGlHelper.glLinkProgram(prog);
            OpenGlHelper.glDeleteShader(vert);
            OpenGlHelper.glDeleteShader(frag);

            if (OpenGlHelper.glGetProgrami(prog, OpenGlHelper.GL_LINK_STATUS) == 0)
            {
                TinkersThings.log("[entity_tint] failed to link program: "
                        + OpenGlHelper.glGetProgramInfoLog(prog, 32768));
                OpenGlHelper.glDeleteProgram(prog);
                return;
            }

            int prev = GlStateManager.glGetInteger(GL_CURRENT_PROGRAM);
            OpenGlHelper.glUseProgram(prog);

            locTexture = OpenGlHelper.glGetUniformLocation(prog, "uTexture");
            locLightmap = OpenGlHelper.glGetUniformLocation(prog, "uLightmap");
            locInkAmount = OpenGlHelper.glGetUniformLocation(prog, "uInkAmount");
            locOilAmount = OpenGlHelper.glGetUniformLocation(prog, "uOilAmount");
            locFreezeAmount = OpenGlHelper.glGetUniformLocation(prog, "uFreezeAmount");
            locFreezeColor = OpenGlHelper.glGetUniformLocation(prog, "uFreezeColor");
            locHurt = OpenGlHelper.glGetUniformLocation(prog, "uHurt");
            locFogEnabled = OpenGlHelper.glGetUniformLocation(prog, "uFogEnabled");
            locFogMode = OpenGlHelper.glGetUniformLocation(prog, "uFogMode");
            locFogColor = OpenGlHelper.glGetUniformLocation(prog, "uFogColor");
            locFogStart = OpenGlHelper.glGetUniformLocation(prog, "uFogStart");
            locFogEnd = OpenGlHelper.glGetUniformLocation(prog, "uFogEnd");
            locFogDensity = OpenGlHelper.glGetUniformLocation(prog, "uFogDensity");

            OpenGlHelper.glUniform1i(locTexture, 0);
            OpenGlHelper.glUniform1i(locLightmap, 1);
            BUF3.clear();
            BUF3.put(FREEZE_R).put(FREEZE_G).put(FREEZE_B).flip();
            OpenGlHelper.glUniform3(locFreezeColor, BUF3);

            OpenGlHelper.glUseProgram(prev);

            program = prog;
            available = true;
            EntityTintShaderGuard.registerTintProgram(program);
            TinkersThings.log("[entity_tint] freeze shader ready, program=" + program);
        }
        catch (Throwable e)
        {
            TinkersThings.log("[entity_tint] failed to initialise freeze shader");
            TinkersThings.log(e);
            program = 0;
            available = false;
        }
    }

    private static int compileShader(int type, ResourceLocation location)
    {
        String source = readShaderSource(location);
        if (source == null) return 0;

        byte[] bytes = source.getBytes(StandardCharsets.UTF_8);
        ByteBuffer sourceBuffer = BufferUtils.createByteBuffer(bytes.length);
        sourceBuffer.put(bytes);
        sourceBuffer.position(0);

        int shader = OpenGlHelper.glCreateShader(type);
        OpenGlHelper.glShaderSource(shader, sourceBuffer);
        OpenGlHelper.glCompileShader(shader);
        if (OpenGlHelper.glGetShaderi(shader, OpenGlHelper.GL_COMPILE_STATUS) == 0)
        {
            TinkersThings.log("[entity_tint] failed to compile " + location + ": "
                    + OpenGlHelper.glGetShaderInfoLog(shader, 32768));
            OpenGlHelper.glDeleteShader(shader);
            return 0;
        }
        return shader;
    }

    private static String readShaderSource(ResourceLocation location)
    {
        try (InputStream is = Minecraft.getMinecraft().getResourceManager()
                .getResource(location).getInputStream())
        {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] chunk = new byte[4096];
            int len;
            while ((len = is.read(chunk)) > 0) out.write(chunk, 0, len);
            return new String(out.toByteArray(), StandardCharsets.UTF_8);
        }
        catch (Throwable e)
        {
            TinkersThings.log("[entity_tint] failed to read shader source " + location);
            TinkersThings.log(e);
            return null;
        }
    }

    /**
     * 开始用极寒着色器渲染实体. 永远不抛异常.
     *
     * @param amount 极寒覆盖程度 (0 - 1)
     * @param hurt   受击闪烁程度 (0 - 1)
     */
    public static void begin(float amount, float hurt)
    {
        begin(0, amount, 0, hurt);
    }

    public static void begin(float ink, float freeze, float oil, float hurt)
    {
        if (!isAvailable()) return;

        try
        {
            if (depth == 0)
            {
                savedProgram = EntityTintShaderGuard.sanitizeOuterProgram(
                        GlStateManager.glGetInteger(GL_CURRENT_PROGRAM), program);
                suspended = false;
            }
            depth++;

            if (suspended) return;

            OpenGlHelper.glUseProgram(program);

            BUF1.clear();
            BUF1.put(clamp01(ink)).flip();
            OpenGlHelper.glUniform1(locInkAmount, BUF1);

            BUF1.clear();
            BUF1.put(clamp01(freeze)).flip();
            OpenGlHelper.glUniform1(locFreezeAmount, BUF1);

            BUF1.clear();
            BUF1.put(clamp01(oil)).flip();
            OpenGlHelper.glUniform1(locOilAmount, BUF1);

            BUF1.clear();
            BUF1.put(clamp01(hurt)).flip();
            OpenGlHelper.glUniform1(locHurt, BUF1);

            if (fogDirty) uploadFog();
        }
        catch (Throwable e)
        {
            available = false;
            depth = 0;
            suspended = false;
            TinkersThings.log("[entity_tint] freeze shader disabled after a render error");
            TinkersThings.log(e);
            try
            {
                OpenGlHelper.glUseProgram(safeRestoreProgram());
            }
            catch (Throwable ignored) {}
        }
    }

    private static void uploadFog()
    {
        fogDirty = false;

        boolean fogEnabled = GL11.glIsEnabled(GL11.GL_FOG);

        BUF1.clear();
        BUF1.put(fogEnabled ? 1f : 0f).flip();
        OpenGlHelper.glUniform1(locFogEnabled, BUF1);

        if (!fogEnabled) return;

        // 同 ShaderInkyEntity: 不可把 16 槽的 glGet 缓冲区直接丢给 glUniform3
        BUF_GET.clear();
        GL11.glGetFloat(GL11.GL_FOG_COLOR, BUF_GET);
        BUF3.clear();
        BUF3.put(BUF_GET.get(0)).put(BUF_GET.get(1)).put(BUF_GET.get(2)).flip();
        OpenGlHelper.glUniform3(locFogColor, BUF3);

        int glMode = GL11.glGetInteger(GL11.GL_FOG_MODE);
        float shaderMode = glMode == GL11.GL_LINEAR ? 0f : (glMode == GL11.GL_EXP ? 1f : 2f);
        BUF1.clear();
        BUF1.put(shaderMode).flip();
        OpenGlHelper.glUniform1(locFogMode, BUF1);

        BUF1.clear();
        BUF1.put(GL11.glGetFloat(GL11.GL_FOG_START)).flip();
        OpenGlHelper.glUniform1(locFogStart, BUF1);

        BUF1.clear();
        BUF1.put(GL11.glGetFloat(GL11.GL_FOG_END)).flip();
        OpenGlHelper.glUniform1(locFogEnd, BUF1);

        BUF1.clear();
        BUF1.put(GL11.glGetFloat(GL11.GL_FOG_DENSITY)).flip();
        OpenGlHelper.glUniform1(locFogDensity, BUF1);
    }

    public static void end()
    {
        if (!available || depth == 0) return;

        try
        {
            if (--depth == 0)
            {
                suspended = false;
                OpenGlHelper.glUseProgram(safeRestoreProgram());
            }
        }
        catch (Throwable e)
        {
            depth = 0;
            suspended = false;
            available = false;
            TinkersThings.log("[entity_tint] freeze shader disabled after a render error");
            TinkersThings.log(e);
        }
    }

    public static void suspend()
    {
        if (!available || depth == 0 || suspended) return;
        try
        {
            suspended = true;
            OpenGlHelper.glUseProgram(safeRestoreProgram());
        }
        catch (Throwable e)
        {
            available = false;
            depth = 0;
            suspended = false;
        }
    }

    public static void resume()
    {
        if (!available || depth == 0 || !suspended) return;
        try
        {
            suspended = false;
            OpenGlHelper.glUseProgram(program);
        }
        catch (Throwable e)
        {
            available = false;
            depth = 0;
            suspended = false;
        }
    }

    public static void forceReset()
    {
        fogDirty = true;

        if (!available) return;

        boolean dirty = depth != 0 || suspended;
        depth = 0;
        suspended = false;

        try
        {
            if (dirty)
            {
                OpenGlHelper.glUseProgram(safeRestoreProgram());
            }
            EntityTintShaderGuard.forceUnbindIfTintBound();
        }
        catch (Throwable e)
        {
            available = false;
        }
        savedProgram = 0;
    }

    private static int safeRestoreProgram()
    {
        return EntityTintShaderGuard.sanitizeOuterProgram(savedProgram, program);
    }

    private static float clamp01(float value)
    {
        if (value < 0) return 0;
        if (value > 1) return 1;
        return value;
    }
}
