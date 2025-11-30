package meefy.aetherexpansion.items;

import net.minecraft.src.AetherBlocks;
import net.minecraft.src.Block;
import net.minecraft.src.EntityLiving;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.EnumToolMaterial;
import net.minecraft.src.ItemStack;
import net.minecraft.src.ItemTool;
import net.minecraft.src.Material;
import net.minecraft.src.MathHelper;
import net.minecraft.src.ModLoader;
import net.minecraft.src.ToolBase;
import net.minecraft.src.World;
import net.minecraft.src.forge.ITextureProvider;

public class ItemAerFist extends ItemTool implements ITextureProvider {
	private static Block[] blocksEffectiveAgainst = new Block[]{AetherBlocks.Holystone, AetherBlocks.Icestone, AetherBlocks.EnchantedGravitite, AetherBlocks.GravititeOre, AetherBlocks.ZaniteOre, AetherBlocks.AmbrosiumOre, AetherBlocks.LightDungeonStone, AetherBlocks.DungeonStone, AetherBlocks.Pillar, AetherBlocks.Aerogel, AetherBlocks.Enchanter, AetherBlocks.Incubator, Block.cobblestone, Block.stairDouble, Block.stairSingle, Block.stone, Block.sandStone, Block.cobblestoneMossy, Block.oreIron, Block.blockSteel, Block.oreCoal, Block.blockGold, Block.oreGold, Block.oreDiamond, Block.blockDiamond, Block.ice, Block.netherrack, Block.oreLapis, Block.blockLapis, AetherBlocks.Quicksoil, AetherBlocks.Dirt, AetherBlocks.Grass, AetherBlocks.Aercloud, Block.grass, Block.dirt, Block.sand, Block.gravel, Block.snow, Block.blockSnow, Block.blockClay, Block.tilledField, Block.oreRedstone, Block.oreRedstoneGlowing, Block.obsidian, Block.glowStone, Block.slowSand, Block.netherrack, Block.stairCompactCobblestone};

	public ItemAerFist(int i, EnumToolMaterial enumtoolmaterial) {
		super(i, 2, enumtoolmaterial, blocksEffectiveAgainst);
	}

