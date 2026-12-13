package firok.tiths.client;

import firok.tiths.TinkersThings;
import firok.tiths.client.particle.ParticleType;
import firok.tiths.client.render.RenderActivatedClayGolem;
import firok.tiths.client.render.RenderFriendlySlime;
import firok.tiths.client.render.item.RendererEntityItemSoul;
import firok.tiths.entity.EntityActivatedClayGolem;
import firok.tiths.entity.EntityBloodyClayGolem;
import firok.tiths.entity.EntityFriendlyBlueSlime;
import firok.tiths.entity.EntityFriendlyGreenSlime;
import firok.tiths.entity.EntityFriendlyLavaSlime;
import firok.tiths.entity.EntityFriendlyPurpleSlime;
import firok.tiths.common.Blocks;
import firok.tiths.common.Fluids;
import firok.tiths.common.Items;
import firok.tiths.common.Potions;
import firok.tiths.entity.projectile.GrenadeProjectile;
import firok.tiths.item.FragmentationPackItem;
import firok.tiths.item.ItemLootBag;
import firok.tiths.item.ItemProfessionSpawnEgg;
import firok.tiths.item.ItemTraitToken;
import firok.tiths.entity.item.EntityItemSoul;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFlowerPot;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.statemap.StateMap;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.lang.reflect.Field;

@SideOnly(Side.CLIENT)
@Mod.EventBusSubscriber(value = Side.CLIENT, modid = TinkersThings.MOD_ID)
public class ClientRenderRegistry
{
//	@SubscribeEvent
//	public static void onClientRender(EntityViewRenderEvent.FogDensity event)
//	{
//		Entity entity=event.getEntity();
//
//		if(entity instanceof EntityPlayer)
//		{
//			float den=event.getDensity();
//			event.setDensity( 0.05f );
//		}
//
//	}
//	@SubscribeEvent
//	public static void onClientRenderFogColor(EntityViewRenderEvent.FogColors event)
//	{
//		event.setBlue(10);
//		event.setGreen(50);
//		event.setRed(10);
//	}
//	@SubscribeEvent
//	public static void onClient(EntityViewRenderEvent.RenderFogEvent event)
//	{
//		;
//	}

    private static ResourceLocation TEXTURE_LIGHT_RING = TinkersThings.resource("misc/light_ring.png");

