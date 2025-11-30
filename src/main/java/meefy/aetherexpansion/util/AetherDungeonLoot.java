package meefy.aetherexpansion.util;


import net.mine_diver.aetherapi.api.event.dimension.world.generation.dungeon.DungeonLoot;
import net.mine_diver.aetherapi.api.util.LootType;
import net.minecraft.src.ItemStack;
import net.minecraft.src.mod_AetherExpansion;
import net.minecraft.src.Random;

public class AetherDungeonLoot implements DungeonLoot {
	public ItemStack getLoot(ItemStack loot, LootType type, Random random) {
		int defamount;
		int i;
		if(type == LootType.BRONZE_NORMAL) {
			defamount = type.getDefaultRandomLootAmount() + 2;
			i = random.nextInt(defamount + 2);
			if(i == defamount) {
				return new ItemStack(mod_AetherExpansion.itemGoldenElixir, random.nextInt(3) + 1);
			}

			if(i == defamount + 1) {
				return new ItemStack(mod_AetherExpansion.itemMoaArmor, 1, 0);
			}
		}

		if(type == LootType.SILVER_NORMAL) {
			defamount = type.getDefaultRandomLootAmount() + 2;
			i = random.nextInt(defamount + 2);
			if(i == defamount) {
				return new ItemStack(mod_AetherExpansion.itemGoldenElixir, random.nextInt(3) + 1);
			}

			if(i == defamount + 1) {
				return new ItemStack(mod_AetherExpansion.itemMoaArmor, 1, 0);
			}
		}

		if(type == LootType.BRONZE) {
			defamount = type.getDefaultRandomLootAmount() + 7;
			i = random.nextInt(defamount + 7);
			return i == defamount ? new ItemStack(mod_AetherExpansion.itemAerShield, 1) : (i == defamount + 1 ? new ItemStack(mod_AetherExpansion.itemFlameGem, 1) : (i == defamount + 2 ? new ItemStack(mod_AetherExpansion.itemWeakHealStaff, 1) : (i == defamount + 3 ? new ItemStack(mod_AetherExpansion.itemLuckyPendant, 1) : (i == defamount + 4 ? new ItemStack(mod_AetherExpansion.itemSpeedRing, 1) : (i == defamount + 5 ? new ItemStack(mod_AetherExpansion.itemBlueMoaStaff, 1) : (i == defamount + 6 ? new ItemStack(mod_AetherExpansion.itemMoaArmor, 1, 3) : loot))))));
		} else {
			if(type == LootType.SILVER) {
				defamount = type.getDefaultRandomLootAmount() + 7;
				i = random.nextInt(defamount + 7);
				if(i == defamount) {
					return new ItemStack(mod_AetherExpansion.itemJebHammer, 1);
				}

				if(i == defamount + 1) {
					return new ItemStack(mod_AetherExpansion.itemPhoenixPick, 1);
				}

				if(i == defamount + 2) {
					return new ItemStack(mod_AetherExpansion.itemPhoenixAxe, 1);
				}

				if(i == defamount + 3) {
					return new ItemStack(mod_AetherExpansion.itemPhoenixShovel, 1);
				}

				if(i == defamount + 4) {
					return new ItemStack(mod_AetherExpansion.itemStrongHealStaff, 1);
				}

				if(i == defamount + 5) {
					return new ItemStack(mod_AetherExpansion.itemWhiteMoaStaff, 1);
				}

				if(i == defamount + 6) {
					return new ItemStack(mod_AetherExpansion.itemJebShield, 1);
				}
			}

			if(type == LootType.GOLD) {
				defamount = type.getDefaultRandomLootAmount() + 8;
				i = random.nextInt(defamount + 8);
				if(i == defamount) {
					return new ItemStack(mod_AetherExpansion.itemAerCape, 1);
				}

				if(i == defamount + 1) {
					return new ItemStack(mod_AetherExpansion.itemPhoenixSword, 1);
				}

				if(i == defamount + 2) {
					return new ItemStack(mod_AetherExpansion.itemSentryShield, 1);
				}

				if(i == defamount + 3) {
					return new ItemStack(mod_AetherExpansion.itemMineFist, 1);
				}

				if(i == defamount + 4) {
					return new ItemStack(mod_AetherExpansion.itemResurrectionPendant, 1);
				}

				if(i == defamount + 5) {
					return new ItemStack(mod_AetherExpansion.itemValkyrieRing, 1);
				}

				if(i == defamount + 6) {
					return new ItemStack(mod_AetherExpansion.itemBlackMoaStaff, 1);
				}

				if(i == defamount + 7) {
					return new ItemStack(mod_AetherExpansion.itemMoaArmor, 1, 4);
				}
			}

			return loot;
		}
	}
}
