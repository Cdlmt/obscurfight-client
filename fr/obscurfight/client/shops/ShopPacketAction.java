package fr.obscurfight.client.shops;

import lombok.Getter;

@Getter
public enum ShopPacketAction {

	OPEN(0),
	BUY(1),
	SELL(2),
	SELL_ALL(3);
	
	private int id;
	
	ShopPacketAction(int id) {
		this.id = id;
	}
	
	public static ShopPacketAction getActionById(int id) {
		for(ShopPacketAction action : ShopPacketAction.values()) {
			if(action.getId() == id) {
				return action;
			}
		}
		return null;
	}
}
