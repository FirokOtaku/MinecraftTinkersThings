package firok.tiths.item;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import firok.tiths.common.tool.GrenadeData;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.TinkerRegistryClient;
import slimeknights.tconstruct.library.client.ToolBuildGuiInfo;
import slimeknights.tconstruct.library.materials.HeadMaterialStats;
import slimeknights.tconstruct.library.materials.Material;
import slimeknights.tconstruct.library.materials.MaterialTypes;
import slimeknights.tconstruct.library.tinkering.PartMaterialType;
import slimeknights.tconstruct.library.tools.ToolCore;
import slimeknights.tconstruct.library.tools.ToolNBT;
import slimeknights.tconstruct.library.traits.ITrait;
import slimeknights.tconstruct.library.utils.TagUtil;
import slimeknights.tconstruct.library.utils.ToolBuilder;
import slimeknights.tconstruct.tools.TinkerTools;

import java.util.List;

public final class FragmentationPackItem extends ToolCore
{
    public FragmentationPackItem()
    {
        super(new Component(false), new Component(true), new Component(true), new Component(true), new Component(true));
        setMaxStackSize(64);
        setNoRepair();
    }

    @SideOnly(Side.CLIENT)
    public static void registerClientGui(FragmentationPackItem pack)
    {
        ToolBuildGuiInfo info = new ToolBuildGuiInfo(pack);
        info.addSlotPosition(33, 42); // center
        info.addSlotPosition(13, 22); // upper left
        info.addSlotPosition(13, 62); // lower left
        info.addSlotPosition(53, 62); // lower right
        info.addSlotPosition(53, 22); // upper right
        TinkerRegistryClient.addToolBuilding(info);
    }

    @Override
    public ItemStack buildItemFromStacks(NonNullList<ItemStack> inputs)
    {
        if (inputs.size() < 5) return ItemStack.EMPTY;
        for (int i = 5; i < inputs.size(); i++)
        {
            if (!inputs.get(i).isEmpty()) return ItemStack.EMPTY;
        }
        return GrenadeData.buildPack(inputs.get(0), inputs.subList(1, 5));
    }

    @Override
    public ItemStack buildItem(List<Material> materials)
    {
        if (materials.size() != 5 || !materials.stream().allMatch(FragmentationPackItem::isHead))
            return ItemStack.EMPTY;
        ItemStack pack = super.buildItem(materials);
        if (!pack.isEmpty()) GrenadeData.setPackMaterials(pack, materials);
        return pack;
    }

    @Override
    public boolean hasValidMaterials(ItemStack stack)
    {
        NBTTagList materials = TagUtil.getBaseMaterialsTagList(stack);
        if (materials.tagCount() != 5 || !isHead(TinkerRegistry.getMaterial(materials.getStringTagAt(0)))) return false;
        boolean occupied = false;
        for (int i = 1; i < 5; i++)
        {
            String id = materials.getStringTagAt(i);
            if (Material.UNKNOWN.identifier.equals(id)) continue;
            if (!isHead(TinkerRegistry.getMaterial(id))) return false;
            occupied = true;
        }
        return occupied;
    }

