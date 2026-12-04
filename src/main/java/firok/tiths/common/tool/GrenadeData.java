package firok.tiths.common.tool;

import firok.tiths.common.Items;
import firok.tiths.common.config.GrenadeConfig;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.text.TextComponentTranslation;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.materials.FletchingMaterialStats;
import slimeknights.tconstruct.library.materials.HeadMaterialStats;
import slimeknights.tconstruct.library.materials.Material;
import slimeknights.tconstruct.library.materials.MaterialTypes;
import slimeknights.tconstruct.library.traits.ITrait;
import slimeknights.tconstruct.library.utils.TagUtil;
import slimeknights.tconstruct.library.utils.TooltipBuilder;
import slimeknights.tconstruct.library.Util;

import java.util.LinkedHashMap;
import java.util.Map;
import slimeknights.tconstruct.tools.TinkerTools;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GrenadeData
{
    private static final String DATA = "TithsFragmentation";
    private static final String SHELL = "Shell";
    private static final String CORNER = "Corner";
    private static final String CAPACITY = "Capacity";
    private static final String ROUNDS = "Rounds";
    private static final String POWDER = "Powder";
    private static final String STRING = "String";

    private GrenadeData() {}

    public static boolean isShell(ItemStack stack)
    {
        return !stack.isEmpty() && stack.getItem() == TinkerTools.largePlate
                && head(TinkerTools.largePlate.getMaterial(stack)) != null;
    }

    public static boolean isShard(ItemStack stack)
    {
        return !stack.isEmpty() && stack.getItem() == TinkerTools.shard
                && head(TinkerTools.shard.getMaterial(stack)) != null;
    }

    public static boolean isArrowhead(ItemStack stack)
    {
        return !stack.isEmpty() && stack.getItem() == TinkerTools.arrowHead
                && head(TinkerTools.arrowHead.getMaterial(stack)) != null;
    }

    public static boolean isPack(ItemStack stack)
    {
        return !stack.isEmpty() && stack.getItem() == Items.fragmentationPack && validMaterials(stack);
    }

    public static boolean isGrenade(ItemStack stack)
    {
        if (stack.isEmpty() || stack.getItem() != Items.grenade || !validMaterials(stack)) return false;
        NBTTagCompound data = data(stack);
        return data.getInteger(CAPACITY) > 0 && data.getInteger(POWDER) >= 1 && data.getInteger(POWDER) <= 5
                && data.getInteger(STRING) >= 1 && data.getInteger(STRING) <= 3;
    }

    private static boolean validMaterials(ItemStack stack)
    {
        if (head(shell(stack)) == null) return false;
        boolean hasShard = false;
        for (int corner = 0; corner < 4; corner++)
        {
            if (!data(stack).hasKey(CORNER + corner)) continue;
            if (head(shardAt(stack, corner)) == null) return false;
            hasShard = true;
        }
        return hasShard;
    }

    public static ItemStack buildPack(ItemStack shellStack, List<ItemStack> corners)
    {
        if (!isShell(shellStack) || corners.size() != 4) return ItemStack.EMPTY;
        List<Material> materials = new ArrayList<>(5);
        materials.add(TinkerTools.largePlate.getMaterial(shellStack));
        for (ItemStack arrowhead : corners)
        {
            if (!isArrowhead(arrowhead)) return ItemStack.EMPTY;
            materials.add(TinkerTools.arrowHead.getMaterial(arrowhead));
        }
        return Items.fragmentationPack.buildItem(materials);
    }

    public static void setPackMaterials(ItemStack pack, List<Material> materials)
    {
        NBTTagCompound data = new NBTTagCompound();
        data.setString(SHELL, materials.get(0).getIdentifier());
        for (int corner = 0; corner < 4; corner++)
            data.setString(CORNER + corner, materials.get(corner + 1).getIdentifier());
        TagUtil.getTagSafe(pack).setTag(DATA, data);
    }

    public static ItemStack createGrenade(ItemStack pack, int powder, int string)
    {
        if (!isPack(pack) || powder < 1 || powder > 5 || string < 1 || string > 3) return ItemStack.EMPTY;
        ItemStack stack = new ItemStack(Items.grenade);
        stack.setTagCompound(TagUtil.getTagSafe(pack).copy());
        NBTTagCompound data = data(stack);
        int durability = hiddenDurability(stack);
        int perRound = Math.max(1, GrenadeConfig.durabilityPerRound);
        int capacity = Math.max(1, (int) ((durability + (long) perRound - 1) / perRound));
        data.setInteger(POWDER, powder);
        data.setInteger(STRING, string);
        data.setInteger(CAPACITY, capacity);
        data.setInteger(ROUNDS, capacity);
        return stack;
    }

    private static NBTTagCompound data(ItemStack stack)
    {
        return TagUtil.getTagSafe(stack).getCompoundTag(DATA);
    }

    public static Material shell(ItemStack stack)
    {
        return TinkerRegistry.getMaterial(data(stack).getString(SHELL));
    }

    public static Material shardAt(ItemStack stack, int corner)
    {
        return TinkerRegistry.getMaterial(data(stack).getString(CORNER + corner));
    }

    public static List<Material> shards(ItemStack stack)
    {
        List<Material> shards = new ArrayList<>(4);
        for (int corner = 0; corner < 4; corner++)
        {
            Material shard = shardAt(stack, corner);
            if (shard != Material.UNKNOWN) shards.add(shard);
        }
        return shards;
    }

    private static HeadMaterialStats head(Material material)
    {
        return material == Material.UNKNOWN ? null : material.getStats(MaterialTypes.HEAD);
    }

    public static int hiddenDurability(ItemStack stack)
    {
        HeadMaterialStats shell = head(shell(stack));
        if (shell == null) return 0;
        long durability = shell.durability;
        for (Material shard : shards(stack)) durability += head(shard).durability;
        return (int) Math.max(1, Math.min(Integer.MAX_VALUE, durability));
    }

    public static int capacity(ItemStack stack)
    {
        return Math.max(0, data(stack).getInteger(CAPACITY));
    }

    public static int remaining(ItemStack stack)
    {
        return MathHelper.clamp(data(stack).getInteger(ROUNDS), 0, capacity(stack));
    }

    public static void setRemaining(ItemStack stack, int rounds)
    {
        data(stack).setInteger(ROUNDS, MathHelper.clamp(rounds, 0, capacity(stack)));
    }

    public static ItemStack traitSnapshot(ItemStack stack, int afterShotRemaining)
    {
        ItemStack snapshot = stack.copy();
        setRemaining(snapshot, afterShotRemaining);
        return snapshot;
    }

    public static int effectiveDurability(ItemStack stack)
    {
        int capacity = capacity(stack);
        if (capacity == 0) return 0;
        return (int) (((long) hiddenDurability(stack) * remaining(stack) + capacity - 1) / capacity);
    }

    public static double weight(ItemStack stack)
    {
        double weight = head(shell(stack)).durability * GrenadeConfig.shellWeight
                + data(stack).getInteger(POWDER) * GrenadeConfig.powderWeight
                + data(stack).getInteger(STRING) * GrenadeConfig.stringWeight;
        for (Material shard : shards(stack)) weight += head(shard).durability * GrenadeConfig.shardWeight;
        return Double.isFinite(weight) ? weight : GrenadeConfig.referenceWeight;
    }

    public static double speed(ItemStack stack)
    {
        double offset = (GrenadeConfig.referenceWeight - weight(stack)) / GrenadeConfig.speedCurveWidth;
        double baseline = GrenadeConfig.referenceSpeed + GrenadeConfig.speedCurveAmplitude * (2 / Math.PI) * Math.atan(offset);
        return MathHelper.clamp(baseline, 2, 50) * range(stack);
    }

    private static double range(ItemStack stack)
    {
        FletchingMaterialStats stats = shell(stack).getStats(MaterialTypes.FLETCHING);
        double range = stats == null ? GrenadeConfig.fallbackRange : stats.modifier;
        return Double.isFinite(range) ? MathHelper.clamp(range, 0.05, 8) : 0.8;
    }

    public static float accuracy(ItemStack stack)
    {
        FletchingMaterialStats stats = shell(stack).getStats(MaterialTypes.FLETCHING);
        double accuracy = stats == null ? GrenadeConfig.fallbackAccuracy : stats.accuracy;
        return Double.isFinite(accuracy) ? (float) MathHelper.clamp(accuracy, 0, 1) : 0.8F;
    }

    public static int cooldown(ItemStack stack)
    {
        List<Material> shards = shards(stack);
        double sum = head(shell(stack)).miningspeed;
        for (Material shard : shards) sum += head(shard).miningspeed;
        double average = sum / (1 + shards.size());
        if (!Double.isFinite(average)) average = 4;
        return MathHelper.clamp((int) Math.round(GrenadeConfig.referenceCooldownTicks * 4 / Math.max(0.1, average)), 1, 1200);
    }

    public static int fuse(ItemStack stack)
    {
        return data(stack).getInteger(STRING) * GrenadeConfig.fuseTicksPerString;
    }

    public static float damage(ItemStack stack)
    {
        double base = data(stack).getInteger(POWDER) * GrenadeConfig.powderDamage;
        double damage = base + shardAttack(stack) * GrenadeConfig.shardDamage;
        return (float) MathHelper.clamp(Double.isFinite(damage) ? damage : base, 0, 10000);
    }

    public static double shardAttack(ItemStack stack)
    {
        double attack = 0;
        for (Material shard : shards(stack))
        {
            HeadMaterialStats stats = head(shard);
            if (stats != null) attack += stats.attack;
        }
        return attack;
    }

    public static int harvestLevel(ItemStack stack)
    {
        int level = head(shell(stack)).harvestLevel;
        for (Material shard : shards(stack)) level = Math.max(level, head(shard).harvestLevel);
        return level;
    }

    public static boolean soft(ItemStack stack)
    {
        if (hasSoftTrait(shell(stack))) return true;
        for (Material shard : shards(stack)) if (hasSoftTrait(shard)) return true;
        return false;
    }

    private static boolean hasSoftTrait(Material material)
    {
        for (ITrait trait : material.getAllTraits())
        {
            if (trait == slimeknights.tconstruct.tools.TinkerTraits.squeaky) return true;
        }
        return false;
    }

    public static List<String> repairInformation(ItemStack stack)
    {
        List<String> lines = new ArrayList<>();
        if (!isGrenade(stack)) return lines;
        lines.add(text("rounds", remaining(stack), capacity(stack)));
        if (remaining(stack) < capacity(stack))
            shardCounts(stack).forEach((material, count) -> lines.add(text("shard", material.getLocalizedNameColored(), count)));
        return lines;
    }

    public static Map<Material, Integer> shardCounts(ItemStack stack)
    {
        Map<Material, Integer> counts = new LinkedHashMap<>();
        for (Material shard : shards(stack)) counts.merge(shard, 1, Integer::sum);
        return counts;
    }

    @net.minecraftforge.fml.relauncher.SideOnly(net.minecraftforge.fml.relauncher.Side.CLIENT)
    public static void addTooltip(ItemStack stack, List<String> tooltip, boolean shift, boolean ctrl)
    {
        if (!isGrenade(stack)) return;
        if (!shift && ctrl)
        {
            Material shell = shell(stack);
            tooltip.add(text("shell", shell.getLocalizedNameColored()));
            tooltip.addAll(head(shell).getLocalizedInfo());
            FletchingMaterialStats fletching = shell.getStats(MaterialTypes.FLETCHING);
            if (fletching != null) tooltip.addAll(fletching.getLocalizedInfo());

            for (Map.Entry<Material, Integer> entry : shardCounts(stack).entrySet())
            {
                tooltip.add("");
                tooltip.add(text("shard", entry.getKey().getLocalizedNameColored(), entry.getValue()));
                tooltip.addAll(head(entry.getKey()).getLocalizedInfo());
            }
            return;
        }

        double damage = damage(stack);
        tooltip.add(text("power", decimal(damage)));
        tooltip.add(text("speed", decimal(speed(stack))));
        if (!shift)
        {
            TooltipBuilder.addModifierTooltips(stack, tooltip);
            tooltip.add("");
            tooltip.add(Util.translate("tooltip.tool.holdShift"));
            tooltip.add(Util.translate("tooltip.tool.holdCtrl"));
            return;
        }

        tooltip.add(text("rounds", remaining(stack), capacity(stack)));
        tooltip.add(text("durability", effectiveDurability(stack), hiddenDurability(stack)));
        tooltip.add(text("weight", decimal(weight(stack))));
        tooltip.add(text("accuracy", decimal(accuracy(stack) * 100)));
        tooltip.add(text("range_multiplier", decimal(range(stack))));
        tooltip.add(text("fuse", fuse(stack)));
        tooltip.add(text("cooldown", cooldown(stack)));
        tooltip.add(text("ingredients", data(stack).getInteger(POWDER), data(stack).getInteger(STRING)));
        double scale = GrenadeExplosion.effectScale(damage);
        tooltip.add(text("blast_entities", decimal(GrenadeConfig.entityReach * scale)));
        if (soft(stack)) tooltip.add(text("soft"));
        else
        {
            tooltip.add(text("blast_blocks", decimal(GrenadeConfig.blockReach * scale)));
            tooltip.add(text("penetration", decimal(GrenadeConfig.blockPenetration * scale)));
            tooltip.add(HeadMaterialStats.formatHarvestLevel(harvestLevel(stack)));
        }
    }

    private static String text(String key, Object... arguments)
    {
        return new TextComponentTranslation("tooltip.tiths.grenade." + key, arguments).getUnformattedText();
    }

    private static String decimal(double value)
    {
        return String.format(Locale.ROOT, "%.2f", value);
    }
}
