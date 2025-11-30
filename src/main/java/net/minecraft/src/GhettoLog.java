package net.minecraft.src;

import java.util.Arrays;

public class GhettoLog
{
	private void printAll(Object... o) {
	    if (o == null) {
	        System.out.println("null");
	        return;
	    }

	    StringBuilder sb = new StringBuilder();
	    for (Object obj : o) {
	        sb.append(obj == null ? "null" : obj.toString()).append(" ");
	    }

	    // Remove trailing space and print
	    if (sb.length() > 0) sb.setLength(sb.length() - 1);
	    System.out.println(sb);
	}
	
	public void throwing(Object... o) {
	    printAll(o);
	}

	public void finest(Object... o) {
	    printAll(o);
	}

	public void finer(Object... o) {
	    printAll(o);
	}

	public void fine(Object... o) {
	    printAll(o);
	}

	public void warning(Object... o) {
	    printAll(o);
	}
}
