package meefy.aetherexpansion.items;


import meefy.aetherexpansion.player.PlayerBaseAetherExpansion;
import net.minecraft.src.AetherBlocks;
import net.minecraft.src.AetherItems;
import net.minecraft.src.Block;
import net.minecraft.src.EntityItem;
import net.minecraft.src.EntityLiving;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.EntityPlayerSP;
import net.minecraft.src.EnumToolMaterial;
import net.minecraft.src.ItemStack;
import net.minecraft.src.Material;
import net.minecraft.src.MathHelper;
import net.minecraft.src.ModLoader;
import net.minecraft.src.PlayerAPI;
import net.minecraft.src.ToolBase;
import net.minecraft.src.World;
import net.minecraft.src.Random;

public class ItemJebHammer extends ItemAetherExpansionTool {
	private static Block[] blocksEffectiveAgainst = new Block[]{AetherBlocks.Holystone, AetherBlocks.Icestone, AetherBlocks.EnchantedGravitite, AetherBlocks.GravititeOre, AetherBlocks.ZaniteOre, AetherBlocks.AmbrosiumOre, AetherBlocks.LightDungeonStone, AetherBlocks.DungeonStone, AetherBlocks.Pillar, AetherBlocks.Aerogel, AetherBlocks.Enchanter, AetherBlocks.Incubator, Block.cobblestone, Block.stairDouble, Block.stairSingle, Block.stone, Block.sandStone, Block.cobblestoneMossy, Block.oreIron, Block.blockSteel, Block.oreCoal, Block.blockGold, Block.oreGold, Block.oreDiamond, Block.blockDiamond, Block.ice, Block.netherrack, Block.oreLapis, Block.blockLapis, AetherBlocks.Quicksoil, AetherBlocks.Dirt, AetherBlocks.Grass, AetherBlocks.Aercloud, Block.grass, Block.dirt, Block.sand, Block.gravel, Block.snow, Block.blockSnow, Block.blockClay, Block.tilledField, Block.oreRedstone, Block.oreRedstoneGlowing, Block.obsidian, Block.glowStone, Block.slowSand, Block.netherrack, Block.stairCompactCobblestone};
	private static Random random = new Random();
	public static boolean areaMode = false;

	public ItemJebHammer(int i, EnumToolMaterial enumtoolmaterial) {
		super(i, 2, enumtoolmaterial, blocksEffectiveAgainst);
	}

	public float getStrVsBlock(ItemStack itemstack, Block block) {
		return !areaMode ? 12.0F : 6.0F;
	}

	public ToolBase getToolBase() {
		return ToolBase.Pickaxe;
	}

	public boolean canHarvestBlock(Block block) {
		return block == Block.obsidian ? this.toolMaterial.getHarvestLevel() == 3 : (block != Block.blockDiamond && block != Block.oreDiamond ? (block != Block.blockGold && block != Block.oreGold ? (block != Block.blockSteel && block != Block.oreIron ? (block != Block.blockLapis && block != Block.oreLapis ? (block != Block.oreRedstone && block != Block.oreRedstoneGlowing ? (block.blockMaterial == Material.rock ? true : (block == Block.snow ? true : (block == Block.blockSnow ? true : block.blockMaterial == Material.iron))) : this.toolMaterial.getHarvestLevel() >= 2) : this.toolMaterial.getHarvestLevel() >= 1) : this.toolMaterial.getHarvestLevel() >= 1) : this.toolMaterial.getHarvestLevel() >= 2) : this.toolMaterial.getHarvestLevel() >= 2);
	}

	public ItemStack onItemRightClick(ItemStack itemstack, World world, EntityPlayer entityplayer) {
		if(!world.multiplayerWorld) {
			if(!areaMode) {
				areaMode = true;
				entityplayer.addChatMessage("Area mode enabled");
			} else if(areaMode) {
				areaMode = false;
				entityplayer.addChatMessage("Area mode disabled");
			}
		}

		return itemstack;
	}

