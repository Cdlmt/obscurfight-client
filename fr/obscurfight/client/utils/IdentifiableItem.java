package fr.obscurfight.client.utils;

import lombok.Getter;
import lombok.Setter;
import net.minecraft.item.ItemStack;

@Getter @Setter
public class IdentifiableItem {

	private String uniqueId;
	private ItemStack item;
	
	public IdentifiableItem(String uniqueId, ItemStack item) {
		this.uniqueId = uniqueId;
		this.item = item;
	}
}
