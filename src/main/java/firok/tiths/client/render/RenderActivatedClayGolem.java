package firok.tiths.client.render;

import firok.tiths.TinkersThings;
import net.minecraft.client.renderer.entity.RenderIronGolem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.util.ResourceLocation;

public class RenderActivatedClayGolem extends RenderIronGolem
{
    private final ResourceLocation texture;
    private final ResourceLocation textureCrackedLow;
    private final ResourceLocation textureCrackedMedium;
    private final ResourceLocation textureCrackedHigh;

    public RenderActivatedClayGolem(RenderManager manager)
    {
        this(manager, "activated_clay_golem");
    }

    public RenderActivatedClayGolem(RenderManager manager, String textureName)
    {
        super(manager);
        String path = "textures/entity/" + textureName;
        texture = TinkersThings.resource(path + ".png");
        textureCrackedLow = TinkersThings.resource(path + "_cracked_low.png");
        textureCrackedMedium = TinkersThings.resource(path + "_cracked_medium.png");
        textureCrackedHigh = TinkersThings.resource(path + "_cracked_high.png");
    }

    @Override
    protected ResourceLocation getEntityTexture(EntityIronGolem entity)
    {
        float healthRatio = entity.getHealth() / entity.getMaxHealth();
        if (healthRatio <= 0.25F) return textureCrackedHigh;
        if (healthRatio <= 0.50F) return textureCrackedMedium;
        if (healthRatio <= 0.75F) return textureCrackedLow;
        return texture;
    }
}
