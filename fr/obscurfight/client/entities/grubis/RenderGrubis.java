package fr.obscurfight.client.entities.grubis;

import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

public class RenderGrubis extends RenderLiving {

    public static final ResourceLocation texture = new ResourceLocation("textures/obscurfight/entity/grubis.png");

    public RenderGrubis(RenderManager renderManagerIn) {
        super(renderManagerIn ,new ModelGrubis(), 0.5F);
        //this.setRenderPassModel(new ModelMage());
    }

//	@Override
//	public void doRender(Entity entity, double x, double y, double z, float yaw,
//			float pitch) {
//		bindTexture(texture);
//		GL11.glPushMatrix();
//		GL11.glTranslatef((float)x, (float)y, (float)z);
//		GL11.glScaled(1.0F, 1.0F, 1.0F);
//		//rotate si besoin
//		this.model.render(entity, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.625F);
//		GL11.glPopMatrix();
//		
//	}

    @Override
    protected ResourceLocation getEntityTexture(Entity p_110775_1_) {
        return texture;
    }
}
