package firok.tiths;

import c4.conarm.lib.ArmoryRegistry;
import c4.conarm.lib.traits.AbstractArmorTrait;
import firok.tiths.client.book.Books;
import firok.tiths.client.particle.ParticleBuilder;
import firok.tiths.client.particle.TidebringerParticles;
import firok.tiths.common.TiCMaterials;
import firok.tiths.util.$Material;
import firok.tiths.util.RenderInfoEntry;
import firok.tiths.util.reg.Compo;
import firok.tiths.util.reg.FieldStream;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.Vec3d;
import firok.tiths.client.render.tile.TESRPalantir;
import firok.tiths.tile.TEPalantir;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import slimeknights.tconstruct.library.materials.Material;

@SuppressWarnings("unused")
@SideOnly(Side.CLIENT)
public class ClientProxy extends CommonProxy
{
    public ClientProxy()
    {
        Books.initBooks();
    }

    @Override
    public void showGrenadeParticles(Vec3d center, int shellColor, int[] fragmentColors)
    {
        Minecraft client = Minecraft.getMinecraft();
        client.addScheduledTask(() -> ParticleBuilder.spawnGrenadeParticles(client, center, shellColor, fragmentColors));
    }

    @Override
    public void showFrostJackParticles(Vec3d center, int color)
    {
        Minecraft client = Minecraft.getMinecraft();
        client.addScheduledTask(() -> ParticleBuilder.wave(0.2, 0.45, color).pos(center).vel(0, 0, 0)
                .fade(color).endRadius(4.0).endHeight(0).time(10).spawn(client.world));
    }

    @Override
    public void showTidebringerDrip(EntityLivingBase holder, boolean offhand)
    {
        TidebringerParticles.drip(Minecraft.getMinecraft(), holder, offhand);
    }

    @Override
    public void showTidebringerSplash(Vec3d center, Vec3d direction, float width, float height)
    {
        Minecraft client = Minecraft.getMinecraft();
        client.addScheduledTask(() -> TidebringerParticles.splash(client, center, direction, width, height));
    }

    /**
     * 注册自定义的材料材质渲染信息
     * */
    private void registerMaterialRenderInfo()
    {
        FieldStream.of(TiCMaterials.class, null, Material.class, Compo.class)
                .forEach((field, annotation, material) -> {
                    RenderInfoEntry entry = null;
                    if(material instanceof $Material)
                    {
                        $Material m = ($Material) material;
                        entry = m.getMaterialRenderInfoEntry();
                    }
                    if(entry == null)
                        return;
                    material.setRenderInfo(entry.getRenderInfo());
                });
    }

    @Override
    public void preInit()
    {
        registerMaterialRenderInfo();
    }

    @SuppressWarnings("NewExpressionSideOnly")
    @Override
    public void init()
    {
        ClientRegistry.bindTileEntitySpecialRenderer(TEPalantir.class, new TESRPalantir());
    }
}
