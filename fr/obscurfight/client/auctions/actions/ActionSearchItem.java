package fr.obscurfight.client.auctions.actions;

import fr.obscurfight.client.auctions.GuiAuction;
import fr.obscurfight.client.guis.elements.ElementTextBox.TextUpdate;

public class ActionSearchItem extends TextUpdate {

	private GuiAuction current;
	
	public ActionSearchItem(GuiAuction current) {
		this.current = current;
	}
	
	@Override
	public void onTextUpdate(String text) {
		this.current.setSearchValue(text);
	}
}
