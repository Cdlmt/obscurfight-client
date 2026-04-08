package fr.obscurfight.client.entities.astaroth;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;

public class ModelRenard extends ModelBase {
    public ModelRenderer renard;
    public ModelRenderer oreille_top_gauche;
    public ModelRenderer patte_avant_gauche;
    public ModelRenderer oreille_top_droite;
    public ModelRenderer cuisse_arriere_droite;
    public ModelRenderer cuisse_avant_droite;
    public ModelRenderer jambe_arriere_droite;
    public ModelRenderer Leg4B;
    public ModelRenderer tete;
    public ModelRenderer patte_avant_droite;
    public ModelRenderer jambe_avant_droite;
    public ModelRenderer patte_arriere_droite;
    public ModelRenderer museau2;
    public ModelRenderer queue2;
    public ModelRenderer queue3;
    public ModelRenderer corps;
    public ModelRenderer queue1;
    public ModelRenderer queue4;
    public ModelRenderer bouche;
    public ModelRenderer museau;
    public ModelRenderer oreille_gauche;
    public ModelRenderer Leg3B;
    public ModelRenderer cuisse_arrire_gauche;
    public ModelRenderer oreille_droite;
    public ModelRenderer jambe_avant_gauche;
    public ModelRenderer patte_arriere_gauche;
    public ModelRenderer cuisse_avant_gauche;
    public ModelRenderer jambe_arriere_gauche;

