package fr.obscurfight.client.guis.elements.actions;

import fr.obscurfight.client.guis.modified.GuiMainMenu;
import fr.obscurfight.client.utils.Utils;
import net.minecraft.client.multiplayer.WorldClient;

public class ActionDisconnect extends Action {

	@Override
	public void execute() {
		Utils.minecraft.theWorld.sendQuittingDisconnectingPacket();
		Utils.minecraft.loadWorld((WorldClient)null);
		Utils.minecraft.displayGuiScreen(new GuiMainMenu());
	}
}
