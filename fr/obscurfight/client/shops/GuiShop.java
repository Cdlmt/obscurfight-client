package fr.obscurfight.client.shops;

import java.util.List;

import com.google.common.collect.Lists;

import fr.obscurfight.client.guis.elements.ElementItem;
import fr.obscurfight.client.guis.elements.actions.ActionCloseInterface;
import fr.obscurfight.client.guis.elements.actions.ActionLastPage;
import fr.obscurfight.client.guis.elements.actions.ActionNextPage;
import fr.obscurfight.client.guis.elements.buttons.ElementButtonQuantity;
import fr.obscurfight.client.guis.elements.buttons.ElementShopItem;
import fr.obscurfight.client.guis.elements.buttons.ElementTexturedButton;
import fr.obscurfight.client.guis.elements.texts.ElementText;
import fr.obscurfight.client.guis.elements.texts.TextSize;
import fr.obscurfight.client.guis.screens.Pagination;
import fr.obscurfight.client.guis.screens.Unsized;
import fr.obscurfight.client.resources.Resource;
import fr.obscurfight.client.shops.actions.*;
import fr.obscurfight.client.utils.Colors;
import fr.obscurfight.client.utils.Utils;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.item.ItemStack;

@Getter @Setter
public class GuiShop extends Pagination implements Unsized {

	private ShopManager shopManager = ShopManager.getInstance();
	private List<Shop> shops = this.shopManager.getShops();
	private Shop shop;
	private ShopItem current;
	private ElementButtonQuantity selector;
	private int quantity;
	
	@Override
	public void initInterface() {
		this.quantity = 1;
		
		this.initPagination("items", Lists.newArrayList(), 12);

		ElementTexturedButton close = new ElementTexturedButton(new ActionCloseInterface(), Resource.BUTTON_CLOSE, this.getSplitWidth() + 165, this.getSplitHeight() - 105, 22, 24);
		close.setHoverResource(Resource.BUTTON_CLOSE_HOVER);
		this.addElement("close", close);

		ElementTexturedButton back = new ElementTexturedButton(new ActionLastPage(this), Resource.BUTTON_LEFT, this.getSplitWidth() - 40, this.getSplitHeight() - 78, 20, 26);
		back.setHoverResource(Resource.BUTTON_LEFT_HOVER);
		this.addElement("page-back", back);

		ElementTexturedButton next = new ElementTexturedButton(new ActionNextPage(this), Resource.BUTTON_RIGHT, this.getSplitWidth() + 135, this.getSplitHeight() - 78, 20, 26);
		next.setHoverResource(Resource.BUTTON_RIGHT_HOVER);
		this.addElement("page-next", next);

		this.selector = new ElementButtonQuantity(null, "&c", this.getSplitWidth() - 23, this.getSplitHeight() + 99, 50, 10);
		this.selector.setAction(new ActionSelectQuantity(this, this.selector));
		this.addElement(this.selector);

		for(int count = 0; count < Math.min(this.shops.size(), 8); count++) {
			Shop current = this.shops.get(count);
			String name = current.getName();
			ShopCategories category = ShopCategories.getCategory(name);
			int heightModifier = this.getSplitHeight() - 80 + (count * 24);
			if(category != null) {
				ElementTexturedButton stand = new ElementTexturedButton(new ActionSelectShop(this, current), category.getResource(), this.getSplitWidth() - 180, heightModifier, 109, 26);
				stand.setHoverResource(category.getHoverResource());
				this.addElement("shop-" + count, stand);
			}
		}
	}
	
	@Override
	public void updateInterface() {
		this.clearOld("action");
		ElementTexturedButton buy = new ElementTexturedButton(new ActionBuyItem(this.shop, this.current, this.quantity), Resource.BUTTON_BUY, this.getSplitWidth() - 55, this.getSplitHeight() + 55, 115, 28);
		buy.setHoverResource(Resource.BUTTON_BUY_HOVER);
		this.addElement("action-buy", buy);
		
		ElementTexturedButton sell = new ElementTexturedButton(new ActionSellItem(this.shop, this.current, this.quantity), Resource.BUTTON_SELL, this.getSplitWidth() + 64, this.getSplitHeight() + 55, 115, 28);
		sell.setHoverResource(Resource.BUTTON_SELL_HOVER);
		this.addElement("action-sell", sell);
		
		ElementTexturedButton sellAll = new ElementTexturedButton(new ActionSellAllItem(this.shop, this.current), Resource.BUTTON_SELL_ALL, this.getSplitWidth() + 64, this.getSplitHeight() + 91, 115, 28);
		sellAll.setHoverResource(Resource.BUTTON_SELL_ALL_HOVER);
		this.addElement("action-all", sellAll);
	}
	
