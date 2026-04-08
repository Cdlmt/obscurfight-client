package fr.obscurfight.client.entities.astaroth;

import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

public class RenderRenard extends RenderLiving {

    public static final ResourceLocation texture = new ResourceLocation("textures/obscurfight/entity/renard.png");

    public RenderRenard(RenderManager renderManagerIn) {
        super(renderManagerIn ,new ModelRenard(), 0.5F);
    }

    @Override
    protected ResourceLocation getEntityTexture(Entity p_110775_1_) {
        return texture;
    }
}
