package fr.obscurfight.client.auctions.actions;

import com.google.common.primitives.Doubles;
import fr.obscurfight.client.auctions.GuiAuctionSell;
import fr.obscurfight.client.guis.elements.ElementTextBox.TextUpdate;

public class ActionSetPrice extends TextUpdate {

	private GuiAuctionSell current;
	
	public ActionSetPrice(GuiAuctionSell current) {
		this.current = current;
	}
	
	@Override
	public void onTextUpdate(String text) {
		Double price = Doubles.tryParse(text);
		if (text == null || price == null || price <= 0) {
			text = "Prix invalide!";
			return;
		}
		this.current.setPrice(price);
	}
}
