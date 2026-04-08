package fr.obscurfight.client.guis.button;

import fr.obscurfight.client.resources.Resource;
import fr.obscurfight.client.utils.Utils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.item.ItemStack;

public class GuiItemButton extends GuiButton {

    public ItemStack item;
    private final Resource resource;
    private final Resource hover;
    protected static RenderItem itemRender = Minecraft.getMinecraft().getRenderItem();
    private int itemPosX;
    private int itemPosY;
    private String text;
    private int ids;


    public GuiItemButton(int id, int x, int y, int widhtIn, int heightIn, String Text, ItemStack item, int itemPosX, int itemPosY, Resource resource, Resource hover) {
        super(id, x, y, widhtIn, heightIn, Text);
        this.item = item;
        this.itemPosX = itemPosX;
        this.itemPosY = itemPosY;
        this.text = Text;
        this.ids = id;
        this.resource = resource;
        this.hover = hover;
    }
    public void drawButton(Minecraft mc, int i1, int i2) {
        FontRenderer fr = mc.fontRendererObj;
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        boolean mouseDragged = i1 >= this.xPosition && i2 >= this.yPosition && i1 < this.xPosition + this.width && i2 < this.yPosition + this.height;
        int var5 = this.getHoverState(mouseDragged);
        GL11.glEnable(GL11.GL_BLEND);
        OpenGlHelper.glBlendFunc(770, 771, 1, 0);
        GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
        GL11.glDisable(GL11.GL_ALPHA_TEST);
        GL11.glEnable(GL11.GL_BLEND);
        if (mouseDragged) {
            Utils.displayIcon(this.hover, this.xPosition, this.yPosition, this.width, this.height);
        } else {
            Utils.displayIcon(this.resource, this.xPosition, this.yPosition, this.width, this.height);
        }

        /** On créee et place l'image **/
        RenderHelper.enableGUIStandardItemLighting();
        GL11.glEnable(GL12.GL_RESCALE_NORMAL);
        itemRender.zLevel = 100.0F;
        itemRender.renderItemIntoGUI(item, xPosition + (width / 2) - 8 + itemPosX, yPosition + 1 + itemPosY);
        RenderHelper.disableStandardItemLighting();

        GL11.glEnable(GL11.GL_BLEND);
        GL11.glEnable(GL11.GL_ALPHA_TEST);
        GL11.glEnable(GL11.GL_DEPTH_TEST);

        if (mouseDragged) {
            int var43 = i1 + 12;
            int var44 = i2 - 4;
            String var40;
            String var41 = null;
            int var31 = 0;
            int var33;
            switch (id) {
                case 999:
                    break;
                case 998:
                    break;
                default:

                    String[] args = text.split("\n");
                    var40 = args[0];
                    try {
                        var41 = args[1];
                        if (var40.length() > var41.length()) {
                            var31 = Math.max(fr.getStringWidth(var40), 0);
                        }
                        if (var40.length() <= var41.length()) {
                            var31 = Math.max(fr.getStringWidth(var41), 0);
                        }
                    } catch (Exception e) {
                        var31 = Math.max(fr.getStringWidth(var40), 0);
                    }
                    if (var41 == null) {
                        this.drawGradientRect(var43 - 3, var44 - 3, var43 + var31 + 3, var44 + 14, -1073741824, -1073741824);
                    } else {
                        this.drawGradientRect(var43 - 3, var44 - 3, var43 + var31 + 3, var44 + 12 + 12, -1073741824, -1073741824);
                    }
                    fr.drawSplitString(text, var43, var44 + 2, var31, -9416624);
            }


        }


    }

}
