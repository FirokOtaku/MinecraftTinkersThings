package firok.tiths.common;

import firok.tiths.TinkersThings;
import firok.tiths.common.config.ConfigJson;
import firok.tiths.item.FragmentationPackItem;
import firok.tiths.potion.BasePotion;
import firok.tiths.tile.TECrystallizer;
import firok.tiths.tile.TELavaCrystalBrewingStand;
import firok.tiths.tile.TEPalantir;
import firok.tiths.tile.TEShackingDispenser;
import firok.tiths.tile.logic.TEEnderInterferedBlock;
import firok.tiths.util.StackableTraitRetier;
import firok.tiths.util.conf.MaterialInfo;
import firok.tiths.util.reg.*;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.EntityEntryBuilder;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.registries.IForgeRegistry;
import slimeknights.mantle.client.CreativeTab;
import slimeknights.tconstruct.library.MaterialIntegration;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.materials.*;
import slimeknights.tconstruct.library.traits.ITrait;
import slimeknights.tconstruct.smeltery.block.BlockMolten;

import java.lang.reflect.Field;
import java.util.*;

import static firok.tiths.TinkersThings.log;
import static firok.tiths.util.InnerActions.*;
import static slimeknights.tconstruct.library.materials.MaterialTypes.*;

public final class RegistryHandler
{
    public static final Set<ITrait> traitsTiths = new HashSet<>();
    public static final List<Material> materialsTiths = new ArrayList<>();
    private static List<MaterialIntegration> listIntegration = new ArrayList<>(20);
    public static final CreativeTab tab = new CreativeTab(TinkersThings.MOD_ID, ItemStack.EMPTY);

    private RegistryHandler() {}
//	public static void registerModifiers()
//	{
//		Field[] fields=Modifiers.class.getDeclaredFields();
//		if(true) return;
//
//
//		TinkersThings.log("register modifiers...");
//		for(Field field:fields)
//		{
//			try
//			{
//				Object obj=field.get(null);
//
//				if(obj instanceof ToolModifier)
//				{
//					ToolModifier modifier=(ToolModifier)obj;
//
//					TinkerRegistry.registerModifier(modifier);
//				}
//			}
//			catch (Exception e)
//			{
//				e.printStackTrace();
//			}
//		}
//	}

    //	public static final Map<BlockMolten,ItemBlock> mapFluidBlock2Item=new HashMap<>();
    public static void registerFluids()
    {
        FieldStream.of(Fluids.class, null, Fluid.class)
                .whenFail(e -> {
                    log("error when registering fluid");
                    log(e);
                })
                .forEach((field, anno, fluid) -> {
                    FluidRegistry.registerFluid(fluid);
                    FluidRegistry.addBucketForFluid(fluid);

                    //BlockMolten block = new BlockMolten(fluid);
//                    // Sets names
//                    block.setTranslationKey("molten_" + fluid.getName());
//                    block.setRegistryName(TAIGA.MODID, "molten_" + fluid.getName());
//                    // Registers the fluid in its block form and its corresponding item (block/fluid as item in
//                    // inventory)
//                    ForgeRegistries.BLOCKS.register(block);
//                    ForgeRegistries.ITEMS.register(new ItemBlock(block).setRegistryName(block.getRegistryName()));

                    Block blockFluid;
                    FluidBlock fluidBlock = field.getAnnotation(FluidBlock.class);
                    if (fluidBlock != null)
                    {
                        blockFluid = fluidBlock.value().getConstructor(Fluid.class).newInstance(fluid);
                    }
                    else
                    {
                        blockFluid = new BlockMolten(fluid);
                    }

                    blockFluid.setTranslationKey(Keys.prefMolten + fluid.getName());
                    blockFluid.setRegistryName(TinkersThings.MOD_ID, Keys.prefMolten + fluid.getName());
                    blockFluid.setCreativeTab(tab);

                    ItemBlock itemBlockMolten = new ItemBlock(blockFluid);
                    itemBlockMolten.setRegistryName(blockFluid.getRegistryName());

//					mapFluidBlock2Item.put(blockFluid,itemBlockMolten);

                    ForgeRegistries.BLOCKS.register(blockFluid);
                    ForgeRegistries.ITEMS.register(itemBlockMolten);

                    // 注册匠魂燃料
                    {
                        RegSmelteryFuel regSmelteryFuel = field.getAnnotation(RegSmelteryFuel.class);
                        if (regSmelteryFuel != null)
                        {
                            TinkerRegistry.registerSmelteryFuel(new FluidStack(fluid, regSmelteryFuel.amount()), regSmelteryFuel.duration());
                        }
                    }
                });
    }

