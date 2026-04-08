package fr.obscurfight.client.items.tools;

import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class Hammer extends ItemPickaxe {

    public Hammer(ToolMaterial p_i45347_1_) {
        super(p_i45347_1_);
        this.getItemEnchantability();
    }

    public boolean onBlockDestroyed(ItemStack stack, World world, Block block, BlockPos pos, EntityLivingBase living) {

        if (living instanceof EntityPlayer && !world.isRemote) {
            switch (determineOrientation(world, pos.getX(), pos.getY(), pos.getZ(), living)) {
                case 0:
                    for (int x1 = -1; x1 < 2; x1++) {
                        for (int z1 = -1; z1 < 2; z1++) {
                            if (world.getBlockState(new BlockPos(pos.getX() + x1, pos.getY(), pos.getZ() + z1)).getBlock().getBlockHardness(world, new BlockPos(x1, pos.getY(), z1)) >= 0.0F) {
                                world.getBlockState(new BlockPos(pos.getX() + x1, pos.getY(), pos.getZ() + z1)).getBlock().harvestBlock(world, (EntityPlayer) living, new BlockPos(pos.getX() + x1, pos.getY(), pos.getZ() + z1), world.getBlockState(new BlockPos(pos.getX() + x1, pos.getY(), pos.getZ() + z1)));
                                world.setBlockToAir(new BlockPos(pos.getX() + x1, pos.getY(), pos.getZ() + z1));
                            }
                        }
                    }
                    break;
                case 1:
                    for (int y1 = -1; y1 < 2; y1++) {
                        for (int z1 = -1; z1 < 2; z1++) {
                            if (world.getBlockState(new BlockPos(pos.getX(), pos.getY() + y1, pos.getZ() + z1)).getBlock().getBlockHardness(world, new BlockPos(pos.getX(), y1, z1)) >= 0.0F) {
                                world.getBlockState(new BlockPos(pos.getX(), pos.getY() + y1, pos.getZ() + z1)).getBlock().harvestBlock(world, (EntityPlayer) living, new BlockPos(pos.getX(), pos.getY() + y1, pos.getZ() + z1), world.getBlockState(new BlockPos(pos.getX(), pos.getY() + y1, pos.getZ() + z1)));
                                world.setBlockToAir(new BlockPos(pos.getX(), pos.getY() + y1, pos.getZ() + z1));
                            }
                        }
                    }
                    break;
                case 2:
                    for (int x1 = -1; x1 < 2; x1++) {
                        for (int y1 = -1; y1 < 2; y1++) {
                            if (world.getBlockState(new BlockPos(pos.getX() + x1, pos.getY() + y1, pos.getZ())).getBlock().getBlockHardness(world, new BlockPos(x1, y1, pos.getZ())) >= 0.0F) {
                                world.getBlockState(new BlockPos(pos.getX() + x1, pos.getY() + y1, pos.getZ())).getBlock().harvestBlock(world, (EntityPlayer) living, new BlockPos(pos.getX() + x1, pos.getY() + y1, pos.getZ()), world.getBlockState(new BlockPos(pos.getX() + x1, pos.getY() + y1, pos.getZ())));
                                world.setBlockToAir(new BlockPos(pos.getX() + x1, pos.getY() + y1, pos.getZ()));
                            }
                        }
                    }
                    break;
            }
        }
        return super.onBlockDestroyed(stack, world, block, pos, living);
    }

    public int determineOrientation(World world, int x, int y, int z, EntityLivingBase living) {
        if (MathHelper.abs((float) living.posX - x) < 2.0F && MathHelper.abs((float) living.posZ - z) < 2.0F) {
            double d0 = living.posY + 1.82D - (double) living.chunkCoordY;

            if (d0 - y > 2.0D || y - d0 > 0.0D) {
                return 0;
            }
        }
        float rotation = MathHelper.abs(living.rotationYaw);
        return (rotation > 45F && rotation < 135F) || (rotation > 225F && rotation < 315F) ? 1 : 2;
    }
}
