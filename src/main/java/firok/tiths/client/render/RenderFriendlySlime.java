package firok.tiths.client.render;

import firok.tiths.TinkersThings;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderSlime;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class RenderFriendlySlime extends RenderSlime
{
    private final ResourceLocation texture;

    public RenderFriendlySlime(RenderManager manager, String textureName)
    {
        super(manager);
        this.texture = TinkersThings.resource("textures/entity/" + textureName + ".png");
    }

    @Override
    protected ResourceLocation getEntityTexture(EntitySlime entity)
    {
        return this.texture;
    }
}
