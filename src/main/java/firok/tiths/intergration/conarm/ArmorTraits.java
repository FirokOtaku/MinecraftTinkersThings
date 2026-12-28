package firok.tiths.intergration.conarm;

import c4.conarm.lib.traits.AbstractArmorTrait;
import c4.conarm.lib.utils.RecipeMatchHolder;
import firok.tiths.common.Blocks;
import firok.tiths.common.Datas;
import firok.tiths.common.Items;
import firok.tiths.intergration.conarm.traits.*;
import firok.tiths.util.reg.Indev;

import static firok.tiths.common.Keys.*;
import static firok.tiths.util.Selectors.*;

// ABCDE FGHIJ KLMNO PQRST UVWXY Z
public class ArmorTraits
{
    public static AbstractArmorTrait antiGriefing; // 破坏压制
    public static AbstractArmorTrait aquatic; // 水生
    public static AbstractArmorTrait arsenicPoisonous; // 砷毒
    public static AbstractArmorTrait beetrootUpgraded; // 甜菜升级
    public static AbstractArmorTrait blightAura; // 枯萎光环
    public static AbstractArmorTrait buoyant; // 浮力
    public static AbstractArmorTrait capacitor; // 电容
    public static AbstractArmorTrait carbonizing; // 碳化
    public static AbstractArmorTrait carrier; // 载流
    public static AbstractArmorTrait carrotUpgraded; // 萝卜
    public static AbstractArmorTrait cavious; // 洞藏
    public static AbstractArmorTrait chemicalInstable; // 化学不稳定
    @Indev
    public static AbstractArmorTrait deadening; // 吸音
    public static AbstractArmorTrait deepParasitic; // 深触寄生
    public static AbstractArmorTrait defiant; // 反抗
    public static AbstractArmorTrait defiant2; // 反抗2
    public static AbstractArmorTrait defiant3; // 反抗3
    public static AbstractArmorTrait defiant4; // 反抗4
    public static AbstractArmorTrait defiant5; // 反抗5
    public static AbstractArmorTrait devouring; // 吞噬
    public static AbstractArmorTrait dichroic; // 二色性
    public static AbstractArmorTrait diffuseReflecting; // 漫反射
    public static AbstractArmorTrait empathy; // 共感
    public static AbstractArmorTrait enderInterfering; // 末影干涉
    public static AbstractArmorTrait endothermic; // 吸热
    public static AbstractArmorTrait extremeFreezing; // 极寒
    public static AbstractArmorTrait fading; // 影淡
    public static AbstractArmorTrait farmlandProtective; // 护田
    public static AbstractArmorTrait fishUpgraded; // 鱼腥
    public static AbstractArmorTrait flammable; // 可燃
    public static AbstractArmorTrait gorgeous; // 斑斓
    public static AbstractArmorTrait gravitomagnetism; // 引力磁场
    public static AbstractArmorTrait hardMetal; // 硬金属
    public static AbstractArmorTrait hemolytic; // 溶血
    public static AbstractArmorTrait hotMeltMaterial; // 热熔材料
    public static AbstractArmorTrait hydrating; // 水合
    public static AbstractArmorTrait hiding; // 匿踪
    public static AbstractArmorTrait hyper; // 振奋
    public static AbstractArmorTrait icy; // 冰凉
    public static AbstractArmorTrait kleinField; // 克莱因力场
    public static AbstractArmorTrait leavesHiding; // 蔽叶
    public static AbstractArmorTrait lifeInspiring; // 生命激发
    public static AbstractArmorTrait lifting; // 扬升
    public static AbstractArmorTrait lifting2; // 扬升2
    public static AbstractArmorTrait lifting3; // 扬升3
    public static AbstractArmorTrait lingering; // 缭绕
    public static AbstractArmorTrait luxurious; // 奢华
    public static AbstractArmorTrait meshing; // 筛网
    public static AbstractArmorTrait moist; // 湿润
    public static AbstractArmorTrait moonPower; // 月之力量
    public static AbstractArmorTrait moonPower2; // 月之力量2
    public static AbstractArmorTrait moonPower3; // 月之力量3
    public static AbstractArmorTrait natureAffinity; // 自然亲和
    public static AbstractArmorTrait overHeavy; // 沉重
    public static AbstractArmorTrait panicking; // 威慑
    public static AbstractArmorTrait photosynthetic; // 光合作用
    public static AbstractArmorTrait quickFreezing; // 速冻
    public static AbstractArmorTrait radiant; // 辉耀
    public static AbstractArmorTrait reactiveArmor; // 反应装甲
    public static AbstractArmorTrait recombining; // 重组
    public static AbstractArmorTrait resilient; // 坚韧
    public static AbstractArmorTrait respecting; // 尊重
    public static AbstractArmorTrait seedUpgraded; // 种子升级
    public static AbstractArmorTrait sliding; // 软滑
    public static AbstractArmorTrait smooth; // 光滑
    public static AbstractArmorTrait softMetal; // 软金属
    public static AbstractArmorTrait solidArmor; // 坚甲
    public static AbstractArmorTrait soluble; // 可溶
    public static AbstractArmorTrait staminaFocusing; // 精力汇聚
    public static AbstractArmorTrait starDashing; // 星绽
    public static AbstractArmorTrait starDashing2; // 星绽2
    public static AbstractArmorTrait starDashing3; // 星绽3
    public static AbstractArmorTrait structuralWeakness; // 结构弱点
    public static AbstractArmorTrait superSolid; // 超级坚固
    public static AbstractArmorTrait sunPower; // 日之力量
    public static AbstractArmorTrait sunPower2; // 日之力量2
    public static AbstractArmorTrait sunPower3; // 日之力量3
    public static AbstractArmorTrait surging; // 浪涌
    public static AbstractArmorTrait switching; // 换位
    public static AbstractArmorTrait thermalGathering; // 热力聚集
    public static AbstractArmorTrait thresholdLimiting; // 阈限
    public static AbstractArmorTrait tubeUpgraded; // 导管升级
    public static AbstractArmorTrait turbulent; // 扰动
    public static AbstractArmorTrait vibrating; // 震动
    public static AbstractArmorTrait vitality; // 生命力
    public static AbstractArmorTrait vitality2; // 生命力2
    public static AbstractArmorTrait vitality3; // 生命力3
    public static AbstractArmorTrait warmSoft1; // 温软1
    public static AbstractArmorTrait warmSoft2; // 温软2
    public static AbstractArmorTrait warmSoft3; // 温软3
    public static AbstractArmorTrait webWandering; // 蛛网漫行
    public static AbstractArmorTrait wheatUpgraded; // 小麦升级
    public static AbstractArmorTrait widening; // 广域化
    public static AbstractArmorTrait witherFlowing; // 凋零流动

