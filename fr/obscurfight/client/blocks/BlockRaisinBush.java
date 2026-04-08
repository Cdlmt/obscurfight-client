package fr.obscurfight.client.blocks;

import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

// Modif
public class BlockRaisinBush extends BlockBush {
    
	public BlockRaisinBush() {
		super(Material.plants);
		this.setStepSound(soundTypeGrass); 
		this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
		this.setTickRandomly(true); 
	}
	
	public boolean canPlaceBlockAt(World worldIn, BlockPos pos) {
		return super.canPlaceBlockAt(worldIn, pos) && this.canPlaceBlockOn(worldIn.getBlockState(pos.down()).getBlock());
    }
	
	protected boolean canPlaceBlockOn(Block ground) {
        return ground == Blocks.obscur_dirt;
    }

    public void onNeighborBlockChange(World worldIn, BlockPos pos, IBlockState state, Block neighborBlock) {
        super.onNeighborBlockChange(worldIn, pos, state, neighborBlock);
        this.checkAndDropBlock(worldIn, pos, state);
    }
	
	public int getRenderType() {
        return 6;
    }
	
	public boolean canBlockStay(World worldIn, BlockPos pos, IBlockState state) {
        return this.canPlaceBlockOn(worldIn.getBlockState(pos.down()).getBlock());
    }
	 
	public boolean onBlockActivated(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn, EnumFacing side, float hitX, float hitY, float hitZ) {
		
		if (worldIn.isRemote) return true;
		else {
			if (this == Blocks.raisin_bush) {
				
				worldIn.setBlockState(pos , Blocks.base_raisin_bush.getDefaultState());
				
				spawnAsEntity(worldIn, pos, new ItemStack(Items.raisin, worldIn.rand.nextInt(1) + 1));
			}
			return true;
		}
	}
	
	public void updateTick(World worldIn, BlockPos pos, IBlockState state, Random rand) {
		super.updateTick(worldIn, pos, state, rand);
		
		if(rand.nextInt(8) == 0) if (this == Blocks.base_raisin_bush) worldIn.setBlockState(pos, Blocks.raisin_bush.getDefaultState());
	}
}