    /**
     * 注册属性本身
     */
    public static void registerTraits(Class<?> clasz, Class<? extends ITrait> claszTrait)
    {
        FieldStream.of(clasz, null, claszTrait)
                .whenFail(e -> {
                    log("error when registering traits");
                    log(e);
                })
                .forEach((field, anno, trait) -> {
                    traitsTiths.add(trait);
                    TinkerRegistry.addTrait(trait);
                });
    }

    public static void registerItems(Class<?> classItems, Class<?> classBlocks, String modid)
    {
        tab.setDisplayIcon(new ItemStack(Items.blackrock));
        IForgeRegistry<Item> registry = ForgeRegistries.ITEMS;
//		int countItem=0,countItemBlock=0;
        if (classItems != null)
            FieldStream.of(classItems, null, Item.class, Reg.class)
                    .whenFail(e -> {
                        log("error when registering item");
                        log(e);
                    })
                    .forEach(((field, reg, item) -> {
                        String regValue = reg.value();
                        String regTn = reg.tn();
                        String regUn = reg.un();

                        String tn = regValue.length() > 0 ? regValue : regTn;
                        String un = regValue.length() > 0 ? regValue : regUn;

                        item.setTranslationKey(modid + '.' + un);
                        item.setRegistryName(modid, tn);

                        registry.register(item);

                        item.setCreativeTab(item instanceof FragmentationPackItem
                                ? TinkerRegistry.tabTools : tab);

                        registerOreDict(item, reg.od());// 矿物词典注册
                    }));
        if (classBlocks != null)
            FieldStream.of(classBlocks, null, Block.class, Reg.class)
                    .whenFail(e -> {
                        log("error when registering item block");
                        log(e);
                    })
                    .forEach((field, reg, block) -> {
                        String regValue = reg.value();
                        String regTn = reg.tn();
                        String regUn = reg.un();

                        String tn = regValue.length() > 0 ? regValue : regTn;
                        String un = regValue.length() > 0 ? regValue : regUn;

                        ItemBlock itemBlock;
                        CustomItemBlock customItemBlock = field.getAnnotation(CustomItemBlock.class);
                        if (customItemBlock != null)
                        {
                            itemBlock = customItemBlock.value().getConstructor(Block.class).newInstance(block);
                        }
                        else
                        {
                            itemBlock = new ItemBlock(block);
                        }
                        itemBlock.setTranslationKey(modid + '.' + un);
                        itemBlock.setRegistryName(modid, tn);

                        registry.register(itemBlock);

                        block.setCreativeTab(tab);
                    });

//		TinkersThings.log(String.format("register items: item[%d/%d] item_block[%d/%d]",countItem,fieldsItems.length,countItemBlock,fieldsBlocks.length) );
    }

    public static void registerBlocks(Class<?> classBlocks, String modid)
    {
        IForgeRegistry<Block> registry = ForgeRegistries.BLOCKS;
        FieldStream.of(classBlocks, null, Block.class, Reg.class)
                .whenFail(e -> {
                    log("error when registering block");
                    log(e);
                })
                .forEach((field, reg, block) -> {
                    String regValue = reg.value();
                    String regTn = reg.tn();
                    String regUn = reg.un();

                    String tn = regValue.length() > 0 ? regValue : regTn;
                    String un = regValue.length() > 0 ? regValue : regUn;

                    block.setTranslationKey(modid + '.' + un);
                    block.setRegistryName(modid, tn);

                    registry.register(block);

                    registerOreDict(block, reg.od()); // 矿物词典注册
                });
    }

