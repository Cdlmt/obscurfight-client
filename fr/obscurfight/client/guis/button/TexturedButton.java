package fr.obscurfight.client.guis.button;

import fr.obscurfight.client.resources.Resource;
import fr.obscurfight.client.utils.Colors;
import fr.obscurfight.client.utils.Utils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import org.lwjgl.opengl.GL11;

public class TexturedButton extends GuiButton {
    private final Resource defaultTexture;
    private final Resource hoveredTexture;
    private Colors color;

    public TexturedButton(final int id, final int x, final int y, final int width, final int height, final String text, final Resource defaultTexture, final Resource hoveredTexture) {
        super(id, x, y, width, height, text);
        this.id = id;
        this.defaultTexture = defaultTexture;
        this.hoveredTexture = hoveredTexture;
        this.displayString = text;
        this.color = Colors.WHITE;
    }

    public TexturedButton setColor(final Colors color) {
        this.color = color;
        return this;
    }

    @Override
    public void drawButton(final Minecraft minecraft, final int mouseX, final int mouseY) {
        final FontRenderer font = minecraft.fontRendererObj;
        boolean hovered = mouseX >= this.xPosition && mouseY >= this.yPosition && mouseX < this.xPosition + this.width && mouseY < this.yPosition + this.height;
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glDisable(2929);
        GL11.glDisable(3008);
        GL11.glEnable(3042);
        this.mouseDragged(minecraft, mouseX, mouseY);
        if (hovered) {
            Utils.setGlColor(this.color.getLightValue());
            Utils.displayIcon(this.hoveredTexture, this.xPosition, this.yPosition, this.width, this.height);
        } else {
            Utils.setGlColor(this.color.getDarkValue());
            Utils.displayIcon(this.defaultTexture, this.xPosition, this.yPosition, this.width, this.height);
        }
        GL11.glEnable(3042);
        GL11.glEnable(3008);
        GL11.glEnable(2929);
        Utils.displayString(this.displayString, this.xPosition + this.width / 2 - font.getStringWidth(this.displayString) / 2, this.yPosition + (this.height - 8) / 2);
    }
}
