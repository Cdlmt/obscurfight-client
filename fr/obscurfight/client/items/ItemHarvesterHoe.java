package fr.obscurfight.client.items;

import com.google.common.collect.Multimap;
import net.minecraft.block.Block;
import net.minecraft.block.BlockCrops;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class ItemHarvesterHoe extends Item {

    private static final String __OBFID = "CL_00000039";
    private final float damages;

    public ItemHarvesterHoe() {
        this.maxStackSize = 1;
        this.setMaxDamage(2000);
        this.setCreativeTab(CreativeTabs.tabTools);
        this.damages = 0.5F;
    }

    public boolean isFull3D() {
        return true;
    }

    public String getMaterialName() {
        return "HARVESTOR";
    }

    public boolean onBlockDestroyed(ItemStack p_150894_1_, World p_150894_2_, Block p_150894_3_, BlockPos pos, EntityLivingBase p_150894_7_, int metadata) {
        if ((double) p_150894_3_.getBlockHardness(p_150894_2_, pos) != 0.0D) {
            p_150894_1_.damageItem(1, p_150894_7_);
        }

        return true;
    }

    public Multimap getItemAttributeModifiers() {
        Multimap var1 = super.getItemAttributeModifiers();
        var1.put(SharedMonsterAttributes.attackDamage.getAttributeUnlocalizedName(), new AttributeModifier(itemModifierUUID, "Weapon modifier", this.damages, 0));
        return var1;
    }

    public boolean handleFarm(ItemStack item, World world, BlockPos pos, Block block, int metadata, EntityLivingBase p_150894_7_) {
        if (!world.isRemote) {
            if (item != null && p_150894_7_ != null && p_150894_7_ instanceof EntityPlayer) {
                EntityPlayer player = (EntityPlayer) p_150894_7_;
                if (block instanceof BlockCrops) {
                    if (metadata >= 7) {
                        world.setBlockState(pos, block.getDefaultState());

                        return !player.inventory.addItemStackToInventory(new ItemStack(((BlockCrops) block).getCrop(), 1));
                    }
                }
            }
        }

        return true;
    }
}
