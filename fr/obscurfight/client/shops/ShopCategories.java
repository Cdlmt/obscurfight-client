package fr.obscurfight.client.shops;

import fr.obscurfight.client.resources.Resource;
import lombok.Getter;

@Getter
public enum ShopCategories {

    BLOCKS("Construction", Resource.CATEGORY_BLOCKS, Resource.CATEGORY_BLOCKS_HOVER),
    FARMING("Farming", Resource.CATEGORY_FARMING, Resource.CATEGORY_FARMING_HOVER),
    GRADES("Grades", Resource.CATEGORY_GRADES, Resource.CATEGORY_GRADES_HOVER),
    KITS("Kits", Resource.CATEGORY_KITS, Resource.CATEGORY_KITS_HOVER),
    ALCHEMY("Ingredients", Resource.CATEGORY_ALCHEMY, Resource.CATEGORY_ALCHEMY_HOVER),
    ORES("Minerais", Resource.CATEGORY_ORES, Resource.CATEGORY_ORES_HOVER),
    FOOD("Nourriture", Resource.CATEGORY_FOOD, Resource.CATEGORY_FOOD_HOVER),
    UTILITY("Utilitaire", Resource.CATEGORY_UTILITY, Resource.CATEGORY_UTILITY_HOVER);

    private String alias;
    private Resource resource, hoverResource;

    ShopCategories(String alias, Resource resource, Resource hoverResource) {
        this.alias = alias;
        this.resource = resource;
        this.hoverResource = hoverResource;
    }

    public static ShopCategories getCategory(String name) {
        for (ShopCategories category : ShopCategories.values()) {
            if (category.name().equalsIgnoreCase(name) || category.getAlias().equalsIgnoreCase(name)) {
                return category;
            }
        }
        return BLOCKS;
    }
}
