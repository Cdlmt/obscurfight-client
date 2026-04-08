package fr.obscurfight.client.auctions.actions;

import fr.obscurfight.client.auctions.AuctionManager;
import fr.obscurfight.client.guis.elements.actions.Action;

public class ActionRefresh extends Action {

	private AuctionManager auctionManager = AuctionManager.getInstance();
	
	@Override
	public void execute() {
		this.auctionManager.sendCollectPacket();
	}
}
