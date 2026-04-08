package fr.obscurfight.client.utils.particle;

import java.util.Random;

public class Particle {
    private final Random random;
    private final float gravity;
    private final boolean randomDespawn;
    private float life;
    private float posX;
    private float posY;
    private float motionX;
    private float motionY;

    public Particle(float posX, float posY, float velocity, float gravity) {
        this.random = new Random();
        this.posX = posX;
        this.posY = posY;
        this.motionX = (this.random.nextFloat() * velocity);
        this.motionY = (this.random.nextFloat() * velocity);
        if (this.random.nextBoolean()) {
            this.motionX = (-this.motionX);
        }
        if (this.random.nextBoolean()) {
            this.motionY = (-this.motionY);
        }
        this.life = 1000.0F;
        this.gravity = gravity;
        this.randomDespawn = true;
    }

    public void applyPhysics() {
        this.posX += this.motionX * 0.1F;
        this.posY += this.motionY * 0.1F;
        this.motionX *= 0.99F;
        this.motionY *= 0.99F;
        this.posY += this.gravity * 0.1F;
    }

    public void update() {
        if (this.randomDespawn) {
            if (this.random.nextBoolean()) {
                this.life -= this.random.nextFloat() * 2.0F;
            }
        } else {
            this.life -= this.random.nextFloat() * 2.0F;
        }
    }

    public float getLife() {
        return this.life;
    }

    public float getPosX() {
        return this.posX;
    }

    public float getPosY() {
        return this.posY;
    }

    public float getMotionX() {
        return this.motionX;
    }

    public float getMotionY() {
        return this.motionY;
    }

    public float getGravity() {
        return this.gravity;
    }
}
