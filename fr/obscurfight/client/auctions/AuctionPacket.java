package fr.obscurfight.client.auctions;

import com.google.common.collect.Lists;
import fr.obscurfight.client.utils.PacketUtils;
import fr.obscurfight.client.utils.Utils;
import net.minecraft.item.ItemStack;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

import java.io.IOException;
import java.util.List;

public class AuctionPacket implements Packet {

	private AuctionManager auctionManager = AuctionManager.getInstance();
	private AuctionPacketAction action;
	private AuctionItem item;
	private double price;
	
	public AuctionPacket() {}
	
	public AuctionPacket(AuctionPacketAction action) {
		this.action = action;
	}
	
	public AuctionPacket(double price) {
		this.action = AuctionPacketAction.SELL;
		this.price = price;
	}
	
	public AuctionPacket(AuctionItem item) {
		this.action = AuctionPacketAction.BUY;
		this.item = item;
	}
	
	@Override
	public void readPacketData(PacketBuffer reader) throws IOException {
		int actionId = reader.readInt();
		AuctionPacketAction action = AuctionPacketAction.getAuctionAction(actionId);	
		if(action == AuctionPacketAction.SELL) {
			ItemStack item = reader.readItemStackFromBuffer();
			Utils.displayScreen(new GuiAuctionSell(item));
		} else {
			List<AuctionItem> items = Lists.newArrayList();
			int itemsCount = reader.readInt();
			for(int count = 0; count < itemsCount; count++) {
				String uniqueId = PacketUtils.readString(reader);
				ItemStack item = reader.readItemStackFromBuffer();
				String owner = PacketUtils.readString(reader);
				double price = reader.readDouble();
				long expirationMillis = reader.readLong();
				AuctionItem auctionItem = new AuctionItem(uniqueId, item, owner, price, expirationMillis);
				items.add(auctionItem);
			}
			double balance = reader.readDouble();
			this.auctionManager.updateInformations(items, balance);
			if(action == AuctionPacketAction.OPEN) {
				Utils.displayScreen(new GuiAuction());
			}
		}
	}

	@Override
	public void writePacketData(PacketBuffer writer) throws IOException {
		writer.writeInt(this.action.getId());
		if(this.action == AuctionPacketAction.SELL) {
			writer.writeDouble(this.price);
		} else if(this.action == AuctionPacketAction.BUY) {
			writer.writeString(this.item.getUniqueId());
		}
	}

	@Override
	public void processPacket(INetHandler listener) {}
}
