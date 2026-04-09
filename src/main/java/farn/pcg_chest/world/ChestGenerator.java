package farn.pcg_chest.world;

import farn.pcg_chest.PCGChest;
import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.block.Block;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.entity.SignBlockEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.dimension.OverworldDimension;

import java.util.Random;

public class ChestGenerator {

    private ChestGenerator() {
        throw new AssertionError("Go away");
    }

    public static BlockPos generate(World world) {
        try {
            Random gunPowderRand = new Random(19L);
            int chestX = world.getSpawnPos().x - 2;
            int chestZ = world.getSpawnPos().z - 2;
            int chestY = getTopHeight(chestX, chestZ, world);

            ChestBlockEntity largeChest1 = genChest(world, chestX, chestY, chestZ - 1, 6);
            ChestBlockEntity largeChest2 = genChest(world, chestX + 1, chestY, chestZ - 1, 10);
            genSign(world, chestX, chestY, chestZ);

            largeChest1.setStack(7, new ItemStack(Item.FLINT_AND_STEEL, 1, 50));
            largeChest1.setStack(3, new ItemStack(Item.IRON_AXE, 1, 122));
            largeChest1.setStack(10, new ItemStack(Item.IRON_PICKAXE, 1, 140));
            largeChest1.setStack(23, new ItemStack(Item.BREAD));
            largeChest1.setStack(24, new ItemStack(Item.BREAD));
            largeChest1.setStack(15, new ItemStack(Item.BREAD));
            largeChest1.setStack(16, new ItemStack(Item.BREAD));
            largeChest1.setStack(26, new ItemStack(Item.BREAD));

            largeChest2.setStack(7, new ItemStack(Item.STRING, 4));
            largeChest2.setStack(10, new ItemStack(Block.TORCH, 12));
            largeChest2.setStack(2, new ItemStack(Item.COAL, 4));
            largeChest2.setStack(11, new ItemStack(Item.STICK, 2));
            largeChest2.setStack(26, new ItemStack(Item.COMPASS, 3));

            if(PCGChest.isSecretChest()) {
                ChestBlockEntity chestSecret = genChest(world, chestX, chestY - 4, chestZ, 0);
                for(int index = 0; index < 7; ++index)
                    chestSecret.setStack(gunPowderRand.nextInt(27), new ItemStack(Item.GUNPOWDER, gunPowderRand.nextInt(10) + 1));
            }

            PCGChest.LOGGER.info("Generate PC Gamer's Chest at XYZ:{}/{}/{}", chestX, chestY, chestZ);
            return new BlockPos(chestX, chestY, chestZ);
        } catch (RuntimeException e) {
            PCGChest.LOGGER.error(e.getMessage());
            return null;
        }
    }

    public static int getTopHeight(int x, int z, World world) {
        int y = clamp(PCGChest.getMinimumHeight(), world);
        int max = clamp(PCGChest.getMaximumHeight(world), world);
        while(!world.isAir(x, y, z) && y < max) ++y;
        return y;
    }

    public static ChestBlockEntity genChest(World world, int x, int y, int z, int meta) {
        world.setBlock(x, y, z, Block.CHEST.id, meta);
        if(!Block.BLOCKS[world.getBlockId(x, y-1, z)].material.isSolid())
            world.setBlock(x,  y-1, z, Block.DIRT.id);
        return (ChestBlockEntity)world.getBlockEntity(x, y, z);
    }

    public static void genSign(World world, int x, int y, int z) {
        world.setBlock(x, y, z, Block.SIGN.id);
        if(!(world.getBlockEntity(x, y, z) instanceof SignBlockEntity sign)) return;

        if(FabricLoader.getInstance().getEnvironmentType() == EnvType.SERVER) {
            sign.texts[0] = "Have stuff!";
            sign.texts[1] = "/PC Gamer";
            sign.texts[2] = "Right click";
            sign.texts[3] = "to open";
        } else {
            sign.texts[0] = "Have some stuff!";
            sign.texts[1] = "/ PC Gamer";
            sign.texts[2] = "p.s. Right click";
            sign.texts[3] = "to open!";
        }

        Block beneath = Block.BLOCKS[world.getBlockId(x, y-1, z)];
        if(beneath != null && !beneath.material.isSolid())
            world.setBlock(x, y - 1, z, Block.GRASS_BLOCK.id);

        if(FabricLoader.getInstance().getEnvironmentType() == EnvType.SERVER) {
            sign.markDirty();
            sign.world.blockUpdateEvent(sign.x, sign.y, sign.z);
        }

    }

    public static boolean spawnable(World world) {
        return PCGChest.isEnabled() && world.newWorld &&
                !world.isRemote && world.dimension instanceof OverworldDimension;
    }

    private static int clamp(int value, World world) {
        return Math.min(Math.max(value, world.getBottomY()), world.getTopY());
    }
}
