package fr.obscurfight.client.items.food;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;

public class OpaleApple extends ItemFood {

    public OpaleApple(int p_i45339_1_, float p_i45339_2_, boolean p_i45339_3_) {
        super(p_i45339_1_, p_i45339_3_);
        this.maxStackSize = 16;
    }

    protected void onFoodEaten(ItemStack p_77654_1_, World p_77654_2_, EntityPlayer p_77654_3_) {
        if (!p_77654_2_.isRemote) {
            p_77654_3_.addPotionEffect(new PotionEffect(Potion.regeneration.id, 600, 1));
            p_77654_3_.addPotionEffect(new PotionEffect(Potion.saturation.id, 2400, 3));
            p_77654_3_.addPotionEffect(new PotionEffect(Potion.fireResistance.id, 6000, 0));
            p_77654_3_.addPotionEffect(new PotionEffect(Potion.resistance.id, 6000, 0));
            p_77654_3_.addPotionEffect(new PotionEffect(Potion.moveSpeed.id, 6000, 1));
            p_77654_3_.addPotionEffect(new PotionEffect(Potion.damageBoost.id, 600, 1));        }
    }

    public int getMaxItemUseDuration(ItemStack p_77626_1_) {
        return 32;
    }

    public EnumAction getItemUseAction(ItemStack p_77661_1_) {
        return EnumAction.EAT;
    }

    public ItemStack onItemRightClick(ItemStack p_77659_1_, World p_77659_2_, EntityPlayer p_77659_3_) {
        p_77659_3_.setItemInUse(p_77659_1_, getMaxItemUseDuration(p_77659_1_));
        return p_77659_1_;
    }
}
