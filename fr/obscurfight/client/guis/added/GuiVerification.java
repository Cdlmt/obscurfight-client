package fr.obscurfight.client.guis.added;

import com.google.common.base.Charsets;
import fr.obscurfight.client.guis.elements.texts.ElementText;
import fr.obscurfight.client.guis.elements.texts.TextSize;
import fr.obscurfight.client.guis.modified.GuiMainMenu;
import fr.obscurfight.client.guis.screens.Unsized;
import fr.obscurfight.client.resources.Resource;
import fr.obscurfight.client.utils.Utils;
import fr.obscurfight.client.utils.particle.ParticleEngine;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GuiVerification extends GuiScreen implements Unsized {

    private static final List<String> LINES = new ArrayList<>();

    public int alpha = 1;
    public boolean isUpping = true;
    private ParticleEngine particle;
    private float transparency;

    public void updateScreen() {
        Random random = new Random();
        try {
            int startX = random.nextInt(this.width);
            int startY = random.nextInt(this.height);
            int dispurseX = random.nextInt(this.width);
            int dispurseY = random.nextInt(this.height);

            if (dispurseX <= 0) {
                dispurseX = 1;
            }
            if (dispurseY <= 0) {
                dispurseY = 1;
            }

            this.particle.spawnParticle(startX, startY, dispurseX, dispurseY, 5.0F, 2.0F);
        } catch (Exception exception) {
            exception.printStackTrace();
        }
        this.particle.updateParticles();

        performOpacityChanges();
        checkOpacity();

        super.updateScreen();
    }

    protected void keyTyped(char p_73869_1_, int p_73869_2_) throws IOException {
        super.keyTyped(p_73869_1_, p_73869_2_);
        mc.displayGuiScreen(new GuiMainMenu());
    }

    public void initGui() {
        this.particle = new ParticleEngine(Resource.PARTICLE);

        try {
            ResourceLocation resourceLocation = new ResourceLocation("texts/obscurfight.txt");
            InputStream inputStream = mc.getResourceManager().getResource(resourceLocation).getInputStream();
            BufferedReader br = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8));
            String line;
            while ((line = br.readLine()) != null) {
                LINES.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public void performOpacityChanges() {
        if (this.isUpping) {
            this.alpha += 8;
        } else {
            this.alpha -= 8;
        }
    }
    
    public void checkOpacity() {
        if (this.alpha == 41) {
            this.isUpping = true;
        }
        if (this.alpha == 249) {
            this.isUpping = false;
        }
    }

    public void drawScreen(int par1, int par2, float par3) {
        GL11.glColor4f(transparency, transparency, transparency, transparency);
        Utils.displayIcon(Resource.BACKGROUND, 0, 0, this.width, this.height);
        Utils.displayIcon(Resource.LOGO, this.getSplitWidth() - 140, this.getSplitHeight() - 80, 280, 165);
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        GL11.glPushMatrix();
        GL11.glEnable(3042);
        OpenGlHelper.glBlendFunc(770, 771, 1, 0);
        mc.fontRendererObj.drawStringWithShadow("\u00A7e\u00A7lAppuyez sur une touche pour commencer à jouer...", this.width / 2 + 10 - mc.fontRendererObj.getStringWidth("\u00A7e\u00A7lAppuyez sur une touche pour commencer à jouer...") / 2, this.height - 150 / 2, 0xFFFFFF | this.alpha << 24);
        GL11.glDisable(3042);
        GL11.glPopMatrix();

        ElementText lines0 = new ElementText(LINES.get(0), this.width / 2 - 125, this.height / 2 - 40);
        lines0.setSize(TextSize.LARGE);
        lines0.display();
        ElementText lines1 = new ElementText(LINES.get(1), this.width / 2 - 260, this.height / 2 - 20);
        lines1.setSize(TextSize.DEFAULT);
        lines1.display();
        ElementText lines2 = new ElementText(LINES.get(2), this.width / 2 - 180, this.height / 2 + 30);
        lines2.setSize(TextSize.DEFAULT);
        lines2.display();
        ElementText lines3 = new ElementText(LINES.get(3), this.width / 2 - 65, this.height / 2 + 100);
        lines3.setSize(TextSize.EXTANDED_DEFAULT);
        lines3.display();

        super.drawScreen(par1, par2, par3);
    }

}
