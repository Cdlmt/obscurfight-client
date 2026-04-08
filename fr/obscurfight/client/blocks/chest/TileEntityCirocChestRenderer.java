package fr.obscurfight.client.blocks.chest;

import fr.obscurfight.client.blocks.tileentities.TileEntityCirocChest;
import net.minecraft.block.Block;
import net.minecraft.client.model.ModelChest;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class TileEntityCirocChestRenderer extends TileEntitySpecialRenderer<TileEntityCirocChest> {
    private static final ResourceLocation field_147504_g = new ResourceLocation("textures/entity/chest/ciroc_chest.png");
    private ModelChest field_147510_h = new ModelChest();

    public TileEntityCirocChestRenderer() {
    }

    public void renderTileEntityAt(TileEntityCirocChest p_147502_1_, double p_147502_2_, double p_147502_4_, double p_147502_6_, float p_147502_8_) {
        int var9;
        if (!p_147502_1_.hasWorldObj()) {
            var9 = 0;
        } else {
            Block var10 = p_147502_1_.getBlockType();
            var9 = p_147502_1_.getBlockMetadata();
        }

        if (p_147502_1_.adjacentChestZNeg == null && p_147502_1_.adjacentChestXNeg == null) {
            ModelChest var14 = this.field_147510_h;
            this.bindTexture(field_147504_g);
            GL11.glPushMatrix();
            GL11.glEnable(32826);
            GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
            GL11.glTranslatef((float)p_147502_2_, (float)p_147502_4_ + 1.0F, (float)p_147502_6_ + 1.0F);
            GL11.glScalef(1.0F, -1.0F, -1.0F);
            GL11.glTranslatef(0.5F, 0.5F, 0.5F);
            short var11 = 0;
            if (var9 == 2) {
                var11 = 180;
            }

            if (var9 == 3) {
                var11 = 0;
            }

            if (var9 == 4) {
                var11 = 90;
            }

            if (var9 == 5) {
                var11 = -90;
            }

            if (var9 == 2 && p_147502_1_.adjacentChestXPos != null) {
                GL11.glTranslatef(1.0F, 0.0F, 0.0F);
            }

            if (var9 == 5 && p_147502_1_.adjacentChestZPos != null) {
                GL11.glTranslatef(0.0F, 0.0F, -1.0F);
            }

            GL11.glRotatef((float)var11, 0.0F, 1.0F, 0.0F);
            GL11.glTranslatef(-0.5F, -0.5F, -0.5F);
            float var12 = p_147502_1_.prevLidAngle + (p_147502_1_.prevLidAngle - p_147502_1_.prevLidAngle) * p_147502_8_;
            float var13;
            if (p_147502_1_.adjacentChestZNeg != null) {
                var13 = p_147502_1_.adjacentChestZNeg.prevLidAngle + (p_147502_1_.adjacentChestZNeg.lidAngle - p_147502_1_.adjacentChestZNeg.prevLidAngle) * p_147502_8_;
                if (var13 > var12) {
                    var12 = var13;
                }
            }

            if (p_147502_1_.adjacentChestXNeg != null) {
                var13 = (float)p_147502_1_.adjacentChestXNeg.numPlayersUsing + (p_147502_1_.adjacentChestXNeg.prevLidAngle - (float)p_147502_1_.adjacentChestXNeg.numPlayersUsing) * p_147502_8_;
                if (var13 > var12) {
                    var12 = var13;
                }
            }

            var12 = 1.0F - var12;
            var12 = 1.0F - var12 * var12 * var12;
            var14.chestLid.rotateAngleX = -(var12 * 3.1415927F / 2.0F);
            var14.renderAll();
            GL11.glDisable(32826);
            GL11.glPopMatrix();
            GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        }

    }

    public void renderTileEntityAt(TileEntity p_147500_1_, double p_147500_2_, double p_147500_4_, double p_147500_6_, float p_147500_8_) {
        this.renderTileEntityAt((TileEntityCirocChest)p_147500_1_, p_147500_2_, p_147500_4_, p_147500_6_, p_147500_8_);
    }

    public void renderTileEntityAt(TileEntityCirocChest te, double x, double y, double z, float partialTicks, int destroyStage) {
        this.renderTileEntityAt(te, x, y, z, partialTicks);
    }
}
