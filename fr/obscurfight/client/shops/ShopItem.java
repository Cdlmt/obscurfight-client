package fr.obscurfight.client.shops;

import fr.obscurfight.client.utils.IdentifiableItem;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.item.ItemStack;

@Getter @Setter
public class ShopItem extends IdentifiableItem {

	private String name;
	private double price, sellPrice;
	private boolean buyable, sellable;
	
	public ShopItem(String uniqueId, ItemStack item, double price, double sellPrice, boolean buyable, boolean sellable) {
		super(uniqueId, item);
		this.price = price;
		this.sellPrice = sellPrice;
		this.buyable = buyable;
		this.sellable = sellable;
	}
}
