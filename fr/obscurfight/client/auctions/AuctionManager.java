package fr.obscurfight.client.auctions;

import com.google.common.collect.Lists;
import fr.obscurfight.client.utils.PacketUtils;
import lombok.Getter;

import java.util.List;

@Getter
public class AuctionManager {
	
	private static @Getter AuctionManager instance;
	private List<AuctionItem> items;
	private double balance;
	
	public AuctionManager() {
		this.instance = this;
		this.items = Lists.newArrayList();
		this.balance = 0.0D;
	}
	
	public void updateInformations(List<AuctionItem> items, double balance) {
		this.items = items;
		this.balance = balance;
	}
	
	public void sendCollectPacket() {
		AuctionPacket packet = new AuctionPacket(AuctionPacketAction.COLLECT);
		PacketUtils.sendPacket(packet);
	}
	
	public void sendSellPacket(double price) {
		AuctionPacket packet = new AuctionPacket(price);
		PacketUtils.sendPacket(packet);
	}
	
	public void sendBuyPacket(AuctionItem item) {
		AuctionPacket packet = new AuctionPacket(item);
		PacketUtils.sendPacket(packet);
	}
	
	public List<AuctionItem> getPlayerItems() {
		List<AuctionItem> result = Lists.newArrayList();
		for (AuctionItem item : this.items) {
			if (item.isOwner()) {
				result.add(item);
			}
		}
		return result;
	}
}
