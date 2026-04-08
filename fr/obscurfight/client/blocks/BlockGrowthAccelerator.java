package fr.obscurfight.client.blocks;

import fr.obscurfight.client.utils.FixedRandom;
import fr.obscurfight.client.utils.StemFixedRandom;
import net.minecraft.block.*;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;

import java.util.Random;

public class BlockGrowthAccelerator extends Block {

    private final FixedRandom fixedRdm;
    private final StemFixedRandom stemFixedRdm;

    public BlockGrowthAccelerator() {
        super(Material.rock);

        this.fixedRdm = new FixedRandom();
        this.stemFixedRdm = new StemFixedRandom();
        this.setTickRandomly(false);
        this.setHardness(2.0F);
        this.setStepSound(Block.soundTypeStone);

    }

    @Override
    public void onBlockAdded(World worldIn, BlockPos pos, IBlockState state) {
        super.onBlockAdded(worldIn, pos, state);
        worldIn.scheduleBlockUpdate(pos, worldIn.getGroundAboveSeaLevel(pos), 800, 1);
    }

    @Override
    public void updateTick(World worldIn, BlockPos pos, IBlockState state, Random rand) {
        if (!worldIn.isRemote) {
            Chunk chunk = worldIn.getChunkFromBlockCoords(pos);
            if (chunk.isLoaded()) {

                int x1 = chunk.xPosition << 4;
                int z1 = chunk.zPosition << 4;

                for (int xx = x1; xx < x1 + 16; xx++) {

                    for (int zz = z1; zz < z1 + 16; zz++) {

                        for (int yy = pos.getY() - 7; pos.getY() - 7 <= yy && yy <= pos.getY() + 8; yy++) {

                            Block block = worldIn.getGroundAboveSeaLevel(pos);
                            BlockPos blockPos = pos.add(xx, yy + 1, zz);

                            if (!worldIn.isBlockLoaded(pos)) return;
                            if (!worldIn.isBlockLoaded(blockPos)) return;

                            if (block instanceof BlockReed || block instanceof BlockCactus) {
                                for (int l = 1; worldIn.isBlockLoaded(pos) && l < 3; l++) {
                                    worldIn.getGroundAboveSeaLevel(pos).updateTick(worldIn, pos, state, this.fixedRdm);
                                }
                            } else if (block instanceof IGrowable || block instanceof BlockNetherWart) {
                                worldIn.getGroundAboveSeaLevel(pos).updateTick(worldIn, pos, state, new FixedRandom());
                            } else if (block instanceof BlockRaisinBush || block instanceof BlockObscurBush) {
                                worldIn.getGroundAboveSeaLevel(pos).updateTick(worldIn, pos, state,this.fixedRdm);
                            }
                        }
                    }
                }
            }
            worldIn.scheduleBlockUpdate(pos, worldIn.getGroundAboveSeaLevel(pos), 800, 1);
        }
    }
}
