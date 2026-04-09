package farn.pcg_chest;

import farn.pcg_chest.compat.Config;
import farn.pcg_chest.compat.RegenCommand;
import net.fabricmc.loader.api.FabricLoader;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.minecraft.world.World;
import net.modificationstation.stationapi.api.event.init.InitFinishedEvent;
import net.modificationstation.stationapi.api.util.Namespace;
import net.modificationstation.stationapi.api.util.Null;
import net.modificationstation.stationapi.api.mod.entrypoint.Entrypoint;
import org.apache.logging.log4j.Logger;

import javax.annotation.Nullable;

@SuppressWarnings("unused")
public class PCGChest {

    @Entrypoint.Namespace
    public static Namespace NAMESPACE;

    @Entrypoint.Logger
    public static Logger LOGGER = Null.get();

    public static boolean hasGCAPI = false;

    @EventListener
    public void initCompat(InitFinishedEvent event) {
        hasGCAPI = FabricLoader.getInstance().isModLoaded("gcapi3");
        if (FabricLoader.getInstance().isModLoaded("retrocommands"))
            RegenCommand.register();
    }

    public static boolean isSecretChest() {
        if(hasGCAPI)
            return Config.get.secretChest;
        return true;
    }

    public static boolean isEnabled() {
        if(hasGCAPI)
            return Config.get.largeChest;
        return true;
    }

    public static int getMaximumHeight(@Nullable World world) {
        int maxHeight = world != null ? world.getTopY() : 128;
        if(hasGCAPI && !Config.get.stapiHighLimit)
            return Config.get.maxHeight;
        return maxHeight;
    }

    public static int getMinimumHeight() {
        if(hasGCAPI)
            return Config.get.minHeight;
        return 63;
    }

}