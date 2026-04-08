package fr.obscurfight.client.guis.elements.actions;

import fr.obscurfight.client.utils.Utils;

public class ActionCloseInterface extends Action {

	@Override
	public void execute() {
		Utils.closeCurrentScreen();
	}
}
