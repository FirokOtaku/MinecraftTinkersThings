package firok.tiths.grenade;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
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

    /** The station's sparse-grid adapter calls the same constructor as the processor. */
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
        if (materials.size() != 5 || !isHead(materials.get(0))) return ItemStack.EMPTY;
        NonNullList<ItemStack> shards = NonNullList.withSize(4, ItemStack.EMPTY);
        for (int i = 1; i < materials.size(); i++)
        {
            Material material = materials.get(i);
            if (material == Material.UNKNOWN) continue;
            if (!isHead(material)) return ItemStack.EMPTY;
            shards.set(i - 1, TinkerTools.shard.getItemstackWithMaterial(material));
        }
        return GrenadeData.buildPack(TinkerTools.largePlate.getItemstackWithMaterial(materials.get(0)), shards);
    }

    ItemStack buildWithCorners(List<Material> materials)
    {
        return super.buildItem(materials);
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
            return corner ? TinkerTools.shard : TinkerTools.largePlate;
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
