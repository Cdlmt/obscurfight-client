package fr.obscurfight.client.shops.actions;

import fr.obscurfight.client.guis.elements.actions.Action;
import fr.obscurfight.client.shops.Shop;
import fr.obscurfight.client.shops.ShopItem;
import fr.obscurfight.client.shops.ShopManager;

public class ActionBuyItem extends Action {

	private ShopManager shopManager = ShopManager.getInstance();
	
	private Shop shop;
	private ShopItem item; 
	private int quantity;
	
	public ActionBuyItem(Shop shop, ShopItem item, int quantity) {
		this.shop = shop;
		this.item = item;
		this.quantity = quantity;
	}
	
	@Override
	public void execute() {
		if(this.item != null && this.shop != null) {
			this.shopManager.sendBuyPacket(this.shop, this.item, this.quantity);
			//Utils.closeCurrentScreen();
		}
	}
}
