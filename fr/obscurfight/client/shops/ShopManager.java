package fr.obscurfight.client.shops;

import java.util.List;

import com.google.common.collect.Lists;

import fr.obscurfight.client.utils.PacketUtils;
import lombok.Getter;
import lombok.Setter;

@Getter
public class ShopManager {

	private static @Getter ShopManager instance;
	private List<Shop> shops;
	private double balance;
	
	public ShopManager() {
		instance = this;
		this.shops = Lists.newArrayList();
	}

	public void updateInformations(List<Shop> shops, double balance) {
		this.shops = shops;
		this.balance = balance;
	}

	public void sendBuyPacket(Shop shop, ShopItem item, int quantity) {
		ShopPacket packet = new ShopPacket(ShopPacketAction.BUY, shop, item, quantity);
		PacketUtils.sendPacket(packet);
	}
	
	public void sendSellPacket(Shop shop, ShopItem item, int quantity) {
		ShopPacket packet = new ShopPacket(ShopPacketAction.SELL, shop, item, quantity);
		PacketUtils.sendPacket(packet);
	}
	
	public void sendSellAllPacket(Shop shop, ShopItem item) {
		ShopPacket packet = new ShopPacket(ShopPacketAction.SELL_ALL, shop, item);
		PacketUtils.sendPacket(packet);
	}
}
