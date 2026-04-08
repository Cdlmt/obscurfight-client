package fr.obscurfight.client.jobs;

import fr.obscurfight.client.guis.button.TexturedButton;
import fr.obscurfight.client.guis.screens.Unsized;
import fr.obscurfight.client.resources.Resource;
import fr.obscurfight.client.utils.Utils;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import org.lwjgl.opengl.GL11;

public class GuiJobs extends GuiScreen implements Unsized {

    private static GuiJobs instance;

    /*
    All Niv and Levels
     */

    public static double nivproducteur;
    public static double nivkiller;
    public static double nivmineur;
    public static double nivenchanteur;
    public static double nivfarmeur;

    public static int levelmax;


    public void initGui() {

        instance = this;

         this.buttonList.clear();
         this.buttonList.add(new TexturedButton(1, this.width / 2 + 135, this.height / 2 - 75, 15, 20, "", Resource.BUTTON_CLOSE, Resource.BUTTON_CLOSE_HOVER));
         this.buttonList.add(new TexturedButton(2, this.width / 2 - 111, this.height / 2 - 2, 63, 18, "", Resource.DETAIL, Resource.DETAIL_HOVER));
         this.buttonList.add(new TexturedButton(3, this.width / 2 - 24, this.height / 2 - 2, 63, 18, "", Resource.DETAIL, Resource.DETAIL_HOVER));
         this.buttonList.add(new TexturedButton(4, this.width / 2 + 64, this.height / 2 - 2, 63, 18, "", Resource.DETAIL, Resource.DETAIL_HOVER));
         this.buttonList.add(new TexturedButton(5, this.width / 2 - 65, this.height / 2 + 91, 63, 18, "", Resource.DETAIL, Resource.DETAIL_HOVER));
         this.buttonList.add(new TexturedButton(6, this.width / 2 + 18, this.height / 2 + 91, 63, 18, "", Resource.DETAIL, Resource.DETAIL_HOVER));

         /*
         Choisir un jobs
          */

        this.buttonList.add(new TexturedButton(7, this.width / 2 + 21, this.height / 2 + 27, 53, 55, "", Resource.PRODUCTEUR, Resource.PRODUCTEUR_HOVER));
        this.buttonList.add(new TexturedButton(8, this.width / 2 - 65, this.height / 2 + 27, 53, 55, "", Resource.KILLER, Resource.KILLER_HOVER));
        this.buttonList.add(new TexturedButton(9, this.width / 2 - 20, this.height / 2 - 64, 53, 55, "", Resource.FARMEUR, Resource.FARMEUR_HOVER));
        this.buttonList.add(new TexturedButton(10, this.width / 2 + 66, this.height / 2 - 64, 53, 55, "", Resource.ENCHANTEUR, Resource.ENCHANTEUR_HOVER));
        this.buttonList.add(new TexturedButton(11, this.width / 2 - 108, this.height / 2 - 64, 55, 55, "", Resource.MINEUR, Resource.MINEUR_HOVER));


    }

    public void actionPerformed(GuiButton button) {

        switch (button.id) {
            case 1:
                this.mc.displayGuiScreen((GuiScreen)null);
                this.mc.setIngameFocus();
                break;
            case 7:
                this.mc.thePlayer.sendChatMessage("/jobs Producteur");
                this.mc.displayGuiScreen((GuiScreen)null);
                this.mc.setIngameFocus();
                break;
            case 8:
                this.mc.thePlayer.sendChatMessage("/jobs Killer");
                this.mc.displayGuiScreen((GuiScreen)null);
                this.mc.setIngameFocus();
                break;
            case 9:
                this.mc.thePlayer.sendChatMessage("/jobs Farmeur");
                this.mc.displayGuiScreen((GuiScreen)null);
                this.mc.setIngameFocus();
                break;
            case 10:
                this.mc.thePlayer.sendChatMessage("/jobs Enchanteur");
                this.mc.displayGuiScreen((GuiScreen)null);
                this.mc.setIngameFocus();
                break;
            case 11:
                this.mc.thePlayer.sendChatMessage("/jobs Mineur");
                this.mc.displayGuiScreen((GuiScreen)null);
                this.mc.setIngameFocus();
                break;
        }

    }

    public void drawScreen(int p_73863_1_, int p_73863_2_, float p_73863_3_) {
        //GL11.glColor4f(Slider.opacitylvl, Slider.opacitylvl, Slider.opacitylvl, Slider.opacitylvl);
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        Utils.displayIcon(Resource.BACKGROUND_JOBS, (this.width/2) - 150, this.height / 2 - 165, 318, 315);

        /*
        Bar de progression du haut
         */

        Utils.displayIcon(Resource.LOADING_BAR, (this.width/2) - 108, this.height / 2 - 9, - 43 + 100 * nivfarmeur / levelmax, 6);
        Utils.displayIcon(Resource.LOADING_BAR, (this.width/2) - 21, this.height / 2 - 9, - 43 + 100 * nivfarmeur / levelmax, 6);
        Utils.displayIcon(Resource.LOADING_BAR, (this.width/2) + 67, this.height / 2 - 9, - 43 + 100 * nivfarmeur / levelmax, 6);

        /*
        Bar de progression du bas
         */
        Utils.displayIcon(Resource.LOADING_BAR, (this.width/2) - 62, this.height / 2 + 83, - 43 + 100 * nivfarmeur / levelmax, 6);
        Utils.displayIcon(Resource.LOADING_BAR, (this.width/2) + 21, this.height / 2 + 83, - 43 + 100 * nivfarmeur / levelmax, 6);

        super.drawScreen(p_73863_1_, p_73863_2_, p_73863_3_);
    }

    public static void setInformations(double nivproducteurs, double nivkillers, double nivmineurs, double nivenchanteurs ,double nivfarmeurs, int levelmaxs) {
        nivproducteur = nivproducteurs;
        nivkiller = nivkillers;
        nivmineur = nivmineurs;
        nivenchanteur = nivenchanteurs;
        nivfarmeur = nivfarmeurs;
        levelmax = levelmaxs;

    }

    public static GuiJobs getInstance() {
        return instance;
    }
}
