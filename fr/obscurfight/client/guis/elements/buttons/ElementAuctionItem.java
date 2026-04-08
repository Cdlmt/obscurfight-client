package fr.obscurfight.client.guis.elements.buttons;

import fr.obscurfight.client.auctions.AuctionItem;
import fr.obscurfight.client.guis.elements.ElementItem;
import fr.obscurfight.client.guis.elements.actions.Action;
import fr.obscurfight.client.guis.elements.texts.ElementText;
import fr.obscurfight.client.guis.elements.texts.TextSize;
import fr.obscurfight.client.resources.Resource;
import fr.obscurfight.client.utils.Colors;
import fr.obscurfight.client.utils.DurationFormatter;
import fr.obscurfight.client.utils.Utils;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ElementAuctionItem extends ElementTexturedButton {

	private AuctionItem item;
	private ElementItem stand;
	private String priceValue;

	public ElementAuctionItem(Action action, AuctionItem item, int posX, int posY, int width, int height) {
		super(action, Resource.ITEM_STAND, posX, posY, width, height);
		this.item = item;
		this.setSecondColor(Colors.WHITE);
		String separator = "&7&m------------------------";
		this.priceValue = "&f" + item.getPrice() + "&c$";
		this.addLines(separator,
				"&cPrix&7: &f" + priceValue,
				"&cVendeur&7: " + this.item.getOwner(),
				"&cExpiration&7: &4" + DurationFormatter.getRemaining(this.item.getExpirationMillis() - System.currentTimeMillis(), false),
				separator);
		this.stand = new ElementItem(this.item.getItem(), this.getPosX() + 17, this.getPosY() + 7);
	}

	@Override
	public void display() {
		super.display();
		//Items
		this.stand.setSide(this.isSide());
		this.stand.display();
	}

	public void modifiers() {
		if(this.stand.isHovered()) {
			this.setCancel(true);
		}
		//Title
		/*String nameValue = Utils.ellipsis("&7" + this.item.getItem().getDisplayName(), 12);
		ElementText name = new ElementText(nameValue, this.getPosX() + 35, this.getPosY() + 8);
		name.setSize(TextSize.SMALL);
		name.display(); */
		String priceFormat = Utils.ellipsis(this.priceValue, 14);
		ElementText price = new ElementText(priceFormat, this.getPosX() + 28 - (Utils.getStringWidth(priceFormat) / 2), this.getPosY() + 39);
		price.setSize(TextSize.SMALL);
		price.display();
	}
}
