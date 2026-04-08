package fr.obscurfight.client.auctions;

import fr.obscurfight.client.auctions.actions.ActionSellItem;
import fr.obscurfight.client.auctions.actions.ActionSetPrice;
import fr.obscurfight.client.guis.elements.ElementItem;
import fr.obscurfight.client.guis.elements.ElementTextBox;
import fr.obscurfight.client.guis.elements.actions.ActionCloseInterface;
import fr.obscurfight.client.guis.elements.buttons.ElementTexturedButton;
import fr.obscurfight.client.guis.screens.IGuiScreen;
import fr.obscurfight.client.guis.screens.Unsized;
import fr.obscurfight.client.resources.Resource;
import fr.obscurfight.client.utils.Utils;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.item.ItemStack;

@Getter
public class GuiAuctionSell extends IGuiScreen implements Unsized {

	private AuctionManager auctionManager = AuctionManager.getInstance();
	private ItemStack item;
	private @Setter double price;
	
	public GuiAuctionSell(ItemStack item) {
		this.item = item;
		this.price = 1.0D;
	}
	
	@Override
	public void initInterface() {
		ElementTexturedButton close = new ElementTexturedButton(new ActionCloseInterface(), Resource.BUTTON_CLOSE, this.getSplitWidth() + 102, this.getSplitHeight() - 75, 22, 24);
		close.setHoverResource(Resource.BUTTON_CLOSE_HOVER);
		this.addElement("close", close);
		
		ElementTexturedButton sell = new ElementTexturedButton(new ActionSellItem(this), Resource.BUTTON_SELL, this.getSplitWidth() - 50, this.getSplitHeight() + 55, 100, 28);
		sell.setHoverResource(Resource.BUTTON_SELL_HOVER);
		this.addElement(sell);

		ElementTextBox field = new ElementTextBox("Prix...", 32, false, this.getSplitWidth() - 65, this.getSplitHeight() + 23, 52, 12, new ActionSetPrice(this));
		field.setDigitOnly(true);
		this.addElement(field);
	}
	
	@Override
	public void updateInterface() {}

	@Override
	public void displayObjects() {
		this.displayDefaultBackground();
		Utils.displayIcon(Resource.BACKGROUND_AUCTION_SELL, this.getSplitWidth() - 135, this.getSplitHeight() - 165, 270, 280);

		/*String moneyValue = "&f" + this.price + "&b$";
		ElementText money = new ElementText(moneyValue, this.getSplitWidth() + 6 - (Utils.getStringWidth(moneyValue) / 2), this.getSplitHeight() + 50);
		money.setSize(TextSize.SMALL);
		money.display();*/

		ElementItem itemStand = new ElementItem(this.item, this.getSplitWidth() - 8, this.getSplitHeight() - 46);
		itemStand.display();
	}
}
