package fr.obscurfight.client.shops.actions;

import fr.obscurfight.client.guis.elements.actions.Action;
import fr.obscurfight.client.shops.GuiShop;
import fr.obscurfight.client.shops.ShopItem;
import fr.obscurfight.client.shops.ShopManager;

public class ActionSelectItem extends Action {

	private ShopManager shopManager = ShopManager.getInstance();
	private GuiShop current;
	private ShopItem item;
	
	public ActionSelectItem(GuiShop current, ShopItem item) {
		this.current = current;
		this.item = item;
	}
	
	@Override
	public void execute() {
		this.current.setCurrent(this.item);
	}
}
