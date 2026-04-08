package fr.obscurfight.client.blocks;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class BlockCamera extends Block {
    public BlockCamera() {
        super(Material.rock);
    }

    @Override
    public void onBlockPlacedBy(World worldIn, BlockPos pos, IBlockState state, EntityLivingBase placer, ItemStack stack) {
        int dir = MathHelper.floor_double((double) (placer.rotationYaw * 4.0F / 360.0F) + 0.5D) & 3;

        switch (dir) {
            case 0:
                worldIn.setBlockState(pos, state, 2);
                break;
            case 1:
                worldIn.setBlockState(pos, state, 2);
                break;
            case 2:
                worldIn.setBlockState(pos, state, 2);
                break;
            case 3:
                worldIn.setBlockState(pos, state, 2);
                break;
        }
    }
}
