package fr.obscurfight.client.auctions;

import fr.obscurfight.client.auctions.actions.*;
import fr.obscurfight.client.guis.elements.ElementBlock;
import fr.obscurfight.client.guis.elements.ElementItem;
import fr.obscurfight.client.guis.elements.ElementTextBox;
import fr.obscurfight.client.guis.elements.actions.ActionCloseInterface;
import fr.obscurfight.client.guis.elements.actions.ActionLastPage;
import fr.obscurfight.client.guis.elements.actions.ActionNextPage;
import fr.obscurfight.client.guis.elements.buttons.ElementAuctionItem;
import fr.obscurfight.client.guis.elements.buttons.ElementTexturedButton;
import fr.obscurfight.client.guis.elements.texts.ElementText;
import fr.obscurfight.client.guis.screens.Pagination;
import fr.obscurfight.client.guis.screens.Unsized;
import fr.obscurfight.client.resources.Resource;
import fr.obscurfight.client.utils.Colors;
import fr.obscurfight.client.utils.Utils;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.item.ItemStack;

import java.util.Collections;
import java.util.List;

@Getter @Setter
public class GuiAuction extends Pagination implements Unsized {
 
	private AuctionManager auctionManager = AuctionManager.getInstance();
	private List<AuctionItem> currentItems, items;
	private AuctionItem current;
	private ElementTextBox textBox;
	private AuctionFilter currentFilter;
	private boolean showOwnItem;
	private String searchValue;
	private long nextUpdateMillis;

    private ElementTexturedButton filter;
   
    @Override
    public void initInterface() {
        this.updateItems();
       
        this.initPagination("items", this.items, 15);

        ElementTexturedButton close = new ElementTexturedButton(new ActionCloseInterface(), Resource.BUTTON_CLOSE, this.getSplitWidth() + 165, this.getSplitHeight() - 105, 22, 24);
        close.setHoverResource(Resource.BUTTON_CLOSE_HOVER);
        this.addElement("close", close);
		
		ElementTexturedButton back = new ElementTexturedButton(new ActionLastPage(this), Resource.BUTTON_LEFT, this.getSplitWidth() + 70, this.getSplitHeight() + 106, 20, 26);
		back.setHoverResource(Resource.BUTTON_LEFT_HOVER);
		this.addElement("page-back", back);
		
		ElementTexturedButton next = new ElementTexturedButton(new ActionNextPage(this), Resource.BUTTON_RIGHT, this.getSplitWidth() + 140, this.getSplitHeight() + 106, 20, 26);
        next.setHoverResource(Resource.BUTTON_RIGHT_HOVER);
		this.addElement("page-next", next);
       
        this.textBox = new ElementTextBox("...", 25, false, this.getSplitWidth() - 60, this.getSplitHeight() + 117, 90, 12, new ActionSearchItem(this));
        this.addElement("search", this.textBox);
  
        this.resetInformations();
        this.resetTime();
    }
 
    @Override
    public void updateInterface() {}
   
    public void updateItems() {
        this.items = this.auctionManager.getItems();
    }
   
    public void resetTime() {
        this.nextUpdateMillis = System.currentTimeMillis() + AuctionUtils.UPDATE_INTERVAL;
    }

    public void preDisplay() {
        this.updateItems();
        List<AuctionItem> currentItems = this.items;
        if(this.showOwnItem) {
            currentItems = AuctionManager.getInstance().getPlayerItems();
        } else if(this.searchValue != null) {
            if(!this.searchValue.isEmpty()) {
                List<AuctionItem> searchItems = AuctionUtils.searchAuctionItems(this.searchValue);
                currentItems = searchItems;
            }
        }
        this.currentItems = currentItems;
        this.initPagination("items", currentItems, 15);
    }
           
    @Override
    public void contentPage() {
        if(currentItems == null || currentItems.isEmpty() || currentItems.size() <= this.getCurrentObject() || this.getCurrentObject() < 0) {
        	return;
        }
        if (this.currentFilter != null) {
            Collections.sort(currentItems, this.currentFilter.getComparator());
        }
		final AuctionItem item = currentItems.get(this.getCurrentObject());
		if (item != null) {
			int widthModifier = this.getSplitWidth() - 170;
			int heightModifier = this.getSplitHeight() - 74 + (this.getCurrentData() * 56);
			if (this.getCurrentData() >= 3) {
				widthModifier = this.getSplitWidth() - 100;
				heightModifier = this.getSplitHeight() - 74 + ((this.getCurrentData() - 3) * 56);
			}
			if(this.getCurrentData() >= 6) {
				widthModifier = this.getSplitWidth() - 28;
				heightModifier = this.getSplitHeight() - 74 + ((this.getCurrentData() - 6) * 56);
			}
            if(this.getCurrentData() >= 9) {
                widthModifier = this.getSplitWidth() + 45;
                heightModifier = this.getSplitHeight() - 74 + ((this.getCurrentData() - 9) * 56);
            }
            if(this.getCurrentData() >= 12) {
                widthModifier = this.getSplitWidth() + 119;
                heightModifier = this.getSplitHeight() - 74 + ((this.getCurrentData() - 12) * 56);
            }
			ElementAuctionItem tab = new ElementAuctionItem(new ActionSelectCurrentItem(this, item), item, widthModifier, heightModifier, 50, 50);
			if(this.getCurrentData() == this.getMaximumData()) {
				tab.setSide(false);
			}
			this.addElement(this.getKey() + this.getCurrentObject(), tab);
		} 
    }
   
