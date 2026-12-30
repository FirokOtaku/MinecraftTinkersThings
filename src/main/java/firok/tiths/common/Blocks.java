package firok.tiths.common;

import firok.tiths.block.*;
import firok.tiths.block.punji.BlockPunjiIron;
import firok.tiths.block.punji.BlockPunjiSoft;
import firok.tiths.block.table.BlockMoonlightConvergingTable;
import firok.tiths.item.ItemBlockHothium;
import firok.tiths.item.ItemBlockStellarium;
import firok.tiths.item.ItemBlockTonium;
import firok.tiths.item.ItemPalantir;
import firok.tiths.util.reg.CustomItemBlock;
import firok.tiths.util.reg.GenConfig;
import firok.tiths.util.reg.GenOre;
import firok.tiths.util.reg.Reg;
import firok.tiths.world.Strategy;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import slimeknights.tconstruct.library.utils.HarvestLevels;

import java.util.function.Predicate;

import static firok.tiths.util.Selectors.*;

@SuppressWarnings("all")
public final class Blocks
{
    @Reg("fragmentation_pack_processor")
    public static final Block fragmentationPackProcessor = new BlockFragmentationPackProcessor();

    @Reg(Keys.prefBlock + Keys.nameActivatedClay)
    public static final Block blockActivatedClay = new BlockActivatedClay(); // 活化黏土块
    @Reg(Keys.blockActivatedPumpkin)
    public static final Block blockActivatedPumpkin = new BlockActivatedPumpkin();
    @Reg(Keys.blockBloodyPumpkin)
    public static final Block blockBloodyPumpkin = new BlockActivatedPumpkin();
    @Reg(Keys.blockActivatedFarmland)
    public static final Block blockActivatedFarmland = new BlockActivatedFarmland();
    @Reg(Keys.blockSolidCloud)
    public static final Block blockSolidCloud = new BlockSolidCloud();
    @Reg(Keys.blockSolidCloudPassageway)
    public static final Block blockSolidCloudPassageway = new BlockSolidCloudPassageway();
    @Reg(Keys.blockSilkFlossGrass)
    public static final Block blockSilkFlossGrass = new BlockHarvestCrop(() -> Items.silkFlossSeed, () -> net.minecraft.init.Items.STRING);
    @Reg(Keys.blockSlimeCorm)
    public static final Block blockSlimeCorm = new BlockHarvestCrop(() -> Items.slimeCormSeed, () -> net.minecraft.init.Items.SLIME_BALL);
    @Reg(Keys.blockToughvine)
    public static final Block blockToughvine = new BlockToughvine();
    @Reg(Keys.blockHangingToughvine)
    public static final Block blockHangingToughvine = new BlockHangingToughvine();
    @Reg(Keys.blockAirPump)
    public static final Block blockAirPump = new BlockCompressed(); // 气泵
    @Reg(Keys.blockAltairium)
    public static final Block blockAltairium = new BlockCompressed().setBeaconBase(); // 河鼓块
    @Reg(Keys.blockBait + "_beetroot")
    public static final Block blockBaitBeetrood = new BlockBait((Predicate) pigAlive); // 甜菜诱饵方块
    @Reg(Keys.blockBait + "_carrot")
    public static final Block blockBaitCarrot = new BlockBait((Predicate) rabbitAlive, (Predicate) pigAlive); // 萝卜诱饵方块
    @Reg(Keys.blockBait + "_fish")
    public static final Block blockBaitFish = new BlockBait((Predicate) catAlive); // 萝卜诱饵方块
    @Reg(Keys.blockBait + "_seed")
    public static final Block blockBaitSeed = new BlockBait((Predicate) chickenAlive); // 种子诱饵方块
    @Reg(Keys.blockBait + "_wheat")
    public static final Block blockBaitWheat = new BlockBait((Predicate) sheepAlive, (Predicate) cowAlive); // 小麦诱饵方块
    @Reg(Keys.blockBrumeJade)
    public static final Block blockBrumeJade = new BlockCompressed(Material.ROCK).setBeaconBase(); // 云玉块
    @Reg(Keys.blockBlackrock)
    public static final Block blockBlackrock = new BlockCompressed(Material.ROCK); // 黑石块
    //	@Reg(Keys.blockBloodPumpkin)
    public static final Block blockBloodPumpkin = new BlockBloodSand(); // 血南瓜
    @Reg(Keys.blockBloodSand)
    public static final Block blockBloodSand = new BlockBloodSand(); // 血沙
    @Reg(Keys.blockBloodyChiseledQuartz)
    public static final Block blockBloodyChiseledQuartz = new BlockBloodyChiseledQuartzBlock(); // 錾制血腥石英块
    @Reg(Keys.blockBloodyPillarQuartz)
    public static final Block blockBloodyPillarQuartz = new BlockCompressed(); // 錾制血腥竖纹石英块
    @Reg(Keys.blockBloodyQuartz)
    public static final Block blockBloodyQuartz = new BlockCompressed(); // 血腥石英块
    @Reg(Keys.prefBlock + Keys.nameBuoy)
    public static final Block blockBuoy = new BlockBuoy(); // 浮筒
    @Reg(Keys.blockBuoyantLight)
    public static final Block blockBuoyantLight = new BlockBuoyantLight(); // 浮灯
    @Reg(Keys.blockChannel)
    public static final Block blockChannel = new BlockChannel(); // 通道
    @Reg(Keys.blockChannel + "_door")
    public static final Block blockChannelDoor = new BlockChannelDoor(); // 通道门
    @Reg(Keys.blockChloroplast)
    public static final Block blockChloroplast = new BlockCompressed().setBeaconBase(); // 叶绿块
    // 矿块
    @Reg(value = Keys.blockCinnabar, od = {"blockCinnabar"})
    public static final Block blockCinnabar = new BlockCompressed(); // 辰砂块
    @Reg(Keys.blockCloud)
    public static final Block blockCloud = new BlockCloud(); // 云
    @Reg(Keys.blockCloud + "_brick")
    public static final Block blockCloudBrick = new BlockCloudBrick(); // 云砖
    // 暂时移除
    // @Reg(Keys.blockCoagulatedBloodSand)
    public static final Block blockCoagulatedBloodSand = new BlockCompressed(Material.SAND); // 凝结血沙
    @Reg(Keys.blockCocoa)
    public static final Block blockCocoa = new BlockCompressed(Material.ROCK); // 可可块
    @Reg(Keys.blockCaramel)
    public static final Block blockCaramel = new BlockCompressed(Material.ROCK); // 焦糖块
    @Reg(Keys.nameCakeCaramel)
    public static final Block cakeCaramel = new BlockFlavoredCake(() -> Items.cakeSliceCaramel); // 焦糖蛋糕
    @Reg(Keys.nameCakeCaramelMilk)
    public static final Block cakeCaramelMilk = new BlockFlavoredCake(() -> Items.cakeSliceCaramelMilk); // 焦糖牛奶蛋糕
    @Reg(Keys.nameCakeCocoaMilk)
    public static final Block cakeCocoaMilk = new BlockFlavoredCake(() -> Items.cakeSliceCocoaMilk); // 可可牛奶蛋糕
    @Reg(Keys.nameCakeCocoa)
    public static final Block cakeCocoa = new BlockFlavoredCake(() -> Items.cakeSliceCocoa); // 可可蛋糕
    @Reg(Keys.nameCakeChocolateCaramel)
    public static final Block cakeChocolateCaramel = new BlockFlavoredCake(() -> Items.cakeSliceChocolateCaramel); // 巧克力焦糖蛋糕
    @Reg(Keys.nameCakeChocolateCaramelMilk)
    public static final Block cakeChocolateCaramelMilk = new BlockFlavoredCake(() -> Items.cakeSliceChocolateCaramelMilk); // 巧克力焦糖牛奶蛋糕
    @Reg(Keys.blockChocolateCaramel)
    public static final Block blockChocolateCaramel = new BlockCompressed(Material.ROCK); // 巧克力焦糖块
    @Reg(Keys.blockColorfulGlass)
    public static final Block blockColorfulGlass = new BlockCompressed(Material.GLASS).enableTransparent().setHardness(0.2f); // 彩色玻璃
    @Reg(value = Keys.blockConsolidatedGlass, od = {"blockGlass", "blockGlassColorless"})
    public static final Block blockConsolidatedGlass = new BlockCompressed(Material.GLASS)
    {
        {
            this.setResistance(200);
        }
    }.enableTransparent(); // 强化玻璃
    @Reg(Keys.blockCordierite)
    public static final Block blockCordierite = new BlockCompressed(Material.ROCK).setBeaconBase(); // 堇青石块
    @Reg(Keys.blockCorundum)
    public static final Block blockCorumdum = new BlockCompressed(Material.ROCK).setBeaconBase(); // 钢玉块
    @Reg(Keys.blockCreepSoil)
    public static final Block blockCreepSoil = new BlockCreepSoil(); // 虫苔
    @Reg(Keys.blockInfestedGrass)
    public static final Block blockInfestedGrass = new BlockInfestedGrass(); // 虫蚀草方块
    @Reg(Keys.blockBlueSilverGrass)
    public static final Block blockBlueSilverGrass = new BlockBlueSilverGrass(); // 蓝银草
    @Reg(Keys.blockBlueSilverEmperor)
    public static final Block blockBlueSilverEmperor = new BlockBlueSilverEmperor(); // 蓝银皇
    @Reg(Keys.blockPottedBlueSilverGrass)
    public static final Block blockPottedBlueSilverGrass = new BlockPottedPlant(
            () -> new net.minecraft.item.ItemStack(blockBlueSilverGrass)); // 盆栽蓝银草
    @Reg(Keys.blockPottedBlueSilverEmperor)
    public static final Block blockPottedBlueSilverEmperor = new BlockPottedPlant(
            () -> new net.minecraft.item.ItemStack(blockBlueSilverEmperor)); // 盆栽蓝银皇
    @Reg(Keys.blockDecurrium)
    public static final Block blockDecurrium = new BlockCompressed(); // 深流钢块
    @Reg(Keys.prefBlock + "ender_interfered_block")
    public static final Block blockEnderInterferedBlock = new BlockEnderInterferedBlock();
    @Reg(Keys.blockFarmStoneWater)
    public static final Block blockFarmStoneWater = new BlockFarmStoneWater();
//	@Reg("block_farm_stone")
//	public static final Block blockFarmStone = new BlockFarmStone(Material.ROCK){};
    @Reg(Keys.blockFlesh)
    public static final Block blockFlesh = new BlockFlesh(); // 血肉块
    @Reg(Keys.blockFulgurite)
    public static final Block blockFulgurite = new BlockOre().setVeryRareOre(); // 闪电熔岩
    @Reg(Keys.blockFurutorin)
    public static final Block blockFurutorin = new BlockCompressed(Material.ROCK).setBeaconBase(); // 泠笛石块
    @Reg(Keys.prefBlock + "gravity_double")
    public static final Block blockGravityDouble = new BlockGravity(Material.ROCK, 2); // 二倍重力砖
    @Reg(Keys.prefBlock + "gravity_triple")
    public static final Block blockGravityTriple = new BlockGravity(Material.ROCK, 3); // 三倍重力砖
    @Reg(Keys.prefBlock + "gravity_quadruple")
    public static final Block blockGravityQuadruple = new BlockGravity(Material.ROCK, 4); // 四倍重力砖
    @Reg(Keys.prefBlock + "gravity_half")
    public static final Block blockGravityHalf = new BlockGravity(Material.ROCK, 0.5f); // 二分重力砖
    @Reg(Keys.prefBlock + "gravity_one_third")
    public static final Block blockGravityOneThird = new BlockGravity(Material.ROCK, 0.333f); // 三分重力砖
    @Reg(Keys.prefBlock + "gravity_one_quarter")
    public static final Block blockGravityOneQuarter = new BlockGravity(Material.ROCK, 0.25f); // 四分重力砖
    @Reg(Keys.prefBlock + "gravity_zero")
    public static final Block blockGravityZero = new BlockGravity(Material.ROCK, 0); // 零重力砖
    @Reg(Keys.blockHalleium)
    public static final Block blockHalleium = new BlockCompressed().setBeaconBase(); // 哈雷块
    @Reg(Keys.blockHeavesand)
    public static final Block blockHeavesand = new BlockCompressed(Material.ROCK).setBeaconBase(); // 沉沙石块
    @Reg(Keys.blockHothium)
    @CustomItemBlock(ItemBlockHothium.class)
    public static final Block blockHothium = new BlockCompressed().setBeaconBase(); // 霍斯块
    @Reg(Keys.blockIcelandSpar)
    public static final Block blockIcelandSpar = new BlockCompressed(Material.ROCK); // 冰洲石块
    @Reg(Keys.blockIceLight)
    public static final Block blockIceLight = new BlockIceLight(); // 冻灯
    @Reg(Keys.blockIcelit)
    public static final Block blockIcelit = new BlockCompressed(Material.ROCK).setLightLevel(8); // 冰明玉块
    @Reg(Keys.blockIcelitTorch)
    public static final Block blockIcelitTorch = new BlockIcelitTorch(); // 冰明火把
    @Reg(Keys.blockIcelitLamp)
    public static final Block blockIcelitLamp = new BlockCompressed(Material.ROCK).setLightLevel(1.0F); // 冰明灯
    @Reg(Keys.blockIcelitGlow)
    public static final Block blockIcelitGlow = new BlockIcelitGlow(); // 灯明 光点
    @Reg(Keys.blockImitatium)
    public static final Block blockImitatium = new BlockCompressed().setBeaconBase(); // 拟素块
    @Reg(Keys.blockImmersedSilver)
    public static final Block blockImmersedSilver = new BlockCompressed().setBeaconBase(); // 沉银块
    @Reg(Keys.blockInertWitherium)
    public static final Block blockInertWitherium = new BlockCompressed().setBeaconBase(); // 惰性凋零块
    @Reg(Keys.blockInkPowder)
    public static final Block blockInkPowder = new BlockCompressed(Material.SAND); // 墨粉块
    @Reg(Keys.blockIrisia)
    public static final Block blockIrisia = new BlockCompressed().setBeaconBase(); // 艾瑞希亚块
    @Reg(Keys.blockLavaCrystal)
    public static final Block blockLavaCrystal = new BlockCompressed(Material.ROCK).setBeaconBase().setLightLevel(1); // 岩浆结晶块
    @Reg(Keys.blockLizanite)
    public static final Block blockLizanite = new BlockCompressed(Material.ROCK).setBeaconBase(); // 坦桑石块
    @Reg(Keys.blockMagiga)
    public static final Block blockMagiga = new BlockCompressed().setBeaconBase(); // 伽钢块
    // 废弃内容
//    @Reg(Keys.blockMercurySulfide)
    public static final Block blockMercurySulfide = new BlockCompressed(); // 汞红块
    @Reg(value = Keys.blockMeteorolite, od = {"meteorolite"})
    @GenOre(times = 1, timeRate = 0.6f, size = 15, minY = 10, maxY = 70, biome = Strategy.ONLY_WHITELIST, biomeWL = {"$desert"})
    public static final BlockOre blockMeteorolite = new BlockOre().setEpicOre(); // 陨石
    @Reg(Keys.prefBlock + "moonlight_converging_table")
    public static final BlockMoonlightConvergingTable blockMoonlightConvergingTable = new BlockMoonlightConvergingTable(); // 月光汇聚平台
    @Reg(value = Keys.blockMoonStone, od = {"blockMoonstone"})
    public static final Block blockMoonStone = new BlockCompressed(Material.ROCK).setBeaconBase();// 月光石块
    @Reg(Keys.blockNitre)
    public static final Block blockNitre = new BlockCompressed(Material.ROCK); // 硝石块
    @Reg(value = Keys.blockOpal, od = {"blockOpal"})
    public static final Block blockOpal = new BlockCompressed(Material.ROCK).enableTransparent().setBeaconBase(); // 欧珀块
    @Reg(Keys.blockOrystal)
    public static final Block blockOrystal = new BlockCompressed(Material.GLASS).enableTransparent(); // 原晶块
    @Reg(Keys.blockOraclium)
    public static final Block blockOraclium = new BlockCompressed().setBeaconBase(); // 神谕块
    @Reg(Keys.blockCrystallizer)
    public static final Block blockCrystallizer = new BlockCrystallizer(); // 结晶器
    @Reg(Keys.blockPalantir)
    @CustomItemBlock(ItemPalantir.class)
    public static final Block blockPalantir = new BlockPalantir(); // 真知晶球
    @Reg(Keys.blockPolarium)
    public static final Block blockPolarium = new BlockCompressed().setBeaconBase(); // 勾陈块
    @Reg(Keys.blockPotos)
    public static final Block blockPotos = new BlockCompressed(Material.ROCK).setBeaconBase(); // 泊水石块
    @Reg(Keys.blockPrehnite)
    public static final Block blockPrehnite = new BlockCompressed(Material.ROCK).setBeaconBase(); // 葡萄石块
    @Reg(Keys.blockProustite)
    public static final Block blockProustite = new BlockCompressed(Material.ROCK); // 硫砷银矿
    @Reg(Keys.blockPunji + "_cloud")
    public static final Block blockPunjiCloud = new BlockPunjiSoft(); // 云钉
    //	@Reg(Keys.blockPunji+"_cobblestone")
//	public static final Block blockPunjiCobblestone = new BlockPunjiCobblestone(); // 圆石钉
    @Reg(Keys.blockPunji + "_iron")
    public static final Block blockPunjiIron = new BlockPunjiIron(); // 铁钉
    //	@Reg(Keys.blockPunji+"_netherrack")
//	public static final Block blockPunjiNetherrack = new BlockPunjiNetherrack(); // 下界岩钉
//	@Reg(Keys.blockPunji+"_obsidian")
//	public static final Block blockPunjiObsidian = new BlockPunjiObsidian(); // 黑曜石钉
    @Reg(Keys.blockPunji + "_sponge")
    public static final Block blockPunjiSponge = new BlockPunjiSoft(); // 海绵钉
    @Reg(Keys.blockRoyalAlloy)
    public static final Block blockRoyalAlloy = new BlockCompressed().setBeaconBase(); // 奢华合金块
    @Reg(Keys.blockRedins)
    public static final Block blockRuby = new BlockCompressed(Material.ROCK).setBeaconBase(); // 虹辉石块
    @Reg(value = "living_log", od = {"logWood"})
    public static final BlockLivingLog livingLog = new BlockLivingLog();
    @Reg(value = "living_leaves", od = {"treeLeaves"})
    public static final BlockLivingLeaves livingLeaves = new BlockLivingLeaves();
    @Reg(value = "living_sapling", od = {"treeSapling"})
    public static final BlockLivingSapling livingSapling = new BlockLivingSapling();
    @Reg(value = "living_planks", od = {"plankWood"})
    public static final Block livingPlanks = new net.minecraft.block.BlockPlanks()
    {
        @Override
        public void getSubBlocks(net.minecraft.creativetab.CreativeTabs tab, net.minecraft.util.NonNullList<net.minecraft.item.ItemStack> list)
        { list.add(new net.minecraft.item.ItemStack(this)); }
        @Override
        public int damageDropped(net.minecraft.block.state.IBlockState state) { return 0; }
    };
    @Reg(value = "living_slab", od = {"slabWood"})
    @CustomItemBlock(firok.tiths.item.ItemLivingSlab.class)
    public static final BlockLivingSlab livingSlab = new BlockLivingSlab();
    @Reg("living_double_slab")
    public static final BlockLivingSlab livingDoubleSlab = new BlockLivingSlab.Double();
    @Reg(value = "living_stairs", od = {"stairWood"})
    public static final Block livingStairs = new net.minecraft.block.BlockStairs(livingPlanks.getDefaultState()) {};