	public float getStrVsBlock(ItemStack itemstack, Block block) {
		return 10.0F;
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

	public boolean onItemUse(ItemStack itemstack, EntityPlayer entityplayer, World world, int var3, int var4, int var5, int l) {
		itemstack.damageItem(50, entityplayer);
		int rot = MathHelper.floor_double((double)(entityplayer.rotationYaw * 4.0F / 360.0F) + 0.5D) & 3;
		int pitch = MathHelper.floor_double((double)entityplayer.rotationPitch);
		if(pitch >= 60 || pitch <= -60) {
			this.breakBlockAt(var3, var4, var5);
			this.breakBlockAt(var3 + 2, var4, var5);
			this.breakBlockAt(var3 - 2, var4, var5);
			this.breakBlockAt(var3 + 2, var4, var5 + 2);
			this.breakBlockAt(var3 - 2, var4, var5 + 2);
			this.breakBlockAt(var3, var4, var5 + 2);
			this.breakBlockAt(var3, var4, var5 - 2);
			this.breakBlockAt(var3 + 2, var4, var5 - 2);
			this.breakBlockAt(var3 - 2, var4, var5 - 2);
			this.breakBlockAt(var3 + 1, var4, var5);
			this.breakBlockAt(var3 - 1, var4, var5);
			this.breakBlockAt(var3 + 1, var4, var5 + 1);
			this.breakBlockAt(var3 - 1, var4, var5 + 1);
			this.breakBlockAt(var3, var4, var5 + 1);
			this.breakBlockAt(var3, var4, var5 - 1);
			this.breakBlockAt(var3 + 1, var4, var5 - 1);
			this.breakBlockAt(var3 - 1, var4, var5 - 1);
			this.breakBlockAt(var3 + 2, var4, var5 + 2);
			this.breakBlockAt(var3 + 2, var4, var5 - 2);
			this.breakBlockAt(var3 - 2, var4, var5 + 2);
			this.breakBlockAt(var3 - 2, var4, var5 - 2);
			this.breakBlockAt(var3 + 1, var4, var5 + 2);
			this.breakBlockAt(var3 + 1, var4, var5 - 2);
			this.breakBlockAt(var3 - 1, var4, var5 + 2);
			this.breakBlockAt(var3 - 1, var4, var5 - 2);
			this.breakBlockAt(var3 + 2, var4, var5 + 1);
			this.breakBlockAt(var3 + 2, var4, var5 - 1);
			this.breakBlockAt(var3 - 2, var4, var5 + 1);
			this.breakBlockAt(var3 - 2, var4, var5 - 1);
		}

		if(rot == 0 || rot == 2) {
			this.breakBlockAt(var3, var4, var5);
			this.breakBlockAt(var3, var4 + 2, var5);
			this.breakBlockAt(var3 - 2, var4 + 2, var5);
			this.breakBlockAt(var3 + 2, var4 + 2, var5);
			this.breakBlockAt(var3 - 2, var4, var5);
			this.breakBlockAt(var3 + 2, var4, var5);
			this.breakBlockAt(var3 + 2, var4 - 2, var5);
			this.breakBlockAt(var3 - 2, var4 - 2, var5);
			this.breakBlockAt(var3, var4 - 2, var5);
			this.breakBlockAt(var3, var4 + 1, var5);
			this.breakBlockAt(var3 - 1, var4 + 1, var5);
			this.breakBlockAt(var3 + 1, var4 + 1, var5);
			this.breakBlockAt(var3 - 1, var4, var5);
			this.breakBlockAt(var3 + 1, var4, var5);
			this.breakBlockAt(var3 + 1, var4 - 1, var5);
			this.breakBlockAt(var3 - 1, var4 - 1, var5);
			this.breakBlockAt(var3, var4 - 1, var5);
			this.breakBlockAt(var3 + 2, var4 + 2, var5);
			this.breakBlockAt(var3 + 2, var4 - 2, var5);
			this.breakBlockAt(var3 - 2, var4 + 2, var5);
			this.breakBlockAt(var3 - 2, var4 - 2, var5);
			this.breakBlockAt(var3 + 1, var4 + 2, var5);
			this.breakBlockAt(var3 + 1, var4 - 2, var5);
			this.breakBlockAt(var3 - 1, var4 + 2, var5);
			this.breakBlockAt(var3 - 1, var4 - 2, var5);
			this.breakBlockAt(var3 + 2, var4 + 1, var5);
			this.breakBlockAt(var3 + 2, var4 - 1, var5);
			this.breakBlockAt(var3 - 2, var4 + 1, var5);
			this.breakBlockAt(var3 - 2, var4 - 1, var5);
		}

		if(rot == 1 || rot == 3) {
			this.breakBlockAt(var3, var4, var5);
			this.breakBlockAt(var3, var4, var5 - 2);
			this.breakBlockAt(var3, var4, var5 + 2);
			this.breakBlockAt(var3, var4 + 2, var5 - 2);
			this.breakBlockAt(var3, var4 + 2, var5);
			this.breakBlockAt(var3, var4 + 2, var5 + 2);
			this.breakBlockAt(var3, var4 - 2, var5 + 2);
			this.breakBlockAt(var3, var4 - 2, var5);
			this.breakBlockAt(var3, var4 - 2, var5 - 2);
			this.breakBlockAt(var3, var4, var5 - 1);
			this.breakBlockAt(var3, var4, var5 + 1);
			this.breakBlockAt(var3, var4 + 1, var5 - 1);
			this.breakBlockAt(var3, var4 + 1, var5);
			this.breakBlockAt(var3, var4 + 1, var5 + 1);
			this.breakBlockAt(var3, var4 - 1, var5 + 1);
			this.breakBlockAt(var3, var4 - 1, var5);
			this.breakBlockAt(var3, var4 - 1, var5 - 1);
			this.breakBlockAt(var3, var4 + 2, var5 + 2);
			this.breakBlockAt(var3, var4 + 2, var5 - 2);
			this.breakBlockAt(var3, var4 - 2, var5 + 2);
			this.breakBlockAt(var3, var4 - 2, var5 - 2);
			this.breakBlockAt(var3, var4 + 1, var5 + 2);
			this.breakBlockAt(var3, var4 + 1, var5 - 2);
			this.breakBlockAt(var3, var4 - 1, var5 + 2);
			this.breakBlockAt(var3, var4 - 1, var5 - 2);
			this.breakBlockAt(var3, var4 - 2, var5 + 1);
			this.breakBlockAt(var3, var4 - 2, var5 - 1);
			this.breakBlockAt(var3, var4 + 2, var5 - 1);
			this.breakBlockAt(var3, var4 + 2, var5 + 1);
		}

		return false;
	}

	private void breakBlockAt(int var1, int var2, int var3) {
		World world = ModLoader.getMinecraftInstance().theWorld;
		Block toBreak = Block.blocksList[world.getBlockId(var1, var2, var3)];
		if(toBreak != null && toBreak != Block.bedrock && toBreak != AetherBlocks.LockedDungeonStone && toBreak != AetherBlocks.Trap && toBreak != AetherBlocks.TreasureChest) {
			if(!world.multiplayerWorld) {
				toBreak.dropBlockAsItem(world, var1, var2, var3, world.getBlockMetadata(var1, var2, var3));
			}

			world.setBlockWithNotify(var1, var2, var3, 0);
		}

	}

	public boolean isFull3D() {
		return true;
	}

	public String getTextureFile() {
		return "/meefy/aetherexpansion/items.png";
	}
}
