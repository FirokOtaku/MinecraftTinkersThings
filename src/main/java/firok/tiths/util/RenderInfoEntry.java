package firok.tiths.util;

import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import slimeknights.tconstruct.library.client.MaterialRenderInfo;

/**
 * 由于匠魂自己的 MaterialRenderInfo 是 SideOnly 的,
 * 但是我们自己的材料初始化代码都是集中在 TiCMaterial 里面的,
 * 不想拆分出来,
 * 于是自己实现了这样一个 mock 类来用
 * @see slimeknights.tconstruct.library.client.MaterialRenderInfo
 * */
@SuppressWarnings("unused")
public interface RenderInfoEntry
{
    @SideOnly(Side.CLIENT)
    MaterialRenderInfo getRenderInfo();

    /**
     * @see MaterialRenderInfo.Default
     * */
    class Default implements RenderInfoEntry
    {
        private final int color;
        public Default(int color)
        {
            this.color = color;
        }

        public static Default of(int color)
        {
            return new Default(color);
        }

        @Override
        @SideOnly(Side.CLIENT)
        public MaterialRenderInfo getRenderInfo()
        {
            return new MaterialRenderInfo.Default(color);
        }
    }

    /**
     * @see RenderInfoEntry.MultiColor
     * */
    class MultiColor implements RenderInfoEntry
    {
        private final int low, mid, high;
        public MultiColor(int low, int mid, int high)
        {
            this.low = low;
            this.mid = mid;
            this.high = high;
        }

        public static MultiColor of(int low, int mid, int high)
        {
            return new MultiColor(low, mid, high);
        }

        @Override
        @SideOnly(Side.CLIENT)
        public MaterialRenderInfo getRenderInfo()
        {
            return new MaterialRenderInfo.MultiColor(low, mid, high);
        }
    }

    /**
     * @see RenderInfoEntry.InverseMultiColor
     * */
    class InverseMultiColor implements RenderInfoEntry
    {
        private final int low, mid, high;
        public InverseMultiColor(int low, int mid, int high)
        {
            this.low = low;
            this.mid = mid;
            this.high = high;
        }

        public static InverseMultiColor of(int low, int mid, int high)
        {
            return new InverseMultiColor(low, mid, high);
        }

        @Override
        @SideOnly(Side.CLIENT)
        public MaterialRenderInfo getRenderInfo()
        {
            return new MaterialRenderInfo.InverseMultiColor(low, mid, high);
        }
    }

    /**
     * @see MaterialRenderInfo.Metal
     * */
    class Metal implements RenderInfoEntry
    {
        private final double shinyness;
        private final double brightness;
        private final double hueshift;
        private final int color;
        public Metal(double shinyness, double brightness, double hueshift, int color)
        {
            this.shinyness = shinyness;
            this.brightness = brightness;
            this.hueshift = hueshift;
            this.color = color;
        }

        public static Metal of(double shinyness, double brightness, double hueshift, int color)
        {
            return new Metal(shinyness, brightness, hueshift, color);
        }

        @Override
        @SideOnly(Side.CLIENT)
        public MaterialRenderInfo getRenderInfo()
        {
            return new MaterialRenderInfo.Metal(color, (float) shinyness, (float) brightness, (float) hueshift);
        }
    }

    /**
     * @see MaterialRenderInfo.MetalTextured
     * */
    class MetalTextured implements RenderInfoEntry
    {
        private final ResourceLocation extraTexture;
        private final double shinyness;
        private final double brightness;
        private final double hueshift;
        private final int color;
        public MetalTextured(ResourceLocation extraTexture, double shinyness, double brightness, double hueshift, int color)
        {
            this.extraTexture = extraTexture;
            this.shinyness = shinyness;
            this.brightness = brightness;
            this.hueshift = hueshift;
            this.color = color;
        }

        public static MetalTextured of(ResourceLocation extraTexture, double shinyness, double brightness, double hueshift, int color)
        {
            return new MetalTextured(extraTexture, shinyness, brightness, hueshift, color);
        }

        @Override
        @SideOnly(Side.CLIENT)
        public MaterialRenderInfo getRenderInfo()
        {
            return new MaterialRenderInfo.MetalTextured(extraTexture, color, (float) shinyness, (float) brightness, (float) hueshift);
        }
    }

    /**
     * @see MaterialRenderInfo.BlockTexture
     * */
    class BlockTexture implements RenderInfoEntry
    {
        private final Block block;
        private final ResourceLocation texturePath;
        public BlockTexture(ResourceLocation texturePath)
        {
            this.block = null;
            this.texturePath = texturePath;
        }
        public BlockTexture(String namespace, String value)
        {
            this.block = null;
            this.texturePath = new ResourceLocation(namespace, value);
        }
        public BlockTexture(String path)
        {
            this.block = null;
            this.texturePath = new ResourceLocation(path);
        }
        public BlockTexture(Block block)
        {
            this.block = block;
            this.texturePath = null;
        }

        public static BlockTexture of(ResourceLocation texturePath)
        {
            return new BlockTexture(texturePath);
        }
        public static BlockTexture of(String namespace, String value)
        {
            return new BlockTexture(namespace, value);
        }
        public static BlockTexture of(String path)
        {
            return new BlockTexture(path);
        }
        public static BlockTexture of(Block block)
        {
            return new BlockTexture(block);
        }

        @Override
        @SideOnly(Side.CLIENT)
        public MaterialRenderInfo getRenderInfo()
        {
            ResourceLocation path = texturePath;
            if(block != null)
            {
                String spriteName = net.minecraft.client.Minecraft.getMinecraft()
                        .getBlockRendererDispatcher()
                        .getBlockModelShapes()
                        .getTexture(block.getDefaultState())
                        .getIconName();
                path = new ResourceLocation(spriteName);
            }
            return new MaterialRenderInfo.BlockTexture(path);
        }
    }

    /**
     * @see MaterialRenderInfo.AnimatedTexture
     * */
    class AnimatedTexture implements RenderInfoEntry
    {
        private final String texturePath;
        public AnimatedTexture(String path)
        {
            this.texturePath = path;
        }

        public static AnimatedTexture of(String path)
        {
            return new AnimatedTexture(path);
        }

        @Override
        @SideOnly(Side.CLIENT)
        public MaterialRenderInfo getRenderInfo()
        {
            return new MaterialRenderInfo.AnimatedTexture(texturePath);
        }
    }
}
