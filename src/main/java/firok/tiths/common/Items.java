package firok.tiths.common;

import baubles.api.BaubleType;
import firok.tiths.TinkersThings;
import firok.tiths.gen.BagType;
import firok.tiths.gen.ToolTier;
import firok.tiths.item.FragmentationPackItem;
import firok.tiths.item.GrenadeItem;
import firok.tiths.item.*;
import firok.tiths.item.bauble.*;
import firok.tiths.traits.TraitRadiant;
import firok.tiths.util.reg.Reg;
import net.minecraft.init.MobEffects;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ResourceLocation;

import javax.annotation.Nullable;

import static firok.tiths.common.Keys.*;
import static net.minecraft.init.Blocks.FARMLAND;

@SuppressWarnings("all")
public final class Items
{
    @Reg(nameAirBomb)
    public static final Item airBomb = new ItemAirBomb(); // 空气弹
    //	@Reg(nameAirBubble)
    public static final Item airBubble = new ItemAirSupply(50).setMaxStackSize(64); // 气泡
    @Reg(nameAirTank)
    public static final Item airTank = new ItemAirTank(); // 空气罐
    @Reg(nameAmuletIron)
    public static final Item amuletIron = new ItemBauble(BaubleType.AMULET); // 铁护身符
    @Reg(nameAmuletPerturbance)
    public static final Item amuletPerturbance = new ItemAmuletPerturbance().setRarity(EnumRarity.RARE); // 扰动护符
    @Reg(nameAmuletSoulStone)
    public static final Item amuletSoulStone = new ItemSoulStone().setRarity(EnumRarity.RARE); // 灵魂石护身符
    @Reg(nameAmuletSoulStoneInfinite)
    public static final Item amuletSoulStoneCreative = new ItemSoulStoneCreative().setRarity(TithsRarity.CreativeOnly); // 创造模式灵魂石护身符
    @Reg(value = nameAncientBookIrisia, od = {"book"})
    public static final Item ancientBookIrisia = new ItemXP(true, 20); // 艾瑞西亚古籍
    @Reg(nameBeetrootStack)
    public static final Item beetrootStack = new ItemBait(Blocks.blockBaitBeetrood); // 甜菜捆
    @Reg(value = nameBrumeJade, od = {"gem", "jade", "gemJade"})
    public static final Item brumeJade = new ItemCustom(); // 云玉
    @Reg(prefBelt + nameTraitHeavy)
    public static final Item beltHeavy = new ItemBaubleEffect(BaubleType.BELT, Potions.heavy); // 沉重腰带
    @Reg(nameBeltLeather)
    public static final Item beltLeather = new ItemBauble(BaubleType.BELT); // 皮腰带
    @Reg(nameBeltOceanic)
    public static final Item beltOceanic = new ItemBeltOceanic(); // 远洋腰带
    @Reg(nameBeltSoulWatcher)
    public static final Item beltSoulWatcher = new ItemSoulWatchBauble(BaubleType.BELT).setRarity(EnumRarity.UNCOMMON);
    @Reg(nameBeltStonePhasing)
    public static final Item beltStonePhasing = new ItemBauble(BaubleType.BELT).setRarity(EnumRarity.UNCOMMON); // 石之相变腰带
    // 原材料 - 矿
//	@Reg(nameSkyCrystal)
//	public static final Item skyCrystal = new ItemCustom(); // 天空水晶
//	@Reg(nameStormCrystal)
//	public static final Item stormCrystal = new ItemCustom(); // 风暴水晶
//	@Reg(namePhantomCrystal)
//	public static final Item phantomCrystal = new ItemCustom(); // 异象水晶
//	@Reg(nameAntiGravCrystal)
//	public static final Item antiGravCrystal = new ItemCustom(); // 反重力水晶
    @Reg(value = nameBlackrock)
    public static final Item blackrock = new ItemCustom(); // 黑石
    @Reg(nameBrokenBedrock)
    public static final Item brokenBedrock = new ItemCustom(); // 破碎基岩
    @Reg(nameBrokenIce)
    public static final Item brokenIce = new ItemCustom(); // 碎冰
    @Reg(nameBuoy)
    public static final Item buoy = new ItemBuoy(); // 浮筒
    @Reg(nameBuoyantLight)
    public static final Item buoyantLight = new ItemBuoyantLight(); // 浮灯
    @Reg(nameCakeBatter)
    public static final Item cakeBatter = new ItemCustom(); // 蛋糕坯
    @Reg(namePopsicleBlank)
    public static final Item popsicleBlank = new ItemCustom(); // 棒冰坯
    @Reg(namePopsicleCaramel)
    public static final Item popsicleCaramel = new ItemCustomFood(2, 0.1f, false); // 焦糖棒冰
    @Reg(namePopsicleCaramelMilk)
    public static final Item popsicleCaramelMilk = new ItemCustomFood(2, 0.1f, false); // 焦糖牛奶棒冰
    @Reg(namePopsicleCocoaMilk)
    public static final Item popsicleCocoaMilk = new ItemCustomFood(2, 0.1f, false); // 可可牛奶棒冰
    @Reg(namePopsicleCocoa)
    public static final Item popsicleCocoa = new ItemCustomFood(2, 0.1f, false); // 可可棒冰
    @Reg(namePopsicleChocolateCaramel)
    public static final Item popsicleChocolateCaramel = new ItemCustomFood(2, 0.1f, false); // 巧克力焦糖棒冰
    @Reg(namePopsicleChocolateCaramelMilk)
    public static final Item popsicleChocolateCaramelMilk = new ItemCustomFood(2, 0.1f, false); // 巧克力焦糖牛奶棒冰
    @Reg(nameCakeSliceCaramel)
    public static final Item cakeSliceCaramel = new ItemCustomFood(2, 0.1f, false); // 焦糖蛋糕片
    @Reg(nameCakeSliceCaramelMilk)
    public static final Item cakeSliceCaramelMilk = new ItemCustomFood(2, 0.1f, false); // 焦糖牛奶蛋糕片
    @Reg(nameCakeSliceCocoaMilk)
    public static final Item cakeSliceCocoaMilk = new ItemCustomFood(2, 0.1f, false); // 可可牛奶蛋糕片
    @Reg(nameCakeSliceCocoa)
    public static final Item cakeSliceCocoa = new ItemCustomFood(2, 0.1f, false); // 可可蛋糕片
    @Reg(nameCakeSlice)
    public static final Item cakeSlice = new ItemCustomFood(2, 0.1f, false); // 蛋糕片
    @Reg(nameCaramel)
    public static final Item caramel = new ItemCustomFood(1, 0.1f, false); // 焦糖
    @Reg(nameCaramelApple)
    public static final Item caramelApple = new ItemCustomFood(5, 0.4f, false); // 焦糖苹果
    @Reg(nameCaramelStick)
    public static final Item caramelStick = new ItemCustomFood(2, 0.1f, false); // 焦糖棒
    @Reg(nameChocolateApple)
    public static final Item chocolateApple = new ItemCustomFood(5, 0.4f, false); // 巧克力苹果
    @Reg(nameChocolateStick)
    public static final Item chocolateStick = new ItemCustomFood(2, 0.1f, false); // 巧克力棒
    @Reg(nameCakeSliceChocolateCaramel)
    public static final Item cakeSliceChocolateCaramel = new ItemCustomFood(2, 0.1f, false); // 巧克力焦糖蛋糕片
    @Reg(nameCakeSliceChocolateCaramelMilk)
    public static final Item cakeSliceChocolateCaramelMilk = new ItemCustomFood(2, 0.1f, false); // 巧克力焦糖牛奶蛋糕片
    @Reg(nameSandwichBreadCaramel)
    public static final Item sandwichBreadCaramel = new ItemCustomFood(7, 0.7f, false); // 焦糖夹心面包
    @Reg(nameSandwichBreadCaramelMilk)
    public static final Item sandwichBreadCaramelMilk = new ItemCustomFood(7, 0.7f, false); // 焦糖牛奶夹心面包
    @Reg(nameSandwichBreadCocoaMilk)
    public static final Item sandwichBreadCocoaMilk = new ItemCustomFood(7, 0.7f, false); // 可可牛奶夹心面包
    @Reg(nameSandwichBreadCocoa)
    public static final Item sandwichBreadCocoa = new ItemCustomFood(7, 0.7f, false); // 可可夹心面包
    @Reg(nameSandwichBreadChocolateCaramel)
    public static final Item sandwichBreadChocolateCaramel = new ItemCustomFood(7, 0.7f, false); // 巧克力焦糖夹心面包
    @Reg(nameSandwichBreadChocolateCaramelMilk)
    public static final Item sandwichBreadChocolateCaramelMilk = new ItemCustomFood(7, 0.7f, false); // 巧克力焦糖牛奶夹心面包
    @Reg(nameCarrotStack)
    public static final Item carrotStack = new ItemBait(Blocks.blockBaitCarrot); // 萝卜捆
    @Reg(nameCharmSoulWatcher)
    public static final Item charmSoulWatcher = new ItemSoulWatchBauble(BaubleType.CHARM).setRarity(EnumRarity.UNCOMMON);
    @Reg(nameActivatedClay)
    public static final Item activatedClay = new ItemCustom(); // 活化黏土
    @Reg(nameActivatedCrystal)
    public static final Item activatedCrystal = new ItemActivatedCrystal();
    @Reg(nameActivatedSlimeBallGreen)
    public static final Item activatedSlimeBallGreen = new ItemActivatedSlimeBall(ItemActivatedSlimeBall.Variant.GREEN);
    @Reg(nameActivatedSlimeBallBlue)
    public static final Item activatedSlimeBallBlue = new ItemActivatedSlimeBall(ItemActivatedSlimeBall.Variant.BLUE);
    @Reg(nameActivatedSlimeBallPurple)
    public static final Item activatedSlimeBallPurple = new ItemActivatedSlimeBall(ItemActivatedSlimeBall.Variant.PURPLE);
    @Reg(nameActivatedSlimeBallLava)
    public static final Item activatedSlimeBallLava = new ItemActivatedSlimeBall(ItemActivatedSlimeBall.Variant.LAVA);
    @Reg(nameOriginSeed)
    public static final Item originSeed = new ItemCustom();
    @Reg(nameBlueSilverGrassSeed)
    public static final Item blueSilverGrassSeed = new ItemBlueSilverGrassSeed(); // 蓝银草种子
    @Reg(nameSilkFlossSeed)
    public static final Item silkFlossSeed = new net.minecraft.item.ItemSeeds(Blocks.blockSilkFlossGrass, FARMLAND);
    @Reg(nameSlimeCormSeed)
    public static final Item slimeCormSeed = new net.minecraft.item.ItemSeeds(Blocks.blockSlimeCorm, FARMLAND);
    @Reg(nameChloroplastDressing)
    public static final Item chloroplastDressing = new ItemCustom(); // 叶绿敷料
    @Reg(nameChloroplastLight)
    public static final Item chloroplastLight = new ItemChloroplastLight(); // 叶绿提灯
    @Reg(value = nameCinder, od = {"dyeBlack"})
    public static final Item cinder = new ItemCustom(); // 煤屑
    // 原材料 - 各种
    @Reg(value = nameCinnabar, od = {"cinnabar", "quicksilver", "mercury", "gemCinnabar", "crystalCinnabar"})
    public static final Item cinnabar = new ItemCustom(); // 辰砂
    @Reg(value = nameCordierite, od = {"gem", "gemCordierite", "cordierite"})
    public static final Item cordierite = new ItemCustom(); // 堇青石
    @Reg(value = nameCorundum, od = {"gem"})
    public static final Item corundum = new ItemCustom(); // 钢玉
    @Reg(nameDebug)
    public static final Item debug = new ItemDebug().setRarity(TithsRarity.CreativeOnly); // 调试工具
    @Reg(nameDebugClearStone)
    public static final Item debugClearStone = new ItemDebugClearStone().setRarity(TithsRarity.CreativeOnly); // 调试工具-清空石头
    @Reg(nameDisposableAirTank)
    public static final Item disposableAirTank = new ItemAirSupply(200).setAutoSupply().setMaxStackSize(32); // 一次性空气罐
    @Reg(nameDriller)
    public static final Item driller = new ItemCustom(); // 打孔器
    // 粉末
    @Reg(Keys.dustBlackrock)
    public static final Item dustBlackrock = new ItemCustom(); // 黑石粉
    //	@Reg(Keys.dustChloroplast)
    public static final Item dustChloroplast = new ItemCustom(); // 叶绿粉末
    @Reg(value = Keys.dustStone, od = {"dustStone"})
    public static final Item dustStone = new ItemCustom(); // 石粉
    @Reg(Keys.dustStoneCoal)
    public static final Item dustStoneCoalMixed = new ItemCustom(); // 石-煤混合粉末
    @Reg(nameEnderCreviceShard)
    public static final Item enderCreviceShard = new ItemCustom(); // 末影裂隙碎片
    @Reg(nameEnderDragonSquama)
    public static final Item enderDragonSquama = new ItemCustom().setRarity(EnumRarity.UNCOMMON); // 末影龙鳞
    @Reg(nameEnderTurbulenceCandy)
    public static final ItemFood enderTurbulenceCandy = new ItemEnderTurbulenceCandy(4, 0.4f, false); // 末影乱流糖果

