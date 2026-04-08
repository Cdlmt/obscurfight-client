package fr.obscurfight.client.auctions.actions;

import fr.obscurfight.client.auctions.AuctionFilter;
import fr.obscurfight.client.auctions.GuiAuction;
import fr.obscurfight.client.guis.elements.actions.Action;

public class ActionSelectFilter extends Action {

	private GuiAuction current;
	
	public ActionSelectFilter(GuiAuction current) {
		this.current = current;
	}
	
	@Override
	public void execute() {
		AuctionFilter filter = current.getCurrentFilter();
		AuctionFilter nextFilter = AuctionFilter.getNextFilter(filter);
		this.current.setCurrentFilter(nextFilter);
		this.current.displayPage();
	}
}
