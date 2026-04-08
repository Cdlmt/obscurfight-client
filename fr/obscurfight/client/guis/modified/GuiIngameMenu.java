package fr.obscurfight.client.guis.modified;

import fr.obscurfight.client.guis.button.TexturedButton;
import fr.obscurfight.client.guis.elements.ElementBlock;
import fr.obscurfight.client.guis.screens.Unsized;
import fr.obscurfight.client.resources.Resource;
import fr.obscurfight.client.utils.Colors;
import fr.obscurfight.client.utils.Utils;
import net.minecraft.client.gui.*;
import net.minecraft.client.gui.achievement.GuiAchievements;
import net.minecraft.client.gui.achievement.GuiStats;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.resources.I18n;
import net.minecraft.realms.RealmsBridge;
import org.lwjgl.opengl.GL11;

import java.io.IOException;

public class GuiIngameMenu extends GuiScreen implements Unsized
{
    private int field_146445_a;
    private int field_146444_f;
    private float transparency;

    public void initGui()
    {
        this.field_146445_a = 0;
        this.buttonList.clear();
        int widthModifier = 7;
        this.buttonList.add(new TexturedButton(0, widthModifier, getSplitHeight() + 75, 175, 25, "\u00A77\u00A7lOptions", Resource.MAIN_BUTTON, Resource.MAIN_BUTTON_HOVER));
        this.buttonList.add(new TexturedButton(1, widthModifier, getSplitHeight() + 110, 175, 25, "\u00A77Options \u00A78\u00A7lObscurFight", Resource.MAIN_BUTTON, Resource.MAIN_BUTTON_HOVER));
        this.buttonList.add(new TexturedButton(2, widthModifier, getSplitHeight() + 145, 175, 25, "\u00A77Retour au Jeu", Resource.MAIN_BUTTON, Resource.MAIN_BUTTON_HOVER));
        this.buttonList.add(new TexturedButton(3, widthModifier, getSplitHeight() + 180, 175, 25, "\u00A77\u00A7lRetour au Menu", Resource.MAIN_BUTTON, Resource.MAIN_BUTTON_HOVER));
    }

    protected void actionPerformed(GuiButton button) throws IOException
    {
        switch (button.id)
        {
            case 0:
                this.mc.displayGuiScreen(new GuiOptions(this, this.mc.gameSettings));
                break;

            case 1:
                break;
            case 2:
                this.mc.displayGuiScreen((GuiScreen)null);
                this.mc.setIngameFocus();
                break;
            case 3:
                button.enabled = false;
                this.mc.theWorld.sendQuittingDisconnectingPacket();
                this.mc.loadWorld((WorldClient)null);
                this.mc.displayGuiScreen(new GuiMainMenu());
                break;
        }
    }

    public void updateScreen()
    {
        if (transparency < 0.8f) {
            transparency += 0.1f;
        }

        super.updateScreen();
        ++this.field_146444_f;
    }

    public void drawScreen(int mouseX, int mouseY, float partialTicks)
    {
        ElementBlock background = new ElementBlock(0, 0, 200, this.height, Colors.BLACK, 0.8F, false);
        background.display();

        GL11.glColor4f(transparency, transparency, transparency, transparency);
        Utils.displayIcon(Resource.LOGO, -25, 10, 240, 140);

        super.drawScreen(mouseX, mouseY, partialTicks);
    }
}
