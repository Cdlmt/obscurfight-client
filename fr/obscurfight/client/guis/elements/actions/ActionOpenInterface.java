package fr.obscurfight.client.guis.elements.actions;

import fr.obscurfight.client.utils.Utils;
import net.minecraft.client.gui.GuiScreen;

public class ActionOpenInterface extends Action {

	private GuiScreen screen;
	
	public ActionOpenInterface(GuiScreen screen) {
		this.screen = screen;
	}
	 
	@Override
	public void execute() {
		Utils.displayScreen(this.screen);
	}
}