    public static void registerTileEntities()
    {
        GameRegistry.registerTileEntity(firok.tiths.tile.TEFragmentationPackProcessor.class,
                new ResourceLocation(TinkersThings.MOD_ID, "fragmentation_pack_processor"));
        GameRegistry.registerTileEntity(firok.tiths.tile.TESolidCloudPassageway.class, new ResourceLocation(TinkersThings.MOD_ID, "solid_cloud_passageway"));
        GameRegistry.registerTileEntity(TEShackingDispenser.class, new ResourceLocation(TinkersThings.MOD_ID, "shacking_dispenser"));
        GameRegistry.registerTileEntity(TELavaCrystalBrewingStand.class, new ResourceLocation(TinkersThings.MOD_ID, "lava_crystal_brewing_stand"));
        GameRegistry.registerTileEntity(TEEnderInterferedBlock.class, new ResourceLocation(TinkersThings.MOD_ID, "ender_interfered_block"));
        GameRegistry.registerTileEntity(TECrystallizer.class, new ResourceLocation(TinkersThings.MOD_ID, "crystallizer"));
        GameRegistry.registerTileEntity(TEPalantir.class, new ResourceLocation(TinkersThings.MOD_ID, "palantir"));
//		FieldStream.of(TileEntities.class,null,TileEntity.class)
//				.whenFail(Throwable::printStackTrace)
//				.forEach((field, anno, tileEntity) -> {
//					Class classField=field.getType();
////					if(!TileEntity.class.isAssignableFrom(classField)) return;
//					String name=field.getName();
//					GameRegistry.registerTileEntity(
//							classField,
//							new ResourceLocation(TinkersThings.MOD_ID, name)
//					);
//				});
    }

    /**
     * 注册匠魂材料
     */
    public static void registerMaterials()
    {
        FieldStream.of(TiCMaterials.class, null, Material.class, Compo.class)
                .whenFail(e -> {
                    log("error when registering material");
                    log(e);
                })
                .forEach((field, compo, material) -> {
                    // 检查是否已经注册
                    if (compo == null || TinkerRegistry.getMaterial(material.identifier) != Material.UNKNOWN) return;

                    MaterialInfo info = ConfigJson.getMat(material.identifier);
                    boolean i = Objects.nonNull(info);
                    System.out.println("检查是否跳过:" + material.identifier + " : " + (i ? info.disable : "null_mat_info"));
                    if (i && isTrue(info.disable))
                    {
                        log("跳过材料: " + info.name);
                        return;
                    }


                    // 顶端
                    if (!i || isFalse(info.disableHead))
                    {
                        CompoHead compoHead = field.getAnnotation(CompoHead.class);
                        if (compoHead != null)
                        {
                            HeadMaterialStats statHead = new HeadMaterialStats(
                                    i && Objects.nonNull(info.head_durability) ? info.head_durability : compoHead.durability(),
                                    i && Objects.nonNull(info.head_mining_speed) ? info.head_mining_speed : (float) compoHead.miningspeed(),
                                    i && Objects.nonNull(info.head_attack) ? info.head_attack : (float) compoHead.attack(),
                                    i && Objects.nonNull(info.head_harvest_level) ? info.head_harvest_level : compoHead.harvestLevel()
                            );
                            TinkerRegistry.addMaterialStats(material, statHead);
                        }
                    }
                    // 连接
                    if (!i || isFalse(info.disableHandle))
                    {
                        CompoHandle compoHandle = field.getAnnotation(CompoHandle.class);
                        if (compoHandle != null)
                        {
                            HandleMaterialStats statHandle = new HandleMaterialStats(
                                    i && Objects.nonNull(info.handle_modifier) ? info.handle_modifier : (float) compoHandle.modifier(),
                                    i && Objects.nonNull(info.handle_durability) ? info.handle_durability : compoHandle.durability()
                            );
                            TinkerRegistry.addMaterialStats(material, statHandle);
                        }
                    }
                    // 其它
                    if (!i || isFalse(info.disableExtra))
                    {
                        CompoExtra compoExtra = field.getAnnotation(CompoExtra.class);
                        if (compoExtra != null)
                        {
                            ExtraMaterialStats statExtra = new ExtraMaterialStats(
                                    i && Objects.nonNull(info.extra_durability) ? info.extra_durability : compoExtra.extraDurability()
                            );
                            TinkerRegistry.addMaterialStats(material, statExtra);
                        }
                    }
                    // 弓臂
                    if (!i || isFalse(info.disableBow))
                    {
                        CompoBow compoBow = field.getAnnotation(CompoBow.class);
                        if (compoBow != null)
                        {
                            BowMaterialStats statBow = new BowMaterialStats(
                                    i && Objects.nonNull(info.bow_draw_speed) ? info.bow_draw_speed : (float) compoBow.drawSpeed(),
                                    i && Objects.nonNull(info.bow_range) ? info.bow_range : (float) compoBow.range(),
                                    i && Objects.nonNull(info.bow_bonus_damage) ? info.bow_bonus_damage : (float) compoBow.bonusDamage()
                            );
                            TinkerRegistry.addMaterialStats(material, statBow);
                        }
                    }
                    // 弓弦
                    if (!i || isFalse(info.disableString))
                    {
                        CompoBowString compoBowString = field.getAnnotation(CompoBowString.class);
                        if (compoBowString != null)
                        {
                            BowStringMaterialStats statBowString = new BowStringMaterialStats(
                                    i && Objects.nonNull(info.string_modifier) ? info.string_modifier : (float) compoBowString.modifier()
                            );
                            TinkerRegistry.addMaterialStats(material, statBowString);
                        }
                    }
                    // 箭杆
                    if (!i || isFalse(info.disableShaft))
                    {
                        CompoArrowShaft compoArrowShaft = field.getAnnotation(CompoArrowShaft.class);
                        if (compoArrowShaft != null)
                        {
                            ArrowShaftMaterialStats statArrowShaft = new ArrowShaftMaterialStats(
                                    i && Objects.nonNull(info.shaft_modifier) ? info.shaft_modifier : (float) compoArrowShaft.modifier(),
                                    i && Objects.nonNull(info.shaft_bonus_ammo) ? info.shaft_bonus_ammo : compoArrowShaft.bonusAmmo()
                            );
                            TinkerRegistry.addMaterialStats(material, statArrowShaft);
                        }
                    }
                    // 箭羽
                    if (!i || isFalse(info.disableFletching))
                    {
                        CompoFletching compoFletching = field.getAnnotation(CompoFletching.class);
                        if (compoFletching != null)
                        {
                            FletchingMaterialStats statFletching = new FletchingMaterialStats(
                                    i && Objects.nonNull(info.fletching_accuracy) ? info.fletching_accuracy : (float) compoFletching.accuracy(),
                                    i && Objects.nonNull(info.fletching_modifier) ? info.fletching_modifier : (float) compoFletching.modifier()
                            );
                            TinkerRegistry.addMaterialStats(material, statFletching);
                        }
                    }

                    MaterialIntegration integration = new MaterialIntegration(material, material.getFluid());
                    integration.preInit();
//					TinkerRegistry.integrate(material);

//					MaterialIntegration integration = new MaterialIntegration(material, fluid, name);
//					integration.preInit();
//					if(fluid!=null){
//						TinkerRegistry.integrate(material,fluid);
//					}
//					else
//					{
//						TinkerRegistry.integrate(material);
//					}
                    listIntegration.add(integration);
//					TinkerRegistry.addMaterial(material);

                    materialsTiths.add(material);
                });
    }