    @Reg(Keys.blockSeaGrass)
    public static final BlockSeaGrass blockSeaGrass = new BlockSeaGrass(); // 海草
    @Reg(Keys.prefBlock + "shacking_dispenser")
    public static final BlockShakingDispenser blockShackingDispenser = new BlockShakingDispenser(); // 振荡发射器
    @Reg(Keys.blockShadowFire)
    public static final BlockShadowFire blockShadowFire = new BlockShadowFire(); // 影炎
    @Reg(Keys.blockSolita)
    public static final Block blockSolita = new BlockCompressed().setBeaconBase(); // 坚金块
    @Reg(value = Keys.blockSpinel, od = {"blockSpinel"})
    public static final Block blockSpinel = new BlockCompressed(Material.ROCK).setBeaconBase(); // 尖晶石块
    @Reg(Keys.blockSteamium)
    public static final Block blockSteamium = new BlockCompressed().setBeaconBase(); // 气钢块
    @Reg(Keys.blockStellarium)
    @CustomItemBlock(ItemBlockStellarium.class)
    public static final Block blockStellarium = new BlockCompressed().setBeaconBase().setLightLevel(1); // 恒星金属块
    @Reg(Keys.blockStellariumObsidian)
    public static final Block blockStellariumObsidian = new Block(Material.ROCK); // 恒星黑曜石
    @Reg(Keys.blockSunStone)
    public static final Block blockSunStone = new BlockCompressed(Material.ROCK).setBeaconBase(); // 日光石块
    @Reg(Keys.blockTalcum)
    public static final Block blockTalcum = new BlockCompressed(Material.ROCK); // 滑石块
    @Reg(Keys.blockTanatonium)
    public static final Block blockTanatonium = new BlockCompressed().setBeaconBase().setLightLevel(1); // 塔拉特妮姆块
    @Reg(Keys.blockTinkerDisintegrator)
    public static final Block blockTinkerDisintegrator = new BlockTinkerDisintegrator(); // 匠魂粉碎机
    @Reg(value = Keys.blockTitanium, od = {"blockTitanium"})
    public static final Block blockTitanium = new BlockCompressed().setBeaconBase(); // 钛块
    @Reg(Keys.blockTonium)
    @CustomItemBlock(ItemBlockTonium.class)
    public static final Block blockTonium = new BlockCompressed().setBeaconBase(); // 钝金块
    @Reg(value = Keys.blockTopaz, od = {"blockTopaz"})
    public static final Block blockTopaz = new BlockCompressed(Material.ROCK).setBeaconBase(); // 托帕石块
    @Reg(Keys.blockTorrentialCrystal)
    public static final Block blockTorrentialCrystal = new BlockCompressed(Material.ROCK).setBeaconBase(); // 激流水晶块
    @Reg(Keys.blockTourmaline)
    public static final Block blockTourmaline = new BlockCompressed(Material.ROCK); // 电气石块
    @Reg(Keys.blockUlun)
    public static final Block blockUlun = new BlockCompressed(Material.ROCK).setBeaconBase(); // 乌润石块
    @Reg(Keys.blockVibratingCrystal)
    public static final Block blockVibratingCrystal = new BlockCompressed(Material.ROCK).setBeaconBase(); // 振晶块
    @Reg(Keys.blockWitherium)
    public static final Block blockWitherium = new BlockCompressed().setBeaconBase(); // 凋零块
    @Reg(Keys.oreAltairium)
    @GenConfig(Keys.nameAltairium)
    public static final Block oreAltairium = new BlockOre().setEpicOre(); // 河鼓矿
    @Reg(Keys.oreBrumeJade)
    @GenConfig(Keys.nameBrumeJade)
    public static final Block oreBrumeJade = new BlockOreBrumeJade(); // 云玉矿
    @Reg(Keys.oreBlackrock)
    @GenConfig(Keys.nameBlackrock)
    public static final Block oreBlackrock = new BlockOre(Items.blackrock, 1, 3, 2, 1, 6).setCommonOre(); // 黑石矿石
    @Reg(Keys.oreBrokenBedrock)
    @GenConfig(Keys.nameBrokenBedrock)
    public static final Block oreBrokenBedrock = new BlockOre(Items.brokenBedrock, 1, 2, 1, 6, 10)
    {{
        setHarvestLevel("pickaxe", HarvestLevels.COBALT);
    }}.setHardness(80f).setResistance(1000); // 破碎基岩
    @Reg(Keys.oreChloroplast)
    @GenConfig(Keys.nameChloroplast)
    public static final Block oreChloroplast = new BlockOreChloroplast().setVeryRareOre(); // 叶绿矿
    @Reg(value = Keys.oreCinnabar, od = {"oreCinnabar", "oreQuicksilver", "oreMercury"})
    @GenConfig(Keys.nameCinnabar)
    public static final Block oreCinnabar = new BlockOre(Items.cinnabar, 1, 3, 2, 3, 5).setCommonOre(); // 辰砂矿石
    @Reg(value = Keys.oreCordierite, od = {"oreCordierite"})
    @GenOre(times = 2, timeRate = 0.5f, size = 2, minY = 10, maxY = 55, biome = Strategy.ONLY_WHITELIST, biomeWL = {"minecraft:taiga_cold", "minecraft:redwood_taiga", "minecraft:taiga", "minecraft:mutated_taiga_cold", "minecraft:mutated_redwood_taiga", "minecraft:mutated_taiga"})
    public static final Block oreCordierite = new BlockOre(Items.cordierite, 1, 1, 1, 4, 6).setRareOre(); // 堇青石矿
    //	@Reg(Keys.oreShell)
    @Reg(Keys.oreCorundum)
//	@GenOre(times = 4, timeRate = 0.7, size = 7, minY = 0, maxY = 28, biome = Strategy.ONLY_WHITELIST, biomeWL = {"$hill"})
    @GenConfig(Keys.nameCorundum)
    public static final Block oreCorundum = new BlockOre(Items.corundum, 1, 1, 1, 2, 4).setRareOre(); // 刚玉矿
    @Reg(Keys.oreFurutorin)
    public static final Block oreFurutorin = new BlockOre(Items.furutorin, 1, 1, 1, 4, 6).setRareOre(); // 泠笛石矿
    @Reg(Keys.oreHalleium)
    @GenConfig(Keys.nameHalleium)
    public static final Block oreHalleium = new BlockOre().setEpicOre(); // 哈雷矿
    @Reg(Keys.oreHeavesand)
    public static final Block oreHeavesand = new BlockOre(Items.heavesand, 1, 1, 1, 4, 6).setRareOre(); // 沉沙石矿
    @Reg(Keys.oreHothium)
    @GenConfig(Keys.nameHothium)
    public static final Block oreHothium = new BlockOre().setEpicOre(); // 霍斯矿
    @Reg(Keys.oreIcelandSpar)
    @GenConfig(Keys.nameIcelandSpar)
    public static final Block oreIcelandSpar = new BlockOre(Items.icelandSpar, 1, 2, 1, 3, 5).setCommonOre(); // 冰洲石矿
    @Reg(Keys.oreIcelit)
    @GenConfig(Keys.nameIcelit)
    public static final Block oreIcelit = new BlockOre(Items.icelit, 1, 1, 1, 3, 5).setLightLevel(0.6f); // 冰明玉矿
    @Reg(Keys.oreImitatium)
    public static final Block oreImitatium = new BlockOre(Material.ROCK, Items.nuggetImitatium, 3, 6, 2, 6, 10)
            .setEpicOre().setLightLevel(0.1f); // 拟素矿
    @Reg(Keys.oreImmersedSilver)
    @GenConfig(Keys.nameImmersedSilver)
    public static final Block oreImmersedSilver = new BlockOre().setVeryRareOre(); // 沉银矿石
    @Reg(Keys.oreInertWitherium)
    @GenConfig(Keys.nameInertWitherium)
    public static final Block oreInertWitherium = new BlockOre().setVeryRareOre(); // 惰性凋零矿
    @Reg(Keys.oreInkPowder)
    @GenConfig(Keys.nameInkPowder)
    public static final Block oreInkPowder = new BlockOre(Items.inkPowder, 2, 4, 2, 2, 7).setCommonOre(); // 墨粉矿石
    @Reg(Keys.oreLavaCrystal)
    @GenConfig(Keys.nameLavaCrystal)
    public static final Block oreLavaCrystal = new BlockOre(Items.lavaCrystal, 1, 1, 1, 3, 6).setVeryRareOre().setLightLevel(1); // 熔岩水晶矿
    @Reg(Keys.oreLizanite)
    @GenConfig(Keys.nameLizanite)
    public static final Block oreLizanite = new BlockOre(Items.lizanite, 1, 1, 1, 4, 6).setRareOre(); // 丽辰石矿
    @Reg(Keys.prefBlock + Keys.nameMesh)
    public static final Block blockMesh = new BlockMesh();
    @Reg(value = Keys.oreMoonStone, od = {"oreMoonstone"})
    @GenConfig(Keys.nameMoonStone)
    public static final Block oreMoonStone = new BlockOre(Items.moonStone, 1, 1, 1, 4, 6).setRareOre(); // 月光石矿
    @Reg(Keys.oreNitre)
    @GenConfig(Keys.nameNitre)
    public static final Block oreNitre = new BlockOre(Items.nitre, 1, 3, 1, 3, 5).setCommonOre(); // 硝石矿
    @Reg(value = Keys.oreOpal, od = {"oreOpal"})
    @GenConfig(Keys.nameOpal)
    public static final Block oreOpal = new BlockOre(Items.opal, 1, 1, 1, 4, 6).setRareOre(); // 欧泊
    @Reg(Keys.orePolarium)
    @GenConfig(Keys.namePolarium)
    public static final Block orePolarium = new BlockOre().setEpicOre(); // 勾陈矿
    @Reg(Keys.orePotos)
    public static final Block orePotos = new BlockOre(Items.potos, 1, 1, 1, 4, 6).setRareOre(); // 泊水石矿
    @Reg(Keys.orePrehnite)
    @GenConfig(Keys.namePrehnite)
    public static final Block orePrehnite = new BlockOre(Items.prehnite, 1, 1, 1, 4, 6).setRareOre(); // 葡萄石矿
    @Reg(Keys.oreProustite)
    @GenConfig(Keys.nameProustite)
    public static final Block oreProustite = new BlockOre(Items.proustite, 1, 1, 1, 4, 6).setRareOre(); // 硫砷银矿
    @Reg(value = Keys.oreRedins)
    @GenConfig(Keys.nameRedins)
    public static final Block oreRedins = new BlockOre(Items.redins, 1, 1, 1, 6, 10).setRareOre(); // 虹辉石矿
    @Reg(Keys.oreSolidDirt)
    @GenConfig("solid_dirt")
    public static final Block oreSolidDirt = new BlockOre().setCommonOre().setHardness(15); // 硬实泥土
    @Reg(Keys.oreSolidSand)
    @GenConfig("solid_sand")
    public static final Block oreSolidSand = new BlockOre().setCommonOre().setHardness(15); // 硬实沙子
    @Reg(Keys.oreSolidStone)
    @GenConfig("solid_stone")
    public static final Block oreSolidStone = new BlockOre().setCommonOre().setHardness(15); // 硬实石头
    @Reg(value = Keys.oreSpinel, od = {"oreSpinel"})
    @GenConfig(Keys.nameSpinel)
    public static final Block oreSpinel = new BlockOre(Items.spinel, 1, 1, 1, 3, 5).setVeryRareOre(); // 尖晶石矿
    @Reg(Keys.oreSteamium)
    public static final Block oreSteamium = new BlockOre().setRareOre(); // 气钢矿
    @Reg(Keys.oreStellarium)
    @GenConfig(Keys.nameStellarium)
    public static final Block oreStellarium = new BlockOre().setEpicOre(); // 恒星金属矿
    @Reg(value = Keys.oreSunStone, od = {"oreSunstone"})
    @GenConfig(Keys.nameSunStone)
    public static final Block oreSunStone = new BlockOre(Items.sunStone, 1, 1, 1, 4, 6).setRareOre(); // 日光石矿
    @Reg(Keys.oreTalcum)
    @GenConfig(Keys.nameTalcum)
    public static final Block oreTalcum = new BlockOre(Items.talcum, 1, 2, 1, 3, 5).setCommonOre(); // 滑石矿
    @Reg(Keys.oreTanatonium)
    @GenConfig(Keys.nameTanatonium)
    public static final Block oreTanatonium = new BlockOre().setEpicOre().setLightLevel(0.2f); // 塔拉特妮姆矿
    @Reg(value = Keys.oreRutile, od = {"oreRutile", "oreTitanium"})
    @GenConfig(Keys.nameTitanium)
    public static final Block oreTitanium = new BlockOre().setEpicOre(); // 金红石矿
    @Reg(Keys.oreTonium)
    @GenConfig(Keys.nameTonium)
    public static final Block oreTonium = new BlockOre().setEpicOre(); // 钝金矿
    @Reg(value = Keys.oreTopaz, od = {"oreTopaz"})
    @GenConfig(Keys.nameTopaz)
    public static final Block oreTopaz = new BlockOre(Items.topaz, 1, 1, 1, 4, 6).setRareOre(); // 托帕石矿
    @Reg(Keys.oreTorrentialCrystal)
    public static final Block oreTorrentialCrystal = new BlockOre(Items.torrentialCrystal, 1, 1, 1, 4, 6).setRareOre(); // 激流水晶矿
    @Reg(value = Keys.oreTourmaline, od = {"oreTourmaline"})
    @GenConfig(Keys.nameTourmaline)
    public static final Block oreTourmaline = new BlockOre(Items.tourmaline, 1, 2, 1, 2, 4).setRareOre(); // 电气石矿
    @Reg(Keys.oreTreeRoot)
    @GenConfig(Keys.nameTreeRoot)
    public static final Block oreTreeRoot = new BlockOre(Material.WOOD, Material.WOOD.getMaterialMapColor(), Items.treeRoot, 1, 3, 1, 2, 4)
    {{
        setSoundType(SoundType.WOOD);
        setHardness(2.0f);
        setResistance(25);
    }}; // 树根
    @Reg(Keys.oreUlun)
    public static final Block oreUlun = new BlockOre(Items.ulun, 1, 1, 1, 4, 6).setRareOre(); // 乌润石矿
    @Reg(Keys.oreVibratingCrystal)
    @GenConfig(Keys.nameVibratingCrystal)
    public static final Block oreVibratingCrystal = new BlockOre(Items.vibratingCrystal, 1, 3, 1, 5, 7).setVeryRareOre(); // 振晶矿
    @Reg(Keys.oreWitherium)
    public static final Block oreWitherium = new BlockOre().setVeryRareOre(); // 凋零矿

