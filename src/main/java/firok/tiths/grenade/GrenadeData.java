package firok.tiths.grenade;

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
import slimeknights.tconstruct.library.utils.ToolHelper;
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

    public static boolean isPack(ItemStack stack)
    {
        return !stack.isEmpty() && stack.getItem() == GrenadeContent.PACK && validMaterials(stack);
    }

    public static boolean isGrenade(ItemStack stack)
    {
        if (stack.isEmpty() || stack.getItem() != GrenadeContent.GRENADE || !validMaterials(stack)) return false;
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
        Material shell = TinkerTools.largePlate.getMaterial(shellStack);
        List<Material> materials = new ArrayList<>(5);
        materials.add(shell);
        NBTTagCompound data = new NBTTagCompound();
        data.setString(SHELL, shell.getIdentifier());
        for (int corner = 0; corner < corners.size(); corner++)
        {
            ItemStack shardStack = corners.get(corner);
            if (shardStack.isEmpty())
            {
                materials.add(Material.UNKNOWN);
                continue;
            }
            if (!isShard(shardStack)) return ItemStack.EMPTY;
            Material shard = TinkerTools.shard.getMaterial(shardStack);
            materials.add(shard);
            data.setString(CORNER + corner, shard.getIdentifier());
        }
        if (materials.subList(1, 5).stream().allMatch(material -> material == Material.UNKNOWN)) return ItemStack.EMPTY;
        ItemStack pack = GrenadeContent.PACK.buildWithCorners(materials);
        if (!pack.isEmpty()) TagUtil.getTagSafe(pack).setTag(DATA, data);
        return pack;
    }

    public static ItemStack createGrenade(ItemStack pack, int powder, int string)
    {
        if (!isPack(pack) || powder < 1 || powder > 5 || string < 1 || string > 3) return ItemStack.EMPTY;
        ItemStack stack = new ItemStack(GrenadeContent.GRENADE);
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
        double attack = 0;
        for (Material shard : shards(stack)) attack += head(shard).attack;
        double base = data(stack).getInteger(POWDER) * GrenadeConfig.powderDamage;
        double damage = base + attack * GrenadeConfig.shardDamage;
        return (float) MathHelper.clamp(Double.isFinite(damage) ? damage : base, 0, 10000);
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

    public static void addTooltip(ItemStack stack, List<String> tooltip)
    {
        if (!isGrenade(stack)) return;
        tooltip.add(text("shell", shell(stack).getLocalizedNameColored()));
        List<String> materials = new ArrayList<>();
        for (Material shard : shards(stack)) materials.add(shard.getLocalizedNameColored());
        tooltip.add(text("shards", String.join(", ", materials)));
        tooltip.add(text("rounds", remaining(stack), capacity(stack)));
        tooltip.add(text("weight", decimal(weight(stack))));
        tooltip.add(text("speed", decimal(speed(stack))));
        tooltip.add(text("accuracy", decimal(accuracy(stack) * 100)));
        tooltip.add(text("cooldown", cooldown(stack)));
        List<String> traits = new ArrayList<>();
        for (ITrait trait : ToolHelper.getTraits(stack)) traits.add(trait.getLocalizedName());
        if (!traits.isEmpty()) tooltip.add(text("traits", String.join(", ", traits)));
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
