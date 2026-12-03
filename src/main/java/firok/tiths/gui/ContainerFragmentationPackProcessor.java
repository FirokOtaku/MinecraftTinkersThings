package firok.tiths.gui;

import firok.tiths.tile.TEFragmentationPackProcessor;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import static firok.tiths.tile.TEFragmentationPackProcessor.*;

public class ContainerFragmentationPackProcessor extends Container
{
    private static final int PLAYER_MAIN_END = SLOT_COUNT + 27;
    private static final int PLAYER_END = PLAYER_MAIN_END + 9;

    private final TEFragmentationPackProcessor processor;
    private int lastProgress;
    private int lastState;

    public ContainerFragmentationPackProcessor(InventoryPlayer player, TEFragmentationPackProcessor processor)
    {
        this.processor = processor;
        addSlotToContainer(new ProcessorSlot(SHELL, 60, 54));
        addSlotToContainer(new ProcessorSlot(NORTH_WEST, 36, 30));
        addSlotToContainer(new ProcessorSlot(SOUTH_WEST, 36, 78));
        addSlotToContainer(new ProcessorSlot(SOUTH_EAST, 84, 78));
        addSlotToContainer(new ProcessorSlot(NORTH_EAST, 84, 30));
        addSlotToContainer(new ProcessorSlot(OUTPUT, 151, 54));

        for (int row = 0; row < 3; ++row)
        {
            for (int column = 0; column < 9; ++column)
            {
                addSlotToContainer(new Slot(player, 9 + row * 9 + column, 17 + column * 18, 122 + row * 18));
            }
        }
        for (int column = 0; column < 9; ++column)
        {
            addSlotToContainer(new Slot(player, column, 17 + column * 18, 176));
        }
    }

    @Override
    public void addListener(IContainerListener listener)
    {
        super.addListener(listener);
        listener.sendAllWindowProperties(this, processor);
    }

    @Override
    public void detectAndSendChanges()
    {
        super.detectAndSendChanges();
        int progress = processor.getField(PROGRESS_FIELD);
        int state = processor.getField(STATE_FIELD);
        for (IContainerListener listener : listeners)
        {
            if (lastProgress != progress) listener.sendWindowProperty(this, PROGRESS_FIELD, progress);
            if (lastState != state) listener.sendWindowProperty(this, STATE_FIELD, state);
        }
        lastProgress = progress;
        lastState = state;
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void updateProgressBar(int id, int value)
    {
        processor.setField(id, value);
    }

    @Override
    public boolean canInteractWith(EntityPlayer player)
    {
        return processor.isUsableByPlayer(player);
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer player, int index)
    {
        Slot slot = inventorySlots.get(index);
        if (!slot.getHasStack()) return ItemStack.EMPTY;
        ItemStack stack = slot.getStack();
        ItemStack original = stack.copy();
        boolean moved;
        if (index < SLOT_COUNT)
        {
            moved = mergeItemStack(stack, SLOT_COUNT, PLAYER_END, index == OUTPUT);
        }
        else if (processor.isItemValidForSlot(SHELL, stack))
        {
            moved = mergeItemStack(stack, SHELL, SHELL + 1, false);
        }
        else if (processor.isItemValidForSlot(NORTH_WEST, stack))
        {
            moved = mergeItemStack(stack, NORTH_WEST, OUTPUT, false);
        }
        else if (index < PLAYER_MAIN_END)
        {
            moved = mergeItemStack(stack, PLAYER_MAIN_END, PLAYER_END, false);
        }
        else
        {
            moved = mergeItemStack(stack, SLOT_COUNT, PLAYER_MAIN_END, false);
        }

        if (!moved || stack.getCount() == original.getCount()) return ItemStack.EMPTY;
        if (stack.isEmpty()) slot.putStack(ItemStack.EMPTY);
        else slot.onSlotChanged();
        slot.onTake(player, stack);
        return original;
    }

    private class ProcessorSlot extends Slot
    {
        ProcessorSlot(int slot, int x, int y)
        {
            super(processor, slot, x, y);
        }

        @Override
        public boolean isItemValid(ItemStack stack)
        {
            return processor.isItemValidForSlot(getSlotIndex(), stack);
        }
    }
}
