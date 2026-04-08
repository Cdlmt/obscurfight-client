package fr.obscurfight.client.resources;

import net.minecraft.util.ResourceLocation;

public enum Resource {

    LOGO("logo", ResourceType.GUI),
    MAIN_BUTTON("button", ResourceType.GUI),
    MAIN_BUTTON_HOVER("button_hover", ResourceType.GUI),
    BACKGROUND("bg", ResourceType.GUI),
    PARTICLE("particle", ResourceType.GUI),

    BUTTON("of_button", ResourceType.GUI),
    BUTTON_HOVER("of_button_hover", ResourceType.GUI),

    BUTTON_CLOSE("button_close", ResourceType.GUI),
    BUTTON_CLOSE_HOVER("button_close_hover", ResourceType.GUI),
    BUTTON_LEFT("button_left", ResourceType.GUI),
    BUTTON_LEFT_HOVER("button_left_hover", ResourceType.GUI),
    BUTTON_RIGHT("button_right", ResourceType.GUI),
    BUTTON_RIGHT_HOVER("button_right_hover", ResourceType.GUI),
    BUTTON_SELL("button_sell", ResourceType.GUI),
    BUTTON_SELL_HOVER("button_sell_hover", ResourceType.GUI),
    BUTTON_SELL_ALL("button_sell_all", ResourceType.GUI),
    BUTTON_SELL_ALL_HOVER("button_sell_all_hover", ResourceType.GUI),
    BUTTON_BUY("button_buy", ResourceType.GUI),
    BUTTON_BUY_HOVER("button_buy_hover", ResourceType.GUI),
    BUTTON_RECOVER("button_recover", ResourceType.GUI),
    BUTTON_RECOVER_HOVER("button_recover_hover", ResourceType.GUI),

    BUTTON_REFRESH("button_refresh", ResourceType.GUI),
    ITEM_STAND("item_stand", ResourceType.GUI),
    SLOT("slot", ResourceType.GUI),

    //Jobs

    BACKGROUND_JOBS("background_jobs", ResourceType.GUI),
    LOADING_BAR("bar_loading", ResourceType.GUI),

    DETAIL("detail", ResourceType.GUI),
    DETAIL_HOVER("detail_hover", ResourceType.GUI),

    PRODUCTEUR("producteur", ResourceType.GUI),
    KILLER("killer", ResourceType.GUI),
    FARMEUR("farmeur", ResourceType.GUI),
    ENCHANTEUR("enchanteur", ResourceType.GUI),
    MINEUR("mineur", ResourceType.GUI),

    PRODUCTEUR_HOVER("producteur_hover", ResourceType.GUI),
    KILLER_HOVER("killer_hover", ResourceType.GUI),
    FARMEUR_HOVER("farmeur_hover", ResourceType.GUI),
    ENCHANTEUR_HOVER("enchanteur_hover", ResourceType.GUI),
    MINEUR_HOVER("mineur_hover", ResourceType.GUI),

    //Auction
    BACKGROUND_AUCTION("background_auction", ResourceType.GUI),
    BACKGROUND_AUCTION_SELL("background_auction_sell", ResourceType.GUI),
    BACKGROUND_AUCTION_RECOVER("background_auction_recover", ResourceType.GUI),
    BACKGROUND_AUCTION_BUY("background_auction_buy", ResourceType.GUI),
    BUTTON_YOUR_ITEMS("button_your_items", ResourceType.GUI),
    BUTTON_MONEY("button_money", ResourceType.GUI),
    BUTTON_CREDITS("button_credits", ResourceType.GUI),

    //Shop
    BACKGROUND_SHOP("background_shop", ResourceType.GUI),
    BACKGROUND_SHOP_DETAILS("background_shop_details", ResourceType.GUI),
    SHOP_CATEGORY_STAND("shop_category_stand", ResourceType.GUI),

    CATEGORY_BLOCKS("category_blocks", ResourceType.GUI),
    CATEGORY_BLOCKS_HOVER("category_blocks_hover", ResourceType.GUI),
    CATEGORY_FARMING("category_farming", ResourceType.GUI),
    CATEGORY_FARMING_HOVER("category_farming_hover", ResourceType.GUI),
    CATEGORY_GRADES("category_grades", ResourceType.GUI),
    CATEGORY_GRADES_HOVER("category_grades_hover", ResourceType.GUI),
    CATEGORY_KITS("category_kits", ResourceType.GUI),
    CATEGORY_KITS_HOVER("category_kits_hover", ResourceType.GUI),
    CATEGORY_ALCHEMY("category_alchemy", ResourceType.GUI),
    CATEGORY_ALCHEMY_HOVER("category_alchemy_hover", ResourceType.GUI),
    CATEGORY_ORES("category_ores", ResourceType.GUI),
    CATEGORY_ORES_HOVER("category_ores_hover", ResourceType.GUI),
    CATEGORY_FOOD("category_food", ResourceType.GUI),
    CATEGORY_FOOD_HOVER("category_food_hover", ResourceType.GUI),
    CATEGORY_UTILITY("category_utility", ResourceType.GUI),
    CATEGORY_UTILITY_HOVER("category_utility_hover", ResourceType.GUI);

    private final String name;
    private final ResourceType type;
    private final ResourceLocation resource;

    Resource(String name, ResourceType type) {
        this.name = name;
        this.type = type;
        this.resource = this.addResource(name, type);
    }

    public ResourceLocation addResource(String name, ResourceType type) {
        return new ResourceLocation(type.getPath() + name + type.getFileExtension());
    }

    public String getName() {
        return name;
    }

    public ResourceType getType() {
        return type;
    }

    public ResourceLocation getResource() {
        return resource;
    }
}
