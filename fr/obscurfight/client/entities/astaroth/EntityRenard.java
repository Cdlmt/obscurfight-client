package fr.obscurfight.client.entities.astaroth;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.*;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;

import java.util.Random;

public class EntityRenard extends EntityMob {
    public EntityRenard(World par1World) {
        super(par1World);
        this.isImmuneToFire = true;
        this.tasks.addTask(0, new EntityAISwimming(this));
        this.tasks.addTask(1, new EntityAIAttackOnCollide(this, EntityPlayer.class, 1.0D, false));
        this.tasks.addTask(2, new EntityAIMoveTowardsRestriction(this, 1.0D));
        this.tasks.addTask(3, new EntityAIWander(this, 1.0D));
        this.tasks.addTask(4, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
        this.tasks.addTask(5, new EntityAILookIdle(this));
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
        this.targetTasks.addTask(2, new EntityAINearestAttackableTarget(this, EntityPlayer.class, true));
        setBigWolfType(this.rand.nextInt(4));
        setSize(2F, 2F);
    }

    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(200.0D);
        getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.3D);
        getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(10.0D);
        getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(0.5D);
    }

    protected void entityInit() {
        super.entityInit();
        getDataWatcher().addObject(19, Byte.valueOf((byte) 0));
    }

    public int getBigWolfType() {
        return this.dataWatcher.getWatchableObjectByte(19);
    }

    public void setBigWolfType(int type) {
        this.dataWatcher.updateObject(19, Byte.valueOf((byte) type));
    }

    public EnumCreatureAttribute getCreatureAttribute() {
        return EnumCreatureAttribute.UNDEAD;
    }

    protected boolean isAIEnabled() {
        return true;
    }

    protected Item func_146068_u() {
        return Items.obscurial_nugget;
    }

    protected int getExperiencePoints(EntityPlayer entityPlayer) {
        this.experienceValue = 2;

        return super.getExperiencePoints(entityPlayer);
    }

    public boolean attackEntityAsMob(Entity entity) {
        boolean ent = super.attackEntityAsMob(entity);
        Random rand = new Random();
        int proba = rand.nextInt(4);
        if ((ent) &&
                ((entity instanceof EntityLivingBase))) {
            ((EntityLivingBase) entity).addPotionEffect(new PotionEffect(Potion.digSlowdown.id, proba * 20, 0));
        }
        return ent;
    }

    protected String getLivingSound() {
        return "mob.bigwolf.say";
    }

    protected String getHurtSound() {
        return "mob.bigwolf.hurt";
    }

    protected String getDeathSound() {
        return "mob.bigwolf.death";
    }
}