    @Reg(nameFlour)
    public static final Item flour = new ItemCustom(); // 面粉
    @Reg(nameFlesh)
    public static final Item flesh = new ItemCustom(); // 血肉，不能食用
    @Reg(nameFleshHalfCooked)
    public static final Item fleshHalfCooked = new ItemCustomFood(6, 0.6f, false)
            .setPotionEffect(new PotionEffect(MobEffects.WEAKNESS, 400, 0), 1); // 半熟血肉
    @Reg(nameFleshCooked)
    public static final Item fleshCooked = new ItemCustomFood(18, 1f, false); // 熟血肉
    @Reg(nameFishStack)
    public static final Item fishStack = new ItemBait(Blocks.blockBaitFish); // 鱼捆
    @Reg(nameFluidBall)
    public static final ItemFluidBall fluidBall = new ItemFluidBall(); // 液体球
    @Reg(nameFluidCollector)
    public static final ItemFluidCollector fluidCollector = new ItemFluidCollector(); // 液体收集器
    @Reg(nameFluorescentGel)
    public static final Item fluorescentGel = new ItemFluorescentGel(); // 荧光凝胶
    @Reg(value = nameFormerCrystal)
    public static final Item formerCrystal = new ItemFormerCrystal().setRarity(EnumRarity.UNCOMMON); // 往昔水晶
    @Reg(nameFurutorin)
    public static final Item furutorin = new ItemCustom(); // 泠笛石
    // 消耗品
//	@Reg(nameGatewayGem)
    public static final Item gatewayGem = new ItemGatewayGem(4); // 折跃之石
    // 暂时移除
    // @Reg(nameHardSpiderLeg)
    public static final Item hardSpiderLeg = new ItemCustom(); // 坚硬蛛腿
    @Reg(nameHardener)
    public static final Item hardener = new ItemCustom(); // 硬化剂
    @Reg(nameHeavesand)
    public static final Item heavesand = new ItemCustom(); // 沉沙石
    // 食物
    @Reg(nameHotBread)
    public static final Item hotBread = new ItemHotFood(4, 0.4f, false); // 灼热面包
    @Reg(nameHotFish)
    public static final Item hotFish = new ItemHotFood(6, 0.6f, false); // 灼热鱼
    @Reg(nameIcelandSpar)
    public static final Item icelandSpar = new ItemCustom(); // 冰洲石
    @Reg(nameIcelit)
    public static final Item icelit = new ItemCustom(); // 冰明玉
    @Reg(Keys.ingotAltairium)
    public static final Item ingotAltairium = new ItemCustom(); // 河鼓锭
    @Reg(Keys.ingotChloroplast)
    public static final Item ingotChloroplast = new ItemCustom(); // 叶绿锭
    @Reg(Keys.ingotCocoa)
    public static final Item ingotCocoa = new ItemCustom(); // 可可锭
    @Reg(Keys.ingotDecurrium)
    public static final Item ingotDecurrium = new ItemCustom(); // 深流钢锭
    @Reg(Keys.ingotGrain)
    public static final Item ingotGrain = new ItemCustom(); // 谷砖
    @Reg(Keys.ingotHalleium)
    public static final Item ingotHalleium = new ItemCustom(); // 哈雷锭
    @Reg(Keys.ingotHothium)
    public static final Item ingotHothium = new ItemInventoryEffector(new PotionEffect(Potions.extreme_freezing, 40, 0)); // 霍斯锭
    @Reg(Keys.ingotImitatium)
    public static final Item ingotImitatium = new ItemCustom(); // 拟素锭
    @Reg(Keys.ingotImmersedSilver)
    public static final Item ingotImmersedSilver = new ItemCustom(); // 沉银锭
    @Reg(Keys.ingotInertWitherium)
    public static final Item ingotInertWitherium = new ItemCustom(); // 惰性凋零锭
    @Reg(Keys.ingotIrisia)
    public static final Item ingotIrisia = new ItemCustom(); // 艾瑞西亚锭
    @Reg(value = Keys.ingotMagiga)
    public static final Item ingotMagiga = new ItemCustom(); // 伽钢锭
    @Reg(Keys.ingotOraclium)
    public static final Item ingotOraclium = new ItemCustom(); // 神谕锭
    @Reg(Keys.ingotPolarium)
    public static final Item ingotPolarium = new ItemCustom(); // 勾陈锭
    @Reg(Keys.ingotRoyalAlloy)
    public static final Item ingotRoyalAlloy = new ItemCustom(); // 奢华合金锭
    @Reg(value = Keys.ingotSolita)
    public static final Item ingotSolita = new ItemCustom(); // 坚金锭
    @Reg(Keys.ingotSteamium)
    public static final Item ingotSteamium = new ItemCustom(); // 气钢锭
    @Reg(Keys.ingotStellarium)
    public static final Item ingotStellarium = new ItemInventoryEffector(carrier -> TraitRadiant.ignite(carrier, 2)); // 恒星金属锭
    @Reg(Keys.ingotTanatonium)
    public static final Item ingotTanatonium = new ItemCustom(); // 塔拉特妮姆锭
    @Reg(value = Keys.ingotTitanium, od = {"ingotTitanium"})
    public static final Item ingotTitanium = new ItemCustom(); // 钛锭
    @Reg(Keys.ingotTonium)
    public static final Item ingotTonium = new ItemInventoryEffector(new PotionEffect(Potions.heavy, 80, 0)); // 钝金锭
    @Reg(Keys.ingotWitherium)
    public static final Item ingotWitherium = new ItemCustom(); // 凋零锭
    @Reg(value = nameInkPowder, od = {"dye", "dyeBlack"})
    public static final Item inkPowder = new ItemCustom(); // 墨粉
    @Reg(nameInkySlime)
    public static final Item inkySlime = new ItemCustom(); // 墨染粘液
    @Reg(nameLapsingCharm)
    public static final Item lapsingCharm = new ItemCharmLapsing(); // 回溯纹章
    @Reg(nameLavaCrystal)
    public static final Item lavaCrystal = new ItemCustom(); // 岩浆结晶
    @Reg(nameBeltLeveling)
    public static final Item levelingBelt = new ItemBeltLeveling(); // 地平腰带
    @Reg(value = nameLizanite, od = {"gem"})
    public static final Item lizanite = new ItemCustom(); // 丽辰石
    // 废弃内容
//    @Reg(nameMercurySulfide)
    public static final Item mercurySulfide = new ItemCustom(); // 汞红锭
    @Reg(value = nameMoonStone, od = {"gem", "gemMoonstone", "moonstone"})
    public static final Item moonStone = new ItemCustom(); // 月光石
    @Reg(nameMesh)
    public static final Item net = new ItemCustom(); // 网
    @Reg(value = nameNitre, od = {"dyeGray", "dustSaltpeter", "dustNitre"})
    public static final Item nitre = new ItemCustom(); // 硝石
    @Reg(Keys.nuggetAltairium)
    public static final Item nuggetAltairium = new ItemCustom(); // 河鼓粒
    @Reg(Keys.nuggetChloroplast)
    public static final Item nuggetChloroplast = new ItemCustom(); // 叶绿粒
    @Reg(Keys.nuggetCocoa)
    public static final Item nuggetCocoa = new ItemCustom(); // 可可粒
    @Reg(Keys.nuggetDecurrium)
    public static final Item nuggetDecurrium = new ItemCustom(); // 深流钢粒
    @Reg(Keys.nuggetHalleium)
    public static final Item nuggetHalleium = new ItemCustom(); // 哈雷粒
    @Reg(Keys.nuggetHothium)
    public static final Item nuggetHothium = new ItemCustom(); // 霍斯粒
    @Reg(Keys.nuggetImitatium)
    public static final Item nuggetImitatium = new ItemCustom(); // 拟素粒
    @Reg(Keys.nuggetImmersedSilver)
    public static final Item nuggetImmersedSilver = new ItemCustom(); // 沉银粒
    @Reg(Keys.nuggetInertWitherium)
    public static final Item nuggetInertWitherium = new ItemCustom(); // 惰性凋零粒
    @Reg(Keys.nuggetIrisia)
    public static final Item nuggetIrisia = new ItemCustom(); // 艾瑞西亚粒
    @Reg(value = Keys.nuggetMagiga)
    public static final Item nuggetMagiga = new ItemCustom(); // 伽钢粒
    @Reg(Keys.nuggetOraclium)
    public static final Item nuggetOraclium = new ItemCustom(); // 神谕粒
    @Reg(Keys.nuggetPolarium)
    public static final Item nuggetPolarium = new ItemCustom(); // 勾陈粒
    @Reg(Keys.nuggetRoyalAlloy)
    public static final Item nuggetRoyalAlloy = new ItemCustom(); // 奢华合金粒
    @Reg(value = Keys.nuggetSolita)
    public static final Item nuggetSolita = new ItemCustom(); // 坚金粒
    @Reg(Keys.nuggetSteamium)
    public static final Item nuggetSteamium = new ItemCustom(); // 气钢粒
    @Reg(Keys.nuggetStellarium)
    public static final Item nuggetStellarium = new ItemCustom(); // 恒星金属粒
    @Reg(Keys.nuggetTanatonium)
    public static final Item nuggetTanatonium = new ItemCustom(); // 塔拉特妮姆粒
    @Reg(value = Keys.nuggetTitanium, od = {"nuggetTitanium"})
    public static final Item nuggetTitanium = new ItemCustom(); // 钛粒
    @Reg(Keys.nuggetTonium)
    public static final Item nuggetTonium = new ItemCustom(); // 钝金粒
    @Reg(Keys.nuggetWitherium)
    public static final Item nuggetWitherium = new ItemCustom(); // 凋零粒
    @Reg(value = nameOpal, od = {"gem", "gemOpal", "opal"})
    public static final Item opal = new ItemCustom(); // 欧珀
    @Reg(value = nameOrystal, od = {"gem", "gemOrystal", "orystal"})
    public static final Item orystal = new ItemCustom(); // 原晶
    @Reg(nameOxygenMask)
    public static final Item oxygenMask = new ItemOxygenMask(); // 氧气面罩
    @Reg(value = namePage, od = {"paper"})
    public static final ItemLangPage page = new ItemLangPage();
    @Reg(value = namePhasingGem, od = {"gem"})
    public static final Item phasingGem = new ItemCustom(); // 相变之石
    @Reg(namePolisher)
    public static final Item polisher = new ItemCustom(); // 打磨剂
    @Reg(namePotos)
    public static final Item potos = new ItemCustom(); // 泊水石
    @Reg(value = namePrehnite, od = {"gem", "gemPrehnite", "prehnite"})
    public static final Item prehnite = new ItemCustom(); // 葡萄石
    @Reg(nameProustite)
    public static final Item proustite = new ItemCustom(); // 硫砷银
    // 唱片
    @Reg(value = Keys.recordTinkersEfforts, od = {"record"})
    public static final Item recordTinkersEfforts = new ItemRecord(Keys.recordTinkersEfforts, SoundEvents.recordTinkersEfforts);
    @Reg(value = Keys.recordTinkersImagination, od = {"record"})
    public static final Item recordTinkersImagination = new ItemRecord(Keys.recordTinkersImagination, SoundEvents.recordTinkersImagination);
    @Reg(value = Keys.recordTinkersWill, od = {"record"})
    public static final Item recordTinkersWill = new ItemRecord(Keys.recordTinkersWill, SoundEvents.recordTinkersWill);
    @Reg(value = nameRedins, od = {"gem"})
    public static final Item redins = new ItemCustom(); // 红辉石
    @Reg(nameRingSoulGather)
    public static final Item ringSoulGather = new ItemSoulGatherBauble(BaubleType.RING, 1, 0);
    public static final Item ringSoulGatherCreative = new ItemSoulGatherBauble(BaubleType.RING, 100, 0).setRarity(TithsRarity.CreativeOnly);
    @Reg(nameSeedStack)
    public static final Item seedStack = new ItemBait(Blocks.blockBaitSeed); // 种子捆
    @Reg(nameShell)
    public static final Item shell = new ItemCustomFood(1, 0.2f, false); // 贝壳
    @Reg(nameShellCooked)
    public static final Item shellCooked = new ItemCustomFood(2, 0.2f, false); // 熟贝壳
    @Reg(nameShellNecklace)
    public static final Item shellNecklace = new ItemBauble(BaubleType.AMULET); // 贝壳项链
    @Reg(nameSilverfishEggs)
    public static final Item silverfishEggs = new ItemCustom(); // 蠹虫卵
    @Reg(nameSoul)
    public static final Item soul = new ItemSoul().setRarity(TithsRarity.Special); // 灵魂
    @Reg(nameSoulBeacon)
    public static final Item soulBeacon = new ItemSoulBeacon().setRarity(EnumRarity.RARE); // 灵魂信标
    // 原材料 - 怪物掉落
    // 暂时移除
    // @Reg(nameSpiderLeg)
    public static final Item spiderLeg = new ItemCustom(); // 蛛腿
    @Reg(value = nameSpinel, od = {"gem", "gemSpinel", "spinel"})
    public static final Item spinel = new ItemCustom(); // 尖晶石
    @Reg(value = nameSunStone, od = {"gem", "gemSunstone", "sunstone", "suntone"})
    public static final Item sunStone = new ItemCustom(); // 日光石
    @Reg(nameTalcum)
    public static final Item talcum = new ItemCustom(); // 滑石
    @Reg(value = nameTopaz, od = {"gem", "gemTopaz", "topaz"})
    public static final Item topaz = new ItemCustom(); // 托帕石
    @Reg(nameTorrentialCrystal)
    public static final Item torrentialCrystal = new ItemCustom(); // 激流水晶
    @Reg(nameTorrentialThruster)
    public static final Item torrentialThruster = new ItemTorrentialThruster().setRarity(EnumRarity.RARE); // 激流推进器
    @Reg(value = nameTourmaline, od = {"gem", "gemTourmaline", "tourmaline"})
    public static final Item tourmaline = new ItemCustom(); // 电气石
    @Reg(nameTreeRoot)
    public static final Item treeRoot = new ItemCustom(); // 树根
    @Reg(nameTube)
    public static final Item tube = new ItemCustom(); // 导管
    @Reg(nameUlun)
    public static final Item ulun = new ItemCustom(); // 乌润石
    @Reg(nameVibratingCrystal)
    public static final Item vibratingCrystal = new ItemCustom(); // 振晶
    @Reg(nameWheatStack)
    public static final Item wheatStack = new ItemBait(Blocks.blockBaitWheat); // 小麦捆
    @Reg(nameWitheringEssence)
    public static final Item witheringEssence = new ItemCustom().setRarity(EnumRarity.UNCOMMON); // 凋零精华

