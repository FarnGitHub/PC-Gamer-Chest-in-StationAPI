package farn.pcg_chest;

import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.minecraft.block.Block;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.entity.SignBlockEntity;
import net.minecraft.block.material.Material;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.World;
import net.modificationstation.stationapi.api.event.init.InitFinishedEvent;
import net.modificationstation.stationapi.api.util.Namespace;
import net.modificationstation.stationapi.api.util.Null;
import net.modificationstation.stationapi.api.mod.entrypoint.Entrypoint;
import org.apache.logging.log4j.Logger;

import java.util.Random;

public class PCGChest {

    @Entrypoint.Namespace
    public static Namespace NAMESPACE;

    @Entrypoint.Logger
    public static Logger LOGGER = Null.get();

    public static boolean hasGCAPI = false;

    @EventListener
    public void initGame(InitFinishedEvent event) {
        LOGGER.info("Has GCAPI: " + hasGCAPI);
    }

    public static void initChest(World world) {
        try {
            Random gunPowderRand = new Random(19L);
            int chestX = world.getSpawnPos().x - 2;
            int chestZ = world.getSpawnPos().z - 2;
            int chestY = getUncoveredHigh(chestX, chestZ, world);


            ChestBlockEntity chest1 = createChest(world, chestX, chestY, chestZ - 1, 6);
            ChestBlockEntity chest2 = createChest(world, chestX + 1, chestY, chestZ - 1, 10);
            ChestBlockEntity chestSecret = createChest(world, chestX, chestY - 4, chestZ, 0);
            createSign(world, chestX, chestY, chestZ);

            if(isLiquidBelow(Block.BLOCKS[world.getBlockId(chestX, chestY, chestZ - 1)].material)) {
                world.setBlock(chestX, chestY -1, chestZ - 1, Block.COBBLESTONE.id);
                world.setBlock(chestX + 1, chestY -1, chestZ - 1, Block.COBBLESTONE.id);
                world.setBlock(chestX, chestY -1, chestZ, Block.COBBLESTONE.id);
            }

            chest1.setStack(7, new ItemStack(Item.FLINT_AND_STEEL, 1, 50));
            chest1.setStack(3, new ItemStack(Item.IRON_AXE, 1, 122));
            chest1.setStack(10, new ItemStack(Item.IRON_PICKAXE, 1, 140));
            chest1.setStack(23, new ItemStack(Item.BREAD));
            chest1.setStack(24, new ItemStack(Item.BREAD));
            chest1.setStack(15, new ItemStack(Item.BREAD));
            chest1.setStack(16, new ItemStack(Item.BREAD));
            chest1.setStack(26, new ItemStack(Item.BREAD));

            chest2.setStack(7, new ItemStack(Item.STRING, 4));
            chest2.setStack(10, new ItemStack(Block.TORCH, 12));
            chest2.setStack(2, new ItemStack(Item.COAL, 4));
            chest2.setStack(11, new ItemStack(Item.STICK, 2));
            chest2.setStack(26, new ItemStack(Item.COMPASS, 3));

            for(int i7 = 0; i7 < 7; ++i7) {
                chestSecret.setStack(gunPowderRand.nextInt(27), new ItemStack(Item.GUNPOWDER, gunPowderRand.nextInt(10) + 1));
            }

            if(FabricLoader.getInstance().getEnvironmentType() == EnvType.SERVER) {
                MinecraftServer.LOGGER.info("PCG Chest generate at X:" + chestX + " Z:" + chestZ);
            }
        } catch (RuntimeException e) {
            PCGChest.LOGGER.error(e.getMessage());
        }
    }

    public static int getUncoveredHigh(int x, int z, World world) {
        int y;
        for(y = getMinimumHeight(); !world.isAir(x, y + 1, z); ++y) {
            if(y >= getMaximumHeight() - 1) return y;
        }

        return y + 1;
    }

    public static ChestBlockEntity createChest(World world, int x, int y, int z, int meta) {
        world.setBlock(x, y, z, Block.CHEST.id, meta);
        if(!Block.BLOCKS[world.getBlockId(x, y-1, z)].material.isSolid()) {
            world.setBlock(x,  y-1, z, Block.DIRT.id);
        }
        return (ChestBlockEntity)world.getBlockEntity(x, y, z);
    }

    public static void createSign(World world, int x, int y, int z) {
        world.setBlock(x, y, z, Block.SIGN.id);
        SignBlockEntity sign = (SignBlockEntity)world.getBlockEntity(x, y, z);

        if(sign != null) {
            if(FabricLoader.getInstance().getEnvironmentType() == EnvType.SERVER) {
                sign.texts[0] = "Have stuff";
                sign.texts[1] = "/PC Gamer";
                sign.texts[2] = "Right click";
                sign.texts[3] = "to open";
            } else {
                sign.texts[0] = "Have some stuff!";
                sign.texts[1] = "/ PC Gamer";
                sign.texts[2] = "p.s. Right click";
                sign.texts[3] = "to open!";
            }
        }


        if(!Block.BLOCKS[world.getBlockId(x, y-1, z)].material.isSolid()) {
            world.setBlock(x, y - 1, z, Block.GRASS_BLOCK.id);
        }
    }

    private static int getMinimumHeight() {
        if(hasGCAPI) {
            try {
                return Integer.parseInt(GCAPIConfig.instance.worldBottom);
            } catch (NumberFormatException e) {
                PCGChest.LOGGER.error("Invalid Minimum Height. Use Default Minimum Height");
            }
        }

        return 63;
    }

    private static int getMaximumHeight() {
        if(hasGCAPI) {
            try {
                return Integer.parseInt(GCAPIConfig.instance.worldHeight);
            } catch (NumberFormatException e) {
                PCGChest.LOGGER.error("Invalid Maximum Height. Use Default Maximum Height");
            }
        }

        return 128;
    }

    private static boolean isLiquidBelow(Material material) {
        return material == Material.WATER || material == Material.LAVA || material == Material.AIR;
    }

}