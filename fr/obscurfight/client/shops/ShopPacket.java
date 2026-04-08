package fr.obscurfight.client.shops;

import java.io.IOException;
import java.util.List;

import com.google.common.collect.Lists;

import fr.obscurfight.client.utils.PacketUtils;
import fr.obscurfight.client.utils.Utils;
import lombok.Getter;
import net.minecraft.item.ItemStack;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

@Getter
public class ShopPacket implements Packet {

	private ShopManager shopManager = ShopManager.getInstance();
	private ShopPacketAction action;
	private Shop shop;
	private ShopItem item;
	private int quantity;
	
	public ShopPacket() {}

	public ShopPacket(ShopPacketAction action, Shop shop) {
		this.action = action;
		this.shop = shop;
	}
	
	public ShopPacket(ShopPacketAction action, Shop shop, ShopItem item, int quantity) {
		this.action = action;
		this.shop = shop;
		this.item = item;
		this.quantity = quantity;
	}
	
	public ShopPacket(ShopPacketAction action, Shop shop, ShopItem item) {
		this(action, shop, item, 1);
	}
	
	@Override
	public void readPacketData(PacketBuffer reader) throws IOException {
		ShopPacketAction action = ShopPacketAction.getActionById(reader.readInt());
		if(action == ShopPacketAction.OPEN) {	
			List<Shop> shops = Lists.newArrayList();
			int shopsCount = reader.readInt();
			for(int count = 0; count < shopsCount; count++) {
				String name = PacketUtils.readString(reader);
				List<ShopItem> items = Lists.newArrayList();
				int itemsCount = reader.readInt();
				for(int index = 0; index < itemsCount; index++) {
					String uniqueId = PacketUtils.readString(reader);
					ItemStack item = reader.readItemStackFromBuffer();
					double price = reader.readDouble();
					double sellPrice = reader.readDouble();
					boolean buyable = reader.readBoolean();
					boolean sellable = reader.readBoolean();
					ShopItem shopItem = new ShopItem(uniqueId, item, price, sellPrice, buyable, sellable);
					items.add(shopItem);
				}
				Shop shop = new Shop(name, items);
				shops.add(shop);
			}
			double balance = reader.readDouble();
			this.shopManager.updateInformations(shops, balance);
			Utils.displayScreen(new GuiShop());
		}
	}

	@Override
	public void writePacketData(PacketBuffer writer) throws IOException {
		writer.writeInt(action.getId());
		if(this.action != ShopPacketAction.OPEN) {
			writer.writeString(this.shop.getName());
			writer.writeString(this.item.getUniqueId());
			writer.writeInt(this.quantity);
		}
	}

	@Override
	public void processPacket(INetHandler listener) {}
}
