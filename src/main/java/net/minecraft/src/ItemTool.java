package net.minecraft.src;

import java.util.Iterator;

public class ItemTool extends Tool {
	private Block[] blocksEffectiveAgainst;
	public float efficiencyOnProperMaterial = Float.NaN;
	public int damageVsEntity = Integer.MIN_VALUE;
	public EnumToolMaterial toolMaterial;

	protected ItemTool(int itemID, int damage, EnumToolMaterial material, Block[] blocks) {
		super(false, (ToolBase)null, itemID, material.getMaxUses(), (float)(damage + material.getDamageVsEntity()), getToolPower(material), material.getEfficiencyOnProperMaterial());
		this.toolMaterial = material;
		this.toolBase = this.getToolBase();
		if(blocks != null) {
			Block[] var5 = blocks;
			int var6 = blocks.length;

			for(int var7 = 0; var7 < var6; ++var7) {
				Block block = var5[var7];
				if(block != null) {
					this.mineBlocks.add(new BlockHarvestPower(block.blockID, 0.0F));
				}
			}
		}

	}

	public ToolBase getToolBase() {
		return this instanceof ItemPickaxe ? ToolBase.Pickaxe : (this instanceof ItemAxe ? ToolBase.Axe : (this instanceof ItemSpade ? ToolBase.Shovel : null));
	}

	public static float getToolPower(EnumToolMaterial material) {
		return material == EnumToolMaterial.EMERALD ? 80.0F : (material == EnumToolMaterial.IRON ? 60.0F : (material != EnumToolMaterial.STONE ? 20.0F : 40.0F));
	}

	public boolean canHarvest(Block block) {
		if(!this.usingSAPI && !this.isBlockOnList(block.blockID)) {
			if(this instanceof ItemPickaxe) {
				if(this.shiftedIndex <= 369) {
					return false;
				}

				if(block.blockMaterial == Material.rock || block.blockMaterial == Material.ice) {
					return true;
				}

				if(block.blockMaterial == Material.iron && this.basePower >= 40.0F) {
					return true;
				}
			} else if(this instanceof ItemAxe) {
				if(this.shiftedIndex <= 369) {
					return false;
				}

				if(block.blockMaterial == Material.wood || block.blockMaterial == Material.leaves || block.blockMaterial == Material.plants || block.blockMaterial == Material.cactus || block.blockMaterial == Material.pumpkin) {
					return true;
				}
			} else if(this instanceof ItemSpade) {
				if(this.shiftedIndex <= 369) {
					return false;
				}

				if(block.blockMaterial == Material.grassMaterial || block.blockMaterial == Material.ground || block.blockMaterial == Material.sand || block.blockMaterial == Material.snow || block.blockMaterial == Material.builtSnow || block.blockMaterial == Material.clay) {
					return true;
				}
			}
		}

		return super.canHarvest(block);
	}

	private boolean isBlockOnList(int blockID) {
		Iterator iterator1 = this.mineBlocks.iterator();

		BlockHarvestPower power;
		while(iterator1.hasNext()) {
			power = (BlockHarvestPower)iterator1.next();
			if(power.blockID == blockID) {
				return true;
			}
		}

		if(this.toolBase != null) {
			iterator1 = this.toolBase.mineBlocks.iterator();

			while(iterator1.hasNext()) {
				power = (BlockHarvestPower)iterator1.next();
				if(power.blockID == blockID) {
					return true;
				}
			}
		}

		return false;
	}

	public float getStrVsBlock(ItemStack stack, Block block) {
		if(this.blocksEffectiveAgainst != null) {
			for(int i = 0; i < this.blocksEffectiveAgainst.length; ++i) {
				if(this.blocksEffectiveAgainst[i] == block) {
					return this.getToolSpeed();
				}
			}

			return 1.0F;
		} else {
			return super.getStrVsBlock(stack, block);
		}
	}

	public int getDamageVsEntity(Entity entity) {
		int i = super.getDamageVsEntity(entity);
		return this.damageVsEntity != Integer.MIN_VALUE && (double)i == Math.floor((double)this.baseDamage) ? this.damageVsEntity : i;
	}

	protected float getToolSpeed() {
		return Float.isNaN(this.efficiencyOnProperMaterial) ? super.getToolSpeed() : this.efficiencyOnProperMaterial;
	}
}