    @SubscribeEvent
    public static <T extends EntityLivingBase> void onRenderEntity(RenderLivingEvent.Pre<T> event)
    {
        EntityLivingBase enlb = event.getEntity();
        EntityPlayerSP playerSP = Minecraft.getMinecraft().player;
        if (enlb == null || playerSP == null) return;

        Object obj = enlb.getActivePotionEffect(Potions.bruming);

        if (enlb.getActivePotionEffect(Potions.bruming) != null && enlb.getDistanceSq(playerSP) > 25)
        {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent()
    public static void onRenderGameOverlayEvent(RenderGameOverlayEvent.Pre event)
    {
        if (true) return;
        renderPumpkinOverlay(event.getResolution());
    }

    protected static void renderPumpkinOverlay(ScaledResolution scaledRes)
    {
        GlStateManager.disableDepth();
        GlStateManager.depthMask(false);
        GlStateManager.tryBlendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.disableAlpha();
        Minecraft.getMinecraft().getTextureManager().bindTexture(TEXTURE_LIGHT_RING);
        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder bufferbuilder = tessellator.getBuffer();
        bufferbuilder.begin(7, DefaultVertexFormats.POSITION_TEX);
        bufferbuilder.pos(0.0D, (double) scaledRes.getScaledHeight(), -90.0D).tex(0.0D, 1.0D).endVertex();
        bufferbuilder.pos((double) scaledRes.getScaledWidth(), (double) scaledRes.getScaledHeight(), -90.0D).tex(1.0D, 1.0D).endVertex();
        bufferbuilder.pos((double) scaledRes.getScaledWidth(), 0.0D, -90.0D).tex(1.0D, 0.0D).endVertex();
        bufferbuilder.pos(0.0D, 0.0D, -90.0D).tex(0.0D, 0.0D).endVertex();
        tessellator.draw();
        GlStateManager.depthMask(true);
        GlStateManager.enableDepth();
        GlStateManager.enableAlpha();
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
    }

    private static void registerFluidBallModels()
    {
        // 使用 Forge forgebucket 动态模型: 空球显示 base, 有液体时叠加液体 still 贴图
        // 单独的 fluid_ball_dyn 变体, 避免和 models/item/fluid_ball.json 冲突
        ModelResourceLocation loc = new ModelResourceLocation(
                new ResourceLocation(TinkersThings.MOD_ID, "fluid_ball_dyn"), "inventory");
        ModelLoader.setCustomMeshDefinition(Items.fluidBall, stack -> loc);
        ModelBakery.registerItemVariants(Items.fluidBall, loc);
    }

    @SubscribeEvent
    public static void onTextureStitchEvent(TextureStitchEvent.Pre event)
    {
        ParticleType.onTextureRegisterEvent(event); // 注册粒子效果
    }

    @SubscribeEvent
    public static void registerRenderers(ModelRegistryEvent event)
    {
//		RenderingRegistry.registerEntityRenderingHandler(
//				ProjectileJavelin.class,
//				RendererProjectileJavelin::new
//		);
//		RenderingRegistry.registerEntityRenderingHandler(
//				ProjectileItemPotionTransform.class,
//				RendererProjectileItemPotionTransform::new
//		);

        RenderingRegistry.registerEntityRenderingHandler(
                EntityItemSoul.class,
                RendererEntityItemSoul::new
        );

        RenderingRegistry.registerEntityRenderingHandler(EntityActivatedClayGolem.class, RenderActivatedClayGolem::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityBloodyClayGolem.class,
                manager -> new RenderActivatedClayGolem(manager, "bloody_clay_golem"));

        RenderingRegistry.registerEntityRenderingHandler(EntityFriendlyGreenSlime.class,
                manager -> new RenderFriendlySlime(manager, "friendly_green_slime"));
        RenderingRegistry.registerEntityRenderingHandler(EntityFriendlyBlueSlime.class,
                manager -> new RenderFriendlySlime(manager, "friendly_blue_slime"));
        RenderingRegistry.registerEntityRenderingHandler(EntityFriendlyPurpleSlime.class,
                manager -> new RenderFriendlySlime(manager, "friendly_purple_slime"));
        RenderingRegistry.registerEntityRenderingHandler(EntityFriendlyLavaSlime.class,
                manager -> new RenderFriendlySlime(manager, "friendly_lava_slime"));

        RenderingRegistry.registerEntityRenderingHandler(GrenadeProjectile.class, manager ->
                new net.minecraft.client.renderer.entity.RenderSnowball<GrenadeProjectile>(
                        manager, Items.grenade, Minecraft.getMinecraft().getRenderItem())
                {
                    @Override
                    public ItemStack getStackToRender(GrenadeProjectile entity)
                    {
                        return entity.getVisualStack();
                    }
                });

        FragmentationPackItem.registerClientGui(Items.fragmentationPack);
        registerFluidBallModels();

        for (Field field : Items.class.getDeclaredFields())
        {
            try
            {
                Object obj = field.get(null);
                if (obj instanceof Item)
                {
                    Item item = (Item) field.get(null);
                    // 液体球走动态液体模型, 不要用固定 inventory 模型覆盖
                    if (item == Items.fluidBall) continue;
                    // 分级袋子共用袋身模型 + 稀有度染色
                    if (item instanceof ItemLootBag)
                    {
                        ModelResourceLocation bag = new ModelResourceLocation(
                                new ResourceLocation(TinkersThings.MOD_ID, "bag"), "inventory");
                        ModelLoader.setCustomModelResourceLocation(item, 0, bag);
                        continue;
                    }
                    // 词条道具共用灰度模型 + 词条色染色
                    if (item instanceof ItemTraitToken)
                    {
                        ModelResourceLocation token = new ModelResourceLocation(
                                new ResourceLocation(TinkersThings.MOD_ID, "trait_token"), "inventory");
                        ModelLoader.setCustomModelResourceLocation(item, 0, token);
                        continue;
                    }
                    // 职业刷怪蛋共用原版刷怪蛋双层贴图 + 主/副色染色
                    if (item instanceof ItemProfessionSpawnEgg)
                    {
                        ModelResourceLocation egg = new ModelResourceLocation(
                                new ResourceLocation(TinkersThings.MOD_ID, "spawn_egg_profession"), "inventory");
                        ModelLoader.setCustomModelResourceLocation(item, 0, egg);
                        continue;
                    }
                    ModelResourceLocation mrl = new ModelResourceLocation(item.getRegistryName(), "inventory");
                    ModelLoader.setCustomModelResourceLocation(item, 0, mrl);
//					TinkersThings.log("registered item texture: "+mrl.toString());
                }
            }
            catch (Exception e)
            {
                TinkersThings.log("error when registering item texture");
                TinkersThings.log("field:" + field);
                e.printStackTrace();
            }
        }
        for (Field field : Blocks.class.getDeclaredFields())
        {
            try
            {
                Object obj = field.get(null);
                if (obj instanceof Block)
                {
                    Block block = (Block) obj;
                    Item item = Item.getItemFromBlock(block);
                    ModelResourceLocation mrl = new ModelResourceLocation(item.getRegistryName(), "inventory");
                    ModelLoader.setCustomModelResourceLocation(item, 0, mrl);
//					TinkersThings.log("registered block texture: "+mrl.toString());
                }
            }
            catch (Exception e)
            {
                TinkersThings.log("error when registering block texture");
                TinkersThings.log("field:" + field);
                e.printStackTrace();
            }
        }
        ModelLoader.setCustomStateMapper(Blocks.livingLeaves, new StateMap.Builder()
                .ignore(net.minecraft.block.BlockLeaves.CHECK_DECAY, net.minecraft.block.BlockLeaves.DECAYABLE).build());
        ModelLoader.setCustomStateMapper(Blocks.livingSapling, new StateMap.Builder()
                .ignore(net.minecraft.block.BlockSapling.TYPE, net.minecraft.block.BlockSapling.STAGE).build());
        ModelLoader.setCustomStateMapper(Blocks.livingPlanks, new StateMap.Builder()
                .ignore(net.minecraft.block.BlockPlanks.VARIANT).build());
        ModelLoader.setCustomStateMapper(Blocks.livingSlab, new StateMap.Builder()
                .ignore(firok.tiths.block.BlockLivingSlab.VARIANT).build());
        ModelLoader.setCustomStateMapper(Blocks.livingDoubleSlab, new StateMap.Builder()
                .ignore(firok.tiths.block.BlockLivingSlab.VARIANT).build());
        ModelLoader.setCustomStateMapper(Blocks.blockFarmStoneWater, new StateMap.Builder().ignore(BlockLiquid.LEVEL).build());
        // 盆栽的模型由方块决定，对应 blockstates JSON 中的 normal 变体。
        StateMap.Builder pottedPlantStateMap = new StateMap.Builder()
                .ignore(BlockFlowerPot.LEGACY_DATA, BlockFlowerPot.CONTENTS);
        ModelLoader.setCustomStateMapper(Blocks.blockPottedBlueSilverGrass, pottedPlantStateMap.build());
        ModelLoader.setCustomStateMapper(Blocks.blockPottedBlueSilverEmperor, pottedPlantStateMap.build());
        for (Field field : Fluids.class.getDeclaredFields())
        {
            try
            {
                Object obj = field.get(null);
                if (obj instanceof Fluid)
                {
                    Fluid fluid = (Fluid) obj;
                    Block block = fluid.getBlock();
                    if (block != null)
                    {
                        Item item = Item.getItemFromBlock(block);
                        FluidStateMapper mapper = new FluidStateMapper(fluid);

                        // item-model
                        if (item != net.minecraft.init.Items.AIR)
                        {
                            ModelLoader.registerItemVariants(item);
                            ModelLoader.setCustomMeshDefinition(item, mapper);
                        }
                        // block-model
                        ModelLoader.setCustomStateMapper(block, mapper);
                    }
                }
            }
            catch (Exception e)
            {
                TinkersThings.log("error when registering fluid texture");
                TinkersThings.log("field:" + field);
                e.printStackTrace();
            }
        }
    }

    public static class FluidStateMapper extends StateMapperBase implements ItemMeshDefinition
    {
        public final Fluid fluid;
        public final ModelResourceLocation location;

        public FluidStateMapper(Fluid fluid)
        {
            this.fluid = fluid;

            // have each block hold its fluid per nbt? hm
            this.location = new ModelResourceLocation(new ResourceLocation(TinkersThings.MOD_ID, "fluid_block"), fluid.getName());
        }

        @Override
        protected ModelResourceLocation getModelResourceLocation(IBlockState state)
        {
            return location;
        }

        @Override
        public ModelResourceLocation getModelLocation(ItemStack stack)
        {
            return location;
        }
    }
}