    /* ---- 村民职业刷怪蛋 (创造模式, 匠魂通用页) ---- */
    @Reg(nameSpawnEggToolTinker)
    public static final Item spawnEggToolTinker = new ItemProfessionSpawnEgg(
            () -> Villagers.professionToolTinker,
            0xC69E3E,
            0x5A4020
    );
    @Reg(nameSpawnEggArmorTinker)
    public static final Item spawnEggArmorTinker = new ItemProfessionSpawnEgg(
            () -> Villagers.professionArmorTinker,
            0x8A929A,
            0x3A4048
    );

    /* ---- 渠道词条道具 (灰度共用贴图 + 词条色染色, CreativeOnly) ---- */
    @Reg(nameTraitTokenMasterwork)
    public static final Item traitTokenMasterwork = new ItemTraitToken(nameTraitMasterwork, colorTraitMasterwork);

    /* ---- 分级掉落袋 (袋身共用贴图, 稀有度染色) ---- */
    @Reg(nameBagToolLow)
    public static final Item bagToolLow = new ItemLootBag(BagType.TOOL, ToolTier.LOW);
    @Reg(nameBagToolMid)
    public static final Item bagToolMid = new ItemLootBag(BagType.TOOL, ToolTier.MID);
    @Reg(nameBagToolHigh)
    public static final Item bagToolHigh = new ItemLootBag(BagType.TOOL, ToolTier.HIGH);
    @Reg(nameBagToolTop)
    public static final Item bagToolTop = new ItemLootBag(BagType.TOOL, ToolTier.TOP);

