package fr.obscurfight.client.shops.actions;

import fr.obscurfight.client.guis.elements.actions.Action;
import fr.obscurfight.client.guis.elements.buttons.ElementButtonQuantity;
import fr.obscurfight.client.shops.GuiShop;

public class ActionSelectQuantity extends Action {

	private GuiShop current;
	private ElementButtonQuantity button;

	public ActionSelectQuantity(GuiShop current, ElementButtonQuantity button) {
		this.current = current;
		this.button = button;
	}
	
	@Override
	public void execute() {		
		if(this.button.getAmountSelected() >= 9) {
			this.button.setAmountSelected(0);
		} else {
			this.button.setAmountSelected(this.button.getAmountSelected() + 1);
		}
		this.button.updateQuantity();
		this.current.setQuantity(this.button.getQuantity());
	}
}
