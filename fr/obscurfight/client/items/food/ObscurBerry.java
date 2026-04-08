package fr.obscurfight.client.items.food;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.Random;

public class ObscurBerry extends ItemFood {

    public ObscurBerry(int p_i45339_1_, float p_i45339_2_, boolean p_i45339_3_) {
        super(p_i45339_1_, p_i45339_3_);
        this.maxStackSize = 16;
    }

    private static Potion RandomPotion() {
        ArrayList<Potion> potion = new ArrayList<Potion>();

        potion.add(Potion.saturation);
        potion.add(Potion.digSpeed);
        potion.add(Potion.moveSpeed);
        potion.add(Potion.poison);
        potion.add(Potion.confusion);
        potion.add(Potion.invisibility);
        potion.add(Potion.regeneration);
        potion.add(Potion.damageBoost);
        potion.add(Potion.resistance);
        potion.add(Potion.fireResistance);
        potion.add(Potion.blindness);
        potion.add(Potion.digSlowdown);
        potion.add(Potion.moveSlowdown);
        potion.add(Potion.weakness);

        return potion.get(new Random().nextInt(potion.size()));
    }

    protected void onFoodEaten(ItemStack p_77654_1_, World p_77654_2_, EntityPlayer p_77654_3_) {
        if (!p_77654_2_.isRemote) {
            p_77654_3_.addPotionEffect(new PotionEffect(RandomPotion().id, 600, 0));
        }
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