    /**
     * 给材料注册属性
     */
    public static void registerMaterialTraits()
    {
        FieldStream.of(TiCMaterials.class, null, Material.class, Compo.class)
                .whenFail(e -> {
                    log("error when registering material trait");
                    log(e);
                })
                .forEach((field, compo, material) -> {
                    // 检查是否已经注册
                    if (compo == null || TinkerRegistry.getMaterial(material.identifier) == Material.UNKNOWN) return;

                    MaterialInfo info = ConfigJson.getMat(material.identifier);
                    boolean i = Objects.nonNull(info);

                    // 顶端
                    {
                        CompoHead compoHead = field.getAnnotation(CompoHead.class);
                        if (compoHead != null)
                        {
                            addMaterialTraits(material, StackableTraitRetier.forBasePart(i && Objects.nonNull(info.head_traits) ? info.head_traits : compoHead.traits()), HEAD);
                        }
                    }
                    // 连接
                    {
                        CompoHandle compoHandle = field.getAnnotation(CompoHandle.class);
                        if (compoHandle != null)
                        {
                            addMaterialTraits(material, i && Objects.nonNull(info.handle_traits) ? info.handle_traits : compoHandle.traits(), HANDLE);
                        }
                    }
                    // 其它
                    {
                        CompoExtra compoExtra = field.getAnnotation(CompoExtra.class);
                        if (compoExtra != null)
                        {
                            addMaterialTraits(material, i && Objects.nonNull(info.extra_traits) ? info.extra_traits : compoExtra.traits(), EXTRA);
                        }
                    }
                    // 弓臂
                    {
                        CompoBow compoBow = field.getAnnotation(CompoBow.class);
                        if (compoBow != null)
                        {
                            addMaterialTraits(material, StackableTraitRetier.forBasePart(i && Objects.nonNull(info.bow_traits) ? info.bow_traits : compoBow.traits()), BOW);
                        }
                    }
                    // 弓弦
                    {
                        CompoBowString compoBowString = field.getAnnotation(CompoBowString.class);
                        if (compoBowString != null)
                        {
                            addMaterialTraits(material, i && Objects.nonNull(info.string_traits) ? info.string_traits : compoBowString.traits(), BOWSTRING);
                        }
                    }
                    // 箭杆
                    {
                        CompoArrowShaft compoArrowShaft = field.getAnnotation(CompoArrowShaft.class);
                        if (compoArrowShaft != null)
                        {
                            addMaterialTraits(material, i && Objects.nonNull(info.shaft_traits) ? info.shaft_traits : compoArrowShaft.traits(), SHAFT);
                        }
                    }
                    // 箭羽
                    {
                        CompoFletching compoFletching = field.getAnnotation(CompoFletching.class);
                        if (compoFletching != null)
                        {
                            addMaterialTraits(material, i && Objects.nonNull(info.fletching_traits) ? info.fletching_traits : compoFletching.traits(), FLETCHING);
                        }
                    }

                    // 通用工具特性：头部给 2 级，手柄 / 额外保持 1 级
                    String[] traitsTool = i && Objects.nonNull(info.traits_tool) ? info.traits_tool : compo.traitsTool();
                    addMaterialTraits(material, StackableTraitRetier.forBasePart(traitsTool), MaterialTypes.HEAD);
                    addMaterialTraits(material, traitsTool, MaterialTypes.EXTRA);
                    addMaterialTraits(material, traitsTool, MaterialTypes.HANDLE);

                    // 通用弓箭特性：弓臂给 2 级（弓臂同时读取 bow 与 head 特性列表）
                    String[] traitsBow = i && Objects.nonNull(info.traits_bow) ? info.traits_bow : compo.traitsBow();
                    addMaterialTraits(material, StackableTraitRetier.forBasePart(traitsBow), MaterialTypes.BOW);
                    addMaterialTraits(material, traitsBow, MaterialTypes.BOWSTRING);
                    addMaterialTraits(material, traitsBow, MaterialTypes.FLETCHING);
                    addMaterialTraits(material, traitsBow, MaterialTypes.SHAFT);
                });
    }

