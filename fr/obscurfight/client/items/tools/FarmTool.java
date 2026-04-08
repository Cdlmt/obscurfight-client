package fr.obscurfight.client.items.tools;

import com.google.common.collect.Sets;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemTool;

import java.util.Set;

public class FarmTool extends ItemTool {
    private static final Set BlocksRegistered = Sets.newHashSet(Blocks.pumpkin, Blocks.melon_block);

    public FarmTool(Item.ToolMaterial p_i45333_2_) {
        super(3.0F, p_i45333_2_, BlocksRegistered);
    }

    public float getStrVsBlock(ItemStack p_150893_1_, Block p_150893_2_) {
        return (p_150893_2_.getMaterial() != Material.wood) && (p_150893_2_.getMaterial() != Material.plants) && (p_150893_2_.getMaterial() != Material.vine) && (p_150893_2_.getMaterial() != Material.iron) && (p_150893_2_.getMaterial() != Material.anvil) && (p_150893_2_.getMaterial() != Material.rock) ? super.getStrVsBlock(p_150893_1_, p_150893_2_) : this.efficiencyOnProperMaterial;
    }
}
