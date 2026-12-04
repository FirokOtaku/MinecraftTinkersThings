package firok.tiths.tile;

import firok.tiths.common.config.GrenadeConfig;
import firok.tiths.common.tool.GrenadeData;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.inventory.ItemStackHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;
import net.minecraft.util.NonNullList;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.wrapper.SidedInvWrapper;

import javax.annotation.Nullable;
import java.util.Arrays;

public class TEFragmentationPackProcessor extends TileEntity implements ISidedInventory, ITickable
{
    public static final String NAME = "tile.tiths.fragmentation_pack_processor.name";
    public static final int SHELL = 0;
    public static final int NORTH_WEST = 1;
    public static final int SOUTH_WEST = 2;
    public static final int SOUTH_EAST = 3;
    public static final int NORTH_EAST = 4;
    public static final int OUTPUT = 5;
    public static final int SLOT_COUNT = 6;

    public static final int PROGRESS_FIELD = 0;
    public static final int STATE_FIELD = 1;
    public static final int PROGRESS_SCALE = 1000;
    public static final int IDLE = 0;
    public static final int PROCESSING = 1;
    public static final int BLOCKED = 2;

    private final NonNullList<ItemStack> inventory = NonNullList.withSize(SLOT_COUNT, ItemStack.EMPTY);
    private final IItemHandler[] sidedHandlers = new IItemHandler[EnumFacing.values().length];
    private ItemStack[] recipeInputs;
    // Null until the current inputs have been validated, including after loading from disk.
    private ItemStack cachedOutput;
    private boolean inventoryChanged = true;
    private int elapsedTicks;
    private int state;
    private int displayedProgress;

    public TEFragmentationPackProcessor()
    {
        for (EnumFacing side : EnumFacing.values())
        {
            sidedHandlers[side.getIndex()] = new SidedInvWrapper(this, side);
        }
    }

    @Override
    public void update()
    {
        if (world == null || world.isRemote) return;
        if (inventoryChanged) refreshRecipe();
        if (state != PROCESSING) return;

        int duration = Math.max(1, GrenadeConfig.processingTicks);
        if (elapsedTicks < duration) ++elapsedTicks;
        if (elapsedTicks >= duration)
        {
            finishPack();
        }
        else
        {
            displayedProgress = (int) ((long) elapsedTicks * PROGRESS_SCALE / duration);
            // Persist progress without invalidating the recipe cache every tick.
            world.markChunkDirty(pos, this);
        }
    }

    private void refreshRecipe()
    {
        inventoryChanged = false;
        if (recipeInputs == null || !matchesRecipeInputs())
        {
            elapsedTicks = 0;
            recipeInputs = snapshotInputs();
            cachedOutput = null;
        }

        if (cachedOutput == null)
        {
            cachedOutput = GrenadeData.buildPack(recipeInputs[SHELL], Arrays.asList(recipeInputs[NORTH_WEST],
                    recipeInputs[SOUTH_WEST], recipeInputs[SOUTH_EAST], recipeInputs[NORTH_EAST]));
        }

        if (cachedOutput.isEmpty())
        {
            elapsedTicks = 0;
            state = IDLE;
            displayedProgress = 0;
        }
        else
        {
            state = canStoreOutput() ? PROCESSING : BLOCKED;
            int duration = Math.max(1, GrenadeConfig.processingTicks);
            displayedProgress = (int) ((long) Math.min(elapsedTicks, duration) * PROGRESS_SCALE / duration);
        }
    }

    private boolean canStoreOutput()
    {
        ItemStack stored = inventory.get(OUTPUT);
        int limit = Math.min(getInventoryStackLimit(), cachedOutput.getMaxStackSize());
        return cachedOutput.getCount() <= limit && (stored.isEmpty() || (
                ItemStack.areItemsEqual(stored, cachedOutput)
                        && ItemStack.areItemStackTagsEqual(stored, cachedOutput)
                        && stored.getCount() <= limit - cachedOutput.getCount()));
    }

    private void finishPack()
    {
        for (int slot = SHELL; slot < OUTPUT; ++slot)
        {
            ItemStackHelper.getAndSplit(inventory, slot, 1);
        }

        ItemStack stored = inventory.get(OUTPUT);
        if (stored.isEmpty()) inventory.set(OUTPUT, cachedOutput.copy());
        else stored.grow(cachedOutput.getCount());

        elapsedTicks = 0;
        markDirty();
        refreshRecipe();
        world.playSound(null, pos, SoundEvents.BLOCK_PISTON_EXTEND, SoundCategory.BLOCKS, 0.55F, 1.0F);
    }

    @Override
    public void markDirty()
    {
        inventoryChanged = true;
        super.markDirty();
    }

    @Override
    public void readFromNBT(NBTTagCompound tag)
    {
        super.readFromNBT(tag);
        inventory.clear();
        ItemStackHelper.loadAllItems(tag, inventory);
        elapsedTicks = Math.max(0, tag.getInteger("ProcessingTicks"));
        recipeInputs = snapshotInputs();
        cachedOutput = null;
        inventoryChanged = true;
        state = IDLE;
        displayedProgress = 0;
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound tag)
    {
        super.writeToNBT(tag);
        ItemStackHelper.saveAllItems(tag, inventory);
        // If the chunk saves before the next tick, do not persist progress for a different recipe.
        tag.setInteger("ProcessingTicks", !inventoryChanged || matchesRecipeInputs() ? elapsedTicks : 0);
        return tag;
    }

