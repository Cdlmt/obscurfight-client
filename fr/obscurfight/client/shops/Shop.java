package fr.obscurfight.client.shops;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.minecraft.item.ItemStack;

@Getter @AllArgsConstructor
public class Shop {

	private String name;
	private List<ShopItem> items;
}
