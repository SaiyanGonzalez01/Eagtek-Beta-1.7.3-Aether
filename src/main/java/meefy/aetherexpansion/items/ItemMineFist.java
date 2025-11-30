package meefy.aetherexpansion.items;

import meefy.aetherexpansion.player.PlayerBaseAetherExpansion;
import net.minecraft.src.AetherBlocks;
import net.minecraft.src.Block;
import net.minecraft.src.EntityLiving;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.EnumToolMaterial;
import net.minecraft.src.IReach;
import net.minecraft.src.ItemStack;
import net.minecraft.src.Material;
import net.minecraft.src.MathHelper;
import net.minecraft.src.SAPI;
import net.minecraft.src.ToolBase;
import net.minecraft.src.World;
import net.minecraft.src.mod_AetherExpansion;
import net.minecraft.src.reforged.IReachEntity;
import net.minecraft.src.reforged.Reforged;

public class ItemMineFist extends ItemAetherExpansionTool implements IReach, IReachEntity {
	private static Block[] blocksEffectiveAgainst = new Block[]{AetherBlocks.Holystone, AetherBlocks.Icestone, AetherBlocks.EnchantedGravitite, AetherBlocks.GravititeOre, AetherBlocks.ZaniteOre, AetherBlocks.AmbrosiumOre, AetherBlocks.LightDungeonStone, AetherBlocks.DungeonStone, AetherBlocks.Pillar, AetherBlocks.Aerogel, AetherBlocks.Enchanter, AetherBlocks.Incubator, Block.cobblestone, Block.stairDouble, Block.stairSingle, Block.stone, Block.sandStone, Block.cobblestoneMossy, Block.oreIron, Block.blockSteel, Block.oreCoal, Block.blockGold, Block.oreGold, Block.oreDiamond, Block.blockDiamond, Block.ice, Block.netherrack, Block.oreLapis, Block.blockLapis, AetherBlocks.Quicksoil, AetherBlocks.Dirt, AetherBlocks.Grass, AetherBlocks.Aercloud, Block.grass, Block.dirt, Block.sand, Block.gravel, Block.snow, Block.blockSnow, Block.blockClay, Block.tilledField, Block.oreRedstone, Block.oreRedstoneGlowing, Block.obsidian, Block.glowStone, Block.slowSand, Block.netherrack, Block.stairCompactCobblestone};

	public ItemMineFist(int i, EnumToolMaterial enumtoolmaterial) {
		super(i, 2, enumtoolmaterial, blocksEffectiveAgainst);
		SAPI.reachAdd(this);
		Reforged.reachAdd(this);
	}

	public float getStrVsBlock(ItemStack itemstack, Block block) {
		return 10.0F;
	}

	public boolean reachItemMatches(ItemStack itemstack) {
		return itemstack != null && itemstack.itemID == mod_AetherExpansion.itemMineFist.shiftedIndex;
	}

	public float getReach(ItemStack itemstack) {
		return 8.0F;
	}

	public boolean reachEntityItemMatches(ItemStack itemstack) {
		return itemstack != null && itemstack.itemID == mod_AetherExpansion.itemMineFist.shiftedIndex;
	}

	public float getReachEntity(ItemStack itemstack) {
		return 8.0F;
	}

	public boolean canHarvestBlock(Block block) {
		return block == Block.obsidian ? this.toolMaterial.getHarvestLevel() == 3 : (block != Block.blockDiamond && block != Block.oreDiamond ? (block != Block.blockGold && block != Block.oreGold ? (block != Block.blockSteel && block != Block.oreIron ? (block != Block.blockLapis && block != Block.oreLapis ? (block != Block.oreRedstone && block != Block.oreRedstoneGlowing ? (block.blockMaterial == Material.rock ? true : (block == Block.snow ? true : (block == Block.blockSnow ? true : block.blockMaterial == Material.iron))) : this.toolMaterial.getHarvestLevel() >= 2) : this.toolMaterial.getHarvestLevel() >= 1) : this.toolMaterial.getHarvestLevel() >= 1) : this.toolMaterial.getHarvestLevel() >= 2) : this.toolMaterial.getHarvestLevel() >= 2);
	}

	public ToolBase getToolBase() {
		return ToolBase.Pickaxe;
	}

	public boolean hitEntity(ItemStack itemstack, EntityLiving entityliving, EntityLiving entityliving1) {
		itemstack.damageItem(2, entityliving);
		return true;
	}

