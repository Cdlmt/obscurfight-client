package fr.obscurfight.client.shops.actions;

import fr.obscurfight.client.guis.elements.actions.Action;
import fr.obscurfight.client.shops.Shop;
import fr.obscurfight.client.shops.ShopItem;
import fr.obscurfight.client.shops.ShopManager;
import fr.obscurfight.client.utils.Utils;

public class ActionSellAllItem extends Action {

	private ShopManager shopManager = ShopManager.getInstance();
	private Shop shop;
	private ShopItem item; 
	
	public ActionSellAllItem(Shop shop, ShopItem item) {
		this.shop = shop;
		this.item = item;
	}
	
	@Override
	public void execute() {
		if(this.item != null && this.shop != null) {
			this.shopManager.sendSellAllPacket(this.shop, this.item);
			Utils.closeCurrentScreen();
		}
	}
}
