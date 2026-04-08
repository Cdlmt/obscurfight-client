package fr.obscurfight.client.shops.actions;

import fr.obscurfight.client.guis.elements.actions.Action;
import fr.obscurfight.client.shops.GuiShop;
import fr.obscurfight.client.shops.Shop;
import fr.obscurfight.client.shops.ShopManager;

public class ActionSelectShop extends Action {

	private ShopManager shopManager = ShopManager.getInstance();
	private GuiShop current;
	private Shop shop;
	
	public ActionSelectShop(GuiShop current, Shop shop) {
		this.current = current;
		this.shop = shop;
	}
	
	@Override
	public void execute() {
		this.current.setShop(this.shop);
		this.current.setCurrent(null);
		this.current.clearOld("items");
		//On reset la page quand on change de catégorie
		this.current.setPage(1);
	}
}
