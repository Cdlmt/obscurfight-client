package fr.obscurfight.client.blocks.machines;

import fr.obscurfight.client.blocks.containers.ContainerSellMachine;
import fr.obscurfight.client.blocks.tileentities.TileEntitySellMachine;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.resources.I18n;
import net.minecraft.inventory.IInventory;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class GuiSellMachine extends GuiContainer {

    private static final ResourceLocation field_147088_v = new ResourceLocation("textures/gui/container/sell_machine.png");
    public static ContainerSellMachine container;
    private final IInventory playerInv;
    public TileEntitySellMachine sellMachine;

    public GuiSellMachine(IInventory inventory, TileEntitySellMachine sellMachine) {
        super(container = new ContainerSellMachine(inventory, sellMachine));
        this.sellMachine = sellMachine;
        this.playerInv = inventory;
    }

    protected void drawGuiContainerForegroundLayer(int p_146979_1_, int p_146979_2_) {
        String var3 = this.sellMachine.customName;
        this.fontRendererObj.drawString(var3, this.xSize / 2 - this.fontRendererObj.getStringWidth(var3) / 2, 6, 4210752);
        this.fontRendererObj.drawString(I18n.format("container.Sellinventory"), 8, this.ySize - 96 + 2, 4210752);
    }

    protected void drawGuiContainerBackgroundLayer(float p_146976_1_, int p_146976_2_, int p_146976_3_) {
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        mc.getTextureManager().bindTexture(field_147088_v);
        int var4 = (this.width - this.xSize) / 2;
        int var5 = (this.height - this.ySize) / 2;
        this.drawTexturedModalRect(var4, var5, 0, 0, this.xSize, this.ySize);
    }

}
