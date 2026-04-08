package fr.obscurfight.client.guis.elements.buttons;

import fr.obscurfight.client.guis.elements.ElementItem;
import fr.obscurfight.client.guis.elements.actions.Action;
import fr.obscurfight.client.resources.Resource;
import fr.obscurfight.client.shops.ShopItem;
import fr.obscurfight.client.utils.Colors;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ElementShopItem extends ElementTexturedButton {

	private ShopItem item;
	
	public ElementShopItem(Action action, ShopItem item, int posX, int posY, int width, int height) {
		super(action, Resource.SLOT, posX, posY, width, height);
		this.item = item;
		this.setSecondColor(Colors.WHITE);
	}

	@Override
	public void display() {	
		super.display();
	    //Items
		ElementItem item = new ElementItem(this.item.getItem(), this.getPosX() + 4, this.getPosY() + 4);
		item.setSide(this.isSide());
		item.display();
	}
}