    @Reg(nameBagWeaponLow)
    public static final Item bagWeaponLow = new ItemLootBag(BagType.WEAPON, ToolTier.LOW);
    @Reg(nameBagWeaponMid)
    public static final Item bagWeaponMid = new ItemLootBag(BagType.WEAPON, ToolTier.MID);
    @Reg(nameBagWeaponHigh)
    public static final Item bagWeaponHigh = new ItemLootBag(BagType.WEAPON, ToolTier.HIGH);
    @Reg(nameBagWeaponTop)
    public static final Item bagWeaponTop = new ItemLootBag(BagType.WEAPON, ToolTier.TOP);

    @Reg(nameBagArmorLow)
    public static final Item bagArmorLow = new ItemLootBag(BagType.ARMOR, ToolTier.LOW);
    @Reg(nameBagArmorMid)
    public static final Item bagArmorMid = new ItemLootBag(BagType.ARMOR, ToolTier.MID);
    @Reg(nameBagArmorHigh)
    public static final Item bagArmorHigh = new ItemLootBag(BagType.ARMOR, ToolTier.HIGH);
    @Reg(nameBagArmorTop)
    public static final Item bagArmorTop = new ItemLootBag(BagType.ARMOR, ToolTier.TOP);

    @Reg(nameBagTinkerLow)
    public static final Item bagTinkerLow = new ItemLootBag(BagType.TINKER, ToolTier.LOW);
    @Reg(nameBagTinkerMid)
    public static final Item bagTinkerMid = new ItemLootBag(BagType.TINKER, ToolTier.MID);
    @Reg(nameBagTinkerHigh)
    public static final Item bagTinkerHigh = new ItemLootBag(BagType.TINKER, ToolTier.HIGH);
    @Reg(nameBagTinkerTop)
    public static final Item bagTinkerTop = new ItemLootBag(BagType.TINKER, ToolTier.TOP);

