package fr.obscurfight.client.auctions.actions;

import fr.obscurfight.client.auctions.GuiAuction;
import fr.obscurfight.client.guis.elements.actions.Action;

public class ActionCancelBuy extends Action {

	private GuiAuction current;
	
	public ActionCancelBuy(GuiAuction current) {
		this.current = current;
	}

	@Override
	public void execute() {
		this.current.resetInformations();
		this.current.activeElements(true);		
	}
}
