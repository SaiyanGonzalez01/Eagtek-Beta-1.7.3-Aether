package net.minecraft.src;

import net.minecraft.client.Minecraft;
import net.minecraft.src.reforged.Reforged;

public class PlayerControllerSP extends PlayerController {
	private int field_1074_c = -1;
	private int field_1073_d = -1;
	private int field_1072_e = -1;
	private float curBlockDamage = 0.0F;
	private float prevBlockDamage = 0.0F;
	private float field_1069_h = 0.0F;
	private int blockHitWait = 0;

	public PlayerControllerSP(Minecraft minecraft) {
		super(minecraft);
	}

	public static void touch() {
	}

	public void flipPlayer(EntityPlayer entityplayer) {
		entityplayer.rotationYaw = -180.0F;
	}

	public boolean sendBlockRemoved(int i, int j, int k, int l) {
		ItemStack itemstack = this.mc.thePlayer.getCurrentEquippedItem();
		if(itemstack != null && itemstack.getItem().onBlockStartBreak(itemstack, i, j, k, this.mc.thePlayer)) {
			return false;
		} else {
			int i1 = this.mc.theWorld.getBlockId(i, j, k);
			int j1 = this.mc.theWorld.getBlockMetadata(i, j, k);
			boolean flag = super.sendBlockRemoved(i, j, k, l);
			boolean flag1 = Block.blocksList[i1].canHarvestBlock(this.mc.thePlayer, j1);
			if(itemstack != null) {
				itemstack.onDestroyBlock(i1, i, j, k, this.mc.thePlayer);
				if(itemstack.stackSize == 0) {
					itemstack.func_1097_a(this.mc.thePlayer);
					this.mc.thePlayer.destroyCurrentEquippedItem();
				}
			}

			if(flag && flag1) {
				if(Reforged.hasSAPI() && SAPI.interceptHarvest(this.mc.theWorld, this.mc.thePlayer, new Loc(i, j, k), i1, j1)) {
					return flag;
				}

				Block.blocksList[i1].harvestBlock(this.mc.theWorld, this.mc.thePlayer, i, j, k, j1);
			}

			return flag;
		}
	}

	public void clickBlock(int i, int j, int k, int l) {
		this.mc.theWorld.onBlockHit(this.mc.thePlayer, i, j, k, l);
		int i1 = this.mc.theWorld.getBlockId(i, j, k);
		if(i1 > 0 && this.curBlockDamage == 0.0F) {
			Block.blocksList[i1].onBlockClicked(this.mc.theWorld, i, j, k, this.mc.thePlayer);
		}

		if(i1 > 0 && Block.blocksList[i1].blockStrength(this.mc.theWorld, this.mc.thePlayer, i, j, k) >= 1.0F) {
			this.sendBlockRemoved(i, j, k, l);
		}

	}

	public void resetBlockRemoving() {
		this.curBlockDamage = 0.0F;
		this.blockHitWait = 0;
	}

	public void sendBlockRemoving(int i, int j, int k, int l) {
		if(this.blockHitWait > 0) {
			--this.blockHitWait;
		} else {
			if(i == this.field_1074_c && j == this.field_1073_d && k == this.field_1072_e) {
				int i1 = this.mc.theWorld.getBlockId(i, j, k);
				if(i1 == 0) {
					return;
				}

				Block block = Block.blocksList[i1];
				this.curBlockDamage += block.blockStrength(this.mc.theWorld, this.mc.thePlayer, i, j, k);
				if(this.field_1069_h % 4.0F == 0.0F && block != null) {
					this.mc.sndManager.playSound(block.stepSound.func_1145_d(), (float)i + 0.5F, (float)j + 0.5F, (float)k + 0.5F, (block.stepSound.getVolume() + 1.0F) / 8.0F, block.stepSound.getPitch() * 0.5F);
				}

				++this.field_1069_h;
				if(this.curBlockDamage >= 1.0F) {
					this.sendBlockRemoved(i, j, k, l);
					this.curBlockDamage = 0.0F;
					this.prevBlockDamage = 0.0F;
					this.field_1069_h = 0.0F;
					this.blockHitWait = 5;
				}
			} else {
				this.curBlockDamage = 0.0F;
				this.prevBlockDamage = 0.0F;
				this.field_1069_h = 0.0F;
				this.field_1074_c = i;
				this.field_1073_d = j;
				this.field_1072_e = k;
			}

		}
	}

	public void setPartialTime(float f) {
		if(this.curBlockDamage <= 0.0F) {
			this.mc.ingameGUI.damageGuiPartialTime = 0.0F;
			this.mc.renderGlobal.damagePartialTime = 0.0F;
		} else {
			float f1 = this.prevBlockDamage + (this.curBlockDamage - this.prevBlockDamage) * f;
			this.mc.ingameGUI.damageGuiPartialTime = f1;
			this.mc.renderGlobal.damagePartialTime = f1;
		}

	}

	public float getBlockReachDistance() {
		return Reforged.hasSAPI() ? SAPI.reachGet() : 4.0F;
	}

	public void func_717_a(World world) {
		super.func_717_a(world);
	}

	public void updateController() {
		this.prevBlockDamage = this.curBlockDamage;
		this.mc.sndManager.playRandomMusicIfReady();
	}
}