    @Reg("fragmentation_pack")
    public static final FragmentationPackItem fragmentationPack = new FragmentationPackItem();

    @Reg("grenade")
    public static final GrenadeItem grenade = new GrenadeItem();

    @Nullable
    public static Item getLootBag(BagType type, ToolTier tier)
    {
        if (type == null || tier == null) return null;
        switch (type)
        {
            case TOOL:
                switch (tier)
                {
                    case LOW: return bagToolLow;
                    case MID: return bagToolMid;
                    case HIGH: return bagToolHigh;
                    case TOP: return bagToolTop;
                }
                break;
            case WEAPON:
                switch (tier)
                {
                    case LOW: return bagWeaponLow;
                    case MID: return bagWeaponMid;
                    case HIGH: return bagWeaponHigh;
                    case TOP: return bagWeaponTop;
                }
                break;
            case ARMOR:
                switch (tier)
                {
                    case LOW: return bagArmorLow;
                    case MID: return bagArmorMid;
                    case HIGH: return bagArmorHigh;
                    case TOP: return bagArmorTop;
                }
                break;
            case TINKER:
                switch (tier)
                {
                    case LOW: return bagTinkerLow;
                    case MID: return bagTinkerMid;
                    case HIGH: return bagTinkerHigh;
                    case TOP: return bagTinkerTop;
                }
                break;
        }
        return null;
    }

    public static Item[] allLootBags()
    {
        return new Item[]{
                bagToolLow, bagToolMid, bagToolHigh, bagToolTop,
                bagWeaponLow, bagWeaponMid, bagWeaponHigh, bagWeaponTop,
                bagArmorLow, bagArmorMid, bagArmorHigh, bagArmorTop,
                bagTinkerLow, bagTinkerMid, bagTinkerHigh, bagTinkerTop,
        };
    }

    static
    {
        ItemStack page1 = new ItemStack(page);
        page.setText(page1, "page.tiths.page1");
        page.setBackground(page1, new ResourceLocation(TinkersThings.MOD_ID, "textures/gui/page1.png"));
        page.addSubItem(page1);
        ItemStack page2 = new ItemStack(page);
        page.setText(page2, "page.tiths.page2");
        page.setBackground(page2, new ResourceLocation(TinkersThings.MOD_ID, "textures/gui/page1.png"));
        page.addSubItem(page2);
    }

    private Items() {}

    public static void trigger()
    {
    }
}
