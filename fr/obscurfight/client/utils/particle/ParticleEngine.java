package fr.obscurfight.client.utils.particle;

import com.google.common.collect.Lists;
import fr.obscurfight.client.resources.Resource;
import fr.obscurfight.client.utils.Colors;
import fr.obscurfight.client.utils.Utils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;

import java.util.List;
import java.util.Random;

public class ParticleEngine {
    private final List<Particle> particles;
    private final Resource resource;
    private final Random random;

    public ParticleEngine(Resource resource) {
        this.particles = Lists.newArrayList();
        this.resource = resource;
        this.random = new Random();
    }

    public void renderParticles() {
        GL11.glEnable(3042);
        OpenGlHelper.glBlendFunc(770, 771, 1, 0);
        GL11.glEnable(3553);
        for (Particle particle : this.particles) {
            particle.applyPhysics();
            GL11.glPushMatrix();
            float scale = particle.getLife() / 1000.0F / 5.0F;
            GL11.glScalef(scale, scale, scale);
            Utils.setGlColor(Colors.RED.getDarkValue());
            OpenGlHelper.glBlendFunc(770, 771, 1, 0);
            Minecraft.getMinecraft().getTextureManager().bindTexture(this.resource.getResource());
            renderTexture(320, 32, particle.getPosX() * (1.0F / scale), particle.getPosY() * (1.0F / scale), 32.0F, 32.0F, 320 - MathHelper.ceiling_double_int(particle.getLife() / 100.0F) * 32, 0.0F, 32.0F, 32.0F);
            GL11.glPopMatrix();
        }
    }

    private void renderTexture(int textureWidth, int textureHeight, float x, float y, float width, float height, float srcX, float srcY, float srcWidth, float srcHeight) {
        float renderSRCX = srcX / textureWidth;
        float renderSRCY = srcY / textureHeight;
        float renderSRCWidth = srcWidth / textureWidth;
        float renderSRCHeight = srcHeight / textureHeight;
        GL11.glBegin(4);
        GL11.glTexCoord2f(renderSRCX + renderSRCWidth, renderSRCY);
        GL11.glVertex2d(x + width, y);
        GL11.glTexCoord2f(renderSRCX, renderSRCY);
        GL11.glVertex2d(x, y);
        GL11.glTexCoord2f(renderSRCX, renderSRCY + renderSRCHeight);
        GL11.glVertex2d(x, y + height);
        GL11.glTexCoord2f(renderSRCX, renderSRCY + renderSRCHeight);
        GL11.glVertex2d(x, y + height);
        GL11.glTexCoord2f(renderSRCX + renderSRCWidth, renderSRCY + renderSRCHeight);
        GL11.glVertex2d(x + width, y + height);
        GL11.glTexCoord2f(renderSRCX + renderSRCWidth, renderSRCY);
        GL11.glVertex2d(x + width, y);
        GL11.glEnd();
    }

    public void spawnParticle(int posX, int posY, int dispurseX, int dispurseY, float velocity, float gravity) {
        if (this.particles.size() == 200) {
            return;
        }
        int randomDispurseX = this.random.nextInt(dispurseX);
        if (randomDispurseX <= 0) {
            randomDispurseX = 1;
        }
        int randomDispurseY = this.random.nextInt(dispurseY);
        if (randomDispurseY <= 0) {
            randomDispurseY = 1;
        }
        int startX = posX + this.random.nextInt(randomDispurseX);
        int startY = posY + this.random.nextInt(randomDispurseY);
        Particle particle = new Particle(startX, startY, velocity, gravity);
        this.particles.add(particle);
    }

    public void updateParticles() {
        for (int i = 0; i < this.particles.size(); i++) {
            Particle particle = this.particles.get(i);
            particle.update();
            if (particle.getLife() <= 0.0F) {
                this.particles.remove(particle);
            }
        }
    }
}
