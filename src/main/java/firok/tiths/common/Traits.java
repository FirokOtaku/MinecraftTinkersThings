package firok.tiths.common;

import firok.tiths.traits.*;
import firok.tiths.traits.projectile.*;
import net.minecraft.init.MobEffects;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.traits.AbstractProjectileTrait;
import slimeknights.tconstruct.library.traits.AbstractTrait;

import static firok.tiths.common.Keys.colorTraitAntiPoisonous;
import static firok.tiths.common.Keys.nameTraitAntiPoisonous;

@SuppressWarnings("all")
public final class Traits
{
    //	public static final AbstractTrait wrapping=new TraitWrapping(); // 折跃
//	static{wrapping.addItem(Items.enderGem);}
    public static AbstractTrait ablaze; // 灯明
    public static AbstractTrait angerOfFarmer; // 农夫之怒
    public static AbstractTrait annihilating; // 湮灭
    public static AbstractTrait antiGrav; // 反重力
    public static AbstractTrait aquatic; // 水生
    public static AbstractTrait antiPoisonous;
    public static AbstractTrait battleFocusing; // 战斗专注
    public static AbstractTrait birefringent; // 双折
    public static AbstractTrait blowing; // 吹袭
    public static AbstractTrait carbonizing; // 碳化
    public static AbstractTrait champing1; // 强袭1
    public static AbstractTrait champing2; // 强袭2
    public static AbstractTrait champing3; // 强袭3
    public static AbstractTrait champing4; // 强袭4
    public static AbstractTrait champing5; // 强袭5
    public static AbstractTrait chemicalInstable; // 化学不稳定
    public static AbstractTrait cherishing; // 缅怀
    public static AbstractTrait clustering; // 群簇
    public static AbstractTrait combustionSupporting; // 助燃
    public static AbstractTrait creaky; // 喀嚓
    public static AbstractTrait creaky2; // 喀嚓2
    public static AbstractTrait creaky3; // 喀嚓3
    public static AbstractTrait decoying; // 诱食
    public static AbstractTrait decoying2; // 诱食2
    public static AbstractTrait decoying3; // 诱食3
    public static AbstractTrait degenerating; // 简并
    public static AbstractTrait dichroic; // 二色性
    public static AbstractTrait dragonKiller; // 屠龙者
    public static AbstractTrait dragonKiller2; // 屠龙者2
    public static AbstractTrait dragonKiller3; // 屠龙者3
    public static AbstractTrait dragonKiller4; // 屠龙者4
    public static AbstractTrait dragonKiller5; // 屠龙者5
    public static AbstractTrait eddying; // 旋流
    public static AbstractTrait eroding; // 侵蚀
    public static AbstractTrait extremeFreezing; // 极寒
    public static AbstractTrait farmer; // 农场主
    public static AbstractTrait farmer2; // 农场主2
    public static AbstractTrait farmer3; // 农场主3
    public static AbstractTrait gluttonic; // 暴食
    public static AbstractTrait gorgeous; // 斑斓
    public static AbstractTrait gravitomagnetism; // 引力磁场
    public static AbstractTrait green; // 绿意
    public static AbstractTrait heavyMetal; // 重金属
    public static AbstractTrait hemolytic; // 溶血
    public static AbstractTrait hotMeltMaterial; // 热熔材料
    public static AbstractTrait hyper; // 振奋
    public static AbstractTrait icy; // 冰冷
    public static AbstractTrait inductance; // 电感
    public static AbstractTrait inductance2; // 电感2
    public static AbstractTrait inductance3; // 电感3
    public static AbstractTrait infernalBlazing; // 狱炎
    public static AbstractTrait infiltrating; // 透蚀
    public static AbstractTrait inky; // 墨染
    public static AbstractTrait lifeInspiring; // 生命激发
    public static AbstractTrait lightMetal; // 轻金属
    public static AbstractTrait lionheart; // 狮心
    public static AbstractTrait luxurious; // 奢华
    public static AbstractTrait masterwork; // 大师之作 (渠道词条占位)
    public static AbstractTrait maiming; // 致残
    public static AbstractTrait midasDesiring; // 迈达斯之欲
    public static AbstractTrait midasDesiring2; // 迈达斯之欲2
    public static AbstractTrait midasDesiring3; // 迈达斯之欲3
    public static AbstractTrait moonPower; // 月之力量
    public static AbstractTrait moonPower2; // 月之力量2
    public static AbstractTrait moonPower3; // 月之力量3
    public static AbstractTrait moonlight; // 月光
    public static AbstractTrait natualBlessing; // 自然祝福
    public static AbstractTrait netting; // 捕网
    public static AbstractTrait niceTreat; // 美味饲料
    public static AbstractTrait oracular; // 神谕
    public static AbstractTrait peaceEnergetic; // 平和能量
    public static AbstractTrait peaceEnergetic2; // 平和能量2
    public static AbstractTrait peaceEnergetic3; // 平和能量3
    public static AbstractTrait parasiticSeed; // 寄生种子
    public static AbstractTrait piercing; // 锥心
    public static AbstractTrait pyroelectric; // 热释电
    public static AbstractTrait radiant; // 辉耀
    public static AbstractTrait rancher; // 牧场主
    public static AbstractTrait rancher2; // 牧场主2
    public static AbstractTrait rancher3; // 牧场主3
    public static AbstractTrait recombining; // 重组
    public static AbstractTrait resilient; // 坚韧
    public static AbstractTrait respecting; // 尊重
    public static AbstractTrait repressing; // 压制
    public static AbstractTrait retrospective; // 后知
    public static AbstractTrait shaking; // 撼击
    public static AbstractTrait shaking2; // 撼击2
    public static AbstractTrait shaking3; // 撼击3
    public static AbstractTrait sharpBlade; // 利刃
    public static AbstractTrait sharpBlade2; // 利刃2
    public static AbstractTrait sharpBlade3; // 利刃3
    public static AbstractTrait sharpBlade4; // 利刃4
    public static AbstractTrait sharpBlade5; // 利刃5
    public static AbstractTrait soluble; // 可溶
    public static AbstractTrait sovereign; // 君临
    public static AbstractTrait sovereign2; // 君临2
    public static AbstractTrait sovereign3; // 君临3
    public static AbstractTrait staminaFocusing; // 精力汇聚
    public static AbstractTrait starDashing; // 星绽
    public static AbstractTrait starDashing2; // 星绽2
    public static AbstractTrait starDashing3; // 星绽3
    public static AbstractTrait steamy; // 气动
    public static AbstractTrait sweet; // 甜美
    public static AbstractTrait stonePhasing; // 石之相变
    public static AbstractTrait superSolid; // 超级坚固
    public static AbstractTrait sunPower; // 日之力量
    public static AbstractTrait sunPower2; // 日之力量2
    public static AbstractTrait sunPower3; // 日之力量3
    public static AbstractTrait switching; // 换位
    public static AbstractTrait terrifying; // 恐吓
    public static AbstractTrait thermalGathering; // 热力聚集
    public static AbstractTrait thunderWaving; // 雷鸣波动
    public static AbstractTrait thunderWaving2; // 雷鸣波动2
    public static AbstractTrait thunderWaving3; // 雷鸣波动3
    public static AbstractTrait tranquilizing; // 镇定
    public static AbstractTrait tidebringer; // 潮汐使者
    public static AbstractTrait gush; // 浪涌
    public static AbstractTrait torrential; // 激流
    public static AbstractTrait treasureDetecting; // 宝藏感知
    public static AbstractTrait turbulent; // 乱流
    public static AbstractTrait undeadCalling; // 亡灵呼唤
    public static AbstractTrait undeadCalling2; // 亡灵呼唤2
    public static AbstractTrait undeadCalling3; // 亡灵呼唤3
    public static AbstractTrait unsettled; // 不安定
    public static AbstractTrait vibrating; // 震动
    public static AbstractTrait vitality; // 生命力
    public static AbstractTrait vitality2; // 生命力2
    public static AbstractTrait vitality3; // 生命力3
    public static AbstractTrait watery; // 水化
    public static AbstractTrait wither_flowing; // 凋零流动
    public static AbstractProjectileTrait cracking; // 崩裂
//	public static AbstractTrait phantasmic=new TraitPhantasmic(); // 异象
//	static{phantasmic.addItem(Items.phantomCrystal,8,8);}
    public static AbstractProjectileTrait frost_jack; // 冰霜杰克
    public static AbstractProjectileTrait luxurious_projectile; // 奢华 - 投射物
    public static AbstractProjectileTrait ponderous; // 重磅
    public static AbstractProjectileTrait pneumatic_propulsion; // 气动推进
    public static AbstractProjectileTrait stellar_falling; // 金乌坠落
    private Traits() {}

