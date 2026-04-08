package fr.obscurfight.client.auctions;

import lombok.Getter;

@Getter
public enum AuctionPacketAction {

	OPEN(0),
	SELL(1),
	BUY(2),
	COLLECT(3);

	private int id;

	AuctionPacketAction(int id) {
		this.id = id;
	}
	
	public static AuctionPacketAction getAuctionAction(int id) {
		for(AuctionPacketAction action : AuctionPacketAction.values()) {
			if(action.getId() == id) {
				return action;
			}
		}
		return null;
	}
}