    static
    {
        blockStellariumObsidian.setHardness(50F).setResistance(1200F).setHarvestLevel("pickaxe", HarvestLevels.OBSIDIAN);
    }

    private Blocks() {}

    // 植物
//	@Reg(Keys.saplingHura)
//	public static final Block blockSaplingHura = new BlockSapling(GenTreeHura::generate,3);
//	@Reg(Keys.logHura)
//	public static final Block blockLogHura = new BlockWood();
//	@Reg(Keys.leafHura)
//	public static final Block blockLeafHura = new BlockLeaf(blockSaplingHura,60);

//	@Reg(Keys.saplingBlood)
//	public static final Block blockSaplingBlood = new BlockSapling();
//	@Reg(Keys.logBlood)
//	public static final Block blockLogBlood = new BlockWood();
//	@Reg(Keys.leafBlood)
//	public static final Block blockLeafBlood = new BlockLeaf(blockSaplingBlood,50);

    // 逻辑方块
//	@Reg(Keys.blockLogicSearing)
//	public static final Block logicSearing = new BlockLogicSearing(); // 逻辑 - 焦黑窖
//	@Reg("gem_brewin_stand")
//	public static final Block gemBrewingStand = new BlockSpecialBrewingStand(); 宝石酿造台
//	static
//	{
//		TEGemBrewingStand.registerFixesBrewingStand(Minecraft.getMinecraft().getDataFixer());
//	}
}
