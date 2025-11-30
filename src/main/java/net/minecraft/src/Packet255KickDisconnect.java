package net.minecraft.src;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

public class Packet255KickDisconnect extends Packet {
	public String reason;

	public Packet255KickDisconnect() {
	}

	public Packet255KickDisconnect(String s) {
		this.reason = s;
	}

	public void readPacketData(DataInputStream datainputstream) throws IOException {
		this.reason = readString(datainputstream, 1000);
	}

	public void writePacketData(DataOutputStream dataoutputstream) throws IOException {
		writeString(this.reason, dataoutputstream);
	}

	public void processPacket(NetHandler nethandler) {
		nethandler.handleKickDisconnect(this);
	}

	public int getPacketSize() {
		return this.reason.length();
	}
}