    @SuppressWarnings("unchecked")
    public static void init()
    {
        antiGriefing = new TraitAntiGriefing();
        aquatic = new TraitArmorAquatic();
        arsenicPoisonous = new TraitArmorArsenicPoisonous();
        beetrootUpgraded = new TraitArmorTemptUpgraded(nameTraitBeetrootUpgraded, colorTraitBeetrootUpgraded, player -> Datas.Server.instance().hasBeetrootTempt(player))
                .always(player -> Datas.Server.instance().regBeetrootTempt(player))
                .toEntity(pigAlive);
        blightAura = new TraitArmorBlightAura();
        buoyant = new TraitArmorBuoyant();
        capacitor = new TraitArmorCapacitor();
        carbonizing = new TraitArmorCarbonizing();
        carrier = new TraitArmorCarrier();
        carrotUpgraded = new TraitArmorTemptUpgraded(nameTraitCarrotUpgraded, colorTraitCarrotUpgraded, player -> Datas.Server.instance().hasCarrotTempt(player))
                .always(player -> Datas.Server.instance().regCarrotTempt(player))
                .toEntity(pigAlive, rabbitAlive);
        cavious = new TraitArmorCavious();
        chemicalInstable = new TraitArmorChemicalInstable();
//		deadening=new TraitArmorDeadening();
        deepParasitic = new TraitArmorDeepParasitic();
        defiant = new TraitArmorDefiant(1);
        defiant2 = new TraitArmorDefiant(2);
        defiant3 = new TraitArmorDefiant(3);
        defiant4 = new TraitArmorDefiant(4);
        defiant5 = new TraitArmorDefiant(5);
        devouring = new TraitArmorDevouring();
        dichroic = new TraitArmorDichroic();
        diffuseReflecting = new TraitArmorDiffuseReflecting();
        empathy = new TraitArmorEmpathy();
        enderInterfering = new TraitArmorEnderInterfering();
        endothermic = new TraitArmorEndothermic();
        extremeFreezing = new TraitArmorExtremeFreezing();
        fading = new TraitArmorFading();
        farmlandProtective = new TraitArmorFarmlandProtective();
        fishUpgraded = new TraitArmorTemptUpgraded(nameTraitFishUpgraded, colorTraitFishUpgraded, player -> Datas.Server.instance().hasFishTempt(player))
                .always(player -> Datas.Server.instance().regFishTempt(player))
                .toEntity(catAlive);
        flammable = new TraitArmorFlammable();
        gorgeous = new TraitArmorGorgeous();
        gravitomagnetism = new TraitArmorGravitomagnetism();
        hardMetal = new TraitArmorHardMetal();
        hemolytic = new TraitArmorHemolytic();
        hotMeltMaterial = new TraitArmorHotMeltMaterial();
        hydrating = new TraitArmorHydrating();
        hiding = new TraitArmorHiding();
        hyper = new TraitArmorHyper();
        icy = new TraitArmorIcy();
        kleinField = new TraitArmorKleinField();
        leavesHiding = new TraitArmorLeavesHiding();
        lifeInspiring = new TraitArmorLifeInspiring();
        lifting = new TraitArmorLifting(1);
        lifting2 = new TraitArmorLifting(2);
        lifting3 = new TraitArmorLifting(3);
        lingering = new TraitArmorLingering();
        luxurious = new TraitArmorLuxurious();
        meshing = new TraitArmorMeshing();
        moist = new TraitArmorMoist();
        moonPower = new TraitArmorMoonPower(1);
        moonPower2 = new TraitArmorMoonPower(2);
        moonPower3 = new TraitArmorMoonPower(3);
        natureAffinity = new TraitArmorNatureAffinity();
        overHeavy = new TraitArmorOverHeavy();
//		panicking=new TraitArmorPanicking();
        photosynthetic = new TraitArmorPhotosynthetic();
        quickFreezing = new TraitArmorQuickFreezing();
        radiant = new TraitArmorRadiant();
        reactiveArmor = new TraitArmorReactiveArmor();
        recombining = new TraitArmorRecombining();
        resilient = new TraitArmorResilient();
        respecting = new TraitArmorRespecting();
        seedUpgraded = new TraitArmorTemptUpgraded(nameTraitSeedUpgraded, colorTraitSeedUpgraded, player -> Datas.Server.instance().hasSeedTempt(player))
                .always(player -> Datas.Server.instance().regSeedTempt(player))
                .toEntity(chickenAlive);
        sliding = new TraitArmorSliding();
        smooth = new TraitArmorSmooth();
        softMetal = new TraitArmorSoftMetal();
        solidArmor = new TraitArmorSolidArmor();
        soluble = new TraitArmorSoluble();
        staminaFocusing = new TraitArmorStaminaFocusing();
        starDashing = new TraitArmorStarDashing(1);
        starDashing2 = new TraitArmorStarDashing(2);
        starDashing3 = new TraitArmorStarDashing(3);
        structuralWeakness = new TraitArmorStructuralWeakness();
        superSolid = new TraitArmorSuperSolid();
        sunPower = new TraitArmorSunPower(1);
        sunPower2 = new TraitArmorSunPower(2);
        sunPower3 = new TraitArmorSunPower(3);
        surging = new TraitArmorSurging();
        switching = new TraitArmorSwitching();
        thermalGathering = new TraitArmorThermalGathering();
        thresholdLimiting = new TraitArmorThresholdLimiting();
        tubeUpgraded = new TraitArmorTubeUpgraded();
        turbulent = new TraitArmorTurbulent();
        vibrating = new TraitArmorVibrating();
        vitality = new TraitArmorVitality(1);
        vitality2 = new TraitArmorVitality(2);
        vitality3 = new TraitArmorVitality(3);
        warmSoft1 = new TraitArmorWarmSoft(1);
        warmSoft2 = new TraitArmorWarmSoft(2);
        warmSoft3 = new TraitArmorWarmSoft(3);
        webWandering = new TraitArmorWebWandering();
        wheatUpgraded = new TraitArmorTemptUpgraded(nameTraitWheatUpgraded, colorTraitWheatUpgraded, player -> Datas.Server.instance().hasWheatTempt(player))
                .always(player -> Datas.Server.instance().regWheatTempt(player))
                .toEntity(cowAlive, sheepAlive);
        widening = new TraitArmorWidening();
        witherFlowing = new TraitArmorWitherFlowing();
    }

    public static void postinit()
    {
        RecipeMatchHolder.addItem(aquatic, Blocks.blockSeaGrass, 1);

        RecipeMatchHolder.addItem(beetrootUpgraded, Items.beetrootStack);
        RecipeMatchHolder.addItem(seedUpgraded, Items.seedStack);
        RecipeMatchHolder.addItem(carrotUpgraded, Items.carrotStack);
        RecipeMatchHolder.addItem(wheatUpgraded, Items.wheatStack);
        RecipeMatchHolder.addItem(fishUpgraded, Items.fishStack);

        RecipeMatchHolder.addItem(buoyant, Items.buoy);

        RecipeMatchHolder.addItem(meshing, Items.net);

        RecipeMatchHolder.addItem(deadening, net.minecraft.init.Items.WOODEN_SWORD);

        RecipeMatchHolder.addItem(tubeUpgraded, Items.tube);

        RecipeMatchHolder.addItem(photosynthetic, Items.chloroplastDressing);
    }
}