	public boolean onBlockDestroyed(ItemStack var1, int var2, int var3, int var4, int var5, EntityLiving var6) {
		World world = ModLoader.getMinecraftInstance().theWorld;
		PlayerBaseAetherExpansion playerBase = (PlayerBaseAetherExpansion)PlayerAPI.getPlayerBase((EntityPlayerSP)var6, PlayerBaseAetherExpansion.class);
		int pitch;
		if(!world.multiplayerWorld) {
			int player1 = random.nextInt(4);
			EntityItem rot2;
			if(var2 == AetherBlocks.ZaniteOre.blockID && !areaMode && playerBase.isLucky() && player1 == 1) {
				rot2 = new EntityItem(world, (double)var3, (double)var4, (double)var5, new ItemStack(AetherItems.Zanite, 1));
				world.entityJoinedWorld(rot2);
				PlayerBaseAetherExpansion.luckyUsed = true;
				return false;
			} else if(var2 == AetherBlocks.AmbrosiumOre.blockID && !areaMode && player1 == 1 && playerBase.isLucky()) {
				rot2 = new EntityItem(world, (double)var3, (double)var4, (double)var5, new ItemStack(AetherItems.AmbrosiumShard, 1));
				world.entityJoinedWorld(rot2);
				PlayerBaseAetherExpansion.luckyUsed = true;
				return false;
			} else if((!areaMode || Block.blocksList[var2].getHardness() < 0.4F && var2 != AetherBlocks.Dirt.blockID && var2 != AetherBlocks.Grass.blockID) && var2 != Block.glowStone.blockID && var2 != AetherBlocks.Aercloud.blockID) {
				var1.damageItem(1, var6);
				return false;
			} else {
				var1.damageItem(5, var6);
				EntityPlayerSP rot1 = ModLoader.getMinecraftInstance().thePlayer;
				pitch = MathHelper.floor_double((double)(rot1.rotationYaw * 4.0F / 360.0F) + 0.5D) & 3;
				int pitch1 = MathHelper.floor_double((double)rot1.rotationPitch);
				if(pitch1 < 60 && pitch1 > -60) {
					if(pitch == 0 || pitch == 2) {
						this.breakBlockAt(var3, var4 + 1, var5, var6);
						this.breakBlockAt(var3 - 1, var4 + 1, var5, var6);
						this.breakBlockAt(var3 + 1, var4 + 1, var5, var6);
						this.breakBlockAt(var3 - 1, var4, var5, var6);
						this.breakBlockAt(var3 + 1, var4, var5, var6);
						this.breakBlockAt(var3 + 1, var4 - 1, var5, var6);
						this.breakBlockAt(var3 - 1, var4 - 1, var5, var6);
						this.breakBlockAt(var3, var4 - 1, var5, var6);
					}

					if(pitch == 1 || pitch == 3) {
						this.breakBlockAt(var3, var4, var5 - 1, var6);
						this.breakBlockAt(var3, var4, var5 + 1, var6);
						this.breakBlockAt(var3, var4 + 1, var5 - 1, var6);
						this.breakBlockAt(var3, var4 + 1, var5, var6);
						this.breakBlockAt(var3, var4 + 1, var5 + 1, var6);
						this.breakBlockAt(var3, var4 - 1, var5 + 1, var6);
						this.breakBlockAt(var3, var4 - 1, var5, var6);
						this.breakBlockAt(var3, var4 - 1, var5 - 1, var6);
					}

					return false;
				} else {
					this.breakBlockAt(var3 + 1, var4, var5, var6);
					this.breakBlockAt(var3 - 1, var4, var5, var6);
					this.breakBlockAt(var3 + 1, var4, var5 + 1, var6);
					this.breakBlockAt(var3 - 1, var4, var5 + 1, var6);
					this.breakBlockAt(var3, var4, var5 + 1, var6);
					this.breakBlockAt(var3, var4, var5 - 1, var6);
					this.breakBlockAt(var3 + 1, var4, var5 - 1, var6);
					this.breakBlockAt(var3 - 1, var4, var5 - 1, var6);
					return false;
				}
			}
		} else {
			if(world.multiplayerWorld && areaMode) {
				EntityPlayerSP player = ModLoader.getMinecraftInstance().thePlayer;
				int rot = MathHelper.floor_double((double)(player.rotationYaw * 4.0F / 360.0F) + 0.5D) & 3;
				pitch = MathHelper.floor_double((double)player.rotationPitch);
				if(pitch >= 60 || pitch <= -60) {
					this.breakBlockAt(var3 + 1, var4, var5, var6);
					this.breakBlockAt(var3 - 1, var4, var5, var6);
					this.breakBlockAt(var3 + 1, var4, var5 + 1, var6);
					this.breakBlockAt(var3 - 1, var4, var5 + 1, var6);
					this.breakBlockAt(var3, var4, var5 + 1, var6);
					this.breakBlockAt(var3, var4, var5 - 1, var6);
					this.breakBlockAt(var3 + 1, var4, var5 - 1, var6);
					this.breakBlockAt(var3 - 1, var4, var5 - 1, var6);
					return false;
				}

				if(rot == 0 || rot == 2) {
					this.breakBlockAt(var3, var4 + 1, var5, var6);
					this.breakBlockAt(var3 - 1, var4 + 1, var5, var6);
					this.breakBlockAt(var3 + 1, var4 + 1, var5, var6);
					this.breakBlockAt(var3 - 1, var4, var5, var6);
					this.breakBlockAt(var3 + 1, var4, var5, var6);
					this.breakBlockAt(var3 + 1, var4 - 1, var5, var6);
					this.breakBlockAt(var3 - 1, var4 - 1, var5, var6);
					this.breakBlockAt(var3, var4 - 1, var5, var6);
				}

				if(rot == 1 || rot == 3) {
					this.breakBlockAt(var3, var4, var5 - 1, var6);
					this.breakBlockAt(var3, var4, var5 + 1, var6);
					this.breakBlockAt(var3, var4 + 1, var5 - 1, var6);
					this.breakBlockAt(var3, var4 + 1, var5, var6);
					this.breakBlockAt(var3, var4 + 1, var5 + 1, var6);
					this.breakBlockAt(var3, var4 - 1, var5 + 1, var6);
					this.breakBlockAt(var3, var4 - 1, var5, var6);
					this.breakBlockAt(var3, var4 - 1, var5 - 1, var6);
				}
			}

			return false;
		}
	}

	private void breakBlockAt(int var1, int var2, int var3, EntityLiving player) {
		Block toBreak = Block.blocksList[player.worldObj.getBlockId(var1, var2, var3)];
		if(areaMode && toBreak != null && toBreak.getHardness() > 0.0F && !player.worldObj.multiplayerWorld) {
			toBreak.harvestBlock(player.worldObj, (EntityPlayer)player, var1, var2, var3, player.worldObj.getBlockMetadata(var1, var2, var3));
			player.worldObj.setBlockWithNotify(var1, var2, var3, 0);
		}

	}

	public boolean isFull3D() {
		return true;
	}

	public boolean hitEntity(ItemStack stack, EntityLiving living, EntityLiving living2) {
		stack.damageItem(1, living2);
		return true;
	}
}