    public ModelRenard() {
        this.textureWidth = 128;
        this.textureHeight = 64;
        this.patte_avant_gauche = new ModelRenderer(this, 15, 52);
        this.patte_avant_gauche.setRotationPoint(3.0F, 12.5F, -5.5F);
        this.patte_avant_gauche.addBox(-0.51F, 9.5F, -2.5F, 3, 2, 3, 0.0F);
        this.patte_arriere_droite = new ModelRenderer(this, 15, 50);
        this.patte_arriere_droite.setRotationPoint(-3.0F, 12.5F, 7.0F);
        this.patte_arriere_droite.addBox(-2.51F, 9.5F, -3.0F, 3, 2, 3, 0.0F);
        this.patte_avant_droite = new ModelRenderer(this, 15, 50);
        this.patte_avant_droite.mirror = true;
        this.patte_avant_droite.setRotationPoint(-3.0F, 12.5F, -5.5F);
        this.patte_avant_droite.addBox(-2.51F, 9.5F, -2.5F, 3, 2, 3, 0.0F);
        this.cuisse_avant_gauche = new ModelRenderer(this, 6, 51);
        this.cuisse_avant_gauche.mirror = true;
        this.cuisse_avant_gauche.setRotationPoint(3.0F, 12.5F, -3.5F);
        this.cuisse_avant_gauche.addBox(0.0F, -4.0F, -2.5F, 2, 8, 4, 0.0F);
        this.oreille_top_gauche = new ModelRenderer(this, 14, 7);
        this.oreille_top_gauche.setRotationPoint(1.5F, -1.0F, -11.5F);
        this.oreille_top_gauche.addBox(0.0F, 0.0F, 0.0F, 1, 1, 1, 0.0F);
        this.jambe_avant_droite = new ModelRenderer(this, 28, 39);
        this.jambe_avant_droite.setRotationPoint(-3.0F, 12.5F, -5.5F);
        this.jambe_avant_droite.addBox(-2.0F, 3.2F, 0.5F, 2, 8, 2, 0.0F);
        this.setRotateAngle(jambe_avant_droite, -0.17453292519943295F, 0.0F, 0.0F);
        this.jambe_arriere_gauche = new ModelRenderer(this, 28, 39);
        this.jambe_arriere_gauche.mirror = true;
        this.jambe_arriere_gauche.setRotationPoint(3.0F, 12.5F, 7.0F);
        this.jambe_arriere_gauche.addBox(0.0F, 3.2F, 0.0F, 2, 8, 2, 0.0F);
        this.setRotateAngle(jambe_arriere_gauche, -0.17453292519943295F, 0.0F, 0.0F);
        this.tete = new ModelRenderer(this, 30, 0);
        this.tete.setRotationPoint(0.0F, 7.0F, -6.0F);
        this.tete.addBox(-4.0F, -3.0F, -6.0F, 8, 8, 6, 0.0F);
        this.jambe_arriere_droite = new ModelRenderer(this, 28, 39);
        this.jambe_arriere_droite.setRotationPoint(-3.0F, 12.5F, 7.0F);
        this.jambe_arriere_droite.addBox(-2.0F, 3.2F, 0.0F, 2, 8, 2, 0.0F);
        this.setRotateAngle(jambe_arriere_droite, -0.17453292519943295F, 0.0F, 0.0F);
        this.patte_arriere_gauche = new ModelRenderer(this, 15, 50);
        this.patte_arriere_gauche.setRotationPoint(3.0F, 12.5F, 7.0F);
        this.patte_arriere_gauche.addBox(-0.51F, 9.5F, -3.0F, 3, 2, 3, 0.0F);
        this.oreille_top_droite = new ModelRenderer(this, 14, 7);
        this.oreille_top_droite.setRotationPoint(-2.5F, -1.0F, -11.5F);
        this.oreille_top_droite.addBox(0.0F, 0.0F, 0.0F, 1, 1, 1, 0.0F);
        this.queue1 = new ModelRenderer(this, 82, 49);
        this.queue1.setRotationPoint(0.0F, 8.5F, 9.0F);
        this.queue1.addBox(-1.5F, 0.0F, -1.5F, 3, 4, 3, 0.0F);
        this.setRotateAngle(queue1, 2.373647782712288F, 0.0F, 0.0F);
        this.Leg3B = new ModelRenderer(this, 0, 53);
        this.Leg3B.setRotationPoint(3.0F, 12.5F, 7.0F);
        this.Leg3B.addBox(-0.1F, 1.9F, -1.8F, 2, 2, 5, 0.0F);
        this.setRotateAngle(Leg3B, -0.7330382858376184F, 0.0F, 0.0F);
        this.Leg4B = new ModelRenderer(this, 14, 55);
        this.Leg4B.setRotationPoint(-3.0F, 12.5F, 7.0F);
        this.Leg4B.addBox(-1.9F, 1.9F, -1.8F, 2, 2, 5, 0.0F);
        this.setRotateAngle(Leg4B, -0.7330382858376184F, 0.0F, 0.0F);
        this.queue4 = new ModelRenderer(this, 82, 56);
        this.queue4.setRotationPoint(0.0F, 4.4F, 4.0F);
        this.queue4.addBox(-1.5F, 9.8F, -3.6F, 3, 5, 3, 0.0F);
        this.setRotateAngle(queue4, 2.546260845734527F, 0.0F, 0.0F);
        this.renard = new ModelRenderer(this, 0, 0);
        this.renard.setRotationPoint(0.0F, -23.3F, 0.0F);
        this.renard.addBox(0.0F, 0.0F, 0.0F, 1, 1, 1, 0.0F);
        this.queue3 = new ModelRenderer(this, 11, 54);
        this.queue3.setRotationPoint(0.0F, 9.7F, 13.5F);
        this.queue3.addBox(-2.01F, 7.8F, -4.1F, 4, 6, 4, 0.0F);
        this.setRotateAngle(queue3, 3.4110714900977173F, 0.0F, 0.0F);
        this.corps = new ModelRenderer(this, 0, 40);
        this.corps.setRotationPoint(0.0F, 6.5F, 2.0F);
        this.corps.addBox(-3.0F, -8.0F, -9.0F, 6, 16, 8, 0.0F);
        this.setRotateAngle(corps, 1.5707963267948966F, 0.0F, 0.0F);
        this.cuisse_arriere_droite = new ModelRenderer(this, 0, 52);
        this.cuisse_arriere_droite.mirror = true;
        this.cuisse_arriere_droite.setRotationPoint(-3.0F, 12.5F, 7.0F);
        this.cuisse_arriere_droite.addBox(-2.0F, -3.8F, -3.5F, 2, 7, 5, 0.0F);
        this.setRotateAngle(cuisse_arriere_droite, -0.3665191429188092F, 0.0F, 0.0F);
        this.museau = new ModelRenderer(this, 44, 33);
        this.museau.setRotationPoint(-0.5F, 7.1F, -6.0F);
        this.museau.addBox(-1.5F, -1.8F, -12.4F, 4, 2, 7, 0.0F);
        this.setRotateAngle(museau, 0.2792526803190927F, 0.0F, 0.0F);
        this.queue2 = new ModelRenderer(this, 95, 45);
        this.queue2.setRotationPoint(0.0F, 9.0F, 11.1F);
        this.queue2.addBox(-1.99F, 3.0F, -1.0F, 4, 6, 4, 0.0F);
        this.setRotateAngle(queue2, 2.748020907265072F, 0.0F, 0.0F);
        this.cuisse_arrire_gauche = new ModelRenderer(this, -1, 52);
        this.cuisse_arrire_gauche.setRotationPoint(3.0F, 12.5F, 7.0F);
        this.cuisse_arrire_gauche.addBox(0.0F, -3.8F, -3.5F, 2, 7, 5, 0.0F);
        this.setRotateAngle(cuisse_arrire_gauche, -0.3665191429188092F, 0.0F, 0.0F);
        this.museau2 = new ModelRenderer(this, 0, 20);
        this.museau2.setRotationPoint(0.0F, 7.0F, -5.4F);
        this.museau2.addBox(-2.01F, 2.0F, -12.0F, 4, 2, 6, 0.0F);
        this.oreille_droite = new ModelRenderer(this, 13, 14);
        this.oreille_droite.setRotationPoint(0.0F, 7.0F, -10.0F);
        this.oreille_droite.addBox(-3.5F, -7.0F, -1.5F, 3, 5, 1, 0.0F);
        this.oreille_gauche = new ModelRenderer(this, 13, 14);
        this.oreille_gauche.mirror = true;
        this.oreille_gauche.setRotationPoint(0.0F, 7.0F, -10.0F);
        this.oreille_gauche.addBox(0.5F, -7.0F, -1.5F, 3, 5, 1, 0.0F);
        this.jambe_avant_gauche = new ModelRenderer(this, 28, 39);
        this.jambe_avant_gauche.mirror = true;
        this.jambe_avant_gauche.setRotationPoint(3.0F, 12.5F, -5.5F);
        this.jambe_avant_gauche.addBox(0.01F, 3.2F, 0.5F, 2, 8, 2, 0.0F);
        this.setRotateAngle(jambe_avant_gauche, -0.17453292519943295F, 0.0F, 0.0F);
        this.bouche = new ModelRenderer(this, 1, 30);
        this.bouche.setRotationPoint(0.0F, 5.4F, -5.5F);
        this.bouche.addBox(-2.0F, 4.0F, -11.5F, 4, 1, 5, 0.0F);
        this.setRotateAngle(bouche, 0.20682151636132803F, 0.0F, 0.0F);
        this.cuisse_avant_droite = new ModelRenderer(this, 7, 51);
        this.cuisse_avant_droite.setRotationPoint(-3.0F, 12.5F, -3.5F);
        this.cuisse_avant_droite.addBox(-2.01F, -4.0F, -2.5F, 2, 8, 4, 0.0F);
        this.renard.addChild(this.patte_avant_gauche);
        this.renard.addChild(this.patte_arriere_droite);
        this.renard.addChild(this.patte_avant_droite);
        this.renard.addChild(this.cuisse_avant_gauche);
        this.renard.addChild(this.oreille_top_gauche);
        this.renard.addChild(this.jambe_avant_droite);
        this.renard.addChild(this.jambe_arriere_gauche);
        this.renard.addChild(this.tete);
        this.renard.addChild(this.jambe_arriere_droite);
        this.renard.addChild(this.patte_arriere_gauche);
        this.renard.addChild(this.oreille_top_droite);
        this.renard.addChild(this.queue1);
        this.renard.addChild(this.Leg3B);
        this.renard.addChild(this.Leg4B);
        this.renard.addChild(this.queue4);
        this.renard.addChild(this.queue3);
        this.renard.addChild(this.corps);
        this.renard.addChild(this.cuisse_arriere_droite);
        this.renard.addChild(this.museau);
        this.renard.addChild(this.queue2);
        this.renard.addChild(this.cuisse_arrire_gauche);
        this.renard.addChild(this.museau2);
        this.renard.addChild(this.oreille_droite);
        this.renard.addChild(this.oreille_gauche);
        this.renard.addChild(this.jambe_avant_gauche);
        this.renard.addChild(this.bouche);
        this.renard.addChild(this.cuisse_avant_droite);
    }