    public static void integrateMaterials()
    {
        for (MaterialIntegration inte : listIntegration)
        {
            inte.integrate();
        }
    }

    public static void registerEntities()
    {
        IForgeRegistry<EntityEntry> registry = ForgeRegistries.ENTITIES;
        for (Field field : Entities.class.getDeclaredFields())
        {
            Class classField = field.getType();
            RegEntity regEntity = field.getAnnotation(RegEntity.class);
            if (!Entity.class.isAssignableFrom(classField) || regEntity == null) continue;

            String name = field.getName();

            registry.register(
                    EntityEntryBuilder.create()
                            .entity((Class<? extends Entity>) classField)
                            .id(name, regEntity.network())
                            .name(name)
                            .tracker(regEntity.tracker(), regEntity.updateFrequency(), regEntity.sendUpdates())
                            .build()
            );
        }
    }

//	public static void registerVillagers()
//	{
//		IForgeRegistry<VillagerProfession> registry=ForgeRegistries.VILLAGER_PROFESSIONS;
//		for(Field field:Villagers.class.getDeclaredFields())
//		{
//			try
//			{
//				Object obj=field.get(null);
//				if(obj instanceof VillagerProfession)
//				{
//					VillagerProfession profession=(VillagerProfession)obj;
//					registry.register(profession);
//				}
//			}
//			catch (Exception e)
//			{
//				e.printStackTrace();
//			}
//		}
//	}

    public static void registerPotions()
    {
        IForgeRegistry<Potion> registry = ForgeRegistries.POTIONS;
        FieldStream.of(Potions.class, null, BasePotion.class)
                .whenFail(e -> {
                    log("error when registering potion");
                    log(e);
                })
                .forEach((field, annotation, potion) -> {
                    String name = field.getName();

                    potion.setPotionName("effect." + name);
                    potion.setRegistryName(name);

                    potion.postInit();

                    registry.register(potion);
                });
    }

    public static void registerOreDict(Block block, String[] ods)
    {
        if (ods == null || ods.length <= 0) return;
        for (String od : ods)
        {
            try
            {
                OreDictionary.registerOre(od, block);
            }
            catch (Exception e)
            {
                log(e);
            }
        }
    }

    public static void registerOreDict(Item item, String[] ods)
    {
        if (ods == null || ods.length <= 0) return;
        for (String od : ods)
        {
            try
            {
                OreDictionary.registerOre(od, item);
            }
            catch (Exception e)
            {
                log(e);
            }
        }
    }
}
