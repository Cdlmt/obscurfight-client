package fr.obscurfight.client.auctions.actions;

import fr.obscurfight.client.auctions.AuctionItem;
import fr.obscurfight.client.auctions.GuiAuction;
import fr.obscurfight.client.guis.elements.actions.Action;

public class ActionSelectCurrentItem extends Action {

	private GuiAuction current;
	private AuctionItem item;
	
	public ActionSelectCurrentItem(GuiAuction current, AuctionItem item) {
		this.current = current;
		this.item = item;
	}
	
	@Override
	public void execute() {
		this.current.setCurrent(this.item);
		//this.current.clearOld("items");
		//this.current.clearOld("confirm");
		//this.current.clearOld("display");
		//this.current.clearOld("show");
		//this.current.clearOld("cancel");
	}
}