    @Override
    public String getItemStackDisplayName(ItemStack stack)
    {
        Material shell = GrenadeData.shell(stack);
        return isHead(shell) ? getLocalizedToolName(shell) : getLocalizedToolName();
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void addInformation(ItemStack stack, @javax.annotation.Nullable World world, List<String> tooltip,
                               net.minecraft.client.util.ITooltipFlag flag)
    {
        if (slimeknights.tconstruct.library.Util.isShiftKeyDown() || slimeknights.tconstruct.library.Util.isCtrlKeyDown())
        {
            super.addInformation(stack, world, tooltip, flag);
            return;
        }
        getTooltip(stack, tooltip);
        tooltip.add("");
        tooltip.add(slimeknights.tconstruct.library.Util.translate("tooltip.tool.holdShift"));
        tooltip.add(slimeknights.tconstruct.library.Util.translate("tooltip.tool.holdCtrl"));
        tooltip.add(attackTooltip(stack));
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void getTooltipComponents(ItemStack stack, List<String> tooltip)
    {
        if (!GrenadeData.isPack(stack)) return;
        addComponentTooltip(tooltip, GrenadeData.shell(stack), "shell");
        GrenadeData.shardCounts(stack).forEach((material, count) -> {
            tooltip.add("");
            addComponentTooltip(tooltip, material, "shard", count);
        });
    }

    @SideOnly(Side.CLIENT)
    private static void addComponentTooltip(List<String> tooltip, Material material, String key, Object... arguments)
    {
        Object[] values = new Object[arguments.length + 1];
        values[0] = material.getLocalizedNameColored();
        System.arraycopy(arguments, 0, values, 1, arguments.length);
        tooltip.add(slimeknights.tconstruct.library.Util.translate("tooltip.tiths.grenade." + key, values));
        HeadMaterialStats head = material.getStats(MaterialTypes.HEAD);
        tooltip.addAll(head.getLocalizedInfo());
        for (ITrait trait : material.getAllTraitsForStats(MaterialTypes.HEAD))
            tooltip.add(material.getTextColor() + trait.getLocalizedName());
    }

    private static String attackTooltip(ItemStack stack)
    {
        return HeadMaterialStats.formatAttack((float) GrenadeData.shardAttack(stack));
    }

    @Override
    public List<String> getInformation(ItemStack stack, boolean detailed)
    {
        slimeknights.tconstruct.library.utils.TooltipBuilder tooltip =
                new slimeknights.tconstruct.library.utils.TooltipBuilder(stack).addDurability(!detailed)
                        .add(attackTooltip(stack));
        if (detailed) tooltip.addModifierInfo();
        return tooltip.getTooltip();
    }

    @Override
    public NBTTagCompound buildTag(List<Material> materials)
    {
        ToolNBT stats = new ToolNBT();
        long durability = 0;
        int parts = 0;
        for (int i = 0; i < materials.size(); i++)
        {
            Material material = materials.get(i);
            if (!isHead(material)) continue;
            HeadMaterialStats head = material.getStats(MaterialTypes.HEAD);
            durability += head.durability;
            stats.harvestLevel = Math.max(stats.harvestLevel, head.harvestLevel);
            stats.speed += head.miningspeed;
            if (i > 0) stats.attack += head.attack;
            parts++;
        }
        stats.durability = (int) Math.max(1, Math.min(Integer.MAX_VALUE, durability));
        if (parts > 0) stats.speed /= parts;
        stats.attackSpeedMultiplier = Math.max(0.1F, stats.speed) / 4.0F;
        return stats.get();
    }

    @Override
    public void addMaterialTraits(NBTTagCompound tag, List<Material> materials)
    {
        for (int i = 1; i < materials.size(); i++)
        {
            Material material = materials.get(i);
            if (!isHead(material)) continue;
            for (ITrait trait : material.getAllTraitsForStats(MaterialTypes.HEAD))
            {
                ToolBuilder.addTrait(tag, trait, material.materialTextColor);
            }
        }
        // Traits such as writable can add modifier slots. This item does not accept them.
        ToolNBT stats = TagUtil.getToolStats(tag);
        stats.modifiers = 0;
        TagUtil.setToolTag(tag, stats.get());
    }

    @Override
    public ItemStack repair(ItemStack stack, NonNullList<ItemStack> inputs)
    {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean isDamageable()
    {
        return false;
    }

    @Override
    public void setDamage(ItemStack stack, int damage) {}

    @Override
    public Multimap<String, AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack)
    {
        return ImmutableMultimap.of();
    }

    @Override
    public boolean onLeftClickEntity(ItemStack stack, EntityPlayer player, Entity target)
    {
        return false;
    }

    @Override
    public boolean hitEntity(ItemStack stack, EntityLivingBase target, EntityLivingBase attacker)
    {
        return false;
    }

    @Override
    public boolean onBlockDestroyed(ItemStack stack, World world, IBlockState state, BlockPos pos, EntityLivingBase entity)
    {
        return false;
    }

    @Override
    protected void onUpdateTraits(ItemStack stack, World world, Entity entity, int slot, boolean held) {}

    @Override
    public float damagePotential()
    {
        return 0;
    }

    @Override
    public double attackSpeed()
    {
        return 0;
    }

    static boolean isHead(Material material)
    {
        return material != null && material != Material.UNKNOWN && material.getStats(MaterialTypes.HEAD) instanceof HeadMaterialStats;
    }

    private static final class Component extends PartMaterialType
    {
        private final boolean corner;

        Component(boolean corner)
        {
            super(null, MaterialTypes.HEAD);
            this.corner = corner;
        }

        private slimeknights.tconstruct.library.tools.IToolPart part()
        {
            return corner ? TinkerTools.arrowHead : TinkerTools.largePlate;
        }

        @Override
        public java.util.Set<slimeknights.tconstruct.library.tools.IToolPart> getPossibleParts()
        {
            // ToolCore registers itself before Tinkers has populated its part fields.
            return part() == null ? java.util.Collections.emptySet() : java.util.Collections.singleton(part());
        }

        @Override
        public boolean isValidItem(slimeknights.tconstruct.library.tools.IToolPart item)
        {
            return item != null && item == part();
        }

        @Override
        public boolean isValidMaterial(Material material)
        {
            return isHead(material) || corner && material == Material.UNKNOWN;
        }
    }
}
