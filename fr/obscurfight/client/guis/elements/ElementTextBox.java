package fr.obscurfight.client.guis.elements;

import lombok.Getter;
import lombok.Setter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiTextField;

@Getter
public class ElementTextBox extends Element {

	private int width, height;
	private GuiTextField textField;
	private @Setter TextUpdate onTextUpdate;
	private String defaultText;
	private @Setter boolean hideContent, digitOnly;

	public ElementTextBox(String defaultText, int posX, int posY, int width, int height, TextUpdate onTextUpdate) {
		this(defaultText, 120, false, posX, posY, width, height, onTextUpdate);
	}

	public ElementTextBox(String defaultText, int maxChar, boolean hideContent, int posX, int posY, int width,
			int height, TextUpdate onTextUpdate) {
		super(posX, posY, width, height);

		this.defaultText = defaultText;
		this.width = width;
		this.height = height;
		this.textField = new GuiTextField(0, Minecraft.getMinecraft().fontRendererObj, posX, posY, width, height);
		this.setDefaultText();
		this.textField.setMaxStringLength(maxChar);
		this.onTextUpdate = onTextUpdate;
	}

	public void setDefaultText() {
		this.textField.setText(defaultText);
		this.textField.setFocused(false);
		this.textField.setEnableBackgroundDrawing(false);
	}

	@Override
	public void display() {
		this.textField.drawTextBox();
	}

	public static abstract class TextUpdate {
		public abstract void onTextUpdate(String text);
	}

}
