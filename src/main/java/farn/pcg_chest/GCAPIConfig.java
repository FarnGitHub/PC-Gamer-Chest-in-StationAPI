package farn.pcg_chest;

import net.glasslauncher.mods.gcapi3.api.ConfigEntry;
import net.glasslauncher.mods.gcapi3.api.ConfigRoot;

public class GCAPIConfig {

    @ConfigRoot(value = "pcg", visibleName = "PC Gamer Chest Setting")
    public static final Config instance = new Config();

    public static class Config {

        @ConfigEntry(name = "Enabled")
        public Boolean Enabled = true;

        @ConfigEntry(name = "World Height", description = "Prevent the game crash from chest generating above height limit")
        public String worldHeight = "128";

        @ConfigEntry(name = "Minimum Chest Height", description = "Prevent chest from generating underground")
        public String worldBottom = "63";

    }

    public GCAPIConfig() {
        PCGChest.hasGCAPI = true;
    }
}
