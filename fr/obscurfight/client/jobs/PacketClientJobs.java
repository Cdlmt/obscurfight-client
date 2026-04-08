package fr.obscurfight.client.jobs;

import net.minecraft.client.Minecraft;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

import java.io.IOException;

public class PacketClientJobs implements Packet {

    public double nivproducteur;
    public double nivkiller;
    public double nivmineur;
    public double nivenchanteur;
    public double nivfarmeur;

    public int levelmax;

    @Override
    public void readPacketData(PacketBuffer buf) throws IOException {

        nivproducteur = buf.readDouble();
        nivkiller = buf.readDouble();
        nivmineur = buf.readDouble();
        nivenchanteur = buf.readDouble();
        nivfarmeur = buf.readDouble();
        levelmax = buf.readInt();

    }

    @Override
    public void writePacketData(PacketBuffer buf) throws IOException {

    }

    @Override
    public void processPacket(INetHandler handler) {
        GuiJobs.setInformations(nivproducteur, nivkiller, nivmineur, nivenchanteur, nivfarmeur, levelmax);
        Minecraft.getMinecraft().displayGuiScreen(new GuiJobs());
    }
}
