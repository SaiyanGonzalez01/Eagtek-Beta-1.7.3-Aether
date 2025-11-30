package net.minecraft.src.reforged;

public class ReforgedHooks {
	public static final int majorVersion = 1;
	public static final int minorVersion = 0;
	public static final int revisionVersion = 0;

	public static void touch() {
	}

	static {
		System.out.printf("Reforged V%d.%d.%d Initialized\n", new Object[]{Integer.valueOf(1), Integer.valueOf(0), Integer.valueOf(0)});
	}
}
