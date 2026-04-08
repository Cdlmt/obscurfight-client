package fr.obscurfight.client.auctions.actions;

import fr.obscurfight.client.auctions.AuctionItem;
import fr.obscurfight.client.auctions.AuctionManager;
import fr.obscurfight.client.guis.elements.actions.Action;
import fr.obscurfight.client.utils.Utils;

public class ActionBuyItem extends Action {

	private AuctionManager auctionManager = AuctionManager.getInstance();
	private AuctionItem item;
	
	public ActionBuyItem(AuctionItem item) {
		this.item = item;
	}
	
	@Override
	public void execute() {
		this.auctionManager.sendBuyPacket(item);
		Utils.closeCurrentScreen();
	}

}
