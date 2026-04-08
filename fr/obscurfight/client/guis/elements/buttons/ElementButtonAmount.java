package fr.obscurfight.client.guis.elements.buttons;

import java.util.List;

import com.google.common.collect.Lists;

import fr.obscurfight.client.guis.elements.actions.Action;
import fr.obscurfight.client.utils.Colors;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ElementButtonAmount extends ElementButton {

	private List<Double> amounts = Lists.newArrayList(300.0D, 500.0D, 1000.0D, 3000.0D, 5000.0D, 10000.0D);
	private int amountSelected;
	private double amount;
	private String prefix;
	
	public ElementButtonAmount(Action action, String title, int posX, int posY, int width, int height) {
		super(action, title, posX, posY, width, height, Colors.WHITE);
		this.prefix = title;
		this.updateQuantity();
	}
	
	public void updateQuantity() {
		this.amount = this.amounts.get(this.amountSelected);
		String finalTitle = this.prefix + "&7" + amount + "&6$";
		this.setTitle(finalTitle);
	}
	
	@Override
	public void display() {	
		this.modifiers();
	}
}