	@Override
	public void preDisplay() {
		if(this.shop != null) {
			List<ShopItem> items = this.shop.getItems();
			this.initPagination("items", items, 12);
		}	
	}
	
	@Override
	public void contentPage() {
		if(this.shop != null) {
			List<ShopItem> items = this.shop.getItems();
			if(items.isEmpty()) {
				return;
			}
			ShopItem item = items.get(this.getCurrentObject());
			int widthModifier = this.getSplitWidth() - 11 + (this.getCurrentData() * 28);
			int heightModifier = this.getSplitHeight() - 95;
			if(this.getCurrentData() > 4) {
				widthModifier = this.getSplitWidth() - 11 + ((this.getCurrentData() - 5) * 28);
				heightModifier = this.getSplitHeight() - 58;
			}
			int size = 24;
			ElementShopItem itemStand = new ElementShopItem(new ActionSelectItem(this, item), item, widthModifier, heightModifier, size, size);
			if(this.getCurrentData() == this.getMaximumData()) {
				itemStand.setSide(false);
			}
			this.addElement(this.getKey() + this.getCurrentObject(), itemStand);
		}
	}
	
	@Override
	public void displayObjects() {
		this.displayDefaultBackground();
		Utils.displayIcon(Colors.WHITE.getLightValue(), Resource.BACKGROUND_SHOP, this.getSplitWidth() - 200, this.getSplitHeight() - 200, 400, 340);
		
		this.displayPage();
		
		/*String pageTitle = "&7" + this.getPage() + "&8/&7" + this.getTotalPages();
		ElementText page = new ElementText(pageTitle, this.getSplitWidth() - 80 - (Utils.getStringWidth(pageTitle) / 2), this.getSplitHeight() + 77);
		page.display();*/
		
		if(this.shop != null) {
			List<ShopItem> items = this.shop.getItems();
			if(items.isEmpty()) {
				String informationsValue = "&7Il n'y à aucuns &fobjets &7dans &7cette &8Boutique &c" + this.shop.getName() + "&7!";
				List<String> lines = Utils.truncateText(informationsValue, 25);
				for(int count = 0; count < lines.size(); count++) {
					String line = "&e" + lines.get(count);
					int heightModifier = this.getSplitHeight() - 84 + (count * 10);
					ElementText information = new ElementText(line, this.getSplitWidth() + 60 - (Utils.getStringWidth(line) / 2), heightModifier);
					information.display();
				}
			}
		}
		
		if(this.current != null) {
			String buyableValue = "&cNon achet.";
			if (this.current.isBuyable()) {
				if (this.quantity == 1) {
					buyableValue = "&7" + this.current.getPrice() + "&c$&7/&cu";
				} else {
					buyableValue = "&7" + this.quantity * this.current.getPrice() + "&c$";
				}
			}
			ElementText buyable = new ElementText(buyableValue, this.getSplitWidth() + 3 - (Utils.getStringWidth(buyableValue) / 2), this.getSplitHeight() + 34);
			buyable.display();
			
			String sellableValue = "&cNon vend.";
			if (this.current.isSellable()) {
				if (this.quantity == 1) {
					sellableValue = "&7" + this.current.getSellPrice() + "&c$&7/&cu";
				} else {
					sellableValue = "&7" + this.quantity * this.current.getSellPrice() + "&c$";
				}
			}
			ElementText sellable = new ElementText(sellableValue, this.getSplitWidth() + 121 - (Utils.getStringWidth(sellableValue) / 2), this.getSplitHeight() + 34);
			sellable.display();
			
			ItemStack item = this.current.getItem();
			ElementItem stand = new ElementItem(item, this.getSplitWidth() + 51, this.getSplitHeight() - 13);
			stand.display();
			
		}
	}
}