    public void resetInformations() {
        this.current = null;
        this.currentFilter = null;
        this.showOwnItem = false;
        //this.displayPage();
        this.clearOld("confirm");
        this.clearOld("cancel");       
    }
   
    public void activeElements(boolean value) {
        this.setElementsStatus("close", value);
        this.setElementsStatus("items", value);
        this.setElementsStatus("search", value);
        this.setElementsStatus("filter", value);
        this.setElementsStatus("page", value);
    }
   
    @Override
    public void displayObjects() {
        this.displayDefaultBackground();
        Utils.displayIcon(Resource.BACKGROUND_AUCTION, this.getSplitWidth() - 200, this.getSplitHeight() - 200,  400, 340);

        this.displayPage();
       
        String pageTitle = "&7" + this.getPage() + "&8/&7" + this.getTotalPages();
        ElementText page = new ElementText(pageTitle, this.getSplitWidth() + 116 - (Utils.getStringWidth(pageTitle) / 2), this.getSplitHeight() + 114);
        page.display();
       
        String balanceValue = "&7" + (int) this.auctionManager.getBalance();
        ElementText balance = new ElementText(balanceValue, this.getSplitWidth() + 1 - (Utils.getStringWidth(balanceValue) / 2), this.getSplitHeight() - 100);
        balance.display();
       
        if(this.items.isEmpty()) {
            String informationsValue = "&7Il n'y a aucuns &fobjets &7dans l'&c&lHôtel des Ventes&f&7!";
            ElementText informations = new ElementText(informationsValue, this.getSplitWidth() + 6 - (Utils.getStringWidth(informationsValue) / 2), this.getSplitHeight() + 10);
            informations.display();
        }
        //Refresh item
        if (this.nextUpdateMillis - System.currentTimeMillis() <= 0L) {
        this.auctionManager.sendCollectPacket();
        this.resetTime();
        }
    }
       
    public void hoveredObjects() {
        if (this.current != null) {    
            this.displayDefaultBackground();
            this.activeElements(false);    
            Utils.displayIcon(Resource.BACKGROUND_AUCTION_BUY, this.getSplitWidth() - 135, this.getSplitHeight() - 165, 270, 280);

            this.clearOld("cancel");
            ElementTexturedButton cancel = new ElementTexturedButton(new ActionCancelBuy(this), Resource.BUTTON_CLOSE, this.getSplitWidth() + 102, this.getSplitHeight() - 75, 22, 24);
            cancel.setHoverResource(Resource.BUTTON_CLOSE_HOVER);
            cancel.setPriority(true);
            this.addElement("cancel", cancel);
               
            this.clearOld("confirm");
   
            Resource resource = Resource.BUTTON_BUY;
            Resource hoverResource = Resource.BUTTON_BUY_HOVER;
            if(this.current.isOwner()) {
                resource = Resource.BUTTON_RECOVER;
                hoverResource = Resource.BUTTON_RECOVER_HOVER;
            }
            ElementTexturedButton confirm = new ElementTexturedButton(new ActionBuyItem(this.current), resource, this.getSplitWidth() - 51, this.getSplitHeight() + 75, 100, 28);
            confirm.setHoverResource(hoverResource);
            confirm.setPriority(true);
            this.addElement("confirm", confirm);
 
            ItemStack item = this.current.getItem();
            ElementItem itemStand = new ElementItem(item, this.getSplitWidth() - 8, this.getSplitHeight() - 54);
            itemStand.display();   
           
            String sellerValue = Utils.ellipsis("&c" + this.current.getOwner(), 12);
            ElementText seller = new ElementText(sellerValue, this.getSplitWidth() + 1 - (Utils.getStringWidth(sellerValue) / 2), this.getSplitHeight() + 3);
            seller.display();
           
        	String priceValue = "&f" + this.current.getPrice() + "&c$";
            ElementText price = new ElementText(priceValue, this.getSplitWidth() + 1 - (Utils.getStringWidth(priceValue) / 2), this.getSplitHeight() + 50);
            price.display();
        }
    }
}