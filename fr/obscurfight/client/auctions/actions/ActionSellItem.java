package fr.obscurfight.client.auctions.actions;

import fr.obscurfight.client.auctions.AuctionManager;
import fr.obscurfight.client.auctions.GuiAuctionSell;
import fr.obscurfight.client.guis.elements.actions.Action;
import fr.obscurfight.client.utils.Utils;

public class ActionSellItem extends Action {

	private AuctionManager auctionManager = AuctionManager.getInstance();
	private GuiAuctionSell current;
	
	public ActionSellItem(GuiAuctionSell current) {
		this.current = current;
	}
	
	@Override
	public void execute() {
		double price = this.current.getPrice();
		this.auctionManager.sendSellPacket(price);
		Utils.closeCurrentScreen();
	}
}
