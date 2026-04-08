 package fr.obscurfight.client.auctions.actions;

import fr.obscurfight.client.auctions.GuiAuction;
import fr.obscurfight.client.guis.elements.actions.Action;

public class ActionShowYourItems extends Action {

	private GuiAuction current;
	
	public ActionShowYourItems(GuiAuction current) {
		this.current = current;
	}
	
	@Override
	public void execute() {
		boolean status = !this.current.isShowOwnItem();
		this.current.setShowOwnItem(status);
	}
}
