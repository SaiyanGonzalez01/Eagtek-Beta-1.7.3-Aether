package meefy.aetherexpansion.achievements;


import net.minecraft.src.ACPage;
import net.minecraft.src.AetherBlocks;
import net.minecraft.src.Random;

public class AetherExpansionACPage extends ACPage {
	public AetherExpansionACPage() {
		super("Aether Expansion");
	}

	public int bgGetSprite(Random random, int i, int j) {
		int k = AetherBlocks.DungeonStone.getBlockTextureFromSideAndMetadata(0, 1);
		int l = random.nextInt(1 + j) + j / 2;
		if(l == 8 || l == 22) {
			k = AetherBlocks.LightDungeonStone.getBlockTextureFromSideAndMetadata(0, 1);
		}

		return k;
	}
}