    public static void init()
    {
        ablaze = new TraitAblaze();
        angerOfFarmer = new TraitAngerOfFarmer();
        annihilating = new TraitAnnihilating();
        antiGrav = new TraitAntiGrav();
        aquatic = new TraitAquatic();
        antiPoisonous = new AbstractTraitAntiEffect(nameTraitAntiPoisonous, colorTraitAntiPoisonous, 80, 3, 0.6f, MobEffects.POISON);
        battleFocusing = new TraitBattleFocusing();
        birefringent = new TraitBirefringent();
        blowing = new TraitBlowing();
        carbonizing = new TraitCarbonizing();
        champing1 = new TraitChamping(1);
        champing2 = new TraitChamping(2);
        champing3 = new TraitChamping(3);
        champing4 = new TraitChamping(4);
        champing5 = new TraitChamping(5);
        chemicalInstable = new TraitChemicalInstable();
        cherishing = new TraitCherishing();
        clustering = new TraitClustering();
        combustionSupporting = new TraitCombustionSupporting();
        creaky = new TraitCreaky(1);
        creaky2 = new TraitCreaky(2);
        creaky3 = new TraitCreaky(3);
        decoying = new TraitDecoying(1);
        decoying2 = new TraitDecoying(2);
        decoying3 = new TraitDecoying(3);
        degenerating = new TraitDegenerating();
        dichroic = new TraitDichroic();
        dragonKiller = new TraitDragonKiller(1);
        dragonKiller2 = new TraitDragonKiller(2);
        dragonKiller3 = new TraitDragonKiller(3);
        dragonKiller4 = new TraitDragonKiller(4);
        dragonKiller5 = new TraitDragonKiller(5);
        eddying = new TraitEddying();
        eroding = new TraitEroding();
        extremeFreezing = new TraitExtremeFreezing();
        farmer = new TraitFarmer(1);
        farmer2 = new TraitFarmer(2);
        farmer3 = new TraitFarmer(3);
        gluttonic = new TraitGluttonic();
        gorgeous = new TraitGorgeous();
        gravitomagnetism = new TraitGravitomagnetism();
        green = new TraitGreen();
        heavyMetal = new TraitHeavyMetal();
        hemolytic = new TraitHemolytic();
        hotMeltMaterial = new TraitHotMeltMaterial();
        hyper = new TraitHyper();
        icy = new TraitIcy();
        inductance = new TraitInductance(1);
        inductance2 = new TraitInductance(2);
        inductance3 = new TraitInductance(3);
        infernalBlazing = new TraitInfernalBlazing();
        infiltrating = new TraitInfiltrating();
        inky = new TraitInky();
        lifeInspiring = new TraitLifeInspiring();
        lightMetal = new TraitLightMetal();
        lionheart = new TraitLionheart();
        luxurious = new TraitLuxurious();
        masterwork = new TraitMasterwork();
        maiming = new TraitMaiming();
        midasDesiring = new TraitMidasDesiring(1);
        midasDesiring2 = new TraitMidasDesiring(2);
        midasDesiring3 = new TraitMidasDesiring(3);
        moonPower = new TraitMoonPower(1);
        moonPower2 = new TraitMoonPower(2);
        moonPower3 = new TraitMoonPower(3);
        moonlight = new TraitMoonlight();
        natualBlessing = new TraitNatureBlessing();
        netting = new TraitNetting();
        niceTreat = new TraitNiceTreat();
        oracular = new TraitOracular();
        peaceEnergetic = new TraitPeaceEnergetic(1);
        peaceEnergetic2 = new TraitPeaceEnergetic(2);
        peaceEnergetic3 = new TraitPeaceEnergetic(3);
        parasiticSeed = new TraitParasiticSeed();
        piercing = new TraitPiercing();
        pyroelectric = new TraitPyroelectric();
        radiant = new TraitRadiant();
        rancher = new TraitRancher(1);
        rancher2 = new TraitRancher(2);
        rancher3 = new TraitRancher(3);
        recombining = new TraitRecombining();
        resilient = new TraitResilient();
        respecting = new TraitRespecting();
        repressing = new TraitRepressing();
        retrospective = new TraitRetrospective();
        shaking = new TraitShaking(1);
        shaking2 = new TraitShaking(2);
        shaking3 = new TraitShaking(3);
        sharpBlade = new TraitSharpBlade(1);
        sharpBlade2 = new TraitSharpBlade(2);
        sharpBlade3 = new TraitSharpBlade(3);
        sharpBlade4 = new TraitSharpBlade(4);
        sharpBlade5 = new TraitSharpBlade(5);
        soluble = new TraitSoluble();
        sovereign = new TraitSovereign(1);
        sovereign2 = new TraitSovereign(2);
        sovereign3 = new TraitSovereign(3);
        staminaFocusing = new TraitStaminaFocusing();
        starDashing = new TraitStarDashing(1);
        starDashing2 = new TraitStarDashing(2);
        starDashing3 = new TraitStarDashing(3);
        steamy = new TraitSteamy();
        sweet = new TraitSweet();
//		stonePhasing = new TraitStonePhasing();
        superSolid = new TraitSuperSolid();
        sunPower = new TraitSunPower(1);
        sunPower2 = new TraitSunPower(2);
        sunPower3 = new TraitSunPower(3);
        switching = new TraitSwitching();
        terrifying = new TraitTerrifying();
        thermalGathering = new TraitThermalGathering();
        thunderWaving = new TraitThunderWaving(1);
        thunderWaving2 = new TraitThunderWaving(2);
        thunderWaving3 = new TraitThunderWaving(3);
        tranquilizing = new TraitTranquilizing();
        tidebringer = new TraitTidebringer();
        gush = new TraitGush();
        torrential = new TraitTorrential();
        treasureDetecting = new TraitTreasureDetecting();
        turbulent = new TraitTurbulent();
        undeadCalling = new TraitUndeadCalling(1);
        undeadCalling2 = new TraitUndeadCalling(2);
        undeadCalling3 = new TraitUndeadCalling(3);
        unsettled = new TraitUnsettled();
        vibrating = new TraitVibrating();
        vitality = new TraitVitality(1);
        vitality2 = new TraitVitality(2);
        vitality3 = new TraitVitality(3);
        watery = new TraitWatery();
        wither_flowing = new TraitWitherFlowing();

        cracking = new TraitCracking();
        frost_jack = new TraitFrostJack();
        luxurious_projectile = new TraitLuxuriousProjectile();
        ponderous = new TraitPonderous();
        pneumatic_propulsion = new TraitPneumaticPropulsion();
        stellar_falling = new TraitStellarFalling();
    }

    public static void postInit()
    {
        aquatic.addItem(new ItemStack(Blocks.blockSeaGrass), 1, 1);
        inky.addItem(Items.inkySlime);
//		stonePhasing.addItem(Items.phasingGem);
        if (Items.traitTokenMasterwork != null)
        {
            masterwork.addItem(Items.traitTokenMasterwork);
        }
    }
}
