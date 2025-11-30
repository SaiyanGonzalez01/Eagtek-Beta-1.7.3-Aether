package net.mine_diver.aethermp.inventory;

import net.minecraft.src.ContainerIncubator;
import net.minecraft.src.ICrafting;
import net.minecraft.src.InventoryPlayer;
import net.minecraft.src.ModLoader;
import net.minecraft.src.TileEntityIncubator;

public class ContainerIncubatorMp extends ContainerIncubator {
	private TileEntityIncubator tileEntity;

	public ContainerIncubatorMp(InventoryPlayer inventoryplayer, TileEntityIncubator tileentityIncubator) {
		super(inventoryplayer, tileentityIncubator);

		this.tileEntity = this.Incubator;
	}

	public void updateCraftingResults() {
		super.updateCraftingResults();

		for(int e = 0; e < this.field_20121_g.size(); ++e) {
			ICrafting icrafting = (ICrafting)this.field_20121_g.get(e);

			if(this.burnTime != this.tileEntity.progress) {
				icrafting.func_20158_a(this, 0, this.tileEntity.progress);
			}

			if(this.itemBurnTime != this.tileEntity.torchPower) {
				icrafting.func_20158_a(this, 1, this.tileEntity.torchPower);
			}
		}

		this.burnTime = this.tileEntity.progress;
		this.itemBurnTime = this.tileEntity.torchPower;
	}

	public void func_20112_a(int i, int j) {
		if(i == 0) {
			this.tileEntity.progress = j;
		}

		if(i == 1) {
			this.tileEntity.torchPower = j;
		}

	}
}
