package fr.obscurfight.client.utils;

import java.io.IOException;

import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

public class PacketUtils {

	public static void sendPacket(Packet packet) {
		Utils.minecraft.thePlayer.sendQueue.addToSendQueue(packet);
	}
	
	public static String readString(PacketBuffer reader) throws IOException {
		return  reader.readStringFromBuffer(999999);
	}
}