    @Override
    public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        GL11.glPushMatrix();
        GL11.glTranslatef(this.renard.offsetX, this.renard.offsetY, this.renard.offsetZ);
        GL11.glTranslatef(this.renard.rotationPointX * f5, this.renard.rotationPointY * f5, this.renard.rotationPointZ * f5);
        GL11.glScaled(2.0D, 2.0D, 2.0D);
        GL11.glTranslatef(-this.renard.offsetX, -this.renard.offsetY, -this.renard.offsetZ);
        GL11.glTranslatef(-this.renard.rotationPointX * f5, -this.renard.rotationPointY * f5, -this.renard.rotationPointZ * f5);
        this.renard.render(f5);
        GL11.glPopMatrix();

        float LLegX = MathHelper.cos(f * 0.6662F) * 0.8F * f1;
        float RLegX = MathHelper.cos(f * 0.6662F + 3.1415927F) * 0.8F * f1;

        //Patte
        this.patte_arriere_droite.rotateAngleX = MathHelper.cos((180F / (float) Math.PI)) * -0.6F * f1;
        this.patte_arriere_gauche.rotateAngleX = MathHelper.cos((180F / (float) Math.PI)) * 0.6F * f1;
        this.patte_avant_droite.rotateAngleX = MathHelper.cos((180F / (float) Math.PI)) * 0.6F * f1;
        this.patte_avant_gauche.rotateAngleX = MathHelper.cos((180F / (float) Math.PI)) * -0.6F * f1;