    private ItemStack[] snapshotInputs()
    {
        ItemStack[] snapshot = new ItemStack[OUTPUT];
        for (int slot = SHELL; slot < OUTPUT; ++slot)
        {
            ItemStack stack = inventory.get(slot);
            snapshot[slot] = stack.isEmpty() ? ItemStack.EMPTY : stack.copy();
            if (!snapshot[slot].isEmpty()) snapshot[slot].setCount(1);
        }
        return snapshot;
    }

    private boolean matchesRecipeInputs()
    {
        if (recipeInputs == null) return false;
        for (int slot = SHELL; slot < OUTPUT; ++slot)
        {
            ItemStack previous = recipeInputs[slot];
            ItemStack current = inventory.get(slot);
            if (previous.isEmpty() != current.isEmpty()) return false;
            if (!previous.isEmpty() && (!ItemStack.areItemsEqual(previous, current)
                    || !ItemStack.areItemStackTagsEqual(previous, current))) return false;
        }
        return true;
    }

    @Override
    public int getSizeInventory()
    {
        return SLOT_COUNT;
    }

    @Override
    public boolean isEmpty()
    {
        for (ItemStack stack : inventory)
        {
            if (!stack.isEmpty()) return false;
        }
        return true;
    }

    @Override
    public ItemStack getStackInSlot(int slot)
    {
        return inventory.get(slot);
    }

    @Override
    public ItemStack decrStackSize(int slot, int count)
    {
        ItemStack removed = ItemStackHelper.getAndSplit(inventory, slot, count);
        if (!removed.isEmpty()) markDirty();
        return removed;
    }

    @Override
    public ItemStack removeStackFromSlot(int slot)
    {
        ItemStack removed = ItemStackHelper.getAndRemove(inventory, slot);
        if (!removed.isEmpty()) markDirty();
        return removed;
    }

    @Override
    public void setInventorySlotContents(int slot, ItemStack stack)
    {
        inventory.set(slot, stack);
        if (!stack.isEmpty())
        {
            int limit = Math.min(getInventoryStackLimit(), stack.getMaxStackSize());
            if (stack.getCount() > limit) stack.setCount(limit);
        }
        markDirty();
    }

    @Override
    public int getInventoryStackLimit()
    {
        return 64;
    }

    @Override
    public boolean isUsableByPlayer(EntityPlayer player)
    {
        return world != null && world.getTileEntity(pos) == this
                && player.getDistanceSq(pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D) <= 64.0D;
    }

    @Override
    public void openInventory(EntityPlayer player) {}

    @Override
    public void closeInventory(EntityPlayer player) {}

    @Override
    public boolean isItemValidForSlot(int slot, ItemStack stack)
    {
        if (slot == SHELL) return GrenadeData.isShell(stack);
        return slot > SHELL && slot < OUTPUT && GrenadeData.isArrowhead(stack);
    }

    private static int slotForSide(EnumFacing side)
    {
        switch (side)
        {
            case UP: return SHELL;
            case NORTH: return NORTH_WEST;
            case WEST: return SOUTH_WEST;
            case SOUTH: return SOUTH_EAST;
            case EAST: return NORTH_EAST;
            case DOWN: return OUTPUT;
            default: throw new IllegalArgumentException("Unknown processor face: " + side);
        }
    }

    @Override
    public int[] getSlotsForFace(EnumFacing side)
    {
        return new int[]{slotForSide(side)};
    }

    @Override
    public boolean canInsertItem(int slot, ItemStack stack, EnumFacing side)
    {
        return side != null && slot == slotForSide(side) && isItemValidForSlot(slot, stack);
    }

    @Override
    public boolean canExtractItem(int slot, ItemStack stack, EnumFacing side)
    {
        return side == EnumFacing.DOWN && slot == OUTPUT;
    }

    @Override
    public boolean hasCapability(Capability<?> capability, @Nullable EnumFacing side)
    {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) return side != null;
        return super.hasCapability(capability, side);
    }

    @Nullable
    @Override
    public <T> T getCapability(Capability<T> capability, @Nullable EnumFacing side)
    {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY)
        {
            return side == null ? null : CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast(sidedHandlers[side.getIndex()]);
        }
        return super.getCapability(capability, side);
    }

    @Override
    public int getField(int id)
    {
        if (id == PROGRESS_FIELD) return displayedProgress;
        return id == STATE_FIELD ? state : 0;
    }

    @Override
    public void setField(int id, int value)
    {
        if (id == PROGRESS_FIELD) displayedProgress = MathHelper.clamp(value, 0, PROGRESS_SCALE);
        else if (id == STATE_FIELD) state = value;
    }

    @Override
    public int getFieldCount()
    {
        return 2;
    }

    @Override
    public void clear()
    {
        inventory.clear();
        markDirty();
    }

    @Override
    public String getName()
    {
        return NAME;
    }

    @Override
    public boolean hasCustomName()
    {
        return false;
    }

    @Override
    public ITextComponent getDisplayName()
    {
        return new TextComponentTranslation(NAME);
    }
}
