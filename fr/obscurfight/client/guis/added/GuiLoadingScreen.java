package fr.obscurfight.client.guis.added;

import fr.obscurfight.client.guis.elements.ElementBlock;
import fr.obscurfight.client.guis.elements.texts.ElementText;
import fr.obscurfight.client.guis.elements.texts.TextSize;
import fr.obscurfight.client.guis.modified.GuiMainMenu;
import fr.obscurfight.client.guis.screens.Unsized;
import fr.obscurfight.client.resources.Resource;
import fr.obscurfight.client.utils.Colors;
import fr.obscurfight.client.utils.Utils;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.util.EnumChatFormatting;
import org.lwjgl.opengl.GL11;

import java.io.IOException;

public class GuiLoadingScreen extends GuiScreen implements Unsized {

    private int textPosition;
    private int loadingValue;
    private String currentInformation;

    @Override
    public void initGui() {
        super.initGui();
    }

    @Override
    public void updateScreen() {
        this.loadingValue += (int)2.5;
        if (this.loadingValue >= 100) {
            GuiLoadingScreen.mc.displayGuiScreen(new GuiConnecting(new GuiMainMenu(), GuiLoadingScreen.mc, "localhost", 25565));
            //GuiLoadingScreen.mc.displayGuiScreen(new GuiConnecting(this, GuiLoadingScreen.mc, "server.obscurfight.com", 20005));
        }
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        super.actionPerformed(button);
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        final int splitWidth = this.width / 2;
        final int infoWidth = splitWidth - 115;
        System.out.println("mwa" + this.height);
        System.out.println("mwaa" + this.width);
        this.drawDefaultBackground();
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        Utils.displayIcon(Resource.BACKGROUND, 0, 0, this.width, this.height);
        Gui.drawRect(0, 290, this.width, 150, -13421773);
        this.drawHorizontalLine(0, this.width, 289, -16777216);
        this.drawHorizontalLine(0, this.width, 150, -16777216);
        Utils.displayIcon(Resource.LOGO, this.width / 2 - 115, 50, 240, 140);
        //Utils.displayBlockRect(this.width / 2 - 100, this.height - 12, this.width / 2 - 100 + this.loadingValue * 2, this.height - 35, Colors.RED, true, 1.0f);
        ElementText text = new ElementText("§cConnexion à ObscurFight en cours...", infoWidth - 10, 180);
        text.setSize(TextSize.EXTANDED_DEFAULT);
        text.display();
        super.drawScreen(mouseX, mouseY, partialTicks);
    }
}
