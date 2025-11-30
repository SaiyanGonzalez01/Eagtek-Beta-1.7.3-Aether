package meefy.aetherexpansion.items;

public class ItemOrangeMoaEgg extends ItemAetherExpansion {
	private int color;

	public ItemOrangeMoaEgg(int i, int color) {
		super(i);
		this.color = color;
	}

	public int getColorFromDamage(int i) {
		return this.color;
	}
}
