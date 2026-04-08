package fr.obscurfight.client.auctions;

import fr.obscurfight.client.utils.IdentifiableItem;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;

@Getter @Setter
public class AuctionItem extends IdentifiableItem {

	private String owner;
	private double price;
	private long expirationMillis;

	public AuctionItem(String uniqueId, ItemStack item, String owner, double price, long expirationMillis) {
		super(uniqueId, item);
		this.owner = owner;
		this.price = price;
		this.expirationMillis = expirationMillis;
	}

	public boolean hasExpired() {
		return this.expirationMillis - System.currentTimeMillis() <= 0L;
	}

	public boolean isOwner() {
		return Minecraft.getMinecraft().thePlayer.getCommandSenderEntity().getName().equalsIgnoreCase(this.owner);
	}
}
