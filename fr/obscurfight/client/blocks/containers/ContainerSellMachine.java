package fr.obscurfight.client.blocks.containers;

import fr.obscurfight.client.blocks.tileentities.TileEntitySellMachine;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class ContainerSellMachine extends Container {

    public static ItemStack item;
    private final TileEntitySellMachine tileEntitySellMachine;

    public ContainerSellMachine(IInventory p_i1825_1_, TileEntitySellMachine p_i1825_2_) {
        this.tileEntitySellMachine = p_i1825_2_;
        int var4;
        int var5;

        for (var4 = 0; var4 < 3; ++var4) {
            for (var5 = 0; var5 < 6; ++var5) {
                this.addSlotToContainer(new Slot(p_i1825_2_, var5 + var4 * 6, (int) 34.5 + var5 * 18, (int) 17.5 + var4 * 18)); // R�gler position X
            }
        }

        for (var4 = 0; var4 < 3; ++var4) {
            for (var5 = 0; var5 < 9; ++var5) {
                this.addSlotToContainer(new Slot(p_i1825_1_, var5 + var4 * 9 + 9, 8 + var5 * 18, 102 + var4 * 18 - 18));
            }
        }

        for (var4 = 0; var4 < 9; ++var4) {
            this.addSlotToContainer(new Slot(p_i1825_1_, var4, 8 + var4 * 18, 142));
        }
    }

    public boolean canInteractWith(EntityPlayer p_75145_1_) {
        return this.tileEntitySellMachine.isUseableByPlayer(p_75145_1_);
    }

    /**
     * Called when a player shift-clicks on a slot. You must override this or you will crash when someone does that.
     */
    public ItemStack transferStackInSlot(EntityPlayer p_82846_1_, int p_82846_2_) {
        ItemStack var3 = null;
        Slot slot = (Slot) this.inventorySlots.get(p_82846_2_);

        if (slot != null && slot.getHasStack()) {
            ItemStack var5 = slot.getStack();
            var3 = var5.copy();

            if (p_82846_2_ < this.tileEntitySellMachine.getSizeInventory()) {
                if (!this.mergeItemStack(var5, this.tileEntitySellMachine.getSizeInventory(), this.inventorySlots.size(), true)) {
                    return null;
                }
            } else if (!this.mergeItemStack(var5, 0, this.tileEntitySellMachine.getSizeInventory(), false)) {
                return null;
            }

            if (var5.stackSize == 0) {
                slot.putStack(null);
            } else {
                slot.onSlotChanged();
            }

            if (var5.stackSize == var3.stackSize) {
                return null;
            }

            slot.onPickupFromSlot(p_82846_1_, var5);
        }

        item = var3;

        return var3;
    }

    @Override
    public void onContainerClosed(EntityPlayer p_75134_1_) {
        super.onContainerClosed(p_75134_1_);
        item = null;
    }

}
