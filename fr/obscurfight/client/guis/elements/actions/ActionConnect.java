package fr.obscurfight.client.guis.elements.actions;

import fr.obscurfight.client.utils.Utils;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.client.multiplayer.ServerData;

public class ActionConnect extends Action {

	private GuiScreen screen;
	private ServerData data;
	
	public ActionConnect(GuiScreen screen, ServerData data) {
		this.screen = screen;
		this.data = data;
	}
	
	public ActionConnect(GuiScreen screen, String adress, int port) {
		this(screen, new ServerData("Server", adress + ":" + port, true));
	}
	
	@Override
	public void execute() {
		Utils.displayScreen(new GuiConnecting(this.screen, Utils.minecraft, this.data));
	}

}