	public boolean onBlockDestroyed(ItemStack itemstack, int i, int j, int k, int l, EntityLiving entityliving) {
		itemstack.damageItem(1, entityliving);
		return true;
	}

	public boolean shouldReturn() {
		return true;
	}

	public boolean onItemUse(ItemStack itemstack, EntityPlayer entityplayer, World world, int var3, int var4, int var5, int l) {
		int seconds;
		int display;
		if(PlayerBaseAetherExpansion.ready && !world.multiplayerWorld) {
			itemstack.damageItem(30, entityplayer);
			seconds = MathHelper.floor_double((double)(entityplayer.rotationYaw * 4.0F / 360.0F) + 0.5D) & 3;
			display = MathHelper.floor_double((double)entityplayer.rotationPitch);
			boolean pitch1 = false;
			boolean pitch2 = false;
			if(display <= -60) {
				pitch1 = true;
			} else {
				pitch1 = false;
			}

			if(display >= 60) {
				pitch2 = true;
			} else {
				pitch2 = false;
			}

			int i;
			if(pitch1) {
				world.playSoundEffect((double)var3, (double)var4, (double)var5, "random.explode", 4.0F, (1.0F + (world.rand.nextFloat() - world.rand.nextFloat()) * 0.2F) * 0.7F);

				for(i = 0; i <= 6; ++i) {
					this.breakBlockAt(var3, var4 + i, var5, entityplayer);
					this.breakBlockAt(var3 + 1, var4 + i, var5, entityplayer);
					this.breakBlockAt(var3 - 1, var4 + i, var5, entityplayer);
					this.breakBlockAt(var3 + 1, var4 + i, var5 + 1, entityplayer);
					this.breakBlockAt(var3 - 1, var4 + i, var5 + 1, entityplayer);
					this.breakBlockAt(var3, var4 + i, var5 + 1, entityplayer);
					this.breakBlockAt(var3, var4 + i, var5 - 1, entityplayer);
					this.breakBlockAt(var3 + 1, var4 + i, var5 - 1, entityplayer);
					this.breakBlockAt(var3 - 1, var4 + i, var5 - 1, entityplayer);
					this.breakBlockAt(var3 + 2, var4 + i, var5, entityplayer);
					this.breakBlockAt(var3 - 2, var4 + i, var5, entityplayer);
					this.breakBlockAt(var3, var4 + i, var5 + 2, entityplayer);
					this.breakBlockAt(var3, var4 + i, var5 - 2, entityplayer);
					this.breakBlockAt(var3 + 2, var4 + i, var5 + 2, entityplayer);
					this.breakBlockAt(var3 - 2, var4 + i, var5 - 2, entityplayer);
					this.breakBlockAt(var3 + 2, var4 + i, var5 - 2, entityplayer);
					this.breakBlockAt(var3 - 2, var4 + i, var5 + 2, entityplayer);
					this.breakBlockAt(var3 + 2, var4 + i, var5 + 1, entityplayer);
					this.breakBlockAt(var3 + 2, var4 + i, var5 - 1, entityplayer);
					this.breakBlockAt(var3 - 2, var4 + i, var5 + 1, entityplayer);
					this.breakBlockAt(var3 - 2, var4 + i, var5 - 1, entityplayer);
					this.breakBlockAt(var3 - 1, var4 + i, var5 + 2, entityplayer);
					this.breakBlockAt(var3 - 1, var4 + i, var5 - 2, entityplayer);
					this.breakBlockAt(var3 + 1, var4 + i, var5 + 2, entityplayer);
					this.breakBlockAt(var3 + 1, var4 + i, var5 - 2, entityplayer);
				}
			}

			if(pitch2) {
				world.playSoundEffect((double)var3, (double)var4, (double)var5, "random.explode", 4.0F, (1.0F + (world.rand.nextFloat() - world.rand.nextFloat()) * 0.2F) * 0.7F);

				for(i = 0; i <= 6; ++i) {
					this.breakBlockAt(var3, var4 - i, var5, entityplayer);
					this.breakBlockAt(var3 + 1, var4 - i, var5, entityplayer);
					this.breakBlockAt(var3 - 1, var4 - i, var5, entityplayer);
					this.breakBlockAt(var3 + 1, var4 - i, var5 + 1, entityplayer);
					this.breakBlockAt(var3 - 1, var4 - i, var5 + 1, entityplayer);
					this.breakBlockAt(var3, var4 - i, var5 + 1, entityplayer);
					this.breakBlockAt(var3, var4 - i, var5 - 1, entityplayer);
					this.breakBlockAt(var3 + 1, var4 - i, var5 - 1, entityplayer);
					this.breakBlockAt(var3 - 1, var4 - i, var5 - 1, entityplayer);
					this.breakBlockAt(var3 + 2, var4 - i, var5, entityplayer);
					this.breakBlockAt(var3 - 2, var4 - i, var5, entityplayer);
					this.breakBlockAt(var3, var4 - i, var5 + 2, entityplayer);
					this.breakBlockAt(var3, var4 - i, var5 - 2, entityplayer);
					this.breakBlockAt(var3 + 2, var4 - i, var5 + 2, entityplayer);
					this.breakBlockAt(var3 - 2, var4 - i, var5 - 2, entityplayer);
					this.breakBlockAt(var3 + 2, var4 - i, var5 - 2, entityplayer);
					this.breakBlockAt(var3 - 2, var4 - i, var5 + 2, entityplayer);
					this.breakBlockAt(var3 + 2, var4 - i, var5 + 1, entityplayer);
					this.breakBlockAt(var3 + 2, var4 - i, var5 - 1, entityplayer);
					this.breakBlockAt(var3 - 2, var4 - i, var5 + 1, entityplayer);
					this.breakBlockAt(var3 - 2, var4 - i, var5 - 1, entityplayer);
					this.breakBlockAt(var3 - 1, var4 - i, var5 + 2, entityplayer);
					this.breakBlockAt(var3 - 1, var4 - i, var5 - 2, entityplayer);
					this.breakBlockAt(var3 + 1, var4 - i, var5 + 2, entityplayer);
					this.breakBlockAt(var3 + 1, var4 - i, var5 - 2, entityplayer);
				}
			}

			if(seconds == 0 && !pitch1 && !pitch2) {
				world.playSoundEffect((double)var3, (double)var4, (double)var5, "random.explode", 4.0F, (1.0F + (world.rand.nextFloat() - world.rand.nextFloat()) * 0.2F) * 0.7F);

				for(i = 0; i <= 6; ++i) {
					this.breakBlockAt(var3, var4, var5 + i, entityplayer);
					this.breakBlockAt(var3, var4 + 1, var5 + i, entityplayer);
					this.breakBlockAt(var3 - 1, var4 + 1, var5 + i, entityplayer);
					this.breakBlockAt(var3 + 1, var4 + 1, var5 + i, entityplayer);
					this.breakBlockAt(var3 - 1, var4, var5 + i, entityplayer);
					this.breakBlockAt(var3 + 1, var4, var5 + i, entityplayer);
					this.breakBlockAt(var3 + 1, var4 - 1, var5 + i, entityplayer);
					this.breakBlockAt(var3 - 1, var4 - 1, var5 + i, entityplayer);
					this.breakBlockAt(var3, var4 - 1, var5 + i, entityplayer);
					this.breakBlockAt(var3 + 2, var4, var5 + i, entityplayer);
					this.breakBlockAt(var3 - 2, var4, var5 + i, entityplayer);
					this.breakBlockAt(var3, var4 + 2, var5 + i, entityplayer);
					this.breakBlockAt(var3, var4 - 2, var5 + i, entityplayer);
					this.breakBlockAt(var3 + 2, var4 + 2, var5 + i, entityplayer);
					this.breakBlockAt(var3 - 2, var4 - 2, var5 + i, entityplayer);
					this.breakBlockAt(var3 + 2, var4 - 2, var5 + i, entityplayer);
					this.breakBlockAt(var3 - 2, var4 + 2, var5 + i, entityplayer);
					this.breakBlockAt(var3 + 2, var4 + 1, var5 + i, entityplayer);
					this.breakBlockAt(var3 + 2, var4 - 1, var5 + i, entityplayer);
					this.breakBlockAt(var3 - 2, var4 + 1, var5 + i, entityplayer);
					this.breakBlockAt(var3 - 2, var4 - 1, var5 + i, entityplayer);
					this.breakBlockAt(var3 - 1, var4 + 2, var5 + i, entityplayer);
					this.breakBlockAt(var3 - 1, var4 - 2, var5 + i, entityplayer);
					this.breakBlockAt(var3 + 1, var4 + 2, var5 + i, entityplayer);
					this.breakBlockAt(var3 + 1, var4 - 2, var5 + i, entityplayer);
				}
			}

			if(seconds == 2 && !pitch1 && !pitch2) {
				world.playSoundEffect((double)var3, (double)var4, (double)var5, "random.explode", 4.0F, (1.0F + (world.rand.nextFloat() - world.rand.nextFloat()) * 0.2F) * 0.7F);

				for(i = 0; i <= 6; ++i) {
					this.breakBlockAt(var3, var4, var5 - i, entityplayer);
					this.breakBlockAt(var3, var4 + 1, var5 - i, entityplayer);
					this.breakBlockAt(var3 - 1, var4 + 1, var5 - i, entityplayer);
					this.breakBlockAt(var3 + 1, var4 + 1, var5 - i, entityplayer);
					this.breakBlockAt(var3 - 1, var4, var5 - i, entityplayer);
					this.breakBlockAt(var3 + 1, var4, var5 - i, entityplayer);
					this.breakBlockAt(var3 + 1, var4 - 1, var5 - i, entityplayer);
					this.breakBlockAt(var3 - 1, var4 - 1, var5 - i, entityplayer);
					this.breakBlockAt(var3, var4 - 1, var5 - i, entityplayer);
					this.breakBlockAt(var3 + 2, var4, var5 - i, entityplayer);
					this.breakBlockAt(var3 - 2, var4, var5 - i, entityplayer);
					this.breakBlockAt(var3, var4 + 2, var5 - i, entityplayer);
					this.breakBlockAt(var3, var4 - 2, var5 - i, entityplayer);
					this.breakBlockAt(var3 + 2, var4 + 2, var5 - i, entityplayer);
					this.breakBlockAt(var3 - 2, var4 - 2, var5 - i, entityplayer);
					this.breakBlockAt(var3 + 2, var4 - 2, var5 - i, entityplayer);
					this.breakBlockAt(var3 - 2, var4 + 2, var5 - i, entityplayer);
					this.breakBlockAt(var3 + 2, var4 + 1, var5 - i, entityplayer);
					this.breakBlockAt(var3 + 2, var4 - 1, var5 - i, entityplayer);
					this.breakBlockAt(var3 - 2, var4 + 1, var5 - i, entityplayer);
					this.breakBlockAt(var3 - 2, var4 - 1, var5 - i, entityplayer);
					this.breakBlockAt(var3 - 1, var4 + 2, var5 - i, entityplayer);
					this.breakBlockAt(var3 - 1, var4 - 2, var5 - i, entityplayer);
					this.breakBlockAt(var3 + 1, var4 + 2, var5 - i, entityplayer);
					this.breakBlockAt(var3 + 1, var4 - 2, var5 - i, entityplayer);
				}
			}

			if(seconds == 1 && !pitch1 && !pitch2) {
				world.playSoundEffect((double)var3, (double)var4, (double)var5, "random.explode", 4.0F, (1.0F + (world.rand.nextFloat() - world.rand.nextFloat()) * 0.2F) * 0.7F);

				for(i = 0; i <= 6; ++i) {
					this.breakBlockAt(var3 - i, var4, var5, entityplayer);
					this.breakBlockAt(var3 - i, var4, var5 - 1, entityplayer);
					this.breakBlockAt(var3 - i, var4, var5 + 1, entityplayer);
					this.breakBlockAt(var3 - i, var4 + 1, var5 - 1, entityplayer);
					this.breakBlockAt(var3 - i, var4 + 1, var5, entityplayer);
					this.breakBlockAt(var3 - i, var4 + 1, var5 + 1, entityplayer);
					this.breakBlockAt(var3 - i, var4 - 1, var5 + 1, entityplayer);
					this.breakBlockAt(var3 - i, var4 - 1, var5, entityplayer);
					this.breakBlockAt(var3 - i, var4 - 1, var5 - 1, entityplayer);
					this.breakBlockAt(var3 - i, var4, var5 + 2, entityplayer);
					this.breakBlockAt(var3 - i, var4, var5 - 2, entityplayer);
					this.breakBlockAt(var3 - i, var4 + 2, var5, entityplayer);
					this.breakBlockAt(var3 - i, var4 - 2, var5, entityplayer);
					this.breakBlockAt(var3 - i, var4 + 2, var5 + 2, entityplayer);
					this.breakBlockAt(var3 - i, var4 - 2, var5 - 2, entityplayer);
					this.breakBlockAt(var3 - i, var4 - 2, var5 + 2, entityplayer);
					this.breakBlockAt(var3 - i, var4 + 2, var5 - 2, entityplayer);
					this.breakBlockAt(var3 - i, var4 + 1, var5 + 2, entityplayer);
					this.breakBlockAt(var3 - i, var4 - 1, var5 + 2, entityplayer);
					this.breakBlockAt(var3 - i, var4 + 1, var5 - 2, entityplayer);
					this.breakBlockAt(var3 - i, var4 - 1, var5 - 2, entityplayer);
					this.breakBlockAt(var3 - i, var4 + 2, var5 - 1, entityplayer);
					this.breakBlockAt(var3 - i, var4 - 2, var5 - 1, entityplayer);
					this.breakBlockAt(var3 - i, var4 + 2, var5 + 1, entityplayer);
					this.breakBlockAt(var3 - i, var4 - 2, var5 + 1, entityplayer);
				}
			}

			if(seconds == 3 && !pitch1 && !pitch2) {
				world.playSoundEffect((double)var3, (double)var4, (double)var5, "random.explode", 4.0F, (1.0F + (world.rand.nextFloat() - world.rand.nextFloat()) * 0.2F) * 0.7F);

				for(i = 0; i <= 6; ++i) {
					this.breakBlockAt(var3 + i, var4, var5, entityplayer);
					this.breakBlockAt(var3 + i, var4, var5 - 1, entityplayer);
					this.breakBlockAt(var3 + i, var4, var5 + 1, entityplayer);
					this.breakBlockAt(var3 + i, var4 + 1, var5 - 1, entityplayer);
					this.breakBlockAt(var3 + i, var4 + 1, var5, entityplayer);
					this.breakBlockAt(var3 + i, var4 + 1, var5 + 1, entityplayer);
					this.breakBlockAt(var3 + i, var4 - 1, var5 + 1, entityplayer);
					this.breakBlockAt(var3 + i, var4 - 1, var5, entityplayer);
					this.breakBlockAt(var3 + i, var4 - 1, var5 - 1, entityplayer);
					this.breakBlockAt(var3 + i, var4, var5 + 2, entityplayer);
					this.breakBlockAt(var3 + i, var4, var5 - 2, entityplayer);
					this.breakBlockAt(var3 + i, var4 + 2, var5, entityplayer);
					this.breakBlockAt(var3 + i, var4 - 2, var5, entityplayer);
					this.breakBlockAt(var3 + i, var4 + 2, var5 + 2, entityplayer);
					this.breakBlockAt(var3 + i, var4 - 2, var5 - 2, entityplayer);
					this.breakBlockAt(var3 + i, var4 - 2, var5 + 2, entityplayer);
					this.breakBlockAt(var3 + i, var4 + 2, var5 - 2, entityplayer);
					this.breakBlockAt(var3 + i, var4 + 1, var5 + 2, entityplayer);
					this.breakBlockAt(var3 + i, var4 - 1, var5 + 2, entityplayer);
					this.breakBlockAt(var3 + i, var4 + 1, var5 - 2, entityplayer);
					this.breakBlockAt(var3 + i, var4 - 1, var5 - 2, entityplayer);
					this.breakBlockAt(var3 + i, var4 + 2, var5 - 1, entityplayer);
					this.breakBlockAt(var3 + i, var4 - 2, var5 - 1, entityplayer);
					this.breakBlockAt(var3 + i, var4 + 2, var5 + 1, entityplayer);
					this.breakBlockAt(var3 + i, var4 - 2, var5 + 1, entityplayer);
				}
			}

			PlayerBaseAetherExpansion.minetick = 0;
			PlayerBaseAetherExpansion.ready = false;
		} else if(!world.multiplayerWorld) {
			seconds = PlayerBaseAetherExpansion.minetick / 20;
			display = 10 - seconds;
			entityplayer.addChatMessage("You must wait seconds " + display + " seconds before doing that.");
			boolean var13 = false;
			boolean var14 = false;
		}

		return false;
	}

	private void breakBlockAt(int var1, int var2, int var3, EntityPlayer player) {
		Block toBreak = Block.blocksList[player.worldObj.getBlockId(var1, var2, var3)];
		if(toBreak != null && toBreak.getHardness() > 0.0F && !player.worldObj.multiplayerWorld) {
			toBreak.harvestBlock(player.worldObj, player, var1, var2, var3, player.worldObj.getBlockMetadata(var1, var2, var3));
			player.worldObj.setBlockWithNotify(var1, var2, var3, 0);
		}

	}
}
