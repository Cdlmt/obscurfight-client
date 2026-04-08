package fr.obscurfight.client.shops.actions;

import fr.obscurfight.client.guis.elements.actions.Action;
import fr.obscurfight.client.shops.Shop;
import fr.obscurfight.client.shops.ShopItem;
import fr.obscurfight.client.shops.ShopManager;
import fr.obscurfight.client.utils.Utils;

public class ActionSellItem extends Action {

	private ShopManager shopManager = ShopManager.getInstance();
	
	private Shop shop;
	private ShopItem item; 
	private int quantity;
	
	public ActionSellItem(Shop shop, ShopItem item, int quantity) {
		this.shop = shop;
		this.item = item;
		this.quantity = quantity;
	}
	
	@Override
	public void execute() {
		if(this.item != null && this.shop != null) {
			this.shopManager.sendSellPacket(this.shop, this.item, this.quantity);
			Utils.closeCurrentScreen();
		}
	}
}
