package fr.obscurfight.client.guis.elements.buttons;

import fr.obscurfight.client.guis.elements.Element;
import fr.obscurfight.client.guis.elements.ElementBlock;
import fr.obscurfight.client.guis.elements.actions.Action;
import fr.obscurfight.client.utils.Colors;
import fr.obscurfight.client.utils.Utils;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ElementButton extends Element {

	private Action action;
	private String title;
	private Colors color, secondColor; 
		
	public ElementButton(Action action, String title, int posX, int posY, int width, int height, Colors color) {
		super(posX, posY, width, height);
		this.action = action;
		this.title = title;
		this.color = color;
		this.secondColor = Colors.GRAY;
	}

	@Override
	public void display() {
		Colors buttonColor = !this.isActive() ? this.color : (this.isHovered() ? this.color : this.secondColor);	
		ElementBlock background = new ElementBlock(this.getPosX(), this.getPosY(), this.getWidth(), this.getHeight(), buttonColor, 1.0F);
		background.display();		
		this.modifiers();
	}
	
	public void modifiers() {
		Utils.displayString(this.title, this.getPosX() + 1 + (this.getWidth() - Utils.getStringWidth(Utils.color(this.title))) / 2, this.getPosY() + (this.getHeight() - 8) / 2);
	}
}