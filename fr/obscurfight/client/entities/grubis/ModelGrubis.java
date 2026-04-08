package fr.obscurfight.client.entities.grubis;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelGrubis extends ModelBase {
    public ModelRenderer corps;
    public ModelRenderer jambe_gauche;
    public ModelRenderer jambe_droite;
    public ModelRenderer main_rubis;
    public ModelRenderer tete1;
    public ModelRenderer coup;
    public ModelRenderer tete2;
    public ModelRenderer bras_gauche;
    public ModelRenderer bras_droite;
    public ModelRenderer rubis1;
    public ModelRenderer rubis2;
    public ModelRenderer rubis3;
    public ModelRenderer rubis4;
    public ModelRenderer rubis5;
    public ModelRenderer rubis6;

    public ModelGrubis() {
        this.textureWidth = 64;
        this.textureHeight = 32;
        this.jambe_droite = new ModelRenderer(this, 24, 22);
        this.jambe_droite.setRotationPoint(-4.0F, 17.0F, 0.0F);
        this.jambe_droite.addBox(0.0F, 0.0F, 0.0F, 3, 7, 3, 0.0F);
        this.corps = new ModelRenderer(this, 0, 18);
        this.corps.setRotationPoint(-3.0F, 12.0F, -4.0F);
        this.corps.addBox(0.0F, 0.0F, 0.0F, 7, 9, 5, 0.0F);
        this.setRotateAngle(corps, 0.3862413634663451F, 0.0F, 0.0F);
        this.bras_gauche = new ModelRenderer(this, 36, 24);
        this.bras_gauche.setRotationPoint(4.0F, 11.5F, -1.0F);
        this.bras_gauche.addBox(0.0F, 0.0F, 0.0F, 2, 6, 2, 0.0F);
        this.setRotateAngle(bras_gauche, -0.7853981633974483F, 0.0F, 0.0F);
        this.bras_droite = new ModelRenderer(this, 36, 24);
        this.bras_droite.setRotationPoint(-5.0F, 11.5F, -1.0F);
        this.bras_droite.addBox(0.0F, 0.0F, 0.0F, 2, 6, 2, 0.0F);
        this.setRotateAngle(bras_droite, -0.7853981633974483F, 0.0F, 0.0F);
        this.rubis1 = new ModelRenderer(this, 0, 0);
        this.rubis1.setRotationPoint(2.2F, 24.5F, 0.0F);
        this.rubis1.addBox(-1.0F, -2.0F, -1.0F, 6, 2, 2, 0.0F);
        this.setRotateAngle(rubis1, 0.0F, -0.4461061568097506F, -1.040914365889418F);
        this.coup = new ModelRenderer(this, 50, 0);
        this.coup.setRotationPoint(-1.5F, 8.2F, -2.9F);
        this.coup.addBox(0.0F, 0.0F, 0.0F, 4, 4, 3, 0.0F);
        this.rubis4 = new ModelRenderer(this, 0, 0);
        this.rubis4.setRotationPoint(0.0F, 24.0F, 0.0F);
        this.rubis4.addBox(-1.0F, -5.0F, -0.9F, 2, 5, 2, 0.0F);
        this.setRotateAngle(rubis4, 0.22759093446006054F, 0.7285004297824331F, -0.136659280431156F);
        this.rubis3 = new ModelRenderer(this, 0, 0);
        this.rubis3.setRotationPoint(0.0F, 24.0F, 0.0F);
        this.rubis3.addBox(0.0F, -6.0F, 0.0F, 1, 6, 1, 0.0F);
        this.setRotateAngle(rubis3, -0.29740410453983374F, 0.0F, 0.0F);
        this.rubis5 = new ModelRenderer(this, 0, 0);
        this.rubis5.setRotationPoint(0.0F, 24.0F, 0.0F);
        this.rubis5.addBox(-1.0F, -1.0F, -1.0F, 3, 1, 4, 0.0F);
        this.setRotateAngle(rubis5, 0.0F, -1.2641419772194928F, 0.0F);
        this.rubis2 = new ModelRenderer(this, 0, 0);
        this.rubis2.setRotationPoint(-1.0F, 24.0F, 0.0F);
        this.rubis2.addBox(0.0F, -5.0F, 0.0F, 2, 5, 2, 0.0F);
        this.setRotateAngle(rubis2, -0.5576326960121882F, 0.0F, 0.0F);
        this.rubis6 = new ModelRenderer(this, 0, 0);
        this.rubis6.setRotationPoint(-1.0F, 22.9F, 0.0F);
        this.rubis6.addBox(-1.0F, -4.0F, 0.0F, 1, 4, 2, 0.0F);
        this.setRotateAngle(rubis6, 0.0F, 0.0F, -0.6319837221471467F);
        this.tete1 = new ModelRenderer(this, 30, 0);
        this.tete1.setRotationPoint(-2.0F, 5.7F, -4.0F);
        this.tete1.addBox(0.0F, 0.0F, 0.0F, 5, 5, 5, 0.0F);
        this.main_rubis = new ModelRenderer(this, 0, 19);
        this.main_rubis.setRotationPoint(0.6F, 2.4F, 22.2F);
        this.main_rubis.addBox(0.0F, 0.0F, 0.0F, 0, 0, 0, 0.0F);
        this.setRotateAngle(main_rubis, -1.0471975511965976F, 0.0F, 0.0F);
        this.tete2 = new ModelRenderer(this, 14, 2);
        this.tete2.setRotationPoint(-1.5F, 4.7F, -3.01F);
        this.tete2.addBox(0.0F, 0.0F, 0.0F, 4, 4, 4, 0.0F);
        this.jambe_gauche = new ModelRenderer(this, 24, 22);
        this.jambe_gauche.setRotationPoint(2.0F, 17.0F, 0.0F);
        this.jambe_gauche.addBox(0.0F, 0.0F, 0.0F, 3, 7, 3, 0.0F);
        this.main_rubis.addChild(this.rubis1);
        this.main_rubis.addChild(this.rubis4);
        this.main_rubis.addChild(this.rubis3);
        this.main_rubis.addChild(this.rubis5);
        this.main_rubis.addChild(this.rubis2);
        this.main_rubis.addChild(this.rubis6);
    }

    @Override
    public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        this.jambe_droite.render(f5);
        this.corps.render(f5);
        this.bras_gauche.render(f5);
        this.bras_droite.render(f5);
        this.coup.render(f5);
        this.tete1.render(f5);
        this.main_rubis.render(f5);
        this.tete2.render(f5);
        this.jambe_gauche.render(f5);

        float LLegX = MathHelper.cos(f * 0.6662F) * 0.8F * f1;
        float RLegX = MathHelper.cos(f * 0.6662F + 3.1415927F) * 0.8F * f1;

        //Jambes
        this.jambe_droite.rotateAngleX = MathHelper.cos((180F / (float) Math.PI)) * -0.6F * f1;
        this.jambe_gauche.rotateAngleX = MathHelper.cos((180F / (float) Math.PI)) * 0.6F * f1;

        //Reset de l'anim une fois faite
        this.jambe_droite.rotateAngleX = RLegX;
        this.jambe_gauche.rotateAngleX = LLegX;

        //Bras
        this.bras_droite.rotateAngleX = MathHelper.cos((180F / (float) Math.PI)) * -0.6F * f1;
        this.bras_gauche.rotateAngleX = MathHelper.cos((180F / (float) Math.PI)) * 0.6F * f1;

        //Reset de l'anim une fois faite
        this.bras_droite.rotateAngleX = RLegX;
        this.bras_gauche.rotateAngleX = LLegX;

    }

    /**
     * This is a helper function from Tabula to set the rotation of model parts
     */
    public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
        modelRenderer.rotateAngleX = x;
        modelRenderer.rotateAngleY = y;
        modelRenderer.rotateAngleZ = z;
    }
}
