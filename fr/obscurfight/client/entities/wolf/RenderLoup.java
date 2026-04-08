package fr.obscurfight.client.entities.wolf;

import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

public class RenderLoup extends RenderLiving {

    public static final ResourceLocation texture = new ResourceLocation("textures/obscurfight/entity/loup1.png");

    public RenderLoup(RenderManager renderManagerIn) {
        super(renderManagerIn ,new ModelLoup(), 0.5F);
    }

    @Override
    protected ResourceLocation getEntityTexture(Entity p_110775_1_) {
        return texture;
    }
}
