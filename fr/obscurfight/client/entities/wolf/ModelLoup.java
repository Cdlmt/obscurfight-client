package fr.obscurfight.client.entities.wolf;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelLoup extends ModelBase {
    public ModelRenderer jambe_arriere_gauche;
    public ModelRenderer cuisse_devant_gauche;
    public ModelRenderer jambe_avant_gauche;
    public ModelRenderer cuisse_arriere_gauche;
    public ModelRenderer oreille1;
    public ModelRenderer bouche;
    public ModelRenderer coup;
    public ModelRenderer corps;
    public ModelRenderer museau;
    public ModelRenderer patte_arrire_droite;
    public ModelRenderer jambe_avant_droite;
    public ModelRenderer patte_avant_droite;
    public ModelRenderer tete;
    public ModelRenderer jambe_arriere_droite;
    public ModelRenderer cuisse_avant_droite;
    public ModelRenderer cuisse_arriere_droite;
    public ModelRenderer patte_avant_gauche;
    public ModelRenderer queue1;
    public ModelRenderer oreille2;
    public ModelRenderer patte_arriere_gauche;
    public ModelRenderer queue2;

    public ModelLoup() {
        this.textureWidth = 128;
        this.textureHeight = 64;
        this.queue1 = new ModelRenderer(this, 35, 29);
        this.queue1.setRotationPoint(-1.5F, 11.5F, 13.5F);
        this.queue1.addBox(0.0F, 0.0F, 0.0F, 3, 6, 3, 0.0F);
        this.setRotateAngle(queue1, -2.284461457935378F, 0.0F, 0.0F);
        this.oreille2 = new ModelRenderer(this, 22, 0);
        this.oreille2.setRotationPoint(0.5F, 8.0F, -10.0F);
        this.oreille2.addBox(-3.5F, -7.0F, -1.5F, 3, 3, 1, 0.0F);
        this.setRotateAngle(oreille2, 0.0F, 0.0F, -0.17453292519943295F);
        this.patte_arriere_gauche = new ModelRenderer(this, 60, 55);
        this.patte_arriere_gauche.setRotationPoint(0.0F, 0.0F, 0.4F);
        this.patte_arriere_gauche.addBox(-0.51F, 9.5F, -3.0F, 3, 2, 3, 0.0F);
        this.setRotateAngle(patte_arriere_gauche, 0.136659280431156F, 0.0F, 0.0F);
        this.oreille1 = new ModelRenderer(this, 21, 5);
        this.oreille1.setRotationPoint(-0.5F, 8.0F, -10.0F);
        this.oreille1.addBox(0.5F, -7.0F, -1.5F, 3, 3, 1, 0.0F);
        this.setRotateAngle(oreille1, 0.0F, 0.0F, 0.17453292519943295F);
        this.bouche = new ModelRenderer(this, 1, 12);
        this.bouche.setRotationPoint(0.0F, 5.0F, -10.0F);
        this.bouche.addBox(-2.0F, 4.0F, -11.5F, 4, 1, 6, 0.0F);
        this.patte_avant_droite = new ModelRenderer(this, 60, 55);
        this.patte_avant_droite.setRotationPoint(-4.0F, 12.5F, -5.5F);
        this.patte_avant_droite.addBox(-2.51F, 9.5F, -2.5F, 3, 2, 3, 0.0F);
        this.cuisse_devant_gauche = new ModelRenderer(this, 75, 50);
        this.cuisse_devant_gauche.setRotationPoint(4.0F, 12.5F, -5.5F);
        this.cuisse_devant_gauche.addBox(0.01F, -4.0F, -2.5F, 2, 8, 4, 0.0F);
        this.setRotateAngle(cuisse_devant_gauche, 0.2617993877991494F, 0.0F, 0.0F);
        this.museau = new ModelRenderer(this, 0, 2);
        this.museau.setRotationPoint(0.0F, 5.0F, -10.0F);
        this.museau.addBox(-2.0F, 2.0F, -12.0F, 4, 2, 6, 0.0F);
        this.patte_avant_gauche = new ModelRenderer(this, 60, 55);
        this.patte_avant_gauche.setRotationPoint(4.0F, 12.5F, -5.5F);
        this.patte_avant_gauche.addBox(-0.51F, 9.5F, -2.5F, 3, 2, 3, 0.0F);
        this.cuisse_arriere_droite = new ModelRenderer(this, 75, 37);
        this.cuisse_arriere_droite.setRotationPoint(-3.0F, 12.8F, 7.0F);
        this.cuisse_arriere_droite.addBox(-2.0F, -3.8F, -3.5F, 2, 7, 5, 0.0F);
        this.setRotateAngle(cuisse_arriere_droite, -0.3665191429188092F, 0.0F, 0.0F);
        this.patte_arrire_droite = new ModelRenderer(this, 60, 55);
        this.patte_arrire_droite.setRotationPoint(-3.0F, 12.5F, 5.7F);
        this.patte_arrire_droite.addBox(-2.51F, 9.5F, -3.0F, 3, 2, 3, 0.0F);
        this.queue2 = new ModelRenderer(this, 35, 40);
        this.queue2.setRotationPoint(0.0F, -5.8F, 4.0F);
        this.queue2.addBox(0.0F, 0.0F, 0.0F, 3, 7, 3, 0.0F);
        this.setRotateAngle(queue2, -0.5918411493512771F, 0.0F, 0.0F);
        this.jambe_avant_gauche = new ModelRenderer(this, 60, 40);
        this.jambe_avant_gauche.mirror = true;
        this.jambe_avant_gauche.setRotationPoint(4.0F, 12.5F, -5.5F);
        this.jambe_avant_gauche.addBox(0.0F, 3.2F, 0.5F, 2, 8, 2, -0.0F);
        this.setRotateAngle(jambe_avant_gauche, -0.17453292519943295F, 0.0F, 0.0F);
        this.corps = new ModelRenderer(this, 0, 39);
        this.corps.setRotationPoint(0.0F, 6.5F, 0.0F);
        this.corps.addBox(-3.0F, -8.0F, -9.0F, 6, 17, 8, 0.0F);
        this.setRotateAngle(corps, 1.5707963267948966F, 0.0F, 0.0F);
        this.tete = new ModelRenderer(this, 59, 0);
        this.tete.setRotationPoint(0.0F, 7.0F, -10.0F);
        this.tete.addBox(-4.0F, -3.0F, -6.0F, 8, 8, 6, 0.0F);
        this.coup = new ModelRenderer(this, 30, 0);
        this.coup.setRotationPoint(0.0F, 10.0F, -6.0F);
        this.coup.addBox(-3.5F, -3.0F, -7.0F, 7, 8, 7, 0.0F);
        this.setRotateAngle(coup, -0.45378560551852565F, 0.0F, 0.0F);
        this.cuisse_arriere_gauche = new ModelRenderer(this, 75, 37);
        this.cuisse_arriere_gauche.mirror = true;
        this.cuisse_arriere_gauche.setRotationPoint(3.0F, 12.8F, 7.0F);
        this.cuisse_arriere_gauche.addBox(0.0F, -3.8F, -3.5F, 2, 7, 5, 0.0F);
        this.setRotateAngle(cuisse_arriere_gauche, -0.3665191429188092F, 0.0F, 0.0F);
        this.jambe_arriere_gauche = new ModelRenderer(this, 60, 40);
        this.jambe_arriere_gauche.mirror = true;
        this.jambe_arriere_gauche.setRotationPoint(3.0F, 12.6F, 6.0F);
        this.jambe_arriere_gauche.addBox(0.0F, 3.2F, 0.0F, 2, 8, 2, -0.0F);
        this.setRotateAngle(jambe_arriere_gauche, -0.17453292519943295F, 0.0F, 0.0F);
        this.jambe_avant_droite = new ModelRenderer(this, 60, 40);
        this.jambe_avant_droite.setRotationPoint(-4.0F, 12.5F, -5.5F);
        this.jambe_avant_droite.addBox(-2.0F, 3.2F, 0.5F, 2, 8, 2, -0.0F);
        this.setRotateAngle(jambe_avant_droite, -0.17453292519943295F, 0.0F, 0.0F);
        this.jambe_arriere_droite = new ModelRenderer(this, 60, 40);
        this.jambe_arriere_droite.setRotationPoint(-3.0F, 12.6F, 5.7F);
        this.jambe_arriere_droite.addBox(-2.0F, 3.2F, 0.0F, 2, 8, 2, -0.0F);
        this.setRotateAngle(jambe_arriere_droite, -0.17453292519943295F, 0.0F, 0.0F);
        this.cuisse_avant_droite = new ModelRenderer(this, 75, 50);
        this.cuisse_avant_droite.setRotationPoint(-4.0F, 12.5F, -5.5F);
        this.cuisse_avant_droite.addBox(-2.01F, -4.0F, -2.5F, 2, 8, 4, 0.0F);
        this.setRotateAngle(cuisse_avant_droite, 0.2617993877991494F, 0.0F, 0.0F);
        this.jambe_arriere_gauche.addChild(this.patte_arriere_gauche);
        this.queue1.addChild(this.queue2);
    }

    @Override
    public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        this.queue1.render(f5);
        this.oreille2.render(f5);
        this.oreille1.render(f5);
        this.bouche.render(f5);
        this.patte_avant_droite.render(f5);
        this.cuisse_devant_gauche.render(f5);
        this.museau.render(f5);
        this.patte_avant_gauche.render(f5);
        this.patte_arriere_gauche.render(f5);
        this.cuisse_arriere_droite.render(f5);
        this.patte_arrire_droite.render(f5);
        this.jambe_avant_gauche.render(f5);
        this.corps.render(f5);
        this.tete.render(f5);
        this.coup.render(f5);
        this.cuisse_arriere_gauche.render(f5);
        this.jambe_arriere_gauche.render(f5);
        this.jambe_avant_droite.render(f5);
        this.jambe_arriere_droite.render(f5);
        this.cuisse_avant_droite.render(f5);

        /*
         * Animation OLD
         * A garder
         */

        float LLegX = MathHelper.cos(f * 0.6662F) * 0.8F * f1;
        float RLegX = MathHelper.cos(f * 0.6662F + 3.1415927F) * 0.8F * f1;

        //Animation

        //Patte
        this.patte_arrire_droite.rotateAngleX = MathHelper.cos((180F / (float) Math.PI)) * -0.6F * f1;
        this.patte_arriere_gauche.rotateAngleX = MathHelper.cos((180F / (float) Math.PI)) * 0.6F * f1;
        this.patte_avant_droite.rotateAngleX = MathHelper.cos((180F / (float) Math.PI)) * 0.6F * f1;
        this.patte_avant_gauche.rotateAngleX = MathHelper.cos((180F / (float) Math.PI)) * -0.6F * f1;

        //Reset de l'anim une fois faite
        this.patte_arrire_droite.rotateAngleX = RLegX;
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
        this.cuisse_arriere_gauche.rotateAngleX = MathHelper.cos((180F / (float) Math.PI)) * 0.6F * f1;
        this.cuisse_avant_droite.rotateAngleX = MathHelper.cos((180F / (float) Math.PI)) * 0.6F * f1;
        this.cuisse_devant_gauche.rotateAngleX = MathHelper.cos((180F / (float) Math.PI)) * -0.6F * f1;

        //Reset de l'anim une fois faite
        this.cuisse_arriere_droite.rotateAngleX = RLegX;
        this.cuisse_arriere_gauche.rotateAngleX = LLegX;
        this.cuisse_avant_droite.rotateAngleX = RLegX;
        this.cuisse_devant_gauche.rotateAngleX = LLegX;
        
       /* //T�te
        this.tete.rotateAngleY = MathHelper.cos((180F / (float)Math.PI)) * -0.6F * f1;
        
        //Reset de l'anim une fois faite
        this.tete.rotateAngleY += 0.0F;
        
        //Museau & Bouche
        this.museau.rotateAngleY = MathHelper.cos((180F / (float)Math.PI)) * -0.6F * f1;
        this.bouche.rotateAngleY = MathHelper.cos((180F / (float)Math.PI)) * -0.6F * f1;
        
        //Reset de l'anim une fois faite
        this.museau.rotateAngleY += 0.0F;
        this.bouche.rotateAngleY += 0.0F;
        
        //Coup
        this.coup.rotateAngleY = MathHelper.cos((180F / (float)Math.PI)) * -0.6F * f1;
        
        //Reset de l'anim une fois faite
        this.museau.rotateAngleY += 0.0F;*/

        //Queue
        this.queue1.rotateAngleZ = MathHelper.cos((180F / (float) Math.PI)) * -0.6F * f1;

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
