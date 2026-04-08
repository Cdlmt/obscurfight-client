package fr.obscurfight.client.guis.modified;

import fr.obscurfight.client.guis.added.GuiLoadingScreen;
import fr.obscurfight.client.guis.button.TexturedButton;
import fr.obscurfight.client.guis.elements.ElementBlock;
import fr.obscurfight.client.guis.screens.Unsized;
import fr.obscurfight.client.resources.Resource;
import fr.obscurfight.client.utils.Colors;
import fr.obscurfight.client.utils.Utils;
import fr.obscurfight.client.utils.particle.ParticleEngine;
import net.minecraft.client.gui.*;
import net.minecraft.world.demo.DemoWorldServer;
import net.minecraft.world.storage.ISaveFormat;
import net.minecraft.world.storage.WorldInfo;
import org.lwjgl.opengl.GL11;

import java.io.IOException;
import java.util.Random;

public class GuiMainMenu extends GuiScreen implements Unsized
{
    private float transparency;
    private ParticleEngine particle;

    public void updateScreen() {

        Random random = new Random();
        try {
            int startX = random.nextInt(this.width);
            int startY = random.nextInt(this.height);
            int dispurseX = random.nextInt(this.width);
            if (dispurseX <= 0) {
                dispurseX = 1;
            }
            int dispurseY = random.nextInt(this.height);
            if (dispurseY <= 0) {
                dispurseY = 1;
            }
            this.particle.spawnParticle(startX, startY, dispurseX, dispurseY, 5.0F, 2.0F);
        } catch (Exception exception) {
            exception.printStackTrace();
        }
        this.particle.updateParticles();

        if (transparency < 0.8f) {
            transparency += 0.1f;
        }
        super.updateScreen();
    }

    public void initGui()
    {
        this.buttonList.clear();
        this.particle = new ParticleEngine(Resource.PARTICLE);
        int widthModifier = getSplitWidth() - 90;
        this.buttonList.add(new TexturedButton(0, widthModifier, getSplitHeight() + 40, 180, 30, "\u00A77Rejoindre \u00A78\u00A7lObscurFight", Resource.MAIN_BUTTON, Resource.MAIN_BUTTON_HOVER));
        this.buttonList.add(new TexturedButton(1, widthModifier, getSplitHeight() + 75, 180, 30, "\u00A77Jouer en solo", Resource.MAIN_BUTTON, Resource.MAIN_BUTTON_HOVER));
        this.buttonList.add(new TexturedButton(2, widthModifier, getSplitHeight() + 110, 180, 30, "\u00A77Options", Resource.MAIN_BUTTON, Resource.MAIN_BUTTON_HOVER));
        this.buttonList.add(new TexturedButton(3, widthModifier, getSplitHeight() + 145, 180, 30, "\u00A77\u00A7lFermer le jeu", Resource.MAIN_BUTTON, Resource.MAIN_BUTTON_HOVER));
    }



    /**
     * Called by the controls from the buttonList when activated. (Mouse pressed for buttons)
     */
    protected void actionPerformed(GuiButton button) throws IOException
    {
        if (button.id == 0)
        {
            this.mc.displayGuiScreen(new GuiLoadingScreen());
        }

        if (button.id == 5)
        {
            this.mc.displayGuiScreen(new GuiLanguage(this, this.mc.gameSettings, this.mc.getLanguageManager()));
        }

        if (button.id == 1)
        {
            this.mc.displayGuiScreen(new GuiSelectWorld(this));
        }

        if (button.id == 2)
        {
            this.mc.displayGuiScreen(new GuiOptions(this, this.mc.gameSettings));
        }


        if (button.id == 4)
        {
            this.mc.shutdown();
        }

        if (button.id == 11)
        {
            this.mc.launchIntegratedServer("Demo_World", "Demo_World", DemoWorldServer.demoWorldSettings);
        }

        if (button.id == 12)
        {
            ISaveFormat isaveformat = this.mc.getSaveLoader();
            WorldInfo worldinfo = isaveformat.getWorldInfo("Demo_World");

            if (worldinfo != null)
            {
                GuiYesNo guiyesno = GuiSelectWorld.func_152129_a(this, worldinfo.getWorldName(), 12);
                this.mc.displayGuiScreen(guiyesno);
            }
        }
    }

    public void drawScreen(int mouseX, int mouseY, float partialTicks)
    {
        //Draw le background
        GL11.glColor4f(transparency, transparency, transparency, transparency);
        Utils.displayIcon(Resource.BACKGROUND, 0, 0, this.width, this.height);

        //Particules
        GL11.glColor4f(transparency, transparency, transparency, transparency);
        this.particle.renderParticles();

        //DrawRect du centre
        GL11.glColor4f(transparency, transparency, transparency, transparency);
        Utils.displayBlockRect(getSplitWidth() - 95, 0, getSplitWidth() + 95, this.height, Colors.ROCK, false, 0.6F);
        ElementBlock background = new ElementBlock(getSplitWidth() - 95, 0, 190, this.height, Colors.ROCK, 0.6F, false);
        background.display();

        //Logo
        GL11.glColor4f(transparency, transparency, transparency, transparency);
        Utils.displayIcon(Resource.LOGO, getSplitWidth() - 100, getSplitHeight() - 80, 200, 120);

        super.drawScreen(mouseX, mouseY, partialTicks);
    }

}
