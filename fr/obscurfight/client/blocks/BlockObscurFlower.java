package fr.obscurfight.client.blocks;

import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;

import java.util.Random;

public class BlockObscurFlower extends BlockBush {

    public BlockObscurFlower() {
        super(Material.plants);
        float f = 0.5F;
        float f1 = 0.015625F;
        this.setBlockBounds(0.5F - f, 0.0F, 0.5F - f, 0.5F + f, f1, 0.5F + f);
        this.setCreativeTab(CreativeTabs.tabObscur);
    }

    protected boolean canPlaceBlockOn(Block p_149854_1_) {
        return p_149854_1_ == Blocks.water || p_149854_1_ == Blocks.flowing_water;
    }

    public Item getItemDropped(IBlockState state, Random rand, int fortune)
    {
        if (rand.nextInt(100) < 7) {
            return Items.obscurial_nugget;
        }
        return Item.getItemFromBlock(Blocks.air);
    }
}