        //Reset de l'anim une fois faite
        this.patte_arriere_droite.rotateAngleX = RLegX;
        this.patte_arriere_gauche.rotateAngleX = LLegX;
        this.patte_avant_droite.rotateAngleX = RLegX;
        this.patte_avant_gauche.rotateAngleX = LLegX;

        //Jambes
        this.jambe_arriere_droite.rotateAngleX = MathHelper.cos((180F / (float) Math.PI)) * -0.6F * f1;
        this.jambe_arriere_gauche.rotateAngleX = MathHelper.cos((180F / (float) Math.PI)) * 0.6F * f1;
        this.jambe_avant_droite.rotateAngleX = MathHelper.cos((180F / (float) Math.PI)) * 0.6F * f1;
        this.jambe_avant_gauche.rotateAngleX = MathHelper.cos((180F / (float) Math.PI)) * -0.6F * f1;

        //Reset de l'anim une fois faite
        this.jambe_arriere_droite.rotateAngleX = RLegX;
        this.jambe_arriere_gauche.rotateAngleX = LLegX;
        this.jambe_avant_droite.rotateAngleX = RLegX;
        this.jambe_avant_gauche.rotateAngleX = LLegX;

        //Cuisse
        this.cuisse_arriere_droite.rotateAngleX = MathHelper.cos((180F / (float) Math.PI)) * -0.6F * f1;
        this.cuisse_arrire_gauche.rotateAngleX = MathHelper.cos((180F / (float) Math.PI)) * 0.6F * f1;
        this.cuisse_avant_droite.rotateAngleX = MathHelper.cos((180F / (float) Math.PI)) * 0.6F * f1;
        this.cuisse_avant_gauche.rotateAngleX = MathHelper.cos((180F / (float) Math.PI)) * -0.6F * f1;

        //Reset de l'anim une fois faite
        this.cuisse_arriere_droite.rotateAngleX = RLegX;
        this.cuisse_arrire_gauche.rotateAngleX = LLegX;
        this.cuisse_avant_droite.rotateAngleX = RLegX;
        this.cuisse_avant_gauche.rotateAngleX = LLegX;

        //Reset de l'anim une fois faite
        this.museau.rotateAngleZ += 0.0F;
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
